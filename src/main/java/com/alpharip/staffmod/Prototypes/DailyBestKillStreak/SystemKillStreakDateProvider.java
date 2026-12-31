package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.time.LocalDate;
/** Default date provider using the JVM local timezone. */
public final class SystemKillStreakDateProvider implements KillStreakDateProvider {
 @Override public LocalDate currentDate(){return LocalDate.now();}
}
