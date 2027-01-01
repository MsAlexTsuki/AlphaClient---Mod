package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

/** Supported binary arithmetic operations. */
public enum CalcOperation {
    ADD('+'), SUBTRACT('-'), MULTIPLY('*'), DIVIDE('/'), MODULO('%');
    private final char symbol;
    CalcOperation(char symbol) { this.symbol = symbol; }
    public char getSymbol() { return symbol; }
}