# Alpha Daily Challenges Prototype

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/AlphaDailyChallenges/`  
**Package:** `com.alpharip.staffmod.prototypes.alphadailychallenges`

## Prototype scope

A standalone Minecraft 1.8.9 daily-challenges prototype. It selects a stable set of three challenges for the local calendar date, tracks progress, marks completed challenges, and shows the daily list in an initial in-game screen.

## Java files

- `AlphaDailyChallengesPrototype.java` — entry point and component wiring.
- `DailyChallengesGui.java` — initial Minecraft 1.8.9 GUI with progress controls.
- `DailyChallenge.java` — immutable challenge definition.
- `DailyChallengeCatalog.java` — local sample challenge definitions.
- `DailyChallengeCategory.java` — challenge categories.
- `DailyChallengeDifficulty.java` — difficulty labels.
- `DailyChallengeStatus.java` — lifecycle states.
- `DailyChallengeProgress.java` — progress and completion state.
- `DailyChallengeDay.java` — daily challenge collection and completion summary.
- `DailyChallengeClock.java` — injectable local date provider.
- `DailyChallengeGenerator.java` — deterministic daily selection.
- `DailyChallengeHistory.java` — in-memory completion history.
- `DailyChallengeService.java` — selection, rollover, progress, and completion orchestration.
- `DailyChallengeSnapshot.java` — immutable GUI-facing state.
- `DailyChallengeGuiModel.java` — display model and summary text.
- `DailyChallengeValidator.java` — input validation.
- `DailyChallengeFormatter.java` — progress and status formatting.
- `DailyChallengeStatistics.java` — local completion statistics.

## Boundaries and verification

- Local-only prototype: no Supabase, network calls, credentials, or remote persistence.
- No changes to AlphaClient Core, the `development` branch, Alpha Launcher, rank rules, or StaffMods permissions.
- No keybind or menu registration is added. A caller must open `DailyChallengesGui`.
- Daily selection is date-seeded and stable for a given local date.
- Completion history is held in memory only and is lost when the game process exits.
- The GUI's `+1 progress` buttons are demonstration controls, not connected to actual Minecraft gameplay events.
- Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.
