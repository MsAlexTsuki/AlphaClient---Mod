-- Founder-only XP threshold administration for Alpha Level.
-- xp_required is the amount needed to advance FROM the configured level TO the next level.

create or replace function private.alpha_level_set_xp_requirement(p_level integer, p_xp_required bigint)
returns jsonb language plpgsql security definer set search_path = ''
as $function$
begin
  perform private.alpha_level_require_founder();
  if p_level is null or p_level < 1 then raise exception 'Level must be at least 1.'; end if;
  if p_xp_required is null or p_xp_required <= 0 then raise exception 'XP requirement must be a positive whole number.'; end if;
  if not exists (select 1 from public.alpha_level_levels where level = p_level) then
    raise exception 'Create the level before configuring its XP requirement.';
  end if;
  insert into public.alpha_level_curve(level, xp_required, updated_at)
  values (p_level, p_xp_required, now())
  on conflict (level) do update set xp_required = excluded.xp_required, updated_at = now();
  return jsonb_build_object('ok', true, 'level', p_level, 'xp_required', p_xp_required,
    'message', 'XP requirement saved for the transition from Level ' || p_level::text
      || ' to Level ' || (p_level + 1)::text || '.');
end;
$function$;

create or replace function public.alpha_level_set_xp_requirement(p_level integer, p_xp_required bigint)
returns jsonb language sql security invoker set search_path = ''
as $function$
  select private.alpha_level_set_xp_requirement(p_level, p_xp_required);
$function$;

revoke all on function private.alpha_level_set_xp_requirement(integer, bigint) from public, anon;
grant execute on function private.alpha_level_set_xp_requirement(integer, bigint) to authenticated;
revoke all on function public.alpha_level_set_xp_requirement(integer, bigint) from public, anon;
grant execute on function public.alpha_level_set_xp_requirement(integer, bigint) to authenticated;
