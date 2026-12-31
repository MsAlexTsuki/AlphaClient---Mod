package com.alpharip.staffmod.attacktimingmod;

/**
 * Compatibility-facing entry point for the standalone Attack Timing HUD prototype.
 * Minecraft/Forge event registration is deliberately left to a future adapter.
 */
public final class AttackTimingMod {
    private final AttackTimingService service;

    public AttackTimingMod() {
        this(AttackTimingSettings.defaults(), new InMemoryAttackTimingRepository(),
                new SystemAttackTimingClock());
    }

    public AttackTimingMod(AttackTimingSettings settings, AttackTimingRepository repository,
                           AttackTimingClock clock) {
        this.service = new AttackTimingService(settings, repository, clock);
    }

    public AttackTimingSnapshot update(AttackTimingInput input) {
        return service.update(input);
    }

    public AttackTimingSnapshot getSnapshot() {
        return service.getSnapshot();
    }

    public AttackTimingRenderModel getRenderModel() {
        return service.getRenderModel();
    }

    public void updateSettings(AttackTimingSettings settings) {
        service.updateSettings(settings);
    }

    public void reset() {
        service.reset();
    }
}
