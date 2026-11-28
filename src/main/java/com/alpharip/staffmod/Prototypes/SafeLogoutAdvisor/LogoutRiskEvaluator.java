package com.alpharip.staffmod.SafeLogoutAdvisor;
import java.util.ArrayList;
import java.util.List;

public final class LogoutRiskEvaluator {
    public LogoutRiskSnapshot evaluate(long nowMillis, SafeLogoutConfig config,
                                       CombatTagState combatTag, List<NearbyPlayer> nearbyPlayers) {
        if (config == null) throw new IllegalArgumentException("config");
        List<LogoutRisk> risks = new ArrayList<LogoutRisk>();
        if (!config.isEnabled()) return new LogoutRiskSnapshot(nowMillis, risks);
        if (combatTag != null && combatTag.isActive()) {
            risks.add(new LogoutRisk(LogoutRiskType.COMBAT_TAG,
                    "Estimated combat tag: " + Math.max(1L, (combatTag.getRemainingMillis() + 999L) / 1000L) + "s remaining",
                    combatTag.getRemainingMillis()));
        }
        if (nearbyPlayers != null) {
            for (NearbyPlayer player : nearbyPlayers) {
                if (player != null && player.isEnemy() && player.getDistance() <= config.getEnemyWarningRadius()) {
                    risks.add(new LogoutRisk(LogoutRiskType.NEARBY_ENEMY,
                            player.getName() + " is " + String.format(java.util.Locale.ROOT, "%.1f", player.getDistance()) + " blocks away",
                            0L));
                }
            }
        }
        return new LogoutRiskSnapshot(nowMillis, risks);
    }
}
