package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Applies configured mention rules and resolves cooldowns in deterministic priority order. */
public final class MentionDetectionService {
    private final MentionRuleRepository rules;
    private final MentionTokenMatcher matcher;
    private final MentionCooldownTracker cooldowns;
    public MentionDetectionService(MentionRuleRepository rules, MentionTokenMatcher matcher,
                                   MentionCooldownTracker cooldowns) {
        if (rules == null || matcher == null || cooldowns == null)
            throw new IllegalArgumentException("Detection dependencies are required.");
        this.rules = rules;
        this.matcher = matcher;
        this.cooldowns = cooldowns;
    }
    public MentionDetectionResult detect(MentionDetectionRequest request) {
        return detect(request, Integer.MAX_VALUE);
    }
    public MentionDetectionResult detect(MentionDetectionRequest request, int maximumMatches) {
        if (maximumMatches < 1) throw new IllegalArgumentException("Maximum matches must be positive.");
        if (request == null) throw new IllegalArgumentException("Request is required.");
        List<MentionRule> ordered = new ArrayList<MentionRule>(rules.list());
        Collections.sort(ordered, new Comparator<MentionRule>() {
            @Override public int compare(MentionRule a, MentionRule b) {
                int priority = Integer.compare(b.getPriority(), a.getPriority());
                return priority != 0 ? priority : a.getId().compareTo(b.getId());
            }
        });
        List<MentionMatch> matches = new ArrayList<MentionMatch>();
        List<String> suppressed = new ArrayList<String>();
        for (MentionRule rule : ordered) {
            if (!rule.isEnabled()) continue;
            MentionMatch match = matcher.find(request, rule);
            if (match == null) continue;
            if (cooldowns.isCoolingDown(rule.getId(), request.getTimestamp(), rule.getCooldownMillis())) {
                suppressed.add(rule.getId());
                continue;
            }
            matches.add(match);
            cooldowns.markAlert(rule.getId(), request.getTimestamp());
            if (matches.size() >= maximumMatches) break;
        }
        return new MentionDetectionResult(request.getMessageId(), matches, suppressed);
    }
}