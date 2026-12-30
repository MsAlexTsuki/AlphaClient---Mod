package com.alpharip.staffmod.airmovementanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class AirMovementFilter {
    public List<AirMovementObservation> apply(List<AirMovementObservation> values,AirMovementQuery q){List<AirMovementObservation> out=new ArrayList<AirMovementObservation>();if(values==null)return out;for(AirMovementObservation o:values){if(o==null)continue;if(q!=null&&q.getMinimum()!=null&&o.getValue()<q.getMinimum())continue;if(q!=null&&q.getMaximum()!=null&&o.getValue()>q.getMaximum())continue;if(q!=null&&q.getFromTimestamp()!=null&&o.getTimestamp()<q.getFromTimestamp())continue;if(q!=null&&q.getToTimestamp()!=null&&o.getTimestamp()>q.getToTimestamp())continue;out.add(o);}if(q!=null&&q.getLimit()!=null&&q.getLimit()>0&&out.size()>q.getLimit())out=new ArrayList<AirMovementObservation>(out.subList(out.size()-q.getLimit(),out.size()));return Collections.unmodifiableList(out);}
}
