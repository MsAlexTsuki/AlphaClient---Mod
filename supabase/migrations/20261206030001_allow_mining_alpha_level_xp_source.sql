-- Allow the new automatic mining XP award source in the existing Alpha Level ledger.
alter table public.alpha_level_xp_awards
  drop constraint if exists alpha_level_xp_awards_source_check;
alter table public.alpha_level_xp_awards
  add constraint alpha_level_xp_awards_source_check
  check (source = any (array['PLAYTIME'::text, 'MINING'::text, 'CHALLENGE'::text, 'ADMIN_ADJUSTMENT'::text]));