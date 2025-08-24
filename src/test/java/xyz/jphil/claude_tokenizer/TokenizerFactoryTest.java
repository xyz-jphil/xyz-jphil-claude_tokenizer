package xyz.jphil.claude_tokenizer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TokenizerFactoryTest {
    
    @Test
    void testFactoryReturnsService() {
        var service = TokenizerFactory.getDefaultService();
        assertNotNull(service);
        assertTrue(service.isHealthy());
        assertEquals("AnthropicClaudeTokenizer", service.getProviderInfo().name());
    }
    
    @Test
    void testBasicTokenization() throws Exception {
        var service = TokenizerFactory.getDefaultService();
        var result = service.countTokens("Hello world");
        
        assertNotNull(result);
        assertTrue(result.totalTokens() > 0);
        assertEquals("Hello world", result.originalText());
    }
    
    @Test
    void testSpecialCharacters() throws Exception {
        var service = TokenizerFactory.getDefaultService();
        var result = service.countTokens("hello:world");
        
        assertNotNull(result);
        assertEquals("hello:world", result.originalText());
        assertTrue(result.totalTokens() > 0);
    }
}