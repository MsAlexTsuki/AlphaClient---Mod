package com.alpharip.staffmod.prototypes.damagenumbers;

import java.util.ArrayList;
import java.util.List;

public final class DamageNumberOverlayModel {
    private final DamageNumberService service;
    private final DamageNumberFormatter formatter = new DamageNumberFormatter();
    public DamageNumberOverlayModel(DamageNumberService service) {
        if (service == null) throw new IllegalArgumentException("service must not be null");
        this.service=service;
    }
    public List<DamageNumberRenderEntry> build(long now) {
        List<DamageNumberRenderEntry> result = new ArrayList<DamageNumberRenderEntry>();
        DamageNumberConfig c = service.getConfig();
        for (DamageNumber n : service.getVisible(now)) {
            DamageNumberEvent e=n.getEvent();
            long age=n.getAgeMillis(now);
            result.add(new DamageNumberRenderEntry(formatter.format(n), e.getX(), e.getY(), e.getZ(),
                    DamageNumberAnimation.verticalOffset(age,c.getLifetimeMillis(),c.getRiseBlocks()),
                    DamageNumberAnimation.alpha(age,c.getLifetimeMillis()), c.getScale(),
                    DamageNumberColor.forType(e.getType())));
        }
        return result;
    }
}