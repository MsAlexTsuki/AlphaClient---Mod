package com.alpharip.staffmod.prototypes.alphadailychallenges;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Local prototype catalog. No server or remote configuration is used. */
public final class DailyChallengeCatalog {
    private final List<DailyChallenge> definitions;
    public DailyChallengeCatalog(List<DailyChallenge> definitions) {
        if (definitions == null || definitions.isEmpty()) throw new IllegalArgumentException("definitions required");
        this.definitions = Collections.unmodifiableList(new ArrayList<DailyChallenge>(definitions));
    }
    public List<DailyChallenge> all() { return definitions; }

    public static DailyChallengeCatalog createDefault() {
        List<DailyChallenge> values = new ArrayList<DailyChallenge>();
        values.add(new DailyChallenge("combat_hits", "Land 10 hits", "Land ten hits on entities.", DailyChallengeCategory.COMBAT, DailyChallengeDifficulty.EASY, 10));
        values.add(new DailyChallenge("combat_duels", "Win a duel", "Win one practice duel.", DailyChallengeCategory.COMBAT, DailyChallengeDifficulty.NORMAL, 1));
        values.add(new DailyChallenge("movement_sprint", "Travel 500 blocks", "Cover distance while moving.", DailyChallengeCategory.MOVEMENT, DailyChallengeDifficulty.NORMAL, 500));
        values.add(new DailyChallenge("movement_jumps", "Jump 100 times", "Complete one hundred jumps.", DailyChallengeCategory.MOVEMENT, DailyChallengeDifficulty.EASY, 100));
        values.add(new DailyChallenge("mining_blocks", "Mine 64 blocks", "Break sixty-four blocks.", DailyChallengeCategory.MINING, DailyChallengeDifficulty.NORMAL, 64));
        values.add(new DailyChallenge("explore_chunks", "Explore 5 areas", "Visit five different areas.", DailyChallengeCategory.EXPLORATION, DailyChallengeDifficulty.HARD, 5));
        values.add(new DailyChallenge("collect_items", "Collect 32 items", "Pick up thirty-two items.", DailyChallengeCategory.COLLECTION, DailyChallengeDifficulty.EASY, 32));
        values.add(new DailyChallenge("general_play", "Play for 20 minutes", "Spend twenty minutes in-game.", DailyChallengeCategory.GENERAL, DailyChallengeDifficulty.NORMAL, 20));
        return new DailyChallengeCatalog(values);
    }
}
