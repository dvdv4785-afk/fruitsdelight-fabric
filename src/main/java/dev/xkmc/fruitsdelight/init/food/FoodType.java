package dev.xkmc.fruitsdelight.init.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

public enum FoodType {
	JUICE(FoodClass.GLASS, 1, 0.2f, 10, false, true),
	JAM(FoodClass.JAM, 4, 0.3f, 20, false, false),
	JELLO(FoodClass.BOWL, 1, 0.3f, 20, true, true),
	FRUIT(FoodClass.NONE, 4, 0.3f, 5, false, false),
	SLICE(FoodClass.NONE, 2, 0.3f, 0, true, false),
	SHEET(FoodClass.NONE, 3, 0.3f, 10, true, false),
	STICK(FoodClass.STICK, 4, 0.4f, 10, true, false),
	SWEET(FoodClass.NONE, 8, 0.5f, 20, false, false),
	CREAM(FoodClass.GLASS, 6, 0.5f, 20, false, false),
	BOWL(FoodClass.BOWL, 8, 0.6f, 30, false, false),
	MEAL(FoodClass.BOWL, 12, 0.8f, 40, false, false),
	DESSERT(FoodClass.NONE, 5, 0.4f, 20, false, false),
	STAPLE(FoodClass.BOWL, 14, 0.8f, 40, false, false),
	ROLL(FoodClass.NONE, 3, 0.4f, 10, true, false),
	COOKIE(FoodClass.NONE, 1, 0.3f, 5, true, false),
	PLATE(FoodClass.PLATE, 9, 0.6f, 30, false, false),
	DURIAN_FLESH(FoodClass.DURIAN_FLESH, 4, 0.3f, 0, false, false),
	;

	public final int food;
	private final FoodClass cls;
	private final float sat;
	private final boolean fast, alwaysEat;
	public final int effectLevel;

	FoodType(FoodClass cls, int food, float sat, int effectLevel, boolean fast, boolean alwaysEat) {
		this.cls = cls;
		this.food = food;
		this.sat = sat;
		this.effectLevel = effectLevel;
		this.fast = fast;
		this.alwaysEat = alwaysEat;
	}

	public Item build(Item.Properties p, IFDFood type) {
		return build(p, type, null);
	}

	public Item build(Item.Properties p, IFDFood type, @Nullable Block block) {
		var val = new FoodProperties.Builder().nutrition(food).saturationModifier(sat);
		if (alwaysEat) val.alwaysEdible();
		return cls.build(block, p, type, val.build(), fast);
	}

}
