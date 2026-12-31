package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Coordinates validation, backend application, rollback, and transition history. */
public final class WindowTransitionService {
    private final DisplayProvider displays;
    private final WindowBackend backend;
    private final WindowSettings settings;
    private final WindowTransitionValidator validator;
    private final WindowHistoryStore history;

    public WindowTransitionService(DisplayProvider displays, WindowBackend backend, WindowSettings settings,
                                   WindowTransitionValidator validator, WindowHistoryStore history) {
        if (displays == null || backend == null || settings == null || validator == null || history == null) {
            throw new IllegalArgumentException("All transition dependencies are required");
        }
        this.displays = displays;
        this.backend = backend;
        this.settings = settings;
        this.validator = validator;
        this.history = history;
    }

    public synchronized WindowTransitionResult transition(WindowRequest request) {
        WindowState before = backend.getCurrentState();
        if (request == null) {
            return result(WindowTransitionStatus.INVALID_REQUEST, before, before,
                    "Window request is missing", null);
        }
        if (!settings.isEnabled()) {
            return result(WindowTransitionStatus.DISABLED, before, before,
                    "Window mode transitions are disabled", request);
        }
        DisplayInfo display = displays.getDisplay(request.getDisplayId());
        if (display == null) {
            return result(WindowTransitionStatus.DISPLAY_NOT_FOUND, before, before,
                    "Requested display was not found", request);
        }
        if (request.getMode() == WindowMode.EXCLUSIVE_FULLSCREEN && !settings.isAllowExclusiveFullscreen()) {
            return result(WindowTransitionStatus.EXCLUSIVE_MODE_DISABLED, before, before,
                    "Exclusive fullscreen is disabled by policy", request);
        }
        java.util.List<String> issues = validator.validate(request, display, settings);
        if (!issues.isEmpty()) {
            WindowTransitionStatus status = issues.get(0).contains("does not support")
                    ? WindowTransitionStatus.MODE_NOT_SUPPORTED : WindowTransitionStatus.INVALID_REQUEST;
            return result(status, before, before, issues.get(0), request);
        }
        try {
            if (!backend.apply(request, display)) {
                boolean restored = settings.isRestoreOnFailure() && backend.restore(before);
                WindowTransitionStatus status = restored
                        ? WindowTransitionStatus.ROLLED_BACK : WindowTransitionStatus.BACKEND_REJECTED;
                return result(status, before, backend.getCurrentState(),
                        "Window backend rejected the transition", request);
            }
            return result(WindowTransitionStatus.APPLIED, before, backend.getCurrentState(),
                    "Window mode applied", request);
        } catch (RuntimeException ex) {
            if (settings.isRestoreOnFailure()) {
                backend.restore(before);
            }
            return result(WindowTransitionStatus.BACKEND_ERROR, before, backend.getCurrentState(),
                    "Window backend failed: " + ex.getClass().getSimpleName(), request);
        }
    }

    private WindowTransitionResult result(WindowTransitionStatus status, WindowState before,
                                          WindowState after, String message, WindowRequest request) {
        if (request != null) {
            history.append(new WindowTransitionRecord(status, request.getDisplayId(),
                    request.getMode(), System.currentTimeMillis(), message));
        }
        return new WindowTransitionResult(status, before, after, message);
    }
}
