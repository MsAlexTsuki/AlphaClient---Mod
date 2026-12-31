package com.alpharip.staffmod.prototypes.dailybestkillstreak;

/** Generates CSV text in memory and never writes a file. */
public final class KillStreakCsvExporter {
    public String export(java.util.List<DailyKillStreak> days) {
        StringBuilder out = new StringBuilder("subject_id,date,current_streak,best_streak,kills,deaths,updated_at\n");
        if (days != null) {
            for (DailyKillStreak day : days) {
                if (day == null) continue;
                out.append(quote(day.getSubjectId())).append(',')
                   .append(day.getDate()).append(',')
                   .append(day.getCurrentStreak()).append(',')
                   .append(day.getBestStreak()).append(',')
                   .append(day.getKills()).append(',')
                   .append(day.getDeaths()).append(',')
                   .append(day.getUpdatedAt()).append('\n');
            }
        }
        return out.toString();
    }

    private String quote(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
