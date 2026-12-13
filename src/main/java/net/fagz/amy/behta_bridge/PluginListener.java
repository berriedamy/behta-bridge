package net.fagz.amy.behta_bridge;

import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerChatEvent;
import org.bukkit.event.entity.EntityDeathEvent;

public class PluginListener implements Listener {
    private Plugin plugin;
    private TemplateConfig config;

    // Constructor to link the plugin instance
    public PluginListener(Plugin plugin) {
        this.plugin = plugin;
        this.config = plugin.getConfig();
    }

    // Handle player join event
    @EventHandler(priority = Event.Priority.Normal)
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Example action: Send a welcome message configured in the plugin's configuration file to the player when they join the server

        String welcomeMessage = config.getConfigString("settings.welcome-message.value");
        welcomeMessage = welcomeMessage.replace("%player%", event.getPlayer().getName());

        event.getPlayer().sendMessage(welcomeMessage);
    }
    
    @EventHandler(priority = Event.Priority.Normal)
    public void onPlayerChat(PlayerChatEvent event) {
    	try {
    		String message = "";
    		message = message.concat(event.getPlayer().getDisplayName());
    		message = message.concat(": ");
    		message = message.concat(event.getMessage());
    	} catch (Exception e) {}
    }
}
