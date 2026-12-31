package com.alpharip.staffmod.auctionpricehistory;

/** Stable plain-text formatter for local history snapshots. */
public final class AuctionPriceHistoryFormatter {
    public String format(AuctionPriceHistorySnapshot snapshot){StringBuilder b=new StringBuilder();for(AuctionPriceHistoryEntry e:snapshot.getEntries()){AuctionPriceRecord r=e.getRecord();if(b.length()>0)b.append('\n');b.append(r.getItemName()).append(" — ").append(r.getPrice().toPlainString()).append(' ').append(r.getCurrency()).append(" @ ").append(r.getTimestamp());}return b.toString();}
}
