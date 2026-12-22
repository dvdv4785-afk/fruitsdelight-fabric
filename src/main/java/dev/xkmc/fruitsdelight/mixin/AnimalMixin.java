package dev.xkmc.fruitsdelight.mixin;

import dev.xkmc.fruitsdelight.init.registrate.FDEffects;
import net.minecraft.world.entity.animal.Animal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Animal.class)
public abstract class AnimalMixin {

	@Inject(at = @At("HEAD"), method = "canFallInLove", cancellable = true)
	public void fruitsdelight$canFallInLove(CallbackInfoReturnable<Boolean> cir) {
		if (((Animal) (Object) this).hasEffect(FDEffects.DISGUSTED)) cir.setReturnValue(false);
	}

}
