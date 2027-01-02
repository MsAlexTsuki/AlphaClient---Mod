package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Joins launcher-provided accounts to expansion metadata without owning account sessions. */
public final class AccountSwitcherCatalog {
    public List<AccountSwitcherCatalogEntry> build(List<AccountReference> accounts,
            AccountMetadataRepository metadata, AccountSwitcherExpansionSettings settings,
            AccountSwitcherSortMode sortMode, String query, boolean includeHidden) {
        List<AccountSwitcherCatalogEntry> result = new ArrayList<AccountSwitcherCatalogEntry>();
        if (accounts == null || metadata == null || settings == null) return result;
        String needle = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        for (AccountReference account : accounts) {
            if (account == null) continue;
            AccountMetadata details = metadata.get(account.getKey());
            if (details == null) details = AccountMetadata.empty(account.getKey());
            if (!includeHidden && settings.isHideHiddenAccountsByDefault() && details.isHidden()) continue;
            String searchable = (account.getSearchText() + " " + details.getAlias() + " "
                    + details.getGroup() + " " + details.getNote() + " "
                    + join(details.getTags())).toLowerCase(Locale.ROOT);
            if (!needle.isEmpty() && !searchable.contains(needle)) continue;
            result.add(new AccountSwitcherCatalogEntry(account, details));
        }
        sort(result, sortMode == null ? AccountSwitcherSortMode.PINNED_THEN_FAVORITE : sortMode);
        return result;
    }
    private String join(List<String> values) {
        StringBuilder text = new StringBuilder();
        for (String value : values) text.append(value).append(' ');
        return text.toString();
    }
    private void sort(List<AccountSwitcherCatalogEntry> entries, final AccountSwitcherSortMode mode) {
        Collections.sort(entries, new Comparator<AccountSwitcherCatalogEntry>() {
            public int compare(AccountSwitcherCatalogEntry left, AccountSwitcherCatalogEntry right) {
                AccountMetadata a = left.getMetadata(), b = right.getMetadata();
                if (mode == AccountSwitcherSortMode.PINNED_THEN_FAVORITE) {
                    int pinned = Boolean.compare(b.isPinned(), a.isPinned());
                    if (pinned != 0) return pinned;
                    int favorite = Boolean.compare(b.isFavorite(), a.isFavorite());
                    if (favorite != 0) return favorite;
                    int recent = Long.compare(b.getLastUsedAt(), a.getLastUsedAt());
                    if (recent != 0) return recent;
                } else if (mode == AccountSwitcherSortMode.RECENTLY_USED) {
                    int recent = Long.compare(b.getLastUsedAt(), a.getLastUsedAt());
                    if (recent != 0) return recent;
                } else if (mode == AccountSwitcherSortMode.MOST_USED) {
                    int used = Integer.compare(b.getSuccessfulSwitches(), a.getSuccessfulSwitches());
                    if (used != 0) return used;
                } else if (mode == AccountSwitcherSortMode.MOST_FAILED) {
                    int failed = Integer.compare(b.getFailedSwitches(), a.getFailedSwitches());
                    if (failed != 0) return failed;
                }
                return left.getDisplayName().compareToIgnoreCase(right.getDisplayName());
            }
        });
    }
}
