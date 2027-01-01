package net.heapdumb.essentials.features.weather;

import net.heapdumb.essentials.core.command.BaseCommand;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.entity.Player;

public class WeatherCommand extends BaseCommand {

    private final LanguageService languageService;
    private final WeatherService weatherService;

    public WeatherCommand(LanguageService languageService, WeatherService weatherService) {
        super(languageService);

        this.languageService = languageService;
        this.weatherService = weatherService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {

        if (args.length == 0)  {
            languageService.send(player, "command.weather.usage");
            return true;
        }

        return weatherService.changeWeather(player, args[0]);
    }

    @Override
    public String getPermission() {
        return "essentials.weather";
    }
}
