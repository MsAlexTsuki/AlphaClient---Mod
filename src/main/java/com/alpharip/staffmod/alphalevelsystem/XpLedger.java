package com.alpharip.staffmod.alphalevelsystem;

import java.util.List;

/** Storage boundary. A production account-backed implementation is deliberately not included. */
public interface XpLedger {
    boolean addAward(XpAward award);
    long getTotalXp(String accountId);
    List<XpAward> getAwards(String accountId);
}
