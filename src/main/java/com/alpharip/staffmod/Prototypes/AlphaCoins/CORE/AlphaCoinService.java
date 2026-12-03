package com.alpharip.staffmod.AlphaCoins.CORE;

/** Public operation layer shared by challenges, playtime rewards and future purchase systems. */
public final class AlphaCoinService {
    private final AlphaCoinsCore core;
    AlphaCoinService(AlphaCoinsCore core) {
        if (core == null) throw new IllegalArgumentException("AlphaCoins core is required.");
        this.core = core;
    }
    public boolean addCoins(long amount, String reason) { return core.addCoins(amount, reason); }
    public boolean addCoins(long amount, String reason, String idempotencyKey) {
        return core.addCoins(amount, reason, idempotencyKey);
    }
    public boolean spendCoins(long amount, String reason) { return core.spendCoins(amount, reason); }
    public long getBalance() { return core.getBalance(); }
    public java.util.List<AlphaCoinTransaction> getTransactions() { return core.getTransactions(); }
}
