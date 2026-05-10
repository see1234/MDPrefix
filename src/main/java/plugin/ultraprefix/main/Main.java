package plugin.ultraprefix.main;

import org.bukkit.plugin.java.*;
import plugin.ultraprefix.main.db.*;
import org.bukkit.command.*;
import plugin.ultraprefix.main.commands.*;
import org.bukkit.*;
import plugin.ultraprefix.main.listener.*;
import org.bukkit.event.*;
import org.bukkit.plugin.*;
import plugin.ultraprefix.main.auction.*;
import plugin.ultraprefix.main.placeholder.*;
import org.bukkit.entity.*;
import plugin.ultraprefix.main.dataplayer.*;
import java.util.*;

public class Main extends JavaPlugin
{
    public static Main instance;
    private DatabaseManager databaseManager;
    
    public static Main getInstance() {
        return Main.instance;
    }
    
    public void onEnable() {
        (Main.instance = this).saveDefaultConfig();
        this.databaseManager = new DatabaseManager();
        this.getCommand("mdprefixs").setExecutor((CommandExecutor)new CommandAdminPrefix());
        this.getCommand("mdprefix").setExecutor((CommandExecutor)new CommandMdPrefix());
        this.getCommand("mdprefixah").setExecutor((CommandExecutor)new CommandMdAuction());
        Bukkit.getPluginManager().registerEvents((Listener)new PrefixPlayerEvents(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new AuctionListener(), (Plugin)this);
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new Placeholder(this).register();
        }
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            final PrefixPlayer player = new PrefixPlayer(pl.getName());
            player.load(pl.getName());
        }
    }
    
    public void onDisable() {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            if (PrefixPlayer.players.containsKey(pl.getName())) {
                final PrefixPlayer player = PrefixPlayer.getPrefixPlayer(pl.getName());
                player.unload(pl.getName());
            }
        }
        PrefixPlayer.players.clear();
        this.databaseManager.closeConnection();
    }
    
    public DatabaseManager getDatabaseManager() {
        return this.databaseManager;
    }
}
