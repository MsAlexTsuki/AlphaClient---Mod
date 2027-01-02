package com.alpharip.staffmod.chatwordfilter;
public final class WordFilterRule {
    private final String id, term, replacement;
    private final WordFilterCategory category;
    private final WordFilterMatchMode mode;
    private final WordFilterAction action;
    private final int priority;
    private final boolean enabled, caseSensitive;
    public WordFilterRule(String id,String term,WordFilterCategory category,WordFilterMatchMode mode,WordFilterAction action,String replacement,int priority,boolean enabled,boolean caseSensitive) {
        this.id=id; this.term=term; this.category=category; this.mode=mode; this.action=action; this.replacement=replacement; this.priority=priority; this.enabled=enabled; this.caseSensitive=caseSensitive;
    }
    public String getId(){return id;} public String getTerm(){return term;} public String getReplacement(){return replacement;}
    public WordFilterCategory getCategory(){return category;} public WordFilterMatchMode getMode(){return mode;}
    public WordFilterAction getAction(){return action;} public int getPriority(){return priority;}
    public boolean isEnabled(){return enabled;} public boolean isCaseSensitive(){return caseSensitive;}
}