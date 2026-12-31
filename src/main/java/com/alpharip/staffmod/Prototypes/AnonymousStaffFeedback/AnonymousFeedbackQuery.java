package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

public final class AnonymousFeedbackQuery {
 private final FeedbackStatus status; private final FeedbackCategory category; private final String text;
 public AnonymousFeedbackQuery(FeedbackStatus status,FeedbackCategory category,String text){this.status=status;this.category=category;this.text=text;}
 public FeedbackStatus getStatus(){return status;} public FeedbackCategory getCategory(){return category;} public String getText(){return text;}
}
