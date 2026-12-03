package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.rules.*;
import java.util.*;

public final class WalletService {
    private final WalletRepository repository; private final WalletPolicyEngine policies;
    public WalletService(WalletRepository repository, WalletPolicyEngine policies) { if(repository==null||policies==null) throw new IllegalArgumentException(); this.repository=repository; this.policies=policies; }
    public Wallet wallet(String accountId) { return repository.getOrCreate(accountId); }
    public synchronized WalletOperationResult credit(String accountId, CoinAmount amount, String requestId, String reason) {
        return mutate(accountId, amount, requestId, reason, true, WalletTransaction.Kind.CREDIT, "credit");
    }
    public synchronized WalletOperationResult debit(String accountId, CoinAmount amount, String requestId, String reason) {
        return mutate(accountId, amount, requestId, reason, false, WalletTransaction.Kind.DEBIT, "debit");
    }
    private WalletOperationResult mutate(String accountId, CoinAmount amount, String requestId, String reason, boolean credit, WalletTransaction.Kind kind, String operation) {
        if (amount == null || amount.isZero() || requestId == null || requestId.trim().isEmpty()) return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Amount and unique request ID are required",null);
        Wallet wallet=repository.getOrCreate(accountId);
        if(wallet.hasProcessed(requestId)) return WalletOperationResult.of(WalletOperationResult.Status.DUPLICATE,"Request already processed",null);
        PolicyDecision decision=policies.evaluate(accountId,operation,amount,wallet.available());
        if(!decision.allowed()) return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,decision.reason(),null);
        CoinAmount next;
        try { next=credit?wallet.balance().plus(amount):wallet.balance().minus(amount); if(!credit && wallet.available().compareTo(amount)<0) throw new IllegalArgumentException("Insufficient available balance"); }
        catch(RuntimeException ex) { return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,ex.getMessage(),null); }
        WalletTransaction tx=new WalletTransaction(accountId,kind,amount,next,requestId,reason);
        wallet.apply(tx); wallet.markProcessed(requestId); repository.save(wallet);
        return WalletOperationResult.of(WalletOperationResult.Status.SUCCESS,"",tx);
    }
}
