package net.heapdumb.essentials.core.text;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.util.regex.Pattern;

public class TextUtil {

    private static final LegacyComponentSerializer SERIALIZER = LegacyComponentSerializer.builder()
            .character('§')
            .hexColors()
            .useUnusualXRepeatedCharacterHexFormat()
            .build();

    private static final Pattern HEX_COLOR = Pattern.compile("&#([0-9a-fA-F]{6})");
    private static final Pattern COLOR = Pattern.compile("&([0-9a-fk-orA-FK-OR])");

    private TextUtil() {

    }

    public static Component toComponent(String text) {
        return SERIALIZER.deserialize(text);
    }

    public static String colorize(String text) {

        String withHex = HEX_COLOR.matcher(text).replaceAll(result ->
                "§x" + result.group(1).replaceAll("(.)", "§$1"));

        return COLOR.matcher(withHex).replaceAll("§$1");
    }
}
