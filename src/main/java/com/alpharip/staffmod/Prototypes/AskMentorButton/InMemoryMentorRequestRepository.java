package com.alpharip.staffmod.askmentorbutton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
/** Process-local repository; no disk, network, or account persistence. */
public final class InMemoryMentorRequestRepository implements MentorRequestRepository {
    private final Map<String,MentorRequest> requests=new LinkedHashMap<String,MentorRequest>();
    public synchronized boolean contains(String id){return requests.containsKey(id);}
    public synchronized void save(MentorRequest request){requests.put(request.getId(),request);}
    public synchronized Optional<MentorRequest> find(String id){return Optional.ofNullable(requests.get(id));}
    public synchronized List<MentorRequest> snapshot(){return Collections.unmodifiableList(new ArrayList<MentorRequest>(requests.values()));}
}