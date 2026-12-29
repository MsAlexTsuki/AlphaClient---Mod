package com.alpharip.staffmod.auctionpricehistory;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable read model for history views and reports. */
public final class AuctionPriceHistorySnapshot {
    private final List<AuctionPriceHistoryEntry> entries; private final int totalStored;
    public AuctionPriceHistorySnapshot(List<AuctionPriceHistoryEntry> entries,int totalStored){this.entries=Collections.unmodifiableList(new ArrayList<AuctionPriceHistoryEntry>(entries));this.totalStored=totalStored;}
    public List<AuctionPriceHistoryEntry> getEntries(){return entries;} public int getTotalStored(){return totalStored;}
}
