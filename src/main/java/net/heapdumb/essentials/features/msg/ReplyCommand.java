package net.heapdumb.essentials.features.msg;

import net.heapdumb.essentials.core.command.BaseCommand;
import net.heapdumb.essentials.language.service.LanguageService;
import org.bukkit.entity.Player;

public class ReplyCommand extends BaseCommand {

    private final LanguageService languageService;
    private final MessageService messageService;

    public ReplyCommand(LanguageService languageService, MessageService messageService) {
        super(languageService);

        this.languageService = languageService;
        this.messageService = messageService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {

        if (args.length == 0) {
            languageService.send(player, "command.reply.usage");
            return true;
        }

        String message = String.join(" ", args);

        return messageService.reply(player, message);
    }

    @Override
    public String getPermission() {
        return "essentials.message";
    }
}
