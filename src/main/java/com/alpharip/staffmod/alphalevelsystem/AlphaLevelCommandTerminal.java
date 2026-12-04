package com.alpharip.staffmod.alphalevelsystem;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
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
        if (!isFounder(sender)) {
            reply(sender, "Access denied: the Alpha Level terminal is Founder-only.");
            return;
        }
        Minecraft.getMinecraft().displayGuiScreen(new TerminalGui(sender));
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
            @Override public String adjustCoins(String account, long amount, String action, String reason) { return unavailable(); }
            @Override public String setReward(int level, String rewardId) { return unavailable(); }
            @Override public String takeReward(int level, String rewardId) { return unavailable(); }
            @Override public String createLevel(int level, String id) { return unavailable(); }
            @Override public List<AccountLevelEntry> listAccounts() { return null; }
            @Override public RewardOverview getRewardOverview() { return null; }
        };

        String setLevel(String account, int level);
        String resetLevel(String account);
        String adjustXp(String account, long amount, boolean give);
        String adjustCoins(String account, long amount, String action, String reason);
        String setReward(int level, String rewardId);
        String takeReward(int level, String rewardId);
        String createLevel(int level, String id);
        List<AccountLevelEntry> listAccounts();
        RewardOverview getRewardOverview();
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

    public static final class LevelRewardEntry {
        public final int level;
        public final List<String> rewardIds;
        public LevelRewardEntry(int level, List<String> rewardIds) {
            this.level = level;
            this.rewardIds = rewardIds == null ? Collections.<String>emptyList()
                    : new ArrayList<String>(rewardIds);
        }
    }

    private static final class TerminalGui extends GuiScreen {
        private static final int CLOSE_BUTTON = 1;
        private final ICommandSender sender;
        private final List<String> output = new ArrayList<String>();
        private GuiTextField input;
        private int scrollOffset;

        private TerminalGui(ICommandSender sender) {
            this.sender = sender;
            output.add("ALPHA LEVEL FOUNDER TERMINAL");
            output.add("Commands are executed here, not in Minecraft chat.");
            output.add("Type help to view the available commands.");
            output.add("");
        }

        @Override public void initGui() {
            Keyboard.enableRepeatEvents(true);
            buttonList.clear();
            buttonList.add(new GuiButton(CLOSE_BUTTON, width - 78, 8, 68, 20, "Close"));
            input = new GuiTextField(0, fontRendererObj, 14, height - 31, width - 28, 20);
            input.setMaxStringLength(256);
            input.setFocused(true);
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
                scrollOffset = Math.max(0, Math.min(scrollOffset, Math.max(0, output.size() - visibleLines())));
            }
        }

        private int visibleLines() { return Math.max(4, (height - 92) / 12); }

        private void executeTerminalLine(String line) {
            if (!isFounder(sender)) {
                output.add("ACCESS DENIED. Founder authorization is required.");
                mc.displayGuiScreen(null);
                return;
            }
            List<String> args = tokenize(line == null ? "" : line.trim());
            if (args.isEmpty()) return;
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
                } else if ("setreward".equals(command) && args.size() == 3) {
                    result = currentBackend.setReward(parseInt(args.get(1), "level"), args.get(2));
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
            output.add("set <alpha account> <level>");
            output.add("reset <alpha account>");
            output.add("Aliases: setlevel, resetlevel");
            output.add("givexp <alpha account> <amount> - add this amount of XP");
            output.add("takexp <alpha account> <amount> - remove this amount of XP");
            output.add("Aliases: set, reset");
            output.add("setreward <level> <id> - stores any opaque reward ID");
            output.add("takereward <level> <id>");
            output.add("list - accounts with an Alpha Level");
            output.add("newlevel <new level> <id>");
            output.add("rewardlist - levels with rewards and levels without rewards");
            output.add("/alphacoins givecoins <alpha account> <amount>");
            output.add("/alphacoins takecoins <alpha account> <amount>");
            output.add("/alphacoins giveaway <alpha account> <amount> <reason>");
            output.add("AlphaCoins commands use the same Founder-only terminal and Supabase wallet.");
            output.add("/alphalevel open - open this protected terminal from chat.");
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
            drawDefaultBackground();
            drawRect(8, 8, width - 8, height - 8, 0xF00B0D12);
            drawRect(8, 8, width - 8, 10, 0xFFFFC83D);
            drawString(fontRendererObj, "ALPHA LEVEL // FOUNDER TERMINAL", 16, 16, 0xFFFFC83D);
            drawString(fontRendererObj, "SECURE SESSION", width - 112, 16, 0xFF8F98A8);
            int lineY = 38;
            int first = Math.max(0, output.size() - visibleLines() - scrollOffset);
            int last = Math.min(output.size(), first + visibleLines());
            for (int i = first; i < last; i++) {
                String text = output.get(i);
                drawString(fontRendererObj, text, 16, lineY, text.startsWith("ACCESS") ? 0xFFFF7777 : 0xFFE0E4EB);
                lineY += 12;
            }
            drawRect(12, height - 36, width - 12, height - 34, 0xFF343A46);
            if (input != null) {
                input.drawTextBox();
                if (input.getText().isEmpty()) drawString(fontRendererObj, "> enter command (help)", 18, height - 25, 0xFF707989);
            }
            super.drawScreen(mouseX, mouseY, partialTicks);
        }

        @Override public boolean doesGuiPauseGame() { return false; }
    }
}
