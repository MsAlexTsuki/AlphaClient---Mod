package com.alpharip.staffmod.auctionpricehistory;

import java.util.List;
/** Replaceable storage contract; this prototype supplies only process-local storage. */
public interface AuctionPriceHistoryStore {
    void add(AuctionPriceHistoryEntry entry);
    List<AuctionPriceHistoryEntry> all();
    void clear();
}
