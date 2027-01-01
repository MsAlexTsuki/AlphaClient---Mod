package com.alpharip.staffmod.buttonhoversounds;

/** Central validation for mapping input. */
public final class ButtonHoverMappingValidator { public boolean isValid(ButtonHoverMapping m){return m!=null&&m.getCategory()!=null&&m.getSoundId()!=null&&!m.getSoundId().trim().isEmpty()&&m.getVolumeMultiplier()>=0F&&m.getVolumeMultiplier()<=1F&&m.getPitch()>=0.5F&&m.getPitch()<=2F;} }
