package dev.xkmc.fruitsdelight.init.data;

import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/** Tag keys. Tag contents live in data/ json. */
public class TagGen {

	public static final TagKey<Block> PINEAPPLE_GROW = TagKey.create(Registries.BLOCK, FDReg.id("pineapple_grows_on"));

	public static final TagKey<Item> JAM = TagKey.create(Registries.ITEM, FDReg.id("jam"));
	public static final TagKey<Item> JUICE = TagKey.create(Registries.ITEM, FDReg.id("juice"));
	public static final TagKey<Item> ALLOW_JAM = TagKey.create(Registries.ITEM, FDReg.id("allow_jam"));
	public static final TagKey<Item> JELLO = TagKey.create(Registries.ITEM, FDReg.id("jello"));

}
