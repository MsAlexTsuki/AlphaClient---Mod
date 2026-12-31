package com.alpharip.staffmod.aimsmoothnessanalyzer; import java.util.List;
public final class AimSmoothnessCalculator {public AimSmoothnessMetrics calculate(List<AimSmoothnessSample> s){
 int n=s==null?0:s.size();if(n<2)return new AimSmoothnessMetrics(n,0,0,0,0,0);
 double[] d=new double[n-1];double sum=0,min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY;
 for(int i=1;i<n;i++){d[i-1]=s.get(i).getValue()-s.get(i-1).getValue();sum+=Math.abs(d[i-1]);min=Math.min(min,d[i-1]);max=Math.max(max,d[i-1]);}
 double mean=sum/d.length,var=0,second=0;for(double x:d){double z=x-mean;var+=z*z;}for(int i=1;i<d.length;i++)second+=Math.abs(d[i]-d[i-1]);
 return new AimSmoothnessMetrics(n,mean,d.length>1?second/(d.length-1):0,Math.sqrt(var/d.length),min,max);}}