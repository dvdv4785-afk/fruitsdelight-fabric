package dev.xkmc.fruitsdelight.content.effects;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Server side search plus a client particle ring, driven by the client tick hook. */
public abstract class RangeRenderEffect extends RangeSearchEffect {

	protected RangeRenderEffect(MobEffectCategory category, int color) {
		super(category, color);
	}

	/** Called client side every tick for entities carrying the effect. */
	public void renderEffect(int lv, Entity entity) {
		int r = getRange();
		int count = getParticleCount(lv);
		for (int i = 0; i < count; i++) {
			addParticle(entity.level(), entity.position().add(0, entity.getEyeHeight() / 2, 0), r);
		}
	}

	private void addParticle(Level w, Vec3 vec, int r) {
		float tpi = (float) (Math.PI * 2);
		Vec3 v0 = new Vec3(0, r, 0);
		v0 = v0.xRot(tpi / 4).yRot(w.getRandom().nextFloat() * tpi);
		w.addAlwaysVisibleParticle(getParticle(), vec.x + v0.x, vec.y + v0.y, vec.z + v0.z, 0, 0, 0);
	}

	protected abstract int getParticleCount(int lv);

	protected abstract ParticleOptions getParticle();

}
