package com.alpharip.staffmod.Prototypes.SearchableItems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * SI search grammar:
 * plain text = item name or registry id, @ = mod, # = tooltip,
 * $ = OreDictionary name, % = creative tab, and | = alternative query groups.
 */
public final class SIItemSearchService {
    private static final int MAX_CACHE_ENTRIES = 24;
    private final Map<String, List<SIItemEntry>> resultCache =
            new LinkedHashMap<String, List<SIItemEntry>>(32, 0.75F, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<String, List<SIItemEntry>> eldest) {
                    return size() > MAX_CACHE_ENTRIES;
                }
            };

    public List<SIItemEntry> search(List<SIItemEntry> source, SIItemSearchQuery query,
                                    SIFavoritesStore favourites) {
        if (source == null || query == null) {
            return Collections.emptyList();
        }

        String cacheKey = query.getCategory() + "|" + query.isFavouritesOnly() + "|" + query.getText();
        List<SIItemEntry> cached = resultCache.get(cacheKey);
        if (cached != null) {
            return cached;
        }

        List<SearchGroup> groups = parseGroups(query.getText());
        List<SIItemEntry> results = new ArrayList<SIItemEntry>();
        for (SIItemEntry entry : source) {
            if (entry == null) {
                continue;
            }
            if (!"*".equals(query.getCategory()) && !query.getCategory().equals(entry.getCategory())) {
                continue;
            }
            if (query.isFavouritesOnly()
                    && (favourites == null || !favourites.contains(entry.getId(), entry.getStack()))) {
                continue;
            }
            if (matchesAnyGroup(entry, groups)) {
                results.add(entry);
            }
        }

        Collections.sort(results, (a, b) -> {
            int byName = a.getName().compareToIgnoreCase(b.getName());
            return byName != 0 ? byName : a.getId().compareToIgnoreCase(b.getId());
        });
        List<SIItemEntry> immutable = Collections.unmodifiableList(results);
        resultCache.put(cacheKey, immutable);
        return immutable;
    }

    public void clearCache() {
        resultCache.clear();
    }

    private List<SearchGroup> parseGroups(String text) {
        List<SearchGroup> groups = new ArrayList<SearchGroup>();
        String[] alternatives = text.split("\\|");
        for (String alternative : alternatives) {
            SearchGroup group = new SearchGroup();
            String trimmed = alternative.trim();
            if (!trimmed.isEmpty()) {
                for (String token : trimmed.split("\\s+")) {
                    if (token.isEmpty()) {
                        continue;
                    }
                    char prefix = token.charAt(0);
                    String value = token.length() > 1 ? token.substring(1) : "";
                    switch (prefix) {
                        case '@': add(group.modTokens, value); break;
                        case '#': add(group.tooltipTokens, value); break;
                        case '$': add(group.oreTokens, value); break;
                        case '%': add(group.tabTokens, value); break;
                        default: add(group.generalTokens, token); break;
                    }
                }
            }
            groups.add(group);
        }
        if (groups.isEmpty()) {
            groups.add(new SearchGroup());
        }
        return groups;
    }

    private void add(List<String> target, String token) {
        if (token != null && !token.trim().isEmpty()) {
            target.add(token.toLowerCase(Locale.ENGLISH));
        }
    }

    private boolean matchesAnyGroup(SIItemEntry entry, List<SearchGroup> groups) {
        for (SearchGroup group : groups) {
            if (matchesAll(entry, group)) {
                return true;
            }
        }
        return false;
    }

    private boolean matchesAll(SIItemEntry entry, SearchGroup group) {
        String general = (entry.getName() + " " + entry.getId()).toLowerCase(Locale.ENGLISH);
        String mod = (entry.getModId() + " " + entry.getModName()).toLowerCase(Locale.ENGLISH);
        if (!containsAll(general, group.generalTokens)
                || !containsAll(mod, group.modTokens)
                || !containsAll(entry.getTooltipSearch(), group.tooltipTokens)
                || !containsAll(entry.getOreDictionarySearch(), group.oreTokens)
                || !containsAll(entry.getCreativeTabsSearch(), group.tabTokens)) {
            return false;
        }
        return true;
    }

    private boolean containsAll(String haystack, List<String> tokens) {
        for (String token : tokens) {
            if (!haystack.contains(token)) {
                return false;
            }
        }
        return true;
    }

    private static final class SearchGroup {
        private final List<String> generalTokens = new ArrayList<String>();
        private final List<String> modTokens = new ArrayList<String>();
        private final List<String> tooltipTokens = new ArrayList<String>();
        private final List<String> oreTokens = new ArrayList<String>();
        private final List<String> tabTokens = new ArrayList<String>();
    }
}
