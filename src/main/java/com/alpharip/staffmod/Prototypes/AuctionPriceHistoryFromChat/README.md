# Auction Price History from Chat

## Purpose
This prototype expands the original three-field foundation into a local model for extracting auction listing observations from chat messages and reviewing their price history.

## Preserved source fields
- `enabled`: controls whether the facade accepts messages.
- `currencyLabel`: optional currency override stored with parsed observations.
- `searchQuery`: default item-name filter used by `snapshot()`.

## Java files
- **AuctionPriceHistoryFromChat.java** — Compatibility facade preserving the three original public fields and exposing message intake, snapshots, service access and clear.
- **AuctionChatMessage.java** — Immutable chat text and timestamp input model for a future client adapter.
- **AuctionListing.java** — Validated parsed listing with item name, decimal price and currency text.
- **AuctionPriceRecord.java** — Immutable recorded observation, including generated ID, timestamp and original chat line; it does not assert that a sale completed.
- **AuctionPriceHistoryEntry.java** — Wraps a price record with its local insertion sequence.
- **AuctionPriceHistoryStore.java** — Replaceable storage contract for adding, listing and clearing entries.
- **InMemoryAuctionPriceHistoryStore.java** — Thread-safe, bounded process-local store; default capacity is 1,000 observations.
- **AuctionPriceParserSettings.java** — Caller-supplied regular expression and capture-group indexes for item, price and currency.
- **AuctionChatParseResult.java** — Typed PARSED, NO_MATCH, INVALID and IGNORED parser outcomes.
- **AuctionChatParser.java** — Parses only the explicitly configured pattern and converts the price to BigDecimal; no server format is assumed.
- **AuctionPriceQuery.java** — Item text, currency and inclusive timestamp-range filters.
- **AuctionPriceStatistics.java** — Count, minimum, maximum and arithmetic mean for a single currency group.
- **AuctionPriceTrend.java** — Coarse first-to-last direction labels, including insufficient data.
- **AuctionPriceValidator.java** — Validates parsed listing fields and non-negative price values.
- **AuctionPriceHistorySnapshot.java** — Immutable query result and total stored-entry count.
- **AuctionPriceHistoryEventType.java** — Local event categories for accepted records, ignored messages and clear operations.
- **AuctionPriceHistoryEvent.java** — Timestamped local diagnostic event data.
- **AuctionPriceHistoryClock.java** — Injectable time-source contract.
- **SystemAuctionPriceHistoryClock.java** — System-clock implementation for local event timestamps.
- **AuctionPriceHistoryFormatter.java** — Plain-text formatting of a history snapshot.
- **AuctionPriceHistoryService.java** — Coordinates parser configuration, intake, validation, storage, filtering, single-currency statistics, trend and bounded diagnostics.

## Data flow
1. A future host adapter supplies a chat line and timestamp to the facade.
2. A caller configures a regular expression. Capture groups identify the item name, decimal price and currency token.
3. The parser returns a typed result. Invalid or unmatched lines are not stored.
4. Accepted observations are validated and added to the bounded in-memory store.
5. Callers query by item text, currency and time range, then request statistics or a first-to-last trend.

## Explicit boundaries and assumptions
- The original source did not define auction chat syntax, currency formats, sold-vs-listed semantics, or a target server. The prototype therefore does not hard-code any server-specific pattern. A host must provide and verify the regex and capture-group indexes.
- Each record is an observed chat listing, not confirmation of a completed sale or a market price.
- `currencyLabel` acts as an optional override for the currency token captured from chat. Statistics and trend calculations use the first matching currency group; callers should supply a currency filter when multiple currencies exist.
- Decimal values use `BigDecimal`; the configured pattern is responsible for matching the intended decimal notation.
- The history store is process-local, bounded to 1,000 entries by default, and is lost when the process exits. Diagnostic history is bounded to 100 events.
- No live Minecraft chat listener, Forge event registration, GUI/HUD, item-name normalization, auction-house command, persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- Compilation and a local smoke test were run for the prototype source. Forge integration, actual server chat formats, runtime client behavior and in-game rendering have not been verified.
