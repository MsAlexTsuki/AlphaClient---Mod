package com.alpharip.staffmod.askmentorbutton;
import java.util.EnumMap;
import java.util.Map;
public final class MentorRequestSummary {
    private final Map<MentorRequestStatus,Integer> counts;
    public MentorRequestSummary(Iterable<MentorRequest> requests){EnumMap<MentorRequestStatus,Integer> map=new EnumMap<MentorRequestStatus,Integer>(MentorRequestStatus.class);for(MentorRequestStatus s:MentorRequestStatus.values())map.put(s,0);for(MentorRequest r:requests)map.put(r.getStatus(),map.get(r.getStatus())+1);counts=map;}
    public int count(MentorRequestStatus status){Integer n=counts.get(status);return n==null?0:n;}
}