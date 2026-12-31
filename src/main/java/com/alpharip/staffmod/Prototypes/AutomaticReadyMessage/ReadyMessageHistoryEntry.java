package com.alpharip.staffmod.automaticreadymessage;

public final class ReadyMessageHistoryEntry { private final String activityKey,message; private final long timestamp; private final ReadyMessageResultCode result; public ReadyMessageHistoryEntry(String k,String m,long t,ReadyMessageResultCode r){activityKey=k;message=m;timestamp=t;result=r;} public String getActivityKey(){return activityKey;} public String getMessage(){return message;} public long getTimestamp(){return timestamp;} public ReadyMessageResultCode getResult(){return result;} }
