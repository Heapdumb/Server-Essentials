package net.heapdumb.essentials.features.weather;

import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.GameMode;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.util.Locale;

public class WeatherService {

    private final LanguageService languageService;

    public WeatherService(LanguageService languageService) {
        this.languageService = languageService;
    }

    public boolean changeWeather(Player player, String weatherType) {

        Weather weather = getWeatherType(weatherType);

        if (weather == null) {
            languageService.send(player, "command.weather.usage");
            return true;
        }

        World world = player.getWorld();

        if (world.getEnvironment() != World.Environment.NORMAL) {
            languageService.send(player, "command.weather.only-overworld");
            return true;
        }

        world.setStorm(weather != Weather.CLEAR);
        world.setThundering(weather == Weather.THUNDER);

        languageService.send(player, "command.weather.change-weather", "weather", getName(player, weather));

        return true;
    }

    public Weather getWeatherType(String weatherType) {
        return switch (weatherType.toLowerCase(Locale.ROOT)) {
            case "clear", "c", "klar", "k" -> Weather.CLEAR;
            case "rain", "r", "regen" -> Weather.RAIN;
            case "thunder", "t", "gewitter", "g" -> Weather.THUNDER;
            default -> null;
        };
    }

    private String getName(Player player, Weather weather) {
        return languageService.get(player, "command.weather.type." + weather.name().toLowerCase(Locale.ROOT));
    }

}
