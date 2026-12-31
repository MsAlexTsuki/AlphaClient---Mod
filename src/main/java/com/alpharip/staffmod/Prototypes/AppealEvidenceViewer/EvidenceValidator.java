package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
public final class EvidenceValidator {
 public String validate(EvidenceRequest r,EvidenceSettings s){
  if(r==null)return "Evidence request required";if(blank(r.getAppealId()))return "Appeal ID required";if(blank(r.getLabel()))return "Evidence label required";
  if(blank(r.getReference()))return "Evidence reference required";if(blank(r.getSubmittedBy()))return "Submitter ID required";if(r.getType()==null)return "Evidence type required";
  if(r.getLabel().trim().length()>s.getMaxLabelLength()||r.getReference().trim().length()>s.getMaxReferenceLength()||
   (r.getDescription()!=null&&r.getDescription().trim().length()>s.getMaxDescriptionLength()))return "Evidence metadata exceeds configured limit";
  return null;
 }
 public String validateNote(String note,EvidenceSettings s){if(blank(note))return "Review note required";return note.trim().length()>s.getMaxNoteLength()?"Review note exceeds configured limit":null;}
 private boolean blank(String s){return s==null||s.trim().isEmpty();}
}
