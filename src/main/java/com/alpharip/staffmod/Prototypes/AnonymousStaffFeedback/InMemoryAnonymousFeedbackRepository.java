package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

import java.util.*;
public final class InMemoryAnonymousFeedbackRepository implements AnonymousFeedbackRepository {
 private final Map<String,AnonymousFeedbackEntry> entries=new LinkedHashMap<String,AnonymousFeedbackEntry>();
 public synchronized boolean save(AnonymousFeedbackEntry e){if(e==null||entries.containsKey(e.getId()))return false;entries.put(e.getId(),e);return true;}
 public synchronized AnonymousFeedbackEntry findById(String id){return entries.get(id);}
 public synchronized List<AnonymousFeedbackEntry> findAll(){return Collections.unmodifiableList(new ArrayList<AnonymousFeedbackEntry>(entries.values()));}
 public synchronized boolean update(AnonymousFeedbackEntry e){if(e==null||!entries.containsKey(e.getId()))return false;entries.put(e.getId(),e);return true;}
 public synchronized boolean delete(String id){return id!=null&&entries.remove(id)!=null;}
}
