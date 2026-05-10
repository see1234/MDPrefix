package plugin.ultraprefix.main.commands;

import org.bukkit.command.*;
import org.bukkit.entity.*;
import plugin.ultraprefix.main.*;
import plugin.ultraprefix.main.dataplayer.*;
import org.bukkit.*;
import plugin.ultraprefix.main.db.*;
import java.util.*;

public class CommandMdPrefix implements CommandExecutor
{
    public boolean onCommand(final CommandSender sender, final Command command, final String s, final String[] args) {
        if (!command.getName().equalsIgnoreCase("mdprefix")) {
            return true;
        }
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cOnly Player");
            return true;
        }
        if (args.length == 0) {
            for (final String help : Main.getInstance().getConfig().getStringList("help")) {
                sender.sendMessage(help.replace("&", "§"));
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("buy")) {
            if (!PrefixPlayer.players.containsKey(sender.getName())) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.playernotreg").replace("&", "§"));
                return true;
            }
            if (args.length != 2) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.argslenght").replace("&", "§"));
                return true;
            }
            if (args[1].contains("&k")) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.argscontainsk").replace("&", "§"));
                return true;
            }
            final PrefixPlayer pl = PrefixPlayer.getPrefixPlayer(sender.getName());
            if (pl.getCountPrefix() <= 0) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.not").replace("&", "§"));
                return true;
            }
            if (!Main.getInstance().getDatabaseManager().playerhasPrefixs(args[1]).equalsIgnoreCase("null")) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.has").replace("%player%", Main.getInstance().getDatabaseManager().playerhasPrefixfs(args[1])).replace("&", "§"));
                return true;
            }
            if (args[1].length() > 16) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.args").replace("&", "§"));
                return true;
            }
            pl.addPrefixes(args[1].replace("&", "§").replace("_", " "));
            pl.setPrefix(args[1].replace("&", "§").replace("_", " "));
            pl.addCountPrefix(-1);
            sender.sendMessage(Main.getInstance().getConfig().getString("prefix.sucess").replace("&", "§"));
            if (Bukkit.getPluginManager().getPlugin("LuckPerms") != null) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "lp user " + sender.getName() + " meta setprefix \"" + pl.getPrefix() + " \"");
            }
            if (Bukkit.getPluginManager().getPlugin("PermissionsEx") != null) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "pex user " + sender.getName() + " prefix \"" + pl.getPrefix() + " \"");
            }
            final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
            final StringBuilder sb = new StringBuilder("INSERT INTO ");
            Main.getInstance().getDatabaseManager();
            databaseManager.update(sb.append(DatabaseManager.getName()).append("_prefixs").append(" (name, prefix) VALUES('").append(sender.getName()).append("', '").append(args[1]).append("')").toString());
        }
        else if (args[0].equalsIgnoreCase("off")) {
            if (!PrefixPlayer.players.containsKey(sender.getName())) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.playernotreg").replace("&", "§"));
                return true;
            }
            if (args.length != 1) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.argslenght").replace("&", "§"));
                return true;
            }
            final PrefixPlayer pl = PrefixPlayer.getPrefixPlayer(sender.getName());
            pl.setPrefix("");
            if (Bukkit.getPluginManager().getPlugin("LuckPerms") != null) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "lp user " + sender.getName() + " meta clear");
            }
            if (Bukkit.getPluginManager().getPlugin("PermissionsEx") != null) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "pex user " + sender.getName() + " prefix " + "\"\"");
            }
            sender.sendMessage(Main.getInstance().getConfig().getString("prefix.offs").replace("&", "§"));
        }
        else if (args[0].equalsIgnoreCase("set")) {
            if (!PrefixPlayer.players.containsKey(sender.getName())) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.playernotreg").replace("&", "§"));
                return true;
            }
            if (args.length != 2) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.argslenght").replace("&", "§"));
                return true;
            }
            final PrefixPlayer pl = PrefixPlayer.getPrefixPlayer(sender.getName());
            try {
                if (pl.getPrefixes().size() >= Integer.parseInt(args[1].replace("#", ""))) {
                    pl.setPrefix(pl.getPrefixes().get(Integer.parseInt(args[1].replace("#", "")) - 1));
                    if (Bukkit.getPluginManager().getPlugin("LuckPerms") != null) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "lp user " + sender.getName() + " meta setprefix \"" + pl.getPrefix() + " \"");
                    }
                    if (Bukkit.getPluginManager().getPlugin("PermissionsEx") != null) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "pex user " + sender.getName() + " prefix \"" + pl.getPrefix() + " \"");
                    }
                }
                else {
                    sender.sendMessage(Main.getInstance().getConfig().getString("prefix.set.error").replace("&", "§"));
                }
            }
            catch (Exception ex) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.set.error").replace("&", "§"));
            }
            sender.sendMessage(Main.getInstance().getConfig().getString("prefix.set.sucess").replace("&", "§"));
        }
        else if (args[0].equalsIgnoreCase("list")) {
            if (!PrefixPlayer.players.containsKey(sender.getName())) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.playernotreg").replace("&", "§"));
                return true;
            }
            if (args.length != 1) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.argslenght").replace("&", "§"));
                return true;
            }
            final PrefixPlayer pl = PrefixPlayer.getPrefixPlayer(sender.getName());
            int prefs = 0;
            sender.sendMessage(Main.getInstance().getConfig().getString("listinfo").replace("&", "§"));
            for (final String pref : pl.getPrefixes()) {
                ++prefs;
                sender.sendMessage(Main.getInstance().getConfig().getString("listpref").replace("%pref%", pref).replace("%count%", new StringBuilder().append(prefs).toString()).replace("&", "§"));
            }
        }
        else {
            for (final String help : Main.getInstance().getConfig().getStringList("help")) {
                sender.sendMessage(help.replace("&", "§"));
            }
        }
        return true;
    }
}
