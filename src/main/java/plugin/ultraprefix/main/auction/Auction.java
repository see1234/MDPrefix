package plugin.ultraprefix.main.auction;

import org.bukkit.entity.*;
import plugin.ultraprefix.main.*;
import plugin.ultraprefix.main.db.*;
import org.bukkit.*;
import java.sql.*;
import org.bukkit.inventory.*;
import java.util.*;
import org.bukkit.inventory.meta.*;
import org.bukkit.plugin.*;
import java.io.*;

public class Auction
{
    public static void openInventory(final Player player, final int size) {
        Bukkit.getScheduler().runTaskLater((Plugin)Main.getInstance(), (Runnable)new Runnable() {
            @Override
            public void run() {
                final ArrayList<AuctionItemPrefix> top = new ArrayList<AuctionItemPrefix>();
                final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
                final StringBuilder sb = new StringBuilder("SELECT * FROM ");
                Main.getInstance().getDatabaseManager();
                final ResultSet resultSet = databaseManager.getResult(sb.append(DatabaseManager.getName()).append("_auction").append(" LIMIT ").append(36).append(" OFFSET ").append(String.valueOf(36 * size)).append(";").toString());
                try {
                    while (resultSet.next()) {
                        top.add(new AuctionItemPrefix(resultSet.getString("name"), resultSet.getString("ownername"), Integer.parseInt(resultSet.getString("summa")), Long.parseLong(resultSet.getString("startTime"))));
                    }
                }
                catch (SQLException ex) {}
                final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 54, Main.getInstance().getConfig().getString("auctionmenuname").replace("%num%", new StringBuilder(String.valueOf(size)).toString()).replace("&", "§"));
                for (final AuctionItemPrefix a : top) {
                    if (a.getStartTime() + 86400000L > System.currentTimeMillis()) {
                        final ItemStack is = new ItemStack(Material.NAME_TAG);
                        final ItemMeta im = is.getItemMeta();
                        im.setDisplayName(a.getName());
                        final ArrayList<String> lore = new ArrayList<String>();
                        for (final String text : Main.getInstance().getConfig().getStringList("auctionlore")) {
                            lore.add(text.replace("&", "§").replace("%ownername%", a.getOwnerName()).replace("%name%", a.getName().replace("§", "&")).replace("%sum%", new StringBuilder(String.valueOf(a.getSumma())).toString()));
                        }
                        im.setLore((List)lore);
                        is.setItemMeta(im);
                        inv.addItem(new ItemStack[] { is });
                    }
                }
                if (inv.getItem(35) != null) {
                    final ItemStack is2 = new ItemStack(Material.NETHER_STAR);
                    final ItemMeta im2 = is2.getItemMeta();
                    im2.setDisplayName(Main.getInstance().getConfig().getString("auctionitem1.name").replace("&", "§"));
                    is2.setItemMeta(im2);
                    inv.setItem(53, is2);
                }
                ItemStack is2 = new ItemStack(Material.ENDER_CHEST);
                ItemMeta im2 = is2.getItemMeta();
                im2.setDisplayName(Main.getInstance().getConfig().getString("auctionitem3.name").replace("&", "§"));
                ArrayList<String> lore2 = new ArrayList<String>();
                for (final String text2 : Main.getInstance().getConfig().getStringList("auctionitem3.lore")) {
                    lore2.add(text2.replace("&", "§"));
                }
                im2.setLore((List)lore2);
                is2.setItemMeta(im2);
                inv.setItem(49, is2);
                is2 = new ItemStack(Material.GOLD_BLOCK);
                im2 = is2.getItemMeta();
                im2.setDisplayName(Main.getInstance().getConfig().getString("auctionitem4.name").replace("&", "§"));
                lore2 = new ArrayList<String>();
                for (final String text2 : Main.getInstance().getConfig().getStringList("auctionitem4.lore")) {
                    lore2.add(text2.replace("&", "§"));
                }
                im2.setLore((List)lore2);
                is2.setItemMeta(im2);
                inv.setItem(48, is2);
                if (size != 0) {
                    is2 = new ItemStack(Material.NETHER_STAR);
                    im2 = is2.getItemMeta();
                    im2.setDisplayName(Main.getInstance().getConfig().getString("auctionitem2.name").replace("&", "§"));
                    is2.setItemMeta(im2);
                    inv.setItem(45, is2);
                }
                player.openInventory(inv);
            }
        }, 5L);
    }
    
    public static void openInventoryMoiPrefix(final Player player, final int size) {
        final ArrayList<AuctionItemPrefix> top = new ArrayList<AuctionItemPrefix>();
        if (Main.getInstance().getDatabaseManager().playerExists(player.getName())) {
            final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
            final StringBuilder sb = new StringBuilder("SELECT * FROM ");
            Main.getInstance().getDatabaseManager();
            final ResultSet resultSet = databaseManager.getResult(sb.append(DatabaseManager.getName()).append("_auction").append(" WHERE ownername='").append(player.getName()).append("'").append(" LIMIT ").append(36).append(" OFFSET ").append(String.valueOf(36 * size)).toString());
            try {
                while (resultSet.next()) {
                    top.add(new AuctionItemPrefix(resultSet.getString("name"), resultSet.getString("ownername"), Integer.parseInt(resultSet.getString("summa")), Long.parseLong(resultSet.getString("startTime"))));
                }
            }
            catch (SQLException ex) {}
        }
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 54, Main.getInstance().getConfig().getString("auctionmoiname").replace("%num%", new StringBuilder(String.valueOf(size)).toString()).replace("&", "§"));
        for (final AuctionItemPrefix a : top) {
            if (a.getStartTime() + 86400000L > System.currentTimeMillis()) {
                final ItemStack is = new ItemStack(Material.NAME_TAG);
                final ItemMeta im = is.getItemMeta();
                im.setDisplayName(a.getName());
                final ArrayList<String> lore = new ArrayList<String>();
                for (final String text : Main.getInstance().getConfig().getStringList("auctionmoilore")) {
                    lore.add(text.replace("&", "§").replace("%ownername%", a.getOwnerName()).replace("%name%", a.getName().replace("§", "&")).replace("%sum%", new StringBuilder(String.valueOf(a.getSumma())).toString()));
                }
                im.setLore((List)lore);
                is.setItemMeta(im);
                inv.addItem(new ItemStack[] { is });
            }
        }
        player.openInventory(inv);
    }
    
    public static void openInventoryYbr(final Player player, final int size) {
        final ArrayList<AuctionItemPrefix> top = new ArrayList<AuctionItemPrefix>();
        if (Main.getInstance().getDatabaseManager().playerExists(player.getName())) {
            final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
            final StringBuilder sb = new StringBuilder("SELECT * FROM ");
            Main.getInstance().getDatabaseManager();
            final ResultSet resultSet = databaseManager.getResult(sb.append(DatabaseManager.getName()).append("_auction").append(" WHERE ownername='").append(player.getName()).append("'").append(" LIMIT ").append(36).append(" OFFSET ").append(String.valueOf(36 * size)).append(";").toString());
            final PrintStream out = System.out;
            final StringBuilder sb2 = new StringBuilder("SELECT * FROM ");
            Main.getInstance().getDatabaseManager();
            out.println(sb2.append(DatabaseManager.getName()).append("_auction").append(" LIMIT ").append(36).append(" OFFSET ").append(String.valueOf(36 * size)).append(" WHERE ownername='").append(player.getName()).append("';").toString());
            try {
                while (resultSet.next()) {
                    top.add(new AuctionItemPrefix(resultSet.getString("name"), resultSet.getString("ownername"), Integer.parseInt(resultSet.getString("summa")), Long.parseLong(resultSet.getString("startTime"))));
                }
            }
            catch (SQLException ex) {}
        }
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 54, Main.getInstance().getConfig().getString("auctionybrname").replace("%num%", new StringBuilder(String.valueOf(size)).toString()).replace("&", "§"));
        for (final AuctionItemPrefix a : top) {
            if (a.getStartTime() + 86400000L <= System.currentTimeMillis()) {
                final ItemStack is = new ItemStack(Material.NAME_TAG);
                final ItemMeta im = is.getItemMeta();
                im.setDisplayName(a.getName());
                final ArrayList<String> lore = new ArrayList<String>();
                for (final String text : Main.getInstance().getConfig().getStringList("auctionybrlore")) {
                    lore.add(text.replace("&", "§").replace("%ownername%", a.getOwnerName()).replace("%name%", a.getName().replace("§", "&")).replace("%sum%", new StringBuilder(String.valueOf(a.getSumma())).toString()));
                }
                im.setLore((List)lore);
                is.setItemMeta(im);
                inv.addItem(new ItemStack[] { is });
            }
        }
        player.openInventory(inv);
    }
    
    public static void openInventory(final Player player, final String prefix, final int sum) {
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 9, Main.getInstance().getConfig().getString("correctmenu").replace("%pref%", prefix).replace("&", "§"));
        ItemStack is = new ItemStack(Material.LIME_STAINED_GLASS_PANE);
        ItemMeta im = is.getItemMeta();
        im.setDisplayName(Main.getInstance().getConfig().getString("auctioncorrect.name").replace("%sum%", new StringBuilder(String.valueOf(sum)).toString()).replace("&", "§"));
        is.setItemMeta(im);
        inv.setItem(1, is);
        is = new ItemStack(Material.RED_STAINED_GLASS_PANE);
        im = is.getItemMeta();
        im.setDisplayName(Main.getInstance().getConfig().getString("auctionfail.name").replace("&", "§"));
        is.setItemMeta(im);
        inv.setItem(7, is);
        player.openInventory(inv);
    }
}
