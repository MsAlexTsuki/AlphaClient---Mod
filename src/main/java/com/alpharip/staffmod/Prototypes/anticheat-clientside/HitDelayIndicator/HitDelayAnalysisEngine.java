package com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator;
public final class HitDelayAnalysisEngine {
 public HitDelayAnalysisResult analyze(HitDelaySnapshot snapshot){HitDelayValidation validation=new HitDelayValidator().validate(snapshot);if(!validation.isValid())return new HitDelayAnalysisResult(validation,null);HitDelayStatistics stats=new HitDelayStatistics(snapshot.getHitsRecorded(),snapshot.getHitsRecorded()!=0,snapshot.getLastHitMillis(),snapshot.isIntervalAvailable(),snapshot.getLastIntervalMillis());return new HitDelayAnalysisResult(validation,stats);}
}