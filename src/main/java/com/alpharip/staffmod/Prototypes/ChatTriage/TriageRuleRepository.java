package com.alpharip.staffmod.chattriage;
import java.util.List;
public interface TriageRuleRepository {
    boolean add(TriageRule rule);
    boolean remove(String id);
    TriageRule find(String id);
    List<TriageRule> snapshot();
}
