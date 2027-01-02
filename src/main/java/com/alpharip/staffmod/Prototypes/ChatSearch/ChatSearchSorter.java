package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class ChatSearchSorter {
    public List<ChatSearchMatch> sort(List<ChatSearchMatch> matches, final ChatSearchSortOrder order) {
        List<ChatSearchMatch> sorted = new ArrayList<ChatSearchMatch>(matches);
        Collections.sort(sorted, new Comparator<ChatSearchMatch>() {
            public int compare(ChatSearchMatch a, ChatSearchMatch b) {
                if (order == ChatSearchSortOrder.RELEVANCE) {
                    int score = Integer.compare(b.getScore(), a.getScore());
                    if (score != 0) return score;
                }
                int time = Long.compare(a.getEntry().getTimestamp(), b.getEntry().getTimestamp());
                if (order == ChatSearchSortOrder.NEWEST) time = -time;
                if (time != 0) return time;
                return Long.compare(a.getEntry().getId(), b.getEntry().getId());
            }
        });
        return Collections.unmodifiableList(sorted);
    }
}