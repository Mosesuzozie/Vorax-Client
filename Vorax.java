package com.vorax;
import com.vorax.config.ConfigManager; import com.vorax.core.ModuleManager; import com.vorax.event.Events;
import net.fabricmc.api.ClientModInitializer; import org.slf4j.Logger; import org.slf4j.LoggerFactory;

public final class Vorax implements ClientModInitializer {
    public static final String NAME = "VØRAX"; public static final String VERSION = "7.2";
    public static final Logger LOG = LoggerFactory.getLogger("vorax");
    @Override public void onInitializeClient() { ModuleManager.init(); ConfigManager.init(); Events.init(); }
}
