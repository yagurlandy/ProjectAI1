package syntax;

import java.util.*;

/**
 * Lexical Analyzer for CS354 programming language
 */
public class Lexer {

    private String program;      // source program being interpreted
    private int position;        // index of next char in program


    private Set<String> whitespace = new HashSet<>();
    private Set<String> letters = new HashSet<>();
    private Set<String> keywords = new HashSet<>();
    private Set<String> digits = new HashSet<>();

    // operators supported by the language
    private Set<String> operators = new HashSet<>(Arrays.asList(
            "+", "-", "*", "/", ";", "=", "(", ")"
    ));

    /**
     * Creates a new lexical analyzer
     *
     * @param program - the program text to scan
     */
    public Lexer(String program) {
        this.program = program;
        position = 0;
        initWhitespace(whitespace);
        initLetters(letters);
        initKeywords(keywords);
        initDigits(digits);
    }

     private void initDigits(Set<String> s) {
        fill(s, '0', '9');
    }

    private void initKeywords(Set<String> keywords2) {
        //.... no keywords yet
    }

    private void initLetters(Set<String> s) {
        fill(s, 'A', 'Z');
        fill(s, 'a', 'z');
    }

    private void fill(Set<String> s, char lo, char hi) {
        for (char c = lo; c <= hi; c++) {
            s.add(c + "");
        }
    }

    private void initWhitespace(Set<String> s) {
        s.add(" ");
        s.add("\n");
        s.add("\t");
        s.add("\r"); // carriage return
    }

    private void advance() {
        this.position++;
    }

    private String peek() {
        if (hasChar()) {
            return program.charAt(position) + "";
        } else {
            return null;
        }
    }

    private String peekNext() {
        if (position + 1 < program.length()) {
            return program.charAt(position + 1) + "";
        } else {
            return null;
        }
    }

    // scan an identifier or keyword
    private Token nextKwID() {

        int old = this.position;
        advance();
        
        // scan the rest of the identifier or keyword (note: this is a very simple 
        // scanner that does not handle underscores or other characters that may be allowed in identifiers) 
        while (hasChar() && (letters.contains(peek()) || digits.contains(peek()))) {
            advance();
        }

        String lexeme = program.substring(old, position);

        if (keywords.contains(lexeme))
            return new Token(lexeme, lexeme);
        else
            return new Token("id", lexeme);
    }

    // scan a number     (note: this is a very simple number scanner that does not handle
    // scientific notation or other formats)
    private Token nextNum() {
        int old = this.position;
        boolean seenDot = false;

        // allow leading dot for numbers like .1
        if (peek().equals(".")) {
            seenDot = true;
            advance();
        }

        while (hasChar()) {
            String c = peek();
            if (digits.contains(c)) {
                advance();
            } else if (c.equals(".") && !seenDot) {
                seenDot = true;
                advance();
            } else {
                break;
            }
        }
        
        String lexeme = program.substring(old, position);
        return new Token("num", lexeme);
    }

    private void skipComment() {
        // assumes current position is at first '/' of a // comment
        advance(); // consume first '/'
        advance(); // consume second '/'
        while (hasChar() && !peek().equals("\n") && !peek().equals("\r")) {
            advance();
        }
        // consume newline chars too
        while (hasChar() && (peek().equals("\n") || peek().equals("\r"))) {
            advance();
        }
    }

    /**
     * Determines the kind of the next token (e.g., "id") and calls the
     * appropriate method to scan the token's lexeme (e.g., "foo").
     *
     * @return the scanned token.
     */
    public Token next() {

        while (hasChar() && whitespace.contains(peek())) {
            advance();
        }

        if (!hasChar()) {
            return new Token("EOF");
        } else if (hasChar() && letters.contains(peek())) {
            return nextKwID();
        }
        //	rest here!
        // comments (not tokens)
        if (peek().equals("/") && "/".equals(peekNext())) {
            skipComment();
            return next();
        }

        // numbers
        if (digits.contains(peek()) ||
            (peek().equals(".") && peekNext() != null && digits.contains(peekNext()))) {
            return nextNum();
        }

        // operators
        if (operators.contains(peek())) {
            String op = peek();
            advance();
            return new Token(op, op);
        }

        else {
            System.err.println("illegal character at position "+ position);
            position++;
            return next();
        }
    }

    /**
     * Determines if the current position of the lexer is in the bounds of the
     * program
     * @return true if there are more characters in program
     */
    public boolean hasChar() {
        return position < program.length();
    }

    /**
     * Getter for position of the lexer in the program
     * @return index of the current position of the scanner
     */
    public int getPosition() {
        return position;
    }
}