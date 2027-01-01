package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

import java.util.List;

/** Application-facing workflow for calculations, memory, and history. */
public final class CalcController {
    private final CalculatorEngine engine;
    private final CalcHistory history;
    private final CalcMemory memory = new CalcMemory();
    private final CalcFormatter formatter = new CalcFormatter();
    private CalcSettings settings;
    public CalcController(CalcSettings settings) {
        if (settings == null) throw new IllegalArgumentException("Settings are required.");
        this.settings = settings; engine = new CalculatorEngine(); history = new CalcHistory(settings.getHistoryLimit());
    }
    public CalcResult calculate(String expression, long timestamp) {
        if (!settings.isEnabled()) return CalcResult.failure("Calculator is disabled.");
        CalcResult result = engine.evaluate(expression);
        if (result.isSuccess() && settings.isKeepHistory())
            history.add(new CalcHistoryEntry(expression, result.getValue(), timestamp));
        return result;
    }
    public List<CalcHistoryEntry> getHistory() { return history.snapshot(); }
    public void clearHistory() { history.clear(); }
    public void storeMemory(double value) { memory.store(value); }
    public double recallMemory() { return memory.recall(); }
    public void clearMemory() { memory.clear(); }
    public String format(double value) { return formatter.format(value); }
    public CalcSettings getSettings() { return settings; }
}