# AlphaCoins

Location: `src/main/java/com/alpharip/staffmod/Prototypes/AlphaCoins/`  
Branch: `mod-ideas`

## Overhaul scope

AlphaCoins is being rebuilt as the shared currency/economy foundation intended to support earning coins through gameplay and spending them on Alpha products later. This branch contains a standalone prototype only. It does not modify AlphaClient `development`, Alpha Launcher, Cosmetics Store, or Supabase.

The existing command handler is preserved. Its balance, challenges, account lookup, give/take, Owner/Founder limits, aliases, and test command remain in `AlphaCoinsCommands.java`.

## Current structure

- `AlphaCoinsCommands.java` — preserved command parser and permission/rate-limit rules.
- `CORE/` — profile wallet, transaction ledger, currency service and versioned persistence.
- `AlphaCoinsDailyChallenges/` — existing daily GUI/model API; `DailyChallengeManager` now delegates to the new period engine.
- `alphacoinsplaytime/` — compatibility API and Forge tick adapter; the API delegates to the new playtime engine.
- `engine/` — new period-aware economy and progression engine.

## CORE overhaul

- `CORE/AlphaCoinsCore.java` — one active profile wallet, guarded profile switching, transactional credit/debit persistence and service facade.
- `CORE/AlphaCoinService.java` — shared API for balance, transactions, credits and spending. Keyed credits are idempotent.
- `CORE/AlphaCoinWallet.java` — balance, bounded recent transaction history and persisted processed-reward keys.
- `CORE/AlphaCoinTransaction.java` — immutable ledger entry with optional idempotency key.
- `CORE/AlphaCoinStorage.java` — version 2 wallet format, atomic file replacement, processed-key persistence and version 1 wallet migration.
- `CORE/AlphaCoin.java` — currency metadata and positive amount validation.

A keyed reward can safely be retried after a reward-state save failure without crediting the wallet twice. The recent transaction view is capped at 250 entries; processed keys are persisted separately from that bounded history.

## Challenge engine

- `engine/ChallengePeriod.java` — Daily, Weekly, Monthly and Lifetime period identifiers.
- `engine/ChallengePeriodClock.java` — period keys and next-reset calculation using `Europe/Amsterdam`; Java timezone rules account for CET/CEST.
- `engine/ChallengeDefinition.java` — reusable challenge definition with metric, period, target and reward.
- `engine/ChallengeProgress.java` — independent progress and claim state for a definition and period key.
- `engine/ChallengeEngine.java` — separate Daily, Weekly and Monthly progress files, automatic period rollover, metric updates and idempotent claims.
- The daily engine imports the existing deterministic four-category rotation from `DailyChallengeCatalog`.
- Weekly and Monthly definitions can be registered through `ChallengeEngine.register(ChallengeDefinition)`; their progress and claim state are stored separately. No new weekly/monthly reward amounts have been invented in this overhaul.
- `AlphaCoinsDailyChallenges/DailyChallengeManager.java` is a compatibility facade. The existing Daily Challenges GUI and command handler continue to use its API while daily progress is stored by the new engine.

## Leaderboards

- `engine/LeaderboardService.java` stores earned-coin totals by profile and period.
- Daily, Weekly, Monthly and Lifetime rankings can be queried with `getLeaderboard(period, periodKey)`.
- Challenge and new-engine playtime rewards update period and lifetime scores with idempotent score markers.
- These rankings include profiles recorded on the same local installation only. They are not global or cross-device leaderboards; that requires the future account-backed service and is deliberately outside this prototype scope.

## Playtime rewards

- `engine/PlaytimeRewardEngine.java` tracks active in-world time and uses the shared CORE wallet.
- Existing reward amounts are retained: 5 coins per completed 24 active hours; 50 coins per completed 10 active days; one-time milestones at 30/90/180/270/365 active days award 100/300/800/1,200/2,400 coins.
- Stable transaction keys prevent duplicate wallet credits when reward markers need to be retried.
- `AlphaCoinsPlaytime.java` is now a compatibility facade used by the existing Forge event handler/module; reward calculation and wallet credits are delegated to `engine/PlaytimeRewardEngine.java`. The old `PlaytimeRewardStorage.java` remains as unused legacy source.

## System entry point

- `engine/AlphaCoinsEngine.java` — activates the shared wallet, challenge engine, leaderboard service and new playtime reward engine for one profile.
- Use the engine's `getChallenges()`, `getLeaderboards()` and `getPlaytime()` services rather than creating duplicate wallets or reward trackers.
- Register weekly/monthly definitions with `getChallenges().register(...)` before relying on those periods.

## Existing commands — preserved

`AlphaCoinsCommands.java` was not rewritten as part of the overhaul.

- `/acoins`, `/alphacoins`, and `/alphaclient:Alphacoins` — own balance.
- `challenges` and the existing `challanges` spelling — active daily challenges.
- `check <alpha account>` — account lookup through the existing gateway.
- `give <alpha account> <amount>` — ordinary give, limited to 200 coins per issuer in a rolling 48-hour window.
- `give OW <alpha account> <amount>` and `take OW <alpha account> <amount>` — Owner/Founder-only, maximum 1,200 coins per command.
- `challengesc <task-id>` — existing challenge progress test command.

The command handler is still a prototype adapter and is not registered with Minecraft. Its `AccountGateway` remains an interface for future account-backed operations. The normal-give 48-hour limiter remains in-memory, as in the preserved implementation.

## Storage

- Wallet: `config/alphaclient/alphacoins/<profile>.properties`
- Period challenges: `config/alphaclient/alphacoins/challenges/<profile>/<period>-<period-key>.properties`
- Leaderboards: `config/alphaclient/alphacoins/leaderboards/<profile>.properties`
- New playtime rewards: `config/alphaclient/alphacoins/playtime-v2/<profile>.properties`

The old wallet in the Daily Challenges properties file is still used as a one-time migration source when no CORE wallet exists. Old daily challenge progress is not migrated into the new period-specific challenge files.

## Explicitly outside this prototype

- No Supabase, remote API, account synchronization, cross-device wallet or global leaderboard.
- No Launcher or AlphaClient `development` integration.
- No Cosmetics Store purchase/debit integration.
- No command registration or live AlphaClient menu integration.
- No claim that this code has been compiled or runtime-tested. GitHub source updates were made; a project build has not been run in this environment.

## Period-aware challenge interface update

- `AlphaCoinsDailyChallenges/DailyChallengeManager.java` now exposes registration, progress retrieval and reward claiming for Daily, Weekly and Monthly periods through the same `ChallengeEngine`.
- The existing Forge activity handler already reports its supported metrics through this manager, so registered definitions for any period can consume the same activity events.
- Profile activation now returns immediately when the same profile is already active. This prevents the client-tick activity handler from reloading and rewriting the challenge state on every tick.
- `AlphaCoinsDailyChallenges/DailyChallengesGui.java` now contains Daily, Weekly and Monthly challenge tabs plus Daily, Weekly, Monthly and Lifetime leaderboard views.
- The GUI displays the active period key/reset time, progress, reward amount, claim action and locally recorded leaderboard entries.
- Weekly and Monthly tabs intentionally display an empty-state message until definitions are registered. No challenge targets or reward amounts were invented.
