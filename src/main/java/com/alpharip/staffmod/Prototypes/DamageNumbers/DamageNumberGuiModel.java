package com.alpharip.staffmod.prototypes.damagenumbers;

public final class DamageNumberGuiModel {
    private final DamageNumberService service;
    private final DamageNumberFormatter formatter = new DamageNumberFormatter();
    public DamageNumberGuiModel(DamageNumberService service) {
        if (service == null) throw new IllegalArgumentException("service must not be null");
        this.service=service;
    }
    public DamageNumberSnapshot snapshot(long now) {
        String latest="";
        java.util.List<DamageNumber> all=service.getHistory().snapshot();
        if (!all.isEmpty()) latest=formatter.format(all.get(all.size()-1));
        return new DamageNumberSnapshot(all.size(),service.getVisible(now).size(),latest);
    }
}