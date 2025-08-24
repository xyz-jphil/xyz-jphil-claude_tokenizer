package xyz.jphil.claude_tokenizer.examples;

import lombok.extern.slf4j.Slf4j;
import xyz.jphil.claude_tokenizer.api.TokenizerException;
import xyz.jphil.claude_tokenizer.spi.TokenizerServiceLoader;

@Slf4j
public class BasicUsageExample {
    
    public static void main(String[] args) throws TokenizerException {
        log.info("=== Claude Tokenizer API Usage Example ===");
        
        // Get the default tokenizer service
        var service = TokenizerServiceLoader.getDefaultService()
            .orElseThrow(() -> new RuntimeException("No tokenizer service available"));
        
        log.info("Using provider: {}", service.getProviderInfo().name());
        
        // Count tokens for various text samples
        var samples = new String[]{
            "Hello world",
            "This is a longer text sample to analyze token distribution patterns.",
            "Short",
            ""
        };
        
        for (var text : samples) {
            var result = service.countTokens(text);
            
            log.info("Text: \"{}\"", result.displayText());
            log.info("  Total tokens: {}", result.totalTokens());
            log.info("  Content tokens: {}", result.contentTokens());
            log.info("  Tokens per word: {:.2f}", result.totalTokensPerWord());
            log.info("  Analysis took: {}ms", result.analysisDurationMs());
            log.info("");
        }
        
        // Demonstrate async usage
        log.info("=== Async Usage Demo ===");
        var asyncResult = service.countTokensAsync("Async tokenization test")
            .thenAccept(result -> log.info("Async result: {} tokens", result.totalTokens()));
            
        asyncResult.join();
        
        log.info("Health check: {}", service.isHealthy());
    }
}