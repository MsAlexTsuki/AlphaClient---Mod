revoke all on table public.cosmetic_ownership from anon, authenticated;
revoke all on table public.cosmetic_equipped from anon, authenticated;

grant select on table public.cosmetic_ownership to authenticated;
grant select, insert, update, delete on table public.cosmetic_equipped to authenticated;
