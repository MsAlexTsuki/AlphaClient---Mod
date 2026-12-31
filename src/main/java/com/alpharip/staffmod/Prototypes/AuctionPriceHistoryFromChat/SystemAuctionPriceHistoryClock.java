package com.alpharip.staffmod.auctionpricehistory;

public final class SystemAuctionPriceHistoryClock implements AuctionPriceHistoryClock { public long now(){return System.currentTimeMillis();} }
