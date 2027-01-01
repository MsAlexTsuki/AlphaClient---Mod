package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

public final class InvestigationWorkflowStep {
 private final String id,title,details;private final int order;private final boolean required;
 public InvestigationWorkflowStep(String id,String title,String details,int order,boolean required){this.id=InvestigationValidator.required(id,"step id");this.title=InvestigationValidator.required(title,"step title");this.details=InvestigationValidator.optional(details);if(order<0)throw new IllegalArgumentException("order cannot be negative");this.order=order;this.required=required;}
 public String getId(){return id;}public String getTitle(){return title;}public String getDetails(){return details;}public int getOrder(){return order;}public boolean isRequired(){return required;}
}
