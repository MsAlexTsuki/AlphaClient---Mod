package com.alpharip.staffmod.alphacoins;

/** Final outcome of a Supabase-confirmed AlphaCoins payment. */
public enum AlphaCoinsPaymentStatus {
    SUCCESS,
    INVALID_REQUEST,
    INSUFFICIENT_FUNDS,
    PAYMENT_FAILED
}
