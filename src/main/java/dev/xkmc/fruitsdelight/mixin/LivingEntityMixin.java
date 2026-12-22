package dev.xkmc.fruitsdelight.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.xkmc.fruitsdelight.events.EffectHandlers;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

	@WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;getFriction()F"), method = "travelInAir")
	public float fruitsdelight$friction(Block block, Operation<Float> op) {
		return EffectHandlers.getFriction((LivingEntity) (Object) this, op.call(block));
	}

	@WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getUseDuration(Lnet/minecraft/world/entity/LivingEntity;)I"), method = "startUsingItem")
	public int fruitsdelight$useDuration(ItemStack stack, LivingEntity le, Operation<Integer> op) {
		return EffectHandlers.modifyUseDuration(le, stack, op.call(stack, le));
	}

	@Inject(at = @At("HEAD"), cancellable = true, method = "canBeAffected")
	public void fruitsdelight$canBeAffected(MobEffectInstance ins, CallbackInfoReturnable<Boolean> cir) {
		if (EffectHandlers.blocksEffect((LivingEntity) (Object) this, ins)) cir.setReturnValue(false);
	}

}
