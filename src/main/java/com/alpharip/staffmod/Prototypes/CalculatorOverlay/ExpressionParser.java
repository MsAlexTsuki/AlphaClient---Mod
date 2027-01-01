package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

/** Recursive-descent parser with standard operator precedence and parentheses. */
public final class ExpressionParser {
    private String input;
    private int position;
    public double parse(String expression) {
        input = expression;
        position = 0;
        double value = expression();
        skipWhitespace();
        if (position != input.length()) throw new IllegalArgumentException("Unexpected character at position " + position + ".");
        return value;
    }
    private double expression() {
        double value = term();
        while (true) {
            skipWhitespace();
            if (take('+')) value += term();
            else if (take('-')) value -= term();
            else return value;
        }
    }
    private double term() {
        double value = factor();
        while (true) {
            skipWhitespace();
            if (take('*')) value *= factor();
            else if (take('/')) {
                double divisor = factor();
                if (divisor == 0.0D) throw new ArithmeticException("Division by zero.");
                value /= divisor;
            } else if (take('%')) {
                double divisor = factor();
                if (divisor == 0.0D) throw new ArithmeticException("Modulo by zero.");
                value %= divisor;
            } else return value;
        }
    }
    private double factor() {
        skipWhitespace();
        if (take('+')) return factor();
        if (take('-')) return -factor();
        if (take('(')) {
            double value = expression();
            skipWhitespace();
            if (!take(')')) throw new IllegalArgumentException("Missing closing parenthesis.");
            return value;
        }
        return number();
    }
    private double number() {
        skipWhitespace();
        int start = position;
        boolean dot = false;
        while (position < input.length()) {
            char c = input.charAt(position);
            if (c >= '0' && c <= '9') position++;
            else if (c == '.' && !dot) { dot = true; position++; }
            else break;
        }
        if (start == position || (position == start + 1 && input.charAt(start) == '.'))
            throw new IllegalArgumentException("A number was expected at position " + position + ".");
        try { return Double.parseDouble(input.substring(start, position)); }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("Invalid number."); }
    }
    private boolean take(char expected) {
        if (position < input.length() && input.charAt(position) == expected) { position++; return true; }
        return false;
    }
    private void skipWhitespace() {
        while (position < input.length() && Character.isWhitespace(input.charAt(position))) position++;
    }
}