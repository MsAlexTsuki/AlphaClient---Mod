package com.alpharip.staffmod.SafeLogoutAdvisor;
import java.util.Collections;
import java.util.List;

public final class SafeLogoutAdvisorService {
    private final SafeLogoutConfig config;
    private final CombatTagSource combatTagSource;
    private final NearbyEnemySource nearbyEnemySource;
    private final LogoutRiskEvaluator evaluator;

    public SafeLogoutAdvisorService(SafeLogoutConfig config, CombatTagSource combatTagSource,
                                    NearbyEnemySource nearbyEnemySource, LogoutRiskEvaluator evaluator) {
        if (config == null || evaluator == null) throw new IllegalArgumentException("Config and evaluator are required");
        this.config = config;
        this.combatTagSource = combatTagSource;
        this.nearbyEnemySource = nearbyEnemySource;
        this.evaluator = evaluator;
    }
    public LogoutRiskSnapshot assess(long nowMillis) {
        CombatTagState tag = combatTagSource == null ? null :
                combatTagSource.getCombatTagState(nowMillis, config.getCombatTagDurationMillis());
        List<NearbyPlayer> enemies = nearbyEnemySource == null ? Collections.<NearbyPlayer>emptyList() :
                nearbyEnemySource.findNearbyEnemies(config.getEnemyWarningRadius());
        return evaluator.evaluate(nowMillis, config, tag, enemies);
    }
    public SafeLogoutConfig getConfig() { return config; }
}
