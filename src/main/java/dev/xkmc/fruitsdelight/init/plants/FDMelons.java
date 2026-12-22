package dev.xkmc.fruitsdelight.init.plants;

import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.AttachedStemBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.Locale;
import java.util.function.BiConsumer;

public enum FDMelons implements PlantDataEntry<FDMelons> {
	HAMIMELON(2, 0.3f, true);

	private final Block melon;
	private final StemBlock stem;
	private final AttachedStemBlock attachedStem;
	private final Item slice;
	private final Item seed;
	public final ResourceKey<PlacedFeature> placementKey;

	FDMelons(int food, float sat, boolean fast) {
		String name = name().toLowerCase(Locale.ROOT);
		this.placementKey = ResourceKey.create(Registries.PLACED_FEATURE, FDReg.id(name));
		var blockKey = FDReg.blockKey(name);
		var stemKey = FDReg.blockKey(name + "_stem");
		var attachKey = FDReg.blockKey("attached_" + name + "_stem");
		var itemKey = FDReg.itemKey(name + "_seeds");

		melon = FDReg.block(name, BlockBehaviour.Properties.ofFullCopy(Blocks.MELON), Block::new);
		FDReg.simpleBlockItem(name, melon);
		stem = FDReg.block(name + "_stem", BlockBehaviour.Properties.of().mapColor(net.minecraft.world.level.material.MapColor.PLANT).noCollision().randomTicks().instabreak().sound(net.minecraft.world.level.block.SoundType.HARD_CROP).pushReaction(net.minecraft.world.level.material.PushReaction.DESTROY),
				p -> new StemBlock(blockKey, attachKey, itemKey, p));
		attachedStem = FDReg.block("attached_" + name + "_stem", BlockBehaviour.Properties.of().mapColor(net.minecraft.world.level.material.MapColor.PLANT).noCollision().instabreak().sound(net.minecraft.world.level.block.SoundType.HARD_CROP).pushReaction(net.minecraft.world.level.material.PushReaction.DESTROY),
				p -> new AttachedStemBlock(stemKey, blockKey, itemKey, p));
		slice = FDReg.item(name + "_slice", p -> new Item(FDReg.food(p, food, sat, fast)));
		seed = FDReg.item(name + "_seeds", p -> new BlockItem(stem, p.useItemDescriptionPrefix()));
	}

	public Block getMelonBlock() {
		return melon;
	}

	public StemBlock getStem() {
		return stem;
	}

	public Item getSlice() {
		return slice;
	}

	public Item getSeed() {
		return seed;
	}

	@Override
	public String getName() {
		return name().toLowerCase(Locale.ROOT);
	}

	@Override
	public ResourceKey<PlacedFeature> getPlacementKey() {
		return placementKey;
	}

	@Override
	public void registerComposter(BiConsumer<Item, Float> builder) {
		builder.accept(getSeed(), 0.3f);
		builder.accept(getSlice(), 0.5f);
		builder.accept(getMelonBlock().asItem(), 0.65f);
	}

	public static void register() {
	}

}
