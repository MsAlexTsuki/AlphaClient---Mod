package com.alpharip.staffmod.autosprint;
import java.util.*; public final class AutoSprintSnapshot {public final boolean enabled;public final List<AutoSprintDecision> decisions;public AutoSprintSnapshot(boolean e,List<AutoSprintDecision>d){enabled=e;decisions=Collections.unmodifiableList(new ArrayList<AutoSprintDecision>(d));}}
