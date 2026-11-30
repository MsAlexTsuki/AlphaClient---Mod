# Alpha Cosmetics System

Package: `com.alpharip.staffmod.Cosmetics.System`

This package contains the account and catalog foundation for AlphaClient cosmetics:

- `CosmeticType`: supported cosmetic categories (Cape, Wings, Hat, Particle, Aura and Trail).
- `CosmeticDefinition`: immutable cosmetic identity, display metadata, category and optional 3D model definition.
- `CosmeticModelDefinition`: renderer-independent namespaced resource references for a 3D model and its texture.
- `CosmeticCatalogLoader`: loads validated 3D cosmetic definitions from a JSON resource catalog.
- `CosmeticObjModel`: immutable triangle mesh containing positions, UV coordinates and normals.
- `CosmeticObjModelLoader`: loads and caches Wavefront OBJ geometry through Minecraft's resource manager.
- `CosmeticObjModelRenderer`: submits loaded triangle meshes to Minecraft 1.8.9's tessellator.
- `CosmeticRegistry`: registers definitions and looks them up by ID, category or 3D-model readiness.
- `CosmeticPlayerData`: tracks owned cosmetics and one equipped cosmetic per type.
- `CosmeticStorage`: reads and writes the local profile as JSON.
- `CosmeticManager`: coordinates registration, ownership, equipping and local persistence.
- `CosmeticAccountService`: loads and updates the Cosmetics inventory for the signed-in Alpha Account.
- `CosmeticsRuntime`: loads the bundled catalog, refreshes the signed-in account's equipped cosmetics asynchronously, and renders equipped 3D cosmetics on the local player model.

## Resource catalog

A catalog is a JSON resource supplied by AlphaClient's resource namespace. Pass its
`ResourceLocation` and Minecraft's `IResourceManager` to
`CosmeticCatalogLoader.load(...)`. The loader returns a new registry and rejects
invalid entries instead of silently skipping them.

Each entry requires an ID, display name, supported type, OBJ model resource and PNG
texture resource. The description is optional. Resource references must use
`namespace:path` format. Example schema (documentation only; no example cosmetic is
registered or shipped):

```json
{
  "cosmetics": [
    {
      "id": "cosmetic_id",
      "name": "Cosmetic Name",
      "type": "HAT",
      "description": "Optional description",
      "model": "alphastaffmod:cosmetics/models/cosmetic_id.obj",
      "texture": "alphastaffmod:cosmetics/textures/cosmetic_id.png"
    }
  ]
}
```

Supported types are `CAPE`, `WINGS`, `HAT`, `PARTICLE`, `AURA` and `TRAIL`.
Every entry is required to reference a 3D OBJ model and a PNG texture. The catalog
does not embed model geometry or texture data.

## 3D model format

Cosmetic model resources currently use Wavefront OBJ (`.obj`) files stored in Minecraft resources.
The loader reads vertex positions (`v`), UV coordinates (`vt`), vertex normals (`vn`) and polygon
faces (`f`). Faces with more than three vertices are triangulated. Positive and negative OBJ
indices are supported. If a face does not provide normals, the loader calculates a face normal.

Each cosmetic definition continues to supply its texture resource separately. Material libraries
and multi-material OBJ files are not parsed; the current model contract uses one texture per cosmetic.
Loaded geometry is renderer-independent. `CosmeticObjModelRenderer` submits its triangles using Minecraft 1.8.9's
`POSITION_TEX_NORMAL` vertex format. The caller must bind the texture and apply the appropriate transform and render state.

The loader caches parsed meshes by resource location. Call `CosmeticObjModelLoader.clearCache()`
after a resource-pack reload. The initial catalog registers Aurora Cape and Ember Cape, both using
the shared `cosmetics/models/cape.obj` mesh and their separate PNG textures. The cape mesh is
anchored to the back of the animated `ModelBiped` body and rendered through Forge's player-specials
event. When an Alpha cape is equipped, vanilla cape rendering is suppressed while helmet and held-item
special rendering remain enabled.

## Account and persistence

The account service uses the signed-in Alpha Account UUID and the existing account-scoped
Supabase methods. The local profile storage remains available as a separate foundation.
Definitions must be registered before a cosmetic can be granted or equipped. Cosmetic IDs are
normalized to lowercase. Equipping requires ownership and replaces the currently equipped
cosmetic of the same type.

## Not connected yet

The catalog is loaded during AlphaClient initialization. The runtime currently fetches equipped data
for the signed-in Alpha Account and renders that account's equipped cape on the local player in
third-person view. The current account API does not expose a public Minecraft-UUID-to-Alpha-account
lookup, so rendering cosmetics on other players is not implemented. The Cosmetics GUI is not yet
connected to inventory selection/equipping, and interactive 3D preview, store purchase validation
and launcher integration remain separate work. The launcher remains outside the current scope.

The package targets Java 8, Minecraft 1.8.9 and Forge 11.15.1.2318.
