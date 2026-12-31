package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
import java.util.*;
final class EvidenceSearchService {
 private final EvidenceRepository repository;private final EvidenceSettings settings;
 EvidenceSearchService(EvidenceRepository r,EvidenceSettings s){repository=r;settings=s;}
 List<EvidenceItem> search(EvidenceQuery q){
  if(q==null)q=new EvidenceQuery(null,null,null,null,null);List<EvidenceItem> out=new ArrayList<EvidenceItem>();
  for(EvidenceItem e:repository.findAll()){
   if(!q.getAppealId().isEmpty()&&!e.getAppealId().equalsIgnoreCase(q.getAppealId()))continue;
   if(!q.getSubmitter().isEmpty()&&!e.getSubmittedBy().equalsIgnoreCase(q.getSubmitter()))continue;
   if(q.getType()!=null&&q.getType()!=e.getType()||q.getStatus()!=null&&q.getStatus()!=e.getStatus())continue;
   if(!q.getText().isEmpty()&&!e.getLabel().toLowerCase(Locale.ROOT).contains(q.getText())&&!e.getDescription().toLowerCase(Locale.ROOT).contains(q.getText()))continue;
   out.add(e);
  }
  Collections.sort(out,new Comparator<EvidenceItem>(){public int compare(EvidenceItem a,EvidenceItem b){return a.getSubmittedAt()>b.getSubmittedAt()?-1:a.getSubmittedAt()==b.getSubmittedAt()?0:1;}});
  int max=settings.getMaxResults();if(out.size()>max)out=new ArrayList<EvidenceItem>(out.subList(0,max));return Collections.unmodifiableList(out);
 }
}
