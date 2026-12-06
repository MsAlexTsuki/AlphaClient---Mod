create or replace function public.alpha_level_rewardable_modules()
returns jsonb
language plpgsql
security definer
set search_path = ''
as $function$
begin
  perform private.alpha_level_require_founder();

  return jsonb_build_object(
    'modules', coalesce(
      (
        select jsonb_agg(
          jsonb_build_object(
            'module_id', m.mod_id,
            'display_name', m.display_name,
            'category_key', m.category_key
          )
          order by m.category_key, m.display_name, m.mod_id
        )
        from public.client_mods m
        where m.enabled is true
          and m.category_key <> 'founder'
      ),
      '[]'::jsonb
    )
  );
end;
$function$;

revoke all on function public.alpha_level_rewardable_modules() from public, anon;
grant execute on function public.alpha_level_rewardable_modules() to authenticated;
