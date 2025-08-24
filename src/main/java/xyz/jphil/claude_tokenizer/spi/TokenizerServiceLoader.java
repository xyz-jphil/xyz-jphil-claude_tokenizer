package xyz.jphil.claude_tokenizer.spi;

import xyz.jphil.claude_tokenizer.api.TokenizerService;
import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service loader for tokenizer providers.
 */
@Slf4j
public class TokenizerServiceLoader {
    
    private static final ServiceLoader<TokenizerServiceProvider> loader = 
        ServiceLoader.load(TokenizerServiceProvider.class);
    
    /**
     * Get the best available tokenizer service.
     */
    public static Optional<TokenizerService> getDefaultService() {
        return getAvailableProviders().stream()
            .max(Comparator.comparing(TokenizerServiceProvider::getPriority))
            .map(TokenizerServiceProvider::createService);
    }
    
    /**
     * Get all available tokenizer providers.
     */
    public static List<TokenizerServiceProvider> getAvailableProviders() {
        return loader.stream()
            .map(ServiceLoader.Provider::get)
            .filter(TokenizerServiceProvider::isAvailable)
            .collect(Collectors.toList());
    }
    
    /**
     * Reload service providers.
     */
    public static void reload() {
        loader.reload();
    }
}