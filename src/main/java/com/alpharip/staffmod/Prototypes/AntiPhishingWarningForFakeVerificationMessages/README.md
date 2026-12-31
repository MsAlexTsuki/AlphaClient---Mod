# Anti-Phishing Warning for Fake Verification Messages

## Purpose

A local, rule-based prototype for identifying chat messages that may be attempting to obtain account credentials or impersonate an official verification team.

The original idea API is preserved by `AntiPhishingWarningForFakeVerificationMessages`:
- `isEnabled()` and `setEnabled(boolean)`
- `shouldWarn(boolean asksForPasswordOrCode, boolean untrustedSender)`
- `recordWarning()` and `getWarningsIssued()`

## Detection model

The prototype evaluates an ephemeral `PhishingMessageContext` against a configurable rule set. The default rules look for:
- A sender explicitly marked as untrusted by the caller.
- Requests to send, share, provide, enter, or reply with a password.
- Requests for verification codes, one-time codes, OTPs, or authenticator codes.
- Messages combining claims of official staff/support authority with an account-verification request.
- Urgent threats involving account suspension, locking, deletion, or loss of access.

The rules are deterministic text heuristics, not a trained classifier or a reputation service. They can produce false positives and false negatives. The sender-trust value must come from a separately approved identity/trust source; this prototype does not decide who is trusted.

## Warning behavior

- Findings are assigned a severity: None, Low, Medium, High, or Critical.
- Password and verification-code requests are Critical.
- Impersonation combined with an untrusted sender is Critical.
- The minimum warning severity is configurable and defaults to Medium.
- A presenter interface defines the future chat/HUD warning boundary. The default presenter is intentionally a no-op.
- Warning history is bounded and stores message/sender identifiers, timestamp, severity, and signals only. It does not retain the original chat text.
- Listener callbacks are local and do not send data externally.

## Java file layout

- `AntiPhishingWarningForFakeVerificationMessages.java` — Entry point and compatibility facade for the original idea API.
- `PhishingMessageContext.java` — Ephemeral message and caller-supplied sender-trust context.
- `PhishingSignal.java` / `PhishingSeverity.java` — Detection signal and severity definitions.
- `PhishingAnalysis.java` — Immutable analysis result.
- `PhishingRule.java` / `PhishingRuleSet.java` / `DefaultPhishingRuleSet.java` — Rule contracts and default rule composition.
- `PhishingTextMatcher.java` — Shared normalization and phrase matching helpers.
- `UntrustedSenderRule.java` — Explicit sender-trust signal.
- `PasswordRequestRule.java` — Password-request heuristic.
- `VerificationCodeRequestRule.java` — Verification-code request heuristic.
- `VerificationImpersonationRule.java` — Official-team impersonation heuristic.
- `UrgentAccountThreatRule.java` — Urgent account-threat heuristic.
- `PhishingMessageAnalyzer.java` — Executes rules and derives severity.
- `PhishingWarningSettings.java` — Enablement and minimum-severity settings.
- `PhishingWarning.java` / `PhishingWarningHistory.java` — Privacy-conscious warning metadata and bounded local history.
- `PhishingWarningListener.java` / `PhishingWarningPresenter.java` — Local event and future UI adapter contracts.
- `PhishingWarningFormatter.java` — User-facing warning text.
- `PhishingWarningValidator.java` — Basic input/settings validation.
- `PhishingWarningService.java` — Coordinates analysis, filtering, history, presentation, and listeners.

## Scope boundaries

- No Minecraft chat event hook is registered.
- No chat message is intercepted automatically; a future approved adapter must provide the message context.
- No actual chat/HUD warning is rendered until a presenter is connected.
- No sender trust, rank, staff status, or permissions are resolved here.
- No external URL reputation checks, network calls, Supabase, remote persistence, telemetry, or raw-message logging are included.
- This prototype does not change AlphaClient Core, the `development` branch, Alpha Launcher, or existing rank/permission rules.
- The separate `SuspiciousChatLinkWarning` idea remains separate; this prototype focuses on credential requests and fake verification messages rather than link classification.

## Verification status

Source files and repository placement are the only verified results. Compilation, automated tests, Minecraft/Forge event integration, warning rendering, and in-game behavior have not been verified.
