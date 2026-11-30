
alter table public.cosmetic_equipped
    drop constraint if exists cosmetic_equipped_owned_cosmetic_fk;

drop policy if exists "Users can equip cosmetics they own" on public.cosmetic_equipped;
drop policy if exists "Users can update their own equipped cosmetics" on public.cosmetic_equipped;

create policy "Users can equip owned cosmetics or Founder cosmetics"
    on public.cosmetic_equipped
    for insert
    to authenticated
    with check (
        (select auth.uid()) = user_id
        and (
            exists (
                select 1
                from public.profiles p
                where p.id = (select auth.uid())
                  and p.is_founder is true
            )
            or exists (
                select 1
                from public.profile_ranks r
                where r.profile_id = (select auth.uid())
                  and lower(r.rank_key) = 'founder'
            )
            or exists (
                select 1
                from public.cosmetic_ownership ownership
                where ownership.user_id = (select auth.uid())
                  and ownership.cosmetic_id = cosmetic_equipped.cosmetic_id
            )
        )
    );

create policy "Users can update their own equipped cosmetics"
    on public.cosmetic_equipped
    for update
    to authenticated
    using ((select auth.uid()) = user_id)
    with check (
        (select auth.uid()) = user_id
        and (
            exists (
                select 1
                from public.profiles p
                where p.id = (select auth.uid())
                  and p.is_founder is true
            )
            or exists (
                select 1
                from public.profile_ranks r
                where r.profile_id = (select auth.uid())
                  and lower(r.rank_key) = 'founder'
            )
            or exists (
                select 1
                from public.cosmetic_ownership ownership
                where ownership.user_id = (select auth.uid())
                  and ownership.cosmetic_id = cosmetic_equipped.cosmetic_id
            )
        )
    );
