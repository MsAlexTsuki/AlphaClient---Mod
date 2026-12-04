package com.alpharip.staffmod.alphalevelsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Session-local ledger for previews and tests; data is lost when the process exits. */
public final class InMemoryXpLedger implements XpLedger {
    private final Map<String, Long> totals = new HashMap<String, Long>();
    private final Map<String, List<XpAward>> awards = new HashMap<String, List<XpAward>>();
    private final Map<String, Set<String>> awardIds = new HashMap<String, Set<String>>();

    @Override
    public synchronized boolean addAward(XpAward award) {
        if (award == null) return false;
        Set<String> ids = awardIds.get(award.getAccountId());
        if (ids == null) {
            ids = new HashSet<String>();
            awardIds.put(award.getAccountId(), ids);
        }
        if (!ids.add(award.getAwardId())) return false;
        long current = getTotalXp(award.getAccountId());
        long next = current > Long.MAX_VALUE - award.getAmount() ? Long.MAX_VALUE : current + award.getAmount();
        totals.put(award.getAccountId(), Long.valueOf(next));
        List<XpAward> accountAwards = awards.get(award.getAccountId());
        if (accountAwards == null) {
            accountAwards = new ArrayList<XpAward>();
            awards.put(award.getAccountId(), accountAwards);
        }
        accountAwards.add(award);
        return true;
    }

    @Override
    public synchronized long getTotalXp(String accountId) {
        Long total = totals.get(accountId);
        return total == null ? 0L : total.longValue();
    }

    @Override
    public synchronized List<XpAward> getAwards(String accountId) {
        List<XpAward> result = awards.get(accountId);
        return result == null ? Collections.<XpAward>emptyList()
                : Collections.unmodifiableList(new ArrayList<XpAward>(result));
    }
}
