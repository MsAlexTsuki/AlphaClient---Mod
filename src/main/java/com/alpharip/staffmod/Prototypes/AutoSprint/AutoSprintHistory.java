package com.alpharip.staffmod.autosprint;
import java.util.List; public interface AutoSprintHistory {void add(AutoSprintDecision d);List<AutoSprintDecision> snapshot();void clear();}
