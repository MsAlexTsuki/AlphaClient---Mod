package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.storage;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequest;
import java.util.List;

/** Replaceable storage boundary. The included implementation is process-local only. */
public interface SocialRequestStore {
    List<SocialRequest> loadAll();
    void save(SocialRequest request);
    void remove(String requestId);
    void clear();
}
