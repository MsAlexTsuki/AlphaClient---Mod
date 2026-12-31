package com.alpharip.staffmod.SafeLogoutAdvisor;
public interface CombatTagSource {
    CombatTagState getCombatTagState(long nowMillis, long configuredDurationMillis);
}
