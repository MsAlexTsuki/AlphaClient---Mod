package com.alpharip.staffmod.attacktiminganalyzer;
import java.util.List;
public interface AttackTimingRepository {
    void add(AttackTimingSample sample);
    List<AttackTimingSample> snapshot();
    void clear();
}
