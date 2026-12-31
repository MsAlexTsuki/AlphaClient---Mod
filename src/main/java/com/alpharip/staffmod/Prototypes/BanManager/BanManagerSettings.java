package com.alpharip.staffmod.Prototypes.BanManager;

/** Limits for one in-memory manager instance. */
public final class BanManagerSettings {
    private final int maximumRecords;
    public BanManagerSettings(int maximumRecords) {
        if (maximumRecords < 1) throw new IllegalArgumentException("maximumRecords must be positive.");
        this.maximumRecords=maximumRecords;
    }
    public int getMaximumRecords(){return maximumRecords;}
    public static BanManagerSettings defaults(){return new BanManagerSettings(10000);}
}
