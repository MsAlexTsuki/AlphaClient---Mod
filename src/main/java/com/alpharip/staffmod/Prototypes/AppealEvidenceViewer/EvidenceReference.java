package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
/** Describes a reference without resolving it. */
public final class EvidenceReference {
 public enum Kind { URL, LOCAL_PATH, STORAGE_KEY, EXTERNAL_ID, UNKNOWN }
 private EvidenceReference(){}
 public static Kind classify(String value){
  if(value==null||value.trim().isEmpty())return Kind.UNKNOWN;String s=value.trim().toLowerCase(java.util.Locale.ROOT);
  if(s.startsWith("https://")||s.startsWith("http://"))return Kind.URL;
  if(s.startsWith("storage://"))return Kind.STORAGE_KEY;
  if(s.startsWith("file://")||s.startsWith("/")||s.matches("^[a-z]:\\\\.*"))return Kind.LOCAL_PATH;
  if(s.matches("[a-z0-9._:-]{3,128}"))return Kind.EXTERNAL_ID;return Kind.UNKNOWN;
 }
}
