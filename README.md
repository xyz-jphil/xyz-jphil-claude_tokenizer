# Claude Tokenizer API/SPI

A Java API/SPI module for Claude tokenization services with pluggable provider implementations.

## Features

- **Clean API**: Simple, fluent interfaces for token counting
- **SPI Pattern**: Pluggable providers for different tokenization services  
- **CLI Tool**: Command-line interface using PicoCLI
- **Comprehensive Analysis**: Token metrics, payload overhead estimation, efficiency ratios
- **Async Support**: Both synchronous and asynchronous tokenization
- **Modern Java**: Uses Java 21, Lombok, var declarations

## Usage

### Programmatic API

```java
// Get default service
var service = TokenizerServiceLoader.getDefaultService()
    .orElseThrow(() -> new RuntimeException("No tokenizer service available"));

// Count tokens
var result = service.countTokens("Hello world");
System.out.println("Tokens: " + result.totalTokens());
System.out.println("Content tokens: " + result.contentTokens());

// Async usage
service.countTokensAsync("Some text")
    .thenAccept(r -> System.out.println("Async result: " + r.totalTokens()));
```

### Command Line

```bash
# Basic usage
java -jar claude-tokenizer.jar "Hello world"

# From file
java -jar claude-tokenizer.jar document.txt
java -jar claude-tokenizer.jar --file "path with spaces.txt"

# Payload analysis
java -jar claude-tokenizer.jar --analyze-payload
```

## Build

```bash
mvnd clean package
```

## Run

```bash
# CLI
java -jar target/xyz-jphil-claude_tokenizer-1.0.0-SNAPSHOT.jar "text to analyze"

# Example
mvnd exec:java -Dexec.mainClass="claude.tokenizer.examples.BasicUsageExample"

# Tests
mvnd test
```

## Architecture

- **API**: Core interfaces (`TokenizerService`, `TokenizationResult`)  
- **SPI**: Service provider pattern for pluggable implementations
- **Providers**: `FreshFriedFishTokenizerProvider` - uses claude-tokenizer.vercel.app
- **CLI**: PicoCLI-based command-line tool

## Dependencies

- Java 21+
- Jackson (JSON processing)
- SLF4J + Logback (logging)  
- PicoCLI (CLI framework)
- Lombok (boilerplate reduction)
- JUnit 5 + Mockito (testing)