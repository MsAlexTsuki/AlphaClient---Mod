package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InMemoryReplayStorage implements ReplayStorage {
    private final Map<String, ReplaySession> sessions = new LinkedHashMap<String, ReplaySession>();
    public synchronized void save(ReplaySession session) {
        if (session == null) throw new IllegalArgumentException("session");
        sessions.put(session.getId(), session);
    }
    public synchronized ReplaySession find(String sessionId) { return sessions.get(sessionId); }
    public synchronized List<ReplaySession> list() {
        return Collections.unmodifiableList(new ArrayList<ReplaySession>(sessions.values()));
    }
    public synchronized boolean delete(String sessionId) { return sessions.remove(sessionId) != null; }
}
