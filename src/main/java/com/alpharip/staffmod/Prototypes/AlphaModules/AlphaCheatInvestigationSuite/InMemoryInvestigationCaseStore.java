package com.alpharip.staffmod.alphacheatinvestigationsuite;

import java.util.ArrayList; import java.util.Collections; import java.util.LinkedHashMap; import java.util.List; import java.util.Map;

/** Process-local store; no persistence or cross-session sharing. */
public final class InMemoryInvestigationCaseStore implements InvestigationCaseStore {
 private final Map<String,InvestigationCase> cases=new LinkedHashMap<String,InvestigationCase>();
 public synchronized boolean add(InvestigationCase c){if(c==null||cases.containsKey(c.getId()))return false;cases.put(c.getId(),c);return true;} public synchronized InvestigationCase find(String id){return cases.get(id);} public synchronized List<InvestigationCase> list(){return Collections.unmodifiableList(new ArrayList<InvestigationCase>(cases.values()));} public synchronized boolean update(InvestigationCase c){if(c==null||!cases.containsKey(c.getId()))return false;cases.put(c.getId(),c);return true;} public synchronized void clear(){cases.clear();}
}
