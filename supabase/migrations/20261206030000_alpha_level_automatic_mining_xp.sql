-- Award 5 Alpha Level XP for each 100 blocks mined by an authenticated AlphaClient account.
-- The client reports completed block counts; the database persists progress and awards in fixed 100-block increments.
-- Client telemetry is not server-authoritative and can be spoofed by modified clients.

create table if not exists private.alpha_level_mining_state (
  user_id uuid primary key references auth.users(id) on delete cascade,
  session_id uuid not null,
  total_blocks bigint not null default 0 check (total_blocks >= 0),
  awards_issued bigint not null default 0 check (awards_issued >= 0)
);

revoke all on table private.alpha_level_mining_state from public, anon, authenticated, service_role;

create or replace function public.alpha_level_mining_heartbeat(
  p_session_id uuid,
  p_blocks_broken integer
)
returns jsonb
language plpgsql
security definer
set search_path = ''
as $function$
declare
  v_user_id uuid := auth.uid();
  v_total_blocks bigint;
  v_awards_issued bigint;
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

  if p_session_id is null or p_blocks_broken is null
     or p_blocks_broken < 1 or p_blocks_broken > 1000 then
    raise exception 'Mining heartbeat must report between 1 and 1000 blocks.' using errcode = '22023';
  end if;

  perform pg_catalog.pg_advisory_xact_lock(
    pg_catalog.hashtext(v_user_id::text),
    pg_catalog.hashtext('alpha-level-mining')
  );

  -- Mining is accepted only for the current authenticated AlphaClient playtime session.
  if not exists (
    select 1
    from private.alpha_level_playtime_state
    where user_id = v_user_id and session_id = p_session_id
  ) then
    raise exception 'Mining report does not match the active AlphaClient session.' using errcode = '42501';
  end if;

  insert into private.alpha_level_mining_state(user_id, session_id, total_blocks, awards_issued)
  values (v_user_id, p_session_id, 0, 0)
  on conflict (user_id) do nothing;

  select total_blocks, awards_issued
    into v_total_blocks, v_awards_issued
  from private.alpha_level_mining_state
  where user_id = v_user_id
  for update;

  v_total_blocks := v_total_blocks + p_blocks_broken;
  v_target_awards := v_total_blocks / 100;
  v_awards_to_issue := greatest(0, v_target_awards - v_awards_issued);

  if v_awards_to_issue > 0 then
    for v_i in 1..v_awards_to_issue loop
      v_award_id := 'mining:auto:' || (v_awards_issued + v_i)::text;
      insert into public.alpha_level_xp_awards(user_id, award_id, source, amount, description)
      values (
        v_user_id,
        v_award_id,
        'MINING',
        5,
        '100 blocks mined'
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
          updated_at = pg_catalog.clock_timestamp();
  end if;

  update private.alpha_level_mining_state
  set session_id = p_session_id,
      total_blocks = v_total_blocks,
      awards_issued = v_target_awards
  where user_id = v_user_id;

  return jsonb_build_object(
    'accepted', true,
    'total_blocks', v_total_blocks,
    'awards_added', v_inserted_count
  );
end;
$function$;

revoke all on function public.alpha_level_mining_heartbeat(uuid, integer) from public, anon;
grant execute on function public.alpha_level_mining_heartbeat(uuid, integer) to authenticated;
