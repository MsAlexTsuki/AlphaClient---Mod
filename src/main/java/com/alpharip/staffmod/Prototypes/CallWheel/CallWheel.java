package com.alpharip.staffmod.Prototypes.CallWheel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade retaining the original CallWheel API. */
public final class CallWheel {
    private final CallWheelService service;
    public CallWheel() {
        this(new CallWheelService(new CalloutRegistry(), CallWheelSettings.defaults(),
                new CallWheelLayout(), new CallWheelSelectionController(), null));
        service.addCallout(new Callout("enemy-coordinate", "Enemy at my coordinates", CalloutCategory.COMBAT, true, 0));
        service.addCallout(new Callout("need-pots", "Need pots", CalloutCategory.SUPPLIES, true, 1));
    }
    public CallWheel(CallWheelService service) {
        if (service == null) throw new IllegalArgumentException("service is required");
        this.service = service;
    }
    public void addCallout(String message) { service.addCallout(Callout.custom(message)); }
    public void setCallout(int index, String message) { service.replaceCallout(index, message); }
    public String getCallout(int index) { return service.getCallout(index).getMessage(); }
    public List<String> getCallouts() {
        List<String> values = new ArrayList<String>();
        for (Callout callout : service.getCallouts()) values.add(callout.getMessage());
        return Collections.unmodifiableList(values);
    }
    public CallWheelService getService() { return service; }
}