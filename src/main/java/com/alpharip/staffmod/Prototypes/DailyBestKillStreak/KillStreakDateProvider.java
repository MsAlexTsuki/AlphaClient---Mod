package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.time.LocalDate;
/** Injectable date boundary for server-reset/timezone adapters. */
public interface KillStreakDateProvider { LocalDate currentDate(); }
