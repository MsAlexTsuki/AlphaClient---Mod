package com.alpharip.staffmod.Prototypes.AppealAssignment;

import java.time.Instant;
import java.util.UUID;
public final class AppealAssignmentService {
 private final AppealAssignmentRepository repository; private final AppealAssignmentValidator validator; private final AppealAssignmentSettings settings; private final AppealAssignmentAccessPolicy access; private final AppealAssignmentClock clock;
 public AppealAssignmentService(AppealAssignmentRepository repository,AppealAssignmentValidator validator,AppealAssignmentSettings settings,AppealAssignmentAccessPolicy access,AppealAssignmentClock clock){
  if(repository==null||validator==null||settings==null||clock==null)throw new IllegalArgumentException("Dependencies required");
  this.repository=repository;this.validator=validator;this.settings=settings;this.access=access;this.clock=clock;
 }
 public AppealAssignmentResult assign(AppealAssignmentRequest r){
  if(!settings.isEnabled())return result(AppealAssignmentResult.Code.DISABLED,null,"Assignment is disabled");
  String error=validator.validate(r);if(error!=null)return result(AppealAssignmentResult.Code.INVALID,null,error);
  if(access==null||!access.canAssign(r.getActorId(),r.getAppealId(),r.getStaffId()))return result(AppealAssignmentResult.Code.DENIED,null,"Assignment permission denied");
  for(AppealAssignmentEntry e:repository.findByAppeal(r.getAppealId()))if(e.getStatus()==AppealAssignmentStatus.ACTIVE&&e.getStaffId().equals(r.getStaffId())&&e.getRole()==r.getRole())return result(AppealAssignmentResult.Code.ALREADY_ASSIGNED,e.getAssignmentId(),"Staff member already has this active role");
  if(repository.findActiveByStaff(r.getStaffId()).size()>=settings.getMaxActiveAssignmentsPerStaff())return result(AppealAssignmentResult.Code.INVALID,null,"Staff assignment limit reached");
  if(r.getRole()==AppealAssignmentRole.PRIMARY_REVIEWER&&!settings.isAllowMultiplePrimaryReviewers())for(AppealAssignmentEntry e:repository.findByAppeal(r.getAppealId()))if(e.getStatus()==AppealAssignmentStatus.ACTIVE&&e.getRole()==AppealAssignmentRole.PRIMARY_REVIEWER)return result(AppealAssignmentResult.Code.INVALID,null,"Appeal already has an active primary reviewer");
  Instant now=clock.now();String id=UUID.randomUUID().toString();
  try{AppealAssignmentEntry e=new AppealAssignmentEntry(id,r.getAppealId().trim(),r.getStaffId().trim(),r.getActorId().trim(),r.getRole(),AppealAssignmentStatus.ACTIVE,now,now,r.getNotes());return repository.save(e)?result(AppealAssignmentResult.Code.ASSIGNED,id,"Staff member assigned"):result(AppealAssignmentResult.Code.STORAGE_ERROR,null,"Assignment could not be stored");}
  catch(RuntimeException ex){return result(AppealAssignmentResult.Code.STORAGE_ERROR,null,"Assignment could not be stored");}
 }
 public boolean changeStatus(String actor,String id,AppealAssignmentStatus status){
  if(access==null||id==null||status==null)return false;AppealAssignmentEntry e=repository.findById(id);if(e==null||!access.canManage(actor,e.getAppealId()))return false;
  return repository.update(e.withStatus(status,clock.now()));
 }
 public AppealAssignmentRepository getRepository(){return repository;}
 public boolean canView(String actor,String appeal){return access!=null&&access.canView(actor,appeal);}
 private AppealAssignmentResult result(AppealAssignmentResult.Code c,String id,String d){return new AppealAssignmentResult(c,id,d);}
}
