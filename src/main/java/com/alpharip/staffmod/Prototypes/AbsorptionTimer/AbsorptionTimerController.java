package com.alpharip.staffmod.absorptiontimer;

import java.util.List;

public final class AbsorptionTimerController {
    private final AbsorptionTimerService service;

    public AbsorptionTimerController(AbsorptionTimerService service) {
        if (service == null) { throw new IllegalArgumentException("Service is required."); }
        this.service = service;
    }

    public AbsorptionTimerResult track(AbsorptionEffect effect) { return service.track(effect); }
    public AbsorptionTimerResult pause(String id) { return service.pause(id); }
    public AbsorptionTimerResult resume(String id) { return service.resume(id); }
    public AbsorptionTimerResult remove(String id) { return service.remove(id); }
    public List<AbsorptionTimerView> getViews() { return service.getViews(); }
    public AbsorptionTimerSnapshot snapshot() { return service.snapshot(); }
    public void updateSettings(AbsorptionTimerSettings settings) { service.updateSettings(settings); }
    public void expireAndPrune() { service.expireAndPrune(); }
    public void clear() { service.clear(); }
}