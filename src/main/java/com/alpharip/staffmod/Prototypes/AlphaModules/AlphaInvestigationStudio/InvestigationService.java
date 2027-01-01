package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Owns dossier lifecycle and a local audit trail. */
public final class InvestigationService {
 private final InvestigationRepository repository;private final List<InvestigationChange> history=new ArrayList<InvestigationChange>();
 public InvestigationService(InvestigationRepository repository){if(repository==null)throw new IllegalArgumentException("repository required");this.repository=repository;}
 public synchronized InvestigationCase create(String id,String title,String description,String actor,long now){InvestigationValidator.timestamp(now);if(repository.find(id)!=null)throw new IllegalArgumentException("investigation already exists");InvestigationCase item=new InvestigationCase(id,title,description,actor,"",now,now,InvestigationStatus.OPEN,InvestigationPriority.NORMAL);repository.save(item);record(id,actor,"Created investigation",now);return item;}
 public synchronized InvestigationCase update(String id,String title,String description,String assignee,InvestigationStatus status,InvestigationPriority priority,String actor,long now){InvestigationCase old=require(id);InvestigationCase next=old.update(title,description,assignee,status,priority,now);repository.save(next);record(id,actor,"Updated investigation details",now);return next;}
 public synchronized boolean delete(String id,String actor,long now){if(repository.find(id)==null)return false;boolean removed=repository.delete(id);if(removed)record(id,actor,"Deleted investigation",now);return removed;}
 public synchronized InvestigationCase get(String id){return repository.find(id);}
 public synchronized List<InvestigationCase> list(){return repository.findAll();}
 public synchronized List<InvestigationChange> history(String id){List<InvestigationChange> out=new ArrayList<InvestigationChange>();for(InvestigationChange c:history)if(c.getInvestigationId().equals(id))out.add(c);return Collections.unmodifiableList(out);}
 private InvestigationCase require(String id){InvestigationCase c=repository.find(id);if(c==null)throw new IllegalArgumentException("unknown investigation: "+id);return c;}
 private void record(String id,String actor,String change,long now){history.add(new InvestigationChange(id,actor,change,now));}
}
