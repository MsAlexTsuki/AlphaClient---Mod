package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
import java.util.*;
public final class EvidenceSummary {
 private final int total;private final Map<EvidenceStatus,Integer> statuses;private final Map<EvidenceType,Integer> types;
 public EvidenceSummary(Iterable<EvidenceItem> items){Map<EvidenceStatus,Integer>s=new EnumMap<EvidenceStatus,Integer>(EvidenceStatus.class);Map<EvidenceType,Integer>t=new EnumMap<EvidenceType,Integer>(EvidenceType.class);int n=0;
  if(items!=null)for(EvidenceItem e:items)if(e!=null){n++;inc(s,e.getStatus());inc(t,e.getType());}total=n;statuses=Collections.unmodifiableMap(s);types=Collections.unmodifiableMap(t);}
 private <T extends Enum<T>>void inc(Map<T,Integer>m,T k){Integer v=m.get(k);m.put(k,v==null?1:v+1);}
 public int getTotal(){return total;}public int getStatusCount(EvidenceStatus s){Integer n=statuses.get(s);return n==null?0:n;}public int getTypeCount(EvidenceType t){Integer n=types.get(t);return n==null?0:n;}
 public Map<EvidenceStatus,Integer> getStatuses(){return statuses;}public Map<EvidenceType,Integer> getTypes(){return types;}
}
