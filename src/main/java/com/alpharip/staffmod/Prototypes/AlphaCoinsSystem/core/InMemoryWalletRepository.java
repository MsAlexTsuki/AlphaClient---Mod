package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core;

import java.util.*;

public final class InMemoryWalletRepository implements WalletRepository {
    private final Map<String, Wallet> wallets = new LinkedHashMap<String, Wallet>();
    @Override public synchronized Wallet getOrCreate(String accountId) {
        if (accountId == null || accountId.trim().isEmpty()) throw new IllegalArgumentException("accountId");
        Wallet wallet = wallets.get(accountId);
        if (wallet == null) { wallet = new Wallet(accountId); wallets.put(accountId, wallet); }
        return wallet;
    }
    @Override public synchronized void save(Wallet wallet) {
        if (wallet == null) throw new IllegalArgumentException("wallet");
        wallets.put(wallet.accountId(), wallet);
    }
    @Override public synchronized Collection<Wallet> all() { return Collections.unmodifiableList(new ArrayList<Wallet>(wallets.values())); }
}
