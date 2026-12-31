package com.alpharip.staffmod.auctionpricehistory;

import java.math.BigDecimal;
public final class AuctionPriceValidator {
    public boolean isValid(AuctionListing listing){return listing!=null&&listing.getItemName()!=null&&!listing.getItemName().trim().isEmpty()&&listing.getPrice()!=null&&listing.getPrice().compareTo(BigDecimal.ZERO)>=0&&listing.getCurrency()!=null&&!listing.getCurrency().trim().isEmpty();}
}
