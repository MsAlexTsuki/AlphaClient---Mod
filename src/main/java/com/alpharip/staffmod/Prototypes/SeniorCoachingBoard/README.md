# Senior Coaching Board — Prototype

## Purpose

A standalone StaffOps prototype for recording structured coaching sessions and follow-ups. The workflow below is an interpretation of the idea name and the original foundation file; it is not an existing AlphaClient specification.

## Workflow represented

- Create a coaching record for a staff member and identify the coach.
- Categorize the session as Moderation, Communication, Procedure, Activity, Development, or Other.
- Record an observation, an optional action plan, an optional follow-up date, and an outcome.
- Track Open, Follow-up, and Completed states. Follow-up requires a valid date; Completed requires an outcome.
- Search records by staff member, coach, topic, observation, action plan, or outcome.
- Filter by status, review overdue follow-ups, edit records, and confirm deletion.
- Display counts for Open, Follow-up, Completed, and overdue records.

## Java files

| File | Responsibility |
|---|---|
| `SeniorCoachingBoard.java` | Preserves the original idea's enabled flag and string-record facade. |
| `CoachingAccess.java` | Deny-by-default boundary for the future real staff permission and module-toggle adapter. |
| `CoachingRecord.java` | Immutable validated record, topic/status enums, date checks, and overdue calculation. |
| `CoachingRecordFactory.java` | Creates records and updates them while preserving ID and creation time. |
| `CoachingRecordQuery.java` | Combines status and free-text filtering. |
| `CoachingRecordSummary.java` | Calculates status totals and overdue count for a snapshot. |
| `CoachingBoardSnapshot.java` | Immutable record-list and summary view model. |
| `CoachingRecordFormatter.java` | Produces the compact row label used by the GUI. |
| `CoachingStorage.java` | Versioned local JSON load/save with temporary-file replacement. |
| `CoachingRecordManager.java` | Loads, filters, sorts, adds, updates, deletes, and snapshots records. |
| `SeniorCoachingBoardModule.java` | Standalone controller, access gate, persistence facade, and screen opener. |
| `CoachingKeyHandler.java` | Optional unbound key adapter; registered only when explicitly requested. |
| `GuiSeniorCoachingBoard.java` | Board list, search, status filter, summary, details, scrolling, and confirmed deletion. |
| `GuiCoachingEditor.java` | Create/edit form, topic/status selection, validation, and unsaved-change confirmation. |

## Storage and safety

- The caller supplies the local JSON file path. The prototype does not assume or modify AlphaClient's production config path.
- Missing data starts as an empty board.
- Invalid, unsupported, oversized, or duplicate-ID data is rejected without replacing the source file.
- Writes use a temporary file and atomic replacement where the filesystem supports it.
- Memory is updated only after a successful save.
- Maximum retained records: 500.
- No Supabase, remote persistence, network calls, account lookup, or server-side data synchronization.

## Permission and rank boundary

No rank is hardcoded and no permission is granted by this prototype. `CoachingAccess.DENY_ALL` is the default. A future integration must supply the real Alpha permission and module-toggle adapter. The intended senior-staff scope still needs confirmation against the actual authorization policy; this prototype does not modify rank definitions or access rules.

## Integration boundary

- No changes to AlphaClient Core, `AlphaClient.java`, `AlphaModuleRegistry`, Staff Dashboard, or production GUI registration.
- No Mixin or automatic lifecycle registration.
- Construct `SeniorCoachingBoardModule` with an explicit file and approved `CoachingAccess` implementation, then expose `open()` from a separately approved host entry point.
- `registerKeyBinding()` is optional and explicit; constructing the module does not register events or key bindings.
- The prototype uses Minecraft 1.8.9 GUI classes and Forge key-binding APIs, plus Gson available to the Forge runtime. Actual build compatibility still needs verification.

## Verification status

**Not compiled or tested.** Source structure and package references were reviewed. Forge runtime behavior, GUI layout at different resolutions, JSON recovery, and permission integration remain unverified.
