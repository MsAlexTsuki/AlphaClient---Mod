package com.alpharip.staffmod.Prototypes.CallWheel;

/** Small input boundary for a future Minecraft keybind/GUI integration. */
public final class CallWheelInputHandler {
    private final CallWheelService service;
    public CallWheelInputHandler(CallWheelService service) {
        if (service == null) throw new IllegalArgumentException("service required");
        this.service = service;
    }
    public void onOpenPressed() { service.open(); }
    public void onClosePressed() { service.close(); }
    public boolean onSlotPressed(int slot) { return service.select(slot); }
    public CallWheelDeliveryResult onConfirmPressed(long now) { return service.activateSelected(now); }
}