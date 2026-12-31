package com.alpharip.staffmod.Prototypes.BedwarsOverlay;

/**
 * Caller-driven BedWars match state. The service does not observe server events
 * or infer match values; callers must submit normalized observations.
 */
public final class BedwarsOverlayService {
    private final BedwarsOverlayStore store;
    private final BedwarsOverlayValidator validator = new BedwarsOverlayValidator();

    private boolean enabled = true;
    private BedwarsOverlayMatchStatus status = BedwarsOverlayMatchStatus.NOT_STARTED;
    private int ownBeds = -1;
    private int enemyBeds = -1;
    private int kills;
    private int finalKills;
    private String team = "Unknown";
    private long startedAt;
    private long revision;

    public BedwarsOverlayService(BedwarsOverlayStore store) {
        if (store == null) {
            throw new IllegalArgumentException("store required");
        }
        this.store = store;

        BedwarsOverlaySnapshot stored = store.loadLatest();
        if (stored != null && !restore(stored)) {
            throw new IllegalStateException("Stored BedWars overlay snapshot is invalid.");
        }
    }

    public synchronized BedwarsOverlayResult setEnabled(boolean value, long now) {
        return commit(value, status, ownBeds, enemyBeds, kills, finalKills, team, startedAt, now);
    }

    public synchronized BedwarsOverlayResult startMatch(long now) {
        if (now < 0L) {
            return fail("INVALID_TIMESTAMP", now);
        }
        return commit(
                enabled,
                BedwarsOverlayMatchStatus.ACTIVE,
                -1,
                -1,
                0,
                0,
                "Unknown",
                Math.max(1L, now),
                now);
    }

    public synchronized BedwarsOverlayResult setBedCounts(int own, int enemy, long now) {
        return commit(
                enabled,
                status,
                own < 0 ? -1 : Math.min(own, 1000),
                enemy < 0 ? -1 : Math.min(enemy, 1000),
                kills,
                finalKills,
                team,
                startedAt,
                now);
    }

    public synchronized BedwarsOverlayResult recordKill(boolean isFinal, long now) {
        if (kills == Integer.MAX_VALUE || (isFinal && finalKills == Integer.MAX_VALUE)) {
            return fail("COUNTER_OVERFLOW", now);
        }
        return commit(
                enabled,
                status,
                ownBeds,
                enemyBeds,
                kills + 1,
                finalKills + (isFinal ? 1 : 0),
                team,
                startedAt,
                now);
    }

    public synchronized BedwarsOverlayResult setTeamStatus(String value, long now) {
        String normalized = value == null || value.trim().isEmpty() ? "Unknown" : value.trim();
        return commit(
                enabled,
                status,
                ownBeds,
                enemyBeds,
                kills,
                finalKills,
                normalized,
                startedAt,
                now);
    }

    public synchronized BedwarsOverlayResult finishMatch(long now) {
        return commit(
                enabled,
                BedwarsOverlayMatchStatus.FINISHED,
                ownBeds,
                enemyBeds,
                kills,
                finalKills,
                team,
                startedAt,
                now);
    }

    public synchronized BedwarsOverlayResult reset(long now) {
        return commit(
                enabled,
                BedwarsOverlayMatchStatus.NOT_STARTED,
                -1,
                -1,
                0,
                0,
                "Unknown",
                0L,
                now);
    }

    public synchronized BedwarsOverlaySnapshot snapshot(long now) {
        return createSnapshot(Math.max(0L, now), revision);
    }

    public synchronized BedwarsOverlaySnapshot loadLatest() {
        return store.loadLatest();
    }

    /** Restores a validated snapshot without writing it back to the store. */
    public synchronized boolean restore(BedwarsOverlaySnapshot snapshot) {
        BedwarsOverlayValidation validation = validator.validate(snapshot);
        if (!validation.isValid()) {
            return false;
        }

        enabled = snapshot.isEnabled();
        status = snapshot.getStatus();
        ownBeds = snapshot.getOwnBeds();
        enemyBeds = snapshot.getEnemyBeds();
        kills = snapshot.getKills();
        finalKills = snapshot.getFinalKills();
        team = snapshot.getTeamStatus();
        startedAt = snapshot.getStartedAt();
        revision = snapshot.getRevision();
        return true;
    }

    /** Reloads the latest stored state into the live service. */
    public synchronized boolean restoreLatest() {
        return restore(store.loadLatest());
    }

    private BedwarsOverlayResult commit(
            boolean nextEnabled,
            BedwarsOverlayMatchStatus nextStatus,
            int nextOwnBeds,
            int nextEnemyBeds,
            int nextKills,
            int nextFinalKills,
            String nextTeam,
            long nextStartedAt,
            long now) {
        if (now < 0L) {
            return fail("INVALID_TIMESTAMP", now);
        }
        if (revision == Long.MAX_VALUE) {
            return fail("REVISION_EXHAUSTED", now);
        }

        BedwarsOverlaySnapshot candidate = new BedwarsOverlaySnapshot(
                nextEnabled,
                nextStatus,
                nextOwnBeds,
                nextEnemyBeds,
                nextKills,
                nextFinalKills,
                nextTeam,
                nextStartedAt,
                now,
                revision + 1L);

        BedwarsOverlayValidation validation = validator.validate(candidate);
        if (!validation.isValid()) {
            return new BedwarsOverlayResult(
                    false,
                    "VALIDATION_FAILED",
                    validation,
                    createSnapshot(now, revision));
        }

        // Persist before changing in-memory state so a failed store write does
        // not leave the service reporting a revision that was never saved.
        store.save(candidate);

        enabled = nextEnabled;
        status = nextStatus;
        ownBeds = nextOwnBeds;
        enemyBeds = nextEnemyBeds;
        kills = nextKills;
        finalKills = nextFinalKills;
        team = nextTeam;
        startedAt = nextStartedAt;
        revision++;

        return new BedwarsOverlayResult(true, "OK", validation, candidate);
    }

    private BedwarsOverlayResult fail(String code, long now) {
        BedwarsOverlaySnapshot current = createSnapshot(Math.max(0L, now), revision);
        return new BedwarsOverlayResult(
                false,
                code,
                validator.validate(current),
                current);
    }

    private BedwarsOverlaySnapshot createSnapshot(long now, long currentRevision) {
        return new BedwarsOverlaySnapshot(
                enabled,
                status,
                ownBeds,
                enemyBeds,
                kills,
                finalKills,
                team,
                startedAt,
                now,
                currentRevision);
    }
}
