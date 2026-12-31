package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

public final class PearlAlertNotification {
    private final String title;
    private final String message;
    private final long createdAtMillis;
    public PearlAlertNotification(String title, String message, long createdAtMillis) {
        this.title=title; this.message=message; this.createdAtMillis=createdAtMillis;
    }
    public String getTitle(){return title;}
    public String getMessage(){return message;}
    public long getCreatedAtMillis(){return createdAtMillis;}
}
