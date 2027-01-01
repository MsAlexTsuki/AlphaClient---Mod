package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Local consent registry. A production adapter must persist consent securely. */
public final class ConsentService {
    private final Map<String, WellbeingConsent> consents =
            new ConcurrentHashMap<String, WellbeingConsent>();

    public WellbeingConsent grant(BurnoutSubject subject, long now) {
        WellbeingConsent consent = new WellbeingConsent(subject, ConsentStatus.ACTIVE, now);
        consents.put(subject.getId(), consent);
        return consent;
    }

    public WellbeingConsent revoke(BurnoutSubject subject, long now) {
        WellbeingConsent consent = new WellbeingConsent(subject, ConsentStatus.REVOKED, now);
        consents.put(subject.getId(), consent);
        return consent;
    }

    public WellbeingConsent get(BurnoutSubject subject) {
        WellbeingConsent value = consents.get(subject.getId());
        return value == null
                ? new WellbeingConsent(subject, ConsentStatus.NOT_GIVEN, 0L)
                : value;
    }

    public boolean hasActiveConsent(BurnoutSubject subject) {
        return get(subject).isActive();
    }
}
