package com.alpharip.staffmod.detectioncenter.debugconsole;
/** Feature-specific domain algorithms for DetectionDebugConsole: severity and text filtering. */
public final class DebugConsoleEngine {
 public java.util.List<DebugConsoleRecord> filter(java.util.List<DebugConsoleRecord> input,String minimumLevel,String text){
 java.util.List<DebugConsoleRecord> out=new java.util.ArrayList<DebugConsoleRecord>();int min=rank(minimumLevel);String q=text==null?"":text.toLowerCase(java.util.Locale.ROOT);
 if(input!=null)for(DebugConsoleRecord r:input)if(r!=null&&rank(r.getKind())>=min&&(q.isEmpty()||r.getPayload().toLowerCase(java.util.Locale.ROOT).contains(q)))out.add(r);
 return java.util.Collections.unmodifiableList(out);
}
private int rank(String s){if(s==null)return 0;String v=s.toUpperCase(java.util.Locale.ROOT);if("ERROR".equals(v)||"FATAL".equals(v))return 4;if("WARN".equals(v)||"WARNING".equals(v))return 3;if("INFO".equals(v))return 2;if("DEBUG".equals(v))return 1;return 0;}
}