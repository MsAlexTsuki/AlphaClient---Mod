-- Keep equipped cosmetic rows tied to their Alpha Account even though
-- cosmetic ownership is not a required FK for verified Founder accounts.
alter table public.cosmetic_equipped
    add constraint cosmetic_equipped_user_id_fkey
    foreign key (user_id)
    references auth.users(id)
    on delete cascade;
