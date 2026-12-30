package net.heapdumb.template.dependency;

import net.heapdumb.template.language.service.LanguageService;
import org.bukkit.plugin.java.JavaPlugin;

public class ServerContext {
    private final LanguageService languageService;

    public ServerContext(JavaPlugin javaPlugin) {
        this.languageService = new LanguageService(javaPlugin);
    }

    public LanguageService getLanguageService() {
        return languageService;
    }
}
