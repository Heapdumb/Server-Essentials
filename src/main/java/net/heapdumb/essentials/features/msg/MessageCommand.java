package net.heapdumb.essentials.features.msg;

import net.heapdumb.essentials.core.command.BaseCommand;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Arrays;

public class MessageCommand extends BaseCommand {

    private final LanguageService languageService;
    private final MessageService messageService;

    public MessageCommand(LanguageService languageService, MessageService messageService) {
        super(languageService);

        this.languageService = languageService;
        this.messageService = messageService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {

        if (args.length == 0) {
            languageService.send(player, "command.message.usage");
            return true;
        }

        if (args.length == 1) {
            languageService.send(player, "command.message.no-msg");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            languageService.send(player, "command.player-offline", "player", args[0]);
            return true;
        }

        String message = String.join(" ", Arrays.copyOfRange(args, 1, args.length));

        return messageService.sendMessage(player, target, message);
    }

    @Override
    public String getPermission() {
        return "essentials.message";
    }
}
