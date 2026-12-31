package com.alpharip.staffmod.alphalevelsystem;

import java.nio.file.Path;
import java.nio.file.Paths;

/** Creates local file-backed XP and level-reward stores under the supplied data directory. */
public final class LocalAlphaLevelStorage {
    private final FileBackedXpLedger xpLedger;
    private final FileBackedLevelRewardStore levelRewards;

    public LocalAlphaLevelStorage(Path dataDirectory) {
        if (dataDirectory == null) throw new IllegalArgumentException("dataDirectory is required");
        this.xpLedger = new FileBackedXpLedger(dataDirectory.resolve("xp-ledger.json"));
        this.levelRewards = new FileBackedLevelRewardStore(dataDirectory.resolve("level-rewards.json"));
    }

    /** Convenience factory for a local folder below the Minecraft game directory. */
    public static LocalAlphaLevelStorage inGameDirectory() {
        return new LocalAlphaLevelStorage(Paths.get("config", "alphaclient", "alpha-level"));
    }

    public FileBackedXpLedger getXpLedger() { return xpLedger; }
    public FileBackedLevelRewardStore getLevelRewards() { return levelRewards; }
}
