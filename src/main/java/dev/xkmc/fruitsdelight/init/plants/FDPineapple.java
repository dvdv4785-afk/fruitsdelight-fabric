package dev.xkmc.fruitsdelight.init.plants;

import dev.xkmc.fruitsdelight.content.block.PineappleBlock;
import dev.xkmc.fruitsdelight.content.block.WildPineappleBlock;
import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.Locale;
import java.util.function.BiConsumer;

public enum FDPineapple implements PlantDataEntry<FDPineapple> {
	PINEAPPLE(2, 0.3f, true);

	private final PineappleBlock plant;
	private final WildPineappleBlock wild;
	private final Item fruit, slice, seed;
	public final ResourceKey<PlacedFeature> placementKey;

	FDPineapple(int food, float sat, boolean fast) {
		String name = name().toLowerCase(Locale.ROOT);
		this.placementKey = ResourceKey.create(Registries.PLACED_FEATURE, FDReg.id(name));
		plant = FDReg.block(name, BlockBehaviour.Properties.of().mapColor(net.minecraft.world.level.material.MapColor.PLANT).noCollision().randomTicks().instabreak().sound(net.minecraft.world.level.block.SoundType.CROP).pushReaction(net.minecraft.world.level.material.PushReaction.DESTROY), PineappleBlock::new);
		wild = FDReg.block("wild_" + name, BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS), WildPineappleBlock::new);
		FDReg.simpleBlockItem("wild_" + name, wild);
		fruit = FDReg.item(name, Item::new);
		slice = FDReg.item(name + "_slice", p -> new Item(FDReg.food(p, food, sat, fast)));
		seed = FDReg.item(name + "_sapling", p -> new BlockItem(plant, p.useItemDescriptionPrefix()));
	}

	public PineappleBlock getPlant() {
		return plant;
	}

	public Block getWildPlant() {
		return wild;
	}

	public Item getWholeFruit() {
		return fruit;
	}

	public Item getSlice() {
		return slice;
	}

	public Item getSapling() {
		return seed;
	}

	@Override
	public void registerComposter(BiConsumer<Item, Float> builder) {
		builder.accept(getSapling(), 0.3f);
		builder.accept(getSlice(), 0.5f);
		builder.accept(getWholeFruit(), 0.65f);
		builder.accept(getWildPlant().asItem(), 0.65f);
	}

	@Override
	public String getName() {
		return name().toLowerCase(Locale.ROOT);
	}

	@Override
	public ResourceKey<PlacedFeature> getPlacementKey() {
		return placementKey;
	}

	public static void register() {
	}

}
