package com.alpharip.staffmod.automaticsessionjournal;

public final class JournalFilter { private final JournalEventType type; private final String sessionId; private final long from,to; public JournalFilter(JournalEventType t,String s,long f,long end){type=t;sessionId=s;from=f;to=end;} public boolean matches(JournalEntry e){return e!=null&&(type==null||type==e.getType())&&(sessionId==null||sessionId.equals(e.getSessionId()))&&(from<0||e.getTimestamp()>=from)&&(to<0||e.getTimestamp()<=to);} public static JournalFilter all(){return new JournalFilter(null,null,-1,-1);} }
