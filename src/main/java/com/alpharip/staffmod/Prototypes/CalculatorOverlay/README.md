## Calculator Overlay

Folder: `Prototypes/CalculatorOverlay/`

The prototype expands the original guarded arithmetic foundation into a standalone expression calculator core. It supports decimal arithmetic, unary signs, parentheses, operator precedence, division and modulo-by-zero protection, finite-result checks, bounded history, memory, stable formatting, and UI-neutral snapshots.

### Java file inventory

- **CalculatorOverlay.java** — Compatibility facade preserving the original class name, constants, enabled state, options, record storage/search/clear methods, and basic arithmetic methods. Adds an evaluate method without removing the original API.
- **CalculatorEngine.java** — Coordinates expression validation and parsing, converts parser outcomes into immutable results, and rejects non-finite numeric results.
- **ExpressionParser.java** — Implements recursive-descent parsing with parentheses, unary plus/minus, multiplication/division/modulo precedence, and additive operations.
- **CalcResult.java** — Immutable success/failure result containing the original expression, numeric value, and diagnostic message.
- **CalcInputValidator.java** — Limits input to 256 characters and allows only numeric literals, whitespace, parentheses, decimal points, and supported arithmetic operators.
- **CalcHistoryEntry.java** — Immutable expression, numeric result, and timestamp record with constructor validation.
- **CalcHistory.java** — Synchronized bounded newest-first history with defensive unmodifiable snapshots.
- **CalcSettings.java** — Immutable enabled/history settings with a validated history capacity.
- **CalcMemory.java** — Single-value memory with finite-value validation and explicit empty/clear behavior.
- **CalcFormatter.java** — Formats finite results using locale-independent decimal symbols and no grouping separators.
- **CalcController.java** — Application-facing calculation, history, memory, formatting, and settings workflow.
- **CalcSnapshot.java** — Immutable UI-neutral snapshot for future overlay rendering.
- **CalcOperation.java** — Enumerates supported arithmetic operators and their symbols.
- **CalcHistoryQuery.java** — Filters history snapshots by case-insensitive expression text.
- **CalculatorOverlayModule.java** — Composition root wiring default settings and the controller.

### Boundaries

The prototype does not register a Minecraft keybind, install a Mixin, open a GUI, or render an overlay. A Minecraft 1.8.9 GUI/input adapter and approved lifecycle registration are still required. The core uses no Supabase, network service, remote persistence, AlphaClient Core, or AlphaLauncher integration. History and memory are process-local. No compilation or automated tests have been run.
