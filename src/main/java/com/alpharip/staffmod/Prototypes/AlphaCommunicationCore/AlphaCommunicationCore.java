package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Local StaffOps communication foundation.
 *
 * The original enabled/record API is retained for compatibility. The richer
 * message pipeline is exposed through CommunicationService and is not wired
 * into production modules by this prototype.
 */
public class AlphaCommunicationCore {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean enabled) { this.enabled = enabled; }

    public synchronized void addRecord(String record) {
        if (record != null) records.add(record);
    }

    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }

    public synchronized void clearRecords() { records.clear(); }

    public CommunicationService createLocalService(CommunicationSettings settings,
            CommunicationNotificationSink notificationSink) {
        return new CommunicationService(
                new PrototypeCommunicationAccessPolicy(),
                new InMemoryCommunicationTransport(),
                new CommunicationEventBus(),
                new CommunicationHistory(settings == null ? 250 : settings.getMaximumHistory()),
                settings == null ? CommunicationSettings.defaults() : settings,
                notificationSink);
    }
}
