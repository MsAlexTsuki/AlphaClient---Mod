package com.alpharip.staffmod.alphacoins;

/** Supplies the currently authenticated Supabase Alpha Account session. */
public interface AlphaCoinsSessionProvider {
    String getSignedInAccountId();
    String getAccessToken();
}
