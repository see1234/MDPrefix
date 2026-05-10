package plugin.ultraprefix.main.commands;

import org.bukkit.command.*;
import org.bukkit.entity.*;
import plugin.ultraprefix.main.auction.*;
import plugin.ultraprefix.main.dataplayer.*;
import plugin.ultraprefix.main.*;
import plugin.ultraprefix.main.db.*;
import org.bukkit.*;
import java.util.*;

public class CommandMdAuction implements CommandExecutor
{
    public boolean onCommand(final CommandSender sender, final Command command, final String s, final String[] args) {
        if (!command.getName().equalsIgnoreCase("mdprefixah")) {
            return true;
        }
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cOnly Player");
            return true;
        }
        if (args.length == 0) {
            Auction.openInventory((Player)sender, 0);
        }
        else if (args[0].equalsIgnoreCase("sell")) {
            if (!PrefixPlayer.players.containsKey(sender.getName())) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.playernotreg").replace("&", "§"));
                return true;
            }
            if (args.length != 3) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.argslenght").replace("&", "§"));
                return true;
            }
            try {
                if (Integer.parseInt(args[2].replace("#", "")) <= 0) {
                    return true;
                }
            }
            catch (Exception ex2) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.auction.error").replace("&", "§"));
            }
            final PrefixPlayer pl = PrefixPlayer.getPrefixPlayer(sender.getName());
            try {
                final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
                final StringBuilder sb = new StringBuilder("INSERT INTO ");
                Main.getInstance().getDatabaseManager();
                databaseManager.update(sb.append(DatabaseManager.getName()).append("_auction").append(" (name, ownername, summa, startTime) VALUES('").append(pl.getPrefixes().get(Integer.parseInt(args[1].replace("#", "")) - 1)).append("', '").append(sender.getName()).append("', '").append(args[2].replace("#", "")).append("', '").append(System.currentTimeMillis()).append("');").toString());
                if (pl.getPrefixes().get(Integer.parseInt(args[1].replace("#", "")) - 1).equalsIgnoreCase(pl.getPrefix())) {
                    pl.setPrefix("");
                    if (Bukkit.getPluginManager().getPlugin("LuckPerms") != null) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "lp user " + sender.getName() + " meta clear");
                    }
                    if (Bukkit.getPluginManager().getPlugin("PermissionsEx") != null) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "pex user " + sender.getName() + " prefix " + "\"\"");
                    }
                }
                final String text = pl.getPrefixes().get(Integer.parseInt(args[1].replace("#", "")) - 1);
                pl.removePrefixes(text);
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.auction.sell").replace("&", "§"));
            }
            catch (Exception ex) {
                sender.sendMessage(Main.getInstance().getConfig().getString("prefix.auction.error").replace("&", "§"));
                ex.printStackTrace();
            }
        }
        else {
            for (final String help : Main.getInstance().getConfig().getStringList("helpah")) {
                sender.sendMessage(help.replace("&", "§"));
            }
        }
        return true;
    }
}
