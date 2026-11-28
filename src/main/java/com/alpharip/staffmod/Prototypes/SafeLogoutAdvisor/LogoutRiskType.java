package com.alpharip.staffmod.SafeLogoutAdvisor;
public enum LogoutRiskType {
    COMBAT_TAG("Combat tag active"),
    NEARBY_ENEMY("Enemy nearby");

    private final String label;
    LogoutRiskType(String label) { this.label = label; }
    public String getLabel() { return label; }
}
