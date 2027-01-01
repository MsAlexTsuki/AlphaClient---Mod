package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/** Immutable regular-expression rule that starts a named countdown. */
public final class ChatEventRule {
    private final String id, name, expression;
    private final long durationMillis;
    private final boolean enabled, caseSensitive;

    public ChatEventRule(String id, String name, String expression,
            long durationMillis, boolean enabled, boolean caseSensitive) {
        this.id = required(id, "id");
        this.name = required(name, "name");
        this.expression = required(expression, "expression");
        if (durationMillis <= 0L)
            throw new IllegalArgumentException("durationMillis must be positive");
        try { Pattern.compile(this.expression); }
        catch (PatternSyntaxException ex) {
            throw new IllegalArgumentException("Invalid regular expression", ex);
        }
        this.durationMillis = durationMillis;
        this.enabled = enabled;
        this.caseSensitive = caseSensitive;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getExpression() { return expression; }
    public long getDurationMillis() { return durationMillis; }
    public boolean isEnabled() { return enabled; }
    public boolean isCaseSensitive() { return caseSensitive; }

    private static String required(String value, String field) {
        if (value == null || value.trim().isEmpty())
            throw new IllegalArgumentException(field + " cannot be blank");
        return value.trim();
    }
}
