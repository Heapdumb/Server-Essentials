package net.heapdumb.essentials.bootstrap.initializer;

import net.heapdumb.essentials.bootstrap.registry.CommandRegistry;
import net.heapdumb.essentials.bootstrap.registry.ListenerRegistry;
import net.heapdumb.essentials.core.util.Log;
import net.heapdumb.essentials.dependency.ServerContext;
import net.heapdumb.essentials.features.server.JoinListener;
import net.heapdumb.essentials.features.server.QuitListener;
import org.bukkit.plugin.java.JavaPlugin;

public class ServerInitializer {

    private final JavaPlugin javaPlugin;
    private ServerContext serverContext;

    public ServerInitializer(JavaPlugin javaPlugin) {
        this.javaPlugin = javaPlugin;
    }

    public void initialize() {
        javaPlugin.saveDefaultConfig();

        serverContext = new ServerContext(javaPlugin);

        new CommandRegistry(javaPlugin, serverContext).register();
        new ListenerRegistry(javaPlugin, serverContext).register();

        Log.info("[Essentials] The plugin has been started successfully!");
    }

    public void shutdown() {
        if (serverContext == null) return;

        // Hier aufräumen, z. B. offene Menüs schließen oder Daten speichern
    }
}
