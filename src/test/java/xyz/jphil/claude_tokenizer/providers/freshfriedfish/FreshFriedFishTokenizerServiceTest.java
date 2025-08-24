package xyz.jphil.claude_tokenizer.providers.freshfriedfish;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import xyz.jphil.claude_tokenizer.api.TokenizerException;

class FreshFriedFishTokenizerServiceTest {
    
    private final FreshFriedFishTokenizerService service = new FreshFriedFishTokenizerService();
    
    @Test
    void testBasicTokenCounting() throws TokenizerException {
        var result = service.countTokens("Hello world");
        
        assertNotNull(result);
        assertTrue(result.totalTokens() > 0);
        assertEquals("Hello world", result.originalText());
        assertEquals("AnthropicClaudeTokenizer", result.providerName());
    }
    
    @Test
    void testProviderInfo() {
        var info = service.getProviderInfo();
        
        assertEquals("AnthropicClaudeTokenizer", info.name());
        assertTrue(info.requiresInternet());
        assertEquals(8, info.defaultPayloadOverhead());
    }
    
    @Test
    void testAsyncTokenCounting() {
        var future = service.countTokensAsync("Test text");
        
        assertDoesNotThrow(() -> {
            var result = future.get();
            assertNotNull(result);
            assertTrue(result.totalTokens() > 0);
        });
    }
}