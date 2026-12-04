# AlphaCoins

AlphaCoins is a Supabase-backed account wallet and payment method.

## Data ownership

- The Supabase Auth UUID is the Alpha Account identifier.
- Wallet balances and transaction history are stored in the private Supabase schema.
- The client reads wallet and transaction data through authenticated RPCs.
- Purchases are processed atomically by Supabase and use a UUID request ID for idempotent retries.
- The client never writes a balance or transaction row directly.
- Founder coin administration is available inside the protected Alpha Level terminal.
- Founder grants, removals and giveaways are recorded in the same Supabase ledger, including the acting Founder; giveaway reasons are stored with the transaction.
- No local wallet provider, local balance cache, or local payment ledger is used.

## Runtime

`AlphaCoinsRuntime.initialize()` is called during AlphaClient startup after the community session service starts. Use `AlphaCoinsRuntime.getInstance()` to access the wallet and payment services. A valid Alpha Account session is required when making a request.

## Supabase RPCs

- `get_my_alpha_coins_wallet`
- `get_my_alpha_coins_transactions`
- `spend_alpha_coins`
- `alpha_coins_admin` (authenticated Founder only)

The shared terminal accepts these AlphaCoins commands:

- `/alphacoins givecoins <alpha account> <amount>`
- `/alphacoins takecoins <alpha account> <amount>`
- `/alphacoins giveaway <alpha account> <amount> <reason>`

The database creates a wallet lazily on the first wallet read or purchase. New wallets start at zero. The internal `private.credit_alpha_coins` helper is not exposed as a client-callable RPC. Founder administration uses a separate authenticated RPC wrapper that calls a private database function after checking both the verified Founder identity and the Founder-only `command.alphacoins` permission.

## Scope

This module provides wallet reads, transaction history, and AlphaCoins checkout. It does not add a Store GUI, catalogue, purchase fulfilment handlers, or an automatic XP/level reward source.
