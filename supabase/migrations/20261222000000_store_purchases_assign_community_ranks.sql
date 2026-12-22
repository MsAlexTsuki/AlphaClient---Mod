-- Store rank purchases must grant the corresponding Alpha community rank.
-- The Store command remains the sole purchase entry point; rank ownership is written
-- inside the same authenticated transaction as the coin debit and purchase record.
DO $migration$
DECLARE
  v_definition text;
  v_old_purchase text := $old$    insert into private.alpha_store_purchases(buyer_id,item_id,item_name,category,price,purchase_type,metadata)
      values(v_user,coalesce(v_args->>'id',''),v_item_name,v_category,v_price,'purchase',
        jsonb_build_object('purchased_item_ids',to_jsonb(v_components)));$old$;
  v_new_purchase text := $new$    v_meta := jsonb_build_object(
      'purchased_item_ids',to_jsonb(v_components),
      'store_rank_grants','[]'::jsonb
    );
    foreach v_item_id in array v_components loop
      select i.value into v_item
      from jsonb_array_elements(coalesce(v_config->'items','[]'::jsonb)) i(value)
      where i.value->>'id'=v_item_id
      limit 1;

      if v_item->>'cat'='ranks' then
        v_type := lower(coalesce(
          nullif(v_item->>'rank_key',''),
          nullif(v_item->>'rankKey',''),
          case v_item_id
            when 'rank_vip' then 'scout'
            when 'rank_mvp' then 'rogue'
            when 'rank_elite' then 'elite'
            when 'rank_legend' then 'alpha'
            when 'rank_alphaplus' then 'alpha_plus'
            else null
          end
        ));

        if v_type is null or v_type not in ('scout','rogue','elite','alpha','alpha_plus') then
          raise exception 'Store rank item % has no supported community rank mapping.',v_item_id;
        end if;
        if not exists(select 1 from public.community_ranks r where r.rank_key=v_type) then
          raise exception 'Community rank % is not configured.',v_type;
        end if;

        insert into public.profile_ranks(profile_id,rank_key,assigned_by)
          values(v_user,v_type,v_user)
          on conflict(profile_id,rank_key) do nothing;

        v_meta := jsonb_set(
          v_meta,
          '{store_rank_grants}',
          (v_meta->'store_rank_grants') || jsonb_build_array(
            jsonb_build_object('rank_key',v_type,'inserted',FOUND)
          ),
          true
        );
      end if;
    end loop;

    insert into private.alpha_store_purchases(buyer_id,item_id,item_name,category,price,purchase_type,metadata)
      values(v_user,coalesce(v_args->>'id',''),v_item_name,v_category,v_price,'purchase',v_meta);$new$;
  v_old_refund text := $old$    if cardinality(v_remove_ids)>0 then
      delete from public.cosmetic_ownership o where o.user_id=v_target and o.cosmetic_id=any(v_remove_ids);
      delete from public.cosmetic_equipped e where e.user_id=v_target and e.cosmetic_id=any(v_remove_ids);
    end if;$old$;
  v_new_refund text := $new$    if cardinality(v_remove_ids)>0 then
      delete from public.cosmetic_ownership o where o.user_id=v_target and o.cosmetic_id=any(v_remove_ids);
      delete from public.cosmetic_equipped e where e.user_id=v_target and e.cosmetic_id=any(v_remove_ids);
    end if;

    for v_code_json in
      select g.value
      from jsonb_array_elements(coalesce(v_purchase.metadata->'store_rank_grants','[]'::jsonb)) g(value)
    loop
      if coalesce((v_code_json->>'inserted')::boolean,false)
         and v_code_json->>'rank_key' in ('scout','rogue','elite','alpha','alpha_plus')
         and not exists(
           select 1
           from private.alpha_store_purchases s
           where s.buyer_id=v_purchase.buyer_id
             and s.id<>v_purchase.id
             and s.refunded=false
             and coalesce(s.metadata->'store_rank_grants','[]'::jsonb)
                 @> jsonb_build_array(jsonb_build_object(
                   'rank_key',v_code_json->>'rank_key',
                   'inserted',true
                 ))
         ) then
        delete from public.profile_ranks
        where profile_id=v_target
          and rank_key=v_code_json->>'rank_key';
      end if;
    end loop;$new$;
BEGIN
  SELECT pg_get_functiondef('public.alpha_store_command(text,jsonb)'::regprocedure)
    INTO v_definition;

  IF v_definition IS NULL THEN
    RAISE EXCEPTION 'Alpha Store command function was not found.';
  END IF;

  IF position(v_new_purchase in v_definition)>0
     AND position(v_new_refund in v_definition)>0 THEN
    RETURN;
  END IF;

  IF position(v_old_purchase in v_definition)=0 THEN
    RAISE EXCEPTION 'Expected Store purchase block was not found; no function was changed.';
  END IF;
  IF position(v_old_refund in v_definition)=0 THEN
    RAISE EXCEPTION 'Expected Store refund block was not found; no function was changed.';
  END IF;

  v_definition := replace(v_definition,v_old_purchase,v_new_purchase);
  v_definition := replace(v_definition,v_old_refund,v_new_refund);
  EXECUTE v_definition;
END
$migration$;
