package net.heapdumb.essentials.features.heal;

import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.entity.Player;

public class HealService {

    private final LanguageService languageService;

    public HealService(LanguageService languageService) {
        this.languageService = languageService;
    }

    public boolean handleHealSelf(Player player) {

        player.setHealth(20);

        languageService.send(player, "command.heal.heal-self");

        return true;
    }

    public boolean handleHealOther(Player player, Player target) {

        if (player == target) return handleHealSelf(player);

        target.setHealth(20);

        languageService.send(player, "command.heal.heal-other", "player", target.getName());
        languageService.send(target, "command.heal.heal-self");

        return true;
    }

}
