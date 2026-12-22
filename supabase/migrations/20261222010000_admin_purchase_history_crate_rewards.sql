-- Include the actual mystery-box prize in the Store admin purchase feed.
DO $migration$
DECLARE
  v_definition text;
  v_old text := $old$      'cat',s.category,'price',s.price,'at',s.created_at,'refunded',s.refunded$old$;
  v_new text := $new$      'cat',s.category,
      'reward',case when s.purchase_type='box' then coalesce((
        select i.value->>'name'
        from jsonb_array_elements(coalesce(v_config->'items','[]'::jsonb)) i(value)
        where i.value->>'id'=s.metadata->>'prize_item_id'
        limit 1
      ),s.metadata->>'prize_item_id') else null end,
      'price',s.price,'at',s.created_at,'refunded',s.refunded$new$;
BEGIN
  SELECT pg_get_functiondef('public.alpha_store_command(text,jsonb)'::regprocedure)
    INTO v_definition;
  IF v_definition IS NULL THEN
    RAISE EXCEPTION 'Alpha Store command function was not found.';
  END IF;
  IF position(v_new in v_definition)>0 THEN
    RETURN;
  END IF;
  IF position(v_old in v_definition)=0 THEN
    RAISE EXCEPTION 'Expected admin purchase-list fields were not found; no function was changed.';
  END IF;
  v_definition := replace(v_definition,v_old,v_new);
  EXECUTE v_definition;
END
$migration$;
