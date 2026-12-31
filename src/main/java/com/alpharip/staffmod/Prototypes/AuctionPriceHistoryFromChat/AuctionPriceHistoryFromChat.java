package com.alpharip.staffmod.auctionpricehistory;

/** Compatibility facade preserving the original idea's public configuration fields. */
public final class AuctionPriceHistoryFromChat {
    public boolean enabled = true;
    public String currencyLabel = "";
    public String searchQuery = "";
    private final AuctionPriceHistoryService service;
    public AuctionPriceHistoryFromChat() {
        this(new AuctionPriceHistoryService(new InMemoryAuctionPriceHistoryStore(), new AuctionChatParser(), new SystemAuctionPriceHistoryClock()));
    }
    public AuctionPriceHistoryFromChat(AuctionPriceHistoryService service) {
        if (service == null) throw new IllegalArgumentException("service is required");
        this.service = service;
    }
    public AuctionChatParseResult acceptChatMessage(String message, long timestamp) {
        if (!enabled) return AuctionChatParseResult.ignored("Feature disabled");
        return service.accept(message, timestamp, currencyLabel);
    }
    public AuctionPriceHistorySnapshot snapshot() { return service.snapshot(searchQuery); }
    public AuctionPriceHistoryService service() { return service; }
    public void clear() { service.clear(); }
}
