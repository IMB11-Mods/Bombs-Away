//? neoforge {
/*package dev.imb11.bombsaway.platform;

import dev.imb11.bombsaway.BombsAway;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;

@EventBusSubscriber(modid = BombsAway.MOD_ID)
public class NeoForgeEntrypoint {
    @SubscribeEvent
    public static void setup(FMLCommonSetupEvent event) {
        BombsAway.onInitialize();
    }

    @SubscribeEvent
    public static void updateTags(TagsUpdatedEvent event) {
        BombsAway.updateVariablesFromConfig();
    }
}
*///?}