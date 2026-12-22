package dev.xkmc.fruitsdelight.events;

import dev.xkmc.fruitsdelight.content.effects.EffectRemovalEffect;
import dev.xkmc.fruitsdelight.init.FDReg;
import dev.xkmc.fruitsdelight.init.registrate.FDEffects;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;

public class EffectHandlers {

	public static final String LEAF_PIERCING_TAG = FDReg.id("leaf_piercing").toString();

	public static void register() {
		ServerEntityEvents.ENTITY_LOAD.register((entity, level) -> {
			if (entity instanceof Projectile proj && proj.getOwner() instanceof LivingEntity le
					&& le.hasEffect(FDEffects.LEAF_PIERCING)) {
				proj.addTag(LEAF_PIERCING_TAG);
			}
		});
	}

	public static boolean isEatOrDrink(ItemStack stack) {
		var c = stack.get(DataComponents.CONSUMABLE);
		if (c == null) return false;
		return c.animation() == ItemUseAnimation.EAT || c.animation() == ItemUseAnimation.DRINK;
	}

	public static int modifyUseDuration(LivingEntity le, ItemStack stack, int duration) {
		var ins = le.getEffect(FDEffects.LOZENGE);
		if (ins != null && isEatOrDrink(stack)) return duration >> (1 + ins.getAmplifier());
		return duration;
	}

	public static boolean blocksEffect(LivingEntity le, MobEffectInstance e) {
		for (var old : le.getActiveEffects()) {
			if (old.getEffect().value() instanceof EffectRemovalEffect eff && eff.set().contains(e.getEffect())) {
				return true;
			}
		}
		return false;
	}

	public static float getFriction(LivingEntity le, float ans) {
		if (le.hasEffect(FDEffects.ASTRINGENT)) return Math.min(0.6f, ans);
		return ans;
	}

	public static float getBoatFriction(AbstractBoat boat, float ans) {
		for (var e : boat.getPassengers()) {
			if (e instanceof LivingEntity le && le.hasEffect(FDEffects.SLIDING)) return Math.max(0.98f, ans);
		}
		return ans;
	}

}
