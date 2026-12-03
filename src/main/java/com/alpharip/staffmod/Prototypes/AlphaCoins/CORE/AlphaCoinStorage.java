package com.alpharip.staffmod.AlphaCoins.CORE;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

/** Versioned atomic wallet persistence with migration from the original daily-challenge wallet. */
public final class AlphaCoinStorage {
    private static final int VERSION = 2;
    private static final int MAX_HISTORY = 250;

    public Snapshot load(File file, File legacyDailyChallengeFile) {
        if (file != null && file.isFile()) {
            Snapshot current = read(file);
            if (current != null) return current;
        }
        Snapshot legacy = legacyDailyChallengeFile == null ? null : readLegacy(legacyDailyChallengeFile);
        return legacy == null ? new Snapshot() : legacy;
    }

    public boolean save(File file, AlphaCoinWallet wallet) {
        if (file == null || wallet == null) return false;
        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs() && !parent.isDirectory()) return false;
        Properties p = new Properties();
        p.setProperty("version", String.valueOf(VERSION));
        p.setProperty("wallet.balance", String.valueOf(wallet.getBalance()));
        List<AlphaCoinTransaction> history = wallet.getHistory();
        int start = Math.max(0, history.size() - MAX_HISTORY);
        int count = history.size() - start;
        p.setProperty("wallet.transaction.count", String.valueOf(count));
        for (int i = 0; i < count; i++) {
            AlphaCoinTransaction tx = history.get(start + i);
            String prefix = "wallet.transaction." + i + ".";
            p.setProperty(prefix + "amount", String.valueOf(tx.getAmount()));
            p.setProperty(prefix + "reason", tx.getReason());
            p.setProperty(prefix + "timestamp", String.valueOf(tx.getTimestamp()));
            if (tx.getIdempotencyKey() != null) p.setProperty(prefix + "key", tx.getIdempotencyKey());
        }
        Set<String> keys = wallet.getProcessedKeys();
        p.setProperty("wallet.processed.count", String.valueOf(keys.size()));
        int index = 0;
        for (String key : keys) p.setProperty("wallet.processed." + index++, key);
        return writeAtomically(file, p);
    }

    private Snapshot read(File file) {
        if (file == null || !file.isFile()) return null;
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream(file)) {
            p.load(in);
            int version = parseInt(p.getProperty("version"), 0);
            if (version < 1 || version > VERSION) return null;
            Snapshot s = new Snapshot();
            s.balance = Math.max(0L, parseLong(p.getProperty("wallet.balance"), 0L));
            int count = clamp(parseInt(p.getProperty("wallet.transaction.count"), 0), 0, MAX_HISTORY);
            for (int i = 0; i < count; i++) {
                String prefix = "wallet.transaction." + i + ".";
                long amount = parseLong(p.getProperty(prefix + "amount"), 0L);
                if (amount != 0L) s.history.add(new AlphaCoinTransaction(amount,
                        p.getProperty(prefix + "reason", ""),
                        parseLong(p.getProperty(prefix + "timestamp"), 0L),
                        p.getProperty(prefix + "key")));
            }
            int keyCount = clamp(parseInt(p.getProperty("wallet.processed.count"), 0), 0, 100000);
            for (int i = 0; i < keyCount; i++) {
                String key = p.getProperty("wallet.processed." + i);
                if (key != null && !key.trim().isEmpty()) s.processedKeys.add(key);
            }
            for (AlphaCoinTransaction tx : s.history) {
                if (tx.getIdempotencyKey() != null) s.processedKeys.add(tx.getIdempotencyKey());
            }
            return s;
        } catch (IOException | RuntimeException e) { return null; }
    }

    /** Reads the v1 challenge file only for the legacy wallet migration. */
    private Snapshot readLegacy(File file) {
        if (file == null || !file.isFile()) return null;
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream(file)) {
            p.load(in);
            if (parseInt(p.getProperty("version"), 0) != 1) return null;
            Snapshot s = new Snapshot();
            s.balance = Math.max(0L, parseLong(p.getProperty("wallet.balance"), 0L));
            int count = clamp(parseInt(p.getProperty("wallet.transaction.count"), 0), 0, MAX_HISTORY);
            for (int i = 0; i < count; i++) {
                String prefix = "wallet.transaction." + i + ".";
                long amount = parseLong(p.getProperty(prefix + "amount"), 0L);
                if (amount != 0L) s.history.add(new AlphaCoinTransaction(amount,
                        p.getProperty(prefix + "reason", ""),
                        parseLong(p.getProperty(prefix + "timestamp"), 0L)));
            }
            return s;
        } catch (IOException | RuntimeException e) { return null; }
    }

    private boolean writeAtomically(File file, Properties p) {
        File parent = file.getParentFile();
        File temp = new File(parent == null ? new File(".") : parent, file.getName() + ".tmp");
        try (FileOutputStream out = new FileOutputStream(temp)) { p.store(out, "AlphaCoins wallet and ledger"); }
        catch (IOException e) { temp.delete(); return false; }
        try {
            Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            return true;
        } catch (AtomicMoveNotSupportedException e) {
            try { Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING); return true; }
            catch (IOException failure) { temp.delete(); return false; }
        } catch (IOException e) { temp.delete(); return false; }
    }

    private static int parseInt(String v, int fallback) {
        try { return v == null ? fallback : Integer.parseInt(v); } catch (RuntimeException e) { return fallback; }
    }
    private static long parseLong(String v, long fallback) {
        try { return v == null ? fallback : Long.parseLong(v); } catch (RuntimeException e) { return fallback; }
    }
    private static int clamp(int v, int min, int max) { return Math.max(min, Math.min(max, v)); }

    public static final class Snapshot {
        private long balance;
        private final List<AlphaCoinTransaction> history = new ArrayList<AlphaCoinTransaction>();
        private final Set<String> processedKeys = new LinkedHashSet<String>();
        public long getBalance() { return balance; }
        public List<AlphaCoinTransaction> getHistory() { return new ArrayList<AlphaCoinTransaction>(history); }
        public Set<String> getProcessedKeys() { return new LinkedHashSet<String>(processedKeys); }
    }
}
