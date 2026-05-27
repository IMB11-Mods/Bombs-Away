package dev.imb11.bombsaway.compat;

import com.blackgear.vanillabackport.common.level.entities.sulfurcube.SulfurCube;
import dev.imb11.bombsaway.BombsAway;
import dev.imb11.bombsaway.mixin.SulfurCubeAccessor;
import net.minecraft.world.entity.Entity;

public class VanillaBackportCompat {
    //? if =1.21.1 {
    public static void lightCube(Entity e) {
        if (e instanceof com.blackgear.vanillabackport.common.level.entities.sulfurcube.SulfurCube sulfurCube) {
            sulfurCube.setInvulnerable(true);
            sulfurCube.setFuse(80);
            ((SulfurCubeAccessor) sulfurCube).callPrimeTime(false);
        }
    }
    //?}
}
