package xyz.jphil.claude_tokenizer.providers.freshfriedfish;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import xyz.jphil.claude_tokenizer.api.TokenizerException;

class SpecialCharactersTest {
    
    private final FreshFriedFishTokenizerService service = new FreshFriedFishTokenizerService();
    
    @Test
    void testColonCharacter() throws TokenizerException {
        var result = service.countTokens("hello:world");
        
        assertNotNull(result);
        assertEquals("hello:world", result.originalText());
        assertTrue(result.totalTokens() > 0);
    }
    
    @Test
    void testVariousSpecialCharacters() throws TokenizerException {
        var testStrings = new String[]{
            "hello:world",
            "path/to/file",
            "user@domain.com",
            "https://example.com",
            "question?answer",
            "hash#tag",
            "percent%encoded",
            "space and tabs\t",
            "newline\ncharacter",
            "unicode: 你好世界"
        };
        
        for (var text : testStrings) {
            var result = service.countTokens(text);
            assertNotNull(result, "Failed for text: " + text);
            assertEquals(text, result.originalText());
            assertTrue(result.totalTokens() > 0, "No tokens for text: " + text);
        }
    }
}