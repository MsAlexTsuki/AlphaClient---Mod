package com.alpharip.staffmod.Prototypes.BanManager;

import java.util.List;
/** Replaceable storage boundary. The included implementation is process-local only. */
public interface BanRepository {
    BanRecord find(String id);
    void save(BanRecord record);
    List<BanRecord> snapshot();
    void clear();
}
