package com.alpharip.staffmod.chattriage;
import java.util.List;
public final class TriageController {
    private final TriageService service;
    public TriageController(TriageService service) {
        if(service==null)throw new IllegalArgumentException("service");
        this.service=service;
    }
    public TriageRouteResult route(String id,String text,String sender,String source,long timestamp,boolean activeLane) {
        return service.route(id,text,sender,source,timestamp,activeLane);
    }
    public boolean addRule(TriageRule rule) {
        return service.addRule(rule);
    }
    public boolean removeRule(String id) {
        return service.removeRule(id);
    }
    public boolean updateLane(TriageLaneDefinition definition) {
        return service.updateLane(definition);
    }
    public List<TriageMessage> getMessages(TriageLane lane) {
        return service.getMessages(lane);
    }
    public void markRead(TriageLane lane) {
        service.markRead(lane);
    }
    public List<TriageSearchMatch> search(TriageSearchQuery query) {
        return service.search(query);
    }

    public TriageSnapshot snapshot() {
        return service.snapshot();
    }
    public TriageStatistics statistics() {
        return service.statistics();
    }
    public TriageSettingsValidation validate(TriageSettings settings) {
        return new TriageSettingsValidator().validate(settings);
    }
    public void clear() {
        service.clear();
    }
}
