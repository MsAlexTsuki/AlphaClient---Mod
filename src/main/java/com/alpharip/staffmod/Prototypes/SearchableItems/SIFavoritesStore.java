package com.alpharip.staffmod.Prototypes.SearchableItems;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import net.minecraft.item.ItemStack;

/** Local-only favourites, including NBT-sensitive variants. */
public final class SIFavoritesStore {
    private final Set<String> values = new HashSet<String>();

    public boolean contains(String id, ItemStack stack) {
        if (stack == null) {
            return false;
        }
        return values.contains(key(id, stack)) || values.contains(legacyKey(id, stack));
    }

    public void toggle(String id, ItemStack stack) {
        if (stack == null) {
            return;
        }
        String current = key(id, stack);
        if (!values.remove(current)) {
            if (!values.remove(legacyKey(id, stack))) {
                values.add(current);
            }
        }
    }

    public void load(File file) {
        values.clear();
        if (file == null || !file.isFile()) {
            return;
        }
        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream(file)) {
            properties.load(input);
            for (String value : properties.getProperty("items", "").split(",")) {
                if (!value.trim().isEmpty()) {
                    values.add(value.trim());
                }
            }
        } catch (IOException ignored) {
            // A missing or unreadable local favourites file must not prevent SI from opening.
        }
    }

    public void save(File file) {
        if (file == null) {
            return;
        }
        File directory = file.getParentFile();
        if (directory != null && !directory.exists() && !directory.mkdirs()) {
            return;
        }
        Properties properties = new Properties();
        properties.setProperty("version", "2");
        properties.setProperty("items", join());
        try (FileOutputStream output = new FileOutputStream(file)) {
            properties.store(output, "AlphaClient Searchable Items favourites");
        } catch (IOException ignored) {
            // Keep the browser usable if local persistence is unavailable.
        }
    }

    private String join() {
        List<String> sorted = new ArrayList<String>(values);
        Collections.sort(sorted);
        StringBuilder result = new StringBuilder();
        for (String value : sorted) {
            if (result.length() > 0) {
                result.append(',');
            }
            result.append(value);
        }
        return result.toString();
    }

    private String key(String id, ItemStack stack) {
        String nbt = stack.getTagCompound() == null ? "" : stack.getTagCompound().toString();
        String encoded = Base64.getUrlEncoder().withoutPadding()
                .encodeToString(nbt.getBytes(StandardCharsets.UTF_8));
        return safe(id) + "#" + stack.getItemDamage() + "#" + encoded;
    }

    private String legacyKey(String id, ItemStack stack) {
        return safe(id) + "#" + stack.getItemDamage();
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}
