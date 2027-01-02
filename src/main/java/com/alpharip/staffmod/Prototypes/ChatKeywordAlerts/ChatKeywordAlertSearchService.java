package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Searches a supplied alert-history snapshot without mutating its repository. */
public final class ChatKeywordAlertSearchService {
    public List<ChatKeywordAlert> search(List<ChatKeywordAlert> alerts, ChatKeywordAlertQuery query) {
        if (alerts == null || query == null) return Collections.emptyList();
        List<ChatKeywordAlert> matches = new ArrayList<ChatKeywordAlert>();
        String needle = query.getText();
        if (!query.isCaseSensitive()) needle = needle.toLowerCase(Locale.ROOT);
        for (int i = alerts.size() - 1; i >= 0 && matches.size() < query.getLimit(); i--) {
            ChatKeywordAlert alert = alerts.get(i);
            if (alert.getTimestamp() < query.getFromTimestamp()
                    || alert.getTimestamp() > query.getToTimestamp()) continue;
            if (!query.getRuleId().isEmpty() && !query.getRuleId().equals(alert.getRuleId())) continue;
            String content = alert.getMessage() + " " + alert.getSender() + " " + alert.getKeyword();
            if (!query.isCaseSensitive()) content = content.toLowerCase(Locale.ROOT);
            if (needle.isEmpty() || content.contains(needle)) matches.add(alert);
        }
        return Collections.unmodifiableList(matches);
    }
}