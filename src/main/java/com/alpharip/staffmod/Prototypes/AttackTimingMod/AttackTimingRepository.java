package com.alpharip.staffmod.attacktimingmod;

import java.util.List;

public interface AttackTimingRepository {
    void save(AttackTimingSnapshot snapshot, int limit);
    AttackTimingSnapshot getLatest();
    List<AttackTimingSnapshot> getRecent();
    void trim(int limit);
    void clear();
}
