# Bow Accuracy Tracker

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/BowAccuracyTracker/`  
**Package:** `com.alpharip.staffmod.prototypes.bowaccuracytracker`

## Purpose

A standalone Minecraft 1.8.9 bow-practice statistics prototype. It records hit and miss outcomes, calculates accuracy, shot totals, best consecutive-hit streak, and session duration, and keeps a bounded session history in memory.

## Java files

- `BowAccuracyTracker.java`
- `BowAccuracyConfig.java`
- `BowShotOutcome.java`
- `BowShot.java`
- `BowAccuracySummary.java`
- `BowAccuracySession.java`
- `BowAccuracyStats.java`
- `BowAccuracySnapshot.java`
- `BowAccuracyHistory.java`
- `BowAccuracyService.java`
- `BowAccuracyFormatter.java`
- `BowAccuracyValidator.java`
- `BowShotRecorder.java`
- `BowAccuracyGuiModel.java`
- `BowAccuracyGui.java`

## Scope and boundaries

- Local-only prototype; no Supabase, network calls, credentials, or remote persistence.
- Hit and miss outcomes are entered through the prototype GUI. They are not detected automatically from Minecraft projectile or damage events.
- `BowShotRecorder` is only an integration boundary for a future verified Forge event adapter; it is not registered or connected.
- No changes to AlphaClient Core, `development`, Alpha Launcher, rank rules, or StaffMods permissions.
- No menu registration or keybind is added. An approved owner must open `BowAccuracyGui`.
- Session history exists in memory only and is lost when the process exits.
- Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.
