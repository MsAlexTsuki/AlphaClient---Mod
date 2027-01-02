# AccentColorPicker Prototype

## Purpose
A UI-neutral accent-color management engine for AlphaClient. The original idea file was a planning marker only; this prototype adds color models, conversion, palettes, presets, contrast analysis, variants, favorites, recent selections, search, import/export and validated settings.

## Color representation
- Colors use immutable RGBA channels in the inclusive 0–255 range.
- HEX accepts `#RRGGBB` and `#AARRGGBB`.
- HSV uses hue 0–360 and saturation/value 0–1.
- Contrast checking calculates WCAG relative luminance and reports the 4.5:1 small-text and 3:1 large-text thresholds. The checker treats channel values as opaque sRGB and does not composite alpha.

## Palette format
The import/export codec uses one header line (`palette=id|name`) followed by color lines (`color=id|name|#AARRGGBB`). Delimiters, backslashes and line breaks in names are escaped. Import is bounded to 65,536 characters.

## Included behavior
- Add, update, remove and select custom colors.
- Search by color ID or name.
- RGB/HSV conversion and HEX parsing/formatting.
- Five built-in palettes: Ocean, Sunset, Forest, Violet and Monochrome.
- Generate lighter, darker and muted variants.
- Create, remove, import and export named palettes.
- Favorite colors and retain a bounded recent-selection list.
- Validate color channels, IDs, names, capacities and picker settings.
- Check foreground/background contrast and return threshold results.
- Expose immutable snapshots and UI-neutral controller operations.

## Architecture and Java inventory
- **AccentColor.java** — Immutable RGBA color model with stable ID and display name.
- **AccentColorController.java** — Exposes UI-neutral color, palette, favorite, selection, import/export, search, preset and snapshot operations.
- **AccentColorFormat.java** — Provides #RRGGBB and #AARRGGBB parsing and formatting.
- **AccentColorMath.java** — Pure RGB-to-HSV and HSV-to-RGB conversion with bounded channel conversion.
- **AccentColorPicker.java** — Retains the original idea class name and descriptive constants as a compatibility entry point; the expanded implementation is isolated in the accentcolorpicker package.
- **AccentColorRepository.java** — Defines color lookup, insertion, removal, listing, counting and clearing.
- **AccentColorResult.java** — Carries a stable result code, diagnostic message and affected-item count.
- **AccentColorResultCode.java** — Defines stable outcomes for color/palette management, selection, favorites, imports, validation and capacity.
- **AccentColorSearch.java** — Provides case-insensitive lookup by color ID and display name.
- **AccentColorSelectionRepository.java** — Defines selected-color, recent-color and favorite-color state operations.
- **AccentColorService.java** — Coordinates validation, color and palette storage, duplicate checks, selection, recents, favorites, presets, variants, import/export and snapshots.
- **AccentColorSettings.java** — Immutable picker configuration for enablement, color/palette/recent capacities, name length and duplicate RGB policy.
- **AccentColorSettingsValidation.java** — Carries immutable settings validation errors.
- **AccentColorSettingsValidator.java** — Validates all configured capacities and name-length bounds.
- **AccentColorSnapshot.java** — Provides an immutable aggregate view for a future picker screen.
- **AccentColorValidator.java** — Validates color identity, display name and RGBA channel ranges.
- **AccentContrastChecker.java** — Calculates WCAG relative luminance and contrast ratio for two opaque sRGB colors.
- **AccentContrastResult.java** — Reports contrast ratio and 4.5:1 small-text / 3:1 large-text threshold outcomes.
- **AccentPalette.java** — Immutable named palette containing a defensive color list.
- **AccentPaletteCodec.java** — Imports/exports a bounded, escaped, line-oriented palette text format.
- **AccentPaletteRepository.java** — Defines named palette storage operations.
- **AccentPreset.java** — Defines built-in Ocean, Sunset, Forest, Violet and Monochrome palette presets.
- **AccentThemeVariant.java** — Defines ORIGINAL, LIGHTER, DARKER and MUTED variant operations.
- **AccentThemeVariantGenerator.java** — Creates derived lighter, darker or muted colors without mutating the source.
- **HsvColor.java** — Immutable HSV value with documented hue, saturation and value ranges.
- **InMemoryAccentColorRepository.java** — Provides synchronized insertion-ordered process-local color storage with defensive snapshots.
- **InMemoryAccentColorSelectionRepository.java** — Stores current selection, bounded recent IDs and favorites in process memory.
- **InMemoryAccentPaletteRepository.java** — Provides synchronized insertion-ordered process-local palette storage.

## Integration boundaries
This prototype does not render a Minecraft GUI, register a Forge event, add a settings-page entry, persist colors to disk, sync settings between devices, or modify existing AlphaClient themes. Repositories are in-memory only. Existing `ProfileThemeColors.java` and `SignColorPicker.java` remain separate and unchanged. No Supabase, telemetry, rank/permission changes, AlphaClient Core integration or AlphaLauncher changes are included.

## Verification
Repository structure and source/documentation inventory were checked after the commit. Compilation, automated tests, Java 8 / Forge 1.8.9 compatibility, color-picker GUI behavior and actual AlphaClient theme integration have not been verified.
