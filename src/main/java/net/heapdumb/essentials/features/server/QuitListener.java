package net.heapdumb.essentials.features.server;

import net.heapdumb.essentials.core.text.TextUtil;
import net.heapdumb.essentials.features.msg.MessageService;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;

public class QuitListener implements Listener {

    private final LanguageService languageService;
    private final MessageService messageService;

    public QuitListener(LanguageService languageService, MessageService messageService) {
        this.languageService = languageService;
        this.messageService = messageService;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        UUID playerUUID = player.getUniqueId();

        messageService.removePlayer(playerUUID);

        event.quitMessage(TextUtil.toComponent(
                languageService.get(player, "listener.quit", "player", player.getName())
        ));
    }

}