package com.alpharip.staffmod.detectioncenter.core;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/** Immutable caller-supplied configuration for the Detection Center signal-to-alert workflow. */
public final class DetectionCenterWorkflowPolicy {
    private final Set<String> includedEventTypes;
    private final Set<String> excludedEventTypes;
    private final Set<String> blacklistedIdentifiers;
    private final Set<String> whitelistedIdentifiers;
    private final Set<String> ignoredIdentifiers;
    private final boolean whitelistRequired;
    private final long cooldownMillis;
    private final long suppressionStartedAtMillis;
    private final long suppressionDurationMillis;
    private final int lowAt;
    private final int mediumAt;
    private final int highAt;
    private final int criticalAt;
    private final Map<String, String> destinations;
    private final String fallbackDestination;

    public DetectionCenterWorkflowPolicy() {
        this(Collections.<String>emptySet(), Collections.<String>emptySet(),
             Collections.<String>emptySet(), Collections.<String>emptySet(),
             Collections.<String>emptySet(), false, 0L, -1L, 0L,
             Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Collections.<String, String>emptyMap(), "UNROUTED");
    }

    public DetectionCenterWorkflowPolicy(Set<String> includedEventTypes,
            Set<String> excludedEventTypes, Set<String> blacklistedIdentifiers,
            Set<String> whitelistedIdentifiers, Set<String> ignoredIdentifiers,
            boolean whitelistRequired, long cooldownMillis,
            long suppressionStartedAtMillis, long suppressionDurationMillis,
            int lowAt, int mediumAt, int highAt, int criticalAt,
            Map<String, String> destinations, String fallbackDestination) {
        if (cooldownMillis < 0L) throw new IllegalArgumentException("cooldownMillis cannot be negative");
        if (suppressionStartedAtMillis < -1L) throw new IllegalArgumentException("suppressionStartedAtMillis must be -1 or non-negative");
        if (suppressionDurationMillis < 0L) throw new IllegalArgumentException("suppressionDurationMillis cannot be negative");
        if (lowAt < 1 || mediumAt < lowAt || highAt < mediumAt || criticalAt < highAt)
            throw new IllegalArgumentException("Escalation thresholds must be positive and ordered");
        this.includedEventTypes = immutableSet(includedEventTypes);
        this.excludedEventTypes = immutableSet(excludedEventTypes);
        this.blacklistedIdentifiers = immutableSet(blacklistedIdentifiers);
        this.whitelistedIdentifiers = immutableSet(whitelistedIdentifiers);
        this.ignoredIdentifiers = immutableSet(ignoredIdentifiers);
        this.whitelistRequired = whitelistRequired;
        this.cooldownMillis = cooldownMillis;
        this.suppressionStartedAtMillis = suppressionStartedAtMillis;
        this.suppressionDurationMillis = suppressionDurationMillis;
        this.lowAt = lowAt;
        this.mediumAt = mediumAt;
        this.highAt = highAt;
        this.criticalAt = criticalAt;
        this.destinations = Collections.unmodifiableMap(new LinkedHashMap<String, String>(
                destinations == null ? Collections.<String, String>emptyMap() : destinations));
        this.fallbackDestination = fallbackDestination == null || fallbackDestination.trim().isEmpty()
                ? "UNROUTED" : fallbackDestination.trim();
    }

    private static Set<String> immutableSet(Set<String> values) {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(
                values == null ? Collections.<String>emptySet() : values));
    }

    public Set<String> getIncludedEventTypes() { return includedEventTypes; }
    public Set<String> getExcludedEventTypes() { return excludedEventTypes; }
    public Set<String> getBlacklistedIdentifiers() { return blacklistedIdentifiers; }
    public Set<String> getWhitelistedIdentifiers() { return whitelistedIdentifiers; }
    public Set<String> getIgnoredIdentifiers() { return ignoredIdentifiers; }
    public boolean isWhitelistRequired() { return whitelistRequired; }
    public long getCooldownMillis() { return cooldownMillis; }
    public long getSuppressionStartedAtMillis() { return suppressionStartedAtMillis; }
    public long getSuppressionDurationMillis() { return suppressionDurationMillis; }
    public int getLowAt() { return lowAt; }
    public int getMediumAt() { return mediumAt; }
    public int getHighAt() { return highAt; }
    public int getCriticalAt() { return criticalAt; }
    public Map<String, String> getDestinations() { return destinations; }
    public String getFallbackDestination() { return fallbackDestination; }
}
