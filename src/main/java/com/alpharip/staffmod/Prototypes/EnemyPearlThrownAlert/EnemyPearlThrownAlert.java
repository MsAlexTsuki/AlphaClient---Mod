package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

public final class EnemyPearlThrownAlert {
    private final PearlAlertService service;
    private final PearlAlertConfig config;
    public EnemyPearlThrownAlert() {
        this.config = new PearlAlertConfig();
        this.service = new PearlAlertService(config, new PearlAlertHistory(50), new PearlAlertCooldown(2500L));
    }
    public PearlAlertService getService() { return service; }
    public PearlAlertConfig getConfig() { return config; }
    public EnemyPearlThrownAlertGui createGui() { return new EnemyPearlThrownAlertGui(this); }
}
