package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

import java.util.List;

public interface ReplayStorage {
    void save(ReplaySession session);
    ReplaySession find(String sessionId);
    List<ReplaySession> list();
    boolean delete(String sessionId);
}
