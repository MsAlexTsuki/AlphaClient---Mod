package com.alpharip.staffmod.AlphaCoins.engine;

import com.alpharip.staffmod.AlphaCoins.CORE.AlphaCoinsCore;
import com.alpharip.staffmod.AlphaCoins.AlphaCoinsDailyChallenges.DailyChallengeCatalog;
import com.alpharip.staffmod.AlphaCoins.AlphaCoinsDailyChallenges.DailyChallengeDefinition;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

/**
 * Period-aware challenge coordinator. Tiers in one chain share cumulative progress;
 * claiming a tier unlocks the next tier without resetting the metric counter.
 */
public final class ChallengeEngine {
    private final File directory;
    private final ChallengePeriodClock clock = new ChallengePeriodClock();
    private final AlphaCoinsCore coins = AlphaCoinsCore.getInstance();
    private final LeaderboardService leaderboards;
    private final Map<String, ChallengeDefinition> definitions = new LinkedHashMap<String, ChallengeDefinition>();
    private final Map<String, ChallengeProgress> active = new LinkedHashMap<String, ChallengeProgress>();
    private String profileId;
    private boolean loaded;
    private boolean lastSaveSuccessful = true;

    public ChallengeEngine(File configDirectory) {
        if (configDirectory == null) throw new IllegalArgumentException("Config directory is required.");
        this.directory = new File(configDirectory, "alphacoins/challenges");
        this.leaderboards = new LeaderboardService(configDirectory);
    }

    public synchronized void register(ChallengeDefinition definition) {
        if (definition == null) throw new IllegalArgumentException("Challenge definition is required.");
        String key = key(definition.getPeriod(), definition.getId());
        if (definitions.containsKey(key)) throw new IllegalArgumentException("Duplicate challenge: " + key);
        for (ChallengeDefinition existing : definitions.values()) {
            if (existing.getPeriod() == definition.getPeriod()
                    && existing.getChainId().equals(definition.getChainId())) {
                if (existing.getStage() == definition.getStage()) {
                    throw new IllegalArgumentException("Duplicate challenge chain stage: " + definition.getChainId());
                }
                if (!existing.getMetric().equals(definition.getMetric())) {
                    throw new IllegalArgumentException("All tiers in a chain must use the same metric.");
                }
                if (existing.getStage() < definition.getStage()
                        && existing.getTarget() >= definition.getTarget()
                        || existing.getStage() > definition.getStage()
                        && existing.getTarget() <= definition.getTarget()) {
                    throw new IllegalArgumentException("Challenge chain targets must increase by stage.");
                }
            }
        }
        definitions.put(key, definition);
        if (loaded) reloadPeriod(definition.getPeriod(), ZonedDateTime.now(ChallengePeriodClock.ZONE));
    }

    public synchronized boolean activateProfile(String id) {
        if (id == null || id.trim().isEmpty()) return false;
        if (loaded) {
            save();
            if (!lastSaveSuccessful) return false;
        }
        profileId = id.trim();
        leaderboards.activateProfile(profileId);
        loaded = true;
        active.clear();
        ZonedDateTime now = ZonedDateTime.now(ChallengePeriodClock.ZONE);
        refreshDailyDefinitions(now);
        for (ChallengePeriod period : new ChallengePeriod[]{ChallengePeriod.DAILY, ChallengePeriod.WEEKLY, ChallengePeriod.MONTHLY}) {
            reloadPeriod(period, now);
        }
        return lastSaveSuccessful;
    }

    public synchronized boolean record(String metric, long amount, ZonedDateTime now) {
        if (!loaded || metric == null || metric.trim().isEmpty() || amount <= 0L || now == null) return false;
        refreshPeriods(now);
        String normalized = metric.trim().toUpperCase(Locale.ROOT);
        Map<String, ChallengeProgress> currentTiers = new LinkedHashMap<String, ChallengeProgress>();
        for (ChallengeProgress progress : active.values()) {
            ChallengeDefinition definition = progress.getDefinition();
            if (!definition.getMetric().equals(normalized) || progress.isClaimed()) continue;
            String chainKey = definition.getPeriod().name() + ":" + definition.getChainId();
            ChallengeProgress previous = currentTiers.get(chainKey);
            if (previous == null || definition.getStage() < previous.getDefinition().getStage()) {
                currentTiers.put(chainKey, progress);
            }
        }
        boolean changed = false;
        for (ChallengeProgress progress : currentTiers.values()) {
            changed |= progress.add(amount) > 0L;
        }
        if (changed) lastSaveSuccessful = saveAll();
        return changed && lastSaveSuccessful;
    }

    public synchronized boolean claim(ChallengePeriod period, String challengeId) {
        if (!loaded || period == null || challengeId == null) return false;
        refreshPeriods(ZonedDateTime.now(ChallengePeriodClock.ZONE));
        ChallengeProgress progress = active.get(key(period, challengeId));
        if (progress == null || !progress.isComplete() || progress.isClaimed()) return false;

        String transactionKey = "challenge:" + profileId + ":" + period.name() + ":"
                + progress.getPeriodKey() + ":" + progress.getDefinition().getId();
        if (!coins.getService().addCoins(progress.getDefinition().getReward(),
                "Challenge reward: " + progress.getDefinition().getTitle(), transactionKey)) return false;
        if (!leaderboards.record(period, progress.getPeriodKey(), progress.getDefinition().getReward(), transactionKey)) return false;
        if (!leaderboards.record(ChallengePeriod.LIFETIME, "lifetime", progress.getDefinition().getReward(), transactionKey + ":lifetime")) return false;

        ChallengeProgress next = findNextTier(progress);
        long carryOver = progress.getProgress();
        progress.markClaimed();
        if (next != null) next.restore(carryOver, false);
        lastSaveSuccessful = saveAll();
        if (!lastSaveSuccessful) {
            progress.restore(carryOver, false);
            if (next != null) next.restore(0L, false);
            return false;
        }
        return true;
    }

    public synchronized List<ChallengeProgress> getChallenges(ChallengePeriod period) {
        if (!loaded || period == null || period == ChallengePeriod.LIFETIME) return Collections.emptyList();
        refreshPeriods(ZonedDateTime.now(ChallengePeriodClock.ZONE));
        Map<String, List<ChallengeProgress>> chains = new LinkedHashMap<String, List<ChallengeProgress>>();
        for (ChallengeProgress progress : active.values()) {
            if (progress.getDefinition().getPeriod() != period) continue;
            String chainId = progress.getDefinition().getChainId();
            List<ChallengeProgress> tiers = chains.get(chainId);
            if (tiers == null) {
                tiers = new ArrayList<ChallengeProgress>();
                chains.put(chainId, tiers);
            }
            tiers.add(progress);
        }
        List<ChallengeProgress> result = new ArrayList<ChallengeProgress>();
        for (List<ChallengeProgress> tiers : chains.values()) {
            Collections.sort(tiers, new Comparator<ChallengeProgress>() {
                public int compare(ChallengeProgress a, ChallengeProgress b) {
                    return Integer.compare(a.getDefinition().getStage(), b.getDefinition().getStage());
                }
            });
            ChallengeProgress visible = tiers.get(tiers.size() - 1);
            for (ChallengeProgress tier : tiers) {
                if (!tier.isClaimed()) { visible = tier; break; }
            }
            result.add(visible);
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized boolean isLoaded() { return loaded; }
    public synchronized boolean wasLastSaveSuccessful() { return lastSaveSuccessful; }
    public synchronized void save() {
        if (loaded) {
            refreshPeriods(ZonedDateTime.now(ChallengePeriodClock.ZONE));
            lastSaveSuccessful = saveAll();
        }
    }

    private ChallengeProgress findNextTier(ChallengeProgress current) {
        ChallengeDefinition definition = current.getDefinition();
        for (ChallengeProgress candidate : active.values()) {
            ChallengeDefinition next = candidate.getDefinition();
            if (next.getPeriod() == definition.getPeriod()
                    && next.getChainId().equals(definition.getChainId())
                    && next.getStage() == definition.getStage() + 1) return candidate;
        }
        return null;
    }

    private void refreshPeriods(ZonedDateTime now) {
        for (ChallengePeriod period : new ChallengePeriod[]{ChallengePeriod.DAILY, ChallengePeriod.WEEKLY, ChallengePeriod.MONTHLY}) {
            String expected = clock.key(period, now);
            boolean stale = false;
            for (ChallengeProgress progress : active.values()) {
                if (progress.getDefinition().getPeriod() == period && !expected.equals(progress.getPeriodKey())) {
                    stale = true; break;
                }
            }
            if (stale) {
                if (period == ChallengePeriod.DAILY) refreshDailyDefinitions(now);
                reloadPeriod(period, now);
            }
        }
    }

    private void reloadPeriod(ChallengePeriod period, ZonedDateTime now) {
        String periodKey = clock.key(period, now);
        Map<String, ChallengeProgress> replacements = new LinkedHashMap<String, ChallengeProgress>();
        for (ChallengeDefinition definition : definitions.values()) {
            if (definition.getPeriod() != period) continue;
            ChallengeProgress progress = new ChallengeProgress(definition, periodKey);
            readProgress(period, periodKey, definition, progress);
            replacements.put(key(period, definition.getId()), progress);
        }
        for (ChallengeProgress current : replacements.values()) {
            ChallengeDefinition definition = current.getDefinition();
            if (definition.getStage() <= 1 || current.getProgress() > 0L || current.isClaimed()) continue;
            for (ChallengeProgress previous : replacements.values()) {
                ChallengeDefinition previousDefinition = previous.getDefinition();
                if (previousDefinition.getChainId().equals(definition.getChainId())
                        && previousDefinition.getStage() == definition.getStage() - 1
                        && previous.isClaimed()) {
                    current.restore(previous.getProgress(), false);
                    break;
                }
            }
        }
        for (String old : new ArrayList<String>(active.keySet())) {
            ChallengeProgress progress = active.get(old);
            if (progress.getDefinition().getPeriod() == period) active.remove(old);
        }
        active.putAll(replacements);
        lastSaveSuccessful = savePeriod(period, periodKey);
    }

    private void refreshDailyDefinitions(ZonedDateTime now) {
        List<String> oldKeys = new ArrayList<String>();
        for (Map.Entry<String, ChallengeDefinition> entry : definitions.entrySet()) {
            if (entry.getValue().getPeriod() == ChallengePeriod.DAILY) oldKeys.add(entry.getKey());
        }
        for (String oldKey : oldKeys) definitions.remove(oldKey);
        java.time.LocalDate date = now.withZoneSameInstant(ChallengePeriodClock.ZONE).toLocalDate();
        for (DailyChallengeDefinition legacy : DailyChallengeCatalog.forDate(date)) {
            ChallengeDefinition definition = new ChallengeDefinition(legacy.getId(),
                    legacy.getTitle(), legacy.getDescription(), legacy.getMetric().name(),
                    ChallengePeriod.DAILY, legacy.getTarget(), legacy.getReward());
            definitions.put(key(ChallengePeriod.DAILY, definition.getId()), definition);
        }
    }

    private void readProgress(ChallengePeriod period, String periodKey,
                              ChallengeDefinition definition, ChallengeProgress progress) {
        File file = periodFile(period, periodKey);
        if (!file.isFile()) return;
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream(file)) {
            p.load(in);
            String prefix = definition.getId() + ".";
            progress.restore(parseLong(p.getProperty(prefix + "progress"), 0L),
                    Boolean.parseBoolean(p.getProperty(prefix + "claimed", "false")));
        } catch (IOException ignored) { lastSaveSuccessful = false; }
    }

    private boolean saveAll() {
        boolean success = true;
        for (ChallengePeriod period : new ChallengePeriod[]{ChallengePeriod.DAILY, ChallengePeriod.WEEKLY, ChallengePeriod.MONTHLY}) {
            String periodKey = clock.key(period, ZonedDateTime.now(ChallengePeriodClock.ZONE));
            if (!savePeriod(period, periodKey)) success = false;
        }
        return success;
    }

    private boolean savePeriod(ChallengePeriod period, String periodKey) {
        File file = periodFile(period, periodKey);
        File parent = file.getParentFile();
        if (!parent.exists() && !parent.mkdirs() && !parent.isDirectory()) return false;
        Properties p = new Properties();
        p.setProperty("version", "2");
        p.setProperty("period", period.name());
        p.setProperty("period.key", periodKey);
        p.setProperty("profile", profileId);
        for (ChallengeProgress progress : active.values()) {
            if (progress.getDefinition().getPeriod() != period) continue;
            String prefix = progress.getDefinition().getId() + ".";
            p.setProperty(prefix + "progress", String.valueOf(progress.getProgress()));
            p.setProperty(prefix + "claimed", String.valueOf(progress.isClaimed()));
        }
        File temp = new File(parent, file.getName() + ".tmp");
        try (FileOutputStream out = new FileOutputStream(temp)) {
            p.store(out, "AlphaCoins period challenge state");
        } catch (IOException e) { temp.delete(); return false; }
        try {
            Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            return true;
        } catch (AtomicMoveNotSupportedException e) {
            try { Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING); return true; }
            catch (IOException failure) { temp.delete(); return false; }
        } catch (IOException e) { temp.delete(); return false; }
    }

    private File periodFile(ChallengePeriod period, String periodKey) {
        return new File(new File(directory, safe(profileId)), period.name().toLowerCase(Locale.ROOT)
                + "-" + periodKey.replace(':', '-') + ".properties");
    }

    private static String key(ChallengePeriod period, String id) {
        return period.name() + ":" + id.toLowerCase(Locale.ROOT);
    }
    private static String safe(String value) { return value.replaceAll("[^A-Za-z0-9._-]", "_"); }
    private static long parseLong(String value, long fallback) {
        try { return value == null ? fallback : Long.parseLong(value); }
        catch (RuntimeException e) { return fallback; }
    }
}
