package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

/** Immutable success or failure returned by the calculator engine. */
public final class CalcResult {
    private final boolean success;
    private final String expression;
    private final double value;
    private final String message;
    private CalcResult(boolean success, String expression, double value, String message) {
        this.success = success; this.expression = expression; this.value = value; this.message = message;
    }
    public static CalcResult success(String expression, double value) { return new CalcResult(true, expression, value, ""); }
    public static CalcResult failure(String message) { return new CalcResult(false, "", 0.0D, message); }
    public boolean isSuccess() { return success; }
    public String getExpression() { return expression; }
    public double getValue() { return value; }
    public String getMessage() { return message; }
}