package com.alpharip.staffmod.alphacoins;

/**
 * Supplies the currently authenticated Alpha Account session to the payment adapter.
 * Implement this at the approved authentication boundary; never use a Minecraft username
 * as the stable account ID or expose/store the user's password here.
 */
public interface AlphaCoinsSessionProvider {
    String getSignedInAccountId();
    String getAccessToken();
}
