package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatdetectedeventtimers.*;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Compatibility facade retaining the original manual timer API. */
public final class ChatDetectedEventTimers {
    private final ChatDetectedEventTimersService service;

    public ChatDetectedEventTimers() { this(new ChatDetectedEventTimersService()); }

    public ChatDetectedEventTimers(ChatDetectedEventTimersService service) {
        if (service == null) throw new IllegalArgumentException("service cannot be null");
        this.service = service;
    }

    /** Blank event names are ignored, as in the original idea. */
    public void start(String event, long nowMillis, long durationMillis) {
        if (event == null || event.trim().isEmpty()) return;
        service.startTimer(event, nowMillis, Math.max(0L, durationMillis), null);
    }

    public long getRemainingMillis(String event, long nowMillis) {
        return service.getRemainingMillis(event, nowMillis);
    }

    public boolean remove(String event) { return service.removeTimer(event); }

    /** Returns a stable, read-only snapshot of timer deadlines. */
    public Map<String, Long> getEndTimes() {
        Map<String, Long> result = new LinkedHashMap<String, Long>();
        for (ChatEventTimer timer : service.getTimers()) {
            result.put(timer.getName(), timer.getEndAtMillis());
        }
        return Collections.unmodifiableMap(result);
    }

    public ChatDetectedEventTimersService getService() { return service; }

    /** Processes text supplied by an external chat adapter; no listener is installed. */
    public ChatEventDetectionResult onChatMessage(String message, long receivedAtMillis) {
        return service.processMessage(message, receivedAtMillis);
    }

    public void setSettings(ChatEventTimerSettings settings) { service.setSettings(settings); }
}
