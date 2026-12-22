package dev.xkmc.fruitsdelight.content.effects;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class EffectRemovalEffect extends MobEffect {

	private final List<Supplier<Holder<MobEffect>>> sup;
	private Set<Holder<MobEffect>> set;

	public EffectRemovalEffect(MobEffectCategory category, int color, List<Supplier<Holder<MobEffect>>> sup) {
		super(category, color);
		this.sup = sup;
	}

	public Set<Holder<MobEffect>> set() {
		if (set == null) {
			Set<Holder<MobEffect>> ans = new HashSet<>();
			for (var e : sup) ans.add(e.get());
			set = ans;
		}
		return set;
	}

	@Override
	public void onEffectStarted(LivingEntity le, int amplifier) {
		for (var e : set()) {
			if (le.hasEffect(e)) le.removeEffect(e);
		}
	}

}
