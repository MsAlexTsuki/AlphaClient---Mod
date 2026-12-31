package com.alpharip.staffmod.auctionpricehistory;

import java.math.BigDecimal;
/** Parsed listing data; item and currency remain server-provided text. */
public final class AuctionListing {
    private final String itemName, currency;
    private final BigDecimal price;
    public AuctionListing(String itemName, BigDecimal price, String currency) {
        if (itemName == null || itemName.trim().isEmpty() || price == null || price.signum() < 0 || currency == null || currency.trim().isEmpty()) throw new IllegalArgumentException("Invalid listing");
        this.itemName = itemName.trim(); this.price = price; this.currency = currency.trim();
    }
    public String getItemName() { return itemName; }
    public BigDecimal getPrice() { return price; }
    public String getCurrency() { return currency; }
}
