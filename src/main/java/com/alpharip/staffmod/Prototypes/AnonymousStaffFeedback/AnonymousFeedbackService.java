package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

import java.time.Instant;
import java.util.UUID;
public final class AnonymousFeedbackService {
 private final AnonymousFeedbackRepository repository;
 private final AnonymousFeedbackValidator validator;
 private final AnonymousFeedbackSettings settings;
 private final AnonymousFeedbackClock clock;
 private final AnonymousFeedbackAccessPolicy accessPolicy;
 public AnonymousFeedbackService(AnonymousFeedbackRepository repository,AnonymousFeedbackValidator validator,AnonymousFeedbackSettings settings,AnonymousFeedbackClock clock,AnonymousFeedbackAccessPolicy accessPolicy){
  if(repository==null||validator==null||settings==null||clock==null)throw new IllegalArgumentException("Dependencies required");
  this.repository=repository;this.validator=validator;this.settings=settings;this.clock=clock;this.accessPolicy=accessPolicy;
 }
 public FeedbackSubmissionResult submit(FeedbackSubmission submission){
  if(!settings.isEnabled())return FeedbackSubmissionResult.of(FeedbackSubmissionResult.Status.DISABLED,null,"Anonymous feedback is disabled");
  String error=validator.validate(submission);if(error!=null)return FeedbackSubmissionResult.of(FeedbackSubmissionResult.Status.INVALID,null,error);
  Instant now=clock.now();String id=UUID.randomUUID().toString();
  AnonymousFeedbackEntry entry=new AnonymousFeedbackEntry(id,submission.getMessage().trim(),submission.getCategory(),FeedbackStatus.NEW,now,now,null);
  try{return repository.save(entry)?FeedbackSubmissionResult.of(FeedbackSubmissionResult.Status.ACCEPTED,id,"Feedback submitted"):FeedbackSubmissionResult.of(FeedbackSubmissionResult.Status.STORAGE_ERROR,null,"Feedback could not be stored");}
  catch(RuntimeException ex){return FeedbackSubmissionResult.of(FeedbackSubmissionResult.Status.STORAGE_ERROR,null,"Feedback could not be stored");}
 }
 public AnonymousFeedbackRepository getRepository(){return repository;}
 public AnonymousFeedbackAccessPolicy getAccessPolicy(){return accessPolicy;}
 public boolean canView(){return accessPolicy!=null&&accessPolicy.canViewFeedback();}
 public boolean canModerate(){return accessPolicy!=null&&accessPolicy.canModerateFeedback();}
 public AnonymousFeedbackSettings getSettings(){return settings;}
 public Instant now(){return clock.now();}
}
