package com.alpharip.staffmod.chattriage;
import java.util.List;
public interface TriageLaneRepository {
    TriageLaneDefinition get(TriageLane lane);
    boolean update(TriageLaneDefinition definition);
    List<TriageLaneDefinition> snapshot();
}
