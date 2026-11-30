# Alpha Cosmetics System

Package: `com.alpharip.staffmod.Cosmetics.System`

This package contains the account and catalog foundation for AlphaClient cosmetics:

- `CosmeticType`: supported cosmetic categories (Cape, Wings, Hat, Particle, Aura and Trail).
- `CosmeticDefinition`: immutable cosmetic identity, display metadata, category and optional 3D model definition.
- `CosmeticModelDefinition`: renderer-independent namespaced resource references for a 3D model and its texture.
- `CosmeticObjModel`: immutable triangle mesh containing positions, UV coordinates and normals.
- `CosmeticObjModelLoader`: loads and caches Wavefront OBJ geometry through Minecraft's resource manager.
- `CosmeticObjModelRenderer`: submits loaded triangle meshes to Minecraft 1.8.9's tessellator.
- `CosmeticRegistry`: registers definitions and looks them up by ID, category or 3D-model readiness.
- `CosmeticPlayerData`: tracks owned cosmetics and one equipped cosmetic per type.
- `CosmeticStorage`: reads and writes the local profile as JSON.
- `CosmeticManager`: coordinates registration, ownership, equipping and local persistence.
- `CosmeticAccountService`: loads and updates the Cosmetics inventory for the signed-in Alpha Account.

## 3D model format

Cosmetic model resources currently use Wavefront OBJ (`.obj`) files stored in Minecraft resources.
The loader reads vertex positions (`v`), UV coordinates (`vt`), vertex normals (`vn`) and polygon
faces (`f`). Faces with more than three vertices are triangulated. Positive and negative OBJ
indices are supported. If a face does not provide normals, the loader calculates a face normal.

Each cosmetic definition continues to supply its texture resource separately. Material libraries
and multi-material OBJ files are not parsed; the current model contract uses one texture per cosmetic.
Loaded geometry is renderer-independent. `CosmeticObjModelRenderer` submits its triangles using Minecraft 1.8.9's `POSITION_TEX_NORMAL` vertex format. The caller must bind the texture and apply the appropriate transform and render state.

The loader caches parsed meshes by resource location. Call `CosmeticObjModelLoader.clearCache()`
after a resource-pack reload. No production OBJ or texture assets have been added yet.

## Account and persistence

The account service uses the signed-in Alpha Account UUID and the existing account-scoped
Supabase methods. The local profile storage remains available as a separate foundation.
Definitions must be registered before a cosmetic can be granted or equipped. Cosmetic IDs are
normalized to lowercase. Equipping requires ownership and replaces the currently equipped
cosmetic of the same type.

## Not connected yet

The catalog is not yet populated with production cosmetic items. The model loader and mesh renderer are not yet
connected to the Forge lifecycle, Cosmetics GUI or player attachment events. Interactive 3D preview,
player attachment rendering, store purchase validation and launcher integration remain separate
work. The launcher remains outside the current implementation scope.

The package targets Java 8, Minecraft 1.8.9 and Forge 11.15.1.2318.
