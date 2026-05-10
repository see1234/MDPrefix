package plugin.ultraprefix.main.auction;

import org.bukkit.event.inventory.*;
import plugin.ultraprefix.main.*;
import org.bukkit.*;
import org.bukkit.entity.*;
import plugin.ultraprefix.main.Main;
import plugin.ultraprefix.main.db.*;
import ru.see1.database.*;
import java.sql.*;
import org.bukkit.event.*;
import java.io.*;
import plugin.ultraprefix.main.dataplayer.*;
import org.bukkit.configuration.file.*;
import ru.see1.economy.*;

public class AuctionListener implements Listener
{
    @EventHandler
    public void onClick(final InventoryClickEvent event) {
        if (event.getSlot() == -999) {
            return;
        }
        if (!event.getView().getTitle().contains(Main.getInstance().getConfig().getString("auctionmenuname").replace("%num%", "").replace("&", "§"))) {
            return;
        }
        if (!event.getClickedInventory().equals(event.getInventory())) {
            event.setCancelled(true);
            return;
        }
        if (event.getCurrentItem() == null || !event.getCurrentItem().hasItemMeta() || !event.getCurrentItem().getItemMeta().hasDisplayName()) {
            return;
        }
        event.setCancelled(true);
        if (event.getCurrentItem().getType() == Material.NETHER_STAR && event.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(Main.getInstance().getConfig().getString("auctionitem2.name").replace("&", "§"))) {
            final String[] replaces = Main.getInstance().getConfig().getString("auctionmenuname").replace("&", "§").split("%num%");
            String replace = event.getView().getTitle();
            if (replaces.length == 1) {
                replace = replace.replace(replaces[0], "");
            }
            else {
                replace = replace.replace(replaces[0], "").replace(replaces[1], "");
            }
            final int size = Integer.parseInt(replace);
            Auction.openInventory((Player)event.getWhoClicked(), size - 1);
        }
        else if (event.getCurrentItem().getType() == Material.NETHER_STAR && event.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(Main.getInstance().getConfig().getString("auctionitem1.name").replace("&", "§"))) {
            final String[] replaces = Main.getInstance().getConfig().getString("auctionmenuname").replace("&", "§").split("%num%");
            String replace = event.getView().getTitle();
            replace = replace.replace(replaces[0], "").replace(replaces[1], "");
            final int size = Integer.parseInt(replace);
            if (event.getClickedInventory().getItem(35) != null) {
                Auction.openInventory((Player)event.getWhoClicked(), size + 1);
            }
        }
        else if (event.getCurrentItem().getType() == Material.ENDER_CHEST && event.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(Main.getInstance().getConfig().getString("auctionitem3.name").replace("&", "§"))) {
            Auction.openInventoryYbr((Player)event.getWhoClicked(), 0);
        }
        else if (event.getCurrentItem().getType() == Material.GOLD_BLOCK && event.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(Main.getInstance().getConfig().getString("auctionitem4.name").replace("&", "§"))) {
            Auction.openInventoryMoiPrefix((Player)event.getWhoClicked(), 0);
        }
        else if (event.getCurrentItem().getType() == Material.NAME_TAG) {
            final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
            final StringBuilder sb = new StringBuilder("SELECT * FROM ");
            Main.getInstance().getDatabaseManager();
            final ResultSet resultSet = databaseManager.getResult(sb.append(DatabaseManager.getName()).append("_auction").append(" WHERE name='").append(event.getCurrentItem().getItemMeta().getDisplayName()).append("'").toString());
            int a = -1;
            String b = "";
            try {
                while (resultSet.next()) {
                    a = Integer.parseInt(resultSet.getString("summa"));
                    b = resultSet.getString("ownername");
                }
            }
            catch (SQLException ex) {}
            final double balancemy = MySQL.getDoubleColumn(event.getWhoClicked().getName(), "balance");
            if (balancemy < a) {
                ((Player)event.getWhoClicked()).sendTitle("\u0423 \u0432\u0430\u0441 \u043d\u0435\u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043c\u043e\u043d\u0438\u043a\u043e\u0432".replace("&", "§"), "monidays.ru");
                event.getWhoClicked().closeInventory();
                return;
            }
            if (b.equalsIgnoreCase(event.getWhoClicked().getName())) {
                event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionerror2").replace("&", "§"));
                event.getWhoClicked().closeInventory();
                return;
            }
            if (a != -1) {
                if (event.isRightClick() && event.getWhoClicked().isOp()) {
                    final DatabaseManager databaseManager2 = Main.getInstance().getDatabaseManager();
                    final StringBuilder sb2 = new StringBuilder("DELETE FROM ");
                    Main.getInstance().getDatabaseManager();
                    databaseManager2.update(sb2.append(DatabaseManager.getName()).append("_auction").append(" WHERE name='").append(event.getCurrentItem().getItemMeta().getDisplayName()).append("'").toString());
                }
                else {
                    Auction.openInventory((Player)event.getWhoClicked(), event.getCurrentItem().getItemMeta().getDisplayName(), a);
                }
            }
            else {
                event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionerror1").replace("&", "§"));
                event.getWhoClicked().closeInventory();
            }
        }
    }
    
    @EventHandler
    public void onClickTwo(final InventoryClickEvent event) {
        if (event.getSlot() == -999) {
            return;
        }
        if (!event.getView().getTitle().contains(Main.getInstance().getConfig().getString("correctmenu").replace("%pref%", "").replace("&", "§"))) {
            return;
        }
        if (!event.getClickedInventory().equals(event.getInventory())) {
            event.setCancelled(true);
            return;
        }
        if (event.getCurrentItem() == null || !event.getCurrentItem().hasItemMeta() || !event.getCurrentItem().getItemMeta().hasDisplayName()) {
            return;
        }
        event.setCancelled(true);
        final String[] replaces = Main.getInstance().getConfig().getString("correctmenu").replace("&", "§").split("%pref%");
        String replace = event.getView().getTitle();
        if (replaces.length == 1) {
            replace = replace.replace(replaces[0], "");
        }
        else {
            replace = replace.replace(replaces[0], "").replace(replaces[1], "");
        }
        final String prefix = replace;
        if ((event.getCurrentItem().getType() == Material.LIME_STAINED_GLASS_PANE || event.getCurrentItem().getType() == Material.RED_STAINED_GLASS_PANE) && event.getCurrentItem().getItemMeta().getDisplayName().contains(Main.getInstance().getConfig().getString("auctioncorrect.name").replace("%sum%", "").replace("&", "§"))) {
            AuctionItemPrefix a = null;
            final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
            final StringBuilder sb = new StringBuilder("SELECT * FROM ");
            Main.getInstance().getDatabaseManager();
            final ResultSet resultSet = databaseManager.getResult(sb.append(DatabaseManager.getName()).append("_auction").append(" WHERE name='").append(prefix).append("'").toString());
            try {
                while (resultSet.next()) {
                    a = new AuctionItemPrefix(resultSet.getString("name"), resultSet.getString("ownername"), Integer.parseInt(resultSet.getString("summa")), Long.parseLong(resultSet.getString("startTime")));
                }
            }
            catch (Exception ex) {
                ex.printStackTrace();
            }
            if (a == null) {
                event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionerror1").replace("&", "§"));
            }
            else {
                final double balancemy = MySQL.getDoubleColumn(event.getWhoClicked().getName(), "balance");
                MySQL.setDoubleColumn(event.getWhoClicked().getName(), "balance", balancemy - a.getSumma());
                final double balance1 = MySQL.getDoubleColumn(a.getOwnerName(), "balance");
                final File fil = new File("/MDCONFIG.yml");
                final FileConfiguration file = (FileConfiguration)YamlConfiguration.loadConfiguration(fil);
                final double a2 = a.getSumma() * StringUtils1.fixDouble(2, file.getDouble("nalog"));
                MySQL.setDoubleColumn(a.getOwnerName(), "balance", balance1 + a2);
                try {
                    sendMessage(String.valueOf(ru.see1.economy.Main.server) + " \u041f\u0440\u0435\u0444\u0438\u043a\u0441\u044b: " + event.getWhoClicked().getName() + " \u043a\u0443\u043f\u0438\u043b \u043f\u0440\u0435\u0444\u0438\u043a\u0441 " + a.getName() + " \u0446\u0435\u043d\u0430 (" + a.getSumma() + ") \u0437\u0430 \u043c\u043e\u043d\u0438\u043a\u0438 \u0438\u0433\u0440\u043e\u043a\u0443 " + a.getOwnerName(), 276962673);
                }
                catch (Exception ex2) {}
                try {
                    sendMessage(String.valueOf(ru.see1.economy.Main.server) + " \u041f\u0440\u0435\u0444\u0438\u043a\u0441\u044b: " + event.getWhoClicked().getName() + " \u043a\u0443\u043f\u0438\u043b \u043f\u0440\u0435\u0444\u0438\u043a\u0441 " + a.getName() + " \u0446\u0435\u043d\u0430 (" + a.getSumma() + ") \u0437\u0430 \u043c\u043e\u043d\u0438\u043a\u0438 \u0438\u0433\u0440\u043e\u043a\u0443 " + a.getOwnerName(), 369425450);
                }
                catch (Exception ex3) {}
                try {
                    sendMessage(String.valueOf(ru.see1.economy.Main.server) + " \u041f\u0440\u0435\u0444\u0438\u043a\u0441\u044b: " + event.getWhoClicked().getName() + " \u043a\u0443\u043f\u0438\u043b \u043f\u0440\u0435\u0444\u0438\u043a\u0441 " + a.getName() + " \u0446\u0435\u043d\u0430 (" + a.getSumma() + ") \u0437\u0430 \u043c\u043e\u043d\u0438\u043a\u0438 \u0438\u0433\u0440\u043e\u043a\u0443 " + a.getOwnerName(), 305620484);
                }
                catch (Exception ex4) {}
                if (!Main.getInstance().getDatabaseManager().playerExists(event.getWhoClicked().getName())) {
                    final DatabaseManager databaseManager2 = Main.getInstance().getDatabaseManager();
                    final StringBuilder sb2 = new StringBuilder("INSERT INTO ");
                    Main.getInstance().getDatabaseManager();
                    databaseManager2.update(sb2.append(DatabaseManager.getName()).append(" (name, prefix, prefixs, donateprefix) VALUES('").append(event.getWhoClicked().getName()).append("', '").append("', '").append("', '").append("0").append("')").toString());
                    final PrefixPlayer player = new PrefixPlayer(event.getWhoClicked().getName());
                    player.load(event.getWhoClicked().getName());
                    player.addPrefixes(a.getName());
                    event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionbuy").replace("&", "§"));
                }
                else {
                    event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionbuy").replace("&", "§"));
                    final PrefixPlayer player = PrefixPlayer.getPrefixPlayer(event.getWhoClicked().getName());
                    player.addPrefixes(a.getName());
                }
                final DatabaseManager databaseManager3 = Main.getInstance().getDatabaseManager();
                final StringBuilder sb3 = new StringBuilder("DELETE FROM ");
                Main.getInstance().getDatabaseManager();
                databaseManager3.update(sb3.append(DatabaseManager.getName()).append("_auction").append(" WHERE name='").append(prefix).append("'").toString());
                event.getWhoClicked().closeInventory();
            }
        }
    }
    
    @EventHandler
    public void onClickFour(final InventoryClickEvent event) {
        if (event.getSlot() == -999) {
            return;
        }
        if (!event.getView().getTitle().contains(Main.getInstance().getConfig().getString("auctionmoiname").replace("&", "§"))) {
            return;
        }
        if (!event.getClickedInventory().equals(event.getInventory())) {
            event.setCancelled(true);
            return;
        }
        if (event.getCurrentItem() == null || !event.getCurrentItem().hasItemMeta() || !event.getCurrentItem().getItemMeta().hasDisplayName()) {
            return;
        }
        event.setCancelled(true);
        final String prefix = event.getCurrentItem().getItemMeta().getDisplayName();
        if (event.getCurrentItem().getType() == Material.NAME_TAG) {
            AuctionItemPrefix a = null;
            final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
            final StringBuilder sb = new StringBuilder("SELECT * FROM ");
            Main.getInstance().getDatabaseManager();
            final ResultSet resultSet = databaseManager.getResult(sb.append(DatabaseManager.getName()).append("_auction").append(" WHERE name='").append(prefix).append("'").toString());
            try {
                while (resultSet.next()) {
                    a = new AuctionItemPrefix(resultSet.getString("name"), resultSet.getString("ownername"), Integer.parseInt(resultSet.getString("summa")), Long.parseLong(resultSet.getString("startTime")));
                }
            }
            catch (Exception ex) {
                ex.printStackTrace();
            }
            if (a == null) {
                event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionerror1").replace("&", "§"));
            }
            else {
                if (!Main.getInstance().getDatabaseManager().playerExists(event.getWhoClicked().getName())) {
                    final DatabaseManager databaseManager2 = Main.getInstance().getDatabaseManager();
                    final StringBuilder sb2 = new StringBuilder("INSERT INTO ");
                    Main.getInstance().getDatabaseManager();
                    databaseManager2.update(sb2.append(DatabaseManager.getName()).append(" (name, prefix, prefixs, donateprefix) VALUES('").append(event.getWhoClicked().getName()).append("', '").append("', '").append("', '").append("0").append("')").toString());
                    final PrefixPlayer player = new PrefixPlayer(event.getWhoClicked().getName());
                    player.load(event.getWhoClicked().getName());
                    player.addPrefixes(a.getName());
                    event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionreturn").replace("&", "§"));
                }
                else {
                    event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionreturn").replace("&", "§"));
                    final PrefixPlayer player = PrefixPlayer.getPrefixPlayer(event.getWhoClicked().getName());
                    player.addPrefixes(a.getName());
                }
                final DatabaseManager databaseManager3 = Main.getInstance().getDatabaseManager();
                final StringBuilder sb3 = new StringBuilder("DELETE FROM ");
                Main.getInstance().getDatabaseManager();
                databaseManager3.update(sb3.append(DatabaseManager.getName()).append("_auction").append(" WHERE name='").append(prefix).append("'").toString());
                event.getWhoClicked().closeInventory();
            }
        }
    }
    
    @EventHandler
    public void onClickThree(final InventoryClickEvent event) {
        if (event.getSlot() == -999) {
            return;
        }
        if (!event.getView().getTitle().contains(Main.getInstance().getConfig().getString("auctionybrname").replace("&", "§"))) {
            return;
        }
        if (!event.getClickedInventory().equals(event.getInventory())) {
            event.setCancelled(true);
            return;
        }
        if (event.getCurrentItem() == null || !event.getCurrentItem().hasItemMeta() || !event.getCurrentItem().getItemMeta().hasDisplayName()) {
            return;
        }
        event.setCancelled(true);
        final String prefix = event.getCurrentItem().getItemMeta().getDisplayName();
        if (event.getCurrentItem().getType() == Material.NAME_TAG) {
            AuctionItemPrefix a = null;
            final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
            final StringBuilder sb = new StringBuilder("SELECT * FROM ");
            Main.getInstance().getDatabaseManager();
            final ResultSet resultSet = databaseManager.getResult(sb.append(DatabaseManager.getName()).append("_auction").append(" WHERE name='").append(prefix).append("'").toString());
            try {
                while (resultSet.next()) {
                    a = new AuctionItemPrefix(resultSet.getString("name"), resultSet.getString("ownername"), Integer.parseInt(resultSet.getString("summa")), Long.parseLong(resultSet.getString("startTime")));
                }
            }
            catch (Exception ex) {
                ex.printStackTrace();
            }
            if (a == null) {
                event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionerror1").replace("&", "§"));
            }
            else {
                if (!Main.getInstance().getDatabaseManager().playerExists(event.getWhoClicked().getName())) {
                    final DatabaseManager databaseManager2 = Main.getInstance().getDatabaseManager();
                    final StringBuilder sb2 = new StringBuilder("INSERT INTO ");
                    Main.getInstance().getDatabaseManager();
                    databaseManager2.update(sb2.append(DatabaseManager.getName()).append(" (name, prefix, prefixs, donateprefix) VALUES('").append(event.getWhoClicked().getName()).append("', '").append("', '").append("', '").append("0").append("')").toString());
                    final PrefixPlayer player = new PrefixPlayer(event.getWhoClicked().getName());
                    player.load(event.getWhoClicked().getName());
                    player.addPrefixes(a.getName());
                    event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionreturn").replace("&", "§"));
                }
                else {
                    event.getWhoClicked().sendMessage(Main.getInstance().getConfig().getString("auctionreturn").replace("&", "§"));
                    final PrefixPlayer player = PrefixPlayer.getPrefixPlayer(event.getWhoClicked().getName());
                    player.addPrefixes(a.getName());
                }
                final DatabaseManager databaseManager3 = Main.getInstance().getDatabaseManager();
                final StringBuilder sb3 = new StringBuilder("DELETE FROM ");
                Main.getInstance().getDatabaseManager();
                databaseManager3.update(sb3.append(DatabaseManager.getName()).append("_auction").append(" WHERE name='").append(prefix).append("'").toString());
                event.getWhoClicked().closeInventory();
            }
        }
    }
    
    public static void sendMessage(final String msg, final int id) {
        EconomyCheck.sendMessage(msg, id);
    }
}
