package com.alpharip.staffmod.Prototypes.AppealAssignment;

import java.util.*;
public final class AppealAssignmentSearchService {
 public List<AppealAssignmentEntry> search(AppealAssignmentRepository repo,AppealAssignmentQuery q){
  if(repo==null)throw new IllegalArgumentException("repository required");List<AppealAssignmentEntry> out=new ArrayList<AppealAssignmentEntry>();
  for(AppealAssignmentEntry e:repo.findAll()){if(q!=null&&q.getAppealId()!=null&&!q.getAppealId().equals(e.getAppealId()))continue;if(q!=null&&q.getStaffId()!=null&&!q.getStaffId().equals(e.getStaffId()))continue;if(q!=null&&q.getRole()!=null&&q.getRole()!=e.getRole())continue;if(q!=null&&q.getStatus()!=null&&q.getStatus()!=e.getStatus())continue;out.add(e);}
  return Collections.unmodifiableList(out);
 }
}
