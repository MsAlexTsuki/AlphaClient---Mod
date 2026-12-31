package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** In-memory backend that simulates transitions without touching the operating system. */
public final class InMemoryWindowBackend implements WindowBackend {
    private WindowState currentState;
    private boolean rejectNextApply;

    public InMemoryWindowBackend(WindowState initialState) {
        if (initialState == null) {
            throw new IllegalArgumentException("initial state is required");
        }
        currentState = initialState;
    }

    public synchronized void rejectNextApply() {
        rejectNextApply = true;
    }

    @Override
    public synchronized WindowState getCurrentState() {
        return currentState;
    }

    @Override
    public synchronized boolean apply(WindowRequest request, DisplayInfo display) {
        if (request == null || display == null || rejectNextApply) {
            rejectNextApply = false;
            return false;
        }
        WindowBounds bounds = request.getMode() == WindowMode.WINDOWED
                ? request.getWindowedBounds() : display.getBounds();
        currentState = new WindowState(request.getMode(), request.getStyle(),
                display.getId(), bounds, true);
        return true;
    }

    @Override
    public synchronized boolean restore(WindowState state) {
        if (state == null) {
            return false;
        }
        currentState = state;
        return true;
    }
}
