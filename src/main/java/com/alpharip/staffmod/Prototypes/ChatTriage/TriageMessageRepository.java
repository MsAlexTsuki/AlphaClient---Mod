package com.alpharip.staffmod.chattriage;
import java.util.List;
public interface TriageMessageRepository {
    void add(TriageMessage message,int capacity);
    List<TriageMessage> get(TriageLane lane);
    List<TriageMessage> all();
    void clear();
}
