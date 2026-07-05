package com.rinri8764.blocksizemod.mixin;

import com.rinri8764.blocksizemod.ScaleManager;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public abstract class BlockItemMixin {
	private static final double SCALE_FACTOR_ON_PLACE = 1.0 / 0.99;

	@Inject(method = "place", at = @At("RETURN"))
	private void blocksizemod$afterPlace(BlockPlaceContext context, CallbackInfoReturnable<InteractionResult> cir) {
		// place() also runs during client-side placement prediction; only the
		// server's attribute value is authoritative and gets synced to clients.
		if (context.getLevel().isClientSide()) {
			return;
		}

		if (!cir.getReturnValue().consumesAction()) {
			return;
		}

		Player player = context.getPlayer();
		if (player != null) {
			ScaleManager.multiplyScale(player, SCALE_FACTOR_ON_PLACE);
		}
	}
}
