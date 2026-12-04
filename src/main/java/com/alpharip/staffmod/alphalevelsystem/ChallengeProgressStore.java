package com.alpharip.staffmod.alphalevelsystem;

/** Storage boundary for per-account challenge instances. */
public interface ChallengeProgressStore {
    long getProgress(String accountId, String challengeId, String periodKey);
    void setProgress(String accountId, String challengeId, String periodKey, long progress);
}
