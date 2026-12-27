package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade for the original simple string-record idea and the structured decision log. */
public final class AppealDecisionLog {
    private final List<String> records=new ArrayList<String>();
    private boolean enabled=true;
    private final AppealDecisionService service;
    private final AppealDecisionSearchService search;
    public AppealDecisionLog(){
        AppealDecisionSettings settings=new AppealDecisionSettings();
        AppealDecisionRepository repository=new InMemoryAppealDecisionRepository();
        service=new AppealDecisionService(repository,new AppealDecisionValidator(),settings,null,new AppealDecisionClock());
        search=new AppealDecisionSearchService(repository,settings);
    }
    public AppealDecisionLog(AppealDecisionService service,AppealDecisionSearchService search){
        if(service==null||search==null)throw new IllegalArgumentException("Services are required");
        this.service=service;this.search=search;
    }
    public synchronized void addRecord(String record){if(record!=null&&!record.trim().isEmpty())records.add(record);}
    public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
    public synchronized boolean isEnabled(){return enabled;}
    public synchronized void setEnabled(boolean enabled){this.enabled=enabled;service.getSettings().setEnabled(enabled);}
    /** Clears only the legacy free-form strings; structured decision history is append-only. */
    public synchronized void clear(){records.clear();}
    public AppealDecisionService getService(){return service;}
    public AppealDecisionSearchService getSearchService(){return search;}
}
