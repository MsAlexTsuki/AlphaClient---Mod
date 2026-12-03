package com.alpharip.staffmod.AlphaCoins.engine;

import com.alpharip.staffmod.AlphaCoins.CORE.AlphaCoinsCore;
import java.io.File;

/** Standalone AlphaCoins system entry point for the mod-ideas prototype. */
public final class AlphaCoinsEngine {
    private final File configDirectory;
    private final AlphaCoinsCore core = AlphaCoinsCore.getInstance();
    private final ChallengeEngine challenges;
    private final LeaderboardService leaderboards;
    private final PlaytimeRewardEngine playtime;
    private String activeProfile;

    public AlphaCoinsEngine(File configDirectory) {
        if (configDirectory == null) throw new IllegalArgumentException("Config directory is required.");
        this.configDirectory = configDirectory;
        challenges = new ChallengeEngine(configDirectory);
        TimedChallengeCatalog.register(challenges);
        leaderboards = new LeaderboardService(configDirectory);
        playtime = new PlaytimeRewardEngine(configDirectory);
    }

    public synchronized boolean activateProfile(String profileId, File legacyDailyChallengeFile) {
        if (profileId == null || profileId.trim().isEmpty()) return false;
        core.activateProfile(profileId, configDirectory, legacyDailyChallengeFile);
        if (!core.isLoaded() || !profileId.trim().equals(core.getActiveProfileId())) return false;
        activeProfile = profileId.trim();
        leaderboards.activateProfile(activeProfile);
        boolean challengeReady = challenges.activateProfile(activeProfile);
        boolean playtimeReady = playtime.activateProfile(activeProfile);
        return core.wasLastSaveSuccessful() && challengeReady && playtimeReady;
    }

    public ChallengeEngine getChallenges() { return challenges; }
    public LeaderboardService getLeaderboards() { return leaderboards; }
    public PlaytimeRewardEngine getPlaytime() { return playtime; }
    public String getActiveProfile() { return activeProfile; }
}
