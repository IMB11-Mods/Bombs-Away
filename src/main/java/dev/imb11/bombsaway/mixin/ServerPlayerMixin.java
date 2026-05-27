package dev.imb11.bombsaway.mixin;

import dev.imb11.bombsaway.BombsAway;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(ServerPlayerGameMode.class)
public class ServerPlayerMixin {

    @Inject(at = @At("HEAD"), method = "useItem", cancellable = true)
    public void interactItem(ServerPlayer player, Level level, ItemStack stack, InteractionHand hand, CallbackInfoReturnable<InteractionResult> info) {
        InteractionResult result = BombsAway.useItem(player, level, hand);

        if (result != InteractionResult.PASS) {
            info.setReturnValue(result);
            info.cancel();
            return;
        }
    }
}
