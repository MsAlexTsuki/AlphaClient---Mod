package com.alpharip.staffmod.chatwordfilter;
public final class WordFilterMatch {
    private final WordFilterRule rule; private final int start,end;
    public WordFilterMatch(WordFilterRule rule,int start,int end){this.rule=rule;this.start=start;this.end=end;}
    public WordFilterRule getRule(){return rule;} public int getStart(){return start;} public int getEnd(){return end;}
}