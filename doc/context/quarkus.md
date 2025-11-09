# Quarkus Framework Documentation

Quarkus is a Kubernetes-native Java framework tailored for GraalVM and OpenJDK HotSpot, designed for building cloud-native applications. It provides a container-first approach with minimal footprint and fast startup times, making it ideal for microservices and serverless workloads. The framework unifies imperative and reactive programming models while maintaining compatibility with familiar Java standards like JAX-RS, CDI, JPA, and MicroProfile.

The framework's architecture separates build-time processing from runtime execution, enabling aggressive optimizations and dead code elimination. This design allows Quarkus to achieve both fast startup times (measured in milliseconds) and low memory consumption. Extensions form the core of Quarkus's modularity, with each extension providing both deployment-time processors and runtime components. The build system uses a sophisticated bytecode recording mechanism to eliminate reflection and generate optimized native executables through GraalVM.

## REST API Development

Creating RESTful web services with JAX-RS annotations

```java
@Path("/api")
public class MyResource {

    @GET
    @Path("/hello")
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus";
    }

    @POST
    @Path("/echo")
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String echo(String body) {
        return "Echo: " + body;
    }

    @GET
    @Path("/async")
    @RunOnVirtualThread
    public String asyncEndpoint() {
        // Runs on virtual thread (Java 21+)
        return Thread.currentThread().toString();
    }
}
```

## Reactive REST Endpoints

Building reactive APIs with Mutiny for non-blocking operations

```java
@Path("/reactive")
public class ReactiveResource {

    @Inject
    @RestClient
    ExternalService externalService;

    @GET
    @Path("/uni")
    public Uni<String> getAsync() {
        return Uni.createFrom().item("reactive response")
                .onItem().delayIt().by(Duration.ofMillis(100));
    }

    @GET
    @Path("/multi")
    @Produces(MediaType.SERVER_SENT_EVENTS)
    public Multi<String> streamEvents() {
        return Multi.createFrom().ticks().every(Duration.ofSeconds(1))
                .onItem().transform(tick -> "Event " + tick);
    }

    @GET
    @Path("/chain")
    public Uni<String> chainRequests() {
        return externalService.fetchData()
                .onItem().transform(String::toUpperCase)
                .onFailure().recoverWithItem("fallback");
    }
}
```

## Hibernate ORM with Panache

Simplified JPA with the Active Record pattern

```java
@Entity
public class Person extends PanacheEntity {
    public String name;
    public int age;
    public LocalDate birthDate;

    // Built-in methods available:
    // Person.findById(1L)
    // Person.listAll()
    // Person.count()

    public static List<Person> findByName(String name) {
        return find("name", name).list();
    }

    public static List<Person> findAdults() {
        return list("age >= ?1", 18);
    }

    public static void deleteOlderThan(int age) {
        delete("age > ?1", age);
    }
}

@Path("/persons")
public class PersonResource {

    @GET
    public List<Person> list() {
        return Person.listAll();
    }

    @GET
    @Path("/{id}")
    public Person get(@PathParam("id") Long id) {
        return Person.findById(id);
    }

    @POST
    @Transactional
    public Response create(Person person) {
        person.persist();
        return Response.created(URI.create("/persons/" + person.id)).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        Person.deleteById(id);
    }
}
```

## Repository Pattern with Panache

Using the repository pattern for data access

```java
@ApplicationScoped
public class PersonRepository implements PanacheRepository<Person> {

    public List<Person> findOrdered() {
        return find("ORDER BY name").list();
    }

    public Person findByNameAndAge(String name, int age) {
        return find("name = ?1 and age = ?2", name, age).firstResult();
    }

    public List<Person> searchByName(String searchTerm) {
        return find("name like ?1", "%" + searchTerm + "%").list();
    }

    public long countAdults() {
        return count("age >= 18");
    }
}

@Path("/api/persons")
public class PersonResource {

    @Inject
    PersonRepository personRepository;

    @GET
    public List<Person> listOrdered() {
        return personRepository.findOrdered();
    }

    @POST
    @Transactional
    public Person create(Person person) {
        personRepository.persist(person);
        return person;
    }
}
```

## Dependency Injection with CDI

Using Contexts and Dependency Injection for component management

```java
@ApplicationScoped
public class GreetingService {

    @ConfigProperty(name = "greeting.message", defaultValue = "Hello")
    String message;

    public String greet(String name) {
        return message + " " + name;
    }
}

@Path("/greet")
public class GreetingResource {

    @Inject
    GreetingService greetingService;

    @Inject
    @Named("special")
    GreetingService specialService;

    @GET
    @Path("/{name}")
    public String greet(@PathParam("name") String name) {
        return greetingService.greet(name);
    }
}

@ApplicationScoped
@Named("special")
public class SpecialGreetingService extends GreetingService {
    @Override
    public String greet(String name) {
        return "Welcome, " + name + "!";
    }
}
```

## Application Lifecycle Events

Managing startup and shutdown procedures

```java
@ApplicationScoped
public class AppLifecycleBean {

    private static final Logger LOGGER = Logger.getLogger(AppLifecycleBean.class);

    @Inject
    DataSource dataSource;

    void onStart(@Observes StartupEvent event) {
        LOGGER.info("Application is starting...");
        // Initialize resources
        try (Connection conn = dataSource.getConnection()) {
            // Verify database connection
            LOGGER.info("Database connected: " + conn.getMetaData().getURL());
        } catch (SQLException e) {
            LOGGER.error("Failed to connect to database", e);
        }
    }

    void onStop(@Observes ShutdownEvent event) {
        LOGGER.info("Application is stopping...");
        // Cleanup resources
    }

    @Scheduled(every = "10s")
    void periodicTask() {
        LOGGER.info("Scheduled task executed at " + LocalDateTime.now());
    }
}
```

## Configuration Management

Type-safe configuration with ConfigMapping

```java
@ConfigMapping(prefix = "app")
public interface AppConfiguration {
    String name();

    @WithDefault("1.0.0")
    String version();

    DatabaseConfig database();

    interface DatabaseConfig {
        String host();

        @WithDefault("5432")
        int port();

        Optional<String> username();
        Optional<String> password();
    }
}

@ApplicationScoped
public class ConfigService {

    @Inject
    AppConfiguration config;

    @ConfigProperty(name = "app.feature.enabled", defaultValue = "false")
    boolean featureEnabled;

    public String getInfo() {
        return String.format("App: %s v%s, DB: %s:%d",
            config.name(),
            config.version(),
            config.database().host(),
            config.database().port());
    }
}
```

## REST Client Integration

Declarative REST client with type-safe interfaces

```java
@Path("/api/users")
@RegisterRestClient(configKey = "user-api")
public interface UserClient {

    @GET
    @Path("/{id}")
    User getUser(@PathParam("id") Long id);

    @GET
    List<User> listUsers(@QueryParam("page") int page);

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    User createUser(User user);

    @PUT
    @Path("/{id}")
    User updateUser(@PathParam("id") Long id, User user);

    @DELETE
    @Path("/{id}")
    void deleteUser(@PathParam("id") Long id);
}

@Path("/users")
public class UserResource {

    @Inject
    @RestClient
    UserClient userClient;

    @GET
    @Path("/external/{id}")
    public User getExternalUser(@PathParam("id") Long id) {
        return userClient.getUser(id);
    }
}

// application.properties
// quarkus.rest-client.user-api.url=https://api.example.com
// quarkus.rest-client.user-api.connect-timeout=5000
// quarkus.rest-client.user-api.read-timeout=30000
```

## Testing with QuarkusTest

Comprehensive testing support with dependency injection

```java
@QuarkusTest
public class PersonResourceTest {

    @TestHTTPEndpoint(PersonResource.class)
    @TestHTTPResource
    URL url;

    @Inject
    PersonRepository personRepository;

    @BeforeEach
    @Transactional
    void setUp() {
        personRepository.deleteAll();
        Person person = new Person();
        person.name = "John Doe";
        person.age = 30;
        personRepository.persist(person);
    }

    @Test
    public void testListEndpoint() {
        given()
            .when().get("/persons")
            .then()
            .statusCode(200)
            .body("size()", is(1))
            .body("[0].name", is("John Doe"));
    }

    @Test
    public void testCreatePerson() {
        Person newPerson = new Person();
        newPerson.name = "Jane Smith";
        newPerson.age = 25;

        given()
            .contentType(MediaType.APPLICATION_JSON)
            .body(newPerson)
            .when().post("/persons")
            .then()
            .statusCode(201);

        assertEquals(2, personRepository.count());
    }
}
```

## Native Testing

Testing native executable builds

```java
@QuarkusIntegrationTest
public class NativePersonResourceIT extends PersonResourceTest {
    // Inherits all tests from PersonResourceTest
    // Runs against native executable

    @Test
    public void verifyNativeMode() {
        // Test specific to native mode
        given()
            .when().get("/q/health")
            .then()
            .statusCode(200);
    }
}

// Run with: ./mvnw verify -Dnative
```

## Extension Development

Creating custom Quarkus extensions with build-time processing

```java
// Deployment module processor
public class MyExtensionProcessor {

    private static final Logger log = Logger.getLogger(MyExtensionProcessor.class);

    @BuildStep
    FeatureBuildItem feature() {
        return new FeatureBuildItem("my-extension");
    }

    @BuildStep
    void registerBeans(BuildProducer<AdditionalBeanBuildItem> additionalBeans) {
        additionalBeans.produce(AdditionalBeanBuildItem.builder()
                .addBeanClass(MyService.class)
                .setUnremovable()
                .build());
    }

    @BuildStep
    @Record(ExecutionTime.STATIC_INIT)
    void staticInit(MyRecorder recorder,
                    BuildProducer<ServiceStartBuildItem> serviceStart) {
        recorder.initializeStaticData();
        log.info("Static initialization completed");
    }

    @BuildStep
    @Record(ExecutionTime.RUNTIME_INIT)
    ServiceStartBuildItem runtimeInit(MyRecorder recorder,
                                       ShutdownContextBuildItem shutdown,
                                       MyBuildTimeConfig buildConfig) {
        recorder.startService(buildConfig, shutdown);
        return new ServiceStartBuildItem("my-service");
    }
}

// Runtime recorder
@Recorder
public class MyRecorder {

    public void initializeStaticData() {
        // Executed at build time, recorded as bytecode
        System.setProperty("my.extension.loaded", "true");
    }

    public void startService(MyBuildTimeConfig config,
                            ShutdownContextBuildItem shutdown) {
        MyService service = new MyService(config.serviceName());
        service.start();

        shutdown.addShutdownTask(service::stop);
    }
}
```

## Build Configuration (application.properties)

Configuring database, datasource, and Quarkus features

```properties
# Application
quarkus.application.name=my-quarkus-app
quarkus.application.version=1.0.0

# HTTP
quarkus.http.port=8080
quarkus.http.test-port=8081
quarkus.http.cors=true
quarkus.http.cors.origins=http://localhost:3000

# Database
quarkus.datasource.db-kind=postgresql
quarkus.datasource.username=myuser
quarkus.datasource.password=mypassword
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/mydb
quarkus.datasource.jdbc.max-size=16

# Hibernate ORM
quarkus.hibernate-orm.database.generation=drop-and-create
quarkus.hibernate-orm.sql-load-script=import.sql
quarkus.hibernate-orm.log.sql=true

# Dev Services (automatic PostgreSQL in dev mode)
quarkus.datasource.devservices.enabled=true
quarkus.datasource.devservices.image-name=postgres:14

# REST Client
quarkus.rest-client.user-api.url=https://api.example.com
quarkus.rest-client.user-api.connect-timeout=5000
quarkus.rest-client.user-api.read-timeout=30000

# Logging
quarkus.log.level=INFO
quarkus.log.category."io.quarkus".level=DEBUG
quarkus.log.console.format=%d{HH:mm:ss} %-5p [%c{2.}] (%t) %s%e%n

# Native image
quarkus.native.additional-build-args=-H:+ReportExceptionStackTraces
```

## Maven Project Configuration

Setting up a Quarkus project with Maven

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.example</groupId>
    <artifactId>my-quarkus-app</artifactId>
    <version>1.0.0-SNAPSHOT</version>

    <properties>
        <compiler-plugin.version>3.11.0</compiler-plugin.version>
        <maven.compiler.release>17</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <quarkus.platform.artifact-id>quarkus-bom</quarkus.platform.artifact-id>
        <quarkus.platform.group-id>io.quarkus.platform</quarkus.platform.group-id>
        <quarkus.platform.version>3.20.3</quarkus.platform.version>
    </properties>

    <dependencyManagement>
        <dependencies>
            <dependency>
                <groupId>${quarkus.platform.group-id}</groupId>
                <artifactId>${quarkus.platform.artifact-id}</artifactId>
                <version>${quarkus.platform.version}</version>
                <type>pom</type>
                <scope>import</scope>
            </dependency>
        </dependencies>
    </dependencyManagement>

    <dependencies>
        <!-- Quarkus Core -->
        <dependency>
            <groupId>io.quarkus</groupId>
            <artifactId>quarkus-arc</artifactId>
        </dependency>
        <dependency>
            <groupId>io.quarkus</groupId>
            <artifactId>quarkus-resteasy-reactive-jackson</artifactId>
        </dependency>

        <!-- Database -->
        <dependency>
            <groupId>io.quarkus</groupId>
            <artifactId>quarkus-hibernate-orm-panache</artifactId>
        </dependency>
        <dependency>
            <groupId>io.quarkus</groupId>
            <artifactId>quarkus-jdbc-postgresql</artifactId>
        </dependency>

        <!-- Testing -->
        <dependency>
            <groupId>io.quarkus</groupId>
            <artifactId>quarkus-junit5</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>io.rest-assured</groupId>
            <artifactId>rest-assured</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>${quarkus.platform.group-id}</groupId>
                <artifactId>quarkus-maven-plugin</artifactId>
                <version>${quarkus.platform.version}</version>
                <executions>
                    <execution>
                        <goals>
                            <goal>build</goal>
                            <goal>generate-code</goal>
                            <goal>generate-code-tests</goal>
                        </goals>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>

    <profiles>
        <profile>
            <id>native</id>
            <properties>
                <skipITs>false</skipITs>
                <quarkus.package.type>native</quarkus.package.type>
            </properties>
        </profile>
    </profiles>
</project>
```

## Command Line Usage

Using the Quarkus CLI and Maven commands

```bash
# Create new project
quarkus create app com.example:my-app \
    --extension=resteasy-reactive-jackson,hibernate-orm-panache,jdbc-postgresql

# Or with Maven
mvn io.quarkus.platform:quarkus-maven-plugin:3.20.3:create \
    -DprojectGroupId=com.example \
    -DprojectArtifactId=my-app \
    -Dextensions="resteasy-reactive-jackson,hibernate-orm-panache"

# Development mode with hot reload
quarkus dev
# Or: ./mvnw quarkus:dev

# Add extension
quarkus extension add kubernetes
# Or: ./mvnw quarkus:add-extension -Dextensions="kubernetes"

# Build application
quarkus build
# Or: ./mvnw package

# Build native executable
quarkus build --native
# Or: ./mvnw package -Dnative

# Run tests
./mvnw test

# Run integration tests
./mvnw verify

# Run native tests
./mvnw verify -Dnative

# Continuous testing in dev mode
quarkus test
# Press 'r' to re-run tests
# Press 'o' to toggle test output
# Press 'b' to toggle broken-only mode
```

## Summary

Quarkus represents a paradigm shift in Java framework design, prioritizing build-time optimization over runtime flexibility. The framework's main use cases span cloud-native microservices, serverless functions, and containerized applications where startup time and memory footprint are critical. Its dev mode provides an exceptional developer experience with sub-second hot reload, automatic database provisioning through Dev Services, and continuous testing. The extension ecosystem covers everything from traditional relational databases to modern event streaming platforms, all following consistent patterns.

Integration with Quarkus follows well-established patterns regardless of the technology stack. Extensions provide both imperative and reactive APIs, allowing developers to choose the programming model that fits their needs. The build-time processing model enables framework features like automatic CDI bean discovery, REST endpoint generation, and GraalVM native image configuration without runtime overhead. Configuration is type-safe and hierarchical, supporting both annotation-based injection and programmatic access. Testing is first-class with dedicated annotations and utilities that work identically in both JVM and native modes, ensuring confidence when deploying GraalVM-compiled executables.
