# Chat and Sign Formatting Cheat Sheet

## Purpose

This prototype expands the original two-field idea into a standalone reference and parsing core for Minecraft legacy formatting codes. It provides a catalog, category filtering, text search, safe tokenization, formatting-state previews, input validation, settings, and immutable presentation snapshots.

The original idea only contained `enabled` and `searchQuery`. The expanded behavior below is prototype code, not an already integrated Minecraft feature.

## Formatting reference

The catalog contains the 16 legacy color codes (`0`–`9`, `a`–`f`), the five style codes (`k`–`o`), and reset (`r`). The canonical prefix is the section sign (`§`). Ampersand-prefixed input is disabled by default and can be enabled as an optional input convention; it is not presented as the vanilla canonical prefix.

A color code clears previously active style decorations, a style code adds its decoration, and reset clears color and decorations. Unknown and incomplete sequences are retained as ordinary text by the parser.

## Java file inventory

- **FormattingCategory.java** — Defines color, text-style, and reset catalog groups.
- **FormattingCode.java** — Defines all 22 legacy codes, display labels, categories, canonical section-sign sequences, and case-insensitive lookup.
- **FormattingEntry.java** — Stores one immutable code entry with its description and human-readable example.
- **FormattingCatalog.java** — Builds the fixed ordered reference catalog and provides code lookup and immutable listing.
- **FormattingSearchQuery.java** — Carries optional text and category criteria for catalog searches.
- **FormattingSearchService.java** — Searches code, name, description, example, and category without mutating catalog data.
- **FormattingToken.java** — Represents parsed plain-text and formatting-code tokens.
- **FormattingParser.java** — Recognizes section-sign sequences and optionally ampersand sequences while preserving unknown or incomplete input.
- **FormattingStyle.java** — Tracks immutable active color and decoration state and applies color/reset semantics.
- **FormattingPreviewSegment.java** — Associates a text segment with the style active at that point.
- **FormattingPreview.java** — Builds UI-neutral styled text segments from parser tokens.
- **FormattingValidation.java** — Returns immutable validation diagnostics.
- **FormattingValidator.java** — Checks null input, configurable maximum length, and unsupported control characters without silently rewriting input.
- **ChatFormattingContext.java** — Documents chat-specific applicability and the dependency on the actual client/server chat path.
- **SignFormattingContext.java** — Documents sign-specific applicability and the dependency on sign editor, serialization, and server validation.
- **CheatSheetSettings.java** — Stores immutable enable, ampersand parsing, example visibility, and input-length preferences.
- **CheatSheetSnapshot.java** — Provides immutable search and preview data for a future screen.
- **FormattingCheatSheetService.java** — Coordinates catalog search, input validation, preview generation, settings, and snapshots.
- **ChatAndSignFormattingCheatSheet.java** — Preserves the original public enabled and searchQuery fields and exposes the expanded service and chat/sign context descriptions.

## Intended flow

1. The future UI supplies a search query and optional category.
2. The service validates the query and returns matching catalog entries.
3. Preview text is tokenized; recognized codes update an immutable style state.
4. Plain-text segments are returned with the style active at each segment.
5. The snapshot can be consumed by a future GUI without depending on Minecraft rendering classes.

## Integration boundaries

- No GUI, keybind, Forge event, Mixin, chat sender, sign editor, sign packet, or server-side validation integration is included.
- The chat and sign context classes describe intended use only. They do not claim that every server accepts every code in either context.
- The catalog is a reference for the Minecraft legacy formatting code set; actual sign serialization/rendering and server restrictions must be verified against the target runtime before integration.
- The parser does not strip unknown sequences, sanitize messages for transmission, or send content.
- The prototype uses no Supabase, network service, disk persistence, AlphaClient Core, or AlphaLauncher integration.
- No existing ColorCodePreview or PerPlayerChatColors code was changed.

## Verification status

Source files and documentation were created and repository contents were checked. Compilation, automated tests, Java 8/Forge compatibility, GUI behavior, chat behavior, sign rendering, and server acceptance have not been verified.
