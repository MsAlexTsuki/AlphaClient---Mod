package com.alpharip.staffmod.prototypes.rootcausereview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class IncidentRecord {
    private final String id, title, description, reporter;
    private final long createdAt;
    private String directCause, impact, correctiveAction, preventionPlan;
    private IncidentSeverity severity;
    private IncidentRootCause rootCause;
    private IncidentStatus status;
    private long updatedAt, closedAt;
    private final List<IncidentTimelineEntry> timeline = new ArrayList<IncidentTimelineEntry>();
    private final List<IncidentActionItem> actions = new ArrayList<IncidentActionItem>();
    IncidentRecord(String id, IncidentReviewDraft d, long now) {
        this.id=id; title=d.getTitle().trim(); description=d.getDescription().trim(); reporter=d.getReporter()==null?"Unknown":d.getReporter().trim();
        directCause=clean(d.getDirectCause()); impact=clean(d.getImpact()); severity=d.getSeverity(); rootCause=d.getRootCause();
        status=IncidentStatus.OPEN; createdAt=now; updatedAt=now; addTimeline("System", "Incident created");
    }
    private static String clean(String s) { return s==null?"":s.trim(); }
    void addTimeline(String author,String event) { timeline.add(new IncidentTimelineEntry(updatedAt,author,event)); }
    void touch(long now) { updatedAt=now; }
    void setStatus(IncidentStatus s,long now,String author) { status=s; updatedAt=now; if(s==IncidentStatus.CLOSED) closedAt=now; addTimeline(author,"Status changed to "+s.getLabel()); }
    void setAnalysis(String direct, IncidentRootCause root, String impact, long now, String author) { directCause=clean(direct); rootCause=root; this.impact=clean(impact); updatedAt=now; addTimeline(author,"Root-cause analysis updated"); }
    void setPlans(String corrective,String prevention,long now,String author) { correctiveAction=clean(corrective); preventionPlan=clean(prevention); updatedAt=now; addTimeline(author,"Corrective and preventive plans updated"); }
    void addAction(IncidentActionItem item,long now,String author) { actions.add(item); updatedAt=now; addTimeline(author,"Action added: "+item.getDescription()); }
    public String getId(){return id;} public String getTitle(){return title;} public String getDescription(){return description;} public String getReporter(){return reporter;}
    public long getCreatedAt(){return createdAt;} public long getUpdatedAt(){return updatedAt;} public long getClosedAt(){return closedAt;}
    public String getDirectCause(){return directCause;} public String getImpact(){return impact;} public String getCorrectiveAction(){return correctiveAction;} public String getPreventionPlan(){return preventionPlan;}
    public IncidentSeverity getSeverity(){return severity;} public IncidentRootCause getRootCause(){return rootCause;} public IncidentStatus getStatus(){return status;}
    public List<IncidentTimelineEntry> getTimeline(){return Collections.unmodifiableList(new ArrayList<IncidentTimelineEntry>(timeline));}
    public List<IncidentActionItem> getActions(){return Collections.unmodifiableList(new ArrayList<IncidentActionItem>(actions));}
}
