package com.alpharip.staffmod.Prototypes.CallWheel;

import java.util.List;
import java.util.Map;

/** Coordinates registry operations, wheel state, layout, and optional delivery. */
public final class CallWheelService {
    private final CalloutRegistry registry;
    private final CallWheelSettings settings;
    private final CallWheelLayout layout;
    private final CallWheelSelectionController selection;
    private final CallWheelMessageSender sender;
    private final CalloutValidator validator = new CalloutValidator();
    public CallWheelService(CalloutRegistry registry, CallWheelSettings settings, CallWheelLayout layout,
            CallWheelSelectionController selection, CallWheelMessageSender sender) {
        if (registry == null || settings == null || layout == null || selection == null)
            throw new IllegalArgumentException("Core dependencies are required");
        this.registry = registry; this.settings = settings; this.layout = layout;
        this.selection = selection; this.sender = sender;
    }
    public synchronized boolean addCallout(Callout callout) {
        String issue = callout == null ? "Callout is required." : validator.validate(callout.getId(), callout.getMessage(), settings);
        if (issue != null || registry.size() >= settings.getMaximumCallouts()) return false;
        return registry.add(callout);
    }
    public synchronized void replaceCallout(int index, String message) {
        Callout current = registry.getAt(index);
        String issue = validator.validate(current.getId(), message, settings);
        if (issue != null) throw new IllegalArgumentException(issue);
        registry.replace(current.getId(), current.withMessage(message));
    }
    public synchronized Callout getCallout(int index) { return registry.getAt(index); }
    public synchronized List<Callout> getCallouts() { return registry.list(false); }
    public synchronized boolean removeCallout(String id) { return registry.remove(id); }
    public synchronized boolean setEnabled(String id, boolean enabled) {
        Callout c = registry.get(id);
        return c != null && registry.replace(id, c.withEnabled(enabled));
    }
    public synchronized void open() { selection.open(); }
    public synchronized void close() { selection.close(); }
    public synchronized boolean select(int index) { return selection.select(index, registry.list(true)); }
    public synchronized CallWheelDeliveryResult activateSelected(long now) {
        CallWheelState state = selection.snapshot();
        if (!state.isOpen() || state.getSelectedCalloutId() == null)
            return new CallWheelDeliveryResult(false, "No callout is selected.", null);
        Callout callout = registry.get(state.getSelectedCalloutId());
        if (callout == null || !callout.isEnabled())
            return new CallWheelDeliveryResult(false, "Selected callout is no longer available.", null);
        CallWheelAction action = new CallWheelAction(callout, now);
        if (sender == null) return new CallWheelDeliveryResult(false, "No communication sender is configured.", action);
        CallWheelDeliveryResult result = sender.send(action);
        if (settings.isCloseAfterSelection() && result != null && result.isAccepted()) selection.close();
        return result;
    }
    public synchronized CallWheelSnapshot snapshot() {
        List<Callout> enabled = registry.list(true);
        Map<String, CallWheelPoint> positions = layout.calculate(enabled, settings.getRadius(), 0.0D);
        return new CallWheelSnapshot(selection.snapshot(), enabled, positions);
    }
}