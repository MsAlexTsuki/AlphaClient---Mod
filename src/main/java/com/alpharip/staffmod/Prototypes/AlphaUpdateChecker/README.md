# Alpha Update Checker

## Purpose
A standalone StaffOps prototype that checks a configured release manifest against the locally supplied client version. The original idea file contained only an enabled flag and a string-record list; this expansion preserves that public behavior and adds explicit update-checking boundaries.

## Java components
- `AlphaUpdateChecker.java` — Public facade; preserves the original enabled-state and record-list methods.
- `UpdateCheckRequest.java` / `UpdateCheckConfiguration.java` — Request limits, current version, selected channel, and externally supplied manifest endpoints.
- `UpdateChannel.java` — Stable and beta release channels.
- `Version.java` — Numeric dotted-version comparison with a simple prerelease suffix.
- `ManifestTransport.java` / `UrlConnectionManifestTransport.java` — Replaceable transport and HTTPS-only bounded HTTP manifest retrieval. Redirects are disabled.
- `UpdateManifestParser.java` / `UpdateManifest.java` — Parses a Java-properties release manifest into immutable release metadata.
- `UpdateManifestClient.java` — Validates HTTPS endpoints and retrieves/parses the manifest.
- `UpdateCheckerService.java` — Compares installed and latest versions and determines whether an update is available, required, or unnecessary.
- `UpdateCheckStatus.java` / `UpdateCheckResult.java` — Typed result state and details.
- `UpdatePolicy.java` — Controls whether beta-channel checks are permitted.
- `UpdateCheckCoordinator.java` — Applies channel policy and records bounded check history.
- `UpdateCheckHistory.java` — Local in-memory history.
- `UpdateAvailability.java` / `UpdateResultMapper.java` — UI-neutral availability mapping.
- `UpdateCheckFormatter.java` — Human-readable status formatting.

## Manifest format
The endpoint must return UTF-8 Java-properties text, for example:

```properties
latestVersion=1.2.0
channel=stable
minimumSupportedVersion=1.0.0
downloadUrl=https://downloads.example.invalid/alphaclient/1.2.0
releaseNotes=Bug fixes and performance improvements
publishedAt=2026-12-27
```

The example host is a reserved placeholder and is not a real update endpoint. The prototype does not contain a production URL.

## Safety and behavior
- No request is made until a caller explicitly invokes a check with a configured request.
- Manifest and download URLs must use HTTPS; URL user-info is rejected and redirects are not followed.
- Network connect/read timeouts and a maximum manifest size are caller-configurable.
- The manifest is metadata only. This prototype does not download, install, replace, or execute updates.
- Stable and beta channel selection is explicit. A policy can reject beta checks.
- Check history and the facade's compatibility records are process-local only.
- Version parsing supports numeric dotted components and a basic prerelease suffix; it is not a complete implementation of every semantic-versioning edge case.

## Integration still required
- Define and host the official stable/beta manifest endpoints.
- Decide how the installed client version is obtained from the real AlphaClient build.
- Connect the checker to an approved UI/notification lifecycle and choose when checks should occur.
- Decide whether release metadata needs cryptographic signatures and implement verification before trusting a production manifest.
- Add tests for version comparison, malformed manifests, URL validation, timeouts, oversized responses, channel policy, and server failures.
- Verify Java 8 / project build compatibility and runtime behavior in Minecraft 1.8.9 with Forge 11.15.1.2318.

## Boundaries
No update download or installation, background scheduler, GUI, production endpoint, signature verification, persistent storage, Supabase, telemetry, AlphaClient Core integration, `development` changes, Alpha Launcher changes, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.
