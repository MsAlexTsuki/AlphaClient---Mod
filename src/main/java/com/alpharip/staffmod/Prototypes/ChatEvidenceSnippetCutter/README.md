# ChatEvidenceSnippetCutter Prototype

## Purpose

This prototype expands the original `ChatEvidenceSnippetCutter` idea into a bounded, caller-driven transcript and evidence-snippet service. A caller supplies each chat line and timestamp. The prototype stores a rolling transcript, selects a range, optionally adds surrounding context, searches retained lines and formats a selected snippet for caller-controlled export.

## Preserved original API

The compatibility facade remains at the original fully qualified class name:

`com.alpharip.staffmod.staffops.ideas.ChatEvidenceSnippetCutter`

It preserves:
- `NAME`, `CATEGORY`, `STATUS` and `REQUIRED_ACCESS` constants and their original values.
- The no-argument constructor and the `ChatEvidenceSnippetCutter(int max)` constructor.
- `append(String)`, including ignoring null input.
- `cut(int startInclusive, int endExclusive)`, with zero-based, end-exclusive indexing and newline-separated output.
- `snapshot()` as an immutable list of captured strings.
- Positive-capacity validation and `IndexOutOfBoundsException` for invalid cut ranges.

The facade delegates transcript storage to the new service. The expanded domain classes live in `com.alpharip.staffmod.chatevidencesnippetcutter`.

## Java file inventory

- **ChatEvidenceSnippetCutter.java** — Compatibility facade preserving the original constants, constructors, caller-driven append method, zero-based end-exclusive cut behavior, immutable text snapshot, and invalid-range exception while exposing the expanded service.
- **EvidenceLine.java** — Immutable transcript line with monotonic sequence number, text, optional retained source label and non-negative capture timestamp.
- **EvidenceSnippet.java** — Immutable selected transcript fragment with capture time and range description; provides newline-joined plain text and line count.
- **EvidenceSnippetClock.java** — Injectable time source for capture timestamps and deterministic test setup.
- **EvidenceSnippetController.java** — Exposes UI-neutral capture, snippet creation, search, export, removal and clear operations for a future client UI.
- **EvidenceSnippetExportFormatter.java** — Formats selected snippets with optional timestamps and source labels as plain text without file or clipboard access.
- **EvidenceSnippetRepository.java** — Defines the storage boundary for ordered transcript insertion, sequence lookup, snapshots, removal, clearing and count.
- **EvidenceSnippetRequest.java** — Immutable index-range or inclusive timestamp-range request with optional context lines before and after the matching range.
- **EvidenceSnippetResult.java** — Immutable selection outcome with a stable status, diagnostic message and optional snippet payload.
- **EvidenceSnippetSearchMatch.java** — Carries a matching transcript line and identifies whether text or retained source label matched.
- **EvidenceSnippetSearchQuery.java** — Defines bounded search text, case sensitivity, source-label matching and result count.
- **EvidenceSnippetSearchService.java** — Searches immutable transcript snapshots in chronological order without mutating stored records.
- **EvidenceSnippetService.java** — Coordinates caller-supplied line capture, rolling retention, index/time range selection, context expansion, bounded search, line removal and snapshots.
- **EvidenceSnippetSettings.java** — Defines enable state, rolling transcript capacity, maximum line length, maximum selected snippet size and source-label retention.
- **EvidenceSnippetSettingsValidation.java** — Returns an immutable list of settings validation errors.
- **EvidenceSnippetSettingsValidator.java** — Validates transcript capacity, line length and snippet-size limits against explicit supported bounds.
- **EvidenceSnippetSnapshot.java** — Provides an immutable view of enabled state, configured capacity, current count and transcript lines.
- **EvidenceSnippetStatus.java** — Defines stable outcomes for success, disabled capture, invalid input/range, empty selection, size limits and repository rejection.
- **InMemoryEvidenceSnippetRepository.java** — Provides synchronized insertion-ordered process-local storage with duplicate sequence protection and defensive immutable snapshots.
- **SystemEvidenceSnippetClock.java** — Default clock implementation backed by the system wall clock.

## Main capabilities

- Caller-driven transcript capture with monotonic sequence identifiers and timestamps.
- Configurable rolling retention; the oldest lines are evicted when the configured capacity is exceeded.
- Maximum line length and maximum selected-snippet size validation.
- Snippet selection by zero-based, end-exclusive line indexes or inclusive timestamp range.
- Optional context lines before and after the selected range.
- Case-insensitive or case-sensitive search, optionally including retained source labels.
- Optional source-label retention, disabled by default.
- Immutable transcript snapshots, selected snippets and search results.
- Plain-text formatting with optional timestamps and source labels.
- Explicit line removal and transcript clearing.
- Injectable clock and repository boundaries for future tests and integrations.

## Example

```java
EvidenceSnippetService service = new EvidenceSnippetService();

service.append("Player joined the server", "Chat", System.currentTimeMillis());
service.append("Suspicious message", "Chat", System.currentTimeMillis());
service.append("Player left the server", "Chat", System.currentTimeMillis());

EvidenceSnippetResult result = service.select(
    EvidenceSnippetRequest.byIndex(0, 2, 0, 1)
);

if (result.isSuccessful()) {
    String plainText = new EvidenceSnippetExportFormatter().format(
        result.getSnippet(), true, false
    );
}
```

## Selection semantics

- Index ranges use `startInclusive` and `endExclusive`.
- Time ranges include lines whose timestamps are greater than or equal to the start and less than or equal to the end.
- Context counts extend the selected range by neighboring transcript entries, bounded by the current transcript edges.
- A request that selects no lines returns `EMPTY_RANGE`.
- A selection larger than the configured maximum returns `SNIPPET_TOO_LARGE`; it is not silently truncated.
- Search results follow transcript insertion order and are capped by the request and transcript capacity.

## Storage and privacy

The default repository is in-memory only. Data is lost when the process exits. Source labels are discarded unless `retainSourceLabels` is enabled. The formatter only returns text; it does not write files, access the system clipboard or send evidence anywhere.

## Integration boundaries

Not implemented:
- Automatic Minecraft chat capture or Forge event listeners.
- Event-bus registration, Mixin hooks, chat GUI integration or keybinds.
- Evidence submission, network transport, server-side storage or Supabase.
- File-system export, clipboard write-back or telemetry.
- Rank/permission enforcement or AlphaClient Core integration.
- AlphaLauncher changes.

The original idea marks required access as `Unconfirmed`; this prototype does not infer or grant a rank requirement.

## Verification status

No compilation or automated tests were run for this change. Java 8 / Forge 1.8.9 compatibility, integration behavior, timestamp edge cases and in-game behavior remain unverified.
