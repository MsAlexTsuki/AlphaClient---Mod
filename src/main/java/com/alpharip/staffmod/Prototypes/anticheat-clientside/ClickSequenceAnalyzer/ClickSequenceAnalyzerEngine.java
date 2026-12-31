package com.alpharip.staffmod.prototypes.anticheat.clicksequence; import java.util.*;
public final class ClickSequenceAnalyzerEngine {public ClickSequenceStatistics calculate(List<Long> t){List<Long> g=new ArrayList<Long>();for(int i=1;i<t.size();i++)g.add(t.get(i)-t.get(i-1));
 if(g.isEmpty())return new ClickSequenceStatistics(t.size(),0,0,0,0,0,0,0,0);long sum=0,lo=Long.MAX_VALUE,hi=Long.MIN_VALUE;
 for(Long x:g){sum+=x;lo=Math.min(lo,x);hi=Math.max(hi,x);}double mean=(double)sum/g.size(),v=0;for(Long x:g){double d=x-mean;v+=d*d;}
 double sd=Math.sqrt(v/g.size());Collections.sort(g);int n=g.size();double med=n%2==1?g.get(n/2):(g.get(n/2-1)+g.get(n/2))/2.0;
 return new ClickSequenceStatistics(t.size(),n,mean,med,sd,mean==0?0:sd/mean,lo,hi,t.get(t.size()-1)-t.get(0));}}