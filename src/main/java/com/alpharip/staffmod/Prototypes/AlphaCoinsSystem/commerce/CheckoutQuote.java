package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.commerce;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.CoinAmount;
import java.time.Instant;

public final class CheckoutQuote {
    private final String id,merchantId,accountId,itemId,description;private final CoinAmount price;private final Instant expiresAt;
    public CheckoutQuote(String id,String merchantId,String accountId,String itemId,String description,CoinAmount price,Instant expiresAt){
        if(blank(id)||blank(merchantId)||blank(accountId)||blank(itemId)||price==null||price.isZero()||expiresAt==null)throw new IllegalArgumentException("Invalid quote");
        this.id=id;this.merchantId=merchantId;this.accountId=accountId;this.itemId=itemId;this.description=description==null?"":description;this.price=price;this.expiresAt=expiresAt;
    }
    private static boolean blank(String s){return s==null||s.trim().isEmpty();}
    public String id(){return id;}public String merchantId(){return merchantId;}public String accountId(){return accountId;}public String itemId(){return itemId;}public String description(){return description;}public CoinAmount price(){return price;}public Instant expiresAt(){return expiresAt;}
    public boolean expired(){return !Instant.now().isBefore(expiresAt);}
}
