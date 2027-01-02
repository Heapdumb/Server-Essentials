package net.heapdumb.essentials.dependency;

import net.heapdumb.essentials.features.fly.FlyService;
import net.heapdumb.essentials.features.food.FoodService;
import net.heapdumb.essentials.features.gamemode.GamemodeService;
import net.heapdumb.essentials.features.heal.HealService;
import net.heapdumb.essentials.features.msg.MessageService;
import net.heapdumb.essentials.features.weather.WeatherService;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class ServerContext {
    private final LanguageService languageService;
    private final FlyService flyService;
    private final FoodService foodService;
    private final HealService healService;
    private final GamemodeService gamemodeService;
    private final WeatherService weatherService;
    private final MessageService messageService;

    public ServerContext(JavaPlugin javaPlugin) {
        this.languageService = new LanguageService(javaPlugin);

        this.flyService = new FlyService(languageService);
        this.foodService = new FoodService(languageService);
        this.healService = new HealService(languageService);
        this.gamemodeService = new GamemodeService(languageService);
        this.weatherService = new WeatherService(languageService);
        this.messageService = new MessageService(languageService);
    }

    public LanguageService getLanguageService() {
        return languageService;
    }

    public FlyService getFlyService() {
        return flyService;
    }

    public FoodService getFoodService() {
        return foodService;
    }

    public HealService getHealService() {
        return healService;
    }

    public GamemodeService getGamemodeService() {
        return gamemodeService;
    }

    public WeatherService getWeatherService() {
        return weatherService;
    }

    public MessageService getMessageService() {
        return messageService;
    }
}