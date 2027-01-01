package com.alpharip.staffmod.alphacheatinvestigationsuite;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class InMemoryInvestigationNoteStore implements InvestigationNoteStore {
 private final List<InvestigationNote> notes=new ArrayList<InvestigationNote>(); public synchronized boolean add(InvestigationNote n){if(n==null)return false;notes.add(n);return true;} public synchronized List<InvestigationNote> listForCase(String id){List<InvestigationNote> out=new ArrayList<InvestigationNote>();for(InvestigationNote n:notes)if(id!=null&&id.equals(n.getCaseId()))out.add(n);return Collections.unmodifiableList(out);} public synchronized void clear(){notes.clear();}
}
