package com.alpharip.staffmod.chatwordfilter;
import java.util.ArrayList; import java.util.List;
public final class WordFilterSettingsValidator {
    public WordFilterSettingsValidation validate(WordFilterSettings s){
        List<String> e=new ArrayList<String>(); if(s==null)e.add("Settings are required.");
        else {if(s.getMaxRules()<1||s.getMaxRules()>10000)e.add("maxRules must be between 1 and 10000."); if(s.getMaxInputLength()<1||s.getMaxInputLength()>100000)e.add("maxInputLength must be between 1 and 100000."); if(s.getMaxRecords()<0||s.getMaxRecords()>100000)e.add("maxRecords must be between 0 and 100000.");}
        return new WordFilterSettingsValidation(e);
    }
}