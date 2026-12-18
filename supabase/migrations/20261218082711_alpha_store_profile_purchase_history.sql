DO $migration$
DECLARE
  v_definition text;
  v_old text := $old$      'equipped', coalesce(v_equipped,'[]'::jsonb),
      'gifts', coalesce(v_gifts,'[]'::jsonb),$old$;
  v_new text := $new$      'equipped', coalesce(v_equipped,'[]'::jsonb),
      'purchases', coalesce((
        select jsonb_agg(jsonb_build_object(
          'id', s.id::text,
          'player', coalesce(p.username,p.display_name,'AlphaPlayer'),
          'itemId', s.item_id,
          'name', case when s.purchase_type='gift'
            then s.item_name||' (gift to '||coalesce(r.username,'unknown')||')'
            else s.item_name end,
          'cat', s.category,
          'price', s.price,
          'at', s.created_at,
          'refunded', s.refunded
        ) order by s.created_at desc)
        from private.alpha_store_purchases s
        left join public.profiles p on p.id=s.buyer_id
        left join public.profiles r on r.id=s.recipient_id
        where s.buyer_id=v_user
      ),'[]'::jsonb),
      'gifts', coalesce(v_gifts,'[]'::jsonb),$new$;
BEGIN
  SELECT pg_get_functiondef('public.alpha_store_command(text,jsonb)'::regprocedure)
    INTO v_definition;

  IF v_definition IS NULL THEN
    RAISE EXCEPTION 'Alpha Store command function was not found.';
  END IF;

  IF position(v_new in v_definition) > 0 THEN
    RETURN;
  END IF;

  IF position(v_old in v_definition) = 0 THEN
    RAISE EXCEPTION 'Expected get_store_state return block was not found; no function was changed.';
  END IF;

  v_definition := replace(v_definition, v_old, v_new);
  EXECUTE v_definition;
END
$migration$;
