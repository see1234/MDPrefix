package plugin.ultraprefix.main.db;

import plugin.ultraprefix.main.*;
import java.io.*;
import java.sql.*;

public class DatabaseManager
{
    private static String host;
    private static String dbname;
    private static String user;
    private static String password;
    public static String name;
    private static String type;
    private Connection connection;
    
    public DatabaseManager() {
        DatabaseManager.host = Main.getInstance().getConfig().getString("database.host");
        DatabaseManager.dbname = Main.getInstance().getConfig().getString("database.dbname");
        DatabaseManager.user = Main.getInstance().getConfig().getString("database.user");
        DatabaseManager.password = Main.getInstance().getConfig().getString("database.password");
        DatabaseManager.name = Main.getInstance().getConfig().getString("database.name");
        DatabaseManager.type = Main.getInstance().getConfig().getString("database.type");
        this.openConnection();
        this.loadTables();
    }
    
    private void openConnection() {
        if (!this.isConnected()) {
            try {
                if (DatabaseManager.type.toLowerCase().equalsIgnoreCase("mariadb") || DatabaseManager.type.toLowerCase().equalsIgnoreCase("maria")) {
                    Class.forName("com.mariadb.jdbc.Driver");
                    this.connection = DriverManager.getConnection("jdbc:mariadb://" + DatabaseManager.host + ":3306/" + DatabaseManager.dbname + "?useUnicode=true&characterEncoding=utf-8&useSSL=false&autoReconnect=true", DatabaseManager.user, DatabaseManager.password);
                }
                else if (DatabaseManager.type.toLowerCase().equalsIgnoreCase("mysql") || DatabaseManager.type.toLowerCase().equalsIgnoreCase("mysqldb")) {
                    Class.forName("com.mysql.jdbc.Driver");
                    this.connection = DriverManager.getConnection("jdbc:mysql://" + DatabaseManager.host + ":3306/" + DatabaseManager.dbname + "?useUnicode=true&characterEncoding=utf-8&useSSL=false&autoReconnect=true", DatabaseManager.user, DatabaseManager.password);
                }
                else {
                    Class.forName("org.sqlite.JDBC");
                    this.connection = DriverManager.getConnection("jdbc:sqlite:" + Main.getInstance().getDataFolder() + File.separator + "database.db");
                }
            }
            catch (SQLException ex) {}
            catch (ClassNotFoundException ex2) {}
        }
    }
    
    private void loadTables() {
        if (this.isConnected()) {
            this.update("CREATE TABLE IF NOT EXISTS " + DatabaseManager.name + "(name VARCHAR(256), prefix VARCHAR(256), prefixs LONGTEXT, donateprefix VARCHAR(256), PRIMARY KEY (name))" + " CHARACTER SET utf8 COLLATE utf8_general_ci");
            this.update("CREATE TABLE IF NOT EXISTS " + DatabaseManager.name + "_prefixs" + "(name VARCHAR(256), prefix VARCHAR(256), PRIMARY KEY (prefix))" + " CHARACTER SET utf8 COLLATE utf8_general_ci");
            this.update("CREATE TABLE IF NOT EXISTS " + DatabaseManager.name + "_auction" + "(name VARCHAR(256), ownername VARCHAR(256), summa VARCHAR(256), startTime VARCHAR(256), PRIMARY KEY (name))" + " CHARACTER SET utf8 COLLATE utf8_general_ci");
        }
    }
    
    public boolean playerExists(final String name) {
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("SELECT * FROM ");
        Main.getInstance().getDatabaseManager();
        final ResultSet resultSet = databaseManager.getResult(sb.append(getName()).append(" WHERE name='").append(name).append("'").toString());
        try {
            if (resultSet.next()) {
                return true;
            }
        }
        catch (SQLException ex) {}
        return false;
    }
    
    public int playergetPrefixs(final String name) {
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("SELECT * FROM ");
        Main.getInstance().getDatabaseManager();
        final ResultSet resultSet = databaseManager.getResult(sb.append(getName()).append(" WHERE name='").append(name).append("'").toString());
        try {
            if (resultSet.next()) {
                return Integer.parseInt(resultSet.getString("donateprefix"));
            }
        }
        catch (SQLException ex) {}
        return 0;
    }
    
    public String playerhasPrefixs(final String prefix) {
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("SELECT * FROM ");
        Main.getInstance().getDatabaseManager();
        final ResultSet resultSet = databaseManager.getResult(sb.append(getName()).append("_prefixs").append(" WHERE prefix='").append(prefix).append("'").toString());
        try {
            if (resultSet.next()) {
                return resultSet.getString("prefix");
            }
        }
        catch (SQLException ex) {}
        return "null";
    }
    
    public String playerhasPrefixs1(final String name) {
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("SELECT * FROM ");
        Main.getInstance().getDatabaseManager();
        final ResultSet resultSet = databaseManager.getResult(sb.append(getName()).append("_prefixs").append(" WHERE name='").append(name).append("'").toString());
        try {
            if (resultSet.next()) {
                return resultSet.getString("prefixs");
            }
        }
        catch (SQLException ex) {}
        return "null";
    }
    
    public String playerhasPrefixfs(final String prefix) {
        final DatabaseManager databaseManager = Main.getInstance().getDatabaseManager();
        final StringBuilder sb = new StringBuilder("SELECT * FROM ");
        Main.getInstance().getDatabaseManager();
        final ResultSet resultSet = databaseManager.getResult(sb.append(getName()).append("_prefixs").append(" WHERE prefix='").append(prefix).append("'").toString());
        try {
            if (resultSet.next()) {
                return resultSet.getString("name");
            }
        }
        catch (SQLException ex) {}
        return "null";
    }
    
    public void closeConnection() {
        if (this.isConnected()) {
            try {
                this.connection.close();
                this.connection = null;
            }
            catch (SQLException ex) {}
        }
    }
    
    public void update(final String query) {
        if (this.isConnected()) {
            try {
                this.connection.prepareStatement(query).executeUpdate();
            }
            catch (SQLException ex) {}
        }
    }
    
    public ResultSet getResult(final String query) {
        if (this.isConnected()) {
            try {
                return this.connection.prepareStatement(query).executeQuery();
            }
            catch (SQLException ex) {}
        }
        return null;
    }
    
    public static String getHost() {
        return DatabaseManager.host;
    }
    
    public static String getName() {
        return DatabaseManager.name;
    }
    
    public static String getDBName() {
        return DatabaseManager.dbname;
    }
    
    public static String getUser() {
        return DatabaseManager.user;
    }
    
    public static String getPassword() {
        return DatabaseManager.password;
    }
    
    public Connection getConnection() {
        return this.connection;
    }
    
    public boolean isConnected() {
        return this.connection != null;
    }
}
