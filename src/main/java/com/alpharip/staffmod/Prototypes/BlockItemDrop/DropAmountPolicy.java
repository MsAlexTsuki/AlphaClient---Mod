package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropAmountPolicy {
    public boolean isValid(DropItem item) {
        return item!=null&&item.getAmount()>0;
    }
    public boolean within(DropItem item, int min, int max) {
        return isValid(item)&&min>0&&max>=min&&item.getAmount()>=min&&item.getAmount()<=max;
    }
}
