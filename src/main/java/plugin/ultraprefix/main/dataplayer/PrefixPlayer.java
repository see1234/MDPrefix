package plugin.ultraprefix.main.dataplayer;

import plugin.ultraprefix.main.*;
import plugin.ultraprefix.main.db.*;
import java.sql.*;
import org.bukkit.*;
import org.bukkit.command.*;
import java.util.*;

public class PrefixPlayer
{
    private String name;
    public static HashMap<String, PrefixPlayer> players;
    private ArrayList<String> prefixs;
    private int countprefix;
    private String prefix;
    
    static {
        PrefixPlayer.players = new HashMap<String, PrefixPlayer>();
    }
    
    public PrefixPlayer(final String name) {
        this.name = name;
    }
    
    public boolean playerExists() {
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("SELECT * FROM ");
        Main.getInstance().getDatabaseManager();
        final ResultSet resultSet = databaseManager.getResult(sb.append(DatabaseManager.getName()).append(" WHERE name='").append(this.name).append("'").toString());
        try {
            if (resultSet.next()) {
                return true;
            }
        }
        catch (SQLException ex) {}
        return false;
    }
    
    public void load(final String name) {
        if (this.playerExists()) {
            final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
            final StringBuilder sb = new StringBuilder("SELECT * FROM ");
            Main.getInstance().getDatabaseManager();
            final ResultSet resultSet = databaseManager.getResult(sb.append(DatabaseManager.getName()).append(" WHERE name='").append(name).append("'").toString());
            try {
                if (resultSet.next()) {
                    this.countprefix = Integer.parseInt(resultSet.getString("donateprefix"));
                    this.prefixs = new ArrayList<String>();
                    String[] split;
                    for (int length = (split = resultSet.getString("prefixs").split(",")).length, i = 0; i < length; ++i) {
                        final String pref = split[i];
                        if (!pref.equalsIgnoreCase("")) {
                            this.prefixs.add(pref);
                        }
                    }
                    this.prefix = resultSet.getString("prefix");
                    if (this.prefix.toString().toLowerCase().equalsIgnoreCase("null")) {
                        this.prefix = "";
                    }
                    if (Bukkit.getPluginManager().getPlugin("LuckPerms") != null && !this.prefix.equalsIgnoreCase("") && !this.prefix.equalsIgnoreCase("null")) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "lp user " + name + " meta setprefix \"" + this.prefix + " \"");
                    }
                    if (Bukkit.getPluginManager().getPlugin("PermissionsEx") != null && !this.prefix.equalsIgnoreCase("") && !this.prefix.equalsIgnoreCase("null")) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "pex user " + name + " prefix \"" + this.prefix + " \"");
                    }
                }
            }
            catch (SQLException e) {
                e.printStackTrace();
            }
            PrefixPlayer.players.put(name, this);
        }
    }
    
    public void save() {
        String prefix = "";
        if (this.prefixs != null && this.prefixs.size() != 0) {
            if (this.prefixs.size() == 1) {
                prefix = this.prefixs.get(0);
            }
            else {
                for (final String text : this.prefixs) {
                    prefix = String.valueOf(prefix) + "," + text;
                }
                prefix = prefix.replaceFirst(",", "");
            }
        }
        if (this.prefix == null) {
            this.prefix = "";
        }
    }
    
    public void addCountPrefix() {
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("UPDATE ");
        Main.getInstance().getDatabaseManager();
        databaseManager.update(sb.append(DatabaseManager.getName()).append(" SET donateprefix='").append(Main.getInstance().getDatabaseManager().playergetPrefixs(this.name) + 1).append("'").append(" WHERE name='").append(this.name).append("'").toString());
    }
    
    public int getCountPrefix() {
        return Main.getInstance().getDatabaseManager().playergetPrefixs(this.name);
    }
    
    public void setCountPrefix(final int amount) {
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("UPDATE ");
        Main.getInstance().getDatabaseManager();
        databaseManager.update(sb.append(DatabaseManager.getName()).append(" SET donateprefix='").append(amount).append("'").append(" WHERE name='").append(this.name).append("'").toString());
    }
    
    public void addCountPrefix(final int amount) {
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("UPDATE ");
        Main.getInstance().getDatabaseManager();
        databaseManager.update(sb.append(DatabaseManager.getName()).append(" SET donateprefix='").append(Main.getInstance().getDatabaseManager().playergetPrefixs(this.name) + amount).append("'").append(" WHERE name='").append(this.name).append("'").toString());
    }
    
    public ArrayList<String> getPrefixes() {
        return this.prefixs;
    }
    
    public void addPrefixes(final String prefix) {
        this.prefixs.add(prefix);
        String prefixs = "";
        if (this.prefixs != null && this.prefixs.size() != 0) {
            if (this.prefixs.size() == 1) {
                prefixs = this.prefixs.get(0);
            }
            else {
                for (final String text : this.prefixs) {
                    prefixs = String.valueOf(prefixs) + "," + text;
                }
                prefixs = prefixs.replaceFirst(",", "");
            }
        }
        if (this.prefix == null) {
            this.prefix = "";
        }
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("UPDATE ");
        Main.getInstance().getDatabaseManager();
        databaseManager.update(sb.append(DatabaseManager.getName()).append(" SET prefixs='").append(prefixs).append("'").append(" WHERE name='").append(this.name).append("'").toString());
    }
    
    public void removePrefixes(final String prefix) {
        this.prefixs.remove(prefix);
        String prefixs = "";
        if (this.prefixs != null && this.prefixs.size() != 0) {
            if (this.prefixs.size() == 1) {
                if (!prefix.equalsIgnoreCase(this.prefixs.get(0))) {
                    prefixs = this.prefixs.get(0);
                }
            }
            else {
                for (final String text : this.prefixs) {
                    if (!prefix.equalsIgnoreCase(text)) {
                        prefixs = String.valueOf(prefixs) + "," + text;
                    }
                }
                prefixs = prefixs.replaceFirst(",", "");
            }
        }
        if (this.prefix == null) {
            this.prefix = "";
        }
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("UPDATE ");
        Main.getInstance().getDatabaseManager();
        databaseManager.update(sb.append(DatabaseManager.getName()).append(" SET prefixs='").append(prefixs).append("'").append(" WHERE name='").append(this.name).append("'").toString());
        final DatabaseManager databaseManager2 = Main.getInstance().getDatabaseManager();
        final StringBuilder sb2 = new StringBuilder("SELECT * FROM ");
        Main.getInstance().getDatabaseManager();
        final ResultSet resultSet = databaseManager2.getResult(sb2.append(DatabaseManager.getName()).append(" WHERE name='").append(this.name).append("'").toString());
        try {
            while (resultSet.next()) {
                final ArrayList<String> list = new ArrayList<String>();
                String[] split;
                for (int length = (split = resultSet.getString("prefixs").split(",")).length, i = 0; i < length; ++i) {
                    final String text2 = split[i];
                    list.add(text2);
                }
                this.prefixs = list;
            }
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public void clearPrefixes() {
        this.prefixs.clear();
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("UPDATE ");
        Main.getInstance().getDatabaseManager();
        databaseManager.update(sb.append(DatabaseManager.getName()).append(" SET prefixs='").append("' WHERE name='").append(this.name).append("'").toString());
    }
    
    public void setPrefixer(final ArrayList<String> prefixs) {
        this.prefixs = prefixs;
        String prefix = "";
        if (this.prefixs != null && this.prefixs.size() != 0) {
            if (this.prefixs.size() == 1) {
                prefix = this.prefixs.get(0);
            }
            else {
                for (final String text : this.prefixs) {
                    prefix = String.valueOf(prefix) + "," + text;
                }
                prefix = prefix.replaceFirst(",", "");
            }
        }
        if (this.prefix == null) {
            this.prefix = "";
        }
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("UPDATE ");
        Main.getInstance().getDatabaseManager();
        databaseManager.update(sb.append(DatabaseManager.getName()).append(" SET prefixs='").append(prefixs).append("' WHERE name='").append(this.name).append("'").toString());
    }
    
    public void setPrefix(final String prefix) {
        this.prefix = prefix;
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("UPDATE ");
        Main.getInstance().getDatabaseManager();
        databaseManager.update(sb.append(DatabaseManager.getName()).append(" SET prefix='").append(prefix).append("' WHERE name='").append(this.name).append("'").toString());
    }
    
    public String getPrefix() {
        return this.prefix;
    }
    
    public void unload(final String name) {
        if (PrefixPlayer.players.containsKey(name)) {
            this.save();
            PrefixPlayer.players.remove(name);
        }
    }
    
    public static PrefixPlayer getPrefixPlayer(final String name) {
        if (PrefixPlayer.players.containsKey(name)) {
            return PrefixPlayer.players.get(name);
        }
        return null;
    }
}
