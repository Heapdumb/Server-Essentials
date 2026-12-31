package net.heapdumb.essentials.features.fly;

import net.heapdumb.essentials.core.command.BaseCommand;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class FlyCommand extends BaseCommand {

    private final LanguageService languageService;
    private final FlyService flyService;

    public FlyCommand(LanguageService languageService, FlyService flyService) {
        super(languageService);

        this.languageService = languageService;
        this.flyService = flyService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {

        if (args.length == 0) return flyService.handleFlySelf(player);

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            languageService.send(player, "command.player-offline", "player",args[0]);
            return true;
        }

        return flyService.handleFlyOther(player, target);
    }

    @Override
    public String getPermission() {
        return "essentials.fly";
    }
}
