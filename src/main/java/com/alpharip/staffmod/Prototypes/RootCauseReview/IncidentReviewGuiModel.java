package com.alpharip.staffmod.prototypes.rootcausereview;

public final class IncidentReviewGuiModel {
    private final IncidentReviewService service;
    private String selectedId,feedback="";
    public IncidentReviewGuiModel(IncidentReviewService service){if(service==null)throw new IllegalArgumentException("service required");this.service=service;}
    public IncidentReviewSnapshot snapshot(){return service.snapshot();}
    public IncidentRecord getSelected(){return selectedId==null?null:service.get(selectedId);}
    public void select(String id){if(service.get(id)==null)throw new IllegalArgumentException("unknown incident");selectedId=id;}
    public IncidentRecord createDemo(long now){IncidentReviewDraft d=new IncidentReviewDraft("Practice incident","A simulated incident used to demonstrate the review workflow.").reporter("Prototype demo").severity(IncidentSeverity.MEDIUM).directCause("A required verification step was skipped.").rootCause(IncidentRootCause.PROCESS_GAP).impact("A short service interruption in the simulated scenario.");IncidentRecord r=service.create(d,now);selectedId=r.getId();service.updatePlans(r.getId(),"Restore the expected verification step.","Add a documented pre-change checklist.",now,"Prototype demo");service.addAction(r.getId(),"Document the verification checklist","Unassigned",now,"Prototype demo");feedback="Demo incident created";return r;}
    public String getFeedback(){return feedback;} public void setFeedback(String v){feedback=v==null?"":v;}
}
