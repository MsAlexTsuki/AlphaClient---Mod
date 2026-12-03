package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core;

import java.util.Collection;

public interface WalletRepository {
    Wallet getOrCreate(String accountId);
    void save(Wallet wallet);
    Collection<Wallet> all();
}
