package dev.xkmc.fruitsdelight.init.food;

import net.minecraft.world.item.Item;

import java.util.List;

public interface IFruitType {

	int color();

	Item getFruit();

	Item getJam();

	List<EffectFunc> getFruitEffects();
}
