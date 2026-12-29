package com.alpharip.staffmod.auctionpricehistory;

/** Query filters; null text/currency and zero time bounds mean no filter. */
public final class AuctionPriceQuery {
    private final String text,currency; private final long from,to;
    public AuctionPriceQuery(String text,String currency,long from,long to){if(from<0||to<0||(to>0&&from>to))throw new IllegalArgumentException("Invalid time range");this.text=text==null?"":text.trim();this.currency=currency==null?"":currency.trim();this.from=from;this.to=to;}
    public String getText(){return text;} public String getCurrency(){return currency;} public long getFrom(){return from;} public long getTo(){return to;}
}
