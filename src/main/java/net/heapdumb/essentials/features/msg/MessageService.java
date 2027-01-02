package net.heapdumb.essentials.features.msg;

import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MessageService {

    private final LanguageService languageService;
    private final Map<UUID, UUID> lastMessageMap = new HashMap<>();

    public MessageService(LanguageService languageService) {
        this.languageService = languageService;
    }

    public boolean sendMessage(Player player, Player target, String message) {
        languageService.send(player, "command.message.msg-sent", "player", target.getName(), "message", message);
        languageService.send(target, "command.message.msg-received", "player", player.getName(), "message", message);

        lastMessageMap.put(target.getUniqueId(), player.getUniqueId());
        return true;
    }

    public boolean reply(Player player, String message) {
        UUID targetUUID = lastMessageMap.get(player.getUniqueId());

        if (targetUUID == null) {
            languageService.send(player, "command.reply.no-history");
            return true;
        }

        Player target = Bukkit.getPlayer(targetUUID);

        if (target == null) {
            languageService.send(player, "command.reply.target-offline", "player", Bukkit.getOfflinePlayer(targetUUID).getName());
            return true;
        }

        return sendMessage(player, target, message);
    }

    public void removePlayer(UUID uuid) {
        lastMessageMap.remove(uuid);
    }

}
