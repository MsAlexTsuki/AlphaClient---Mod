package com.alpharip.staffmod.prototypes.bountyboard;
/** Structured parser outcome and optional extracted values. */
public final class BountyParseResult {
 private final String status,patternId,player,source,message;private final BountyAmount amount;
 private BountyParseResult(String s,String id,String p,BountyAmount a,String source,String m){status=s;patternId=id;player=p;amount=a;this.source=source;message=m;}
 public static BountyParseResult matched(String id,String p,BountyAmount a,String source){return new BountyParseResult("MATCHED",id,p,a,source,"Bounty detected.");}
 public static BountyParseResult of(String s,String m){return new BountyParseResult(s,"","",null,"",m);}
 public String getStatus(){return status;}public String getPatternId(){return patternId;}public String getPlayer(){return player;}public BountyAmount getAmount(){return amount;}public String getSource(){return source;}public String getMessage(){return message;}public boolean isMatched(){return "MATCHED".equals(status);}
}