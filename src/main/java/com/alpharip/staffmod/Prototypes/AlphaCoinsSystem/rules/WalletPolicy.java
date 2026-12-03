package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.rules;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.CoinAmount;

public interface WalletPolicy {
    String id();
    PolicyDecision evaluate(String accountId, String operation, CoinAmount amount, CoinAmount available);
}
