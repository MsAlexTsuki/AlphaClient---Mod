package com.alpharip.staffmod.armortinting;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class ArmorTintPalette {
 private final List<ArmorTintPreset> presets;
 public ArmorTintPalette(){List<ArmorTintPreset> p=new ArrayList<ArmorTintPreset>();p.add(new ArmorTintPreset("white","White",new ArmorColor(255,255,255)));p.add(new ArmorTintPreset("black","Black",new ArmorColor(24,24,24)));p.add(new ArmorTintPreset("red","Red",new ArmorColor(220,45,55)));p.add(new ArmorTintPreset("gold","Gold",new ArmorColor(255,200,61)));p.add(new ArmorTintPreset("blue","Blue",new ArmorColor(55,120,220)));p.add(new ArmorTintPreset("green","Green",new ArmorColor(55,170,95)));presets=Collections.unmodifiableList(p);}
 public List<ArmorTintPreset> getPresets(){return presets;}
}