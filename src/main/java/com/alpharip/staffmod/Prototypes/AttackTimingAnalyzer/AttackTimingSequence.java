package com.alpharip.staffmod.attacktiminganalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class AttackTimingSequence {
    private final List<Long> signedDifferences;
    public AttackTimingSequence(List<AttackTimingSample> samples){
        List<Long> d=new ArrayList<Long>();
        if(samples!=null)for(int i=1;i<samples.size();i++)d.add(samples.get(i).getValue()-samples.get(i-1).getValue());
        signedDifferences=Collections.unmodifiableList(d);
    }
    public List<Long> getSignedDifferences(){return signedDifferences;}
}
