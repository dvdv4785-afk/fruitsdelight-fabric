package dev.xkmc.fruitsdelight.mixin;

import dev.xkmc.fruitsdelight.content.block.JamBlock;
import dev.xkmc.fruitsdelight.content.block.JelloBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.piston.PistonStructureResolver;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PistonStructureResolver.class)
public class PistonStructureResolverMixin {

	@Inject(at = @At("HEAD"), cancellable = true, method = "isSticky")
	private static void fruitsdelight$isSticky(BlockState state, CallbackInfoReturnable<Boolean> cir) {
		var b = state.getBlock();
		if (b instanceof JamBlock || b instanceof JelloBlock) cir.setReturnValue(true);
	}

	@Inject(at = @At("HEAD"), cancellable = true, method = "canStickToEachOther")
	private static void fruitsdelight$canStick(BlockState a, BlockState b, CallbackInfoReturnable<Boolean> cir) {
		boolean fd = false;
		boolean ans = true;
		if (a.getBlock() instanceof JamBlock j) { fd = true; ans &= j.canStickTo(b); }
		if (a.getBlock() instanceof JelloBlock j) { fd = true; ans &= j.canStickTo(b); }
		if (b.getBlock() instanceof JamBlock j) { fd = true; ans &= j.canStickTo(a); }
		if (b.getBlock() instanceof JelloBlock j) { fd = true; ans &= j.canStickTo(a); }
		if (fd) cir.setReturnValue(ans);
	}

}
