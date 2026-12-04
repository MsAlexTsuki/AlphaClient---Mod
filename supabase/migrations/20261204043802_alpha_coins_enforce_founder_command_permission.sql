create or replace function private.alpha_coins_admin_authorized(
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
begin
    perform private.alpha_level_require_founder();

    if not exists (
        select 1
        from public.client_command_rank_permissions permission
        where permission.rank_key = 'founder'
          and permission.permission_key = 'command.alphacoins'
          and permission.enabled is true
    ) then
        raise exception 'The Founder AlphaCoins command permission is disabled.'
            using errcode = '42501';
    end if;

    return private.alpha_coins_admin(p_action, p_account, p_amount, p_reason, p_request_id);
end;
$$;

revoke all on function private.alpha_coins_admin(text, text, bigint, text, uuid)
    from public, anon, authenticated, service_role;
revoke all on function private.alpha_coins_admin_authorized(text, text, bigint, text, uuid)
    from public, anon, service_role;
grant usage on schema private to authenticated;
grant execute on function private.alpha_coins_admin_authorized(text, text, bigint, text, uuid)
    to authenticated;

create or replace function public.alpha_coins_admin(
    p_action text,
    p_account text,
    p_amount bigint,
    p_reason text default null,
    p_request_id uuid default null
)
returns jsonb
language sql
security invoker
set search_path = ''
as $$
    select private.alpha_coins_admin_authorized(p_action, p_account, p_amount, p_reason, p_request_id);
$$;

revoke all on function public.alpha_coins_admin(text, text, bigint, text, uuid)
    from public, anon, service_role;
grant execute on function public.alpha_coins_admin(text, text, bigint, text, uuid)
    to authenticated;
