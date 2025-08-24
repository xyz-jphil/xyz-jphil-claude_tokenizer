package xyz.jphil.claude_tokenizer.spi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TokenizerServiceLoaderTest {
    
    @Test
    void testServiceLoading() {
        var providers = TokenizerServiceLoader.getAvailableProviders();
        assertFalse(providers.isEmpty());
        
        var service = TokenizerServiceLoader.getDefaultService();
        assertTrue(service.isPresent());
    }
    
    @Test
    void testProviderPriority() {
        var providers = TokenizerServiceLoader.getAvailableProviders();
        
        for (var provider : providers) {
            assertTrue(provider.getPriority() >= 0);
            assertTrue(provider.isAvailable());
        }
    }
}