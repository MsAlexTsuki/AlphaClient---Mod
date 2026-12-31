# Detection Center Core

The Core is the shared infrastructure for all 54 feature prototypes.

## Existing Core Java files
- **DetectionCenter.java** — composition root; creates one bounded event bus, registers all feature modules, creates the cross-feature workspace and exposes the registry, bus, modules and recent events.
- **DetectionCenterBus.java** — bounded synchronized event history and listener fan-out.
- **DetectionCenterDescriptor.java** — immutable module ID and category metadata.
- **DetectionCenterEvent.java** — immutable event envelope with ID, module, type, caller timestamp and filtered payload.
- **DetectionCenterListener.java** — observer contract.
- **DetectionCenterModule.java** — common validation and event-publication base class.
- **DetectionCenterPrivacyFilter.java** — basic redaction of obvious secret-like key/value strings.
- **DetectionCenterRegistry.java** — ordered module registration, lookup and ID-based dispatch.
- **DetectionCenterValidationResult.java** — typed accepted/rejected result.
- **DetectionCenterValidator.java** — shared event-envelope validation.

## Expanded workspace Java files
- **DetectionCenterWorkspace.java** — subscribes to the shared bus, indexes accepted events from every feature, supports cross-module/type/text search, returns recent events, exposes registered modules and can detach from the bus.
- **DetectionCenterWorkspaceSnapshot.java** — immutable cross-feature totals, first/last timestamps and counts by module and event type.

## Coordinated signal-to-alert workflow
- **DetectionCenterWorkflow.java** — composes 16 typed feature modules and coordinates capture policy, blacklist/whitelist/ignore checks, SHA-256 fingerprint deduplication, per-identifier cooldown, score severity, repeat-count escalation, suppression, routing, alert creation and downstream audit records. Every accepted module publication is indexed by the shared workspace.
- **DetectionCenterWorkflowPolicy.java** — immutable caller-supplied include/exclude lists, identifier policies, cooldown/suppression windows, escalation thresholds and severity destinations. The default policy is permissive, does not invent player lists or routing destinations, and leaves repeat-count escalation inactive until the caller supplies thresholds.
- **DetectionCenterWorkflowResult.java** — immutable outcome with status, reason, fingerprint, severity, destination, occurrence count and completed workflow stages.

`DetectionCenter.getWorkflow()` exposes the coordinator. Call `processSignal(...)` to run a signal through the complete prototype workflow. The policy's whitelist requirement is opt-in; identifier lists and suppression windows are supplied by the caller. Cooldown state is derived from previously accepted workflow records in the local repository.

The workspace indexes only events explicitly supplied by callers. It does not collect Minecraft events automatically or decide whether a player cheated. No Alpha rank/permission logic is changed. Storage is in-memory; privacy redaction is basic; no Supabase, network transport, GUI or production game hooks are included.


## Investigation preparation workflow
- **DetectionCenterInvestigationWorkflow.java** — joins evidence candidate matching, replay-link resolution, screenshot-reference validation, timeline filtering, configurable privacy redaction, in-memory CSV preparation, checklist progress, replay interpolation and review-mode checks.
- **DetectionCenterInvestigationRequest.java** — immutable caller-supplied case ID, time range, evidence/replay/screenshot references, checklist state, replay samples, review mode and redaction keys.
- **DetectionCenterInvestigationResult.java** — immutable prepared evidence/timeline collections, resolved replay reference, screenshot-reference validity, checklist completion, interpolated replay value, review permissions and CSV text.

Call `DetectionCenter.getInvestigationWorkflow().prepare(request)`. The workflow only assembles caller-supplied/local prototype data. A screenshot reference is validated, not captured; a replay reference is resolved from the local replay-link repository, not downloaded; CSV is returned as text, not written to disk. Review-mode flags describe whether the supplied mode and confirmation permit editing/finalization; no external review action is executed.
