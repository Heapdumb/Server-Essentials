package net.heapdumb.essentials.features.food;

import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.entity.Player;

public class FoodService {

    private final LanguageService languageService;

    public FoodService(LanguageService languageService) {
        this.languageService = languageService;
    }

    public boolean handleFoodSelf(Player player) {

        player.setFoodLevel(20);
        player.setSaturation(20);

        languageService.send(player, "command.food.food-self");

        return true;
    }

    public boolean handleFoodOther(Player player, Player target) {

        target.setFoodLevel(20);
        target.setSaturation(20);

        if (player == target) return handleFoodSelf(player);

        languageService.send(player, "command.food.food-other", "player",target.getName());
        languageService.send(target, "command.food.food-self");

        return true;
    }

}
