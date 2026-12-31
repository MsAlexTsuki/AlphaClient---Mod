package com.alpharip.staffmod.prototypes.bookmarkstickers;

public final class AssignmentResult {
 private final AssignmentStatus status;
 private final StickerAssignment assignment;
 private final String message;
 public AssignmentResult(AssignmentStatus status,StickerAssignment assignment,String message){
  if(status==null)throw new IllegalArgumentException("status required");this.status=status;this.assignment=assignment;this.message=message==null?"":message;
 }
 public AssignmentStatus getStatus(){return status;}public StickerAssignment getAssignment(){return assignment;}public String getMessage(){return message;}
 public boolean isSuccessful(){return status==AssignmentStatus.ASSIGNED||status==AssignmentStatus.REMOVED;}
}