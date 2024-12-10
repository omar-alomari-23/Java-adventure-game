package org.uob.a2.parser;

/**
 * Represents a token in the parsing process, consisting of a {@code TokenType} and an optional value.
 *
 * <p>
 * Tokens are used to represent the smallest units of meaning in the command input,
 * such as keywords, or variables.
 * </p>
 */
public class Token {
    private TokenType tokenType;
    private String value;

    public Token(TokenType tokenType, String value) {
        this.tokenType = tokenType;
        this.value = value;
    }

    public Token(TokenType tokenType) {
        this.tokenType = tokenType;
        this.value = null;
    }


    public TokenType getTokenType() {
        return tokenType;
    }
    public static TokenType getTokenTypeByWord(String word) {
        if (word.equals("move")) {
            return TokenType.MOVE;
        } else if (word.equals("get")) {
            return TokenType.GET;
        } else if (word.equals("use")) {
            return TokenType.USE;
        } else if (word.equals("drop")) {
            return TokenType.DROP;
        } else if (word.equals("eol")) {
            return TokenType.EOL;
        } else if (word.equals("look")) {
            return TokenType.LOOK;
        } else if (word.equals("status")) {
            return TokenType.STATUS;
        } else if (word.equals("help")) {
            return TokenType.HELP;
        } else if (word.equals("quit")) {
            return TokenType.QUIT;
        } else if (word.equals("combine")) {
            return TokenType.COMBINE;
        } else if (word.equals("equip")) {
            return TokenType.EQUIP;
        }else if (word.equals("on") || word.equals("with") || word.equals("using")) {
            return TokenType.PREPOSITION;
        } else {
            return TokenType.VAR;
        }

    }
    public String getValue() {
        return value;
    }
    public void setTokenType(TokenType tokenType) {
        this.tokenType = tokenType;
    }
    public void setValue(String value) {
        this.value = value;
    }
    public String toString() {
        return tokenType + " : " + value;
    }

   
}
