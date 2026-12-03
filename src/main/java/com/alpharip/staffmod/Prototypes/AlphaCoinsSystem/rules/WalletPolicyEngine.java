package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.rules;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.CoinAmount;
import java.util.*;

public final class WalletPolicyEngine {
    private final Map<String, WalletPolicy> policies = new LinkedHashMap<String, WalletPolicy>();
    public synchronized void register(WalletPolicy policy) {
        if (policy == null || policy.id() == null || policy.id().trim().isEmpty()) throw new IllegalArgumentException("policy");
        policies.put(policy.id(), policy);
    }
    public synchronized void remove(String id) { policies.remove(id); }
    public synchronized PolicyDecision evaluate(String accountId, String operation, CoinAmount amount, CoinAmount available) {
        for (WalletPolicy policy : policies.values()) {
            PolicyDecision decision = policy.evaluate(accountId, operation, amount, available);
            if (decision == null) return PolicyDecision.deny("Policy returned no decision: " + policy.id());
            if (!decision.allowed()) return decision;
        }
        return PolicyDecision.allow();
    }
}
