create table if not exists public.cosmetic_ownership (
    user_id uuid not null references auth.users(id) on delete cascade,
    cosmetic_id text not null check (length(btrim(cosmetic_id)) between 1 and 100),
    acquired_at timestamptz not null default now(),
    primary key (user_id, cosmetic_id)
);

create table if not exists public.cosmetic_equipped (
    user_id uuid not null,
    cosmetic_type text not null check (cosmetic_type in ('CAPE', 'WINGS', 'HAT', 'PARTICLE', 'AURA', 'TRAIL')),
    cosmetic_id text not null,
    updated_at timestamptz not null default now(),
    primary key (user_id, cosmetic_type),
    constraint cosmetic_equipped_owned_cosmetic_fk
        foreign key (user_id, cosmetic_id)
        references public.cosmetic_ownership(user_id, cosmetic_id)
        on delete cascade
);

alter table public.cosmetic_ownership enable row level security;
alter table public.cosmetic_equipped enable row level security;

grant select on public.cosmetic_ownership to authenticated;
grant select, insert, update, delete on public.cosmetic_equipped to authenticated;

create policy "Users can view their own cosmetic ownership"
    on public.cosmetic_ownership
    for select
    to authenticated
    using ((select auth.uid()) = user_id);

create policy "Users can view their own equipped cosmetics"
    on public.cosmetic_equipped
    for select
    to authenticated
    using ((select auth.uid()) = user_id);

create policy "Users can equip cosmetics they own"
    on public.cosmetic_equipped
    for insert
    to authenticated
    with check (
        (select auth.uid()) = user_id
        and exists (
            select 1
            from public.cosmetic_ownership ownership
            where ownership.user_id = (select auth.uid())
              and ownership.cosmetic_id = cosmetic_equipped.cosmetic_id
        )
    );

create policy "Users can update their own equipped cosmetics"
    on public.cosmetic_equipped
    for update
    to authenticated
    using ((select auth.uid()) = user_id)
    with check (
        (select auth.uid()) = user_id
        and exists (
            select 1
            from public.cosmetic_ownership ownership
            where ownership.user_id = (select auth.uid())
              and ownership.cosmetic_id = cosmetic_equipped.cosmetic_id
        )
    );

create policy "Users can unequip their own cosmetics"
    on public.cosmetic_equipped
    for delete
    to authenticated
    using ((select auth.uid()) = user_id);

comment on table public.cosmetic_ownership is
    'Alpha Account cosmetic ownership. Client users may read their own rows; grants are server-managed.';
comment on table public.cosmetic_equipped is
    'Cosmetics equipped by an Alpha Account. Users may change only their own selections and only equip owned cosmetic IDs.';
