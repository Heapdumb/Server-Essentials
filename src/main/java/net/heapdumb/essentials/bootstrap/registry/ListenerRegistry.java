package net.heapdumb.essentials.bootstrap.registry;

import net.heapdumb.essentials.dependency.ServerContext;
import net.heapdumb.essentials.features.server.JoinListener;
import net.heapdumb.essentials.features.server.QuitListener;
import org.bukkit.plugin.java.JavaPlugin;

public class ListenerRegistry {

    private final JavaPlugin javaPlugin;
    private final ServerContext serverContext;

    public ListenerRegistry(JavaPlugin javaPlugin, ServerContext serverContext) {
        this.javaPlugin = javaPlugin;
        this.serverContext = serverContext;
    }

    public void register() {
        javaPlugin.getServer().getPluginManager().registerEvents(
                new JoinListener(serverContext.getLanguageService()), javaPlugin);
        javaPlugin.getServer().getPluginManager().registerEvents(
                new QuitListener(serverContext.getLanguageService(), serverContext.getMessageService()), javaPlugin);
    }

}
