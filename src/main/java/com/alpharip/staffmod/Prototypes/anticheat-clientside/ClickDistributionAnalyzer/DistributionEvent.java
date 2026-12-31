package com.alpharip.staffmod.clickdistributionanalyzer;

/** Immutable local diagnostic event. */
public final class DistributionEvent {private final DistributionEventType type;private final String id,message;private final long time;public DistributionEvent(DistributionEventType t,String i,String m,long n){type=t;id=i;message=m;time=n;}public DistributionEventType getType(){return type;}public String getDatasetId(){return id;}public String getMessage(){return message;}public long getTimestampMillis(){return time;}}
