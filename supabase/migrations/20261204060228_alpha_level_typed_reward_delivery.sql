-- Adds typed Alpha Level reward delivery for community ranks, AlphaCoins and cosmetics.
-- Existing unprefixed IDs continue to use the AlphaPerms module grant path.

create or replace function private.alpha_level_deliver_reward(
  p_level integer,
  p_reward_id text,
  p_transaction_id text
)
returns jsonb
language plpgsql
security definer
set search_path = ''
as $function$
declare
  v_user_id uuid := auth.uid();
  v_total_xp bigint;
  v_reward_type text;
  v_rank_key text;
  v_coin_amount bigint;
  v_balance bigint;
  v_next_balance bigint;
  v_existing private.alpha_coin_transactions%rowtype;
  v_cosmetic_id text;
  v_mod_category text;
  v_inserted integer := 0;
  v_result jsonb;
  v_description text;
begin
  if v_user_id is null then
    raise exception 'Sign in to your Alpha Account.' using errcode = '42501';
  end if;

  if p_level is null or p_level < 1
     or p_reward_id is null or length(btrim(p_reward_id)) not between 1 and 200
     or p_transaction_id is null or length(btrim(p_transaction_id)) not between 1 and 500 then
    raise exception 'Invalid AlphaLevels reward delivery request.';
  end if;

  perform pg_advisory_xact_lock(hashtext(v_user_id::text), hashtext(p_level::text || ':' || p_reward_id));

  if exists (
    select 1
    from public.alpha_level_reward_grants
    where user_id = v_user_id and level = p_level and reward_id = p_reward_id
  ) then
    return jsonb_build_object('granted', true, 'already_granted', true, 'reward_id', p_reward_id);
  end if;

  if not exists (
    select 1 from public.alpha_level_rewards
    where level = p_level and reward_id = p_reward_id
  ) then
    raise exception 'Reward is not configured for this level.';
  end if;

  select total_xp into v_total_xp
  from public.alpha_level_profiles
  where user_id = v_user_id;

  if private.alpha_level_level_for_xp(coalesce(v_total_xp, 0)) < p_level then
    raise exception 'This Alpha Account has not reached the reward level.';
  end if;

  if left(lower(p_reward_id), 5) = 'rank:' then
    v_reward_type := 'rank';
    v_rank_key := lower(btrim(substring(p_reward_id from 6)));

    if v_rank_key = 'founder' then
      return jsonb_build_object('granted', false, 'reason', 'Founder rank is reserved and cannot be granted as a level reward.');
    end if;

    if v_rank_key !~ '^[a-z0-9_]{1,64}$'
       or not exists (select 1 from public.community_ranks where rank_key = v_rank_key) then
      return jsonb_build_object('granted', false, 'reason', 'Unknown community rank reward ID.');
    end if;

    insert into public.profile_ranks(profile_id, rank_key, assigned_by)
    values (v_user_id, v_rank_key, v_user_id)
    on conflict (profile_id, rank_key) do nothing;
    get diagnostics v_inserted = row_count;

    update public.profiles p
    set rank_key = (
      select cr.rank_key
      from public.profile_ranks pr
      join public.community_ranks cr on cr.rank_key = pr.rank_key
      where pr.profile_id = v_user_id
      order by cr.sort_order asc, pr.assigned_at asc, cr.rank_key asc
      limit 1
    )
    where p.id = v_user_id
      and p.is_founder is not true
      and p.rank_key <> 'founder';

    v_result := jsonb_build_object(
      'granted', true,
      'already_assigned', v_inserted = 0,
      'rank_key', v_rank_key
    );

  elsif left(lower(p_reward_id), 11) = 'alphacoins:' then
    v_reward_type := 'alphacoins';

    if substring(p_reward_id from 12) !~ '^[0-9]{1,18}$' then
      return jsonb_build_object('granted', false, 'reason', 'AlphaCoins reward ID must contain a positive whole-number amount.');
    end if;

    begin
      v_coin_amount := substring(p_reward_id from 12)::bigint;
    exception when numeric_value_out_of_range then
      return jsonb_build_object('granted', false, 'reason', 'AlphaCoins reward amount is too large.');
    end;

    if v_coin_amount <= 0 then
      return jsonb_build_object('granted', false, 'reason', 'AlphaCoins reward amount must be positive.');
    end if;

    insert into private.alpha_coin_wallets(account_id)
    values (v_user_id)
    on conflict (account_id) do nothing;

    select balance into v_balance
    from private.alpha_coin_wallets
    where account_id = v_user_id
    for update;

    v_description := 'Alpha Level reward ' || p_level || ': ' || p_reward_id;

    select * into v_existing
    from private.alpha_coin_transactions
    where account_id = v_user_id
      and transaction_type = 'credit'
      and reference_id = p_transaction_id
    limit 1;

    if found then
      if v_existing.amount <> v_coin_amount
         or v_existing.item_id is distinct from p_reward_id
         or v_existing.description <> v_description then
        raise exception 'AlphaCoins reward transaction ID was already used for a different operation.';
      end if;
      v_result := jsonb_build_object(
        'granted', true,
        'already_processed', true,
        'amount', v_coin_amount,
        'balance', v_balance
      );
    else
      if v_balance > 9223372036854775807::bigint - v_coin_amount then
        raise exception 'AlphaCoins wallet balance overflow.';
      end if;

      v_next_balance := v_balance + v_coin_amount;

      insert into private.alpha_coin_transactions(
        account_id, transaction_type, amount, balance_after,
        reference_id, item_id, description, created_by
      ) values (
        v_user_id, 'credit', v_coin_amount, v_next_balance,
        p_transaction_id, p_reward_id, v_description, v_user_id
      );

      update private.alpha_coin_wallets
      set balance = v_next_balance, updated_at = now()
      where account_id = v_user_id;

      v_result := jsonb_build_object(
        'granted', true,
        'already_processed', false,
        'amount', v_coin_amount,
        'balance', v_next_balance
      );
    end if;

  elsif left(lower(p_reward_id), 9) = 'cosmetic:' then
    v_reward_type := 'cosmetic';
    v_cosmetic_id := lower(btrim(substring(p_reward_id from 10)));

    if v_cosmetic_id !~ '^[a-z0-9._-]{1,100}$' then
      return jsonb_build_object('granted', false, 'reason', 'Invalid cosmetic reward ID.');
    end if;

    insert into public.cosmetic_ownership(user_id, cosmetic_id)
    values (v_user_id, v_cosmetic_id)
    on conflict (user_id, cosmetic_id) do nothing;
    get diagnostics v_inserted = row_count;

    v_result := jsonb_build_object(
      'granted', true,
      'already_owned', v_inserted = 0,
      'cosmetic_id', v_cosmetic_id
    );

  else
    -- Backwards-compatible path: unprefixed IDs are AlphaPerms module IDs.
    v_reward_type := 'alphaperms';

    select category_key into v_mod_category
    from public.client_mods
    where mod_id = p_reward_id and enabled is true;

    if v_mod_category is null or v_mod_category = 'founder' then
      return jsonb_build_object('granted', false, 'reason', 'Reward ID is not an eligible AlphaPerms module.');
    end if;

    if exists (
      select 1 from public.client_mod_user_overrides
      where user_id = v_user_id and mod_id = p_reward_id and effect = 'deny'
        and revoked_at is null and (expires_at is null or expires_at > now())
    ) then
      return jsonb_build_object('granted', false, 'reason', 'An active AlphaPerms denial prevents this reward.');
    end if;

    insert into public.client_mod_user_overrides(user_id, mod_id, effect, reason, granted_by)
    values (v_user_id, p_reward_id, 'allow', 'AlphaLevels level ' || p_level || ' reward', v_user_id);

    v_result := jsonb_build_object('granted', true, 'already_granted', false, 'mod_id', p_reward_id);
  end if;

  insert into public.alpha_level_reward_grants(user_id, level, reward_id)
  values (v_user_id, p_level, p_reward_id)
  on conflict (user_id, level, reward_id) do nothing;

  return coalesce(v_result, '{}'::jsonb) || jsonb_build_object(
    'reward_type', v_reward_type,
    'level', p_level,
    'reward_id', p_reward_id
  );
end;
$function$;

create or replace function private.alpha_level_admin_catalog(
  p_action text,
  p_level integer,
  p_reward_id text default null,
  p_level_id text default null
)
returns jsonb
language plpgsql
security definer
set search_path = ''
as $function$
declare
  v_rank_key text;
  v_coin_amount bigint;
  v_cosmetic_id text;
begin
  perform private.alpha_level_require_founder();

  if p_level is null or p_level < 1 then
    raise exception 'Level must be at least 1.';
  end if;

  if p_action = 'setreward' then
    if p_reward_id is null or length(btrim(p_reward_id)) not between 1 and 200 then
      raise exception 'Reward ID is required and must be at most 200 characters.';
    end if;

    if left(lower(btrim(p_reward_id)), 5) = 'rank:' then
      v_rank_key := lower(btrim(substring(btrim(p_reward_id) from 6)));
      if v_rank_key = 'founder' then
        raise exception 'Founder rank is reserved and cannot be assigned as a level reward.';
      end if;
      if v_rank_key !~ '^[a-z0-9_]{1,64}$'
         or not exists (select 1 from public.community_ranks where rank_key = v_rank_key) then
        raise exception 'Unknown community rank reward ID.';
      end if;
    elsif left(lower(btrim(p_reward_id)), 11) = 'alphacoins:' then
      if substring(btrim(p_reward_id) from 12) !~ '^[0-9]{1,18}$' then
        raise exception 'AlphaCoins reward ID must contain a positive whole-number amount.';
      end if;
      begin
        v_coin_amount := substring(btrim(p_reward_id) from 12)::bigint;
      exception when numeric_value_out_of_range then
        raise exception 'AlphaCoins reward amount is too large.';
      end;
      if v_coin_amount <= 0 then
        raise exception 'AlphaCoins reward amount must be positive.';
      end if;
    elsif left(lower(btrim(p_reward_id)), 9) = 'cosmetic:' then
      v_cosmetic_id := lower(btrim(substring(btrim(p_reward_id) from 10)));
      if v_cosmetic_id !~ '^[a-z0-9._-]{1,100}$' then
        raise exception 'Invalid cosmetic reward ID.';
      end if;
    end if;

    if not exists (select 1 from public.alpha_level_levels where level = p_level) then
      raise exception 'Create the level before assigning rewards to it.';
    end if;

    insert into public.alpha_level_rewards(level, reward_id)
    values (p_level, btrim(p_reward_id))
    on conflict do nothing;

    return jsonb_build_object('ok', true, 'message', 'Reward saved.');
  elsif p_action = 'takereward' then
    if p_reward_id is null then
      raise exception 'Reward ID is required.';
    end if;
    delete from public.alpha_level_rewards
    where level = p_level and reward_id = btrim(p_reward_id);
    return jsonb_build_object('ok', true, 'message', 'Reward removed.');
  elsif p_action = 'newlevel' then
    if p_level_id is null or length(btrim(p_level_id)) = 0 then
      raise exception 'Level ID is required.';
    end if;
    insert into public.alpha_level_levels(level, level_id)
    values (p_level, btrim(p_level_id));
    return jsonb_build_object('ok', true, 'message', 'Level created. Its XP requirement has not been configured.');
  else
    raise exception 'Unknown AlphaLevels catalog action.';
  end if;
end;
$function$;

create or replace function private.alpha_level_claim_pending_rewards()
returns jsonb
language plpgsql
security definer
set search_path = ''
as $function$
declare
  v_user_id uuid := auth.uid();
  v_total_xp bigint;
  v_current_level integer;
  v_reward record;
  v_delivery jsonb;
  v_granted_count integer := 0;
  v_pending jsonb := '[]'::jsonb;
begin
  if v_user_id is null then
    raise exception 'Sign in to your Alpha Account.' using errcode = '42501';
  end if;

  select total_xp into v_total_xp
  from public.alpha_level_profiles
  where user_id = v_user_id;

  v_current_level := private.alpha_level_level_for_xp(coalesce(v_total_xp, 0));

  for v_reward in
    select r.level, r.reward_id
    from public.alpha_level_rewards r
    where r.level <= v_current_level
      and not exists (
        select 1
        from public.alpha_level_reward_grants g
        where g.user_id = v_user_id
          and g.level = r.level
          and g.reward_id = r.reward_id
      )
    order by r.level asc, r.reward_id asc
  loop
    v_delivery := private.alpha_level_deliver_reward(
      v_reward.level,
      v_reward.reward_id,
      'alpha-level:' || v_user_id::text || ':' || v_reward.level::text || ':' || v_reward.reward_id
    );

    if coalesce((v_delivery->>'granted')::boolean, false) then
      v_granted_count := v_granted_count + 1;
    else
      v_pending := v_pending || jsonb_build_array(jsonb_build_object(
        'level', v_reward.level,
        'reward_id', v_reward.reward_id,
        'reason', coalesce(v_delivery->>'reason', 'Reward handler did not confirm delivery.')
      ));
    end if;
  end loop;

  return jsonb_build_object(
    'current_level', v_current_level,
    'granted_count', v_granted_count,
    'pending_count', jsonb_array_length(v_pending),
    'pending', v_pending
  );
end;
$function$;

create or replace function public.alpha_level_claim_pending_rewards()
returns jsonb
language sql
security invoker
set search_path = ''
as $function$
  select private.alpha_level_claim_pending_rewards();
$function$;

revoke all on function private.alpha_level_claim_pending_rewards() from public, anon;
grant execute on function private.alpha_level_claim_pending_rewards() to authenticated;
revoke all on function public.alpha_level_claim_pending_rewards() from public, anon;
grant execute on function public.alpha_level_claim_pending_rewards() to authenticated;
