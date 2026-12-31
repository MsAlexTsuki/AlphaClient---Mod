package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class PhishingWarningService {
    private final PhishingMessageAnalyzer analyzer;
    private final PhishingWarningSettings settings;
    private final PhishingWarningHistory history;
    private final PhishingWarningPresenter presenter;
    private final PhishingWarningFormatter formatter = new PhishingWarningFormatter();
    private final List<PhishingWarningListener> listeners = new ArrayList<PhishingWarningListener>();
    private int warningsIssued;
    public PhishingWarningService(PhishingMessageAnalyzer analyzer, PhishingWarningSettings settings,
            PhishingWarningHistory history, PhishingWarningPresenter presenter) {
        if (analyzer == null || settings == null || history == null || presenter == null)
            throw new IllegalArgumentException("all service dependencies are required");
        this.analyzer=analyzer; this.settings=settings; this.history=history; this.presenter=presenter;
    }
    public synchronized PhishingAnalysis analyze(PhishingMessageContext message) {
        PhishingAnalysis analysis=analyzer.analyze(message);
        if (!settings.isEnabled() || !analysis.getSeverity().meets(settings.getMinimumSeverity())) return analysis;
        PhishingWarning warning=new PhishingWarning(message,analysis);
        history.add(warning); warningsIssued++;
        presenter.show(warning,formatter.format(warning));
        List<PhishingWarningListener> copy=Collections.unmodifiableList(new ArrayList<PhishingWarningListener>(listeners));
        for (PhishingWarningListener listener:copy) { try { listener.onWarning(warning); } catch(RuntimeException ignored) { } }
        return analysis;
    }
    public synchronized void addListener(PhishingWarningListener listener) {
        if(listener==null) throw new IllegalArgumentException("listener is required");
        if(!listeners.contains(listener)) listeners.add(listener);
    }
    public synchronized void removeListener(PhishingWarningListener listener) { listeners.remove(listener); }
    public PhishingWarningSettings getSettings() { return settings; }
    public PhishingWarningHistory getHistory() { return history; }
    public synchronized int getWarningsIssued() { return warningsIssued; }
}