package plugin.ultraprefix.main.placeholder;

import me.clip.placeholderapi.expansion.*;
import plugin.ultraprefix.main.*;
import org.bukkit.entity.*;
import plugin.ultraprefix.main.dataplayer.*;

public class Placeholder extends PlaceholderExpansion
{
    private Main plugin;
    
    public Placeholder(final Main plugin) {
        this.plugin = plugin;
    }
    
    public boolean persist() {
        return true;
    }
    
    public boolean canRegister() {
        return true;
    }
    
    public String getAuthor() {
        return this.plugin.getDescription().getAuthors().toString();
    }
    
    public String getIdentifier() {
        return "f";
    }
    
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    public String onPlaceholderRequest(final Player player, final String identifier) {
        if (player == null) {
            return "";
        }
        switch (identifier) {
            case "p": {
                if (PrefixPlayer.players.containsKey(player.getName())) {
                    final PrefixPlayer pl = PrefixPlayer.getPrefixPlayer(player.getName());
                    return pl.getPrefix();
                }
                break;
            }
            default:
                break;
        }
        return identifier;
    }
}
