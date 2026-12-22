-- Allow Store-owned emotes to be equipped from the AlphaClient Cosmetics menu.
-- Store item IDs remain emote_fly / emote_wave in cosmetic_ownership.
-- The client maps those IDs to its internal fly / wave definitions.

alter table public.cosmetic_equipped
    drop constraint if exists cosmetic_equipped_cosmetic_type_check;

alter table public.cosmetic_equipped
    add constraint cosmetic_equipped_cosmetic_type_check
    check (
        cosmetic_type in (
            'CAPE',
            'WINGS',
            'HAT',
            'PARTICLE',
            'AURA',
            'TRAIL',
            'EMOTE'
        )
    );
