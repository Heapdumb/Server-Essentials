package net.heapdumb.essentials.features.food;

import net.heapdumb.essentials.core.command.BaseCommand;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class FoodCommand extends BaseCommand {

    private final LanguageService languageService;
    private final FoodService foodService;

    public FoodCommand(LanguageService languageService, FoodService foodService) {
        super(languageService);

        this.languageService = languageService;
        this.foodService = foodService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {

        if (args.length == 0) {
            return foodService.handleFoodSelf(player);
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            languageService.send(player, "command.player-offline", "player", args[0]);
            return true;
        }

        return foodService.handleFoodOther(player, target);
    }

    @Override
    public String getPermission() {
        return "essentials.food";
    }
}
