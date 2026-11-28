package com.alpharip.staffmod.blockguide;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

/** Versioned local properties storage; no remote service is used. */
public final class BlockGuideStorage {
    private static final String VERSION = "1";
    public void load(File file, BlockGuideSettings s) {
        if (file == null || s == null || !file.isFile()) return;
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream(file)) {
            p.load(in);
            if (!VERSION.equals(p.getProperty("version", VERSION))) return;
            s.setEnabled(bool(p, "enabled", s.isEnabled()));
            s.setShowBlockName(bool(p, "showBlockName", s.isShowBlockName()));
            s.setShowRegistryId(bool(p, "showRegistryId", s.isShowRegistryId()));
            s.setShowHardness(bool(p, "showHardness", s.isShowHardness()));
            s.setShowHarvestTool(bool(p, "showHarvestTool", s.isShowHarvestTool()));
            s.setShowHarvestLevel(bool(p, "showHarvestLevel", s.isShowHarvestLevel()));
            s.setShowHarvestability(bool(p, "showHarvestability", s.isShowHarvestability()));
            s.setShowDrops(bool(p, "showDrops", s.isShowDrops()));
            s.setMaxDrops(integer(p, "maxDrops", s.getMaxDrops()));
            s.setXOffset(integer(p, "xOffset", s.getXOffset()));
            s.setYOffset(integer(p, "yOffset", s.getYOffset()));
        } catch (Exception ignored) { }
    }
    public void save(File file, BlockGuideSettings s) {
        if (file == null || s == null) return;
        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) return;
        Properties p = new Properties();
        p.setProperty("version", VERSION);
        p.setProperty("enabled", Boolean.toString(s.isEnabled()));
        p.setProperty("showBlockName", Boolean.toString(s.isShowBlockName()));
        p.setProperty("showRegistryId", Boolean.toString(s.isShowRegistryId()));
        p.setProperty("showHardness", Boolean.toString(s.isShowHardness()));
        p.setProperty("showHarvestTool", Boolean.toString(s.isShowHarvestTool()));
        p.setProperty("showHarvestLevel", Boolean.toString(s.isShowHarvestLevel()));
        p.setProperty("showHarvestability", Boolean.toString(s.isShowHarvestability()));
        p.setProperty("showDrops", Boolean.toString(s.isShowDrops()));
        p.setProperty("maxDrops", Integer.toString(s.getMaxDrops()));
        p.setProperty("xOffset", Integer.toString(s.getXOffset()));
        p.setProperty("yOffset", Integer.toString(s.getYOffset()));
        File temp = new File(file.getParentFile(), file.getName() + ".tmp");
        try (FileOutputStream out = new FileOutputStream(temp)) {
            p.store(out, "AlphaClient Block Guide settings");
        } catch (Exception ignored) { return; }
        if (file.exists() && !file.delete()) { temp.delete(); return; }
        if (!temp.renameTo(file)) temp.delete();
    }
    private boolean bool(Properties p, String k, boolean d) {
        String v = p.getProperty(k); return v == null ? d : Boolean.parseBoolean(v);
    }
    private int integer(Properties p, String k, int d) {
        try { return Integer.parseInt(p.getProperty(k)); } catch (Exception e) { return d; }
    }
}
