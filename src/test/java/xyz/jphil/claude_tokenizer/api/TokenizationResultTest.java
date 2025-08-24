package xyz.jphil.claude_tokenizer.api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TokenizationResultTest {
    
    @Test
    void testBasicResultCreation() {
        var text = "Hello world";
        var totalTokens = 15;
        
        var result = TokenizationResult.of(text, totalTokens);
        
        assertEquals(text, result.originalText());
        assertEquals(totalTokens, result.totalTokens());
        assertEquals(8, result.estimatedPayloadOverhead());
        assertEquals(7, result.contentTokens());
        assertEquals(2, result.wordCount());
        assertEquals(11, result.characterCount());
    }
    
    @Test
    void testDisplayText() {
        var longText = "a".repeat(150);
        var result = TokenizationResult.of(longText, 100);
        
        var display = result.displayText();
        assertTrue(display.length() <= 103);
        assertTrue(display.endsWith("..."));
    }
    
    @Test
    void testEmptyText() {
        var result = TokenizationResult.of("", 8);
        
        assertEquals(0, result.wordCount());
        assertEquals(0, result.characterCount());
        assertEquals(0, result.contentTokens());
    }
}