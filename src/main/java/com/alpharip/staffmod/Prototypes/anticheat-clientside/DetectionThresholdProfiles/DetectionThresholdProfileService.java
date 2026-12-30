package com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles;
import java.util.Map;
/** Reviews a defensive snapshot of a threshold registry. */
public final class DetectionThresholdProfileService {
 private final DetectionThresholdProfileValidator validator=new DetectionThresholdProfileValidator();
 public DetectionThresholdProfileResult review(DetectionThresholdProfiles profiles){
  if(profiles==null)return new DetectionThresholdProfileResult(validator.validate(null),new DetectionThresholdProfileStatistics(0,0,0,0,false));
  DetectionThresholdProfileSnapshot snapshot=profiles.detailedSnapshot();
  DetectionThresholdProfileValidation validation=validator.validate(snapshot);
  if(!validation.isValid())return new DetectionThresholdProfileResult(validation,new DetectionThresholdProfileStatistics(snapshot.size(),0,0,0,false));
  int count=0;double min=0,max=0,sum=0;
  for(Map.Entry<String,Double> e:snapshot.getThresholds().entrySet()){
   double v=e.getValue();if(count==0){min=v;max=v;}else{min=Math.min(min,v);max=Math.max(max,v);}sum+=v;count++;
  }
  return new DetectionThresholdProfileResult(validation,new DetectionThresholdProfileStatistics(count,min,max,count==0?0:sum/count,count>0));
 }
}
