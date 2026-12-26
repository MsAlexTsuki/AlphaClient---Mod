package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

public final class PearlAlertGuiModel {
    private final PearlAlertService service;
    public PearlAlertGuiModel(PearlAlertService service) {
        if (service == null) throw new IllegalArgumentException("service cannot be null");
        this.service=service;
    }
    public PearlAlertSnapshot snapshot() {
        return new PearlAlertSnapshot(service.getConfig().isAlertsEnabled(), service.getHistory().snapshot());
    }
    public String statusText() { return service.getConfig().isAlertsEnabled() ? "Alerts: ON" : "Alerts: OFF"; }
}
