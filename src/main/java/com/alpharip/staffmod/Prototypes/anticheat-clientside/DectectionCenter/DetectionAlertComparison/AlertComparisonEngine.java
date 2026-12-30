package com.alpharip.staffmod.detectioncenter.alertcomparison;
/** Feature-specific domain algorithms for DetectionAlertComparison: expected-versus-actual comparison with agreement metrics. */
public final class AlertComparisonEngine {
 public static final class Result {private final int compared,matched,mismatched;private Result(int c,int m,int x){compared=c;matched=m;mismatched=x;}public int getCompared(){return compared;}public int getMatched(){return matched;}public int getMismatched(){return mismatched;}public double getAgreement(){return compared==0?0D:(double)matched/compared;}}
public Result compare(java.util.List<String> expected,java.util.List<String> actual){
 int n=Math.max(expected==null?0:expected.size(),actual==null?0:actual.size()),ok=0;
 for(int i=0;i<n;i++){String a=expected!=null&&i<expected.size()?expected.get(i):null;String b=actual!=null&&i<actual.size()?actual.get(i):null;if(a==null?b==null:a.equals(b))ok++;}
 return new Result(n,ok,n-ok);
}
}