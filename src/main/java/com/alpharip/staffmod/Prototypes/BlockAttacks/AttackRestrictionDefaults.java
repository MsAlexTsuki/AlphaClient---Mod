package com.alpharip.staffmod.Prototypes.BlockAttacks;

/** Explicit opt-in example rules; the service installs no restrictions by default. */
public final class AttackRestrictionDefaults {
    private AttackRestrictionDefaults() {
    }

    public static AttackRule blockPlayerVsPlayer() {
        return new AttackRuleBuilder()
                .id("block-player-vs-player")
                .priority(100)
                .decision(AttackDecision.BLOCK)
                .reason("Player-versus-player attacks are disabled by this rule.")
                .attackerMustBePlayer()
                .targetMustBePlayer()
                .build();
    }

    public static AttackRule blockAll() {
        return new AttackRuleBuilder()
                .id("block-all-attacks")
                .priority(1000)
                .decision(AttackDecision.BLOCK)
                .reason("All attacks are disabled by this rule.")
                .build();
    }
}
