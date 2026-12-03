create schema if not exists private;

create or replace function private.get_active_player_capes(target_uuids uuid[])
returns table (mc_uuid uuid, cosmetic_id text)
language plpgsql
security definer
set search_path = ''
as $function$
begin
  if auth.uid() is null then
    raise exception 'Authentication required.' using errcode = '42501';
  end if;

  if target_uuids is null or cardinality(target_uuids) > 128 then
    raise exception 'Between 1 and 128 Minecraft UUIDs may be requested.' using errcode = '22023';
  end if;

  return query
  select distinct on (sessions.mc_uuid)
    sessions.mc_uuid,
    equipped.cosmetic_id
  from public.alpha_active_minecraft_sessions as sessions
  join public.cosmetic_equipped as equipped
    on equipped.user_id = sessions.profile_id
   and equipped.cosmetic_type = 'CAPE'
  where sessions.expires_at > now()
    and sessions.mc_uuid = any(target_uuids)
  order by sessions.mc_uuid, sessions.heartbeat_at desc, sessions.session_id desc;
end;
$function$;

revoke all on function private.get_active_player_capes(uuid[]) from public, anon;
grant usage on schema private to authenticated;
grant execute on function private.get_active_player_capes(uuid[]) to authenticated;

create or replace function public.get_active_player_capes(target_uuids uuid[])
returns table (mc_uuid uuid, cosmetic_id text)
language sql
security invoker
set search_path = ''
as $function$
  select * from private.get_active_player_capes(target_uuids);
$function$;

revoke all on function public.get_active_player_capes(uuid[]) from public, anon;
grant execute on function public.get_active_player_capes(uuid[]) to authenticated;
