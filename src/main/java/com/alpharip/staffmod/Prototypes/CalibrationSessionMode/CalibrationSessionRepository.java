package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.List;

/** Storage boundary for calibration sessions. */
public interface CalibrationSessionRepository {
    CalibrationSession find(String sessionId);
    List<CalibrationSession> findAll();
    void save(CalibrationSession session);
    boolean remove(String sessionId);
}