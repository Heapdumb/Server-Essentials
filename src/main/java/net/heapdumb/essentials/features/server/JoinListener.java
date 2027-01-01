package net.heapdumb.essentials.features.server;

import net.heapdumb.essentials.core.text.TextUtil;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {

    private final LanguageService languageService;

    public JoinListener(LanguageService languageService) {
        this.languageService = languageService;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        event.joinMessage(TextUtil.toComponent(
                languageService.get(player, "listener.join", "player", player.getName())
        ));
    }

}