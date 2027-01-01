package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable status, diagnostic and timers created or refreshed by a message. */
public final class ChatEventDetectionResult {
    private final ChatEventDetectionStatus status;
    private final String message;
    private final List<ChatEventTimer> timers;

    public ChatEventDetectionResult(ChatEventDetectionStatus status, String message,
            List<ChatEventTimer> timers) {
        if (status == null) throw new IllegalArgumentException("status cannot be null");
        this.status = status;
        this.message = message == null ? "" : message;
        List<ChatEventTimer> copy = timers == null
                ? Collections.<ChatEventTimer>emptyList() : timers;
        this.timers = Collections.unmodifiableList(new ArrayList<ChatEventTimer>(copy));
    }

    public static ChatEventDetectionResult of(ChatEventDetectionStatus status, String message) {
        return new ChatEventDetectionResult(status, message,
                Collections.<ChatEventTimer>emptyList());
    }

    public ChatEventDetectionStatus getStatus() { return status; }
    public String getMessage() { return message; }
    public List<ChatEventTimer> getTimers() { return timers; }
    public boolean isMatched() {
        return status == ChatEventDetectionStatus.MATCHED
                || status == ChatEventDetectionStatus.PARTIALLY_MATCHED;
    }
}
