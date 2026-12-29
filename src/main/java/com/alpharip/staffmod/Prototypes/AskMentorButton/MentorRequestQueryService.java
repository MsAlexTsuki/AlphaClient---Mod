package com.alpharip.staffmod.askmentorbutton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class MentorRequestQueryService {
    private final MentorRequestService service;
    public MentorRequestQueryService(MentorRequestService service){if(service==null)throw new IllegalArgumentException("service required");this.service=service;}
    public List<MentorRequest> search(MentorRequestFilter filter){
        List<MentorRequest> result=new ArrayList<MentorRequest>();
        for(MentorRequest request:service.snapshot())if(filter==null||filter.matches(request))result.add(request);
        return Collections.unmodifiableList(result);
    }
}