package net.heapdumb.essentials.features.heal;

import net.heapdumb.essentials.core.command.BaseCommand;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class HealCommand extends BaseCommand {

    private final LanguageService languageService;
    private final HealService healService;

    public HealCommand(LanguageService languageService, HealService healService) {
        super(languageService);

        this.languageService = languageService;
        this.healService = healService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {

        if (args.length == 0) return healService.handleHealSelf(player);

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            languageService.send(player, "command.player-offline", "player", args[0]);
            return true;
        }

        return healService.handleHealOther(player, target);
    }

    @Override
    public String getPermission() {
        return "essentials.heal";
    }
}
