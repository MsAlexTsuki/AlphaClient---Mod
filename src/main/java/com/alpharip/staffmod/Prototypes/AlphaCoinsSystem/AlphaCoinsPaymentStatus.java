package com.alpharip.staffmod.alphacoins;

/** Final outcome of an AlphaCoins payment attempt. */
public enum AlphaCoinsPaymentStatus {
    SUCCESS,
    INVALID_REQUEST,
    INSUFFICIENT_FUNDS,
    PAYMENT_FAILED
}
