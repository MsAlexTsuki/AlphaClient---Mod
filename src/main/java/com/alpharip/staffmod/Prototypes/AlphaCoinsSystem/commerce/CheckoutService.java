package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.commerce;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.*;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.rules.*;

public final class CheckoutService {
    private final WalletRepository wallets;private final WalletPolicyEngine policies;
    public CheckoutService(WalletRepository wallets,WalletPolicyEngine policies){this.wallets=wallets;this.policies=policies;}
    public synchronized WalletOperationResult purchase(CheckoutQuote quote,Merchant merchant){
        if(quote==null||merchant==null||!merchant.id().equals(quote.merchantId())||quote.expired())return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Invalid, expired, or mismatched quote",null);
        Wallet wallet=wallets.getOrCreate(quote.accountId());if(wallet.hasProcessed(quote.id()))return WalletOperationResult.of(WalletOperationResult.Status.DUPLICATE,"Quote already processed",null);
        if(wallet.available().compareTo(quote.price())<0)return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Insufficient available balance",null);
        PolicyDecision d=policies.evaluate(quote.accountId(),"checkout",quote.price(),wallet.available());if(!d.allowed())return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,d.reason(),null);
        // Delivery is attempted before debit; the merchant must make quote delivery idempotent.
        if(!merchant.deliver(quote))return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Merchant delivery failed",null);
        CoinAmount next=wallet.balance().minus(quote.price());
        WalletTransaction tx=new WalletTransaction(quote.accountId(),WalletTransaction.Kind.CHECKOUT,quote.price(),next,quote.id(),quote.description());
        wallet.apply(tx);wallet.markProcessed(quote.id());wallets.save(wallet);return WalletOperationResult.of(WalletOperationResult.Status.SUCCESS,"",tx);
    }
}
