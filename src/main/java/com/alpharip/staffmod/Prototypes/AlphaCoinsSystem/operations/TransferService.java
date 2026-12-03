package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.operations;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.*;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.rules.*;

public final class TransferService {
    private final WalletRepository wallets;private final WalletPolicyEngine policies;
    public TransferService(WalletRepository wallets,WalletPolicyEngine policies){this.wallets=wallets;this.policies=policies;}
    public synchronized WalletOperationResult transfer(String from,String to,CoinAmount amount,String transferId){
        if(from==null||to==null||from.equals(to)||amount==null||amount.isZero()||transferId==null||transferId.trim().isEmpty())return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Invalid transfer",null);
        Wallet source=wallets.getOrCreate(from),target=wallets.getOrCreate(to);
        if(source.hasProcessed(transferId)||target.hasProcessed(transferId))return WalletOperationResult.of(WalletOperationResult.Status.DUPLICATE,"Transfer already processed",null);
        if(source.available().compareTo(amount)<0)return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Insufficient available balance",null);
        PolicyDecision d=policies.evaluate(from,"transfer-out",amount,source.available());if(!d.allowed())return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,d.reason(),null);
        CoinAmount sourceBalance=source.balance().minus(amount),targetBalance=target.balance().plus(amount);
        WalletTransaction out=new WalletTransaction(from,WalletTransaction.Kind.TRANSFER_OUT,amount,sourceBalance,transferId,"Transfer to "+to);
        WalletTransaction in=new WalletTransaction(to,WalletTransaction.Kind.TRANSFER_IN,amount,targetBalance,transferId,"Transfer from "+from);
        source.apply(out);target.apply(in);source.markProcessed(transferId);target.markProcessed(transferId);wallets.save(source);wallets.save(target);
        return WalletOperationResult.of(WalletOperationResult.Status.SUCCESS,"",out);
    }
}
