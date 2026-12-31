package com.alpharip.staffmod.StaffCommandPalette;
public final class PaletteCommandExecutor {
 private final PaletteCommandRegistry registry;private final PaletteCommandAccess access;
 public PaletteCommandExecutor(PaletteCommandRegistry r,PaletteCommandAccess a){if(r==null||a==null)throw new IllegalArgumentException("dependencies required");registry=r;access=a;}
 public PaletteCommandResult execute(String id,PaletteCommandContext context){
 if(!access.canOpenPalette())return PaletteCommandResult.rejected("Palette access denied.");PaletteCommand c=registry.get(id);if(c==null)return PaletteCommandResult.rejected("Command is not registered.");
 if(!c.isEnabled())return PaletteCommandResult.rejected("Command is disabled.");if(!access.canUseCommand(c.getPermissionKey(),c.getCategory()))return PaletteCommandResult.rejected("Permission denied.");
 try{PaletteCommandResult r=c.getAction().execute(context);return r==null?PaletteCommandResult.failed("Command returned no result."):r;}catch(Exception e){return PaletteCommandResult.failed("Command failed: "+e.getClass().getSimpleName());}}
}