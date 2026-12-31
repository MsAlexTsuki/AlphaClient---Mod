package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Coordinates inventory aggregation, bounded history, alerts and snapshots. */
public final class BlockCounterService {
    private static final int HISTORY_LIMIT = 300;
    private static final int ALERT_LIMIT = 300;

    private final BlockCounterAggregator aggregator = new BlockCounterAggregator();
    private final BlockCounterHistory history = new BlockCounterHistory();
    private final BlockCounterAlertService alertService = new BlockCounterAlertService();
    private final BlockCounterSettingsValidator settingsValidator =
            new BlockCounterSettingsValidator();
    private final List<BlockCounterAlert> alerts = new ArrayList<BlockCounterAlert>();

    private BlockCounterSettings settings = BlockCounterSettings.defaults();
    private BlockCounterInventorySnapshot inventory;
    private BlockCounterAggregate aggregate;
    private long sequence;

    public synchronized void setSettings(BlockCounterSettings replacement) {
        if (settingsValidator.validate(replacement).isValid()) {
            settings = replacement;
        }
    }

    public synchronized BlockCounterValidation updateSettings(BlockCounterSettings replacement) {
        BlockCounterValidation validation = settingsValidator.validate(replacement);
        if (validation.isValid()) {
            settings = replacement;
        }
        return validation;
    }

    public synchronized void refresh(BlockCounterInventorySnapshot snapshot) {
        if (snapshot == null || snapshot.getCapturedAt() < 0L
                || snapshot.getTick() < 0L || sequence == Long.MAX_VALUE) {
            return;
        }

        BlockCounterAggregate previous = aggregate;
        BlockCounterAggregate next = aggregator.aggregate(snapshot, settings.getFilter());
        inventory = snapshot;
        aggregate = next;
        sequence++;

        history.add(
                new BlockCounterHistoryEntry(
                        snapshot.getCapturedAt(),
                        next.getTotalItems(),
                        next.getUniqueTypes(),
                        snapshot.getPlayerId(),
                        snapshot.getWorld()),
                HISTORY_LIMIT);

        List<BlockCounterAlert> generated = alertService.evaluate(
                next, previous, settings, snapshot.getCapturedAt());
        alerts.addAll(generated);
        while (alerts.size() > ALERT_LIMIT) {
            alerts.remove(0);
        }
    }

    public synchronized BlockCounterAggregate getAggregate() {
        return aggregate;
    }

    public synchronized BlockCounterSettings getSettings() {
        return settings;
    }

    public synchronized BlockCounterInventorySnapshot getInventory() {
        return inventory;
    }

    public synchronized List<BlockCounterHistoryEntry> getHistory() {
        return history.snapshot();
    }

    public synchronized List<BlockCounterAlert> getAlerts() {
        return Collections.unmodifiableList(new ArrayList<BlockCounterAlert>(alerts));
    }

    public synchronized void clearAlerts() {
        alerts.clear();
    }

    public synchronized BlockCounterSnapshot snapshot() {
        return new BlockCounterSnapshot(
                settings, inventory, aggregate, sequence, history.snapshot(), getAlerts());
    }

    public synchronized boolean restore(BlockCounterSnapshot snapshot) {
        if (snapshot == null || snapshot.getSequence() < 0L
                || !settingsValidator.validate(snapshot.getSettings()).isValid()
                || snapshot.getHistory() == null || snapshot.getAlerts() == null) {
            return false;
        }

        BlockCounterInventorySnapshot restoredInventory = snapshot.getInventory();
        if (restoredInventory != null
                && (restoredInventory.getCapturedAt() < 0L
                || restoredInventory.getTick() < 0L)) {
            return false;
        }

        for (BlockCounterHistoryEntry entry : snapshot.getHistory()) {
            if (entry == null) {
                return false;
            }
        }
        for (BlockCounterAlert alert : snapshot.getAlerts()) {
            if (alert == null) {
                return false;
            }
        }

        BlockCounterAggregate restoredAggregate = restoredInventory == null
                ? null
                : aggregator.aggregate(restoredInventory, snapshot.getSettings().getFilter());

        settings = snapshot.getSettings();
        inventory = restoredInventory;
        aggregate = restoredAggregate;
        sequence = snapshot.getSequence();
        history.replaceAll(snapshot.getHistory(), HISTORY_LIMIT);
        alerts.clear();
        for (BlockCounterAlert alert : snapshot.getAlerts()) {
            alerts.add(alert);
        }
        while (alerts.size() > ALERT_LIMIT) {
            alerts.remove(0);
        }
        return true;
    }
}
