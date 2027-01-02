package net.heapdumb.essentials.bootstrap.registry;

import net.heapdumb.essentials.dependency.ServerContext;
import net.heapdumb.essentials.features.fly.FlyCommand;
import net.heapdumb.essentials.features.food.FoodCommand;
import net.heapdumb.essentials.features.gamemode.GamemodeCommand;
import net.heapdumb.essentials.features.heal.HealCommand;
import net.heapdumb.essentials.features.msg.MessageCommand;
import net.heapdumb.essentials.features.msg.ReplyCommand;
import net.heapdumb.essentials.features.weather.WeatherCommand;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandRegistry {

    private final JavaPlugin javaPlugin;
    private final ServerContext serverContext;

    public CommandRegistry(JavaPlugin javaPlugin, ServerContext serverContext) {
        this.javaPlugin = javaPlugin;
        this.serverContext = serverContext;
    }

    public void register() {
        register("fly", new FlyCommand(serverContext.getLanguageService(), serverContext.getFlyService()), null);
        register("food", new FoodCommand(serverContext.getLanguageService(), serverContext.getFoodService()), null);
        register("heal", new HealCommand(serverContext.getLanguageService(), serverContext.getHealService()), null);
        register("gamemode", new GamemodeCommand(serverContext.getLanguageService(), serverContext.getGamemodeService()), null);
        register("weather", new WeatherCommand(serverContext.getLanguageService(), serverContext.getWeatherService()), null);
        register("message", new MessageCommand(serverContext.getLanguageService(), serverContext.getMessageService()), null);
        register("reply", new ReplyCommand(serverContext.getLanguageService(), serverContext.getMessageService()), null);
    }

    private void register(String name, CommandExecutor executor, TabCompleter completer) {
        PluginCommand command = javaPlugin.getCommand(name);

        if (command == null) {
            throw new IllegalStateException(
                    "Command '" + name + "' ist nicht in plugin.yml definiert."
            );
        }

        command.setExecutor(executor);

        if (completer != null) command.setTabCompleter(completer);
    }
}
