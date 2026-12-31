package net.heapdumb.essentials.core.command;

import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public abstract class BaseCommand implements CommandExecutor {
    protected final LanguageService languageService;

    protected BaseCommand(LanguageService languageService) {
        this.languageService = languageService;
    }

    public abstract boolean onCommand(Player player, String[] args);
    public abstract String getPermission();

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command,
                             @NotNull String label, String @NotNull [] args) {
        if (!(sender instanceof Player player)) return true;

        if (!player.hasPermission(getPermission())) {
            languageService.send(player, "command.no-permission");
            return true;
        }

        return onCommand(player, args);
    }
}
