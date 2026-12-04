create schema if not exists private;

create table private.alpha_coin_wallets (
    account_id uuid primary key references auth.users(id) on delete cascade,
    balance bigint not null default 0 check (balance >= 0),
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now()
);

create table private.alpha_coin_transactions (
    id uuid primary key default gen_random_uuid(),
    account_id uuid not null references private.alpha_coin_wallets(account_id) on delete cascade,
    transaction_type text not null check (transaction_type in ('credit', 'debit')),
    amount bigint not null check (amount <> 0),
    balance_after bigint not null check (balance_after >= 0),
    reference_id text,
    item_id text,
    description text not null default '',
    created_at timestamptz not null default now()
);

create unique index alpha_coin_transactions_reference_unique
    on private.alpha_coin_transactions (account_id, transaction_type, reference_id)
    where reference_id is not null;

create index alpha_coin_transactions_account_created_idx
    on private.alpha_coin_transactions (account_id, created_at desc);

alter table private.alpha_coin_wallets enable row level security;
alter table private.alpha_coin_transactions enable row level security;

revoke all on table private.alpha_coin_wallets from public, anon, authenticated, service_role;
revoke all on table private.alpha_coin_transactions from public, anon, authenticated, service_role;

create or replace function public.get_my_alpha_coins_wallet()
returns table (
    account_id uuid,
    balance bigint,
    updated_at timestamptz
)
language plpgsql
security definer
set search_path = ''
as $$
declare
    v_account_id uuid := auth.uid();
begin
    if v_account_id is null then
        raise exception 'Authentication required';
    end if;

    insert into private.alpha_coin_wallets (account_id)
    values (v_account_id)
    on conflict do nothing;

    return query
    select w.account_id, w.balance, w.updated_at
    from private.alpha_coin_wallets w
    where w.account_id = v_account_id;
end;
$$;

create or replace function public.get_my_alpha_coins_transactions(p_limit integer default 50)
returns table (
    id uuid,
    transaction_type text,
    amount bigint,
    balance_after bigint,
    reference_id text,
    description text,
    created_at timestamptz
)
language plpgsql
security definer
set search_path = ''
as $$
declare
    v_account_id uuid := auth.uid();
begin
    if v_account_id is null then
        raise exception 'Authentication required';
    end if;

    return query
    select t.id, t.transaction_type, t.amount, t.balance_after,
           t.reference_id, t.description, t.created_at
    from private.alpha_coin_transactions t
    where t.account_id = v_account_id
    order by t.created_at desc, t.id desc
    limit greatest(1, least(coalesce(p_limit, 50), 100));
end;
$$;

create or replace function public.spend_alpha_coins(
    p_request_id uuid,
    p_item_id text,
    p_amount bigint,
    p_description text default ''
)
returns jsonb
language plpgsql
security definer
set search_path = ''
as $$
declare
    v_account_id uuid := auth.uid();
    v_balance bigint;
    v_existing private.alpha_coin_transactions%rowtype;
    v_transaction_id uuid;
    v_next_balance bigint;
    v_created_at timestamptz;
    v_description text := coalesce(btrim(p_description), '');
begin
    if v_account_id is null then
        raise exception 'Authentication required';
    end if;
    if p_request_id is null then
        raise exception 'A payment request ID is required';
    end if;
    if p_item_id is null or p_item_id !~ '^[a-zA-Z0-9._:-]{1,120}$' then
        raise exception 'Invalid Alpha Store item ID';
    end if;
    if p_amount is null or p_amount <= 0 then
        raise exception 'Payment amount must be positive';
    end if;
    if length(v_description) > 200 then
        raise exception 'Payment description is too long';
    end if;

    insert into private.alpha_coin_wallets (account_id)
    values (v_account_id)
    on conflict do nothing;

    select w.balance into v_balance
    from private.alpha_coin_wallets w
    where w.account_id = v_account_id
    for update;

    select t.* into v_existing
    from private.alpha_coin_transactions t
    where t.account_id = v_account_id
      and t.transaction_type = 'debit'
      and t.reference_id = p_request_id::text
    limit 1;

    if found then
        if v_existing.amount <> -p_amount or v_existing.item_id is distinct from p_item_id then
            raise exception 'Payment request ID was already used for a different payment';
        end if;
        return jsonb_build_object(
            'status', 'already_processed',
            'transaction_id', v_existing.id,
            'account_id', v_account_id,
            'item_id', v_existing.item_id,
            'amount', p_amount,
            'balance', v_balance,
            'created_at', v_existing.created_at
        );
    end if;

    if v_balance < p_amount then
        return jsonb_build_object(
            'status', 'insufficient_funds',
            'transaction_id', null,
            'account_id', v_account_id,
            'item_id', p_item_id,
            'amount', p_amount,
            'balance', v_balance,
            'created_at', null
        );
    end if;

    v_next_balance := v_balance - p_amount;

    insert into private.alpha_coin_transactions (
        account_id, transaction_type, amount, balance_after,
        reference_id, item_id, description
    ) values (
        v_account_id, 'debit', -p_amount, v_next_balance,
        p_request_id::text, p_item_id, v_description
    ) returning id, created_at into v_transaction_id, v_created_at;

    update private.alpha_coin_wallets
    set balance = v_next_balance, updated_at = now()
    where account_id = v_account_id;

    return jsonb_build_object(
        'status', 'success',
        'transaction_id', v_transaction_id,
        'account_id', v_account_id,
        'item_id', p_item_id,
        'amount', p_amount,
        'balance', v_next_balance,
        'created_at', v_created_at
    );
end;
$$;

create or replace function private.credit_alpha_coins(
    p_account_id uuid,
    p_amount bigint,
    p_transaction_reference text,
    p_description text default ''
)
returns jsonb
language plpgsql
security definer
set search_path = ''
as $$
declare
    v_balance bigint;
    v_existing private.alpha_coin_transactions%rowtype;
    v_next_balance bigint;
    v_transaction_id uuid;
    v_description text := coalesce(btrim(p_description), '');
begin
    if p_account_id is null then
        raise exception 'Account ID is required';
    end if;
    if p_amount is null or p_amount <= 0 then
        raise exception 'Credit amount must be positive';
    end if;
    if p_transaction_reference is null or length(btrim(p_transaction_reference)) not between 1 and 160 then
        raise exception 'A transaction reference is required';
    end if;
    if length(v_description) > 200 then
        raise exception 'Credit description is too long';
    end if;

    insert into private.alpha_coin_wallets (account_id)
    values (p_account_id)
    on conflict do nothing;

    select w.balance into v_balance
    from private.alpha_coin_wallets w
    where w.account_id = p_account_id
    for update;

    select t.* into v_existing
    from private.alpha_coin_transactions t
    where t.account_id = p_account_id
      and t.transaction_type = 'credit'
      and t.reference_id = btrim(p_transaction_reference)
    limit 1;

    if found then
        if v_existing.amount <> p_amount then
            raise exception 'Transaction reference was already used for a different credit';
        end if;
        return jsonb_build_object(
            'status', 'already_processed',
            'transaction_id', v_existing.id,
            'account_id', p_account_id,
            'amount', p_amount,
            'balance', v_balance
        );
    end if;

    v_next_balance := v_balance + p_amount;
    if v_next_balance < v_balance then
        raise exception 'Wallet balance overflow';
    end if;

    insert into private.alpha_coin_transactions (
        account_id, transaction_type, amount, balance_after,
        reference_id, description
    ) values (
        p_account_id, 'credit', p_amount, v_next_balance,
        btrim(p_transaction_reference), v_description
    ) returning id into v_transaction_id;

    update private.alpha_coin_wallets
    set balance = v_next_balance, updated_at = now()
    where account_id = p_account_id;

    return jsonb_build_object(
        'status', 'success',
        'transaction_id', v_transaction_id,
        'account_id', p_account_id,
        'amount', p_amount,
        'balance', v_next_balance
    );
end;
$$;

revoke all on function public.get_my_alpha_coins_wallet() from public, anon, service_role;
revoke all on function public.get_my_alpha_coins_transactions(integer) from public, anon, service_role;
revoke all on function public.spend_alpha_coins(uuid, text, bigint, text) from public, anon, service_role;
grant execute on function public.get_my_alpha_coins_wallet() to authenticated;
grant execute on function public.get_my_alpha_coins_transactions(integer) to authenticated;
grant execute on function public.spend_alpha_coins(uuid, text, bigint, text) to authenticated;

revoke all on function private.credit_alpha_coins(uuid, bigint, text, text) from public, anon, authenticated, service_role;
