package dev.xkmc.fruitsdelight.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.xkmc.fruitsdelight.init.registrate.FDEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin {

	@ModifyReturnValue(at = @At("RETURN"), method = "getDimensions")
	public EntityDimensions fruitsdelight$dimensions(EntityDimensions dim, Pose pose) {
		if ((Object) this instanceof Player self && self.isShiftKeyDown() && self.hasEffect(FDEffects.SHRINKING)) {
			return dim.scale(0.5f);
		}
		return dim;
	}

}
