package com.alpharip.staffmod.auctionpricehistory;

/** Local diagnostic event; it is not transmitted. */
public final class AuctionPriceHistoryEvent {
    private final AuctionPriceHistoryEventType type; private final long timestamp; private final String detail;
    public AuctionPriceHistoryEvent(AuctionPriceHistoryEventType type,long timestamp,String detail){if(type==null)throw new IllegalArgumentException("type required");this.type=type;this.timestamp=timestamp;this.detail=detail==null?"":detail;}
    public AuctionPriceHistoryEventType getType(){return type;} public long getTimestamp(){return timestamp;} public String getDetail(){return detail;}
}
