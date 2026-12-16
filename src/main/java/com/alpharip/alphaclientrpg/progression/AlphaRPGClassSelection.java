package com.alpharip.alphaclientrpg.progression;

import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/** Persists the player's selected RPG class independently from the companion roster. */
public final class AlphaRPGClassSelection {
    public static final String[] CLASSES = {
            "Warrior", "Mage", "Archer", "Saint", "Detective", "Demon"
    };
    private static final String FILE_NAME = "character.properties";
    private static final String PROPERTY_CLASS = "class";

    private AlphaRPGClassSelection() { }

    public static boolean isValid(String value) {
        if (value == null) return false;
        for (String candidate : CLASSES) if (candidate.equals(value)) return true;
        return false;
    }

    public static String load() {
        File file = getSaveFile();
        if (!file.isFile()) return "";
        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream(file)) {
            properties.load(input);
            String value = properties.getProperty(PROPERTY_CLASS, "");
            return isValid(value) ? value : "";
        } catch (IOException ignored) {
            return "";
        }
    }

    public static boolean save(String value) {
        if (!isValid(value)) return false;
        File file = getSaveFile();
        File directory = file.getParentFile();
        if (!directory.exists() && !directory.mkdirs()) return false;
        Properties properties = new Properties();
        properties.setProperty(PROPERTY_CLASS, value);
        try (FileOutputStream output = new FileOutputStream(file)) {
            properties.store(output, "AlphaClient RPG character selection");
            return true;
        } catch (IOException ignored) {
            return false;
        }
    }

    private static File getSaveFile() {
        File minecraftDirectory = Minecraft.getMinecraft().mcDataDir;
        return new File(new File(minecraftDirectory, "config/AlphaClientRPG"), FILE_NAME);
    }
}
