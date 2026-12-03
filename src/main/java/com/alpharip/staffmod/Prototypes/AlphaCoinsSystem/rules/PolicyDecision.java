package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.rules;

public final class PolicyDecision {
    private final boolean allowed; private final String reason;
    private PolicyDecision(boolean allowed, String reason) { this.allowed=allowed; this.reason=reason; }
    public static PolicyDecision allow() { return new PolicyDecision(true, ""); }
    public static PolicyDecision deny(String reason) { return new PolicyDecision(false, reason == null ? "Rejected by policy" : reason); }
    public boolean allowed() { return allowed; } public String reason() { return reason; }
}
