package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable processing result containing alerts and a diagnostic status. */
public final class ChatKeywordAlertResult {
    private final ChatKeywordAlertStatus status;
    private final String message;
    private final List<ChatKeywordAlert> alerts;

    public ChatKeywordAlertResult(ChatKeywordAlertStatus status, String message,
                                  List<ChatKeywordAlert> alerts) {
        if (status == null) throw new IllegalArgumentException("Status is required.");
        this.status = status;
        this.message = message == null ? "" : message;
        this.alerts = Collections.unmodifiableList(new ArrayList<ChatKeywordAlert>(
                alerts == null ? Collections.<ChatKeywordAlert>emptyList() : alerts));
    }

    public ChatKeywordAlertStatus getStatus() { return status; }
    public String getMessage() { return message; }
    public List<ChatKeywordAlert> getAlerts() { return alerts; }
    public boolean hasAlerts() { return !alerts.isEmpty(); }
}