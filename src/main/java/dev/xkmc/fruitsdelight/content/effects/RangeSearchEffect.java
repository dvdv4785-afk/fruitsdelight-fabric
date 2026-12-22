package dev.xkmc.fruitsdelight.content.effects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.List;

public abstract class RangeSearchEffect extends MobEffect {

	protected RangeSearchEffect(MobEffectCategory category, int color) {
		super(category, color);
	}

	public <T extends Entity> List<T> getEntitiesInRange(LivingEntity center, Class<T> cls) {
		Vec3 pos = center.position();
		return center.level().getEntitiesOfClass(cls, center.getBoundingBox().inflate(getRange()), e -> true)
				.stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(pos))).toList();
	}

	public abstract int getRange();

	protected int getPeriod() {
		return 10;
	}

	protected boolean applicable(LivingEntity entity) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		if (entity.tickCount % getPeriod() == 0) searchEntities(entity, amplifier);
		return true;
	}

	protected void searchEntities(LivingEntity entity, int amplifier) {
		for (LivingEntity e : getEntitiesInRange(entity, LivingEntity.class)) {
			if (e == entity || !applicable(e)) continue;
			applyEffect(entity, e, amplifier);
		}
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int tick, int amplifier) {
		return true;
	}

	protected abstract void applyEffect(LivingEntity le, LivingEntity target, int amplifier);

}
