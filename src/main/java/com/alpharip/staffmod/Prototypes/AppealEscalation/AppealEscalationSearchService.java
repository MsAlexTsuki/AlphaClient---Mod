package com.alpharip.staffmod.Prototypes.AppealEscalation;
import java.util.*;
public final class AppealEscalationSearchService {
 private final AppealEscalationRepository repository;private final AppealEscalationSettings settings;
 public AppealEscalationSearchService(AppealEscalationRepository r,AppealEscalationSettings s){if(r==null||s==null)throw new IllegalArgumentException("Dependencies required");repository=r;settings=s;}
 public List<AppealEscalationEntry> search(AppealEscalationQuery q){
  if(q==null)q=new AppealEscalationQuery(null,null,null,null,null,null);List<AppealEscalationEntry> out=new ArrayList<AppealEscalationEntry>();
  for(AppealEscalationEntry e:repository.findAll()){
   if(!q.getAppealId().isEmpty()&&!e.getAppealId().equalsIgnoreCase(q.getAppealId()))continue;
   if(!q.getReviewer().isEmpty()&&!e.getAssignedReviewer().toLowerCase(Locale.ROOT).contains(q.getReviewer()))continue;
   if(!q.getCreator().isEmpty()&&!e.getCreatedBy().equalsIgnoreCase(q.getCreator()))continue;
   if(q.getStatus()!=null&&e.getStatus()!=q.getStatus())continue;if(q.getPriority()!=null&&e.getPriority()!=q.getPriority())continue;
   if(!q.getText().isEmpty()&&!e.getReason().toLowerCase(Locale.ROOT).contains(q.getText())&&!e.getResolution().toLowerCase(Locale.ROOT).contains(q.getText()))continue;
   out.add(e);
  }
  Collections.sort(out,new Comparator<AppealEscalationEntry>(){public int compare(AppealEscalationEntry a,AppealEscalationEntry b){return b.getUpdatedAt()<a.getUpdatedAt()?-1:b.getUpdatedAt()==a.getUpdatedAt()?0:1;}});
  int max=settings.getMaxResults();if(out.size()>max)out=new ArrayList<AppealEscalationEntry>(out.subList(0,max));return Collections.unmodifiableList(out);
 }
}
