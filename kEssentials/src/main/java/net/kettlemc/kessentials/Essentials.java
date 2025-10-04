package net.kettlemc.kessentials;

import net.kettlemc.kcommon.bukkit.ContentManager;
import net.kettlemc.kcommon.language.MessageManager;
import net.kettlemc.kessentials.command.*;
import net.kettlemc.kessentials.command.gui.AnvilCommand;
import net.kettlemc.kessentials.command.gui.EnchantingTableCommand;
import net.kettlemc.kessentials.command.gui.EnderchestCommand;
import net.kettlemc.kessentials.command.gui.WorkbenchCommand;
import net.kettlemc.kessentials.command.home.DeleteHomeCommand;
import net.kettlemc.kessentials.command.home.HomeCommand;
import net.kettlemc.kessentials.command.home.SetHomeCommand;
import net.kettlemc.kessentials.command.tpa.TPACommand;
import net.kettlemc.kessentials.command.tpa.TPAcceptCommand;
import net.kettlemc.kessentials.command.tpa.TPDenyCommand;
import net.kettlemc.kessentials.command.tpa.TPListCommand;
import net.kettlemc.kessentials.command.warp.DeleteWarpCommand;
import net.kettlemc.kessentials.command.warp.SetWarpCommand;
import net.kettlemc.kessentials.command.warp.WarpCommand;
import net.kettlemc.kessentials.command.warp.SpawnCommand;
import net.kettlemc.kessentials.config.Configuration;
import net.kettlemc.kessentials.config.Messages;
import net.kettlemc.kessentials.discord.DiscordBot;
import net.kettlemc.kessentials.discord.listener.bukkit.*;
import net.kettlemc.kessentials.listener.*;
import net.kettlemc.kessentials.teleport.HomeHandler;
import net.kettlemc.kessentials.teleport.WarpHandler;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class Essentials extends JavaPlugin {

    private static Essentials INSTANCE;
    private MessageManager messageManager;
    private ContentManager contentManager;
    private DiscordBot discordBot;
    private HomeHandler homeHandler;
    private WarpHandler warpHandler;

    public static Essentials instance() { return INSTANCE; }
    public MessageManager messages() { return messageManager; }
    public ContentManager contentManager() { return contentManager; }
    public DiscordBot getDiscordBot() { return discordBot; }
    public HomeHandler homeHandler() { return homeHandler; }
    public WarpHandler warpHandler() { return warpHandler; }
    public static LuckPerms luckPerms() { return LuckPermsProvider.get(); }

    @Override
    public void onEnable() {
        INSTANCE = this;

        // Init managers
        this.messageManager = new MessageManager();
        this.contentManager = new ContentManager(this);
        this.homeHandler = new HomeHandler();
        this.warpHandler = new WarpHandler();

        this.homeHandler.init();
        this.warpHandler.loadWarps();

        // Config and messages
        Configuration.load();
        Messages.load();

        // Register commands
        try {
            this.contentManager.registerCommand("tpa", new TPACommand());
            this.contentManager.registerCommand("tpaccept", new TPAcceptCommand());
            this.contentManager.registerCommand("tpdeny", new TPDenyCommand());
            this.contentManager.registerCommand("tplist", new TPListCommand());
            this.contentManager.registerCommand("gamemode", new GamemodeCommand());
            this.contentManager.registerCommand("suicide", new SuicideCommand());
            this.contentManager.registerCommand("f3d", new F3DCommand());
            this.contentManager.registerCommand("speed", new SpeedCommand());
            this.contentManager.registerCommand("fly", new FlyCommand());
            this.contentManager.registerCommand("chatclear", new ChatClearCommand());
            this.contentManager.registerCommand("enderchest", new EnderchestCommand());
            this.contentManager.registerCommand("teleportplayer", new TeleportPlayerCommand());
            this.contentManager.registerCommand("freeze", new FreezeCommand());
            this.contentManager.registerCommand("vanish", new VanishCommand());
            this.contentManager.registerCommand("heal", new HealCommand());
            this.contentManager.registerCommand("feed", new FeedCommand());
            this.contentManager.registerCommand("repair", new RepairCommand());
            this.contentManager.registerCommand("inventorysee", new InventorySeeCommand());
            this.contentManager.registerCommand("armorsee", new ArmorSeeCommand());
            this.contentManager.registerCommand("home", new HomeCommand());
            this.contentManager.registerCommand("sethome", new SetHomeCommand());
            this.contentManager.registerCommand("deletehome", new DeleteHomeCommand());
            this.contentManager.registerCommand("warp", new WarpCommand());
            this.contentManager.registerCommand("setwarp", new SetWarpCommand());
            this.contentManager.registerCommand("deletewarp", new DeleteWarpCommand());
            this.contentManager.registerCommand("spawn", new SpawnCommand());
            this.contentManager.registerCommand("kessentials", new KEssentialsCommand());
            this.contentManager.registerCommand("material", new MaterialCommand());
            this.contentManager.registerCommand("enchantingtable", new EnchantingTableCommand());
            this.contentManager.registerCommand("workbench", new WorkbenchCommand());
            this.contentManager.registerCommand("anvil", new AnvilCommand());
        } catch (Throwable t) {
            getLogger().warning("Command registration failed: " + t.getMessage());
        }

        // Disabled command executors from config
        try {
            Configuration.DISABLED_COMMANDS.getValue().forEach(cmd -> {
                var bcmd = getCommand(cmd);
                if (bcmd != null) bcmd.setExecutor(new DisabledCommandExecutor());
            });
        } catch (Throwable t) {
            getLogger().warning("Failed to install disabled-command executors: " + t.getMessage());
        }

        // Register listeners (safe)
        try {
            this.contentManager.registerListener(new JoinQuitListener());
            this.contentManager.registerListener(new BlockListener());
            this.contentManager.registerListener(new PlayerMoveListener());
            this.contentManager.registerListener(new InventoryClickListener());
            this.contentManager.registerListener(new CommandListener());
            this.contentManager.registerListener(new EnchantingTableListener());
        } catch (Throwable t) {
            getLogger().warning("Listener registration failed: " + t.getMessage());
        }

        // Discord (optional)
        try {
            if (net.kettlemc.kessentials.config.DiscordConfiguration.load()) {
                String token = net.kettlemc.kessentials.config.DiscordConfiguration.DISCORD_TOKEN.getValue();
                if (token != null && !token.isBlank() && !"YOUR TOKEN".equalsIgnoreCase(token.trim())) {
                    this.discordBot = new DiscordBot();
                    if (!this.discordBot.enable()) {
                        getLogger().warning("Discord bot startup failed, disabling integration.");
                        this.discordBot = null;
                    } else {
                        // Register listeners that forward events to Discord
                        this.contentManager.registerListener(new net.kettlemc.kessentials.discord.listener.bukkit.DiscordJoinQuitListener());
                        this.contentManager.registerListener(new net.kettlemc.kessentials.discord.listener.bukkit.DiscordAsyncChatListener());
                        this.contentManager.registerListener(new net.kettlemc.kessentials.discord.listener.bukkit.DiscordClearLaggListener());
                    }
                } else {
                    getLogger().info("Discord token not configured – skipping Discord integration.");
                }
            } else {
                getLogger().warning("Failed to load Discord configuration; skipping Discord integration.");
            }
        } catch (Throwable t) {
            getLogger().warning("Discord init failed: " + t.getMessage());
            this.discordBot = null;
        }
    }

    @Override
    public void onDisable() {
        if (this.warpHandler != null) {
            this.warpHandler.unload();
        }
        if (this.homeHandler != null) {
            this.homeHandler.unload();
        }
        if (this.discordBot != null) {
            try {
                this.discordBot.shutdown();
            } catch (Throwable t) {
                getLogger().warning("Discord shutdown failed: " + t.getMessage());
            }
            this.discordBot = null;
        }
        net.kettlemc.kessentials.config.DiscordConfiguration.unload();
    }

    /** Permission checker used by most commands */
    public boolean checkPermission(CommandSender sender, Command command, boolean allowConsole) {
        if (sender instanceof ConsoleCommandSender) return allowConsole;
        String perm = command != null ? command.getPermission() : null;
        if (perm != null && !perm.isEmpty()) return sender.hasPermission(perm);
        String label = command != null ? command.getName() : "";
        return sender.hasPermission("kessentials." + label) || sender.isOp();
    }
}
