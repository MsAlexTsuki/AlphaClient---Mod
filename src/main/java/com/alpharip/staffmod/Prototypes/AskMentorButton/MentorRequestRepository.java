package com.alpharip.staffmod.askmentorbutton;
import java.util.List;
import java.util.Optional;
public interface MentorRequestRepository {
    boolean contains(String id);
    void save(MentorRequest request);
    Optional<MentorRequest> find(String id);
    List<MentorRequest> snapshot();
}