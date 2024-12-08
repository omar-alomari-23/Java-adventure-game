package org.uob.a2.parser;

import java.util.ArrayList;

/**
 * The {@code Tokeniser} class is responsible for converting a string input into a list of tokens
 * that can be parsed into commands by the game.
 * 
 * <p>
 * The tokeniser identifies keywords, variables, and special symbols, assigning each a {@code TokenType}.
 * </p>
 */
public class Tokeniser {
    ArrayList<Token> tokens ;

    public Tokeniser() {
        tokens = new ArrayList<Token>();
    }
    public String sanitise(String input) {
        return input.trim().toLowerCase();
    }
    public void tokenise(String input) {
        tokens.clear();
        String[] words = sanitise(input).split(" ");
        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }
            //return enum data type equivalent to the word
            TokenType tokenType = Token.getTokenTypeByWord(word);
            //we will put the enum to object of token
            tokens.add(new Token(tokenType, word));
        }
        //add end of line token
        tokens.add(new Token(TokenType.EOL));
    }
    public ArrayList<Token> getTokens() {
        return tokens;
    }




   
}
