package dev.xkmc.fruitsdelight.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.xkmc.fruitsdelight.events.FoodDataAccessor;
import dev.xkmc.fruitsdelight.init.registrate.FDEffects;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin {

	@Unique
	private boolean fruitsdelight$shrunk = false;

	@ModifyVariable(at = @At("HEAD"), method = "canEat", argsOnly = true)
	public boolean fruitsdelight$canEat(boolean alwaysEat) {
		return alwaysEat || ((Player) (Object) this).hasEffect(FDEffects.APPETIZING);
	}

	@ModifyReturnValue(at = @At("RETURN"), method = "getFoodData")
	public FoodData fruitsdelight$getFoodData(FoodData prev) {
		((FoodDataAccessor) prev).fruitsdelight$setPlayer((Player) (Object) this);
		return prev;
	}

	@ModifyReturnValue(at = @At("RETURN"), method = "getDefaultDimensions")
	public EntityDimensions fruitsdelight$dimensions(EntityDimensions dim, Pose pose) {
		Player self = (Player) (Object) this;
		if (self.isShiftKeyDown() && self.hasEffect(FDEffects.SHRINKING)) return dim.scale(0.5f);
		return dim;
	}

	@Inject(at = @At("TAIL"), method = "tick")
	public void fruitsdelight$tick(CallbackInfo ci) {
		Player self = (Player) (Object) this;
		boolean shrunk = self.isShiftKeyDown() && self.hasEffect(FDEffects.SHRINKING);
		if (shrunk != fruitsdelight$shrunk) {
			fruitsdelight$shrunk = shrunk;
			self.refreshDimensions();
		}
	}

}
