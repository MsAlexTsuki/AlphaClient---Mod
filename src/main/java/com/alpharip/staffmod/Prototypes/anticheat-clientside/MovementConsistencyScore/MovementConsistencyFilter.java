package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Filters snapshot values without mutating their source. */
public final class MovementConsistencyFilter {
    public List<Double> filter(MovementConsistencySnapshot snapshot,MovementConsistencyQuery query){
        List<Double> result=new ArrayList<Double>();
        if(snapshot==null||query==null)return Collections.unmodifiableList(result);
        for(Double boxed:snapshot.getValues()){
            if(boxed==null)continue; double v=boxed.doubleValue();
            if(query.getMinimum()!=null&&v<query.getMinimum().doubleValue())continue;
            if(query.getMaximum()!=null&&v>query.getMaximum().doubleValue())continue;
            MovementConsistencyQuery.Sign s=query.getSign();
            if(s==MovementConsistencyQuery.Sign.NEGATIVE&&!(v<0.0D))continue;
            if(s==MovementConsistencyQuery.Sign.ZERO&&v!=0.0D)continue;
            if(s==MovementConsistencyQuery.Sign.POSITIVE&&!(v>0.0D))continue;
            result.add(boxed);
        }
        return Collections.unmodifiableList(result);
    }
}
