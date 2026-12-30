package com.alpharip.staffmod.detectioncenter.eventlogger;
/** Feature-specific domain algorithms for DetectionEventLogger: log-level threshold comparison. */
public final class EventLoggerEngine {
 public boolean meetsMinimum(String level,String minimum){
 return rank(level)>=rank(minimum);
}
private int rank(String s){if(s==null)return 0;String v=s.trim().toUpperCase(java.util.Locale.ROOT);if("TRACE".equals(v))return 0;if("DEBUG".equals(v))return 1;if("INFO".equals(v))return 2;if("WARN".equals(v)||"WARNING".equals(v))return 3;if("ERROR".equals(v))return 4;if("FATAL".equals(v))return 5;return -1;}
}