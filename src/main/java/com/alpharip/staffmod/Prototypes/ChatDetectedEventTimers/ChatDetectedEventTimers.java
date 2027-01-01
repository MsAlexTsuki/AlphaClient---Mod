package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatdetectedeventtimers.*;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Compatibility facade for the original detected-chat-event timer idea.
 * Its original manual timer map remains independent from rule-generated timers.
 */
public final class ChatDetectedEventTimers {
    private final Map<String, Long> endTimes = new LinkedHashMap<String, Long>();
    private final ChatDetectedEventTimersService service;

    public ChatDetectedEventTimers() {
        this(new ChatDetectedEventTimersService());
    }

    public ChatDetectedEventTimers(ChatDetectedEventTimersService service) {
        if (service == null) throw new IllegalArgumentException("service cannot be null");
        this.service = service;
    }

    /** Retains the original case-sensitive manual timer behavior. */
    public void start(String event, long nowMillis, long durationMillis) {
        if (event != null && !event.trim().isEmpty()) {
            endTimes.put(event, nowMillis + Math.max(0L, durationMillis));
        }
    }

    public long getRemainingMillis(String event, long nowMillis) {
        Long end = endTimes.get(event);
        return end == null ? 0L : Math.max(0L, end.longValue() - nowMillis);
    }

    public boolean remove(String event) {
        return endTimes.remove(event) != null;
    }

    /** Preserves the original live, unmodifiable map view. */
    public Map<String, Long> getEndTimes() {
        return Collections.unmodifiableMap(endTimes);
    }

    public ChatDetectedEventTimersService getService() { return service; }

    /** Processes text supplied by an external adapter; no listener is installed. */
    public ChatEventDetectionResult onChatMessage(String message, long receivedAtMillis) {
        return service.processMessage(message, receivedAtMillis);
    }

    public ChatEventDetectionResult onChatMessage(String message) {
        return service.processMessage(message);
    }

    public void setSettings(ChatEventTimerSettings settings) {
        service.setSettings(settings);
    }
}
