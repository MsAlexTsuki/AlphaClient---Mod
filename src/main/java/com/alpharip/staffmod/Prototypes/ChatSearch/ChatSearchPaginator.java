package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ChatSearchPaginator {
    public List<ChatSearchMatch> page(List<ChatSearchMatch> matches, int page, int pageSize) {
        if (matches == null || page < 0 || pageSize < 1) throw new IllegalArgumentException("invalid page request");
        long startLong = (long) page * (long) pageSize;
        if (startLong >= matches.size()) return Collections.emptyList();
        int start = (int) startLong;
        int end = Math.min(matches.size(), start + pageSize);
        return Collections.unmodifiableList(new ArrayList<ChatSearchMatch>(matches.subList(start, end)));
    }
}