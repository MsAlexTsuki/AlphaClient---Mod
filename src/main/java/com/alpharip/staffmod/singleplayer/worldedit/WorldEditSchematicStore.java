// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.singleplayer.worldedit;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** AlphaClient schematic storage with ACWE, MCEdit and Sponge v2 support. */
public final class WorldEditSchematicStore {
    private static final long MAX_SCHEMATIC_BLOCKS = 65536L;
    private static final String FORMAT_ACWE = "acwe";
    private static final String FORMAT_SCHEMATIC = "schematic";
    private static final String FORMAT_SCHEM = "schem";

    private WorldEditSchematicStore() { }

    private static File directory() {
        File dir = new File(net.minecraft.client.Minecraft.getMinecraft().mcDataDir, "AlphaWorldEdit/schematics");
        if (!dir.exists()) dir.mkdirs();
        return dir;
    }

    private static String baseName(String name) {
        if (name == null) return null;
        String lower = name.toLowerCase(java.util.Locale.ROOT);
        if (lower.endsWith(".schematic")) name = name.substring(0, name.length() - 10);
        else if (lower.endsWith(".schem")) name = name.substring(0, name.length() - 6);
        else if (lower.endsWith(".acwe")) name = name.substring(0, name.length() - 5);
        return name.matches("[A-Za-z0-9_-]{1,48}") ? name : null;
    }

    private static File file(String name, String format) {
        String base = baseName(name);
        if (base == null) return null;
        return new File(directory(), base + "." + format);
    }

    /** Keeps the existing save API and its .acwe default. */
    public static void save(String name, IBlockState[][][] blocks) throws IOException {
        save(name, blocks, FORMAT_ACWE);
    }

    public static void save(String name, IBlockState[][][] blocks, String format) throws IOException {
        if (blocks == null || blocks.length == 0 || blocks[0].length == 0 || blocks[0][0].length == 0)
            throw new IOException("Invalid schematic name or empty clipboard.");
        validateDimensions(blocks.length, blocks[0].length, blocks[0][0].length);
        if (FORMAT_ACWE.equals(format)) saveAcwe(name, blocks);
        else if (FORMAT_SCHEMATIC.equals(format)) saveLegacy(name, blocks);
        else if (FORMAT_SCHEM.equals(format)) saveSponge(name, blocks);
        else throw new IOException("Unsupported schematic format. Use acwe, schematic, or schem.");
    }

    private static void saveAcwe(String name, IBlockState[][][] blocks) throws IOException {
        File target = file(name, FORMAT_ACWE);
        if (target == null) throw new IOException("Invalid schematic name.");
        NBTTagCompound root = new NBTTagCompound();
        root.setInteger("SizeX", blocks.length);
        root.setInteger("SizeY", blocks[0].length);
        root.setInteger("SizeZ", blocks[0][0].length);
        NBTTagList list = new NBTTagList();
        for (int x = 0; x < blocks.length; x++) for (int y = 0; y < blocks[x].length; y++)
            for (int z = 0; z < blocks[x][y].length; z++) {
                IBlockState state = blocks[x][y][z];
                NBTTagCompound entry = new NBTTagCompound();
                ResourceLocation id = (ResourceLocation) Block.blockRegistry.getNameForObject(state.getBlock());
                entry.setString("Id", id == null ? "minecraft:air" : id.toString());
                entry.setInteger("Meta", state.getBlock().getMetaFromState(state));
                list.appendTag(entry);
            }
        root.setTag("Blocks", list);
        writeCompressed(target, root);
    }

    /** Writes the classic MCEdit/WorldEdit 1.8.9 format. */
    private static void saveLegacy(String name, IBlockState[][][] blocks) throws IOException {
        File target = file(name, FORMAT_SCHEMATIC);
        if (target == null) throw new IOException("Invalid schematic name.");
        int sx = blocks.length, sy = blocks[0].length, sz = blocks[0][0].length;
        int volume = sx * sy * sz;
        byte[] ids = new byte[volume];
        byte[] data = new byte[volume];
        byte[] add = new byte[(volume + 1) / 2];
        boolean hasExtendedIds = false;
        for (int y = 0; y < sy; y++) for (int z = 0; z < sz; z++) for (int x = 0; x < sx; x++) {
            int index = y * sx * sz + z * sx + x;
            IBlockState state = blocks[x][y][z];
            int blockId = Block.getIdFromBlock(state.getBlock());
            if (blockId < 0 || blockId > 4095)
                throw new IOException("Block ID " + blockId + " cannot be represented in .schematic format.");
            ids[index] = (byte) (blockId & 0xFF);
            data[index] = (byte) (state.getBlock().getMetaFromState(state) & 0x0F);
            int high = (blockId >> 8) & 0x0F;
            if (high != 0) hasExtendedIds = true;
            if ((index & 1) == 0) add[index >> 1] = (byte) ((add[index >> 1] & 0xF0) | high);
            else add[index >> 1] = (byte) ((add[index >> 1] & 0x0F) | (high << 4));
        }
        NBTTagCompound root = new NBTTagCompound();
        root.setShort("Width", (short) sx);
        root.setShort("Height", (short) sy);
        root.setShort("Length", (short) sz);
        root.setString("Materials", "Alpha");
        root.setByteArray("Blocks", ids);
        root.setByteArray("Data", data);
        if (hasExtendedIds) root.setByteArray("AddBlocks", add);
        writeCompressed(target, root);
    }

    /** Writes Sponge Schematic v2, the standard gzip-compressed .schem format. */
    private static void saveSponge(String name, IBlockState[][][] blocks) throws IOException {
        File target = file(name, FORMAT_SCHEM);
        if (target == null) throw new IOException("Invalid schematic name.");
        int sx = blocks.length, sy = blocks[0].length, sz = blocks[0][0].length;
        NBTTagCompound palette = new NBTTagCompound();
        java.util.LinkedHashMap<String, Integer> indices = new java.util.LinkedHashMap<String, Integer>();
        int[] blockIndices = new int[sx * sy * sz];
        int cursor = 0;
        for (int y = 0; y < sy; y++) for (int z = 0; z < sz; z++) for (int x = 0; x < sx; x++) {
            String stateName = stateToString(blocks[x][y][z]);
            Integer paletteIndex = indices.get(stateName);
            if (paletteIndex == null) {
                paletteIndex = indices.size();
                indices.put(stateName, paletteIndex);
                palette.setInteger(stateName, paletteIndex);
            }
            blockIndices[cursor++] = paletteIndex;
        }
        ByteArrayOutputStream encoded = new ByteArrayOutputStream();
        for (int value : blockIndices) writeVarInt(encoded, value);
        NBTTagCompound root = new NBTTagCompound();
        root.setInteger("Version", 2);
        // DataVersion 0 denotes a pre-1.9 Minecraft data format (1.8.9).
        root.setInteger("DataVersion", 0);
        root.setShort("Width", (short) sx);
        root.setShort("Height", (short) sy);
        root.setShort("Length", (short) sz);
        root.setTag("Palette", palette);
        root.setInteger("PaletteMax", indices.size());
        root.setByteArray("BlockData", encoded.toByteArray());
        root.setTag("BlockEntities", new NBTTagList());
        writeCompressed(target, root);
    }

    private static String stateToString(IBlockState state) throws IOException {
        ResourceLocation id = state.getBlock().getRegistryName();
        if (id == null) throw new IOException("A block has no registry name and cannot be saved as .schem.");
        StringBuilder value = new StringBuilder(id.toString());
        Map<String, String> properties = new TreeMap<String, String>();
        for (Map.Entry<IProperty, Comparable> entry : (Iterable<Map.Entry<IProperty, Comparable>>) (Iterable) state.getProperties().entrySet()) {
            properties.put(entry.getKey().getName(), entry.getKey().getName(entry.getValue()));
        }
        if (!properties.isEmpty()) {
            value.append('[');
            boolean first = true;
            for (Map.Entry<String, String> entry : properties.entrySet()) {
                if (!first) value.append(',');
                value.append(entry.getKey()).append('=').append(entry.getValue());
                first = false;
            }
            value.append(']');
        }
        return value.toString();
    }

    private static void writeVarInt(ByteArrayOutputStream out, int value) {
        while ((value & 0xFFFFFF80) != 0) {
            out.write((value & 0x7F) | 0x80);
            value >>>= 7;
        }
        out.write(value & 0x7F);
    }

    /** Loads .acwe, classic .schematic, or Sponge v2 .schem files. */
    public static IBlockState[][][] load(String name) throws IOException {
        if (name == null) throw new IOException("Schematic name is required.");
        String lower = name.toLowerCase(java.util.Locale.ROOT);
        if (lower.endsWith(".schematic")) return loadLegacy(name);
        if (lower.endsWith(".schem")) return loadSponge(name);
        if (lower.endsWith(".acwe")) return loadAcwe(name);
        File acwe = file(name, FORMAT_ACWE);
        if (acwe != null && acwe.isFile()) return loadAcwe(name);
        File legacy = file(name, FORMAT_SCHEMATIC);
        if (legacy != null && legacy.isFile()) return loadLegacy(name);
        File sponge = file(name, FORMAT_SCHEM);
        if (sponge != null && sponge.isFile()) return loadSponge(name);
        throw new IOException("Schematic not found.");
    }

    private static IBlockState[][][] loadAcwe(String name) throws IOException {
        File source = file(name, FORMAT_ACWE);
        if (source == null || !source.isFile()) throw new IOException("AlphaClient .acwe file not found.");
        NBTTagCompound root = readCompressed(source);
        int sx = root.getInteger("SizeX"), sy = root.getInteger("SizeY"), sz = root.getInteger("SizeZ");
        validateDimensions(sx, sy, sz);
        NBTTagList list = root.getTagList("Blocks", 10);
        if ((long) list.tagCount() != (long) sx * sy * sz) throw new IOException("Schematic block data is incomplete.");
        IBlockState[][][] blocks = new IBlockState[sx][sy][sz];
        int i = 0;
        for (int x = 0; x < sx; x++) for (int y = 0; y < sy; y++) for (int z = 0; z < sz; z++) {
            NBTTagCompound entry = list.getCompoundTagAt(i++);
            Block block = Block.getBlockFromName(entry.getString("Id"));
            if (block == null) block = net.minecraft.init.Blocks.air;
            int meta = Math.max(0, Math.min(15, entry.getInteger("Meta")));
            blocks[x][y][z] = block.getStateFromMeta(meta);
        }
        return blocks;
    }

    private static IBlockState[][][] loadLegacy(String name) throws IOException {
        File source = file(name, FORMAT_SCHEMATIC);
        if (source == null || !source.isFile())
            throw new IOException("1.8.9 .schematic file not found in AlphaWorldEdit/schematics.");
        NBTTagCompound root = readCompressed(source);
        int sx = root.getShort("Width") & 0xFFFF;
        int sy = root.getShort("Height") & 0xFFFF;
        int sz = root.getShort("Length") & 0xFFFF;
        validateDimensions(sx, sy, sz);
        byte[] ids = root.getByteArray("Blocks");
        byte[] data = root.getByteArray("Data");
        int volume = sx * sy * sz;
        if (ids.length != volume || data.length != volume)
            throw new IOException("The .schematic Blocks or Data array has an invalid length.");
        byte[] add = root.hasKey("AddBlocks") ? root.getByteArray("AddBlocks") : new byte[0];
        if (add.length > 0 && add.length < (volume + 1) / 2)
            throw new IOException("The .schematic AddBlocks array is incomplete.");
        IBlockState[][][] blocks = new IBlockState[sx][sy][sz];
        for (int y = 0; y < sy; y++) for (int z = 0; z < sz; z++) for (int x = 0; x < sx; x++) {
            int index = y * sx * sz + z * sx + x;
            int blockId = ids[index] & 0xFF;
            if (add.length > 0) {
                int packed = add[index >> 1] & 0xFF;
                int high = (index & 1) == 0 ? (packed & 0x0F) : ((packed >> 4) & 0x0F);
                blockId |= high << 8;
            }
            Block block = Block.getBlockById(blockId);
            if (block == null) throw new IOException("Unsupported legacy block ID " + blockId + " at schematic index " + index + ".");
            blocks[x][y][z] = block.getStateFromMeta(data[index] & 0x0F);
        }
        return blocks;
    }

    private static IBlockState[][][] loadSponge(String name) throws IOException {
        File source = file(name, FORMAT_SCHEM);
        if (source == null || !source.isFile()) throw new IOException("Sponge .schem file not found in AlphaWorldEdit/schematics.");
        NBTTagCompound root = readCompressed(source);
        if (root.getInteger("Version") != 2)
            throw new IOException("Only Sponge Schematic version 2 is supported by this Minecraft 1.8.9 importer.");
        int sx = root.getShort("Width") & 0xFFFF;
        int sy = root.getShort("Height") & 0xFFFF;
        int sz = root.getShort("Length") & 0xFFFF;
        validateDimensions(sx, sy, sz);
        if (!root.hasKey("Palette", 10) || !root.hasKey("BlockData", 7))
            throw new IOException("The .schem file is missing its Palette or BlockData.");
        NBTTagCompound palette = root.getCompoundTag("Palette");
        java.util.Map<Integer, IBlockState> states = new java.util.HashMap<Integer, IBlockState>();
        for (String key : palette.getKeySet()) {
            int index = palette.getInteger(key);
            if (index < 0 || states.containsKey(index)) throw new IOException("The .schem palette contains an invalid or duplicate index.");
            states.put(index, parseState(key));
        }
        byte[] encoded = root.getByteArray("BlockData");
        IBlockState[][][] blocks = new IBlockState[sx][sy][sz];
        int offset = 0;
        for (int y = 0; y < sy; y++) for (int z = 0; z < sz; z++) for (int x = 0; x < sx; x++) {
            int[] decoded = readVarInt(encoded, offset);
            offset = decoded[1];
            IBlockState state = states.get(decoded[0]);
            if (state == null) throw new IOException("The .schem BlockData references an unknown palette index " + decoded[0] + ".");
            blocks[x][y][z] = state;
        }
        if (offset != encoded.length) throw new IOException("The .schem BlockData contains trailing data.");
        return blocks;
    }

    private static IBlockState parseState(String value) throws IOException {
        int bracket = value.indexOf('[');
        String blockName = bracket < 0 ? value : value.substring(0, bracket);
        Block block = Block.getBlockFromName(blockName);
        if (block == null) throw new IOException("Unsupported block in .schem palette: " + blockName);
        if (bracket < 0) return block.getDefaultState();
        if (!value.endsWith("]")) throw new IOException("Invalid block state in .schem palette: " + value);
        String[] parts = value.substring(bracket + 1, value.length() - 1).split(",");
        java.util.Map<String, String> requested = new java.util.HashMap<String, String>();
        for (String part : parts) {
            int equals = part.indexOf('=');
            if (equals <= 0 || requested.put(part.substring(0, equals), part.substring(equals + 1)) != null)
                throw new IOException("Invalid block property in .schem palette: " + value);
        }
        for (IBlockState candidate : block.getBlockState().getValidStates()) {
            try {
                if (stateToString(candidate).equals(value)) return candidate;
            } catch (IOException ignored) { }
        }
        throw new IOException("Unsupported block state in .schem palette: " + value);
    }

    private static int[] readVarInt(byte[] data, int offset) throws IOException {
        int result = 0, shift = 0;
        while (shift < 35) {
            if (offset >= data.length) throw new IOException("The .schem BlockData ends unexpectedly.");
            int current = data[offset++] & 0xFF;
            result |= (current & 0x7F) << shift;
            if ((current & 0x80) == 0) return new int[]{result, offset};
            shift += 7;
        }
        throw new IOException("The .schem BlockData contains an oversized VarInt.");
    }

    private static void validateDimensions(int sx, int sy, int sz) throws IOException {
        if (sx < 1 || sy < 1 || sz < 1 || sx > 65535 || sy > 65535 || sz > 65535
                || (long) sx * sy * sz > MAX_SCHEMATIC_BLOCKS)
            throw new IOException("Schematic dimensions are invalid or exceed the 65536-block limit.");
    }

    private static NBTTagCompound readCompressed(File source) throws IOException {
        FileInputStream in = new FileInputStream(source);
        try { return CompressedStreamTools.readCompressed(in); }
        finally { in.close(); }
    }

    private static void writeCompressed(File target, NBTTagCompound root) throws IOException {
        FileOutputStream out = new FileOutputStream(target);
        try { CompressedStreamTools.writeCompressed(root, out); }
        finally { out.close(); }
    }

    public static boolean delete(String name) {
        String lower = name == null ? "" : name.toLowerCase(java.util.Locale.ROOT);
        String format = lower.endsWith(".schematic") ? FORMAT_SCHEMATIC
                : lower.endsWith(".schem") ? FORMAT_SCHEM
                : lower.endsWith(".acwe") ? FORMAT_ACWE : null;
        if (format != null) {
            File target = file(name, format);
            return target != null && target.isFile() && target.delete();
        }
        boolean deleted = false;
        for (String candidate : new String[]{FORMAT_ACWE, FORMAT_SCHEMATIC, FORMAT_SCHEM}) {
            File target = file(name, candidate);
            if (target != null && target.isFile()) deleted |= target.delete();
        }
        return deleted;
    }

    public static List<String> list() {
        List<String> names = new ArrayList<String>();
        File[] files = directory().listFiles();
        if (files != null) for (File f : files) if (f.isFile()) {
            String fileName = f.getName();
            if (fileName.endsWith(".acwe")) names.add(fileName.substring(0, fileName.length() - 5));
            else if (fileName.endsWith(".schematic") || fileName.endsWith(".schem")) names.add(fileName);
        }
        Collections.sort(names);
        return names;
    }
}