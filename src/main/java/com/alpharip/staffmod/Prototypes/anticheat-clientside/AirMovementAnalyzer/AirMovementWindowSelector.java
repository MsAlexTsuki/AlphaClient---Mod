package com.alpharip.staffmod.airmovementanalyzer;

import java.util.ArrayList; import java.util.List;

public final class AirMovementWindowSelector {
    public AirMovementWindow latest(List<AirMovementObservation> values,int limit){List<AirMovementObservation> out=new ArrayList<AirMovementObservation>();if(values==null||limit<=0)return new AirMovementWindow(out);int start=Math.max(0,values.size()-limit);for(int i=start;i<values.size();i++)out.add(values.get(i));return new AirMovementWindow(out);}
    public AirMovementWindow betweenTimestamps(List<AirMovementObservation> values,long fromInclusive,long toInclusive){List<AirMovementObservation> out=new ArrayList<AirMovementObservation>();if(values!=null&&fromInclusive<=toInclusive)for(AirMovementObservation o:values)if(o!=null&&o.getTimestamp()>=fromInclusive&&o.getTimestamp()<=toInclusive)out.add(o);return new AirMovementWindow(out);}
}
