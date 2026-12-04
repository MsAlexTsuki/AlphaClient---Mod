# AlphaCoins

AlphaCoins is a Supabase-backed account wallet and payment method.

## Data ownership

- The Supabase Auth UUID is the Alpha Account identifier.
- Wallet balances and transaction history are stored in the private Supabase schema.
- The client reads wallet and transaction data through authenticated RPCs.
- Purchases are processed atomically by Supabase and use a UUID request ID for idempotent retries.
- The client never writes a balance or transaction row directly.
- No local wallet provider, local balance cache, or local payment ledger is used.

## Runtime

`AlphaCoinsRuntime.initialize()` is called during AlphaClient startup after the community session service starts. Use `AlphaCoinsRuntime.getInstance()` to access the wallet and payment services. A valid Alpha Account session is required when making a request.

## Supabase RPCs

- `get_my_alpha_coins_wallet`
- `get_my_alpha_coins_transactions`
- `spend_alpha_coins`

The database creates a wallet lazily on the first wallet read or purchase. New wallets start at zero. Credits are handled by a private database helper and are not exposed as a client-callable RPC.

## Scope

This module provides wallet reads, transaction history, and AlphaCoins checkout. It does not add a Store GUI, catalogue, purchase fulfilment handlers, or an automatic XP/level reward source.
