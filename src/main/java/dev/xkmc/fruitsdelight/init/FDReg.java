package dev.xkmc.fruitsdelight.init;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/** Minimal replacement for Registrate: registers directly into vanilla registries with ids set. */
public class FDReg {

	/** Items shown in the creative tab, in registration order. */
	public static final List<Item> TAB_ITEMS = new ArrayList<>();

	public static final String MODID_PREFIX = "fruitsdelight_";

	public static Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(FruitsDelight.MODID, name);
	}

	public static ResourceKey<Block> blockKey(String name) {
		return ResourceKey.create(Registries.BLOCK, id(name));
	}

	public static ResourceKey<Item> itemKey(String name) {
		return ResourceKey.create(Registries.ITEM, id(name));
	}

	public static BlockBehaviour.Properties blockProps(String name, BlockBehaviour.Properties base) {
		return base.setId(blockKey(name));
	}

	public static Item.Properties itemProps(String name) {
		return new Item.Properties().setId(itemKey(name));
	}

	public static Item.Properties blockItemProps(String name) {
		return new Item.Properties().setId(itemKey(name)).useBlockDescriptionPrefix();
	}

	/** Register a block; the factory receives properties that already carry the registry id. */
	public static <T extends Block> T block(String name, BlockBehaviour.Properties base, Function<BlockBehaviour.Properties, T> factory) {
		T block = factory.apply(blockProps(name, base));
		return Registry.register(BuiltInRegistries.BLOCK, blockKey(name), block);
	}

	public static <T extends Item> T item(String name, Function<Item.Properties, T> factory) {
		T item = factory.apply(itemProps(name));
		Registry.register(BuiltInRegistries.ITEM, itemKey(name), item);
		TAB_ITEMS.add(item);
		return item;
	}

	/** Register an item that is not shown in the creative tab. */
	public static <T extends Item> T hiddenItem(String name, Function<Item.Properties, T> factory) {
		T item = factory.apply(itemProps(name));
		return Registry.register(BuiltInRegistries.ITEM, itemKey(name), item);
	}

	public static <T extends Item> T blockItem(String name, Function<Item.Properties, T> factory) {
		T item = factory.apply(blockItemProps(name));
		Registry.register(BuiltInRegistries.ITEM, itemKey(name), item);
		TAB_ITEMS.add(item);
		return item;
	}

	public static BlockItem simpleBlockItem(String name, Block block) {
		return blockItem(name, p -> new BlockItem(block, p));
	}

	public static Holder<MobEffect> effect(String name, MobEffect effect) {
		return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, id(name), effect);
	}

	public static Item.Properties food(Item.Properties p, int nutrition, float sat, boolean fast) {
		return p.food(new FoodProperties.Builder().nutrition(nutrition).saturationModifier(sat).build(),
				Consumable.builder().consumeSeconds(fast ? 0.8f : 1.6f).build());
	}

	public static String toEnglishName(String internalName) {
		var sb = new StringBuilder();
		for (var s : internalName.split("_")) {
			if (!sb.isEmpty()) sb.append(' ');
			if (s.equals("of") || s.equals("the") || s.equals("with")) sb.append(s);
			else sb.append(Character.toUpperCase(s.charAt(0))).append(s.substring(1));
		}
		return sb.toString();
	}

}
