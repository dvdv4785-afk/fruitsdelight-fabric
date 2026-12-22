package dev.xkmc.fruitsdelight.init.food;

import dev.xkmc.fruitsdelight.init.FDReg;
import dev.xkmc.fruitsdelight.init.registrate.FDEffects;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;

import java.util.Locale;

public enum FDJuice implements IFDFood {

	HAMIMELON_JUICE(FruitType.HAMIMELON),
	HAWBERRY_TEA(FruitType.HAWBERRY),
	ORANGE_JUICE(FruitType.ORANGE),
	LEMON_JUICE(FruitType.LEMON),
	PEAR_JUICE(FruitType.PEAR),
	MANGO_TEA(FruitType.MANGO),
	PEACH_TEA(FruitType.PEACH),
	LYCHEE_CHERRY_TEA(FruitType.LYCHEE),
	MANGOSTEEN_TEA(FruitType.MANGOSTEEN),
	BAYBERRY_SOUP(FruitType.BAYBERRY),
	KIWI_JUICE(FruitType.KIWI),
	BELLINI_COCKTAIL(FruitType.PEACH,
			new EffectEntry(FDEffects.HEAL_AURA, 200),
			new EffectEntry(MobEffects.NAUSEA, 100)),
	;

	public final FruitType fruit;
	public final Item item;
	public final EffectEntry[] effs;

	FDJuice(FruitType fruit, EffectEntry... effs) {
		this.fruit = fruit;
		this.effs = effs;
		String name = name().toLowerCase(Locale.ROOT);
		this.item = FDReg.item(name, p -> FoodType.JUICE.build(p, this));
	}

	public static void register() {
	}

	public Item get() {
		return item;
	}

	@Override
	public FruitType fruit() {
		return fruit;
	}

	@Override
	public FoodType getType() {
		return FoodType.JUICE;
	}

	@Override
	public EffectEntry[] getEffects() {
		return effs;
	}

}
