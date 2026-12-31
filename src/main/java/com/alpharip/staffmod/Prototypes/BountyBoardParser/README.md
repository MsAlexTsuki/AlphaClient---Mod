# BountyBoardParser Prototype

## Purpose

A configurable local KitMap bounty board expanded from the original chat parser. It recognizes only formats explicitly configured by the user; no server syntax or currency is assumed.

## Java file inventory

- **BountyBoardParser.java** — Exact original source copy, retaining original package, constants, nested Bounty type and synchronized API.
- **BountyAmount.java** — Raw bounty amount and optional decimal interpretation.
- **BountyPattern.java** — Named prioritized regex with player/amount capture contract.
- **BountyPatternRegistry.java** — Synchronized pattern registry with stable priority ordering.
- **BountyParseResult.java** — Structured parser outcome and extracted values.
- **BountyChatParser.java** — Parses only explicitly configured chat formats.
- **BountyBoardSettings.java** — Enablement, history/source bounds and replacement policy.
- **BountyEntry.java** — Immutable current bounty, normalized player key, timestamps, source and revision.
- **BountyBoardStore.java** — Current-board repository plus bounded history events and snapshots.
- **BountyBoardService.java** — Update, replacement, removal, clear, history, filtering and sorting orchestration.

## Data flow

1. A future chat hook supplies an incoming line.
2. Enabled regex patterns are evaluated by priority.
3. A match creates or updates the player's bounty.
4. Changes are recorded in bounded in-memory history.
5. The service filters and sorts board snapshots.

## Example

```java
BountyPatternRegistry patterns = new BountyPatternRegistry();
patterns.put(new BountyPattern("example", "^(\\\\w+) bounty: (.+)$", true, 100));
BountyChatParser parser = new BountyChatParser(patterns);
BountyParseResult result = parser.parse("Alex bounty: 500");
BountyBoardSettings settings = BountyBoardSettings.defaults();
BountyBoardStore store = new BountyBoardStore(settings.getHistoryLimit());
BountyBoardService service = new BountyBoardService(store, settings, System::currentTimeMillis);
if (result.isMatched()) service.apply(result);
```

Replace the illustrative expression with a format actually observed on the intended server.

## Boundaries

- Original `BountyBoardParser.java` is preserved byte-for-byte and retains its original package/API.
- Board entries and history are in-memory only.
- Amounts remain raw; numeric filtering is limited to plain decimal strings.
- No actual Forge/Minecraft listener, Mixin, GUI, HUD, keybind, server integration, Supabase, AlphaClient Core, `development`, or AlphaLauncher integration.
- Compilation, tests, Java 8/Forge compatibility, regex performance and in-game behavior are unverified.
