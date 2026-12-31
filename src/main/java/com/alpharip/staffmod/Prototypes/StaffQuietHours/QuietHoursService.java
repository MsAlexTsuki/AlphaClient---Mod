package com.alpharip.staffmod.Prototypes.StaffQuietHours;

import java.time.Instant;

/** Entry point for the existing notification pipeline to query quiet-hour policy. */
public final class QuietHoursService {
    private final QuietHoursController controller;
    private final QuietHoursNotificationSink sink;
    public QuietHoursService(QuietHoursController controller, QuietHoursNotificationSink sink) {
        if (controller == null || sink == null) throw new IllegalArgumentException("controller and sink");
        this.controller = controller; this.sink = sink;
    }
    public QuietHoursDecision process(QuietHoursNotification notification, Instant instant) {
        QuietHoursDecision decision = controller.evaluate(notification, instant);
        sink.applyDecision(notification, decision);
        return decision;
    }
}
