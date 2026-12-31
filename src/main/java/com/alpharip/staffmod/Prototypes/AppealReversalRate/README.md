# Appeal Reversal Rate Prototype

## Purpose
Calculates the share of recorded finalized appeal outcomes that are explicitly marked as reversed.

## Calculation contract
- Denominator: every valid record accepted by this prototype.
- Numerator: accepted records whose `reversed` field is `true`.
- Rate: `reversed / total * 100`.
- Empty datasets report no data; the numeric rate is zero.
- Approval or reopening alone is not inferred to mean reversal. The caller supplies the finalized outcome flag.
- Category breakdowns use the same calculation within each category.
- Trend data types are present, but period-bucket aggregation is not implemented and the returned trend is empty.

## Java files
- `AppealReversalAnalysis.java`
- `AppealReversalBreakdown.java`
- `AppealReversalClock.java`
- `AppealReversalEvent.java`
- `AppealReversalEventType.java`
- `AppealReversalFilter.java`
- `AppealReversalFormatter.java`
- `AppealReversalHistory.java`
- `AppealReversalQuery.java`
- `AppealReversalRate.java`
- `AppealReversalRecord.java`
- `AppealReversalRepository.java`
- `AppealReversalResult.java`
- `AppealReversalService.java`
- `AppealReversalSettings.java`
- `AppealReversalStatistics.java`
- `AppealReversalTrend.java`
- `AppealReversalTrendPoint.java`
- `AppealReversalValidator.java`
- `AppealReversalWindow.java`
- `InMemoryAppealReversalRepository.java`
- `SystemAppealReversalClock.java`

## Boundaries and verification
Prototype only. Data is supplied by callers and stored in memory. It is not connected to the appeal system, AppealDecisionLog, AppealReviewWorkspace, AppealReopen, a database, Supabase, network services, a GUI, Forge events, or live Minecraft state. Reviewer IDs are not authenticated. No staff permission or rank rules are changed. Compilation, automated tests, and in-game behavior have not been verified.
