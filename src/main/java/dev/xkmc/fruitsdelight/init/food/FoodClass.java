package dev.xkmc.fruitsdelight.init.food;

import dev.xkmc.fruitsdelight.content.item.DurianFleshItem;
import dev.xkmc.fruitsdelight.content.item.FDBlockItem;
import dev.xkmc.fruitsdelight.content.item.FDFoodItem;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public enum FoodClass {
	NONE((b, p, e) -> new FDFoodItem(p, e), null, false),
	STICK((b, p, e) -> new FDFoodItem(p, e), () -> Items.STICK, false),
	GLASS((b, p, e) -> new FDFoodItem(p.stacksTo(16), e), () -> Items.GLASS_BOTTLE, true),
	JAM((b, p, e) -> new FDBlockItem(b, p.stacksTo(16), e), () -> Items.GLASS_BOTTLE, true),
	BOWL((b, p, e) -> new FDFoodItem(p.stacksTo(16), e), () -> Items.BOWL, false),
	DURIAN_FLESH((b, p, e) -> new DurianFleshItem(p, e), null, false),
	PLATE((b, p, e) -> new FDBlockItem(b, p.stacksTo(16), e), () -> Items.BOWL, false),
	;

	public final IFoodFactory factory;
	private final Supplier<Item> container;
	private final boolean drink;

	FoodClass(IFoodFactory factory, @Nullable Supplier<Item> container, boolean drink) {
		this.factory = factory;
		this.container = container;
		this.drink = drink;
	}

	public Item build(@Nullable Block block, Item.Properties props, IFDFood type, FoodProperties food, boolean fast) {
		if (container != null) {
			var item = container.get();
			props.usingConvertsTo(item).craftRemainder(item);
		}
		var cons = Consumable.builder().consumeSeconds(fast ? 0.8f : 1.6f);
		if (drink) {
			SoundEvent sound = type.getType() == FoodType.JAM ? SoundEvents.HONEY_DRINK.value() : SoundEvents.GENERIC_DRINK.value();
			cons.animation(ItemUseAnimation.DRINK).sound(net.minecraft.core.Holder.direct(sound)).hasConsumeParticles(false);
		} else {
			cons.animation(ItemUseAnimation.EAT).sound(SoundEvents.GENERIC_EAT);
		}
		props.food(food, cons.build());
		return factory.build(block, props, type);
	}

}
