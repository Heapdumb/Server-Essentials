package net.heapdumb.template;

import net.heapdumb.template.bootstrap.initializer.ServerInitializer;
import net.heapdumb.template.core.util.Log;
import org.bukkit.plugin.java.JavaPlugin;

public final class Template extends JavaPlugin {

    private ServerInitializer serverInitializer;

    @Override
    public void onEnable() {
        serverInitializer = new ServerInitializer(this);

        try {
            serverInitializer.initialize();
        } catch (RuntimeException exception) {
            Log.error("[Template] The plugin failed to start: " + exception.getMessage());
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    @Override
    public void onDisable() {
        if (serverInitializer != null) serverInitializer.shutdown();

        Log.info("[Template] The plugin has been deactivated.");
    }
}
