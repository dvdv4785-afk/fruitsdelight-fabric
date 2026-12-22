package dev.xkmc.fruitsdelight.init.registrate;

import dev.xkmc.fruitsdelight.content.effects.*;
import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffects;

import java.util.List;

public class FDEffects {

	public static final Holder<MobEffect> ASTRINGENT = FDReg.effect("astringent",
			new EmptyEffect(MobEffectCategory.NEUTRAL, 0xE15F1E));
	public static final Holder<MobEffect> SLIDING = FDReg.effect("sliding",
			new EmptyEffect(MobEffectCategory.NEUTRAL, 0xFBECD6));
	public static final Holder<MobEffect> SHRINKING = FDReg.effect("shrinking",
			new SizeEffect(MobEffectCategory.BENEFICIAL, 0xCF2626));
	public static final Holder<MobEffect> LOZENGE = FDReg.effect("lozenge",
			new EmptyEffect(MobEffectCategory.BENEFICIAL, 0xBECB32));
	public static final Holder<MobEffect> APPETIZING = FDReg.effect("appetizing",
			new EmptyEffect(MobEffectCategory.BENEFICIAL, 0xBF1D1D));
	public static final Holder<MobEffect> RAGE_AURA = FDReg.effect("rage_aura",
			new RageAuraEffect(MobEffectCategory.NEUTRAL, 0xFFB229));
	public static final Holder<MobEffect> HEAL_AURA = FDReg.effect("heal_aura",
			new HealAuraEffect(MobEffectCategory.BENEFICIAL, 0xE78264));
	public static final Holder<MobEffect> REFRESHING = FDReg.effect("refreshing",
			new EffectRemovalEffect(MobEffectCategory.BENEFICIAL, 0xFFE47A,
					List.of(() -> MobEffects.MINING_FATIGUE)));
	public static final Holder<MobEffect> SWEETENING = FDReg.effect("sweetening",
			new EffectRemovalEffect(MobEffectCategory.BENEFICIAL, 0xFDDC28,
					List.of(() -> MobEffects.SLOWNESS)));
	public static final Holder<MobEffect> BRIGHTENING = FDReg.effect("brightening",
			new EffectRemovalEffect(MobEffectCategory.BENEFICIAL, 0x5A32BF,
					List.of(() -> MobEffects.BLINDNESS, () -> MobEffects.DARKNESS)));
	public static final Holder<MobEffect> RECOVERING = FDReg.effect("recovering",
			new EffectRemovalEffect(MobEffectCategory.BENEFICIAL, 0xF7970F,
					List.of(() -> MobEffects.POISON, () -> MobEffects.WITHER)));
	public static final Holder<MobEffect> CHORUS = FDReg.effect("chorus",
			new ChorusEffect(MobEffectCategory.NEUTRAL, 0xD0A9D7));
	public static final Holder<MobEffect> DIGESTING = FDReg.effect("digesting",
			new EmptyEffect(MobEffectCategory.BENEFICIAL, 0xE08517));
	public static final Holder<MobEffect> LEAF_PIERCING = FDReg.effect("leaf_piercing",
			new EmptyEffect(MobEffectCategory.BENEFICIAL, 0x541135));
	public static final Holder<MobEffect> CYCLING = FDReg.effect("cycling",
			new CyclingEffect(MobEffectCategory.BENEFICIAL, 0x89D90D));
	public static final Holder<MobEffect> DISGUSTED = FDReg.effect("disgusted",
			new EmptyEffect(MobEffectCategory.HARMFUL, 0xEDD955));
	public static final Holder<MobEffect> ALIENATING = FDReg.effect("alienating",
			new AlienatingAuraEffect(MobEffectCategory.BENEFICIAL, 0xEDD955));
	public static final Holder<MobEffect> SUSPICIOUS_SMELL = FDReg.effect("suspicious_smell",
			new EmptyEffect(MobEffectCategory.BENEFICIAL, 0xEDD955));

	public static void register() {
	}

}
