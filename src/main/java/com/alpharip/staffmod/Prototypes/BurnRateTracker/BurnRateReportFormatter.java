package com.alpharip.staffmod.Prototypes.BurnRateTracker;
import java.util.Locale;
/** Locale-stable plain-text summaries for debug/chat/HUD adapters. */
public final class BurnRateReportFormatter {
    public String formatLife(BurnRateLifeSnapshot life) {
        if(life==null) throw new IllegalArgumentException("Life required");
        return String.format(Locale.ROOT,"Life %d | Gaps: %d | Potions: %d | Pearls: %d | Kills: %d | Items/Kill: %.2f",
                life.getLifeNumber(),life.getGaps(),life.getPotions(),life.getPearls(),life.getKills(),life.getItemsPerKill());
    }
    public String formatSession(BurnRateSessionSummary session) {
        if(session==null) throw new IllegalArgumentException("Session required");
        return String.format(Locale.ROOT,"Session | Gaps: %d | Potions: %d | Pearls: %d | Kills: %d | Items/Kill: %.2f",
                session.getGaps(),session.getPotions(),session.getPearls(),session.getKills(),session.getItemsPerKill());
    }
}
