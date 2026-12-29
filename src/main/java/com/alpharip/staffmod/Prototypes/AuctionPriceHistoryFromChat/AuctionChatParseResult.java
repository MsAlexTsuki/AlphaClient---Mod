package com.alpharip.staffmod.auctionpricehistory;

/** Typed parser outcome. */
public final class AuctionChatParseResult {
    public enum Status { PARSED, NO_MATCH, INVALID, IGNORED }
    private final Status status; private final AuctionListing listing; private final String message;
    private AuctionChatParseResult(Status status,AuctionListing listing,String message){this.status=status;this.listing=listing;this.message=message;}
    public static AuctionChatParseResult parsed(AuctionListing l){return new AuctionChatParseResult(Status.PARSED,l,"");}
    public static AuctionChatParseResult noMatch(){return new AuctionChatParseResult(Status.NO_MATCH,null,"No configured listing pattern matched");}
    public static AuctionChatParseResult invalid(String m){return new AuctionChatParseResult(Status.INVALID,null,m);}
    public static AuctionChatParseResult ignored(String m){return new AuctionChatParseResult(Status.IGNORED,null,m);}
    public Status getStatus(){return status;} public AuctionListing getListing(){return listing;} public String getMessage(){return message;}
}
