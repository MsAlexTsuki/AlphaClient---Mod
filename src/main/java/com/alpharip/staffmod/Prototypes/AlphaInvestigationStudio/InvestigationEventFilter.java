package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class InvestigationEventFilter {
 public <T extends InvestigationEventData> List<T> filter(List<T> events,String type,long fromMillis,long toMillis){List<T> out=new ArrayList<T>();if(events==null||fromMillis>toMillis)return Collections.unmodifiableList(out);for(T e:events){if(e==null)continue;if(type!=null&&!type.trim().isEmpty()&&!type.equalsIgnoreCase(e.getType()))continue;if(e.getTimestampMillis()<fromMillis||e.getTimestampMillis()>toMillis)continue;out.add(e);}return Collections.unmodifiableList(out);}
}
