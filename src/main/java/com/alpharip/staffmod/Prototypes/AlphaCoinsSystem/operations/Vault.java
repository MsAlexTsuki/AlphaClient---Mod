package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.operations;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.CoinAmount;

public final class Vault {
    private final String id, ownerId, label; private CoinAmount balance;
    public Vault(String id,String ownerId,String label,CoinAmount balance) {
        if(blank(id)||blank(ownerId)||blank(label)||balance==null) throw new IllegalArgumentException("Invalid vault");
        this.id=id;this.ownerId=ownerId;this.label=label;this.balance=balance;
    }
    private static boolean blank(String s){return s==null||s.trim().isEmpty();}
    public String id(){return id;} public String ownerId(){return ownerId;} public String label(){return label;} public CoinAmount balance(){return balance;}
    void setBalance(CoinAmount value){if(value==null)throw new IllegalArgumentException("balance");balance=value;}
}
