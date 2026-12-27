package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

import java.util.*;
public final class AnonymousFeedbackSearchService {
 public List<AnonymousFeedbackEntry> search(AnonymousFeedbackRepository repository,AnonymousFeedbackQuery query){
  if(repository==null)throw new IllegalArgumentException("repository required");
  List<AnonymousFeedbackEntry> found=new ArrayList<AnonymousFeedbackEntry>();
  for(AnonymousFeedbackEntry e:repository.findAll()){
   if(query!=null&&query.getStatus()!=null&&e.getStatus()!=query.getStatus())continue;
   if(query!=null&&query.getCategory()!=null&&e.getCategory()!=query.getCategory())continue;
   String text=query==null?null:query.getText();
   if(text!=null&&!text.trim().isEmpty()&&!e.getMessage().toLowerCase(Locale.ROOT).contains(text.trim().toLowerCase(Locale.ROOT)))continue;
   found.add(e);
  }
  return Collections.unmodifiableList(found);
 }
}
