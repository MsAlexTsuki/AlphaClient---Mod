# Armor Tinting Prototype

Standalone Java prototype on the `mod-ideas` branch, separate from `staffops/`.

## Included Java files

- **ArmorColor.java**
- **ArmorColorParser.java**
- **ArmorSlot.java**
- **ArmorTint.java**
- **ArmorTintProfile.java**
- **ArmorTintPreset.java**
- **ArmorTintPalette.java**
- **ArmorTintSettings.java**
- **ArmorTintValidator.java**
- **ArmorTintRepository.java**
- **InMemoryArmorTintRepository.java**
- **ArmorTintResult.java**
- **ArmorTintService.java**
- **ArmorTinting.java**

## Behavior

- Stores independent tint settings for helmet, chestplate, leggings, and boots.
- Validates RGB channels and parses six-digit hexadecimal colors.
- Supports named profiles, profile renaming/removal/activation, and per-slot tint updates.
- Includes a small built-in color palette and preset application.
- Uses bounded in-memory profile storage.
- Retains the original facade's enabled flag and record-list methods.

## Boundaries and verification

- No Minecraft item-color mutation, equipped-item inspection, rendering, GUI, Forge event registration, or game integration is implemented.
- No disk persistence, Supabase, networking, AlphaClient Core, production registration, rank/permission, or Alpha Launcher integration is included.
- The original generic record list remains for compatibility and is not treated as actual armor state.
- Java compilation and in-game behavior have not been verified.
