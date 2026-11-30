# Alpha Cosmetics System

Package: `com.alpharip.staffmod.Cosmetics.System`

This package contains the first account and catalog foundation for AlphaClient cosmetics:

- `CosmeticType`: supported cosmetic categories (Cape, Wings, Hat, Particle, Aura and Trail).
- `CosmeticDefinition`: immutable cosmetic identity, display metadata, category and optional 3D model definition.
- `CosmeticModelDefinition`: renderer-independent namespaced resource references for a 3D model and its texture.
- `CosmeticRegistry`: registers definitions and looks them up by ID, category or 3D-model readiness.
- `CosmeticPlayerData`: tracks owned cosmetics and one equipped cosmetic per type.
- `CosmeticStorage`: reads and writes the local profile as JSON.
- `CosmeticManager`: coordinates registration, ownership, equipping and local persistence.
- `CosmeticAccountService`: loads and updates the Cosmetics inventory for the signed-in Alpha Account.

## 3D catalog metadata

A definition can now reference a model resource and a texture resource through `CosmeticModelDefinition`.
Both references use the `namespace:path` format and are kept as strings so the catalog metadata
does not depend on Minecraft's renderer. The registry exposes all definitions with 3D references
through `getModelled()` and category-specific results through `getModelledByType(...)`.

The resource references are metadata only at this stage. The corresponding model/texture files,
model loader, in-game renderer and interactive 3D preview have not been added yet. No sample
cosmetics are registered because no actual model assets have been supplied or created.

## Account and persistence

The account service uses the signed-in Alpha Account UUID and the existing account-scoped
Supabase methods. The local profile storage remains available as a separate foundation.
Definitions must be registered before a cosmetic can be granted or equipped. Cosmetic IDs are
normalized to lowercase. Equipping requires ownership and replaces the currently equipped
cosmetic of the same type.

## Not connected yet

The catalog is not yet populated with production cosmetic items. The system is not yet connected
to the Forge lifecycle or Cosmetics GUI, and it does not yet include a 3D model loader, in-game
cosmetic renderer, interactive preview, store purchase validation or launcher integration.

The package targets Java 8, Minecraft 1.8.9 and Forge 11.15.1.2318. The launcher remains outside
the current implementation scope.
