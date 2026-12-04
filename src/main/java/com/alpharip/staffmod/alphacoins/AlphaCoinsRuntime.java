package com.alpharip.staffmod.alphacoins;

/** Process-wide AlphaCoins service wired to the authenticated Supabase Alpha Account session. */
public final class AlphaCoinsRuntime {
    private static volatile AlphaCoinsSystem instance;

    private AlphaCoinsRuntime() { }

    public static synchronized AlphaCoinsSystem initialize() {
        if (instance == null) {
            AlphaCoinsAccountService accountService =
                    new AlphaCoinsAccountService(new SupabaseAlphaCoinsSessionProvider());
            instance = new AlphaCoinsSystem(accountService);
        }
        return instance;
    }

    public static AlphaCoinsSystem getInstance() {
        AlphaCoinsSystem current = instance;
        if (current == null) throw new IllegalStateException("AlphaCoins has not been initialized.");
        return current;
    }
}
