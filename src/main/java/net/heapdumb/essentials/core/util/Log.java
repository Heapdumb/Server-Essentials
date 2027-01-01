package net.heapdumb.essentials.core.util;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;


public class Log {

    private static final Logger LOGGER = JavaPlugin.getProvidingPlugin(Log.class).getLogger();

    private Log() {

    }

    public static void info(Object message) {
        LOGGER.info(String.valueOf(message));
    }

    public static void warn(Object message) {
        LOGGER.warning(String.valueOf(message));
    }

    public static void error(Object message) {
        LOGGER.severe(String.valueOf(message));
    }
}

