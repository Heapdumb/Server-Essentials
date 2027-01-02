package net.heapdumb.essentials.features.fly;

import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.entity.Player;

public class FlyService {

    private final LanguageService languageService;

    public FlyService(LanguageService languageService) {
        this.languageService = languageService;
    }

    public boolean handleFlySelf(Player player) {

        if (player.getAllowFlight()) {
            player.setFlying(false);
            player.setAllowFlight(false);

            languageService.send(player, "command.fly.fly-deactivated-self");

            return true;
        }

        player.setAllowFlight(true);
        player.setFlying(true);

        languageService.send(player, "command.fly.fly-activated-self");

        return true;
    }

    public boolean handleFlyOther(Player player, Player target) {

        if (player == target) return handleFlySelf(player);

        if (target.getAllowFlight()) {
            target.setFlying(false);
            target.setAllowFlight(false);

            languageService.send(player, "command.fly.fly-deactivated-other", "player", target.getName());
            languageService.send(target, "command.fly.fly-deactivated-self");

            return true;
        }

        target.setAllowFlight(true);
        target.setFlying(true);

        languageService.send(player, "command.fly.fly-activated-other", "player", target.getName());
        languageService.send(target, "command.fly.fly-activated-self");

        return true;
    }

}
