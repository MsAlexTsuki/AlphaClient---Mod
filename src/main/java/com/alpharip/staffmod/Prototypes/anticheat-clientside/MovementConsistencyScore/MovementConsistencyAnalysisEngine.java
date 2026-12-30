package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Calculates distribution and order-sensitive metrics from finite scalar observations. */
public final class MovementConsistencyAnalysisEngine {
    public MovementConsistencyStatistics analyze(MovementConsistencySnapshot snapshot) {
        if (snapshot==null || snapshot.isEmpty()) return null;
        List<Double> values=snapshot.getValues();
        int n=values.size(), rising=0, falling=0, equal=0;
        double sum=0.0D, min=Double.POSITIVE_INFINITY, max=Double.NEGATIVE_INFINITY;
        for(int i=0;i<n;i++){
            double v=values.get(i).doubleValue(); sum+=v; min=Math.min(min,v); max=Math.max(max,v);
            if(i>0){double p=values.get(i-1).doubleValue();
                if(v>p)rising++; else if(v<p)falling++; else equal++;}
        }
        double mean=sum/n, varianceTotal=0.0D, deviationTotal=0.0D;
        for(Double boxed:values){double d=boxed.doubleValue()-mean;
            varianceTotal+=d*d; deviationTotal+=Math.abs(d);}
        List<Double> sorted=new ArrayList<Double>(values); Collections.sort(sorted);
        int middle=n/2;
        double median=n%2==0?sorted.get(middle-1).doubleValue()/2.0D+sorted.get(middle).doubleValue()/2.0D:sorted.get(middle).doubleValue();
        double variance=varianceTotal/n, standardDeviation=Math.sqrt(variance);
        double coefficient=mean==0.0D?Double.NaN:standardDeviation/Math.abs(mean);
        return new MovementConsistencyStatistics(n,mean,min,max,median,variance,standardDeviation,
                deviationTotal/n,coefficient,rising,falling,equal);
    }
}
