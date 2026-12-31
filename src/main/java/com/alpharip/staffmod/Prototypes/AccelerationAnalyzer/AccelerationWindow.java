package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
import java.util.*;
public final class AccelerationWindow {
 private final List<AccelerationSample> samples;
 public AccelerationWindow(List<AccelerationSample> source,int size){
  if(size<1)throw new IllegalArgumentException("Window size must be positive");List<AccelerationSample> copy=new ArrayList<AccelerationSample>();
  if(source!=null){int start=Math.max(0,source.size()-size);for(int i=start;i<source.size();i++)copy.add(source.get(i));}
  samples=Collections.unmodifiableList(copy);
 }
 public List<AccelerationSample> getSamples(){return samples;}public int size(){return samples.size();}
 public double[] values(){double[] v=new double[samples.size()];for(int i=0;i<v.length;i++)v[i]=samples.get(i).getValue();return v;}
}
