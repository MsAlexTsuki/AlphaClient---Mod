package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized process-local repository; not durable storage. */
public final class InMemoryCalibrationSessionRepository implements CalibrationSessionRepository {
    private final Map<String, CalibrationSession> sessions = new LinkedHashMap<String, CalibrationSession>();
    public synchronized CalibrationSession find(String id) { return sessions.get(id); }
    public synchronized List<CalibrationSession> findAll() {
        return Collections.unmodifiableList(new ArrayList<CalibrationSession>(sessions.values()));
    }
    public synchronized void save(CalibrationSession session) {
        if (session == null) throw new IllegalArgumentException("session required");
        sessions.put(session.getSessionId(), session);
    }
    public synchronized boolean remove(String id) { return sessions.remove(id) != null; }
}