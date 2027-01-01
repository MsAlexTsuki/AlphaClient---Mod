package com.alpharip.staffmod.cpstestwithhistory;

import java.util.List;
import java.util.UUID;

/** Coordinates timed tests, click recording, validation and result history. */
public final class CpsTestService {
    private final CpsTestClock clock;
    private final CpsTestSettings settings;
    private final CpsTestValidator validator;
    private final CpsTestHistory history;
    private CpsTestSession activeSession;

    public CpsTestService() {
        this(new SystemCpsTestClock(), CpsTestSettings.defaults(),
            new CpsTestValidator(), new InMemoryCpsTestHistory());
    }

    public CpsTestService(CpsTestClock clock, CpsTestSettings settings,
                          CpsTestValidator validator, CpsTestHistory history) {
        if (clock == null || settings == null || validator == null || history == null) {
            throw new IllegalArgumentException("Service dependencies must not be null.");
        }
        CpsTestValidation validation = validator.validateSettings(settings);
        if (!validation.isValid()) {
            throw new IllegalArgumentException(validation.getMessage());
        }
        this.clock = clock;
        this.settings = settings;
        this.validator = validator;
        this.history = history;
    }

    public synchronized CpsTestOperationResult start() {
        if (activeSession != null && activeSession.getState() == CpsTestState.RUNNING) {
            return failure(CpsTestResultCode.ALREADY_RUNNING, "A CPS test is already running.");
        }
        activeSession = new CpsTestSession(UUID.randomUUID().toString(),
            Math.max(0L, clock.currentTimeMillis()));
        return success(CpsTestResultCode.SUCCESS, "CPS test started.", null);
    }

    public synchronized CpsTestOperationResult recordClick() {
        if (!isRunning()) {
            return failure(CpsTestResultCode.NOT_RUNNING, "No CPS test is running.");
        }
        long elapsed = activeSession.getDurationMillis(clock.currentTimeMillis());
        if (elapsed > settings.getMaximumDurationMillis()) {
            return failure(CpsTestResultCode.TEST_TOO_LONG,
                "The configured maximum test duration has been exceeded.");
        }
        if (!activeSession.recordClick(settings.getMaximumClicks())) {
            return failure(CpsTestResultCode.CLICK_LIMIT_REACHED,
                "The configured click limit has been reached.");
        }
        return success(CpsTestResultCode.SUCCESS, "Click recorded.", null);
    }

    public synchronized CpsTestOperationResult finish() {
        if (!isRunning()) {
            return failure(CpsTestResultCode.NOT_RUNNING, "No CPS test is running.");
        }
        long endedAt = Math.max(activeSession.getStartedAtMillis(),
            clock.currentTimeMillis());
        long duration = endedAt - activeSession.getStartedAtMillis();
        int clicks = activeSession.getClicks();
        CpsTestValidation validation = validator.validateResult(duration, clicks, settings);
        if (!validation.isValid()) {
            return failure(validation.getCode(), validation.getMessage());
        }
        activeSession.finish(endedAt);
        CpsTestResult result = new CpsTestResult(activeSession.getId(),
            activeSession.getStartedAtMillis(), endedAt, duration, clicks);
        history.add(result, settings.getHistoryLimit());
        return success(CpsTestResultCode.SUCCESS, "CPS test completed.", result);
    }

    public synchronized CpsTestOperationResult cancel() {
        if (!isRunning()) {
            return failure(CpsTestResultCode.NOT_RUNNING, "No CPS test is running.");
        }
        activeSession.cancel(Math.max(activeSession.getStartedAtMillis(),
            clock.currentTimeMillis()));
        return success(CpsTestResultCode.CANCELLED, "CPS test cancelled.", null);
    }

    public synchronized CpsTestSnapshot snapshot() {
        long now = Math.max(0L, clock.currentTimeMillis());
        CpsTestState state = activeSession == null
            ? CpsTestState.IDLE : activeSession.getState();
        int clicks = activeSession == null ? 0 : activeSession.getClicks();
        long elapsed = activeSession == null ? 0L : activeSession.getDurationMillis(now);
        return new CpsTestSnapshot(state, clicks, elapsed, history.snapshot());
    }

    public List<CpsTestResult> history() {
        return history.snapshot();
    }

    public void clearHistory() {
        history.clear();
    }

    public CpsTestSettings getSettings() {
        return settings;
    }

    private boolean isRunning() {
        return activeSession != null
            && activeSession.getState() == CpsTestState.RUNNING;
    }

    private CpsTestOperationResult success(CpsTestResultCode code,
                                           String message, CpsTestResult result) {
        return new CpsTestOperationResult(true, code, message, result);
    }

    private CpsTestOperationResult failure(CpsTestResultCode code, String message) {
        return new CpsTestOperationResult(false, code, message, null);
    }
}
