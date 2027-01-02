package net.heapdumb.essentials.features.gamemode;

import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

import java.util.Locale;

public class GamemodeService {

    private final LanguageService languageService;

    public GamemodeService(LanguageService languageService) {
        this.languageService = languageService;
    }

    public boolean handleGmSelf(Player player, String gameMode) {

        GameMode mode = getgameMode(gameMode);

        if (mode == null) {
            languageService.send(player, "command.gamemode.usage");
            return true;
        }

        player.setGameMode(mode);
        languageService.send(player, "command.gamemode.change-gm-self", "gamemode", getName(player, mode));

        return true;
    }

    public boolean handleGmOther(Player player, String gameMode, Player target) {

        GameMode mode = getgameMode(gameMode);

        if (target == player) return handleGmSelf(player, gameMode);

        if (mode == null) {
            languageService.send(player, "command.gamemode.usage");
            return true;
        }

        target.setGameMode(mode);
        languageService.send(player, "command.gamemode.change-gm-other", "gamemode", getName(player, mode), "player", target.getName());
        languageService.send(target, "command.gamemode.change-gm-self", "gamemode", getName(target, mode));

        return true;
    }

    public GameMode getgameMode(String gameMode) {
        return switch (gameMode.toLowerCase(Locale.ROOT)) {
            case "0", "s", "survival" -> GameMode.SURVIVAL;
            case "1", "c", "creative" -> GameMode.CREATIVE;
            case "2", "a", "adventure" -> GameMode.ADVENTURE;
            case "3", "spec", "spectator" -> GameMode.SPECTATOR;
            default -> null;
        };
    }

    private String getName(Player player, GameMode gameMode) {
        return languageService.get(player, "command.gamemode.mode." + gameMode.name().toLowerCase(Locale.ROOT));
    }

}
