package net.heapdumb.essentials.features.gamemode;

import net.heapdumb.essentials.core.command.BaseCommand;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class GamemodeCommand extends BaseCommand {

    private final LanguageService languageService;
    private final GamemodeService gamemodeService;

    public GamemodeCommand(LanguageService languageService, GamemodeService gamemodeService) {
        super(languageService);

        this.languageService = languageService;
        this.gamemodeService = gamemodeService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {

        if (args.length == 0) {
            languageService.send(player, "command.gamemode.usage");
            return true;
        }

        String gamemode = args[0];

        if (args.length == 1) return gamemodeService.handleGmSelf(player, gamemode);

        Player target = Bukkit.getPlayerExact(args[1]);

        if (target == null) {
            languageService.send(player, "command.player-offline", "player", args[0]);
            return true;
        }

        return gamemodeService.handleGmOther(player, gamemode, target);
    }

    @Override
    public String getPermission() {
        return "essentials.gamemode";
    }
}
