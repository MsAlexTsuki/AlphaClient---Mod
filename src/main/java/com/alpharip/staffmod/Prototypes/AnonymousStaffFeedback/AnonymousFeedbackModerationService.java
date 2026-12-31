package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

import java.time.Instant;
public final class AnonymousFeedbackModerationService {
 private final AnonymousFeedbackService service;
 public AnonymousFeedbackModerationService(AnonymousFeedbackService service){if(service==null)throw new IllegalArgumentException("service required");this.service=service;}
 public boolean updateStatus(String id,FeedbackStatus status,String staffNote){
  if(!service.canModerate()||id==null||status==null)return false;
  AnonymousFeedbackEntry current=service.getRepository().findById(id);if(current==null)return false;
  String note=staffNote==null?null:staffNote.trim();
  if(note!=null&&note.length()>1000)return false;
  return service.getRepository().update(current.withStatus(status,service.now(),note));
 }
 public boolean delete(String id){return service.canModerate()&&service.getRepository().delete(id);}
}
