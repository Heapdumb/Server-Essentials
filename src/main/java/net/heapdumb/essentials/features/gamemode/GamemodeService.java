package net.heapdumb.essentials.features.gamemode;

import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

public class GamemodeService {

    private final LanguageService languageService;

    public GamemodeService(LanguageService languageService) {
        this.languageService = languageService;
    }

    public boolean handleGmSelf(Player player, String gamemode) {

        if (getGamemode(gamemode) != null) {
            player.setGameMode(getGamemode(gamemode));
            languageService.send(player, "command.gamemode.change-gm-self", "gamemode", gamemode);
            return true;
        }

        return true;
    }

    public boolean handleGmOther(Player player, String gamemode, Player target) {

        if (getGamemode(gamemode) != null) {
            target.setGameMode(getGamemode(gamemode));
            languageService.send(player, "command.gamemode.change-gm-other", "gamemode", gamemode, "player", target.getName());
            languageService.send(target, "command.gamemode.change-gm-self", "gamemode", gamemode);
            return true;
        }

        return true;
    }

    public GameMode getGamemode(String gamemode) {
        return switch (gamemode) {
            case "0" -> GameMode.SURVIVAL;
            case "1" -> GameMode.CREATIVE;
            case "2" -> GameMode.ADVENTURE;
            case "3" -> GameMode.SPECTATOR;
            default -> null;
        };
    }

}
