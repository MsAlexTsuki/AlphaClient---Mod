package com.alpharip.staffmod.autosprint;
public final class AutoSprintValidator { public boolean valid(AutoSprintInput i){return i!=null&&!Float.isNaN(i.forward)&&!Float.isInfinite(i.forward)&&i.food>=0&&i.food<=20;} }
