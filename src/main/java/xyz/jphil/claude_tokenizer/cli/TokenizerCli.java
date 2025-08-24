package xyz.jphil.claude_tokenizer.cli;

import xyz.jphil.claude_tokenizer.TokenizerFactory;
import lombok.extern.slf4j.Slf4j;
import picocli.CommandLine.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.concurrent.Callable;
import picocli.CommandLine;
import xyz.jphil.claude_tokenizer.api.TokenizationResult;

@Slf4j
@Command(name = "claude-tokenizer", 
         version = "1.0.0",
         description = "Count tokens using Claude tokenization services",
         mixinStandardHelpOptions = true)
public class TokenizerCli implements Callable<Integer> {
    
    @Parameters(index = "0..*", 
               description = "Text to analyze or file path")
    String[] textOrFiles;
    
    @Option(names = {"--file", "-f"}, 
           description = "Explicitly specify that the next argument is a file path")
    boolean file;
    
    @Option(names = {"--analyzePayload"}, 
           description = "Run payload overhead analysis")
    boolean analyzePayload;
    
    @Option(names = {"--verbose", "-v"}, 
           description = "Enable verbose output")
    boolean verbose;
    
    public static void main(String[] args) {
        var exitCode = new CommandLine(new TokenizerCli()).execute(args);
        System.exit(exitCode);
    }
    
    @Override
    public Integer call() throws Exception {
        if (analyzePayload) {
            return runPayloadAnalysis();
        }
        
        if (textOrFiles == null || textOrFiles.length == 0) {
            System.err.println("Error: No text provided or file is empty");
            return 1;
        }
        
        var service = TokenizerFactory.getDefaultService();
            
        try {
            var text = getText();
            if (text.trim().isEmpty()) {
                System.err.println("Error: No text provided or file is empty");
                return 1;
            }
            
            var result = service.countTokens(text);
            displayResults(result);
            return 0;
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            if (verbose) {
                e.printStackTrace();
            }
            return 1;
        }
    }
    
    private String getText() throws Exception {
        var firstArg = textOrFiles[0];
        
        if (file) {
            if (textOrFiles.length < 2) {
                throw new IllegalArgumentException("--file flag requires a file path");
            }
            return readFile(textOrFiles[1]);
        }
        
        if (textOrFiles.length == 1 && isLikelyFilePath(firstArg)) {
            var filePath = Paths.get(firstArg);
            if (Files.exists(filePath) && Files.isRegularFile(filePath)) {
                return readFile(firstArg);
            }
        }
        
        return String.join(" ", textOrFiles);
    }
    
    private boolean isLikelyFilePath(String input) {
        if (input.contains("/") || input.contains("\\") || 
            (input.contains(".") && !input.contains(" "))) {
            return true;
        }
        
        try {
            return Files.exists(Paths.get(input));
        } catch (Exception e) {
            return false;
        }
    }
    
    private String readFile(String filePath) throws Exception {
        var path = Paths.get(filePath);
        if (!Files.exists(path)) {
            throw new Exception("File not found: " + filePath);
        }
        if (!Files.isRegularFile(path)) {
            throw new Exception("Path is not a regular file: " + filePath);
        }
        return Files.readString(path);
    }
    
    private void displayResults(TokenizationResult result) {
        System.out.println("=== CLAUDE TOKEN ANALYSIS ===");
        
        if (textOrFiles.length >= 1 && isLikelyFilePath(textOrFiles[0])) {
            var path = Paths.get(textOrFiles[0]);
            if (Files.exists(path)) {
                System.out.println("File: " + textOrFiles[0]);
            }
        }
        
        System.out.println("Input text: \"" + result.displayText() + "\"");
        
        System.out.println("--- Token Breakdown ---");
        System.out.println("Total tokens (with payload): " + result.totalTokens());
        System.out.println("Estimated payload overhead: " + result.estimatedPayloadOverhead());
        System.out.println("Content tokens (estimated): " + result.contentTokens());
        
        System.out.println("--- Text Statistics ---");
        System.out.println("Word count: " + result.wordCount());
        System.out.println("Character count: " + result.characterCount());
        
        if (result.wordCount() > 0) {
            System.out.printf("Total tokens per word: %.2f%n", result.totalTokensPerWord());
            System.out.printf("Content tokens per word: %.2f%n", result.contentTokensPerWord());
        }
        
        if (result.characterCount() > 0) {
            System.out.printf("Total tokens per character: %.2f%n", result.totalTokensPerCharacter());
            System.out.printf("Content tokens per character: %.2f%n", result.contentTokensPerCharacter());
        }
        
        System.out.println("");
        System.out.println("Provider: " + result.providerName());
        System.out.println("Analysis duration: " + result.analysisDurationMs() + "ms");
        System.out.println("Note: Payload overhead estimated at " + result.estimatedPayloadOverhead() + 
                         " tokens based on API wrapper structure.");
    }
    
    private Integer runPayloadAnalysis() {
        System.out.println("=== PAYLOAD OVERHEAD ANALYSIS ===");
        System.out.println("Testing various inputs to determine API payload overhead...");
        System.out.println("");
        
        var service = TokenizerFactory.getDefaultService();
        
        var testInputs = new String[]{
            "", "a", "ab", "abc", "abcd", "a b", "a b c", "hello", "hello world"
        };
        
        try {
            for (var input : testInputs) {
                var result = service.countTokens(input);
                var contentLength = input.length();
                var estimatedContentTokens = Math.max(1, (contentLength + 2) / 3);
                var estimatedOverhead = result.totalTokens() - estimatedContentTokens;
                
                System.out.printf("Input: %-12s | Total: %2d tokens | Est. content: %2d | Est. overhead: %2d%n", 
                    "\"" + input + "\"", result.totalTokens(), estimatedContentTokens, estimatedOverhead);
            }
            
            System.out.println("");
            System.out.println("Based on the pattern above, the payload overhead appears to be ~7 tokens.");
            System.out.println("This is used in the main analysis to separate content from API wrapper tokens.");
            return 0;
            
        } catch (Exception e) {
            System.err.println("Error during payload analysis: " + e.getMessage());
            return 1;
        }
    }
}