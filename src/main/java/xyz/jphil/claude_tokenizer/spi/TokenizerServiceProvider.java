package xyz.jphil.claude_tokenizer.spi;

import xyz.jphil.claude_tokenizer.api.TokenizerService;

/**
 * SPI interface for tokenizer service providers.
 */
public interface TokenizerServiceProvider {
    
    /**
     * Create a new instance of the tokenizer service.
     */
    TokenizerService createService();
    
    /**
     * Get the priority of this provider (higher = preferred).
     */
    default int getPriority() {
        return 0;
    }
    
    /**
     * Check if this provider is available/functional.
     */
    default boolean isAvailable() {
        return true;
    }
}