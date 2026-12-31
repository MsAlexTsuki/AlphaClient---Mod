# Root Cause Review

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/RootCauseReview/`  
**Package:** `com.alpharip.staffmod.prototypes.rootcausereview`

## Purpose

A standalone Minecraft 1.8.9 prototype for documenting incidents, analyzing direct and underlying causes, recording impact, tracking corrective/preventive actions, and preparing a post-mortem report.

## Java files

- `RootCauseReview.java`
- `RootCauseReviewGui.java`
- `IncidentReviewDraft.java`
- `IncidentRecord.java`
- `IncidentSeverity.java`
- `IncidentStatus.java`
- `IncidentRootCause.java`
- `IncidentActionStatus.java`
- `IncidentActionItem.java`
- `IncidentTimelineEntry.java`
- `IncidentReviewValidator.java`
- `IncidentReviewService.java`
- `IncidentReviewHistory.java`
- `IncidentReviewSnapshot.java`
- `IncidentPostMortemSummary.java`
- `IncidentPostMortemFormatter.java`
- `IncidentReviewGuiModel.java`

## Current behavior

- Creates validated incident records with a title, description, reporter, severity, direct cause, root-cause category, and impact.
- Tracks incident states: Open, Investigating, Action required, Resolved, and Closed.
- Records analysis changes and status changes in a per-incident timeline.
- Adds corrective and preventive plans and tracks individual action items with owner and completion state.
- Provides summary counts and a formatted post-mortem text export.
- Keeps a bounded in-memory activity history.
- Includes an initial Minecraft 1.8.9 demonstration GUI with a demo incident and report-export preparation.

## Scope and limitations

- Local-only prototype; no Supabase, network calls, credentials, or remote persistence.
- Incident and activity history exist only in memory and are lost when the process exits.
- The GUI creates a synthetic demonstration incident; it is not connected to live staff incidents or a backend.
- The GUI currently exposes only demo creation and export preparation; full incident editing, action management, and status controls are available through the service API but are not yet represented as complete GUI workflows.
- No Staff Dashboard entry, menu registration, keybind, Forge event listener, or production permission enforcement is added.
- No local file persistence is implemented.
- Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.
- No changes to AlphaClient Core, `development`, Alpha Launcher, rank rules, or StaffMods permissions.
