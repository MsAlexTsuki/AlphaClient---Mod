# Arrow to Starting Point

## Purpose
A standalone navigation-calculation prototype based on the original idea's `enabled`, `showDistance`, and `showDirection` settings. It calculates horizontal distance and direction from a supplied player position to a registered target.

## Included
- Immutable position, target, settings, result, and indicator models.
- Target registry and active-target session.
- Input validation and separate distance, bearing, and relative-angle calculators.
- Navigation service, controller, status handling, and display formatter.
- Bearing convention: 0° is positive Z; 90° is positive X. Relative angle is the shortest signed turn from supplied player yaw.

## Boundaries
Coordinates and yaw must be supplied by a caller. No Minecraft state reading, Forge hooks, HUD rendering, GUI, automatic start-point discovery, dimension handling, waypoint persistence, Supabase, network calls, AlphaClient Core, production registration, or Launcher changes are included. Compilation, automated tests, and in-game behavior have not been verified.

## Integration required
A separately approved integration must define the starting point, supply live player coordinates/yaw, handle target lifecycle and dimensions, and render the indicator through the existing client UI path.
