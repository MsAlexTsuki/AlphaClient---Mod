package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Validates configured query, term and saved-search limits. */
public final class ChatSearchSettingsValidator  {
    public List<String> validate(ChatSearchSettings s) {
        List<String> e=new ArrayList<String>();
        if(s==null) {
            e.add("Settings are required.");
            return Collections.unmodifiableList(e);
        }
        if(s.getMaxQuery()<1||s.getMaxQuery()>4096)e.add("Query length must be 1..4096.");
        if(s.getMaxTerms()<1||s.getMaxTerms()>128)e.add("Term count must be 1..128.");
        if(s.getMaxResults()<1||s.getMaxResults()>5000)e.add("Result count must be 1..5000.");
        if(s.getMaxSaved()<0||s.getMaxSaved()>1000)e.add("Saved searches must be 0..1000.");
        return Collections.unmodifiableList(e);
    }
}
