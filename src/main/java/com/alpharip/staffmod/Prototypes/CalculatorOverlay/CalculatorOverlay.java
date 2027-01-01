package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Compatibility facade preserving the original idea's public API. */
public final class CalculatorOverlay {
    public static final String FEATURE_NAME = "Calculator Overlay";
    public static final String DESCRIPTION = "Provides guarded arithmetic operations and a calculation history.";

    private boolean enabled = true;
    private final Map<String, String> options = new LinkedHashMap<String, String>();
    private final List<String> records = new ArrayList<String>();
    private final CalculatorEngine engine = new CalculatorEngine();

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean value) { enabled = value; }
    public void setOption(String key, String value) {
        if (key == null || key.trim().isEmpty()) return;
        if (value == null) options.remove(key); else options.put(key, value);
    }
    public String getOption(String key, String fallback) {
        String value = options.get(key);
        return value == null ? fallback : value;
    }
    public Map<String, String> getOptions() {
        return Collections.unmodifiableMap(new LinkedHashMap<String, String>(options));
    }
    public void record(String value) { if (value != null) records.add(value); }
    public List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }
    public List<String> searchRecords(String query) {
        List<String> result = new ArrayList<String>();
        if (query == null || query.trim().isEmpty()) return getRecords();
        String normalized = query.toLowerCase(Locale.ROOT);
        for (String value : records) {
            if (value.toLowerCase(Locale.ROOT).contains(normalized)) result.add(value);
        }
        return result;
    }
    public void clearRecords() { records.clear(); }
    public double add(double a, double b) { return engine.calculate(a + "+" + b); }
    public double subtract(double a, double b) { return engine.calculate(a + "-" + b); }
    public double multiply(double a, double b) { return engine.calculate(a + "*" + b); }
    public double divide(double a, double b) { return engine.calculate(a + "/" + b); }
    public CalcResult calculate(String expression) { return engine.evaluate(expression); }
}