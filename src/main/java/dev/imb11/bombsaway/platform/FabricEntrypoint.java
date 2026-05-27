//? fabric {
package dev.imb11.bombsaway.platform;

import dev.imb11.bombsaway.BombsAway;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;

public class FabricEntrypoint implements ModInitializer {
    @Override
    public void onInitialize() {
        BombsAway.onInitialize();
        CommonLifecycleEvents.TAGS_LOADED.register((registries, client) -> {
            BombsAway.updateVariablesFromConfig();
        });
    }
}
//?}