package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;
/** Render metadata joining injected tooltip lines to their item icons. */
public final class TooltipRenderPlan {
 private final List<TooltipIconRow> rows;
 public TooltipRenderPlan(List<TooltipIconRow> rows){this.rows=Collections.unmodifiableList(new ArrayList<TooltipIconRow>(rows));}
 public List<TooltipIconRow> getRows(){return rows;}
}