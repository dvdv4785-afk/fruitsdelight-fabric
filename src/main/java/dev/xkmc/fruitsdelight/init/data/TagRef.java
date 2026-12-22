package dev.xkmc.fruitsdelight.init.data;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class TagRef {

	public static final TagKey<Item> KNIFE = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "tools/knife"));
	public static final TagKey<Item> FRUITS = diet("fruits");
	public static final TagKey<Item> GRAINS = diet("grains");
	public static final TagKey<Item> PROTEINS = diet("proteins");
	public static final TagKey<Item> SUGARS = diet("sugars");
	public static final TagKey<Item> VEGETABLES = diet("vegetables");

	public static final TagKey<Block> HEAT_SOURCES = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("farmersdelight", "heat_sources"));

	private static TagKey<Item> diet(String path) {
		return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("diet", path));
	}

}
