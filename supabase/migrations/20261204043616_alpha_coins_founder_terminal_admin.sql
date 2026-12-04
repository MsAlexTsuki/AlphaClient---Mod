alter table private.alpha_coin_transactions
    add column if not exists created_by uuid references auth.users(id) on delete set null;

create or replace function public.alpha_coins_admin(
    p_action text,
    p_account text,
    p_amount bigint,
    p_reason text default null,
    p_request_id uuid default null
)
returns jsonb
language plpgsql
security definer
set search_path = ''
as $$
declare
    v_target_user uuid;
    v_target_name text;
    v_transaction_type text;
    v_signed_amount bigint;
    v_balance bigint;
    v_next_balance bigint;
    v_existing private.alpha_coin_transactions%rowtype;
    v_transaction_id uuid;
    v_created_at timestamptz;
    v_description text;
    v_reason text := nullif(btrim(coalesce(p_reason, '')), '');
begin
    perform private.alpha_level_require_founder();

    if p_action not in ('givecoins', 'takecoins', 'giveaway') then
        raise exception 'Unsupported AlphaCoins administration action.';
    end if;
    if p_account is null or length(btrim(p_account)) = 0 then
        raise exception 'Alpha Account is required.';
    end if;
    if p_amount is null or p_amount <= 0 then
        raise exception 'AlphaCoins amount must be a positive whole number.';
    end if;
    if p_request_id is null then
        raise exception 'A payment request ID is required.';
    end if;
    if p_action = 'giveaway' and (v_reason is null or length(v_reason) > 160) then
        raise exception 'Giveaway reason must contain 1-160 characters.';
    end if;

    begin
        v_target_user := btrim(p_account)::uuid;
        select p.username into v_target_name
        from public.profiles p
        where p.id = v_target_user;
    exception when invalid_text_representation then
        v_target_user := null;
    end;

    if v_target_user is null then
        select p.id, p.username into v_target_user, v_target_name
        from public.profiles p
        where lower(p.username) = lower(btrim(p_account))
        limit 1;
    end if;

    if v_target_user is null or v_target_name is null then
        raise exception 'Alpha Account not found.';
    end if;

    if p_action = 'takecoins' then
        v_transaction_type := 'debit';
        v_signed_amount := -p_amount;
        v_description := 'Founder removal';
    elsif p_action = 'giveaway' then
        v_transaction_type := 'credit';
        v_signed_amount := p_amount;
        v_description := 'Giveaway: ' || v_reason;
    else
        v_transaction_type := 'credit';
        v_signed_amount := p_amount;
        v_description := 'Founder grant';
    end if;

    insert into private.alpha_coin_wallets (account_id)
    values (v_target_user)
    on conflict (account_id) do nothing;

    select w.balance into v_balance
    from private.alpha_coin_wallets w
    where w.account_id = v_target_user
    for update;

    select t.* into v_existing
    from private.alpha_coin_transactions t
    where t.account_id = v_target_user
      and t.transaction_type = v_transaction_type
      and t.reference_id = p_request_id::text
    limit 1;

    if found then
        if v_existing.amount <> v_signed_amount
           or v_existing.description <> v_description
           or v_existing.created_by is distinct from auth.uid() then
            raise exception 'This AlphaCoins request ID was already used for a different operation.';
        end if;
        return jsonb_build_object(
            'status', 'already_processed',
            'action', p_action,
            'transaction_id', v_existing.id,
            'account_id', v_target_user,
            'alpha_account', v_target_name,
            'amount', p_amount,
            'balance', v_balance,
            'created_at', v_existing.created_at,
            'reason', v_reason
        );
    end if;

    if p_action = 'takecoins' and v_balance < p_amount then
        return jsonb_build_object(
            'status', 'insufficient_funds',
            'action', p_action,
            'account_id', v_target_user,
            'alpha_account', v_target_name,
            'amount', p_amount,
            'balance', v_balance
        );
    end if;

    if p_action = 'takecoins' then
        v_next_balance := v_balance - p_amount;
    else
        v_next_balance := v_balance + p_amount;
        if v_next_balance < v_balance then
            raise exception 'AlphaCoins wallet balance overflow.';
        end if;
    end if;

    insert into private.alpha_coin_transactions (
        account_id, transaction_type, amount, balance_after,
        reference_id, description, created_by
    ) values (
        v_target_user, v_transaction_type, v_signed_amount, v_next_balance,
        p_request_id::text, v_description, auth.uid()
    ) returning id, created_at into v_transaction_id, v_created_at;

    update private.alpha_coin_wallets
    set balance = v_next_balance, updated_at = now()
    where account_id = v_target_user;

    return jsonb_build_object(
        'status', 'success',
        'action', p_action,
        'transaction_id', v_transaction_id,
        'account_id', v_target_user,
        'alpha_account', v_target_name,
        'amount', p_amount,
        'balance', v_next_balance,
        'created_at', v_created_at,
        'reason', v_reason
    );
end;
$$;

revoke all on function public.alpha_coins_admin(text, text, bigint, text, uuid)
    from public, anon, service_role;
grant execute on function public.alpha_coins_admin(text, text, bigint, text, uuid)
    to authenticated;

insert into public.client_command_permission_catalog
    (permission_key, display_name, category, description)
values
    ('command.alphacoins', 'AlphaCoins Terminal', 'Commands',
     'Use Founder-only AlphaCoins administration commands in the protected Alpha Level terminal.')
on conflict (permission_key) do update set
    display_name = excluded.display_name,
    category = excluded.category,
    description = excluded.description;

insert into public.client_command_rank_permissions
    (rank_key, permission_key, enabled)
values ('founder', 'command.alphacoins', true)
on conflict (rank_key, permission_key) do update set
    enabled = true,
    updated_at = now();
