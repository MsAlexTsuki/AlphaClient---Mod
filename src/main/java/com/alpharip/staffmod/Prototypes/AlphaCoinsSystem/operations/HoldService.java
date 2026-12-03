package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.operations;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.*;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.rules.*;
import java.util.*;

public final class HoldService {
    private final WalletRepository wallets;private final WalletPolicyEngine policies;private final Map<String,FundHold> holds=new LinkedHashMap<String,FundHold>();
    public HoldService(WalletRepository wallets,WalletPolicyEngine policies){this.wallets=wallets;this.policies=policies;}
    public synchronized FundHold place(String accountId,String holdId,CoinAmount amount,String purpose){
        Wallet w=wallets.getOrCreate(accountId);if(holds.containsKey(holdId)||amount==null||amount.isZero()||w.available().compareTo(amount)<0)throw new IllegalStateException("Cannot place hold");
        PolicyDecision d=policies.evaluate(accountId,"hold",amount,w.available());if(!d.allowed())throw new IllegalStateException(d.reason());
        w.reserve(amount);FundHold h=new FundHold(holdId,accountId,amount,purpose);holds.put(holdId,h);wallets.save(w);return h;
    }
    public synchronized WalletOperationResult capture(String accountId,String holdId,String requestId){
        FundHold h=owned(accountId,holdId);if(requestId==null||requestId.trim().isEmpty())return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Request ID is required",null);Wallet w=wallets.getOrCreate(accountId);if(w.hasProcessed(requestId))return WalletOperationResult.of(WalletOperationResult.Status.DUPLICATE,"Request already processed",null);if(h.state()!=FundHold.State.OPEN)return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Hold is not open",null);
        CoinAmount next=w.balance().minus(h.amount());WalletTransaction tx=new WalletTransaction(accountId,WalletTransaction.Kind.HOLD,h.amount(),next,requestId,h.purpose());
        w.release(h.amount());w.apply(tx);w.markProcessed(requestId);h.setState(FundHold.State.CAPTURED);wallets.save(w);return WalletOperationResult.of(WalletOperationResult.Status.SUCCESS,"",tx);
    }
    public synchronized boolean release(String accountId,String holdId){FundHold h=owned(accountId,holdId);if(h.state()!=FundHold.State.OPEN)return false;Wallet w=wallets.getOrCreate(accountId);w.release(h.amount());h.setState(FundHold.State.RELEASED);wallets.save(w);return true;}
    private FundHold owned(String accountId,String id){FundHold h=holds.get(id);if(h==null||!h.accountId().equals(accountId))throw new IllegalArgumentException("Hold not found");return h;}
}
