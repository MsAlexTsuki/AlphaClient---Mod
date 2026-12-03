package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.commerce;

public interface Merchant {
    String id();
    /** Must be idempotent for a given quote ID. */
    boolean deliver(CheckoutQuote quote);
}
