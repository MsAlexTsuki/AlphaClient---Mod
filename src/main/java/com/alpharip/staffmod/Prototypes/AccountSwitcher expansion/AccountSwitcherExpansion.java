package com.alpharip.staffmod.accountswitchexpansion;

/**
 * Planning entry point for the AccountSwitcher expansion.
 *
 * The existing AccountInfoGui and AccountSwitchClient remain the owners of
 * account display, launcher communication, authentication and Minecraft sessions.
 * This prototype adds only account organization and caller-reported activity.
 */
public final class AccountSwitcherExpansion {
    public static final String FEATURE_NAME = "AccountSwitcher Expansion";
    public static final String DESCRIPTION =
            "Adds aliases, groups, favorites, pinning, filtering and switch history around the existing account switcher.";
    private AccountSwitcherExpansion() { }
}
