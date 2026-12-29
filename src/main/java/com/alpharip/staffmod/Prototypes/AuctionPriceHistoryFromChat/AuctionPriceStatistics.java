package com.alpharip.staffmod.auctionpricehistory;

import java.math.BigDecimal;
/** Descriptive statistics for one item/currency group. */
public final class AuctionPriceStatistics {
    private final int count; private final BigDecimal minimum,maximum,average;
    public AuctionPriceStatistics(int count,BigDecimal minimum,BigDecimal maximum,BigDecimal average){this.count=count;this.minimum=minimum;this.maximum=maximum;this.average=average;}
    public int getCount(){return count;} public BigDecimal getMinimum(){return minimum;} public BigDecimal getMaximum(){return maximum;} public BigDecimal getAverage(){return average;}
}
