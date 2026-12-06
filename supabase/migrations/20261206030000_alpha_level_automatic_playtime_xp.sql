-- Automatic Alpha Level XP from authenticated Minecraft playtime.
-- Eligible playtime is paused after 15 minutes without positional movement.
-- The client reports AFK state; the database controls elapsed-time caps, award size and deduplication.

create table if not exists private.alpha_level_playtime_state (
  user_id uuid primary key references auth.users(id) on delete cascade,
  session_id uuid not null,
  last_heartbeat_at timestamptz not null,
  is_afk boolean not null default false,
  eligible_seconds bigint not null default 0 check (eligible_seconds >= 0),
  awards_issued bigint not null default 0 check (awards_issued >= 0)
);

revoke all on table private.alpha_level_playtime_state from public, anon, authenticated, service_role;

create or replace function public.alpha_level_playtime_heartbeat(
  p_session_id uuid,
  p_is_afk boolean
)
returns jsonb
language plpgsql
security definer
set search_path = ''
as $function$
declare
  v_user_id uuid := auth.uid();
  v_now timestamptz := clock_timestamp();
  v_last_heartbeat_at timestamptz;
  v_previous_session_id uuid;
  v_was_afk boolean;
  v_eligible_seconds bigint;
  v_awards_issued bigint;
  v_elapsed_seconds bigint;
  v_new_eligible_seconds bigint;
  v_target_awards bigint;
  v_awards_to_issue bigint;
  v_inserted_count integer := 0;
  v_rows_inserted integer := 0;
  v_i bigint;
  v_award_id text;
begin
  if v_user_id is null then
    raise exception 'Sign in to your Alpha Account.' using errcode = '42501';
  end if;

  if p_session_id is null or p_is_afk is null then
    raise exception 'A valid AlphaClient session and AFK state are required.';
  end if;

  perform pg_catalog.pg_advisory_xact_lock(
    pg_catalog.hashtext(v_user_id::text),
    pg_catalog.hashtext('alpha-level-playtime')
  );

  select session_id, last_heartbeat_at, is_afk, eligible_seconds, awards_issued
    into v_previous_session_id, v_last_heartbeat_at, v_was_afk,
         v_eligible_seconds, v_awards_issued
  from private.alpha_level_playtime_state
  where user_id = v_user_id
  for update;

  if not found then
    insert into private.alpha_level_playtime_state(
      user_id, session_id, last_heartbeat_at, is_afk, eligible_seconds, awards_issued
    ) values (
      v_user_id, p_session_id, v_now, p_is_afk, 0, 0
    );

    return jsonb_build_object(
      'accepted', true,
      'initialized', true,
      'eligible_seconds', 0,
      'awards_added', 0
    );
  end if;

  -- A fresh login starts a new timing baseline. Previously earned partial progress is retained,
  -- but time between client sessions is never credited.
  if v_previous_session_id <> p_session_id then
    update private.alpha_level_playtime_state
    set session_id = p_session_id,
        last_heartbeat_at = v_now,
        is_afk = p_is_afk
    where user_id = v_user_id;

    return jsonb_build_object(
      'accepted', true,
      'session_restarted', true,
      'eligible_seconds', v_eligible_seconds,
      'awards_added', 0
    );
  end if;

  -- Community sync runs every 15 seconds. The 45-second cap prevents offline/network gaps
  -- from being converted into playtime.
  v_elapsed_seconds := greatest(
    0,
    least(
      45,
      floor(extract(epoch from (v_now - v_last_heartbeat_at)))::bigint
    )
  );

  v_new_eligible_seconds := v_eligible_seconds;

  -- Only credit an interval when both ends are active. This prevents XP from being
  -- credited across either transition into or out of the 15-minute AFK state.
  if not v_was_afk and not p_is_afk then
    v_new_eligible_seconds := v_new_eligible_seconds + v_elapsed_seconds;
  end if;

  v_target_awards := v_new_eligible_seconds / 1800;
  v_awards_to_issue := greatest(0, v_target_awards - v_awards_issued);

  if v_awards_to_issue > 0 then
    for v_i in 1..v_awards_to_issue loop
      v_award_id := 'playtime:auto:' || p_session_id::text || ':'
        || (v_awards_issued + v_i)::text;

      insert into public.alpha_level_xp_awards(
        user_id, award_id, source, amount, description
      ) values (
        v_user_id,
        v_award_id,
        'PLAYTIME',
        5,
        '30 minutes of eligible Minecraft playtime'
      )
      on conflict (user_id, award_id) do nothing;

      get diagnostics v_rows_inserted = row_count;
      v_inserted_count := v_inserted_count + v_rows_inserted;
    end loop;
  end if;

  if v_inserted_count > 0 then
    insert into public.alpha_level_profiles(user_id, total_xp)
    values (v_user_id, v_inserted_count::bigint * 5)
    on conflict (user_id) do update
      set total_xp = public.alpha_level_profiles.total_xp + excluded.total_xp,
          updated_at = v_now;
  end if;

  update private.alpha_level_playtime_state
  set last_heartbeat_at = v_now,
      is_afk = p_is_afk,
      eligible_seconds = v_new_eligible_seconds,
      awards_issued = v_target_awards
  where user_id = v_user_id;

  return jsonb_build_object(
    'accepted', true,
    'eligible_seconds', v_new_eligible_seconds,
    'awards_added', v_inserted_count
  );
end;
$function$;

revoke all on function public.alpha_level_playtime_heartbeat(uuid, boolean) from public, anon;
grant execute on function public.alpha_level_playtime_heartbeat(uuid, boolean) to authenticated;

-- The previous client-callable RPC accepted a client-supplied XP amount.
-- All playtime XP is now calculated and awarded inside the database heartbeat.
revoke all on function public.alpha_level_add_xp(text, text, bigint, text)
  from public, anon, authenticated, service_role;
revoke all on function private.alpha_level_add_xp(text, text, bigint, text)
  from public, anon, authenticated, service_role;
