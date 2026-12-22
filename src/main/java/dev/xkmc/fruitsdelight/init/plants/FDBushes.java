package dev.xkmc.fruitsdelight.init.plants;

import dev.xkmc.fruitsdelight.content.block.BushFruitItem;
import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.Locale;
import java.util.function.BiConsumer;

public enum FDBushes implements FruitPlant<FDBushes> {
	BLUEBERRY(2, 0.3f, true, FDBushType.BLOCK),
	LEMON(4, 0.3f, false, FDBushType.TALL),
	CRANBERRY(2, 0.3f, true, FDBushType.CROSS);

	private final Block bush;
	private final Item seedItem;
	private final Item mid;
	private final FDBushType type;
	public final ResourceKey<PlacedFeature> placementKey;

	FDBushes(int food, float sat, boolean fast, FDBushType type) {
		String name = name().toLowerCase(Locale.ROOT);
		String suffix = type == FDBushType.TALL ? "tree" : "bush";
		this.placementKey = ResourceKey.create(Registries.PLACED_FEATURE, FDReg.id(name + "_" + suffix));
		this.type = type;
		bush = type.build(name + "_" + suffix, this);
		if (type == FDBushType.TALL) {
			mid = FDReg.item(name, p -> new Item(FDReg.food(p, food, sat, fast)));
			seedItem = FDReg.item(name + "_seeds", p -> new BushFruitItem(bush, p));
		} else {
			mid = null;
			seedItem = FDReg.item(name, p -> new BushFruitItem(bush, FDReg.food(p, food, sat, fast)));
		}
	}

	@Override
	public void registerComposter(BiConsumer<Item, Float> builder) {
		if (type == FDBushType.TALL) builder.accept(mid, 0.35f);
		builder.accept(seedItem, 0.15f);
		if (type != FDBushType.CROSS) builder.accept(bush.asItem(), 0.65f);
	}

	@Override
	public String getName() {
		return name().toLowerCase(Locale.ROOT);
	}

	@Override
	public ResourceKey<PlacedFeature> getPlacementKey() {
		return placementKey;
	}

	public Block getBush() {
		return bush;
	}

	@Override
	public Item getFruit() {
		return type == FDBushType.TALL ? mid : seedItem;
	}

	public Item getSeed() {
		return seedItem;
	}

	public static void register() {
	}

}
