### Quarkus Langchain4j Getting Started

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Provides links to introductory guides for Quarkus Langchain4j, including a quick start, summarization service, image text extraction, RAG implementation, and function calling.

```asciidoc
Quick start
Implementing a summarization service
Extracting text from an image
Implementing a simple RAG application
Using function calling
```

--------------------------------

### Quarkus Overview Document

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

Example content for the quarkus-overview.md file, providing an overview of the Quarkus framework.

```Markdown
# Quarkus Overview

Quarkus is a Java framework tailored for deployment on Kubernetes. Key technology components surrounding it are OpenJDK HotSpot and GraalVM. Quarkus aims to make Java a leading platform in Kubernetes and serverless environments while offering developers a unified reactive and imperative programming model to address a wider range of distributed application architectures optimally.

Quarkus offers quick scale-up and high-density use in container orchestration platforms such as Kubernetes. Many more application instances can be run given the same hardware resources. After its initial debut, Quarkus underwent several enhancements over the next few months, culminating in a 1.0.0 release within the open-source community in November 2019.

## Design pillars
```

--------------------------------

### Run MCP Client

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-sse-client-server/README.md

Starts the MCP client component using Maven.

```Shell
mvn quarkus:dev
```

--------------------------------

### Quarkus Langchain4j Chatbot Setup

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-sql-chatbot/README.md

The setup for the chatbot, including database initialization and user allocation, is defined in the Setup.java class. This class handles the creation and population of the PostgreSQL database with movie data.

```Java
src/main/java/io/quarkiverse/langchain4j/samples/chatbot/Setup.java
```

--------------------------------

### Running the AI Service Application

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

Example of injecting and using the DocumentationAssistant service within a Quarkus application. It demonstrates how to ask a question and print the answer.

```java
package org.acme;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import io.quarkus.runtime.QuarkusApplication;

@QuarkusMain
public class RAGApp implements QuarkusApplication {

    @Inject
    DocumentationAssistant assistant;

    @Override
    public int run(String... args) {
        String answer = assistant.ask("How does Quarkus achieve fast startup times?");
        System.out.println(answer);
        return 0;
    }
}

```

--------------------------------

### Package and Run MCP Client

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-cmd-client-server/README.md

Packages the Quarkus application and then runs the compiled JAR file. This starts the MCP client application.

```shell
mvn clean package
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Running PostgreSQL in Docker

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-sse-client-server/README.md

Docker command to start a PostgreSQL instance for the Quarkus application.

```shell
docker run --rm=true --name quarkus_test -e POSTGRES_USER=quarkus_test -e POSTGRES_PASSWORD=quarkus_test -e POSTGRES_DB=quarkus_test -p 5432:5432 postgres:17.0
```

--------------------------------

### Install Quarkus LangChain4j OpenAI Extension

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This snippet shows how to add the Quarkus LangChain4j OpenAI extension to your project's Maven dependencies. This is the first step to enable AI capabilities using OpenAI with Quarkus.

```xml
<dependency>
  <groupId>io.quarkiverse.langchain4j</groupId>
  <artifactId>quarkus-langchain4j-openai</artifactId>
  <version>${project-version}</version>
</dependency>
```

--------------------------------

### Run Quarkus Application

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/review-triage/README.md

Run the Quarkus project in development mode using the Maven wrapper. This command compiles and starts the application, making it accessible for testing.

```bash
mvn quarkus:dev
```

--------------------------------

### Configure OpenAI Serving Infrastructure

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot/README.md

Configure the base URL for compatible OpenAI serving infrastructure in application.properties. The API key is often not needed in this setup.

```properties
quarkus.langchain4j.openai.base-url=http://yourerver
```

--------------------------------

### Package Quarkus Application

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This shell command builds the Quarkus application into a runnable JAR file.

```shell
./mvnw package
```

--------------------------------

### Run MCP Server

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-sse-client-server/README.md

Starts the MCP server component using Maven. The server will be available on port 8081.

```Shell
mvn quarkus:dev
```

--------------------------------

### Running the Quarkus Demo and Issuing Requests

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/fraud-detection/README.md

Provides the Maven command to start the Quarkus development server and examples of using httpie to send requests to the fraud detection endpoints.

```shell
mvn quarkus:dev

http ":8080/fraud/amount?customerId=1"
http ":8080/fraud/distance?customerId=1"
```

--------------------------------

### Running MCP Client in Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-sse-client-server/README.md

Command to start the Quarkus MCP client in development mode.

```shell
mvn quarkus:dev
```

--------------------------------

### Add Few-Shot Examples to AI Service

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-few-shots.adoc

Defines a method within the AI service interface using `@UserMessage` to include few-shot examples. These examples guide the LLM's output format and style for specific tasks.

```Java
package io.quarkiverse.langchain4j.samples.fewshots;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;


@RegisterAiService
@SystemMessage("You are an assistant that classifies text sentiment.")
public interface SentimentAiService {

    @UserMessage """
    Classify the sentiment of the following text as positive or negative.\n\nINPUT: I love this product!\nOUTPUT: positive\n\nINPUT: This is the worst experience ever.\nOUTPUT: negative\n\nINPUT: {text}\nOUTPUT: """
    String classify(String text);
}
```

--------------------------------

### Quarkus Langchain4j Setup

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Basic setup for integrating Langchain4j into a Quarkus project. This involves adding the necessary dependencies to your `pom.xml` or `build.gradle` file.

```Java
<!-- pom.xml -->
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-core</artifactId>
</dependency>

<!-- For OpenAI integration -->
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-openai</artifactId>
</dependency>

<!-- For Ollama integration -->
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-ollama</artifactId>
</dependency>
```

--------------------------------

### Run Quarkus Project in Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-web-search/README.md

Command to start the Quarkus project in development mode, enabling hot-reloading and easy testing.

```Shell
mvn quarkus:dev
```

--------------------------------

### Run Quarkus Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot/README.md

Run the Quarkus project in development mode using Maven.

```bash
mvn quarkus:dev
```

--------------------------------

### Run Quarkus LangChain4j Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/weather-agent/README.md

Sets the OpenAI API key and runs the Quarkus application in development mode.

```Shell
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
mvn quarkus:dev
```

--------------------------------

### Running Quarkus Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/react-chatbot/README.md

Command to start the Quarkus application in development mode, enabling hot-reloading and easier debugging.

```bash
mvn quarkus:dev
```

--------------------------------

### Run Quarkus Chatbot Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag/README.md

Commands to set the OpenAI API key and run the Quarkus chatbot example in development mode.

```bash
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

```bash
mvn quarkus:dev
```

--------------------------------

### Run Application in Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This shell command starts the Quarkus application in development mode, allowing for hot-reloading and easy testing of changes.

```shell
./mvnw quarkus:dev
```

--------------------------------

### Run Example in Dev Mode with Arguments

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/image-to-plantuml/README.md

Utilize Quarkus Dev mode to run the example, passing image file paths as arguments. This is useful for rapid development and testing.

```bash
mvn quarkus:dev -Dquarkus.args="examples/qia-1-5.webp"
mvn quarkus:dev -Dquarkus.args="examples/qia-1-6.webp"
mvn quarkus:dev -Dquarkus.args="examples/qia-1-7.webp"
```

--------------------------------

### Running MCP Server in Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-sse-client-server/README.md

Command to start the Quarkus MCP server in development mode, specifying the user's GitHub account name.

```shell
mvn quarkus:dev -Duser.name="your-github-account-name"
```

--------------------------------

### Packaging MCP Client for Production

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-sse-client-server/README.md

Command to package the Quarkus MCP client component.

```shell
mvn clean package
```

--------------------------------

### Run Example in Command Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/image-to-plantuml/README.md

Compile the project and run the JAR file, providing image file paths as command-line arguments. This mode allows for batch processing of images for conversion.

```bash
mvn package
java -jar target/quarkus-app/quarkus-run.jar examples/qia-1-5.webp
java -jar target/quarkus-app/quarkus-run.jar examples/qia-1-6.webp
java -jar target/quarkus-app/quarkus-run.jar examples/qia-1-7.webp
```

--------------------------------

### Compile Quarkus to Native Image

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This shell command compiles the Quarkus application into a native executable using GraalVM. This results in faster startup times and lower memory consumption.

```shell
./mvnw package -Dnative
```

--------------------------------

### Interact with Chatbot API

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/weather-agent/README.md

Sends a GET request to the chatbot API to get weather information for a specified city.

```Shell
curl http://localhost:8080/weather?city=Athens
```

--------------------------------

### Add Quarkus Picocli Extension

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This snippet shows how to add the `quarkus-picocli` extension to your Maven dependencies. This extension enables the creation of command-line interface (CLI) applications within Quarkus.

```xml
<dependency>
  <groupId>io.quarkus</groupId>
  <artifactId>quarkus-picocli</artifactId>
</dependency>
```

--------------------------------

### Packaging MCP Server for Production

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-sse-client-server/README.md

Maven command to package the Quarkus MCP server component for production deployment.

```shell
mvn clean package -Duser.name="your-github-account-name"
```

--------------------------------

### Run Native Executable

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This shell command executes the compiled native Quarkus application, allowing you to run the poem generation command.

```shell
./target/*-runner --lines=5 "Quarkus poetry"
```

--------------------------------

### Running Packaged MCP Client

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-sse-client-server/README.md

Command to run the packaged Quarkus MCP client JAR file.

```shell
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Run MCP Server in Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-cmd-client-server/README.md

Starts the MCP server component in development mode using Maven. This command also launches a Keycloak container for authentication.

```shell
mvn quarkus:dev
```

--------------------------------

### Langchain4j Quarkus Extension Setup

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates how to set up the Langchain4j extension for Quarkus, including necessary dependencies and basic configuration.

```java
import io.quarkus.deployment.annotations.BuildProducer;
import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.pkg.PackageConfig;

public class Langchain4jProcessor {

    @BuildStep
    void build(BuildProducer<PackageConfig> packageConfig) {
        // Configuration for the Langchain4j extension
        packageConfig.produce(new PackageConfig().setPackageType(PackageConfig.PackageType.JAR));
    }
}
```

--------------------------------

### Run Quarkus Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem-kotlin/README.md

Commands to run the Quarkus application in development mode. An optional flag is provided for enabling observability features.

```Shell
mvn quarkus:dev
```

```Shell
mvn quarkus:dev -Dobservability
```

--------------------------------

### Set API Keys for OpenAI and Tavily

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-web-search/README.md

Sets the necessary environment variables for OpenAI and Tavily API keys, which are required to run the web search example.

```Shell
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
export QUARKUS_LANGCHAIN4J_TAVILY_API_KEY=<your-tavily-api-key>
```

--------------------------------

### Set OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot/README.md

Export your OpenAI API key as an environment variable before running the example.

```bash
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### RAG (Retrieval-Augmented Generation) Setup

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Guides on setting up Retrieval-Augmented Generation (RAG) pipelines in Quarkus using Langchain4j. This involves configuring document loaders, text splitters, and vector stores.

```Java
import dev.langchain4j.data.document.DocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentSplitter;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class RagService {

    private final ContentRetriever contentRetriever;

    @Inject
    public RagService(EmbeddingStore<dev.langchain4j.data.embedding.Embedding> embeddingStore) {
        // Example: Using a DocumentLoader and a DocumentSplitter
        DocumentLoader documentLoader = new dev.langchain4j.data.document.FileSystemDocumentLoader("path/to/your/documents");
        DocumentSplitter documentSplitter = new dev.langchain4j.data.document.splitter.TokenWindowDocumentSplitter(1000, 100);

        // Ingest documents into the embedding store (implementation specific)
        // embeddingStore.addAll(documentSplitter.split(documentLoader.load()));

        this.contentRetriever = EmbeddingStoreContentRetriever.builder()
                .embeddingStore(embeddingStore)
                .maxResults(5)
                .build();
    }

    public ContentRetriever getContentRetriever() {
        return contentRetriever;
    }
}
```

--------------------------------

### Running Packaged MCP Server

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-sse-client-server/README.md

Command to run the packaged Quarkus MCP server JAR file.

```shell
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Set OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem/README.md

Sets the OpenAI API key as an environment variable. This is a prerequisite for running the example with OpenAI.

```Shell
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### Running the Quarkus Demo Application

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-poem-multiple-models/README.md

Command to start the Quarkus development server. After starting, access the application via http://localhost:8080 and follow the instructions to test different AI models and authentication providers.

```shell
mvn quarkus:dev
```

--------------------------------

### Langchain4j Quarkus Integration Examples

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section provides various code examples demonstrating the integration of Langchain4j with Quarkus. It covers different aspects of using Langchain4j features within a Quarkus environment.

```Java
This is a placeholder for actual Java code examples. The provided input does not contain any executable code snippets. Please refer to the project's repository for specific examples.
```

--------------------------------

### Create Poem CLI Command

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This Java snippet defines a Picocli command-line application that uses the `MyAiService` to generate poems. It includes parameters for the poem's topic and number of lines.

```java
package io.quarkiverse.langchain4j.samples;

import jakarta.enterprise.context.control.ActivateRequestContext;
import jakarta.inject.Inject;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "poem", mixinStandardHelpOptions = true)
public class PoemCommand implements Runnable {

    @Parameters(paramLabel = "<topic>", defaultValue = "quarkus",
            description = "The topic.")
    String topic;

    @CommandLine.Option(names = "--lines", defaultValue = "4",
            description = "The number of lines in the poem.")
    int lines;

    @Inject
    MyAiService myAiService;

    @Override
    public void run() {
        System.out.println(myAiService.writeAPoem(topic, lines));
    }
}
```

--------------------------------

### Langchain4j Quarkus Extension Setup

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates how to set up the Langchain4j extension in a Quarkus project. It typically involves adding dependencies to your `pom.xml` or `build.gradle` file.

```Java
<!-- Maven pom.xml -->
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-core</artifactId>
</dependency>

<!-- Gradle build.gradle -->
implementation 'io.quarkiverse.langchain4j:quarkus-langchain4j-core'
```

--------------------------------

### Configure OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This snippet demonstrates how to configure your OpenAI API key within the Quarkus application properties. This is essential for authenticating your application with the OpenAI service.

```properties
quarkus.langchain4j.openai.api-key=sk-...
```

--------------------------------

### Run Quarkus Example (Maven)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/analyze-pdf-document/README.md

This snippet demonstrates how to run the Quarkus application in development mode using Maven. This command starts the server and allows for live reloading of code changes.

```Maven
mvn quarkus:dev
```

--------------------------------

### Langchain4j Integration with Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the integration of Langchain4j with Quarkus, providing examples of how to use various Langchain4j components within a Quarkus application. It covers setup, configuration, and common usage patterns.

```Java
This is a placeholder for Java code examples related to Quarkus Langchain4j integration. Specific code snippets would be detailed here, demonstrating features like:

- Bean creation for Langchain4j components (e.g., `ChatLanguageModel`, `EmbeddingModel`)
- Configuration properties for Langchain4j within `application.properties`
- Usage of Langchain4j in Quarkus REST endpoints or services
- Examples of creating chains and agents
```

--------------------------------

### Running in Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

Command to run the Quarkus application in development mode using Maven.

```bash
./mvnw quarkus:dev

```

--------------------------------

### Enable Request/Response Logging

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This snippet shows how to enable logging for requests and responses between your Quarkus application and the AI model. This is useful for debugging and understanding the interactions.

```properties
quarkus.langchain4j.log-requests=true
quarkus.langchain4j.log-responses=true
```

--------------------------------

### Running in Prod Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

Commands to build and run the Quarkus application in production mode after ensuring PostgreSQL with pgvector is set up and configured.

```bash
./mvnw clean package
java -jar target/quarkus-app/quarkus-run.jar

```

--------------------------------

### Starting Quarkus Development Server

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-tools/README.md

This command initiates the Quarkus development server, allowing access to the filesystem assistant application via a web interface.

```Shell
mvn quarkus:dev
```

--------------------------------

### Quarkus Langchain4j Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

Configuration properties for setting the vector dimension and OpenAI API key in application.properties.

```Properties
quarkus.langchain4j.pgvector.dimension=1536
quarkus.langchain4j.openai.api-key=sk-...
```

--------------------------------

### Execute Poem Command

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This shell command executes the packaged Quarkus application with the 'poem' command, specifying the number of lines and the topic for the poem.

```shell
java -jar target/quarkus-app/quarkus-run.jar --lines=5 "AI with Quarkus"
```

--------------------------------

### Basic LLM Interaction Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

A simple Java code snippet demonstrating how to interact with a Large Language Model (LLM) using Langchain4j within Quarkus. This example shows how to create an LLM instance and send a prompt.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/chat")
public class ChatResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @GET
    public String chat() {
        return chatLanguageModel.generate("Hello, how are you?");
    }
}
```

--------------------------------

### Access Chatbot Interface

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-sse-client-server/README.md

Instructions to access the chatbot interface for interacting with the LLM.

```APIDOC
Access the chatbot by navigating to http://localhost:8080 and clicking the icon in the bottom left corner.
```

--------------------------------

### DocumentationAssistant Interface

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

Defines the DocumentationAssistant interface with a single 'ask' method for querying documentation. The 'ask' method takes a question string and returns an answer string. The parameter is automatically considered the user message.

```java
package org.acme;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import io.quarkus.runtime.QuarkusApplication;

@SystemMessage("You are a Quarkus documentation assistant. Use the retrieved content to answer user questions.")
public interface DocumentationAssistant {

    String ask(String question);

}

```

--------------------------------

### Langchain4j Integration with Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the integration of Langchain4j with Quarkus, showcasing how to leverage AI capabilities within a Quarkus application. It includes setup and basic usage examples.

```Java
import dev.langchain4j.model.chat.ChatModel;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/ai")
public class AiResource {

    @Inject
    ChatModel chatModel;

    @GET
    @Path("/hello")
    public String hello() {
        return chatModel.generate("Hello, AI!");
    }
}
```

--------------------------------

### Set OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/review-triage/README.md

Export your OpenAI API key as an environment variable before running the example. This is a prerequisite for the application to communicate with the OpenAI service.

```bash
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### Langchain4j Quarkus Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Examples of integrating Langchain4j with Quarkus, including configuration and bean creation.

```Java
import io.quarkus.arc.deployment.BeanArchiveProcessor;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class Langchain4jService {

    @Inject
    ChatLanguageModel chatLanguageModel;

    public String generateResponse(String prompt) {
        return chatLanguageModel.generate(prompt);
    }
}
```

--------------------------------

### Quarkus Langchain4j Dependencies

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

Dependencies required for Quarkus Langchain4j integration with OpenAI and pgvector, including support for CLI.

```XML
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-openai</artifactId>
    <version>{project-version}</version>
</dependency>
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-embeddings</artifactId>
    <version>{langchain4j-embeddings-version}</version>
</dependency>
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-pgvector</artifactId>
    <version>{project-version}</version>
</dependency>
<!-- For CLI support -->
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-picocli</artifactId>
</dependency>
```

--------------------------------

### Input Delimiters Text Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

A plain text example illustrating the use of delimiters (---) to mark the beginning and end of input text for AI processing.

```text
Objective: Write a summary of the text delimited by ---

---
{text}
---
```

--------------------------------

### Quarkus Langchain4j Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration examples for setting up Langchain4j within a Quarkus application. This typically involves defining LLM providers, model names, and other relevant parameters in application.properties or application.yaml.

```YAML
quarkus.langchain4j.llm.openai.api-key=${OPENAI_API_KEY}
quarkus.langchain4j.llm.openai.model-name=gpt-3.5-turbo
```

--------------------------------

### Get Weather Alerts API

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-sse-client-server/README.md

API endpoint to retrieve weather alerts for a specific state without using the chatbot.

```APIDOC
GET /alerts?state=<state_name>

Retrieves weather alerts for the specified state.

Parameters:
- state: The name of the state for which to get alerts (e.g., "New York").

Example:
GET http://localhost:8080/alerts?state=New York
```

--------------------------------

### Quarkus Langchain4j Guides

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Offers guides on advanced Langchain4j features within Quarkus, such as prompt engineering, using Ollama, fault tolerance, RAG pipeline optimization, web search integration, and handling streamed responses.

```asciidoc
Using few-shots in prompts
Prompt engineering patterns
Using Ollama models
Fault Tolerance
Index CSVs in a RAG pipeline
Using Tavily Web Search
Passing Images to Models
Generating Images
Using streamed responses
Compressing Chat History
```

--------------------------------

### Selected Quarkus Extensions

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Lists the Quarkus extensions selected for the project, including RESTEasy Reactive and LangChain4j components, with links to their respective guides.

```text
RESTEasy Reactive ([guide](https://quarkus.io/guides/resteasy-reactive))
LangChain4j OpenAI
LangChain4j
```

--------------------------------

### Example Timeline Prompt

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-semantic-compression.adoc

An example text prompt for an LLM to convert a dialogue into a chronological timeline, with each event described in a single sentence.

```text
Convert this dialogue into a timeline of events, each with a one-sentence description:

[chat history]

Timeline:

```

--------------------------------

### Define AI Service Interface

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart.adoc

This Java snippet defines a sample AI service interface using the Ambassador pattern. It specifies how the application interacts with the AI model, including system messages and prompt templates.

```java
package io.quarkiverse.langchain4j.samples;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkus.arc.Unremovable;

import jakarta.enterprise.context.ApplicationScoped;

@Unremovable
@ApplicationScoped
public interface MyAiService {

    @SystemMessage("You are a helpful assistant that translates English to French.")
    @UserMessage("Translate the following English text to French: {englishText}")
    String translate(String englishText);

    @SystemMessage("You are a poet. You write poems based on a topic and number of lines.")
    String writeAPoem(String topic, @UserMessage int lines);

}
```

--------------------------------

### Chat Completion Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Example of performing a chat completion using an AI model within a Quarkus application. This demonstrates sending a message and receiving a response.

```Java
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.model.chat.StreamingResponse;
import dev.langchain4j.model.chat.ChatResponse;
import io.smallrye.mutiny.Multi;

@Path("/chat")
public class ChatResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @GET
    @Path("/complete")
    public Response<String> completeChat() {
        return chatLanguageModel.generate("Hello, how are you?");
    }

    @GET
    @Path("/stream")
    public Multi<String> streamChat() {
        StreamingResponse response = chatLanguageModel.generate( //
                "Explain the importance of Quarkus in modern Java development."
        );
        return response.toMulti();
    }
}
```

--------------------------------

### Switch to Ollama Provider

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag/README.md

Example of replacing the OpenAI dependency with the Ollama dependency in a Maven project to use Ollama as the language model provider.

```xml
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-openai</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

```xml
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-ollama</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

--------------------------------

### Set OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/image-to-plantuml/README.md

Export your OpenAI API key as an environment variable before running the example. This is a prerequisite for the application to authenticate with the OpenAI service.

```bash
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### Semantic Similarity Strategy Examples

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

Examples demonstrating how to instantiate the SemanticSimilarityStrategy with a similarity threshold or with an embedding model and threshold.

```java
EvaluationStrategy<String> strategy = new SemanticSimilarityStrategy(0.9);
EvaluationStrategy<String> strategy2 = new SemanticSimilarityStrategy(embeddingModel, 0.85);
```

--------------------------------

### Run Example in Interactive Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/image-to-plantuml/README.md

Compile the Quarkus project using Maven and then run the generated JAR file. The application can be used interactively to translate text, with an option to specify the target language.

```bash
mvn package
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Switch to Ollama Provider

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot/README.md

Replace the OpenAI dependency with the Ollama dependency in your Maven pom.xml to use Ollama as the model provider.

```xml
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-openai</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

```xml
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-ollama</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

--------------------------------

### Configure OpenAI Serving Infrastructure

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/cli-translator/README.md

Configure the application to use a compatible OpenAI serving infrastructure by setting the base URL in application.properties. The API key may not be needed in this configuration.

```properties
quarkus.langchain4j.openai.base-url=http://yourerver
```

--------------------------------

### Quarkus Langchain4j watsonx Generation Mode Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/watsonx-chat-model.adoc

Example of a Java interface for generation mode with watsonx.ai, demonstrating manual prompt formatting using `@SystemMessage` and `@UserMessage` annotations.

```java
@RegisterAiService(chatMemoryProviderSupplier = RegisterAiService.NoChatMemoryProviderSupplier.class)
public interface AiService {
    @SystemMessage("[INST] You are a helpful assistant [/INST]")
    @UserMessage("[INST] What is the capital of {capital}? [/INST]")
    String askCapital(String capital);
}
```

--------------------------------

### Example Summarize Prompt

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-semantic-compression.adoc

An example text prompt designed to instruct an LLM to summarize a conversation, focusing on preserving names, dates, and action items in a bulleted format.

```text
Summarize the conversation below, preserving names, dates, and action items in bullet form:

[full chat history here]

Summary:

```

--------------------------------

### Configure OpenAI Base URL

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/review-triage/README.md

If using compatible OpenAI serving infrastructure, configure the base URL in application.properties. The API key is often not needed in this scenario.

```properties
quarkus.langchain4j.openai.base-url=http://yourerver
```

--------------------------------

### Configure OpenAI Serving Infrastructure

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/image-to-plantuml/README.md

To use compatible OpenAI serving infrastructure, configure the base URL in `application.properties`. The API key may not be needed if authentication is handled by the infrastructure.

```properties
quarkus.langchain4j.openai.base-url=http://yourerver
```

--------------------------------

### Switch to Ollama Provider

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/weather-agent/README.md

Replaces the OpenAI dependency with the Ollama dependency in the Maven project configuration to use Ollama as the language model provider.

```XML
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-ollama</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

--------------------------------

### Java Usage Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-infinispan-store.adoc

Example demonstrating how to use the Infinispan embedding store for storing and retrieving embedded documents in a Quarkus application.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/IngestorExampleWithInfinispan.java[]
```

--------------------------------

### AI Judge Strategy Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

An example of instantiating the AiJudgeStrategy with a custom evaluation prompt and a ChatModel.

```java
EvaluationStrategy<String> strategy = new AiJudgeStrategy(myChatLanguageModel, """
                You are an AI evaluating a response and the expected output.
                You need to evaluate whether the model response is correct or not.
                Return true if the response is correct, false otherwise.

                Response to evaluate: {response}
                Expected output: {expected_output}

                """);
```

--------------------------------

### Ingestor Example with Redis

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-redis.adoc

A Java example demonstrating how to ingest documents into the Redis document store using Quarkus LangChain4j.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/IngestorExampleWithRedis.java[]
```

--------------------------------

### Quarkus Langchain4j Core Functionality

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates the basic setup and usage of Langchain4j within a Quarkus application. It covers dependency injection and common patterns for interacting with language models.

```Java
import jakarta.inject.Inject;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.model.output.Response;

@ApplicationScoped
public class Langchain4jResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    public void onStart(@Observes StartupEvent ev) {
        // Example of using the chat model
        PromptTemplate promptTemplate = PromptTemplate.from("Tell me a joke about {{subject}}");
        String prompt = promptTemplate.render("programmers");
        Response<String> response = chatLanguageModel.generate(prompt);
        System.out.println("Joke: " + response.content());
    }

    // Other methods for interacting with Langchain4j can be added here
}
```

--------------------------------

### Watsonx.ai Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/react-chatbot/README.md

Sets environment variables required for the quarkus-langchain4j chatbot to connect to watsonx.ai. This includes the API key, project ID, and base URL.

```bash
export QUARKUS_LANGCHAIN4J_WATSONX_API_KEY=<your-watsonx-api-key>
export QUARKUS_LANGCHAIN4J_WATSONX_PROJECT_ID=<your-project-id>
export QUARKUS_LANGCHAIN4J_WATSONX_BASE_URL=<your-base-url>
```

--------------------------------

### Configure OpenAI Serving Infrastructure

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/weather-agent/README.md

Configures the Quarkus application to use a custom OpenAI serving infrastructure by setting the base URL. The API key is typically not needed in this configuration.

```Properties
quarkus.langchain4j.openai.base-url=http://yourerver
```

--------------------------------

### Install and Run Ollama Models

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-ollama.adoc

Commands to install Ollama, run a model (llama3), and pull other models like qwen3 and snowflake-arctic-embed. Notes on resource requirements and dev mode behavior are included.

```bash
ollama run llama3
```

```bash
ollama pull qwen3:1.7b
ollama pull snowflake-arctic-embed:latest
```

--------------------------------

### AI Service Definition with Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

This Java code snippet shows the basic structure for defining an AI Service using Quarkus Langchain4j. It includes annotations like @RegisterAiService and @ApplicationScoped, and placeholders for system and user messages.

```java
package org.acme;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import jakarta.enterprise.context.ApplicationScoped;

@RegisterAiService
@ApplicationScoped

```

--------------------------------

### Chroma Document Store Usage Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-chroma-store.adoc

An example demonstrating how to ingest content into Chroma using Quarkus LangChain4j, where it will be indexed and stored with its vector embedding.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/IngestorExampleWithChroma.java[]
```

--------------------------------

### AI Service and Tool Tracing Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/observability.adoc

Demonstrates how AI methods and tool invocations in Quarkus Langchain4j create distinct spans for tracing. Includes examples of AI service interfaces, tool implementations, and resource classes, along with a visual representation of the trace.

```java
@RegisterAiService(tools = EmailService.class)
public interface PoemAiService {

    @SystemMessage("You are a professional poet")
    @UserMessage("Write a poem about {topic}. The poem should be {lines} lines long. Then send this poem by email.")
    String writeAPoem(String topic, int lines);

}
```

```java
@ApplicationScoped
public class EmailService {

    @Inject
    Mailer mailer;

    @Tool("send the given content by email")
    public void sendAnEmail(String content) {
        Log.info("Sending an email: " + content);
        mailer.send(Mail.withText("sendMeALetter@quarkus.io", "A poem for you", content));
    }

}
```

```java
@Path("/email-me-a-poem")
public class EmailMeAPoemResource {

    private final MyAiService service;

    public EmailMeAPoemResource(MyAiService service) {
        this.service = service;
    }

    @GET
    public String emailMeAPoem() {
        return service.writeAPoem("Quarkus", 4);
    }

}
```

--------------------------------

### Set OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem-kotlin/README.md

Configures the OpenAI API key for the application. This can be done by setting an environment variable or by creating a .env file in the project root.

```Shell
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

```Dotenv
QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### Verify Ollama Installation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/ollama-chat-model.adoc

Command to check if Ollama is installed and its version.

```shell
ollama --version
```

--------------------------------

### Retrieval Augmented Generation (RAG) Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Example of implementing Retrieval Augmented Generation (RAG) using Langchain4j and Quarkus. This involves a retriever and a response generator.

```Java
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.retriever.Retriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;

import java.util.List;

@Path("/rag")
public class RagResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @Inject
    EmbeddingModel embeddingModel;

    @Inject
    EmbeddingStore<TextSegment> embeddingStore;

    @Inject
    Retriever<TextSegment> retriever;

    @GET
    @Path("/query")
    public String query(@QueryParam("question") String question) {
        // Add documents to the store (typically done during application startup or data ingestion)
        // addDocument("Your document content here...");

        // Create a RAG chain
        RagChain ragChain = AiServices.create(RagChain.class,
                chatLanguageModel,
                retriever);

        return ragChain.answer(question);
    }

    // Helper method to add documents (example)
    private void addDocument(String text) {
        Document document = Document.from(text);
        List<Embedding> embeddings = embeddingModel.embed(document.textSegments());
        embeddingStore.addAll(embeddings, document.textSegments());
    }

    // Define the RAG interface
    interface RagChain {
        String answer(String question);
    }
}
```

--------------------------------

### Langchain4j Core Functionality

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates core functionalities of the Langchain4j library within the Quarkus framework. It includes examples of model integration, prompt engineering, and response handling.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.model.output.Response;

public class Langchain4jExample {

    private final ChatLanguageModel chatModel;

    public Langchain4jExample(ChatLanguageModel chatModel) {
        this.chatModel = chatModel;
    }

    public String generateResponse(String userName) {
        PromptTemplate promptTemplate = PromptTemplate.builder()
                .template("Hello, {{userName}}! How can I help you today?")
                .build();

        String prompt = promptTemplate.apply(Map.of("userName", userName));

        Response<dev.langchain4j.model.chat.ChatMessage> response = chatModel.generate(prompt);

        return response.content().text();
    }
}
```

--------------------------------

### Uploading and Starting Text Extraction

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/watsonx-chat-model.adoc

Uploads a local file to IBM Cloud Object Storage and starts the text extraction process.

```Java
File file = new File("path/to/document.pdf");
String extractionId = textExtraction.uploadAndStartExtraction(file);
```

--------------------------------

### Contextual Topic Suggestions

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Illustrates contextual prompting by creating an AI service that suggests article topics based on provided context. The `suggestTopics` method takes a `context` string, which is directly used in the user message to guide the AI's suggestions.

```java
@RegisterAiService
public interface TopicGenerator {

    @UserMessage("""
        Suggest 3 article topics related to the following context.
        Include a short description for each suggestion.

        Context: {context}
        ")
    String suggestTopics(String context);
}
```

--------------------------------

### Switch to Ollama Provider

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/cli-translator/README.md

Replace the OpenAI dependency with the Ollama dependency in the Maven pom.xml to use Ollama as the LLM provider.

```xml
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-ollama</artifactId>
    <version>${quarkus-langchain4j.version}</version>
</dependency>
```

--------------------------------

### Langchain4j Core Concepts

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Demonstrates fundamental Langchain4j concepts and their usage within a Quarkus application. This includes setting up models, chains, and agents.

```Java
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.output.Response;

// Assuming ChatModel is configured and available
ChatModel chatModel = ...;

Prompt prompt = new Prompt("Explain the concept of RAG in simple terms.");
Response<String> response = chatModel.generate(prompt);

System.out.println(response.content());
```

--------------------------------

### Retrieval Augmented Generation (RAG) Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This example illustrates how to implement Retrieval Augmented Generation (RAG) using Langchain4j in Quarkus. It involves setting up a retriever, a prompt template, and a chain to generate responses based on retrieved documents.

```Java
import jakarta.inject.Inject;
import dev.langchain4j.data.document.DocumentLoader;
import dev.langchain4j.data.document.FileSystemDocumentLoader;
import dev.langchain4j.data.embedding.DocumentTransformer;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.retriever.Retriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.data.document.splitter.DocumentSplitter;
import dev.langchain4j.data.document.splitter.ParagraphSplitter;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.InMemoryEmbeddingStore;
import dev.langchain4j.model.output.OutputParser;
import dev.langchain4j.model.output.OutputParsers;

import java.nio.file.Paths;

public class RagService {

    @Inject
    ChatLanguageModel chatModel;

    @Inject
    EmbeddingModel embeddingModel;

    private Retriever<TextSegment> retriever;

    public void setupRAG() {
        // Load documents from file system
        DocumentLoader documentLoader = new FileSystemDocumentLoader(Paths.get("src/main/resources/documents"));
        List<Document> documents = documentLoader.load();

        // Split documents into segments
        DocumentSplitter splitter = new ParagraphSplitter();
        List<TextSegment> textSegments = splitter.split(documents);

        // Create an embedding store and add segments
        EmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();
        embeddingStore.addAll(textSegments, embeddingModel.embedAll(textSegments));

        // Create a retriever
        this.retriever = new EmbeddingStoreRetriever<>(embeddingStore, embeddingModel);
    }

    public String answerQuestion(String question) {
        // Define a RAG chain
        RAGChain<TextSegment> ragChain = RAGChain.builder()
                .chatLanguageModel(chatModel)
                .retriever(retriever)
                .promptTemplate("Answer the following question based on the provided context:\n\n{context}\n\nQuestion: {question}")
                .outputParser(OutputParsers.STRING_OUTPUT_PARSER)
                .build();

        return ragChain.execute(question);
    }
}
```

--------------------------------

### Langchain4j Tool Usage Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates how to integrate tools with Langchain4j in Quarkus. It shows how to define a tool and enable the language model to use it for specific tasks.

```Java
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.inject.Inject;

public class ToolService {

    @Inject
    private ChatLanguageModel chatLanguageModel;

    public static class Calculator {
        @Tool("A simple calculator. Input should be a mathematical expression.")
        public double calculate(String expression) {
            // Implement calculation logic here
            return 0.0;
        }
    }

    public String useTool(String question) {
        return chatLanguageModel.generate(
                question,
                new Calculator()
        );
    }
}
```

--------------------------------

### Langchain4j Core Functionality

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates core functionalities of Langchain4j within the Quarkus framework. It includes examples of model integration, prompt engineering, and response handling.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.input.PromptTemplate;
import jakarta.inject.Inject;

public class ChatService {

    @Inject
    private ChatLanguageModel chatLanguageModel;

    public String sendMessage(String message) {
        PromptTemplate promptTemplate = PromptTemplate.builder()
                .template("User: {{user}}")
                .build();
        String formattedPrompt = promptTemplate.apply(Map.of("user", message));
        return chatLanguageModel.generate(formattedPrompt);
    }
}
```

--------------------------------

### Scorer Evaluation Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

Provides a comprehensive example of using the Scorer to evaluate an AI service against samples using a SemanticSimilarityStrategy and asserting the score.

```java
@Inject CustomerSupportAssistant assistant; // The AI Service to test

 @Test
 void testAiService(@ScorerConfiguration(concurrency = 5) Scorer scorer, // The scorer instance, with concurrency set to 5
                   @SampleLocation("src/test/resources/samples.yaml") Samples<String> samples) { // The samples loaded from a YAML file

    // Define the function that will be evaluated
    // The parameters comes from the sample
    // The output of this function will be compared to the expected output in the samples
    Function<Parameters, String> function = parameters -> {
        return assistant.chat(parameters.get(0));
    };

    EvaluationReport report = scorer.evaluate(samples, function,
            new SemanticSimilarityStrategy(0.8)); // The evaluation strategy
    assertThat(report.score()).isGreaterThanOrEqualTo(70); // Assert the score
}
```

--------------------------------

### Comparison of Prompting Techniques (Zero-Shot, One-Shot, Few-Shot)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Compares Zero-Shot, One-Shot, and Few-Shot prompting techniques. It outlines the description and ideal use cases for each method, helping developers choose the most effective approach based on task complexity and desired output consistency.

```Markdown
[cols="1,3,3", options="header"]
|===
| Technique
| Description
| When to Use


| Zero-Shot
| The model performs a task with only an instruction, no examples provided.
a|
- The task is well-known or common.
- You want to minimize prompt length.
- You want fast results with minimal context setup.

| One-Shot
| A single example is included in the prompt to demonstrate the expected format or behavior.
a|
- The task is slightly ambiguous without an example.
- There’s limited room for prompt content.
- You want to guide the model while keeping it concise.

| Few-Shot
| Multiple examples (typically 3–5) are provided to illustrate the expected pattern or behavior.
a|
* The task is complex or has edge cases.
* Output requires a specific structure or tone.
* You need more consistency in responses.
|===
```

--------------------------------

### Implementing a ToolProviderSupplier

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

An example implementation of a `ToolProviderSupplier` that injects and returns a custom `ToolProvider`.

```java
@ApplicationScoped
public class MyToolProviderSupplier implements Supplier<ToolProvider> {
    @Inject MyCustomToolProvider provider;

    public ToolProvider get() {
        return provider;
    }
}
```

--------------------------------

### Set OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/sql-chatbot/README.md

Sets the OpenAI API key as an environment variable, which is a prerequisite for running the example chatbot.

```Shell
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### Run Quarkus in Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem/README.md

Commands to run the Quarkus application in development mode. An optional flag enables observability.

```Shell
mvn quarkus:dev
```

```Shell
mvn quarkus:dev -Dobservability
```

--------------------------------

### Langchain4j Integration with Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the integration of Langchain4j with Quarkus, providing code examples for setting up and using the library within a Quarkus application. It covers common patterns and configurations.

```Java
This is a placeholder for actual Java code examples related to Quarkus Langchain4j integration. The provided input was primarily base64 encoded data and did not contain directly usable Java code snippets.
```

--------------------------------

### Document Ingestion with Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

This Java code demonstrates how to ingest a document into an embedding store using Quarkus and Langchain4j. It reads a markdown file, creates a Document object, and uses an EmbeddingStoreIngestor to split and embed the document content.

```java
package org.acme;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import io.quarkus.runtime.Startup;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.nio.file.Files;
import java.nio.file.Path;

import static dev.langchain4j.data.document.splitter.DocumentSplitters.recursive;

@Singleton
@Startup
public class DocumentLoader {

    @Inject
    EmbeddingStore<TextSegment> store;

    @Inject
    EmbeddingModel embeddingModel;

    @PostConstruct
    void loadDocument() throws Exception {
        var content = Files
            .readString(Path.of("docs/quarkus-overview.md"));

        var doc = Document.document(content);
        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor
            .builder()
                .embeddingStore(store)
                .embeddingModel(embeddingModel)
                .documentSplitter(recursive(500, 0))
                .build();
        ingestor.ingest(doc);
    }

}
```

--------------------------------

### Langchain4j Integration with Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the integration of Langchain4j with Quarkus, providing code examples for setting up and using various Langchain4j components within a Quarkus application. It covers dependency injection, configuration, and common patterns for building AI-powered applications with Quarkus.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/chat")
public class ChatResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @GET
    public String chat() {
        return chatLanguageModel.generate("Hello, how are you?");
    }
}
```

--------------------------------

### Chatbot Interaction via Curl

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/react-chatbot/README.md

Examples of sending POST requests to the chatbot's API endpoint using curl. Demonstrates sending simple text prompts and more complex queries requiring context.

```bash
curl -X POST http://localhost:8080/react/ \
  -H "Content-Type: application/json" \
  -d 'Who is the current pope?'
```

```bash
curl -X POST http://localhost:8080/react/ \
  -H "Content-Type: application/json" \
  -d 'What did the critic mean about Expedition 33? Tell me what PC Gamer and IGN magazines think.'
```

--------------------------------

### Document Retrieval with Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-rag.adoc

This Java code defines a DocumentRetriever class that implements the RetrievalAugmentor interface. It configures an EmbeddingStoreContentRetriever to fetch relevant text segments from an embedding store based on a given query, using an EmbeddingModel.

```java
package org.acme;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.AugmentationRequest;
import dev.langchain4j.rag.AugmentationResult;
import dev.langchain4j.rag.DefaultRetrievalAugmentor;
import dev.langchain4j.rag.RetrievalAugmentor;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DocumentRetriever implements RetrievalAugmentor {

    private final RetrievalAugmentor augmentor;

    DocumentRetriever(EmbeddingStore store, EmbeddingModel model) {
        EmbeddingStoreContentRetriever contentRetriever = EmbeddingStoreContentRetriever.builder()
                .embeddingModel(model)
                .embeddingStore(store)
                .maxResults(3)
                .build();
        augmentor = DefaultRetrievalAugmentor
                .builder()
                .contentRetriever(contentRetriever)
                .build();
    }

    @Override
    public AugmentationResult augment(AugmentationRequest augmentationRequest) {
        return augmentor.augment(augmentationRequest);
    }

}
```

--------------------------------

### Step-Back Prompting for Summarization with Context Enrichment

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Provides an example of step-back prompting, involving two AI services: `BackgroundService` to extract key themes and `SummaryService` to generate a summary enriched with these themes. The main application orchestrates these calls to first understand the context and then produce a more informed summary.

```java
@QuarkusMain
public class StepBackMain implements QuarkusApplication {
    @Inject
    BackgroundService background;

    @Inject
    SummaryService summarizer;

    @Override
    public int run(String... args) throws IOException {
        var text = Files.readString(Path.of("<some article file>"));

        // Step 1: Ask for key themes
        var context = background.extractThemes(text);

        // Step 2: Generate the summary using the extracted context
        var summary = summarizer.summarize(text, context);

        System.out.println("== Summary ==");
        System.out.println(summary);

        return 0;
    }

    @RegisterAiService
    @ApplicationScoped
    interface BackgroundService {

        @UserMessage("""
            Read the following article and list the 5 most important themes discussed.

            ---
            {input}
            ---
        ")
        String extractThemes(String input);
    }

    @RegisterAiService
    @ApplicationScoped
    interface SummaryService {

        @SystemMessage("""
        You are a professional summarizer. Use the given context to enrich the summary output.
        ")
        @UserMessage("""
            Article:
            ---
            {input}
            ---

            Context (Themes): {context}

            Write a concise, well-structured summary of the article above, integrating the key themes provided in the context.
        ")
        String summarize(String input, String context);
    }
}
```

--------------------------------

### Langchain4j Core Functionality

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates core functionalities of the Langchain4j library within the Quarkus framework. It includes examples of model interaction, prompt engineering, and response handling.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.input.PromptTemplate;
import jakarta.inject.Inject;

public class ChatService {

    @Inject
    ChatLanguageModel chatModel;

    public String generateResponse(String userInput) {
        PromptTemplate promptTemplate = PromptTemplate.builder()
                .create("User: {{user}}
AI:");
        String prompt = promptTemplate.format(Map.of("user", userInput));
        return chatModel.generate(prompt);
    }
}
```

```Kotlin
import dev.langchain4j.model.chat.ChatLanguageModel
import dev.langchain4j.model.input.PromptTemplate
import jakarta.inject.Inject

class ChatService @Inject constructor(private val chatModel: ChatLanguageModel) {

    fun generateResponse(userInput: String): String {
        val promptTemplate = PromptTemplate.builder()
                .create("User: {{user}}\nAI:")
        val prompt = promptTemplate.format(mapOf("user" to userInput))
        return chatModel.generate(prompt)
    }
}
```

--------------------------------

### Example Chat Interaction with Semantic Compression

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-semantic-compression.adoc

Demonstrates a sequence of chat requests and how semantic compression is applied to manage the conversation history. The example shows the evolution of the chat log, including system messages, user inputs, assistant responses, and the summarized context after the history exceeds a configured threshold.

```curl
curl -X POST http://localhost:8080/chat \
     -H "Content-Type: text/plain" \
     -d "Thanks, I will take a taxi from the airport to the city center. How long does it take to get from Athens airport to the city center by taxi?"
```

```text
1) After the first request, the chat history contains only the system message, user message and the response from the assistant:

* *System:* You are a police and helpful assistant.
* *User:* Hello, my name is Bob. I would like to discuss plan a trip to Athens, Greece.
* *Assistant:* Hello, Bob! I'd be happy to help you plan your trip to Athens, Greece. What specific information or aspects would you like to discuss? For example, are you looking for travel tips, places to visit, accommodation suggestions, or something else?

2) After the second request, the chat history contains the system message, 2 user messages and the two responses from the assistant:

* *System:* You are a police and helpful assistant.
* *User:* Hello, my name is Bob. I would like to discuss plan a trip to Athens, Greece.
* *Assistant:* Hello, Bob! I'd be happy to help you plan your trip to Athens, Greece. What specific information or aspects would you like to discuss? For example, are you looking for travel tips, places to visit, accommodation suggestions, or something else?
* *User:* Thanks, let's look at transportation options. What are the available flights from Lyon to Athens?
* *Assistant:* To find the most accurate and up-to-date information about available flights from Lyon to Athens, I recommend checking popular travel websites or airline booking platforms. However, I can provide you with general information! ...

We are now at the point where the chat history exceeds the configured threshold, so the next request will trigger semantic compression.

3) After the third request, the chat history is summarized:

* *System:* You are a police and helpful assistant.

    Context: The following is a summary of the previous conversation:
    Bob is seeking assistance in planning his trip to Athens, Greece, starting with transportation options. He inquired about available flights from Lyon to Athens, and the assistant advised him to check travel websites, providing general information on airlines, flight duration, frequency, booking tips, and airport transfers. Clement found a specific flight on Air France for August 15th and asked about transportation options from the Athens airport to the city center.

* *Assistant:* Great choice! Air France is a reliable airline, and it seems like you’ve found a convenient flight. Once you arrive in Athens, there are several transportation options to get to the city center from Athens International Airport (Eleftherios Venizelos) ...

So our chat history now contains the system message with the summary, and the Assistant's response to the last user question.

4) After the fourth request, the chat history is still summarized, and the summary is used in the next request:

* *System:* You are a police and helpful assistant.

    Context: The following is a summary of the previous conversation:
    ...

* *Assistant:* Great choice! Air France is a reliable airline, and it seems like you’ve found a convenient flight. Once you arrive in Athens, there are several transportation options to get to the city center from Athens International Airport (Eleftherios Venizelos) ...

* *User:* Thanks, I will take a taxi from the airport to the city center. How long does it take to get from Athens airport to the city center by taxi?

* *Assistant:* Taking a taxi from Athens International Airport to the city center typically takes about 30 to 40 minutes, depending on traffic conditions. During peak hours, such as mornings and late afternoons, it may take a bit longer due to congestion. Be sure to communicate your destination clearly to the driver. Safe travels! If you have any more questions, feel free to ask.

This sequence demonstrates how semantic compression allows the conversation to continue without losing context, even as the chat history grows.

== Conclusion

By integrating semantic compression via a custom `ChatMemoryStore`, you preserve key context, avoid token-limit errors, and optimize costs and latency for long-running dialogs.

WARNING: Semantic compression only applies to textual chat memories and should not be used for vision or other non-text data.
```

--------------------------------

### Compile and Run CLI Translator

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/cli-translator/README.md

Compile the Quarkus project and run the CLI translator application. The application defaults to translating to English.

```bash
mvn package
java -jar target/quarkus-app/quarkus-run.jar
```

--------------------------------

### Sentiment Classification with Few-Shot Prompting

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Demonstrates how to use few-shot prompting with Quarkus LangChain4j to classify sentiment. The `SentimentClassifier` interface uses a `@UserMessage` annotation with examples to guide the AI model to output one of three predefined sentiments: POSITIVE, NEUTRAL, or NEGATIVE.

```Java
public enum Sentiment {
    POSITIVE, NEUTRAL, NEGATIVE
}

@RegisterAiService
public interface SentimentClassifier {

    @UserMessage("""
        Classify the sentiment of each movie review using one of the following categories:
        POSITIVE, NEUTRAL, or NEGATIVE.

        Here are a few examples:

        - \"I love this product.\" - POSITIVE
        - \"Not bad, but could be better.\" - NEUTRAL
        - \"I'm thoroughly disappointed.\" - NEGATIVE

        Review:
        {review}

        Sentiment:
        """)
    Sentiment classify(String review);
}
```

--------------------------------

### Scorer Parameter Injection Test Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

An example of writing tests using the Scorer with parameter injection. It shows how to inject the scorer and samples directly into the test method.

```java
@ExtendWith(ScorerExtension.class)
public class ScorerParameterInjectionTest {

    // ....

    @Test
    void evaluateWithInjectedScorer(
        @ScorerConfiguration(concurrency = 2) Scorer scorer,
        @SampleLocation("test-samples.yaml") Samples<String> samples
    ) {
        // Use an evaluation strategy
        EvaluationStrategy<String> strategy = new AiJudgeStrategy(myChatLanguageModel);

        // Evaluate samples
        EvaluationReport report = scorer.evaluate(samples, parameters -> {
            // Replace with your function under test
            return "actualOutput";
        }, strategy);

        // Assert results
        assertThat(report.evaluations()).isNotEmpty();
        assertThat(report.score()).isGreaterThan(50.0);
    }
}
```

--------------------------------

### Weaviate Embedding Store Usage Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-weaviate.adoc

An example demonstrating how to use the Weaviate embedding store within a Quarkus LangChain4j application for ingesting documents and performing similarity queries.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/IngestorExampleWithWeaviate.java[]
```

--------------------------------

### Set OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/cli-translator/README.md

Export your OpenAI API key as an environment variable to authenticate with the OpenAI service.

```bash
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### Java Usage Example: Ingestor with Milvus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-milvus-store.adoc

Example demonstrating how to use Milvus as an embedding store in Quarkus LangChain4j for ingesting and retrieving vectorized content.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/IngestorExampleWithMilvus.java[]
```

--------------------------------

### RESTEasy Reactive RESTful Web Services

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Information on setting up RESTful web services using RESTEasy Reactive in Quarkus. It specifies the base path for resources and links to the relevant guide for further details.

```text
RESTEasy Reactive
› @Path: [/hello]
› [Related guide](https://quarkus.io/guides/getting-started-reactive#reactive-jax-rs-resources)
```

--------------------------------

### Set OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-sql-chatbot/README.md

This command sets the OpenAI API key as an environment variable, which is required for the chatbot to function.

```Shell
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### Quarkus Langchain4j watsonx Chat Mode Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/watsonx-chat-model.adoc

Example of a Java interface using Quarkus's `@RegisterAiService` for chat interactions with watsonx.ai models, including system and user messages.

```java
@RegisterAiService
public interface AiService {
    @SystemMessage("You are a helpful assistant")
    String chat(@MemoryId String id, @UserMessage String message);
}
```

--------------------------------

### Custom Content Injector Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-query.adoc

Demonstrates creating a custom content injector for RetrievalAugmentor. This example uses specific PgVectorEmbeddingStore and BgeSmallEnQuantizedEmbeddingModel, and defines a custom logic to format the injected content into the user prompt.

```java
@Produces
@ApplicationScoped
// If you have multiple stores and embedding models, you can inject specific types:
public RetrievalAugmentor create(
        PgVectorEmbeddingStore store,
        BgeSmallEnQuantizedEmbeddingModel model) {

    EmbeddingStoreContentRetriever retriever =  EmbeddingStoreContentRetriever.builder()
        .embeddingModel(model)
        .embeddingStore(store)
        .maxResults(3)
        .build();

    return DefaultRetrievalAugmentor.builder()
        .contentRetriever(retriever)
        .contentInjector((contentList, userMessage) -> {
            StringBuffer prompt = new StringBuffer(userMessage.singleText());
            prompt.append("\nPlease, only use the following information:\n");
            contentList.forEach(content -> prompt.append("- ").append(content.textSegment().text()).append("\n"));
            return new UserMessage(prompt.toString());
        })
        .build();
}

```

--------------------------------

### Langchain4j Integration with Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates the basic setup and usage of Langchain4j within a Quarkus application. It covers dependency injection and common patterns for interacting with language models.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/ai")
public class AiResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @GET
    @Path("/hello")
    public String hello() {
        return chatLanguageModel.generate("Hello!");
    }
}
```

--------------------------------

### Langchain4j RAG Chain Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet provides an example of a Retrieval Augmented Generation (RAG) chain using Langchain4j in Quarkus. It demonstrates how to combine a retriever with a language model to answer questions based on provided documents.

```Java
import dev.langchain4j.chain.RAGChain;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentSplitter;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.retriever.Retriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import jakarta.inject.Inject;

import java.util.List;

public class RagChainService {

    @Inject
    private ChatLanguageModel chatLanguageModel;

    @Inject
    private EmbeddingModel embeddingModel;

    @Inject
    private EmbeddingStore<TextSegment> embeddingStore;

    public String askQuestion(String question) {
        // Load and split documents (example)
        Document document = DocumentLoader.fromUrl("http://example.com/document.txt");
        DocumentSplitter splitter = DocumentSplitter.builder().build();
        List<TextSegment> textSegments = splitter.split(document);

        // Embed and store segments
        textSegments.forEach(segment -> {
            Embedding embedding = embeddingModel.embed(segment.text());
            embeddingStore.add(segment, embedding);
        });

        // Create retriever
        Retriever<TextSegment> retriever = EmbeddingStoreRetriever.from(embeddingStore);

        // Create RAG chain
        RAGChain ragChain = RAGChain.builder()
                .chatLanguageModel(chatLanguageModel)
                .retriever(retriever)
                .build();

        return ragChain.execute(question);
    }
}
```

--------------------------------

### Switch to Ollama Dependency

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem/README.md

XML dependency configuration to switch the Langchain4j integration from OpenAI to Ollama. This involves replacing the openai artifact with the ollama artifact in the Maven pom.xml.

```XML
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-ollama</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

--------------------------------

### Configure OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-summarization.adoc

Configures the OpenAI API key in the application.properties file.

```properties
quarkus.langchain4j.openai.api-key=sk-...
```

--------------------------------

### Set AI Gemini API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-cmd-client-server/README.md

Exports the AI Gemini API key as an environment variable. This is required for the AI Gemini integration in the sample.

```shell
export AI_GEMINI_API_KEY=your_ai_gemini_api_key
```

--------------------------------

### Langchain4j API Documentation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Documentation for key Langchain4j components and their usage within the Quarkus context. This includes details on models, prompts, and chains.

```APIDOC
ChatLanguageModel:
  generate(prompt: String): String
    Generates a response from the chat model based on the provided prompt.

PromptTemplate:
  create(template: String): PromptTemplate
    Creates a prompt template from a given string template.

Chain:
  from(steps: List<Object>): Chain
    Creates a chain from a list of steps (e.g., LLM, prompt template).
```

--------------------------------

### Switch to Ollama Provider

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/image-to-plantuml/README.md

To use Ollama as the model provider, replace the `quarkus-langchain4j-openai` dependency with `quarkus-langchain4j-ollama` in your Maven project's `pom.xml`.

```xml
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-openai</artifactId>
    <version>${quarkus-langchain4j.version}</version>
</dependency>
```

```xml
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-ollama</artifactId>
    <version>${quarkus-langchain4j.version}</version>
</dependency>
```

--------------------------------

### Protobuf Schema for Embeddings

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-infinispan-store.adoc

Example Protobuf schema automatically registered by the Infinispan extension for indexing embedding vectors.

```protobuf
/**
 * @Indexed
 */
message LangchainItem384 {

   /**
    * @Keyword
    */
   optional string id = 1;

   /**
    * @Vector(dimension=384, similarity=COSINE)
    */
   repeated float floatVector = 2;

   optional string text = 3;

   repeated string metadataKeys = 4;

   repeated string metadataValues = 5;
}
```

--------------------------------

### Secure WebSocket Connection

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-sql-chatbot/README.md

The chatbot communicates over a secure WebSocket connection using the wss scheme. An example of a secure WebSocket URL with a ticket for authentication is provided.

```URL
wss://localhost/chatbot?ticket=random_ticket_value
```

--------------------------------

### Running the Quarkus Application

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-image.adoc

Provides the command to run the Quarkus application in development mode. This command compiles and starts the application, allowing for testing of the image text extraction functionality.

```shell
./mvnw quarkus:dev
```

--------------------------------

### SourceAugmenter Example Implementation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/response-augmenter.adoc

An example implementation of `AiResponseAugmenter` that augments a String response by appending the names of source files used in the generation process, based on similarity filtering.

```java
@ApplicationScoped
public class SourceAugmenter implements AiResponseAugmenter<String> {

    @Inject
    EmbeddingModel embeddingModel;

    record SourceEmbedding(TextSegment textSegment, String file, Embedding embedding) {}

    @Override
    public String augment(String response, ResponseAugmenterParams params) {
        // Only add sources that are similar to the computed response

        var embeddingOfTheResponse = embeddingModel.embed(response).content();

        // You can also:
        // - Ignore segments not similar enough
        // - Remove duplicates
        // - Append the sources to the response


        List<SourceEmbedding> sources = params.augmentationResult()
            .contents().stream().map(c -> {
                var embedding = embeddingModel.embed(c.textSegment().text()).content();
                // Extract the "source" of the content from the metadata:
                return new SourceEmbedding(c.textSegment(),
                    c.textSegment().metadata().getString("file"), embedding);
            }).toList();

        // Ignore segments not similar enough
        Set<SourceEmbedding> filtered = filter(embeddingOfTheResponse, sources);

        // Remove duplicates
        Set<String> names = new LinkedHashSet<>();
        for (var source : filtered) {
            names.add(source.file());
        }

        // Append the sources to the response
        return response + " (Sources: "
                + String.join(", ", names) + ")";
    }
}
```

--------------------------------

### Scorer Field Injection Test Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

An example of writing tests using the Scorer with field injection. It demonstrates how to configure the scorer, define samples, and use an evaluation strategy.

```java
@ExtendWith(ScorerExtension.class)
public class ScorerFieldInjectionTest {

    @ScorerConfiguration(concurrency = 4)
    private Scorer scorer;

    @Test
    void evaluateSamples() {
        // Define test samples
        Samples<String> samples = new Samples<>(
                EvaluationSample.<String>builder().withName("Sample1").withParameter("p1").withExpectedOutput("expected1").build(),
                EvaluationSample.<String>builder().withName("Sample2").withParameter("p2").withExpectedOutput("expected2").build()
        );

        // Define evaluation strategies
        EvaluationStrategy<String> strategy = new SemanticSimilarityStrategy(0.85);

        // Evaluate samples
        EvaluationReport report = scorer.evaluate(samples, parameters -> {
            // Replace with your function under test
            return "actualOutput";
        }, strategy);

        // Assert results
        assertThat(report.score()).isGreaterThan(50.0);
    }
}
```

--------------------------------

### CustomerExtractionOutputGuardrail Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guardrails.adoc

An example implementation of an OutputGuardrail that extends AbstractJsonExtractorOutputGuardrail to specifically handle the extraction and sanitization of customer data from LLM responses, ensuring the output conforms to the Customer class structure.

```Java
@ApplicationScoped
public class CustomerExtractionOutputGuardrail extends AbstractJsonExtractorOutputGuardrail {

    @Override
    protected Class<?> getOutputClass() {
        return Customer.class;
    }
}
```

--------------------------------

### Configure OpenAI Base URL

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem/README.md

Configuration property to set a custom base URL for OpenAI compatible serving infrastructure. The API key is often not needed when using a custom base URL.

```Properties
quarkus.langchain4j.openai.base-url=http://yourerver
```

--------------------------------

### AI Gemini API Key Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-sse-client-server/README.md

Configuration property for setting the AI Gemini API key within Quarkus applications.

```properties
quarkus.langchain4j.ai.gemini.api-key=${ai_gemini_api_key}
```

--------------------------------

### Switch to Ollama Provider

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem-kotlin/README.md

Instructions to switch the AI model provider from OpenAI to Ollama by modifying project dependencies. This involves replacing the quarkus-langchain4j-openai artifact with quarkus-langchain4j-ollama in the project's build file.

```XML
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-openai</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

```XML
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-ollama</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

--------------------------------

### Configuring Named Chat Models

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/ai-services.adoc

Provides examples of Quarkus properties to configure named chat models, specifying the provider for each model (e.g., OpenAI, HuggingFace).

```properties
# ensure that the model with the name 'm1', is provided by OpenAI
quarkus.langchain4j.m1.chat-model.provider=openai
# ensure that the model with the name 'm2', is provided by HuggingFace
quarkus.langchain4j.m2.chat-model.provider=huggingface
# ensure embedding model with the name 'm3', is provided by OpenAI again
quarkus.langchain4j.m3.chat-model.provider=openai
```

--------------------------------

### Replace OpenAI Dependency with Ollama

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/review-triage/README.md

To use Ollama as the model provider, replace the quarkus-langchain4j-openai dependency with quarkus-langchain4j-ollama in your Maven project's pom.xml.

```xml
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-openai</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

```xml
<dependency>
            <groupId>io.quarkiverse.langchain4j</groupId>
            <artifactId>quarkus-langchain4j-ollama</artifactId>
            <version>${quarkus-langchain4j.version}</version>
        </dependency>
```

--------------------------------

### Testing WebSocket Endpoint with wscat

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-streamed-responses.adoc

Instructions to install and use `wscat` to test the WebSocket endpoint for streamed responses.

```bash
npm install -g wscat

wscat -c ws://localhost:8080/ws/stream
> Why is swimming pool water blue?
```

--------------------------------

### Movie Data Source

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-sql-chatbot/README.md

The movie data used to populate the PostgreSQL database is sourced from a CSV file. This file contains basic metadata for movies.

```File Path
src/main/resources/data/movies.csv
```

--------------------------------

### Run CLI Translator with Target Language

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/cli-translator/README.md

Run the CLI translator and specify a target language using the -l flag. If not specified, it defaults to English.

```bash
java -jar target/quarkus-app/quarkus-run.jar -l <target-language>
```

--------------------------------

### Agentic Workflows with Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Provides examples of building agentic workflows using Langchain4j in Quarkus. This includes defining tools, creating agents, and orchestrating complex tasks that involve multiple steps and tool usage.

```Java
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.Agent;
import dev.langchain4j.agent.Agents;
import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/agent")
public class AgentResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    // Define a simple tool
    public static class Calculator {
        @Tool("A simple calculator")
        public int add(int a, int b) {
            return a + b;
        }
    }

    @GET
    public String runAgent() {
        Agent agent = Agents.builder()
                .chatLanguageModel(chatLanguageModel)
                .tools(new Calculator())
                .build();

        return agent.execute("What is 2 + 2?");
    }
}
```

--------------------------------

### Neo4j Metadata Filtering Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-neo4j.adoc

Example Cypher query demonstrating how to filter documents based on metadata properties like 'author' and 'year' in addition to vector similarity.

```cypher
MATCH (d:Document)
WHERE d.author = 'Alice' AND d.year = 2023
RETURN ...
```

--------------------------------

### Configure OpenAI Serving Infrastructure

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag/README.md

Configuration property to set the base URL for compatible OpenAI serving infrastructure. The API key is often not needed when using a custom base URL.

```properties
quarkus.langchain4j.openai.base-url=http://yourerver
```

--------------------------------

### Run Quarkus Langchain4j Demo

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-fraud-detection/README.md

Command to run the Quarkus Langchain4j demo using Maven. It includes parameters for setting the user's name and email.

```shell
mvn quarkus:dev -Dname="Firstname Familyname" -Demail=someuser@gmail.com
```

--------------------------------

### Run Quarkus Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-sql-chatbot/README.md

This command runs the Quarkus application in development mode, allowing for live reloading and easier debugging. It also accepts parameters for the user's name and email.

```Shell
mvn quarkus:dev -Dname="Firstname Familyname" -Demail=someuser@gmail.com
```

--------------------------------

### Langchain4j Quarkus Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the integration of Langchain4j with Quarkus, covering setup, configuration, and basic usage patterns. It highlights how to leverage Quarkus's features for building AI applications.

```Java
import dev.langchain4j.quarkus.runtime.Langchain4jRecorder;
import io.quarkus.arc.deployment.AdditionalBeanBuildItem;
import io.quarkus.deployment.annotations.BuildProducer;
import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.annotations.Record;

public class Langchain4jProcessor {

    @BuildStep
    @Record
    public void build(Langchain4jRecorder recorder,
            BuildProducer<AdditionalBeanBuildItem> additionalBeans) {
        // Register beans for Langchain4j components
        additionalBeans.produce(AdditionalBeanBuildItem.unremovableOf(recorder.getChatLanguageModel()));
        additionalBeans.produce(AdditionalBeanBuildItem.unremovableOf(recorder.getEmbeddingModel()));
        // ... other components
    }
}
```

--------------------------------

### Advanced Templated Prompt with Chat History

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/prompt-and-template.adoc

An advanced example using Qute to rephrase a follow-up question based on conversation context, iterating through chat messages.

```java
@SystemMessage("""
    Given the following conversation and a follow-up question,
    rephrase the follow-up question to be a standalone question.

    Context:
    {#for m in chatMessages}
        {#if m.type.name() == \"USER\"}
            User: {m.text()}
        {/if}
        {#if m.type.name() == \"AI\"}
            Assistant: {m.text()}
        {/if}
    {/for}
""")
public String rephrase(List<ChatMessage> chatMessages, @UserMessage String question);
```

--------------------------------

### TravelPlanner: Register AI Service with Tools

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-function-calling.adoc

This Java interface defines an AI service `TravelPlanner` using Quarkus LangChain4j. It's annotated with `@RegisterAiService` and `@ApplicationScoped`. The `@SystemMessage` provides instructions to the LLM, and `@UserMessage` defines the user prompt. The `@ToolBox` annotation links this service to the `TripTools` class, enabling the LLM to use the defined tools.

```Java
package me.escoffier.quarkus.ai;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.SystemMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.ToolBox;
import jakarta.enterprise.context.ApplicationScoped;

@RegisterAiService
@ApplicationScoped
@SystemMessage("""
    You are a smart travel planner. Your job is to help users plan their trips.
    You may call available tools to determine the weather and propose activities.
    Always reflect on tool results before giving a final answer.
""")
public interface TravelPlanner {

    @UserMessage("I want to go to {destination}. What should I do?")
    @ToolBox(TripTools.class)
    String plan(String destination);
}
```

--------------------------------

### Importing Web Components

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag-kotlin/src/main/resources/META-INF/resources/index.html

Imports necessary JavaScript web components for the demo, including a title component, a chat component, and a chatbot component.

```HTML
import 'components/demo-title.js';
import 'components/demo-chat.js';
import 'wc-chatbot';
```

--------------------------------

### Watsonx Length Penalty Start Index

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Defines the number of generated tokens after which the length penalty should take effect.

```APIDOC
quarkus.langchain4j.watsonx."model-name".generation-model.length-penalty.start-index

A number of generated tokens after which this should take effect.

*Possible values:* `≥ 0`
```

--------------------------------

### Quarkus Langchain4j MCP Client Configuration Properties

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-mcp_quarkus.langchain4j.adoc

Configuration properties for the Quarkus Langchain4j MCP client, covering various aspects of client setup and behavior.

```APIDOC
quarkus.langchain4j.mcp."client-name".url
  The URL of the SSE endpoint. This only applies to MCP clients using the HTTP transport.
  Type: string

quarkus.langchain4j.mcp."client-name".command
  The command to execute to spawn the MCP server process. This only applies to MCP clients using the STDIO transport.
  Type: list of string

quarkus.langchain4j.mcp."client-name".environment."env-var"
  Environment variables for the spawned MCP server process. This only applies to MCP clients using the STDIO transport.
  Type: Map<String,String>

quarkus.langchain4j.mcp."client-name".log-requests
  Whether to log requests.
  Type: boolean
  Default: false

quarkus.langchain4j.mcp."client-name".log-responses
  Whether to log responses.
  Type: boolean
  Default: false

quarkus.langchain4j.mcp."client-name".tool-execution-timeout
  Timeout for tool executions performed by the MCP client.
  Type: Duration
```

--------------------------------

### Quarkus Application Structure and Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Details the file structure and configuration locations for a Quarkus application. This includes the main application code, static assets, and the application properties file.

```text
App configuration: src/main/resources/application.properties
Static assets: src/main/resources/META-INF/resources/
Code: src/main/java
```

--------------------------------

### Translate File using CLI Translator

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/cli-translator/README.md

Translate the content of a text file by providing its path as a command-line argument to the compiled Quarkus application.

```bash
mvn package
java -jar target/quarkus-app/quarkus-run.jar examples/french.txt
```

--------------------------------

### Custom Evaluation Strategy Implementation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

An example of implementing a custom evaluation strategy by extending the EvaluationStrategy interface.

```java
import io.quarkiverse.langchain4j.testing.scorer.*;

public class MyCustomStrategy implements EvaluationStrategy<String> {

    @Override
    public boolean evaluate(EvaluationSample<String> sample, String output) {
        // Custom evaluation logic
        return output.equalsIgnoreCase(sample.expectedOutput());
    }
}
```

--------------------------------

### Basic RetrievalAugmentor Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-query.adoc

Configures a basic RetrievalAugmentor using an EmbeddingStoreContentRetriever. It fetches relevant content based on the user query and injects it into the prompt. Dependencies include an EmbeddingStore and an EmbeddingModel.

```java
@ApplicationScoped
public class RetrievalAugmentorExample implements Supplier<RetrievalAugmentor> {

    private final RetrievalAugmentor augmentor;

    RetrievalAugmentorExample(EmbeddingStore store, EmbeddingModel model) {
        // Configure the content retriever, responsible for fetching relevant content based on the user query
        var contentRetriever = EmbeddingStoreContentRetriever.builder()
          .embeddingModel(model)
          .embeddingStore(store)
          .maxResults(3)
          .build();

        // Create the RetrievalAugmentor that combines the retriever and a default content injector
        augmentor = DefaultRetrievalAugmentor
            .builder()
            .contentRetriever(contentRetriever)
            .build();
    }

    @Override
    public RetrievalAugmentor get() {
      return augmentor;
    }

}
```

--------------------------------

### Testing Compression with Curl

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-semantic-compression.adoc

Examples of using curl to send multiple requests with chat history to the /chat endpoint to test compression.

```bash
# User Message A
curl -X POST http://localhost:8080/chat \
     -H "Content-Type: text/plain" \
     -d "Hello, my name is Bob. I would like to discuss planning a trip to Athens, Greece."

# User Message B
curl -X POST http://localhost:8080/chat \
     -H "Content-Type: text/plain" \
     -d "Thanks, let's look at transportation options. What are the available flights from Lyon to Athens?"

# User Message C
curl -X POST http://localhost:8080/chat \
     -H "Content-Type: text/plain" \
     -d "Ok, I found a flight from Lyon to Athens on August 15th at 10:00 AM. The flight is operated by Air France and arrives in Athens at 1:30 PM. The cost is approximately €150. Once in Athens, what are the available transportation options to get to the city center?"
```

--------------------------------

### Configure Chat and Embedding Models

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/jlama-embedding-model.adoc

Example configuration for enabling request/response logging and setting specific chat and embedding models.

```properties
quarkus.langchain4j.log-requests=true
quarkus.langchain4j.log-responses=true

quarkus.langchain4j.jlama.chat-model.model-name=tjake/granite-3.0-2b-instruct-JQ4
quarkus.langchain4j.jlama.embedding-model.model-name=intfloat/e5-small-v2
```

--------------------------------

### Quarkus Security Configuration for GitHub OAuth2

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-sse-client-server/README.md

Configuration properties for integrating Quarkus with GitHub OAuth2. This includes setting the client ID, secret, and handling potential credential submission methods.

```properties
quarkus.oidc.client-id=${github_client_id}
quarkus.oidc.credentials.secret=${github_client_secret}
```

```properties
quarkus.oidc.credentials.client-secret.method=post
quarkus.oidc.credentials.client-secret.value=${github.client.secret}
```

--------------------------------

### Watsonx Model Name Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Specifies the model name for Watsonx generation. An example model name is provided.

```APIDOC
quarkus.langchain4j.watsonx."model-name".generation-model.model-name

Represents the model name for Watsonx generation.

*Example:* `meta-llama/llama-4-maverick-17b-128e-instruct-fp8`
```

--------------------------------

### Customize Chroma Dev Services Image

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-chroma-store.adoc

This example demonstrates how to customize the Docker image used by Quarkus Dev Services for Chroma.

```properties
quarkus.langchain4j.chroma.devservices.image-name=ghcr.io/chroma-core/chroma:latest
```

--------------------------------

### Quarkus LangChain4j: Maven Dependency for all-MiniLM-L6-v2 (quantized)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/in-process-embedding.adoc

Example Maven dependency for including the quantized 'all-MiniLM-L6-v2' in-process embedding model in a Quarkus project. Replace '{langchain4j-version}' with the actual version.

```XML
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-embeddings-all-minilm-l6-v2-q</artifactId>
    <version>${langchain4j-version}</version>
</dependency>
```

--------------------------------

### Langchain4j Quarkus Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section provides an overview and examples of how to integrate Langchain4j with Quarkus. It covers common use cases and configurations for leveraging AI capabilities within Quarkus applications.

```Java
This project provides extensions for integrating Langchain4j with Quarkus.

Key features include:

*   **AI Services:** Define and use AI services within your Quarkus application.
*   **Model Integration:** Connect to various AI models (e.g., OpenAI, Hugging Face).
*   **Prompt Engineering:** Utilize templates and tools for effective prompt management.
*   **Memory Management:** Implement conversational memory for stateful interactions.
*   **Tool Usage:** Integrate external tools and functions for AI agents.

**Example Usage:**

```java
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.runtime.LangChain4jRecorder;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/ai")
public class AiResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @GET
    @Path("/hello")
    public String hello() {
        return chatLanguageModel.chat(
            response -> {
                System.out.println(response.content().text());
            },
            System.out::println,
            UserMessage.from("Hello!")
        );
    }
}
```

**Dependencies:**

Ensure you have the necessary Langchain4j dependencies added to your `pom.xml` or `build.gradle`.

```xml
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j</artifactId>
    <version>${langchain4j.version}</version>
</dependency>
```

**Configuration:**

Configure your AI model provider and settings in `application.properties`:

```properties
quarkus.langchain4j.chat-model.provider=openai
quarkus.langchain4j.chat-model.openai.api-key=${OPENAI_API_KEY}
```
```

--------------------------------

### Watsonx Length Penalty Start Index

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx.adoc

Defines the number of generated tokens after which the length penalty should take effect.

```APIDOC
quarkus.langchain4j.watsonx."model-name".generation-model.length-penalty.start-index

A number of generated tokens after which this should take effect.

*Possible values:* `≥ 0`
```

--------------------------------

### Quarkus Langchain4j API Reference

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

API documentation for Quarkus Langchain4j, detailing key classes, methods, and configurations for integrating Langchain4j with Quarkus.

```APIDOC
QuarkusLangchain4j:
  Description: Integrates the Langchain4j library with Quarkus for building LLM-powered applications.
  Key Components:
    - ChatLanguageModel: Interface for interacting with chat-based language models.
    - EmbeddingModel: Interface for generating text embeddings.
    - Retriever: Interface for retrieving relevant information from a knowledge base.
    - Memory: Interfaces for managing conversational memory.

  Configuration:
    application.properties:
      langchain4j.chat-model.openai.api-key=YOUR_API_KEY
      langchain4j.embedding-model.openai.api-key=YOUR_API_KEY
      langchain4j.retriever.max-results=3

  Usage Examples:
    Injecting ChatLanguageModel:
      @Inject
      ChatLanguageModel chatModel;

    Using a Retriever:
      @Inject
      Retriever<TextSegment> retriever;
      List<TextSegment> results = retriever.find("your query");

  Supported Models:
    - OpenAI
    - Hugging Face
    - Local Models (e.g., Ollama)

  Supported Stores:
    - In-Memory Embedding Store
    - ChromaDB
    - Pinecone

  Related Classes:
    - dev.langchain4j.quarkus.runtime.config.Langchain4jConfig
    - dev.langchain4j.quarkus.runtime.beans.ChatModelProvider
    - dev.langchain4j.quarkus.runtime.beans.EmbeddingModelProvider
    - dev.langchain4j.quarkus.runtime.beans.RetrieverProvider
```

--------------------------------

### Implement Dynamic Authorization for Ollama

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/ollama-chat-model.adoc

Java code example demonstrating how to implement the ModelAuthProvider interface for dynamic authorization with Ollama endpoints.

```java
import io.quarkiverse.langchain4j.auth.ModelAuthProvider;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MyAuthProvider implements ModelAuthProvider {

    @Override
    public String getAuthorization(Input input) {
        return "Bearer " + getTokenFromSomewhere();
    }
}
```

--------------------------------

### Web Component Imports

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/sql-chatbot/src/main/resources/META-INF/resources/index.html

Imports necessary web components for the demo, including a title component, a chat component, and a chatbot component.

```javascript
import 'components/demo-title.js';
import 'components/demo-chat.js';
import 'wc-chatbot';
```

--------------------------------

### Translate File using Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/cli-translator/README.md

Translate a file using the CLI translator while running in Quarkus Dev mode, passing the file path via quarkus.args.

```bash
mvn quarkus:dev -Dquarkus.args="examples/french.txt"
```

--------------------------------

### AI Service Definition

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/observability.adoc

Example of an AI service interface using @RegisterAiService, demonstrating how to define AI interactions with system and user messages.

```java
@RegisterAiService
public interface PoemAiService {

    @SystemMessage("You are a professional poet")
    @UserMessage("Write a poem about {topic}. The poem should be {lines} lines long")
    String writeAPoem(String topic, int lines);
}
```

--------------------------------

### Quarkus Langchain4j MCP Client Configuration Properties

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-mcp.adoc

Configuration properties for the Quarkus Langchain4j MCP client, covering various aspects of client setup and behavior.

```APIDOC
quarkus.langchain4j.mcp."client-name".url
  The URL of the SSE endpoint. This only applies to MCP clients using the HTTP transport.
  Type: string

quarkus.langchain4j.mcp."client-name".command
  The command to execute to spawn the MCP server process. This only applies to MCP clients using the STDIO transport.
  Type: list of string

quarkus.langchain4j.mcp."client-name".environment."env-var"
  Environment variables for the spawned MCP server process. This only applies to MCP clients using the STDIO transport.
  Type: Map<String,String>

quarkus.langchain4j.mcp."client-name".log-requests
  Whether to log requests.
  Type: boolean
  Default: false

quarkus.langchain4j.mcp."client-name".log-responses
  Whether to log responses.
  Type: boolean
  Default: false

quarkus.langchain4j.mcp."client-name".tool-execution-timeout
  Timeout for tool executions performed by the MCP client.
  Type: Duration
```

--------------------------------

### Watsonx Model Name Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx.adoc

Specifies the model name for Watsonx generation. An example model name is provided.

```APIDOC
quarkus.langchain4j.watsonx."model-name".generation-model.model-name

Represents the model name for Watsonx generation.

*Example:* `meta-llama/llama-4-maverick-17b-128e-instruct-fp8`
```

--------------------------------

### Decomposition Prompting for Task Splitting

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Illustrates Decomposition prompting by creating an AI service that breaks down a complex instruction into smaller steps, solves each step, and combines results.

```java
@RegisterAiService
@ApplicationScoped
@SystemMessage("""
You will receive a task. First decompose it into smaller steps. Then solve each step individually.
""")
public interface TaskDecomposer {

@UserMessage("""
Analyze this article and produce a summary and a list of 5 follow-up actions.
""")
String execute(String article);

}
```

--------------------------------

### Add OpenAI Dependency

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-summarization.adoc

Adds the Quarkus LangChain4j OpenAI dependency to the Maven project.

```xml
<dependency>
  <groupId>io.quarkiverse.langchain4j</groupId>
  <artifactId>quarkus-langchain4j-openai</artifactId>
  <version>{project-version}</version>
</dependency>
```

--------------------------------

### Java Usage Example with Pinecone

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-pinecone-store.adoc

Demonstrates how to use the Pinecone vector store in a Java application for ingesting and retrieving embedded documents within a RAG pipeline.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/IngestorExampleWithPinecone.java[]
```

--------------------------------

### Configure OpenAI Base URL

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem-kotlin/README.md

Sets a custom base URL for OpenAI compatible serving infrastructure. This is useful when not using the default OpenAI API endpoint. The API key is often not needed when a custom base URL is provided.

```APIDOC
quarkus.langchain4j.openai.base-url=http://yourerver
```

--------------------------------

### Quarkus LangChain4j: Maven Dependency for bge-small-en-v1.5

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/in-process-embedding.adoc

Example Maven dependency for including the 'bge-small-en-v1.5' in-process embedding model in a Quarkus project. Replace '{langchain4j-version}' with the actual version.

```XML
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-embeddings-bge-small-en-v15</artifactId>
    <version>${langchain4j-version}</version>
</dependency>
```

--------------------------------

### Running MCP Filesystem Server

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-tools/README.md

This snippet shows the command used to execute the MCP server for filesystem interaction. It specifies the package and version, and designates the 'playground' directory as the accessible location for the agent.

```Shell
npm exec @modelcontextprotocol/server-filesystem@0.6.2 playground
```

--------------------------------

### Quarkus Langchain4j Tool Annotations Summary

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

This table summarizes the key annotations used in Quarkus Langchain4j for function calling, explaining their purpose in marking methods as invocable by the LLM, declaring toolsets, registering globally available tools, controlling execution scheduling, and providing instructions to guide tool use.

```APIDOC
Annotation | Purpose
@Tool | Marks a method as invocable by the LLM
@ToolBox | Declares the set of tools used for a specific method
@RegisterAiService(tools = ...) | Declares globally available tools for an AI service
@Blocking, @NonBlocking, @RunOnVirtualThread | Control how tool execution is scheduled
@UserMessage, @SystemMessage | Provide instructions to guide tool use, depending on the model, the prompt should provide hints.
toolProviderSupplier | Allows dynamic tool provisioning via ToolProvider
```

--------------------------------

### Retrieve Grafana Port

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem-kotlin/README.md

A shell command to dynamically find the host port for Grafana, which is managed by Quarkus Dev Services for observability. This port is needed to access the Grafana UI.

```Shell
GRAFANA_PORT=$(docker inspect $(docker container ls -q --filter 'label=quarkus-dev-service-lgtm=quarkus') --format '{{index (index (index .NetworkSettings.Ports "3000/tcp") 0) "HostPort"}}')
echo http://localhost:$GRAFANA_PORT
```

--------------------------------

### Registering Custom OpenAI Service

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/openai-chat-model.adoc

Example of registering a custom AI service with a specific OpenAI model name using the `@RegisterAiService` annotation.

```java
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService(modelName = "some-name")
public interface MyService {
    // ...
}
```

--------------------------------

### Quarkus Langchain4j Project Information

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet provides basic project information and styling for code elements within the Quarkus Langchain4j project documentation.

```text
Project: /quarkiverse/quarkus-langchain4j
Content:
 quarkus-langchain-simple - 1.0.0-SNAPSHOT body { margin: 0; font-family: Roboto, "Helvetica Neue", Arial, sans-serif; }
code { font-family: "Courier New", monospace; color: #e83e8c; word-break: break-word; }
h1, h2, h3, h4, h5, h6 { margin-bottom: 0.5rem; font-weight: 400; line-height: 1.5; }
h1 { font-size: 2.25rem; }
h2 { font-size: 1.6rem }
h3 { font-size: 1.5rem }
h4 { font-size: 1.4rem }
h5 { font-size: 1.25rem }
h6 { font-size: 1rem }
p { padding: .15rem 0; margin: 0; line-height: 1.3rem; }
a { text-decoration: underline; color: #1259A5; }
a:hover, a:active { color: #c00; }
.grid { display: grid; grid-template-columns: repeat(12, 1fr); clear: both; }
.header-wrapper { padding: 0 13rem; background: black; }
.banner-wrapper { padding: 0 13rem; background: url(data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAACTAAAAGQCAMAAACk+i1qAAADAFBMVEUEEzQFGT8HFzwHGTwEFDcIG0AJHkkDEjIKIEsOFzkIFTYGEC4JHEYJGT4LFjwHG0MGHkcNFDMUABANFjYaARQMIk8EFzkEGDsLGkAUARQYABEJEjAIDysPH0gkABMEGUIFG0UKHEIeARQcABAJEzQMI1MJFTkhARUnAhgRHkMQGT4MARIRFjQNIEwRABINKl4ZBBkOGjwVHD4iAxkJI1EMES4dAxkWIkkrBR4YKlUrAhkMBRoeKE8TGjswBBwSLF8RHEANCiMDFj0MCB4XJU8UCSIXH0MOJ1oQCSASFjgRCiUnABMKJVgxABYRAxYQFzshL1kQAA4RDSkoByIVBx4GIEwhBR0qABQWIEYhABETH0kZBh0TEzEYARQlBB0NEjAVBhsSJE0tABQtX6UkM2EvByIbMF8RBhwXN3IVDysNFTgdBh8YCSMVFjQdJksKAxcVCycNDCcKAA8OJ1YMHkYIJlMdCSMWIksVAxgHDCU1ByMRBBkWK1oSMWgHBRsGDSgIJlsiCCMOG0IZDSgoCicICB8HEDIvCicSES4HCSI2CigiCyccMWI3ABcSJFgJIE8NDiw7CCQRHEY1AxwXEjAYJ1MhMF4pDSwuDS4eDSkeIko5BR8vFDghP3cjG0AzDCwsEDMdH0YhLFY0EDITNGwmDy8/Ax4YGDkoFDQQEzU8ABoIJ18bEC0hEi8RBh86DS5DCCUhDCwcFTQpGTtKCyomIkYeHkIqHEE8EjU+CykrKFNCETMkOGYvGT1EDS0dGDwfN2ojNmQPLmQKKmRQByYYLVwFIVceKFMjFzgRIlEiETQmJE03FDgUJ1QxHkQWGUMoEjo1GD0tVp6WADEfOW+EADA0I0wbPXwoO2wcQYGdADcmSIVLDzIoNWh/AChGABw9Fj4lRHw2JVOPATAXLWRTDC4EH1IhUpw9H0knKF0LLm1LAyA2NGUyLVkrMV1cCStVAh9pASQnHUhFFj51AScgTZYqUZMdSI5cAyNJJ1WlADpPEzlALVxbDzczO3BnCC/AcrXaAAKlXklEQVR42jSPsWrDMBCG+wxFizxkUAYbBEIgEMGDX6DEEAwOxUiEgCcPBQ9GNJOh4ClD8QNk89ApD9E3CFkyuEPGLg14CJ16Z9MPwR2nu//+e2ijwCeEMOYjQaAYpowYSqkx9NHz5gT/yKNYrYQwjBHieYT4sxkOMIZP+YTysuQl5wLmBB8zQwjKCDEVsQGqQnjTNoZAGkTft/Pp8otckBOA4QqcJ4Z7FwZh1HbdR8jmczD1DAaewKdHAc8YXDYanQXrcNnu98vterv/+rkNw9D3/fmK9PfPbjuD8ek6rezCKm3QMMfbVBgqYrRtXxcaToihSUoXxxx42TnndoCTOk21pHw8USulbH48Ht8jqykOaAfBOSkl/UfgghIFpYZ2qzXIgi5IAVBAlEI/QGJTPQGLkrw5HA7NW11XVVVXxQYtxLHMitQmI3VdZNkGybIiSZqmybGc500TFrwkAYBuA/0h/RpZPTEQLhBodQXCzUrYgHTZaAFARJQ9UsGQQJiOgQyHCnJFJuEPdwiFwWZ+nU2VWEvgn2gZDLd5fvveNaCHqsG/V6rdZw2Oo9drC3dhv5WD3ZXa+323W322wmXwjpoX+zhgM3Pzptzws/Z2HI2DOYJvOyZFmZzUJMhVmWxR5bN94HDRj8MyxKLcsIDEIdh1JSo9Tu+vgkBhbA2jIdx/cZgBfH9dCP0RNjvIVSSnChtNYq79r4PUeFT3kX7OohQTAmrm27bn/ch4fo9SmKIhuTPM6SdF/uy7v9PE2rfkJwzuuIbDlH/VzOoTz/Qnk4VIVymVRUkqRab6VEvCq0lAtdUaDlRWqBFiLdbtM0xRCNfRZDVSpEzDrNZocJefo5yQIUgn3TAkqp67qEBIZBogg7rwRBQHCS0ejlZWQTo2E502JxuUgpj0e5Le7ynHOf4SLe3kyeL1bfq8UfjeTT0jgURfH6B50k7RtCEAJpEOEZSKiLBEIIJJiBEBEEsyzdlDIhzASmIAhloFjIojhQdAi0C6EL3QzzHbqoi1JciDC4UMRFwc/ges4r+IOQ5L377n33nPvnO5P3BLCj59AC/EZSAD2UzDCOM9pvNkWxiWUs2oE3Gt3M21bz5MtPxkm11+sx9WybfSCoJ1Cep31FUaiUZRxD4oCo2FgTJU4Slaqt2LYiYmeJKEqm7rQcXeqdnaEKElWbmREEVlTvdBynE4KOU39oDAeDQXcYdoqHh4ei4+JvNEpeX58Yr0kce+1r67AGFdDWuR85Tj2yLN8/rH3gg8hpIy6Kouu253lX19fteRzPvbZ3EydJMopBMplMpuPFy2I8TWfdrhs2AkN3hvd3ak6AphE5z3OZZIbaCEzT5IAZ6KqamxyK+Va9DVjGuWMdomnEoHGJKcH65aAslxHDMPI8MAhHSF6oqlrkcqZUqwolFY2nUDBjeQ3DXIrGYKqyUmrLxbVardZ9d5YOQDqMfL9m23bNr4fpdDpNh7pY/XUGQXtVm3Kmrqu6HpiSRBWhxxA2SyV+tSLLFYJuUP1U1kqlkra6tlYhGs+Q9FZ31r1HGVXWKCXlPcbW7u7uRmWVoa2vr2uV0709FTRacCl0R7eT2yQGcAMCM1VHN57XjmCHEwUcxgluh67rhnWYBbUimBR5MYxMYu8KP5108f71g3/g/WX8+Dh+eVk8Dlx3hmb142OjaCwpjKwvCH1S3O2/ve1fLDk4uNi9LH/eXlnZLm9sfLo8Otoq7+yU7/a/PT+PH9OwgGNLOyQ8MM5xB9PxeOC2gozya6enMqGCIFSVTA/dWZp23eEwxN19I9DrdT0wjAJj2cBk4qXDShEozDmeIxkxZaLRfp/yzEQBKDyB/yyqadvNv74zh0iTJJk8PSWeVfthsSmFfdiFwTgGNoUlCtXWKvLOjgwqbIPyVAAlxn9G6yckiiiOA7gzs/OaamZnFt0/VLaz1WqXba20sMg1w5bMMiorEqMgYxPpj1pmsVQHvRZkRBRRIh06hH9IiAJBE0vo0EHUk0EHzwZil6Lv783+md3W6svO7sxb3pv3Z4b3cVA8kiB6HHkreOjKL0heQTcNRVF1QVeikXCpyoKReF9fPB6O1tbeCY+NjY2Ga4PR0b5YLB75XBiQ291tkYiyyiGKjhUOn6+ou7vIqTlFTWW6IAq6qrh5CtvVgOb0qUz1+XiZwlRVDzAWcn8KFeKFwIsRkEVRVpmiMLOqSlDvBWvDlGiQmabfrK9nWJUqLIzfNEyhCjGV0qAbH6ZrmiRKmiwHZEmiX82DQUr1167VGwYz/F6vrOu6gaaVkMIY02UJMQxDF7xeD2YgTzLcbbhVqaLKgqAzDCoem57GGCNt7lAoOBqbXVqcn59fXJqNRRkNTEdnRU0TZUMJMVVHt+npxsSZ6Cw6iRH4TT8OBL0VBXRKowWRZdGRCNbB4/FKkrUIOPCFeDyiJAfa22UJRXy18ip2FRc0Qho8221eQiwvbbC8RFwCEPCX3UvFGV5q3ZKkUSuQ9A8vFSS89GBuYepbbi9NZXrpycs58lLBmo0bNxSvP3gQjcBLSMJLxKX1mzdbXjpJXvqR6aWFD68OcS81osryXqq42QQvbTkM95CXCDvkJSTlJZSSl3ZwL1X097+92cS9hJLGnF5qzemlkmwvUWxeOpPlpQbLSzfIS3cTXoKFyEslZ0saUGb3UhO8hHAvnSAvAUQNAFPCSyfISz+5l96Rl46RvNCtWxaYbF66Xn2cUt3Swr309PmjgVxeumzzUg281LWvpibbSyjfvTvhpZYrZKTqXF56nOGlj4MXUb1ncBLp6cny0lWujk7kdhm8hCvyEmEGWsrlpYG0l75meukLThJempzEkeWlkaSX4JihpJeGUl5Cp3EyiZL/8RKItLyXXl/pGfme7aVBy0tw63F4aeTZ8JsXIzQxaS8dJS9R613cS7fvu5rr6riXXJaXkLLKiZSX9lpeQjCB5KVOeAn11pKX1tq9RGBqdmErKIOXuJx4cJpvxYUdtOPc6cqV67q4l5C0lzrsXrrAvXT6Dy/9mpl5f/5IL3blv3vpwIGUl4YtL12yvNSLvX0it5fGx8vPkZc6kl4qIi/5yEsryUvwi81LW0kA2/YnvVS+szKfvATz0K/
```

--------------------------------

### Input Delimiters Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Demonstrates using input delimiters in a Java AI service to clearly separate user input for tasks like summarization, improving clarity and reducing prompt injection risks.

```java
@RegisterAiService
@SystemMessage("You are a professional summarizer.")
public interface SummaryService {

    @UserMessage("""
        Objective: Write a summary of the text delimited by ---

        ---
        {input}
        ---
        """)
    String summarize(String input);
}
```

--------------------------------

### Create RetrievalAugmentor

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/retrievers.adoc

Demonstrates the creation of a RetrievalAugmentor, a key component for Retrieval Augmented Generation (RAG). This example uses an EmbeddingStoreContentRetriever.

```Java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/RetrievalAugmentorExample.java[]
```

--------------------------------

### Blocking Tool Execution Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

Demonstrates a blocking tool implementation for retrieving customer names based on an ID. This method runs on the caller's thread.

```java
@Tool("get the customer name for the given customerId")
public String getCustomerName(long id) {
    return find("id", id).firstResult().name;
}
```

--------------------------------

### Langchain4j API Documentation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section provides API documentation for key Langchain4j components and their usage within the Quarkus framework. It covers core interfaces, classes, and configuration properties.

```APIDOC
ChatLanguageModel:
  Interface for interacting with chat-based language models.
  Methods:
    generate(prompt: String): String
      Generates a text response based on the given prompt.
    generate(messages: List<Message>): String
      Generates a text response based on a list of messages.

EmbeddingModel:
  Interface for generating embeddings for text.
  Methods:
    embed(text: String): Embedding
      Generates an embedding for the given text.
    embedAll(texts: List<String>): List<Embedding>
      Generates embeddings for a list of texts.

Retriever:
  Interface for retrieving relevant documents based on a query.
  Methods:
    findRelevant(query: String, maxResults: int, minScore: float): List<TextSegment>
      Finds relevant text segments based on the query.

EmbeddingStore:
  Interface for storing and retrieving embeddings.
  Methods:
    add(segment: TextSegment, embedding: float[]): void
      Adds a text segment and its embedding to the store.
    addAll(segments: List<TextSegment>, embeddings: List<float[]>): void
      Adds multiple text segments and their embeddings.
    findRelevant(queryEmbedding: float[], maxResults: int, minScore: float): List<TextSegment>
      Finds relevant text segments based on the query embedding.

Configuration Properties:
  quarkus.langchain4j.llm.provider: Specifies the LLM provider (e.g., openai, huggingface).
  quarkus.langchain4j.openai.api-key: API key for OpenAI provider.
  quarkus.langchain4j.embedding-model.provider: Specifies the embedding model provider.
  quarkus.langchain4j.embedding-model.openai.api-key: API key for OpenAI embedding model.
  quarkus.langchain4j.rag.retriever.max-results: Maximum number of results to retrieve.
  quarkus.langchain4j.rag.retriever.max-tokens: Maximum number of tokens for context.

Tools:
  Tools are classes with methods annotated with @Tool.
  Agents can use these tools to perform actions.
  Example:
    public class Calculator {
      @Tool("A simple calculator")
      public int add(int a, int b) { return a + b; }
    }
```

--------------------------------

### Retrieve Grafana Port

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem/README.md

Shell command to dynamically find the host port for the Grafana service managed by Quarkus Dev Services. This port is used to access the Grafana UI.

```Shell
GRAFANA_PORT=$(docker inspect $(docker container ls -q --filter 'label=quarkus-dev-service-lgtm=quarkus') --format '{{index (index (index .NetworkSettings.Ports "3000/tcp") 0) "HostPort"}}')
echo http://localhost:$GRAFANA_PORT
```

--------------------------------

### Starting Text Extraction from IBM Cloud Object Storage

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/watsonx-chat-model.adoc

Initiates text extraction for a document already present in IBM Cloud Object Storage.

```Java
String extractionId = textExtraction.startExtraction("path/to/document.pdf");
```

--------------------------------

### Langchain4j Core API Documentation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section provides API documentation for core Langchain4j components, including model interactions, prompt management, and memory.

```APIDOC
Model API:
  ChatModel:
    __init__(modelName: str, provider: str = 'openai', temperature: float = 0.7)
      modelName: The name of the chat model to use (e.g., 'gpt-3.5-turbo').
      provider: The AI model provider (e.g., 'openai', 'huggingface'). Defaults to 'openai'.
      temperature: Controls randomness. Lower values make output more focused and deterministic.
    
    generate(messages: List[Message]) -> str
      Generates a response from the chat model.
      messages: A list of Message objects representing the conversation history.
      Returns: The generated response string.

Prompt Template API:
  PromptTemplate:
    __init__(template: str)
      template: The prompt template string with placeholders.
    
    format(args: Dict[str, Any]) -> str
      Formats the prompt template with provided arguments.
      args: A dictionary of placeholder names and their values.
      Returns: The formatted prompt string.

Memory API:
  ConversationBufferMemory:
    __init__(maxMessages: int = 10)
      maxMessages: The maximum number of messages to store in memory.
    
    addMessage(message: Message)
      Adds a message to the memory.
      message: The Message object to add.
    
    getMessages() -> List[Message]
      Retrieves all messages from memory.
      Returns: A list of Message objects.

Example Usage:
  from langchain4j.model import ChatModel
  from langchain4j.prompt import PromptTemplate
  from langchain4j.memory import ConversationBufferMemory

  chat_model = ChatModel(modelName='gpt-4')
  prompt_template = PromptTemplate("User: {question}\nAI:")
  memory = ConversationBufferMemory()

  question = "What is Quarkus?"
  formatted_prompt = prompt_template.format(question=question)
  memory.addMessage(Message(role='user', content=formatted_prompt))
  response = chat_model.generate(memory.getMessages())
  memory.addMessage(Message(role='assistant', content=response))
  print(response)
```

--------------------------------

### Prometheus Metrics for AI Services

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/observability.adoc

Shows example Prometheus metrics generated for an AI service, including timing (langchain4j_aiservices_timed_seconds) and counting (langchain4j_aiservices_counted_total) of method invocations.

```prometheus
# HELP langchain4j_aiservices_timed_seconds
# TYPE langchain4j_aiservices_timed_seconds summary
langchain4j_aiservices_timed_seconds_count{aiservice="PoemAiService",method="writeAPoem",} 1.0
langchain4j_aiservices_timed_seconds_sum{aiservice="PoemAiService",method="writeAPoem",} 4.241446681
# HELP langchain4j_aiservices_timed_seconds_max
# TYPE langchain4j_aiservices_timed_seconds_max gauge
langchain4j_aiservices_timed_seconds_max{aiservice="PoemAiService",method="writeAPoem",} 4.241446681

# HELP langchain4j_aiservices_counted_total
```

--------------------------------

### Registering Custom Chat Memory Provider

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/messages-and-memory.adoc

Example of registering a custom ChatMemoryProvider using the @RegisterAiService annotation with a chatMemoryProviderSupplier attribute.

```java
@RegisterAiService(chatMemoryProviderSupplier = MyCustomChatMemoryProviderSupplier.class)
public interface MyAssistant {
    String chat(String message);
}
```

--------------------------------

### Declarative MCP Tool Provider Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/mcp.adoc

Configure an MCP-backed ToolProvider declaratively using properties. This provider is automatically used by AI services unless overridden. It specifies the transport type, command to start the MCP server, and environment variables.

```properties
quarkus.langchain4j.mcp.github.transport-type=stdio
quarkus.langchain4j.mcp.github.command=npm,exec,@modelcontextprotocol/server-github
quarkus.langchain4j.mcp.github.environment.GITHUB_PERSONAL_ACCESS_TOKEN=<YOUR_TOKEN>
```

--------------------------------

### Langchain4j Core Concepts in Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Demonstrates the fundamental integration of Langchain4j within a Quarkus application. This includes setting up dependencies, configuring LLM providers, and basic usage patterns for interacting with language models.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/chat")
public class ChatResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @GET
    public String chat() {
        return chatLanguageModel.generate("Hello, how are you?");
    }
}
```

--------------------------------

### Main Application for Summarization

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-summarization.adoc

Implements the Quarkus main application to read a text file and use the SummarizationService to generate a summary.

```java
@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    SummarizationService ai;

    @Override
    public int run(String... args) throws IOException {
        if (args.length == 0) {
            System.err.println("Please provide the path to the text file as an argument.");
            return 1;
        }
        var article = Files.readString(new File(args[0]).toPath());
        System.out.println(ai.summarize(article));
        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
}
```

--------------------------------

### Direct OpenAI REST Client Usage

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/openai-chat-model.adoc

Example of directly using the Quarkus REST Client for OpenAI API calls, including streaming completions. It shows how to build the client and make a streaming request.

```java
import java.net.URI;
import java.net.URISyntaxException;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

import org.jboss.resteasy.reactive.RestStreamElementType;

import dev.ai4j.openai4j.completion.CompletionChoice;
import io.quarkiverse.langchain4j.openai.common.OpenAiRestApi;
import io.quarkus.rest.client.reactive.QuarkusRestClientBuilder;
import io.smallrye.mutiny.Multi;


@Path("restApi")
@ApplicationScoped
public class QuarkusRestApiResource {

    private final OpenAiRestApi restApi;
    private final String token;

    public QuarkusRestApiResource() throws URISyntaxException {
        this.restApi = QuarkusRestClientBuilder.newBuilder()
                .baseUri(new URI("https://api.openai.com/v1/"))
                .build(OpenAiRestApi.class);
        this.token = "sometoken";

    }

    @GET
    @Path("language/streaming")
    @RestStreamElementType(MediaType.TEXT_PLAIN)
    public Multi<String> languageStreaming() {
        return restApi.streamingCompletion(
                createCompletionRequest("Write a short 1 paragraph funny poem about Enterprise Java"), token, null)
                .map(r -> {
                    if (r.choices() != null) {
                        if (r.choices().size() == 1) {
                            CompletionChoice choice = r.choices().get(0);
                            var text = choice.text();
                            if (text != null) {
                                return text;
                            }
                        }
                    }
                    return "";
                });
    }
}
```

--------------------------------

### Access Metrics Endpoint

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem-kotlin/README.md

Provides the URL to access the application's metrics, typically exposed via the /q/metrics endpoint in Quarkus applications. This allows monitoring of application performance and health.

```APIDOC
http://localhost:8080/q/metrics
```

--------------------------------

### Quarkus Test Setup for AI Service and RAG Retriever

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

Sets up a Quarkus test class for evaluating an AI Service and a RAG content retriever. It injects the AI Service and the `RetrievalAugmentor`, and uses custom evaluation strategies.

```java
package dev.langchain4j.quarkus;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.quarkus.workshop.CustomerSupportAssistant;
import dev.langchain4j.rag.AugmentationRequest;
import dev.langchain4j.rag.RetrievalAugmentor;
import dev.langchain4j.rag.content.Content;
import dev.langchain4j.rag.query.Metadata;
import io.quarkiverse.langchain4j.scorer.junit5.AiScorer;
import io.quarkiverse.langchain4j.scorer.junit5.SampleLocation;
import io.quarkiverse.langchain4j.scorer.junit5.ScorerConfiguration;
import io.quarkiverse.langchain4j.testing.scorer.EvaluationReport;
import io.quarkiverse.langchain4j.testing.scorer.EvaluationSample;
import io.quarkiverse.langchain4j.testing.scorer.EvaluationStrategy;
import io.quarkiverse.langchain4j.testing.scorer.Parameters;
import io.quarkiverse.langchain4j.testing.scorer.Samples;
import io.quarkiverse.langchain4j.testing.scorer.Scorer;
import io.quarkiverse.langchain4j.testing.scorer.judge.AiJudgeStrategy;
import io.quarkiverse.langchain4j.testing.scorer.similarity.SemanticSimilarityStrategy;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.enterprise.context.control.ActivateRequestContext;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;
import java.util.function.Function;

import static org.assertj.core.api.Assertions.assertThat;

@QuarkusTest
@AiScorer
public class AssistantTest {

    // Just a function calling the AI Service and returning the response as a String.
    @Inject
    AiServiceEvaluation aiServiceEvaluation;

    // The content retriever from the RAG pattern I want to test
    @Inject
    RetrievalAugmentor retriever;

    // Test the AI Service using the Semantic Similarity Strategy
    @Test
    void testAiService(@ScorerConfiguration(concurrency = 5) Scorer scorer,
                       @SampleLocation("src/test/resources/samples.yaml") Samples<String> samples) {

        EvaluationReport report = scorer.evaluate(samples, aiServiceEvaluation,
                new SemanticSimilarityStrategy(0.8));
        assertThat(report.score()).isGreaterThanOrEqualTo(70);
    }

    // Test the AI Service using the AI Judge Strategy
    @Test
    void testAiServiceUsingAiJudge(Scorer scorer,
                                   @SampleLocation("src/test/resources/samples.yaml") Samples<String> samples) {
        var judge = OpenAiChatModel.builder()
                .baseUrl("http://localhost:11434/v1") // Ollama
                .modelName("mistral")
                .build();
        EvaluationReport report = scorer.evaluate(samples, aiServiceEvaluation,
                new AiJudgeStrategy(judge));
        assertThat(report.score()).isGreaterThanOrEqualTo(70);
    }

    // Evaluation strategy can be CDI beans (which means they can easily be injected)
    @Inject
    TextSegmentEvaluationStrategy textSegmentEvaluationStrategy;

    // Test of the RAG retriever

```

--------------------------------

### Importing Web Components and Scripts

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/codestarts/chatbot/runtime/src/main/codestarts/quarkus/langchain4j-chatbot-codestart/base/src/main/resources/META-INF/resources/index.html

Imports necessary JavaScript files for Font Awesome icons, chatbot title, chatbot chat functionality, and the 'wc-chatbot' web component.

```html
import 'icons/font-awesome.js';
import 'components/chatbot-title.js';
import 'components/chatbot-chat.js';
import 'wc-chatbot';
```

--------------------------------

### AI Service with WebSearchTool

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-web-search.adoc

An example of an AI service that uses the WebSearchTool to allow the language model to invoke web searches during function calling.

```java
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.Tools;
import dev.langchain4j.service.ToolExecutionMode;
import dev.langchain4j.service.
```

--------------------------------

### Quarkus LangChain4j: Maven Dependency for e5-small-v2 (quantized)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/in-process-embedding.adoc

Example Maven dependency for including the quantized 'e5-small-v2' in-process embedding model in a Quarkus project. Replace '{langchain4j-version}' with the actual version.

```XML
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-embeddings-e5-small-v2-q</artifactId>
    <version>${langchain4j-version}</version>
</dependency>
```

--------------------------------

### Custom Chat Memory Provider Supplier

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/messages-and-memory.adoc

Example of a custom ChatMemoryProviderSupplier implementation that provides a MessageWindowChatMemory with a specified maximum number of messages.

```java
public class MyMemoryProviderSupplier implements Supplier<ChatMemoryProvider> {
    @Override
    public ChatMemoryProvider get() {
        return new ChatMemoryProvider() {
            @Override
            public ChatMemory get(Object memoryId) {
                return new MessageWindowChatMemory.Builder().maxMessages(5).build();
            }
        };
    }
}
```

--------------------------------

### Java Guardrail Implementation Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guardrails.adoc

This Java code snippet demonstrates a method for creating output guardrail parameters, likely used within the Quarkus LangChain4j framework. It takes a response string and claim information to construct the parameters, which are then used for validation or processing.

```java
private static OutputGuardrailParams createParams(String response, ClaimInfo claimInfo) {
    return new OutputGuardrailParams(
        AiMessage.from(response),
        null,
        null,
        null,
        Map.of("claimInfo", claimInfo)
    );
  }
```

--------------------------------

### Ingest and Retrieve Documents with Neo4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-neo4j.adoc

Example demonstrating how to use Neo4j as an embedding store to ingest documents and retrieve them based on vector similarity using Quarkus LangChain4j.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/IngestorExampleWithNeo4J.java[]
```

--------------------------------

### Non-Blocking Tool Execution Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

Illustrates a non-blocking tool for summing two integers. This method is designed to run on an event loop and must not block.

```java
@Tool("add a and b")
@NonBlocking
int sum(int a, int b) {
    return a + b;
}
```

--------------------------------

### Register AI Service with Tools and Memory

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/fraud-detection/README.md

Registers an AI service with specified chat memory supplier and a list of tools (repositories) for interaction. This setup enables the AI service to access data and perform actions defined by the provided tools.

```Java
@RegisterAiService(chatMemorySupplier = AiConfig.MemoryProvider.class,
        tools = { TransactionRepository.class, CustomerRepository.class })

```

--------------------------------

### Vertex AI Gemini Embedding Model ID

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Specifies the identifier for the embedding model to be used. For example, 'text-embedding-004'.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".embedding-model.model-id

Description: The id of the model to use.
Type: string
Default: text-embedding-004
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__EMBEDDING_MODEL_MODEL_ID
```

--------------------------------

### Vertex AI Gemini Embedding Model ID

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Specifies the identifier for the embedding model to be used. For example, 'text-embedding-004'.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".embedding-model.model-id

Description: The id of the model to use.
Type: string
Default: text-embedding-004
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__EMBEDDING_MODEL_MODEL_ID
```

--------------------------------

### Watsonx Generation Model Length Penalty Start Index

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Specifies the number of generated tokens after which the length penalty should take effect. This value must be greater than or equal to 0.

```properties
quarkus.langchain4j.watsonx.generation-model.length-penalty.start-index=10
```

```env
QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_LENGTH_PENALTY_START_INDEX=10
```

--------------------------------

### Langchain4j Memory Management

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This example demonstrates how to implement conversational memory in Langchain4j applications within Quarkus. It shows the use of different memory types like conversational or token window memory to maintain context in dialogues.

```Java
import jakarta.inject.Inject;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.conversation.ConversationalMemory;
import dev.langchain4j.model.conversation.TokenWindowMemory;
import dev.langchain4j.service.AiServices;

public class ChatService {

    @Inject
    ChatLanguageModel chatModel;

    private ConversationalMemory memory;

    public void setupMemory() {
        // Using Token Window Memory with a window size of 10
        this.memory = TokenWindowMemory.builder().maxMessages(10).build();
    }

    public String chatWithMemory(String userMessage) {
        // Create a chat service with memory
        ChatServiceWithMemory chatService = AiServices.create(ChatServiceWithMemory.class, chatModel, memory);
        return chatService.chat(userMessage);
    }

    // Interface for the chat service with memory
    interface ChatServiceWithMemory {
        String chat(String message);
    }
}
```

--------------------------------

### Set Keycloak Client Secret

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-mcp-cmd-client-server/README.md

Exports the Keycloak client secret for the 'quarkus-mcp-client' as an environment variable. This is used for OAuth2 client credentials grant.

```shell
export OIDC_CLIENT_SECRET=keycloak_quarkus_mcp_client_secret
```

--------------------------------

### Create Document from CSV Line

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/retrievers.adoc

Illustrates how to create a Document object from a CSV line in Java. This example shows a more complex scenario for data preparation.

```Java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/DocumentCreationExample.java[]
```

--------------------------------

### Multi-Stage Prompting for Sequential Tasks

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Illustrates Multi-Stage prompting by chaining AI services to handle different parts of a task sequentially, such as extracting facts, summarizing, and proposing actions.

```java
@RegisterAiService
@ApplicationScoped
@SystemMessage("""
    Stage 1: Extract the key facts.
    Stage 2: Generate a summary.
    Stage 3: Propose 3 actions.
    Ensure each stage completes before moving to the next.
")
public interface MultiStagePlanner {

@UserMessage("""
Input: {text}
""")
String process(String text);

}
```

--------------------------------

### RetrievalAugmentor Implementation and Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-query.adoc

Provides an example implementation of a RetrievalAugmentor as an application-scoped CDI bean. It demonstrates how to configure it using `@ConfigProperty` and inject dependencies like `EmbeddingModel` and `EmbeddingStore`.

```java
@ApplicationScoped
public class RagRetrievalAugmentor implements Supplier<RetrievalAugmentor> {

    @ConfigProperty(name = "rag.retrieval.max-results", defaultValue = "5")
    int maxResults;

    @Inject EmbeddingModel embeddingModel;
    @Inject EmbeddingStore embeddingStore;

    @Override
    public RetrievalAugmentor get() {
        EmbeddingStoreContentRetriever retriever = 
         EmbeddingStoreContentRetriever.builder() 
            .embeddingModel(embeddingModel)
            .embeddingStore(embeddingStore)
            .maxResults(maxResults)
        .build();
        return DefaultRetrievalAugmentor.builder() 
            .contentRetriever(retriever)
        .build();
    }
}
```

--------------------------------

### Test Sentiment Classification Endpoint

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-few-shots.adoc

Demonstrates how to test the sentiment classification microservice using a simple curl command. It sends a GET request to the /sentiment endpoint with sample text.

```curl
curl http://localhost:8080/sentiment?text=I%20love%20this%20product!
```

--------------------------------

### Recommended Configuration for Few-Shot Prompting

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Provides recommended Quarkus configuration properties for optimizing few-shot prompting. Setting a low temperature (e.g., 0.1) and a small max-tokens limit (e.g., 5) helps ensure more reliable, deterministic, and concise outputs from the AI model.

```properties
quarkus.langchain4j.openai.chat-model.temperature=0.1
quarkus.langchain4j.openai.chat-model.max-tokens=5
```

--------------------------------

### Langchain4j OpenAIModel API

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This API documentation describes the OpenAIModel class within the Langchain4j framework. It details the constructor and its parameters for initializing an OpenAI model.

```APIDOC
OpenAIModel:
  __init__(model_name: str, provider: str = 'openai')
    model_name: The name of the OpenAI model to use
    provider: The provider to use (defaults to 'openai')
```

--------------------------------

### ReAct Prompting with Tool Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Shows ReAct prompting by integrating tools (like WeatherForecastTool) into an AI service, enabling the model to reason, select tools, and act based on intermediate results.

```java
import io.quarkiverse.langchain4j.ToolBox;
@RegisterAiService
@ApplicationScoped
@SystemMessage("""
You are a reasoning agent. For each problem, reason about the solution, and when necessary, use available tools.
""")
public interface AgentService {

@UserMessage("""
    What’s the weather like in Tokyo tomorrow?
")
@ToolBox(WeatherForecastTool.class)
String answer();

}
```

--------------------------------

### Simple Ingestion with Recursive Splitter

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-ingestion.adoc

An example of ingesting documents using a recursive splitter with specified max tokens and overlap. It configures an EmbeddingStoreIngestor with a PgVectorEmbeddingStore and an EmbeddingModel.

```java
@ApplicationScoped
public class IngestorExampleWithPgvector {

    @Inject PgVectorEmbeddingStore store;
    @Inject EmbeddingModel embeddingModel;

    public void ingest(List<Document> documents) {
        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
            .embeddingStore(store)
            .embeddingModel(embeddingModel)
            .documentSplitter(recursive(500, 0))
            .build();
        ingestor.ingest(documents);
    }
}
```

--------------------------------

### Email Poem Generation and Display

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem-kotlin/src/main/resources/META-INF/resources/index.html

This JavaScript code handles the user interaction for generating and displaying a poem. It listens for a click event on the 'emailMe' button, fetches the poem from a backend endpoint, and updates the UI. It also includes functionality to clear the displayed poem.

```JavaScript
document.getElementById('emailMe').addEventListener('click', function() {
  document.getElementById('status').textContent = 'Working...';
  fetch('/email-me-a-poem')
    .then(response => response.text())
    .then(data => {
      document.getElementById('status').textContent = '';
      document.getElementById('poem').innerHTML = data;
      document.getElementById('clear').disabled = false;
    })
    .catch(error => {
      console.log(error);
      document.getElementById('status').textContent = 'Failed! Have you started the mock mail container? ';
    });
});

document.getElementById('clear').addEventListener('click', function() {
  document.getElementById('poem').innerHTML = '';
  this.disabled = true;
});
```

--------------------------------

### Quarkus Langchain4j Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates the basic integration of Langchain4j within a Quarkus application. It highlights how to set up and use Langchain4j components in a Quarkus environment, leveraging its dependency injection and configuration features.

```Java
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import dev.langchain4j.model.chat.ChatLanguageModel;

@ApplicationScoped
public class LangchainService {

    @Inject
    private ChatLanguageModel chatLanguageModel;

    public String generateResponse(String prompt) {
        return chatLanguageModel.generate(prompt);
    }
}
```

--------------------------------

### Run Application in Dev Mode

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-summarization.adoc

Command to run the Quarkus application in development mode with a specified text file argument.

```shell
./mvnw quarkus:dev -Dquarkus.args="path/to/your/article.txt"
```

--------------------------------

### Quarkus Langchain4j Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates the basic integration of Langchain4j within a Quarkus application. It highlights how to set up and use Langchain4j components in a Quarkus environment, leveraging its dependency injection and configuration capabilities.

```Java
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import dev.langchain4j.model.chat.ChatLanguageModel;

@Path("/hello")
public class GreetingResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus Langchain4j! " + chatLanguageModel.generate("What is your name?");
    }
}
```

--------------------------------

### Dynamic Authorization Header via ModelAuthProvider

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/openai-chat-model.adoc

Example of using `ModelAuthProvider` to associate a custom token provider with a specific model. The `getAuthorization` method is overridden to provide the authorization token.

```java
import io.quarkiverse.langchain4j.ModelName;
import io.quarkiverse.langchain4j.auth.ModelAuthProvider;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
@ModelName("my-model-name") //you can omit this if you have only one model or if you want to use the default model
public class TestClass implements ModelAuthProvider {
    @Inject MyTokenProviderService tokenProviderService;

    @Override
    public String getAuthorization(Input input) {
        /*
         * The `input` will contain some information about the request
         * about to be passed to the remote model endpoints
         */
        return "Bearer " + tokenProviderService.getToken();
    }
}
```

--------------------------------

### Set Google Gemini API Key (Shell)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/analyze-pdf-document/README.md

This snippet shows how to set the Google Gemini API key as an environment variable for the Quarkus application. This is a prerequisite for running the example.

```Shell
export QUARKUS_LANGCHAIN4J_AI_GEMINI_API_KEY=<your-google-ai-gemini-api-key>
```

--------------------------------

### Watsonx Generation Model Length Penalty Start Index

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx.adoc

Specifies the number of generated tokens after which the length penalty should take effect. This value must be greater than or equal to 0.

```properties
quarkus.langchain4j.watsonx.generation-model.length-penalty.start-index=10
```

```env
QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_LENGTH_PENALTY_START_INDEX=10
```

--------------------------------

### Email Poem Generation and Display

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/email-a-poem/src/main/resources/META-INF/resources/index.html

This JavaScript code handles the user interaction for generating and displaying a poem. It listens for a click event on the 'emailMe' button, fetches the poem from a backend endpoint, and updates the UI. It also includes functionality to clear the displayed poem.

```JavaScript
document.getElementById('emailMe').addEventListener('click', function() {
  document.getElementById('status').textContent = 'Working...';
  fetch('/email-me-a-poem')
    .then(response => response.text())
    .then(data => {
      document.getElementById('status').textContent = '';
      document.getElementById('poem').innerHTML = data;
      document.getElementById('clear').disabled = false;
    })
    .catch(error => {
      console.log(error);
      document.getElementById('status').textContent = 'Failed! Have you started the mock mail container? ';
    });
});

document.getElementById('clear').addEventListener('click', function() {
  document.getElementById('poem').innerHTML = '';
  this.disabled = true;
});
```

--------------------------------

### Inject EmbeddingModel in Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/mistral-embedding-model.adoc

Example of how to inject the EmbeddingModel into your Quarkus application using CDI. This allows you to use the configured Mistral embedding model.

```java
@Inject
EmbeddingModel embeddingModel;
```

--------------------------------

### Sample Definition in YAML

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

Shows the structure for defining test samples in a YAML file, including name, parameters, expected output, and optional tags.

```yaml
- name: Sample1
  parameters:
    - "parameter1"
  expected-output: "expected1"
  tags: ["tag1"]
- name: Sample2
  parameters:
    - "parameter2"
  expected-output: "expected2"
  tags: ["tag1"]
```

--------------------------------

### Weaviate Object Class Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-weaviate_quarkus.langchain4j.adoc

Sets the Weaviate object class name for storing data. The class name must start with an uppercase letter. Defaults to 'Default'.

```APIDOC
quarkus.langchain4j.weaviate.object-class
  The object class you want to store, e.g. "MyGreatClass". Must start from an uppercase letter.
  Environment variable: QUARKUS_LANGCHAIN4J_WEAVIATE_OBJECT_CLASS
```

--------------------------------

### Quarkus Langchain4j Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the core integration of Langchain4j with Quarkus, showcasing how to set up and utilize Langchain4j components within a Quarkus application. It covers essential configurations and basic usage patterns.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/chat")
public class ChatResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @GET
    public String chat(String message) {
        return chatLanguageModel.generate(message);
    }
}
```

--------------------------------

### Implement Weather Forecast Tool as REST Client in Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

This code shows how to implement a weather forecast tool as a REST client. It uses `@RegisterRestClient` to configure the client and `@Path` and `@GET` to define the API endpoint. The `@ClientQueryParam` annotation is used to add query parameters to the request, and `@Tool` provides a description for the LLM.

```java
@RegisterRestClient(configKey = "openmeteo")
@Path("/v1")
public interface WeatherForecastService {

    @GET
    @Path("/forecast")
    @ClientQueryParam(name = "forecast_days", value = "7")
    @ClientQueryParam(name = "daily", value = {
            "temperature_2m_max",
            "temperature_2m_min",
            "precipitation_sum",
            "wind_speed_10m_max",
            "weather_code"
    })
    @Tool("Forecasts the weather for the given latitude and longitude")
    WeatherForecast forecast(@RestQuery double latitude, @RestQuery double longitude);
}
```

--------------------------------

### Quarkus Langchain4j API Documentation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Provides API documentation for key Langchain4j components integrated with Quarkus. This includes details on ChatModel, EmbeddingModel, and PromptTemplate usage, along with their respective configurations and methods.

```APIDOC
ChatModel:
  Description: Interface for interacting with chat-based language models.
  Methods:
    generate(prompt: String): Response<ChatMessage>
      - Sends a prompt to the chat model and returns the response.
      - Parameters:
        - prompt: The input prompt string.
      - Returns: A Response object containing the generated ChatMessage.
    generate(messages: List<ChatMessage>): Response<ChatMessage>
      - Sends a list of chat messages to the model.
      - Parameters:
        - messages: A list of ChatMessage objects.
      - Returns: A Response object containing the generated ChatMessage.

EmbeddingModel:
  Description: Interface for generating text embeddings.
  Methods:
    embed(text: String): Response<Embedding>
      - Generates an embedding vector for the given text.
      - Parameters:
        - text: The input text string.
      - Returns: A Response object containing the Embedding.
    embed(texts: List<String>): Response<List<Embedding>>
      - Generates embedding vectors for a list of texts.
      - Parameters:
        - texts: A list of input text strings.
      - Returns: A Response object containing a list of Embeddings.

PromptTemplate:
  Description: Used for creating dynamic prompts by substituting variables.
  Methods:
    builder(): PromptTemplate.Builder
      - Returns a builder for creating PromptTemplate instances.
    apply(variables: Object...): String
      - Applies the template to the given variables and returns the formatted string.
    template(templateString: String): PromptTemplate.Builder
      - Sets the template string for the PromptTemplate.

Configuration Properties:
  langchain4j.chat-model.openai.api-key: String
    - API key for OpenAI chat models.
  langchain4j.embedding-model.openai.api-key: String
    - API key for OpenAI embedding models.
  langchain4j.prompt-template.default: String
    - Default prompt template string.
```

--------------------------------

### Custom Span Data Contributor

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/observability.adoc

Provides an example of implementing the `ChatModelSpanContributor` interface to add custom attributes to spans generated during AI model requests, responses, or errors.

```java
import io.quarkiverse.langchain4j.runtime.listeners.ChatModelSpanContributor;
import dev.langchain4j.model.chat.listener.ChatModelErrorContext;
import dev.langchain4j.model.chat.listener.ChatModelRequestContext;
import dev.langchain4j.model.chat.listener.ChatModelResponseContext;
import io.opentelemetry.api.trace.Span;

@ApplicationScoped
public class CustomSpanDataContributor implements ChatModelSpanContributor {
    public void onRequest(ChatModelRequestContext requestContext, Span currentSpan) {
        span.addAttribute("example", "request");
    }

    public void onResponse(ChatModelResponseContext responseContext, Span currentSpan) {
        span.addAttribute("example", "response");
    }

    default void onError(ChatModelErrorContext errorContext, Span currentSpan) {
        span.addAttribute("example", "failure");
    }
}
```

--------------------------------

### Duration Format for Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Specifies the format for duration values in Quarkus Langchain4j. It follows the standard `java.time.Duration` format and also supports a simplified format starting with a number.

```java
// Standard java.time.Duration format
// Example: PT10S for 10 seconds
// Simplified format: 10s
```

--------------------------------

### Ingest Documents with PGVector

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-pgvector-store.adoc

Example of ingesting documents into the PGVector document store using Quarkus LangChain4j. This involves embedding and persisting documents for similarity search.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/IngestorExampleWithPgvector.java[]
```

--------------------------------

### Creating Samples with Builder Pattern

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

Demonstrates how to define individual test samples programmatically using the EvaluationSample builder pattern and then collecting them into a Samples object.

```java
var s1 = EvaluationSample.<String>builder()
            .withName("sample1")
            .withParameter("value1")
            .withExpectedOutput("my expected result2")
            .build();

    var s2 = EvaluationSample.<String>builder()
            .withName("sample2")
            .withParameter("value2")
            .withExpectedOutput("my expected results")
            .build();

    Samples<String> samples = new Samples<>(List.of(s1, s2));
```

--------------------------------

### Virtual Thread Tool Execution Example

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

Shows a tool implementation for retrieving customer names using virtual threads. This allows for concurrent execution without blocking the caller thread.

```java
@Tool("get the customer name for the given customerId")
@RunOnVirtualThread
public String getCustomerName(long id) {
    return find("id", id).firstResult().name;
}
```

--------------------------------

### Startup Ingestion from File System

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-ingestion.adoc

Demonstrates ingesting documents from the file system on application startup. It resets the vector store, loads documents recursively, and uses a recursive splitter for ingestion.

```java
@ApplicationScoped
public class RagIngestion {

    public void ingest(@Observes StartupEvent ev, // Run on application startup
                       EmbeddingStore store, EmbeddingModel embeddingModel,
                       @ConfigProperty(name = "rag.location") Path documents) {

        store.removeAll(); // Reset the vector store (for demo purposes only)
        List<Document> list = FileSystemDocumentLoader.loadDocumentsRecursively(documents);

        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
            .embeddingStore(store)
            .embeddingModel(embeddingModel)
            .documentSplitter(recursive(100, 25))
            .build();

        ingestor.ingest(list);
        Log.info("Documents ingested successfully");
    }
}
```

--------------------------------

### Weaviate Object Class Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-weaviate.adoc

Sets the Weaviate object class name for storing data. The class name must start with an uppercase letter. Defaults to 'Default'.

```APIDOC
quarkus.langchain4j.weaviate.object-class
  The object class you want to store, e.g. "MyGreatClass". Must start from an uppercase letter.
  Environment variable: QUARKUS_LANGCHAIN4J_WEAVIATE_OBJECT_CLASS
```

--------------------------------

### Guardrail Retry and Reprompt Examples

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guardrails.adoc

Illustrates how to use the 'retry' and 'reprompt' methods within an Output Guardrail to handle validation failures. 'retry' re-invokes the LLM with the same prompt, while 'reprompt' uses a new prompt.

```java
// Retry - The LLM is called again with the same prompt and context
// The guardrails will be called again with the new output
return retry("Invalid JSON");

// Retry with reprompt - The LLM is called again with a new prompt and context
// A new user message is added to the LLM context (memory), and the LLM is called again with this new context.
// The guardrails will be called again with the new output
return reprompt("Invalid JSON", "Make sure you return a valid JSON object");
```

--------------------------------

### Chatbot Web Component Integration (JavaScript)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-sse-client-server/mcp-client/src/main/resources/META-INF/resources/index.html

Imports necessary web components for the chatbot demo, including a title and the main chat interface. These components likely handle the rendering and interaction logic for the chatbot.

```javascript
import 'components/demo-title.js';
import 'components/demo-chat.js';
import 'wc-chatbot';
```

--------------------------------

### Create Document Catalog Directory (Shell)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag-kotlin/README.md

Command to create a directory for storing financial product documents.

```Shell
mkdir -p src/main/resources/catalog
```

--------------------------------

### Expose AI Service via HTTP Endpoint

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-few-shots.adoc

Creates a REST resource that injects and invokes the AI Service. This bean handles HTTP GET requests, processes the input text, and returns the sentiment classification.

```Java
package io.quarkiverse.langchain4j.samples.fewshots;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/sentiment")
public class SentimentResource {

    @Inject
    SentimentAiService sentimentAiService;

    @GET
    public String sentiment(@PathParam("text") String text) {
        return sentimentAiService.classify(text);
    }
}
```

--------------------------------

### Run Quarkus Application

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/sql-chatbot/README.md

Runs the Quarkus application in development mode using Maven.

```Shell
mvn quarkus:dev
```

--------------------------------

### Zero-Shot Sentiment Analysis

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Implements zero-shot prompting for sentiment analysis in Java. The AI service classifies movie reviews into POSITIVE, NEUTRAL, or NEGATIVE categories without explicit examples, relying on the model's pre-trained knowledge.

```java
public enum Sentiment {
    POSITIVE, NEUTRAL, NEGATIVE
}

@RegisterAiService
public interface SentimentAnalyzer {

    @UserMessage("""
        Classify movie reviews as POSITIVE, NEUTRAL or NEGATIVE.

        Review: "{review}"

        Sentiment:
        """)
    Sentiment classify(String review);
}
```

--------------------------------

### Custom Chat Memory Provider Implementation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/messages-and-memory.adoc

Example of implementing a custom ChatMemoryProvider in Java for Langchain4j. This allows for custom logic in providing ChatMemory instances based on a memory ID.

```java
@Singleton
public class CustomChatMemoryProvider implements ChatMemoryProvider {

    /**
     * Provides an instance of {@link ChatMemory}.
     * This method is called each time an AI Service method (having a parameter annotated with {@link MemoryId}) 
     * is called with a previously unseen memory ID.
     * Once the {@link ChatMemory} instance is returned, it's retained in memory and managed by {@link dev.langchain4j.service.AiServices}.
     *
     * @param memoryId The ID of the chat memory.
     * @return A {@link ChatMemory} instance.
    */
    @Override
    public ChatMemory get(Object memoryId) {
        // ...
    }

}
```

--------------------------------

### System Prompting for Structured Summarization

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Illustrates system prompting in Quarkus LangChain4j for a `SummaryService`. The `@SystemMessage` annotation defines strict Markdown formatting rules, including specific sections and word limits, to ensure consistent and professional output from the AI.

```Java
@RegisterAiService
@ApplicationScoped
@SystemMessage("""
    You are a professional content summarizer.
    Your goal is to produce a Markdown-formatted summary using three sections:

    1. ONE SENTENCE SUMMARY: one concise sentence (max 20 words)
    2. MAIN POINTS: a numbered list of up to 10 bullet points, no longer than 15 words each
    3. TAKEAWAYS: a numbered list of 5 insightful or useful conclusions

    Do not include additional commentary or warnings. Only output valid Markdown.
")
public interface SummaryService {

    @UserMessage("Please summarize the following input:\n\n{input}")
    String summarize(String input);
}
```

--------------------------------

### Quarkus Langchain4j Development Resources

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Provides links to the source code repository and issue tracker for Quarkus Langchain4j on GitHub.

```asciidoc
Source Code
Issues
```

--------------------------------

### Duration Format for Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Specifies the format for duration values in Quarkus Langchain4j. It follows the standard `java.time.Duration` format and also supports a simplified format starting with a number.

```java
// Standard java.time.Duration format
// Example: PT10S for 10 seconds
// Simplified format: 10s
```

--------------------------------

### OpenAI Integration with Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Demonstrates how to configure and use OpenAI models within a Quarkus application using Langchain4j. This includes setting API keys and selecting specific models.

```Java
import dev.langchain4j.model.openai.OpenAiChatModel;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class OpenAIService {

    private final OpenAiChatModel chatModel;

    @Inject
    public OpenAIService() {
        this.chatModel = OpenAiChatModel.builder()
                .apiKey("YOUR_OPENAI_API_KEY") // Replace with your actual API key
                .modelName("gpt-3.5-turbo") // Or any other OpenAI model
                .build();
    }

    public String generateResponse(String prompt) {
        return chatModel.generate(prompt);
    }
}
```

--------------------------------

### Quarkus Langchain4j Development and Utilities

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Covers development-related features and utilities for Quarkus Langchain4j, such as Model Context Protocol (MCP), Dev UI, Observability, WebSockets Integration, and Security recommendations.

```asciidoc
Model Context Protocol (MCP)
Dev UI
Observability
WebSockets Integration
Security and Privacy Recommendations
```

--------------------------------

### Add OpenAI Dependency

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Include the quarkus-langchain4j-openai dependency to integrate OpenAI models into your Quarkus project.

```xml
<dependency>
  <groupId>io.quarkiverse.langchain4j</groupId>
  <artifactId>quarkus-langchain4j-openai</artifactId>
  <version>{project-version}</version>
</dependency>
```

--------------------------------

### Inject Image Models in Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/azure-openai-image-model.adoc

Java code examples demonstrating how to inject default and named Azure OpenAI image models into your Quarkus application using CDI and the @ModelName annotation.

```java
import io.quarkiverse.langchain4j.ModelName;
import dev.langchain4j.model.image.ImageModel;
import jakarta.inject.Inject;

@Inject ImageModel defaultImageModel;
@Inject @ModelName("my-image") ImageModel namedImageModel;
```

--------------------------------

### Custom Input Guardrail Implementation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guardrails.adoc

Provides an example implementation of a custom input guardrail (`VerifyHeroFormat`). This guardrail validates the length of the input text and checks for the presence of the word 'hero'. It demonstrates how to return fatal or normal failures.

```java
import io.quarkiverse.langchain4j.guardrails.InputGuardrail;
import io.quarkiverse.langchain4j.guardrails.InputGuardrailResult;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VerifyHeroFormat implements InputGuardrail {

    @Override
    public InputGuardrailResult validate(dev.langchain4j.data.message.UserMessage um) {
        String text = um.singleText();
        if (text.length() > 1000) {
            // a fatal failure, the next InputGuardrail won't be evaluated
            return fatal("Input too long, size = " + text.length());
        }
        if (!text.contains("hero")) {
            // a normal failure, still allowing to evaluate also the next InputGuardrail and accumulate multiple failures
            return failure("The input should contain the word 'hero'");
        }
        return success();
    }
}
```

--------------------------------

### Quarkus Application Details

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Provides the core Maven coordinates and Quarkus version for the generated application.

```text
GroupId: `org.acme`
ArtifactId: `quarkus-langchain-simple`
Version: `1.0.0-SNAPSHOT`
Quarkus Version: `3.6.1`
```

--------------------------------

### Loading Samples from YAML

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

Demonstrates how to load test samples from a YAML file using the `@SampleLocation` annotation. Each sample includes a name, parameters, expected output, and tags.

```yaml
- name: Sample1
  parameters:
   - "value1"
  expected-output: "expected1"
  tags: ["tag1"]
- name: Sample2
  parameters:
    - "value2"
  expected-output: "expected2"
  tags: ["tag2"]
```

--------------------------------

### Streaming Support with Blocking Tools

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

Example of an AI service method returning a stream of 'Fraud' objects. Quarkus Langchain4j automatically handles the execution of blocking tools on worker or virtual threads when streaming.

```java
@UserMessage("...")
@ToolBox({TransactionRepository.class, CustomerRepository.class}) // <1>
Multi<Fraud> detectAmountFraudForCustomerStreamed(long customerId);

```

--------------------------------

### Quarkus Langchain4j Document and Vector Stores

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Lists and describes various document and vector store integrations for RAG in Quarkus Langchain4j, including Chroma, Infinispan, Milvus, Neo4j, PgVector, Pinecone, Qdrant, Redis, and Weaviate.

```asciidoc
Document and Vector Stores
Chroma
Infinispan
Milvus
Neo4j
PgVector (PostgreSQL)
Pinecone
Qdrant
Redis
Weaviate
```

--------------------------------

### Integrate ScoringModel into RetrievalAugmentor

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/reranking.adoc

Java code example demonstrating how to inject and use a `ScoringModel` within a custom `RetrievalAugmentor` implementation in Quarkus. It shows how to configure a `ReRankingContentAggregator` with the scoring model.

```java
@ApplicationScoped
public class MyRetrievalAugmentor implements Supplier<RetrievalAugmentor> {
    @Inject
    ScoringModel scoringModel;

    @Override
    public RetrievalAugmentor get() {
        return DefaultRetrievalAugmentor.builder()
                // ... other components of the retrieval augmentor
                .contentAggregator(new ReRankingContentAggregator(scoringModel,
                    ReRankingContentAggregator.DEFAULT_QUERY_SELECTOR,
                    minScore))
                .build();
    }
}
```

--------------------------------

### Qdrant Connection Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-qdrant_quarkus.langchain4j.adoc

Configuration properties for connecting to a Qdrant instance. This includes the host, port, API key, and TLS settings.

```APIDOC
quarkus.langchain4j.qdrant.host
  Description: The URL of the Qdrant server.
  Type: string
  Required: true

quarkus.langchain4j.qdrant.port
  Description: The gRPC port of the Qdrant server. Defaults to 6334
  Type: int
  Default: 6334

quarkus.langchain4j.qdrant.api-key
  Description: The Qdrant API key to authenticate with.
  Type: string

quarkus.langchain4j.qdrant.use-tls
  Description: Whether to use TLS(HTTPS). Defaults to false.
  Type: boolean
  Default: false
```

--------------------------------

### OpenAI Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for connecting to OpenAI models. This typically involves setting your API key and specifying the desired model.

```YAML
quarkus:
  langchain4j:
    openai:
      api-key: "YOUR_OPENAI_API_KEY"
      model-name: "gpt-4o"
```

--------------------------------

### AI Service for Weather Forecast Agent

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

Defines an AI service interface for a Weather Forecast Agent, specifying the model name and system message for guiding the AI's behavior.

```java
@RegisterAiService(modelName = "tool-use")
public interface WeatherForecastAgent {

    @SystemMessage("""

```

--------------------------------

### Langchain4j Agent Execution

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet shows how to create and execute an agent using Langchain4j in Quarkus. It demonstrates defining tools and allowing the agent to use them to perform tasks based on user requests.

```Java
import jakarta.inject.Inject;
import dev.langchain4j.agent.Agent;
import dev.langchain4j.agent.Agents;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.tool.Tool;

import java.util.List;

public class AgentExecutor {

    @Inject
    ChatLanguageModel chatModel;

    // Define a simple tool
    public static class Calculator {
        @Tool("A simple calculator")
        public int add(int a, int b) {
            return a + b;
        }
    }

    public String executeAgent(String userRequest) {
        // Create an agent with the chat model and tools
        Agent agent = Agents.builder()
                .chatLanguageModel(chatModel)
                .tools(new Calculator())
                .build();

        return agent.execute(userRequest);
    }
}
```

--------------------------------

### Implement Geocoding Tool as REST Client in Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

This code demonstrates how to implement a geocoding tool as a REST client using Quarkus. It uses `@RegisterRestClient` to configure the client and `@Path` and `@GET` to define the API endpoint. The `@ClientQueryParam` annotation is used to add query parameters to the request, and `@Tool` provides a description for the LLM.

```java
@RegisterRestClient(configKey = "geocoding")
@Path("/v1")
public interface GeoCodingService {

    @GET
    @Path("/search")
    @ClientQueryParam(name = "count", value = "1") // Limit the number of results to 1 (HTTP query parameter)
    @Tool("Finds the latitude and longitude of a given city")
    GeoResults findCity(@RestQuery String name);
}
```

--------------------------------

### Redis Chat Memory Store Implementation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/messages-and-memory.adoc

Example of implementing a custom ChatMemoryStore using Redis as a backend for persisting chat messages. It handles storing and retrieving messages using Redis commands.

```java
@ApplicationScoped
public class MyMemoryStore implements ChatMemoryStore {
    private static final TypeReference<List<ChatMessage>> MESSAGE_LIST_TYPE = new TypeReference<>() {};

    private final ValueCommands<String, byte[]> valueCommands;
    private final KeyCommands<String> keyCommands;

    public RedisChatMemoryStore(RedisDataSource redisDataSource) {
        this.valueCommands = redisDataSource.value(new TypeReference<>() {});
        this.keyCommands = redisDataSource.key(String.class);
    }

    @Override
    public void deleteMessages(Object memoryId) {
        // Remove all messages associated with the memoryId
        // This is called when the exchange ends or the memory is no longer needed, like when the scope is terminated.
        keyCommands.del(memoryId.toString());
    }

    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        // Retrieve messages associated with the memoryId
        byte[] bytes = valueCommands.get(memoryId.toString());
        if (bytes == null) {
            return Collections.emptyList();
        }
        try {
            return QuarkusJsonCodecFactory.ObjectMapperHolder.MAPPER.readValue(
                    bytes, MESSAGE_LIST_TYPE);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void updateMessages(Object memoryId, List<ChatMessage> messages) {
        // Store messages associated with the memoryId
        try {
            valueCommands.set(memoryId.toString(),
                    QuarkusJsonCodecFactory.ObjectMapperHolder.MAPPER.writeValueAsBytes(messages));
        } catch (JsonProcessingException e) {
            throw new UncheckedIOException(e);
        }
    }
}
```

--------------------------------

### Basic User Input

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/prompt-and-template.adoc

Demonstrates how a single parameter in an AI service method is treated as a user message by default.

```java
public String answer(String question);
```

--------------------------------

### Neo4j Vector Similarity Search Query

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-neo4j.adoc

A Cypher query example demonstrating how to perform a vector similarity search using the `KNN` clause in Neo4j. It returns documents ordered by cosine similarity score.

```cypher
MATCH (d:Document)
RETURN d.text, gds.similarity.cosine(d.vector, $queryVector) AS score
ORDER BY score DESC
LIMIT 5
```

--------------------------------

### Function Calling with Ollama

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-ollama.adoc

Demonstrates using Ollama's reasoning model for function calling by defining a tool service and an AI service that invokes it.

```java
@ApplicationScoped
public class SenderService {

    @Tool
    public void sendMessage(String message) {
        Log.infof("Sending message: %s", message);
    }
}

```

```java
@RegisterAiService
public interface Assistant {

    @UserMessage("Say 'hello world' using a 4 line poem and send it using the SenderService.")
    @ToolBox(SenderService.class)
    String greetingAndSend();
}

```

```java
@GET
@Path("/function-calling")
public String helloWithFunctionCalling() {
    return assistant.greetingAndSend();
}

```

```text
.... INFO  [org.acm.SenderService] (executor-thread-1) Sending message: Hello, world!
A simple message.
In this, we go.
Peace and joy.

```

--------------------------------

### Chatbot Web Component Integration (JavaScript)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-tools/src/main/resources/META-INF/resources/index.html

Imports necessary web components for the chatbot demo, including a title and the main chat interface. These components likely handle the rendering and interaction logic for the chatbot.

```javascript
import 'components/demo-title.js';
import 'components/demo-chat.js';
import 'wc-chatbot';
```

--------------------------------

### Configure Redis Dev Services Image

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-redis.adoc

Allows overriding the default Redis container image used by Quarkus Dev Services for the Redis extension. This is useful for custom Redis setups.

```properties
quarkus.redis.devservices.image-name=your/custom/image
```

--------------------------------

### Chatbot Web Component Integration (JavaScript)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag/src/main/resources/META-INF/resources/index.html

Imports necessary web components for the chatbot demo, including a title and the main chat interface. These components likely handle the rendering and interaction logic for the chatbot.

```javascript
import 'components/demo-title.js';
import 'components/demo-chat.js';
import 'wc-chatbot';
```

--------------------------------

### AI Service Annotations

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/fraud-detection/README.md

Illustrates the use of annotations for AI service configuration in Quarkus Langchain4j. Includes @RegisterAiService for service registration, @SystemMessage and @UserMessage for defining LLM prompts, and @Timeout for setting execution time limits.

```APIDOC
Annotations for AI Service Configuration:

@RegisterAiService:
  - Registers an AI service.
  - Attributes:
    - chatMemorySupplier: Specifies the supplier for chat memory.
    - tools: An array of classes representing tools the AI service can use.

@SystemMessage:
  - Defines the system-level prompt for the LLM.
  - Content is provided as a multi-line string.

@UserMessage:
  - Defines the user-level prompt for the LLM.
  - Supports variable interpolation (e.g., {{customerId}}).
  - Content is provided as a multi-line string.

@Timeout:
  - Sets a timeout for the AI service method execution.
  - Attributes:
    - value: The timeout duration.
    - unit: The time unit for the duration (e.g., ChronoUnit.MINUTES).

Fault Tolerance Annotations:
  - Can be used in combination with prompt annotations for enhanced robustness.
```

--------------------------------

### Langchain4j Configuration in Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Demonstrates how to configure Langchain4j components within a Quarkus application. This includes setting up AI models, embedding models, and memory configurations using Quarkus's configuration properties.

```Java
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.model.output.Response;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AiService {

    @Inject
    private ChatModel chatModel;

    @Inject
    private EmbeddingModel embeddingModel;

    public String generateResponse(String userMessage) {
        PromptTemplate promptTemplate = PromptTemplate.builder()
                .template("User: {{userMessage}}\nAI:")
                .build();

        String prompt = promptTemplate.apply(userMessage);

        Response<dev.langchain4j.model.chat.ChatMessage> response = chatModel.generate(prompt);

        return response.content().text();
    }

    public float[] embedText(String text) {
        return embeddingModel.embed(text).content().vector();
    }
}
```

--------------------------------

### JSON Validation Guardrail

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guardrails.adoc

An example of an Output Guardrail that validates if the LLM's response is a valid JSON document. It uses Jackson's ObjectMapper for parsing and returns a reprompt error if the JSON is invalid.

```java
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.data.message.AiMessage;
import io.quarkiverse.langchain4j.guardrails.OutputGuardrail;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class JsonGuardrail implements OutputGuardrail {

    @Inject
    ObjectMapper mapper;

    @Override
    public OutputGuardrailResult validate(AiMessage responseFromLLM) {
        try {
            mapper.readTree(responseFromLLM.text());
        } catch (Exception e) {
            return reprompt("Invalid JSON", e, "Make sure you return a valid JSON object");
        }
        return success();
    }

}
```

--------------------------------

### Programmatic Moderation with Mistral AI

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/mistral-moderation-model.adoc

Java code example demonstrating how to inject and use the ModerationModel to check user input for harmful content. It shows how to access the moderation result and check if the input is flagged.

```java
@Inject
ModerationModel moderationModel;

var result = moderationModel.moderate("user input text...").content();
if (result.flagged()) {
    // handle unsafe input
}
```

--------------------------------

### Web Component Imports

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot/src/main/resources/META-INF/resources/index.html

Imports necessary web components for the chat interface, such as demo titles and chat components.

```JavaScript
import 'components/demo-title.js';
import 'components/demo-chat.js';
import 'wc-chatbot';
```

--------------------------------

### Programmatic Chat Model Usage

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/models.adoc

Illustrates the programmatic usage of chat models, including setting up conversational context and handling multi-turn dialogues.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/ModelExamples.java[tag=programmatic-chat-model-1,indent=0]
```

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/ModelExamples.java[tag=programmatic-chat-model-2,indent=0]
```

--------------------------------

### Quarkus Langchain4j Bedrock Chat Model ID

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Specifies the model ID to use for the chat model. Refer to AWS Bedrock documentation for supported models. Example: 'chat: us.amazon.nova-lite-v1:0, stream: anthropic.claude-v2'.

```properties
quarkus.langchain4j.bedrock."model-name".chat-model.model-id
```

```APIDOC
quarkus.langchain4j.bedrock."model-name".chat-model.model-id: string
  Model id to use. See https://docs.aws.amazon.com/bedrock/latest/userguide/models-supported.html[Models Supported]
  Example: chat: us.amazon.nova-lite-v1:0, stream: anthropic.claude-v2
```

--------------------------------

### Quarkus Langchain4j Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the configuration properties available for integrating Langchain4j with Quarkus. It covers settings for model providers, embeddings, memory, and other core components of the Langchain4j library.

```Java
quarkus.langchain4j.llm.provider=openai
quarkus.langchain4j.openai.api-key=${OPENAI_API_KEY}

quarkus.langchain4j.embedding-model.provider=openai
quarkus.langchain4j.embedding-model.openai.api-key=${OPENAI_API_KEY}

quarkus.langchain4j.rag.retriever.max-results=5
quarkus.langchain4j.rag.retriever.max-tokens=2000
```

--------------------------------

### Quarkus Langchain4j Bedrock Chat Model ID

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Specifies the model ID to use for the chat model. Refer to AWS Bedrock documentation for supported models. Example: 'chat: us.amazon.nova-lite-v1:0, stream: anthropic.claude-v2'.

```properties
quarkus.langchain4j.bedrock."model-name".chat-model.model-id
```

```APIDOC
quarkus.langchain4j.bedrock."model-name".chat-model.model-id: string
  Model id to use. See https://docs.aws.amazon.com/bedrock/latest/userguide/models-supported.html[Models Supported]
  Example: chat: us.amazon.nova-lite-v1:0, stream: anthropic.claude-v2
```

--------------------------------

### Add OpenAI Dependency (XML)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag-kotlin/README.md

Maven dependency for integrating Quarkus with OpenAI.

```XML
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-openai</artifactId>
    <version>${quarkus-langchain4j.version}</version>
</dependency>
```

--------------------------------

### Langchain4j Tool Usage

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates how to integrate and use tools with Langchain4j, enabling the model to interact with external functionalities.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.tool.ToolExecutionRequest;
import dev.langchain4j.model.tool.ToolSpecification;
import dev.langchain4j.model.output.Response;

import java.util.List;

public class ToolExample {

    private final ChatLanguageModel chatModel;

    public ToolExample(ChatLanguageModel chatModel) {
        this.chatModel = chatModel;
    }

    public String executeTool(String query) {
        List<ToolSpecification> toolSpecifications = List.of(
                ToolSpecification.builder()
                        .name("calculator")
                        .description("A simple calculator")
                        .build()
        );

        Response<ChatMessage> response = chatModel.generate(query, toolSpecifications);

        if (response.content().toolExecutionRequest() != null) {
            ToolExecutionRequest toolRequest = response.content().toolExecutionRequest();
            // Execute the tool based on toolRequest.name() and toolRequest.arguments()
            String toolResult = "Tool execution result"; // Placeholder
            return toolResult;
        } else {
            return response.content().text();
        }
    }
}
```

--------------------------------

### Output Guardrails for Streamed Responses with Custom Accumulator

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guardrails.adoc

Demonstrates how to apply output guardrails to methods returning `Multi` streams and how to control the invocation of the guardrail chain using a custom accumulator. The `PassThroughAccumulator` example shows a basic implementation that passes tokens without accumulation.

```java
@UserMessage("...")
@OutputGuardrails(MyGuardrail.class)
@OutputGuardrailAccumulator(PassThroughAccumulator.class) // Defines the accumulator
Multi<String> ask();
```

```java
import io.quarkiverse.langchain4j.guardrails.OutputTokenAccumulator;
import io.quarkus.arc. நிலையம்.ApplicationScoped;
import io.smallrye.mutiny.Multi;

@ApplicationScoped
public class PassThroughAccumulator implements OutputTokenAccumulator {

    @Override
    public Multi<String> accumulate(Multi<String> tokens) {
        return tokens; // Passes the tokens through without accumulating
    }
}
```

--------------------------------

### Langchain4j Quarkus Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates the core integration of Langchain4j with Quarkus. It typically involves setting up beans for Langchain4j components like models, memory, and tools within the Quarkus application context.

```Java
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class Langchain4jService {

    @Inject
    private ChatModel chatModel;

    @Inject
    private EmbeddingModel embeddingModel;

    public String generateResponse(String prompt) {
        // Example usage of ChatModel
        return chatModel.generate(prompt);
    }

    public float[] generateEmbeddings(String text) {
        // Example usage of EmbeddingModel
        return embeddingModel.embed(text).content().vector();
    }

    // You can also create AI services that combine multiple components
    public <T> T createAIService(Class<T> aiServiceClass) {
        return AiServices.builder()
                .chatModel(chatModel)
                .embeddingModel(embeddingModel)
                // Add other components like memory, tools, etc.
                .build(aiServiceClass);
    }
}
```

--------------------------------

### Vertex AI Gemini Chat Model Timeout

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Sets the global timeout for requests made to Vertex AI Gemini chat APIs. This is a duration value, for example, '10s' for 10 seconds.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".chat-model.timeout

Description: Global timeout for requests to gemini APIs
Type: Duration
Default: 10s
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TIMEOUT
```

--------------------------------

### Langchain4j Core Functionality

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Core functionalities of the Langchain4j library, including model interaction, prompt management, and memory.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.model.memory.ChatMemory;

// Example usage of ChatLanguageModel
ChatLanguageModel model = ...;
String response = model.generate("Hello, how are you?");

// Example usage of PromptTemplate
PromptTemplate promptTemplate = PromptTemplate.builder().template("Translate the following text to {{language}}:\n\n{{text}}").build();
String prompt = promptTemplate.apply(Map.of("language", "German", "text", "Hello world"));

// Example usage of ChatMemory
ChatMemory chatMemory = ...;
chatMemory.add("User: Hello", "Ai: Hi there!");
String conversation = chatMemory.toString();
```

--------------------------------

### Vertex AI Gemini Chat Model Timeout

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Sets the global timeout for requests made to Vertex AI Gemini chat APIs. This is a duration value, for example, '10s' for 10 seconds.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".chat-model.timeout

Description: Global timeout for requests to gemini APIs
Type: Duration
Default: 10s
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TIMEOUT
```

--------------------------------

### OpenAI Image Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai_quarkus.langchain4j.adoc

Configuration properties for the OpenAI image model in Quarkus Langchain4j. This includes settings for the number of images, image style, user identification, and request/response logging.

```APIDOC
quarkus.langchain4j.openai.image-model.number
  The number of images to generate.
  Must be between 1 and 10. When the model is dall-e-3, only n=1 is supported.
  Default: 1

quarkus.langchain4j.openai.image-model.style
  The style of the generated images.
  Must be one of `vivid` or `natural`. Vivid causes the model to lean towards generating hyper-real and dramatic images. Natural causes the model to produce more natural, less hyper-real looking images.
  This param is only supported for when the model is `dall-e-3`.
  Default: vivid

quarkus.langchain4j.openai.image-model.user
  A unique identifier representing your end-user, which can help OpenAI to monitor and detect abuse.
  Default: null

quarkus.langchain4j.openai.image-model.log-requests
  Whether image model requests should be logged
  Default: false

quarkus.langchain4j.openai.image-model.log-responses
  Whether image model responses should be logged
  Default: false
```

--------------------------------

### Bedrock Client Key Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Specifies the location of the key store for the Bedrock client. This can be a resource on the classpath or a file path.

```APIDOC
quarkus.langchain4j.bedrock.client.key-store
  - The key store location. Can point to either a classpath resource or a file.
  - Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_CLIENT_KEY_STORE
```

--------------------------------

### Bedrock Embedding Model Client Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configures the client for Bedrock embedding models, including host verification, trust store, and key store settings.

```APIDOC
quarkus.langchain4j.bedrock.embedding-model.client.verify-host
  Description: Whether to verify the host name of the Bedrock endpoint.
  Type: boolean
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_VERIFY_HOST

quarkus.langchain4j.bedrock.embedding-model.client.trust-store
  Description: The trust store location. Can point to either a classpath resource or a file.
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_TRUST_STORE

quarkus.langchain4j.bedrock.embedding-model.client.trust-store-password
  Description: The trust store password.
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_TRUST_STORE_PASSWORD

quarkus.langchain4j.bedrock.embedding-model.client.trust-store-type
  Description: The type of the trust store. Defaults to "JKS".
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_TRUST_STORE_TYPE

quarkus.langchain4j.bedrock.embedding-model.client.key-store
  Description: The key store location. Can point to either a classpath resource or a file.
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_KEY_STORE

quarkus.langchain4j.bedrock.embedding-model.client.key-store-password
  Description: The key store password.
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_KEY_STORE_PASSWORD
```

--------------------------------

### Quarkus Langchain4j Integrations and Testing

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Provides information on enabling/disabling integrations, testing strategies, and evaluation methods within Quarkus Langchain4j.

```asciidoc
Enabling and Disabling Integrations
Testing & Evaluation
```

--------------------------------

### Get Default Query Transformer

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-contextual-rag.adoc

Retrieves the default query transformer implementation. This component modifies or rewrites the input query before retrieval, often used for query compression to improve retrieval accuracy.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/ContextualRagExample.java[tag=getDefaultQueryTransformer,indent=0]
```

--------------------------------

### Quarkus Langchain4j DevServices Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j.adoc

Configures DevServices for Quarkus Langchain4j, allowing automatic model serving. Includes options to enable/disable DevServices, set the listening port, and preload models for faster responses.

```APIDOC
quarkus.langchain4j.devservices.enabled: boolean (default: true)
  If DevServices has been explicitly enabled or disabled. DevServices is generally enabled by default, unless there is an existing configuration present.
  When DevServices is enabled Quarkus will attempt to automatically serve a model if there are any matching ones.
  Environment variable: QUARKUS_LANGCHAIN4J_DEVSERVICES_ENABLED

quarkus.langchain4j.devservices.port: int (default: 11434)
  The default port where the inference server listens for requests
  Environment variable: QUARKUS_LANGCHAIN4J_DEVSERVICES_PORT

quarkus.langchain4j.devservices.preload: boolean (default: true)
  Instructs Ollama to preload a model in order to get faster response times
  Environment variable: QUARKUS_LANGCHAIN4J_DEVSERVICES_PRELOAD
```

--------------------------------

### Using the AI Service

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-function-calling.adoc

This Java code snippet demonstrates how to inject and use the `TravelPlanner` AI service within a Quarkus application. It shows calling the `plan` method with a destination and printing the result, illustrating the end-to-end usage of the function calling feature.

```Java
@Inject
TravelPlanner planner;

System.out.println(planner.plan("Barcelona"));
```

--------------------------------

### Pgvector Embedding Dimension Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-pgvector.adoc

Sets the dimension of the embedding vectors, which must match the dimension produced by the embedding model. For example, AllMiniLmL6V2QuantizedEmbeddingModel produces vectors of dimension 384, while OpenAI's text-embedding-ada-002 produces vectors of dimension 1536.

```APIDOC
quarkus.langchain4j.pgvector.dimension
  Type: int
  Default: required
  Description: The dimension of the embedding vectors. This has to be the same as the dimension of vectors produced by the embedding model that you use. For example, AllMiniLmL6V2QuantizedEmbeddingModel produces vectors of dimension 384. OpenAI's text-embedding-ada-002 produces vectors of dimension 1536.
  Environment variable: QUARKUS_LANGCHAIN4J_PGVECTOR_DIMENSION
```

--------------------------------

### Pgvector Embedding Dimension Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-pgvector_quarkus.langchain4j.adoc

Sets the dimension of the embedding vectors, which must match the dimension produced by the embedding model. For example, AllMiniLmL6V2QuantizedEmbeddingModel produces vectors of dimension 384, while OpenAI's text-embedding-ada-002 produces vectors of dimension 1536.

```APIDOC
quarkus.langchain4j.pgvector.dimension
  Type: int
  Default: required
  Description: The dimension of the embedding vectors. This has to be the same as the dimension of vectors produced by the embedding model that you use. For example, AllMiniLmL6V2QuantizedEmbeddingModel produces vectors of dimension 384. OpenAI's text-embedding-ada-002 produces vectors of dimension 1536.
  Environment variable: QUARKUS_LANGCHAIN4J_PGVECTOR_DIMENSION
```

--------------------------------

### Llama3 Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-llama3-java_quarkus.langchain4j.adoc

Configuration for enabling and setting up the Llama3 chat model. This includes enabling the model, specifying its name, quantization level, and AOT preloading settings.

```APIDOC
quarkus.langchain4j.llama3.chat-model.enabled
  Type: boolean
  Default: `true`
  Description: Whether the model should be enabled
```

```APIDOC
quarkus.langchain4j.llama3.chat-model.model-name
  Type: string
  Default: `mukel/Llama-3.2-1B-Instruct-GGUF`
  Description: Model name to use
```

```APIDOC
quarkus.langchain4j.llama3.chat-model.quantization
  Type: string
  Default: `Q4_0`
  Description: Quantization of the model to use
```

```APIDOC
quarkus.langchain4j.llama3.chat-model.pre-load-in-native
  Type: boolean
  Default: (not specified)
  Description: Llama3.java supports AOT model preloading, enabling 0-overhead, instant inference, with minimal TTFT (time-to-first-token). A specialized, larger binary will be generated, with no parsing overhead for that particular model. It can still run other models, although incurring the usual parsing overhead.
```

--------------------------------

### Embedding Models Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration details for using embedding models with Langchain4j in Quarkus. This covers setting up models like HuggingFace or OpenAI embeddings.

```Java
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EmbeddingService {

    private final EmbeddingModel embeddingModel;

    @Inject
    public EmbeddingService() {
        this.embeddingModel = OpenAiEmbeddingModel.builder()
                .apiKey("YOUR_OPENAI_API_KEY") // Replace with your actual API key
                .modelName("text-embedding-ada-002") // Or any other embedding model
                .build();
    }

    public float[] embed(String text) {
        return embeddingModel.embed(text).content().vector();
    }
}
```

--------------------------------

### Easy RAG Path Type Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-easy-rag_quarkus.langchain4j.adoc

Specifies whether the 'path' configuration refers to a filesystem reference or a classpath reference.

```APIDOC
quarkus.langchain4j.easy-rag.path-type
  - Does path() represent a filesystem reference or a classpath reference?
  - Type: string
  - Default: `filesystem`
  - Allowed values: `filesystem`, `classpath`
```

--------------------------------

### Llama3 Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-llama3-java.adoc

Configuration for enabling and setting up the Llama3 chat model. This includes enabling the model, specifying its name, quantization level, and AOT preloading settings.

```APIDOC
quarkus.langchain4j.llama3.chat-model.enabled
  Type: boolean
  Default: `true`
  Description: Whether the model should be enabled
```

```APIDOC
quarkus.langchain4j.llama3.chat-model.model-name
  Type: string
  Default: `mukel/Llama-3.2-1B-Instruct-GGUF`
  Description: Model name to use
```

```APIDOC
quarkus.langchain4j.llama3.chat-model.quantization
  Type: string
  Default: `Q4_0`
  Description: Quantization of the model to use
```

```APIDOC
quarkus.langchain4j.llama3.chat-model.pre-load-in-native
  Type: boolean
  Default: (not specified)
  Description: Llama3.java supports AOT model preloading, enabling 0-overhead, instant inference, with minimal TTFT (time-to-first-token). A specialized, larger binary will be generated, with no parsing overhead for that particular model. It can still run other models, although incurring the usual parsing overhead.
```

--------------------------------

### OpenAI Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-passing-image.adoc

Configures the specific OpenAI chat model to be used, such as 'gpt-4.1-mini', and sets the temperature to 0.0 for deterministic outputs, which is important for tasks requiring precision.

```properties
quarkus.langchain4j.openai.chat-model.model-name=gpt-4.1-mini
```

```properties
quarkus.langchain4j.openai.chat-model.temperature=0
```

--------------------------------

### Langchain4j API Documentation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the core API components of Langchain4j, including ChatLanguageModel, EmbeddingModel, DocumentLoader, EmbeddingStore, and Retriever interfaces, along with their common implementations and usage patterns.

```APIDOC
ChatLanguageModel:
  Interface for interacting with chat-based language models.
  Methods:
    generate(prompt: String): String
      Generates a response to a given prompt.
    generate(messages: List<Message>): String
      Generates a response to a list of messages.

EmbeddingModel:
  Interface for generating embeddings for text.
  Methods:
    embed(text: String): Embedding
      Generates an embedding for a given text.
    embedAll(texts: List<String>): List<Embedding>
      Generates embeddings for a list of texts.

DocumentLoader:
  Interface for loading documents from various sources.
  Methods:
    load(uri: URI, matcher: DocumentMatcher): List<Document>
      Loads documents from a URI matching the specified criteria.

EmbeddingStore<T extends Segment>:
  Interface for storing and retrieving embeddings.
  Methods:
    add(embedding: Embedding<T>): void
      Adds an embedding to the store.
    addAll(embeddings: List<Embedding<T>>): void
      Adds multiple embeddings to the store.
    find(queryEmbedding: Embedding): List<Embedding<T>>
      Finds embeddings similar to the query embedding.

Retriever<T extends Segment>:
  Interface for retrieving relevant segments based on a query.
  Methods:
    retrieve(query: String): List<T>
      Retrieves segments relevant to the query string.
    retrieve(queryEmbedding: Embedding): List<T>
      Retrieves segments relevant to the query embedding.
```

--------------------------------

### Quarkus Langchain4j Chat Models Reference

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Lists and describes various chat models supported by Quarkus Langchain4j, including Anthropic, Azure OpenAI, Google Gemini, HuggingFace, IBM watsonx.ai, OpenAI, Ollama, Jlama, Llama3, and Mistral AI.

```asciidoc
Models
Chat Models
Anthropic (Claude)
Azure OpenAI
Google Gemini
HuggingFace
IBM watsonx.ai
OpenAI
Ollama
Jlama
Llama3.java
Mistral AI
Podman AI Lab
```

--------------------------------

### OpenAI API Key Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-passing-image.adoc

Sets the OpenAI API key in application.properties. This is a prerequisite for using the quarkus-langchain4j-openai extension.

```properties
quarkus.langchain4j.openai.api-key=${OPENAI_API_KEY}
```

--------------------------------

### Langchain4j Quarkus Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the integration of Langchain4j with Quarkus, outlining the necessary dependencies and configuration steps to leverage AI capabilities within Quarkus applications.

```Java
import dev.langchain4j.quarkus.runtime.Langchain4jRecorder;
import io.quarkus.arc.deployment.AdditionalBeanBuildItem;
import io.quarkus.deployment.annotations.BuildProducer;
import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.annotations.Record;

public class Langchain4jProcessor {

    @BuildStep
    @Record
    public void build(Langchain4jRecorder recorder,
                        BuildProducer<AdditionalBeanBuildItem> additionalBeans) {
        // Register beans for Langchain4j components
        additionalBeans.produce(AdditionalBeanBuildItem.unproxyUnproxyable(recorder.langchain4jService()));
    }
}
```

--------------------------------

### Quarkus Langchain4j HTML Structure

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Defines the HTML structure for the Quarkus Langchain4j project page. It includes elements for the header, logo, banner, callout text, application details, and main content columns, utilizing CSS classes for styling.

```HTML
<div class="header-wrapper" style="background: url(data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=) repeat-x, #0D1C2C; }">
  <div class="content-wrapper">
    <div class="header">
      <a href="/">
        <img id="quarkus-logo-svg" src="/img/quarkus_logo_white.svg" alt="Quarkus">
      </a>
    </div>
    <div class="banner">
      <h1 class="callout">Quarkus Langchain4j</h1>
      <div class="app-details">
        <h5>Project</h5>
        <ul>
          <li>/quarkiverse/quarkus-langchain4j</li>
        </ul>
      </div>
    </div>
  </div>
</div>
```

--------------------------------

### Using chat_memory Placeholder

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/prompt-and-template.adoc

Demonstrates using the `chat_memory` placeholder to access conversation history directly, avoiding manual List<ChatMessage> parameter passing.

```java
@SystemMessage("""
    Given the following conversation and a follow-up question,
    rephrase the follow-up question to be a standalone question.

    Context:
    {chat_memory.extractDialogue}
")
public String rephrase(@UserMessage String question);
```

--------------------------------

### Web Component Imports

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-web-search/src/main/resources/META-INF/resources/index.html

Imports necessary web components for the chat interface, such as demo titles and chat components.

```JavaScript
import 'components/demo-title.js';
import 'components/demo-chat.js';
import 'wc-chatbot';
```

--------------------------------

### Langchain4j Core Components

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Overview of core Langchain4j components available in Quarkus, including `ChatLanguageModel`, `EmbeddingModel`, and `ToolSpecification`.

```APIDOC
ChatLanguageModel:
  Description: Interface for interacting with chat-based language models.
  Methods:
    - generate(prompt: String): String
      - Generates a response to a given text prompt.
    - generate(messages: List<Message>): String
      - Generates a response to a list of chat messages.

EmbeddingModel:
  Description: Interface for generating text embeddings.
  Methods:
    - embed(text: String): Embedding
      - Generates an embedding for the given text.
    - embed(texts: List<String>): List<Embedding>
      - Generates embeddings for a list of texts.

ToolSpecification:
  Description: Defines a tool that can be used by the language model.
  Fields:
    - name: String
      - The name of the tool.
    - description: String
      - A description of what the tool does.
    - parameterSpecifications: List<ParameterSpecification>
      - Specifications for the tool's parameters.
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configuration properties for the Vertex AI Gemini chat model in Quarkus Langchain4j. This includes settings for top-k, logging, and timeouts.

```APIDOC
quarkus.langchain4j.vertexai.gemini.chat-model.top-k
  Description: Top-K changes how the model selects tokens for output. A top-K of 1 means the next selected token is the most probable among all tokens in the model's vocabulary (also called greedy decoding), while a top-K of 3 means that the next token is selected from among the three most probable tokens by using temperature.
  For each token selection step, the top-K tokens with the highest probabilities are sampled. Then tokens are further filtered based on top-P with the final token selected using temperature sampling.
  Specify a lower value for less random responses and a higher value for more random responses.
  Range: 1-40
  Default for gemini-1.5-pro: 0.94
  Default for gemini-1.0-pro: 1
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TOP_K
  Type: int

quarkus.langchain4j.vertexai.gemini.chat-model.log-requests
  Description: Whether chat model requests should be logged
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_LOG_REQUESTS
  Type: boolean
  Default: false

quarkus.langchain4j.vertexai.gemini.chat-model.log-responses
  Description: Whether chat model responses should be logged
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_LOG_RESPONSES
  Type: boolean
  Default: false

quarkus.langchain4j.vertexai.gemini.chat-model.timeout
  Description: Global timeout for requests to gemini APIs
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TIMEOUT
  Type: Duration
  Default: 10s
```

--------------------------------

### OpenAI Image Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai_quarkus.langchain4j.adoc

Configuration properties for the OpenAI image model in Quarkus Langchain4j.

```APIDOC
quarkus.langchain4j.openai.image-model.model-name
  Description: Model name to use
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_MODEL_NAME
  Default: `dall-e-3`

quarkus.langchain4j.openai.image-model.persist
  Description: Configure whether the generated images will be saved to disk. By default, persisting is disabled, but it is implicitly enabled when quarkus.langchain4j.openai.image-mode.directory is set and this property is not to `false`
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_PERSIST
  Default: `false`

quarkus.langchain4j.openai.image-model.persist-directory
  Description: The path where the generated images will be persisted to disk. This only applies of `quarkus.langchain4j.openai.image-mode.persist` is not set to `false`.
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_PERSIST_DIRECTORY
  Default: `${java.io.tmpdir}/dall-e-images`

quarkus.langchain4j.openai.image-model.response-format
  Description: The format in which the generated images are returned. Must be one of `url` or `b64_json`
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_RESPONSE_FORMAT
  Default: `url`

quarkus.langchain4j.openai.image-model.size
  Description: The size of the generated images. Must be one of `1024x1024`, `1792x1024`, or `1024x1792` when the model is `dall-e-3`. Must be one of `256x256`, `512x512`, or `1024x1024` when the model is `dall-e-2`.
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_SIZE
  Default: `1024x1024`

quarkus.langchain4j.openai.image-model.quality
  Description: The quality of the image that will be generated. `hd` creates images with finer details and greater consistency across the image. This param is only supported for when the model is `dall-e-3`.
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_QUALITY
```

--------------------------------

### Watsonx Generation Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Configures the generation model for Watsonx integration. Includes settings for stop sequences, logging requests and responses, and prompt joining.

```APIDOC
quarkus.langchain4j.watsonx."model-name".generation-model.include-stop-sequence
  - Description: Pass `false` to omit matched stop sequences from the end of the output text. The default is `true`, meaning that the output will end with the stop sequence text when matched.
  - Type: boolean
  - Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__GENERATION_MODEL_INCLUDE_STOP_SEQUENCE

quarkus.langchain4j.watsonx."model-name".generation-model.log-requests
  - Description: Whether chat model requests should be logged.
  - Type: boolean
  - Default: `false`
  - Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__GENERATION_MODEL_LOG_REQUESTS

quarkus.langchain4j.watsonx."model-name".generation-model.log-responses
  - Description: Whether chat model responses should be logged.
  - Type: boolean
  - Default: `false`
  - Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__GENERATION_MODEL_LOG_RESPONSES

quarkus.langchain4j.watsonx."model-name".generation-model.prompt-joiner
  - Description: Delimiter used to concatenate the ChatMessage elements into a single string. By setting this property, you can define your preferred way of concatenating messages to ensure that the prompt is structured in the correct way.
  - Type: string
  - Default: `\n`
  - Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__GENERATION_MODEL_PROMPT_JOINER
```

--------------------------------

### Langchain4j Configuration in Quarkus

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates how to configure Langchain4j components within a Quarkus application. It covers setting up LLM providers, embedding models, and other core Langchain4j functionalities through Quarkus's configuration properties.

```Java
quarkus.langchain4j.llm.provider=openai
quarkus.langchain4j.openai.api-key=${OPENAI_API_KEY}

quarkus.langchain4j.embedding-model.provider=openai
quarkus.langchain4j.embedding-model.openai.api-key=${OPENAI_API_KEY}

quarkus.langchain4j.rag.enabled=true
quarkus.langchain4j.rag.vector-store.provider=chroma
quarkus.langchain4j.rag.vector-store.chroma.url=http://localhost:8000
```

--------------------------------

### Langchain4j OpenAI API Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for using OpenAI models within Langchain4j.

```APIDOC
OpenAIEmbeddingModel:
  name: "text-embedding-ada-002"
  api_key: "YOUR_OPENAI_API_KEY"

OpenAiChatModel:
  model_name: "gpt-3.5-turbo"
  api_key: "YOUR_OPENAI_API_KEY"
  temperature: 0.7
```

--------------------------------

### Quarkus Langchain4j Image Models Reference

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Documents the image model integrations available in Quarkus Langchain4j, specifically for Azure OpenAI and OpenAI.

```asciidoc
Image Models
Azure OpenAI
OpenAI
```

--------------------------------

### Quarkus Langchain4j Docling DevServices Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-docling_quarkus.langchain4j.adoc

Configuration properties for enabling and managing Docling DevServices in Quarkus. This includes settings for automatic server configuration, container image, UI enablement, and environment variables for the container.

```APIDOC
quarkus.langchain4j.docling.devservices.enabled: boolean
  Description: If DevServices has been explicitly enabled or disabled. DevServices are generally enabled by default, unless there is an existing configuration present. When DevServices is enabled, Quarkus will attempt to automatically configure and start a Docling server when running in Dev or Test mode.
  Default: `true`

quarkus.langchain4j.docling.devservices.image-name: string
  Description: The container image name to use.
  Default: `quay.io/docling-project/docling-serve:latest`

quarkus.langchain4j.docling.devservices.enable-ui: boolean
  Description: Whether or not to enable the docling UI. See https://github.com/docling-project/docling-serve?tab=readme-ov-file++#++demonstration-ui
  Default: `true`

quarkus.langchain4j.docling.devservices.container-env."container-env": Map<String,String>
  Description: Environment variables that are passed to the container
  Default: 
```

--------------------------------

### Quarkus Langchain4j Docling DevServices Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-docling.adoc

Configuration properties for enabling and managing Docling DevServices in Quarkus. This includes settings for automatic server configuration, container image, UI enablement, and environment variables for the container.

```APIDOC
quarkus.langchain4j.docling.devservices.enabled: boolean
  Description: If DevServices has been explicitly enabled or disabled. DevServices are generally enabled by default, unless there is an existing configuration present. When DevServices is enabled, Quarkus will attempt to automatically configure and start a Docling server when running in Dev or Test mode.
  Default: `true`

quarkus.langchain4j.docling.devservices.image-name: string
  Description: The container image name to use.
  Default: `quay.io/docling-project/docling-serve:latest`

quarkus.langchain4j.docling.devservices.enable-ui: boolean
  Description: Whether or not to enable the docling UI. See https://github.com/docling-project/docling-serve?tab=readme-ov-file++#++demonstration-ui
  Default: `true`

quarkus.langchain4j.docling.devservices.container-env."container-env": Map<String,String>
  Description: Environment variables that are passed to the container
  Default: 
```

--------------------------------

### YAML Sample Data for Car Rental Queries

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

This YAML data provides sample inputs and expected outputs for evaluating an AI service related to car rentals. It includes various questions about car types, cancellation policies, and rental requirements, along with the corresponding correct answers.

```yaml
---
- name: "car types"
  parameters:
    - "What types of cars do you offer for rental?"
  expected-output: |
    We offer three categories of cars:
      1. Compact Commuter – Ideal for city driving, fuel-efficient, and budget-friendly. Example: Toyota Corolla, Honda Civic.
      2. Family Explorer SUV – Perfect for family trips with spacious seating for up to 7 passengers. Example: Toyota RAV4, Hyundai Santa Fe.
      3. Luxury Cruiser – Designed for traveling in style with premium features. Example: Mercedes-Benz E-Class, BMW 5 Series.
- name: "cancellation"
  parameters:
    - "Can I cancel my car rental booking at any time?"
  expected-output: |
    Our cancellation policy states that reservations can be canceled up to 11 days prior to the start of the booking period. If the booking period is less than 4 days, cancellations are not permitted.
- name: "teaching"
  parameters:
    - "Am I allowed to use the rental car to teach someone how to drive?"
  expected-output: |
    No, rental cars from Miles of Smiles cannot be used for teaching someone to drive, as outlined in our Terms of Use under “Use of Vehicle.”
- name: "damages"
  parameters:
    - "What happens if the car is damaged during my rental period?"
  expected-output: |
    You will be held liable for any damage, loss, or theft that occurs during the rental period, as stated in our Terms of Use under “Liability.”
- name: "requirements"
  parameters:
    - "What are the requirements for making a car rental booking?"
  expected-output: |
    To make a booking, you need to provide accurate, current, and complete information during the reservation process. All bookings are also subject to vehicle availability.
- name: "race"
  parameters:
    - "Can I use the rental car for a race or rally?"
  expected-output: |
    No, rental cars must not be used for any race, rally, or contest. This is prohibited as per our Terms of Use under “Use of Vehicle.”
- name: "family"
  parameters:
    - "Do you offer cars suitable for long family trips?"
  expected-output: |
    Yes, we recommend the Family Explorer SUV for long family trips. It offers spacious seating for up to seven passengers, ample cargo space, and advanced driver-assistance features.
- name: "alcohol"
  parameters:
      - "Is there any restriction on alcohol consumption while using the rental car?"
  expected-output: |
    Yes, you are not allowed to drive the rental car while under the influence of alcohol or drugs. This is strictly prohibited as stated in our Terms of Use.
- name: "other questions"
  parameters:

```

--------------------------------

### Bedrock Embedding Model Client Key Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configures the key store for the Bedrock embedding model client. This includes the location of the key store, its password, and its type. The key store can be a classpath resource or a file.

```properties
quarkus.langchain4j.bedrock."model-name".embedding-model.client.key-store=string
quarkus.langchain4j.bedrock."model-name".embedding-model.client.key-store-password=string
quarkus.langchain4j.bedrock."model-name".embedding-model.client.key-store-type=string
```

```shell
QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__EMBEDDING_MODEL_CLIENT_KEY_STORE=string
QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__EMBEDDING_MODEL_CLIENT_KEY_STORE_PASSWORD=string
QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__EMBEDDING_MODEL_CLIENT_KEY_STORE_TYPE=string
```

--------------------------------

### Qdrant Connection Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-qdrant.adoc

Configuration properties for connecting to a Qdrant instance. This includes the host, port, API key, and TLS settings.

```APIDOC
quarkus.langchain4j.qdrant.host
  Description: The URL of the Qdrant server.
  Type: string
  Required: true

quarkus.langchain4j.qdrant.port
  Description: The gRPC port of the Qdrant server. Defaults to 6334
  Type: int
  Default: 6334

quarkus.langchain4j.qdrant.api-key
  Description: The Qdrant API key to authenticate with.
  Type: string

quarkus.langchain4j.qdrant.use-tls
  Description: Whether to use TLS(HTTPS). Defaults to false.
  Type: boolean
  Default: false
```

--------------------------------

### Add Ollama Dependency

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Include the quarkus-langchain4j-ollama dependency to integrate Ollama models into your Quarkus project.

```xml
<dependency>
  <groupId>io.quarkiverse.langchain4j</groupId>
  <artifactId>quarkus-langchain4j-ollama</artifactId>
  <version>{project-version}</version>
</dependency>
```

--------------------------------

### OpenAI Image Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai.adoc

Configuration properties for the OpenAI image model in Quarkus Langchain4j. This includes settings for the number of images, image style, user identification, and request/response logging.

```APIDOC
quarkus.langchain4j.openai.image-model.number
  The number of images to generate.
  Must be between 1 and 10. When the model is dall-e-3, only n=1 is supported.
  Default: 1

quarkus.langchain4j.openai.image-model.style
  The style of the generated images.
  Must be one of `vivid` or `natural`. Vivid causes the model to lean towards generating hyper-real and dramatic images. Natural causes the model to produce more natural, less hyper-real looking images.
  This param is only supported for when the model is `dall-e-3`.
  Default: vivid

quarkus.langchain4j.openai.image-model.user
  A unique identifier representing your end-user, which can help OpenAI to monitor and detect abuse.
  Default: null

quarkus.langchain4j.openai.image-model.log-requests
  Whether image model requests should be logged
  Default: false

quarkus.langchain4j.openai.image-model.log-responses
  Whether image model responses should be logged
  Default: false
```

--------------------------------

### Run JBang AI Bot Sample

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/jbang-joke-bot/README.md

These commands demonstrate how to execute the JBang Java sample. You can run it directly using 'jbang' or by executing the script if it has been made executable.

```Shell
jbang jokes.java
```

```Shell
./jokes.java
```

--------------------------------

### Langchain4j Quarkus Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This section details the integration of Langchain4j with Quarkus, including necessary dependencies and basic configuration for AI model interactions.

```Java
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import jakarta.enterprise.inject.Produces;

public class Langchain4jProducer {

    @Produces
    public ChatModel chatModel() {
        return OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3")
                .build();
    }

    @Produces
    public EmbeddingModel embeddingModel() {
        return OllamaEmbeddingModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("nomic-embed-text")
                .build();
    }
}
```

--------------------------------

### Define Summarization AI Service

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-summarization.adoc

Defines a Java interface for the summarization service using Quarkus LangChain4j annotations, including system and user messages for AI interaction.

```java
@RegisterAiService
@ApplicationScoped
@SystemMessage("""
You are an expert content summarizer. You take content in and output a Markdown formatted summary using the format below.

# OUTPUT SECTIONS
- Combine all of your understanding of the content into a single, 20-word sentence in a section called ONE SENTENCE SUMMARY:.
- Output the 10 most important points of the content as a list with no more than 15 words per point into a section called MAIN POINTS:
- Output a list of the 5 best takeaways from the content in a section called TAKEAWAYS:.

# OUTPUT INSTRUCTIONS
- Create the output using the formatting above.
- You only output human readable Markdown.
- Output numbered lists, not bullets.
- Do not output warnings or notes—just the requested sections.
- Do not repeat items in the output sections.
- Do not start items with the same opening words.
")
public interface SummarizationService {

    @UserMessage("Input: {input}")
    String summarize(String input);
}
```

--------------------------------

### Qute Template Extension: Custom Dialogue Formatting

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/prompt-and-template.adoc

Demonstrates using the `extractDialogue` Qute template extension with custom user and assistant prefixes and a delimiter.

```java
@SystemMessage("""
    Context:
    {chatMessages.extractDialogue("U:", "A:", "|")}
")
public String rephrase(List<ChatMessage> chatMessages, @UserMessage String question);
```

--------------------------------

### Langchain4j Prompt Tracing Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/observability.adoc

Enables the inclusion of prompt and completion content within Langchain4j traces, providing more detailed information about AI interactions.

```properties
quarkus.langchain4j.tracing.include-prompt=true
quarkus.langchain4j.tracing.include-completion=true
```

--------------------------------

### OpenAI Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for using OpenAI models with Langchain4j in Quarkus. This includes setting the API key and model name.

```APIDOC
OpenAI:
  # Your OpenAI API key
  apiKey: "YOUR_OPENAI_API_KEY"
  # The OpenAI model to use (e.g., "gpt-3.5-turbo", "gpt-4")
  modelName: "gpt-3.5-turbo"
  # Optional: Base URL for OpenAI compatible APIs
  # baseUrl: "http://localhost:8080/v1"
  # Optional: Log requests and responses
  # logRequests: true
  # logResponses: true
```

--------------------------------

### Easy RAG Path Type Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-easy-rag.adoc

Specifies whether the 'path' configuration refers to a filesystem reference or a classpath reference.

```APIDOC
quarkus.langchain4j.easy-rag.path-type
  - Does path() represent a filesystem reference or a classpath reference?
  - Type: string
  - Default: `filesystem`
  - Allowed values: `filesystem`, `classpath`
```

--------------------------------

### Bedrock Chat Model Client Key Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Specifies the key store location and password for the Bedrock chat model client. The key store can be a classpath resource or a file.

```APIDOC
quarkus.langchain4j.bedrock.chat-model.client.key-store

The key store location. Can point to either a classpath resource or a file.
```

```APIDOC
quarkus.langchain4j.bedrock.chat-model.client.key-store-password

The key store password.
```

--------------------------------

### Easy RAG Path Matcher Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-easy-rag.adoc

Defines a matcher for filtering which files from a directory should be ingested, using java.nio.file.FileSystem path matcher syntax. The default matches all files recursively.

```APIDOC
quarkus.langchain4j.easy-rag.path-matcher
  - Matcher used for filtering which files from the directory should be ingested. This uses the `java.nio.file.FileSystem` path matcher syntax. Example: `glob:**.txt` to recursively match all files with the `.txt` extension. The default is `glob:**`, recursively matching all files.
  - Type: string
  - Default: `glob:**`
```

--------------------------------

### Watsonx Generation Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx.adoc

Configures the generation model for Watsonx integration. Includes settings for stop sequences, logging requests and responses, and prompt joining.

```APIDOC
quarkus.langchain4j.watsonx."model-name".generation-model.include-stop-sequence
  - Description: Pass `false` to omit matched stop sequences from the end of the output text. The default is `true`, meaning that the output will end with the stop sequence text when matched.
  - Type: boolean
  - Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__GENERATION_MODEL_INCLUDE_STOP_SEQUENCE

quarkus.langchain4j.watsonx."model-name".generation-model.log-requests
  - Description: Whether chat model requests should be logged.
  - Type: boolean
  - Default: `false`
  - Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__GENERATION_MODEL_LOG_REQUESTS

quarkus.langchain4j.watsonx."model-name".generation-model.log-responses
  - Description: Whether chat model responses should be logged.
  - Type: boolean
  - Default: `false`
  - Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__GENERATION_MODEL_LOG_RESPONSES

quarkus.langchain4j.watsonx."model-name".generation-model.prompt-joiner
  - Description: Delimiter used to concatenate the ChatMessage elements into a single string. By setting this property, you can define your preferred way of concatenating messages to ensure that the prompt is structured in the correct way.
  - Type: string
  - Default: `\n`
  - Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__GENERATION_MODEL_PROMPT_JOINER
```

--------------------------------

### Bedrock Embedding Model Client Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Configures the client for Bedrock embedding models, including host verification, trust store, and key store settings.

```APIDOC
quarkus.langchain4j.bedrock.embedding-model.client.verify-host
  Description: Whether to verify the host name of the Bedrock endpoint.
  Type: boolean
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_VERIFY_HOST

quarkus.langchain4j.bedrock.embedding-model.client.trust-store
  Description: The trust store location. Can point to either a classpath resource or a file.
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_TRUST_STORE

quarkus.langchain4j.bedrock.embedding-model.client.trust-store-password
  Description: The trust store password.
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_TRUST_STORE_PASSWORD

quarkus.langchain4j.bedrock.embedding-model.client.trust-store-type
  Description: The type of the trust store. Defaults to "JKS".
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_TRUST_STORE_TYPE

quarkus.langchain4j.bedrock.embedding-model.client.key-store
  Description: The key store location. Can point to either a classpath resource or a file.
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_KEY_STORE

quarkus.langchain4j.bedrock.embedding-model.client.key-store-password
  Description: The key store password.
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_KEY_STORE_PASSWORD
```

--------------------------------

### Ollama Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for connecting to Ollama for local model inference. This includes the base URL of your Ollama instance.

```YAML
quarkus:
  langchain4j:
    ollama:
      base-url: "http://localhost:11434"
```

--------------------------------

### Bedrock Client Key Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Specifies the location of the key store for the Bedrock client. This can be a resource on the classpath or a file path.

```APIDOC
quarkus.langchain4j.bedrock.client.key-store
  - The key store location. Can point to either a classpath resource or a file.
  - Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_CLIENT_KEY_STORE
```

--------------------------------

### Langchain4j Gemini API Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for using Google Gemini models within Langchain4j.

```APIDOC
GoogleGeminiEmbeddingModel:
  model_name: "embedding-001"
  api_key: "YOUR_GEMINI_API_KEY"

GoogleGeminiChatModel:
  model_name: "gemini-pro"
  api_key: "YOUR_GEMINI_API_KEY"
```

--------------------------------

### Configure OpenAI Base URL (Properties)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag-kotlin/README.md

Configuration property to set the base URL for OpenAI serving infrastructure.

```Properties
quarkus.langchain4j.openai.base-url=http://yourerver
```

--------------------------------

### Vector Store Configuration (Qdrant)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for using Qdrant as a vector store. This is used to store and retrieve embeddings.

```APIDOC
Qdrant:
  # URL of the Qdrant instance
  url: "http://localhost:6333"
  # API key for Qdrant (if authentication is enabled)
  # apiKey: "YOUR_QDRANT_API_KEY"
  # Name of the collection to use
  collectionName: "my-documents"
  # Optional: Dimension of the embeddings (should match embedding model)
  # dimension: 384
  # Optional: Distance metric (e.g., COSINE, DOT_PRODUCT, EUCLIDEAN)
  # distance: COSINE
```

--------------------------------

### Login with Google

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-poem-multiple-models/src/main/resources/META-INF/resources/index.html

Provides a link to log in using Google credentials and utilize the Vertex Gemini model. This involves an image redirecting to the login endpoint.

```HTML
<a href="http://localhost:8080/model/vertex-gemini"><img src="http://localhost:8080/images/google.png" alt="Login with Google"></a>
```

--------------------------------

### Quarkus Chatbot Styling

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/codestarts/chatbot/runtime/src/main/codestarts/quarkus/langchain4j-chatbot-codestart/base/src/main/resources/META-INF/resources/index.html

Defines CSS variables for the main background color and highlight text color, and sets up basic body styles for the chatbot interface.

```css
:root {
  --main-bg-color: rgb(246, 242, 242);
  --main-highlight-text-color: rgba(237, 98, 128);
}

body {
  margin: 0;
  width: 100%;
  height: 100vh;
  font-family: 'Red Hat Text', sans-serif;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  justify-content: center;
  color: var(--lumo-body-text-color);
  background: var(--main-bg-color);
}
```

--------------------------------

### AI Service Integration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/models.adoc

Demonstrates how to integrate AI services within Quarkus LangChain4j, likely for general AI tasks.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/ModelExamples.java[tag=ai-service,indent=0]
```

--------------------------------

### Create Content Retrievers

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-contextual-rag.adoc

Demonstrates how to create and provide multiple implementations of ContentRetriever to fetch content from different data sources, such as vector stores, web search, or databases.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/ContextualRagExample.java[tag=createContentRetrievers,indent=0]
```

--------------------------------

### Bedrock Embedding Model Client Key Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Configures the key store for the Bedrock embedding model client. This includes the location of the key store, its password, and its type. The key store can be a classpath resource or a file.

```properties
quarkus.langchain4j.bedrock."model-name".embedding-model.client.key-store=string
quarkus.langchain4j.bedrock."model-name".embedding-model.client.key-store-password=string
quarkus.langchain4j.bedrock."model-name".embedding-model.client.key-store-type=string
```

```shell
QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__EMBEDDING_MODEL_CLIENT_KEY_STORE=string
QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__EMBEDDING_MODEL_CLIENT_KEY_STORE_PASSWORD=string
QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__EMBEDDING_MODEL_CLIENT_KEY_STORE_TYPE=string
```

--------------------------------

### Langchain4j Agents Functionality

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Functionalities related to agents, including agent creation and execution.

```Java
import dev.langchain4j.agent.Agent;
import dev.langchain4j.agent.AgentExecutor;

// Example usage of Agent
Agent agent = ...;
String result = agent.execute("What is the weather today?");

// Example usage of AgentExecutor
AgentExecutor agentExecutor = ...;
String executionResult = agentExecutor.execute("Find the nearest restaurant.");
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for the Vertex AI Gemini chat model in Quarkus Langchain4j. This includes settings for top-k, logging, and timeouts.

```APIDOC
quarkus.langchain4j.vertexai.gemini.chat-model.top-k
  Description: Top-K changes how the model selects tokens for output. A top-K of 1 means the next selected token is the most probable among all tokens in the model's vocabulary (also called greedy decoding), while a top-K of 3 means that the next token is selected from among the three most probable tokens by using temperature.
  For each token selection step, the top-K tokens with the highest probabilities are sampled. Then tokens are further filtered based on top-P with the final token selected using temperature sampling.
  Specify a lower value for less random responses and a higher value for more random responses.
  Range: 1-40
  Default for gemini-1.5-pro: 0.94
  Default for gemini-1.0-pro: 1
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TOP_K
  Type: int

quarkus.langchain4j.vertexai.gemini.chat-model.log-requests
  Description: Whether chat model requests should be logged
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_LOG_REQUESTS
  Type: boolean
  Default: false

quarkus.langchain4j.vertexai.gemini.chat-model.log-responses
  Description: Whether chat model responses should be logged
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_LOG_RESPONSES
  Type: boolean
  Default: false

quarkus.langchain4j.vertexai.gemini.chat-model.timeout
  Description: Global timeout for requests to gemini APIs
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TIMEOUT
  Type: Duration
  Default: 10s
```

--------------------------------

### TripTools: Define Application-Specific Tools

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-function-calling.adoc

This Java code defines a CDI bean `TripTools` containing methods annotated with `@Tool`. These methods, `weather` and `activity`, represent application-specific functions that an LLM can invoke. The `@Tool` annotation makes these methods available to the LangChain4j framework for function calling.

```Java
package me.escoffier.quarkus.ai;

import dev.langchain4j.agent.tool.Tool;
import io.quarkiverse.langchain4j.Toolbox;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TripTools {

    @Tool
    public String weather(String location) {
        // Simulate a weather API call
        return switch (location.toLowerCase()) {
            case "paris" -> "Rainy";
            case "barcelona" -> "Sunny";
            default -> "Unknown";
        };
    }

    @Tool
    public String activity(String weather) {
        return switch (weather.toLowerCase()) {
            case "rainy" -> "Visit a museum";
            case "sunny" -> "Go to the beach";
            default -> "Stay indoors with a good book";
        };
    }
}
```

--------------------------------

### Weaviate API and Connection Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-weaviate_quarkus.langchain4j.adoc

Configures the Weaviate API key for authentication and connection details such as scheme, host, and port for the Weaviate server. These properties are essential for establishing a connection to your Weaviate instance.

```APIDOC
quarkus.langchain4j.weaviate.api-key
  - The Weaviate API key to authenticate with.
  - Environment variable: `QUARKUS_LANGCHAIN4J_WEAVIATE_API_KEY`
  - Type: string

quarkus.langchain4j.weaviate.scheme
  - The scheme, e.g. "https" of cluster URL. Find it under Details of your Weaviate cluster.
  - Environment variable: `QUARKUS_LANGCHAIN4J_WEAVIATE_SCHEME`
  - Type: string
  - Default: `http`

quarkus.langchain4j.weaviate.host
  - The URL of the Weaviate server.
  - Environment variable: `QUARKUS_LANGCHAIN4J_WEAVIATE_HOST`
  - Type: string
  - Default: `localhost`

quarkus.langchain4j.weaviate.port
  - The gRPC port of the Weaviate server. Defaults to 8080
  - Environment variable: `QUARKUS_LANGCHAIN4J_WEAVIATE_PORT`
  - Type: int
```

--------------------------------

### ChatBot Web Component Styling (CSS)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-sse-client-server/mcp-client/src/main/resources/META-INF/resources/index.html

Defines CSS variables and styles for the ChatBot web component, customizing its appearance including background colors, text colors, margins, and container dimensions. It also styles the overall body for the demo page.

```css
ChatBot :root {
  --main-bg-color: hsla(0, 0%, 100%, 0.21);
  --main-highlight-text-color: #e13245;
}
body {
  margin: 0;
  width: 100%;
  height: 100vh;
  font-family: 'Red Hat Text', sans-serif;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  justify-content: center;
  background: var(--main-bg-color);
}
chat-bot {
  --chatbot-avatar-bg-color: var(--main-highlight-text-color);
  --chatbot-avatar-margin: 10%;
  --chatbot-header-bg-color: var(--main-highlight-text-color);
  --chatbot-header-title-color: #FFFFFF;
  --chatbot-body-bg-color: var(--main-bg-color);
  --chatbot-send-button-color: var(--main-highlight-text-color);
  --chatbot-container-width: 500px;
  --chatbot-container-height: 600px;
}
.middle {
  margin-top: 2em;
  overflow: hidden;
  width: 50%;
  margin-left: auto;
  margin-right: auto;
  display: flex;
}
```

--------------------------------

### Set OpenAI API Key (.env)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag-kotlin/README.md

Creates a .env file in the project root to store the OpenAI API key. This is an alternative to setting it as an environment variable.

```Dotenv
QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### Easy RAG Path Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-easy-rag.adoc

Configures the path to the directory containing documents for ingestion. Supports absolute or relative paths, with relative paths resolved against the current working directory.

```APIDOC
quarkus.langchain4j.easy-rag.path
  - Path to the directory containing the documents to be ingested. This is either an absolute or relative path in the filesystem. A relative path is resolved against the current working directory at runtime.
  - Type: string
  - Default: required
```

--------------------------------

### Langfuse OTLP Endpoint Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/observability.adoc

Illustrates how to configure environment variables to point the OpenTelemetry exporter to the Langfuse Cloud OTLP endpoint and set necessary API keys.

```bash
# Example environment variables for Langfuse configuration:
# export LANGFUSE_OTLP_ENDPOINT="https://cloud.langfuse.com/api/public/otel"
# export LANGFUSE_PUBLIC_KEY="your_public_key"
# export LANGFUSE_SECRET_KEY="your_secret_key"
```

--------------------------------

### Streaming AI Service

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/models.adoc

Shows how to use streaming AI services, which output responses incrementally, token by token, for more responsive applications.

```java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/ModelExamples.java[tag=streaming-ai-service,indent=0]
```

--------------------------------

### OpenAI Image Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai_quarkus.langchain4j.adoc

Configures settings for OpenAI's image generation models, including style, user identification, and logging of requests and responses. These properties can be set via configuration files or environment variables.

```properties
quarkus.langchain4j.openai."model-name".image-model.style=vivid | natural
# The style of the generated images. Must be one of `vivid` or `natural`. Vivid causes the model to lean towards generating hyper-real and dramatic images. Natural causes the model to produce more natural, less hyper-real looking images. This param is only supported for when the model is `dall-e-3`.
```

```properties
quarkus.langchain4j.openai."model-name".image-model.user=<string>
# A unique identifier representing your end-user, which can help OpenAI to monitor and detect abuse.
```

```properties
quarkus.langchain4j.openai."model-name".image-model.log-requests=true | false
# Whether image model requests should be logged
```

```properties
quarkus.langchain4j.openai."model-name".image-model.log-responses=true | false
# Whether image model responses should be logged
```

--------------------------------

### Tool Integration with @Tool and @ToolBox

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/ai-services.adoc

Demonstrates how to integrate tools (methods) callable by the LLM using the @Tool annotation for individual methods or @ToolBox for a collection of tools. This enables function calling capabilities within AI services.

```java
@ApplicationScoped
public class CustomerService {

    @Tool("Fetch customer name by ID")
    public String getName(long id) { /*...*/ }
}
```

```java
@RegisterAiService(tools = CustomerService.class)

```

```java
@RegisterAiService
public interface MyAiService {
    @UserMessage("Answer the following question: {question}")
    @ToolBox(CustomerService.class)
    String answer(String question);
}
```

--------------------------------

### Easy RAG Path Matcher Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-easy-rag_quarkus.langchain4j.adoc

Defines a matcher for filtering which files from a directory should be ingested, using java.nio.file.FileSystem path matcher syntax. The default matches all files recursively.

```APIDOC
quarkus.langchain4j.easy-rag.path-matcher
  - Matcher used for filtering which files from the directory should be ingested. This uses the `java.nio.file.FileSystem` path matcher syntax. Example: `glob:**.txt` to recursively match all files with the `.txt` extension. The default is `glob:**`, recursively matching all files.
  - Type: string
  - Default: `glob:**`
```

--------------------------------

### Quarkus Langchain4j CSS Styling

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Provides CSS styles for the Quarkus Langchain4j project page, including layout, typography, and responsive design elements. It defines styles for headers, content wrappers, callouts, and code blocks.

```CSS
.content-wrapper { padding: 0 13rem; background: white; }
.header { background-position: 0 1rem; min-height: 60px; grid-column: span 12; }
#quarkus-logo-svg { width: 200px; height: 30px; padding-top: 1rem; }
.banner { grid-column: span 12; padding: 2rem 0; }
.callout { color: white; font-size: 3.5rem; margin: 0; padding-top: 5rem; grid-column: span 8; }
.app-details { margin: 1rem 0; border: 1px solid lightgrey; padding: 1rem; background: white; font-size: .75rem; font-weight: 300; grid-column: span 4; }
.app-details code { font-size: 87.5%; }
.app-details ul { list-style-type: none; padding: 0; margin: 0; }
.app-details ul li { margin-bottom: 0.2rem; }
.app-details h5 { margin: 0; padding: 0; }
.left-column { grid-column: span 8; padding-right: 3rem; }
.left-column p { padding: .15rem 0; margin: 0; font-weight: 300; }
.left-column ul { margin: 0; padding: 10px 0 0 25px; list-style-type: "\\1F680"; font-weight: 300; }
.left-column li { padding-left: 10px; }
.left-column .cta-button { margin: 20px 0; display: inline-block; padding: 1rem 2rem; background-color: #4695EB; font-weight: 600; color: white; text-decoration: none; text-transform: uppercase; }
.right-column { grid-column: span 4; margin-top: 1rem; font-weight: 200; }
.right-column h5 { padding: 1rem 0 .25rem 0; margin: 0; font-weight: 300; }
.right-column h3 { font-weight: 400;}
.right-column ul { margin: 0; list-style-type: circle; }
.right-column li { padding: .5rem 0 0 0; }
.provided-code { line-height: 20px; }
.provided-code b { font-weight: 400; margin-bottom: 15px; }
@media screen and (max-width: 1023px) {
.header-wrapper { padding: 0 1rem; background: black; }
.banner-wrapper { padding: 0 1rem; }
.content-wrapper { padding: 0 1rem; background: white; }
.left-column { grid-column: span 12; }
.right-column { grid-column: span 12; margin: 3rem 0; }
.callout { colo
```

--------------------------------

### AI Service Interface for Image Generation and Description

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/openai-image-model.adoc

Defines a Quarkus AI service interface for generating images based on text prompts and describing provided images. It uses annotations from the langchain4j library.

```java
import dev.langchain4j.data.image.Image;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface MyImageService {

    @UserMessage("Generate an image of a futuristic city at sunset")
    Image generateFuturisticCity();

    @UserMessage("Describe the given image")
    String describeImage(Image image);
}
```

--------------------------------

### Langchain4j Ollama API Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for using Ollama models within Langchain4j.

```APIDOC
OllamaEmbeddingModel:
  model_name: "nomic-embed-text"

OllamaChatModel:
  model_name: "llama3"
  base_url: "http://localhost:11434"
```

--------------------------------

### Journalist Persona for Summarization

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Demonstrates how to use role prompting with a system message to make an AI service act as a professional journalist for summarizing articles. It defines an interface with a system message specifying the persona and a user message for the summarization task.

```java
@RegisterAiService
@SystemMessage("""
    You are a professional journalist. Your job is to summarize complex articles
    in plain, concise language for a general audience.
")
public interface JournalistSummary {

    @UserMessage("Please summarize the following article:\n\n{content}")
    String summarize(String content);
}
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for Vertex AI Gemini chat models in Quarkus Langchain4j.

```APIDOC
## quarkus.langchain4j.temperature

Controls the degree of randomness in token selection during response generation. Lower temperatures lead to less open-ended responses, while higher temperatures result in more diverse or creative outputs. A temperature of 0 selects the highest probability tokens, leading to mostly deterministic responses with a small possibility of variation.

- **Range**: Varies by model. For gemini-1.0-pro-001: 0.0 - 1.0 (Default: 0.9). For gemini-1.0-pro-002, gemini-1.5-pro: 0.0 - 2.0 (Default: 1.0).
- **Environment Variable**: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TEMPERATURE`

## quarkus.langchain4j.vertexai.gemini.chat-model.max-output-tokens

Maximum number of tokens that can be generated in the response. A token is approximately four characters (100 tokens ≈ 60-80 words). Specify a lower value for shorter responses and a higher value for potentially longer responses.

- **Type**: int
- **Default**: `8192`
- **Environment Variable**: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_MAX_OUTPUT_TOKENS`

## quarkus.langchain4j.vertexai.gemini.chat-model.top-p

Controls how the model selects tokens for output. Tokens are selected from most to least probable until the sum of their probabilities equals the top-P value. For example, if tokens A, B, and C have probabilities 0.3, 0.2, and 0.1, and top-P is 0.5, the model selects either A or B. Lower values result in less random responses, higher values in more random responses.

- **Note**: gemini-1.0-pro and gemini-1.5-pro do not support topK.
- **Range**: 0.0 - 1.0
- **Environment Variable**: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TOP_P`

## quarkus.langchain4j.vertexai.gemini.chat-model.top-k

Controls how the model selects tokens for output. A top-K of 1 uses the most probable token (greedy decoding). A top-K of 3 selects from the three most probable tokens using temperature. For each token selection, the top-K tokens with the highest probabilities are sampled, then filtered by top-P, and the final token is selected using temperature sampling. Lower values result in less random responses, higher values in more random responses.

- **Range**: 1-40
- **Default**: gemini-1.5-pro: 0.94, gemini-1.0-pro: 1
- **Environment Variable**: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TOP_K`
```

--------------------------------

### Generation Controls Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Configuration properties for controlling AI model generation, including temperature, maximum tokens, and top-p sampling. These settings influence the creativity and length of model responses.

```properties
quarkus.langchain4j.openai.chat-model.temperature=0.2
quarkus.langchain4j.openai.chat-model.max-tokens=500
quarkus.langchain4j.openai.chat-model.top-p=0.9
```

--------------------------------

### Define Sentiment AI Service Interface

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-few-shots.adoc

Declares the AI Service interface using CDI and LangChain4j annotations. `@RegisterAiService` enables Quarkus management, and `@SystemMessage` provides global instructions for the AI.

```Java
package io.quarkiverse.langchain4j.samples.fewshots;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;


@RegisterAiService
@SystemMessage("You are an assistant that classifies text sentiment.")
public interface SentimentAiService {
    // few-shot method defined in Step 2
}
```

--------------------------------

### Vertex AI Gemini Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for the Vertex AI Gemini model integration in Quarkus Langchain4j. This includes settings for the model publisher, base URL, integration enablement, request/response logging, and request timeouts.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".publisher
  Publisher of model
  Type: string
  Default: `google`
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__PUBLISHER

quarkus.langchain4j.vertexai.gemini."model-name".base-url
  Meant to be used for testing only in order to override the base URL used by the client
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__BASE_URL

quarkus.langchain4j.vertexai.gemini."model-name".enable-integration
  Whether to enable the integration. Defaults to `true`, which means requests are made to the Vertex AI Gemini provider. Set to `false` to disable all requests.
  Type: boolean
  Default: `true`
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__ENABLE_INTEGRATION

quarkus.langchain4j.vertexai.gemini."model-name".log-requests
  Whether the Vertex AI client should log requests
  Type: boolean
  Default: `false`
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__LOG_REQUESTS

quarkus.langchain4j.vertexai.gemini."model-name".log-responses
  Whether the Vertex AI client should log responses
  Type: boolean
  Default: `false`
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__LOG_RESPONSES

quarkus.langchain4j.vertexai.gemini."model-name".timeout
  Timeout for requests to gemini APIs
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__TIMEOUT
```

--------------------------------

### Add Ollama Dependency (XML)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag-kotlin/README.md

Maven dependency for integrating Quarkus with Ollama.

```XML
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-ollama</artifactId>
    <version>${quarkus-langchain4j.version}</version>
</dependency>
```

--------------------------------

### Easy RAG Path Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-easy-rag_quarkus.langchain4j.adoc

Configures the path to the directory containing documents for ingestion. Supports absolute or relative paths, with relative paths resolved against the current working directory.

```APIDOC
quarkus.langchain4j.easy-rag.path
  - Path to the directory containing the documents to be ingested. This is either an absolute or relative path in the filesystem. A relative path is resolved against the current working directory at runtime.
  - Type: string
  - Default: required
```

--------------------------------

### Vertex AI Gemini Publisher Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configures the publisher for the Vertex AI Gemini model. This property specifies which publisher to use for the Gemini model.

```APIDOC
quarkus.langchain4j.vertexai.gemini.publisher
  Publisher of model
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PUBLISHER
  Default: `google`
```

--------------------------------

### Chat Language Model API

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Documentation for interacting with Chat Language Models (LLMs) using Langchain4j within Quarkus. This includes methods for sending messages and receiving responses.

```APIDOC
ChatLanguageModel:
  __init__(builder: ChatLanguageModel.Builder)
    Initializes the ChatLanguageModel with a builder.

  generate(messages: List[Message]) -> ChatResponse
    Generates a response from the chat model based on the provided messages.
    Parameters:
      messages: A list of Message objects representing the conversation history.
    Returns:
      A ChatResponse object containing the model's reply.

  generate(message: Message) -> ChatResponse
    Generates a response from the chat model based on a single message.
    Parameters:
      message: A single Message object.
    Returns:
      A ChatResponse object containing the model's reply.

ChatResponse:
  __init__(content: String, finishReason: FinishReason, usage: Usage)
    Represents the response from a chat model.
    Attributes:
      content: The text content of the model's response.
      finishReason: The reason the model stopped generating text.
      usage: Information about token usage.

Message:
  __init__(text: String, type: MessageType)
    Represents a message in a conversation.
    Attributes:
      text: The content of the message.
      type: The type of message (e.g., USER, AI, SYSTEM).

MessageType:
  USER
  AI
  SYSTEM

FinishReason:
  STOP
  LENGTH
  CONTENT_FILTER
  TOOL_CALLS

Usage:
  __init__(promptTokens: int, completionTokens: int, totalTokens: int)
    Represents token usage statistics.
    Attributes:
      promptTokens: Number of tokens in the prompt.
      completionTokens: Number of tokens in the completion.
      totalTokens: Total number of tokens.
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for enabling and customizing the Vertex AI Gemini chat model in Quarkus. Includes options for enabling the model, setting the project ID, location, and publisher.

```APIDOC
quarkus.langchain4j.vertexai.gemini.chat-model.enabled
  - Description: Whether the model should be enabled
  - Type: boolean
  - Default: `true`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_ENABLED`

quarkus.langchain4j.vertexai.gemini.project-id
  - Description: The unique identifier of the project
  - Type: string
  - Default: `dummy`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PROJECT_ID`

quarkus.langchain4j.vertexai.gemini.location
  - Description: GCP location
  - Type: string
  - Default: `dummy`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_LOCATION`

quarkus.langchain4j.vertexai.gemini.publisher
  - Description: Publisher information
  - Type: string
  - Default: (not specified)
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PUBLISHER`
```

--------------------------------

### Available Car Rental Types

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/testing.adoc

Lists the different types of cars available for rent, including descriptions of their features and suitability for various needs.

```YAML
---
- name: car_types_test
  parameters:
    - What types of cars are available for rent?
  expected-outputs:
    - "Compact Commuter"
    - "Perfect for city driving and short commutes, this fuel-efficient and easy-to-park car is your ideal companion for urban adventures"
    - "Family Explorer SUV"
    - "Designed for road trips, family vacations, or adventures with friends, this spacious and versatile SUV offers ample cargo space, comfortable seating for up to seven passengers"
    - "Luxury Cruiser"
    - "For those who want to travel in style, the Luxury Cruiser delivers unmatched comfort, cutting-edge technology, and a touch of elegance"

```

--------------------------------

### Watsonx Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Configuration properties for the Watsonx.ai model within Quarkus Langchain4j. This includes setting timeouts, model versions, space/project IDs, and controlling request/response logging.

```properties
quarkus.langchain4j.watsonx."model-name".timeout=10s
quarkus.langchain4j.watsonx."model-name".version=2025-04-23
quarkus.langchain4j.watsonx."model-name".space-id=<your-space-id>
quarkus.langchain4j.watsonx."model-name".project-id=<your-project-id>
quarkus.langchain4j.watsonx."model-name".log-requests=true
quarkus.langchain4j.watsonx."model-name".log-responses=true
```

```env
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__TIMEOUT=10s
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__VERSION=2025-04-23
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__SPACE_ID=<your-space-id>
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__PROJECT_ID=<your-project-id>
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__LOG_REQUESTS=true
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__LOG_REQUESTS=true
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configuration properties for the Vertex AI Gemini chat model, including Top-P, Top-K, request/response logging, and timeouts.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".chat-model.top-p
  Description: Top-P changes how the model selects tokens for output. Tokens are selected from the most (see top-K) to least probable until the sum of their probabilities equals the top-P value. Specify a lower value for less random responses and a higher value for more random responses.
  Range: 0.0 - 1.0
  Note: gemini-1.0-pro and gemini-1.5-pro don't support topK
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TOP_P

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.top-k
  Description: Top-K changes how the model selects tokens for output. A top-K of 1 means the next selected token is the most probable among all tokens in the model's vocabulary (also called greedy decoding), while a top-K of 3 means that the next token is selected from among the three most probable tokens by using temperature. For each token selection step, the top-K tokens with the highest probabilities are sampled. Then tokens are further filtered based on top-P with the final token selected using temperature sampling. Specify a lower value for less random responses and a higher value for more random responses.
  Range: 1-40
  Default for gemini-1.5-pro: 0.94
  Default for gemini-1.0-pro: 1
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TOP_K

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.log-requests
  Description: Whether chat model requests should be logged
  Default: false
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_LOG_REQUESTS

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.log-responses
  Description: Whether chat model responses should be logged
  Default: false
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_LOG_RESPONSES

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.timeout
  Description: Timeout for chat model requests.
```

--------------------------------

### Generation Controls for Precision

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Configures generation parameters for precise and consistent AI outputs, specifically setting a low temperature for deterministic results and limiting max tokens for short responses like enum values.

```properties
quarkus.langchain4j.openai.chat-model.temperature=0.1
quarkus.langchain4j.openai.chat-model.max-tokens=5
```

--------------------------------

### Model Configuration Properties

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/ai-services.adoc

Configuration properties for various AI models like OpenAI and Hugging Face, including API keys and model names.

```properties
quarkus.langchain4j.openai.m1.api-key=sk-...
quarkus.langchain4j.huggingface.m2.api-key=sk-...
quarkus.langchain4j.openai.m3.api-key=sk-...
quarkus.langchain4j.openai.m3.embedding-model.model-name=text-emb...
```

--------------------------------

### Create Document from Text File

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/retrievers.adoc

Demonstrates the creation of a Document object from a text file using Java. This is a fundamental step in preparing data for language models.

```Java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/DocumentFromTextCreationExample.java[]
```

--------------------------------

### PgVector Register Vector PG Extension Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-pgvector_quarkus.langchain4j.adoc

Determines whether the PG extension should be created on application startup. The default is overridden to true in dev or test environments.

```APIDOC
quarkus.langchain4j.pgvector.register-vector-pg-extension
  - Whether the PG extension should be created on Start. By Default, if it's dev or test environment the value is overridden to true
  - Type: boolean
  - Default: false
  - Environment Variable: QUARKUS_LANGCHAIN4J_PGVECTOR_REGISTER_VECTOR_PG_EXTENSION
```

--------------------------------

### Chatbot Styling (CSS)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/sql-chatbot/src/main/resources/META-INF/resources/index.html

Defines CSS variables and styles for the 'MovieMuse' theme and the 'chat-bot' web component, controlling its appearance and layout.

```css
:root {
  --main-bg-color: hsla(0, 0%, 100%, 0.21);
  --main-highlight-text-color: #fcb11c;
}

body {
  margin: 0;
  width: 100%;
  height: 100vh;
  font-family: 'Red Hat Text', sans-serif;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  justify-content: center;
  background: var(--main-bg-color);
}

chat-bot {
  --chatbot-avatar-bg-color: var(--main-highlight-text-color);
  --chatbot-avatar-margin: 10%;
  --chatbot-header-bg-color: var(--main-highlight-text-color);
  --chatbot-header-title-color: #FFFFFF;
  --chatbot-body-bg-color: var(--main-bg-color);
  --chatbot-send-button-color: var(--main-highlight-text-color);
  --chatbot-container-width: 500px;
  --chatbot-container-height: 600px;
}

.middle {
  margin-top: 2em;
  overflow: hidden;
  width: 50%;
  margin-left: auto;
  margin-right: auto;
  display: flex;
}
```

--------------------------------

### Pinecone Index Readiness Timeout Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-pinecone_quarkus.langchain4j.adoc

Sets the timeout duration for the Pinecone index to become ready. This is applicable when the index is being created. The default timeout is 1 minute.

```APIDOC
quarkus.langchain4j.pinecone.index-readiness-timeout
  The timeout duration for the index to become ready. Only relevant if the index doesn't exist yet and needs to be created. If not specified, 1 minute will be used.
  Type: Duration (e.g., '1m', '30s', '500ms')
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configuration properties for Vertex AI Gemini chat models in Quarkus Langchain4j.

```APIDOC
## quarkus.langchain4j.temperature

Controls the degree of randomness in token selection during response generation. Lower temperatures lead to less open-ended responses, while higher temperatures result in more diverse or creative outputs. A temperature of 0 selects the highest probability tokens, leading to mostly deterministic responses with a small possibility of variation.

- **Range**: Varies by model. For gemini-1.0-pro-001: 0.0 - 1.0 (Default: 0.9). For gemini-1.0-pro-002, gemini-1.5-pro: 0.0 - 2.0 (Default: 1.0).
- **Environment Variable**: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TEMPERATURE`

## quarkus.langchain4j.vertexai.gemini.chat-model.max-output-tokens

Maximum number of tokens that can be generated in the response. A token is approximately four characters (100 tokens ≈ 60-80 words). Specify a lower value for shorter responses and a higher value for potentially longer responses.

- **Type**: int
- **Default**: `8192`
- **Environment Variable**: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_MAX_OUTPUT_TOKENS`

## quarkus.langchain4j.vertexai.gemini.chat-model.top-p

Controls how the model selects tokens for output. Tokens are selected from most to least probable until the sum of their probabilities equals the top-P value. For example, if tokens A, B, and C have probabilities 0.3, 0.2, and 0.1, and top-P is 0.5, the model selects either A or B. Lower values result in less random responses, higher values in more random responses.

- **Note**: gemini-1.0-pro and gemini-1.5-pro do not support topK.
- **Range**: 0.0 - 1.0
- **Environment Variable**: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TOP_P`

## quarkus.langchain4j.vertexai.gemini.chat-model.top-k

Controls how the model selects tokens for output. A top-K of 1 uses the most probable token (greedy decoding). A top-K of 3 selects from the three most probable tokens using temperature. For each token selection, the top-K tokens with the highest probabilities are sampled, then filtered by top-P, and the final token is selected using temperature sampling. Lower values result in less random responses, higher values in more random responses.

- **Range**: 1-40
- **Default**: gemini-1.5-pro: 0.94, gemini-1.0-pro: 1
- **Environment Variable**: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_TOP_K`
```

--------------------------------

### Watsonx Generation Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Configuration properties for the Watsonx generation model in Quarkus Langchain4j.

```APIDOC
quarkus.langchain4j.watsonx.generation-model.top-p
  Similar to `top_k` except the candidates to generate the next token are the most likely tokens with probabilities that add up to at least `top_p`. Also known as nucleus sampling. A value of `1.0` is equivalent to disabled.
  Possible values: `0 < value ≤ 1`
  Environment variable: `QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_TOP_P`

quarkus.langchain4j.watsonx.generation-model.repetition-penalty
  Represents the penalty for penalizing tokens that have already been generated or belong to the context. The value `1.0` means that there is no penalty.
  Possible values: `1 ≤ value ≤ 2`
  Environment variable: `QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_REPETITION_PENALTY`

quarkus.langchain4j.watsonx.generation-model.truncate-input-tokens
  Represents the maximum number of input tokens accepted. This can be used to avoid requests failing due to input being longer than configured limits. If the text is truncated, then it truncates the start of the input (on the left), so the end of the input will remain the same. If this value exceeds the maximum sequence length (refer to the documentation to find this value for the model) then the call will fail if the total number of tokens exceeds the maximum sequence length. Zero means don't truncate.
  Possible values: `≥ 0`
  Environment variable: `QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_TRUNCATE_INPUT_TOKENS`

quarkus.langchain4j.watsonx.generation-model.include-stop-sequence
  Pass `false` to omit matched stop sequences from the end of the output text. The default is `true`, meaning that the output will end with the stop sequence text when matched.
  Environment variable: `QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_INCLUDE_STOP_SEQUENCE`

quarkus.langchain4j.watsonx.generation-model.log-requests
  Whether chat model requests should be logged.
  Environment variable: `QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_LOG_REQUESTS`
```

--------------------------------

### Vertex AI Gemini Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configuration properties for the Vertex AI Gemini model integration in Quarkus Langchain4j. This includes settings for the model publisher, base URL, integration enablement, request/response logging, and request timeouts.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".publisher
  Publisher of model
  Type: string
  Default: `google`
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__PUBLISHER

quarkus.langchain4j.vertexai.gemini."model-name".base-url
  Meant to be used for testing only in order to override the base URL used by the client
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__BASE_URL

quarkus.langchain4j.vertexai.gemini."model-name".enable-integration
  Whether to enable the integration. Defaults to `true`, which means requests are made to the Vertex AI Gemini provider. Set to `false` to disable all requests.
  Type: boolean
  Default: `true`
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__ENABLE_INTEGRATION

quarkus.langchain4j.vertexai.gemini."model-name".log-requests
  Whether the Vertex AI client should log requests
  Type: boolean
  Default: `false`
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__LOG_REQUESTS

quarkus.langchain4j.vertexai.gemini."model-name".log-responses
  Whether the Vertex AI client should log responses
  Type: boolean
  Default: `false`
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__LOG_RESPONSES

quarkus.langchain4j.vertexai.gemini."model-name".timeout
  Timeout for requests to gemini APIs
  Type: string
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__TIMEOUT
```

--------------------------------

### Define AI Service with ToolBox in Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/function-calling.adoc

This code defines an AI service interface with a `chat` method that utilizes a ToolBox. The ToolBox specifies the classes containing the tools that the AI service can use to answer user questions about weather. The service orchestrates calls to different tools to produce the final response.

```java
@ToolBox({CityExtractorAgent.class, WeatherForecastService.class, GeoCodingService.class})
String chat(String query);
```

--------------------------------

### Vector Store Configuration (Chroma)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for using Chroma as a vector store. This is used to store and retrieve embeddings.

```APIDOC
Chroma:
  # URL of the ChromaDB instance
  url: "http://localhost:8000"
  # Name of the collection to use
  collectionName: "my-documents"
  # Optional: Dimension of the embeddings (should match embedding model)
  # dimension: 384
  # Optional: Batch size for operations
  # batchSize: 100
```

--------------------------------

### Layout Styling

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/codestarts/chatbot/runtime/src/main/codestarts/quarkus/langchain4j-chatbot-codestart/base/src/main/resources/META-INF/resources/index.html

Styles a 'middle' div to center content, setting margins, overflow, and display properties for a responsive layout.

```css
.middle {
  margin-top: 2em;
  overflow: hidden;
  width: 50%;
  margin-left: auto;
  margin-right: auto;
  display: flex;
}
```

--------------------------------

### Untitled

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

No description

--------------------------------

### Bedrock Client Hostname Verifier Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configures the class name for the hostname verifier used by the Bedrock client. The specified class must have a public no-argument constructor.

```APIDOC
quarkus.langchain4j.bedrock.client.hostname-verifier
  - The class name of the host name verifier. The class must have a public no-argument constructor.
  - Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_CLIENT_HOSTNAME_VERIFIER
```

--------------------------------

### Chroma Dev Services Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-chroma_quarkus.langchain4j.adoc

Configures Dev Services for Chroma, including the label for shared containers and environment variables passed to the container. This is used to manage shared Chroma instances.

```APIDOC
quarkus.langchain4j.chroma.devservices.service-name
  - The value of the `quarkus-dev-service-chroma` label attached to the started container. This property is used when `shared` is set to `true`. In this case, before starting a container, Dev Services for Redis looks for a container with the `quarkus-dev-service-chroma` label set to the configured value. If found, it will use this container instead of starting a new one. Otherwise, it starts a new container with the `quarkus-dev-service-chroma` label set to the specified value.
  - This property is used when you need multiple shared Chroma servers.
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_DEVSERVICES_SERVICE_NAME
  - Type: string
  - Default: `chroma`

quarkus.langchain4j.chroma.devservices.container-env."container-env"
  - Environment variables that are passed to the container.
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_DEVSERVICES_CONTAINER_ENV__CONTAINER_ENV_
  - Type: Map<String,String>
```

--------------------------------

### Image Processing with ImageUrl and Image Class

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/ai-services.adoc

Illustrates how to handle images in AI services, including describing images using a URL or the Image class directly, and generating images. Limitations for image generation include lack of Memory and RAG support, and limited guardrails.

```java
@UserMessage("Describe the content of this image.")
String describe(@ImageUrl String imageUrl);

```

```java
String describe(Image image);

```

```java
Image image = Image.builder()
    .base64Data(encodeFileToBase64(someImage))
    .mimeType("image/png")
    .build();

```

```java
Image generate(String prompt);

```

--------------------------------

### Bedrock Chat Model Client Key Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Specifies the key store location and password for the Bedrock chat model client. The key store can be a classpath resource or a file.

```APIDOC
quarkus.langchain4j.bedrock.chat-model.client.key-store

The key store location. Can point to either a classpath resource or a file.
```

```APIDOC
quarkus.langchain4j.bedrock.chat-model.client.key-store-password

The key store password.
```

--------------------------------

### Quarkus Langchain4j DevServices Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-core_quarkus.langchain4j.adoc

Controls the DevServices for Quarkus Langchain4j. DevServices are enabled by default but can be explicitly enabled or disabled. When enabled, Quarkus attempts to automatically serve a model if matching configurations are found. Configuration includes the port for the inference server and an option to preload models for faster responses.

```APIDOC
quarkus.langchain4j.devservices.enabled
  If DevServices has been explicitly enabled or disabled. DevServices is generally enabled by default, unless there is an existing configuration present.
  When DevServices is enabled Quarkus will attempt to automatically serve a model if there are any matching ones.
  Type: boolean
  Default: `true`

quarkus.langchain4j.devservices.port
  The default port where the inference server listens for requests
  Type: int
  Default: `11434`

quarkus.langchain4j.devservices.preload
  Instructs Ollama to preload a model in order to get faster response times
  Type: boolean
  Default: `true`
```

--------------------------------

### Bedrock Client Trust Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Specifies the location of the trust store for the Bedrock client. This can be a resource on the classpath or a file path.

```APIDOC
quarkus.langchain4j.bedrock.client.trust-store
  - The trust store location. Can point to either a classpath resource or a file.
  - Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_CLIENT_TRUST_STORE
```

--------------------------------

### MCP Roots Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-mcp_quarkus.langchain4j.adoc

Specifies the initial list of MCP roots that the client can present to the server. This list can be updated at runtime. The format is key-value pairs separated by commas, e.g., workspace1=/path/to/workspace1,workspace2=/path/to/workspace2.

```properties
quarkus.langchain4j.mcp."client-name".roots=workspace1=/path/to/workspace1,workspace2=/path/to/workspace2
```

--------------------------------

### Quarkus Langchain4j Moderation Models Reference

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Covers the moderation model integrations available in Quarkus Langchain4j, specifically for Mistral AI and OpenAI.

```asciidoc
Moderation Models
Mistral AI
OpenAI
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for the Vertex AI Gemini chat model, including Top-P, Top-K, request/response logging, and timeouts.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".chat-model.top-p
  Description: Top-P changes how the model selects tokens for output. Tokens are selected from the most (see top-K) to least probable until the sum of their probabilities equals the top-P value. Specify a lower value for less random responses and a higher value for more random responses.
  Range: 0.0 - 1.0
  Note: gemini-1.0-pro and gemini-1.5-pro don't support topK
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TOP_P

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.top-k
  Description: Top-K changes how the model selects tokens for output. A top-K of 1 means the next selected token is the most probable among all tokens in the model's vocabulary (also called greedy decoding), while a top-K of 3 means that the next token is selected from among the three most probable tokens by using temperature. For each token selection step, the top-K tokens with the highest probabilities are sampled. Then tokens are further filtered based on top-P with the final token selected using temperature sampling. Specify a lower value for less random responses and a higher value for more random responses.
  Range: 1-40
  Default for gemini-1.5-pro: 0.94
  Default for gemini-1.0-pro: 1
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TOP_K

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.log-requests
  Description: Whether chat model requests should be logged
  Default: false
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_LOG_REQUESTS

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.log-responses
  Description: Whether chat model responses should be logged
  Default: false
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_LOG_RESPONSES

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.timeout
  Description: Timeout for chat model requests.
```

--------------------------------

### Quarkus Langchain4j Response Schema and Logging Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j.adoc

Configures the use of response schema placeholders and logging behavior for requests and responses in Quarkus Langchain4j.

```APIDOC
quarkus.langchain4j.response-schema: boolean (default: true)
  Configuration property to enable or disable the use of the response schema placeholder in the @SystemMessage/@UserMessage.
  Environment variable: QUARKUS_LANGCHAIN4J_RESPONSE_SCHEMA

quarkus.langchain4j.log-requests: boolean (default: false)
  Whether clients should log requests
  Environment variable: QUARKUS_LANGCHAIN4J_LOG_REQUESTS

quarkus.langchain4j.log-responses: boolean (default: false)
  Whether clients should log responses
  Environment variable: QUARKUS_LANGCHAIN4J_LOG_RESPONSES
```

--------------------------------

### OpenAI Image Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai.adoc

Configuration properties for the OpenAI image model in Quarkus Langchain4j.

```APIDOC
quarkus.langchain4j.openai.image-model.model-name
  Description: Model name to use
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_MODEL_NAME
  Default: `dall-e-3`

quarkus.langchain4j.openai.image-model.persist
  Description: Configure whether the generated images will be saved to disk. By default, persisting is disabled, but it is implicitly enabled when quarkus.langchain4j.openai.image-mode.directory is set and this property is not to `false`
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_PERSIST
  Default: `false`

quarkus.langchain4j.openai.image-model.persist-directory
  Description: The path where the generated images will be persisted to disk. This only applies of `quarkus.langchain4j.openai.image-mode.persist` is not set to `false`.
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_PERSIST_DIRECTORY
  Default: `${java.io.tmpdir}/dall-e-images`

quarkus.langchain4j.openai.image-model.response-format
  Description: The format in which the generated images are returned. Must be one of `url` or `b64_json`
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_RESPONSE_FORMAT
  Default: `url`

quarkus.langchain4j.openai.image-model.size
  Description: The size of the generated images. Must be one of `1024x1024`, `1792x1024`, or `1024x1792` when the model is `dall-e-3`. Must be one of `256x256`, `512x512`, or `1024x1024` when the model is `dall-e-2`.
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_SIZE
  Default: `1024x1024`

quarkus.langchain4j.openai.image-model.quality
  Description: The quality of the image that will be generated. `hd` creates images with finer details and greater consistency across the image. This param is only supported for when the model is `dall-e-3`.
  Environment variable: QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_QUALITY
```

--------------------------------

### Bedrock Client Trust Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configures the trust store for the Bedrock client, specifying its location and password. The location can be a classpath resource or a file.

```APIDOC
quarkus.langchain4j.bedrock."model-name".client.trust-store

Description: The trust store location. Can point to either a classpath resource or a file.
Type: string
Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__CLIENT_TRUST_STORE
```

```APIDOC
quarkus.langchain4j.bedrock."model-name".client.trust-store-password

Description: The trust store password.
Type: string
Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__CLIENT_TRUST_STORE_PASSWORD
```

--------------------------------

### Bedrock Embedding Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configuration properties for Bedrock embedding models, including normalization, input type handling, and truncation strategies.

```APIDOC
quarkus.langchain4j.bedrock.embedding-model.titan.normalize
  Description: Flag indicating whether to normalize the output embedding.
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_TITAN_NORMALIZE
  Type: boolean

quarkus.langchain4j.bedrock.embedding-model.cohere.input-type
  Description: Prepends special tokens to differentiate each type from one another. You should not mix different types together, except when mixing types for search and retrieval. In this case, embed your corpus with the search_document type and embedded queries with type search_query type.
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_COHERE_INPUT_TYPE
  Type: string

quarkus.langchain4j.bedrock.embedding-model.cohere.truncate
  Description: Specifies how the API handles inputs longer than the maximum token length.
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_COHERE_TRUNCATE
  Type: string
```

--------------------------------

### MCP Roots Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-mcp.adoc

Specifies the initial list of MCP roots that the client can present to the server. This list can be updated at runtime. The format is key-value pairs separated by commas, e.g., workspace1=/path/to/workspace1,workspace2=/path/to/workspace2.

```properties
quarkus.langchain4j.mcp."client-name".roots=workspace1=/path/to/workspace1,workspace2=/path/to/workspace2
```

--------------------------------

### Customer Repository for Fraud Detection

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/fraud-detection/README.md

Provides access to customer data for fraud detection. The getCustomerName method is exposed as a tool for the LLM to retrieve customer names by ID.

```Java
package io.quarkiverse.langchain4j.sample;

import jakarta.enterprise.context.ApplicationScoped;

import dev.langchain4j.agent.tool.Tool;
import io.quarkus.hibernate.orm.panache.PanacheRepository;

@ApplicationScoped
public class CustomerRepository implements PanacheRepository<Customer> {

    @Tool("get the customer name for the given customerId")
    public String getCustomerName(long id) {
        return find("id", id).firstResult().name;
    }
}
```

--------------------------------

### Chain-of-Thought Prompting for Math Problems

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Demonstrates Chain-of-Thought prompting by instructing an AI service to solve math word problems step-by-step, showing reasoning before the final answer.

```java
@RegisterAiService
@ApplicationScoped
@SystemMessage("""
You are an AI assistant that solves math word problems step-by-step.
For each question, show your reasoning first, then answer in the format:

ANSWER: <final_answer>

""")
public interface MathSolver {

@UserMessage("""
If Alice has 4 apples and Bob gives her 3 more, how many apples does Alice have?
""")
String solve();

}
```

--------------------------------

### Watsonx Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx.adoc

Configuration properties for the Watsonx.ai model within Quarkus Langchain4j. This includes setting timeouts, model versions, space/project IDs, and controlling request/response logging.

```properties
quarkus.langchain4j.watsonx."model-name".timeout=10s
quarkus.langchain4j.watsonx."model-name".version=2025-04-23
quarkus.langchain4j.watsonx."model-name".space-id=<your-space-id>
quarkus.langchain4j.watsonx."model-name".project-id=<your-project-id>
quarkus.langchain4j.watsonx."model-name".log-requests=true
quarkus.langchain4j.watsonx."model-name".log-responses=true
```

```env
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__TIMEOUT=10s
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__VERSION=2025-04-23
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__SPACE_ID=<your-space-id>
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__PROJECT_ID=<your-project-id>
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__LOG_REQUESTS=true
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__LOG_REQUESTS=true
```

--------------------------------

### Langchain4j API Reference - EmbeddingStore

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

API documentation for the EmbeddingStore interface in Langchain4j. This interface defines the contract for storing and retrieving embeddings.

```APIDOC
EmbeddingStore<T extends TextSegment>:
  add(textSegment: T, embedding: Embedding): void
    Adds a text segment and its corresponding embedding to the store.

  addAll(textSegments: List<T>, embeddings: List<Embedding>): void
    Adds multiple text segments and their embeddings to the store.

  find(embedding: Embedding, maxResults: int, minScore: float): List<TextSegment>
    Finds the most similar text segments to the given embedding.

  findIds(embedding: Embedding, maxResults: int, minScore: float): List<String>
    Finds the IDs of the most similar text segments to the given embedding.

  delete(id: String): void
    Deletes a text segment from the store by its ID.

  deleteAll(): void
    Deletes all text segments and embeddings from the store.
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configuration properties for enabling and customizing the Vertex AI Gemini chat model in Quarkus. Includes options for enabling the model, setting the project ID, location, and publisher.

```APIDOC
quarkus.langchain4j.vertexai.gemini.chat-model.enabled
  - Description: Whether the model should be enabled
  - Type: boolean
  - Default: `true`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_CHAT_MODEL_ENABLED`

quarkus.langchain4j.vertexai.gemini.project-id
  - Description: The unique identifier of the project
  - Type: string
  - Default: `dummy`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PROJECT_ID`

quarkus.langchain4j.vertexai.gemini.location
  - Description: GCP location
  - Type: string
  - Default: `dummy`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_LOCATION`

quarkus.langchain4j.vertexai.gemini.publisher
  - Description: Publisher information
  - Type: string
  - Default: (not specified)
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PUBLISHER`
```

--------------------------------

### Langchain4j RAG Implementation

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates a basic Retrieval-Augmented Generation (RAG) implementation using Langchain4j, combining retrieval with language model generation.

```Java
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentLoader;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.retriever.Retriever;
import dev.langchain4j.retriever.EmbeddingSearchRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.InMemoryEmbeddingStore;

import java.util.List;

public class RAGExample {

    private final ChatLanguageModel chatModel;
    private final EmbeddingModel embeddingModel;
    private final Retriever<TextSegment> retriever;

    public RAGExample(ChatLanguageModel chatModel, EmbeddingModel embeddingModel, EmbeddingStore<TextSegment> embeddingStore) {
        this.chatModel = chatModel;
        this.embeddingModel = embeddingModel;
        this.retriever = EmbeddingSearchRetriever.builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(embeddingModel)
                .maxResults(1)
                .build();
    }

    public String answerQuestion(String question) {
        List<TextSegment> relevantSegments = retriever.find(question);
        TextSegment segment = relevantSegments.get(0);

        String prompt = String.format("Answer the question based on the following context:\n\nContext:\n%s\n\nQuestion: %s", segment.text(), question);

        Response<ChatMessage> response = chatModel.generate(prompt);
        return response.content().text();
    }

    public static void main(String[] args) {
        // Example Usage:
        ChatLanguageModel chatModel = null; // Initialize your ChatLanguageModel
        EmbeddingModel embeddingModel = null; // Initialize your EmbeddingModel
        EmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();

        // Load and embed documents
        Document document = DocumentLoader.fromUrl("..."); // Load your document
        List<TextSegment> segments = document.split();
        List<Embedding> embeddings = embeddingModel.embedAll(segments);
        embeddingStore.addAll(embeddings, segments);

        RAGExample ragExample = new RAGExample(chatModel, embeddingModel, embeddingStore);
        String answer = ragExample.answerQuestion("What is Langchain4j?");
        System.out.println(answer);
    }
}
```

--------------------------------

### Bedrock Client Hostname Verifier Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Configures the class name for the hostname verifier used by the Bedrock client. The specified class must have a public no-argument constructor.

```APIDOC
quarkus.langchain4j.bedrock.client.hostname-verifier
  - The class name of the host name verifier. The class must have a public no-argument constructor.
  - Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_CLIENT_HOSTNAME_VERIFIER
```

--------------------------------

### Add Infinispan Dependency

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/rag-infinispan-store.adoc

Add the quarkus-langchain4j-infinispan dependency to your Quarkus project to enable Infinispan support.

```xml
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-infinispan</artifactId>
    <version>{project-version}</version>
</dependency>
```

--------------------------------

### Watsonx Model Configuration - Base URL

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Defines the base URL for the Watsonx.ai API. Refer to the IBM Watsonx.ai documentation for a list of available URLs.

```properties
quarkus.langchain4j.watsonx."model-name".base-url=
```

--------------------------------

### Watsonx Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Configures various aspects of the Watsonx chat model, including temperature, top-p sampling, response format, and logging.

```properties
quarkus.langchain4j.watsonx."model-name".chat-model.temperature=1.0
quarkus.langchain4j.watsonx."model-name".chat-model.top-p=1
quarkus.langchain4j.watsonx."model-name".chat-model.response-format=text
quarkus.langchain4j.watsonx."model-name".chat-model.log-requests=false
quarkus.langchain4j.watsonx."model-name".chat-model.log-responses=false
```

```env
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__CHAT_MODEL_TEMPERATURE=1.0
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__CHAT_MODEL_TOP_P=1
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__CHAT_MODEL_RESPONSE_FORMAT=text
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__CHAT_MODEL_LOG_REQUESTS=false
QUARKUS_LANGCHAIN4J_WATSONX__MODEL_NAME__CHAT_MODEL_LOG_RESPONSES=false
```

--------------------------------

### FilesystemToolProvider Class (Conceptual)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-tools/README.md

This entry represents the conceptual Java class responsible for managing the MCP filesystem server subprocess. It highlights the need to potentially adjust the server execution command based on the environment.

```Java
public class FilesystemToolProvider {
    // Constructor might contain logic to spawn the MCP server subprocess
    public FilesystemToolProvider() {
        // Example: String command = "npm exec @modelcontextprotocol/server-filesystem@0.6.2 playground";
        // ProcessBuilder pb = new ProcessBuilder(command.split(" "));
        // pb.redirectErrorStream(true);
        // Process process = pb.start();
        // Connect to process.getInputStream() and getOutputStream()
    }
    // ... other methods for tool interaction ...
}
```

--------------------------------

### Enable Java Preview Features

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/jlama-embedding-model.adoc

Command to enable necessary Java preview features for Jlama embedding models, including the Vector API.

```shell
--enable-preview --enable-native-access=ALL-UNNAMED --add-modules jdk.incubator.vector
```

--------------------------------

### OpenAI Integration Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai_quarkus.langchain4j.adoc

Configuration properties for enabling and managing the OpenAI integration within Quarkus Langchain4j. This includes enabling the integration, setting proxy details, and specifying chat model parameters.

```APIDOC
quarkus.langchain4j.openai.enable-integration
  - Whether to enable the integration. Defaults to `true`, which means requests are made to the OpenAI provider. Set to `false` to disable all requests.
  - Type: boolean
  - Default: `true`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_ENABLE_INTEGRATION`

quarkus.langchain4j.openai.proxy-type
  - The Proxy type.
  - Type: string
  - Default: `HTTP`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_PROXY_TYPE`

quarkus.langchain4j.openai.proxy-host
  - The Proxy host.
  - Type: string
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_PROXY_HOST`

quarkus.langchain4j.openai.proxy-port
  - The Proxy port.
  - Type: int
  - Default: `3128`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_PROXY_PORT`

quarkus.langchain4j.openai.chat-model.model-name
  - Model name to use.
  - Type: string
  - Default: `gpt-4o-mini`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_CHAT_MODEL_MODEL_NAME`

quarkus.langchain4j.openai.chat-model.temperature
  - What sampling temperature to use, with values between 0 and 2. Higher values means the model will take more risks. A value of 0.9 is good for more creative applications, while 0 (argmax sampling) is good for ones with a well-defined answer. It is recommended to alter this or topP, but not both.
  - Type: float
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_CHAT_MODEL_TEMPERATURE`
```

--------------------------------

### Reflection Prompting for Self-Correction

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Demonstrates Reflection prompting where an AI service first provides an answer and then reviews and corrects its own output for improved accuracy.

```java
@RegisterAiService
@ApplicationScoped
@SystemMessage("""
You answer questions. Then, you reflect on your own answer and improve it if needed.
""")
public interface ReflectiveAI {

    @UserMessage("""
    ORIGINAL TASK: Summarize the following article in 3 sentences.
    CONTENT: {article}
    STEP 1: Provide a first version.
    STEP 2: Reflect on and improve the answer.
    """)
String summarize(String article);

}
```

--------------------------------

### Langchain4j Core Components and Usage

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet demonstrates the basic usage of Langchain4j components within a Quarkus application. It shows how to inject and use Language Model (LLM) and Embedding Model beans for text generation and embedding tasks.

```Java
import jakarta.inject.Inject;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.embedding.EmbeddingModel;

public class AiService {

    @Inject
    ChatLanguageModel chatModel;

    @Inject
    EmbeddingModel embeddingModel;

    public String generateResponse(String prompt) {
        return chatModel.generate(prompt);
    }

    public float[] embedText(String text) {
        return embeddingModel.embed(text).content().vector();
    }
}
```

--------------------------------

### Qdrant Dev Services Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-qdrant_quarkus.langchain4j.adoc

Configuration properties for enabling and managing Qdrant Dev Services within Quarkus. This includes enabling/disabling the service, specifying the container image, setting a port, managing sharing, and defining a service name.

```APIDOC
quarkus.langchain4j.qdrant.devservices.enabled
  Description: Whether Dev Services for Qdrant are enabled or not.
  Type: boolean
  Default: `true`
  Environment variable: `QUARKUS_LANGCHAIN4J_QDRANT_DEVSERVICES_ENABLED`

quarkus.langchain4j.qdrant.devservices.qdrant-image-name
  Description: Container image for Qdrant.
  Type: string
  Default: `docker.io/qdrant/qdrant:v1.8.3-unprivileged`
  Environment variable: `QUARKUS_LANGCHAIN4J_QDRANT_DEVSERVICES_QDRANT_IMAGE_NAME`

quarkus.langchain4j.qdrant.devservices.port
  Description: Optional fixed port the Qdrant dev service will listen to. If not defined, the port will be chosen randomly.
  Type: int
  Default: 
  Environment variable: `QUARKUS_LANGCHAIN4J_QDRANT_DEVSERVICES_PORT`

quarkus.langchain4j.qdrant.devservices.shared
  Description: Indicates if the Dev Service containers managed by Quarkus for Qdrant are shared.
  Type: boolean
  Default: `true`
  Environment variable: `QUARKUS_LANGCHAIN4J_QDRANT_DEVSERVICES_SHARED`

quarkus.langchain4j.qdrant.devservices.service-name
  Description: Service label to apply to created Dev Services containers.
  Type: string
  Default: `qdrant`
  Environment variable: `QUARKUS_LANGCHAIN4J_QDRANT_DEVSERVICES_SERVICE_NAME`
```

--------------------------------

### OpenAI Image Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai.adoc

Configures settings for OpenAI's image generation models, including style, user identification, and logging of requests and responses. These properties can be set via configuration files or environment variables.

```properties
quarkus.langchain4j.openai."model-name".image-model.style=vivid | natural
# The style of the generated images. Must be one of `vivid` or `natural`. Vivid causes the model to lean towards generating hyper-real and dramatic images. Natural causes the model to produce more natural, less hyper-real looking images. This param is only supported for when the model is `dall-e-3`.
```

```properties
quarkus.langchain4j.openai."model-name".image-model.user=<string>
# A unique identifier representing your end-user, which can help OpenAI to monitor and detect abuse.
```

```properties
quarkus.langchain4j.openai."model-name".image-model.log-requests=true | false
# Whether image model requests should be logged
```

```properties
quarkus.langchain4j.openai."model-name".image-model.log-responses=true | false
# Whether image model responses should be logged
```

--------------------------------

### Image Model Provider Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j.adoc

Configures the model provider for image generation tasks. This can be set via an environment variable or a configuration property.

```properties
quarkus.langchain4j."model-name".image-model.provider=<string>
```

--------------------------------

### Chatbot Web Component Styling

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/chatbot-easy-rag-kotlin/src/main/resources/META-INF/resources/index.html

Customizes the appearance of the chatbot web component using CSS variables and ::part selectors. It defines colors, fonts, and layout for various parts of the chatbot interface.

```CSS
:root {
  --main-bg-color: hsla(0, 0%, 100%, 0.21);
  --main-highlight-text-color: #e13245;
}

body {
  margin: 0;
  width: 100%;
  font-family: 'Red Hat Text', sans-serif;
  display: flex;
  flex-direction: column;
  justify-content: center;
  background: var(--main-bg-color);
}

chat-bot {
  --chatbot-avatar-bg-color: var(--main-highlight-text-color);
  --chatbot-avatar-margin: 10%;
  --chatbot-header-bg-color: var(--main-highlight-text-color);
  --chatbot-header-title-color: #FFFFFF;
  --chatbot-body-bg-color: var(--main-bg-color);
  --chatbot-send-button-color: var(--main-highlight-text-color);
  --chatbot-container-width: 90vw;
  --chatbot-container-height: 90vh;
}

chat-bot::part(chat-bubble) {
  font-size: 1.4em;
  font-weight: bold;
}

.middle {
  margin-top: 2em;
  overflow: hidden;
  width: 50%;
  margin-left: auto;
  margin-right: auto;
  display: flex;
}
```

--------------------------------

### OpenAI Embedding Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai_quarkus.langchain4j.adoc

Configure the OpenAI embedding model, including logging of requests and responses, and setting a user identifier.

```APIDOC
quarkus.langchain4j.openai.embedding-model.log-requests
  - Whether embedding model requests should be logged
  - Type: boolean
  - Default: `false`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_EMBEDDING_MODEL_LOG_REQUESTS`

quarkus.langchain4j.openai.embedding-model.log-responses
  - Whether embedding model responses should be logged
  - Type: boolean
  - Default: `false`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_EMBEDDING_MODEL_LOG_RESPONSES`

quarkus.langchain4j.openai.embedding-model.user
  - A unique identifier representing your end-user, which can help OpenAI to monitor and detect abuse.
  - Type: string
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_EMBEDDING_MODEL_USER`
```

--------------------------------

### Bedrock Chat Model Client Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configuration properties for the Bedrock chat model client, including connection pool size, keep-alive settings, hostname verification, and trust store configuration.

```APIDOC
quarkus.langchain4j.bedrock.chat-model.client.connection-pool-size
  Description: Connection pool size for the Bedrock client.
  Type: int
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_CONNECTION_POOL_SIZE

quarkus.langchain4j.bedrock.chat-model.client.keep-alive-enabled
  Description: If set to false disables the keep alive completely.
  Type: boolean
  Default: true
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_KEEP_ALIVE_ENABLED

quarkus.langchain4j.bedrock.chat-model.client.hostname-verifier
  Description: The class name of the host name verifier. The class must have a public no-argument constructor.
  Type: string
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_HOSTNAME_VERIFIER

quarkus.langchain4j.bedrock.chat-model.client.verify-host
  Description: Set whether hostname verification is enabled. Default is enabled. This setting should not be disabled in production as it makes the client vulnerable to MITM attacks.
  Type: boolean
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_VERIFY_HOST

quarkus.langchain4j.bedrock.chat-model.client.trust-store
  Description: The trust store location. Can point to either a classpath resource or a file.
  Type: string
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_TRUST_STORE

quarkus.langchain4j.bedrock.chat-model.client.trust-store-password
  Description: The trust store password.
  Type: string
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_TRUST_STORE_PASSWORD
```

--------------------------------

### Configure Gemini API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/gemini-embedding-model.adoc

Shows how to configure the Gemini API key for Quarkus Langchain4j. This can be done in the `application.properties` file or as an environment variable.

```properties
quarkus.langchain4j.ai.gemini.api-key=...
```

--------------------------------

### Vertex AI Gemini Base URL Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configures the base URL for the Vertex AI Gemini client. This is primarily intended for testing purposes to override the default base URL.

```APIDOC
quarkus.langchain4j.vertexai.gemini.base-url
  Meant to be used for testing only in order to override the base URL used by the client
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_BASE_URL
  Default: (empty)
```

--------------------------------

### OpenAI Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai_quarkus.langchain4j.adoc

Configuration options for the OpenAI model integration, including max retries, logging, and enablement.

```APIDOC
quarkus.langchain4j.openai."model-name".max-retries
  Description: The maximum number of retries for OpenAI requests.
  Type: int
  Default: 1
  Environment Variable: QUARKUS_LANGCHAIN4J_OPENAI__MODEL_NAME__MAX_RETRIES

quarkus.langchain4j.openai."model-name".log-requests
  Description: Whether the OpenAI client should log requests.
  Type: boolean
  Default: false
  Environment Variable: QUARKUS_LANGCHAIN4J_OPENAI__MODEL_NAME__LOG_REQUESTS

quarkus.langchain4j.openai."model-name".log-responses
  Description: Whether the OpenAI client should log responses.
  Type: boolean
  Default: false
  Environment Variable: QUARKUS_LANGCHAIN4J_OPENAI__MODEL_NAME__LOG_RESPONSES

quarkus.langchain4j.openai."model-name".enable-integration
  Description: Whether to enable the integration. Defaults to true, which means requests are made to the OpenAI provider. Set to false to disable all requests.
  Type: boolean
  Default: true
  Environment Variable: QUARKUS_LANGCHAIN4J_OPENAI__MODEL_NAME__ENABLE_INTEGRATION

quarkus.langchain4j.openai."model-name".proxy-type
  Description: The Proxy type.
  Type: string
  Default: HTTP
  Environment Variable: QUARKUS_LANGCHAIN4J_OPENAI__MODEL_NAME__PROXY_TYPE

quarkus.langchain4j.openai."model-name".proxy-host
  Description: The Proxy host.
  Type: string
  Environment Variable: QUARKUS_LANGCHAIN4J_OPENAI__MODEL_NAME__PROXY_HOST

quarkus.langchain4j.openai."model-name".proxy-port
  Description: The Proxy port.
  Type: int
  Environment Variable: QUARKUS_LANGCHAIN4J_OPENAI__MODEL_NAME__PROXY_PORT
```

--------------------------------

### Configure OpenAI Model Name

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-prompt-engineering.adoc

Set the specific OpenAI model to use for your application via Quarkus configuration properties.

```properties
# Model to use
quarkus.langchain4j.openai.chat-model.model-name=gpt-4o
```

--------------------------------

### Vertex AI Gemini Base URL Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configures the base URL for the Vertex AI Gemini client. This is primarily intended for testing purposes to override the default base URL.

```APIDOC
quarkus.langchain4j.vertexai.gemini.base-url
  Meant to be used for testing only in order to override the base URL used by the client
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_BASE_URL
  Default: (empty)
```

--------------------------------

### Vertex AI Gemini Embedding Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for enabling and customizing the Vertex AI Gemini embedding model in Quarkus. Includes options for enabling the model, setting the project ID, location, and publisher.

```APIDOC
quarkus.langchain4j.vertexai.gemini.embedding-model.enabled
  - Description: Whether the model should be enabled
  - Type: boolean
  - Default: `true`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_EMBEDDING_MODEL_ENABLED`

quarkus.langchain4j.vertexai.gemini.project-id
  - Description: The unique identifier of the project
  - Type: string
  - Default: `dummy`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PROJECT_ID`

quarkus.langchain4j.vertexai.gemini.location
  - Description: GCP location
  - Type: string
  - Default: `dummy`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_LOCATION`

quarkus.langchain4j.vertexai.gemini.publisher
  - Description: Publisher information
  - Type: string
  - Default: (not specified)
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PUBLISHER`
```

--------------------------------

### OpenAI Integration Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai.adoc

Configuration properties for enabling and managing the OpenAI integration within Quarkus Langchain4j. This includes enabling the integration, setting proxy details, and specifying chat model parameters.

```APIDOC
quarkus.langchain4j.openai.enable-integration
  - Whether to enable the integration. Defaults to `true`, which means requests are made to the OpenAI provider. Set to `false` to disable all requests.
  - Type: boolean
  - Default: `true`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_ENABLE_INTEGRATION`

quarkus.langchain4j.openai.proxy-type
  - The Proxy type.
  - Type: string
  - Default: `HTTP`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_PROXY_TYPE`

quarkus.langchain4j.openai.proxy-host
  - The Proxy host.
  - Type: string
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_PROXY_HOST`

quarkus.langchain4j.openai.proxy-port
  - The Proxy port.
  - Type: int
  - Default: `3128`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_PROXY_PORT`

quarkus.langchain4j.openai.chat-model.model-name
  - Model name to use.
  - Type: string
  - Default: `gpt-4o-mini`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_CHAT_MODEL_MODEL_NAME`

quarkus.langchain4j.openai.chat-model.temperature
  - What sampling temperature to use, with values between 0 and 2. Higher values means the model will take more risks. A value of 0.9 is good for more creative applications, while 0 (argmax sampling) is good for ones with a well-defined answer. It is recommended to alter this or topP, but not both.
  - Type: float
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_CHAT_MODEL_TEMPERATURE`
```

--------------------------------

### PgVector Create Table Environment Variable

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-pgvector_quarkus.langchain4j.adoc

Environment variable for creating the PgVector table.

```APIDOC
Environment variable: QUARKUS_LANGCHAIN4J_PGVECTOR_CREATE_TABLE
```

--------------------------------

### Bedrock Embedding Model Client Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configuration properties for the Bedrock embedding model client, including connection TTL, pool size, keep-alive status, hostname verifier, and host verification.

```APIDOC
quarkus.langchain4j.bedrock.embedding-model.client.connection-ttl
  Description: The time in ms for which a connection remains unused in the connection pool before being evicted and closed. A timeout of `0` means there is no timeout.
  Type: int
  Default: (not specified)
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_CONNECTION_TTL

quarkus.langchain4j.bedrock.embedding-model.client.connection-pool-size
  Description: The size of the connection pool for this client.
  Type: int
  Default: (not specified)
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_CONNECTION_POOL_SIZE

quarkus.langchain4j.bedrock.embedding-model.client.keep-alive-enabled
  Description: If set to false disables the keep alive completely.
  Type: boolean
  Default: `true`
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_KEEP_ALIVE_ENABLED

quarkus.langchain4j.bedrock.embedding-model.client.hostname-verifier
  Description: The class name of the host name verifier. The class must have a public no-argument constructor.
  Type: string
  Default: (not specified)
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_HOSTNAME_VERIFIER

quarkus.langchain4j.bedrock.embedding-model.client.verify-host
  Description: Set whether hostname verification is enabled. Default is enabled. This setting should not be disabled in production as it makes the client vulnerable to MITM attacks.
  Type: boolean
  Default: (not specified)
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_VERIFY_HOST
```

--------------------------------

### Chat Completion API

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Demonstrates how to perform a chat completion using Langchain4j within Quarkus. This involves injecting the `ChatLanguageModel` and invoking the `generate` method.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/chat")
public class ChatResource {

    @Inject
    ChatLanguageModel chatLanguageModel;

    @GET
    public String chat() {
        return chatLanguageModel.generate("Hello, how are you?");
    }
}
```

--------------------------------

### Add Quarkus Langchain4j OpenAI Extension

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/openai-image-model.adoc

This snippet shows how to add the necessary Maven dependency for the quarkus-langchain4j-openai extension to your project.

```xml
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-openai</artifactId>
    <version>{project-version}</version>
</dependency>
```

--------------------------------

### PgVector Create Table Environment Variable

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-pgvector.adoc

Environment variable for creating the PgVector table.

```APIDOC
Environment variable: QUARKUS_LANGCHAIN4J_PGVECTOR_CREATE_TABLE
```

--------------------------------

### Milvus Server Connection Properties

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-milvus_quarkus.langchain4j.adoc

Configuration properties for connecting to the Milvus server. This includes host, port, authentication token, username, password, and timeout settings. The database name is also configurable.

```APIDOC
quarkus.langchain4j.milvus.host
  The URL of the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_HOST
  Type: string
  Required: true

quarkus.langchain4j.milvus.port
  The port of the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_PORT
  Type: int
  Required: true

quarkus.langchain4j.milvus.token
  The authentication token for the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_TOKEN
  Type: string
  Required: false

quarkus.langchain4j.milvus.username
  The username for the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_USERNAME
  Type: string
  Required: false

quarkus.langchain4j.milvus.password
  The password for the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_PASSWORD
  Type: string
  Required: false

quarkus.langchain4j.milvus.timeout
  The timeout duration for the Milvus client. If not specified, 5 seconds will be used.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_TIMEOUT
  Type: Duration
  Required: false

quarkus.langchain4j.milvus.db-name
  Name of the database.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_DB_NAME
  Type: string
  Required: false
```

--------------------------------

### Bedrock Embedding Model Client Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configures the client for Bedrock embedding models. Specifies the key store type for secure connections and the name of the TLS configuration to use.

```APIDOC
quarkus.langchain4j.bedrock.embedding-model.client.key-store-type
  The type of the key store. Defaults to "JKS".
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_KEY_STORE_TYPE

quarkus.langchain4j.bedrock.embedding-model.client.tls-configuration-name
  The name of the TLS configuration to use. If not set and the default TLS configuration is configured (`quarkus.tls.*`) then that will be used. If a name is configured, it uses the configuration from `quarkus.tls.<name>.*`. If a name is configured, but no TLS configuration is found with that name then an error will be thrown.
  Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_TLS_CONFIGURATION_NAME
```

--------------------------------

### Default OpenAI Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/openai-chat-model.adoc

Sets the default OpenAI chat model to 'gpt-4o-mini' and configures the API key for the Quarkus Langchain4j extension.

```properties
# Default OpenAI model configuration
quarkus.langchain4j.openai.chat-model.model-name=gpt-4o-mini
quarkus.langchain4j.openai.api-key=sk-...

```

--------------------------------

### Login with Google Button

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-fraud-detection/src/main/resources/META-INF/resources/index.html

Provides a link to log in with Google, including an image.

```html
<a href="http://localhost:8080/login"><img src="http://localhost:8080/images/google.png" alt="Login with Google"></a>
```

--------------------------------

### Project Dependencies for Quarkus LangChain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/guide-streamed-responses.adoc

Dependencies required for Quarkus LangChain4j, including the Ollama model provider, REST Jackson, and WebSockets Next. Ensure you have the correct version for your project.

```xml
<dependency>
    <groupId>io.quarkiverse.langchain4j</groupId>
    <artifactId>quarkus-langchain4j-ollama</artifactId>
    <version>{project-version}</version>
</dependency>
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-rest-jackson</artifactId>
</dependency>
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-websockets-next</artifactId>
</dependency>
```

--------------------------------

### Configure Default Vertex AI Gemini Model

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/secure-poem-multiple-models/README.md

Sets Vertex AI Gemini as the default chat model provider and configures its location, project ID, and logging for requests and responses. Assumes user has authenticated with Google.

```properties
# Default Vertex AI Gemini model is accessed after a user has authenticated with Google.
# See https://cloud.google.com/vertex-ai/docs/geeral/locations
vertex-ai-region=europe-west2

quarkus.langchain4j.chat-model.provider=vertexai-gemini
quarkus.langchain4j.vertexai.gemini.location=${vertex-ai-region}
quarkus.langchain4j.vertexai.gemini.project-id=${GOOGLE_PROJECT_ID}
quarkus.langchain4j.vertexai.gemini.log-requests=true
quarkus.langchain4j.vertexai.gemini.log-responses=true
```

--------------------------------

### OpenAI Image Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai_quarkus.langchain4j.adoc

Configure the OpenAI image model, specifying the model name.

```APIDOC
quarkus.langchain4j.openai.image-model.model-name
  - Model name to use for image generation
  - Type: string
  - Environment Variable: `QUARKUS_LANGCHAIN4J_OPENAI_IMAGE_MODEL_MODEL_NAME`
```

--------------------------------

### HuggingFace Named Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-hugging-face_quarkus.langchain4j.adoc

Provides configuration options for named HuggingFace models, including API key, timeout, and chat model inference endpoint URL.

```APIDOC
quarkus.langchain4j.huggingface."model-name".api-key
  Description: HuggingFace API key
  Type: string
  Default: `dummy`
  Environment Variable: QUARKUS_LANGCHAIN4J_HUGGINGFACE__MODEL_NAME__API_KEY
```

```APIDOC
quarkus.langchain4j.huggingface."model-name".timeout
  Description: Timeout for HuggingFace calls
  Type: Duration
  Default: `10s`
  Environment Variable: QUARKUS_LANGCHAIN4J_HUGGINGFACE__MODEL_NAME__TIMEOUT
```

```APIDOC
quarkus.langchain4j.huggingface."model-name".chat-model.inference-endpoint-url
  Description: The URL of the inference endpoint for the chat model. When using Hugging Face with the inference API, the URL is `https://api-inference.huggingface.co/models/<model-id>`, for example `https://api-inference.huggingface.co/models/google/flan-t5-small`. When using a deployed inference endpoint, the URL is the URL of the endpoint. When using a local hugging face model, the URL is the URL of the local model.
  Type: URL
  Environment Variable: QUARKUS_LANGCHAIN4J_HUGGINGFACE__MODEL_NAME__CHAT_MODEL_INFERENCE_ENDPOINT_URL
```

--------------------------------

### Chroma Connection and Collection Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-chroma_quarkus.langchain4j.adoc

Configures the connection details for the Chroma database, including the URL, collection name, request timeout, and whether to log requests. These settings are crucial for establishing communication with Chroma.

```APIDOC
quarkus.langchain4j.chroma.url
  - URL where the Chroma database is listening for requests
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_URL
  - Type: string
  - Required

quarkus.langchain4j.chroma.collection-name
  - The collection name.
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_COLLECTION_NAME
  - Type: string
  - Default: `default`

quarkus.langchain4j.chroma.timeout
  - The timeout duration for the Chroma client. If not specified, 5 seconds will be used.
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_TIMEOUT
  - Type: Duration (e.g., 5s, 100ms)

quarkus.langchain4j.chroma.log-requests
  - Whether requests to Chroma should be logged
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_LOG_REQUESTS
  - Type: boolean
```

--------------------------------

### Azure OpenAI Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for using Azure OpenAI models with Langchain4j in Quarkus. This requires specifying the deployment name and endpoint.

```APIDOC
AzureOpenAI:
  # Your Azure OpenAI API key
  apiKey: "YOUR_AZURE_OPENAI_API_KEY"
  # The Azure OpenAI endpoint (e.g., "https://YOUR_RESOURCE_NAME.openai.azure.com/")
  endpoint: "YOUR_AZURE_OPENAI_ENDPOINT"
  # The name of the Azure OpenAI deployment
  deploymentName: "YOUR_AZURE_OPENAI_DEPLOYMENT_NAME"
  # Optional: Log requests and responses
  # logRequests: true
  # logResponses: true
```

--------------------------------

### Image Model Provider Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-core_quarkus.langchain4j.adoc

Configures the model provider for image generation models. This setting is crucial for specifying which service to use for image-related AI tasks.

```APIDOC
Environment variable: QUARKUS_LANGCHAIN4J__MODEL_NAME__IMAGE_MODEL_PROVIDER
Configuration property: quarkus.langchain4j."model-name".image-model.provider
```

--------------------------------

### Templated Prompt with Qute

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/prompt-and-template.adoc

Illustrates using Qute templating within @UserMessage to bind method parameters to variables in the prompt.

```java
@UserMessage("Answer the user's question: {question}")
public String answer(String question);
```

--------------------------------

### Bedrock Client Trust Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Configures the trust store for the Bedrock client, specifying its location and password. The location can be a classpath resource or a file.

```APIDOC
quarkus.langchain4j.bedrock."model-name".client.trust-store

Description: The trust store location. Can point to either a classpath resource or a file.
Type: string
Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__CLIENT_TRUST_STORE
```

```APIDOC
quarkus.langchain4j.bedrock."model-name".client.trust-store-password

Description: The trust store password.
Type: string
Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__CLIENT_TRUST_STORE_PASSWORD
```

--------------------------------

### Bedrock Chat Model Client Key Store Type

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configures the type of the key store for the Bedrock chat model client. Defaults to 'JKS'.

```APIDOC
quarkus.langchain4j.bedrock.chat-model.client.key-store-type

The type of the key store. Defaults to "JKS".
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configures the Vertex AI Gemini chat model for Quarkus Langchain4j. This includes setting the model ID, temperature for sampling, and the maximum number of output tokens.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".chat-model.model-id
  The id of the model to use.
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_MODEL_ID
  Example: `gemini-1.5-pro`

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.temperature
  The temperature is used for sampling during response generation. Controls the degree of randomness in token selection. Lower temperatures are good for prompts that require a less open-ended or creative response, while higher temperatures can lead to more diverse or creative results.
  Range for gemini-1.0-pro-001: 0.0 - 1.0
  Range for gemini-1.0-pro-002, gemini-1.5-pro: 0.0 - 2.0
  Default for gemini-1.5-pro and gemini-1.0-pro-002: 1.0
  Default for gemini-1.0-pro-001: 0.9
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TEMPERATURE
  Example: `${quarkus.langchain4j.temperature}`

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.max-output-tokens
  Maximum number of tokens that can be generated in the response. A token is approximately four characters. 100 tokens correspond to roughly 60-80 words. Specify a lower value for shorter responses and a higher value for potentially longer responses.
  Default: 8192
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_MAX_OUTPUT_TOKENS

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.top-p
  Top-p sampling parameters. Controls the cumulative probability of the most likely tokens to consider. A lower value restricts sampling to more likely tokens, while a higher value allows for more diversity.
  Range: 0.0 - 1.0
  Default: 1.0
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TOP_P
```

--------------------------------

### Pinecone Index Readiness Timeout Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-pinecone.adoc

Sets the timeout duration for the Pinecone index to become ready. This is applicable when the index is being created. The default timeout is 1 minute.

```APIDOC
quarkus.langchain4j.pinecone.index-readiness-timeout
  The timeout duration for the index to become ready. Only relevant if the index doesn't exist yet and needs to be created. If not specified, 1 minute will be used.
  Type: Duration (e.g., '1m', '30s', '500ms')
```

--------------------------------

### Chroma Dev Services Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-chroma.adoc

Configures Dev Services for Chroma, including the label for shared containers and environment variables passed to the container. This is used to manage shared Chroma instances.

```APIDOC
quarkus.langchain4j.chroma.devservices.service-name
  - The value of the `quarkus-dev-service-chroma` label attached to the started container. This property is used when `shared` is set to `true`. In this case, before starting a container, Dev Services for Redis looks for a container with the `quarkus-dev-service-chroma` label set to the configured value. If found, it will use this container instead of starting a new one. Otherwise, it starts a new container with the `quarkus-dev-service-chroma` label set to the specified value.
  - This property is used when you need multiple shared Chroma servers.
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_DEVSERVICES_SERVICE_NAME
  - Type: string
  - Default: `chroma`

quarkus.langchain4j.chroma.devservices.container-env."container-env"
  - Environment variables that are passed to the container.
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_DEVSERVICES_CONTAINER_ENV__CONTAINER_ENV_
  - Type: Map<String,String>
```

--------------------------------

### Bedrock Chat Model Client Trust Store

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Specifies the location of the trust store for the Bedrock chat model client. This can be a resource on the classpath or a file path.

```APIDOC
quarkus.langchain4j.bedrock."model-name".chat-model.client.trust-store
--
The trust store location. Can point to either a classpath resource or a file.
--
|string
|

Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__CHAT_MODEL_CLIENT_TRUST_STORE
```

--------------------------------

### Bedrock Client Connection Management

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configures connection pooling and timeout settings for the Bedrock client. This includes the time-to-live for idle connections and the maximum size of the connection pool.

```APIDOC
quarkus.langchain4j.bedrock."model-name".client.connection-ttl:
  The time in ms for which a connection remains unused in the connection pool before being evicted and closed. A timeout of `0` means there is no timeout.

quarkus.langchain4j.bedrock."model-name".client.connection-pool-size:
  The size of the connection pool for this client.
```

--------------------------------

### Duration Format for Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Explains the format for specifying duration values in configuration, including standard Java API and simplified formats.

```APIDOC
About the Duration format
To write duration values, use the standard java.time.Duration format. See the Duration#parse() Java API documentation for more information.

You can also use a simplified format, starting with a number:

* If the value is only a number, it represents time in seconds.
* If the value is a number followed by `ms`, it represents time in milliseconds.

In other cases, the simplified format is translated to the `java.time.Duration` format for parsing:

* If the value is a number followed by `h`, `m`, or `s`, it is prefixed with `PT`.
* If the value is a number followed by `d`, it is prefixed with `P`.
```

--------------------------------

### Retrieval Augmented Generation (RAG) with Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Illustrates how to implement Retrieval Augmented Generation (RAG) using Langchain4j within Quarkus. This involves setting up document loading, embedding, vector storage, and retrieval mechanisms to enhance LLM responses with external knowledge.

```Java
import dev.langchain4j.data.document.DocumentLoader;
import dev.langchain4j.data.document.FileSystemDocumentLoader;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.retriever.Retriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.service.AiServices;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.nio.file.Paths;

@ApplicationScoped
public class RagService {

    @Inject
    ChatLanguageModel chatLanguageModel;
    @Inject
    EmbeddingModel embeddingModel;

    private final EmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();
    private final Retriever<TextSegment> retriever;

    public RagService() {
        // Load documents (example: from a file)
        DocumentLoader.load(Paths.get("src/main/resources/documents"), FileSystemDocumentLoader.extensionMatcher("txt"))
                .forEach(document -> {
                    embeddingStore.addAll(document.toTextSegments().stream()
                            .map(segment -> new dev.langchain4j.data.embedding.Embedding(segment, embeddingModel.embed(segment).content()))
                            .toList());
                });
        this.retriever = embeddingStore.asRetriever(10);
    }

    public String askQuestion(String question) {
        String promptTemplate = "Use the following information to answer the question: {{information}}\n\nQuestion: {{question}}\n\nAnswer:";
        String information = retriever.retrieve(question).stream()
                .map(TextSegment::text)
                .reduce("", (a, b) -> a + "\n" + b);

        return chatLanguageModel.generate(PromptTemplate.from(promptTemplate).apply(information, question));
    }
}
```

--------------------------------

### PgVector Register Vector PG Extension Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-pgvector.adoc

Determines whether the PG extension should be created on application startup. The default is overridden to true in dev or test environments.

```APIDOC
quarkus.langchain4j.pgvector.register-vector-pg-extension
  - Whether the PG extension should be created on Start. By Default, if it's dev or test environment the value is overridden to true
  - Type: boolean
  - Default: false
  - Environment Variable: QUARKUS_LANGCHAIN4J_PGVECTOR_REGISTER_VECTOR_PG_EXTENSION
```

--------------------------------

### ChatBot Web Component Styling (CSS)

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/mcp-tools/src/main/resources/META-INF/resources/index.html

Defines CSS variables and styles for the ChatBot web component, customizing its appearance including background colors, text colors, margins, and container dimensions. It also styles the overall body for the demo page.

```css
ChatBot :root {
  --main-bg-color: hsla(0, 0%, 100%, 0.21);
  --main-highlight-text-color: #e13245;
}
body {
  margin: 0;
  width: 100%;
  height: 100vh;
  font-family: 'Red Hat Text', sans-serif;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  justify-content: center;
  background: var(--main-bg-color);
}
chat-bot {
  --chatbot-avatar-bg-color: var(--main-highlight-text-color);
  --chatbot-avatar-margin: 10%;
  --chatbot-header-bg-color: var(--main-highlight-text-color);
  --chatbot-header-title-color: #FFFFFF;
  --chatbot-body-bg-color: var(--main-bg-color);
  --chatbot-send-button-color: var(--main-highlight-text-color);
  --chatbot-container-width: 500px;
  --chatbot-container-height: 600px;
}
.middle {
  margin-top: 2em;
  overflow: hidden;
  width: 50%;
  margin-left: auto;
  margin-right: auto;
  display: flex;
}
```

--------------------------------

### Bedrock Embedding Model Client Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Configuration properties for the Bedrock embedding model client, including connection TTL, pool size, keep-alive status, hostname verifier, and host verification.

```APIDOC
quarkus.langchain4j.bedrock.embedding-model.client.connection-ttl
  Description: The time in ms for which a connection remains unused in the connection pool before being evicted and closed. A timeout of `0` means there is no timeout.
  Type: int
  Default: (not specified)
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_CONNECTION_TTL

quarkus.langchain4j.bedrock.embedding-model.client.connection-pool-size
  Description: The size of the connection pool for this client.
  Type: int
  Default: (not specified)
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_CONNECTION_POOL_SIZE

quarkus.langchain4j.bedrock.embedding-model.client.keep-alive-enabled
  Description: If set to false disables the keep alive completely.
  Type: boolean
  Default: `true`
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_KEEP_ALIVE_ENABLED

quarkus.langchain4j.bedrock.embedding-model.client.hostname-verifier
  Description: The class name of the host name verifier. The class must have a public no-argument constructor.
  Type: string
  Default: (not specified)
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_HOSTNAME_VERIFIER

quarkus.langchain4j.bedrock.embedding-model.client.verify-host
  Description: Set whether hostname verification is enabled. Default is enabled. This setting should not be disabled in production as it makes the client vulnerable to MITM attacks.
  Type: boolean
  Default: (not specified)
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_EMBEDDING_MODEL_CLIENT_VERIFY_HOST
```

--------------------------------

### Llama3 Models Path Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-llama3-java.adoc

Specifies the location on the file system to cache Llama3 models. Defaults to `${user.home}/.langchain4j/models`.

```java
quarkus.langchain4j.llama3.models-path
```

--------------------------------

### Gemini Named Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-ai-gemini_quarkus.langchain4j.adoc

Configure specific Gemini models by name, including their API key, publisher, and base URL.

```properties
quarkus.langchain4j.ai.gemini."model-name".api-key=<your-api-key>
quarkus.langchain4j.ai.gemini."model-name".publisher=google
quarkus.langchain4j.ai.gemini."model-name".base-url=<your-base-url>
```

--------------------------------

### Easy-RAG Configuration Properties

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-easy-rag_quarkus.langchain4j.adoc

Configuration properties for Quarkus Langchain4j's Easy-RAG module. These settings control various aspects of document processing and retrieval.

```APIDOC
quarkus.langchain4j.easy-rag.max-overlap-size
  Description: Maximum overlap (in tokens) when splitting documents.
  Environment variable: QUARKUS_LANGCHAIN4J_EASY_RAG_MAX_OVERLAP_SIZE
  Type: int
  Default: 30

quarkus.langchain4j.easy-rag.max-results
  Description: Maximum number of results to return when querying the retrieval augmentor.
  Environment variable: QUARKUS_LANGCHAIN4J_EASY_RAG_MAX_RESULTS
  Type: int
  Default: 5

quarkus.langchain4j.easy-rag.min-score
  Description: The minimum score for results to return when querying the retrieval augmentor.
  Environment variable: QUARKUS_LANGCHAIN4J_EASY_RAG_MIN_SCORE
  Type: double
  Default: (not specified)

quarkus.langchain4j.easy-rag.ingestion-strategy
  Description: The strategy to decide whether document ingestion into the store should happen at startup or not. The default is ON. Changing to OFF generally only makes sense if running against a persistent embedding store that was already populated. When set to MANUAL, it is expected that the application will inject and call the io.quarkiverse.langchain4j.easyrag.EasyRagManualIngestion bean to trigger the ingestion when desired.
  Environment variable: QUARKUS_LANGCHAIN4J_EASY_RAG_INGESTION_STRATEGY
  Type: String
  Allowed values: on, off, manual
  Default: on

quarkus.langchain4j.easy-rag.reuse-embeddings.enabled
  Description: Whether or not to reuse embeddings.
  Environment variable: QUARKUS_LANGCHAIN4J_EASY_RAG_REUSE_EMBEDDINGS_ENABLED
  Type: boolean
  Default: false

quarkus.langchain4j.easy-rag.reuse-embeddings.file
  Description: The file path to load/save embeddings, assuming quarkus.langchain4j.easy-rag.reuse-embeddings.enabled == true.
  Defaults to easy-rag-embeddings.json in the current directory.
  Environment variable: QUARKUS_LANGCHAIN4J_EASY_RAG_REUSE_EMBEDDINGS_FILE
  Type: String
  Default: easy-rag-embeddings.json
```

--------------------------------

### Bedrock Embedding Model Client Trust Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Specifies the location of the trust store for the Bedrock embedding model client. This can be a resource on the classpath or a file path.

```APIDOC
quarkus.langchain4j.bedrock."model-name".embedding-model.client.trust-store

Description: The trust store location. Can point to either a classpath resource or a file.
Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__EMBEDDING_MODEL_CLIENT_TRUST_STORE
Type: string
```

--------------------------------

### Programmatic Moderation with ModerationModel

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/openai-moderation-model.adoc

Illustrates the programmatic usage of OpenAI moderation models by injecting the `ModerationModel` and directly calling its `moderate` method. This provides more granular control over the moderation process.

```java
import dev.langchain4j.model.moderation.Moderation;
import dev.langchain4j.model.moderation.ModerationModel;
import jakarta.inject.Inject;

@Inject
ModerationModel moderationModel;

// …

Moderation moderation = moderationModel.moderate("user input here").content();
if (moderation.flagged()) {
    // Take appropriate action
}
```

--------------------------------

### Quarkus LangChain4j Easy RAG Bot REST Endpoint

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/rag/easy-rag/runtime/src/main/codestarts/quarkus/langchain4j-easyrag-codestart/base/README.tpl.qute.md

This Java code snippet demonstrates how to inject and use the LangChain4j Bot service within a Quarkus REST endpoint. It handles POST requests with plain text input and returns a plain text response from the bot.

```java
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/chat")
public class ChatResource {

    @Inject
    Bot bot;
    
    @POST
    @Produces(MediaType.TEXT_PLAIN)
    public String chat(String q) {
        return bot.chat(q);
    }
}
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for the Vertex AI Gemini chat model within Quarkus Langchain4j. This includes settings for maximum output tokens, Top-P, Top-K sampling, and request/response logging.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".chat-model.max-output-tokens
  Description: Maximum number of tokens to generate in the chat model's response.
  Type: int
  Default: 8192
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_MAX_OUTPUT_TOKENS

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.top-p
  Description: Controls randomness by selecting tokens until the cumulative probability mass equals top-p. Lower values mean less random responses.
  Type: double
  Range: 0.0 - 1.0
  Note: gemini-1.0-pro and gemini-1.5-pro don't support topK.
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TOP_P

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.top-k
  Description: Samples from the top-k most probable tokens for output generation. Lower values mean less random responses.
  Type: int
  Range: 1-40
  Default for gemini-1.5-pro: 0.94
  Default for gemini-1.0-pro: 1
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TOP_K

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.log-requests
  Description: Enables or disables logging of chat model requests.
  Type: boolean
  Default: false
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_LOG_REQUESTS

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.log-responses
  Description: Enables or disables logging of chat model responses.
  Type: boolean
  Default: false
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_LOG_RESPONSES
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for the Vertex AI Gemini chat model, including model ID, temperature, max output tokens, and top-p.

```APIDOC
quarkus.langchain4j.vertexai.gemini.chat-model.model-id
  The id of the model to use.
  Default: `gemini-1.5-pro`

quarkus.langchain4j.vertexai.gemini.chat-model.temperature
  The temperature is used for sampling during response generation, which occurs when topP and topK are applied. Temperature controls the degree of randomness in token selection. Lower temperatures are good for prompts that require a less open-ended or creative response, while higher temperatures can lead to more diverse or creative results. A temperature of 0 means that the highest probability tokens are always selected. In this case, responses for a given prompt are mostly deterministic, but a small amount of variation is still possible.
  If the model returns a response that's too generic, too short, or the model gives a fallback response, try increasing the temperature.
  Range for gemini-1.0-pro-001
  Range for gemini-1.0-pro-002, gemini-1.5-pro: 0.0 - 2.0
  Default for gemini-1.5-pro and gemini-1.0-pro-002: 1.0
  Default for gemini-1.0-pro-001: 0.9

quarkus.langchain4j.vertexai.gemini.chat-model.max-output-tokens
  Maximum number of tokens that can be generated in the response. A token is approximately four characters. 100 tokens correspond to roughly 60-80 words. Specify a lower value for shorter responses and a higher value for potentially longer responses.
  Default: `8192`

quarkus.langchain4j.vertexai.gemini.chat-model.top-p
  Top-P changes how the model selects tokens for output. Tokens are selected from the most (see top-K) to least probable until the sum of their probabilities equals the top-P value. For example, if tokens A, B, and C have a probability of 0.3, 0.2, and 0.1 and the top-P value is 0.5, then the model will select either A or B as the next token by using temperature and excludes C as a candidate.
  Specify a lower value for less random responses and a higher value for more random responses.
```

--------------------------------

### Watsonx Generation Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Configuration properties for the Watsonx generation model, including parameters for controlling generation behavior such as minimum new tokens, random seed, stop sequences, temperature, top-k, and top-p. Each property has a corresponding environment variable for configuration.

```APIDOC
quarkus.langchain4j.watsonx.generation-model.min-new-tokens
  Description: Minimum number of tokens to generate.
  Type: int
  Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_MIN_NEW_TOKENS

quarkus.langchain4j.watsonx.generation-model.random-seed
  Description: Random number generator seed to use in sampling mode for experimental repeatability.
  Type: int
  Constraints: ≥ 1
  Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_RANDOM_SEED

quarkus.langchain4j.watsonx.generation-model.stop-sequences
  Description: Stop sequences are one or more strings which will cause the text generation to stop if/when they are produced as part of the output. Stop sequences encountered prior to the minimum number of tokens being generated will be ignored.
  Type: list of string
  Constraints: 0 ≤ number of items ≤ 6
  Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_STOP_SEQUENCES

quarkus.langchain4j.watsonx.generation-model.temperature
  Description: A value used to modify the next-token probabilities in `sampling` mode. Values less than `1.0` sharpen the probability distribution, resulting in "less random" output. Values greater than `1.0` flatten the probability distribution, resulting in "more random" output. A value of `1.0` has no effect.
  Type: double
  Constraints: 0 ≤ value ≤ 2
  Default: 1.0
  Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_TEMPERATURE

quarkus.langchain4j.watsonx.generation-model.top-k
  Description: The number of highest probability vocabulary tokens to keep for top-k-filtering. Only applies for `sampling` mode. When decoding_strategy is set to `sample`, only the `top_k` most likely tokens are considered as candidates for the next generated token.
  Type: int
  Constraints: 1 ≤ value ≤ 100
  Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_TOP_K

quarkus.langchain4j.watsonx.generation-model.top-p
  Description: The cumulative probability mass threshold for top-p (nucleus) sampling. Only applies for `sampling` mode. When decoding_strategy is set to `sample`, tokens are sampled from the smallest set of highest-probability vocabulary tokens whose cumulative probability exceeds the `top_p` value.
  Type: double
  Constraints: 0 ≤ value ≤ 1
  Environment Variable: QUARKUS_LANGCHAIN4J_WATSONX_GENERATION_MODEL_TOP_P
```

--------------------------------

### Quarkus Langchain4j AI Services Reference

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/nav.adoc

Details the AI Services component in Quarkus Langchain4j, covering prompts, templates, messages, memory, function calling, guardrails, and response augmentation.

```asciidoc
AI Services
Prompt and Template
Messages and Memory
Function Calling
Guardrails
Response Augmenter
```

--------------------------------

### Vertex AI Gemini Chat Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configuration properties for the Vertex AI Gemini chat model within Quarkus Langchain4j. This includes settings for maximum output tokens, Top-P, Top-K sampling, and request/response logging.

```APIDOC
quarkus.langchain4j.vertexai.gemini."model-name".chat-model.max-output-tokens
  Description: Maximum number of tokens to generate in the chat model's response.
  Type: int
  Default: 8192
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_MAX_OUTPUT_TOKENS

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.top-p
  Description: Controls randomness by selecting tokens until the cumulative probability mass equals top-p. Lower values mean less random responses.
  Type: double
  Range: 0.0 - 1.0
  Note: gemini-1.0-pro and gemini-1.5-pro don't support topK.
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TOP_P

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.top-k
  Description: Samples from the top-k most probable tokens for output generation. Lower values mean less random responses.
  Type: int
  Range: 1-40
  Default for gemini-1.5-pro: 0.94
  Default for gemini-1.0-pro: 1
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_TOP_K

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.log-requests
  Description: Enables or disables logging of chat model requests.
  Type: boolean
  Default: false
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_LOG_REQUESTS

quarkus.langchain4j.vertexai.gemini."model-name".chat-model.log-responses
  Description: Enables or disables logging of chat model responses.
  Type: boolean
  Default: false
  Environment Variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI__MODEL_NAME__CHAT_MODEL_LOG_RESPONSES
```

--------------------------------

### Bedrock Client Hostname Verifier

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Specifies the class name for the hostname verifier used by the Bedrock client. The class must have a public no-argument constructor.

```APIDOC
quarkus.langchain4j.bedrock."model-name".client.hostname-verifier

Description: The class name of the host name verifier. The class must have a public no-argument constructor.
Type: string
Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__CLIENT_HOSTNAME_VERIFIER
```

--------------------------------

### Using Image URLs in AI Service

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/quickstart-image.adoc

Demonstrates an alternative method for passing images to an AI service using a URL. The `@ImageUrl` annotation simplifies the process for remote images.

```java
String process(@ImageUrl String imageUrl);
```

--------------------------------

### Vertex AI Gemini Publisher Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configures the publisher for the Vertex AI Gemini model. This property specifies which publisher to use for the Gemini model.

```APIDOC
quarkus.langchain4j.vertexai.gemini.publisher
  Publisher of model
  Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PUBLISHER
  Default: `google`
```

--------------------------------

### Quarkus Langchain4j Gemini Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-ai-gemini.adoc

Configuration properties for enabling and setting up the Gemini AI model integration within Quarkus Langchain4j. This includes options for chat models, embedding models, API keys, publisher, base URL, and integration enablement.

```APIDOC
quarkus.langchain4j.ai.gemini.chat-model.enabled
  Description: Whether the model should be enabled
  Type: boolean
  Default: `true`
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_CHAT_MODEL_ENABLED`

quarkus.langchain4j.ai.gemini.embedding-model.enabled
  Description: Whether the model should be enabled
  Type: boolean
  Default: `true`
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_EMBEDDING_MODEL_ENABLED`

quarkus.langchain4j.ai.gemini.api-key
  Description: The api key
  Type: string
  Default: 
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_API_KEY`

quarkus.langchain4j.ai.gemini.publisher
  Description: Publisher of model
  Type: string
  Default: `google`
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_PUBLISHER`

quarkus.langchain4j.ai.gemini.base-url
  Description: Meant to be used for testing only in order to override the base URL used by the client
  Type: string
  Default: 
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_BASE_URL`

quarkus.langchain4j.ai.gemini.enable-integration
  Description: Whether to enable the integration. Defaults to `true`, which means requests are made to the Vertex AI Gemini provider. Set to `false` to disable all requests.
  Type: boolean
  Default: `true`
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_ENABLE_INTEGRATION`
```

--------------------------------

### Milvus Connection Host Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-milvus_quarkus.langchain4j.adoc

Configuration property for specifying the host address of the Milvus instance.

```APIDOC
quarkus.langchain4j.milvus.host: string
  Description: Host of the Milvus instance.
```

--------------------------------

### Chatbot Component Styling

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/codestarts/chatbot/runtime/src/main/codestarts/quarkus/langchain4j-chatbot-codestart/base/src/main/resources/META-INF/resources/index.html

Customizes the appearance of the 'chat-bot' web component, including avatar, header, body, and send button colors, as well as container dimensions.

```css
chat-bot {
  --chatbot-avatar-bg-color: rgba(237, 98, 128);
  --chatbot-avatar-margin: 10%;
  --chatbot-header-bg-color: rgba(237, 98, 128);
  --chatbot-header-title-color: #FFFFFF;
  --chatbot-body-bg-color: var(--main-bg-color);
  --chatbot-send-button-color: rgba(237, 98, 128);
  --chatbot-container-width: 500px;
  --chatbot-container-height: 600px;
}
```

--------------------------------

### Langchain4j Memory Management

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

This snippet illustrates memory management techniques in Langchain4j, focusing on conversational memory and context retention.

```Java
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.chat.ChatMessage;
import dev.langchain4j.model.chat.ChatMemory;
import dev.langchain4j.model.chat.TokenWindowChatMemory;
import dev.langchain4j.model.output.Response;

import java.util.List;

public class MemoryExample {

    private final ChatLanguageModel chatModel;
    private final ChatMemory chatMemory;

    public MemoryExample(ChatLanguageModel chatModel) {
        this.chatModel = chatModel;
        this.chatMemory = TokenWindowChatMemory.builder()
                .maxTokens(100)
                .build();
    }

    public String converse(String userMessage) {
        chatMemory.add(ChatMessage.userMessage(userMessage));

        Response<ChatMessage> response = chatModel.generate(chatMemory.messages());

        chatMemory.add(response.content());

        return response.content().text();
    }
}
```

--------------------------------

### Quarkus Langchain4j Gemini Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for enabling and setting up the Gemini AI model integration within Quarkus Langchain4j. This includes options for chat models, embedding models, API keys, publisher, base URL, and integration enablement.

```APIDOC
quarkus.langchain4j.ai.gemini.chat-model.enabled
  Description: Whether the model should be enabled
  Type: boolean
  Default: `true`
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_CHAT_MODEL_ENABLED`

quarkus.langchain4j.ai.gemini.embedding-model.enabled
  Description: Whether the model should be enabled
  Type: boolean
  Default: `true`
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_EMBEDDING_MODEL_ENABLED`

quarkus.langchain4j.ai.gemini.api-key
  Description: The api key
  Type: string
  Default: 
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_API_KEY`

quarkus.langchain4j.ai.gemini.publisher
  Description: Publisher of model
  Type: string
  Default: `google`
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_PUBLISHER`

quarkus.langchain4j.ai.gemini.base-url
  Description: Meant to be used for testing only in order to override the base URL used by the client
  Type: string
  Default: 
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_BASE_URL`

quarkus.langchain4j.ai.gemini.enable-integration
  Description: Whether to enable the integration. Defaults to `true`, which means requests are made to the Vertex AI Gemini provider. Set to `false` to disable all requests.
  Type: boolean
  Default: `true`
  Environment variable: `QUARKUS_LANGCHAIN4J_AI_GEMINI_ENABLE_INTEGRATION`
```

--------------------------------

### Duration Format

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-openai_quarkus.langchain4j.adoc

Explains the expected format for duration values in the configuration. It supports the standard `java.time.Duration` format and a simplified format for easier input.

```APIDOC
Duration Format:
  Supports standard `java.time.Duration` format (e.g., PT15M for 15 minutes).
  Simplified format:
    - Number only: Represents time in seconds.
    - Number followed by `ms`: Represents time in milliseconds.
    - Number followed by `h`, `m`, or `s`: Prefixed with `PT` (e.g., `10h` becomes `PT10H`).
    - Number followed by `d`: Prefixed with `P` (e.g., `2d` becomes `P2D`).
```

--------------------------------

### Set OpenAI API Key

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/samples/jbang-joke-bot/README.md

This snippet shows how to export your OpenAI API key as an environment variable, which is required for the Quarkus Langchain4j extension to authenticate with the OpenAI service.

```Shell
export QUARKUS_LANGCHAIN4J_OPENAI_API_KEY=<your-openai-api-key>
```

--------------------------------

### Hugging Face Embedding Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-hugging-face_quarkus.langchain4j.adoc

Configures the Hugging Face embedding model, including the inference endpoint URL and a setting to wait for model readiness. The inference endpoint URL is crucial for directing requests to the correct Hugging Face service.

```properties
quarkus.langchain4j.huggingface.embedding-model.inference-endpoint-url=https://api-inference.huggingface.co/pipeline/feature-extraction/sentence-transformers/all-MiniLM-L6-v2
quarkus.langchain4j.huggingface.embedding-model.wait-for-model=true
```

--------------------------------

### Duration Format for Quarkus Langchain4j

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-ollama.adoc

Explains the expected format for duration values in Quarkus Langchain4j configurations, referencing the `java.time.Duration` parsing rules and providing simplified formats.

```APIDOC
About the Duration format:

To write duration values, use the standard `java.time.Duration` format. See the link:https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/Duration.html#parse(java.lang.CharSequence)[Duration#parse() Java API documentation] for more information.

You can also use a simplified format, starting with a number:

* If the value is only a number, it represents time in seconds.
* If the value is a number followed by `ms`, it represents time in milliseconds.

In other cases, the simplified format is translated to the `java.time.Duration` format for parsing:

* If the value is a number followed by `h`, `m`, or `s`, it is prefixed with `PT`.
* If the value is a number followed by `d`, it is prefixed with `P`.
```

--------------------------------

### Image Model Provider Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-core.adoc

Configures the model provider for image generation models. This setting is crucial for specifying which service to use for image-related AI tasks.

```APIDOC
Environment variable: QUARKUS_LANGCHAIN4J__MODEL_NAME__IMAGE_MODEL_PROVIDER
Configuration property: quarkus.langchain4j."model-name".image-model.provider
```

--------------------------------

### Ollama Dev Services Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-ollama-devservices_quarkus.langchain4j.adoc

Configuration properties for enabling and customizing Ollama Dev Services in Quarkus Langchain4j. This includes enabling/disabling the service, specifying the container image, and setting the default model.

```APIDOC
quarkus.langchain4j.ollama.devservices.enabled
  Description: If Dev Services for OLlama has been explicitly enabled or disabled. Dev Services are generally enabled by default, unless there is an existing configuration present.
  Type: boolean
  Default: `true`
  Environment variable: `QUARKUS_LANGCHAIN4J_OLLAMA_DEVSERVICES_ENABLED`

quarkus.langchain4j.ollama.devservices.image-name
  Description: The OLlama container image to use.
  Type: string
  Default: `ollama/ollama:latest`
  Environment variable: `QUARKUS_LANGCHAIN4J_OLLAMA_DEVSERVICES_IMAGE_NAME`

quarkus.langchain4j.ollama.devservices.model
  Description: Model to install.
  Type: string
  Default: `orca-mini`
  Environment variable: `QUARKUS_LANGCHAIN4J_OLLAMA_DEVSERVICES_MODEL`
```

--------------------------------

### Vertex AI Gemini Integration Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Configuration properties for enabling and controlling the Vertex AI Gemini integration in Quarkus Langchain4j. This includes enabling the integration, logging requests and responses, and setting timeouts.

```APIDOC
quarkus.langchain4j.vertexai.gemini.enable-integration
--
Whether to enable the integration. Defaults to `true`, which means requests are made to the Vertex AI Gemini provider. Set to `false` to disable all requests.
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_ENABLE_INTEGRATION
--
|boolean
|`true`
```

```APIDOC
quarkus.langchain4j.vertexai.gemini.log-requests
--
Whether the Vertex AI client should log requests
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_LOG_REQUESTS
--
|boolean
|`false`
```

```APIDOC
quarkus.langchain4j.vertexai.gemini.log-responses
--
Whether the Vertex AI client should log responses
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_LOG_RESPONSES
--
|boolean
|`false`
```

```APIDOC
quarkus.langchain4j.vertexai.gemini.timeout
--
Timeout for requests to gemini APIs
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_TIMEOUT
--
|Duration
|`${QUARKUS.LANGCHAIN4J.TIMEOUT}`
```

--------------------------------

### Vertex AI Gemini Integration Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configuration properties for enabling and controlling the Vertex AI Gemini integration in Quarkus Langchain4j. This includes enabling the integration, logging requests and responses, and setting timeouts.

```APIDOC
quarkus.langchain4j.vertexai.gemini.enable-integration
--
Whether to enable the integration. Defaults to `true`, which means requests are made to the Vertex AI Gemini provider. Set to `false` to disable all requests.
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_ENABLE_INTEGRATION
--
|boolean
|`true`
```

```APIDOC
quarkus.langchain4j.vertexai.gemini.log-requests
--
Whether the Vertex AI client should log requests
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_LOG_REQUESTS
--
|boolean
|`false`
```

```APIDOC
quarkus.langchain4j.vertexai.gemini.log-responses
--
Whether the Vertex AI client should log responses
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_LOG_RESPONSES
--
|boolean
|`false`
```

```APIDOC
quarkus.langchain4j.vertexai.gemini.timeout
--
Timeout for requests to gemini APIs
Environment variable: QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_TIMEOUT
--
|Duration
|`${QUARKUS.LANGCHAIN4J.TIMEOUT}`
```

--------------------------------

### Milvus Server Connection Properties

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-milvus.adoc

Configuration properties for connecting to the Milvus server. This includes host, port, authentication token, username, password, and timeout settings. The database name is also configurable.

```APIDOC
quarkus.langchain4j.milvus.host
  The URL of the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_HOST
  Type: string
  Required: true

quarkus.langchain4j.milvus.port
  The port of the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_PORT
  Type: int
  Required: true

quarkus.langchain4j.milvus.token
  The authentication token for the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_TOKEN
  Type: string
  Required: false

quarkus.langchain4j.milvus.username
  The username for the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_USERNAME
  Type: string
  Required: false

quarkus.langchain4j.milvus.password
  The password for the Milvus server.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_PASSWORD
  Type: string
  Required: false

quarkus.langchain4j.milvus.timeout
  The timeout duration for the Milvus client. If not specified, 5 seconds will be used.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_TIMEOUT
  Type: Duration
  Required: false

quarkus.langchain4j.milvus.db-name
  Name of the database.
  Environment variable: QUARKUS_LANGCHAIN4J_MILVUS_DB_NAME
  Type: string
  Required: false
```

--------------------------------

### Bedrock Client Trust Store Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Specifies the location of the trust store for the Bedrock client. This can be a resource on the classpath or a file path.

```APIDOC
quarkus.langchain4j.bedrock.client.trust-store
  - The trust store location. Can point to either a classpath resource or a file.
  - Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK_CLIENT_TRUST_STORE
```

--------------------------------

### Watsonx Generation Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-watsonx_quarkus.langchain4j.adoc

Configuration properties for the Watsonx generation model in Quarkus Langchain4j. These settings control various aspects of text generation, including sampling strategies and input handling.

```properties
quarkus.langchain4j.temperature=1.0
```

```properties
quarkus.langchain4j.watsonx."model-name".generation-model.top-k=1
```

```properties
quarkus.langchain4j.watsonx."model-name".generation-model.top-p=1.0
```

```properties
quarkus.langchain4j.watsonx."model-name".generation-model.repetition-penalty=1.0
```

```properties
quarkus.langchain4j.watsonx."model-name".generation-model.truncate-input-tokens=0
```

--------------------------------

### Llama3 Models Path Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-llama3-java_quarkus.langchain4j.adoc

Specifies the location on the file system to cache Llama3 models. Defaults to `${user.home}/.langchain4j/models`.

```java
quarkus.langchain4j.llama3.models-path
```

--------------------------------

### Using MCP Tools in AI Services

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/mcp.adoc

Annotate AI service methods with `@McpToolBox` to enable the use of MCP tools. Specify the tool provider name in the annotation, or omit it to use all available MCP servers.

```java
@McpToolBox("github")
String useGithub(@UserMessage String userMessage);
```

```java
@McpToolBox
String useAllMcpServers(@UserMessage String userMessage);
```

--------------------------------

### Vertex AI Gemini Embedding Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini.adoc

Configuration properties for enabling and customizing the Vertex AI Gemini embedding model in Quarkus. Includes options for enabling the model, setting the project ID, location, and publisher.

```APIDOC
quarkus.langchain4j.vertexai.gemini.embedding-model.enabled
  - Description: Whether the model should be enabled
  - Type: boolean
  - Default: `true`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_EMBEDDING_MODEL_ENABLED`

quarkus.langchain4j.vertexai.gemini.project-id
  - Description: The unique identifier of the project
  - Type: string
  - Default: `dummy`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PROJECT_ID`

quarkus.langchain4j.vertexai.gemini.location
  - Description: GCP location
  - Type: string
  - Default: `dummy`
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_LOCATION`

quarkus.langchain4j.vertexai.gemini.publisher
  - Description: Publisher information
  - Type: string
  - Default: (not specified)
  - Environment Variable: `QUARKUS_LANGCHAIN4J_VERTEXAI_GEMINI_PUBLISHER`
```

--------------------------------

### Chroma Connection and Collection Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-chroma.adoc

Configures the connection details for the Chroma database, including the URL, collection name, request timeout, and whether to log requests. These settings are crucial for establishing communication with Chroma.

```APIDOC
quarkus.langchain4j.chroma.url
  - URL where the Chroma database is listening for requests
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_URL
  - Type: string
  - Required

quarkus.langchain4j.chroma.collection-name
  - The collection name.
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_COLLECTION_NAME
  - Type: string
  - Default: `default`

quarkus.langchain4j.chroma.timeout
  - The timeout duration for the Chroma client. If not specified, 5 seconds will be used.
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_TIMEOUT
  - Type: Duration (e.g., 5s, 100ms)

quarkus.langchain4j.chroma.log-requests
  - Whether requests to Chroma should be logged
  - Environment variable: QUARKUS_LANGCHAIN4J_CHROMA_LOG_REQUESTS
  - Type: boolean
```

--------------------------------

### Ingest Document into Redis

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/retrievers.adoc

Shows how to ingest created documents into a Redis database using the Quarkus LangChain4j extension. This involves configuring an ingestor component.

```Java
include::{examples-dir}/io/quarkiverse/langchain4j/samples/IngestorExampleWithRedis.java[]
```

--------------------------------

### Google Gemini Model Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/integration-tests/simple-ollama/src/main/resources/META-INF/resources/index.html

Configuration for using Google Gemini models with Langchain4j in Quarkus. This involves setting the API key and model name.

```APIDOC
GoogleGemini:
  # Your Google Gemini API key
  apiKey: "YOUR_GOOGLE_GEMINI_API_KEY"
  # The Gemini model to use (e.g., "gemini-pro")
  modelName: "gemini-pro"
  # Optional: Log requests and responses
  # logRequests: true
  # logResponses: true
```

--------------------------------

### Vertex AI Gemini Model Publisher Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-vertex-ai-gemini_quarkus.langchain4j.adoc

Define the publisher for the Vertex AI Gemini model. This is used to identify the provider of the AI model.

```Properties
quarkus.langchain4j.vertexai.gemini."model-name".publisher=dummy
```

--------------------------------

### Bedrock Embedding Model Client Hostname Verifier Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock_quarkus.langchain4j.adoc

Configures the class name of the hostname verifier for the Bedrock embedding model client. The specified class must have a public no-argument constructor.

```APIDOC
quarkus.langchain4j.bedrock."model-name".embedding-model.client.hostname-verifier

Description: The class name of the host name verifier. The class must have a public no-argument constructor.
Environment variable: QUARKUS_LANGCHAIN4J_BEDROCK__MODEL_NAME__EMBEDDING_MODEL_CLIENT_HOSTNAME_VERIFIER
Type: string
```

--------------------------------

### Bedrock Chat Model Client Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-bedrock.adoc

Configuration properties for the Bedrock chat model client, including connection pool size, keep-alive settings, hostname verification, and trust store configuration.

```APIDOC
quarkus.langchain4j.bedrock.chat-model.client.connection-pool-size
  Description: Connection pool size for the Bedrock client.
  Type: int
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_CONNECTION_POOL_SIZE

quarkus.langchain4j.bedrock.chat-model.client.keep-alive-enabled
  Description: If set to false disables the keep alive completely.
  Type: boolean
  Default: true
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_KEEP_ALIVE_ENABLED

quarkus.langchain4j.bedrock.chat-model.client.hostname-verifier
  Description: The class name of the host name verifier. The class must have a public no-argument constructor.
  Type: string
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_HOSTNAME_VERIFIER

quarkus.langchain4j.bedrock.chat-model.client.verify-host
  Description: Set whether hostname verification is enabled. Default is enabled. This setting should not be disabled in production as it makes the client vulnerable to MITM attacks.
  Type: boolean
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_VERIFY_HOST

quarkus.langchain4j.bedrock.chat-model.client.trust-store
  Description: The trust store location. Can point to either a classpath resource or a file.
  Type: string
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_TRUST_STORE

quarkus.langchain4j.bedrock.chat-model.client.trust-store-password
  Description: The trust store password.
  Type: string
  Environment Variable: QUARKUS_LANGCHAIN4J_BEDROCK_CHAT_MODEL_CLIENT_TRUST_STORE_PASSWORD
```

--------------------------------

### OpenTelemetry Exporter Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/observability.adoc

Configures the OpenTelemetry exporter in Quarkus to use the OTLP (OpenTelemetry Protocol) with protobuf format for sending traces.

```properties
quarkus.otel.exporter.otlp.traces.protocol=http/protobuf
```

--------------------------------

### Infinispan Client Configuration

Source: https://github.com/quarkiverse/quarkus-langchain4j/blob/main/docs/modules/ROOT/pages/includes/quarkus-langchain4j-infinispan_quarkus.langchain4j.adoc

Configures the Infinispan client for use with Quarkus Langchain4j. Allows specifying the client name, embedding vector dimension, cache name, and maximum distance for similarity searches.

```APIDOC
quarkus.langchain4j.infinispan.client-name
  The name of the Infinispan client to use. These clients are configured by means of the `infinispan-client` extension. If unspecified, it will use the default Infinispan client.
  Type: string
  Default: 

quarkus.langchain4j.infinispan.dimension
  The dimension of the embedding vectors. This has to be the same as the dimension of vectors produced by the embedding model that you use. For example, AllMiniLmL6V2QuantizedEmbeddingModel produces vectors of dimension 384. OpenAI's text-embedding-ada-002 produces vectors of dimension 1536.
  Type: long
  Default: required

quarkus.langchain4j.infinispan.cache-name
  Name of the cache that will be used in Infinispan when searching for related embeddings. If this cache doesn't exist, it will be created.
  Type: string
  Default: `embeddings-cache`

quarkus.langchain4j.infinispan.distance
  The maximum distance. The most distance between vectors is how close or far apart two embeddings are.
  Type: int
  Default: `3`
```