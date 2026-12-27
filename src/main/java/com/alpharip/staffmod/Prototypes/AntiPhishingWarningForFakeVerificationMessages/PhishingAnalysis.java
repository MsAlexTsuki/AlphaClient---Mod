package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public final class PhishingAnalysis {
    private final Set<PhishingSignal> signals;
    private final PhishingSeverity severity;

    public PhishingAnalysis(Set<PhishingSignal> signals, PhishingSeverity severity) {
        EnumSet<PhishingSignal> copy = signals == null || signals.isEmpty()
                ? EnumSet.noneOf(PhishingSignal.class) : EnumSet.copyOf(signals);
        this.signals = Collections.unmodifiableSet(copy);
        this.severity = severity == null ? PhishingSeverity.NONE : severity;
    }

    public static PhishingAnalysis noWarning() {
        return new PhishingAnalysis(Collections.<PhishingSignal>emptySet(), PhishingSeverity.NONE);
    }

    public Set<PhishingSignal> getSignals() { return signals; }
    public PhishingSeverity getSeverity() { return severity; }
    public boolean shouldWarn() { return severity != PhishingSeverity.NONE; }
}
