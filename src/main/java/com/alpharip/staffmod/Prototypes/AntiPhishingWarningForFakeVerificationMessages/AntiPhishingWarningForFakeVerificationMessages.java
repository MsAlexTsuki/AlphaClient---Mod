package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Standalone anti-phishing prototype. Preserves the original idea API and
 * adds a local, rule-based analysis pipeline. No chat hook or network lookup
 * is installed by this class.
 */
public final class AntiPhishingWarningForFakeVerificationMessages {
    public static final String FEATURE_NAME = "Anti-Phishing Warning for Fake Verification Messages";
    public static final String STATUS = "PROTOTYPE";

    private boolean enabled = true;
    private int warningsIssued;
    private final PhishingWarningService service;

    public AntiPhishingWarningForFakeVerificationMessages() {
        this(new PhishingWarningService(
                new PhishingMessageAnalyzer(DefaultPhishingRuleSet.create()),
                new PhishingWarningSettings(),
                new PhishingWarningHistory(100),
                PhishingWarningPresenter.NO_OP));
    }

    public AntiPhishingWarningForFakeVerificationMessages(PhishingWarningService service) {
        if (service == null) throw new IllegalArgumentException("service is required");
        this.service = service;
    }

    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        service.getSettings().setEnabled(enabled);
    }

    /** Preserves the original source method's boolean contract. */
    public boolean shouldWarn(boolean asksForPasswordOrCode, boolean untrustedSender) {
        return enabled && (asksForPasswordOrCode || untrustedSender);
    }

    /** Preserves the original source counter behavior. */
    public void recordWarning() {
        if (enabled) warningsIssued++;
    }

    public int getWarningsIssued() { return warningsIssued; }

    public PhishingAnalysis analyze(PhishingMessageContext message) {
        if (!enabled) return PhishingAnalysis.noWarning();
        return service.analyze(message);
    }

    public PhishingWarningService getService() { return service; }

    public List<PhishingWarning> getWarnings() {
        return Collections.unmodifiableList(new ArrayList<PhishingWarning>(service.getHistory().snapshot()));
    }
}
