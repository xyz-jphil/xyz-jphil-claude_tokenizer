package xyz.jphil.claude_tokenizer.providers.freshfriedfish;

import xyz.jphil.claude_tokenizer.api.TokenizerService;
import xyz.jphil.claude_tokenizer.spi.TokenizerServiceProvider;

public class FreshFriedFishTokenizerProvider implements TokenizerServiceProvider {
    
    @Override
    public TokenizerService createService() {
        return new FreshFriedFishTokenizerService();
    }
    
    @Override
    public int getPriority() {
        return 100;
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
}