package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
import java.util.*;import java.util.UUID;
/** Permission-gated evidence metadata lifecycle. It never fetches or renders referenced content. */
public final class EvidenceService {
 private final EvidenceRepository repository;private final EvidenceAccessPolicy access;private final EvidenceValidator validator;private final EvidenceSettings settings;private final EvidenceClock clock;
 public EvidenceService(EvidenceRepository r,EvidenceAccessPolicy a,EvidenceValidator v,EvidenceSettings s,EvidenceClock c){
  if(r==null||v==null||s==null||c==null)throw new IllegalArgumentException("Required dependency missing");repository=r;access=a;validator=v;settings=s;clock=c;
 }
 public EvidenceResult submit(EvidenceRequest r){
  if(!settings.isEnabled())return result(EvidenceResult.Code.DISABLED,null,"Evidence viewer disabled");
  String error=validator.validate(r,settings);if(error!=null)return result(EvidenceResult.Code.INVALID,null,error);
  if(access==null||!access.canSubmit(r.getSubmittedBy().trim(),r.getAppealId().trim()))return result(EvidenceResult.Code.DENIED,null,"Evidence submission permission denied");
  long now=clock.now();if(now<=0)return result(EvidenceResult.Code.STORAGE_ERROR,null,"Invalid clock value");
  String id=UUID.randomUUID().toString();EvidenceItem item=new EvidenceItem(id,r.getAppealId(),r.getLabel(),r.getReference(),r.getDescription(),r.getSubmittedBy(),"","",r.getType(),EvidenceStatus.SUBMITTED,now,now);
  return repository.add(item,event(id,r.getSubmittedBy(),EvidenceEventType.ADDED,"Evidence metadata submitted",now))?result(EvidenceResult.Code.ADDED,id,"Evidence metadata added"):result(EvidenceResult.Code.STORAGE_ERROR,null,"Could not add evidence");
 }
 public EvidenceResult review(String id,String actor,EvidenceStatus status,String note){
  EvidenceItem item=load(id);if(item==null)return result(EvidenceResult.Code.NOT_FOUND,id,"Evidence not found");
  if(status==null||status==EvidenceStatus.SUBMITTED||status==EvidenceStatus.WITHDRAWN)return result(EvidenceResult.Code.INVALID,id,"Invalid review status");
  if(access==null||!access.canReview(actor,id))return result(EvidenceResult.Code.DENIED,id,"Evidence review permission denied");
  if(item.getStatus()==EvidenceStatus.WITHDRAWN)return result(EvidenceResult.Code.CONFLICT,id,"Withdrawn evidence cannot be reviewed");
  if(status==EvidenceStatus.REJECTED||status==EvidenceStatus.NEEDS_CLARIFICATION||status==EvidenceStatus.ACCEPTED){
   String error=validator.validateNote(note,settings);if(error!=null)return result(EvidenceResult.Code.INVALID,id,error);
  }
  long now=clock.now();EvidenceItem revised=item.revise(status,actor,note,now);
  return update(item,revised,actor,EvidenceEventType.STATUS_CHANGED,"Status changed to "+status+(note==null?"":": "+note.trim()),now);
 }
 public EvidenceResult addNote(String id,String actor,String note){
  EvidenceItem item=load(id);if(item==null)return result(EvidenceResult.Code.NOT_FOUND,id,"Evidence not found");
  String error=validator.validateNote(note,settings);if(error!=null)return result(EvidenceResult.Code.INVALID,id,error);
  if(access==null||!access.canReview(actor,id))return result(EvidenceResult.Code.DENIED,id,"Evidence review permission denied");
  long now=clock.now();return repository.update(item,item.revise(item.getStatus(),item.getReviewedBy(),note,now),event(id,actor,EvidenceEventType.NOTE_ADDED,note.trim(),now))?
   result(EvidenceResult.Code.UPDATED,id,"Review note added"):result(EvidenceResult.Code.CONFLICT,id,"Evidence changed; refresh and retry");
 }
 public List<EvidenceItem> list(String actor,EvidenceQuery query){
  List<EvidenceItem> out=new ArrayList<EvidenceItem>();for(EvidenceItem e:new EvidenceSearchService(repository,settings).search(query))
   if(access!=null&&access.canView(actor,e.getAppealId()))out.add(e);
  return Collections.unmodifiableList(out);
 }
 public EvidenceHistory history(String actor,String id){
  EvidenceItem e=load(id);if(e==null||access==null||!access.canView(actor,e.getAppealId()))return null;
  return new EvidenceHistory(id,repository.events(id));
 }
 private EvidenceResult update(EvidenceItem old,EvidenceItem revised,String actor,EvidenceEventType type,String details,long now){
  return repository.update(old,revised,event(old.getId(),actor,type,details,now))?result(EvidenceResult.Code.UPDATED,old.getId(),"Evidence updated"):result(EvidenceResult.Code.CONFLICT,old.getId(),"Evidence changed; refresh and retry");
 }
 private EvidenceItem load(String id){return id==null||id.trim().isEmpty()?null:repository.find(id.trim());}
 private EvidenceEvent event(String id,String actor,EvidenceEventType type,String details,long now){return new EvidenceEvent(UUID.randomUUID().toString(),id,actor,type,details,now);}
 private EvidenceResult result(EvidenceResult.Code c,String id,String m){return new EvidenceResult(c,id,m);}
 public EvidenceSettings getSettings(){return settings;}
}
