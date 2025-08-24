package xyz.jphil.claude_tokenizer.api;

/**
 * Exception thrown when tokenization operations fail.
 */
public class TokenizerException extends Exception {
    
    public TokenizerException(String message) {
        super(message);
    }
    
    public TokenizerException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public TokenizerException(Throwable cause) {
        super(cause);
    }
}