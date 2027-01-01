package net.heapdumb.essentials.features.server;

import net.heapdumb.essentials.core.text.TextUtil;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class QuitListener implements Listener {

    private final LanguageService languageService;

    public QuitListener(LanguageService languageService) {
        this.languageService = languageService;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();

        event.quitMessage(TextUtil.toComponent(
                languageService.get(player, "listener.quit", "player", player.getName())
        ));
    }

}