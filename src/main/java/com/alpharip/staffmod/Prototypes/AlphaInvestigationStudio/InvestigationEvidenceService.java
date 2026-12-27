package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class InvestigationEvidenceService {
 private final Map<String,List<InvestigationEvidence>> evidence=new LinkedHashMap<String,List<InvestigationEvidence>>();
 public synchronized void add(InvestigationEvidence item){if(item==null)throw new IllegalArgumentException("evidence required");List<InvestigationEvidence> list=evidence.get(item.getInvestigationId());if(list==null){list=new ArrayList<InvestigationEvidence>();evidence.put(item.getInvestigationId(),list);}for(InvestigationEvidence old:list)if(old.getId().equals(item.getId()))throw new IllegalArgumentException("duplicate evidence id");list.add(item);}
 public synchronized List<InvestigationEvidence> list(String caseId){List<InvestigationEvidence> list=evidence.get(caseId);return list==null?Collections.<InvestigationEvidence>emptyList():Collections.unmodifiableList(new ArrayList<InvestigationEvidence>(list));}
 public synchronized boolean remove(String caseId,String evidenceId){List<InvestigationEvidence> list=evidence.get(caseId);if(list==null)return false;for(int i=0;i<list.size();i++)if(list.get(i).getId().equals(evidenceId)){list.remove(i);return true;}return false;}
}
