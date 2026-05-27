package org.sekwah.examplePortalAddon;

import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.core.registry.TagRegistry;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import org.bukkit.plugin.java.JavaPlugin;
import org.sekwah.examplePortalAddon.tags.LogTag;

public final class ExamplePortalAddon extends JavaPlugin {

    @Inject
    private TagRegistry tagRegistry;

    @Override
    public void onEnable() {
        AdvancedPortalsCore portalsCore = AdvancedPortalsCore.getInstance();
        portalsCore.getTagRegistry().registerTag(new LogTag(this));

        portalsCore.registerPortalCommand("test", new TestCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
