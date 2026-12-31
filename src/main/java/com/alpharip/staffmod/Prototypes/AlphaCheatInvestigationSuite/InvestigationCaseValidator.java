package com.alpharip.staffmod.alphacheatinvestigationsuite;

public final class InvestigationCaseValidator {
 public boolean validReference(String s){return s!=null&&!s.trim().isEmpty();} public boolean validText(String s){return s==null||s.length()<=4000;} public boolean validStatus(InvestigationCaseStatus s){return s!=null;}
}
