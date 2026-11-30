# Alpha Cosmetics System

Package: `com.alpharip.staffmod.Cosmetics.System`

This package contains the first local foundation for AlphaClient cosmetics:

- `CosmeticType`: supported cosmetic categories.
- `CosmeticDefinition`: immutable metadata for a cosmetic.
- `CosmeticRegistry`: registers and looks up definitions by unique ID.
- `CosmeticPlayerData`: tracks locally owned cosmetics and one equipped cosmetic per type.
- `CosmeticStorage`: reads and writes the local profile as JSON.
- `CosmeticManager`: coordinates registration, ownership, equipping and persistence.

## Current scope

The profile is local and is intended to be stored in the client's config directory (for example, `config/alphaclient-cosmetics.json`). The caller supplies the target `File` when constructing `CosmeticManager`.

Definitions must be registered before a cosmetic can be granted or equipped. Cosmetic IDs are normalized to lowercase. Equipping requires ownership and replaces the currently equipped cosmetic of the same type.

## Not connected yet

This foundation does not register itself in the Forge lifecycle and does not yet include rendering, cosmetic assets, a GUI, store purchase validation, server/account synchronization, or launcher integration. Those require separate implementation and integration work.

The package targets the repository's existing Java 8 / Minecraft 1.8.9 / Forge 11.15.1.2318 environment and uses the Gson dependency already used by AlphaClient.
