package com.alpharip.staffmod.auctionpricehistory;

import java.math.BigDecimal;
/** A single accepted observation, not proof that an auction sold for this amount. */
public final class AuctionPriceRecord {
    private final String id, itemName, currency, rawMessage;
    private final BigDecimal price;
    private final long timestamp;
    public AuctionPriceRecord(String id, String itemName, BigDecimal price, String currency, long timestamp, String rawMessage) {
        if (id == null || id.trim().isEmpty() || itemName == null || itemName.trim().isEmpty() || price == null || price.signum() < 0 || currency == null || currency.trim().isEmpty() || rawMessage == null) throw new IllegalArgumentException("Invalid price record");
        this.id=id; this.itemName=itemName.trim(); this.price=price; this.currency=currency.trim(); this.timestamp=timestamp; this.rawMessage=rawMessage;
    }
    public String getId(){return id;} public String getItemName(){return itemName;} public BigDecimal getPrice(){return price;} public String getCurrency(){return currency;} public long getTimestamp(){return timestamp;} public String getRawMessage(){return rawMessage;}
}
