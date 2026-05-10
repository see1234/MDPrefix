package plugin.ultraprefix.main.commands;

import org.bukkit.command.*;
import org.bukkit.entity.*;
import plugin.ultraprefix.main.*;
import plugin.ultraprefix.main.db.*;
import org.bukkit.*;
import plugin.ultraprefix.main.dataplayer.*;
import java.sql.*;
import java.util.*;

public class CommandAdminPrefix implements CommandExecutor
{
    public boolean onCommand(final CommandSender sender, final Command command, final String s, final String[] args) {
        if (!command.getName().equalsIgnoreCase("mdprefixs")) {
            return true;
        }
        if (sender instanceof Player) {
            sender.sendMessage("§cOnly Console");
            return true;
        }
        if (args[0].equalsIgnoreCase("add")) {
            if (args.length != 2) {
                sender.sendMessage("error");
                return true;
            }
            if (!Main.getInstance().getDatabaseManager().playerExists(args[1])) {
                final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
                final StringBuilder sb = new StringBuilder("INSERT INTO ");
                Main.getInstance().getDatabaseManager();
                databaseManager.update(sb.append(DatabaseManager.getName()).append(" (name, prefix, prefixs, donateprefix) VALUES('").append(args[1]).append("', '").append("', '").append("', '").append("1").append("')").toString());
                sender.sendMessage("success");
                if (Bukkit.getPlayer(args[1]) != null) {
                    final PrefixPlayer player = new PrefixPlayer(args[1]);
                    player.load(args[1]);
                }
            }
            else {
                sender.sendMessage("success");
                if (Bukkit.getPlayer(args[1]) != null) {
                    final PrefixPlayer player = PrefixPlayer.getPrefixPlayer(args[1]);
                    player.addCountPrefix(1);
                }
                else {
                    final DatabaseManager databaseManager2 = Main.getInstance().getDatabaseManager();
                    final StringBuilder sb2 = new StringBuilder("UPDATE ");
                    Main.getInstance().getDatabaseManager();
                    databaseManager2.update(sb2.append(DatabaseManager.getName()).append(" SET donateprefix='").append(Main.getInstance().getDatabaseManager().playergetPrefixs(args[1]) + 1).append("'").append(" WHERE name='").append(args[1]).append("'").toString());
                }
            }
        }
        if (args[0].equalsIgnoreCase("remove")) {
            if (args.length != 3) {
                sender.sendMessage("error");
                return true;
            }
            if (Main.getInstance().getDatabaseManager().playerExists(args[1])) {
                if (Bukkit.getPlayer(args[1]) != null) {
                    final PrefixPlayer player = PrefixPlayer.getPrefixPlayer(args[1]);
                    player.removePrefixes(player.getPrefixes().get(Integer.parseInt(args[2]) - 1));
                    player.setPrefix("");
                    if (Bukkit.getPluginManager().getPlugin("LuckPerms") != null && !player.getPrefix().equalsIgnoreCase("") && !player.getPrefix().equalsIgnoreCase("null")) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "lp user " + args[1] + " meta setprefix \"" + player.getPrefix() + " \"");
                    }
                    if (Bukkit.getPluginManager().getPlugin("PermissionsEx") != null && !player.getPrefix().equalsIgnoreCase("") && !player.getPrefix().equalsIgnoreCase("null")) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "pex user " + args[1] + " prefix \"" + player.getPrefix() + " \"");
                    }
                }
                else {
                    String text = "";
                    String text2 = "";
                    final DatabaseManager databaseManager3 = Main.getInstance().getDatabaseManager();
                    final StringBuilder sb3 = new StringBuilder("SELECT * FROM ");
                    Main.getInstance().getDatabaseManager();
                    final ResultSet resultSet = databaseManager3.getResult(sb3.append(DatabaseManager.getName()).append(" WHERE name='").append(args[1]).append("'").toString());
                    try {
                        while (resultSet.next()) {
                            text = resultSet.getString("prefix");
                            text2 = resultSet.getString("prefixs");
                        }
                    }
                    catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    final ArrayList<String> prefixes = new ArrayList<String>();
                    String[] split;
                    for (int length = (split = text2.split(",")).length, i = 0; i < length; ++i) {
                        final String texts = split[i];
                        if (!args[2].equalsIgnoreCase(texts)) {
                            prefixes.add(texts);
                        }
                    }
                    if (args[2].equalsIgnoreCase(text)) {
                        text = "";
                    }
                    String prefixs = "";
                    if (text2 != null && text2.split(",").length != 0) {
                        if (text2.split(",").length == 1) {
                            if (!text.equalsIgnoreCase(text2.split(",")[0])) {
                                prefixs = text2.split(",")[0];
                            }
                        }
                        else {
                            String[] split2;
                            for (int length2 = (split2 = text2.split(",")).length, j = 0; j < length2; ++j) {
                                final String textf = split2[j];
                                if (!text2.split(",")[Integer.parseInt(args[2]) - 1].equalsIgnoreCase(textf)) {
                                    prefixs = String.valueOf(prefixs) + "," + textf;
                                }
                            }
                            prefixs = prefixs.replaceFirst(",", "");
                        }
                    }
                    final DatabaseManager databaseManager4 = Main.getInstance().getDatabaseManager();
                    final StringBuilder sb4 = new StringBuilder("UPDATE ");
                    Main.getInstance().getDatabaseManager();
                    databaseManager4.update(sb4.append(DatabaseManager.getName()).append(" SET prefixs='").append(prefixs).append("', prefix='").append(text).append("'").append(" WHERE name='").append(args[1]).append("'").toString());
                }
                sender.sendMessage("sucess");
            }
        }
        if (args[0].equalsIgnoreCase("list")) {
            if (args.length != 2) {
                sender.sendMessage("error");
                return true;
            }
            if (Main.getInstance().getDatabaseManager().playerExists(args[1])) {
                if (Bukkit.getPlayer(args[1]) != null) {
                    final PrefixPlayer player = PrefixPlayer.getPrefixPlayer(args[1]);
                    int a = 0;
                    for (final String text3 : player.getPrefixes()) {
                        ++a;
                        sender.sendMessage("#" + a + " " + text3);
                    }
                }
                else {
                    String text4 = "";
                    final DatabaseManager databaseManager5 = Main.getInstance().getDatabaseManager();
                    final StringBuilder sb5 = new StringBuilder("SELECT * FROM ");
                    Main.getInstance().getDatabaseManager();
                    final ResultSet resultSet2 = databaseManager5.getResult(sb5.append(DatabaseManager.getName()).append(" WHERE name='").append(args[1]).append("'").toString());
                    try {
                        while (resultSet2.next()) {
                            text4 = resultSet2.getString("prefixs");
                        }
                    }
                    catch (Exception ex2) {
                        ex2.printStackTrace();
                    }
                    int a2 = 0;
                    String[] split3;
                    for (int length3 = (split3 = text4.split(",")).length, k = 0; k < length3; ++k) {
                        final String texts2 = split3[k];
                        ++a2;
                        sender.sendMessage("#" + a2 + " " + texts2);
                    }
                }
            }
        }
        return true;
    }
}
