package com.alpharip.staffmod.chatdetectedeventtimers;

/** UI-neutral operations for future GUI, HUD or event adapters. */
public final class ChatEventTimerController {
    private final ChatDetectedEventTimersService service;

    public ChatEventTimerController(ChatDetectedEventTimersService service) {
        if (service == null) throw new IllegalArgumentException("service cannot be null");
        this.service = service;
    }

    public void addRule(ChatEventRule rule) { service.addRule(rule); }
    public boolean removeRule(String id) { return service.removeRule(id); }
    public boolean removeTimer(String name) { return service.removeTimer(name); }

    public ChatEventDetectionResult handleMessage(ChatEventDetectionRequest request) {
        if (request == null)
            return ChatEventDetectionResult.of(ChatEventDetectionStatus.INVALID_MESSAGE,
                    "Request cannot be null");
        return service.processMessage(request.getMessage(), request.getReceivedAtMillis());
    }

    public ChatEventTimerSnapshot getSnapshot(long nowMillis) {
        return service.snapshot(nowMillis);
    }
}
