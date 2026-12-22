package dev.xkmc.fruitsdelight.init.plants;

import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

public interface PlantDataEntry<E extends Enum<E> & PlantDataEntry<E>> {

	List<Supplier<PlantDataEntry<?>[]>> LIST = List.of(
			FDTrees::values, FDBushes::values, FDMelons::values, FDPineapple::values
	);

	static void run(Consumer<PlantDataEntry<?>> mod) {
		for (var e : LIST) {
			for (var i : e.get()) {
				mod.accept(i);
			}
		}
	}

	static void registerComposters() {
		BiConsumer<Item, Float> cons = (i, f) -> CompostingChanceRegistry.INSTANCE.add(i, f);
		run(e -> e.registerComposter(cons));
		Durian.registerComposter(cons);
	}

	/** Tag listing the biomes a plant generates in: fruitsdelight:plants/NAME_biomes. */
	default TagKey<Biome> getBiomeTag() {
		return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("fruitsdelight", "plants/" + getName() + "_biomes"));
	}

	void registerComposter(BiConsumer<Item, Float> builder);

	String getName();

	ResourceKey<PlacedFeature> getPlacementKey();

}
