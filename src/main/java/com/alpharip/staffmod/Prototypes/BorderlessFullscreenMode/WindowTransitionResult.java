package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Result object for a window transition attempt. */
public final class WindowTransitionResult {
    private final WindowTransitionStatus status;
    private final WindowState previousState;
    private final WindowState currentState;
    private final String message;

    public WindowTransitionResult(WindowTransitionStatus status, WindowState previousState,
                                  WindowState currentState, String message) {
        if (status == null) {
            throw new IllegalArgumentException("status is required");
        }
        this.status = status;
        this.previousState = previousState;
        this.currentState = currentState;
        this.message = message == null ? "" : message;
    }

    public WindowTransitionStatus getStatus() { return status; }
    public WindowState getPreviousState() { return previousState; }
    public WindowState getCurrentState() { return currentState; }
    public String getMessage() { return message; }
    public boolean isSuccessful() { return status == WindowTransitionStatus.APPLIED; }
}
