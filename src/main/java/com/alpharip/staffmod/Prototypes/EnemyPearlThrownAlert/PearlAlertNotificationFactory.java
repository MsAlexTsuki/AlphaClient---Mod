package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

public final class PearlAlertNotificationFactory {
    public PearlAlertNotification create(PearlThrowRecord record) {
        return new PearlAlertNotification("Enemy pearl detected",
                PearlAlertFormatter.alertText(record), record == null ? 0L : record.getDetection().getDetectedAtMillis());
    }
}
