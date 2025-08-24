package xyz.jphil.claude_tokenizer;

import xyz.jphil.claude_tokenizer.api.TokenizerService;
import xyz.jphil.claude_tokenizer.providers.freshfriedfish.FreshFriedFishTokenizerService;

/**
 * Simple factory for tokenizer services.
 */
public class TokenizerFactory {
    
    /**
     * Get the default tokenizer service.
     */
    public static TokenizerService getDefaultService() {
        return new FreshFriedFishTokenizerService();
    }
}