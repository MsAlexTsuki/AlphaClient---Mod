package com.alpharip.staffmod.chatwordfilter;
import java.util.List;
public final class WordFilterController {
    private final WordFilterService service;
    public WordFilterController(WordFilterService service){if(service==null)throw new IllegalArgumentException("Service is required.");this.service=service;}
    public WordFilterResultCode addRule(WordFilterRule rule){return service.addRule(rule);}
    public boolean removeRule(String id){return service.removeRule(id);}
    public WordFilterDecision process(WordFilterRequest request){return service.process(request);}
    public void setEnabled(boolean enabled){service.setEnabled(enabled);}
    public List<WordFilterRecord> search(WordFilterRecordQuery query){return service.search(query);}
    public void clearRecords(){service.clearRecords();} public void clearRules(){service.clearRules();}
    public WordFilterSnapshot snapshot(){return service.snapshot();}
}