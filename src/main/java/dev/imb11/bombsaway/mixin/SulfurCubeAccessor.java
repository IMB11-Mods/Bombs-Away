package dev.imb11.bombsaway.mixin;

import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Invoker;

@Pseudo
@org.spongepowered.asm.mixin.Mixin(targets = "com.blackgear.vanillabackport.common.level.entities.sulfurcube.SulfurCube")
public interface SulfurCubeAccessor {
    @Invoker
    void callPrimeTime(boolean imminent);
}
