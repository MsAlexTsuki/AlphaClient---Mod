package com.alpharip.staffmod.autotext;

public final class AutoTextUsageRecord {
 private final String entryId;private final long timestamp;
 public AutoTextUsageRecord(String id,long time){entryId=id;timestamp=time;}
 public String getEntryId(){return entryId;}public long getTimestamp(){return timestamp;}
}