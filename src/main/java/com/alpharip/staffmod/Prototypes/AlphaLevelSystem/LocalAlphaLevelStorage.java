package com.alpharip.staffmod.alphalevelsystem;

import java.nio.file.Path;
import java.nio.file.Paths;

/** Creates local file-backed stores under the supplied Alpha Level data directory. */
public final class LocalAlphaLevelStorage {
    private final FileBackedXpLedger xpLedger;
    private final FileBackedChallengeProgressStore challengeProgress;
    private final FileBackedLevelRewardStore levelRewards;

    public LocalAlphaLevelStorage(Path dataDirectory) {
        if (dataDirectory == null) throw new IllegalArgumentException("dataDirectory is required");
        this.xpLedger = new FileBackedXpLedger(dataDirectory.resolve("xp-ledger.json"));
        this.challengeProgress = new FileBackedChallengeProgressStore(dataDirectory.resolve("challenge-progress.json"));
        this.levelRewards = new FileBackedLevelRewardStore(dataDirectory.resolve("level-rewards.json"));
    }

    /** Convenience factory for a local folder below the Minecraft game directory. */
    public static LocalAlphaLevelStorage inGameDirectory() {
        return new LocalAlphaLevelStorage(Paths.get("config", "alphaclient", "alpha-level"));
    }

    public FileBackedXpLedger getXpLedger() { return xpLedger; }
    public FileBackedChallengeProgressStore getChallengeProgress() { return challengeProgress; }
    public FileBackedLevelRewardStore getLevelRewards() { return levelRewards; }
}
