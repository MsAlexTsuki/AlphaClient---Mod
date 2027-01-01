package com.alpharip.staffmod.cpstestwithhistory;

import java.util.List;

/** Replaceable storage contract for completed CPS test results. */
public interface CpsTestHistory {
    void add(CpsTestResult result, int maximumEntries);
    List<CpsTestResult> snapshot();
    void clear();
}
