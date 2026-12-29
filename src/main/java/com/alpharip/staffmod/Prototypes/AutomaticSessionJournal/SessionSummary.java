package com.alpharip.staffmod.automaticsessionjournal;

public final class SessionSummary { private final SessionRecord session; private final int eventCount; public SessionSummary(SessionRecord s,int n){session=s;eventCount=n;} public SessionRecord getSession(){return session;} public int getEventCount(){return eventCount;} public long getDurationMillis(){return session==null?0L:Math.max(0L,(session.getEndedAt()<0?System.currentTimeMillis():session.getEndedAt())-session.getStartedAt());} }
