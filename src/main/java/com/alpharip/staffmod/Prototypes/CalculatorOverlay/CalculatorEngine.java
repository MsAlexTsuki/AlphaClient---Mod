package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

/** Coordinates expression validation, parsing, and result creation. */
public final class CalculatorEngine {
    private final ExpressionParser parser = new ExpressionParser();
    public double calculate(String expression) {
        CalcResult result = evaluate(expression);
        if (!result.isSuccess()) throw new ArithmeticException(result.getMessage());
        return result.getValue();
    }
    public CalcResult evaluate(String expression) {
        CalcInputValidator.Validation validation = CalcInputValidator.validate(expression);
        if (!validation.isValid()) return CalcResult.failure(validation.getMessage());
        try {
            double value = parser.parse(expression);
            if (Double.isNaN(value) || Double.isInfinite(value)) return CalcResult.failure("Result is not finite.");
            return CalcResult.success(expression, value);
        } catch (IllegalArgumentException ex) {
            return CalcResult.failure(ex.getMessage());
        } catch (ArithmeticException ex) {
            return CalcResult.failure(ex.getMessage());
        }
    }
}