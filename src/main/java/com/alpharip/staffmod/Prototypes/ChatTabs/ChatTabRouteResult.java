package com.alpharip.staffmod.chattabs;
import java.util.*;
public final class ChatTabRouteResult {
    private final List<String> ids;
    private final String rule;
    public ChatTabRouteResult(List<String> ids,
    String rule){
        this.ids=Collections.unmodifiableList(new ArrayList<String>(ids));
        this.rule=rule;
    }
    public List<String> getTabIds(){
        return ids;
    }
    public String getMatchedRuleId(){
        return rule;
    }
    public boolean isRouted(){
        return !ids.isEmpty();
    }
}
