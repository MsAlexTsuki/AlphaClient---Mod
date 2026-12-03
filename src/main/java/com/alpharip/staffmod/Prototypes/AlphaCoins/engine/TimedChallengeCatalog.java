package com.alpharip.staffmod.AlphaCoins.engine;

/** Initial weekly and monthly challenge sets. Chain targets are cumulative milestones. */
public final class TimedChallengeCatalog {
    private TimedChallengeCatalog() { }

    public static void register(ChallengeEngine engine) {
        if (engine == null) throw new IllegalArgumentException("Challenge engine is required.");
        registerWeekly(engine);
        registerMonthly(engine);
    }

    private static void registerWeekly(ChallengeEngine engine) {
        chain(engine, ChallengePeriod.WEEKLY, "weekly_zombies", "Zombie Hunter",
                "ZOMBIES_KILLED", new long[]{10, 25, 40}, new long[]{15, 30, 50});
        chain(engine, ChallengePeriod.WEEKLY, "weekly_hostiles", "Hostile Hunter",
                "HOSTILE_MOBS_KILLED", new long[]{25, 60, 100}, new long[]{20, 40, 65});
        chain(engine, ChallengePeriod.WEEKLY, "weekly_blocks", "Block Breaker",
                "BLOCKS_BROKEN", new long[]{250, 600, 1000}, new long[]{15, 30, 50});
        chain(engine, ChallengePeriod.WEEKLY, "weekly_crafting", "Crafter",
                "ITEMS_CRAFTED", new long[]{15, 40, 75}, new long[]{15, 30, 50});
        chain(engine, ChallengePeriod.WEEKLY, "weekly_playtime", "Active Player",
                "PLAY_MINUTES", new long[]{120, 300, 600}, new long[]{20, 40, 70});
    }

    private static void registerMonthly(ChallengeEngine engine) {
        chain(engine, ChallengePeriod.MONTHLY, "monthly_zombies", "Zombie Hunter",
                "ZOMBIES_KILLED", new long[]{50, 125, 250}, new long[]{50, 100, 175});
        chain(engine, ChallengePeriod.MONTHLY, "monthly_hostiles", "Hostile Hunter",
                "HOSTILE_MOBS_KILLED", new long[]{150, 350, 700}, new long[]{60, 125, 225});
        chain(engine, ChallengePeriod.MONTHLY, "monthly_blocks", "Block Breaker",
                "BLOCKS_BROKEN", new long[]{1500, 4000, 8000}, new long[]{50, 110, 200});
        chain(engine, ChallengePeriod.MONTHLY, "monthly_crafting", "Crafter",
                "ITEMS_CRAFTED", new long[]{75, 200, 500}, new long[]{50, 110, 200});
        chain(engine, ChallengePeriod.MONTHLY, "monthly_playtime", "Active Player",
                "PLAY_MINUTES", new long[]{600, 1500, 3000}, new long[]{75, 150, 250});
    }

    private static void chain(ChallengeEngine engine, ChallengePeriod period, String chainId,
                              String title, String metric, long[] targets, long[] rewards) {
        if (targets.length != rewards.length) throw new IllegalArgumentException("Every tier needs a reward.");
        for (int i = 0; i < targets.length; i++) {
            int stage = i + 1;
            String id = chainId + "_tier_" + stage;
            String description = "Complete milestone " + stage + " of " + targets.length
                    + ": reach " + targets[i] + " " + metricLabel(metric) + " this "
                    + (period == ChallengePeriod.WEEKLY ? "week" : "month") + ".";
            engine.register(new ChallengeDefinition(id, chainId, stage, title, description,
                    metric, period, targets[i], rewards[i]));
        }
    }

    private static String metricLabel(String metric) {
        if ("ZOMBIES_KILLED".equals(metric)) return "zombies defeated";
        if ("HOSTILE_MOBS_KILLED".equals(metric)) return "hostile mobs defeated";
        if ("BLOCKS_BROKEN".equals(metric)) return "blocks broken";
        if ("ITEMS_CRAFTED".equals(metric)) return "items crafted";
        if ("PLAY_MINUTES".equals(metric)) return "active minutes played";
        return metric.toLowerCase(java.util.Locale.ROOT);
    }
}
