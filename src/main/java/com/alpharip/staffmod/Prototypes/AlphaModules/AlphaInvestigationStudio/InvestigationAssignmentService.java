package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Local assignment ledger; it does not resolve or validate staff ranks. */
public final class InvestigationAssignmentService {
 private final List<InvestigationAssignment> assignments=new ArrayList<InvestigationAssignment>();
 public synchronized void assign(InvestigationAssignment assignment){if(assignment==null)throw new IllegalArgumentException("assignment required");assignments.add(assignment);}
 public synchronized List<InvestigationAssignment> history(String caseId){List<InvestigationAssignment> out=new ArrayList<InvestigationAssignment>();for(InvestigationAssignment a:assignments)if(a.getInvestigationId().equals(caseId))out.add(a);return Collections.unmodifiableList(out);}
 public synchronized InvestigationAssignment current(String caseId){InvestigationAssignment current=null;for(InvestigationAssignment a:assignments)if(a.getInvestigationId().equals(caseId)&&(current==null||a.getAssignedAt()>=current.getAssignedAt()))current=a;return current;}
}
