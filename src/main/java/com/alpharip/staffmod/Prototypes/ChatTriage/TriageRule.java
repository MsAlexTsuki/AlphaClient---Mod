package com.alpharip.staffmod.chattriage;
public final class TriageRule {
    private final String id, pattern;
    private final TriageLane lane;
    private final TriageMatchMode mode;
    private final int priority;
    private final boolean enabled, caseSensitive;
    public TriageRule(String id,String pattern,TriageLane lane,TriageMatchMode mode,int priority,boolean enabled,boolean caseSensitive) {
        if(id==null || id.trim().isEmpty() || pattern==null || pattern.isEmpty() || lane==null || mode==null)
        throw new IllegalArgumentException("Rule ID, pattern, lane and mode are required");
        this.id=id;
        this.pattern=pattern;
        this.lane=lane;
        this.mode=mode;
        this.priority=priority;
        this.enabled=enabled;
        this.caseSensitive=caseSensitive;
    }
    public String getId() {
        return id;
    }
    public String getPattern() {
        return pattern;
    }
    public TriageLane getLane() {
        return lane;
    }
    public TriageMatchMode getMode() {
        return mode;
    }
    public int getPriority() {
        return priority;
    }
    public boolean isEnabled() {
        return enabled;
    }
    public boolean isCaseSensitive() {
        return caseSensitive;
    }
}
