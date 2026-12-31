package com.alpharip.staffmod.auctionpricehistory;

/** Stored history entry with the parsed record and insertion sequence. */
public final class AuctionPriceHistoryEntry {
    private final long sequence; private final AuctionPriceRecord record;
    public AuctionPriceHistoryEntry(long sequence, AuctionPriceRecord record) { if(record==null) throw new IllegalArgumentException("record required"); this.sequence=sequence; this.record=record; }
    public long getSequence(){return sequence;} public AuctionPriceRecord getRecord(){return record;}
}
