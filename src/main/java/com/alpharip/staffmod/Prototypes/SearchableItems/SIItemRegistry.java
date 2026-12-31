package com.alpharip.staffmod.Prototypes.SearchableItems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.oredict.OreDictionary;

/** Builds a read-only catalogue and precomputes metadata for fast SI searches. */
public final class SIItemRegistry {
    private final List<SIItemEntry> entries = new ArrayList<SIItemEntry>();

    public void rebuild() {
        entries.clear();
        Set<String> seen = new HashSet<String>();

        for (Object raw : Item.itemRegistry.getKeys()) {
            if (!(raw instanceof ResourceLocation)) {
                continue;
            }

            ResourceLocation registryName = (ResourceLocation) raw;
            Item item = (Item) Item.itemRegistry.getObject(registryName);
            if (item == null) {
                continue;
            }

            String modId = registryName.getResourceDomain().toLowerCase(Locale.ENGLISH);
            String modName = resolveModName(modId);
            CreativeTabs[] tabs = item.getCreativeTabs();
            if ((tabs == null || tabs.length == 0) && item.getCreativeTab() != null) {
                tabs = new CreativeTabs[] { item.getCreativeTab() };
            }
            String category = item.getCreativeTab() == null
                    ? "Other" : item.getCreativeTab().getTabLabel();
            String creativeTabsSearch = buildCreativeTabSearch(tabs);

            List<ItemStack> variants = new ArrayList<ItemStack>();
            if (tabs != null) {
                for (CreativeTabs tab : tabs) {
                    if (tab != null) {
                        item.getSubItems(item, tab, variants);
                    }
                }
            }
            if (variants.isEmpty()) {
                variants.add(new ItemStack(item));
            }

            for (ItemStack stack : variants) {
                if (stack == null || stack.getItem() == null) {
                    continue;
                }

                String identity = registryName + "#" + stack.getItemDamage() + "#"
                        + stack.getDisplayName() + "#"
                        + (stack.getTagCompound() == null ? "" : stack.getTagCompound().toString());
                if (!seen.add(identity)) {
                    continue;
                }

                entries.add(new SIItemEntry(
                        stack,
                        registryName.toString(),
                        stack.getDisplayName(),
                        category,
                        modId,
                        modName,
                        buildTooltipSearch(stack),
                        buildOreDictionarySearch(stack),
                        creativeTabsSearch
                ));
            }
        }

        Collections.sort(entries, (a, b) -> {
            int byName = a.getName().compareToIgnoreCase(b.getName());
            return byName != 0 ? byName : a.getId().compareToIgnoreCase(b.getId());
        });
    }

    private String resolveModName(String modId) {
        try {
            ModContainer container = Loader.instance().getIndexedModList().get(modId);
            if (container != null && container.getName() != null) {
                return container.getName();
            }
        } catch (RuntimeException ignored) {
            // Keep the registry namespace as a reliable fallback.
        }
        return modId;
    }

    private String buildTooltipSearch(ItemStack stack) {
        try {
            List<String> tooltip = stack.getTooltip(Minecraft.getMinecraft().thePlayer, false);
            StringBuilder value = new StringBuilder();
            if (tooltip != null) {
                for (String line : tooltip) {
                    if (line != null) {
                        value.append(' ').append(line);
                    }
                }
            }
            return stripFormatting(value.toString()).toLowerCase(Locale.ENGLISH);
        } catch (RuntimeException ignored) {
            return "";
        }
    }

    private String buildOreDictionarySearch(ItemStack stack) {
        StringBuilder value = new StringBuilder();
        try {
            for (int oreId : OreDictionary.getOreIDs(stack)) {
                value.append(' ').append(OreDictionary.getOreName(oreId));
            }
        } catch (RuntimeException ignored) {
            // Some modded stacks expose incomplete OreDictionary data.
        }
        return value.toString().toLowerCase(Locale.ENGLISH);
    }

    private String buildCreativeTabSearch(CreativeTabs[] tabs) {
        StringBuilder value = new StringBuilder();
        if (tabs != null) {
            for (CreativeTabs tab : tabs) {
                if (tab != null) {
                    value.append(' ').append(tab.getTabLabel());
                    value.append(' ').append(I18n.format(tab.getTranslatedTabLabel()));
                }
            }
        }
        return value.toString().toLowerCase(Locale.ENGLISH);
    }

    private String stripFormatting(String value) {
        return value.replaceAll("(?i)\u00a7[0-9A-FK-OR]", "");
    }

    public List<SIItemEntry> getItems() {
        return Collections.unmodifiableList(entries);
    }
}
