package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class InvestigationNotesService {
 private final Map<String,List<InvestigationNote>> notes=new LinkedHashMap<String,List<InvestigationNote>>();
 public synchronized void add(InvestigationNote note){if(note==null)throw new IllegalArgumentException("note required");List<InvestigationNote> list=notes.get(note.getInvestigationId());if(list==null){list=new ArrayList<InvestigationNote>();notes.put(note.getInvestigationId(),list);}for(InvestigationNote old:list)if(old.getId().equals(note.getId()))throw new IllegalArgumentException("duplicate note id");list.add(note);}
 public synchronized List<InvestigationNote> list(String caseId){List<InvestigationNote> list=notes.get(caseId);return list==null?Collections.<InvestigationNote>emptyList():Collections.unmodifiableList(new ArrayList<InvestigationNote>(list));}
 public synchronized boolean remove(String caseId,String noteId){List<InvestigationNote> list=notes.get(caseId);if(list==null)return false;for(int i=0;i<list.size();i++)if(list.get(i).getId().equals(noteId)){list.remove(i);return true;}return false;}
}
