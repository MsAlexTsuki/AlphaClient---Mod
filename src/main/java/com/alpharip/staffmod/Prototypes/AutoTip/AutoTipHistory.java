package com.alpharip.staffmod.autotip;

public interface AutoTipHistory { long getLastAttemptMillis(String ruleId); void record(AutoTipExecution execution); }
