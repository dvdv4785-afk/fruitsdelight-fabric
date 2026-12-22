package dev.xkmc.fruitsdelight.init.plants;

import dev.xkmc.fruitsdelight.content.block.BaseLeavesBlock;
import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.material.PushReaction;

import java.util.Locale;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

public enum FDTrees implements FruitPlant<FDTrees> {
	PEAR(FDTreeType.TALL, 3, 0.3f, false),
	HAWBERRY(FDTreeType.TALL, 2, 0.3f, true),
	LYCHEE(FDTreeType.TALL, 2, 0.3f, true),
	MANGO(FDTreeType.NORMAL, 3, 0.3f, false),
	PERSIMMON(FDTreeType.FANCY, 3, 0.3f, false),
	PEACH(FDTreeType.PEACH, 3, 0.3f, false),
	ORANGE(FDTreeType.NORMAL, 3, 0.3f, false),
	APPLE(FDTreeType.NORMAL, str -> () -> Items.APPLE),
	MANGOSTEEN(FDTreeType.FANCY, 3, 0.3f, false),
	BAYBERRY(FDTreeType.TALL, 2, 0.3f, true),
	KIWI(FDTreeType.NORMAL, 3, 0.3f, true),
	FIG(FDTreeType.NORMAL, 3, 0.3f, false),
	DURIAN(FDTreeType.DURIAN, Durian::buildItem),
	;

	private final BaseLeavesBlock leaves;
	private final SaplingBlock sapling;
	private final Supplier<Item> fruit;
	private final FlowerPotBlock pot;

	public final ResourceKey<ConfiguredFeature<?, ?>> configKey;
	public final ResourceKey<PlacedFeature> placementKey;
	public boolean genTree = false;

	FDTrees(FDTreeType height, Function<String, Supplier<Item>> items) {
		String name = name().toLowerCase(Locale.ROOT);
		this.configKey = ResourceKey.create(Registries.CONFIGURED_FEATURE, FDReg.id("tree/" + name + "_tree"));
		this.placementKey = ResourceKey.create(Registries.PLACED_FEATURE, FDReg.id("tree/" + name + "_tree"));
		leaves = height.buildLeave(name);
		sapling = FDReg.block(name + "_sapling", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING),
				p -> new SaplingBlock(new TreeGrower(name, Optional.empty(), Optional.of(configKey), Optional.empty()), p));
		if (height == FDTreeType.DURIAN) {
			FDReg.blockItem(name + "_sapling", p -> new BlockItem(sapling, p.useItemDescriptionPrefix()));
		} else {
			FDReg.simpleBlockItem(name + "_sapling", sapling);
		}
		pot = FDReg.block("potted_" + name + "_sapling", BlockBehaviour.Properties.of()
						.instabreak().noOcclusion().pushReaction(PushReaction.DESTROY),
				p -> new FlowerPotBlock(sapling, p));
		fruit = items.apply(name);
	}

	FDTrees(FDTreeType height, int food, float sat, boolean fast) {
		this(height, name -> {
			Item item = FDReg.item(name, p -> new Item(FDReg.food(p, food, sat, fast)));
			return () -> item;
		});
		genTree = true;
	}

	public BaseLeavesBlock getLeaves() {
		return leaves;
	}

	@Override
	public Item getFruit() {
		return fruit.get();
	}

	public SaplingBlock getSapling() {
		return sapling;
	}

	@Override
	public void registerComposter(BiConsumer<Item, Float> builder) {
		builder.accept(getFruit(), 0.65f);
		builder.accept(getLeaves().asItem(), 0.3f);
		builder.accept(getSapling().asItem(), 0.3f);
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
