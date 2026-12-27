package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ReplaySearchService {
    public List<ReplaySession> search(List<ReplaySession> sessions, ReplaySearchQuery query) {
        if (sessions == null || query == null) throw new IllegalArgumentException("sessions and query are required");
        List<ReplaySession> matches = new ArrayList<ReplaySession>();
        for (ReplaySession session : sessions) {
            if (session != null && (query.getText().isEmpty() || session.getName().toLowerCase().contains(query.getText()) || session.getId().toLowerCase().contains(query.getText()))) matches.add(session);
        }
        return Collections.unmodifiableList(matches);
    }
}
