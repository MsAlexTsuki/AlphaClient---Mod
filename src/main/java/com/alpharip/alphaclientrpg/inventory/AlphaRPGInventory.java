package com.alpharip.alphaclientrpg.inventory;

import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

/**
 * Persistent player inventory.
 *
 * The initial capacity is nine slots. Future level-up, shop and boss systems
 * can increase capacity through addSlots(int); their reward amounts are not
 * decided here and remain configurable by the project owner.
 */
public final class AlphaRPGInventory {
    public static final int STARTING_CAPACITY = 9;
    private static final String DIRECTORY_NAME = "AlphaClientRPG";
    private static final String FILE_NAME = "inventory.properties";

    private final List<AlphaRPGItemStack> slots = new ArrayList<AlphaRPGItemStack>();

    private AlphaRPGInventory() {
        for (int i = 0; i < STARTING_CAPACITY; i++) {
            slots.add(null);
        }
    }

    public static AlphaRPGInventory load() {
        AlphaRPGInventory inventory = new AlphaRPGInventory();
        File file = getSaveFile();
        if (!file.isFile()) return inventory;

        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream(file)) {
            properties.load(input);
            int capacity = Math.max(STARTING_CAPACITY,
                    parseInt(properties, "capacity", STARTING_CAPACITY));
            while (inventory.slots.size() < capacity) {
                inventory.slots.add(null);
            }

            for (int i = 0; i < capacity; i++) {
                String prefix = "slot." + i + ".";
                String id = properties.getProperty(prefix + "id");
                if (id == null || id.trim().isEmpty()) continue;

                String name = properties.getProperty(prefix + "name", id);
                int amount = parseInt(properties, prefix + "amount", 0);
                if (amount > 0) {
                    try {
                        inventory.slots.set(i, new AlphaRPGItemStack(id, name, amount));
                    } catch (IllegalArgumentException ignored) {
                        // Ignore invalid saved item entries without losing other slots.
                    }
                }
            }
        } catch (IOException ignored) {
            // Keep the default nine empty slots if the save cannot be read.
        }
        return inventory;
    }

    /** Adds to an existing stack with the same item ID, or uses the first empty slot. */
    public boolean addItem(String itemId, String displayName, int amount) {
        if (itemId == null || itemId.trim().isEmpty() || amount <= 0) return false;

        List<AlphaRPGItemStack> previous = copySlots();
        for (int i = 0; i < slots.size(); i++) {
            AlphaRPGItemStack stack = slots.get(i);
            if (stack != null && stack.getItemId().equals(itemId)) {
                long combined = (long) stack.getAmount() + amount;
                if (combined > Integer.MAX_VALUE) return false;
                slots.set(i, stack.withAmount((int) combined));
                if (save()) return true;
                restore(previous);
                return false;
            }
        }

        for (int i = 0; i < slots.size(); i++) {
            if (slots.get(i) == null) {
                try {
                    slots.set(i, new AlphaRPGItemStack(itemId, displayName, amount));
                } catch (IllegalArgumentException ignored) {
                    return false;
                }
                if (save()) return true;
                restore(previous);
                return false;
            }
        }
        return false;
    }

    /** Removes an amount from a slot; the slot becomes empty when its stack reaches zero. */
    public boolean removeItem(int slotIndex, int amount) {
        if (slotIndex < 0 || slotIndex >= slots.size() || amount <= 0) return false;
        AlphaRPGItemStack stack = slots.get(slotIndex);
        if (stack == null || amount > stack.getAmount()) return false;

        List<AlphaRPGItemStack> previous = copySlots();
        slots.set(slotIndex, stack.withAmount(stack.getAmount() - amount));
        if (save()) return true;
        restore(previous);
        return false;
    }

    /**
     * Adds inventory capacity. Call this from level-up, shop or boss reward
     * logic once the project owner has chosen the amount for that reward.
     */
    public boolean addSlots(int additionalSlots) {
        if (additionalSlots <= 0 || additionalSlots > 10000 - slots.size()) return false;
        int previousCapacity = slots.size();
        for (int i = 0; i < additionalSlots; i++) {
            slots.add(null);
        }
        if (save()) return true;
        while (slots.size() > previousCapacity) {
            slots.remove(slots.size() - 1);
        }
        return false;
    }

    public int getCapacity() { return slots.size(); }

    public int getUsedSlots() {
        int used = 0;
        for (AlphaRPGItemStack stack : slots) {
            if (stack != null) used++;
        }
        return used;
    }

    public List<AlphaRPGItemStack> getSlots() {
        return Collections.unmodifiableList(new ArrayList<AlphaRPGItemStack>(slots));
    }

    public boolean save() {
        File file = getSaveFile();
        File directory = file.getParentFile();
        if (!directory.exists() && !directory.mkdirs()) return false;

        Properties properties = new Properties();
        properties.setProperty("capacity", Integer.toString(slots.size()));
        for (int i = 0; i < slots.size(); i++) {
            AlphaRPGItemStack stack = slots.get(i);
            if (stack == null) continue;
            String prefix = "slot." + i + ".";
            properties.setProperty(prefix + "id", stack.getItemId());
            properties.setProperty(prefix + "name", stack.getDisplayName());
            properties.setProperty(prefix + "amount", Integer.toString(stack.getAmount()));
        }

        try (FileOutputStream output = new FileOutputStream(file)) {
            properties.store(output, "AlphaClient RPG inventory");
            return true;
        } catch (IOException ignored) {
            return false;
        }
    }

    private List<AlphaRPGItemStack> copySlots() {
        return new ArrayList<AlphaRPGItemStack>(slots);
    }

    private void restore(List<AlphaRPGItemStack> previous) {
        slots.clear();
        slots.addAll(previous);
    }

    private static File getSaveFile() {
        File minecraftDirectory = Minecraft.getMinecraft().mcDataDir;
        return new File(new File(minecraftDirectory, "config/" + DIRECTORY_NAME), FILE_NAME);
    }

    private static int parseInt(Properties properties, String key, int fallback) {
        try {
            return Integer.parseInt(properties.getProperty(key, Integer.toString(fallback)));
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }
}
