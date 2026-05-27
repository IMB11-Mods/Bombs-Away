package dev.imb11.bombsaway.compat;

import com.evandev.reliable_gliders.api.GlidingState;
import net.minecraft.world.entity.player.Player;

public class GlidersCompat {
    public static boolean isGliding(Player user) {
        return GlidingState.isGliding(user);
    }
}
