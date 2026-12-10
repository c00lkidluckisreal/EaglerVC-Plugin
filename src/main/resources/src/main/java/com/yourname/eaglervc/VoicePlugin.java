package com.yourname.eaglervc;

import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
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

        TextComponent message = new TextComponent(ChatColor.GREEN + "" + ChatColor.BOLD + "[CLICK HERE] " + ChatColor.YELLOW + "to join the Server Voice Chat!");
        message.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, fullUrl));

        player.spigot().sendMessage(message);
        return true;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        activeVoiceUsers.remove(event.getPlayer().getName());
    }
}
