package com.alpharip.staffmod.SafeLogoutAdvisor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LogoutRiskSnapshot {
    private final long capturedAt;
    private final List<LogoutRisk> risks;

    public LogoutRiskSnapshot(long capturedAt, List<LogoutRisk> risks) {
        this.capturedAt = capturedAt;
        this.risks = Collections.unmodifiableList(new ArrayList<LogoutRisk>(
                risks == null ? Collections.<LogoutRisk>emptyList() : risks));
    }
    public long getCapturedAt() { return capturedAt; }
    public List<LogoutRisk> getRisks() { return risks; }
    public boolean hasRisk() { return !risks.isEmpty(); }
}
