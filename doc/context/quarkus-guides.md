### Clone Quarkus Quickstarts Repository

Source: https://quarkus.io/guides/getting-started-dev-services

Clones the Quarkus quickstarts Git repository to access example projects. This is the first step to getting the completed example code for the tutorial.

```git
git clone https://github.com/quarkusio/quarkus-quickstarts.git
```

--------------------------------

### Getting Started with gRPC in Quarkus

Source: https://quarkus.io/guides/index

This guide explains how to start using gRPC in your Quarkus application, covering the setup and basic usage of gRPC services.

```Java
/*
 * This is a placeholder for gRPC service definition.
 * Example: A simple proto file.
 */
// syntax = "proto3";
//
// service Greeter {
//   rpc SayHello (HelloRequest) returns (HelloReply) {}
// }
//
// message HelloRequest {
//   string name = 1;
// }
//
// message HelloReply {
//   string message = 1;
// }

```

--------------------------------

### Getting Started with WebSockets in Quarkus

Source: https://quarkus.io/guides/index

Explore how to use WebSockets in your Quarkus applications to build interactive and real-time web experiences. This guide covers the setup and basic usage of WebSockets.

```java
import javax.websocket.OnMessage;
import javax.websocket.server.ServerEndpoint;

@ServerEndpoint("/chat")
public class ChatEndpoint {

    @OnMessage
    public String handleMessage(String message) {
        return "Echo: " + message;
    }
}
```

--------------------------------

### Clone Quarkus Quickstarts Repository

Source: https://quarkus.io/guides/getting-started

Clones the Quarkus quickstarts repository to access example projects. This is the first step to get the 'getting-started' application.

```Shell
git clone https://github.com/quarkusio/quarkus-quickstarts.git
```

--------------------------------

### Clone Quarkus RabbitMQ Quickstart Repository

Source: https://quarkus.io/guides/rabbitmq

This snippet shows how to clone the Quarkus quickstart repository to access the RabbitMQ example. It's a common way to get started with the provided examples.

```shell
git clone https://github.com/quarkusio/quarkus-quickstarts.git
```

--------------------------------

### Quarkus OIDC Client and Token Propagation Quickstart Setup

Source: https://quarkus.io/guides/security-openid-connect-client

This snippet shows how to clone the Quarkus quickstarts repository and navigate to the specific directory for the OpenID Connect client and token propagation example.

```Shell
git clone https://github.com/quarkusio/quarkus-quickstarts.git
cd security-openid-connect-client-quickstart
```

--------------------------------

### Create First Quarkus Application

Source: https://quarkus.io/guides/index

A beginner-friendly guide to creating your very first Quarkus application. It covers the initial steps and fundamental concepts to get you started with Quarkus development.

```bash
# Example command to create a new Quarkus project
# quarkus create --project-group com.example --project-name my-app
# cd my-app
# quarkus dev
```

--------------------------------

### Start Quarkus Application

Source: https://quarkus.io/guides/cassandra

These commands demonstrate how to build and run the Quarkus Cassandra quickstart application. It includes building the package and running the JAR, or running in development mode.

```shell
mvn clean package
java -jar ./target/cassandra-quarkus-quickstart-*-runner.jar
```

```shell
mvn clean quarkus:dev
```

--------------------------------

### Clone Quarkus GraphQL Client Quickstart

Source: https://quarkus.io/guides/smallrye-graphql-client

This snippet shows how to clone the Quarkus quickstart repository to access the MicroProfile GraphQL client example. It's a common starting point for exploring the client's functionality.

```Shell
git clone https://github.com/quarkusio/quarkus-quickstarts.git
```

--------------------------------

### Clone Quarkus Quickstarts Repository

Source: https://quarkus.io/guides/smallrye-metrics

Clones the Quarkus quickstarts Git repository to access example projects, including the microprofile-metrics-quickstart.

```git
git clone https://github.com/quarkusio/quarkus-quickstarts.git
```

--------------------------------

### Clone Quarkus Hibernate ORM Quickstart Repository

Source: https://quarkus.io/guides/hibernate-orm

This command clones the Git repository containing the Quarkus quickstart examples, specifically the one for Hibernate ORM. This allows you to access the completed example application.

```bash
git clone https://github.com/quarkusio/quarkus-quickstarts.git
```

--------------------------------

### Filter Quarkus CLI Plugins by Name

Source: https://quarkus.io/guides/cli-tooling

Command to list installable Quarkus CLI plugins, filtered by a name pattern. This example lists plugins starting with 'k'.

```bash
quarkus plugin list --installable -s "k*"
```

--------------------------------

### Getting Started with Reactive Quarkus

Source: https://quarkus.io/guides/index

This guide introduces reactive programming concepts within Quarkus. It helps developers understand how to build reactive applications that are non-blocking and scalable.

```java
import io.smallrye.mutiny.Uni;
import javax.ws.rs.GET;
import javax.ws.rs.Path;

@Path("/reactive-hello")
public class ReactiveHelloResource {

    @GET
    public Uni<String> sayHello() {
        return Uni.createFrom().item("Hello Reactive World!");
    }
}
```

--------------------------------

### Quarkus CLI Command Example

Source: https://quarkus.io/guides/extension-codestart

A basic example of invoking the Quarkus CLI to create an application, demonstrating the command structure.

```bash
quarkus create app
```

--------------------------------

### Run Quarkus in Development Mode

Source: https://quarkus.io/guides/cli-tooling

Starts your Quarkus project in development mode, enabling live coding. The output details the project build and startup information. Use the --clean option to perform a clean build before starting.

```bash
quarkus dev
```

```bash
quarkus dev --clean
```

--------------------------------

### Quarkus Test Resource Lifecycle Manager Example

Source: https://quarkus.io/guides/getting-started-testing

Demonstrates a custom Quarkus test resource lifecycle manager that starts a WireMock server and injects it into the test class. It includes methods for starting and stopping the server and handling dependency injection.

```Java
public class MyWireMockResource implements QuarkusTestResourceLifecycleManager {

    WireMockServer wireMockServer;

    @Override
    public Map<String, String> start() {
        wireMockServer = new WireMockServer(8090);
        wireMockServer.start();

        // create some stubs

        return Map.of("some.service.url", "localhost:" + wireMockServer.port());
    }

    @Override
    public synchronized void stop() {
        if (wireMockServer != null) {
            wireMockServer.stop();
            wireMockServer = null;
        }
    }

    @Override
    public void inject(TestInjector testInjector) {
        testInjector.injectIntoFields(wireMockServer, new TestInjector.AnnotatedAndMatchesType(InjectWireMock.class, WireMockServer.class));
    }
}
```

--------------------------------

### List Installable JDBC Extensions

Source: https://quarkus.io/guides/cli-tooling

Lists installable JDBC extensions with concise descriptions, filtered by the search term 'jdbc'.

```Shell
quarkus ext list --concise -i -s jdbc
```

--------------------------------

### Quarkus Maven Plugin Command Example

Source: https://quarkus.io/guides/extension-codestart

A basic example of invoking the Quarkus Maven plugin to create an extension, demonstrating the command structure.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:create
```

--------------------------------

### Clone Quarkus REST Client Quickstart

Source: https://quarkus.io/guides/native-and-ssl

This snippet shows how to clone the Quarkus REST client quickstart project from GitHub, which serves as the base for this guide. It's a prerequisite for following the SSL configuration steps.

```Shell
git clone https://github.com/quarkusio/quarkus-quickstarts.git
```

--------------------------------

### Getting Started with SmallRye Stork

Source: https://quarkus.io/guides/index

The essence of distributed systems resides in the interaction between services. This guide provides an introduction to SmallRye Stork for managing service interactions.

```Java
/*
 * This is a placeholder for SmallRye Stork configuration.
 * Example: Configuring a service discovery mechanism.
 */
// quarkus.stork.service-a.unsecured-registration=true
// quarkus.stork.service-a.providers=kubernetes

```

--------------------------------

### List Installable Quarkus CLI Plugins

Source: https://quarkus.io/guides/cli-tooling

Command to list all available and installable plugins for the Quarkus CLI. Displays plugin name, type, scope, location, and description.

```bash
quarkus plugin list --installable
```

--------------------------------

### Quarkus Datasource and Flyway Configuration Example

Source: https://quarkus.io/guides/flyway

An example configuration for `application.properties` demonstrating how to set up a PostgreSQL datasource and enable automatic Flyway migrations on application start. It includes basic datasource properties and the `migrate-at-start` setting.

```properties
# configure your datasource
quarkus.datasource.db-kind=postgresql
quarkus.datasource.username=sarah
quarkus.datasource.password=connor
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/mydatabase

# Run Flyway migrations automatically
quarkus.flyway.migrate-at-start=true

# More Flyway configuration options
# quarkus.flyway.baseline-on-migrate=true
# quarkus.flyway.baseline-version=1.0.0
# quarkus.flyway.baseline-description=Initial version
# quarkus.flyway.connect-retries=10
# quarkus.flyway.schemas=TEST_SCHEMA
# quarkus.flyway.table=flyway_quarkus_history
# quarkus.flyway.locations=db/location1,db/location2
# quarkus.flyway.sql-migration-prefix=X
```

--------------------------------

### Install Quarkus CLI with SDKMAN!

Source: https://quarkus.io/guides/cli-tooling

Installs the latest version of the Quarkus CLI using SDKMAN!. Ensure you have a JDK installed. SDKMAN! will manage updates for the Quarkus CLI.

```bash
sdk install quarkus
```

```bash
quarkus --version
```

```bash
sdk upgrade quarkus
```

--------------------------------

### Packaging Quarkus Applications

Source: https://quarkus.io/guides/kotlin

Details the commands for building and packaging Quarkus applications. It covers both standard application packaging and building native executables. Examples are provided for CLI, Maven, and Gradle.

```CLI
quarkus build
```

```Maven
./mvnw install
```

```Gradle
./gradlew build
```

```CLI
quarkus build --native
```

```Maven
./mvnw install -Dnative
```

```Gradle
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Build Quarkus Application (CLI, Maven, Gradle)

Source: https://quarkus.io/guides/getting-started-reactive

Commands to build a Quarkus application using the Quarkus CLI, Maven, and Gradle.

```CLI
quarkus build
```

```Maven
./mvnw install
```

```Gradle
./gradlew build
```

--------------------------------

### Display Quarkus CLI Help

Source: https://quarkus.io/guides/cli-tooling

Shows all available commands and options for the Quarkus CLI. This is useful for understanding the full capabilities of the CLI and how to use specific commands.

```bash
quarkus --help
```

--------------------------------

### Example YAML Configuration (Datasource, Hibernate, OIDC, Custom App)

Source: https://quarkus.io/guides/config-yaml

A comprehensive YAML example showing configurations for datasource, Hibernate ORM, OIDC, and custom application properties.

```yaml
quarkus:
  datasource:
    jdbc:
      url: jdbc:postgresql://localhost:5432/quarkus_test

  hibernate-orm:
    database:
      generation: drop-and-create

  oidc:
    enabled: true
    auth-server-url: http://localhost:8180/auth/realms/quarkus
    client-id: app


app:
  frontend:
    oidc-realm: quarkus
    oidc-app: app
    oidc-server: http://localhost:8180/auth

# With profiles
"%test":
   quarkus:
     oidc:
       enabled: false
     security:
        users:
            file:
              enabled: true
              realm-name: quarkus
              plain-text: true
```

--------------------------------

### Quarkus CLI Help Options

Source: https://quarkus.io/guides/cli-tooling

Displays the available options for creating Quarkus projects and CLI commands using the `--help` flag.

```Shell
quarkus create app --help
```

```Shell
quarkus create cli --help
```

--------------------------------

### List Installed Quarkus CLI Plugins

Source: https://quarkus.io/guides/cli-tooling

Command to list all plugins currently installed in the Quarkus CLI. Shows installed plugins and provides an option to list installable ones.

```bash
quarkus plugin list
```

--------------------------------

### Start Quarkus in Development Mode

Source: https://quarkus.io/guides/reactive-sql-clients

Commands to start the Quarkus application in development mode using Maven, Gradle, or the Quarkus CLI.

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Start Keycloak Server with Docker

Source: https://quarkus.io/guides/security-oidc-bearer-token-authentication-tutorial

This command starts a Keycloak server in development mode using Docker. It sets up administrative credentials and maps the Keycloak port to the host machine. Ensure you have Docker installed and the specified Keycloak version is available.

```docker
docker run --name keycloak -e KC_BOOTSTRAP_ADMIN_USERNAME=admin -e KC_BOOTSTRAP_ADMIN_PASSWORD=admin -p 8180:8080 quay.io/keycloak/keycloak:{keycloak.version} start-dev
```

--------------------------------

### Prometheus Cache Metrics Example

Source: https://quarkus.io/guides/cache

Example output of cache metrics exposed in Prometheus format, including cache size, puts, gets (hits/misses), and evictions for a cache named 'foo'.

```prometheus
# HELP cache_size The number of entries in this cache. This may be an approximation, depending on the type of cache.
# TYPE cache_size gauge
cache_size{cache="foo",} 8.0
# HELP cache_puts_total The number of entries added to the cache
# TYPE cache_puts_total counter
cache_puts_total{cache="foo",} 12.0
# HELP cache_gets_total The number of times cache lookup methods have returned a cached value.
# TYPE cache_gets_total counter
cache_gets_total{cache="foo",result="hit",} 53.0
cache_gets_total{cache="foo",result="miss",} 12.0
# HELP cache_evictions_total cache evictions
# TYPE cache_evictions_total counter
cache_evictions_total{cache="foo",} 4.0
# HELP cache_eviction_weight_total The sum of weights of evicted entries. This total does not include manual invalidations.
# TYPE cache_eviction_weight_total counter
cache_eviction_weight_total{cache="foo",} 540.0
```

--------------------------------

### Run Infinispan Server (Bare Metal)

Source: https://quarkus.io/guides/infinispan-client-reference

Command to start the Infinispan Server from the bare metal distribution.

```Shell
$ ./bin/server.sh
```

--------------------------------

### Build Native Quarkus Application (CLI, Maven, Gradle)

Source: https://quarkus.io/guides/getting-started-reactive

Commands to build a native executable version of a Quarkus application using the Quarkus CLI, Maven, and Gradle.

```CLI
quarkus build --native
```

```Maven
./mvnw install -Dnative
```

```Gradle
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Serve Hello World Template

Source: https://quarkus.io/guides/qute

An example of a simple HTML template for Qute that displays a greeting. Templates in the 'pub' directory are automatically served via HTTP by the Qute Web extension.

```HTML
<h1>Hello {http:param('name', 'Quarkus')}!</h1>
```

--------------------------------

### Build Quarkus Application

Source: https://quarkus.io/guides/websockets-next-tutorial

Commands to build the Quarkus application into an executable JAR file using different build tools. This prepares the application for deployment.

```CLI
quarkus build
```

```Maven
./mvnw install
```

```Gradle
./gradlew build
```

--------------------------------

### Create Quarkus App using CLI (Maven)

Source: https://quarkus.io/guides/getting-started

Creates a new Quarkus application named 'getting-started' with the 'rest' extension using the Quarkus CLI. It then navigates into the project directory.

```Shell
quarkus create app org.acme:getting-started \
    --extension='rest'
cd getting-started
```

--------------------------------

### Run Quarkus Producer Application

Source: https://quarkus.io/guides/pulsar-getting-started

Command to start the Quarkus producer application in development mode using Maven.

```Shell
mvn -f pulsar-quickstart-producer quarkus:dev
```

--------------------------------

### Run Quarkus Processor Application

Source: https://quarkus.io/guides/pulsar-getting-started

Command to start the Quarkus processor application in development mode using Maven.

```Shell
mvn -f pulsar-quickstart-processor quarkus:dev
```

--------------------------------

### Start PostgreSQL Container

Source: https://quarkus.io/guides/reactive-sql-clients

Starts a PostgreSQL database instance using Docker. This command configures the container with necessary environment variables for user, password, and database name, and maps the PostgreSQL port to the host.

```Shell
docker run -it --rm=true --name quarkus_test -e POSTGRES_USER=quarkus_test -e POSTGRES_PASSWORD=quarkus_test -e POSTGRES_DB=quarkus_test -p 5432:5432 postgres:14.1
```

--------------------------------

### Application Properties Configuration

Source: https://quarkus.io/guides/config

Example `application.properties` file for Quarkus, defining greeting message and name properties.

```properties
# Your configuration properties
greeting.message=hello
greeting.name=quarkus
```

--------------------------------

### Display Help and Commands

Source: https://quarkus.io/guides/cli-tooling

Shows the main Quarkus CLI help message, listing available commands including the 'plugin' command and its subcommands.

```bash
quarkus --help
```

--------------------------------

### Verify AWS Lambda Setup

Source: https://quarkus.io/guides/aws-lambda

Execute the `manage.sh` script without parameters to verify your AWS CLI installation, configuration, and the `LAMBDA_ROLE_ARN` environment variable.

```sh
sh target/manage.sh
```

--------------------------------

### Quarkus Qute Template Tag Parsing

Source: https://quarkus.io/guides/qute-reference

Demonstrates how different tag formats are parsed in Quarkus Qute templates. Includes examples of valid expressions, comments, and ignored tags due to invalid starting characters or syntax.

```HTML
<html>
   <body>
   {_foo.bar}   __**(1)**
   {! comment !}__**(2)**
   {  foo}      __**(3)**
   {{foo}}      __**(4)**
   {"foo":true} __**(5)**
   </body>
</html>
```

--------------------------------

### Bootstrap Quarkus Application using CLI

Source: https://quarkus.io/guides/getting-started-dev-services

Creates a new Quarkus application with the 'rest' extension using the Quarkus CLI. It then navigates into the created project directory.

```bash
quarkus create app org.acme:getting-started-dev-services \
    --extension='rest'
cd getting-started-dev-services
```

--------------------------------

### Build Quarkus Applications in JVM Mode

Source: https://quarkus.io/guides/pulsar-getting-started

These Maven commands build the Quarkus producer and processor applications in JVM mode, preparing them for packaging and deployment. Ensure you have Maven installed and are in the correct project directory.

```bash
mvn -f pulsar-quickstart-producer package
mvn -f pulsar-quickstart-processor package
```

--------------------------------

### Setup Quarkus Shell Autocompletion

Source: https://quarkus.io/guides/cli-tooling

Sets up automatic command completion for the Quarkus CLI in Bash and Zsh shells. This command sources the completion script into the current shell session.

```bash
source <(quarkus completion)
```

--------------------------------

### Example Request to Quarkus Application

Source: https://quarkus.io/guides/opentelemetry-tracing

Demonstrates making a simple HTTP GET request to a Quarkus application's '/hello' endpoint using curl. This request is used to generate telemetry data.

```bash
$ curl http://localhost:8080/hello
```

--------------------------------

### Install Quarkus Extension Locally

Source: https://quarkus.io/guides/building-my-first-extension

Installs the 'greeting-extension' into the local Maven repository using the Maven clean install command.

```bash
cd ./greeting-extension
mvn clean install
```

--------------------------------

### Docker Compose for Quarkus Kafka Applications

Source: https://quarkus.io/guides/kafka-getting-started

Defines a Docker Compose setup for running Kafka and Zookeeper, along with Quarkus producer and processor applications. It configures network settings, ports, and environment variables for each service.

```yaml
version: '3.5'

services:

  zookeeper:
    image: quay.io/strimzi/kafka:0.41.0-kafka-3.7.0
    command: [
      "sh", "-c",
      "bin/zookeeper-server-start.sh config/zookeeper.properties"
    ]
    ports:
      - "2181:2181"
    environment:
      LOG_DIR: /tmp/logs
    networks:
      - kafka-quickstart-network

  kafka:
    image: quay.io/strimzi/kafka:0.41.0-kafka-3.7.0
    command: [
      "sh", "-c",
      "bin/kafka-server-start.sh config/server.properties --override listeners=$${KAFKA_LISTENERS} --override advertised.listeners=$${KAFKA_ADVERTISED_LISTENERS} --override zookeeper.connect=$${KAFKA_ZOOKEEPER_CONNECT}"
    ]
    depends_on:
      - zookeeper
    ports:
      - "9092:9092"
    environment:
      LOG_DIR: "/tmp/logs"
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://kafka:9092
      KAFKA_LISTENERS: PLAINTEXT://0.0.0.0:9092
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
    networks:
      - kafka-quickstart-network

  producer:
    image: quarkus-quickstarts/kafka-quickstart-producer:1.0-${QUARKUS_MODE:-jvm}
    build:
      context: producer
      dockerfile: src/main/docker/Dockerfile.${QUARKUS_MODE:-jvm}
    depends_on:
      - kafka
    environment:
      KAFKA_BOOTSTRAP_SERVERS: kafka:9092
    ports:
      - "8080:8080"
    networks:
      - kafka-quickstart-network

  processor:
    image: quarkus-quickstarts/kafka-quickstart-processor:1.0-${QUARKUS_MODE:-jvm}
    build:
      context: processor
      dockerfile: src/main/docker/Dockerfile.${QUARKUS_MODE:-jvm}
    depends_on:
      - kafka
    environment:
      KAFKA_BOOTSTRAP_SERVERS: kafka:9092
    networks:
      - kafka-quickstart-network

networks:
  kafka-quickstart-network:
    name: kafkaquickstart

```

--------------------------------

### Get Quarkus CLI Help

Source: https://quarkus.io/guides/maven-tooling

Displays help information for the Quarkus CLI's 'create app' command, listing available options and their usage.

```bash
quarkus create app --help
```

--------------------------------

### Start Keycloak Server with Docker

Source: https://quarkus.io/guides/security-openid-connect-client

This command starts a Keycloak server instance using Docker. It sets up administrative credentials and maps the Keycloak port to the host machine. Ensure you replace `{keycloak.version}` with a valid Keycloak version.

```bash
docker run --name keycloak -e KC_BOOTSTRAP_ADMIN_USERNAME=admin -e KC_BOOTSTRAP_ADMIN_PASSWORD=admin -p 8180:8080 quay.io/keycloak/keycloak:{keycloak.version} start-dev
```

--------------------------------

### Define gRPC Service and Messages (proto)

Source: https://quarkus.io/guides/grpc-getting-started

This is a protobuf (`.proto`) file defining a simple gRPC service named `Greeter` with a `SayHello` method. It also defines the request (`HelloRequest`) and response (`HelloReply`) messages.

```protobuf
syntax = "proto3";

option java_multiple_files = true;
option java_package = "io.quarkus.example";
option java_outer_classname = "HelloWorldProto";

package helloworld;

// The greeting service definition.
service Greeter {
    // Sends a greeting
    rpc SayHello (HelloRequest) returns (HelloReply) {}
}

// The request message containing the user's name.
message HelloRequest {
    string name = 1;
}

// The response message containing the greetings
message HelloReply {
    string message = 1;
}
```

--------------------------------

### Quarkus Extension Management Help

Source: https://quarkus.io/guides/cli-tooling

Shows the help information for managing Quarkus extensions using the 'quarkus ext' command.

```Shell
quarkus ext --help
```

--------------------------------

### Test Quarkus Native Endpoint

Source: https://quarkus.io/guides/native-reference

Send an HTTP GET request to a Quarkus application's endpoint to test its functionality. This example targets the '/encrypt-decrypt/hellomandrel' endpoint.

```http
curl -w "\n" http://localhost:8080/encrypt-decrypt/hellomandrel
```

--------------------------------

### Quarkus Native Image Build Command Example

Source: https://quarkus.io/guides/native-and-ssl

An example of the native-image command used during Quarkus native executable builds, showing various GraalVM options and configurations, including protocol enablement.

```shell
/opt/graalvm/bin/native-image -J-Djava.util.logging.manager=org.jboss.logmanager.LogManager -J-Dcom.sun.xml.internal.bind.v2.bytecode.ClassTailor.noOptimize=true -H:InitialCollectionPolicy=com.oracle.svm.core.genscavenge.CollectionPolicy$BySpaceAndTime -jar rest-client-1.0.0-SNAPSHOT-runner.jar -J-Djava.util.concurrent.ForkJoinPool.common.parallelism=1 -H:+PrintAnalysisCallTree -H:EnableURLProtocols=http -H:-SpawnIsolates -H:+JNI --no-server -H:-UseServiceLoaderFeature -H:+StackTrace
```

--------------------------------

### Create Quarkus App using Maven Plugin

Source: https://quarkus.io/guides/getting-started

Creates a new Quarkus application named 'getting-started' with the 'rest' extension using the Quarkus Maven plugin. It then navigates into the project directory.

```Shell
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=getting-started \
    -Dextensions='rest'
cd getting-started
```

--------------------------------

### Micrometer Gauge: Monitor Function Result (Java)

Source: https://quarkus.io/guides/telemetry-micrometer

Creates a gauge that calls a function to get its value. This example uses ThreadMXBean to get the peak thread count, with options for base unit, description, and tags.

```Java
Gauge.builder("jvm.threads.peak", threadBean, ThreadMXBean::getPeakThreadCount)
    .baseUnit(BaseUnits.THREADS)
    .description("The peak live thread count...")
    .tags("key", "value")
    .register(registry);
```

--------------------------------

### Quarkus Built-in Map Extensions

Source: https://quarkus.io/guides/qute-reference

Provides examples of built-in template extensions for interacting with maps, including retrieving keys, values, size, checking emptiness, and getting values by key.

```Templating
{#for key in map.keySet}
{#for value in map.values}
{map.size}
{#if map.isEmpty}
{map.get('foo')}
{map.myKey}
{map['my key']}
```

--------------------------------

### Create Quarkus Project with SmallRye GraphQL (CLI)

Source: https://quarkus.io/guides/smallrye-graphql

Creates a new Quarkus application with the `quarkus-smallrye-graphql` extension using the Quarkus CLI. It also shows how to navigate into the project directory. The `--no-code` flag prevents the generation of example code.

```bash
quarkus create app org.acme:microprofile-graphql-quickstart \
    --extension='quarkus-smallrye-graphql' \
    --no-code
cd microprofile-graphql-quickstart
```

--------------------------------

### Add Plugin by Name

Source: https://quarkus.io/guides/cli-tooling

Installs a Quarkus CLI plugin using its name. The plugin must be available in the installable list.

```bash
quarkus plugin add kill
```

--------------------------------

### Send Email in HTTP Endpoint (Imperative)

Source: https://quarkus.io/guides/mailer-reference

Provides an example of using the imperative `Mailer` API within an HTTP GET endpoint to send a simple email.

```java
@GET
@Path("/imperative")
public void sendASimpleEmail() {
    mailer.send(Mail.withText("to@acme.org", "A simple email from quarkus", "This is my body").setFrom("from@acme.org"));
}
```

--------------------------------

### Install Quarkus CLI with Scoop

Source: https://quarkus.io/guides/cli-tooling

Installs the latest version of the Quarkus CLI using Scoop on Windows. Ensure you have a JDK installed. Scoop can also be used to update the Quarkus CLI.

```bash
scoop install quarkus-cli
```

```bash
quarkus --version
```

```bash
scoop update quarkus-cli
```

--------------------------------

### Run Quarkus Application in Development Mode

Source: https://quarkus.io/guides/websockets-next-tutorial

Commands to start the Quarkus application in development mode using different build tools. This allows for live coding and immediate feedback during development.

```CLI
quarkus dev
```

```Maven
./mvnw quarkus:dev
```

```Gradle
./gradlew --console=plain quarkusDev
```

--------------------------------

### Start Quarkus Application with CLI

Source: https://quarkus.io/guides/opentelemetry-metrics

Starts the Quarkus application directly using the Quarkus CLI. This command initiates the application in development mode.

```shell
quarkus dev
```

--------------------------------

### Run Quarkus Application (Native Executable)

Source: https://quarkus.io/guides/getting-started-reactive

Command to run a Quarkus application packaged as a native executable, including datasource configuration for PostgreSQL.

```Bash
./target/getting-started-with-reactive-runner \
  -Dquarkus.datasource.reactive.url=postgresql://localhost/fruits \
  -Dquarkus.datasource.username=quarkus \
  -Dquarkus.datasource.password=quarkus
```

--------------------------------

### Test GraphQL Endpoints with cURL

Source: https://quarkus.io/guides/smallrye-graphql-client

Examples of using cURL to send GET requests to the application's REST endpoints for testing the dynamic and typesafe GraphQL clients.

```Shell
curl -s http://localhost:8080/dynamic # to use the dynamic client
```

```Shell
curl -s http://localhost:8080/typesafe # to use the typesafe client
```

--------------------------------

### Custom QuarkusMain Entry Point (Java)

Source: https://quarkus.io/guides/picocli

Provides an example of creating a custom application entry point by annotating a class with @QuarkusMain and implementing the QuarkusApplication interface. It demonstrates injecting CommandLine.IFactory for command execution.

```java
package com.acme.picocli;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import picocli.CommandLine;

import jakarta.inject.Inject;

@QuarkusMain
@CommandLine.Command(name = "demo", mixinStandardHelpOptions = true)
public class ExampleApp implements Runnable, QuarkusApplication {
    @Inject
    CommandLine.IFactory factory;

    @Override
    public void run() {
        // business logic
    }

    @Override
    public int run(String... args) throws Exception {
        return new CommandLine(this, factory).execute(args);
    }
}
```

--------------------------------

### Clone Quarkus Quickstarts Repository

Source: https://quarkus.io/guides/stork-kubernetes

This command clones the official Quarkus quickstarts repository from GitHub, which contains the solution for using Stork with Kubernetes.

```bash
git clone https://github.com/quarkusio/quarkus-quickstarts.git
```

--------------------------------

### Run Native Executable

Source: https://quarkus.io/guides/stork

Starts the compiled native executable of the Quarkus application.

```bash
./target/stork-getting-started-1.0.0-SNAPSHOT-runner
```

--------------------------------

### Start Quarkus Application with Gradle

Source: https://quarkus.io/guides/opentelemetry-metrics

Starts the Quarkus application using the Gradle wrapper. This command runs the application in development mode.

```shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Develop and Build Quarkus Applications with Gradle

Source: https://quarkus.io/guides/index

This guide covers the process of developing and building Quarkus applications using Gradle. It provides instructions on setting up a Quarkus project with Gradle and managing dependencies and build tasks.

```Gradle
Develop and build your Quarkus application with Gradle
```

--------------------------------

### Start PostgreSQL Server using Docker

Source: https://quarkus.io/guides/security-getting-started-tutorial

This command starts a PostgreSQL server instance in a Docker container. It maps the default PostgreSQL port (5432) to the host and sets up the database with a specific user, password, and database name.

```shell
docker run --rm=true --name security-getting-started -e POSTGRES_USER=quarkus \
           -e POSTGRES_PASSWORD=quarkus -e POSTGRES_DB=quarkus \
           -p 5432:5432 postgres:17
```

--------------------------------

### Initialize Database with SQL

Source: https://quarkus.io/guides/getting-started-dev-services

This snippet shows how to create an `import.sql` file to populate your database with initial data when the application starts in development mode. It uses SQL INSERT statements to add records to the Greeting table.

```SQL
INSERT INTO Greeting(id, name)
VALUES (nextval('Greeting_SEQ'), 'Alice');
INSERT INTO Greeting(id, name)
VALUES (nextval('Greeting_SEQ'), 'Bob');
```

--------------------------------

### Explore Quarkus Dev Mode and Test Hello Endpoint

Source: https://quarkus.io/guides/doc-create-tutorial

Starts Quarkus in development mode and tests the '/hello' endpoint using curl. It demonstrates how to invoke the endpoint with and without parameters.

```shell
$ curl -w "\n" http://localhost:8080/hello
Hello, World!
```

```shell
$ curl localhost:8080/hello -d '{"name": "bananas"}'
Hello, bananas!
```

--------------------------------

### Configure Scheduler Start Mode

Source: https://quarkus.io/guides/scheduler

Defines how the scheduler starts. Options include 'normal' (starts only if scheduled methods exist), 'forced' (starts regardless), and 'halted' (starts but waits for resume).

```properties
quarkus.scheduler.start-mode=normal
```

--------------------------------

### Verify Maven Java Version

Source: https://quarkus.io/guides/getting-started-reactive

This command verifies the Java Development Kit (JDK) version that Apache Maven is configured to use. It's crucial for ensuring that your build environment is set up correctly, especially when multiple JDKs are installed.

```Shell
mvn --version
```

--------------------------------

### Quickstarts Archive URL Variable

Source: https://quarkus.io/guides/doc-reference

This variable points to the URL for downloading the main source code archive of the Quarkus quickstarts, useful for offline access to example projects.

```text
{quickstarts-archive-url}
```

--------------------------------

### Quickstarts Git Clone URL Variable

Source: https://quarkus.io/guides/doc-reference

This variable provides the URL for cloning the Quarkus quickstarts repository using Git, enabling users to download and run example applications.

```text
{quickstarts-clone-url}
```

--------------------------------

### Java Interface Method for Multipart Response

Source: https://quarkus.io/guides/rest-client

An example of a Quarkus REST Client interface method designed to receive a multipart response. The method is annotated with @GET, @Produces(MediaType.MULTIPART_FORM_DATA), and @Path, returning a custom DTO.

```Java
@GET
    @Produces(MediaType.MULTIPART_FORM_DATA)
    @Path("/get-file")
    FormDto dataReceiveMultipart();
```

--------------------------------

### Run Quarkus Application (JAR)

Source: https://quarkus.io/guides/getting-started-reactive

Command to run a Quarkus application packaged as a JAR, including datasource configuration for PostgreSQL.

```Bash
java \
   -Dquarkus.datasource.reactive.url=postgresql://localhost/fruits \
   -Dquarkus.datasource.username=quarkus \
   -Dquarkus.datasource.password=quarkus \
   -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Create Basic Jakarta REST Resource

Source: https://quarkus.io/guides/security-oauth2

This snippet shows the creation of a simple Jakarta RESTful Web Services resource with a GET endpoint that returns plain text. It serves as a starting point before adding security features.

```Java
package org.acme.security.oauth2;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/secured")
public class TokenSecuredResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "hello";
    }
}
```

--------------------------------

### Example Native Image Agent Configuration Output

Source: https://quarkus.io/guides/native-reference

This example shows the content of a `reflect-config.json` file generated by the native image agent. It details the reflection configuration, including class names and methods required for native image creation.

```JSON
[
...
{
  "name":"org.acme.Alice",
  "methods":[{"name":"<init>","parameterTypes":[] }, {"name":"sayMyName","parameterTypes":[] }]
},
{
  "name":"org.acme.Bob"
},
...
]
```

--------------------------------

### Create a New Quarkus Project

Source: https://quarkus.io/guides/cli-tooling

Generates a new Quarkus project with default settings. The command applies various codestarts for Java, Maven, Quarkus core, configuration properties, Dockerfiles, Maven wrapper, and a REST Easy codestart.

```bash
quarkus create
----------- 

applying codestarts...
📚  java
🔨  maven
📦  quarkus
📝  config-properties
🔧  dockerfiles
🔧  maven-wrapper
🚀  resteasy-codestart

----------- 
[SUCCESS] ✅ quarkus project has been successfully generated in:
--> /<output-dir>/code-with-quarkus
```

--------------------------------

### Install Quarkus CLI with JBang

Source: https://quarkus.io/guides/cli-tooling

Installs the latest snapshot of the Quarkus CLI using JBang. Ensure you have a JBang version of v0.56.0 or later. After installation, the `quarkus` command will be available in your PATH.

```bash
jbang app install --force --name qss ~/.m2/repository/io/quarkus/quarkus-cli/999-SNAPSHOT/quarkus-cli-999-SNAPSHOT-runner.jar
```

```bash
quarkus --version
```

--------------------------------

### Create Quarkus App with WebSockets Next (CLI)

Source: https://quarkus.io/guides/websockets-next-tutorial

Creates a new Quarkus application using the Quarkus CLI, including the 'websockets-next' extension and skipping initial code generation. It then navigates into the project directory.

```bash
quarkus create app org.acme:websockets-next-quickstart \
    --extension='websockets-next' \
    --no-code
cd websockets-next-quickstart
```

--------------------------------

### Build and Package Quarkus Kafka Processor for Native

Source: https://quarkus.io/guides/kafka-getting-started

Compiles the Quarkus Kafka processor application as a native executable using Maven. It includes options to build within a container for consistency.

```bash
mvn -f processor package -Dnative -Dquarkus.native.container-build=true
```

--------------------------------

### Start Quarkus Application with Maven

Source: https://quarkus.io/guides/opentelemetry-metrics

Starts the Quarkus application using the Maven wrapper. This command is used to run the application in development mode.

```shell
./mvnw quarkus:dev
```

--------------------------------

### Create Quarkus App with LDAP and REST Extensions (CLI)

Source: https://quarkus.io/guides/security-ldap

Creates a new Quarkus application using the Quarkus CLI, including the 'elytron-security-ldap' and 'rest' extensions. The '--no-code' flag prevents the generation of example code, focusing on project setup.

```bash
quarkus create app org.acme:security-ldap-quickstart \
    --extension='elytron-security-ldap,rest' \
    --no-code
cd security-ldap-quickstart
```

--------------------------------

### Install Quarkus CLI with Chocolatey

Source: https://quarkus.io/guides/cli-tooling

Installs the latest version of the Quarkus CLI using Chocolatey on Windows. Ensure you have a JDK installed. Chocolatey can also be used to upgrade the Quarkus CLI.

```bash
choco install quarkus
```

```bash
quarkus --version
```

```bash
choco upgrade quarkus
```

--------------------------------

### Start Neo4j Docker Container

Source: https://quarkus.io/guides/native-reference

Starts a Neo4j Docker container for importing call tree reports. Requires setting the NEO_PASS environment variable for authentication.

```bash
export NEO_PASS=...
docker run \
    --detach \
    --rm \
    --name testneo4j \
    -p7474:7474 -p7687:7687 \
    --env NEO4J_AUTH=neo4j/${NEO_PASS} \
    neo4j:latest
```

--------------------------------

### Run Quarkus Application in Dev Mode

Source: https://quarkus.io/guides/security-getting-started-tutorial

Commands to start a Quarkus application in development mode. This mode enables features like live coding and hot deployment, and automatically starts Dev Services for PostgreSQL if configured.

```cli
quarkus dev
```

```maven
./mvnw quarkus:dev
```

```gradle
./gradlew --console=plain quarkusDev
```

--------------------------------

### Starting Docker Compose Containers

Source: https://quarkus.io/guides/kafka-schema-registry-avro

Command to start the Kafka broker and Apicurio Registry containers defined in the docker-compose.yaml file.

```bash
docker-compose up
```

--------------------------------

### Run Quarkus Application (Gradle)

Source: https://quarkus.io/guides/resteasy-client-multipart

Command to start the Quarkus application in development mode using Gradle.

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Quarkus Integration Test with RestAssured

Source: https://quarkus.io/guides/security-getting-started-tutorial

An example integration test class for a Quarkus application using RestAssured. It demonstrates testing various API endpoints, including public, admin, and user-specific routes, with different authentication scenarios.

```java
package org.acme.security.jpa;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.core.Is.is;

import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class JpaSecurityRealmTest {

    @Test
    void shouldAccessPublicWhenAnonymous() {
        get("/api/public")
                .then()
                .statusCode(HttpStatus.SC_OK);

    }

    @Test
    void shouldNotAccessAdminWhenAnonymous() {
        get("/api/admin")
                .then()
                .statusCode(HttpStatus.SC_UNAUTHORIZED);

    }

    @Test
    void shouldAccessAdminWhenAdminAuthenticated() {
        given()
                .auth().preemptive().basic("admin", "admin")
                .when()
                .get("/api/admin")
                .then()
                .statusCode(HttpStatus.SC_OK);

    }

    @Test
    void shouldNotAccessUserWhenAdminAuthenticated() {
        given()
                .auth().preemptive().basic("admin", "admin")
                .when()
                .get("/api/users/me")
                .then()
                .statusCode(HttpStatus.SC_FORBIDDEN);
    }

    @Test
    void shouldAccessUserAndGetIdentityWhenUserAuthenticated() {
        given()
                .auth().preemptive().basic("user", "user")
                .when()
                .get("/api/users/me")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(is("user"));
    }
}
```

--------------------------------

### Quarkus Live Reload with Kotlin

Source: https://quarkus.io/guides/kotlin

Demonstrates how to enable and use live reload for Kotlin code in Quarkus applications. This allows developers to see code changes reflected immediately without restarting the application. It shows the command to start Quarkus in development mode and an example of updating a Kotlin resource file.

```CLI
quarkus dev
```

```Maven
./mvnw quarkus:dev
```

```Gradle
./gradlew --console=plain quarkusDev
```

```Kotlin
fun hello() = Greeting("hi")
```

--------------------------------

### Install Quarkus CLI with Homebrew

Source: https://quarkus.io/guides/cli-tooling

Installs the latest version of the Quarkus CLI using Homebrew on macOS or Linux. Ensure you have a JDK installed. Homebrew will also be used for updating the CLI.

```bash
brew install quarkusio/tap/quarkus
```

```bash
quarkus --version
```

```bash
brew update
brew upgrade quarkus
```

--------------------------------

### Quickstarts Base GitHub URL Variable

Source: https://quarkus.io/guides/doc-reference

This variable defines the common base URL prefix for the Quarkus quickstarts GitHub repository, simplifying access to example projects.

```text
{quickstarts-base-url}
```

--------------------------------

### Quarkus Messaging with AMQP 1.0

Source: https://quarkus.io/guides/index

Demonstrates how a Quarkus application can utilize Quarkus Messaging to interact with AMQP 1.0. This guide covers the setup and usage of AMQP 1.0 messaging.

```Java
/*
 * This is a placeholder for Quarkus Messaging with AMQP 1.0 code.
 * Requires 'quarkus-qpid-jms' extension.
 */
// import jakarta.enterprise.context.ApplicationScoped;
// import jakarta.inject.Inject;
// import io.smallrye.mutiny.Uni;
// import org.eclipse.microprofile.reactive.messaging.Channel;
//
// @ApplicationScoped
// public class AmqpProducer {
//
//     @Inject
//     @Channel("my-amqp-topic")
//     Emitter<String> emitter;
//
//     public Uni<Void> send(String message) {
//         return emitter.send(message);
//     }
// }

```

--------------------------------

### Start Quarkus Application with Gradle

Source: https://quarkus.io/guides/opentelemetry-tracing

Command to start a Quarkus application in development mode using Gradle. It supports setting JVM arguments for OpenTelemetry configuration.

```bash
./gradlew --console=plain quarkusDev
```

```bash
./gradlew --console=plain quarkusDev -Djvm.args="-Dquarkus.otel.exporter.otlp.traces.endpoint=http://localhost:4317"
```

--------------------------------

### Start Quarkus Dev Mode

Source: https://quarkus.io/guides/aws-lambda

Starts the Quarkus development environment, which includes a mock AWS Lambda event server for local testing.

```shell
quarkus dev
```

```shell
./mvnw quarkus:dev
```

```shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Docker Compose for Pulsar Development Cluster

Source: https://quarkus.io/guides/pulsar-getting-started

This Docker Compose configuration sets up a standalone Pulsar broker and two Quarkus applications (producer and processor) for development. It defines services, images, commands, ports, health checks, environment variables, and networks required for the Pulsar quickstart.

```yaml
version: '3.8'

services:

  pulsar:
    image: apachepulsar/pulsar:3.2.4
    command: [
      "sh", "-c",
      "bin/apply-config-from-env.py conf/standalone.conf && bin/pulsar standalone -nfw -nss"
    ]

    ports:
      - "6650:6650"
      - "8080:8080"
    tmpfs:
      - "/pulsar/data"
    healthcheck:
      test: curl --fail http://localhost:8080/admin/v2/clusters || exit 1
      interval: 10s
      timeout: 10s
      retries: 5
      start_period: 5s
    environment:
      PULSAR_PREFIX_advertisedListeners: internal:pulsar://localhost:6650,external:pulsar://pulsar:6650
      PULSAR_PREFIX_transactionCoordinatorEnabled: true
      PULSAR_PREFIX_systemTopicEnabled: true
    networks:
      - pulsar-quickstart-network

  producer:
    image: quarkus-quickstarts/pulsar-quickstart-producer:1.0-${QUARKUS_MODE:-jvm}
    depends_on:
      pulsar:
        condition: service_healthy
    build:
      context: pulsar-quickstart-producer
      dockerfile: src/main/docker/Dockerfile.${QUARKUS_MODE:-jvm}
    deploy:
      restart_policy:
        condition: on-failure
    environment:
      PULSAR_CLIENT_SERVICE_URL: pulsar://pulsar:6650
    ports:
      - "8082:8080"
    networks:
      - pulsar-quickstart-network

  processor:
    image: quarkus-quickstarts/pulsar-quickstart-processor:1.0-${QUARKUS_MODE:-jvm}
    depends_on:
      pulsar:
        condition: service_healthy
    build:
      context: pulsar-quickstart-processor
      dockerfile: src/main/docker/Dockerfile.${QUARKUS_MODE:-jvm}
    deploy:
      restart_policy:
        condition: on-failure
    environment:
      QUARKUS_HTTP_PORT: 8082
      PULSAR_CLIENT_SERVICE_URL: pulsar://pulsar:6650
    ports:
      - "8083:8080"
    networks:
      - pulsar-quickstart-network

networks:
  pulsar-quickstart-network:
    name: pulsar-quickstart

```

--------------------------------

### Build and Package Quarkus Kafka Producer for Native

Source: https://quarkus.io/guides/kafka-getting-started

Compiles the Quarkus Kafka producer application as a native executable using Maven. It includes options to build within a container for consistency.

```bash
mvn -f producer package -Dnative -Dquarkus.native.container-build=true
```

--------------------------------

### Create Custom JFR Configuration File

Source: https://quarkus.io/guides/jfr

Use the JFR CLI to create a custom JFC configuration file. This example enables REST Start and REST End events, which are not recorded by default, and outputs the configuration to 'custom-rest.jfc'.

```shell
jfr configure --input default.jfc +quarkus.RestStart#enabled=true +quarkus.RestEnd#enabled=true --output custom-rest.jfc
```

--------------------------------

### Simple Picocli Command in Quarkus

Source: https://quarkus.io/guides/picocli

Example of a basic Picocli command integrated with Quarkus, demonstrating a single command entry point and a simple greeting service.

```java
package com.acme.picocli;

import picocli.CommandLine;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@CommandLine.Command __**(1)**
public class HelloCommand implements Runnable {

    @CommandLine.Option(names = {"-n", "--name"}, description = "Who will we greet?", defaultValue = "World")
    String name;

    private final GreetingService greetingService;

    public HelloCommand(GreetingService greetingService) { __**(2)**
        this.greetingService = greetingService;
    }

    @Override
    public void run() {
        greetingService.sayHello(name);
    }
}

@Dependent
class GreetingService {
    void sayHello(String name) {
        System.out.println("Hello " + name + "!");
    }
}
```

--------------------------------

### Create Quarkus Project with Extensions

Source: https://quarkus.io/guides/doc-create-tutorial

This snippet shows the command to create a new Quarkus project, specifying the artifact ID and required extensions. It's a foundational step for starting a new Quarkus application.

```asciidoc
:sectnums:
:sectnumlevels: 3
== Create a new project

Create a new project with the following command:

:create-app-artifact-id: acme-quickstart
:create-app-extensions: acme
include::{includes}/devtools/create-app.adoc[]
```

--------------------------------

### Configure Path and Method Matching for Permissions

Source: https://quarkus.io/guides/security-authorize-web-endpoints-reference

This configuration example shows how to define permission sets in `application.properties` that match specific paths and HTTP methods. It allows GET and HEAD requests for paths starting with '/public', '/css', '/js', and the exact path '/robots.txt'.

```Properties
quarkus.http.auth.permission.permit1.paths=/public*,/css/*,/js/*,/robots.txt
quarkus.http.auth.permission.permit1.policy=permit
quarkus.http.auth.permission.permit1.methods=GET,HEAD
```

--------------------------------

### Build Native Executable for Quarkus Application

Source: https://quarkus.io/guides/websockets-next-tutorial

Commands to build a native executable for the Quarkus application using different build tools. Native executables offer faster startup times and lower memory consumption.

```CLI
quarkus build --native
```

```Maven
./mvnw install -Dnative
```

```Gradle
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Example YAML Configuration (Datasource and REST Client)

Source: https://quarkus.io/guides/config-yaml

This YAML snippet demonstrates how to configure a datasource and a REST client in Quarkus.

```yaml
# YAML supports comments
quarkus:
  datasource:
    db-kind: postgresql
    jdbc:
      url: jdbc:postgresql://localhost:5432/some-database

# REST Client configuration property
quarkus:
  rest-client:
    org.acme.rest.client.ExtensionsService:
      url: https://stage.code.quarkus.io/api
```

--------------------------------

### Add Plugin by Maven Coordinates

Source: https://quarkus.io/guides/cli-tooling

Installs a Quarkus CLI plugin using its Maven coordinates. This allows installing plugins that are executable JARs or Java files.

```bash
quarkus plugin add io.quarkiverse.authzed:quarkus-authzed-cli:runner:jar:0.2.0 -d "Authzed CLI"
```

--------------------------------

### Start Consul

Source: https://quarkus.io/guides/stork

Starts a Consul agent in development mode with UI enabled, exposing necessary ports. This is a prerequisite for running the Quarkus application.

```bash
docker run --rm --name consul -p 8500:8500 -p 8501:8501 consul:1.7 agent -dev -ui -client=0.0.0.0 -bind=0.0.0.0 --https-port=8501
```

--------------------------------

### Quarkus Messaging with RabbitMQ

Source: https://quarkus.io/guides/index

Demonstrates how a Quarkus application can utilize Quarkus Messaging to interact with RabbitMQ. This guide covers the setup and usage of RabbitMQ messaging.

```Java
/*
 * This is a placeholder for Quarkus Messaging with RabbitMQ code.
 * Requires 'quarkus-qpid-jms' extension.
 */
// import jakarta.enterprise.context.ApplicationScoped;
// import jakarta.inject.Inject;
// import io.smallrye.mutiny.Uni;
// import org.eclipse.microprofile.reactive.messaging.Channel;
// import org.eclipse.microprofile.reactive.messaging.Emitter;
//
// @ApplicationScoped
// public class RabbitMqProducer {
//
//     @Inject
//     @Channel("my-rabbitmq-queue")
//     Emitter<String> rabbitEmitter;
//
//     public Uni<Void> send(String message) {
//         return rabbitEmitter.send(message);
//     }
// }

```

--------------------------------

### Build and Install Quarkus Extension

Source: https://quarkus.io/guides/building-my-first-extension

This command executes the Maven clean and install lifecycle phases. It compiles the extension, runs tests, and installs the artifact into the local Maven repository, making it available for other projects.

```Bash
$ mvn clean install
```

--------------------------------

### Run Quarkus Application (Maven)

Source: https://quarkus.io/guides/resteasy-client-multipart

Command to start the Quarkus application in development mode using Maven.

```Shell
./mvnw quarkus:dev
```

--------------------------------

### List Quarkus Extensions

Source: https://quarkus.io/guides/cli-tooling

Lists available Quarkus extensions. The output format can be controlled using options like --name, --concise, --full, --origins, and --support-scope.

```Shell
quarkus ext ls
```

--------------------------------

### Control Infinispan Client Start

Source: https://quarkus.io/guides/infinispan-client-reference

Determines whether the Infinispan client starts automatically and connects to the server. If set to false, manual startup is required. Default is 'true'.

```properties
quarkus.infinispan-client.start-client=true
```

--------------------------------

### Validate AWS Configuration

Source: https://quarkus.io/guides/funqy-aws-lambda

Execute the manage.sh script without parameters to validate your AWS CLI setup, including installed AWS CLI, configured access keys, and the LAMBDA_ROLE_ARN environment variable. This will display a usage statement if the configuration is correct.

```sh
sh target/manage.sh
```

--------------------------------

### GraphQL Query Example

Source: https://quarkus.io/guides/smallrye-graphql-client

An example GraphQL query to fetch Star Wars films and their associated planets.

```graphql
{
  allFilms {
    films {
      title
      planetConnection {
        planets {
          name
        }
      }
    }
  }
}
```

--------------------------------

### Run Quarkus Applications in Native Mode

Source: https://quarkus.io/guides/pulsar-getting-started

This command sequence sets the QUARKUS_MODE environment variable to 'native' and then starts the Docker Compose services. The `--build` flag ensures that any necessary Docker images are built before the containers are started.

```bash
export QUARKUS_MODE=native
docker-compose up --build
```

--------------------------------

### Configure Quarkus Scheduler Start Mode

Source: https://quarkus.io/guides/scheduler-reference

Defines the start mode for the Quarkus scheduler. Options include 'normal' (starts only if scheduled methods are found), 'forced' (always starts), and 'halted' (starts but waits for resume). The default is 'normal'.

```properties
quarkus.scheduler.start-mode=normal
```

--------------------------------

### Quarkus Explicit Architecture Setting

Source: https://quarkus.io/guides/native-reference

This example shows how to explicitly set the target architecture for Quarkus native compilation using the `quarkus.native.additional-build-args` property, specifying `-march=x86-64-v2` as an example for AMD64 hosts.

```properties
quarkus.native.additional-build-args=-march=x86-64-v2
```

--------------------------------

### Build and Run Quarkus Docker Image

Source: https://quarkus.io/guides/building-native-image

These commands demonstrate how to build a Docker image using a specified Dockerfile and then run the container. The first command builds the image with the tag `quarkus-quickstart/getting-started`, referencing `src/main/docker/Dockerfile.native-micro`. The second command runs the container, mapping port 8080.

```bash
docker build -f src/main/docker/Dockerfile.native-micro -t quarkus-quickstart/getting-started .
```

```bash
docker run -i --rm -p 8080:8080 quarkus-quickstart/getting-started
```

--------------------------------

### Create Quarkus Project (CLI)

Source: https://quarkus.io/guides/native-reference

Creates a new Quarkus application using the Quarkus CLI with specified extensions for REST and Docker container image. It also includes instructions for navigating into the project directory.

```bash
quarkus create app org.acme:debugging-native \
    --extension='rest,container-image-docker'
cd debugging-native
```

--------------------------------

### Start PostgreSQL with Docker

Source: https://quarkus.io/guides/hibernate-orm

A Docker command to start a PostgreSQL server instance. It sets up user, password, and database name, and maps the default PostgreSQL port.

```shell
docker run --rm=true --name postgres-quarkus-hibernate -e POSTGRES_USER=hibernate \
           -e POSTGRES_PASSWORD=hibernate -e POSTGRES_DB=hibernate_db \
           -p 5432:5432 postgres:14.1
```

--------------------------------

### Define a Panache Repository in Kotlin

Source: https://quarkus.io/guides/hibernate-orm-panache-kotlin

Implement the PanacheRepository interface to get active record-like methods injected into your repository. This example shows a PersonRepository with methods to find by name, find alive persons, and delete persons named 'Stef'.

```Kotlin
@ApplicationScoped
class PersonRepository: PanacheRepository<Person> {
     fun findByName(name: String) = find("name", name).firstResult()
     fun findAlive() = list("status", Status.Alive)
     fun deleteStefs() = delete("name", "Stef")
}
```

--------------------------------

### Quickstarts Tree Source URL Variable

Source: https://quarkus.io/guides/doc-reference

This variable points to the URL for viewing the directory structure of the Quarkus quickstarts source code on GitHub, aiding in the navigation of example project files.

```text
{quickstarts-tree-url}
```

--------------------------------

### Example JSON Object Response

Source: https://quarkus.io/guides/vertx-reference

This is an example of the JSON output returned by the /hello/{name}/object endpoint.

```json
{"Hello":"Quarkus"}
```

--------------------------------

### Package Quarkus Application (CLI)

Source: https://quarkus.io/guides/stork

Builds the Quarkus application using the Quarkus CLI.

```bash
quarkus build
```

--------------------------------

### Remove Plugin

Source: https://quarkus.io/guides/cli-tooling

Removes a previously installed Quarkus CLI plugin by its name.

```bash
quarkus plugin remove kill
```

--------------------------------

### Get All Fruits (Reactive)

Source: https://quarkus.io/guides/getting-started-reactive

Retrieves all fruits from the database asynchronously. It uses Quarkus Panache and returns a Uni<List<Fruit>>.

```Java
@GET
public Uni<List<Fruit>> get() {
    return Fruit.listAll(Sort.by("name"));
}
```

--------------------------------

### Example JSON Array Response

Source: https://quarkus.io/guides/vertx-reference

This is an example of the JSON output returned by the /hello/{name}/array endpoint.

```json
["Hello","Quarkus"]
```

--------------------------------

### Create Quarkus Project with SmallRye GraphQL (Maven)

Source: https://quarkus.io/guides/smallrye-graphql

Creates a new Quarkus application with the `quarkus-smallrye-graphql` extension using the Maven command-line. It specifies the group ID, artifact ID, and the extension to include. The `-DnoCode` flag prevents the generation of example code. It also shows how to navigate into the project directory.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=microprofile-graphql-quickstart \
    -Dextensions='quarkus-smallrye-graphql' \
    -DnoCode
cd microprofile-graphql-quickstart
```

--------------------------------

### Install Quarkus CLI with JBang on Linux/macOS/Windows (Bash)

Source: https://quarkus.io/guides/cli-tooling

Installs the Quarkus CLI using JBang on Linux, macOS, and Windows systems with a bash-compatible shell. It first adds trust for the Quarkus CLI repository and then installs the latest version of the Quarkus CLI application.

```shell
curl -Ls https://sh.jbang.dev | bash -s - trust add https://repo1.maven.org/maven2/io/quarkus/quarkus-cli/
curl -Ls https://sh.jbang.dev | bash -s - app install --fresh --force quarkus@quarkusio
```

--------------------------------

### Add WebSockets Next Extension (CLI)

Source: https://quarkus.io/guides/websockets-next-tutorial

Adds the 'websockets-next' extension to an existing Quarkus project using the Quarkus CLI.

```bash
quarkus extension add websockets-next
```

--------------------------------

### Install Quarkus CLI with JBang on Windows (PowerShell)

Source: https://quarkus.io/guides/cli-tooling

Installs the Quarkus CLI using JBang on Windows via PowerShell. This command sequence adds trust for the Quarkus CLI repository and then installs the latest Quarkus CLI application.

```powershell
iex "& { $(iwr https://ps.jbang.dev) } trust add https://repo1.maven.org/maven2/io/quarkus/quarkus-cli/"
iex "& { $(iwr https://ps.jbang.dev) } app install --fresh --force quarkus@quarkusio"
```

--------------------------------

### Start Quarkus Application in Dev Mode

Source: https://quarkus.io/guides/security-ldap

Demonstrates how to start a Quarkus application in development mode using different build tools. This is essential for iterative development and testing.

```Maven
./mvnw quarkus:dev
```

```Gradle
./gradlew --console=plain quarkusDev
```

```CLI
quarkus dev
```

--------------------------------

### Create Quarkus Project with GraphQL Client (CLI)

Source: https://quarkus.io/guides/smallrye-graphql-client

Creates a new Quarkus application with `rest-jsonb` and `graphql-client` extensions using the Quarkus CLI. The `--no-code` flag prevents the generation of example code.

```bash
quarkus create app org.acme:microprofile-graphql-client-quickstart \
    --extension='rest-jsonb,graphql-client' \
    --no-code
cd microprofile-graphql-client-quickstart
```

--------------------------------

### Create Quarkus Project with Maven

Source: https://quarkus.io/guides/security-openid-connect-client

Creates a new Quarkus application project using Maven with specified extensions. The `--no-code` flag prevents the generation of example code.

```bash
quarkus create app org.acme:security-openid-connect-client-quickstart \
    --extension='oidc,rest-client-oidc-filter,rest-client-oidc-token-propagation,rest' \
    --no-code
cd security-openid-connect-client-quickstart
```

--------------------------------

### Quarkus Messaging with Apache Kafka

Source: https://quarkus.io/guides/index

Demonstrates how a Quarkus application can utilize Quarkus Messaging to interact with Apache Kafka. This guide covers the setup and usage of Kafka messaging.

```Java
/*
 * This is a placeholder for Quarkus Messaging with Apache Kafka code.
 * Requires 'quarkus-smallrye-reactive-messaging-kafka' extension.
 */
// import jakarta.enterprise.context.ApplicationScoped;
// import jakarta.inject.Inject;
// import io.smallrye.mutiny.Uni;
// import org.eclipse.microprofile.reactive.messaging.Channel;
// import org.eclipse.microprofile.reactive.messaging.Emitter;
//
// @ApplicationScoped
// public class KafkaProducer {
//
//     @Inject
//     @Channel("my-kafka-topic")
//     Emitter<String> kafkaEmitter;
//
//     public Uni<Void> send(String message) {
//         return kafkaEmitter.send(message);
//     }
// }

```

--------------------------------

### Configure Incoming Pulsar Topic

Source: https://quarkus.io/guides/pulsar-getting-started

Configures the incoming 'quote-requests' topic for a Pulsar channel, setting the subscription to start from the earliest message.

```properties
mp.messaging.incoming.requests.topic=quote-requests
mp.messaging.incoming.requests.subscriptionInitialPosition=Earliest
```

--------------------------------

### Build Native Executable with Info

Source: https://quarkus.io/guides/native-reference

Builds the native executable with additional native-image build arguments to include compilation-target information.

```bash
./mvnw package -DskipTests -Dnative \
    -Dquarkus.native.additional-build-args=--native-image-info
```

--------------------------------

### Test Reactive REST API - Get Fruits (Shell)

Source: https://quarkus.io/guides/cassandra

Uses curl to send a GET request to the reactive fruits endpoint to retrieve all fruits. This command interacts with the reactive REST API created in the guide.

```Shell
curl -X GET http://localhost:8080/reactive-fruits
```

--------------------------------

### Build Quarkus Application with Maven (Install)

Source: https://quarkus.io/guides/resteasy-client

This command builds the Quarkus application using Maven and installs the artifact into the local Maven repository. It's a common step before packaging or deploying.

```bash
./mvnw install
```

--------------------------------

### Start Quarkus Development Mode

Source: https://quarkus.io/guides/mongodb

These commands initiate the Quarkus development server using different build tools. 'quarkus dev' is for the Quarkus CLI, './mvnw quarkus:dev' uses Maven, and './gradlew --console=plain quarkusDev' uses Gradle. These commands allow for live reloading and easy testing during development.

```shell
quarkus dev
```

```shell
./mvnw quarkus:dev
```

```shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Start JFR Recording at Runtime

Source: https://quarkus.io/guides/native-reference

This snippet demonstrates how to start a Java Flight Recorder (JFR) recording when running a compiled Quarkus native executable.

```Shell
./target/debugging-native-1.0.0-SNAPSHOT-runner \
    -XX:+FlightRecorder \
    -XX:StartFlightRecording="filename=recording.jfr"
```

--------------------------------

### Persistence Provider Set Up

Source: https://quarkus.io/guides/all-builditems

Indicates that the Hibernate ORM persistence units have been started.

```Java
io.quarkus.hibernate.orm.deployment.PersistenceProviderSetUpBuildItem
```

--------------------------------

### Create Quarkus Project with Kubernetes and Jib (Maven)

Source: https://quarkus.io/guides/deploying-to-kubernetes

Creates a new Quarkus project with REST, Kubernetes, and Jib extensions using Maven. It also shows how to navigate into the project directory. Includes notes for Windows users on parameter formatting.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=kubernetes-quickstart \
    -Dextensions='rest,kubernetes,jib'
cd kubernetes-quickstart
```

--------------------------------

### Simple Text Template

Source: https://quarkus.io/guides/qute

A basic text template example for Qute, demonstrating how to use data expressions to insert dynamic values during rendering.

```Text
Hello {name}!
```

--------------------------------

### Create Quarkus App with WebSockets Next (Maven)

Source: https://quarkus.io/guides/websockets-next-tutorial

Creates a new Quarkus application using the Maven Quarkus plugin, including the 'websockets-next' extension and skipping initial code generation. It then navigates into the project directory.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=websockets-next-quickstart \
    -Dextensions='websockets-next' \
    -DnoCode
cd websockets-next-quickstart
```

--------------------------------

### Run Quarkus Application (CLI)

Source: https://quarkus.io/guides/resteasy-client-multipart

Command to start the Quarkus application in development mode using the Quarkus CLI.

```Shell
quarkus dev
```

--------------------------------

### Create Quarkus Producer with Pulsar (CLI)

Source: https://quarkus.io/guides/pulsar-getting-started

Creates a new Quarkus project for a Pulsar producer using the Quarkus CLI. It includes extensions for REST Jackson and messaging-pulsar, and skips code generation.

```Shell
quarkus create app org.acme:pulsar-quickstart-producer \
    --extension='rest-jackson,messaging-pulsar' \
    --no-code
```

--------------------------------

### Add WebSockets Next Extension (Gradle)

Source: https://quarkus.io/guides/websockets-next-tutorial

Adds the 'websockets-next' extension to an existing Quarkus project using Gradle.

```bash
./gradlew addExtension --extensions='websockets-next'
```

--------------------------------

### Install Specific Quarkus CLI Version with JBang

Source: https://quarkus.io/guides/cli-tooling

Installs a specific version of the Quarkus CLI by providing the version number and the JAR runner path. This allows users to manage different Quarkus versions.

```shell
# Create an alias in order to use a specific version
jbang app install --name qs3.8.6 https://repo1.maven.org/maven2/io/quarkus/quarkus-cli/3.8.6/quarkus-cli-3.8.6-runner.jar
```

--------------------------------

### Start Quarkus Application via CLI

Source: https://quarkus.io/guides/opentelemetry-tracing

Command to start a Quarkus application in development mode using the Quarkus CLI. It allows passing JVM arguments directly.

```bash
quarkus dev
```

```bash
quarkus dev -Djvm.args="-Dquarkus.otel.exporter.otlp.traces.endpoint=http://localhost:4317"
```

--------------------------------

### Configure gRPC Service Host

Source: https://quarkus.io/guides/grpc-getting-started

This configuration property specifies the host for the gRPC client named 'hello'. It tells Quarkus where to find the gRPC service.

```Properties
quarkus.grpc.clients.hello.host=localhost
```

--------------------------------

### Package Quarkus Application (Gradle)

Source: https://quarkus.io/guides/stork

Packages the Quarkus application using Gradle.

```bash
./gradlew build
```

--------------------------------

### Quarkus Tutorial Prerequisites (AsciiDoc)

Source: https://quarkus.io/guides/doc-create-tutorial

Defines and includes common prerequisites for a Quarkus tutorial using AsciiDoc. It allows customization of time estimates and declares dependencies like container runtimes, while excluding others like GraalVM for simplicity.

```AsciiDoc
== Prerequisites

:prerequisites-time: 30 minutes __**(1)**
:prerequisites-docker: __**(2)**
:prerequisites-no-graalvm: __**(3)**
include::{includes}/prerequisites.adoc[] __**(4)**
```

--------------------------------

### Example Java Class for Virtual Method

Source: https://quarkus.io/guides/qute-reference

Provides an example Java class `Item` with a `buildName` method that can be invoked as a virtual method in Quarkus templates.

```java
class Item {
   String buildName(String name, int age) {
      return name + ":" + age;
   }
}
```

--------------------------------

### Quarkus Codestart Configuration (YAML)

Source: https://quarkus.io/guides/extension-codestart

Example of a `codestart.yml` file defining a Quarkus codestart, including its name, reference, type, tags, and metadata such as title and description. It also shows how to specify the base language data source.

```yaml
name: quarkus-magic-codestart
ref: quarkus-magic
type: code
tags: extension-codestart
metadata:
  title: Quarkus Magic
  description: Quarkus magic
language:
  base:
    data:
      magic:
        source: codestart.yml
```

--------------------------------

### Implement gRPC Service with Mutiny

Source: https://quarkus.io/guides/grpc-getting-started

Implements a gRPC service using Quarkus and Mutiny. The service class is annotated with `@GrpcService` and implements the generated service interface. It returns a Uni<HelloReply> for the sayHello method.

```Java
package org.acme;

import io.quarkus.example.Greeter;
import io.quarkus.example.HelloReply;
import io.quarkus.example.HelloRequest;
import io.quarkus.grpc.GrpcService;
import io.smallrye.mutiny.Uni;

@GrpcService
public class HelloService implements Greeter {

    @Override
    public Uni<HelloReply> sayHello(HelloRequest request) {
        return Uni.createFrom().item(() ->
                HelloReply.newBuilder().setMessage("Hello " + request.getName()).build()
        );
    }
}
```

--------------------------------

### Quickstarts Blob Source URL Variable

Source: https://quarkus.io/guides/doc-reference

This variable provides the URL to the blob (file) view of the Quarkus quickstarts source code on GitHub, used for referencing individual files within example projects.

```text
{quickstarts-blob-url}
```

--------------------------------

### Implement gRPC Service with Default gRPC API

Source: https://quarkus.io/guides/grpc-getting-started

Implements a gRPC service using Quarkus and the default gRPC API. The service extends the generated `GreeterGrpc.GreeterImplBase` and uses a `StreamObserver` to handle requests and responses for the sayHello method.

```Java
package org.acme;

import io.grpc.stub.StreamObserver;
import io.quarkus.example.GreeterGrpc;
import io.quarkus.example.HelloReply;
import io.quarkus.example.HelloRequest;
import io.quarkus.grpc.GrpcService;

@GrpcService
public class HelloService extends GreeterGrpc.GreeterImplBase {

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        String name = request.getName();
        String message = "Hello " + name;
        responseObserver.onNext(HelloReply.newBuilder().setMessage(message).build());
        responseObserver.onCompleted();
    }
}
```

--------------------------------

### Add Quarkus gRPC Extension (Gradle)

Source: https://quarkus.io/guides/grpc-getting-started

This snippet demonstrates how to include the Quarkus gRPC extension in your Gradle project's `build.gradle` file. This dependency enables gRPC support within your Quarkus application.

```Gradle
implementation("io.quarkus:quarkus-grpc")
```

--------------------------------

### Bootstrap Quarkus Application using Maven

Source: https://quarkus.io/guides/getting-started-dev-services

Creates a new Quarkus application with the 'rest' extension using Maven. It then navigates into the created project directory. This command uses the Quarkus Maven plugin.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=getting-started-dev-services \
    -Dextensions='rest'
cd getting-started-dev-services
```

--------------------------------

### Start Quarkus Application with Maven

Source: https://quarkus.io/guides/opentelemetry-tracing

Command to start a Quarkus application in development mode using Maven. This command also allows setting JVM arguments, such as configuring the OpenTelemetry exporter endpoint.

```bash
./mvnw quarkus:dev
```

```bash
./mvnw quarkus:dev -Djvm.args="-Dquarkus.otel.exporter.otlp.traces.endpoint=http://localhost:4317"
```

--------------------------------

### Quarkus Messaging with Apache Pulsar

Source: https://quarkus.io/guides/index

Demonstrates how a Quarkus application can utilize Quarkus Messaging to interact with Apache Pulsar. This guide covers the setup and usage of Pulsar messaging.

```Java
/*
 * This is a placeholder for Quarkus Messaging with Apache Pulsar code.
 * Requires 'quarkus-smallrye-reactive-messaging-pulsar' extension.
 */
// import jakarta.enterprise.context.ApplicationScoped;
// import jakarta.inject.Inject;
// import io.smallrye.mutiny.Uni;
// import org.eclipse.microprofile.reactive.messaging.Channel;
// import org.eclipse.microprofile.reactive.messaging.Emitter;
//
// @ApplicationScoped
// public class PulsarProducer {
//
//     @Inject
//     @Channel("my-pulsar-topic")
//     Emitter<String> pulsarEmitter;
//
//     public Uni<Void> send(String message) {
//         return pulsarEmitter.send(message);
//     }
// }

```

--------------------------------

### Example Shortcut for Exception Help

Source: https://quarkus.io/guides/assistant

This example demonstrates a shortcut menu option within the Quarkus log to get help with the latest exception using the Dev Assistant. Pressing 'h' in the log opens the menu, and selecting the assistant option sends the exception details for analysis.

```text
== Assistant

[a] - Help with the latest exception (Cannot invoke "String.length()" because "str" is null)
```

--------------------------------

### Build Quarkus Applications in Native Mode

Source: https://quarkus.io/guides/pulsar-getting-started

These Maven commands build the Quarkus producer and processor applications as native executables. The `-Dnative` flag enables native compilation, and `-Dquarkus.native.container-build=true` ensures the build occurs within a container for consistency.

```bash
mvn -f pulsar-quickstart-producer package -Dnative -Dquarkus.native.container-build=true
mvn -f pulsar-quickstart-processor package -Dnative -Dquarkus.native.container-build=true
```

--------------------------------

### Run PostgreSQL Database with Docker

Source: https://quarkus.io/guides/getting-started-reactive

Command to run a PostgreSQL 14.1 database instance using Docker, configured for a Quarkus application.

```Bash
docker run -it --rm=true \
    --name postgres-quarkus -e POSTGRES_USER=quarkus \
    -e POSTGRES_PASSWORD=quarkus -e POSTGRES_DB=fruits \
    -p 5432:5432 postgres:14.1
```

--------------------------------

### Create Quarkus Project with REST Client (CLI)

Source: https://quarkus.io/guides/rest-client

Creates a new Quarkus application using the Quarkus CLI, including the REST Client Jackson extension. It also navigates into the created project directory.

```bash
quarkus create app org.acme:rest-client-quickstart \
    --extension='rest-jackson,rest-client-jackson' \
    --no-code
cd rest-client-quickstart
```

--------------------------------

### Get All Increment Keys (curl)

Source: https://quarkus.io/guides/redis

Retrieves a list of all current increment keys. It sends a GET request to the /increments endpoint.

```bash
curl http://localhost:8080/increments
```

--------------------------------

### Localized Interface Example (Java)

Source: https://quarkus.io/guides/qute-reference

Shows how to create a localized message bundle by extending a base message bundle interface and annotating it with @Localized. This example defines a German localization for the 'hello_name' message.

```Java
import io.quarkus.qute.i18n.Localized;
import io.quarkus.qute.i18n.Message;

@Localized("de") 
public interface GermanAppMessages extends AppMessages {

    @Override
    @Message("Hallo {name}!") 
    String hello_name(String name);
}
```

--------------------------------

### Create Quarkus Kotlin Project with CLI

Source: https://quarkus.io/guides/kotlin

Generates a new Quarkus project with Kotlin and REST Jackson extensions using the Quarkus CLI.

```bash
quarkus create app org.acme:rest-kotlin-quickstart \
    --extension='kotlin,rest-jackson'
cd rest-kotlin-quickstart
```

--------------------------------

### Quarkus gRPC Entry Point

Source: https://quarkus.io/guides/index

Serves as an entry point for understanding and implementing gRPC services within the Quarkus framework.

```java
import io.quarkus.grpc.GrpcService;

@GrpcService
public class MyGrpcService implements MyService {
    // ... gRPC service implementation ...
}
```

--------------------------------

### Run Quarkus Application

Source: https://quarkus.io/guides/stork

Executes the packaged Quarkus application.

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Create Quarkus Project with Kubernetes and Jib (CLI)

Source: https://quarkus.io/guides/deploying-to-kubernetes

Creates a new Quarkus project with REST, Kubernetes, and Jib extensions using the Quarkus CLI. It also shows how to navigate into the project directory.

```bash
quarkus create app org.acme:kubernetes-quickstart \
    --extension='rest,kubernetes,jib'
cd kubernetes-quickstart
```

--------------------------------

### Create Quarkus Project (Maven)

Source: https://quarkus.io/guides/native-reference

Creates a new Quarkus application using the Maven command with specified extensions for REST and Docker container image. It also includes instructions for navigating into the project directory.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=debugging-native \
    -Dextensions='rest,container-image-docker'
cd debugging-native
```

--------------------------------

### Package Quarkus Application (Maven)

Source: https://quarkus.io/guides/stork

Packages the Quarkus application using Maven.

```bash
./mvnw install
```

--------------------------------

### Start Quarkus with Continuous Testing (CLI)

Source: https://quarkus.io/guides/continuous-testing

Starts the Quarkus application in development mode using the Quarkus CLI. Continuous testing will be active, allowing for immediate feedback on code changes.

```Shell
quarkus dev
```

--------------------------------

### Run Quarkus Application (Maven)

Source: https://quarkus.io/guides/smallrye-health

Starts the Quarkus application in development mode using the Maven wrapper.

```bash
./mvnw quarkus:dev
```

--------------------------------

### Create Quarkus Project with Stork (CLI)

Source: https://quarkus.io/guides/stork

This command bootstraps a new Quarkus project with extensions for REST Client, REST, and SmallRye Stork using the Quarkus CLI. It also specifies that no initial code should be generated. The command then navigates into the created project directory.

```bash
quarkus create app org.acme:stork-quickstart \
    --extension='quarkus-rest-client,quarkus-rest,quarkus-smallrye-stork' \
    --no-code
cd stork-quickstart
```

--------------------------------

### Build Quarkus Application for Native Mode

Source: https://quarkus.io/guides/security-openid-connect-client

Commands to compile a Quarkus application into a native executable. This requires enabling the 'native' profile during the build process.

```cli
quarkus build --native
```

```cli
./mvnw install -Dnative
```

```cli
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Docker Compose for AMQP Quickstart

Source: https://quarkus.io/guides/amqp

Docker Compose configuration file to set up the ActiveMQ Artemis broker, the producer application, and the processor application. It defines services, ports, environment variables, and networks required for the AMQP quickstart.

```yaml
version: '2'

services:

  artemis:
    image: quay.io/artemiscloud/activemq-artemis-broker:1.0.25
    ports:
      - "8161:8161"
      - "61616:61616"
      - "5672:5672"
    environment:
      AMQ_USER: quarkus
      AMQ_PASSWORD: quarkus
    networks:
      - amqp-quickstart-network

  producer:
    image: quarkus-quickstarts/amqp-quickstart-producer:1.0-${QUARKUS_MODE:-jvm}
    build:
      context: amqp-quickstart-producer
      dockerfile: src/main/docker/Dockerfile.${QUARKUS_MODE:-jvm}
    environment:
      AMQP_HOST: artemis
      AMQP_PORT: 5672
    ports:
      - "8080:8080"
    networks:
      - amqp-quickstart-network

  processor:
    image: quarkus-quickstarts/amqp-quickstart-processor:1.0-${QUARKUS_MODE:-jvm}
    build:
      context: amqp-quickstart-processor
      dockerfile: src/main/docker/Dockerfile.${QUARKUS_MODE:-jvm}
    environment:
      AMQP_HOST: artemis
      AMQP_PORT: 5672
    networks:
      - amqp-quickstart-network

networks:
  amqp-quickstart-network:
    name: amqp-quickstart
```

--------------------------------

### Install Debugging Packages on Linux

Source: https://quarkus.io/guides/native-reference

This code block provides package installation commands for Linux environments to facilitate debugging native executables. It includes commands for both dnf (RPM-based) and apt (Debian-based) distributions.

```bash
# dnf (rpm-based)
sudo dnf install binutils gdb perf perl-open
# Debian-based distributions:
sudo apt install binutils gdb perf
```

--------------------------------

### WebSockets Next Dependency (Gradle)

Source: https://quarkus.io/guides/websockets-next-tutorial

Specifies the 'quarkus-websockets-next' dependency in a Gradle project's build.gradle file.

```gradle
implementation("io.quarkus:quarkus-websockets-next")
```

--------------------------------

### Run Quarkus Application (Gradle)

Source: https://quarkus.io/guides/smallrye-health

Starts the Quarkus application in development mode using the Gradle wrapper.

```bash
./gradlew --console=plain quarkusDev
```

--------------------------------

### Build Quarkus Application with CLI

Source: https://quarkus.io/guides/getting-started

This command builds a Quarkus application using the Quarkus CLI. It packages the application and its dependencies, preparing it for deployment.

```Shell
quarkus build
```

--------------------------------

### Create Quarkus Processor with Pulsar (Maven)

Source: https://quarkus.io/guides/pulsar-getting-started

Creates a new Quarkus project for a Pulsar processor using Maven. It specifies the Quarkus platform version and includes the messaging-pulsar extension, with no code generation.

```Shell
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=pulsar-quickstart-processor \
    -Dextensions='messaging-pulsar' \
    -DnoCode
```

--------------------------------

### Get Single Fruit by ID (Reactive)

Source: https://quarkus.io/guides/getting-started-reactive

Retrieves a single fruit by its ID asynchronously. It uses Quarkus Panache and returns a Uni<Fruit>.

```Java
@GET
@Path("/{id}")
public Uni<Fruit> getSingle(Long id) {
    return Fruit.findById(id);
}
```

--------------------------------

### Configure Kafka Start Paused

Source: https://quarkus.io/guides/pulsar

Sets the consumer to start in a paused state, requiring explicit unpausing to begin receiving messages.

```Java
quarkus.kafka.start-paused=true
```

--------------------------------

### Example Metrics Output (Logger Exporter)

Source: https://quarkus.io/guides/opentelemetry-metrics

An example of pretty-printed metrics output when using the logger exporter, showing resource attributes, instrumentation scope, metric details, and exemplar data.

```json
{
  "metric": "ImmutableMetricData",
  "resource": {
    "Resource": {
      "schemaUrl": null,
      "attributes": {
        "host.name": "myhost",
        "service.name": "myservice ",
        "service.version": "1.0.0-SNAPSHOT",
        "telemetry.sdk.language": "java",
        "telemetry.sdk.name": "opentelemetry",
        "telemetry.sdk.version": "1.32.0",
        "webengine.name": "Quarkus",
        "webengine.version": "999-SNAPSHOT"
      }
    },
    "instrumentationScopeInfo": {
      "InstrumentationScopeInfo": {
        "name": "io.quarkus.opentelemetry",
        "version": null,
        "schemaUrl": null,
        "attributes": {}
      }
    },
    "name": "hello-metrics",
    "description": "hello-metrics",
    "unit": "invocations",
    "type": "LONG_SUM",
    "data": {
      "ImmutableSumData": {
        "points": [
          {
            "ImmutableLongPointData": {
              "startEpochNanos": 1720622136612378000,
              "epochNanos": 1720622246618331000,
              "attributes": {},
              "value": 3,
              "exemplars": [
                {
                  "ImmutableLongExemplarData": {
                    "filteredAttributes": {},
                    "epochNanos": 1720622239362357000,
                    "spanContext": {
                      "ImmutableSpanContext": {
                        "traceId": "d91951e50b0641552a76889c5356467c",
                        "spanId": "168af8b7102d0556",
                        "traceFlags": "01",
                        "traceState": "ArrayBasedTraceState",
                        "entries": [],
                        "remote": false,
                        "valid": true
                      },
                      "value": 1
                    }
                  }
                }
              ]
            }
          }
        ],
        "monotonic": true,
        "aggregationTemporality": "CUMULATIVE"
      }
    }
  }
}
```

--------------------------------

### Create App with Aloha Extension (Bash)

Source: https://quarkus.io/guides/extension-codestart

Command to create a new Quarkus application and include the Aloha extension, demonstrating how to consume the codestart.

```bash
quarkus create app aloha-app -x=io.quarkiverse.aloha:quarkus-aloha:999-SNAPSHOT
```

--------------------------------

### Configure SmallRye OpenAPI Schema Example Merging (Java)

Source: https://quarkus.io/guides/openapi-swaggerui

This snippet shows how to configure the merging of the deprecated `@Schema` `example` property into the `examples` array for OpenAPI 3.1.0. It demonstrates setting the `quarkus.smallrye-openapi.merge-schema-examples` property to control this behavior.

```properties
quarkus.smallrye-openapi.merge-schema-examples=true
```

--------------------------------

### Build Native Executable

Source: https://quarkus.io/guides/native-reference

Builds the native executable for the Quarkus application using Maven, skipping tests and enabling native compilation.

```bash
./mvnw package -DskipTests -Dnative
```

--------------------------------

### Start Quarkus Development Server

Source: https://quarkus.io/guides/rest-json

Provides commands to start the Quarkus development server using different build tools (CLI, Maven, Gradle). This allows for live reloading and easy testing of the application.

```CLI
quarkus dev
```

```CLI
./mvnw quarkus:dev
```

```CLI
./gradlew --console=plain quarkusDev
```

--------------------------------

### Configure Keycloak Dev Services Tenant Start

Source: https://quarkus.io/guides/security-oidc-configuration-properties-reference

Determines whether to start the Keycloak container even if the default OIDC tenant is disabled. This is useful for multi-tenant setups or dynamic tenant creation.

```properties
quarkus.keycloak.devservices.start-with-disabled-tenant=true
```

--------------------------------

### Create Quarkus Processor with Pulsar (CLI)

Source: https://quarkus.io/guides/pulsar-getting-started

Creates a new Quarkus project for a Pulsar processor using the Quarkus CLI. It includes the messaging-pulsar extension and skips code generation.

```Shell
quarkus create app org.acme:pulsar-quickstart-processor \
    --extension='messaging-pulsar' \
    --no-code
```

--------------------------------

### Run Quarkus Kafka Producer in Dev Mode

Source: https://quarkus.io/guides/kafka-getting-started

Starts the Quarkus Kafka producer application in development mode using Maven. This command assumes you are in the project root directory.

```bash
mvn -f producer quarkus:dev
```

--------------------------------

### Build Quarkus Project

Source: https://quarkus.io/guides/cli-tooling

Builds your Quarkus project using the Quarkus CLI. The output may vary based on the build tool (Maven, Gradle, or JBang). Use the --clean option to perform a clean build.

```bash
quarkus build
```

```bash
quarkus build --clean
```

--------------------------------

### Run Quarkus Application in Native Mode

Source: https://quarkus.io/guides/security-openid-connect-client

Command to execute the compiled Quarkus application in native mode.

```bash
./target/security-openid-connect-quickstart-1.0.0-SNAPSHOT-runner
```

--------------------------------

### Start Quarkus with Continuous Testing (Gradle)

Source: https://quarkus.io/guides/continuous-testing

Starts the Quarkus application in development mode using Gradle. Continuous testing is enabled by default, providing instant feedback on code modifications.

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Quarkus JUnit 5 Test Example

Source: https://quarkus.io/guides/getting-started-testing

A sample JUnit 5 test class for a Quarkus application, demonstrating testing of '/hello' and '/hello/greeting/{name}' endpoints using RestAssured.

```java
package org.acme.getting.started.testing;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class GreetingResourceTest {

    @Test
    public void testHelloEndpoint() {
        given()
          .when().get("/hello")
          .then()
             .statusCode(200)
             .body(is("hello"));
    }

    @Test
    public void testGreetingEndpoint() {
        String uuid = UUID.randomUUID().toString();
        given()
          .pathParam("name", uuid)
          .when().get("/hello/greeting/{name}")
          .then()
            .statusCode(200)
            .body(is("hello " + uuid));
    }

}
```

--------------------------------

### Build Application (Gradle)

Source: https://quarkus.io/guides/picocli

Builds the Quarkus application using Gradle.

```bash
./gradlew build
```

--------------------------------

### Start Quarkus with Continuous Testing (Maven)

Source: https://quarkus.io/guides/continuous-testing

Starts the Quarkus application in development mode using Maven. This command enables continuous testing, automatically running relevant tests when code is saved.

```Shell
./mvnw quarkus:dev
```

--------------------------------

### Test API Endpoint

Source: https://quarkus.io/guides/stork

Sends HTTP GET requests to the application's API endpoint to verify its functionality. The responses are expected to alternate.

```bash
curl http://localhost:8080/api
```

--------------------------------

### ServiceStartBuildItem

Source: https://quarkus.io/guides/all-builditems

A symbolic class representing a service start. StartupEvent is fired after all services are started.

```Java
io.quarkus.deployment.builditem.ServiceStartBuildItem
java.lang.String name
```

--------------------------------

### Build Application (Maven)

Source: https://quarkus.io/guides/picocli

Builds the Quarkus application using Maven.

```bash
./mvnw install
```

--------------------------------

### Basic OpenAPI Schema Document

Source: https://quarkus.io/guides/reactive-routes

An example of a basic OpenAPI schema document generated by Quarkus. It defines paths for `/greetings`, `/hello`, and `/world` with their respective HTTP methods and responses.

```YAML
---
openapi: 3.0.3
info:
  title: Generated API
  version: "1.0"
paths:
  /greetings:
    get:
      responses:
        "204":
          description: No Content
  /hello:
    get:
      responses:
        "204":
          description: No Content
  /world:
    get:
      responses:
        "200":
          description: OK
          content:
            '*/*':
              schema:
                type: string

```

--------------------------------

### Run Quarkus Kafka Processor in Dev Mode

Source: https://quarkus.io/guides/kafka-getting-started

Starts the Quarkus Kafka processor application in development mode using Maven. This command assumes you are in the project root directory.

```bash
mvn -f processor quarkus:dev
```

--------------------------------

### Enable Quarkus SmallRye GraphQL GET Requests

Source: https://quarkus.io/guides/smallrye-graphql

Allows GraphQL queries to be executed via HTTP GET requests. This can be useful for simple queries or testing.

```properties
quarkus.smallrye-graphql.http.get.enabled=true
```

--------------------------------

### JSON Response Body Example

Source: https://quarkus.io/guides/rest-data-panache

An example of a JSON response body for a single 'Person' entity retrieved via a GET request.

```JSON
{
  "id": 1,
  "name": "John Johnson",
  "birth": "1988-01-10"
}
```

--------------------------------

### Maven Project Setup with Cassandra Extension

Source: https://quarkus.io/guides/cassandra

This snippet shows the basic structure of a Maven project's pom.xml file for a Quarkus application using the Cassandra extension. It includes essential dependencies for Cassandra integration and the DataStax Object Mapper.

```XML
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-cassandra-client</artifactId>
</dependency>
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-rest-client-jackson</artifactId>
</dependency>
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-arc</artifactId>
</dependency>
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
```

--------------------------------

### Gradle Dependencies for Quarkus Testing

Source: https://quarkus.io/guides/getting-started-testing

Includes `quarkus-junit5` for the testing framework and `rest-assured` for convenient HTTP endpoint testing.

```gradle
dependencies {
    testImplementation("io.quarkus:quarkus-junit5")
    testImplementation("io.rest-assured:rest-assured")
}
```

--------------------------------

### Start Quarkus Dev Mode

Source: https://quarkus.io/guides/telemetry-micrometer-tutorial

Starts the Quarkus development server using different build tools. This is the initial step to enable metric collection.

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Liquibase Clean at Start

Source: https://quarkus.io/guides/liquibase

Configures whether Liquibase automatically executes the `clean` command when the application starts. Setting this to `true` will reset the database schema before migrations are applied.

```properties
quarkus.liquibase.clean-at-start=true
```

```properties
quarkus.liquibase."datasource-name".clean-at-start=true
```

--------------------------------

### Build Quarkus Application with Gradle

Source: https://quarkus.io/guides/rest-client

Builds the Quarkus application using Gradle, preparing it for execution or deployment.

```bash
./gradlew --console=plain quarkusDev
```

```bash
./gradlew build
```

--------------------------------

### Multi-Command Picocli Application in Quarkus

Source: https://quarkus.io/guides/picocli

Example of a Quarkus application with multiple Picocli commands, using @TopCommand to designate the main entry point and specifying subcommands.

```java
package com.acme.picocli;

import io.quarkus.picocli.runtime.annotations.TopCommand;
import picocli.CommandLine;

@TopCommand
@CommandLine.Command(mixinStandardHelpOptions = true, subcommands = {HelloCommand.class, GoodByeCommand.class})
public class EntryCommand {
}

@CommandLine.Command(name = "hello", description = "Greet World!")
class HelloCommand implements Runnable {

    @Override
    public void run() {
        System.out.println("Hello World!");
    }
}

@CommandLine.Command(name = "goodbye", description = "Say goodbye to World!")
class GoodByeCommand implements Runnable {

    @Override
    public void run() {
        System.out.println("Goodbye World!");
    }
}
```

--------------------------------

### Run Quarkus Application in JVM Mode

Source: https://quarkus.io/guides/security-getting-started-tutorial

Command to run a compiled Quarkus application in JVM mode. This starts the application using the generated JAR file.

```shell
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Update Quarkus CLI using JBang

Source: https://quarkus.io/guides/cli-tooling

Updates the Quarkus CLI to the latest version using JBang. This command can be executed if JBang is already installed.

```shell
jbang app install --fresh --force quarkus@quarkusio
```

--------------------------------

### Configure Quarkus Application Properties

Source: https://quarkus.io/guides/getting-started-reactive

This configuration sets up the Quarkus application to use PostgreSQL as the database and specifies the schema management strategy to 'drop-and-create'. This ensures the database schema is automatically managed for development purposes.

```properties
quarkus.datasource.db-kind=postgresql
quarkus.hibernate-orm.schema-management.strategy=drop-and-create
```

--------------------------------

### Develop Funqy Cloud Functions

Source: https://quarkus.io/guides/index

This guide explains the basics of the Funqy framework, a simple portable cross-provider cloud function API, allowing for the development of cloud-native functions.

```Java
/*
 * This is a placeholder for Funqy function code.
 * Example: A simple Funqy function.
 */
// import io.quarkus.funqy.Funq;
//
// public class MyFunqyFunction {
//     @Funq
//     public String greet(String name) {
//         return "Hello " + name;
//     }
// }

```

--------------------------------

### Create Quarkus Project

Source: https://quarkus.io/guides/cli-tooling

Generates a new Quarkus application project with specified groupId, artifactId, and version. It also shows the output indicating successful project generation and the codestarts applied.

```Shell
quarkus create app com.foo:bar:1.0
```

```Shell
applying codestarts...
📚  java
🔨  maven
📦  quarkus
📝  config-properties
🔧  dockerfiles
🔧  maven-wrapper
🚀  resteasy-codestart

-----------
```

```Shell
[SUCCESS] ✅ quarkus project has been successfully generated in:
--> /<output-dir>/bar
```

--------------------------------

### Install Libraries with UBI-Minimal for Quarkus

Source: https://quarkus.io/guides/quarkus-runtime-base-image

This Dockerfile demonstrates using the `ubi9-minimal` image and installing additional libraries (freetype, fontconfig) using `microdnf`. It then copies the Quarkus application runner and sets up the environment, suitable for applications needing these specific libraries.

```Dockerfile
FROM registry.access.redhat.com/ubi9/ubi-minimal:9.6
RUN microdnf install -y freetype fontconfig \
    && microdnf clean all

WORKDIR /work/
RUN chown 1001 /work \
    && chmod "g+rwX" /work \
    && chown 1001:root /work
# Shared objects to be dynamically loaded at runtime as needed
COPY --chown=1001:root target/*.so /work/
COPY --chown=1001:root --chmod=0755 target/*-runner /work/application

EXPOSE 8080
USER 1001

ENTRYPOINT ["./application", "-Dquarkus.http.host=0.0.0.0"]
```

--------------------------------

### Create Quarkus Producer with Pulsar (Maven)

Source: https://quarkus.io/guides/pulsar-getting-started

Creates a new Quarkus project for a Pulsar producer using Maven. It specifies the Quarkus platform version and includes extensions for REST Jackson and messaging-pulsar, with no code generation.

```Shell
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=pulsar-quickstart-producer \
    -Dextensions='rest-jackson,messaging-pulsar' \
    -DnoCode
```

--------------------------------

### Quarkus Tutorial Abstract (AsciiDoc)

Source: https://quarkus.io/guides/doc-create-tutorial

Provides a concise abstract for a Quarkus tutorial, outlining the user's learning objectives. It uses action verbs to set expectations for what the reader will achieve by following the tutorial.

```AsciiDoc
Create an application that uses unique annotations from the experimental acme extension to define two endpoints:
a simple HTTP endpoint and an endpoint that emits server-sent events (SSE).
We will also use Quarkus dev mode for iterative development and testing.
```

--------------------------------

### Run Quarkus Application (CLI)

Source: https://quarkus.io/guides/smallrye-health

Starts the Quarkus application in development mode using the Quarkus CLI.

```bash
quarkus dev
```

--------------------------------

### Package and Release CLI Apps with JReleaser

Source: https://quarkus.io/guides/index

This guide covers packaging and releasing CLI applications using the JReleaser tool. It details the process of preparing and distributing command-line applications.

```Java
This guide covers packaging and releasing CLI applications using the JReleaser tool.
```

--------------------------------

### Start ActiveMQ Artemis Broker (Docker)

Source: https://quarkus.io/guides/jms

Starts an ActiveMQ Artemis broker using a Docker container, exposing necessary ports for AMQP and management interfaces. It sets up a user and password for authentication.

```Shell
docker run -it --rm -p 8161:8161 -p 61616:61616 -p 5672:5672 -e AMQ_USER=quarkus -e AMQ_PASSWORD=quarkus quay.io/artemiscloud/activemq-artemis-broker:1.0.25
```

--------------------------------

### Deploy Quarkus Native Executables to OpenShift

Source: https://quarkus.io/guides/index

Learn how to deploy Quarkus applications that have been compiled to native executables onto OpenShift. This guide focuses on the deployment process for these optimized binaries.

```yaml
# Example OpenShift Deployment Configuration
# apiVersion: apps/v1
# kind: Deployment
# metadata:
#   name: my-native-app
# spec:
#   replicas: 1
#   selector:
#     matchLabels:
#       app: my-native-app
#   template:
#     metadata:
#       labels:
#         app: my-native-app
#     spec:
#       containers:
#       - name: my-native-app
#         image: my-registry/my-native-app:latest
#         ports:
#         - containerPort: 8080
```

--------------------------------

### Start Quarkus Application with GDB for bcc/eBPF

Source: https://quarkus.io/guides/native-reference

This command starts the Quarkus native executable using GDB, allowing you to set a breakpoint at the first instruction to capture the process ID (PID) for bcc/eBPF tracing.

```gdb
$ gdb --args ./target/code-with-quarkus-1.0.0-SNAPSHOT-runner -Xmx128m
...
(No debugging symbols found in ./target/code-with-quarkus-1.0.0-SNAPSHOT-runner)
```

--------------------------------

### Create Quarkus Extension with Codestart (Maven)

Source: https://quarkus.io/guides/extension-codestart

Illustrates how to initialize a new Quarkus extension project with a codestart skeleton using the Quarkus Maven plugin. It includes the Maven command with necessary properties and the typical build output indicating success.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create-extension -N \
    -DgroupId=org.acme \
    -DextensionId=greeting-extension \
    -DwithCodestart
```

```text
[INFO] --- quarkus-maven-plugin:3.26.3:create-extension (default-cli) @ standalone-pom ---

Detected layout type is 'standalone'
Generated runtime artifactId is 'greeting-extension'


applying codestarts...
📚  java
🔨  maven
📦  quarkus-extension
🚀  devmode-test
🚀  extension-base
🚀  extension-codestart
🚀  integration-tests
🚀  unit-test

-----------
 👍  extension has been successfully generated in:
--> /Users/.../greeting-extension
-----------
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  1.638 s
[INFO] Finished at: 2022-10-24T21:27:51+02:00
[INFO] ------------------------------------------------------------------------
```

--------------------------------

### Add WebSockets Next Extension (Maven)

Source: https://quarkus.io/guides/websockets-next-tutorial

Adds the 'websockets-next' extension to an existing Quarkus project using the Maven Quarkus plugin.

```bash
./mvnw quarkus:add-extension -Dextensions='websockets-next'
```

--------------------------------

### Include Extension Status (AsciiDoc)

Source: https://quarkus.io/guides/doc-create-tutorial

Includes a common AsciiDoc file to display descriptive text about an extension's status, leveraging attributes defined in the document header. This ensures consistent messaging about experimental features.

```AsciiDoc
include::{includes}/extension-status.adoc[]
```

--------------------------------

### Run Quarkus Application

Source: https://quarkus.io/guides/openapi-swaggerui

Command to start the Quarkus application in development mode.

```bash
./mvnw quarkus:dev
```

--------------------------------

### Example YAML Configuration with Property Expressions

Source: https://quarkus.io/guides/config-yaml

This YAML snippet demonstrates the use of property expressions to reference other configuration values.

```yaml
mach: 3
x:
  factor: 2.23694

display:
  mach: ${mach}
  unit:
    name: "mph"
    factor: ${x.factor}
```

--------------------------------

### Various Qute Parameter Declaration Examples

Source: https://quarkus.io/guides/qute-reference

Provides examples of different parameter declarations in Qute, including primitive types, generic types like List and Map with wildcards, and Optional types. It explains how wildcards are handled by using the upper bound or defaulting to Object.

```Java
{@int pages}
```

```Java
{@java.util.List<String> strings}
```

```Java
{@java.util.Map<String,? extends Number> numbers}
```

```Java
{@java.util.Optional<?> param}
```

--------------------------------

### Configure Reactive Data Source

Source: https://quarkus.io/guides/security-getting-started-tutorial

Sets the URL for reactive data sources used by the `quarkus-security-jpa-reactive` extension, specifically for PostgreSQL.

```Properties
%prod.quarkus.datasource.reactive.url=vertx-reactive:postgresql://localhost:5431/security_jpa
```

--------------------------------

### Create Custom Kafka Test Resource with Testcontainers

Source: https://quarkus.io/guides/kafka

This Java code defines a custom Quarkus test resource that starts a Kafka broker using Testcontainers. The `start()` method initializes and starts the Kafka container, returning the bootstrap servers for configuration. The `stop()` method ensures the container is closed.

```Java
import java.util.Collections;
import java.util.Map;

import org.testcontainers.containers.KafkaContainer;

import io.quarkus.test.common.QuarkusTestResourceLifecycleManager;

public class KafkaResource implements QuarkusTestResourceLifecycleManager {

    private final KafkaContainer kafka = new KafkaContainer();

    @Override
    public Map<String, String> start() {
        kafka.start();
        return Collections.singletonMap("kafka.bootstrap.servers", kafka.getBootstrapServers());  __**(1)**
    }

    @Override
    public void stop() {
        kafka.close();
    }
}
```

--------------------------------

### Configure Knative Startup Probe Exec Action

Source: https://quarkus.io/guides/deploying-to-kubernetes

Defines the command to be executed for the Knative startup probe.

```java
quarkus.knative.startup-probe.exec-action=<command>
```

--------------------------------

### Create Quarkus Kafka Producer (CLI)

Source: https://quarkus.io/guides/kafka-getting-started

Creates a new Quarkus project for a Kafka producer using the Quarkus CLI. It includes extensions for REST Jackson and messaging Kafka, and is configured to not generate initial code.

```Shell
quarkus create app org.acme:kafka-quickstart-producer \
    --extension='rest-jackson,messaging-kafka' \
    --no-code
```

--------------------------------

### Add Security JPA Extension (CLI)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Command to add the security-jpa extension to a Quarkus project using the Quarkus CLI.

```Shell
quarkus extension add security-jpa
```

--------------------------------

### Use Apache Kafka with Schema Registry and Avro

Source: https://quarkus.io/guides/index

This guide explains how to use Apache Kafka with Avro serialized records and connect to a schema registry. It covers the setup and configuration for Avro serialization and schema management in Kafka.

```Java
// Configuration for Kafka with Avro and Schema Registry
// quarkus.kafka-streams.bootstrap-servers=localhost:9092
// quarkus.kafka-streams.schema-registry.url=http://localhost:8081
// quarkus.kafka-streams.value.serializer=io.confluent.kafka.serializers.KafkaAvroSerializer
// quarkus.kafka-streams.value.deserializer=io.confluent.kafka.serializers.KafkaAvroDeserializer
```

--------------------------------

### Compile Quarkus Application to Native Executable (Gradle)

Source: https://quarkus.io/guides/stork

Compiles the Quarkus application into a native executable using Gradle.

```bash
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Install Quarkus Project with Maven Wrapper

Source: https://quarkus.io/guides/funqy-aws-lambda

Installs a Quarkus project using the Maven Wrapper (`mvnw`). This command compiles and packages the code, making it ready for deployment, particularly for AWS Lambda.

```bash
./mvnw install
```

--------------------------------

### WebSockets Next Dependency (Maven)

Source: https://quarkus.io/guides/websockets-next-tutorial

Specifies the 'quarkus-websockets-next' dependency in a Maven project's pom.xml file.

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-websockets-next</artifactId>
</dependency>
```

--------------------------------

### Quarkus Timestamp Resource for Build-time Initialization

Source: https://quarkus.io/guides/native-reference

This Java resource demonstrates build-time initialization by capturing the system time when the application binary is built. It serves a plain text response showing the 'first access' timestamp. This example highlights how static variables are initialized at build time in Quarkus, ensuring the timestamp remains constant across application restarts.

```Java
package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/timestamp")
public class TimestampResource {

    static long firstAccess = System.currentTimeMillis();

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String timestamp() {
        return "First access " + firstAccess;
    }
}
```

--------------------------------

### Run Quarkus Dev Mode

Source: https://quarkus.io/guides/rest-client

Starts the Quarkus application in development mode, enabling hot-reloading and other development-specific features.

```bash
quarkus dev
```

--------------------------------

### Start Keycloak Server with Docker

Source: https://quarkus.io/guides/security-openid-connect-multitenancy

This command starts a Keycloak server instance using Docker, setting up administrative credentials and exposing the Keycloak port. It requires a specific Keycloak version to be set.

```bash
docker run --name keycloak -e KC_BOOTSTRAP_ADMIN_USERNAME=admin -e KC_BOOTSTRAP_ADMIN_PASSWORD=admin -p 8180:8080 quay.io/keycloak/keycloak:{keycloak.version} start-dev
```

--------------------------------

### Quarkus Build Dependency Tree Output Example

Source: https://quarkus.io/guides/maven-tooling

An example output of the `quarkus:dependency-tree` command, showing the hierarchical structure of dependencies for a Quarkus application.

```Java
[INFO] --- quarkus-maven-plugin:3.26.3:dependency-tree (default-cli) @ getting-started ---
[INFO] org.acme:getting-started:jar:1.0.0-SNAPSHOT
[INFO] └─ io.quarkus:quarkus-resteasy-deployment:jar:3.26.3 (compile)
[INFO]    ├─ io.quarkus:quarkus-resteasy-server-common-deployment:jar:3.26.3 (compile)
[INFO]    │  ├─ io.quarkus:quarkus-core-deployment:jar:3.26.3 (compile)
[INFO]    │  │  ├─ commons-beanutils:commons-beanutils:jar:1.9.3 (compile)
[INFO]    │  │  │  ├─ commons-logging:commons-logging:jar:1.2 (compile)
[INFO]    │  │  │  └─ commons-collections:commons-collections:jar:3.2.2 (compile)
...

```

--------------------------------

### Generate Quarkus Extension Codestart

Source: https://quarkus.io/guides/index

Provides users with initial code for extensions when generating Quarkus applications on code.quarkus.io and for all Quarkus tooling.

```Java
/*
 * This is a placeholder for extension codestart code.
 * Actual code would be generated by Quarkus tooling.
 */
public class ExtensionCodestart {
    // Extension specific code would go here
}
```

--------------------------------

### Add Security JPA Extension (Gradle)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Gradle command to add the security-jpa extension to an existing Gradle project.

```Shell
./gradlew addExtension --extensions='security-jpa'
```

--------------------------------

### MicroProfile Config Properties Configuration

Source: https://quarkus.io/guides/config-reference

Illustrates the configuration of Quarkus applications using the MicroProfile Config standard via the microprofile-config.properties file. Similar to application.properties, this example sets a greeting message and the HTTP port, with a recommendation to prefer Quarkus's application.properties.

```properties
greeting.message=hello
quarkus.http.port=9090
```

--------------------------------

### Compile and Generate gRPC Code

Source: https://quarkus.io/guides/grpc-getting-started

This command compiles the project and generates the necessary Java classes from the protobuf definitions. These generated classes are essential for implementing and consuming gRPC services.

```bash
$ mvn compile
```

--------------------------------

### Start Quarkus in Development Mode

Source: https://quarkus.io/guides/telemetry-micrometer-tutorial

Provides commands to start the Quarkus application in development mode using Maven, Gradle, or the Quarkus CLI.

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Simple Custom CredentialsProvider Implementation

Source: https://quarkus.io/guides/credentials-provider

A basic implementation of the `CredentialsProvider` interface. This example provides hardcoded username and password credentials and must be a valid `@ApplicationScoped` CDI bean.

```Java
@ApplicationScoped
@Unremovable
public class MyCredentialsProvider implements CredentialsProvider {

    @Override
    public Map<String, String> getCredentials(String credentialsProviderName) {

        Map<String, String> properties = new HashMap<>();
        properties.put(USER_PROPERTY_NAME, "hibernate_orm_test");
        properties.put(PASSWORD_PROPERTY_NAME, "hibernate_orm_test");
        return properties;
    }

}
```

--------------------------------

### Configure Starting Keycloak with Disabled Tenant

Source: https://quarkus.io/guides/dev-services

Determines whether the Keycloak container starts even if the default OIDC tenant is disabled. This is useful for multi-tenant OIDC setups or dynamic tenant creation.

```properties
quarkus.keycloak.devservices.start-with-disabled-tenant=true
```

```properties
quarkus.keycloak.devservices.start-with-disabled-tenant=false
```

--------------------------------

### Run Quarkus Application

Source: https://quarkus.io/guides/getting-started

This command executes the packaged Quarkus application. It requires the application to be built first, and it runs the executable JAR.

```Shell
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Add Prerequisites Section in AsciiDoc

Source: https://quarkus.io/guides/doc-contribute-docs-howto

Demonstrates how to add a prerequisites section to Quarkus AsciiDoc guides. It shows the basic structure with optional attributes for time, Maven, CLI, and GraalVM, and includes an example of the default prerequisites content.

```AsciiDoc
.Prerequisites __**(1)**

:prerequisites-time: 30 minutes __**(2)**
include::{includes}/prerequisites.adoc[] __**(3)**
* <an additional prerequisite> __**(4)**
```

```AsciiDoc
To complete this guide, you need:

* Roughly 15 minutes
* An IDE
* JDK 17+ installed with `JAVA_HOME` configured appropriately
* Apache Maven {maven-version}
* Optionally the xref:cli-tooling.adoc[Quarkus CLI] if you want to use it
* Optionally Mandrel or GraalVM installed and xref:building-native-image.adoc#configuring-graalvm[configured appropriately] if you want to build a native executable (or Docker if you use a native container build)
```

--------------------------------

### Create Quarkus Project with Maven CLI

Source: https://quarkus.io/guides/security-openid-connect-client

Creates a new Quarkus application project using the Maven command-line interface with specified extensions. Supports Gradle build tool options.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=security-openid-connect-client-quickstart \
    -Dextensions='oidc,rest-client-oidc-filter,rest-client-oidc-token-propagation,rest' \
    -DnoCode
cd security-openid-connect-client-quickstart
```

--------------------------------

### Run Quarkus Applications in Native Mode with Docker Compose

Source: https://quarkus.io/guides/kafka-getting-started

Sets the QUARKUS_MODE environment variable to 'native' and then starts the Docker Compose services, rebuilding images if necessary. This command runs the applications compiled as native executables.

```bash
export QUARKUS_MODE=native
docker-compose up --build
```

--------------------------------

### Configure Multiple Datasources and Flyway

Source: https://quarkus.io/guides/flyway

Provides an example of configuring multiple datasources (default, users, inventory) in Quarkus and setting up Flyway properties for each, including schemas, locations, and migration at start.

```Properties
quarkus.datasource.db-kind=h2
quarkus.datasource.username=username-default
quarkus.datasource.jdbc.url=jdbc:h2:tcp://localhost/mem:default
quarkus.datasource.jdbc.max-size=13

quarkus.datasource.users.db-kind=h2
quarkus.datasource.users.username=username1
quarkus.datasource.users.jdbc.url=jdbc:h2:tcp://localhost/mem:users
quarkus.datasource.users.jdbc.max-size=11

quarkus.datasource.inventory.db-kind=h2
quarkus.datasource.inventory.username=username2
quarkus.datasource.inventory.jdbc.url=jdbc:h2:tcp://localhost/mem:inventory
quarkus.datasource.inventory.jdbc.max-size=12

# Flyway configuration for the default datasource
quarkus.flyway.schemas=DEFAULT_TEST_SCHEMA
quarkus.flyway.locations=db/default/location1,db/default/location2
quarkus.flyway.migrate-at-start=true

# Flyway configuration for the "users" datasource
quarkus.flyway.users.schemas=USERS_TEST_SCHEMA
quarkus.flyway.users.locations=db/users/location1,db/users/location2
quarkus.flyway.users.migrate-at-start=true

# Flyway configuration for the "inventory" datasource
quarkus.flyway.inventory.schemas=INVENTORY_TEST_SCHEMA
quarkus.flyway.inventory.locations=db/inventory/location1,db/inventory/location2
quarkus.flyway.inventory.migrate-at-start=true
```

--------------------------------

### Create Linux Tools Container Image

Source: https://quarkus.io/guides/native-reference

Builds a Docker image based on Fedora 35, installing essential debugging tools like binutils, gdb, git, and perf, and cloning the FlameGraph repository.

```dockerfile
FROM fedora:35

RUN dnf install -y \
binutils \
gdb \
git \
perf \
perl-open

ENV FG_HOME /opt/FlameGraph

RUN git clone https://github.com/brendangregg/FlameGraph $FG_HOME

WORKDIR /data

ENTRYPOINT /bin/bash
```

--------------------------------

### Curl Request Example

Source: https://quarkus.io/guides/qute

This command shows how to invoke the 'hello' endpoint using curl, passing a 'name' parameter to the application and displaying the rendered template output.

```Shell
$ curl -w "\n" http://localhost:8080/hello?name=Martin
```

--------------------------------

### Create Quarkus Project with GraphQL Client (Maven)

Source: https://quarkus.io/guides/smallrye-graphql-client

Creates a new Quarkus application with `rest-jsonb` and `graphql-client` extensions using the Maven plugin. The `-DnoCode` flag prevents the generation of example code.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=microprofile-graphql-client-quickstart \
    -Dextensions='rest-jsonb,graphql-client' \
    -DnoCode
cd microprofile-graphql-client-quickstart
```

--------------------------------

### Build Native Executable with Gradle

Source: https://quarkus.io/guides/rest-client

Builds a native executable for the Quarkus application using Gradle, leveraging GraalVM for native compilation.

```bash
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Create Quarkus Extension with Codestart (CLI)

Source: https://quarkus.io/guides/extension-codestart

Demonstrates how to create a new Quarkus extension project using a codestart skeleton via the Quarkus CLI. It shows the command and the expected output, including the applied codestarts and the success message.

```bash
quarkus create extension --codestart org.acme:greeting-extension
```

```text
Detected layout type is 'standalone'
Generated runtime artifactId is 'greeting-extension'

applying codestarts...
📚  java
🔨  maven
📦  quarkus-extension
🚀  devmode-test
🚀  extension-base
🚀  extension-codestart
🚀  integration-tests
🚀  unit-test

-----------
 👍  extension has been successfully generated in:
--> /Users/.../greeting-extension
-----------
Navigate into this directory and get started: quarkus build
```

--------------------------------

### Implement CoffeeRepositoryService

Source: https://quarkus.io/guides/smallrye-fault-tolerance

A CDI-managed bean 'CoffeeRepositoryService' that acts as a repository for coffee samples. It uses a HashMap to store Coffee objects and provides methods to retrieve all coffees, get a coffee by ID, and get recommendations.

```Java
package org.acme.microprofile.faulttolerance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CoffeeRepositoryService {

    private Map<Integer, Coffee> coffeeList = new HashMap<>();

    public CoffeeRepositoryService() {
        coffeeList.put(1, new Coffee(1, "Fernandez Espresso", "Colombia", 23));
        coffeeList.put(2, new Coffee(2, "La Scala Whole Beans", "Bolivia", 18));
        coffeeList.put(3, new Coffee(3, "Dak Lak Filter", "Vietnam", 25));
    }

    public List<Coffee> getAllCoffees() {
        return new ArrayList<>(coffeeList.values());
    }

    public Coffee getCoffeeById(Integer id) {
        return coffeeList.get(id);
    }

    public List<Coffee> getRecommendations(Integer id) {
        if (id == null) {
            return Collections.emptyList();
        }
        return coffeeList.values().stream()
                .filter(coffee -> !id.equals(coffee.id))
                .limit(2)
                .collect(Collectors.toList());
    }
}
```

--------------------------------

### Example User Endpoint Response

Source: https://quarkus.io/guides/security-keycloak-authorization

This JSON snippet shows an example response from a protected user endpoint (`/api/users/me`) after successful authentication and authorization via Keycloak. It includes user details derived from the bearer token.

```JSON
{
  "user": {
    "id": "1234",
    "username": "johndoe",
    "email": "johndoe@example.com"
  }
}
```

--------------------------------

### Automatic Liquibase Migration at Start

Source: https://quarkus.io/guides/liquibase

Controls whether Liquibase automatically performs migrations when the Quarkus application starts. Setting this to `true` ensures the database schema is up-to-date on application startup. Validation can also be configured.

```properties
quarkus.liquibase.migrate-at-start=true
```

```properties
quarkus.liquibase."datasource-name".migrate-at-start=true
```

--------------------------------

### Deploy Quarkus Apps to OpenShift (Single Step)

Source: https://quarkus.io/guides/index

This guide describes a streamlined process for building and deploying Quarkus applications to OpenShift in a single step. It simplifies the deployment workflow for Quarkus projects.

```bash
# Example command using Quarkus CLI for OpenShift deployment
# quarkus deploy --target openshift
```

--------------------------------

### Configure Infinispan Dev Services Artifacts

Source: https://quarkus.io/guides/infinispan-client-reference

Provides a list of artifacts to be automatically downloaded and added to the Infinispan server's libraries. This can include Maven coordinates or URLs to dependency locations.

```properties
quarkus.infinispan-client."client-name".devservices.artifacts=org.postgresql:postgresql:42.3.1
```

--------------------------------

### Quarkus Dev Mode Command Line Example

Source: https://quarkus.io/guides/gradle-tooling

An example of the command line used to launch a Quarkus application in Dev mode, showing the inclusion of JVM options from extensions.

```Shell
[INFO] [org.gradle.process.internal.DefaultExecHandle] Starting process 'command '/home/<username>/jdk/bin/java''. Working directory: /home/<username>/gradle-app/build/classes/java/main Command: /home/<username>/jdk/bin/java -Dquarkus.console.basic=true -Dio.quarkus.force-color-support=true -javaagent:/home/<username>/.m2/repository/io/quarkus/quarkus-class-change-agent/{quarkus-version}/quarkus-class-change-agent-{quarkus-version}.jar -Dquarkus-internal.serialized-app-model.path=/home/<username>/gradle-app/build/tmp/quarkusDev/quarkus-app-model.dat -Dquarkus-internal-test.serialized-app-model.path=/home/<username>/gradle-app/build/tmp/quarkusDev/quarkus-app-test-model.dat -XX:TieredStopAtLevel=1 -agentlib:jdwp=transport=dt_socket,address=localhost:5005,server=y,suspend=n --add-opens java.base/java.io=ALL-UNNAMED --add-opens java.base/java.nio=ALL-UNNAMED --enable-native-access=ALL-UNNAMED --add-modules=jdk.incubator.vector --enable-preview -Djava.util.logging.manager=org.jboss.logmanager.LogManager -jar /home/<username>/gradle-app/build/gradle-app-dev.jar
```

--------------------------------

### Example YAML Configuration with Custom Profile (Staging)

Source: https://quarkus.io/guides/config-yaml

This YAML snippet demonstrates how to configure different HTTP ports based on the 'staging' profile.

```yaml
quarkus:
  http:
    port: 8081

"%staging":
    quarkus:
        http:
          port: 8082
```

--------------------------------

### Compile Quarkus Application to Native Executable (Maven)

Source: https://quarkus.io/guides/stork

Compiles the Quarkus application into a native executable using Maven.

```bash
./mvnw install -Dnative
```

--------------------------------

### Start Quarkus Dev Mode with Maven and Custom Profile

Source: https://quarkus.io/guides/hibernate-orm

Shows how to start the Quarkus development mode using the Maven wrapper, specifying a custom profile like 'dev-with-data'. This command executes the Quarkus dev goal with the desired profile settings.

```bash
./mvnw quarkus:dev -Dquarkus.profile=dev-with-data
```

--------------------------------

### Quarkus Observability Dev Services

Source: https://quarkus.io/guides/index

Entry point for Observability DevServices in Quarkus. This guide explains how to enable and configure Dev Services for observability tools.

```Java
/*
 * This is a placeholder for Quarkus Observability Dev Services configuration.
 * Typically enabled via application properties.
 */
// Example: Enabling Dev Services for Jaeger
// quarkus.jaeger.enabled=true
// quarkus.jaeger.service-name=my-quarkus-app

```

--------------------------------

### Bootstrap Quarkus Project with CLI

Source: https://quarkus.io/guides/stork-kubernetes

Creates a new Quarkus project using the Quarkus CLI, importing specific extensions for REST client, REST, and Stork with Kubernetes integration. The `--no-code` flag prevents the generation of example code.

```bash
quarkus create app org.acme:stork-kubernetes-quickstart \
    --extension='quarkus-rest-client,quarkus-rest,quarkus-smallrye-stork' \
    --no-code
cd stork-kubernetes-quickstart
```

--------------------------------

### Pre-load Redis Scripts

Source: https://quarkus.io/guides/redis-reference

A list of files containing Redis commands to pre-load into the server. Each line should be a Redis command. Parameters with spaces can be quoted.

```properties
quarkus.redis."my-client".load-script=import.redis
```

--------------------------------

### Add Security JPA Extension (Maven)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Maven command to add the security-jpa extension to an existing Maven project.

```Shell
./mvnw quarkus:add-extension -Dextensions='security-jpa'
```

--------------------------------

### Create Quarkus Project with WebSockets (CLI)

Source: https://quarkus.io/guides/websockets

Creates a new Quarkus application with the 'websockets' extension using the Quarkus CLI. It also navigates into the project directory.

```bash
quarkus create app org.acme:websockets-quickstart \
    --extension='websockets' \
    --no-code
cd websockets-quickstart
```

--------------------------------

### Verify quarkus-security-jpa-reactive Dependency (Gradle)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Verifies the inclusion of the quarkus-security-jpa-reactive dependency in a Gradle project's build.gradle file.

```Gradle
implementation("io.quarkus:quarkus-security-jpa-reactive")
```

--------------------------------

### Configure Keycloak Dev Services Tenant Start

Source: https://quarkus.io/guides/security-openid-connect-dev-services

Determines whether to start the Keycloak container even if the default OIDC tenant is disabled. This is useful for multi-tenant setups or dynamic tenant creation.

```properties
quarkus.keycloak.devservices.start-with-disabled-tenant=true
```

--------------------------------

### Build Application (CLI)

Source: https://quarkus.io/guides/picocli

Builds the Quarkus application using the command-line interface.

```bash
quarkus build
```

--------------------------------

### Quarkus Application with Startup Logic

Source: https://quarkus.io/guides/lifecycle

Demonstrates how to run custom business logic on startup and then wait for shutdown. It uses a QuarkusApplication class which is invoked after Quarkus starts, and Quarkus.waitForExit() to keep the application running.

```Java
package com.acme;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(MyApp.class, args);
    }

    public static class MyApp implements QuarkusApplication {

        @Override
        public int run(String... args) throws Exception {
            System.out.println("Do startup logic here");
            Quarkus.waitForExit();
            return 0;
        }
    }
}
```

--------------------------------

### Build Quarkus Application for Native Mode (Gradle)

Source: https://quarkus.io/guides/security-keycloak-authorization

Command to build the Quarkus application for native execution using Gradle.

```bash
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Example HAL Response (List)

Source: https://quarkus.io/guides/resteasy

Demonstrates the HAL format for a list of records when requested with `Accept: application/hal+json`. Includes embedded items with their respective links.

```Shell
& curl -H "Accept:application/hal+json" -i localhost:8080/records
{
    "_embedded": {
        "items": [
            {
                "id": 1,
                "slug": "first",
                "value": "First value",
                "_links": {
                    "list": {
                        "href": "http://localhost:8081/records"
                    },
                    "first": {
                        "href": "http://localhost:8081/records/first"
                    }
                }
            },
            {
                "id": 2,
                "slug": "second",
                "value": "Second value",
                "_links": {
                    "list": {
                        "href": "http://localhost:8081/records"
                    },
                    "first": {
                        "href": "http://localhost:8081/records/first"
                    }
                }
            }
        ]
    },
    "_links": {
        "list": {
            "href": "http://localhost:8081/records"
        }
    }
}
```

--------------------------------

### Add Kubernetes Client Extension

Source: https://quarkus.io/guides/kubernetes-dev-services

Demonstrates how to add the `quarkus-kubernetes-client` extension to a project using CLI, Maven, and Gradle.

```cli
quarkus extension add kubernetes-client
```

```maven
./mvnw quarkus:add-extension -Dextensions='kubernetes-client'
```

```gradle
./gradlew addExtension --extensions='kubernetes-client'
```

--------------------------------

### Package Quarkus Kafka Producer for JVM

Source: https://quarkus.io/guides/kafka-getting-started

Builds the Quarkus Kafka producer application in JVM mode using Maven. This command is typically run before deploying or running with Docker Compose.

```bash
mvn -f producer package
```

--------------------------------

### Swagger UI Log Message

Source: https://quarkus.io/guides/openapi-swaggerui

Example log message indicating the availability of Swagger UI.

```log
00:00:00,000 INFO  [io.qua.swa.run.SwaggerUiServletExtension] Swagger UI available at /q/swagger-ui
```

--------------------------------

### Start Quarkus Development Server (Gradle)

Source: https://quarkus.io/guides/gradle-tooling

Starts the Quarkus development server using Gradle. This command enables a productive development environment.

```Gradle
./gradlew --console=plain quarkusDev
```

--------------------------------

### Use UBI-Minimal Base Image for Quarkus

Source: https://quarkus.io/guides/quarkus-runtime-base-image

This Dockerfile shows how to use the `registry.access.redhat.com/ubi9/ubi-minimal:9.6` base image for Quarkus applications. It sets up the working directory, copies the application runner, exposes the port, and defines the entrypoint. This image is larger but provides a package manager for easier dependency installation.

```Dockerfile
FROM registry.access.redhat.com/ubi9/ubi-minimal:9.6
WORKDIR /work/
RUN chown 1001 /work \
    && chmod "g+rwX" /work \
    && chown 1001:root /work
COPY --chown=1001:root --chmod=0755 target/*-runner /work/application

EXPOSE 8080
USER 1001

CMD ["./application", "-Dquarkus.http.host=0.0.0.0"]
```

--------------------------------

### Schedule with Delayed Start Property Expression (Java)

Source: https://quarkus.io/guides/scheduler-reference

Configures the delayed start of a scheduled task using a property expression for the 'delayed' attribute. This allows the delay duration to be managed externally via configuration.

```Java
@Scheduled(every = "2s", delayed = "${myMethod.delay.expr}")
void everyTwoSeconds() { }
```

--------------------------------

### Add Security JPA Reactive Extension (CLI)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Command to add the security-jpa-reactive extension to a Quarkus project using the Quarkus CLI.

```Shell
quarkus extension add security-jpa-reactive
```

--------------------------------

### Verify quarkus-security-jpa Dependency (Gradle)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Verifies the inclusion of the quarkus-security-jpa dependency in a Gradle project's build.gradle file.

```Gradle
implementation("io.quarkus:quarkus-security-jpa")
```

--------------------------------

### Build Quarkus Application for Production

Source: https://quarkus.io/guides/resteasy-client

This command builds the Quarkus application using the Quarkus CLI, preparing it for deployment. It creates an executable JAR file.

```bash
quarkus build
```

--------------------------------

### Configure Quarkus Initialization Tasks

Source: https://quarkus.io/guides/index

This reference guide explains how to configure initialization tasks in Quarkus, based on the Jakarta Contexts and Dependency Injection 4.1 specification.

```Java
/*
 * This is a placeholder for Quarkus initialization tasks.
 * Example: Using @Startup annotation.
 */
// import jakarta.enterprise.context.ApplicationScoped;
// import jakarta.enterprise.event.Observes;
// import jakarta.enterprise.startup.Startup;
// import jakarta.enterprise.startup.StartupEvent;
//
// @ApplicationScoped
// public class MyInitializer {
//
//     public void onStartup(@Observes StartupEvent event) {
//         System.out.println("Quarkus application initialized!");
//     }
// }

```

--------------------------------

### Build Quarkus Application with Gradle

Source: https://quarkus.io/guides/getting-started

This command builds a Quarkus application using Gradle. It packages the application and its dependencies, preparing it for deployment.

```Shell
./gradlew build
```

--------------------------------

### Implement Custom Sampler using CDI in Quarkus

Source: https://quarkus.io/guides/opentelemetry-tracing

Provides a Java example of creating a custom OpenTelemetry sampler using CDI in Quarkus. The `Sampler` CDI bean is detected and used by the Quarkus OpenTelemetry extension. This example uses `JaegerRemoteSampler`.

```Java
@Singleton
public class CustomConfiguration {

    /** Creates a custom sampler for OpenTelemetry */
    @Produces
    @Singleton
    public Sampler sampler() {
        return JaegerRemoteSampler.builder()
        .setServiceName("my-service")
        .build();
    }
}
```

--------------------------------

### Add Security JPA Reactive Extension (Gradle)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Gradle command to add the security-jpa-reactive extension to an existing Gradle project.

```Shell
./gradlew addExtension --extensions='security-jpa-reactive'
```

--------------------------------

### Generate README.md with Qute Template

Source: https://quarkus.io/guides/extension-codestart

This snippet shows how to create a `README.md` file using a Qute template (`README.tpl.qute.md`). It includes a directive to incorporate standard information from a `readme-header` template, allowing for dynamic content inclusion based on codestart metadata.

```html
{#include readme-header /}

[Optionally, Here you may add information about how to use the example, settings, ...]
```

--------------------------------

### GDB Warning for Experimental Options

Source: https://quarkus.io/guides/native-reference

Shows an example warning message from GDB regarding the use of experimental options and suggests how to handle them by enabling or disabling them.

```gdb
Warning: The option '-H:ReflectionConfigurationResources=META-INF/native-image/io.micrometer/micrometer-core/reflect-config.json' is experimental and must be enabled via '-H:+UnlockExperimentalVMOptions' in the future.
```

--------------------------------

### Quarkus Development Commands

Source: https://quarkus.io/guides/resteasy

Provides commands to start a Quarkus application in development mode using different build tools (CLI, Maven, Gradle).

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Configure Mock Server with Setup Class

Source: https://quarkus.io/guides/kubernetes-client

This Java code shows how to configure the `KubernetesServer` using a separate setup class specified in the `@WithKubernetesTestServer` annotation. The `Setup` class implements `Consumer<KubernetesServer>` to define the mock server's behavior.

```java
import io.quarkus.test.junit.QuarkusTest;
import io.fabric8.kubernetes.client.server.mock.KubernetesServer;
import io.fabric8.kubernetes.api.model.PodList;
import java.util.function.Consumer;

@WithKubernetesTestServer(setup = MyTest.Setup.class)
@QuarkusTest
public class MyTest {

    public static class Setup implements Consumer<KubernetesServer> {

        @Override
        public void accept(KubernetesServer server) {
          server.expect().get().withPath("/api/v1/namespaces/test/pods")
            .andReturn(200, new PodList()).always();
        }
    }

    // tests
}
```

--------------------------------

### Compile Quarkus Application to Native Executable (CLI)

Source: https://quarkus.io/guides/stork

Compiles the Quarkus application into a native executable using the Quarkus CLI.

```bash
quarkus build --native
```

--------------------------------

### Package Quarkus Kafka Processor for JVM

Source: https://quarkus.io/guides/kafka-getting-started

Builds the Quarkus Kafka processor application in JVM mode using Maven. This command is typically run before deploying or running with Docker Compose.

```bash
mvn -f processor package
```

--------------------------------

### Quarkus Application with Error Handling

Source: https://quarkus.io/guides/lifecycle

Shows how to run a Quarkus application with custom logic and includes error handling for startup. The `Quarkus.run` method accepts a lambda to process exit codes and exceptions.

```Java
package com.acme;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(MyApp.class,
        (exitCode, exception) -> {
            // do whatever
        },
        args);
    }

    public static class MyApp implements QuarkusApplication {

        @Override
        public int run(String... args) throws Exception {
            System.out.println("Do startup logic here");
            Quarkus.waitForExit();
            return 0;
        }
    }
}
```

--------------------------------

### Java Stack Trace Example

Source: https://quarkus.io/guides/native-reference

A sample Java stack trace showing the call sequence within a Quarkus application, originating from a resource method and involving various internal Java and GraalVM components.

```java
#0  com.oracle.svm.core.UnmanagedMemoryUtil::copyLongsBackward(org.graalvm.word.Pointer *, org.graalvm.word.Pointer *, org.graalvm.word.UnsignedWord *) () at com/oracle/svm/core/UnmanagedMemoryUtil.java:169
#1  0x0000000000461e14 in com.oracle.svm.core.UnmanagedMemoryUtil::copyBackward(org.graalvm.word.Pointer *, org.graalvm.word.Pointer *, org.graalvm.word.UnsignedWord *) () at com/oracle/svm/core/UnmanagedMemoryUtil.java:110
#2  0x0000000000461dc8 in com.oracle.svm.core.UnmanagedMemoryUtil::copy(org.graalvm.word.Pointer *, org.graalvm.word.Pointer *, org.graalvm.word.UnsignedWord *) () at com/oracle/svm/core/UnmanagedMemoryUtil.java:67
#3  0x000000000045d3c0 in com.oracle.svm.core.JavaMemoryUtil::unsafeCopyMemory(java.lang.Object *, long, java.lang.Object *, long, long) () at com/oracle/svm/core/JavaMemoryUtil.java:276
#4  0x00000000013277de in jdk.internal.misc.Unsafe::copyMemory0 () at com/oracle/svm/core/jdk/SunMiscSubstitutions.java:125
#5  jdk.internal.misc.Unsafe::copyMemory(java.lang.Object *, long, java.lang.Object *, long, long) () at jdk/internal/misc/Unsafe.java:788
#6  0x00000000013b1a3f in jdk.internal.misc.Unsafe::copyMemory () at jdk/internal/misc/Unsafe.java:799
#7  sun.misc.Unsafe::copyMemory () at sun/misc/Unsafe.java:585
#8  org.acme.CrashResource::hello(void) () at org/acme/CrashResource.java:22

```

--------------------------------

### Package Quarkus Application (Gradle)

Source: https://quarkus.io/guides/redis

Builds the Quarkus application into an executable JAR file using Gradle.

```bash
./gradlew build
```

--------------------------------

### Configure MongoDB Connection String (Properties)

Source: https://quarkus.io/guides/mongodb

Sets the connection string for the MongoDB client. Examples are provided for a replica set and a single instance on localhost.

```Properties
# configure the mongoDB client for a replica set of two nodes
quarkus.mongodb.connection-string = mongodb://mongo1:27017,mongo2:27017
```

```Properties
# configure the mongoDB client for a single instance on localhost
quarkus.mongodb.connection-string = mongodb://localhost:27017
```

--------------------------------

### Create Blue HTTP Service with Quarkus

Source: https://quarkus.io/guides/stork

This Java code defines a Quarkus application that starts an HTTP server on a configurable port. The server responds to all requests with 'Hello from Blue!'. It utilizes Vert.x for asynchronous HTTP handling and MicroProfile Config for port configuration.

```Java
package org.acme.services;

import io.quarkus.runtime.StartupEvent;
import io.vertx.mutiny.core.Vertx;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class BlueService {

    @ConfigProperty(name = "blue-service-port", defaultValue = "9000") int port;

    /**
     * Start an HTTP server for the blue service.
     *
     * Note: this method is called on a worker thread, and so it is allowed to block.
     */
    public void init(@Observes StartupEvent ev, Vertx vertx) {
        vertx.createHttpServer()
                .requestHandler(req -> req.response().endAndForget("Hello from Blue!"))
                .listenAndAwait(port);
    }
}
```

--------------------------------

### Run Quarkus Application using CLI

Source: https://quarkus.io/guides/getting-started-dev-services

Launches the Quarkus application in development mode using the Quarkus CLI. This allows for live coding and hot deployment.

```bash
quarkus dev
```

--------------------------------

### Create Red HTTP Service with Quarkus

Source: https://quarkus.io/guides/stork

This Java code defines a Quarkus application that starts an HTTP server on a configurable port. The server responds to all requests with 'Hello from Red!'. It uses Vert.x for asynchronous HTTP handling and MicroProfile Config for port configuration.

```Java
package org.acme.services;

import io.quarkus.runtime.StartupEvent;
import io.vertx.mutiny.core.Vertx;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class RedService {
    @ConfigProperty(name = "red-service-port", defaultValue = "9001") int port;

    /**
     * Start an HTTP server for the red service.
     *
     * Note: this method is called on a worker thread, and so it is allowed to block.
     */
    public void init(@Observes StartupEvent ev, Vertx vertx) {
        vertx.createHttpServer()
                .requestHandler(req -> req.response().endAndForget("Hello from Red!"))
                .listenAndAwait(port);
    }

}
```

--------------------------------

### Deploy Quarkus Application on Kubernetes

Source: https://quarkus.io/guides/index

This guide covers how to deploy a native Quarkus application on Kubernetes. It details the necessary configurations and steps for Kubernetes deployment.

```Java
/*
 * This is a placeholder for Quarkus Kubernetes deployment.
 * Quarkus provides extensions for Kubernetes deployment.
 */
// Example: Maven command to build for Kubernetes
// mvn package -Dquarkus.package.type=native
// Then use kubectl apply -f deployment.yaml

```

--------------------------------

### Add Extensions to Quarkus Project via CLI

Source: https://quarkus.io/guides/security-openid-connect-client

Adds multiple Quarkus extensions to an existing project using the Quarkus CLI. This command is run from the project's base directory.

```bash
quarkus extension add oidc,rest-client-oidc-filter,rest-client-oidc-token-propagation,rest
```

--------------------------------

### Build Quarkus Project (Gradle)

Source: https://quarkus.io/guides/funqy-gcp-functions

Builds the Quarkus project using the Gradle wrapper script. This command compiles and packages the application for deployment.

```bash
./gradlew build
```

--------------------------------

### Create ServletBuildItem in Quarkus Deployment

Source: https://quarkus.io/guides/building-my-first-extension

This Java code snippet illustrates the creation of a ServletBuildItem within a Quarkus extension's deployment processor. It configures a Servlet named 'greeting-extension' mapped to the '/greeting' path, utilizing the GreetingExtensionServlet class.

```Java
package org.acme.greeting.extension.deployment;

import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.builditem.FeatureBuildItem;
import org.acme.greeting.extension.GreetingExtensionServlet;
import io.quarkus.undertow.deployment.ServletBuildItem;

class GreetingExtensionProcessor {

    private static final String FEATURE = "greeting-extension";

    @BuildStep
    FeatureBuildItem feature() {
        return new FeatureBuildItem(FEATURE);
    }

    @BuildStep
    ServletBuildItem createServlet() { __**(1)**
      ServletBuildItem servletBuildItem = ServletBuildItem.builder("greeting-extension", GreetingExtensionServlet.class.getName())
        .addMapping("/greeting")
        .build(); __**(2)**
      return servletBuildItem;
    }

}
```

--------------------------------

### Symmetric Secret Key JWK Example (JSON)

Source: https://quarkus.io/guides/security-jwt

Provides an example of a JSON Web Key (JWK) formatted symmetric secret key. This format is used for verifying token signatures with symmetric algorithms like HS256.

```JSON
{
 "keys": [
   {
     "kty":"oct",
     "kid":"secretKey",
     "k":"AyM1SysPpbyDfgZld3umj1qzKObwVMkoqQ-EstJQLr_T-1qS0gZH75aKtMN3Yj0iPS4hcgUuTwjAzZr1Z9CAow"
   }
 ]
}
```

--------------------------------

### Execute Logic on HTTP Server Start with Async CDI Observer

Source: https://quarkus.io/guides/http-reference

This example shows how to execute custom logic when the HTTP server starts by declaring an asynchronous CDI observer method. It listens for the `HttpServerStart` event, which is fired when the server begins listening on the configured port.

```Java
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.ObservesAsync;
import io.quarkus.vertx.http.HttpServerStart;

@ApplicationScoped
public class MyListener {

   void httpStarted(@ObservesAsync HttpServerStart start) {
      // ...notified when the HTTP server starts listening
   }
}
```

--------------------------------

### Configure Kubernetes Job Resource with Arguments

Source: https://quarkus.io/guides/picocli

Example of a Kubernetes Job resource generated by Quarkus, including custom arguments passed via `quarkus.kubernetes.arguments`.

```yaml
apiVersion: batch/v1
kind: Job
metadata:
  labels:
    app.kubernetes.io/name: app
    app.kubernetes.io/version: 0.1-SNAPSHOT
  name: app
spec:
  completionMode: NonIndexed
  suspend: false
  template:
    metadata:
      labels:
        app.kubernetes.io/name: app
        app.kubernetes.io/version: 0.1-SNAPSHOT
    spec:
      containers:
        - args:
            - A
            - B
          env:
            - name: KUBERNETES_NAMESPACE
              valueFrom:
                fieldRef:
                  fieldPath: metadata.namespace
          image: docker.io/user/app:0.1-SNAPSHOT
          imagePullPolicy: Always
          name: app
          ports:
            - containerPort: 8080
              name: http
              protocol: TCP
      restartPolicy: OnFailure
      terminationGracePeriodSeconds: 10
```

--------------------------------

### Launch Quarkus Application (CLI)

Source: https://quarkus.io/guides/smallrye-graphql

Provides commands to launch the Quarkus application in development mode using Maven, Gradle, or the Quarkus CLI.

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Build Quarkus Application (Gradle Wrapper)

Source: https://quarkus.io/guides/funqy-gcp-functions

Builds the Quarkus application using the Gradle wrapper. This command compiles the code and packages it for deployment.

```bash
./gradlew build
```

--------------------------------

### Run Quarkus Dev with Custom JFR Settings (CLI)

Source: https://quarkus.io/guides/jfr

Start the Quarkus development mode using the CLI and enable JFR with a custom configuration file. This command passes JVM arguments to start a recording with specific settings and output file.

```shell
quarkus dev -Djvm.args="-XX:StartFlightRecording=name=quarkus,settings=./custom-rest.jfc,dumponexit=true,filename=myrecording.jfr"
```

--------------------------------

### Configure Kafka Producer Property: bootstrap.servers

Source: https://quarkus.io/guides/kafka

This example configures the `bootstrap.servers` property, which is a comma-separated list of host:port pairs for establishing the initial connection to the Kafka cluster.

```properties
mp.messaging.outgoing.your-channel-name.bootstrap.servers=localhost:9092
```

--------------------------------

### Set Kafka Auto Offset Reset Policy

Source: https://quarkus.io/guides/kafka

Configures the behavior when no initial offset is found in Kafka. Accepted values are `earliest` (start from the beginning), `latest` (start from the end), and `none` (throw an error). The default is `latest`.

```properties
quarkus.kafka.auto.offset.reset=earliest
```

--------------------------------

### HTTP: Response to GET /conditional

Source: https://quarkus.io/guides/rest

This is an example HTTP response for a GET request to the `/conditional` endpoint. It indicates a successful retrieval (200 OK) and includes the `ETag` and `Last-Modified` headers, which are crucial for subsequent conditional requests.

```HTTP
HTTP/1.1 200 OK
Content-Type: text/plain;charset=UTF-8
ETag: "v1"
Last-Modified: Wed, 09 Dec 2020 16:10:19 GMT
Content-Length: 13

Some resource
```

--------------------------------

### Create Quarkus Kafka Processor (CLI)

Source: https://quarkus.io/guides/kafka-getting-started

Creates a new Quarkus project for a Kafka processor using the Quarkus CLI. It includes the messaging Kafka extension and is configured to not generate initial code.

```Shell
quarkus create app org.acme:kafka-quickstart-processor \
    --extension='messaging-kafka' \
    --no-code
```

--------------------------------

### Run PostgreSQL Instance (Shell)

Source: https://quarkus.io/guides/quartz

Starts the PostgreSQL database instance using Docker Compose. This command assumes a docker-compose.yml file is present in the current directory.

```Shell
docker-compose up postgres
```

--------------------------------

### Create Quarkus Maven Project with Security JPA (CLI)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Creates a new Quarkus Maven project using the Quarkus CLI with extensions for security JPA, PostgreSQL JDBC, REST, and Hibernate ORM with Panache. It also specifies to not include sample code.

```bash
quarkus create app org.acme:security-jpa-quickstart \
    --extension='security-jpa,jdbc-postgresql,rest,hibernate-orm-panache' \
    --no-code
cd security-jpa-quickstart
```

--------------------------------

### Compose Dev Services: Multi-Service Example

Source: https://quarkus.io/guides/compose-dev-services

Illustrates a more complex setup with multiple services (PostgreSQL, Redis, RabbitMQ) and dependencies, custom networks, and volumes using the Compose specification for Quarkus Dev Services.

```YAML
services:
  db:
    image: postgres:17
    ports:
      - '5432'
    environment:
      POSTGRES_USER: myuser
      POSTGRES_PASSWORD: mypassword
      POSTGRES_DB: mydb
    networks:
      - backend
    volumes:
      - postgres-data:/var/lib/postgresql/data

  cache:
    image: redis:7
    command: redis-server --save 60 1 --loglevel warning
    ports:
      - '6379'
    networks:
      - backend
    depends_on:
      - db

  message-broker:
    image: rabbitmq:3-management
    ports:
      - '5672'
      - '15672'
    networks:
      - backend
      - frontend
    environment:
      RABBITMQ_DEFAULT_USER: guest
      RABBITMQ_DEFAULT_PASS: guest

  api-gateway:
    image: nginx:latest
    ports:
      - '8080:80'
    networks:
      - frontend
    depends_on:
      - message-broker
    volumes:
      - ./nginx.conf:/etc/nginx/nginx.conf:ro

networks:
  backend:
  frontend:

volumes:
  postgres-data:
```

--------------------------------

### Quarkus OpenShift Startup Probe Exec Action

Source: https://quarkus.io/guides/deploying-to-openshift

Specifies the command to be executed for startup probes.

```properties
quarkus.openshift.startup-probe.exec-action=<command>
```

```env
QUARKUS_OPENSHIFT_STARTUP_PROBE_EXEC_ACTION=<command>
```

--------------------------------

### Add Security JPA Reactive Extension (Maven)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Maven command to add the security-jpa-reactive extension to an existing Maven project.

```Shell
./mvnw quarkus:add-extension -Dextensions='security-jpa-reactive'
```

--------------------------------

### Minimal Pulsar Connector Configuration

Source: https://quarkus.io/guides/pulsar

Example configuration for the SmallRye Pulsar connector in Quarkus, setting the service URL and defining an incoming channel named 'prices'.

```properties
%prod.pulsar.client.serviceUrl=pulsar:6650
mp.messaging.incoming.prices.connector=smallrye-pulsar
```

--------------------------------

### HTTP: Conditional GET Request

Source: https://quarkus.io/guides/rest

This example shows a conditional GET request. By including the `If-Modified-Since` header with a date matching the resource's last modification, the client is checking if the resource has been updated since that specific time.

```HTTP
GET /conditional HTTP/1.1
Host: localhost:8080
If-Modified-Since: Wed, 09 Dec 2020 16:10:19 GMT
```

--------------------------------

### Micrometer Example Source Reference (YAML)

Source: https://quarkus.io/guides/doc-reference

Provides the YAML configuration for the Micrometer example, specifying the source Java file and the desired target filename for documentation.

```yaml
examples:
- source: integration-tests/micrometer-prometheus/src/main/java/io/quarkus/doc/micrometer/ExampleResource.java
  target: telemetry-micrometer-tutorial-example-resource.java
```

--------------------------------

### Run Quarkus Application in Development Mode

Source: https://quarkus.io/guides/building-my-first-extension

Starts the Quarkus application in development mode using the 'quarkus:dev' Maven goal. This command also displays application logs, including the Quarkus version, startup time, and installed extensions.

```bash
$ mvn quarkus:dev
[INFO] Scanning for projects...
[INFO] 
[INFO] -----------------------< org.acme:greeting-app >------------------------
[INFO] Building greeting-app 1.0.0-SNAPSHOT
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- maven-compiler-plugin:3.14.0:compile (default-compile) @ greeting-app ---
[INFO] Nothing to compile - all classes are up to date
[INFO] 
[INFO] --- quarkus-maven-plugin:3.26.3:dev (default-cli) @ greeting-app ---
Listening for transport dt_socket at address: 5005
__  ____  __  _____   ___  __ ____  ______
 --/ __ \/ / / / _ | / _ \/ //_/ / / / __/
 -/ /_/ / /_/ / __ |/ , _/ ,< / /_/ /\ \
--\___\_\____/_/ |_/_/|_/_/|_|\____/___/
2022-11-20 04:25:36,885 INFO  [io.quarkus] (Quarkus Main Thread) greeting-app 1.0.0-SNAPSHOT on JVM (powered by Quarkus 3.26.3) started in 4.591s. Listening on: http://localhost:8080
2022-11-20 04:25:36,911 INFO  [io.quarkus] (Quarkus Main Thread) Profile dev activated. Live Coding activated.
2022-11-20 04:25:36,913 INFO  [io.quarkus] (Quarkus Main Thread) Installed features: [cdi, greetin-extension, resteasy-reactive, smallrye-context-propagation, vertx]
```

--------------------------------

### Add Quarkus REST Extension (Gradle)

Source: https://quarkus.io/guides/grpc-getting-started

This Gradle snippet adds the Quarkus REST extension to your `build.gradle` file. This dependency is necessary because the `quarkus-grpc` extension is built upon the reactive programming model.

```Gradle
implementation("io.quarkus:quarkus-rest")
```

--------------------------------

### Build Quarkus Native Image

Source: https://quarkus.io/guides/native-reference

Package the Quarkus application into a native executable, skipping tests. This command uses Maven and is essential for creating the native image.

```bash
./mvnw package -DskipTests -Dnative
```

--------------------------------

### Create Quarkus Kafka Processor (Maven)

Source: https://quarkus.io/guides/kafka-getting-started

Creates a new Quarkus project for a Kafka processor using Maven. It specifies the Quarkus Maven plugin, group ID, artifact ID, and includes the messaging Kafka extension, with no initial code generation.

```Shell
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=kafka-quickstart-processor \
    -Dextensions='messaging-kafka' \
    -DnoCode
```

--------------------------------

### Access Quarkus REST Endpoint

Source: https://quarkus.io/guides/getting-started

Demonstrates how to access the '/hello' REST endpoint of a running Quarkus application using `curl`. It also explains the use of `-w "\n"` for cleaner output.

```Shell
$ curl -w "\n" http://localhost:8080/hello
```

--------------------------------

### Verify quarkus-security-jpa-reactive Dependency (Maven)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Verifies the inclusion of the quarkus-security-jpa-reactive dependency in a Maven project's pom.xml.

```XML
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-security-jpa-reactive</artifactId>
</dependency>
```

--------------------------------

### Enable Quarkus Basic Authentication

Source: https://quarkus.io/guides/security-getting-started-tutorial

Enables the built-in Quarkus Basic authentication mechanism. This is often a fallback when no other authentication methods are configured.

```Properties
quarkus.http.auth.basic=true
```

--------------------------------

### Push Container Image with Quarkus CLI

Source: https://quarkus.io/guides/cli-tooling

Command to push a container image to a specified registry using the Quarkus CLI. Requires registry details and credentials.

```bash
quarkus image push --registry=<image registry> --registry-username=<registry username> --registry-password-stdin
```

--------------------------------

### Quarkus Build Command

Source: https://quarkus.io/guides/lifecycle

Command to build the Quarkus application for deployment.

```bash
quarkus build
```

--------------------------------

### Manage Quarkus Scheduler Implementations

Source: https://quarkus.io/guides/all-builditems

This section details build items for the Quarkus Scheduler. It covers discovering and managing different `io.quarkus.scheduler.Scheduler` implementations, including priority sorting and forced startup modes.

```Java
io.quarkus.scheduler.deployment.DiscoveredImplementationsBuildItem
java.lang.String autoImplementation
java.util.Set<String> implementations
boolean useCompositeScheduler
```

```Java
io.quarkus.scheduler.deployment.ForceStartSchedulerBuildItem
```

```Java
io.quarkus.scheduler.deployment.SchedulerImplementationBuildItem
java.lang.String implementation
org.jboss.jandex.DotName schedulerBeanClass
int priority
```

--------------------------------

### Properties Configuration for GraphQL Client Headers

Source: https://quarkus.io/guides/smallrye-graphql-client

Demonstrates how to configure custom HTTP headers for a GraphQL client instance. This example shows how to add an authorization header.

```properties
quarkus.smallrye-graphql-client.star-wars-typesafe.header.HEADER-KEY=HEADER-VALUE
```

--------------------------------

### Create Quarkus Project with Stork (Maven)

Source: https://quarkus.io/guides/stork

This Maven command creates a new Quarkus project named 'stork-quickstart' in the 'org.acme' group. It includes the 'quarkus-rest-client', 'quarkus-rest', and 'quarkus-smallrye-stork' extensions and skips code generation. The command then changes the directory to the newly created project.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=stork-quickstart \
    -Dextensions='quarkus-rest-client,quarkus-rest,quarkus-smallrye-stork' \
    -DnoCode
cd stork-quickstart
```

--------------------------------

### Fruit Resource Class Definition

Source: https://quarkus.io/guides/getting-started-reactive

Defines the basic structure of the reactive FruitResource class in Quarkus, including necessary imports and annotations.

```Java
package org.acme.hibernate.orm.panache;

import java.util.List;

import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Path;

@Path("/fruits")
@ApplicationScoped
public class FruitResource {

}
```

--------------------------------

### Build and Run Quarkus Project

Source: https://quarkus.io/guides/funqy-http

Use the Maven command `mvn clean quarkus:dev` to build your Quarkus project and start it in development mode. This command compiles the code, resolves dependencies, and launches the application, making your Funqy functions accessible.

```Bash
mvn clean quarkus:dev
```

--------------------------------

### Remove Extensions from Project

Source: https://quarkus.io/guides/cli-tooling

Removes one or more extensions from your Quarkus project using the 'remove' or 'rm' subcommand.

```bash
quarkus ext rm kubernetes
```

--------------------------------

### Run Quarkus with JFR Enabled (CLI)

Source: https://quarkus.io/guides/jfr

Starts the Quarkus application in development mode with Java Flight Recorder enabled. The JFR recording is configured to start automatically, be named 'quarkus', and dump its content to 'myrecording.jfr' upon application exit.

```Shell
quarkus dev -Djvm.args="-XX:StartFlightRecording=name=quarkus,dumponexit=true,filename=myrecording.jfr"
```

--------------------------------

### Verify quarkus-security-jpa Dependency (Maven)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Verifies the inclusion of the quarkus-security-jpa dependency in a Maven project's pom.xml.

```XML
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-security-jpa</artifactId>
</dependency>
```

--------------------------------

### Build Quarkus Application with Maven

Source: https://quarkus.io/guides/getting-started

This command builds a Quarkus application using Maven. It packages the application and its dependencies, preparing it for deployment.

```Shell
./mvnw install
```

--------------------------------

### Shell: Install Build Tools and Dependencies

Source: https://quarkus.io/guides/building-native-image

This shell script snippet, executed within the Dockerfile, installs essential build tools like 'make' and 'gcc' using 'microdnf'. It also downloads, extracts, and compiles the musl C library and zlib for static linking, preparing the environment for native image compilation.

```Shell
microdnf install make gcc -y
mkdir /musl && \
    curl -L -o musl.tar.gz https://more.musl.cc/11.2.1/x86_64-linux-musl/x86_64-linux-musl-native.tgz && \
    tar -xvzf musl.tar.gz -C /musl --strip-components 1 && \
    curl -L -o zlib.tar.gz https://github.com/madler/zlib/releases/download/v1.2.13/zlib-1.2.13.tar.gz && \
    mkdir zlib && tar -xvzf zlib.tar.gz -C zlib --strip-components 1 && \
    cd zlib && ./configure --static --prefix=/musl && \
    make && make install && \
    cd .. && rm -rf zlib && rm -f zlib.tar.gz && rm -f musl.tar.gz
ENV PATH="/musl/bin:${PATH}"
```

--------------------------------

### Run Quarkus with JFR Enabled (Gradle)

Source: https://quarkus.io/guides/jfr

Starts the Quarkus application in development mode using Gradle, with Java Flight Recorder enabled. The JVM arguments are passed to ensure JFR starts, is named 'quarkus', and dumps its recording to 'myrecording.jfr' upon termination.

```Shell
./gradlew --console=plain quarkusDev -Djvm.args="-XX:StartFlightRecording=name=quarkus,dumponexit=true,filename=myrecording.jfr"
```

--------------------------------

### Override Kubeconfig for Kubernetes Dev Services

Source: https://quarkus.io/guides/kubernetes-dev-services

By default, Dev Services for Kubernetes will not start if a kubeconfig file is found. Setting this property to true will override this behavior and force Dev Services to start. This configuration is fixed at build time.

```properties
quarkus.kubernetes-client.devservices.override-kubeconfig=true
```

--------------------------------

### Configure OTLP gRPC Endpoint via JVM Args (Gradle)

Source: https://quarkus.io/guides/opentelemetry-metrics

Starts the Quarkus application with a specified OpenTelemetry OTLP gRPC endpoint configured via JVM arguments using Gradle.

```shell
./gradlew --console=plain quarkusDev -Djvm.args="-Dquarkus.otel.exporter.otlp.endpoint=http://localhost:4317"
```

--------------------------------

### Example YAML Configuration (Quoted Category)

Source: https://quarkus.io/guides/config-yaml

This YAML snippet shows how to configure a log category with a name that requires quotes.

```yaml
# For configuration property names that use quotes, do not split the string inside the quotes
quarkus:
  log:
    category:
      "io.quarkus.category":
        level: INFO
```

--------------------------------

### Build Native Executable with Docker (Gradle)

Source: https://quarkus.io/guides/jms

Command to build a native executable using Docker with Gradle, bypassing local GraalVM installation.

```bash
./gradlew build -Dquarkus.native.enabled=true -Dquarkus.native.container-build=true
```

--------------------------------

### Configure Datasource and Liquibase (application.properties)

Source: https://quarkus.io/guides/liquibase

Sets up the PostgreSQL datasource connection details and enables automatic schema migration at application startup.

```properties
# configure your datasource
quarkus.datasource.db-kind=postgresql
quarkus.datasource.username=sarah
quarkus.datasource.password=connor
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/mydatabase

# Liquibase minimal config properties
quarkus.liquibase.migrate-at-start=true

# Liquibase optional config properties
# quarkus.liquibase.change-log=db/changeLog.xml
# quarkus.liquibase.validate-on-migrate=true
# quarkus.liquibase.clean-at-start=false
# quarkus.liquibase.database-change-log-lock-table-name=DATABASECHANGELOGLOCK
# quarkus.liquibase.database-change-log-table-name=DATABASECHANGELOG
# quarkus.liquibase.contexts=Context1,Context2
# quarkus.liquibase.labels=Label1,Label2
# quarkus.liquibase.default-catalog-name=DefaultCatalog
# quarkus.liquibase.default-schema-name=DefaultSchema
# quarkus.liquibase.liquibase-catalog-name=liquibaseCatalog
# quarkus.liquibase.liquibase-schema-name=liquibaseSchema
# quarkus.liquibase.liquibase-tablespace-name=liquibaseSpace
```

--------------------------------

### Specify Dev Services Container Command

Source: https://quarkus.io/guides/reactive-sql-clients

Defines the command used to start the container for container-based Dev Service providers. This is ignored for non-container databases.

```properties
quarkus.datasource.devservices.command=your-command
quarkus.datasource."datasource-name".devservices.command=your-command
```

```bash
export QUARKUS_DATASOURCE_DEVSERVICES_COMMAND=your-command
```

--------------------------------

### Configure OTLP gRPC Endpoint via JVM Args (Maven)

Source: https://quarkus.io/guides/opentelemetry-metrics

Starts the Quarkus application with a specified OpenTelemetry OTLP gRPC endpoint configured via JVM arguments using Maven.

```shell
./mvnw quarkus:dev -Djvm.args="-Dquarkus.otel.exporter.otlp.endpoint=http://localhost:4317"
```

--------------------------------

### Build Native Executable with Maven

Source: https://quarkus.io/guides/rest-client

Builds a native executable for the Quarkus application using Maven, optimizing for performance and reduced startup time.

```bash
./mvnw install -Dnative
```

--------------------------------

### Start Quarkus Application with Dev Services (CLI)

Source: https://quarkus.io/guides/security-openid-connect-dev-services

This command starts the Quarkus application in development mode, automatically enabling Dev Services for Keycloak if the OIDC extension is present and no auth-server-url is configured. It simplifies the setup by providing a running Keycloak instance.

```Shell
quarkus dev
```

--------------------------------

### Build Quarkus Container Image with Buildpacks

Source: https://quarkus.io/guides/cli-tooling

Builds a container image for your Quarkus project using Cloud Native Buildpacks, allowing for custom builder image specification.

```bash
quarkus image build buildpack --builder-image <your builder image>
```

--------------------------------

### Create Quarkus Kafka Producer (Maven)

Source: https://quarkus.io/guides/kafka-getting-started

Creates a new Quarkus project for a Kafka producer using Maven. It specifies the Quarkus Maven plugin, group ID, artifact ID, and includes extensions for REST Jackson and messaging Kafka, with no initial code generation.

```Shell
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=kafka-quickstart-producer \
    -Dextensions='rest-jackson,messaging-kafka' \
    -DnoCode
```

--------------------------------

### Configure Kafka Key Serialization

Source: https://quarkus.io/guides/kafka

Defines the serializer class used for the record's key. An example is org.apache.kafka.common.serialization.StringSerializer.

```properties
key.serializer=org.apache.kafka.common.serialization.StringSerializer
```

--------------------------------

### PostgreSQL Query Pipelining Example

Source: https://quarkus.io/guides/reactive-sql-clients

Illustrates how to use query pipelining with the PostgreSQL reactive client in Quarkus. This example fetches favorite fruit and vegetable names concurrently using separate queries on the same connection, improving performance by sending requests without waiting for individual responses.

```Java
import jakarta.inject.Inject;

import io.smallrye.mutiny.Uni;
import io.vertx.mutiny.sqlclient.Pool;

public class PipeliningExample {

    @Inject
    Pool client;

    public Uni<String> favoriteFruitAndVegetable() {
        // Explicitly acquire a connection
        return client.withConnection(conn -> {
            Uni<String> favoriteFruit = conn.query("SELECT name FROM fruits WHERE preferred IS TRUE").execute()
                    .onItem().transform(rows -> rows.iterator().next().getString("name"));
            Uni<String> favoriteVegetable = conn.query("SELECT name FROM vegetables WHERE preferred IS TRUE").execute()
                    .onItem().transform(rows -> rows.iterator().next().getString("name"));
            // favoriteFruit and favoriteVegetable unis will be subscribed at the same time
            return Uni.combine().all().unis(favoriteFruit, favoriteVegetable)
                    .combinedWith(PipeliningExample::formatMessage);
        });
    }

    private static String formatMessage(String fruit, String vegetable) {
        return String.format("The favorite fruit is %s and the favorite vegetable is %s", fruit, vegetable);
    }
}
```

--------------------------------

### Build Quarkus Container Image

Source: https://quarkus.io/guides/cli-tooling

Builds a container image for your Quarkus project without modifying project configuration. Supports various build backends like Docker, Buildpacks, Jib, and OpenShift.

```bash
quarkus image build
```

--------------------------------

### Override OpenAPI Version

Source: https://quarkus.io/guides/openapi-swaggerui

Allows overriding the OpenAPI version in the schema document. For example, to set it to '3.0.0'.

```properties
quarkus.smallrye-openapi.open-api-version=3.0.0
```

--------------------------------

### Quarkus AMQP 1.0 Producer Setup

Source: https://quarkus.io/guides/amqp

This snippet shows the Maven dependency for integrating Quarkus with AMQP 1.0 messaging. It requires the `quarkus-messaging-amqp` extension.

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-messaging-amqp</artifactId>
</dependency>
```

--------------------------------

### Running Quarkus Tests with Maven

Source: https://quarkus.io/guides/getting-started

Command to execute all tests in a Quarkus project using the Maven wrapper.

```Shell
./mvnw test
```

--------------------------------

### Add Extensions to Project

Source: https://quarkus.io/guides/cli-tooling

Adds one or more extensions to your Quarkus project. Extensions can be added individually by name or by using glob patterns to match multiple extensions.

```bash
quarkus ext add kubernetes health
```

```bash
quarkus ext add smallrye-*
```

--------------------------------

### Selecting Tests with Gradle Command Line

Source: https://quarkus.io/guides/continuous-testing

This example shows how to select specific tests to run using a Gradle command-line option. This approach takes precedence over the configured include/exclude patterns.

```Gradle
gradle quarkus[Dev|Test] --tests <test-name>
```

--------------------------------

### Run Quarkus with JFR Enabled (Maven)

Source: https://quarkus.io/guides/jfr

Executes the Quarkus Maven plugin to start the application in development mode with Java Flight Recorder enabled. The JVM arguments specify that JFR should start, be named 'quarkus', and save its recording to 'myrecording.jfr' when the application stops.

```Shell
./mvnw quarkus:dev -Djvm.args="-XX:StartFlightRecording=name=quarkus,dumponexit=true,filename=myrecording.jfr"
```

--------------------------------

### Quarkus Application Properties Configuration

Source: https://quarkus.io/guides/config-reference

Shows how to configure Quarkus applications using the application.properties file, which can be placed in various locations like src/main/resources or target/config. This example sets a custom greeting message and the HTTP port for the Quarkus application.

```properties
greeting.message=hello
quarkus.http.port=9090
```

--------------------------------

### Quarkus REST Resource

Source: https://quarkus.io/guides/config

A basic Quarkus REST resource with a GET endpoint that returns a plain text message.

```java
package org.acme.config;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/greeting")
public class GreetingResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello RESTEasy";
    }
}
```

--------------------------------

### Package Quarkus Application

Source: https://quarkus.io/guides/scheduler

Shows commands to build the Quarkus application for execution, using Maven, Gradle, or the Quarkus CLI.

```Shell
quarkus build
```

```Shell
./mvnw install
```

```Shell
./gradlew build
```

--------------------------------

### Compile Quarkus Application in JVM Mode

Source: https://quarkus.io/guides/security-getting-started-tutorial

Commands to compile a Quarkus application in JVM mode. This prepares the application for execution.

```cli
quarkus build
```

```maven
./mvnw install
```

```gradle
./gradlew build
```

--------------------------------

### Bootstrap Quarkus Project with Maven

Source: https://quarkus.io/guides/stork-kubernetes

Generates a Quarkus project using the Maven command-line interface, including the quarkus-rest-client, quarkus-rest, and quarkus-smallrye-stork extensions. The `-DnoCode` parameter ensures no example code is created.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=stork-kubernetes-quickstart \
    -Dextensions='quarkus-rest-client,quarkus-rest,quarkus-smallrye-stork' \
    -DnoCode
cd stork-kubernetes-quickstart
```

--------------------------------

### Sync Plugins

Source: https://quarkus.io/guides/cli-tooling

Synchronizes the Quarkus CLI plugin catalog to remove stale plugins and discover new ones. This command can also be executed implicitly.

```bash
quarkus plugin sync
```

--------------------------------

### Introspect GraphQL Schema (curl)

Source: https://quarkus.io/guides/smallrye-graphql

Demonstrates how to introspect the complete GraphQL API schema by making a GET request to the /graphql/schema.graphql endpoint.

```Shell
curl http://localhost:8080/graphql/schema.graphql
```

--------------------------------

### Access OpenAPI Specification

Source: https://quarkus.io/guides/openapi-swaggerui

Example of accessing the default OpenAPI v3 specification endpoint for a Quarkus application using curl.

```Shell
$ curl http://localhost:8080/q/openapi
```

--------------------------------

### Keycloak Dev Services Startup Log Example

Source: https://quarkus.io/guides/security-openid-connect-dev-services

This log output indicates that Quarkus Dev Services for Keycloak has successfully started. It shows the process of waiting for the Keycloak container to become available and confirms the successful initialization of the Keycloak Dev Services.

```Log
KeyCloak Dev Services Starting:
2021-11-02 17:14:24,864 INFO  [org.tes.con.wai.str.HttpWaitStrategy] (build-10) /unruffled_agnesi: Waiting for 60 seconds for URL: http://localhost:32781 (where port 32781 maps to container port 8080)
2021-11-02 17:14:44,170 INFO  [io.qua.oid.dep.dev.key.KeycloakDevServicesProcessor] (build-10) Dev Services for Keycloak started.
```

--------------------------------

### Generated gRPC Java Classes

Source: https://quarkus.io/guides/grpc-getting-started

This shows the directory structure and file names of the Java classes generated by the Quarkus build process from the `helloworld.proto` file. These include service interfaces, client stubs, and message classes.

```text
target/generated-sources/grpc
└── io
    └── quarkus
        └── example
            ├── Greeter.java
            ├── GreeterBean.java
            ├── GreeterClient.java
            ├── GreeterGrpc.java
            ├── HelloReply.java
            ├── HelloReplyOrBuilder.java
            ├── HelloRequest.java
            ├── HelloRequestOrBuilder.java
            ├── HelloWorldProto.java
            └── MutinyGreeterGrpc.java
```

--------------------------------

### Run Quarkus Application with Gradle

Source: https://quarkus.io/guides/security-oauth2

This command shows how to run the Quarkus application in development mode using Gradle. It starts the application with verbose console output.

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Maven Dependencies for Quarkus Testing

Source: https://quarkus.io/guides/getting-started-testing

Includes `quarkus-junit5` for the testing framework and `rest-assured` for convenient HTTP endpoint testing.

```xml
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
```

--------------------------------

### Build Quarkus Application (Gradle)

Source: https://quarkus.io/guides/resteasy-client-multipart

Command to build the Quarkus application for production using Gradle.

```Shell
./gradlew build
```

--------------------------------

### Run Quarkus App with CLI

Source: https://quarkus.io/guides/kafka-schema-registry-json-schema

Starts the Quarkus application in development mode using the Quarkus CLI. This is a direct command to launch the application for development purposes.

```bash
quarkus dev
```

--------------------------------

### Gradle Dependencies for Quarkus Lambda

Source: https://quarkus.io/guides/aws-lambda

Example Gradle dependencies for a Quarkus project targeting AWS Lambda. Includes necessary Quarkus extensions for REST and Lambda integration.

```gradle
dependencies {
    implementation enforcedPlatform("${quarkusPlatformGroupId}:${quarkusPlatformArtifactId}:${quarkusPlatformVersion}")
    implementation 'io.quarkus:quarkus-resteasy'
    implementation 'io.quarkus:quarkus-amazon-lambda'

    testImplementation 'io.quarkus:quarkus-junit5'
    testImplementation 'io.rest-assured:rest-assured'
}
```

--------------------------------

### Configure Quarkus Maven Plugin for gRPC Code Generation

Source: https://quarkus.io/guides/grpc-getting-started

This XML configuration snippet for `pom.xml` enables the `quarkus-maven-plugin` to generate gRPC code. It includes goals for building, generating code, and generating test code from proto files.

```XML
<build>
    <plugins>
        <plugin>
            <groupId>io.quarkus</groupId>
            <artifactId>quarkus-maven-plugin</artifactId>
            <version>${quarkus-plugin.version}</version>
            <extensions>true</extensions>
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
```

--------------------------------

### Use Podman with Quarkus

Source: https://quarkus.io/guides/index

This guide explains how to use Podman, a daemonless and rootless container engine, with Quarkus applications. It covers building and running containerized Quarkus applications using Podman.

```Shell
# Build a container image using Podman
podman build -t my-quarkus-app .

# Run the container
podman run -p 8080:8080 my-quarkus-app
```

--------------------------------

### Build Quarkus Native Executable

Source: https://quarkus.io/guides/rest-json

Illustrates the commands to build a native executable for a Quarkus application using Maven and Gradle. Native executables offer faster startup times and lower memory consumption.

```CLI
quarkus build --native
```

```CLI
./mvnw install -Dnative
```

```CLI
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Define Kotlin Entity with Panache

Source: https://quarkus.io/guides/hibernate-orm-panache-kotlin

Example of a Kotlin entity class extending PanacheEntity, simplifying database interactions.

```kotlin
@Entity
class Person: PanacheEntity() {
    lateinit var name: String
    lateinit var birth: LocalDate
    lateinit var status: Status
}
```

--------------------------------

### Liquibase Changelog XML Example

Source: https://quarkus.io/guides/liquibase

Defines a database table named 'quarkus' with an 'ID' and 'NAME' column using Liquibase's XML format.

```xml
<?xml version="1.1" encoding="UTF-8" standalone="no"?>
<databaseChangeLog xmlns="http://www.liquibase.org/xml/ns/dbchangelog"
    xmlns:ext="http://www.liquibase.org/xml/ns/dbchangelog-ext"
    xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
    xsi:schemaLocation="http://www.liquibase.org/xml/ns/dbchangelog-ext
    https://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-ext.xsd
    http://www.liquibase.org/xml/ns/dbchangelog
    https://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-latest.xsd">

    <changeSet author="quarkus" id="1">
        <createTable tableName="quarkus">
            <column name="ID" type="VARCHAR(255)">
                <constraints nullable="false"/>
            </column>
            <column name="NAME" type="VARCHAR(255)"/>
        </createTable>
    </changeSet>
</databaseChangeLog>
```

--------------------------------

### Run Quarkus Tests with Maven

Source: https://quarkus.io/guides/security-getting-started-tutorial

Command to execute all tests in a Quarkus project using Maven. This command will compile the project and run the tests, including those that rely on Dev Services.

```shell
./mvnw test
```

--------------------------------

### GraphQL Queries for Heroes (GraphQL)

Source: https://quarkus.io/guides/smallrye-graphql

Provides example GraphQL queries to fetch heroes. One query uses the default surname, while the other specifies a surname.

```GraphQL
query heroWithDefaultSurname {
  heroesWithSurname{
    name
    surname
    lightSaber
  }
}
```

```GraphQL
query heroWithSurnames {
  heroesWithSurname(surname: "Vader") {
    name
    surname
    lightSaber
  }
}
```

--------------------------------

### Create Quarkus Project with REST Client (Maven)

Source: https://quarkus.io/guides/rest-client

Creates a new Quarkus application using Maven, including the REST Client Jackson extension. It also navigates into the created project directory.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=rest-client-quickstart \
    -Dextensions='rest-jackson,rest-client-jackson' \
    -DnoCode
cd rest-client-quickstart
```

--------------------------------

### Automatic Agroal Connection Pool Integration in Quarkus

Source: https://quarkus.io/guides/hibernate-orm

Quarkus automatically includes the Agroal connection pool. Datasource configuration is handled as shown in examples, and Hibernate ORM is set up to use Agroal. More information on the connection pool is in the Quarkus Datasources guide.

```Java
import io.agroal.api.AgroalDataSource;
import jakarta.inject.Inject;

public class MyRepository {

    @Inject
    AgroalDataSource defaultDataSource;

    // ... use defaultDataSource ...
}
```

--------------------------------

### Configure OTLP gRPC Endpoint via JVM Args (CLI)

Source: https://quarkus.io/guides/opentelemetry-metrics

Starts the Quarkus application with a specified OpenTelemetry OTLP gRPC endpoint configured via JVM arguments using the Quarkus CLI.

```shell
quarkus dev -Djvm.args="-Dquarkus.otel.exporter.otlp.endpoint=http://localhost:4317"
```

--------------------------------

### Build Quarkus Application (Gradle)

Source: https://quarkus.io/guides/security-keycloak-authorization

Command to build the Quarkus application using Gradle.

```bash
./gradlew build
```

--------------------------------

### Configure Quarkus CLI Alias for Autocompletion

Source: https://quarkus.io/guides/cli-tooling

Configures an alias for the Quarkus CLI command (e.g., 'q') and updates the autocompletion to include the alias.

```bash
alias q=quarkus
complete -F _complete_quarkus q
```

--------------------------------

### Create Quarkus Project with OpenTelemetry (CLI)

Source: https://quarkus.io/guides/opentelemetry-tracing

Creates a new Quarkus application using the Quarkus CLI, including the REST extension and OpenTelemetry support. It also navigates into the created project directory.

```Shell
quarkus create app org.acme:opentelemetry-quickstart \
    --extension='rest,quarkus-opentelemetry' \
    --no-code
cd opentelemetry-quickstart
```

--------------------------------

### Run Quarkus Application (CLI, Maven, Gradle)

Source: https://quarkus.io/guides/getting-started

Provides commands to run a Quarkus application in development mode using the command-line interface (CLI), Maven, or Gradle. This allows for live reloading of changes.

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Add Quarkus gRPC Extension (Maven)

Source: https://quarkus.io/guides/grpc-getting-started

This snippet shows how to add the Quarkus gRPC extension to your Maven project's `pom.xml` file. This dependency is essential for enabling gRPC functionality in your Quarkus application.

```XML
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-grpc</artifactId>
</dependency>
```

--------------------------------

### Configure Dynamic GraphQL Client URL

Source: https://quarkus.io/guides/smallrye-graphql-client

Specifies the GraphQL endpoint URL for a named dynamic GraphQL client, named 'star-wars-dynamic' in this example.

```properties
quarkus.smallrye-graphql-client.star-wars-dynamic.url=https://swapi-graphql.netlify.app/graphql
```

--------------------------------

### Start Quarkus Development Server (CLI)

Source: https://quarkus.io/guides/gradle-tooling

Starts the Quarkus development server using the CLI. This command enables a productive development environment.

```CLI
quarkus dev
```

--------------------------------

### Create Fruit (Reactive)

Source: https://quarkus.io/guides/getting-started-reactive

Creates a new fruit in the database within a transaction. It uses Quarkus Panache and returns a Uni<RestResponse<Fruit>> with a 201 status.

```Java
@POST
public Uni<RestResponse<Fruit>> create(Fruit fruit) {
    return Panache.withTransaction(fruit::persist).replaceWith(RestResponse.status(CREATED, fruit));
}
```

--------------------------------

### Automatic Transaction Manager Integration in Quarkus

Source: https://quarkus.io/guides/hibernate-orm

Quarkus automatically injects the Narayana Transaction Manager reference. This dependency is included transitively via the Hibernate ORM extension, requiring no manual setup. Configuration is optional, with details available in the Quarkus Transactions guide.

```Java
import jakarta.transaction.TransactionManager;
import jakarta.inject.Inject;

public class MyService {

    @Inject
    TransactionManager transactionManager;

    // ... use transactionManager ...
}
```

--------------------------------

### GDB Stack Trace Example for Quarkus Native Executable

Source: https://quarkus.io/guides/native-reference

This snippet shows a typical GDB stack trace when debugging a Quarkus native executable, highlighting calls related to thread startup and memory mapping.

```gdb
#18 0x0000000000462ab0 in com.oracle.svm.core.code.IsolateEnterStub::PosixPlatformThreads_pthreadStartRoutine_38d96cbc1a188a6051c29be1299afe681d67942e (__0=<optimized out>) at com/oracle/svm/core/code/IsolateEnterStub.java:1
#19 0x00007ffff7e4714d in start_thread (arg=<optimized out>) at pthread_create.c:442
#20 0x00007ffff7ec8950 in clone3 () at ../sysdeps/unix/sysv/linux/x86_64/clone3.S:81
```

--------------------------------

### Produce ServiceStartBuildItem for Quarkus Extensions

Source: https://quarkus.io/guides/writing-extensions

This Java code snippet shows how an extension author can produce a `ServiceStartBuildItem` within a Quarkus build step. This signals that a runtime service is starting and ensures it completes before a `StartupEvent` is sent.

```Java
// TestProcessor#startRuntimeService
    @BuildStep
    @Record(RUNTIME_INIT)
    ServiceStartBuildItem startRuntimeService(TestRecorder recorder, ShutdownContextBuildItem shutdownContextBuildItem,
            RuntimeServiceBuildItem serviceBuildItem) throws IOException {
...
        return new ServiceStartBuildItem("RuntimeXmlConfigService");
    }
```

--------------------------------

### Micrometer Counter: Convenience Method (Java)

Source: https://quarkus.io/guides/telemetry-micrometer

Creates a counter using a convenience method on MeterRegistry. This example shows a counter named 'example.prime.number' with a dimensional tag.

```Java
registry.counter("example.prime.number", "type", "prime");
```

--------------------------------

### Dynamic Config Keys in Quarkus Codestarts

Source: https://quarkus.io/guides/extension-codestart

Lists dynamic configuration keys available within Quarkus codestarts. These keys provide runtime information such as generation time, selected extensions, and provided code details, which can be used in templates.

```Properties
gen-info.time = generation time (in milliseconds)
input.selected-extensions[].name|description|guide = list of selected extensions with info
input.selected-extensions-ga = Set of Strings containing the list of extensions groupId:artifactId, useful for dynamic codestarts depending on selected extensions
input.provided-code[].name|tags|title|description|related-guide: list of selected codestarts with info
```

--------------------------------

### Create Quarkus Project with Keycloak Admin Client (CLI)

Source: https://quarkus.io/guides/security-keycloak-admin-client

Creates a new Quarkus project using the Quarkus CLI, including the 'keycloak-admin-rest-client' and 'rest-jackson' extensions. It also navigates into the created project directory.

```bash
quarkus create app org.acme:security-keycloak-admin-client \
    --extension='keycloak-admin-rest-client,rest-jackson' \
    --no-code
cd security-keycloak-admin-client
```

--------------------------------

### Configure Init Container Readiness Probe Initial Delay

Source: https://quarkus.io/guides/deploying-to-kubernetes

Sets the initial delay before starting readiness probes for init containers. This is a duration value, for example, '5S' for 5 seconds.

```properties
quarkus.openshift.init-containers."init-containers".readiness-probe.initial-delay=5S
```

--------------------------------

### Create Quarkus Project with Custom ArtifactId

Source: https://quarkus.io/guides/cli-tooling

Creates a new Quarkus project specifying a custom artifactId. The groupId and version will use default values.

```bash
quarkus create app bar
```

--------------------------------

### Quarkus AMQP 1.0 Processor Setup

Source: https://quarkus.io/guides/amqp

This snippet shows the Maven dependency for integrating Quarkus with AMQP 1.0 messaging, specifically for the processor side. It also requires the `quarkus-messaging-amqp` extension.

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-messaging-amqp</artifactId>
</dependency>
```

--------------------------------

### Enable Health Reporting for Kafka Channel

Source: https://quarkus.io/guides/kafka

This example shows how to enable or disable health reporting for the Kafka channel. The default is enabled.

```properties
mp.messaging.outgoing.your-channel-name.health-enabled=true
```

--------------------------------

### Run Quarkus Application in Dev Mode

Source: https://quarkus.io/guides/security-openid-connect-client

Commands to run a Quarkus application in development mode. This mode automatically starts Keycloak via Dev Services and imports the realm configuration.

```cli
quarkus dev
```

```cli
./mvnw quarkus:dev
```

```cli
./gradlew --console=plain quarkusDev
```

--------------------------------

### Initialize Verticle Deployment in Quarkus

Source: https://quarkus.io/guides/vertx-reference

An example of how to deploy a CDI-managed verticle (`MyBeanVerticle`) upon application startup using a `@Observes StartupEvent`. It leverages the injected `Vertx` instance.

```Java
package io.quarkus.vertx.verticles;

import io.quarkus.runtime.StartupEvent;
import io.vertx.mutiny.core.Vertx;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class VerticleDeployer {

    public void init(@Observes StartupEvent e, Vertx vertx, MyBeanVerticle verticle) {
         vertx.deployVerticle(verticle).await().indefinitely();
    }
}
```

--------------------------------

### Build Quarkus Application for JVM Mode

Source: https://quarkus.io/guides/security-openid-connect-client

Commands to compile a Quarkus application for running in JVM mode. This prepares the application for standard Java execution.

```cli
quarkus build
```

```cli
./mvnw install
```

```cli
./gradlew build
```

--------------------------------

### Build and Deploy Quarkus Native Executable to OpenShift

Source: https://quarkus.io/guides/deploying-to-openshift-native-howto

Command to build a native executable, package the application, and deploy it to OpenShift using Maven.

```bash
./mvnw clean package -Pnative -Dquarkus.openshift.deploy=true
```

--------------------------------

### Configure Init Container Liveness Probe Initial Delay

Source: https://quarkus.io/guides/deploying-to-kubernetes

Sets the initial delay before starting liveness probes for init containers. This is a duration value, for example, '5S' for 5 seconds.

```properties
quarkus.openshift.init-containers."init-containers".liveness-probe.initial-delay=5S
```

--------------------------------

### Run Redis Dev Service (docker)

Source: https://quarkus.io/guides/redis

Starts a Redis server instance using Docker for development purposes. It maps the default Redis port and configures memory settings.

```bash
docker run --ulimit memlock=-1:-1 -it --rm=true --memory-swappiness=0 --name redis_quarkus_test -p 6379:6379 redis:5.0.6
```

--------------------------------

### Create Infinispan User (CLI)

Source: https://quarkus.io/guides/infinispan-client-reference

Command to create a new user with a password for Infinispan Server using the CLI.

```Shell
$ ./bin/cli.sh user create admin -p password
```

--------------------------------

### Kafka Startup Script

Source: https://quarkus.io/guides/kafka

This Bash script is used to initialize and start the Kafka broker within the Docker container. It's essential for configuring the broker to advertise its externally accessible address to clients.

```bash
#!/bin/bash
# This is a placeholder for the actual kafka.sh script content.
# The script should contain commands to start the Kafka broker.
# For example:
# /opt/kafka/bin/kafka-server-start.sh /opt/kafka/config/server.properties
exit 0
```

--------------------------------

### Quarkus Native Build Command

Source: https://quarkus.io/guides/lifecycle

Command to build a native executable for the Quarkus application.

```bash
quarkus build --native
```

--------------------------------

### Implement Greeting Servlet

Source: https://quarkus.io/guides/building-my-first-extension

Creates a Java Servlet that extends HttpServlet and overrides the doGet method to respond with 'Hello' on the /greeting endpoint.

```Java
package org.acme.greeting.extension;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet
public class GreetingExtensionServlet extends HttpServlet { __**(1)**

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException { __**(2)**
        resp.getWriter().write("Hello");
    }
}
```

--------------------------------

### Quarkus Profile Configuration Example

Source: https://quarkus.io/guides/config-reference

Illustrates how to define profile-specific configuration values in `application.properties`. Properties prefixed with '%{profile-name}.' will be used when that profile is active. If a profile doesn't define a value, the default value is used.

```properties
quarkus.http.port=9090
%dev.quarkus.http.port=8181
```

--------------------------------

### Retrieve Increment by Key (curl)

Source: https://quarkus.io/guides/redis

Retrieves a specific increment using its key. It sends a GET request to the /increments/{key} endpoint.

```bash
curl http://localhost:8080/increments/first
```

--------------------------------

### Create Quarkus REST Resource

Source: https://quarkus.io/guides/scripting

Defines a Jakarta REST resource with a GET endpoint that returns 'hello'. This class includes a main method to start the Quarkus application.

```Java
import io.quarkus.runtime.Quarkus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/hello")
@ApplicationScoped
public class quarkusapp {

    @GET
    public String sayHello() {
        return "hello";
    }

    public static void main(String[] args) {
        Quarkus.run(args);
    }
}
```

--------------------------------

### Compile Quarkus Application in Native Mode

Source: https://quarkus.io/guides/security-getting-started-tutorial

Commands to compile a Quarkus application for native execution. This process typically involves GraalVM and results in a smaller, faster executable.

```cli
quarkus build --native
```

```maven
./mvnw install -Dnative
```

```gradle
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Mutiny Uni Example

Source: https://quarkus.io/guides/mutiny-primer

Demonstrates the basic usage of a Mutiny Uni, which emits a single event or a failure. This is suitable for asynchronous actions returning 0 or 1 result.

```Java
Uni<String> uni = Uni.createFrom().item("Hello Mutiny!");

uni.onItem().invoke(item -> {
    System.out.println("Received: " + item);
}).onFailure().invoke(failure -> {
    System.err.println("Failed with: " + failure.getMessage());
});
```

--------------------------------

### Manage Proxy Classes with NativeImageProxyDefinitionBuildItem

Source: https://quarkus.io/guides/writing-native-applications-tips

This example demonstrates registering a `NativeImageProxyDefinitionBuildItem` to configure Quarkus for handling proxy classes during native image generation. It specifies the interfaces for which proxy definitions are needed, simplifying the process of dynamic proxy usage in native executables.

```java
public class S3Processor {

    @BuildStep
    NativeImageProxyDefinitionBuildItem httpProxies() {
        return new NativeImageProxyDefinitionBuildItem("org.apache.http.conn.HttpClientConnectionManager",
                "org.apache.http.pool.ConnPoolControl", "com.amazonaws.http.conn.Wrapped");
    }

}
```

--------------------------------

### Simplify Application Configuration from ConfigMap

Source: https://quarkus.io/guides/deploying-to-kubernetes

Offers a streamlined method for loading application configuration from a Kubernetes ConfigMap. The extension manages the necessary volume setup.

```properties
quarkus.kubernetes.app-config-map=<name of the config map containing the configuration>
```

--------------------------------

### Package Quarkus Application (CLI)

Source: https://quarkus.io/guides/redis

Builds the Quarkus application into an executable JAR file using the Quarkus CLI.

```bash
quarkus build
```

--------------------------------

### Build Native Executable

Source: https://quarkus.io/guides/cassandra

Builds a native executable of the Quarkus application using Maven and GraalVM. This command is used for creating optimized, standalone application binaries.

```shell
mvn clean package -Dnative
```

--------------------------------

### Start Quarkus Dev Mode with Custom Profile

Source: https://quarkus.io/guides/hibernate-orm

Demonstrates how to launch Quarkus in development mode using a specific profile, such as 'dev-with-data'. This allows the application to utilize the configurations defined for that profile in the application.properties file.

```bash
quarkus dev -Dquarkus.profile=dev-with-data
```

--------------------------------

### Manually Assign Kafka Topic-Partitions

Source: https://quarkus.io/guides/kafka

Manually assign topic-partitions to an incoming Kafka channel and specify the starting offset for consumption. This bypasses dynamic subscription and rebalancing.

```Properties
mp.messaging.incoming.data.assign-seek=topic1:0:10, topic2:1:20
```

--------------------------------

### Quarkus Continuous Testing Status Output

Source: https://quarkus.io/guides/continuous-testing

Example output indicating that tests are paused and how to resume them. This is part of the continuous testing feedback loop in Quarkus.

```Shell
--
Tests paused, press [r] to resume, [h] for more options>
```

--------------------------------

### Configure MicroProfile JWT Token Header

Source: https://quarkus.io/guides/security-jwt

Sets the HTTP header used to pass the JWT. For example, 'Cookie' can be used. Defaults to 'Authorization'.

```properties
mp.jwt.token.header=Authorization
```

--------------------------------

### Configure Production Data Source

Source: https://quarkus.io/guides/security-getting-started-tutorial

Configures a PostgreSQL data source for production use, including username, password, and JDBC URL. It also sets Hibernate ORM to drop and recreate the schema on startup.

```Properties
%prod.quarkus.datasource.db-kind=postgresql
%prod.quarkus.datasource.username=quarkus
%prod.quarkus.datasource.password=quarkus
%prod.quarkus.datasource.jdbc.url=jdbc:postgresql:quarkus

quarkus.hibernate-orm.schema-management.strategy=drop-and-create
```

--------------------------------

### Mutiny Multi Example

Source: https://quarkus.io/guides/mutiny-primer

Illustrates the use of a Mutiny Multi, designed to emit multiple events, a failure, or a completion event. This is ideal for streams of items.

```Java
Multi<Integer> multi = Multi.createFrom().range(1, 5);

multi.onItem().invoke(item -> {
    System.out.println("Received item: " + item);
}).onCompletion().invoke(() -> {
    System.out.println("Multi completed.");
}).onFailure().invoke(failure -> {
    System.err.println("Multi failed with: " + failure.getMessage());
});
```

--------------------------------

### Create Quarkus Project with Custom GroupId and ArtifactId

Source: https://quarkus.io/guides/cli-tooling

Creates a new Quarkus project specifying a custom groupId and artifactId. The version will use the default value.

```bash
quarkus create app com.foo:bar
```

--------------------------------

### Configure Kafka Producer Property: buffer.memory

Source: https://quarkus.io/guides/kafka

This example configures the total bytes of memory the producer can use to buffer records before sending them to the server.

```properties
mp.messaging.outgoing.your-channel-name.buffer.memory=67108864
```

--------------------------------

### Build Quarkus Application (Maven Wrapper)

Source: https://quarkus.io/guides/funqy-gcp-functions

Builds the Quarkus application using the Maven wrapper. This command compiles the code and packages it for deployment.

```bash
./mvnw install
```

--------------------------------

### Run Quarkus Application in JVM Mode

Source: https://quarkus.io/guides/security-openid-connect-client

Command to execute the compiled Quarkus application in JVM mode.

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### VSCode Run Configuration for Quarkus Tests

Source: https://quarkus.io/guides/getting-started-testing

This JSON snippet shows the `settings.json` configuration for VSCode to run Quarkus tests, specifically addressing the `java.test.config` with necessary VM arguments.

```JSON
{
    "java.test.config": [
        {
            "name": "quarkusConfiguration",
            "vmargs": [ "-Djava.util.logging.manager=org.jboss.logmanager.LogManager -Dmaven.home=<path-to-your-maven-installation> ..." ],
            ...
        },
      ...
    ]
}
```

--------------------------------

### Build Quarkus Project (CLI)

Source: https://quarkus.io/guides/funqy-gcp-functions

Builds the Quarkus project using the Quarkus CLI. This command compiles and packages the application for deployment.

```bash
quarkus build
```

--------------------------------

### Send Email in HTTP Endpoint (Reactive)

Source: https://quarkus.io/guides/mailer-reference

Demonstrates using the reactive `ReactiveMailer` API within an HTTP GET endpoint to send an email asynchronously.

```java
@GET
@Path("/reactive")
public Uni<Void> sendASimpleEmailAsync() {
    return reactiveMailer.send(
            Mail.withText("to@acme.org", "A reactive email from quarkus", "This is my body").setFrom("from@acme.org"));
}
```

--------------------------------

### Dockerfile for Quarkus Native Minimal Image

Source: https://quarkus.io/guides/building-native-image

This Dockerfile outlines the creation of a Quarkus container image using a minimal base image. It copies the native executable and configures the container to run it. The base image used is `registry.access.redhat.com/ubi9/ubi-minimal:9.6`, and it utilizes a CMD instruction to execute the application.

```dockerfile
FROM registry.access.redhat.com/ubi9/ubi-minimal:9.6
WORKDIR /work/
RUN chown 1001 /work \
    && chmod "g+rwX" /work \
    && chown 1001:root /work
COPY --chown=1001:root --chmod=0755 target/*-runner /work/application

EXPOSE 8080
USER 1001

CMD ["./application", "-Dquarkus.http.host=0.0.0.0"]
```

--------------------------------

### Java Duration Format Example

Source: https://quarkus.io/guides/cache-redis-reference

Illustrates how to specify duration values using the standard java.time.Duration format or a simplified numeric format representing seconds.

```java
// Using standard Duration format
// quarkus.cache.redis.expire-after-write=PT1H

// Using simplified numeric format (seconds)
// quarkus.cache.redis.expire-after-write=3600
```

--------------------------------

### Customize Mongo Client Configuration Programmatically

Source: https://quarkus.io/guides/mongodb

Implements the 'MongoClientCustomizer' interface to programmatically customize the MongoDB client configuration. This example sets the application name for the client.

```java
@ApplicationScoped
public class MyCustomizer implements MongoClientCustomizer {

    @Override
    public MongoClientSettings.Builder customize(MongoClientSettings.Builder builder) {
        return builder.applicationName("my-app");
    }
}
```

--------------------------------

### Quarkus Application Build Commands

Source: https://quarkus.io/guides/websockets

Commands to build the Quarkus application using different build tools.

```shell
quarkus build
```

```shell
./mvnw install
```

```shell
./gradlew build
```

--------------------------------

### Consume gRPC Service in Java

Source: https://quarkus.io/guides/grpc-getting-started

This Java code demonstrates how to consume a gRPC service. It injects a gRPC client using `@GrpcClient` and invokes a method on that client. The result is transformed and returned as a Uni<String>.

```Java
package org.acme;

import io.quarkus.example.Greeter;
import io.quarkus.example.HelloRequest;
import io.quarkus.grpc.GrpcClient;
import io.smallrye.mutiny.Uni;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class ExampleResource {

    @GrpcClient
    Greeter hello;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "hello";
    }

    @GET
    @Path("/{name}")
    public Uni<String> hello(String name) {
        return hello.sayHello(HelloRequest.newBuilder().setName(name).build())
                .onItem().transform(helloReply -> helloReply.getMessage());
    }
}
```

--------------------------------

### GraphQL Client Dependency (Gradle build.gradle)

Source: https://quarkus.io/guides/smallrye-graphql-client

The Gradle dependency for the `quarkus-smallrye-graphql-client` extension.

```gradle
implementation("io.quarkus:quarkus-smallrye-graphql-client")
```

--------------------------------

### Specify Vault Path for Credentials

Source: https://quarkus.io/guides/credentials-provider

This example demonstrates how to set the specific path within Vault where credentials can be found, using `kv-path` for a provider named `mydatabase`.

```Properties
quarkus.vault.credentials-provider.mydatabase.kv-path=myapps/vault-quickstart/db
```

--------------------------------

### Platform Properties File Example

Source: https://quarkus.io/guides/platform

This example shows the content of a platform properties file, which provides default values for Quarkus configuration options. The properties are prefixed with 'platform.' to distinguish them from application-specific properties. This file sets the default builder image for native builds.

```Properties
platform.quarkus.native.builder-image=quay.io/quarkus/ubi9-quarkus-mandrel-builder-image:jdk-21
```

--------------------------------

### Running Quarkus AMQP Processor in Development

Source: https://quarkus.io/guides/amqp

Command to start the Quarkus AMQP processor application in development mode using Maven. This command assumes the processor project is located in the 'amqp-quickstart-processor' directory.

```bash
mvn -f amqp-quickstart-processor quarkus:dev
```

--------------------------------

### Build Native Executable (Gradle)

Source: https://quarkus.io/guides/resteasy-client-multipart

Command to build a native executable for the Quarkus application using Gradle.

```Shell
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Quarkus Component: CDI Bean Example

Source: https://quarkus.io/guides/getting-started-testing

This Java code defines a sample CDI bean `Foo` for Quarkus component testing. It demonstrates dependency injection for another bean (`Charlie`) and configuration properties (`@ConfigProperty`).

```Java
package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class Foo {

    @Inject
    Charlie charlie;

    @ConfigProperty(name = "bar")
    boolean bar;

    public String ping() {
        return bar ? charlie.ping() : "nok";
    }
}
```

--------------------------------

### Run Quarkus Application (CLI, Maven, Gradle)

Source: https://quarkus.io/guides/config

Shows commands to run a Quarkus application in development mode using different build tools: CLI, Maven, and Gradle. It also includes commands for building and running the application, as well as generating a native executable.

```shell
quarkus dev
```

```shell
./mvnw quarkus:dev
```

```shell
./gradlew --console=plain quarkusDev
```

```shell
quarkus build
```

```shell
./mvnw install
```

```shell
./gradlew build
```

```shell
java -jar target/quarkus-app/quarkus-run.jar
```

```shell
quarkus build --native
```

```shell
./mvnw install -Dnative
```

```shell
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Test Application Endpoint

Source: https://quarkus.io/guides/native-reference

Tests the `/hello` endpoint of the running Quarkus application using `curl`.

```bash
curl -w '\n' http://localhost:8080/hello
```

--------------------------------

### Windows Build Script for Native Executable

Source: https://quarkus.io/guides/building-native-image

A Windows command script to initialize Microsoft Visual Studio Native Tools and then build a native executable using Maven.

```batch
cmd /c 'call "C:\Program Files\Microsoft Visual Studio\2022\Enterprise\VC\Auxiliary\Build\vcvars64.bat" && mvn package -Dnative'
```

--------------------------------

### Package Quarkus Application (Maven)

Source: https://quarkus.io/guides/redis

Builds the Quarkus application into an executable JAR file using Maven.

```bash
./mvnw install
```

--------------------------------

### Quarkus Startup and Shutdown Event Listeners

Source: https://quarkus.io/guides/lifecycle

Defines a bean that listens for Quarkus startup and shutdown events. The `onStart` method is called when the application starts, and `onStop` is called when it terminates. These events can also occur during dev mode redeployments.

```Java
package org.acme.lifecycle;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import org.jboss.logging.Logger;

@ApplicationScoped
public class AppLifecycleBean {

    private static final Logger LOGGER = Logger.getLogger("ListenerBean");

    void onStart(@Observes StartupEvent ev) {
        LOGGER.info("The application is starting...");
    }

    void onStop(@Observes ShutdownEvent ev) {
        LOGGER.info("The application is stopping...");
    }

}
```

--------------------------------

### Build Quarkus Application (Maven)

Source: https://quarkus.io/guides/resteasy-client-multipart

Command to build the Quarkus application for production using Maven.

```Shell
./mvnw install
```

--------------------------------

### Configure Infinispan Dev Services Configuration Files

Source: https://quarkus.io/guides/infinispan-client-reference

Provides Infinispan Server configuration chunks to be passed to the container. This allows for dynamic configuration of the server at runtime.

```properties
quarkus.infinispan-client.devservices.config-files=myConfig.xml
```

--------------------------------

### Build Native Executable with Quarkus CLI

Source: https://quarkus.io/guides/resteasy-client

This command builds a native executable for the Quarkus application using the Quarkus CLI. Native executables offer faster startup times and lower memory consumption.

```bash
quarkus build --native
```

--------------------------------

### Build Quarkus Application for Native Mode (Maven)

Source: https://quarkus.io/guides/security-keycloak-authorization

Command to build the Quarkus application for native execution using Maven.

```bash
./mvnw install -Dnative
```

--------------------------------

### Register User-Defined Tag

Source: https://quarkus.io/guides/qute-reference

Provides an example of manually registering a user-defined tag with the Qute Engine. This allows custom tags to be used in templates when Qute is running as a standalone library.

```Java
Engine engine = Engine.builder()
    .addSectionHelper(new UserTagSectionHelper.Factory("tagName", "tagTemplate.html"))
    .build();
```

--------------------------------

### Specify Kafka Streams Topics

Source: https://quarkus.io/guides/kafka-streams

Lists the topic names that the Kafka Streams pipeline will process. The pipeline only starts if all specified topics exist and `ignore.topics` is false.

```properties
quarkus.kafka-streams.topics=topic1,topic2
```

```env
export QUARKUS_KAFKA_STREAMS_TOPICS=topic1,topic2
```

--------------------------------

### Deploy Quarkus Google Cloud Functions (Serverless)

Source: https://quarkus.io/guides/index

This guide explains how you can deploy Quarkus-based Google Cloud Functions. It covers the necessary configurations and steps for serverless deployment.

```Java
/*
 * This is a placeholder for Quarkus Google Cloud Functions deployment.
 * Quarkus provides extensions for seamless deployment.
 */
// Example: Maven command to build for GCP Functions
// mvn package -Dquarkus.package.type=function

```

--------------------------------

### Register Additional GraphQL Scalars

Source: https://quarkus.io/guides/smallrye-graphql

Specifies additional scalars to register in the schema, sourced from the 'graphql-java-extended-scalars' library. Examples include 'uuid', 'object', and 'json'.

```properties
quarkus.smallrye-graphql.extra-scalars=uuid,object,json
```

--------------------------------

### Run Quarkus App with Gradle

Source: https://quarkus.io/guides/kafka-schema-registry-json-schema

Starts the Quarkus application in development mode using the Gradle wrapper. This command utilizes Gradle to manage the build and execution of the application, providing a similar development experience to Maven.

```bash
./gradlew --console=plain quarkusDev
```

--------------------------------

### Deploy All AbstractVerticles

Source: https://quarkus.io/guides/vertx-reference

Illustrates how to deploy all available `AbstractVerticle` implementations discovered by CDI during application startup. It iterates through an `Instance` of `AbstractVerticle`.

```Java
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.inject.Instance;
import io.quarkus.runtime.StartupEvent;
import io.vertx.mutiny.core.Vertx;
import io.vertx.mutiny.core.vertx.Verticle;

public void init(@Observes StartupEvent e, Vertx vertx, Instance<AbstractVerticle> verticles) {
    for (AbstractVerticle verticle : verticles) {
        vertx.deployVerticle(verticle).await().indefinitely();
    }
}
```

--------------------------------

### Create Quarkus Project with SmallRye Fault Tolerance (CLI)

Source: https://quarkus.io/guides/smallrye-fault-tolerance

Creates a new Quarkus application using the Quarkus CLI, including the 'smallrye-fault-tolerance' and 'rest-jackson' extensions. It also demonstrates how to navigate into the created project directory.

```bash
quarkus create app org.acme:microprofile-fault-tolerance-quickstart \
    --extension='smallrye-fault-tolerance,rest-jackson' \
    --no-code
cd microprofile-fault-tolerance-quickstart
```

--------------------------------

### Application Metrics JSON Response

Source: https://quarkus.io/guides/smallrye-metrics

Example JSON response detailing application metrics, including timers, counts, and gauges. This data provides insights into the application's performance and state.

```JSON
{
  "org.acme.microprofile.metrics.PrimeNumberChecker.checksTimer" : {
    "p50": 217.231273,
    "p75": 217.231273,
    "p95": 217.231273,
    "p98": 217.231273,
    "p99": 217.231273,
    "p999": 217.231273,
    "min": 0.58961,
    "mean": 112.15909190834819,
    "max": 217.231273,
    "stddev": 108.2721053982776,
    "count": 2,
    "meanRate": 0.04943519091742238,
    "oneMinRate": 0.2232140583080189,
    "fiveMinRate": 0.3559527083952095,
    "fifteenMinRate": 0.38474303050928976
  },
  "org.acme.microprofile.metrics.PrimeNumberChecker.performedChecks" : 2,
  "org.acme.microprofile.metrics.PrimeNumberChecker.highestPrimeNumberSoFar" : 629521085409773
}
```

--------------------------------

### Configure Cloud Events Mode

Source: https://quarkus.io/guides/kafka

This example configures the Cloud Event mode for outgoing messages, specifying whether they should be written in `structured` or `binary` format. The default is `binary`.

```properties
mp.messaging.outgoing.your-channel-name.cloud-events-mode=structured
```

--------------------------------

### Use Funqy HTTP Binding (Standalone)

Source: https://quarkus.io/guides/index

Explains Funqy's HTTP binding, allowing Funqy functions to be exposed via HTTP endpoints. This guide covers standalone HTTP deployment scenarios.

```Java
/*
 * This is a placeholder for Funqy HTTP binding code.
 * Quarkus automatically exposes @Funq methods via HTTP.
 */
// @Funq
// public String handleHttpRequest(String data) {
//     return "HTTP Request Received: " + data;
// }

```

--------------------------------

### Run Quarkus App with CLI

Source: https://quarkus.io/guides/kafka-schema-registry-avro

Starts the Quarkus application in development mode using the Quarkus CLI. This is a direct command to launch the application for development purposes.

```bash
quarkus dev
```

--------------------------------

### Access Injected Service Endpoint

Source: https://quarkus.io/guides/getting-started

Demonstrates how to access the new '/hello/greeting/{name}' endpoint using `curl` after injecting the `GreetingService`. This verifies the successful integration of dependency injection.

```Shell
$ curl -w "\n" http://localhost:8080/hello/greeting/quarkus
```

--------------------------------

### Codestart Configuration (YAML)

Source: https://quarkus.io/guides/extension-codestart

Defines the structure and metadata for a Quarkus codestart. This includes the codestart's unique name, reference, type, tags, and public metadata like title, description, and related guide links.

```YAML
# codestart unique name
name: resteasy-example
# codestart reference, use the extension id
ref: resteasy
# use 'code' (other types are for base codestarts)
type: code
# use 'extension-codestart'
tags: extension-codestart
# public metadata for this example (accessible as data in the templates e.g. {title})
metadata:
  title: RESTEasy Jakarta REST example
  description: Rest is easy peasy with this Hello World RESTEasy resource.
  related-guide-section: https://quarkus.io/guides/getting-started#the-jax-rs-resources
  # (optional) use this in web extensions with a specific path (and also add the index page)
  path: /some-path
```

--------------------------------

### Configure Qute Engine Builder

Source: https://quarkus.io/guides/qute-reference

Demonstrates how to build a Qute Engine instance using `Engine.builder()`. This is necessary when using Qute as a standalone library, as no managed instance is provided by default.

```Java
Engine engine = Engine.builder().build();
```

--------------------------------

### Selecting Tests with Maven Command Line

Source: https://quarkus.io/guides/continuous-testing

This example demonstrates how to select specific tests to run using a Maven system property. This method overrides the configured include/exclude patterns.

```Maven
mvn quarkus:[dev|test] -Dtest=<test-name>
```

--------------------------------

### Build Quarkus Application (CLI)

Source: https://quarkus.io/guides/resteasy-client-multipart

Command to build the Quarkus application for production using the Quarkus CLI.

```Shell
quarkus build
```

--------------------------------

### Build Native Executable with GraalVM/Mandrel

Source: https://quarkus.io/guides/index

This guide explains how to build native executables for your Quarkus applications using GraalVM or Mandrel. It focuses on the process and considerations for creating self-contained native binaries.

```bash
# Example command to build a native executable
# quarkus build --native
```

--------------------------------

### List Classes for Preloading

Source: https://quarkus.io/guides/aws-lambda-snapstart

Specifies the classes to be preloaded during the SnapStart snapshotting process to reduce cold startup time. Classes are listed one per line.

```text
com.amazonaws.services.lambda.runtime.LambdaRuntimeInternal
com.fasterxml.jackson.annotation.JsonAlias
com.fasterxml.jackson.annotation.JsonFormat$Feature
com.fasterxml.jackson.core.exc.InputCoercionException
com.fasterxml.jackson.core.exc.StreamWriteException
com.fasterxml.jackson.core.io.ContentReference
com.fasterxml.jackson.core.io.IOContext
com.fasterxml.jackson.core.io.JsonEOFException
com.fasterxml.jackson.core.io.MergedStream
com.fasterxml.jackson.core.io.NumberInput
com.fasterxml.jackson.core.io.NumberOutput
com.fasterxml.jackson.core.io.UTF32Reader
com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper
com.fasterxml.jackson.core.json.JsonReadContext
com.fasterxml.jackson.core.json.JsonWriteContext
com.fasterxml.jackson.core.json.UTF8StreamJsonParser
com.fasterxml.jackson.core.JsonEncoding
com.fasterxml.jackson.core.JsonGenerationException
com.fasterxml.jackson.core.JsonLocation
com.fasterxml.jackson.core.JsonStreamContext
com.fasterxml.jackson.core.JsonToken
...
```

--------------------------------

### Start Quarkus Dev Mode with Gradle and Custom Profile

Source: https://quarkus.io/guides/hibernate-orm

Illustrates how to initiate Quarkus development mode using the Gradle wrapper, including the 'dev' task and a custom profile such as 'dev-with-data'. The --console=plain argument ensures clean output.

```bash
./gradlew --console=plain quarkusDev -Dquarkus.profile=dev-with-data
```

--------------------------------

### Setting Up Profiling Environment with Docker

Source: https://quarkus.io/guides/native-reference

These commands set up the necessary environment for profiling a native Quarkus application. It involves running a Docker container with privileged access and specific kernel parameters (`perf_event_paranoid` and `kptr_restrict`) to allow `perf` to collect detailed performance data.

```Shell
docker run --privileged -t -i --rm -v ${PWD}:/data -p 8080:8080 fedora-tools:v1
echo -1 | sudo tee /proc/sys/kernel/perf_event_paranoid
echo 0 | sudo tee /proc/sys/kernel/kptr_restrict
```

--------------------------------

### Configure Kafka Streams Security Protocol

Source: https://quarkus.io/guides/kafka-streams

Sets the security protocol used for client connections. Refer to Confluent documentation for details on security examples.

```properties
quarkus.kafka-streams.security.protocol=SASL_SSL
```

```env
export QUARKUS_KAFKA_STREAMS_SECURITY_PROTOCOL=SASL_SSL
```

--------------------------------

### Build Quarkus Application with Maven

Source: https://quarkus.io/guides/rest-client

Builds the Quarkus application using Maven, creating an executable JAR file.

```bash
./mvnw quarkus:dev
```

```bash
./mvnw install
```

--------------------------------

### Create Quarkus Project with RESTEasy Multipart (CLI)

Source: https://quarkus.io/guides/resteasy-client-multipart

Creates a new Quarkus application using the Quarkus CLI, including the `resteasy-client`, `resteasy`, and `resteasy-multipart` extensions. The `--no-code` flag prevents the generation of example code.

```bash
quarkus create app org.acme:resteasy-client-multipart-quickstart \
    --extension='resteasy-client,resteasy,resteasy-multipart' \
    --no-code
cd resteasy-client-multipart-quickstart
```

--------------------------------

### Build Quarkus Application with Gradle (Build)

Source: https://quarkus.io/guides/resteasy-client

This command builds the Quarkus application using Gradle, producing the final deployable artifact.

```bash
./gradlew build
```

--------------------------------

### Running Quarkus AMQP Producer in Development

Source: https://quarkus.io/guides/amqp

Command to start the Quarkus AMQP producer application in development mode using Maven. This command assumes the producer project is located in the 'amqp-quickstart-producer' directory.

```bash
mvn -f amqp-quickstart-producer quarkus:dev
```

--------------------------------

### Create Quarkus Maven Project with Security JPA (Maven)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Creates a new Quarkus Maven project using the Maven command-line tool with extensions for security JPA, PostgreSQL JDBC, REST, and Hibernate ORM with Panache. It also specifies to not include sample code.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=security-jpa-quickstart \
    -Dextensions='security-jpa,jdbc-postgresql,rest,hibernate-orm-panache' \
    -DnoCode
cd security-jpa-quickstart
```

--------------------------------

### Build Native Executable with Gradle

Source: https://quarkus.io/guides/mongodb

Builds a native executable for a Quarkus application using the Gradle wrapper. This command enables native compilation and builds the application.

```shell
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Run Quarkus Application in Development Mode

Source: https://quarkus.io/guides/resteasy-client

This command starts the Quarkus application in development mode using the Quarkus CLI. It enables features like live coding and hot deployment, making development faster.

```bash
quarkus dev
```

--------------------------------

### Quarkus ApplicationStartBuildItem

Source: https://quarkus.io/guides/all-builditems

A symbolic class produced after the application startup event is fired, indicating it's safe to open sockets and process requests.

```java
io.quarkus.deployment.builditem.ApplicationStartBuildItem
```

--------------------------------

### Platform Descriptor Customization (JSON)

Source: https://quarkus.io/guides/extension-codestart

Demonstrates how to customize codestart data within a platform descriptor using JSON. This example shows overriding the `magic.source` for a specific codestart ('quarkus-magic-codestart') within the project's codestart data.

```json
{
  "id" : "org.acme.platform:acme-bom-quarkus-platform-descriptor:7.0.7:json:7.0.7",
  "platform" : true,
  "bom" : "org.acme.platform:acme-magic-bom::pom:7.0.7",
  "metadata" : {
    "project" : {
      "codestart-data" : {
        "quarkus-magic-codestart" : {
          "magic" : {
            "source" : "acme-platform"
          }
        }
      }
    },
...
```

--------------------------------

### Static Config Keys in Quarkus Codestarts

Source: https://quarkus.io/guides/extension-codestart

Outlines static configuration keys used in Quarkus codestarts. These keys provide project-level information such as Quarkus platform details, project identifiers, versions, and plugin configurations, useful for templating.

```Properties
quarkus.platform.group-id = BOM groupId
quarkus.platform.artifact-id = BOM artifactId
quarkus.platform.version = BOM version
project.group-id = Project groupId
project.artifact-id = Project artifactId
project.version = Project version
project.name = Project name (if specified)
project.description = Project description (if specified)
project.package-name = Project package name
quarkus.maven-plugin.group-id = Quarkus Maven plugin groupId
quarkus.maven-plugin.artifact-id = Quarkus Maven plugin artifactId
quarkus.maven-plugin.version = Quarkus Maven plugin version
quarkus.gradle-plugin.id = Quarkus Gradle pluginId
quarkus.gradle-plugin.version = Quarkus Gradle plugin version
quarkus.version = Quarkus version
java.version = Java version
kotlin.version = Kotlin version
scala.version = Scala version
scala-maven-plugin.version = Scala Maven plugin version
maven-compiler-plugin.version = Maven compiler plugin version
maven-surefire-plugin.version = Maven Surefire plugin version
```

--------------------------------

### Run Quarkus Application with Maven

Source: https://quarkus.io/guides/security-oauth2

This command demonstrates how to run the Quarkus application in development mode using the Maven wrapper. This command compiles and starts the application, making the REST endpoints accessible.

```Shell
./mvnw quarkus:dev
```

--------------------------------

### Call Virtual Methods in Quarkus Templates

Source: https://quarkus.io/guides/qute-reference

Demonstrates how to call virtual methods within Quarkus templates, passing expressions as arguments. It includes examples of simple virtual method calls and nested calls.

```html
<html>
<h1>{item.buildName(item.name,5)}</h1> 
</html>
```

```html
<html>
<p>{item.price or 5}</p> 
</html>
```

```html
<html>
<p>{item.subtractPrice(item.calculateDiscount(10))}</p> 
</html>
```

--------------------------------

### Configure Infinispan Cache Creation with Resource File

Source: https://quarkus.io/guides/infinispan-client-reference

Specifies how to create an Infinispan cache named 'books' on first client access by referencing a configuration file located in the Quarkus resources directory. This promotes modularity by externalizing cache configurations.

```properties
quarkus.infinispan-client.cache.books.configuration-resource=booksDistributedCache.json
```

--------------------------------

### Create Quarkus Project with OIDC and REST Jackson Extensions (CLI)

Source: https://quarkus.io/guides/security-openid-connect-multitenancy

Creates a new Quarkus application using the Quarkus CLI, including the 'oidc' and 'rest-jackson' extensions. It also specifies '--no-code' to skip generating example code. The command then navigates into the created project directory.

```bash
quarkus create app org.acme:security-openid-connect-multi-tenancy-quickstart \
    --extension='oidc,rest-jackson' \
    --no-code
cd security-openid-connect-multi-tenancy-quickstart
```

--------------------------------

### Build Quarkus Application for Native Mode (CLI)

Source: https://quarkus.io/guides/security-keycloak-authorization

Command to build the Quarkus application for native execution using the Quarkus CLI.

```bash
quarkus build --native
```

--------------------------------

### Custom Server-Sent Event Implementation in Quarkus

Source: https://quarkus.io/guides/reactive-routes

Provides an example of customizing Server-Sent Events by implementing the `ServerSentEvent` interface. This allows for custom 'event' and 'id' fields for each SSE.

```Java
class PersonEvent implements ReactiveRoutes.ServerSentEvent<Person> {
    public String name;
    public int id;

    public PersonEvent(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public Person data() {
        return new Person(name, id); // Will be JSON encoded
    }

    @Override
    public long id() {
        return id;
    }

    @Override
    public String event() {
        return "person";
    }
}
```

--------------------------------

### Develop and Build Quarkus Applications with Maven

Source: https://quarkus.io/guides/index

This guide explains how to develop and build Quarkus applications using Maven. It provides steps for creating a new Quarkus project with Maven and managing its build lifecycle.

```Maven
Develop and build your Quarkus application with Maven
```

--------------------------------

### Run Quarkus Application (CLI)

Source: https://quarkus.io/guides/vertx

Command to run a Quarkus application in development mode directly via the command line. This is a convenient way to start the application for testing.

```CLI
quarkus dev
```

--------------------------------

### Display gRPC CLI Help

Source: https://quarkus.io/guides/grpc-cli

Shows the available commands and options for the Quarkus gRPC CLI tool. This is useful for understanding the tool's capabilities and syntax.

```bash
quarkus grpc -h
```

--------------------------------

### Create Assistant Console Build Item for Log Menu

Source: https://quarkus.io/guides/assistant

Define a `@BuildStep` that returns an `AssistantConsoleBuildItem`. This item allows you to specify a description, a keyboard shortcut key, and a function to be executed when the shortcut is triggered, enabling assistant-powered actions in the Quarkus log.

```java
@BuildStep
AssistantConsoleBuildItem createCliAssistantEntry() {
    return AssistantConsoleBuildItem.builder()
            .description("Let assistant tell you a joke")
            .key('@')
            .function((a) -> {
                return a.assistBuilder()
                        .userMessage("Tell a funny joke")
                        .assist();
            })
            .build();
}
```

--------------------------------

### Accessing the JFR Endpoint

Source: https://quarkus.io/guides/jfr

Makes a GET request to the `/hello` endpoint of the running Quarkus application to trigger JFR event recording.

```Shell
$ curl http://localhost:8080/hello
hello
```

--------------------------------

### Quarkus: Setup Resource Injection with BuildStep

Source: https://quarkus.io/guides/cdi-integration

This code snippet demonstrates how to use `ResourceAnnotationBuildItem` and `GeneratedResourceBuildItem` within a Quarkus `@BuildStep`. It produces a service file for `io.quarkus.arc.ResourceReferenceProvider` and registers a custom resource annotation.

```Java
@BuildStep
void setupResourceInjection(BuildProducer<ResourceAnnotationBuildItem> resourceAnnotations, BuildProducer<GeneratedResourceBuildItem> resources) {
    resources.produce(new GeneratedResourceBuildItem("META-INF/services/io.quarkus.arc.ResourceReferenceProvider",
        MyResourceReferenceProvider.class.getName().getBytes()));
    resourceAnnotations.produce(new ResourceAnnotationBuildItem(DotName.createSimple(MyAnnotation.class.getName())));
}
```

--------------------------------

### Implement Public API Endpoint (Java)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Java code for a public API endpoint in Quarkus that allows all users access using @PermitAll.

```Java
package org.acme.security.jpa;

import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/public")
public class PublicResource {

    @GET
    @PermitAll
    @Produces(MediaType.TEXT_PLAIN)
    public String publicResource() {
        return "public";
   }
}
```

--------------------------------

### Run Quarkus App with Maven

Source: https://quarkus.io/guides/kafka-schema-registry-json-schema

Starts the Quarkus application in development mode using the Maven wrapper. This command leverages Maven to build and run the application, enabling hot-reloading and other development features.

```bash
./mvnw quarkus:dev
```

--------------------------------

### Access Arguments in Tag Template

Source: https://quarkus.io/guides/qute-reference

Example of a Qute tag template (`tags/test.html`) that accesses the first unnamed parameter (`it`), a named parameter (`readonly`), and formatted arguments using `_args.asHtmlAttributes`.

```HTML
{it}
{readonly}
{_args.filter('readonly').asHtmlAttributes}
```

--------------------------------

### Micrometer Counter: Annotation Method (Java)

Source: https://quarkus.io/guides/telemetry-micrometer

Annotates a method to automatically create and register a counter. This example uses the @Counted annotation with a value and extra tags.

```Java
@Counted(value = "counted.method", extraTags = { "extra", "annotated" })
void countThisMethod(){
    ...
```

--------------------------------

### Stork Observability Metrics (Prometheus)

Source: https://quarkus.io/guides/stork-reference

This snippet shows example Prometheus metrics exposed by Stork for service selection and discovery operations, including failure counts and durations.

```prometheus
# HELP stork_service_selection_failures_total The number of failures during service selection.
# TYPE stork_service_selection_failures_total counter
stork_service_selection_failures_total{service_name="hello-service",} 0.0
# HELP stork_service_selection_duration_seconds The duration of the selection operation
# TYPE stork_service_selection_duration_seconds summary
stork_service_selection_duration_seconds_count{service_name="hello-service",} 13.0
stork_service_selection_duration_seconds_sum{service_name="hello-service",} 0.001049291
# HELP stork_service_selection_duration_seconds_max The duration of the selection operation
# TYPE stork_service_selection_duration_seconds_max gauge
stork_service_selection_duration_seconds_max{service_name="hello-service",} 0.0
# HELP stork_overall_duration_seconds_max The total duration of the Stork service discovery and selection operations
# TYPE stork_overall_duration_seconds_max gauge
stork_overall_duration_seconds_max{service_name="hello-service",} 0.0
# HELP stork_overall_duration_seconds The total duration of the Stork service discovery and selection operations
# TYPE stork_overall_duration_seconds summary
stork_overall_duration_seconds_count{service_name="hello-service",} 13.0
stork_overall_duration_seconds_sum{service_name="hello-service",} 0.001049291
# HELP stork_service_discovery_failures_total The number of failures during service discovery
# TYPE stork_service_discovery_failures_total counter
stork_service_discovery_failures_total{service_name="hello-service",} 0.0
# HELP stork_service_discovery_duration_seconds_max The duration of the discovery operation
# TYPE stork_service_discovery_duration_seconds_max gauge
stork_service_discovery_duration_seconds_max{service_name="hello-service",} 0.0
# HELP stork_service_discovery_duration_seconds The duration of the discovery operation
```

--------------------------------

### Run Quarkus App in Dev Mode

Source: https://quarkus.io/guides/smallrye-metrics

Starts the Quarkus application in development mode, enabling hot-reloading and other development features. This can be done using Maven, Gradle, or the Quarkus CLI.

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Create Quarkus Project with OIDC Extension (CLI)

Source: https://quarkus.io/guides/security-oidc-bearer-token-authentication-tutorial

Creates a new Quarkus Maven project with the OIDC and REST Jackson extensions using the Quarkus CLI. It also navigates into the project directory.

```bash
quarkus create app org.acme:security-openid-connect-quickstart \
    --extension='oidc,rest-jackson' \
    --no-code
cd security-openid-connect-quickstart
```

--------------------------------

### Run Quarkus App in Dev Mode (CLI)

Source: https://quarkus.io/guides/security-jwt

Starts the Quarkus application in development mode using the Quarkus CLI. This is a straightforward way to launch the application for development.

```Shell
quarkus dev
```

--------------------------------

### Manually Cache a Template

Source: https://quarkus.io/guides/qute-reference

Illustrates how to manually parse a template and add it to the Qute Engine's cache. This is an alternative to using template locators for managing templates in a standalone setup.

```Java
Template template = engine.getTemplate("myTemplate");
engine.putTemplate("myTemplate", template);
```

--------------------------------

### Run Quarkus Native Binary

Source: https://quarkus.io/guides/security-keycloak-authorization

Command to run the compiled native Quarkus application.

```bash
./target/security-keycloak-authorization-quickstart-1.0.0-SNAPSHOT-runner
```

--------------------------------

### Quarkus Writing Your Own Extension

Source: https://quarkus.io/guides/index

Explains the process of creating custom Quarkus extensions to optimize applications by shifting work to the build phase.

```java
import io.quarkus.builder.item.MultiBuildItem;
import io.quarkus.deployment.annotations.BuildProducer;
import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.builditem.FeatureBuildItem;

public class MyExtensionProcessor {

    @BuildStep
    FeatureBuildItem createFeature() {
        return new FeatureBuildItem("my-extension");
    }

    @BuildStep
    void createMyBuildItems(BuildProducer<MultiBuildItem> multiBuildItems) {
        // Produce custom build items
        multiBuildItems.produce(MultiBuildItem.builder().build());
    }
}
```

--------------------------------

### Build Native Executable (Gradle)

Source: https://quarkus.io/guides/redis

Compiles the Quarkus application into a native executable using Gradle and the native profile.

```bash
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Configure Default Cloud Events Subject

Source: https://quarkus.io/guides/kafka

This example configures the default `subject` attribute for outgoing Cloud Events. This value is used if the message itself does not specify this attribute.

```properties
mp.messaging.outgoing.your-channel-name.cloud-events-subject=user-events
```

--------------------------------

### Set Infinispan Dev Service Name

Source: https://quarkus.io/guides/infinispan-client-reference

Defines the value of the 'quarkus-dev-service-infinispan' label attached to the started container. This is used when 'shared' is true for service discovery.

```properties
quarkus.infinispan-client.devservices.service-name=my-infinispan-instance
```

--------------------------------

### User Tag Argument Handling Examples

Source: https://quarkus.io/guides/qute-reference

Illustrates different ways to pass arguments to user-defined tags, including unnamed arguments, named arguments, and default naming for single identifier values. Also shows how to access argument metadata using `_args`.

```HTML
{#myTag foo /} becomes {#myTag foo=foo /}
{#myTag "foo" /} becomes {#myTag foo="foo" /}
{#each _args}{it.key}={it.value}{/each}
```

--------------------------------

### Build Native Executable with Docker (CLI)

Source: https://quarkus.io/guides/jms

Command to build a native executable using Docker, bypassing local GraalVM installation. The --no-tests flag is recommended on Windows and macOS.

```bash
quarkus build --native --no-tests -Dquarkus.native.container-build=true
```

--------------------------------

### Add OpenTelemetry Extension (Gradle)

Source: https://quarkus.io/guides/opentelemetry

Add the `quarkus-opentelemetry` extension to your Quarkus project using Gradle.

```bash
./gradlew addExtension --extensions='opentelemetry'
```

--------------------------------

### Clone Quarkus Quickstarts Repository

Source: https://quarkus.io/guides/funqy-knative-events

This command clones the official Quarkus quickstarts repository from GitHub, which contains the necessary code for the Funqy Knative Events quickstart.

```Shell
git clone https://github.com/quarkusio/quarkus-quickstarts.git
```

--------------------------------

### Example Aggregated Temperature Data

Source: https://quarkus.io/guides/kafka-streams

Sample JSON output from the 'temperatures-aggregated' Kafka topic, demonstrating the structure of aggregated temperature data including station ID, name, min, max, average, and count.

```json
{"avg":34.7,"count":4,"max":49.4,"min":16.8,"stationId":9,"stationName":"Marrakesh","sum":138.8}
{"avg":15.7,"count":1,"max":15.7,"min":15.7,"stationId":2,"stationName":"Snowdonia","sum":15.7}
{"avg":12.8,"count":7,"max":25.5,"min":-13.8,"stationId":7,"stationName":"Porthsmouth","sum":89.7}
```

--------------------------------

### Build Native Executable with Docker (Maven)

Source: https://quarkus.io/guides/jms

Command to build a native executable using Docker with Maven, bypassing local GraalVM installation. The -DskipTests flag is recommended on Windows and macOS.

```bash
./mvnw install -Dnative -DskipTests -Dquarkus.native.container-build=true
```

--------------------------------

### Create Synthetic Bean with RUNTIME_INIT

Source: https://quarkus.io/guides/cdi-integration

This example demonstrates configuring a synthetic bean for `Foo.class` to be initialized during `RUNTIME_INIT`. It uses `setRuntimeInit()` and requires the associated recorder method to execute in the `RUNTIME_INIT` phase.

```Java
@BuildStep
@Record(RUNTIME_INIT)
SyntheticBeanBuildItem syntheticBean(TestRecorder recorder) {
   return SyntheticBeanBuildItem.configure(Foo.class).scope(Singleton.class)
                .setRuntimeInit()
                .runtimeValue(recorder.createFoo())
                .done();
}
```

--------------------------------

### LoggingSetupBuildItem for Logging Configuration

Source: https://quarkus.io/guides/all-builditems

A build item related to the overall logging setup in Quarkus. No specific parameters are detailed.

```Java
io.quarkus.deployment.logging.LoggingSetupBuildItem
```

--------------------------------

### Quarkus Gradle Build Command

Source: https://quarkus.io/guides/lifecycle

Command to build the Quarkus application using Gradle.

```bash
./gradlew build
```

--------------------------------

### Quarkus Configuration for REST Client Compression

Source: https://quarkus.io/guides/rest-client

Shows how to configure GZIP compression for Quarkus REST Client. It includes examples for global configuration and per-client overrides to automatically decode compressed responses.

```Properties
# global configuration is used for all clients
quarkus.rest-client.enable-compression=true

# per-client configuration overrides the global settings for a specific client
quarkus.rest-client.my-client.enable-compression=true
```

--------------------------------

### Test Endpoint with @TestHTTPEndpoint and @TestHTTPResource

Source: https://quarkus.io/guides/getting-started-testing

Specify an endpoint path using @TestHTTPEndpoint with a resource class, and optionally append a path with @TestHTTPResource. This example injects the URL for GreetingResource, which is mapped to '/hello'.

```java
package org.acme.getting.started.testing;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.quarkus.test.common.http.TestHTTPEndpoint;
import io.quarkus.test.common.http.TestHTTPResource;
import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class StaticContentTest {

    @TestHTTPEndpoint(GreetingResource.class)
    @TestHTTPResource
    URL url;

    @Test
    public void testIndexHtml() throws IOException {
        try (InputStream in = url.openStream()) {
            String contents = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            Assertions.assertEquals("hello", contents);
        }
    }
}
```

--------------------------------

### Example HAL Response (Single Item)

Source: https://quarkus.io/guides/resteasy

Shows the HAL format for a single record when requested with `Accept: application/hal+json`. The response includes the item's data and associated links.

```Shell
& curl -H "Accept:application/hal+json" -i localhost:8080/records/first
{
    "id": 1,
    "slug": "first",
    "value": "First value",
    "_links": {
        "list": {
            "href": "http://localhost:8081/records"
        },
        "first": {
            "href": "http://localhost:8081/records/first"
        }
    }
}
```

--------------------------------

### Build Quarkus Application (CLI)

Source: https://quarkus.io/guides/security-keycloak-authorization

Command to build the Quarkus application using the Quarkus CLI.

```bash
quarkus build
```

--------------------------------

### Configure Quarkus SmallRye GraphQL Error Extension Fields

Source: https://quarkus.io/guides/smallrye-graphql

Defines which extension fields should be included in GraphQL error responses. Examples include 'exception', 'classification', 'code', and 'description'.

```properties
quarkus.smallrye-graphql.error-extension-fields=exception,classification,code
```

--------------------------------

### Clearing All Caches with Quarkus CacheManager

Source: https://quarkus.io/guides/cache

Provides an example of how to clear all application caches using the `CacheManager` in Quarkus. It iterates through all cache names and invalidates each one.

```Java
package org.acme.cache;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import io.quarkus.cache.CacheManager;

@Singleton
public class CacheClearer {

    private final CacheManager cacheManager;

    public CacheClearer(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }

    public void clearAllCaches() {
        for (String cacheName : cacheManager.getCacheNames()) {
            cacheManager.getCache(cacheName).get().invalidateAll().await().indefinitely();
        }
    }
}
```

--------------------------------

### Create Quarkus Service for Injection

Source: https://quarkus.io/guides/getting-started

Defines a simple service class `GreetingService` annotated with `@ApplicationScoped` for dependency injection. This service provides a `greeting` method.

```Java
package org.acme;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GreetingService {

    public String greeting(String name) {
        return "hello " + name;
    }

}
```

--------------------------------

### Create Quarkus App with Maven Command

Source: https://quarkus.io/guides/lifecycle

This snippet shows how to create a new Quarkus application project using a Maven command. It configures the project's group ID and artifact ID, and specifies the `noCode` option to generate a project without example code.

```Shell
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=lifecycle-quickstart \
    -DnoCode
cd lifecycle-quickstart
```

--------------------------------

### Quarkus Native Build and Docker Execution

Source: https://quarkus.io/guides/native-reference

This section shows the shell commands to compile a Quarkus application into a native executable using Maven and then run it within a Docker container. The native build is performed with `mvnw package -DskipTests -Dnative`, and the Docker command starts the application, exposing port 8080.

```Shell
./mvnw package -DskipTests -Dnative
docker run -i --rm -p 8080:8080 test/debugging-native:1.0.0-SNAPSHOT
curl http://localhost:8080/string-builder # this will never complete
```

--------------------------------

### Enable Dev Services

Source: https://quarkus.io/guides/reactive-sql-clients

Controls whether Dev Services should start with the application in dev mode or tests. Dev Services are enabled by default unless connection details are explicitly provided.

```properties
quarkus.datasource.devservices.enabled=true
```

--------------------------------

### Configure Quarkus Datasource Properties

Source: https://quarkus.io/guides/security-jdbc

Sets up the necessary datasource configuration for the Quarkus application, specifying the database kind, username, password, and JDBC URL. This example uses PostgreSQL.

```Properties
quarkus.datasource.db-kind=postgresql
quarkus.datasource.username=quarkus
quarkus.datasource.password=quarkus
quarkus.datasource.jdbc.url=jdbc:postgresql:elytron-security-jdbc
```

--------------------------------

### Run Quarkus Application with Gradle

Source: https://quarkus.io/guides/spring-data-jpa

This command starts the Quarkus application in development mode using Gradle. It leverages Gradle's build capabilities for a smooth development experience.

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### OpenTelemetrySdkBuildItem Configuration

Source: https://quarkus.io/guides/all-builditems

Configuration for OpenTelemetry SDK integration, including build-time enablement for tracing, metrics, and logging, as well as runtime enablement.

```Java
io.quarkus.arc.deployment.OpenTelemetrySdkBuildItem
```

--------------------------------

### Build Quarkus Application (CLI)

Source: https://quarkus.io/guides/funqy-gcp-functions

Builds the Quarkus application using the Quarkus CLI. This command compiles the code and packages it for deployment.

```bash
quarkus build
```

--------------------------------

### Handling Failures in Reactive Routes

Source: https://quarkus.io/guides/reactive-routes

Provides an example of a failure handler for reactive routes. The handler method accepts a Throwable parameter to catch specific exceptions and respond accordingly.

```Java
@Route(type = HandlerType.FAILURE)
void unsupported(UnsupportedOperationException e, HttpServerResponse response) {
  response.setStatusCode(501).end(e.getMessage());
}
```

--------------------------------

### Configure Dev Services Volumes

Source: https://quarkus.io/guides/reactive-sql-clients

Maps host paths to container paths for Dev Services. Paths starting with 'classpath:' are read-only resources. File system paths are read-write and may be modified.

```properties
quarkus.datasource.devservices.volumes."host-path"=container-path
quarkus.datasource."datasource-name".devservices.volumes."host-path"=container-path
```

```bash
export QUARKUS_DATASOURCE_DEVSERVICES_VOLUMES__HOST_PATH_=container-path
```

--------------------------------

### Build Docker Image

Source: https://quarkus.io/guides/native-reference

Builds the Docker image with the tag 'fedora-tools:v1' from the current directory's Dockerfile.

```shell
docker build -t fedora-tools:v1 .
```

--------------------------------

### Generate Quarkus Native Build Reports

Source: https://quarkus.io/guides/native-reference

Executes the Maven wrapper to package the Quarkus application in native mode, skipping tests and enabling the generation of detailed build reports.

```bash
./mvnw package -DskipTests -Dnative \
    -Dquarkus.native.enable-reports
```

--------------------------------

### Register Custom CDI Context with Quarkus

Source: https://quarkus.io/guides/cdi-integration

This example demonstrates registering a custom CDI context, such as `TransactionScoped`, using `ContextRegistrationPhaseBuildItem` and `ContextConfiguratorBuildItem`. It configures the context to be transactional.

```Java
@BuildStep
ContextConfiguratorBuildItem registerContext(ContextRegistrationPhaseBuildItem phase) {
      return new ContextConfiguratorBuildItem(phase.getContext().configure(TransactionScoped.class).normal().contextClass(TransactionContext.class));
}
```

--------------------------------

### Delete AWS Lambda Function

Source: https://quarkus.io/guides/aws-lambda

Use the `delete` command with the `manage.sh` script to remove your deployed Lambda function. Commands can be stacked, for example, to delete and then create.

```sh
sh target/manage.sh delete
```

```sh
sh target/manage.sh delete create
```

--------------------------------

### Build Quarkus Application (Maven)

Source: https://quarkus.io/guides/security-keycloak-authorization

Command to build the Quarkus application using Maven.

```bash
./mvnw install
```

--------------------------------

### Run Quarkus Application in Dev Mode (CLI)

Source: https://quarkus.io/guides/quartz

Starts the Quarkus application in development mode using the Quarkus CLI. This allows for live coding and hot-reloading.

```Shell
quarkus dev
```

--------------------------------

### Define Kotlin Entity for Repository Pattern

Source: https://quarkus.io/guides/hibernate-orm-panache-kotlin

Example of a standard Jakarta Persistence entity in Kotlin, suitable for use with the repository pattern in Quarkus.

```kotlin
@Entity
class Person {
    @Id
    @GeneratedValue
    var id: Long? = null;
    lateinit var name: String
    lateinit var birth: LocalDate
    lateinit var status: Status
}
```

--------------------------------

### Build Native Executable (Maven)

Source: https://quarkus.io/guides/resteasy-client-multipart

Command to build a native executable for the Quarkus application using Maven.

```Shell
./mvnw install -Dnative
```

--------------------------------

### Specify Keycloak Dev Services Start Command

Source: https://quarkus.io/guides/security-oidc-configuration-properties-reference

Defines the command used to start Keycloak. This property is useful for experimenting with different Keycloak startup options, but it is ignored when loading legacy Keycloak WildFly images.

```properties
quarkus.keycloak.devservices.start-command=start-dev --features=scripts
```

--------------------------------

### Quarkus Maven Build Command

Source: https://quarkus.io/guides/lifecycle

Command to build the Quarkus application using Maven.

```bash
./mvnw install
```

--------------------------------

### Create Quarkus Project with Scheduler Extension (CLI)

Source: https://quarkus.io/guides/scheduler

Creates a new Quarkus application using the Quarkus CLI, including the REST and scheduler extensions. It also navigates into the created project directory.

```bash
quarkus create app org.acme:scheduler-quickstart \
    --extension='rest,scheduler' \
    --no-code
cd scheduler-quickstart
```

--------------------------------

### Run Quarkus Application (Maven)

Source: https://quarkus.io/guides/vertx

Command to run a Quarkus application in development mode using Maven. This command starts the application, allowing for hot-reloading and easy testing of endpoints.

```CLI
./mvnw quarkus:dev
```

--------------------------------

### Copy Executable from Runtime Container

Source: https://quarkus.io/guides/native-reference

Demonstrates copying a native executable from a running Quarkus runtime container to the host machine for local inspection.

```shell
docker run -i --rm --name=mytest -p 8080:8080 test/debugging-native:1.0.0-SNAPSHOT
docker cp mytest:/work/application path/on/host/
```

--------------------------------

### Add OpenTelemetry Extension (Maven)

Source: https://quarkus.io/guides/opentelemetry

Add the `quarkus-opentelemetry` extension to your Quarkus project using Maven.

```bash
./mvnw quarkus:add-extension -Dextensions='opentelemetry'
```

--------------------------------

### Create Quarkus AMQP Producer Project using CLI

Source: https://quarkus.io/guides/amqp

This command uses the Quarkus CLI to create a new application project named 'amqp-quickstart-producer'. It includes the 'rest-jackson' extension for JSON handling and the 'messaging-amqp' extension for AMQP communication. The '--no-code' flag indicates that the project should be generated without sample code.

```bash
quarkus create app org.acme:amqp-quickstart-producer \
    --extension='rest-jackson,messaging-amqp' \
    --no-code
```

--------------------------------

### Run Quarkus Application in Native Mode

Source: https://quarkus.io/guides/security-getting-started-tutorial

Command to run a Quarkus application compiled in native mode. This executable is typically faster and uses less memory than the JVM version.

```shell
./target/security-jpa-quickstart-1.0.0-SNAPSHOT-runner
```

--------------------------------

### Run Quarkus App in Dev Mode (Maven)

Source: https://quarkus.io/guides/security-jwt

Starts the Quarkus application in development mode using Maven. This enables live coding and hot-reloading for faster development cycles.

```Shell
./mvnw quarkus:dev
```

--------------------------------

### List Extensions by Support Scope

Source: https://quarkus.io/guides/cli-tooling

Lists extensions filtered by a specific support scope, useful when an extension catalog is limited to a particular offering. This feature was introduced in version 3.26.0.

```bash
quarkus ext list --support-scope
```

--------------------------------

### Contribute to Quarkus Documentation

Source: https://quarkus.io/guides/index

This guide provides instructions on how to contribute to the Quarkus documentation. It outlines the recommended Diátaxis content types, workflow, and style guidance to ensure content quality and consistency.

```markdown
# How to Contribute to Quarkus Documentation

Follow these steps to contribute effectively:

1.  **Understand Diátaxis**: Familiarize yourself with the Diátaxis framework for technical documentation.
2.  **Choose Content Type**: Select the appropriate type (tutorial, how-to, reference, explanation).
3.  **Write Content**: Follow the style guide and workflow.
4.  **Submit Changes**: Use the recommended version control process.
```

--------------------------------

### Retrieve Fruits via REST API

Source: https://quarkus.io/guides/cassandra

This curl command sends a GET request to the application's REST API to retrieve all fruit entries.

```shell
curl -X GET http://localhost:8080/fruits
```

--------------------------------

### Add Hibernate ORM Panache and PostgreSQL Dependencies

Source: https://quarkus.io/guides/getting-started-dev-services

Commands to add the necessary Quarkus extensions for Hibernate ORM with Panache and PostgreSQL JDBC driver using Maven, Gradle, or the Quarkus CLI.

```Shell
quarkus extension add hibernate-orm-panache,jdbc-postgresql
```

```Maven
./mvnw quarkus:add-extension -Dextensions='hibernate-orm-panache,jdbc-postgresql'
```

```Gradle
./gradlew addExtension --extensions='hibernate-orm-panache,jdbc-postgresql'
```

--------------------------------

### Build Quarkus Project (Maven)

Source: https://quarkus.io/guides/funqy-gcp-functions

Builds the Quarkus project using the Maven wrapper script. This command compiles and packages the application for deployment.

```bash
./mvnw install
```

--------------------------------

### Get RSS for Quarkus Application in Docker

Source: https://quarkus.io/guides/performance-measure

This example demonstrates how to find the RSS for a Quarkus application running in a Docker container by first identifying the container ID using a filter.

```bash
$ docker top $(docker ps -q --filter ancestor=quarkus/myapp) -o pid,rss,args
```

--------------------------------

### Build Native Executable with Docker (CLI)

Source: https://quarkus.io/guides/funqy-aws-lambda

Build a native executable using Docker for non-Linux systems (Windows, macOS) to ensure compatibility with Amazon Lambda. Requires Docker to be installed locally.

```bash
quarkus build --native --no-tests -Dquarkus.native.container-build=true
```

--------------------------------

### Native Executable Container Image for AWS Lambda

Source: https://quarkus.io/guides/aws-lambda

A Dockerfile example for deploying a Quarkus native executable application to AWS Lambda using a container image. It uses a provided runtime base image and places the native binary correctly.

```dockerfile
FROM  public.ecr.aws/lambda/provided

ADD target/my-service-0.0.1-SNAPSHOT-runner /var/runtime/bootstrap
RUN chmod ugo+x /var/runtime/bootstrap

CMD ["io.quarkus.amazon.lambda.runtime.QuarkusStreamHandler::handleRequest"]
```

--------------------------------

### Login to Google Cloud

Source: https://quarkus.io/guides/funqy-gcp-functions

Logs the user into the Google Cloud platform, which is necessary for deploying applications. This command initiates the authentication process.

```bash
gcloud auth login
```

--------------------------------

### Quarkus Legacy REST Client (RESTEasy Classic)

Source: https://quarkus.io/guides/index

Guides on using the RESTEasy Classic REST Client in Quarkus for simplified interaction with REST APIs, including JSON handling.

```java
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public class LegacyRestClient {

    public String getResource(String url) {
        Client client = ClientBuilder.newClient();
        Response response = client.target(url).request(MediaType.APPLICATION_JSON).get();
        return response.readEntity(String.class);
    }
}
```

--------------------------------

### Create Quarkus Kotlin Project with Maven

Source: https://quarkus.io/guides/kotlin

Generates a new Quarkus project with Kotlin and REST Jackson extensions using the Quarkus Maven plugin.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=rest-kotlin-quickstart \
    -Dextensions='kotlin,rest-jackson'
cd rest-kotlin-quickstart
```

--------------------------------

### Run Quarkus App with Gradle

Source: https://quarkus.io/guides/kafka-schema-registry-avro

Starts the Quarkus application in development mode using the Gradle wrapper. This command utilizes Gradle to manage the build and execution of the application, providing a similar development experience to Maven.

```bash
./gradlew --console=plain quarkusDev
```

--------------------------------

### Building Quarkus Application with Gradle

Source: https://quarkus.io/guides/kafka-schema-registry-avro

Builds the Quarkus application using Gradle. This command compiles the code, runs tests, and packages the application for execution.

```bash
./gradlew build
```

--------------------------------

### Quarkus Continuous Testing Success Output

Source: https://quarkus.io/guides/continuous-testing

Example output showing that all tests have passed after being run automatically due to code changes. It includes the number of tests run and their duration.

```Shell
--
Tests all passed, 2 tests were run, 0 were skipped. Tests took 1470ms.
Press [r] to re-run, [v] to view full results, [p] to pause, [h] for more options>
```

--------------------------------

### Run Quarkus App in Dev Mode (Gradle)

Source: https://quarkus.io/guides/security-jwt

Starts the Quarkus application in development mode using Gradle. This command ensures plain console output for better readability during development.

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Invoke BigDecimal Method from Quarkus Template

Source: https://quarkus.io/guides/qute-reference

Example of calling the 'setScale' method on a BigDecimal object directly within a Quarkus template, facilitated by the @TemplateData annotation targeting BigDecimal.

```templating
{#each items}
  {it.price.setScale(2, rounding)}
{/each}
```

--------------------------------

### Quarkus JUnit 5 Test Example

Source: https://quarkus.io/guides/getting-started

A sample JUnit 5 test class for a Quarkus application, demonstrating how to test REST endpoints using RestAssured. It includes tests for a basic '/hello' endpoint and a '/hello/greeting/{name}' endpoint.

```Java
package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class GreetingResourceTest {

    @Test
    public void testHelloEndpoint() {
        given()
          .when().get("/hello")
          .then()
             .statusCode(200)
             .body(is("Hello from Quarkus REST"));
    }

    @Test
    public void testGreetingEndpoint() {
        String uuid = UUID.randomUUID().toString();
        given()
          .pathParam("name", uuid)
          .when().get("/hello/greeting/{name}")
          .then()
            .statusCode(200)
            .body(is("hello " + uuid));
    }

}
```

--------------------------------

### Generate Native Executable for Quarkus Application

Source: https://quarkus.io/guides/scheduler

Demonstrates how to create a native executable for the Quarkus application using Maven, Gradle, or the Quarkus CLI.

```Shell
quarkus build --native
```

```Shell
./mvnw install -Dnative
```

```Shell
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Log Docker to ECR and Push Image

Source: https://quarkus.io/guides/aws-lambda

Logs your Docker client into your Amazon Elastic Container Registry (ECR) and pushes a Docker image to it. Requires AWS CLI and Docker installed.

```bash
aws ecr get-login-password --region region | docker login --username AWS --password-stdin [YOUR AWS ACCOUNT ID].dkr.ecr.[YOUR AWS ACCOUNT REGION].amazonaws.com
docker push [YOUR AWS ACCOUNT ID].dkr.ecr.[YOUR AWS ACCOUNT REGION].amazonaws.com/my/test/quarkus-lambda:v1
```

--------------------------------

### Configure Default Cloud Events Data Schema

Source: https://quarkus.io/guides/kafka

This example configures the default `dataschema` attribute for outgoing Cloud Events. This value is used if the message itself does not specify this attribute.

```properties
mp.messaging.outgoing.your-channel-name.cloud-events-data-schema=http://example.com/my-schema
```

--------------------------------

### Running Quarkus Applications in Native Mode

Source: https://quarkus.io/guides/amqp

Commands to set the QUARKUS_MODE environment variable to 'native' and then run the Docker Compose setup. This executes the previously built native executables.

```bash
export QUARKUS_MODE=native
docker compose up --build
```

--------------------------------

### Start Quarkus Application in Dev Mode

Source: https://quarkus.io/guides/telemetry-micrometer-tutorial

Commands to start the Quarkus application in development mode using the Quarkus CLI, Maven wrapper, or Gradle wrapper. This allows for live coding and easy testing.

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Build Native Executable with Maven

Source: https://quarkus.io/guides/mongodb

Builds a native executable for a Quarkus application using the Maven wrapper. This command compiles the application and prepares it for native execution.

```shell
./mvnw install -Dnative
```

--------------------------------

### Run Quarkus Application in Dev Mode

Source: https://quarkus.io/guides/spring-data-jpa

This command starts the Quarkus application in development mode. It's a general command applicable regardless of the build tool used.

```Shell
quarkus dev
```

--------------------------------

### Run Native Executable

Source: https://quarkus.io/guides/cassandra

Runs the native executable generated after the build process. This command allows you to launch the compiled application.

```shell
./target/cassandra-quarkus-quickstart-*-runner
```

--------------------------------

### Quarkus WebSockets with Undertow

Source: https://quarkus.io/guides/index

Details how Quarkus applications can utilize WebSockets, powered by the Undertow server, to build interactive web applications.

```java
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;

@ServerEndpoint("/websocket/chat")
public class ChatEndpoint {

    @OnOpen
    public void onOpen(Session session) {
        System.out.println("WebSocket opened: " + session.getId());
    }

    @OnMessage
    public void onMessage(String message, Session session) throws IOException {
        System.out.println("Message from " + session.getId() + ": " + message);
        session.getBasicRemote().sendText("Echo: " + message);
    }
}
```

--------------------------------

### Enable Quarkus MongoDB Dev Services

Source: https://quarkus.io/guides/mongodb

Controls whether DevServices for MongoDB is enabled. When enabled, Quarkus automatically configures and starts a MongoDB instance in Dev or Test mode.

```properties
quarkus.mongodb.devservices.enabled=true
```

--------------------------------

### Configure SQL Load Script

Source: https://quarkus.io/guides/hibernate-orm

Sets the paths to files containing SQL statements to be executed when Hibernate ORM starts. Defaults to `import.sql` in dev/test modes and `no-file` in production.

```properties
quarkus.hibernate-orm.sql-load-script=import.sql
```

```properties
quarkus.hibernate-orm."my-persistence-unit".sql-load-script=schema.sql
```

```properties
quarkus.hibernate-orm.sql-load-script=no-file
```

--------------------------------

### Create Quarkus Project with SmallRye Fault Tolerance (Maven)

Source: https://quarkus.io/guides/smallrye-fault-tolerance

Creates a new Quarkus application using the Maven command-line tool, including the 'smallrye-fault-tolerance' and 'rest-jackson' extensions. It also demonstrates how to navigate into the created project directory.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=microprofile-fault-tolerance-quickstart \
    -Dextensions='smallrye-fault-tolerance,rest-jackson' \
    -DnoCode
cd microprofile-fault-tolerance-quickstart
```

--------------------------------

### Docker Compose for Kafka Streams Setup

Source: https://quarkus.io/guides/kafka-streams

Defines the Docker Compose configuration for launching Kafka, ZooKeeper, a producer, and an aggregator service. It specifies container images, ports, environment variables, networks, and dependencies.

```yaml
version: '3.5'

services:
  zookeeper:
    image: quay.io/strimzi/kafka:0.41.0-kafka-3.7.0
    command: [
      "sh", "-c",
      "bin/zookeeper-server-start.sh config/zookeeper.properties"
    ]
    ports:
      - "2181:2181"
    environment:
      LOG_DIR: /tmp/logs
    networks:
      - kafkastreams-network
  kafka:
    image: quay.io/strimzi/kafka:0.41.0-kafka-3.7.0
    command: [
      "sh", "-c",
      "bin/kafka-server-start.sh config/server.properties --override listeners=$${KAFKA_LISTENERS} --override advertised.listeners=$${KAFKA_ADVERTISED_LISTENERS} --override zookeeper.connect=$${KAFKA_ZOOKEEPER_CONNECT} --override num.partitions=$${KAFKA_NUM_PARTITIONS}"
    ]
    depends_on:
      - zookeeper
    ports:
      - "9092:9092"
    environment:
      LOG_DIR: "/tmp/logs"
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://kafka:9092
      KAFKA_LISTENERS: PLAINTEXT://0.0.0.0:9092
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_NUM_PARTITIONS: 3
    networks:
      - kafkastreams-network

  producer:
    image: quarkus-quickstarts/kafka-streams-producer:1.0
    build:
      context: producer
      dockerfile: src/main/docker/Dockerfile.${QUARKUS_MODE:-jvm}
    environment:
      KAFKA_BOOTSTRAP_SERVERS: kafka:9092
    networks:
      - kafkastreams-network

  aggregator:
    image: quarkus-quickstarts/kafka-streams-aggregator:1.0
    build:
      context: aggregator
      dockerfile: src/main/docker/Dockerfile.${QUARKUS_MODE:-jvm}
    environment:
      QUARKUS_KAFKA_STREAMS_BOOTSTRAP_SERVERS: kafka:9092
    networks:
      - kafkastreams-network

networks:
  kafkastreams-network:
    name: ks
```

--------------------------------

### Run Quarkus Application (Gradle)

Source: https://quarkus.io/guides/vertx

Command to run a Quarkus application in development mode using Gradle. This command starts the application with plain console output, facilitating development and testing.

```CLI
./gradlew --console=plain quarkusDev
```

--------------------------------

### Configure Redis Load Scripts

Source: https://quarkus.io/guides/redis-reference

Shows how to configure Quarkus to load data into Redis on startup using specified scripts. Properties can be set for the default client or named clients, allowing for different scripts per client.

```Properties
quarkus.redis.load-script=import.redis
quarkus.redis.my-redis.load-script=actors.redis, movies.redis

```

--------------------------------

### Gift Entity Example

Source: https://quarkus.io/guides/hibernate-orm

A simple Java entity class named `Gift` with an auto-generated ID and a name property, suitable for use with Hibernate ORM.

```Java
@Entity
public class Gift {
    private Long id;
    private String name;

    @Id
    @GeneratedValue
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
```

--------------------------------

### Start Quarkus Dev Mode (Gradle)

Source: https://quarkus.io/guides/observability-devservices-lgtm

Starts the Quarkus application in development mode using Gradle.

```bash
./gradlew --console=plain quarkusDev
```

--------------------------------

### Custom Type Adaptation with Adapter (Java)

Source: https://quarkus.io/guides/smallrye-graphql

Provides an example of using the @AdaptWith annotation and a custom Adapter class to handle complex type mappings between Java objects and GraphQL types.

```Java
    public class Profile {
        // Map this to an email address
        @AdaptWith(AddressAdapter.class)
        public Address address;

        // other getters/setters...
    }

    public class AddressAdapter implements Adapter<EmailAddress, Address> {

        @Override
        public Address from(EmailAddress email) {
            Address a = new Address();
            a.addressType = AddressType.email;
            a.addLine(email.getValue());
            return a;
        }

        @Override
        public EmailAddress to(Address address) {
            if (address != null && address.addressType != null && address.addressType.equals(AddressType.email)) {
                return new EmailAddress(address.lines.get(0));
            }
            return null;
        }
    }
```

--------------------------------

### Check Kafka Streams Readiness Health

Source: https://quarkus.io/guides/kafka-streams

Example of checking the readiness health endpoint (/q/health/ready) for a Quarkus Kafka Streams application. This check verifies if all required Kafka topics are available.

```HTTP
curl -i http://aggregator:8080/q/health/ready

HTTP/1.1 503 Service Unavailable
content-type: application/json; charset=UTF-8
content-length: 265

{
    "status": "DOWN",
    "checks": [
        {
            "name": "Kafka Streams topics health check",
            "status": "DOWN",
            "data": {
                "missing_topics": "weather-stations,temperature-values"
            }
        }
    ]
}
```

--------------------------------

### Configure Infinispan Dev Services Configuration Files

Source: https://quarkus.io/guides/infinispan-client-reference

Provides Infinispan Server configuration chunks to be passed to the container. This allows for fine-grained control over the server's configuration.

```properties
quarkus.infinispan-client."client-name".devservices.config-files=classpath:my-infinispan-config.xml
```

--------------------------------

### Configure MongoDB Hosts

Source: https://quarkus.io/guides/mongodb

This configuration property allows you to specify the MongoDB server addresses. You can provide a single host or multiple hosts for a cluster setup. The format is `host:port`.

```properties
quarkus.mongodb.hosts=127.0.0.1:27017
```

--------------------------------

### Send, Publish, and Request Messages via EventBus

Source: https://quarkus.io/guides/vertx-reference

Provides examples of the core methods for interacting with the Vert.x Event Bus: `send` for one-to-one communication, `publish` for broadcasting, and `request` for request-reply patterns.

```Java
// Case 1
bus.send("greeting", name)
// Case 2
bus.publish("greeting", name)
// Case 3
Uni<String> response = bus.<String>request("address", "hello, how are you?")
        .onItem().transform(Message::body);
```

--------------------------------

### Map Quarkus Configuration to Objects

Source: https://quarkus.io/guides/index

Group multiple configuration properties into an object for better organization and type safety. This guide explains how to map configuration to Java objects.

```Java
/*
 * This is a placeholder for mapping Quarkus configuration to objects.
 * Example: A configuration class.
 */
// import io.quarkus.arc.config.ConfigProperties;
// import jakarta.enterprise.context.ApplicationScoped;
//
// @ApplicationScoped
// @ConfigProperties(prefix = "app.custom")
// public class AppConfig {
//     private String message;
//
//     public String getMessage() {
//         return message;
//     }
//
//     public void setMessage(String message) {
//         this.message = message;
//     }
// }

```

--------------------------------

### Add Quarkus REST Extension (Maven)

Source: https://quarkus.io/guides/grpc-getting-started

This XML snippet adds the Quarkus REST extension (formerly RESTEasy Reactive) to your Maven project's `pom.xml`. This is required as the `quarkus-grpc` extension relies on the reactive programming model.

```XML
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-rest</artifactId>
</dependency>
```

--------------------------------

### Quarkus Command Mode Test Example

Source: https://quarkus.io/guides/command-mode-reference

This Java code provides an example of testing a Quarkus command-mode application using `@QuarkusMainTest` and the `@Launch` annotation to simulate command-line arguments and verify output.

```Java
import io.quarkus.test.junit.main.Launch;
import io.quarkus.test.junit.main.LaunchResult;
import io.quarkus.test.junit.main.QuarkusMainLauncher;
import io.quarkus.test.junit.main.QuarkusMainTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

@QuarkusMainTest
public class HelloTest {

    @Test
    @Launch("World")
    public void testLaunchCommand(LaunchResult result) {
        Assertions.assertTrue(result.getOutput().contains("Hello World"));
    }

    @Test
    @Launch(value = {}, exitCode = 1) 
    public void testLaunchCommandFailed() {
    }

    @Test
    public void testManualLaunch(QuarkusMainLauncher launcher) {
        LaunchResult result = launcher.launch("Everyone");
        Assertions.assertEquals(0, result.exitCode());
        Assertions.assertTrue(result.getOutput().contains("Hello Everyone"));
    }
}
```

--------------------------------

### Format Simple Messages with Qute

Source: https://quarkus.io/guides/qute-reference

Demonstrates the basic usage of the `Qute.fmt()` static method for formatting simple messages. It shows how to use positional placeholders, named parameters with default values, and HTML content formatting with entity escaping. It also illustrates conditional rendering using the `{#if}` section.

```Java
import io.quarkus.qute.Qute;

Qute.fmt("Hello {}!", "Lucy"); 
// => Hello Lucy!

Qute.fmt("Hello {name} {surname ?: 'Default'}!", Map.of("name", "Andy")); 
// => Hello Andy Default!

Qute.fmt("<html>{header}</html>").contentType("text/html").data("header", "<h1>My header</h1>").render(); 
// <html>&lt;h1&gt;Header&lt;/h1&gt;</html> 

Qute.fmt("I am {#if ok}happy{#else}sad{/if}!", Map.of("ok", true)); 
// => I am happy!
```

--------------------------------

### Run Quarkus Application in Dev Mode

Source: https://quarkus.io/guides/security-oidc-bearer-token-authentication-tutorial

These commands initiate the Quarkus application in development mode. This mode automatically starts a Keycloak container and imports a realm configuration, simplifying local development and testing.

```cli
quarkus dev
```

```maven
./mvnw quarkus:dev
```

```gradle
./gradlew --console=plain quarkusDev
```

--------------------------------

### Build Quarkus Application in Native Mode

Source: https://quarkus.io/guides/security-oidc-bearer-token-authentication-tutorial

These commands build the Quarkus application for native execution. Enabling the 'native' profile compiles the application into a self-contained binary, optimized for minimal resource usage and without requiring a JVM in the production environment.

```cli
quarkus build --native
```

```maven
./mvnw install -Dnative
```

```gradle
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Create Quarkus App with SmallRye Health (CLI)

Source: https://quarkus.io/guides/smallrye-health

Creates a new Quarkus application using the Quarkus CLI, including the 'smallrye-health' extension. It also shows how to navigate into the created project directory.

```bash
quarkus create app org.acme:microprofile-health-quickstart \
    --extension='smallrye-health' \
    --no-code
cd microprofile-health-quickstart
```

--------------------------------

### Configure Default Infinispan Dev Service Client

Source: https://quarkus.io/guides/infinispan-client-reference

Determines if a default Infinispan client is automatically created when the configuration is empty. This is useful when an Infinispan Server needs to be started without necessarily connecting a client.

```properties
quarkus.infinispan-client.devservices.create-default-client=false
```

--------------------------------

### Configure Quarkus Kotlin with Gradle (Kotlin DSL)

Source: https://quarkus.io/guides/kotlin

This snippet demonstrates the Gradle configuration using the Kotlin DSL for a Quarkus project. It includes Kotlin plugin declarations, repository definitions, dependency management, and the all-open plugin configuration.

```Kotlin
plugins {
    kotlin("jvm") version "2.2.10" __**(1)**
    kotlin("plugin.allopen") version "2.2.10"
    id("io.quarkus")
}

repositories {
    mavenLocal()
    mavenCentral()
}

val quarkusPlatformGroupId: String by project
val quarkusPlatformArtifactId: String by project
val quarkusPlatformVersion: String by project

group = "..."
version = "1.0.0-SNAPSHOT"


repositories {
    mavenLocal()
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib-jdk8"))

    implementation(enforcedPlatform("${quarkusPlatformGroupId}:${quarkusPlatformArtifactId}:${quarkusPlatformVersion}"))

    implementation("io.quarkus:quarkus-kotlin")
    implementation("io.quarkus:quarkus-rest")
    implementation("io.quarkus:quarkus-rest-jackson")

    testImplementation("io.quarkus:quarkus-junit5")
    testImplementation("io.rest-assured:rest-assured")
}

group = '...' // set your group
version = "1.0.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

allOpen { __**(2)**
    annotation("jakarta.ws.rs.Path")
    annotation("jakarta.enterprise.context.ApplicationScoped")
    annotation("jakarta.persistence.Entity")
    annotation("io.quarkus.test.junit.QuarkusTest")
}

kotlin {
	compilerOptions {
		jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21
		javaParameters = true
	}
}
```

--------------------------------

### Repository Fragment Implementation

Source: https://quarkus.io/guides/spring-data-jpa

Provides the implementation for a repository fragment. This example shows a custom `findAll` method using `JpaOperations` and a method to convert a person's name to uppercase.

```Java
import java.util.List;

import io.quarkus.hibernate.orm.panache.runtime.JpaOperations;

public class PersonFragmentImpl implements PersonFragment {

    @Override
    public List<Person> findAll() {
        // do something here
        return (List<Person>) JpaOperations.findAll(Person.class).list();
    }

    @Override
    public void makeNameUpperCase(Person person) {
        person.setName(person.getName().toUpperCase());
    }
}
```

--------------------------------

### Start Quarkus Development Mode (CLI)

Source: https://quarkus.io/guides/gradle-tooling

Starts the Quarkus development mode using the command-line interface. This mode provides hot deployment and automatic reflection of changes.

```Shell
quarkus dev
```

--------------------------------

### Inject InMemorySpanExporter and Get Spans

Source: https://quarkus.io/guides/opentelemetry

This Java code shows how to inject the InMemorySpanExporter and retrieve the list of finished spans. This is typically used in test scenarios to assert on the telemetry data.

```Java
@Inject
    InMemorySpanExporter inMemorySpanExporter;

    //...

    List<SpanData> finishedSpanItems = inMemorySpanExporter.getFinishedSpanItems();
```

--------------------------------

### Create Quarkus Project with Redis Client (CLI)

Source: https://quarkus.io/guides/redis

Creates a new Quarkus application using the Quarkus CLI, including the redis-client and rest-jackson extensions. It also specifies to not generate initial code.

```bash
quarkus create app org.acme:redis-quickstart \
    --extension='redis-client,rest-jackson' \
    --no-code
cd redis-quickstart
```

--------------------------------

### Implement ClientHeadersFactory for Custom Headers (Java)

Source: https://quarkus.io/guides/rest-client

Provides an example of implementing the ClientHeadersFactory interface in Java to dynamically add custom headers, such as a request UUID, to outgoing REST client requests.

```Java
package org.acme.rest.client;

import org.eclipse.microprofile.rest.client.ext.ClientHeadersFactory;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.MultivaluedMap;
import java.util.UUID;

@ApplicationScoped
public class RequestUUIDHeaderFactory implements ClientHeadersFactory {

    @Override
    public MultivaluedMap<String, String> update(MultivaluedMap<String, String> incomingHeaders, MultivaluedMap<String, String> clientOutgoingHeaders) {
        MultivaluedMap<String, String> result = new MultivaluedHashMap<>();
        result.add("X-request-uuid", UUID.randomUUID().toString());
        return result;
    }
}
```

--------------------------------

### Use Funqy Google Cloud Functions Binding

Source: https://quarkus.io/guides/index

Explains Funqy's Google Cloud Platform Functions binding, facilitating the deployment of Funqy functions on Google Cloud Functions. This guide details the integration.

```Java
/*
 * This is a placeholder for Funqy Google Cloud Functions binding code.
 * Quarkus handles the GCP integration automatically with the correct dependencies.
 */
// @Funq
// public String handleGcpRequest(String input) {
//     return "Processed by Google Cloud Function: " + input;
// }

```

--------------------------------

### Access Quarkus Configuration Programmatically

Source: https://quarkus.io/guides/config-reference

Demonstrates how to retrieve configuration values programmatically using the SmallRyeConfig API. This is useful when CDI injection is not available. It shows how to get a specific value or an optional value.

```Java
SmallRyeConfig config = org.eclipse.microprofile.config.ConfigProvider.getConfig().unwrap(SmallRyeConfig.class);
String databaseName = config.getValue("database.name", String.class);
Optional<String> maybeDatabaseName = config.getOptionalValue("database.name", String.class);
```

--------------------------------

### Call User Tag in Template

Source: https://quarkus.io/guides/qute-reference

Example of calling a user-defined tag (`itemDetail`) within a Qute template loop. It passes an `item` object and a named parameter `showImage=true`, and injects content into the tag.

```HTML
<ul>
{#for item in items}
  <li>
  {#itemDetail item showImage=true}
    = <b>{item.name}</b>
  {/itemDetail}
  </li>
{/for}
</ul>
```

--------------------------------

### Quarkus Flyway: Auto-Generate Initial Migration

Source: https://quarkus.io/guides/hibernate-orm

Enables automatic generation of an initial Flyway migration script from Hibernate ORM's schema in Quarkus development mode. This simplifies the transition from Hibernate-managed schemas to Flyway-managed schemas. It configures Flyway to baseline on migrate, migrate at start, and clean at start in development and test profiles.

```Properties
quarkus.flyway.baseline-on-migrate=true
quarkus.flyway.migrate-at-start=true
%dev.quarkus.flyway.clean-at-start=true
%test.quarkus.flyway.clean-at-start=true
```

--------------------------------

### Build Quarkus Application

Source: https://quarkus.io/guides/security-oidc-bearer-token-authentication-tutorial

These commands compile the Quarkus application for deployment. The build process prepares the application artifacts for execution in JVM or native modes.

```cli
quarkus build
```

```maven
./mvnw install
```

```gradle
./gradlew build
```

--------------------------------

### Build Native Executable (CLI)

Source: https://quarkus.io/guides/resteasy-client-multipart

Command to build a native executable for the Quarkus application using the Quarkus CLI.

```Shell
quarkus build --native
```

--------------------------------

### Configure Quarkus Kubernetes Readiness Probe Initial Delay

Source: https://quarkus.io/guides/deploying-to-kubernetes

Sets the initial delay before the readiness probes start. This allows the application to initialize fully before being subjected to health checks. The value is a duration, for example, '5S'.

```properties
quarkus.kubernetes.readiness-probe.initial-delay=5S
```

--------------------------------

### Quarkus Maven Native Build Command

Source: https://quarkus.io/guides/lifecycle

Command to build a native executable for the Quarkus application using Maven.

```bash
./mvnw install -Dnative
```

--------------------------------

### Configure Kubernetes Startup Probe Exec Action

Source: https://quarkus.io/guides/deploying-to-kubernetes

Defines the command to be executed for the Kubernetes startup probe. This allows for custom command-based health checks.

```properties
quarkus.kubernetes.startup-probe.exec-action=<your-command>
```

--------------------------------

### Proactive Authentication Configuration

Source: https://quarkus.io/guides/websockets-next-reference

Configures proactive authentication for WebSocket handshake requests. Setting 'quarkus.http.auth.proactive=false' means authentication will only start when a specific annotation like @BearerTokenAuthentication is detected.

```Properties
quarkus.http.auth.proactive=false
```

--------------------------------

### Run Quarkus Application in Dev Mode (Maven)

Source: https://quarkus.io/guides/quartz

Starts the Quarkus application in development mode using Maven. This command leverages the Quarkus Maven plugin for development features.

```Shell
./mvnw quarkus:dev
```

--------------------------------

### Run Quarkus App with Maven

Source: https://quarkus.io/guides/kafka-schema-registry-avro

Starts the Quarkus application in development mode using the Maven wrapper. This command leverages Maven to build and run the application, enabling hot-reloading and other development features.

```bash
./mvnw quarkus:dev
```

--------------------------------

### Configure Native Mode JVM Options

Source: https://quarkus.io/guides/kafka-streams

Adjust the JVM options in the Dockerfile.native for native mode applications to optimize memory usage. This example sets the maximum heap size to 32MB.

```Shell
CMD ["./application", "-Dquarkus.http.host=0.0.0.0", "-Xmx32m"]
```

--------------------------------

### Start Quarkus Application in Dev Mode

Source: https://quarkus.io/guides/telemetry-opentracing-to-otel-tutorial

Commands to start the Quarkus application in development mode using different build tools (CLI, Maven, Gradle). This allows for live reloading and testing.

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Quarkus Base Runtime Image for Native Executables

Source: https://quarkus.io/guides/index

Quarkus provides a base image that includes the necessary requirements to run native executables, easing the containerization process. This image simplifies deploying Quarkus applications as native binaries in containerized environments.

```Container
To ease the containerization of native executables, Quarkus provides a base image providing the requirements to run these executables.
```

--------------------------------

### Kubernetes ServiceBinding Resource Example

Source: https://quarkus.io/guides/deploying-to-kubernetes

This snippet shows a standard Kubernetes ServiceBinding resource definition. It specifies the application (a deployment) and the services (a PostgreSQL Database) to be bound, including their API versions, kinds, and names.

```yaml
apiVersion: binding.operators.coreos.com/v1beta1
kind: ServiceBinding
metadata:
 name: binding-request
 namespace: service-binding-demo
spec:
 application:
   name: java-app
   group: apps
   version: v1
   resource: deployments
services:
 - group: postgres-operator.crunchydata.com
   version: v1beta1
   kind: Database
   name: db-demo
   id: postgresDB

```

--------------------------------

### Configure Infinispan Dev Services Artifacts

Source: https://quarkus.io/guides/infinispan-client-reference

Specifies artifacts to be automatically downloaded and added to Infinispan server libraries for dev services. Accepts Maven coordinates or dependency URLs. Invalid values will cause the Infinispan server to error on startup.

```properties
quarkus.infinispan-client.devservices.artifacts=org.postgresql:postgresql:42.3.1
```

--------------------------------

### Configure OTLP Traces Key Cert Keys

Source: https://quarkus.io/guides/opentelemetry

Provides a comma-separated list of paths to PEM-formatted key files for secure communication.

```java
quarkus.otel.exporter.otlp.traces.key-cert.keys=/path/to/key1.pem,/path/to/key2.pem
```

--------------------------------

### Quarkus Kafka Dev UI

Source: https://quarkus.io/guides/index

Provides a Dev UI extension for Apache Kafka for development purposes. This guide explains how to enable and use the Kafka Dev UI.

```Java
/*
 * This is a placeholder for Quarkus Kafka Dev UI configuration.
 * The extension is typically enabled via dependencies.
 */
// Example: Maven dependency for Kafka Dev UI
// <dependency>
//     <groupId>io.quarkus</groupId>
//     <artifactId>quarkus-kafka-client</artifactId>
// </dependency>
// <dependency>
//     <groupId>io.quarkus</groupId>
//     <artifactId>quarkus-devui-ui</artifactId>
// </dependency>

```

--------------------------------

### Create Quarkus Maven Project

Source: https://quarkus.io/guides/quarkus-maven-plugin

This snippet demonstrates how to create a new Quarkus Maven project using the `quarkus:create` goal. It utilizes the `quarkus-maven-plugin` to set up the project with specified configurations.

```XML
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-maven-plugin</artifactId>
    <version>2.16.0.Final</version>
</dependency>

<build>
    <plugins>
        <plugin>
            <groupId>io.quarkus</groupId>
            <artifactId>quarkus-maven-plugin</artifactId>
            <version>2.16.0.Final</version>
            <executions>
                <execution>
                    <goals>
                        <goal>create</goal>
                    </goals>
                </execution>
            </executions>
            <configuration>
                <projectGroupId>com.example</projectGroupId>
                <projectArtifactId>my-quarkus-app</projectArtifactId>
                <projectVersion>1.0.0-SNAPSHOT</projectVersion>
                <className>com.example.MyResource</className>
                <extensions>
                    <extension>resteasy-jsonb</extension>
                    <extension>hibernate-orm-panache</extension>
                </extensions>
            </configuration>
        </plugin>
    </plugins>
</build>
```

--------------------------------

### Enable Infinispan Dev Services

Source: https://quarkus.io/guides/infinispan-client-reference

Controls whether Dev Services for Infinispan are enabled. When enabled, Quarkus automatically configures and starts an Infinispan instance in Dev or Test mode if Docker is running.

```properties
quarkus.infinispan-client.devservices.enabled=true
```

--------------------------------

### Implement QuarkusTestBeforeEachCallback for Test Enrichment

Source: https://quarkus.io/guides/getting-started-testing

Provides an example of implementing the QuarkusTestBeforeEachCallback interface to execute custom logic before each test method. The implementation logs the name of the test method being executed. This callback needs to be registered as a service provider.

```Java
package org.acme.getting.started.testing;

import io.quarkus.test.junit.callback.QuarkusTestBeforeEachCallback;
import io.quarkus.test.junit.callback.QuarkusTestMethodContext;

public class MyQuarkusTestBeforeEachCallback implements QuarkusTestBeforeEachCallback {

    @Override
    public void beforeEach(QuarkusTestMethodContext context) {
        System.out.println("Executing " + context.getTestMethod());
    }
}
```

```Text
org.acme.getting.started.testing.MyQuarkusTestBeforeEachCallback
```

--------------------------------

### Quarkus Infinispan Client

Source: https://quarkus.io/guides/index

Details how to use Infinispan, an in-memory data grid, with Quarkus for caching and distributed data storage.

```properties
# Example application.properties for Infinispan client
quarkus.infinispan.client.server-list=localhost:11222
```

--------------------------------

### Quarkus Qute Template Expression Property Access

Source: https://quarkus.io/guides/qute-reference

Provides examples of accessing properties within Quarkus Qute template expressions using both dot notation and bracket notation. Demonstrates simple property access, nested property access, and namespace usage.

```HTML
{name} __**(1)**
{item.name} __**(2)**
{item['name']} __**(3)**
{global:colors} __**(4)**
```

--------------------------------

### Quarkus Encryption/Decryption Resource with Build-time Initialization Error

Source: https://quarkus.io/guides/native-reference

This Java resource attempts to perform RSA encryption and decryption using static initialization of KeyPairGenerator and Cipher. It illustrates a common issue where build-time initialization can fail if it involves classes like SecureRandom, which are not supported for build-time instantiation in native images. The example shows the resulting build error and suggests solutions like runtime initialization.

```Java
package org.acme;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;

@Path("/encrypt-decrypt")
public class EncryptDecryptResource {

    static final KeyPairGenerator KEY_PAIR_GEN;
    static final Cipher CIPHER;

    static {
        try {
            KEY_PAIR_GEN = KeyPairGenerator.getInstance("RSA");
            KEY_PAIR_GEN.initialize(1024);

            CIPHER = Cipher.getInstance("RSA");
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    @GET
    @Path("/{message}")
    public String encryptDecrypt(String message) throws Exception {
        KeyPair keyPair = KEY_PAIR_GEN.generateKeyPair();

        byte[] text = message.getBytes(StandardCharsets.UTF_8);

        // Encrypt with private key
        CIPHER.init(Cipher.ENCRYPT_MODE, keyPair.getPrivate());
        byte[] encrypted = CIPHER.doFinal(text);

        // Decrypt with public key
        CIPHER.init(Cipher.DECRYPT_MODE, keyPair.getPublic());
        byte[] unencrypted = CIPHER.doFinal(encrypted);

        return new String(unencrypted, StandardCharsets.UTF_8);
    }
}
```

--------------------------------

### Start Quarkus Development Mode (Gradle)

Source: https://quarkus.io/guides/gradle-tooling

Starts the Quarkus development mode using Gradle. It's recommended to use `--console=plain` for better output handling.

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Build Native Executable with Docker (Maven)

Source: https://quarkus.io/guides/funqy-aws-lambda

Build a native executable using Maven and Docker for non-Linux systems (Windows, macOS) to ensure compatibility with Amazon Lambda. Requires Docker to be installed locally.

```bash
./mvnw install -Dnative -DskipTests -Dquarkus.native.container-build=true
```

--------------------------------

### Start PostgreSQL Server with Docker

Source: https://quarkus.io/guides/hibernate-reactive

Command to start a PostgreSQL server using Docker, suitable for development and testing with Quarkus.

```bash
docker run --rm --name postgres-quarkus-hibernate -e POSTGRES_USER=quarkus_test \
           -e POSTGRES_PASSWORD=quarkus_test -e POSTGRES_DB=quarkus_test \
           -p 5432:5432 postgres:14.1
```

--------------------------------

### Liquibase Search Path Configuration

Source: https://quarkus.io/guides/liquibase

Defines the search path for Liquibase's DirectoryResourceAccessor, allowing it to find change log files in specified directories. This can be configured for the default setup or per datasource.

```properties
quarkus.liquibase.search-path=["classpath:/db/changelogs", "file:/path/to/custom/changelogs"]
```

```properties
quarkus.liquibase."datasource-name".search-path=["classpath:/db/changelogs"]
```

--------------------------------

### Configure Infinispan Default Client Creation

Source: https://quarkus.io/guides/infinispan-client-reference

Controls whether an Infinispan default client is automatically created to connect to the running dev service. This is useful when you need to start an Infinispan Server but do not require a client connection by default.

```properties
quarkus.infinispan-client."client-name".devservices.create-default-client=true
```

--------------------------------

### Deploy Quarkus Application to OpenShift using CLI

Source: https://quarkus.io/guides/deploying-to-kubernetes

Steps to create a new OpenShift project, build the Quarkus application with container image generation, deploy the application, expose it via a service, and retrieve the route.

```bash
oc new-project quarkus-project
quarkus build -Dquarkus.container-image.build=true

oc new-app --name=greeting  quarkus-project/kubernetes-quickstart:1.0.0-SNAPSHOT
oc expose svc/greeting
oc get route
curl <route>/greeting
```

```bash
oc new-project quarkus-project
./mvnw clean package -Dquarkus.container-image.build=true

oc new-app --name=greeting  quarkus-project/kubernetes-quickstart:1.0.0-SNAPSHOT
oc expose svc/greeting
oc get route
curl <route>/greeting
```

```bash
oc new-project quarkus-project
./gradlew build -Dquarkus.container-image.build=true

oc new-app --name=greeting  quarkus-project/kubernetes-quickstart:1.0.0-SNAPSHOT
oc expose svc/greeting
oc get route
curl <route>/greeting
```

--------------------------------

### Create Quarkus App with SmallRye Health (Maven)

Source: https://quarkus.io/guides/smallrye-health

Creates a new Quarkus application using the Maven command-line tool, including the 'smallrye-health' extension. It also shows how to navigate into the created project directory.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=microprofile-health-quickstart \
    -Dextensions='smallrye-health' \
    -DnoCode
cd microprofile-health-quickstart
```

--------------------------------

### Initialize CDI Bean at Startup with @Startup on Method

Source: https://quarkus.io/guides/lifecycle

Shows how to use the @Startup annotation on a non-static, no-args method within a CDI bean. This method will be invoked when the application starts, after the bean instance is created.

```java
package org.acme.lifecycle;

import io.quarkus.runtime.Startup;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EagerAppBean {

   @Startup
   void init() {
     doSomeCoolInit();
   }
}
```

--------------------------------

### Configure Kafka Producer Property: max.block.ms

Source: https://quarkus.io/guides/kafka

This example illustrates how to configure specific Kafka producer properties, like `max.block.ms`, for an incoming channel. This allows fine-grained control over the producer's behavior.

```properties
mp.messaging.incoming.[channel].max.block.ms=10000
```

--------------------------------

### Add GraphQL Client Extension (CLI)

Source: https://quarkus.io/guides/smallrye-graphql-client

Adds the `graphql-client` extension to an existing Quarkus project using the Quarkus CLI.

```bash
quarkus extension add graphql-client
```

--------------------------------

### Create Quarkus Project with Scheduler Extension (Maven)

Source: https://quarkus.io/guides/scheduler

Creates a new Quarkus application using the Maven command-line tool, including the REST and scheduler extensions. It also navigates into the created project directory.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=scheduler-quickstart \
    -Dextensions='rest,scheduler' \
    -DnoCode
cd scheduler-quickstart
```

--------------------------------

### Start Quarkus Dev Mode (Maven)

Source: https://quarkus.io/guides/observability-devservices-lgtm

Starts the Quarkus application in development mode using Maven.

```bash
./mvnw quarkus:dev
```

--------------------------------

### Initialize CDI Bean at Startup with @Startup

Source: https://quarkus.io/guides/lifecycle

Demonstrates how to use the @Startup annotation on a CDI bean's constructor to ensure it's initialized when the Quarkus application starts. A synthetic observer for StartupEvent is generated for each @Startup annotated bean.

```java
package org.acme.lifecycle;

import io.quarkus.runtime.Startup;
import jakarta.enterprise.context.ApplicationScoped;

@Startup
@ApplicationScoped
public class EagerAppBean {

   private final String name;

   EagerAppBean(NameGenerator generator) {
     this.name = generator.createName();
   }
}
```

--------------------------------

### Configure MongoDB Maintenance Initial Delay

Source: https://quarkus.io/guides/mongodb

Configures the initial delay before the first maintenance job runs on the connection pool. This is useful for controlling when background tasks start.

```properties
quarkus.mongodb."mongo-client-configs".maintenance-initial-delay=1m
```

--------------------------------

### Quarkus Security with Properties File

Source: https://quarkus.io/guides/index

Demonstrates Quarkus's support for properties file-based authentication, primarily intended for development and testing scenarios.

```properties
# Example properties file for security
quarkus.security.users.in-memory.enabled=true
quarkus.security.users.in-memory.users.admin.password=admin
quarkus.security.users.in-memory.users.admin.roles=admin,user
```

--------------------------------

### Quarkus Prepare Plugin Configuration Example

Source: https://quarkus.io/guides/quarkus-maven-plugin

This snippet demonstrates how to configure the quarkus:prepare goal within a Maven project's pom.xml file. It shows the structure for setting various parameters like uberJar, ignoredEntries, and manifestEntries.

```xml
<configuration>
  <uberJar>true</uberJar>
  <ignoredEntries>
    <ignoredEntry>META-INF/BC2048KE.SF</ignoredEntry>
    <ignoredEntry>META-INF/BC2048KE.DSA</ignoredEntry>
    <ignoredEntry>META-INF/BC1024KE.SF</ignoredEntry>
    <ignoredEntry>META-INF/BC1024KE.DSA</ignoredEntry>
  </ignoredEntries>
  <manifestEntries>
    <key>value</key>
  </manifestEntries>
</configuration>
```

--------------------------------

### Configure Datasource and Schema Management

Source: https://quarkus.io/guides/hibernate-orm

Example configuration for `application.properties` to set the database kind to PostgreSQL and configure schema management to drop and create the database on startup. It also includes production-specific datasource credentials and URL.

```properties
quarkus.datasource.db-kind = postgresql

quarkus.hibernate-orm.schema-management.strategy=drop-and-create

%prod.quarkus.datasource.username = hibernate
%prod.quarkus.datasource.password = hibernate
%prod.quarkus.datasource.jdbc.url = jdbc:postgresql://localhost:5432/hibernate_db
```

--------------------------------

### Fast JAR Runtime Component SBOM Example

Source: https://quarkus.io/guides/cyclonedx

This JSON snippet illustrates how runtime components in a Fast JAR distribution are represented in an SBOM, including their package URL (purl) and scope.

```JSON
{
  "purl" : "pkg:maven/org.jboss.slf4j/slf4j-jboss-logmanager@2.0.0.Final?type=jar",
  "properties" : [
    {
      "name" : "quarkus:component:scope",
      "value" : "runtime"
    }
  ],
  "evidence" : {
    "occurrences" : [
      {
        "location" : "lib/main/org.jboss.slf4j.slf4j-jboss-logmanager-2.0.0.Final.jar"
      }
    ]
  }
}
```

--------------------------------

### Quarkus Native Executable Build Commands

Source: https://quarkus.io/guides/websockets

Commands to build a native executable for the Quarkus application using different build tools.

```shell
quarkus build --native
```

```shell
./mvnw install -Dnative
```

```shell
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Set Dev Services Infinispan Port

Source: https://quarkus.io/guides/infinispan-client-reference

Configures a specific port for the Infinispan server started by Dev Services, overriding the default random port assignment.

```properties
quarkus.infinispan-client.devservices.port=11222
```

--------------------------------

### Configure Exec Action Readiness Probe

Source: https://quarkus.io/guides/deploying-to-kubernetes

Defines the command to be executed for the readiness probe.

```properties
quarkus.knative.init-containers."init-containers".readiness-probe.exec-action=<command>
```

--------------------------------

### Obtain New Basic Connector Instance for Multiple Connections

Source: https://quarkus.io/guides/websockets-next-reference

Demonstrates obtaining new instances of `BasicWebSocketConnector` using `Instance#get()` for managing multiple connections. This is crucial as basic connectors are not thread-safe and should not be reused.

```Java
import io.quarkus.websockets.next.BasicWebSocketConnector;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import java.net.URI;

@Singleton
public class MyBean {

    @Inject
    Instance<BasicWebSocketConnector> connector;

    void connect() {
        var connection1 = connector.get().baseUri(uri)
                .addHeader("Foo", "alpha")
                .connectAndAwait();
        var connection2 = connector.get().baseUri(uri)
                .addHeader("Foo", "bravo")
                .connectAndAwait();
    }
```

--------------------------------

### Create Quarkus Project with Artemis JMS (Maven)

Source: https://quarkus.io/guides/jms

Command to create a new Quarkus project using Maven, including the 'rest' and 'artemis-jms' extensions. The '-DnoCode' flag prevents generating initial example code.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=jms-quickstart \
    -Dextensions='rest,artemis-jms' \
    -DnoCode
cd jms-quickstart
```

--------------------------------

### Enable Kubernetes Dev Services

Source: https://quarkus.io/guides/kubernetes-dev-services

Configure whether Dev Services for Kubernetes should be used. When enabled and the Kubernetes client is not configured, a Kubernetes cluster will be started automatically. This setting can be overridden at runtime.

```properties
quarkus.kubernetes-client.devservices.enabled=true
```

--------------------------------

### Multitenancy Configuration in Quarkus Hibernate ORM

Source: https://quarkus.io/guides/hibernate-orm

Quarkus supports multitenancy with separate database, separate schema, and discriminator approaches. Examples like `hibernate-orm-multi-tenancy-schema-quickstart` and `hibernate-orm-multi-tenancy-database-quickstart` demonstrate these strategies.

```Java
// Example for separate schema multitenancy
// application.properties
quarkus.datasource.db-kind=h2
quarkus.datasource.username=sa
quarkus.datasource.password=password
quarkus.datasource.jdbc.url=jdbc:h2:mem:test;DB_CLOSE_DELAY=-1

// Tenant identifier configuration would be specific to the chosen strategy
// e.g., quarkus.hibernate-orm.multitenant.strategy=SCHEMA
// quarkus.hibernate-orm.tenant.datasource.tenant1.schema=tenant1_schema
// quarkus.hibernate-orm.tenant.datasource.tenant2.schema=tenant2_schema
```

--------------------------------

### Quarkus Property Expression Expansion

Source: https://quarkus.io/guides/config-reference

Demonstrates how Quarkus expands property expressions in configuration files. Expressions are enclosed in `${ }` and are resolved at build or runtime depending on the property's scope. This example shows basic expansion and profile-specific overrides.

```properties
remote.host=quarkus.io
callable.url=https://${remote.host}/

%dev.quarkus.datasource.jdbc.url=jdbc:mysql://localhost:3306/mydatabase?useSSL=false
quarkus.datasource.jdbc.url=jdbc:mysql://remotehost:3306/mydatabase?useSSL=false

%dev.application.server=localhost
application.server=remotehost

quarkus.datasource.jdbc.url=jdbc:mysql://${application.server}:3306/mydatabase?useSSL=false
```

--------------------------------

### Add Consul Dependencies (Gradle)

Source: https://quarkus.io/guides/stork

These Gradle dependencies are necessary for integrating SmallRye Stork with Consul. 'stork-service-discovery-consul' offers the Consul service discovery implementation, and 'smallrye-mutiny-vertx-consul-client' is the Consul client used for service registration.

```gradle
implementation("io.smallrye.stork:stork-service-discovery-consul")
implementation("io.smallrye.reactive:smallrye-mutiny-vertx-consul-client")
```

--------------------------------

### Enum Constant Localization Keys

Source: https://quarkus.io/guides/qute-reference

Provides examples of message keys for localized enum constants in a .properties file. The default key format is 'methodName_CONSTANT_NAME'. If enum constant names contain '_' or '$', the '_$' separator should be used.

```properties
methodName_CONSTANT1=Value 1
methodName_CONSTANT2=Value 2
```

```properties
methodName_$CONSTANT_1=Value 1
methodName_$CONSTANT$1=Value 1
```

--------------------------------

### Running Quarkus with a Specific Profile

Source: https://quarkus.io/guides/config-reference

Illustrates how to package and run a Quarkus application using a specific configuration profile, such as 'prod-aws', during the build and execution phases. This is achieved using Maven command-line arguments.

```Shell
./mvnw package -Dnative -Dquarkus.profile=prod-aws
./target/my-app-1.0-runner
```

--------------------------------

### Configure HTTP Test Timeout

Source: https://quarkus.io/guides/getting-started-testing

Override the default 30-second connection and response timeouts in REST Assured tests by setting the 'quarkus.http.test-timeout' property. This example sets the timeout to 10 seconds.

```properties
quarkus.http.test-timeout=10s
```

--------------------------------

### Run Native Quarkus Application

Source: https://quarkus.io/guides/security-oauth2

This snippet shows how to execute a native Quarkus application.

```bash
./target/security-oauth2-quickstart-runner
```

--------------------------------

### Build Native Executable (Maven)

Source: https://quarkus.io/guides/redis

Compiles the Quarkus application into a native executable using Maven and the native profile.

```bash
./mvnw install -Dnative
```

--------------------------------

### Build Native Executable (Gradle)

Source: https://quarkus.io/guides/vertx-reference

Command to build a native executable for the Quarkus application using Gradle.

```gradle
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Serve Static Resources from Local Directory in Quarkus

Source: https://quarkus.io/guides/http-reference

This Java code snippet demonstrates how to serve static resources from a local directory using Quarkus and Vert.x. It installs a route that maps requests starting with '/static/' to the 'static/' directory.

```java
package org.acme;

import io.quarkus.runtime.StartupEvent;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.StaticHandler;
import jakarta.enterprise.event.Observes;


public class StaticResources {

    void installRoute(@Observes StartupEvent startupEvent, Router router) {
        router.route()
                .path("/static/*")
                .handler(StaticHandler.create("static/"));
    }
}
```

--------------------------------

### Add GraphQL Client Extension (Gradle)

Source: https://quarkus.io/guides/smallrye-graphql-client

Adds the `graphql-client` extension to an existing Quarkus project using the Gradle wrapper.

```bash
./gradlew addExtension --extensions='graphql-client'
```

--------------------------------

### Generate Bean Class with Quarkus

Source: https://quarkus.io/guides/cdi-integration

This example shows how to generate a bean class bytecode manually using `GeneratedBeanBuildItem` and `GeneratedBeanGizmoAdaptor`. It creates a simple `@Singleton` bean named `MyBean`.

```Java
@BuildStep
void generatedBean(BuildProducer<GeneratedBeanBuildItem> generatedBeans) {
    ClassOutput beansClassOutput = new GeneratedBeanGizmoAdaptor(generatedBeans); 
    ClassCreator beanClassCreator = ClassCreator.builder().classOutput(beansClassOutput)
                .className("org.acme.MyBean")
                .build();
    beanClassCreator.addAnnotation(Singleton.class);
    beanClassCreator.close(); 
}
```

--------------------------------

### Create Readiness Health Check in Quarkus

Source: https://quarkus.io/guides/smallrye-health

This code example shows how to create a readiness health check in Quarkus, simulating a database connection status. It implements the HealthCheck interface and is annotated with @Readiness and @ApplicationScoped, making it accessible at the /q/health/ready endpoint.

```Java
package org.acme.microprofile.health;

import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;

import jakarta.enterprise.context.ApplicationScoped;

@Readiness
@ApplicationScoped
public class DatabaseConnectionHealthCheck implements HealthCheck {

    @Override
    public HealthCheckResponse call() {
        return HealthCheckResponse.up("Database connection health check");
    }
}
```

--------------------------------

### Start Quarkus Dev Mode (CLI)

Source: https://quarkus.io/guides/observability-devservices-lgtm

Starts the Quarkus application in development mode using the command line interface.

```bash
quarkus dev
```

--------------------------------

### Access Public REST Endpoint

Source: https://quarkus.io/guides/security-jwt

Uses curl to access a public REST endpoint ('/secured/permit-all') of the running Quarkus application. It demonstrates how to make a GET request and view the response.

```Shell
$ curl http://127.0.0.1:8080/secured/permit-all; echo
```

--------------------------------

### Build Quarkus Native Executable with Debug Info

Source: https://quarkus.io/guides/native-reference

Builds a Quarkus native executable with debug information enabled and specific flags to disable optimizations and include inlined method debug information for detailed stack traces. This is the first step for performance analysis using tools like 'perf'.

```bash
mvn package -DskipTests -Dnative \
  -Dquarkus.native.debug.enabled \
  -Dquarkus.native.additional-build-args=-O0,-H:-OmitInlinedMethodDebugLineInfo
```

--------------------------------

### Configure Quarkus Application

Source: https://quarkus.io/guides/extension-codestart

This snippet demonstrates the conventional way to provide Quarkus configuration using a YAML file (`application.yml`). The configuration is merged with other extension codestarts and automatically converted to the selected config type (YAML or properties) during generation.

```yaml
base/src/main/resources/application.yml
```

--------------------------------

### Quarkus JMS Price REST Resource

Source: https://quarkus.io/guides/jms

A Jakarta RESTful resource that exposes the last received price via a GET endpoint. It injects the `PriceConsumer` to retrieve the price data.

```Java
package org.acme.jms;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * A simple resource showing the last price.
 */
@Path("/prices")
public class PriceResource {

    @Inject
    PriceConsumer consumer;

    @GET
    @Path("last")
    @Produces(MediaType.TEXT_PLAIN)
    public String last() {
        return consumer.getLastPrice();
    }
}
```

--------------------------------

### Create FruitResource REST Endpoint in Java

Source: https://quarkus.io/guides/cassandra

Implements a RESTful endpoint for managing fruits using JAX-RS annotations. It injects FruitService and handles GET and POST requests, converting between Fruit and FruitDto.

```Java
@Path("/fruits")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FruitResource {

  @Inject FruitService fruitService;

  @GET
  public List<FruitDto> getAll() {
    return fruitService.getAll().stream().map(this::convertToDto).collect(Collectors.toList());
  }

  @POST
  public void add(FruitDto fruit) {
    fruitService.save(convertFromDto(fruit));
  }

  private FruitDto convertToDto(Fruit fruit) {
    return new FruitDto(fruit.getName(), fruit.getDescription());
  }

  private Fruit convertFromDto(FruitDto fruitDto) {
    return new Fruit(fruitDto.getName(), fruitDto.getDescription());
  }
}
```

--------------------------------

### Run Quarkus Application

Source: https://quarkus.io/guides/security-oauth2

This snippet shows how to execute a packaged Quarkus application using Java.

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Add Extensions to Quarkus Project via Gradle

Source: https://quarkus.io/guides/security-openid-connect-client

Adds specified Quarkus extensions to an existing Gradle-based project using the Gradle wrapper. Execute this command from your project's root directory.

```bash
./gradlew addExtension --extensions='oidc,rest-client-oidc-filter,rest-client-oidc-token-propagation,rest'
```

--------------------------------

### JVM Container Image for AWS Lambda

Source: https://quarkus.io/guides/aws-lambda

A Dockerfile example for deploying a Quarkus JVM application to AWS Lambda using a container image. It specifies the AWS Java base image and copies the application JAR and libraries.

```dockerfile
FROM  public.ecr.aws/lambda/java:11

ADD target/my-service-0.0.1-SNAPSHOT-runner.jar /var/task/lib/my-service.jar
ADD target/lib/  /var/task/lib/

CMD ["io.quarkus.amazon.lambda.runtime.QuarkusStreamHandler::handleRequest"]
```

--------------------------------

### GraphQL Response with Error Code

Source: https://quarkus.io/guides/smallrye-graphql

Example of a GraphQL response structure when an exception with an @ErrorCode annotation is thrown. The 'code' field within the 'extensions' object contains the custom error code.

```JSON
{
    "errors": [
        {
            "message": "Unexpected failure in the system. Jarvis is working to fix it.",
            "locations": [
                {
                    "line": 2,
                    "column": 3
                }
            ],
            "path": [
                "annotatedCustomBusinessException"
            ],
            "extensions": {
                "exception": "io.smallrye.graphql.test.apps.error.api.ErrorApi$AnnotatedCustomBusinessException",
                "classification": "DataFetchingException",
                "code": "some-business-error-code" __**(1)**
            }
        }
    ],
    "data": {
        ...
    }
}
```

--------------------------------

### Simplified MongoDB with Panache and Kotlin

Source: https://quarkus.io/guides/index

This guide explains the usage of MongoDB with Quarkus and Panache for Kotlin projects, focusing on active records and repositories. It simplifies MongoDB data access for Kotlin developers.

```Kotlin
This guide covers the usage of MongoDB using active records and repositories in a Kotlin project.
```

--------------------------------

### Add Kubernetes Extension (Gradle)

Source: https://quarkus.io/guides/picocli

Adds the Kubernetes extension to your Quarkus project using Gradle.

```bash
./gradlew addExtension --extensions='kubernetes'
```

--------------------------------

### Combining Path and Query Parameters with @PathParam and @QueryParam

Source: https://quarkus.io/guides/rest-client

Demonstrates how to use @PathParam and @QueryParam annotations together in Quarkus REST Client interfaces to specify path and query parameters for GET requests.

```Java
package org.acme.rest.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import java.util.Set;

@Path("/extensions")
@RegisterRestClient
public interface ExtensionsService {

    @GET
    @Path("/stream/{stream}")
    Set<Extension> getByStream(@PathParam("stream") String stream, @QueryParam("id") String id);
}
```

--------------------------------

### Create Quarkus Project with OIDC and REST Jackson Extensions (Maven)

Source: https://quarkus.io/guides/security-openid-connect-multitenancy

Creates a new Quarkus application using the Maven command-line interface, specifying the group ID, artifact ID, and required extensions ('oidc', 'rest-jackson'). The '-DnoCode' flag prevents the generation of example code. The command then changes the directory to the newly created project.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=security-openid-connect-multi-tenancy-quickstart \
    -Dextensions='oidc,rest-jackson' \
    -DnoCode
cd security-openid-connect-multi-tenancy-quickstart
```

--------------------------------

### Deploy Quarkus Java Apps to OpenShift (Docker Build)

Source: https://quarkus.io/guides/index

This guide details the process of building and deploying Quarkus Java applications to OpenShift using a Docker build strategy. It covers the necessary configurations and steps for a successful deployment.

```bash
# Example Dockerfile for Quarkus
# FROM registry.redhat.io/ubi8/openjdk-17
# WORKDIR /app
# COPY target/quarkus-app/lib/ /app/lib/
# COPY target/quarkus-app/*.jar /app/
# EXPOSE 8080
# CMD ["java", "-jar", "app.jar"]
```

--------------------------------

### Configure Quarkus Properties

Source: https://quarkus.io/guides/native-reference

Configures Quarkus properties for native container builds and container image creation by adding specific options to the `application.properties` file.

```properties
quarkus.native.container-build=true
quarkus.native.builder-image=quay.io/quarkus/ubi9-quarkus-mandrel-builder-image:jdk-21
quarkus.container-image.build=true
quarkus.container-image.group=test
```

--------------------------------

### List Available Extensions with CLI

Source: https://quarkus.io/guides/gradle-tooling

Obtain a list of all available Quarkus extensions using the Quarkus CLI.

```bash
quarkus extension
```

--------------------------------

### Quarkus Continuous Testing Failure Output

Source: https://quarkus.io/guides/continuous-testing

Example output indicating a test failure during continuous testing. It shows the specific test that failed, the assertion error, and the overall test run status.

```Java
2021-05-11 14:21:34,338 ERROR [io.qua.test] (Test runner thread) Test GreetingResourceTest#testHelloEndpoint() failed
: java.lang.AssertionError: 1 expectation failed.
Response body doesn't match expectation.
Expected: is "hello"
  Actual: hello world

	at io.restassured.internal.ValidatableResponseImpl.body(ValidatableResponseImpl.groovy)
	at org.acme.getting.started.GreetingResourceTest.testHelloEndpoint(GreetingResourceTest.java:21)


--
Test run failed, 2 tests were run, 1 failed, 0 were skipped. Tests took 295ms
Press [r] to re-run, [v] to view full results, [p] to pause, [h] for more options>
```

--------------------------------

### Run Quarkus in Dev Mode (Maven)

Source: https://quarkus.io/guides/spring-boot-properties

Starts the Quarkus application in development mode using Maven. This command leverages the Quarkus Maven plugin for development.

```CLI
./mvnw quarkus:dev
```

--------------------------------

### Custom JWTCallerPrincipalFactory Implementation

Source: https://quarkus.io/guides/security-jwt

Provides an example of a custom JWTCallerPrincipalFactory using CDI Alternatives and ServiceLoader. This allows skipping re-verification of tokens already validated by external mechanisms like firewalls.

```Java
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Alternative;
import org.jose4j.jwt.JwtClaims;
import org.jose4j.jwt.consumer.InvalidJwtException;
import io.smallrye.jwt.auth.principal.DefaultJWTCallerPrincipal;
import io.smallrye.jwt.auth.principal.JWTAuthContextInfo;
import io.smallrye.jwt.auth.principal.JWTCallerPrincipal;
import io.smallrye.jwt.auth.principal.JWTCallerPrincipalFactory;
import io.smallrye.jwt.auth.principal.ParseException;

@ApplicationScoped
@Alternative
@Priority(1)
public class TestJWTCallerPrincipalFactory extends JWTCallerPrincipalFactory {

    @Override
    public JWTCallerPrincipal parse(String token, JWTAuthContextInfo authContextInfo) throws ParseException {
        try {
            // Token has already been verified; parse the token claims only
            String json = new String(Base64.getUrlDecoder().decode(token.split("\\.")[1]), StandardCharsets.UTF_8);
            return new DefaultJWTCallerPrincipal(JwtClaims.parse(json));
        } catch (InvalidJwtException ex) {
            throw new ParseException(ex.getMessage());
        }
    }
```

--------------------------------

### Run Quarkus in Dev Mode (CLI)

Source: https://quarkus.io/guides/spring-boot-properties

Starts the Quarkus application in development mode using the command line interface. This allows for live coding and immediate feedback.

```CLI
quarkus dev
```

--------------------------------

### Run Quarkus Application using Maven Wrapper

Source: https://quarkus.io/guides/getting-started-dev-services

Launches the Quarkus application in development mode using the Maven wrapper. This command is equivalent to `quarkus dev` but uses Maven.

```bash
./mvnw quarkus:dev
```

--------------------------------

### Access Enum Constants in Qute Template

Source: https://quarkus.io/guides/qute-reference

This Qute template example shows how to access enum constants using the automatically generated namespace. It compares the machine's status with the ON enum constant.

```Text
{#if machine.status == Status:ON}
  The machine is ON!
{/if}
```

--------------------------------

### Scripting with Quarkus using jbang

Source: https://quarkus.io/guides/index

This guide demonstrates easy Quarkus-based scripting using jbang. It covers how to write and execute Quarkus applications as simple scripts.

```Java
Easy Quarkus-based scripting with jbang.
```

--------------------------------

### Add Consul Dependencies (Maven)

Source: https://quarkus.io/guides/stork

These Maven dependencies are required to integrate SmallRye Stork with Consul. 'stork-service-discovery-consul' provides the Consul service discovery implementation, while 'smallrye-mutiny-vertx-consul-client' is the Consul client used for registering services.

```xml
<dependency>
  <groupId>io.smallrye.stork</groupId>
  <artifactId>stork-service-discovery-consul</artifactId>
</dependency>
<dependency>
  <groupId>io.smallrye.reactive</groupId>
  <artifactId>smallrye-mutiny-vertx-consul-client</artifactId>
</dependency>
```

--------------------------------

### Testing the Event Bus Integration

Source: https://quarkus.io/guides/vertx

This shell command demonstrates how to test the Vert.x event bus integration by sending an HTTP GET request to the '/vertx/hello' endpoint with a 'name' query parameter.

```Shell
> curl "http://localhost:8080/vertx/hello?name=bob"
```

--------------------------------

### Simplified MongoDB with Panache

Source: https://quarkus.io/guides/index

This guide covers the usage of MongoDB with Quarkus using Panache, focusing on active records and repositories. It simplifies interactions with MongoDB databases.

```Java
This guide covers the usage of MongoDB using active records and repositories.
```

--------------------------------

### Quarkus Gradle Native Build Command

Source: https://quarkus.io/guides/lifecycle

Command to build a native executable for the Quarkus application using Gradle.

```bash
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Datasource Configuration with Custom Credentials Provider

Source: https://quarkus.io/guides/credentials-provider

Example of configuring a PostgreSQL datasource to use a custom credentials provider. It specifies the database kind, sets the credentials provider to 'custom', and provides the JDBC URL.

```Properties
quarkus.datasource.db-kind=postgresql
quarkus.datasource.credentials-provider=custom
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5431/hibernate_orm_test
```

--------------------------------

### Apply Native Image Agent Configuration

Source: https://quarkus.io/guides/native-reference

This command builds a native image for Quarkus, applying the configuration files previously generated by the native image agent. The `-Dquarkus.native.agent-configuration-apply` flag enables this process.

```bash
$ ./mvnw verify -Dnative -Dquarkus.native.agent-configuration-apply
```

--------------------------------

### Implement GraphQL Union Members in Java

Source: https://quarkus.io/guides/smallrye-graphql

This example demonstrates how different entity classes (Film, Character, Hero, Ally) can implement the `SearchResult` union interface, enabling them to be returned in a unified search query.

```Java
public class Film implements SearchResult {
    // ...
}

public interface Character implements SearchResult {
    // ...
}

public class Hero implements Character {
    // ...
}

public class Ally implements Character {
    // ...
}
```

--------------------------------

### Java WebSocket Client Example

Source: https://quarkus.io/guides/websockets

This Java code demonstrates how to implement a WebSocket client using Quarkus. It connects to a chat endpoint, sends messages, and processes incoming messages using annotated client endpoints.

```java
package org.acme.websockets;

import java.net.URI;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

import jakarta.websocket.ClientEndpoint;
import jakarta.websocket.ContainerProvider;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.quarkus.test.common.http.TestHTTPResource;
import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class ChatTest {

    private static final LinkedBlockingDeque<String> MESSAGES = new LinkedBlockingDeque<>();

    @TestHTTPResource("/chat/stu")
    URI uri;

    @Test
    public void testWebsocketChat() throws Exception {
        try (Session session = ContainerProvider.getWebSocketContainer().connectToServer(Client.class, uri)) {
            Assertions.assertEquals("CONNECT", MESSAGES.poll(10, TimeUnit.SECONDS));
            Assertions.assertEquals("User stu joined", MESSAGES.poll(10, TimeUnit.SECONDS));
            session.getAsyncRemote().sendText("hello world");
            Assertions.assertEquals(">> stu: hello world", MESSAGES.poll(10, TimeUnit.SECONDS));
        }
    }

    @ClientEndpoint
    public static class Client {

        @OnOpen
        public void open(Session session) {
            MESSAGES.add("CONNECT");
            // Send a message to indicate that we are ready,
            // as the message handler may not be registered immediately after this callback.
            session.getAsyncRemote().sendText("_ready_");
        }

        @OnMessage
        void message(String msg) {
            MESSAGES.add(msg);
        }

    }

}
```

--------------------------------

### Run Quarkus in Dev Mode (Gradle)

Source: https://quarkus.io/guides/spring-boot-properties

Starts the Quarkus application in development mode using Gradle. This command utilizes the Quarkus Gradle plugin for development.

```CLI
./gradlew --console=plain quarkusDev
```

--------------------------------

### Configure Heroku Procfile

Source: https://quarkus.io/guides/deploying-to-heroku

This snippet sets up the Procfile for Heroku to run the Quarkus web application. It specifies the command to start the application using the generated JAR file and commits the Procfile to the repository.

```shell
echo "web: java $JAVA_OPTS -jar target/quarkus-app/quarkus-run.jar" >> Procfile
git add Procfile
git commit -am "Add a Procfile."
```

--------------------------------

### Map Object to JSON and Build from JSON (Java)

Source: https://quarkus.io/guides/vertx-reference

Examples of using Vert.x's JsonObject to map Java objects to JSON and to create Java objects from JSON. These operations rely on the quarkus-jackson extension.

```java
// Map an object into JSON
Person person = ...;
JsonObject json = JsonObject.mapFrom(person);

// Build an object from JSON
json = new JsonObject();
person = json.mapTo(Person.class);
```

--------------------------------

### Add MongoDB Client Extension to Quarkus Project (Gradle)

Source: https://quarkus.io/guides/mongodb

Adds the `mongodb-client` extension to an existing Quarkus project using Gradle.

```bash
./gradlew addExtension --extensions='mongodb-client'
```

--------------------------------

### Install Native Compilation Dependencies (macOS)

Source: https://quarkus.io/guides/building-native-image

Explains how to install the required development tools for native compilation on macOS using the Xcode command-line tools.

```shell
xcode-select --install
```

--------------------------------

### Client Priming with Static Block - Java

Source: https://quarkus.io/guides/aws-lambda-snapstart

Demonstrates client priming for AWS Lambda SnapStart by initializing a client within a static block. This ensures the client is ready during the snapshotting process. Note: This approach may hinder native compilation.

```java
@ApplicationScoped
public class HeroRepository {
    private static final DynamoDbClient client;

    static {
        client = DynamoDbClient.builder()
                .region(Region.US_EAST_2)
                .credentialsProvider(DefaultCredentialsProvider.create())
                .build();
        client.describeEndpoints();
    }
    // ...
}
```

--------------------------------

### Basic Authentication with @ClientBasicAuth

Source: https://quarkus.io/guides/rest-client

Provides an example of using the `@ClientBasicAuth` annotation for simplifying HTTP Basic Authentication configuration in REST clients. It automatically sets the `Authorization` header based on provided username and password properties.

```Java
@ClientBasicAuth(username = "${service.username}", password = "${service.password}")
public interface SomeClient {

}
```

--------------------------------

### GraphQL Client Dependency (Maven pom.xml)

Source: https://quarkus.io/guides/smallrye-graphql-client

The Maven dependency for the `quarkus-smallrye-graphql-client` extension.

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-smallrye-graphql-client</artifactId>
</dependency>
```

--------------------------------

### Quarkus Dependency Modification Pedigree SBOM Example

Source: https://quarkus.io/guides/cyclonedx

This JSON snippet shows how modifications applied to dependency artifacts, such as removed resources, are represented as pedigree notes in a Quarkus SBOM.

```JSON
{
  "purl" : "pkg:maven/jakarta.transaction/jakarta.transaction-api@2.0.1?type=jar",
  "pedigree" : {
    "notes" : "Removed META-INF/NOTICE.md,jakarta/transaction/package.html"
  }
}
```

--------------------------------

### Launch Docker Compose and Build Images

Source: https://quarkus.io/guides/kafka-streams

Command to launch all services defined in the Docker Compose file and build the necessary container images for the producer and aggregator applications.

```bash
docker-compose up --build
```

--------------------------------

### Initialize Users and Roles on Startup

Source: https://quarkus.io/guides/security-getting-started-tutorial

Initializes the database with 'admin' and 'user' accounts upon application startup. This Java class uses `@Transactional` to ensure data integrity during the initialization process.

```Java
package org.acme.security.jpa;

import jakarta.enterprise.event.Observes;
import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;

import io.quarkus.runtime.StartupEvent;


@Singleton
public class Startup {
    @Transactional
    public void loadUsers(@Observes StartupEvent evt) {
        // reset and load all test users
        User.deleteAll();
        User.add("admin", "admin", "admin");
        User.add("user", "user", "user");
    }
}
```

--------------------------------

### Shell: Start Quarkus and Check Metrics

Source: https://quarkus.io/guides/telemetry-micrometer-tutorial

This section provides shell commands to start a Quarkus application in development mode and to retrieve the exposed metrics. It includes commands for Maven, Gradle, and a direct CLI execution, followed by curl commands to access the prime number check endpoint and the metrics endpoint.

```Shell
quarkus dev
```

```Shell
./mvnw quarkus:dev
```

```Shell
./gradlew --console=plain quarkusDev
```

```Shell
curl http://localhost:8080/example/prime/256
```

```Shell
curl http://localhost:8080/q/metrics
```

```Shell
curl http://localhost:8080/example/prime/7919
```

```Shell
curl http://localhost:8080/q/metrics
```

--------------------------------

### Quarkus Component Scope Property

Source: https://quarkus.io/guides/cyclonedx

An example of the 'quarkus:component:scope' property included in each component of the generated SBOM, indicating whether the component is used at runtime or only during development/build time.

```json
{
  "name" : "quarkus:component:scope",
  "value" : "runtime"
}
```

--------------------------------

### Define Keycloak Dev Services Start Command

Source: https://quarkus.io/guides/dev-services

Allows customization of the Keycloak start command. This property is useful for experimenting with different Keycloak server startup options. Note that it is ignored when using legacy Keycloak WildFly images.

```properties
quarkus.keycloak.devservices.start-command=start --optimized
```

--------------------------------

### RuntimeConfigSetupCompleteBuildItem

Source: https://quarkus.io/guides/all-builditems

Marker used by Build Steps that consume runtime configuration to ensure they run after runtime config setup.

```Java
io.quarkus.deployment.builditem.RuntimeConfigSetupCompleteBuildItem
```

--------------------------------

### Configure Local Protoc Path with Maven

Source: https://quarkus.io/guides/grpc-generation-reference

This command demonstrates how to run a Quarkus application using Maven, specifying the path to a locally installed `protoc` executable via a system property. This bypasses Quarkus's automatic downloading of `protoc` artifacts.

```Shell
mvn clean quarkus:dev -Dquarkus.grpc.protoc-path=/path/to/protoc
```

--------------------------------

### Initialize Database Schema and Seed Data

Source: https://quarkus.io/guides/reactive-sql-clients

Provides code to initialize the database schema by dropping existing tables, creating a new 'fruits' table, and inserting seed data using the Vert.x Mutiny SQL client.

```Java
package org.acme.reactive.crud;

import io.quarkus.runtime.StartupEvent;
import io.vertx.mutiny.sqlclient.Pool;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class DBInit {

    private final Pool client;
    private final boolean schemaCreate;

    public DBInit(Pool client, @ConfigProperty(name = "myapp.schema.create", defaultValue = "true") boolean schemaCreate) {
        this.client = client;
        this.schemaCreate = schemaCreate;
    }

    void onStart(@Observes StartupEvent ev) {
        if (schemaCreate) {
            initdb();
        }
    }

    private void initdb() {
        // TODO
    }
}
```

```Java
client.query("DROP TABLE IF EXISTS fruits").execute()
    .flatMap(r -> client.query("CREATE TABLE fruits (id SERIAL PRIMARY KEY, name TEXT NOT NULL)").execute())
    .flatMap(r -> client.query("INSERT INTO fruits (name) VALUES ('Kiwi')").execute())
    .flatMap(r -> client.query("INSERT INTO fruits (name) VALUES ('Durian')").execute())
    .flatMap(r -> client.query("INSERT INTO fruits (name) VALUES ('Pomelo')").execute())
    .flatMap(r -> client.query("INSERT INTO fruits (name) VALUES ('Lychee')").execute())
    .await().indefinitely();
```

--------------------------------

### Add Kubernetes Extension (Maven)

Source: https://quarkus.io/guides/picocli

Adds the Kubernetes extension to your Quarkus project using Maven.

```bash
./mvnw quarkus:add-extension -Dextensions='kubernetes'
```

--------------------------------

### Create Quarkus Project with OpenTelemetry (CLI)

Source: https://quarkus.io/guides/opentelemetry-metrics

Creates a new Quarkus application using the Quarkus CLI, including the 'rest' and 'quarkus-opentelemetry' extensions, and skips code generation. It then navigates into the created project directory.

```bash
quarkus create app org.acme:opentelemetry-quickstart \
    --extension='rest,quarkus-opentelemetry' \
    --no-code
cd opentelemetry-quickstart
```

--------------------------------

### Run Quarkus Application in Dev Mode (Gradle)

Source: https://quarkus.io/guides/quartz

Starts the Quarkus application in development mode using Gradle. This command uses the Quarkus Gradle plugin to enable development mode.

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Create Quarkus Project with JWT RBAC (Maven)

Source: https://quarkus.io/guides/security-jwt

Creates a new Quarkus application using Maven, incorporating the 'rest-jackson', 'smallrye-jwt', and 'smallrye-jwt-build' extensions for JWT RBAC. The '-DnoCode' parameter skips example code generation.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=security-jwt-quickstart \
    -Dextensions='rest-jackson,smallrye-jwt,smallrye-jwt-build' \
    -DnoCode
cd security-jwt-quickstart
```

--------------------------------

### Synthetic Bean with Injection Point (Java)

Source: https://quarkus.io/guides/cdi-integration

Example of a Quarkus build step that configures a synthetic bean with a synthetic injection point for a 'Bar' dependency. The bean's creation is handled by a recorder method.

```Java
import org.jboss.jandex.ClassType;
import org.jboss.jandex.DotName;

@BuildStep
@Record(RUNTIME_INIT) __**(1)**
SyntheticBeanBuildItem syntheticBean(TestRecorder recorder) {
   return SyntheticBeanBuildItem.configure(Foo.class)
                .scope(Singleton.class)
                .addInjectionPoint(ClassType.create(DotName.createSimple(Bar.class))) __**(2)**
                .createWith(recorder.createFoo()) __**(3)**
                .done();
}
```

--------------------------------

### Configure Gradle Runtime Module

Source: https://quarkus.io/guides/building-my-first-extension

Applies the Quarkus extension plugin and sets the module name and description for the runtime module in Gradle.

```Gradle
plugins {
    id 'io.quarkus.extension' __**(1)**
}

name = 'greeting-extension' __**(2)**
description = 'Greeting extension'

dependencies {
    implementation platform("io.quarkus:quarkus-bom:${quarkus.version}")
}
```

--------------------------------

### Quarkus Templating - Operator Translation Example

Source: https://quarkus.io/guides/qute-reference

Explains how common operators like 'or' and the ternary operator are translated into method calls within the Quarkus templating engine. For instance, `{person.name or 'John'}` is translated to `{person.name.or('John')}`.

```HTML
{person.name or 'John'}
```

```Java
{person.name.or('John')}
```

```HTML
{item.isActive ? item.name : 'Inactive item'}
```

```Java
{item.isActive.ifTruthy(item.name).or('Inactive item')}
```

--------------------------------

### Test Anonymous Access to Public Resource

Source: https://quarkus.io/guides/security-jdbc

Verifies that a public API endpoint is accessible without authentication. It sends a GET request to the /api/public endpoint and expects a 200 OK response.

```bash
$ curl -i -X GET http://localhost:8080/api/public
HTTP/1.1 200 OK
Content-Length: 6
Content-Type: text/plain;charset=UTF-8

public%
```

--------------------------------

### Create Quarkus Project with JWT RBAC (CLI)

Source: https://quarkus.io/guides/security-jwt

Creates a new Quarkus application using the Quarkus CLI, including the 'rest-jackson', 'smallrye-jwt', and 'smallrye-jwt-build' extensions for JWT RBAC support. The '--no-code' flag prevents the generation of example code.

```bash
quarkus create app org.acme:security-jwt-quickstart \
    --extension='rest-jackson,smallrye-jwt,smallrye-jwt-build' \
    --no-code
cd security-jwt-quickstart
```

--------------------------------

### BuildTimeActionBuildItem for Build Time Actions

Source: https://quarkus.io/guides/all-builditems

BuildTimeActionBuildItem holds build-time actions for Dev UI provided by extensions. It includes lists for deployment actions, deployment subscriptions, recorded actions, and recorded subscriptions.

```java
io.quarkus.devui.spi.buildtime.BuildTimeActionBuildItem
```

--------------------------------

### Invoke REST API to Get Weather Station Data

Source: https://quarkus.io/guides/kafka-streams

This command uses `httpie` to make a GET request to the Quarkus application's REST API, specifically to retrieve data for weather station with ID 1. The output shows a successful HTTP 200 response with JSON data containing average temperature, count, min/max values, and station details.

```Shell
http aggregator:8080/weather-stations/data/1
```

--------------------------------

### Add RestAssured Dependency for Testing (Gradle)

Source: https://quarkus.io/guides/security-getting-started-tutorial

This snippet demonstrates how to add the RestAssured dependency to your Gradle project for integration testing. RestAssured is a popular library for testing REST APIs.

```gradle
testImplementation("io.rest-assured:rest-assured")
```

--------------------------------

### Send Text Message (Non-blocking)

Source: https://quarkus.io/guides/websockets-next-reference

Provides an example of sending a text message asynchronously using `sendText` which returns a `Uni`. Quarkus automatically subscribes to the `Uni` when returned from methods it manages.

```Java
@POST
public Uni<Void> send() {
    return connection.sendText("Hello!"); // Quarkus automatically subscribes to the returned Uni and sends the message.
}
```

--------------------------------

### Configure Init Container Readiness Probe Exec Action

Source: https://quarkus.io/guides/deploying-to-kubernetes

Specifies the command to be executed for readiness probes in init containers.

```properties
quarkus.openshift.init-containers."init-containers".readiness-probe.exec-action=cat /tmp/healthy
```

--------------------------------

### CDI @Inject with Kotlin Constructor Injection

Source: https://quarkus.io/guides/kotlin

This example demonstrates the preferred method of using CDI @Inject with Kotlin via constructor injection. This approach avoids the need for annotation adaptation and aligns better with Kotlin programming style and testability.

```Kotlin
import jakarta.enterprise.context.ApplicationScoped

import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType

@ApplicationScoped
class GreetingService {
    fun greeting(name: String): String {
        return "hello $name"
    }
}

@Path("/") class ReactiveGreetingResource(
    private val service: GreetingService
) {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("/hello/{name}")
    fun greeting(name: String): String {
        return service.greeting(name)
    }

}
```

--------------------------------

### Enable Histogram Buckets for Specific Timers with MeterFilter

Source: https://quarkus.io/guides/telemetry-micrometer

This MeterFilter implementation enables histogram buckets for metrics whose names start with 'myservice'. It configures percentiles and histogram generation for these specific metrics.

```java
@Produces
    @Singleton
    public MeterFilter enableHistogram() {
        return new MeterFilter() {
            @Override
            public DistributionStatisticConfig configure(Meter.Id id, DistributionStatisticConfig config) {
                if(id.getName().startsWith("myservice")) {
                    return DistributionStatisticConfig.builder()
                        .percentiles(0.5, 0.95)     // median and 95th percentile, not aggregable
                        .percentilesHistogram(true) // histogram buckets (e.g. prometheus histogram_quantile)
                        .build()
                        .merge(config);
                }
                return config;
            }
        };
    }
```

--------------------------------

### Default Infinispan Cache Configuration (JSON)

Source: https://quarkus.io/guides/infinispan-client-reference

Presents the default JSON representation for an Infinispan distributed cache configuration. This is used when no custom configuration is specified, ensuring a baseline cache setup.

```JSON
{
    "distributed-cache": {
        "encoding": {
            "media-type": "application/x-protostream"
        }
    }
}
```

--------------------------------

### Add REST Client Jackson Extension (Gradle)

Source: https://quarkus.io/guides/rest-client

Adds the `rest-client-jackson` extension to an existing Quarkus project using Gradle.

```bash
./gradlew addExtension --extensions='rest-client-jackson'
```

--------------------------------

### Test Quarkus Codestart Generation (Java)

Source: https://quarkus.io/guides/extension-codestart

Demonstrates how to test Quarkus codestart generation using `QuarkusCodestartTest`. It includes checking generated source files, verifying resource files against snapshots, and building all projects for local use.

```Java
import io.quarkus.platform.testing.codestarts.QuarkusCodestartTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.api.extension.RegisterExtension;

public class ConfigYamlCodestartTest {

    @RegisterExtension
    public static QuarkusCodestartTest codestartTest = QuarkusCodestartTest.builder()
            .codestarts("config-yaml")
            .languages(JAVA, KOTLIN)
            .build();

    @Test
    void testContent() throws Throwable {
        codestartTest.checkGeneratedSource("org.acme.GreetingConfig");
        codestartTest.assertThatGeneratedFileMatchSnapshot(JAVA, "src/main/resources/application.yml");
    }

    @Test
    @EnabledIfSystemProperty(named = "build-projects", matches = "true")
    void buildAllProjectsForLocalUse() throws Throwable {
        codestartTest.buildAllProjects();
    }

}
```

--------------------------------

### Define Aloha Codestart Configuration (YAML)

Source: https://quarkus.io/guides/extension-codestart

Defines the metadata for the Aloha codestart, including its name, reference, type, tags, and optional path for web extensions.

```yaml
name: aloha-codestart
ref: aloha
type: code
tags: extension-codestart
metadata:
  title: Aloha
  description: Start to code with the Aloha extension.
  related-guide-section: https://docs.quarkiverse.io/quarkus-aloha/dev/
  path: /aloha # (optional) for web extensions providing HTTP resources
```

--------------------------------

### Use Hash Commands for Redis Data

Source: https://quarkus.io/guides/redis-reference

Provides an example of using the `HashCommands` to store and retrieve `Person` objects from Redis. It demonstrates injecting `RedisDataSource`, creating `HashCommands`, and performing `hset` and `hget` operations.

```Java
@ApplicationScoped
public class MyRedisService {

    private static final String MY_KEY = "my-key";

    private final HashCommands<String, String, Person> commands;

    public MyRedisService(RedisDataSource ds) {
        commands = ds.hash(Person.class);
    }

    public void set(String field, Person value) {
        commands.hset(MY_KEY, field, value);
    }

    public Person get(String field) {
        return commands.hget(MY_KEY, field);
    }
}
```

--------------------------------

### Dockerfile for Quarkus Native Micro Image

Source: https://quarkus.io/guides/building-native-image

This Dockerfile defines the build process for a Quarkus native executable using a micro base image. It copies the executable into a minimal environment, exposes port 8080, and sets the entrypoint to run the application. The base image used is `quay.io/quarkus/ubi9-quarkus-micro-image:2.0`.

```dockerfile
FROM quay.io/quarkus/ubi9-quarkus-micro-image:2.0
WORKDIR /work/
RUN chown 1001 /work \
    && chmod "g+rwX" /work \
    && chown 1001:root /work
COPY --chown=1001:root --chmod=755 target/*-runner /work/application

EXPOSE 8080
USER 1001

ENTRYPOINT ["./application", "-Dquarkus.http.host=0.0.0.0"]
```

--------------------------------

### Configure Infinispan Connection (Properties)

Source: https://quarkus.io/guides/infinispan-client-reference

Properties to configure the connection to an Infinispan Server in `application.properties`.

```Java
quarkus.infinispan-client.hosts=localhost:11222
quarkus.infinispan-client.username=admin
quarkus.infinispan-client.password=password
```

--------------------------------

### Migrate OpenTracing to OpenTelemetry

Source: https://quarkus.io/guides/index

This guide assists in migrating your Quarkus 3.x applications from OpenTracing to OpenTelemetry for distributed tracing. It covers the necessary steps and configurations for a smooth transition.

```properties
# application.properties
# quarkus.opentelemetry.enabled=true
# quarkus.opentelemetry.tracer.exporter.type=otlp
```

--------------------------------

### Package Quarkus Application with Maven

Source: https://quarkus.io/guides/security-oauth2

This snippet demonstrates how to package a Quarkus application using Maven.

```bash
./mvnw install
```

--------------------------------

### Quarkus MongoDB Client

Source: https://quarkus.io/guides/index

Explains how to connect to and interact with MongoDB, a NoSQL document database, from Quarkus applications.

```properties
# Example application.properties for MongoDB client
quarkus.mongodb.url=mongodb://localhost:27017
quarkus.mongodb.database=mydatabase
```

--------------------------------

### Custom Startup Script for Jib Container

Source: https://quarkus.io/guides/container-image

A sample startup script (`run-java.sh`) for Jib container images, demonstrating how to set SSL trust store properties and run the Quarkus application.

```shell
java \
  -Djavax.net.ssl.trustStore=/deployments/truststore \
  -Djavax.net.ssl.trustStorePassword="$TRUST_STORE_PASSWORD" \
  -jar quarkus-run.jar
```

--------------------------------

### Implement Public REST Endpoint in Java

Source: https://quarkus.io/guides/security-jdbc

Defines a public Jakarta REST resource endpoint accessible to all users. It returns a simple string 'public'. This serves as a basic example of an unsecured endpoint.

```Java
package org.acme.security.jdbc;

import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/public")
public class PublicResource {

    @GET
    @PermitAll
    @Produces(MediaType.TEXT_PLAIN)
    public String publicResource() {
        return "public";
   }
}
```

--------------------------------

### Simplified Hibernate Reactive with Panache

Source: https://quarkus.io/guides/index

This guide covers the simplified reactive ORM layer based on Hibernate Reactive, integrated with Panache. It details how to perform reactive database operations efficiently using this combination.

```Java
Simplified reactive ORM layer based on Hibernate Reactive.
```

--------------------------------

### Mock CDI Bean for a Single Test with QuarkusMock

Source: https://quarkus.io/guides/getting-started-testing

This example shows how to mock a CDI bean (`MockableBean2`) for the duration of a specific test method using `QuarkusMock.installMockForInstance`. This allows for isolated mocking within individual tests.

```Java
@QuarkusTest
public class MockTestCase {

    @Inject
    MockableBean1 mockableBean1;

    @Inject
    MockableBean2 mockableBean2;

    @BeforeAll
    public static void setup() {
        MockableBean1 mock = Mockito.mock(MockableBean1.class);
        Mockito.when(mock.greet("Stuart")).thenReturn("A mock for Stuart");
        QuarkusMock.installMockForType(mock, MockableBean1.class);  __**(1)**
    }

    @Test
    public void testPerTestMock() {
        QuarkusMock.installMockForInstance(new BonjourGreeter(), mockableBean2); __**(2)**
        Assertions.assertEquals("A mock for Stuart", mockableBean1.greet("Stuart));
        Assertions.assertEquals("Bonjour Stuart", mockableBean2.greet("Stuart));
    }

    @ApplicationScoped
    public static class MockableBean1 {

        public String greet(String name) {
            return "Hello " + name;
        }
    }

    @ApplicationScoped
    public static class MockableBean2 {

        public String greet(String name) {
            return "Hello " + name;
        }
    }

    public static class BonjourGreeter extends MockableBean2 {
        @Override
        public String greet(String name) {
            return "Bonjour " + name;
        }
    }
}
```

--------------------------------

### Quarkus Qute Template Standalone Line Removal

Source: https://quarkus.io/guides/qute-reference

Illustrates the behavior of standalone lines in Quarkus Qute templates, which are typically removed from the output. Shows template examples and the resulting output with default settings and when standalone line removal is disabled.

```HTML
<html>
  <body>
     <ul>
     {#for item in items} __**(1)**
       <li>{item.name} {#if item.active}{item.price}{/if}</li>  __**(2)**
                          __**(3)**
     {/for}               __**(4)**
     </ul>
   </body>
</html>
```

```HTML
<html>
  <body>
     <ul>
       <li>Foo 100</li>

     </ul>
   </body>
</html>
```

```HTML
<html>
  <body>
     <ul>

       <li>Foo 100</li>


     </ul>
   </body>
</html>
```

--------------------------------

### Reference Type-safe Messages in Qute Templates

Source: https://quarkus.io/guides/qute-reference

This example shows how to reference type-safe messages defined in a message bundle interface within Qute templates. It demonstrates using the default namespace and the `message` key for runtime resolution.

```Qute
{msg:hello_name('Lucie')}
{msg:message(myKey,'Lu')}
```

--------------------------------

### Custom Quarkus Main Method

Source: https://quarkus.io/guides/lifecycle

Provides a custom main method for Quarkus applications. This allows direct launching from an IDE and bypasses the need for Maven or Gradle commands. It bootstraps Quarkus and waits for shutdown.

```Java
package com.acme;

import io.quarkus.runtime.annotations.QuarkusMain;
import io.quarkus.runtime.Quarkus;

@QuarkusMain
public class Main {

    public static void main(String ... args) {
        System.out.println("Running main method");
        Quarkus.run(args);
    }
}
```

--------------------------------

### Create Quarkus Project with Artemis JMS (CLI)

Source: https://quarkus.io/guides/jms

Command to create a new Quarkus project using the Quarkus CLI, including the 'rest' and 'artemis-jms' extensions. The '--no-code' flag prevents generating initial example code.

```bash
quarkus create app org.acme:jms-quickstart \
    --extension='rest,artemis-jms' \
    --no-code
cd jms-quickstart
```

--------------------------------

### Obtain Global MeterRegistry

Source: https://quarkus.io/guides/telemetry-micrometer

Demonstrates how to access the globally registered `MeterRegistry` using `Metrics.globalRegistry`. This method provides a static way to get the registry, though direct injection is generally preferred for better testability.

```Java
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Metrics;

public class AnotherService {

    public void doSomethingElse() {
        MeterRegistry registry = Metrics.globalRegistry;
        registry.counter("another.service.operations").increment();
    }
}
```

--------------------------------

### Liquibase MongoDB Changelog Example

Source: https://quarkus.io/guides/liquibase-mongodb

An example XML changelog file for Liquibase MongoDB, demonstrating collection creation, index creation, and document insertion.

```XML
<?xml version="1.1" encoding="UTF-8" standalone="no"?>
<databaseChangeLog
        xmlns="http://www.liquibase.org/xml/ns/dbchangelog"
        xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
        xmlns:ext="http://www.liquibase.org/xml/ns/dbchangelog-ext"
        xsi:schemaLocation="http://www.liquibase.org/xml/ns/dbchangelog https://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-latest.xsd
        http://www.liquibase.org/xml/ns/dbchangelog-ext https://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-ext.xsd">

    <changeSet id="1" author="loic">
        <ext:createCollection collectionName="Fruit"/>

        <ext:createIndex collectionName="Fruit">
            <ext:keys>{color: 1}</ext:keys>
            <ext:options>{name: "colorIdx"}</ext:options>
        </ext:createIndex>

        <ext:insertOne collectionName="Fruit">
            <ext:document>{"name":"orange", "color": "orange"}</ext:document>
        </ext:insertOne>
    </changeSet>

</databaseChangeLog>
```

--------------------------------

### Quarkus JSON-B: Register Custom Serializer

Source: https://quarkus.io/guides/resteasy

Example of creating a Quarkus CDI bean that implements JsonbConfigCustomizer to register a custom serializer for a specific type. This allows for custom JSON-B serialization configurations.

```Java
import io.quarkus.jsonb.JsonbConfigCustomizer;
import jakarta.inject.Singleton;
import jakarta.json.bind.JsonbConfig;
import jakarta.json.bind.serializer.JsonbSerializer;

@Singleton
public class FooSerializerRegistrationCustomizer implements JsonbConfigCustomizer {

    public void customize(JsonbConfig config) {
        config.withSerializers(new FooSerializer());
    }
}
```

--------------------------------

### Docker Compose for Application Deployment (YAML)

Source: https://quarkus.io/guides/quartz

Defines a multi-service Docker Compose setup including a tasks service (Quarkus application), an Nginx load balancer, and a PostgreSQL database. It configures networks, volumes, environment variables, and dependencies between services.

```YAML
version: '3'

services:
  tasks:
    image: quarkus-quickstarts/quartz:1.0
    build:
      context: ./ 
      dockerfile: src/main/docker/Dockerfile.${QUARKUS_MODE:-jvm}
    environment:
      QUARKUS_DATASOURCE_URL: jdbc:postgresql://postgres/quarkus_test
    networks:
      - tasks-network
    depends_on:
      - postgres

  nginx:
    image: nginx:1.17.6
    volumes:
      - ./nginx.conf:/etc/nginx/nginx.conf:ro
    depends_on:
      - tasks
    ports:
      - 8080:8080
    networks:
      - tasks-network

  postgres:
    image: postgres:14.1
    container_name: quarkus_test
    environment:
      - POSTGRES_USER=quarkus_test
      - POSTGRES_PASSWORD=quarkus_test
      - POSTGRES_DB=quarkus_test
    ports:
      - 5432:5432
    networks:
      - tasks-network

networks:
  tasks-network:
    driver: bridge
```

--------------------------------

### Create Quarkus App with LDAP and REST Extensions (Maven)

Source: https://quarkus.io/guides/security-ldap

Creates a new Quarkus application using Maven, incorporating the 'elytron-security-ldap' and 'rest' extensions. The '-DnoCode' parameter ensures that no example code is generated, streamlining the project initialization.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=security-ldap-quickstart \
    -Dextensions='elytron-security-ldap,rest' \
    -DnoCode
cd security-ldap-quickstart
```

--------------------------------

### Create Quarkus Application with Custom Extension

Source: https://quarkus.io/guides/building-my-first-extension

Creates a new Quarkus application named 'greeting-app' and includes the 'greeting-extension' using the Quarkus Maven plugin. The '-DnoCode' flag prevents the generation of default application code.

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.26.3:create \
     -DprojectGroupId=org.acme \
     -DprojectArtifactId=greeting-app \
     -Dextensions="org.acme:greeting-extension:1.0.0-SNAPSHOT" \
     -DnoCode
```

--------------------------------

### Kubernetes Generated Labels

Source: https://quarkus.io/guides/deploying-to-kubernetes

Example of labels applied to generated Kubernetes resources, following the `app.kubernetes.io` convention for better resource management.

```json
{
  "labels" : {
    "app.kubernetes.io/part-of" : "todo-app",
    "app.kubernetes.io/name" : "todo-rest",
    "app.kubernetes.io/version" : "1.0-rc.1"
  }
}
```

--------------------------------

### Use Quarkus Reactive SQL Clients

Source: https://quarkus.io/guides/index

This guide covers the usage of Reactive SQL Clients in Quarkus for interacting with databases asynchronously. It explains how to configure and use these clients for efficient data access in reactive applications.

```Java
This guide covers how to use the Reactive SQL Clients in Quarkus.
```

--------------------------------

### Start OpenShift Build for Updated Project

Source: https://quarkus.io/guides/deploying-to-openshift-s2i-howto

Starts a new build for an OpenShift application after pushing changes to the Git repository.

```shell
oc start-build <project_name>
```

--------------------------------

### Create Quarkus App with REST Extension (CLI)

Source: https://quarkus.io/guides/tests-with-coverage

Creates a new Quarkus application with the REST extension using the Quarkus CLI. The `--no-code` flag prevents the generation of example code, allowing for a clean project setup.

```Shell
quarkus create app org.acme:tests-with-coverage-quickstart \
    --extension='rest' \
    --no-code
cd tests-with-coverage-quickstart
```

--------------------------------

### Run Native Executable

Source: https://quarkus.io/guides/redis

Executes the compiled native Quarkus application.

```bash
./target/redis-quickstart-1.0.0-SNAPSHOT-runner
```

--------------------------------

### Quarkus Constructor and Initializer Injection Example

Source: https://quarkus.io/guides/cdi

Demonstrates constructor injection and setter injection using initializer methods in a Quarkus application. It highlights how Quarkus handles constructor injection even without a no-args constructor and the use of `@Inject` for initializer methods.

```Java
@ApplicationScoped
public class Translator {

    private final TranslatorHelper helper;

    Translator(TranslatorHelper helper) { 
       this.helper = helper;
    }

    @Inject 
    void setDeps(Dictionary dic, LocalizationService locService) { 
      // ...
    }
}
```

--------------------------------

### Check Kafka Streams Health (DOWN Status)

Source: https://quarkus.io/guides/kafka-streams

Example of checking the health endpoint of a Quarkus Kafka Streams application when it is in a 'DOWN' state. This indicates issues with Kafka Streams state or missing topics.

```HTTP
curl -i http://aggregator:8080/q/health

HTTP/1.1 503 Service Unavailable
content-type: application/json; charset=UTF-8
content-length: 454

{
    "status": "DOWN",
    "checks": [
        {
            "name": "Kafka Streams state health check",
            "status": "DOWN",
            "data": {
                "state": "CREATED"
            }
        },
        {
            "name": "Kafka Streams topics health check",
            "status": "DOWN",
            "data": {
                "available_topics": "weather-stations,temperature-values",
                "missing_topics": "hygrometry-values"
            }
        }
    ]
}
```

--------------------------------

### Implement Frontend API using REST Client

Source: https://quarkus.io/guides/stork

Implements a frontend API in Java that injects and utilizes a Stork-enabled REST client. This API exposes an endpoint to invoke the remote service, demonstrating seamless integration.

```Java
package org.acme;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * A frontend API using our REST Client (which uses Stork to locate and select the service instance on each call).
 */
@Path("/api")
public class FrontendApi {

    @RestClient MyService service;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String invoke() {
        return service.get();
    }

}
```

--------------------------------

### Configure Incoming Kafka Topic

Source: https://quarkus.io/guides/kafka-getting-started

Configures the incoming Kafka topic for quote requests, setting the topic name and auto offset reset policy. This uses Quarkus's MicroProfile Messaging configuration properties.

```properties
mp.messaging.incoming.requests.topic=quote-requests
mp.messaging.incoming.requests.auto.offset.reset=earliest
```

--------------------------------

### Access Resource with Sufficient Role (Curl)

Source: https://quarkus.io/guides/security-getting-started-tutorial

This Curl command shows successful access to a resource ('/api/users/me') when using credentials ('user:user') that are assigned the required role ('user'). It results in a 200 OK response.

```Bash
curl -i -X GET -u user:user http://localhost:8080/api/users/me

HTTP/1.1 200 OK
Content-Length: 4
Content-Type: text/plain;charset=UTF-8

user
```

--------------------------------

### Running Quarkus Application in Dev Mode

Source: https://quarkus.io/guides/security-webauthn

Provides commands to run a Quarkus application in development mode using different build tools (CLI, Maven, Gradle). This mode typically starts associated dev services, such as a PostgreSQL container.

```bash
quarkus dev
```

```bash
./mvnw quarkus:dev
```

```bash
./gradlew --console=plain quarkusDev
```

--------------------------------

### Run Multiple Quarkus Instances with Docker Compose

Source: https://quarkus.io/guides/quartz

Starts two instances of the application and one instance of a load balancer using Docker Compose. This is useful for testing clustered deployments.

```shell
docker-compose up --scale tasks=2 --scale nginx=1
```

--------------------------------

### Enable Redis Dev Services

Source: https://quarkus.io/guides/redis-reference

Controls the enablement of DevServices for Redis. When enabled, Quarkus automatically configures and starts a Redis instance in Dev or Test mode if Docker is available and no existing configuration is present.

```properties
quarkus.redis.devservices.enabled=true
```

--------------------------------

### Add SmallRye GraphQL Extension (Gradle)

Source: https://quarkus.io/guides/smallrye-graphql

Adds the `quarkus-smallrye-graphql` extension to an existing Quarkus project using the Gradle wrapper.

```bash
./gradlew addExtension --extensions='quarkus-smallrye-graphql'
```

--------------------------------

### Quarkus: Manual Subscription to Multi Stream

Source: https://quarkus.io/guides/websockets-next-reference

Illustrates a scenario where a Multi stream needs to be manually subscribed to because it's not returned from a Quarkus-invoked method. The example shows subscribing to the stream and processing each emitted item.

```Java
@Incoming("...")
@Outgoing("...")
public void process(Multi<String> input) {
    input.map(String::toUpperCase)
        .subscribe().with(s -> log(s));
}
```

--------------------------------

### Build Quarkus Applications with Maven

Source: https://quarkus.io/guides/kafka-streams

Commands to build the producer and aggregator Quarkus applications using Maven. This step packages the applications for deployment.

```bash
./mvnw clean package -f producer/pom.xml
./mvnw clean package -f aggregator/pom.xml
```

--------------------------------

### Build Quarkus Project (Gradle)

Source: https://quarkus.io/guides/aws-lambda

This command builds the Quarkus project using Gradle. It compiles and packages the application for deployment.

```shell
./gradlew build
```

--------------------------------

### SystemPropertyBuildItem

Source: https://quarkus.io/guides/all-builditems

Represents a system property to be set on application startup.

```Java
io.quarkus.deployment.builditem.SystemPropertyBuildItem
java.lang.String key
java.lang.String value
```

--------------------------------

### Add SmallRye GraphQL Extension (CLI)

Source: https://quarkus.io/guides/smallrye-graphql

Adds the `quarkus-smallrye-graphql` extension to an existing Quarkus project using the Quarkus CLI.

```bash
quarkus extension add quarkus-smallrye-graphql
```

--------------------------------

### Configure Load-Balancing for Reactive Datasources

Source: https://quarkus.io/guides/reactive-sql-clients

This snippet demonstrates configuring load-balancing for reactive datasources in Quarkus by providing a comma-separated list of database URLs.

```Properties
quarkus.datasource.reactive.url=postgresql://host1:5432/default,postgresql://host2:5432/default,postgresql://host3:5432/default
```

--------------------------------

### Quarkus Cache with Implicit Key (Java)

Source: https://quarkus.io/guides/cache

Java example demonstrating the use of @CacheResult and @CacheInvalidate annotations for a cache named 'foo'. The cache key is implicitly derived from the method parameters.

```java
package org.acme.cache;

import jakarta.enterprise.context.ApplicationScoped;

import io.quarkus.cache.CacheInvalidate;
import io.quarkus.cache.CacheInvalidateAll;
import io.quarkus.cache.CacheResult;

@ApplicationScoped
public class CachedService {

    @CacheResult(cacheName = "foo")
    public Object load(Object key) {
        // Call expensive service here.
    }

    @CacheInvalidate(cacheName = "foo")
    public void invalidate(Object key) {
    }

    @CacheInvalidateAll(cacheName = "foo")
    public void invalidateAll() {
    }
}
```

--------------------------------

### Infinispan Server Docker Run Command

Source: https://quarkus.io/guides/infinispan-client

This command starts an Infinispan server instance using Docker, exposing port 11222 and setting administrative credentials.

```bash
docker run -it -p 11222:11222 -e USER="admin" -e PASS="password" quay.io/infinispan/server:latest
```

--------------------------------

### Programmatic REST Client Creation with QuarkusRestClientBuilder

Source: https://quarkus.io/guides/rest-client

Demonstrates how to programmatically create a REST client instance using QuarkusRestClientBuilder, setting the base URI and building the client for a specific interface.

```Java
package org.acme.rest.client;

import io.quarkus.rest.client.reactive.QuarkusRestClientBuilder;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import java.net.URI;
import java.util.Set;

@Path("/extension")
public class ExtensionsResource {

    private final ExtensionsService extensionsService;

    public ExtensionsResource() {
        extensionsService = QuarkusRestClientBuilder.newBuilder()
            .baseUri(URI.create("https://stage.code.quarkus.io/api"))
            .build(ExtensionsService.class);
    }

    @GET
    @Path("/id/{id}")
    public Set<Extension> id(String id) {
        return extensionsService.getById(id);
    }
}
```

--------------------------------

### Insert Initial Data into Fruit Table

Source: https://quarkus.io/guides/getting-started-reactive

This SQL script inserts initial data into the 'fruit' table, providing sample 'Cherry', 'Apple', and 'Banana' records. It also resets the 'fruit_seq' sequence to ensure proper ID generation in development mode.

```sql
INSERT INTO fruit(id, name) VALUES (1, 'Cherry');
INSERT INTO fruit(id, name) VALUES (2, 'Apple');
INSERT INTO fruit(id, name) VALUES (3, 'Banana');
ALTER SEQUENCE fruit_seq RESTART WITH 4;
```

--------------------------------

### Run Quarkus Application with Gradle

Source: https://quarkus.io/guides/resteasy-client

This command builds and runs the Quarkus application in development mode using Gradle. The `--console=plain` option ensures cleaner output in the console.

```bash
./gradlew --console=plain quarkusDev
```

--------------------------------

### GreetingResource Jakarta REST Endpoint

Source: https://quarkus.io/guides/spring-boot-properties

A simple Jakarta REST resource that returns a 'hello' string when accessed via a GET request at the '/hello' path.

```java
package org.acme.spring.boot.properties;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "hello";
    }
}
```

--------------------------------

### Create Test Directory Structure

Source: https://quarkus.io/guides/building-my-first-extension

This command creates the necessary directory structure for your extension's deployment tests. It ensures that the test files are placed in the correct location for Quarkus to recognize them.

```Shell
mkdir -p ./greeting-extension/deployment/src/test/java/org/acme/greeting/extension/deployment
```

--------------------------------

### Activate Persistence Unit/Datasource via Profile (Properties)

Source: https://quarkus.io/guides/hibernate-orm

This example demonstrates how to use custom configuration profiles to activate specific persistence units and datasources at runtime. By setting `quarkus.profile`, you can switch between 'pg' and 'oracle' configurations.

```properties
%pg.quarkus.hibernate-orm."pg".active=true
%pg.quarkus.datasource."pg".active=true
# Add any pg-related runtime configuration here, prefixed with "%pg."

%oracle.quarkus.hibernate-orm."oracle".active=true
%oracle.quarkus.datasource."oracle".active=true
# Add any pg-related runtime configuration here, prefixed with "%pg."
```

--------------------------------

### Implement Admin API Endpoint (Java)

Source: https://quarkus.io/guides/security-getting-started-tutorial

Java code for an admin API endpoint in Quarkus that restricts access to users with the 'admin' role using @RolesAllowed.

```Java
package org.acme.security.jpa;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/admin")
public class AdminResource {

    @GET
    @RolesAllowed("admin")
    @Produces(MediaType.TEXT_PLAIN)
    public String adminResource() {
         return "admin";
    }
}
```

--------------------------------

### Add Infinispan Client Extension (Gradle)

Source: https://quarkus.io/guides/infinispan-client-reference

Gradle command to add the Infinispan Client extension to a Quarkus project.

```Gradle
./gradlew addExtension --extensions='infinispan-client'
```

--------------------------------

### Measure Quarkus Application Performance

Source: https://quarkus.io/guides/index

This guide explains how to best measure the footprint and performance of a Quarkus application, covering profiling and monitoring techniques.

```Java
/*
 * This is a placeholder for performance measurement in Quarkus.
 * Tools like JFR and profilers can be used.
 */
// Example: Using MicroProfile Metrics for performance monitoring
// import org.eclipse.microprofile.metrics.annotation.Counted;
// import jakarta.ws.rs.GET;
// import jakarta.ws.rs.Path;
//
// @Path("/metrics")
// public class MetricsResource {
//
//     @GET
//     @Path("/hello")
//     @Counted(name = "helloCounter", absolute = true)
//     public String hello() {
//         return "Hello!";
//     }
// }

```

--------------------------------

### Configure PFX Keystore for Reactive Datasource

Source: https://quarkus.io/guides/reactive-sql-clients

Enables and configures a PFX keystore for reactive datasources, including the path to the PFX file and its password.

```properties
quarkus.datasource.reactive.key-certificate-pfx=true
quarkus.datasource.reactive.key-certificate-pfx.path=path/to/keystore.pfx
quarkus.datasource.reactive.key-certificate-pfx.password=your_pfx_password
```

--------------------------------

### Test Anonymous Access to Protected Resource

Source: https://quarkus.io/guides/security-jdbc

Checks that a protected API endpoint denies access to unauthenticated users. It sends a GET request to the /api/admin endpoint and expects a 401 Unauthorized response.

```bash
$ curl -i -X GET http://localhost:8080/api/admin
HTTP/1.1 401 Unauthorized
Content-Length: 14
Content-Type: text/html;charset=UTF-8

Not authorized%
```

--------------------------------

### Kubernetes ServiceBinding Resources for OpenShift Services

Source: https://quarkus.io/guides/kafka

Example Kubernetes `ServiceBinding` resources generated by Quarkus for connecting to Red Hat OpenShift managed services (Kafka and Service Registry). These resources define the application and the services to bind to, facilitating automatic configuration injection.

```yaml
apiVersion: binding.operators.coreos.com/v1alpha1
kind: ServiceBinding
metadata:
  name: my-app-kafka
spec:
  application:
    group: apps.openshift.io
    name: my-app
    version: v1
    kind: DeploymentConfig
  services:
    - group: rhoas.redhat.com
      version: v1alpha1
      kind: KafkaConnection
      name: my-kafka
  detectBindingResources: true
  bindAsFiles: true
---
apiVersion: binding.operators.coreos.com/v1alpha1
kind: ServiceBinding
metadata:
  name: my-app-serviceregistry
spec:
  application:
    group: apps.openshift.io
    name: my-app
    version: v1
    kind: DeploymentConfig
  services:
    - group: rhoas.redhat.com
      version: v1alpha1
      kind: ServiceRegistryConnection
      name: my-schema-registry
  detectBindingResources: true
  bindAsFiles: true
```

--------------------------------

### Quarkus WebSocket: Bidirectional Streaming with Multi

Source: https://quarkus.io/guides/websockets-next-reference

Demonstrates how to handle incoming message streams using `Multi<X>` in Quarkus WebSocket endpoints. The example shows a method that receives a `Multi` of `ChatMessage` and returns another `Multi` to enable bidirectional streaming.

```java
@OnTextMessage
public Multi<ChatMessage> stream(Multi<ChatMessage> incoming) {
    return incoming.log();
}
```

--------------------------------

### Build Native Executable (CLI)

Source: https://quarkus.io/guides/redis

Compiles the Quarkus application into a native executable using the Quarkus CLI and the native profile.

```bash
quarkus build --native
```

--------------------------------

### Get All Kafka Streams Metadata

Source: https://quarkus.io/guides/kafka-streams

Retrieves metadata for all nodes in the Kafka Streams application cluster, including host information and associated topic partitions. This method helps in understanding the distributed topology.

```Java
public List<PipelineMetadata> getMetaData() {
    return streams.allMetadataForStore(TopologyProducer.WEATHER_STATIONS_STORE)
            .stream()
            .map(m -> new PipelineMetadata(
                    m.hostInfo().host() + ":" + m.hostInfo().port(),
                    m.topicPartitions()
                        .stream()
                        .map(TopicPartition::toString)
                        .collect(Collectors.toSet()))
            )
            .collect(Collectors.toList());
}
```

--------------------------------

### Create Quarkus Project with Reactive PostgreSQL Client (CLI)

Source: https://quarkus.io/guides/reactive-sql-clients

Creates a new Quarkus project with the REST and reactive-pg-client extensions using the Quarkus CLI. This command sets up the basic project structure for a reactive application interacting with PostgreSQL.

```Shell
quarkus create app org.acme:reactive-pg-client-quickstart \
    --extension='rest,reactive-pg-client' \
    --no-code
cd reactive-pg-client-quickstart
```

--------------------------------

### Implement Negative Readiness Health Check in Java

Source: https://quarkus.io/guides/smallrye-health

Extends a readiness health check to indicate application unavailability based on a configuration property. This example uses HealthCheckResponseBuilder to construct the health status for database connectivity.

```Java
package org.acme.microprofile.health;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.HealthCheckResponseBuilder;
import org.eclipse.microprofile.health.Readiness;

import jakarta.enterprise.context.ApplicationScoped;

@Readiness
@ApplicationScoped
public class DatabaseConnectionHealthCheck implements HealthCheck {

    @ConfigProperty(name = "database.up", defaultValue = "false")
    private boolean databaseUp;

    @Override
    public HealthCheckResponse call() {

        HealthCheckResponseBuilder responseBuilder = HealthCheckResponse.named("Database connection health check");

        try {
            simulateDatabaseConnectionVerification();
            responseBuilder.up();
        } catch (IllegalStateException e) {
            // cannot access the database
            responseBuilder.down();
        }

        return responseBuilder.build();
    }

    private void simulateDatabaseConnectionVerification() {
        if (!databaseUp) {
            throw new IllegalStateException("Cannot contact database");
        }
    }
}
```

--------------------------------

### Simplified Hibernate ORM with Panache and Kotlin

Source: https://quarkus.io/guides/index

This guide explains the specifics of using Hibernate ORM with Panache in a Kotlin project. It details how to leverage Panache's simplified ORM layer for Kotlin developers using Hibernate.

```Kotlin
This explains the specifics of using Hibernate ORM with Panache in a Kotlin project.
```

--------------------------------

### Build Native Executable (Gradle)

Source: https://quarkus.io/guides/jms

Command to build a native executable for a Quarkus application using Gradle.

```bash
./gradlew build -Dquarkus.native.enabled=true
```

--------------------------------

### Create Synthetic Bean with Direct Bytecode Generation

Source: https://quarkus.io/guides/cdi-integration

This example demonstrates how to create a synthetic bean for `String.class` using `SyntheticBeanBuildItem`. It specifies qualifiers and uses a `creator` to generate the bytecode for the `Contextual#create` method, loading a value from 'foo'.

```Java
@BuildStep
SyntheticBeanBuildItem syntheticBean() {
   return SyntheticBeanBuildItem.configure(String.class)
             .qualifiers(AnnotationInstance.builder(MyQualifier.class).build())
             .creator(mc -> mc.returnValue(mc.load("foo")))
             .done();
}
```

--------------------------------

### Create Quarkus App with OpenAPI/Swagger UI (CLI)

Source: https://quarkus.io/guides/openapi-swaggerui

Creates a new Quarkus application with the 'rest-jackson' extension and no initial code using the Quarkus CLI. It then navigates into the project directory.

```Shell
quarkus create app org.acme:openapi-swaggerui-quickstart \
    --extension='rest-jackson' \
    --no-code
cd openapi-swaggerui-quickstart
```

--------------------------------

### Quarkus REST Client

Source: https://quarkus.io/guides/index

Guides on utilizing the Quarkus REST Client for making HTTP requests to external RESTful services.

```java
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import javax.ws.rs.GET;
import javax.ws.rs.Path;

@RegisterRestClient(configKey="my-api")
@Path("/api")
public interface MyApiClient {
    @GET
    @Path("/resource")
    String getResource();
}
```

```properties
# Example application.properties for REST Client
my-api/mp-rest/url=http://localhost:8080
```

--------------------------------

### Configure Native Image Agent with Configuration Origins

Source: https://quarkus.io/guides/native-reference

Enables the experimental feature to display the origins of configuration entries for the native image agent. This is done by setting an additional system property during the Maven build.

```Shell
./mvnw verify -DskipITs=false \
    -Dquarkus.test.integration-test-profile=test-with-native-agent \
    -Dquarkus.test.native.agent.additional.args=experimental-configuration-with-origins
```

--------------------------------

### Start Quarkus Application in Dev Mode (Gradle)

Source: https://quarkus.io/guides/reactive-event-bus

Starts the Quarkus application in development mode using Gradle.

```Shell
./gradlew --console=plain quarkusDev
```

--------------------------------

### Secure Resource with Custom JWT Verification

Source: https://quarkus.io/guides/security-jwt

An example of a secured REST resource that generates and verifies JWT cookies. It shows how to use a specific secret key for signing and verification, and how to handle token presence or absence.

```Java
package org.acme.security.jwt;

import io.smallrye.jwt.auth.principal.ParseException;
import jakarta.inject.Inject;
import jakarta.ws.rs.CookieParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.NewCookie;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;
import io.smallrye.jwt.auth.principal.JWTParser;
import io.smallrye.jwt.build.Jwt;

@Path("/secured")
public class SecuredResource {
    private static final String SECRET = "AyM1SysPpbyDfgZld3umj1qzKObwVMko";

    @Inject
    JWTParser parser;

    @GET
    @Produces("text/plain")
    public Response getUserName(@CookieParam("jwt") String jwtCookie) throws ParseException {
        if (jwtCookie == null) {
            // Create a JWT token signed by using the 'HS256' algorithm
            String newJwtCookie = Jwt.upn("Alice").signWithSecret(SECRET);
            // or create a JWT token encrypted by using the 'A256KW' algorithm
            // Jwt.upn("alice").encryptWithSecret(secret);
            return Response.ok("Alice").cookie(new NewCookie("jwt", newJwtCookie)).build();
        } else {
            // All mp.jwt and smallrye.jwt properties are still effective; only the verification key is customized.
            JsonWebToken jwt = parser.verify(jwtCookie, SECRET);
            // or jwt = parser.decrypt(jwtCookie, secret);
            return Response.ok(jwt.getName()).build();
        }
    }
```

--------------------------------

### Building Native Executables for Quarkus AMQP Processor

Source: https://quarkus.io/guides/amqp

Maven command to build a native executable for the Quarkus AMQP processor application. It uses container building to ensure compatibility and specifies the native profile.

```bash
mvn -f amqp-quickstart-processor package -Dnative -Dquarkus.native.container-build=true
```

--------------------------------

### Update Quarkus Projects to Latest Version

Source: https://quarkus.io/guides/index

This guide provides instructions on how to upgrade your existing Quarkus projects to the latest available version. It covers the necessary steps and considerations for a smooth update process.

```xml
<!-- Example pom.xml dependency update -->
<!--
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-core</artifactId>
    <version>LATEST_VERSION</version>
</dependency>
-->
```

```gradle
// Example build.gradle dependency update
// implementation 'io.quarkus:quarkus-core:LATEST_VERSION'
```

--------------------------------

### Quarkus Cross-reference Example

Source: https://quarkus.io/guides/doc-reference

Demonstrates the basic syntax for creating a cross-reference to another document in Quarkus, including a human-readable label.

```asciidoc
xref:doc-concept.adoc[Quarkus Documentation concepts]
```

--------------------------------

### Quarkus Configuration for Liquibase MongoDB

Source: https://quarkus.io/guides/liquibase-mongodb

Example application.properties configuration for connecting to MongoDB and enabling Liquibase schema migration at startup.

```Properties
# configure MongoDB
quarkus.mongodb.connection-string = mongodb://localhost:27017/mydatabase

# Liquibase MongoDB minimal config properties
quarkus.liquibase-mongodb.migrate-at-start=true

# Liquibase MongoDB optional config properties
# quarkus.liquibase-mongodb.change-log=db/changeLog.xml
# quarkus.liquibase-mongodb.validate-on-migrate=true
# quarkus.liquibase-mongodb.clean-at-start=false
# quarkus.liquibase-mongodb.contexts=Context1,Context2
# quarkus.liquibase-mongodb.labels=Label1,Label2
# quarkus.liquibase-mongodb.default-catalog-name=DefaultCatalog
# quarkus.liquibase-mongodb.default-schema-name=DefaultSchema
```

--------------------------------

### Shell: Run Quarkus Applications

Source: https://quarkus.io/guides/rabbitmq

This shell command demonstrates how to run Quarkus applications in development mode using Maven. It shows commands for both the producer and processor applications, highlighting that Quarkus automatically starts and shares a RabbitMQ broker instance.

```Shell
mvn -f rabbitmq-quickstart-producer quarkus:dev
```

```Shell
mvn -f rabbitmq-quickstart-processor quarkus:dev
```

--------------------------------

### Configure Primitive Pulsar Schemas

Source: https://quarkus.io/guides/pulsar

This snippet demonstrates how to configure primitive schema types for incoming and outgoing Pulsar channels using the `schema` property in the application configuration. It shows examples for `INT32` and `DOUBLE`.

```properties
mp.messaging.incoming.prices.connector=smallrye-pulsar
mp.messaging.incoming.prices.schema=INT32

mp.messaging.outgoing.prices-out.connector=smallrye-pulsar
mp.messaging.outgoing.prices-out.schema=DOUBLE
```

--------------------------------

### Micrometer MeterFilter for MicroProfile Metrics Renaming

Source: https://quarkus.io/guides/telemetry-micrometer

Provides a Java implementation of a MeterFilter to remap MicroProfile Metrics names and tags when used with Micrometer. This example renames a specific metric and removes the 'scope' tag.

```Java
@Produces
@Singleton
public MeterFilter renameApplicationMeters() {
    final String targetMetric = MPResourceClass.class.getName() + ".mpAnnotatedMethodName";

    return new MeterFilter() {
        @Override
        public Meter.Id map(Meter.Id id) {
            if (id.getName().equals(targetMetric)) {
                // Drop the scope tag (MP Registry type: application, vendor, base)
                List<Tag> tags = id.getTags().stream().filter(x -> !"scope".equals(x.getKey()))
                        .collect(Collectors.toList());
                // rename the metric
                return id.withName("my.metric.name").replaceTags(tags);
            }
            return id;
        }
    };
}
```

--------------------------------

### Retry Async REST Client Calls (Uni)

Source: https://quarkus.io/guides/rest-client

Demonstrates how to apply a retry mechanism to asynchronous REST client calls using Mutiny's Uni. This example retries the request up to 10 times on failure.

```java
@RestClient ExtensionsService extensionsService;

// ...

extensionsService.getByIdAsUni(id)
    .onFailure().retry().atMost(10);
```

--------------------------------

### Quarkus Stork with Kubernetes

Source: https://quarkus.io/guides/index

Explains how to leverage Stork within a Quarkus application for service discovery and load balancing when deployed on Kubernetes.

```properties
# Example application.properties for Stork with Kubernetes
stork.service-discovery.kubernetes.enabled=true
stork.service-discovery.kubernetes.namespace=default
stork.service-discovery.kubernetes.label-selector=app=my-service
```

--------------------------------

### Format Temporal Objects in Quarkus Templates

Source: https://quarkus.io/guides/qute-reference

Provides examples of formatting temporal objects (from java.time, java.util.Date, java.util.Calendar, and Number) in Quarkus templates. Shows how to use the 'format' and 'time:format' functions with different patterns, locales, and time zones.

```templating
{dateTime.format('d MMM uuuu')}
{dateTime.format('d MMM uuuu',myLocale)}
{dateTime.format('d MMM uuuu',myLocale,myTimeZoneId)}
{time:format(myDate,'d MMM uuuu')}
{time:format(myDate,'d MMM uuuu', myLocale)}
{time:format(myDate,'d MMM uuuu',myLocale,myTimeZoneId)}
```

--------------------------------

### Mixed Blocking and Non-blocking Query Execution

Source: https://quarkus.io/guides/smallrye-graphql

Illustrates a scenario where a GraphQL query starts on Event-loop threads (using @NonBlocking) and then switches to worker threads for subsequent operations, like fetching related data.

```Java
    @Query
    @Description("Get a Films from a galaxy far far away")
    @NonBlocking
    public Film getFilm(int filmId) {
        // ...
    }

    public List<Hero> heroes(@Source Film film) {
        return service.getHeroesByFilm(film);
    }
```

--------------------------------

### Enhanced OpenAPI Schema Document with MicroProfile Annotations

Source: https://quarkus.io/guides/reactive-routes

An example of an OpenAPI schema document generated using MicroProfile OpenAPI annotations. It includes detailed API information such as title, version, contact, license, and specific response descriptions for the defined routes.

```YAML
---
openapi: 3.0.3
info:
  title: Greeting API
  contact:
    name: Greeting API Support
    url: http://exampleurl.com/contact
    email: techsupport@example.com
  license:
    name: Apache 2.0
    url: https://www.apache.org/licenses/LICENSE-2.0.html
  version: 1.0.1
paths:
  /greetings:
    get:
      responses:
        "200":
          description: Greeting
          content:
            application/json:
              schema:
                type: string
  /hello:
    get:
      responses:
        "200":
          description: Say hello
          content:
            application/json:
              schema:
                type: string
  /world:
    get:
      responses:
        "200":
          description: OK
          content:
            '*/*':
              schema:
                type: string

```

--------------------------------

### Create Quarkus Project with SmallRye Metrics (CLI)

Source: https://quarkus.io/guides/smallrye-metrics

Creates a new Quarkus application using the Quarkus CLI, including the 'rest' and 'smallrye-metrics' extensions. It also specifies to not include any initial code.

```bash
quarkus create app org.acme:microprofile-metrics-quickstart \
    --extension='rest,smallrye-metrics' \
    --no-code
cd microprofile-metrics-quickstart
```

--------------------------------

### Configure Jib Custom Entrypoint (Script)

Source: https://quarkus.io/guides/container-image

Example of configuring a custom entrypoint for Jib container images to execute a startup script. This allows for more complex startup logic and environment variable usage.

```properties
quarkus.jib.jvm-entrypoint=/bin/sh,run-java.sh
```

--------------------------------

### Configure Keycloak Dev Services Realms

Source: https://quarkus.io/guides/security-openid-connect-multitenancy

This property configures the Keycloak development services to use specific realm JSON files for multi-tenant setups. It lists 'default-tenant-realm.json' and 'tenant-a-realm.json'.

```properties
quarkus.keycloak.devservices.realm-path=default-tenant-realm.json,tenant-a-realm.json
```

--------------------------------

### Quarkus Dev UI DevUIRoutesBuildItem

Source: https://quarkus.io/guides/all-builditems

Defines all necessary routes for the Dev UI. It includes configurations for namespace, context root, final destination, and static web root configurations.

```java
io.quarkus.devui.deployment.DevUIRoutesBuildItem
Attributes: java.lang.String namespace, java.lang.String contextRoot, java.lang.String finalDestination, java.util.List<FileSystemStaticHandler.StaticWebRootConfiguration> webRootConfigurations
```

--------------------------------

### Start Quarkus in Dev Mode (Gradle)

Source: https://quarkus.io/guides/mailer

Starts a Quarkus application in development mode using the Gradle wrapper.

```bash
./gradlew --console=plain quarkusDev
```

--------------------------------

### Use SSL With Native Executables in Quarkus

Source: https://quarkus.io/guides/index

This guide discusses how to enable SSL support for native Quarkus executables. It addresses the challenges of SSL in native images and provides solutions for secure communication.

```Java
// Configuration for SSL in native executables
// quarkus.ssl.native.enabled=true
// quarkus.ssl.native.keystore-file=path/to/keystore.jks
// quarkus.ssl.native.keystore-password=password
```

--------------------------------

### Install binutils on Debian

Source: https://quarkus.io/guides/building-native-image

Installs the binutils package on Debian-based systems, which is often required for native image debugging tools like objcopy.

```bash
sudo apt-get install binutils
```

--------------------------------

### Package Quarkus Application with Gradle

Source: https://quarkus.io/guides/security-oauth2

This snippet shows the command to package a Quarkus application using Gradle.

```bash
./gradlew build
```

--------------------------------

### Create Quarkus AMQP Processor Project using CLI

Source: https://quarkus.io/guides/amqp

This command uses the Quarkus CLI to create a new application project named 'amqp-quickstart-processor'. It includes the 'messaging-amqp' extension for AMQP communication. The '--no-code' flag indicates that the project should be generated without sample code.

```bash
quarkus create app org.acme:amqp-quickstart-processor \
    --extension='messaging-amqp' \
    --no-code
```

--------------------------------

### Implement GraphQL Services with SmallRye GraphQL

Source: https://quarkus.io/guides/index

This guide explains how to leverage SmallRye GraphQL to implement GraphQL services in Quarkus. It covers defining GraphQL schemas and resolvers for building GraphQL APIs.

```Java
This guide explains how to leverage SmallRye GraphQL to implement GraphQL services.
```

--------------------------------

### Enable Quarkus Vert.x SQL Client Instrumentation

Source: https://quarkus.io/guides/opentelemetry

Enables instrumentation for Vert.x SQL Client operations.

```properties
quarkus.otel.instrument.vertx-sql-client=true
```

--------------------------------

### Enable OpenTelemetry Metrics

Source: https://quarkus.io/guides/opentelemetry

To enable the experimental metrics functionality, set `quarkus.otel.metrics.enabled` to `true` in your `application.properties` file at build time.

```properties
quarkus.otel.metrics.enabled=true
```

--------------------------------

### Use Funqy AWS Lambda Binding

Source: https://quarkus.io/guides/index

Explains Funqy's AWS Lambda binding, enabling the deployment of Funqy functions as AWS Lambda services. This guide covers the integration specifics.

```Java
/*
 * This is a placeholder for Funqy AWS Lambda binding code.
 * Quarkus handles the AWS Lambda integration automatically with the correct dependencies.
 */
// @Funq
// public String handleAwsRequest(String input) {
//     return "Processed by AWS Lambda: " + input;
// }

```

--------------------------------

### Start Quarkus in Dev Mode (Maven)

Source: https://quarkus.io/guides/mailer

Starts a Quarkus application in development mode using the Maven wrapper.

```bash
./mvnw quarkus:dev
```

--------------------------------

### Access Overridden Global Variable in Template

Source: https://quarkus.io/guides/qute-reference

This Qute template example accesses a property of a variable that conflicts with a global variable. Due to the type-safe template definition, the template data is used instead of the global variable.

```Text
User name: {currentUser.name}
```

--------------------------------

### Quarkus Console Installed Build Item

Source: https://quarkus.io/guides/all-builditems

Indicates that the interactive console in Quarkus is ready. This item is present only when the console is installed.

```Java
io.quarkus.deployment.console.ConsoleInstalledBuildItem
```

--------------------------------

### Test Endpoint with REST Assured and @TestHTTPEndpoint

Source: https://quarkus.io/guides/getting-started-testing

Configure REST Assured's base path using the @TestHTTPEndpoint annotation, specifying the resource class. This example sets the base path to '/hello' for the GreetingResource, allowing direct calls to its methods.

```java
package org.acme.getting.started.testing;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.common.http.TestHTTPEndpoint;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.when;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
@TestHTTPEndpoint(GreetingResource.class)
public class GreetingResourceTest {

    @Test
    public void testHelloEndpoint() {
        when().get()
          .then()
             .statusCode(200)
             .body(is("hello"));
    }
}
```

--------------------------------

### Register Custom Template Locators with @Locate

Source: https://quarkus.io/guides/qute-reference

Illustrates how to register custom template locators by making them CDI beans and annotating them with `@Locate`. This example shows how to disable build-time validation for custom locators and how to inject services into them.

```Java
import io.quarkus.qute.TemplateLocator;
import io.quarkus.qute.TemplateLocation;
import io.quarkus.qute.Locate;
import javax.inject.Inject;
import java.util.Optional;

@Locate("bar.html")
@Locate("foo.*")
public class CustomLocator implements TemplateLocator {

    @Inject
    MyLocationService myLocationService;

    @Override
    public Optional<TemplateLocation> locate(String templateId) {

        return myLocationService.getTemplateLocation(templateId);
    }

}
```