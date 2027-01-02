package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public final class SpamService {
    private final SpamSettings settings;
    private final SpamRuleRepository rules;
    private final SpamHistoryRepository history;
    private final SpamPlayerTracker players;
    private final SpamDetector detector = new SpamDetector();
    private final SpamCooldownTracker cooldowns = new SpamCooldownTracker();
    private final SpamHistorySearchService search = new SpamHistorySearchService();
    private final AtomicLong ids = new AtomicLong(0L);
    private long processed;
    private long detected;
    private volatile boolean enabled;

    public SpamService(SpamSettings settings, SpamRuleRepository rules, SpamHistoryRepository history) {
        SpamSettingsValidation validation = new SpamSettingsValidator().validate(settings);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getErrors().toString());
        if (rules == null || history == null) throw new IllegalArgumentException("repositories are required");
        this.settings = settings;
        this.enabled = settings.isEnabled();
        this.rules = rules;
        this.history = history;
        this.players = new SpamPlayerTracker(settings.getMaxPlayers());
    }

    public synchronized SpamDecision process(SpamRequest request) {
        if (request == null) return new SpamDecision(SpamResultCode.INVALID_REQUEST, "", 0,
            new ArrayList<SpamFinding>(), "Request is required.");
        if (!enabled) return new SpamDecision(SpamResultCode.DISABLED, request.getPlayerId(), 0,
            new ArrayList<SpamFinding>(), "Spam detection is disabled.");
        if (request.getMessage().length() > settings.getMaxMessageLength()) {
            return new SpamDecision(SpamResultCode.INVALID_REQUEST, request.getPlayerId(), 0,
                new ArrayList<SpamFinding>(), "Message exceeds the configured length limit.");
        }
        SpamPlayerState state = players.getOrCreate(request.getPlayerId());
        state.prune(request.getTimestamp(), settings.getFloodWindowMillis());
        List<SpamSignal> signals = detector.analyze(request, state, settings);
        state.record(request.getTimestamp(), request.getMessage(), settings.getFloodWindowMillis());
        processed++;
        List<SpamFinding> findings = new ArrayList<SpamFinding>();
        int score = 0;
        for (SpamSignal signal : signals) {
            SpamRule rule = rules.get(signal.getCategory());
            if (rule == null || !rule.isEnabled() || signal.getScore() < rule.getThreshold()) continue;
            int weighted = Math.min(100, signal.getScore() * rule.getWeight() / 100);
            SpamSeverity severity = weighted >= 90 ? SpamSeverity.CRITICAL
                : weighted >= 75 ? SpamSeverity.HIGH : weighted >= 60 ? SpamSeverity.MEDIUM : SpamSeverity.LOW;
            findings.add(new SpamFinding(signal.getCategory(), severity, weighted, signal.getDetail()));
            score = Math.min(100, score + weighted);
        }
        if (findings.isEmpty() || score < settings.getScoreThreshold()) {
            return new SpamDecision(SpamResultCode.ACCEPTED, request.getPlayerId(), score, findings, "");
        }
        if (cooldowns.isCoolingDown(request.getPlayerId(), request.getTimestamp(), settings.getCooldownMillis())) {
            return new SpamDecision(SpamResultCode.PLAYER_COOLDOWN, request.getPlayerId(), score, findings,
                "A spam alert for this player is currently on cooldown.");
        }
        cooldowns.mark(request.getPlayerId(), request.getTimestamp());
        state.markAlert(request.getTimestamp());
        detected++;
        history.add(new SpamHistoryEntry(ids.incrementAndGet(), request.getPlayerId(), request.getMessage(),
            request.getTimestamp(), score, findings));
        return new SpamDecision(SpamResultCode.SPAM_DETECTED, request.getPlayerId(), score, findings, "");
    }

    public void setEnabled(boolean value) { enabled = value; }
    public boolean isEnabled() { return enabled; }
    public void saveRule(SpamRule rule) { rules.save(rule); }
    public boolean removeRule(SpamCategory category) { return rules.remove(category); }
    public List<SpamHistoryEntry> searchHistory(SpamHistoryQuery query) {
        return search.search(history.snapshot(), query);
    }
    public void clearHistory() { history.clear(); }
    public void clearPlayer(String playerId) { players.remove(playerId); cooldowns.clear(playerId); }
    public SpamSnapshot snapshot() {
        return new SpamSnapshot(settings, rules.snapshot(), history.snapshot(),
            new SpamStatistics(players.size(), history.size(), processed, detected));
    }
}