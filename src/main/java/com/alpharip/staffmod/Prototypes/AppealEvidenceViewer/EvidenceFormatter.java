package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
public final class EvidenceFormatter {
 private EvidenceFormatter(){}
 public static String format(EvidenceItem e){if(e==null)return "";return e.getLabel()+" ["+e.getType()+"] — "+e.getStatus()+" — appeal "+e.getAppealId()+" — "+e.getReference();}
}
