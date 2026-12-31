package net.heapdumb.essentials.language.service;

import net.heapdumb.essentials.core.text.Messages;
import net.heapdumb.essentials.core.text.TextUtil;
import net.heapdumb.essentials.language.model.Language;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import java.util.Map;

public class LanguageService {

    private final JavaPlugin javaPlugin;
    private final Map<Language, YamlConfiguration> messages = new EnumMap<>(Language.class);

    public LanguageService(JavaPlugin javaPlugin) {
        this.javaPlugin = javaPlugin;

        for (Language language : Language.values()) {
            messages.put(language, load(language));
        }
    }

    // Beispiel: send(player, "command.player-offline", "player", "Steve")
    public void send(Player player, String key, String... placeholders) {
        player.sendMessage(TextUtil.toComponent(Messages.getPREFIX() + get(player, key, placeholders)));
    }

    // Nur der Text, ohne Prefix. Zum Beispiel für den Titel von einem Menü
    public String get(Player player, String key, String... placeholders) {

        String text = messages.get(getLanguage(player)).getString(key);
        if (text == null) return key;

        // Erst die Farben, dann die Platzhalter: ein & im eingesetzten Wert bleibt so ein &
        text = TextUtil.colorize(text);

        for (int i = 0; i + 1 < placeholders.length; i += 2) {
            text = text.replace("{" + placeholders[i] + "}", placeholders[i + 1]);
        }

        return text;
    }

    // Feste Sprache aus der Config, bei auto die Sprache von seinem Minecraft
    private Language getLanguage(Player player) {
        Language language = Language.fromCode(javaPlugin.getConfig().getString("language", "auto"));
        return language == null ? Language.fromLocale(player.locale()) : language;
    }

    private YamlConfiguration load(Language language) {

        String fileName = "messages_" + language.getCode() + ".yml";
        File file = new File(javaPlugin.getDataFolder(), fileName);

        if (!file.exists()) {
            javaPlugin.saveResource(fileName, false);
        }

        YamlConfiguration configuration = YamlConfiguration.loadConfiguration(file);

        // Fehlt in der Datei ein Text, kommt er aus der Jar
        configuration.setDefaults(YamlConfiguration.loadConfiguration(
                new InputStreamReader(javaPlugin.getResource(fileName), StandardCharsets.UTF_8)
        ));

        return configuration;
    }
}
