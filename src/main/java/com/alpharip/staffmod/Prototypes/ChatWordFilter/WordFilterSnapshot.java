package com.alpharip.staffmod.chatwordfilter;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
public final class WordFilterSnapshot {
    private final WordFilterSettings settings; private final List<WordFilterRule> rules; private final List<WordFilterRecord> records;
    public WordFilterSnapshot(WordFilterSettings settings,List<WordFilterRule> rules,List<WordFilterRecord> records){this.settings=settings;this.rules=Collections.unmodifiableList(new ArrayList<WordFilterRule>(rules));this.records=Collections.unmodifiableList(new ArrayList<WordFilterRecord>(records));}
    public WordFilterSettings getSettings(){return settings;} public List<WordFilterRule> getRules(){return rules;} public List<WordFilterRecord> getRecords(){return records;}
}