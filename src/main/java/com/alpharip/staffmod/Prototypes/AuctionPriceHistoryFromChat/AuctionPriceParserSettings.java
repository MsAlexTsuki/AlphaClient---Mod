package com.alpharip.staffmod.auctionpricehistory;

/** Server-format adapter settings. Capture groups: item, decimal price, currency token. */
public final class AuctionPriceParserSettings {
    private final String regex; private final int itemGroup, priceGroup, currencyGroup;
    public AuctionPriceParserSettings(String regex,int itemGroup,int priceGroup,int currencyGroup){if(regex==null||regex.trim().isEmpty()||itemGroup<1||priceGroup<1||currencyGroup<1)throw new IllegalArgumentException("Invalid parser settings");this.regex=regex;this.itemGroup=itemGroup;this.priceGroup=priceGroup;this.currencyGroup=currencyGroup;}
    public String getRegex(){return regex;} public int getItemGroup(){return itemGroup;} public int getPriceGroup(){return priceGroup;} public int getCurrencyGroup(){return currencyGroup;}
}
