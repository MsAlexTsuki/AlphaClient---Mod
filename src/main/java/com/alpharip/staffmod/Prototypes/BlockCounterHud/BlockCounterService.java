package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterService {
    private final BlockCounterAggregator aggregator=new BlockCounterAggregator();
    private final BlockCounterHistory history=new BlockCounterHistory();
    private final BlockCounterAlertService alerts=new BlockCounterAlertService();
    private BlockCounterSettings settings=BlockCounterSettings.defaults();
    private BlockCounterInventorySnapshot inventory;
    private BlockCounterAggregate aggregate;
    private long sequence;
    public synchronized void setSettings(BlockCounterSettings s) {
        if(new BlockCounterSettingsValidator().validate(s).isValid())settings=s;
    }
    public synchronized void refresh(BlockCounterInventorySnapshot s) {
        if(s==null)return;
        BlockCounterAggregate old=aggregate;
        inventory=s;
        aggregate=aggregator.aggregate(s, settings.getFilter());
        sequence++;
        history.add(new BlockCounterHistoryEntry(s.getCapturedAt(), aggregate.getTotalItems(), aggregate.getUniqueTypes(), s.getPlayerId(), s.getWorld()), 300);
        alerts.evaluate(aggregate, old, settings, s.getCapturedAt());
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
    public synchronized java.util.List<BlockCounterHistoryEntry>getHistory() {
        return history.snapshot();
    }
    public synchronized BlockCounterSnapshot snapshot() {
        return new BlockCounterSnapshot(settings, inventory, aggregate, sequence);
    }
    public synchronized void restore(BlockCounterSnapshot s) {
        if(s==null)return;
        settings=s.getSettings();
        inventory=s.getInventory();
        aggregate=s.getAggregate();
        sequence=s.getSequence();
    }
    public synchronized java.util.List<BlockCounterAlert>checkAlerts(BlockCounterAggregate previous, long now) {
        return alerts.evaluate(aggregate, previous, settings, now);
    }
}
