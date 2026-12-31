package com.alpharip.staffmod.attacktimingmod;

/** Coordinates local swing-state snapshots and HUD presentation. */
public final class AttackTimingService {
    private final AttackTimingRepository repository;
    private final AttackTimingClock clock;
    private final AttackTimingHistory history;
    private AttackTimingSettings settings;
    private AttackTimingSnapshot snapshot;
    private long sequence;

    public AttackTimingService(AttackTimingSettings settings, AttackTimingRepository repository,
                               AttackTimingClock clock) {
        if (settings == null || repository == null || clock == null) {
            throw new IllegalArgumentException("Settings, repository, and clock are required.");
        }
        this.settings = settings;
        this.repository = repository;
        this.clock = clock;
        this.history = new AttackTimingHistory(settings.getHistoryLimit());
        this.snapshot = AttackTimingSnapshot.hidden(0L, clock.now());
    }

    public synchronized AttackTimingSnapshot update(AttackTimingInput input) {
        if (!AttackTimingValidator.isValid(input)) {
            throw new IllegalArgumentException("Attack timing input is required.");
        }
        AttackTimingStatus next = AttackTimingVisibilityPolicy.resolve(input, settings);
        if (next == AttackTimingStatus.READY && input.isHandSwingInProgress()) {
            next = AttackTimingStatus.SWINGING;
        }
        AttackTimingStatus previous = snapshot.getStatus();
        snapshot = new AttackTimingSnapshot(++sequence, clock.now(), next);
        repository.save(snapshot, settings.getHistoryLimit());
        if (previous != next) {
            history.add(new AttackTimingEvent(sequence, snapshot.getCapturedAt(),
                    AttackTimingEventType.STATUS_CHANGED, previous, next));
        }
        return snapshot;
    }

    public synchronized AttackTimingSnapshot getSnapshot() {
        return snapshot;
    }

    public synchronized AttackTimingRenderModel getRenderModel() {
        return AttackTimingPresenter.present(snapshot, settings);
    }

    public synchronized void updateSettings(AttackTimingSettings next) {
        if (next == null) throw new IllegalArgumentException("Settings are required.");
        settings = next;
        history.setLimit(next.getHistoryLimit());
        repository.trim(next.getHistoryLimit());
    }

    public synchronized void reset() {
        repository.clear();
        history.clear();
        sequence = 0L;
        snapshot = AttackTimingSnapshot.hidden(0L, clock.now());
    }

    public synchronized AttackTimingHistory getHistory() {
        return history.copy();
    }
}
