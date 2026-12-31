package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
public final class BanDurationGuidelineSet {
 private final Map<String,BanDurationGuideline> byReason;
 public BanDurationGuidelineSet(List<BanDurationGuideline> values){Map<String,BanDurationGuideline> c=new LinkedHashMap<String,BanDurationGuideline>();
 if(values!=null)for(BanDurationGuideline g:values)if(g!=null&&g.getReasonCode()!=null)c.put(g.getReasonCode(),g);byReason=Collections.unmodifiableMap(c);}
 public BanDurationGuideline find(String reasonCode){return reasonCode==null?null:byReason.get(reasonCode);}
 public List<BanDurationGuideline> getAll(){return Collections.unmodifiableList(new ArrayList<BanDurationGuideline>(byReason.values()));}
 public static BanDurationGuidelineSet empty(){return new BanDurationGuidelineSet(Collections.<BanDurationGuideline>emptyList());}
}
