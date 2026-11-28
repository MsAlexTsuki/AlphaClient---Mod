# Searchable Items (SI)

Searchable Items is a standalone, read-only item and recipe browser prototype for Minecraft 1.8.9 / Forge.

## Current prototype features

- Catalogue of registered item variants, with registry ID, display name, mod ID/name, creative-tab metadata, tooltip text, and OreDictionary names.
- Search by ordinary item name or registry ID.
- JEI-style search prefixes implemented in SI's own search service:
  - `@mod` — match a mod ID or mod name.
  - `#text` — match item tooltip text.
  - `$ore` — match OreDictionary names.
  - `%tab` — match creative-tab names.
  - `|` — separate alternative query groups; terms within one group must all match.
- Creative-tab category filtering and locally stored favourites.
- NBT-sensitive favourite identity, with compatibility for existing ID-and-metadata favourite entries.
- Item details, pagination, recipe lookup, reverse Uses lookup, and previews of alternative recipe ingredients.
- Supported recipe sources: vanilla shaped/shapeless crafting, Forge 1.8.9 OreDictionary shaped/shapeless crafting, and vanilla furnace smelting mappings.
- Local settings and favourites only. No Supabase, remote persistence, item transfer, crafting action, or inventory mutation.

## JEI research and implementation boundary

The official [JustEnoughItems repository](https://github.com/mezz/JustEnoughItems/tree/1.8.9) was inspected on its Minecraft 1.8.9 branch. The SI search design was informed by the filtering and precomputed item-metadata approach in JEI's `ItemFilter` and `ItemStackElement`, and the furnace recipe enumeration in `SmeltingRecipeMaker`.

SI keeps its own Java classes, data model, query grammar, UI layout, local storage, and recipe index. No JEI source file, asset, or runtime dependency is included in this prototype. The MIT license and source references are recorded in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for provenance.

## Explicit limitations

- Mod-specific dynamic recipes and brewing recipes are not indexed.
- Fuel information is not displayed.
- Missing or malformed third-party recipe entries are skipped; this is not a guarantee that every modded recipe is discoverable.
- SI is not registered automatically. An approved owner must call `start()`, expose `open()` through a UI/keybind route, and call `stop()` during lifecycle shutdown.
- The prototype is not integrated into AlphaClient Core or the `development` branch.
- Compilation, Forge API compatibility, search correctness against a full modpack, recipe coverage, GUI layout, persistence recovery, and in-game behavior have not been verified.

## Suggested next verification

1. Compile against the repository's actual Java 8 / ForgeGradle 2.1 setup.
2. Launch Minecraft 1.8.9 with vanilla and several modded item registries.
3. Check items with multiple creative tabs, metadata variants, NBT variants, missing tooltips, and OreDictionary alternatives.
4. Verify search prefixes, AND/OR behavior, category filters, favourites migration, paging, shaped/shapeless recipes, and furnace smelting.
5. Check low-resolution GUI layout and recipe panels before considering any client integration.
