# Area Surface Calculator Prototype

## Purpose
The original idea contains only an enabled flag and a target ID; it does not define the target geometry, coordinate source, or calculation semantics. This prototype therefore accepts explicitly supplied two-dimensional polygon vertices. It does not infer a Minecraft-world target.

## Included
- Compatibility facade retaining the original public `enabled` and `targetId` fields.
- Immutable point, polygon, and measurement models.
- Polygon area using the shoelace formula, edge perimeter, axis-aligned bounds, and centroid.
- Validation for IDs, vertex count, and finite coordinates.
- Configurable bounded in-memory polygon repository.
- Register, update, measure, filter, remove, clear, and aggregate statistics operations.
- Timestamped local event history and a compact measurement formatter.
- Replaceable repository and clock contracts.

## Calculation contract
- Vertices are supplied in order by the caller; the closing edge from the final vertex to the first is included.
- Area is returned as an absolute value, so clockwise and counter-clockwise input produce the same area.
- Coordinate units are unspecified. Area is in squared coordinate units; perimeter is in coordinate units.
- The centroid uses the polygon centroid formula. Near-zero signed area falls back to the arithmetic mean of vertices.
- Self-intersecting polygons are not detected or decomposed; their area result should not be treated as reliable.
- This is a two-dimensional planar calculation, not a 3D mesh/surface-area implementation.

## Boundaries and verification
- No Minecraft blocks, chunks, world regions, entities, target selection, rendering, or Forge events are read.
- No GUI, automatic sampling, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- The original `targetId` field is retained but is not connected to the geometry service.
- Compilation, automated tests, and in-game behavior have not been verified.
