package com.alpharip.staffmod.alphalevelsystem;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import com.alpharip.alphaclient.AlphaClient;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.alpharip.staffmod.gui.AlphaGuiScreen;
import com.alpharip.staffmod.gui.AlphaMenuButton;
import com.alpharip.staffmod.gui.AlphaMenuRender;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import org.lwjgl.input.Keyboard;

/**
 * Founder-only administration entry point and shared in-GUI terminal for Alpha Level and AlphaCoins.
 *
 * Integration boundaries are injected by the host. This prototype deliberately does not
 * connect to Supabase, invent account storage, or pretend to persist XP/rewards. A production
 * account/economy backend and a Founder identity adapter must be supplied by the host.
 */
public final class AlphaLevelCommandTerminal extends CommandBase {
    private static volatile FounderAccess founderAccess = FounderAccess.DENY_ALL;
    private static volatile AdminBackend backend = AdminBackend.UNAVAILABLE;

    /** Called by the host during client initialization with its verified Founder check and backend. */
    public static void configure(FounderAccess access, AdminBackend adminBackend) {
        founderAccess = access == null ? FounderAccess.DENY_ALL : access;
        backend = adminBackend == null ? AdminBackend.UNAVAILABLE : adminBackend;
    }

    @Override public String getCommandName() { return "alphalevel"; }

    @Override public String getCommandUsage(ICommandSender sender) {
        return "/alphalevel open";
    }

    @Override public int getRequiredPermissionLevel() { return 0; }

    @Override public void processCommand(ICommandSender sender, String[] args) throws CommandException {
        if (args == null || args.length != 1 || !"open".equalsIgnoreCase(args[0])) {
            reply(sender, "Use /alphalevel open to open the Founder terminal.");
            return;
        }
        openFromFounderFolder(sender);
    }

    /** Opens the exact same protected terminal from the StaffMods Founder folder. */
    public static void openFromFounderFolder(ICommandSender sender) {
        if (!isFounder(sender)) {
            reply(sender, "Access denied: the Alpha Level terminal is Founder-only.");
            return;
        }
        AlphaClient.openGuiFromCommand(new TerminalGui(sender));
    }

    private static boolean isFounder(ICommandSender sender) {
        try {
            return founderAccess != null && founderAccess.isFounder(sender);
        } catch (Exception ignored) {
            return false;
        }
    }

    private static void reply(ICommandSender sender, String message) {
        if (sender != null) sender.addChatMessage(new ChatComponentText("§6[AlphaLevel] §f" + message));
    }

    /** Security adapter. The default implementation denies access until explicitly wired. */
    public interface FounderAccess {
        FounderAccess DENY_ALL = new FounderAccess() {
            @Override public boolean isFounder(ICommandSender sender) { return false; }
        };
        boolean isFounder(ICommandSender sender);
    }

    /**
     * Host-owned account/economy/reward boundary. Implementations must use the stable Alpha
     * account identity, enforce transaction safety, and persist changes. Reward IDs are opaque:
     * they may identify commands, modules, cosmetics, coins, or any future reward type.
     */
    public interface AdminBackend {
        AdminBackend UNAVAILABLE = new AdminBackend() {
            private String unavailable() { return "Alpha Level administration backend is not configured."; }
            @Override public String setLevel(String account, int level) { return unavailable(); }
            @Override public String resetLevel(String account) { return unavailable(); }
            @Override public String adjustXp(String account, long amount, boolean give) { return unavailable(); }
            @Override public String setLevelXpRequirement(int level, long amount) { return unavailable(); }
            @Override public String adjustCoins(String account, long amount, String action, String reason) { return unavailable(); }
            @Override public String setReward(int level, String rewardId) { return unavailable(); }
            @Override public String takeReward(int level, String rewardId) { return unavailable(); }
            @Override public String createLevel(int level, String id) { return unavailable(); }
            @Override public List<AccountLevelEntry> listAccounts() { return null; }
            @Override public RewardOverview getRewardOverview() { return null; }
            @Override public List<RewardableModuleEntry> listRewardableModules() { return null; }
        };

        String setLevel(String account, int level);
        String resetLevel(String account);
        String adjustXp(String account, long amount, boolean give);
        String setLevelXpRequirement(int level, long amount);
        String adjustCoins(String account, long amount, String action, String reason);
        String setReward(int level, String rewardId);
        String takeReward(int level, String rewardId);
        String createLevel(int level, String id);
        List<AccountLevelEntry> listAccounts();
        RewardOverview getRewardOverview();
        List<RewardableModuleEntry> listRewardableModules();
    }

    public static final class AccountLevelEntry {
        public final String alphaAccount;
        public final int level;
        public AccountLevelEntry(String alphaAccount, int level) {
            this.alphaAccount = alphaAccount == null ? "" : alphaAccount;
            this.level = level;
        }
    }

    public static final class RewardOverview {
        public final List<LevelRewardEntry> levelsWithRewards;
        public final List<Integer> levelsWithoutRewards;
        public RewardOverview(List<LevelRewardEntry> withRewards, List<Integer> withoutRewards) {
            this.levelsWithRewards = withRewards == null ? Collections.<LevelRewardEntry>emptyList()
                    : new ArrayList<LevelRewardEntry>(withRewards);
            this.levelsWithoutRewards = withoutRewards == null ? Collections.<Integer>emptyList()
                    : new ArrayList<Integer>(withoutRewards);
        }
    }

    public static final class RewardableModuleEntry {
        public final String moduleId;
        public final String displayName;
        public final String category;
        public RewardableModuleEntry(String moduleId, String displayName, String category) {
            this.moduleId = moduleId == null ? "" : moduleId;
            this.displayName = displayName == null ? this.moduleId : displayName;
            this.category = category == null ? "" : category;
        }
    }

    public static final class LevelRewardEntry {
        public final int level;
        public final List<String> rewardIds;
        public LevelRewardEntry(int level, List<String> rewardIds) {
            this.level = level;
            this.rewardIds = rewardIds == null ? Collections.<String>emptyList()
                    : new ArrayList<String>(rewardIds);
        }
    }

    private static final class TerminalGui extends AlphaGuiScreen {
        private static final int CLOSE_BUTTON = 1;
        private static final int ACCENT = 0xFFFFD866;
        private static final ResourceLocation ALPHA_LOGO =
                new ResourceLocation("alphastaffmod", "textures/gui/alpha_client_logo.png");
        private final ICommandSender sender;
        private final List<String> output = new ArrayList<String>();
        private GuiTextField input;
        private int scrollOffset;
        private int panelLeft, panelTop, panelWidth, panelHeight;
        private int outputLeft, outputTop, outputRight, outputBottom;

        private TerminalGui(ICommandSender sender) {
            this.sender = sender;
            output.add("AlphaClient Command Processor [Version 1.0]");
            output.add("(c) AlphaClient. All rights reserved.");
            output.add("");
            output.add("Type \"help\" to display the available commands.");
            output.add("");
        }

        @Override public void initGui() {
            Keyboard.enableRepeatEvents(true);
            buttonList.clear();
            panelWidth = Math.min(560, Math.max(320, width - 32));
            panelHeight = Math.min(360, Math.max(220, height - 32));
            panelLeft = (width - panelWidth) / 2;
            panelTop = (height - panelHeight) / 2;
            outputLeft = panelLeft + 16;
            outputTop = panelTop + 58;
            outputRight = panelLeft + panelWidth - 16;
            outputBottom = panelTop + panelHeight - 54;
            buttonList.add(new AlphaMenuButton(CLOSE_BUTTON,
                    panelLeft + panelWidth - 30, panelTop + 10, 18, 18, "X"));
            int commandBarTop = panelTop + panelHeight - 43;
            int commandBarHeight = 32;
            int fieldHeight = 22;
            int fieldTop = commandBarTop + (commandBarHeight - fieldHeight) / 2;
            int fieldLeft = outputLeft + 34;
            int fieldWidth = outputRight - fieldLeft - 12;
            input = new GuiTextField(0, fontRendererObj, fieldLeft, fieldTop, fieldWidth, fieldHeight);
            input.setMaxStringLength(256);
            input.setFocused(true);
            input.setEnableBackgroundDrawing(false);
            input.setTextColor(0xFFF0F2F6);
            input.setDisabledTextColour(0xFFB8BDC8);
        }

        @Override public void onGuiClosed() {
            Keyboard.enableRepeatEvents(false);
        }

        @Override protected void actionPerformed(GuiButton button) throws IOException {
            if (button != null && button.id == CLOSE_BUTTON) mc.displayGuiScreen(null);
        }

        @Override protected void keyTyped(char typedChar, int keyCode) throws IOException {
            if (!isFounder(sender)) {
                output.add("ACCESS REVOKED. Terminal closed.");
                mc.displayGuiScreen(null);
                return;
            }
            if (keyCode == Keyboard.KEY_ESCAPE) {
                mc.displayGuiScreen(null);
                return;
            }
            if (input != null && input.isFocused() && keyCode == Keyboard.KEY_RETURN) {
                String line = input.getText();
                input.setText("");
                executeTerminalLine(line);
                return;
            }
            if (input != null) input.textboxKeyTyped(typedChar, keyCode);
            super.keyTyped(typedChar, keyCode);
        }

        @Override protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
            super.mouseClicked(mouseX, mouseY, mouseButton);
            if (input != null) input.mouseClicked(mouseX, mouseY, mouseButton);
        }

        @Override public void handleMouseInput() throws IOException {
            super.handleMouseInput();
            int wheel = org.lwjgl.input.Mouse.getEventDWheel();
            if (wheel != 0) {
                scrollOffset += wheel > 0 ? 2 : -2;
                scrollOffset = Math.max(0, Math.min(scrollOffset, Math.max(0, displayLineCount() - visibleLines())));
            }
        }

        private int visibleLines() { return Math.max(4, (outputBottom - outputTop - 18) / 12); }

        private int displayLineCount() {
            int count = 0;
            int maxTextWidth = outputRight - outputLeft - 20;
            for (String line : output) count += wrapLine(line, maxTextWidth).size();
            return count;
        }

        private void executeTerminalLine(String line) {
            if (!isFounder(sender)) {
                output.add("ACCESS DENIED. Founder authorization is required.");
                mc.displayGuiScreen(null);
                return;
            }
            String enteredLine = line == null ? "" : line.trim();
            List<String> args = tokenize(enteredLine);
            if (args.isEmpty()) return;
            scrollOffset = 0;
            output.add("C:\\AlphaClient\\Founder> " + enteredLine);
            String command = args.get(0).toLowerCase(Locale.ROOT);
            String normalizedCommand = command.startsWith("/") ? command.substring(1) : command;
            if ("help".equals(normalizedCommand)) {
                addHelp();
                return;
            }
            AdminBackend currentBackend = backend;
            String result;
            try {
                if (("setlevel".equals(command) || "set".equals(command)) && args.size() == 3) {
                    result = currentBackend.setLevel(args.get(1), parseInt(args.get(2), "level"));
                } else if (("resetlevel".equals(command) || "reset".equals(command)) && args.size() == 2) {
                    result = currentBackend.resetLevel(args.get(1));
                } else if ("givexp".equals(command) && args.size() == 3) {
                    result = currentBackend.adjustXp(args.get(1), parseLong(args.get(2), "amount"), true);
                } else if ("takexp".equals(command) && args.size() == 3) {
                    result = currentBackend.adjustXp(args.get(1), parseLong(args.get(2), "amount"), false);
                } else if ("setlevelxp".equals(normalizedCommand) && args.size() == 3) {
                    result = currentBackend.setLevelXpRequirement(
                            parseInt(args.get(1), "level"), parseLong(args.get(2), "XP requirement"));
                } else if (("setreward".equals(command) || "modreward".equals(normalizedCommand)) && args.size() == 3) {
                    result = currentBackend.setReward(parseInt(args.get(1), "level"), args.get(2));
                } else if (("modules".equals(normalizedCommand) || "modulelist".equals(normalizedCommand)) && args.size() == 1) {
                    printRewardableModules(currentBackend.listRewardableModules());
                    return;
                } else if ("takereward".equals(command) && args.size() == 3) {
                    result = currentBackend.takeReward(parseInt(args.get(1), "level"), args.get(2));
                } else if ("newlevel".equals(command) && args.size() == 3) {
                    result = currentBackend.createLevel(parseInt(args.get(1), "new level"), args.get(2));
                } else if ("list".equals(command) && args.size() == 1) {
                    printAccounts(currentBackend.listAccounts());
                    return;
                } else if ("rewardlist".equals(normalizedCommand) && args.size() == 1) {
                    printRewardOverview(currentBackend.getRewardOverview());
                    return;
                } else if ("alphacoins".equals(normalizedCommand) && args.size() >= 4) {
                    String coinAction = args.get(1).toLowerCase(Locale.ROOT);
                    if (("givecoins".equals(coinAction) || "takecoins".equals(coinAction)) && args.size() == 4) {
                        result = currentBackend.adjustCoins(args.get(2),
                                parseLong(args.get(3), "amount"), coinAction, null);
                    } else if ("giveaway".equals(coinAction) && args.size() >= 5) {
                        StringBuilder reason = new StringBuilder();
                        for (int i = 4; i < args.size(); i++) {
                            if (reason.length() > 0) reason.append(' ');
                            reason.append(args.get(i));
                        }
                        result = currentBackend.adjustCoins(args.get(2),
                                parseLong(args.get(3), "amount"), coinAction, reason.toString());
                    } else {
                        output.add("Invalid AlphaCoins command or arguments. Type help.");
                        return;
                    }
                } else {
                    output.add("Invalid command or arguments. Type help.");
                    return;
                }
                output.add(result == null || result.trim().isEmpty()
                        ? "Backend returned no status message." : result);
            } catch (NumberFormatException exception) {
                output.add(exception.getMessage());
            } catch (Exception exception) {
                String message = exception.getMessage();
                output.add("Command failed: " + (message == null ? "unknown backend error" : message));
            }
        }

        private void printAccounts(List<AccountLevelEntry> accounts) {
            output.add("ACCOUNTS WITH AN ALPHA LEVEL");
            if (accounts == null) {
                output.add("Account directory is not configured.");
                return;
            }
            if (accounts.isEmpty()) {
                output.add("No Alpha Level accounts were returned.");
                return;
            }
            for (AccountLevelEntry entry : accounts) {
                if (entry != null) output.add(entry.alphaAccount + " - Level " + entry.level);
            }
        }

        private void printRewardableModules(List<RewardableModuleEntry> modules) {
            output.add("REWARDABLE ALPHAPerms MODULES (module ID is the reward ID)");
            if (modules == null) {
                output.add("Module catalogue is unavailable. Check Founder session or backend configuration.");
                return;
            }
            if (modules.isEmpty()) {
                output.add("No enabled non-Founder modules were returned.");
                return;
            }
            for (RewardableModuleEntry module : modules) {
                if (module != null) output.add(module.displayName + " [" + module.moduleId + "] - " + module.category);
            }
            output.add("Assign one with: modreward <level> <module_id>");
        }

        private void printRewardOverview(RewardOverview overview) {
            output.add("LEVELS WITH REWARDS");
            if (overview == null) {
                output.add("Reward registry is not configured.");
                return;
            }
            if (overview.levelsWithRewards.isEmpty()) output.add("None");
            for (LevelRewardEntry entry : overview.levelsWithRewards) {
                if (entry != null) output.add("Level " + entry.level + " - " + join(entry.rewardIds));
            }
            output.add("LEVELS WITHOUT REWARDS");
            if (overview.levelsWithoutRewards.isEmpty()) output.add("None");
            for (Integer level : overview.levelsWithoutRewards) {
                if (level != null) output.add("Level " + level);
            }
        }

        private static String join(List<String> values) {
            if (values == null || values.isEmpty()) return "(no reward IDs returned)";
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < values.size(); i++) {
                if (i > 0) builder.append(", ");
                builder.append(values.get(i));
            }
            return builder.toString();
        }

        private void addHelp() {
            output.add("");
            output.add("============================================================");
            output.add("                 ALPHACLIENT FOUNDER HELP");
            output.add("============================================================");
            output.add("");
            output.add("[ ALPHA LEVEL MANAGEMENT ]");
            output.add("  set <alpha account> <level>       Set an account's level");
            output.add("  reset <alpha account>             Reset an account's level");
            output.add("  setlevelxp <level> <amount>       Set XP needed for next level");
            output.add("  newlevel <new level> <id>         Create a level entry");
            output.add("  list                              List accounts with Alpha Level");
            output.add("");
            output.add("[ XP MANAGEMENT ]");
            output.add("  givexp <alpha account> <amount>   Add XP to an account");
            output.add("  takexp <alpha account> <amount>   Remove XP from an account");
            output.add("");
            output.add("[ LEVEL REWARDS ]");
            output.add("  setreward <level> <id>            Assign any supported reward ID to a level");
            output.add("  modules                           List enabled AlphaPerms module IDs eligible as rewards");
            output.add("  modreward <level> <module_id>     Assign an AlphaPerms module reward by its exact ID");
            output.add("  takereward <level> <id>           Remove a reward from a level");
            output.add("  rewardlist                        Show levels with/without rewards");
            output.add("  Reward IDs: rank:<rank_key>, alphacoins:<amount>, cosmetic:<id>");
            output.add("  Unprefixed IDs are treated as AlphaPerms module IDs and checked against the enabled catalogue.");
            output.add("  Example: rank:scout | alphacoins:500 | cosmetic:aurora_cape");
            output.add("");
            output.add("[ ALPHACOINS ]");
            output.add("  /alphacoins givecoins <account> <amount>");
            output.add("  /alphacoins takecoins <account> <amount>");
            output.add("  /alphacoins giveaway <account> <amount> <reason>");
            output.add("  Uses the Founder-only terminal and Supabase wallet.");
            output.add("");
            output.add("[ TERMINAL ]");
            output.add("  help                              Display this command overview");
            output.add("  /alphalevel open                  Open this terminal from chat");
            output.add("");
            output.add("============================================================");
            output.add("");
        }

        private static int parseInt(String value, String label) {
            try { return Integer.parseInt(value); }
            catch (NumberFormatException exception) { throw new NumberFormatException(label + " must be a whole number."); }
        }

        private static long parseLong(String value, String label) {
            try {
                long parsed = Long.parseLong(value);
                if (parsed < 1L) throw new NumberFormatException();
                return parsed;
            } catch (NumberFormatException exception) {
                throw new NumberFormatException(label + " must be a positive whole number.");
            }
        }

        /** Supports quoted account names and IDs containing spaces. */
        private static List<String> tokenize(String line) {
            List<String> tokens = new ArrayList<String>();
            StringBuilder token = new StringBuilder();
            boolean quoted = false;
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (c == '"') { quoted = !quoted; }
                else if (Character.isWhitespace(c) && !quoted) {
                    if (token.length() > 0) { tokens.add(token.toString()); token.setLength(0); }
                } else token.append(c);
            }
            if (token.length() > 0) tokens.add(token.toString());
            if (quoted) {
                tokens.clear();
                tokens.add("__INVALID_QUOTES__");
            }
            return tokens;
        }

        @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
            drawRect(0, 0, width, height, 0x18000000);
            int right = panelLeft + panelWidth;
            int bottom = panelTop + panelHeight;
            AlphaMenuRender.roundedRect(panelLeft + 2, panelTop + 3, right + 2, bottom + 3, 11, 0x55000000);
            AlphaMenuRender.roundedRect(panelLeft, panelTop, right, bottom, 11, 0xF20D1017);
            AlphaMenuRender.roundedOutline(panelLeft, panelTop, right, bottom, 11, 0x99515A68);

            mc.getTextureManager().bindTexture(ALPHA_LOGO);
            GlStateManager.color(1F, 1F, 1F, 1F);
            drawScaledCustomSizeModalRect(panelLeft + 16, panelTop + 9, 0F, 0F, 1024, 1024, 34, 34, 1024F, 1024F);
            drawString(fontRendererObj, "Alpha Level", panelLeft + 58, panelTop + 15, 0xFFF0F1F4);
            drawString(fontRendererObj, "FOUNDER TERMINAL", panelLeft + 58, panelTop + 29, ACCENT);
            drawString(fontRendererObj, "SECURE SESSION", panelLeft + panelWidth - 116, panelTop + 33, 0xFF8F98A8);

            drawRect(outputLeft, outputTop, outputRight, outputBottom, 0xFF050505);
            drawRect(outputLeft, outputTop, outputRight, outputTop + 1, 0xFF343434);
            drawRect(outputLeft, outputBottom - 1, outputRight, outputBottom, 0xFF343434);
            drawRect(outputLeft, outputTop, outputLeft + 1, outputBottom, 0xFF343434);
            drawRect(outputRight - 1, outputTop, outputRight, outputBottom, 0xFF343434);
            int maxTextWidth = outputRight - outputLeft - 20;
            List<String> displayLines = new ArrayList<String>();
            for (String entry : output) displayLines.addAll(wrapLine(entry, maxTextWidth));
            int first = Math.max(0, displayLines.size() - visibleLines() - scrollOffset);
            int last = Math.min(displayLines.size(), first + visibleLines());
            int lineY = outputTop + 10;
            for (int i = first; i < last; i++) {
                String line = displayLines.get(i);
                int color = line.startsWith("ACCESS") || line.startsWith("ERROR:")
                        || line.startsWith("Command failed") ? 0xFFFF6B6B : 0xFFE6E6E6;
                drawString(fontRendererObj, line, outputLeft + 10, lineY, color);
                lineY += 12;
            }

            int commandBarTop = panelTop + panelHeight - 43;
            int commandBarBottom = panelTop + panelHeight - 11;
            AlphaMenuRender.roundedRect(outputLeft, commandBarTop, outputRight, commandBarBottom, 7, 0xE10B0F16);
            AlphaMenuRender.roundedOutline(outputLeft, commandBarTop, outputRight, commandBarBottom, 7,
                    input != null && input.isFocused() ? 0xAAFFD866 : 0x66515A68);
            drawRect(outputLeft + 1, commandBarTop + 7, outputLeft + 3, commandBarBottom - 7, ACCENT);
            drawString(fontRendererObj, ">", outputLeft + 13, commandBarTop + 12, ACCENT);
            if (input != null) {
                input.drawTextBox();
                if (input.getText().isEmpty()) {
                    drawString(fontRendererObj, "Enter command  ·  type help", outputLeft + 34,
                            commandBarTop + 12, 0xFF788292);
                }
            }
            super.drawScreen(mouseX, mouseY, partialTicks);
        }

        private List<String> wrapLine(String value, int maxWidth) {
            List<String> lines = new ArrayList<String>();
            if (value == null || value.isEmpty()) {
                lines.add("");
                return lines;
            }
            String remaining = value;
            while (!remaining.isEmpty()) {
                int end = remaining.length();
                while (end > 1 && fontRendererObj.getStringWidth(remaining.substring(0, end)) > maxWidth) {
                    end--;
                }
                if (end < remaining.length()) {
                    int breakAt = remaining.lastIndexOf(' ', end);
                    if (breakAt > 0) end = breakAt;
                }
                lines.add(remaining.substring(0, end));
                remaining = remaining.substring(end).replaceFirst("^\\s+", "");
            }
            return lines;
        }

        @Override public boolean doesGuiPauseGame() { return false; }
    }
}
