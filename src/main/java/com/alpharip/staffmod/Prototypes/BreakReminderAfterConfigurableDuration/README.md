# Break Reminder After Configurable Duration

## Purpose

This prototype expands the original idea into a standalone, configurable break-reminder system. It tracks active session time, respects optional daily time windows, emits reminders, supports pause/resume/snooze/dismiss, records reminder history and persists settings locally.

## Source preservation

- `BreakReminderAfterConfigurableDuration.java` is copied byte-for-byte from the original idea.
- Its original package and four public fields are unchanged.
- Supporting implementation classes use `com.alpharip.staffmod.prototypes.breakreminder`.
- The original file is removed from `staffops/ideas/` only after the preserved copy and documentation are committed.

## Java file inventory

- **BreakReminderAfterConfigurableDuration.java** — Exact byte-for-byte copy of the original idea class, retaining its original package and four public configuration fields.
- **BreakReminderClock.java** — Defines a monotonic millisecond clock boundary for elapsed session timing.
- **SystemBreakReminderClock.java** — Provides monotonic elapsed time from System.nanoTime rather than wall-clock time.
- **BreakReminderSettings.java** — Immutable settings for enablement, reminder interval, snooze duration/count, daily schedule, file path and post-reminder reset behavior.
- **BreakReminderSettingsIssue.java** — Represents a field-specific settings validation problem.
- **BreakReminderSettingsValidation.java** — Provides an immutable list of validation issues and a validity result.
- **BreakReminderSettingsValidator.java** — Checks interval, snooze, snooze-count and schedule syntax limits.
- **BreakReminderScheduleWindow.java** — Models one daily time window, including windows that cross midnight.
- **BreakReminderSchedule.java** — Evaluates whether the current local time is within any configured window; an empty schedule means always active.
- **BreakReminderScheduleParser.java** — Parses semicolon-separated HH:mm-HH:mm daily schedule windows.
- **BreakReminderScheduleClock.java** — Separates local schedule time from monotonic elapsed-time measurement.
- **SystemBreakReminderScheduleClock.java** — Reads the host's current local time for schedule checks.
- **BreakReminderSessionStatus.java** — Defines idle, running, paused and stopped session states.
- **BreakReminderSession.java** — Tracks elapsed active time, pause/resume transitions and session timestamps.
- **BreakReminderTimerState.java** — Immutable timer snapshot for UI display and diagnostics.
- **BreakReminderEventType.java** — Enumerates session and reminder lifecycle events.
- **BreakReminderEvent.java** — Carries immutable event type, timestamp and message data.
- **BreakReminderListener.java** — Observer interface for host UI and logging integrations.
- **BreakReminderNotification.java** — Represents a UI-neutral break notification payload.
- **BreakReminderNotificationSink.java** — Defines the adapter boundary for launcher, HUD or desktop notifications.
- **BreakReminderHistoryEntry.java** — Records when a reminder was shown, snoozed or dismissed and the elapsed session duration.
- **BreakReminderHistoryStore.java** — Defines history append and snapshot operations.
- **InMemoryBreakReminderHistoryStore.java** — Provides bounded, synchronized in-memory history storage.
- **BreakReminderTimerEngine.java** — Implements deterministic session timing, schedule gating, due detection, snoozing, dismissal and settings updates.
- **BreakReminderService.java** — Coordinates timer transitions, tick-driven notifications, listener events and history records; it starts no thread.
- **BreakReminderSettingsStore.java** — Defines settings load/save persistence operations.
- **InMemoryBreakReminderSettingsStore.java** — Provides a process-local settings store with validation.
- **PropertiesBreakReminderSettingsStore.java** — Persists validated settings in a caller-selected local Properties file using a temporary replacement file.
- **BreakReminderDiagnostics.java** — Reports invalid settings and missing notification, persistence or host scheduler integrations.
- **BreakReminderModule.java** — Composes settings, timer, service and history components using injected notification output.
- **BreakReminderSettingsController.java** — Validates, saves and applies settings through one explicit update operation.
- **BreakReminderHistoryQuery.java** — Carries an optional reminder-action filter.
- **BreakReminderHistoryService.java** — Filters reminder history and provides action counts.
- **BreakReminderHistoryCsvExporter.java** — Exports history as CSV with escaped text values.
- **BreakReminderFacade.java** — Offers a compact UI-neutral API for host integrations.

## Main behavior

1. A host creates the module with a settings store and notification sink.
2. Settings are validated before they are saved or applied.
3. A session is started, paused, resumed or stopped through the facade/service.
4. The host periodically calls `tick()`; the prototype deliberately creates no background thread.
5. The timer measures active elapsed time using a monotonic clock.
6. If the interval has elapsed and the local-time schedule is active, one notification is emitted for that due event.
7. The user can snooze or dismiss. Snoozing is limited by configuration; dismissal either starts the next interval or suppresses further reminders for the current session according to settings.
8. Reminder history can be filtered and exported to CSV.

## Schedule format

Use semicolon-separated daily time windows in 24-hour `HH:mm-HH:mm` format:

- Empty string: reminders are allowed at all times.
- `09:00-17:30`: active during that daily window.
- `22:00-02:00`: active across midnight.
- `08:00-12:00;13:00-18:00`: two separate windows.

The schedule uses the host machine's local time zone. The elapsed timer uses a monotonic clock and is not affected by daylight-saving or wall-clock adjustments.

## Example

```java
BreakReminderNotificationSink sink = new BreakReminderNotificationSink() {
    @Override
    public void show(BreakReminderNotification notification) {
        // Connect this to a real launcher or in-game notification surface.
    }
};

BreakReminderModule module = BreakReminderModule.createLocal(
        new java.io.File("config/alpha-break-reminder.properties"), sink);

module.getService().start();

// Call periodically from a host-owned scheduler:
module.getService().tick();
```

## Boundaries and safety

- No background thread or scheduler is created. A host integration must call `tick()` periodically.
- No Forge event, Mixin, Minecraft client, launcher UI, HUD, sound or operating-system notification adapter is connected.
- Settings persistence is local Properties storage at a caller-provided path; reminder history is currently in-memory only.
- The prototype does not monitor real gameplay or infer whether the player is physically taking a break.
- The schedule is a daily local-time window, not a weekday/holiday calendar.
- No Supabase, network service, AlphaClient Core, `development` branch, AlphaLauncher, rank or staff-permission integration was added.
- The original idea's `filePath` field is preserved as-is in the original class; the expanded settings store receives its file path explicitly from the host.
- No compilation or automated tests were run. Java 8 / Forge 1.8.9 runtime compatibility and actual in-game behavior remain unverified.

## Verification

Repository verification checks the Java file inventory, dedicated and central documentation, original-source preservation and removal from `staffops/ideas/`. This is not a substitute for compilation or runtime tests.
