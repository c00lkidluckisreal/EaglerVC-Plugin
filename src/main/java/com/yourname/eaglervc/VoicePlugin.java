package com.yourname.eaglervc;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;

public class VoicePlugin extends JavaPlugin implements Listener {

    // PASTE YOUR GITHUB PAGES URL HERE (keep the trailing slash!)
    private static final String WEB_CLIENT_URL = "https://c00lkidluckisreal.github.io/eagler-vc/";
    private final Set<String> activeVoiceUsers = new HashSet<>();

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        Player player = (Player) sender;
        String username = player.getName();
        activeVoiceUsers.add(username);

        String onlineList = String.join(",", activeVoiceUsers);
        String fullUrl = WEB_CLIENT_URL + "?user=" + username + "&online=" + onlineList;

        String tellraw = "tellraw " + username + " [\"\",{\"text\":\"[CLICK HERE] \",\"color\":\"green\",\"bold\":true,\"clickEvent\":{\"action\":\"open_url\",\"value\":\"" + fullUrl + "\"}},{\"text\":\"to join the Server Voice Chat!\",\"color\":\"yellow\",\"clickEvent\":{\"action\":\"open_url\",\"value\":\"" + fullUrl + "\"}}]";
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), tellraw);
        return true;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        activeVoiceUsers.remove(event.getPlayer().getName());
    }
}
