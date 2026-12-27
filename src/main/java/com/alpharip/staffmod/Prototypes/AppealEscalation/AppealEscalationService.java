package com.alpharip.staffmod.Prototypes.AppealEscalation;
import java.util.UUID;
/** Permission-gated escalation lifecycle. Does not mutate the source appeal's status. */
public final class AppealEscalationService {
 private final AppealEscalationRepository repository;private final AppealEscalationAccessPolicy access;
 private final AppealEscalationValidator validator;private final AppealEscalationSettings settings;private final AppealEscalationClock clock;
 public AppealEscalationService(AppealEscalationRepository repository,AppealEscalationAccessPolicy access,AppealEscalationValidator validator,AppealEscalationSettings settings,AppealEscalationClock clock){
  if(repository==null||validator==null||settings==null||clock==null)throw new IllegalArgumentException("Required dependency missing");
  this.repository=repository;this.access=access;this.validator=validator;this.settings=settings;this.clock=clock;
 }
 public AppealEscalationResult create(AppealEscalationRequest r){
  if(!settings.isEnabled())return result(AppealEscalationResult.Code.DISABLED,null,"Escalations are disabled");
  String error=validator.validate(r,settings);if(error!=null)return result(AppealEscalationResult.Code.INVALID,null,error);
  if(access==null||!access.canCreate(r.getActorId().trim(),r.getAppealId().trim()))return result(AppealEscalationResult.Code.DENIED,null,"Escalation permission denied");
  String id=UUID.randomUUID().toString();
  if(!blank(r.getTargetReviewer())&&!access.canAssign(r.getActorId().trim(),id,r.getTargetReviewer().trim()))
   return result(AppealEscalationResult.Code.DENIED,null,"Initial reviewer assignment permission denied");
  long now=clock.now();if(now<=0)return result(AppealEscalationResult.Code.STORAGE_ERROR,null,"Invalid clock value");
  AppealEscalationEntry e=new AppealEscalationEntry(id,r.getAppealId(),r.getReason(),r.getActorId(),r.getTargetReviewer(), "",now,now,0,r.getPriority(),AppealEscalationStatus.OPEN);
  AppealEscalationEvent event=event(id,r.getActorId(),AppealEscalationEventType.CREATED,"Created with priority "+r.getPriority()+(blank(r.getTargetReviewer())?"":"; initial reviewer "+r.getTargetReviewer().trim()),now);
  return repository.create(e,event)?result(AppealEscalationResult.Code.CREATED,id,"Escalation created"):result(AppealEscalationResult.Code.STORAGE_ERROR,null,"Could not create escalation");
 }
 public AppealEscalationResult assign(String id,String actor,String reviewer){
  AppealEscalationEntry e=load(id);if(e==null)return result(AppealEscalationResult.Code.NOT_FOUND,id,"Escalation not found");
  if(blank(reviewer)||reviewer.trim().length()>64)return result(AppealEscalationResult.Code.INVALID,id,"Valid reviewer ID is required");
  if(access==null||!access.canAssign(actor,id,reviewer.trim()))return result(AppealEscalationResult.Code.DENIED,id,"Assignment permission denied");
  if(closed(e.getStatus()))return result(AppealEscalationResult.Code.CONFLICT,id,"Closed escalation cannot be reassigned");
  long now=clock.now();AppealEscalationEntry n=e.revise(reviewer,"",now,0,e.getPriority(),AppealEscalationStatus.ACKNOWLEDGED);
  return update(e,n,actor,AppealEscalationEventType.ASSIGNED,"Assigned to "+reviewer.trim(),now);
 }
 public AppealEscalationResult changeStatus(String id,String actor,AppealEscalationStatus status,String resolution){
  AppealEscalationEntry e=load(id);if(e==null)return result(AppealEscalationResult.Code.NOT_FOUND,id,"Escalation not found");
  if(status==null)return result(AppealEscalationResult.Code.INVALID,id,"Status is required");
  if(access==null||!access.canManage(actor,id))return result(AppealEscalationResult.Code.DENIED,id,"Escalation management permission denied");
  if(closed(e.getStatus()))return result(AppealEscalationResult.Code.CONFLICT,id,"Escalation is already closed");
  if(status==AppealEscalationStatus.OPEN||status==AppealEscalationStatus.WITHDRAWN&&e.getStatus()!=AppealEscalationStatus.OPEN)return result(AppealEscalationResult.Code.INVALID,id,"Invalid status transition");
  if(status==AppealEscalationStatus.RESOLVED||status==AppealEscalationStatus.REJECTED){String error=validator.validateNote(resolution,settings);if(error!=null)return result(AppealEscalationResult.Code.INVALID,id,error);}
  if(status==AppealEscalationStatus.WITHDRAWN&&!e.getCreatedBy().equals(actor))return result(AppealEscalationResult.Code.DENIED,id,"Only the creator may withdraw an open escalation");
  long now=clock.now();long closedAt=(status==AppealEscalationStatus.RESOLVED||status==AppealEscalationStatus.REJECTED||status==AppealEscalationStatus.WITHDRAWN)?now:0;
  AppealEscalationEntry n=e.revise(e.getAssignedReviewer(),resolution,now,closedAt,e.getPriority(),status);
  AppealEscalationEventType type=status==AppealEscalationStatus.RESOLVED?AppealEscalationEventType.RESOLVED:status==AppealEscalationStatus.REJECTED?AppealEscalationEventType.REJECTED:status==AppealEscalationStatus.WITHDRAWN?AppealEscalationEventType.WITHDRAWN:AppealEscalationEventType.STATUS_CHANGED;
  return update(e,n,actor,type,"Status changed to "+status+(blank(resolution)?"":": "+resolution.trim()),now);
 }
 public AppealEscalationResult changePriority(String id,String actor,AppealEscalationPriority priority){
  AppealEscalationEntry e=load(id);if(e==null)return result(AppealEscalationResult.Code.NOT_FOUND,id,"Escalation not found");
  if(priority==null)return result(AppealEscalationResult.Code.INVALID,id,"Priority is required");
  if(access==null||!access.canManage(actor,id))return result(AppealEscalationResult.Code.DENIED,id,"Escalation management permission denied");
  if(closed(e.getStatus()))return result(AppealEscalationResult.Code.CONFLICT,id,"Closed escalation cannot change priority");
  long now=clock.now();return update(e,e.revise(e.getAssignedReviewer(),e.getResolution(),now,0,priority,e.getStatus()),actor,AppealEscalationEventType.PRIORITY_CHANGED,"Priority changed to "+priority,now);
 }
 public AppealEscalationResult addNote(String id,String actor,String note){
  AppealEscalationEntry e=load(id);if(e==null)return result(AppealEscalationResult.Code.NOT_FOUND,id,"Escalation not found");
  String error=validator.validateNote(note,settings);if(error!=null)return result(AppealEscalationResult.Code.INVALID,id,error);
  if(access==null||!access.canManage(actor,id))return result(AppealEscalationResult.Code.DENIED,id,"Escalation management permission denied");
  long now=clock.now();return appendEvent(e,actor,AppealEscalationEventType.NOTE_ADDED,note.trim(),now);
 }
 public boolean canView(String actor,String appealId){return access!=null&&actor!=null&&appealId!=null&&access.canView(actor,appealId);}
 public java.util.List<AppealEscalationEntry> search(String actorId,AppealEscalationQuery query){
  java.util.List<AppealEscalationEntry> visible=new java.util.ArrayList<AppealEscalationEntry>();
  for(AppealEscalationEntry entry:new AppealEscalationSearchService(repository,settings).search(query))
   if(canView(actorId,entry.getAppealId()))visible.add(entry);
  return java.util.Collections.unmodifiableList(visible);
 }
 public AppealEscalationHistory history(String actorId,String escalationId){
  AppealEscalationEntry entry=load(escalationId);
  if(entry==null||!canView(actorId,entry.getAppealId()))return null;
  return new AppealEscalationHistory(entry.getId(),repository.getEvents(entry.getId()));
 }
 AppealEscalationSettings settings(){return settings;}
 private AppealEscalationResult appendEvent(AppealEscalationEntry e,String actor,AppealEscalationEventType type,String detail,long now){
  AppealEscalationEvent ev=event(e.getId(),actor,type,detail,now);
  return repository.update(e,e.revise(e.getAssignedReviewer(),e.getResolution(),now,e.getClosedAt(),e.getPriority(),e.getStatus()),ev)?result(AppealEscalationResult.Code.UPDATED,e.getId(),"History event added"):result(AppealEscalationResult.Code.CONFLICT,e.getId(),"Escalation changed; refresh and retry");
 }
 private AppealEscalationResult update(AppealEscalationEntry old,AppealEscalationEntry n,String actor,AppealEscalationEventType type,String detail,long now){
  AppealEscalationEvent ev=event(old.getId(),actor,type,detail,now);
  return repository.update(old,n,ev)?result(AppealEscalationResult.Code.UPDATED,old.getId(),"Escalation updated"):result(AppealEscalationResult.Code.CONFLICT,old.getId(),"Escalation changed; refresh and retry");
 }
 private AppealEscalationEntry load(String id){return blank(id)?null:repository.findById(id.trim());}
 private AppealEscalationEvent event(String id,String actor,AppealEscalationEventType type,String detail,long now){return new AppealEscalationEvent(UUID.randomUUID().toString(),id,actor,type,detail,now);}
 private boolean closed(AppealEscalationStatus s){return s==AppealEscalationStatus.RESOLVED||s==AppealEscalationStatus.REJECTED||s==AppealEscalationStatus.WITHDRAWN;}
 private boolean blank(String s){return s==null||s.trim().isEmpty();}
 private AppealEscalationResult result(AppealEscalationResult.Code c,String id,String m){return new AppealEscalationResult(c,id,m);}
}
