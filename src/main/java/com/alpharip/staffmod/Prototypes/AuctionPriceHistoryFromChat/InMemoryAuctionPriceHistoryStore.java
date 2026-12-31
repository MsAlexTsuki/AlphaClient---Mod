package com.alpharip.staffmod.auctionpricehistory;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Thread-safe bounded in-memory history. */
public final class InMemoryAuctionPriceHistoryStore implements AuctionPriceHistoryStore {
    private final int capacity; private final List<AuctionPriceHistoryEntry> entries = new ArrayList<AuctionPriceHistoryEntry>();
    public InMemoryAuctionPriceHistoryStore(){this(1000);} public InMemoryAuctionPriceHistoryStore(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
    public synchronized void add(AuctionPriceHistoryEntry entry){if(entry==null)throw new IllegalArgumentException("entry required");entries.add(entry);while(entries.size()>capacity)entries.remove(0);}
    public synchronized List<AuctionPriceHistoryEntry> all(){return Collections.unmodifiableList(new ArrayList<AuctionPriceHistoryEntry>(entries));}
    public synchronized void clear(){entries.clear();}
}
