package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.queue;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class SocialRequestSearchService {
    public List<SocialRequest> filter(List<SocialRequest> source, SocialRequestFilter filter) {
        if (source == null) return Collections.emptyList();
        List<SocialRequest> result = new ArrayList<SocialRequest>();
        String query = filter == null || filter.getText() == null ? "" : filter.getText().trim().toLowerCase(Locale.ROOT);
        for (SocialRequest request : source) {
            if (filter != null && filter.getServiceId() != null && !filter.getServiceId().equals(request.getServiceId())) continue;
            if (filter != null && filter.getStatus() != null && filter.getStatus() != request.getStatus()) continue;
            if (!query.isEmpty() && !request.getOperation().toLowerCase(Locale.ROOT).contains(query)
                    && !request.getPayload().toLowerCase(Locale.ROOT).contains(query)
                    && !request.getServiceId().toLowerCase(Locale.ROOT).contains(query)) continue;
            result.add(request);
        }
        return Collections.unmodifiableList(result);
    }
}
