package com.alpharip.staffmod.Prototypes.DailyMissions;
import java.time.LocalDate;
public final class SystemMissionDayProvider implements MissionDayProvider { public String currentDayKey(){return LocalDate.now().toString();} }