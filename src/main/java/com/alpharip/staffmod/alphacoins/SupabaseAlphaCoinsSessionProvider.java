package com.alpharip.staffmod.alphacoins;

import com.alpharip.staffmod.permissions.SupabaseCommunityService;

/** Connects AlphaCoins to the existing signed-in Alpha Account session. */
public final class SupabaseAlphaCoinsSessionProvider implements AlphaCoinsSessionProvider {
    @Override public String getSignedInAccountId() {
        return SupabaseCommunityService.getSignedInUserId();
    }

    @Override public String getAccessToken() {
        return SupabaseCommunityService.getAccessToken();
    }
}
