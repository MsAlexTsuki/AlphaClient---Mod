package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.operations;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.CoinAmount;
import java.time.Instant;

public final class FundHold {
    public enum State { OPEN, CAPTURED, RELEASED }
    private final String id,accountId,purpose;private final CoinAmount amount;private final Instant createdAt;private State state;
    public FundHold(String id,String accountId,CoinAmount amount,String purpose){if(id==null||accountId==null||amount==null||amount.isZero())throw new IllegalArgumentException();this.id=id;this.accountId=accountId;this.amount=amount;this.purpose=purpose==null?"":purpose;this.createdAt=Instant.now();this.state=State.OPEN;}
    public String id(){return id;}public String accountId(){return accountId;}public CoinAmount amount(){return amount;}public String purpose(){return purpose;}public Instant createdAt(){return createdAt;}public State state(){return state;}
    void setState(State value){state=value;}
}
