# Alpha Level System

## Local prototype storage

The local prototype stores its data below:

`config/alphaclient/alpha-level/`

`LocalAlphaLevelStorage.inGameDirectory()` creates the three file-backed stores:

- `xp-ledger.json` — XP awards and idempotency IDs
- `challenge-progress.json` — per-account challenge progress
- `level-rewards.json` — level reward IDs and per-account delivery markers

The storage classes implement the existing `XpLedger`, `ChallengeProgressStore`, and `LevelRewardStore` interfaces. They can therefore be replaced later by Supabase-backed implementations without changing the progression, challenge, or reward-service contracts.

Example construction:

```java
LocalAlphaLevelStorage storage = LocalAlphaLevelStorage.inGameDirectory();
XpLedger xpLedger = storage.getXpLedger();
ChallengeProgressStore challengeProgress = storage.getChallengeProgress();
LevelRewardStore rewardStore = storage.getLevelRewards();
```

Use a stable Alpha account identifier for every account-scoped operation. Do not use a Minecraft username as the permanent account key.

## Current limitations

- These files are local to one Minecraft installation and are not shared with the Launcher or other devices.
- The stores are implemented but still need to be supplied during application startup; the prototype does not silently replace the existing in-memory composition.
- Level-up reward dispatch is still an explicit host call through `AlphaLevelSystem.grantLevelRewards(accountId, reachedLevel)`; automatic progression-event wiring is pending.
- The actual AlphaPerms ID provider and Founder/account administration adapters remain host integration work.
- No Supabase connection or schema changes are part of this local-storage implementation.

The JSON files are written through a temporary file and replace operation to reduce the chance of partially written data. Keep backups before manually editing or deleting them.
