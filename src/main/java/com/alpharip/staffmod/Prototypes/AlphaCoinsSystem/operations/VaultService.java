package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.operations;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.*;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.rules.*;
import java.util.*;

public final class VaultService {
    private final WalletRepository wallets; private final WalletPolicyEngine policies;
    private final Map<String,Vault> vaults=new LinkedHashMap<String,Vault>();
    public VaultService(WalletRepository wallets,WalletPolicyEngine policies){this.wallets=wallets;this.policies=policies;}
    public synchronized Vault create(String accountId,String vaultId,String label){
        if(vaults.containsKey(vaultId))throw new IllegalArgumentException("Vault ID already exists");
        Vault vault=new Vault(vaultId,accountId,label,CoinAmount.ZERO);vaults.put(vaultId,vault);return vault;
    }
    public synchronized WalletOperationResult deposit(String accountId,String vaultId,CoinAmount amount,String requestId){
        Vault v=owned(accountId,vaultId); Wallet w=wallets.getOrCreate(accountId);
        if(amount==null||amount.isZero()||requestId==null||requestId.trim().isEmpty())return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Amount and request ID are required",null);
        if(w.hasProcessed(requestId))return WalletOperationResult.of(WalletOperationResult.Status.DUPLICATE,"Request already processed",null);
        if(w.available().compareTo(amount)<0)return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Insufficient available balance",null);
        PolicyDecision d=policies.evaluate(accountId,"vault-deposit",amount,w.available());if(!d.allowed())return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,d.reason(),null);
        if(w.hasProcessed(requestId))return WalletOperationResult.of(WalletOperationResult.Status.DUPLICATE,"Request already processed",null);
        CoinAmount next=w.balance().minus(amount);WalletTransaction tx=new WalletTransaction(accountId,WalletTransaction.Kind.VAULT_DEPOSIT,amount,next,requestId,"Deposit to "+v.label());
        w.apply(tx);w.markProcessed(requestId);v.setBalance(v.balance().plus(amount));wallets.save(w);return WalletOperationResult.of(WalletOperationResult.Status.SUCCESS,"",tx);
    }
    public synchronized WalletOperationResult withdraw(String accountId,String vaultId,CoinAmount amount,String requestId){
        Vault v=owned(accountId,vaultId);if(amount==null||amount.isZero()||requestId==null||requestId.trim().isEmpty())return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Amount and request ID are required",null);if(v.balance().compareTo(amount)<0)return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,"Insufficient vault balance",null);
        Wallet w=wallets.getOrCreate(accountId);if(w.hasProcessed(requestId))return WalletOperationResult.of(WalletOperationResult.Status.DUPLICATE,"Request already processed",null);
        PolicyDecision d=policies.evaluate(accountId,"vault-withdraw",amount,w.available());if(!d.allowed())return WalletOperationResult.of(WalletOperationResult.Status.REJECTED,d.reason(),null);
        CoinAmount next=w.balance().plus(amount);WalletTransaction tx=new WalletTransaction(accountId,WalletTransaction.Kind.VAULT_WITHDRAWAL,amount,next,requestId,"Withdraw from "+v.label());
        w.apply(tx);w.markProcessed(requestId);v.setBalance(v.balance().minus(amount));wallets.save(w);return WalletOperationResult.of(WalletOperationResult.Status.SUCCESS,"",tx);
    }
    public synchronized Collection<Vault> forAccount(String accountId){List<Vault> out=new ArrayList<Vault>();for(Vault v:vaults.values())if(v.ownerId().equals(accountId))out.add(v);return Collections.unmodifiableList(out);}
    private Vault owned(String accountId,String id){Vault v=vaults.get(id);if(v==null||!v.ownerId().equals(accountId))throw new IllegalArgumentException("Vault not found");return v;}
}
