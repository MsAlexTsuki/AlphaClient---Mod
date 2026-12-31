package com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Calculates descriptive values while retaining the source mean's insertion-order arithmetic. */
public final class IceMovementAnalysisEngine {
 public IceMovementAnalysisResult analyze(IceMovementSnapshot snapshot,IceMovementAnalysisSettings settings){
  IceMovementValidation validation=new IceMovementValidator().validate(snapshot,settings);if(!validation.isValid())return new IceMovementAnalysisResult(validation,null);
  List<Double> values=snapshot.getValues();int count=values.size(),negative=0,zero=0,positive=0;double sum=0.0D;Double min=null,max=null;
  for(Double boxed:values){double value=boxed.doubleValue();sum+=value;if(value<0.0D)negative++;else if(value>0.0D)positive++;else zero++;if(min==null||value<min.doubleValue())min=value;if(max==null||value>max.doubleValue())max=value;}
  double mean=count==0?0.0D:sum/count;Double median=null;
  if(count>0){List<Double> sorted=new ArrayList<Double>(values);Collections.sort(sorted);if(count%2==1)median=sorted.get(count/2);else median=(sorted.get(count/2-1)+sorted.get(count/2))/2.0D;}
  return new IceMovementAnalysisResult(validation,new IceMovementStatistics(count,negative,zero,positive,mean,min,max,median));
 }
}