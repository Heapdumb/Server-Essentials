package net.heapdumb.essentials;

import net.heapdumb.essentials.bootstrap.initializer.ServerInitializer;
import net.heapdumb.essentials.core.util.Log;
import org.bukkit.plugin.java.JavaPlugin;

public final class Essentials extends JavaPlugin {

    private ServerInitializer serverInitializer;

    @Override
    public void onEnable() {
        serverInitializer = new ServerInitializer(this);

        try {
            serverInitializer.initialize();
        } catch (RuntimeException exception) {
            Log.error("[Essentials] The plugin failed to start: " + exception.getMessage());
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    @Override
    public void onDisable() {
        if (serverInitializer != null) serverInitializer.shutdown();

        Log.info("[Essentials] The plugin has been deactivated.");
    }
}
