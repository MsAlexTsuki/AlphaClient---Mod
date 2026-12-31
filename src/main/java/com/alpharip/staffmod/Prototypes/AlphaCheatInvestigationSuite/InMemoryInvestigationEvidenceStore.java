package com.alpharip.staffmod.alphacheatinvestigationsuite;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class InMemoryInvestigationEvidenceStore implements InvestigationEvidenceStore {
 private final List<InvestigationEvidenceReference> values=new ArrayList<InvestigationEvidenceReference>(); public synchronized boolean add(InvestigationEvidenceReference e){if(e==null)return false;values.add(e);return true;} public synchronized List<InvestigationEvidenceReference> listForCase(String id){List<InvestigationEvidenceReference> out=new ArrayList<InvestigationEvidenceReference>();for(InvestigationEvidenceReference e:values)if(id!=null&&id.equals(e.getCaseId()))out.add(e);return Collections.unmodifiableList(out);} public synchronized void clear(){values.clear();}
}
