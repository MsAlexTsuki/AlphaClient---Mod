package com.alpharip.staffmod.AlphaCoins.engine;

/**
 * Challenge catalog intentionally cleared.
 * Weekly and Monthly challenge definitions will be added after a new set is designed.
 */
public final class TimedChallengeCatalog {
    private TimedChallengeCatalog() { }

    public static void register(ChallengeEngine engine) {
        if (engine == null) throw new IllegalArgumentException("Challenge engine is required.");
        // No Weekly or Monthly challenges are currently registered.
    }
}
