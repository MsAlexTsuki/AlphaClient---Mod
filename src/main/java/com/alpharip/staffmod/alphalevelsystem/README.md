# Alpha Level System

## Local prototype storage

The local prototype stores its data below:

`config/alphaclient/alpha-level/`

- `xp-ledger.json` — XP awards and idempotency IDs
- `level-rewards.json` — level reward IDs and per-account delivery markers

The storage classes implement the existing `XpLedger` and `LevelRewardStore` interfaces. They can therefore be replaced later by account-backed implementations without changing the progression or reward-service contracts.

Example construction:

```java
LocalAlphaLevelStorage storage = LocalAlphaLevelStorage.inGameDirectory();
XpLedger xpLedger = storage.getXpLedger();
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


## Founder administration terminal

The `/alphalevel open` client command opens the protected Founder terminal. The terminal executes the following commands internally:

- `set <alpha account> <level>` (alias: `setlevel`)
- `reset <alpha account>` (alias: `resetlevel`)
- `givexp <alpha account> <amount>`
- `takexp <alpha account> <amount>`
- `setreward <level> <id>`
- `takereward <level> <id>`
- `list`
- `newlevel <new level> <id>`
- `rewardlist`

Account XP and catalogue operations use the existing Founder-protected Supabase RPC functions. The client checks the active verified Founder session before opening the terminal and before issuing administrative RPC calls.

### Supported reward IDs

Use these formats with `setreward <level> <id>`:

- `rank:<rank_key>` — adds the matching existing community rank to the account. Existing ranks are preserved and the normal highest-rank display/permission rules continue to apply. `founder` is explicitly rejected because Founder is exclusive.
- `alphacoins:<amount>` — credits the specified positive whole-number amount to the account's Supabase AlphaCoins wallet and records the credit in the existing transaction ledger.
- `cosmetic:<cosmetic_id>` — adds ownership of the matching cosmetic ID from the Cosmetics catalog. The terminal checks the ID against the loaded catalog before saving it. It does not automatically equip the cosmetic.
- An unprefixed ID remains an AlphaPerms module ID for backwards compatibility.

Examples:

```text
setreward 5 rank:scout
setreward 10 alphacoins:500
setreward 15 cosmetic:aurora_cape
```

Pending rewards are checked during authenticated Alpha Account synchronization. Every configured reward for a level the account has reached is delivered through Supabase and recorded in `alpha_level_reward_grants`. AlphaCoins credits use a stable transaction reference, while rank and cosmetic grants are idempotent. Rewards that cannot be resolved remain pending and are not marked as granted.

The local `LevelRewardService` and JSON stores described above remain a separate prototype. The production terminal reward catalogue and delivery path use Supabase.
