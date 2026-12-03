package com.alpharip.staffmod.AlphaCoins.CORE;

import java.io.File;
import java.util.List;
import java.util.Set;

/** Central profile-aware AlphaCoins wallet and transactional persistence facade. */
public final class AlphaCoinsCore {
    private static final AlphaCoinsCore INSTANCE = new AlphaCoinsCore();
    private final AlphaCoinWallet wallet = new AlphaCoinWallet();
    private final AlphaCoinStorage storage = new AlphaCoinStorage();
    private final AlphaCoinService service = new AlphaCoinService(this);
    private File walletFile;
    private String activeProfileId;
    private boolean loaded;
    private boolean lastSaveSuccessful = true;

    private AlphaCoinsCore() { }
    public static AlphaCoinsCore getInstance() { return INSTANCE; }

    public synchronized void activateProfile(String profileId, File configDirectory, File legacyDailyChallengeFile) {
        if (profileId == null || profileId.trim().isEmpty() || configDirectory == null) return;
        String normalized = profileId.trim();
        if (loaded && normalized.equals(activeProfileId)) return;
        if (loaded && !save()) return;
        File directory = new File(configDirectory, "alphacoins");
        walletFile = new File(directory, safeFileName(normalized) + ".properties");
        AlphaCoinStorage.Snapshot snapshot = storage.load(walletFile, legacyDailyChallengeFile);
        wallet.restore(snapshot.getBalance(), snapshot.getHistory(), snapshot.getProcessedKeys());
        activeProfileId = normalized;
        loaded = true;
        lastSaveSuccessful = storage.save(walletFile, wallet);
    }

    public synchronized boolean addCoins(long amount, String reason) {
        return addCoins(amount, reason, null);
    }

    /** Credits once per stable key; useful for crash-safe challenge and playtime reward retries. */
    public synchronized boolean addCoins(long amount, String reason, String idempotencyKey) {
        if (!loaded || amount <= 0L) return false;\n        if (idempotencyKey != null && wallet.hasProcessed(idempotencyKey)) return true;
        long beforeBalance = wallet.getBalance();
        List<AlphaCoinTransaction> beforeHistory = wallet.getHistory();
        Set<String> beforeKeys = wallet.getProcessedKeys();
        if (!wallet.credit(amount, reason, idempotencyKey)) return false;
        if (storage.save(walletFile, wallet)) { lastSaveSuccessful = true; return true; }
        wallet.restore(beforeBalance, beforeHistory, beforeKeys);
        lastSaveSuccessful = false;
        return false;
    }

    public synchronized boolean spendCoins(long amount, String reason) {
        if (!loaded || amount <= 0L) return false;
        long beforeBalance = wallet.getBalance();
        List<AlphaCoinTransaction> beforeHistory = wallet.getHistory();
        Set<String> beforeKeys = wallet.getProcessedKeys();
        if (!wallet.spend(amount, reason, null)) return false;
        if (storage.save(walletFile, wallet)) { lastSaveSuccessful = true; return true; }
        wallet.restore(beforeBalance, beforeHistory, beforeKeys);
        lastSaveSuccessful = false;
        return false;
    }

    synchronized long getBalance() { return wallet.getBalance(); }
    synchronized List<AlphaCoinTransaction> getTransactions() { return wallet.getHistory(); }
    public AlphaCoinService getService() { return service; }
    public synchronized String getActiveProfileId() { return activeProfileId; }
    public synchronized boolean isLoaded() { return loaded; }
    public synchronized boolean wasLastSaveSuccessful() { return lastSaveSuccessful; }
    public synchronized boolean save() {
        if (!loaded || walletFile == null) return false;
        lastSaveSuccessful = storage.save(walletFile, wallet);
        return lastSaveSuccessful;
    }

    private static String safeFileName(String value) { return value.replaceAll("[^A-Za-z0-9._-]", "_"); }
}
