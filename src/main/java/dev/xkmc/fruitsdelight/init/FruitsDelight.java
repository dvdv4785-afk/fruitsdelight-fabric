package dev.xkmc.fruitsdelight.init;

import dev.xkmc.fruitsdelight.init.food.FDFood;
import dev.xkmc.fruitsdelight.init.food.FDJuice;
import dev.xkmc.fruitsdelight.init.plants.*;
import dev.xkmc.fruitsdelight.init.registrate.FDBlocks;
import dev.xkmc.fruitsdelight.init.registrate.FDEffects;
import dev.xkmc.fruitsdelight.init.registrate.FDItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.GenerationStep;

public class FruitsDelight implements ModInitializer {

	public static final String MODID = "fruitsdelight";

	private static boolean cauldronInit = false;

	@Override
	public void onInitialize() {
		FDEffects.register();
		FDTrees.register();
		FDBushes.register();
		FDMelons.register();
		FDPineapple.register();
		FDItems.register();
		FDFood.register();
		FDJuice.register();
		FDBlocks.register();
		dev.xkmc.fruitsdelight.content.recipe.FDRecipes.register();

		dev.xkmc.fruitsdelight.init.food.FDCauldrons.register();
		net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.SERVER_STARTING.register(s -> {
			if (!cauldronInit) { cauldronInit = true; dev.xkmc.fruitsdelight.init.food.FDCauldrons.init(); }
		});
		dev.xkmc.fruitsdelight.init.data.FDLoot.register();
		dev.xkmc.fruitsdelight.events.BlockEffectPayload.register();
		dev.xkmc.fruitsdelight.events.EffectHandlers.register();
		dev.xkmc.fruitsdelight.events.WanderingTraderTrades.register();
		PlantDataEntry.registerComposters();
		PlantDataEntry.run(e -> BiomeModifications.addFeature(
				BiomeSelectors.tag(e.getBiomeTag()), GenerationStep.Decoration.VEGETAL_DECORATION, e.getPlacementKey()));

		var tabKey = ResourceKey.create(Registries.CREATIVE_MODE_TAB, FDReg.id("fruits_delight"));
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tabKey, FabricItemGroup.builder()
				.title(Component.translatable("itemGroup.fruitsdelight.fruits_delight"))
				.icon(() -> new ItemStack(FDTrees.LYCHEE.getFruit()))
				.displayItems((ctx, out) -> {
					for (var item : FDReg.TAB_ITEMS) {
						if (item instanceof dev.xkmc.fruitsdelight.content.item.FDFoodItem f && f.food() instanceof dev.xkmc.fruitsdelight.init.food.FDFood ff && ff.overlay > 0) {
							f.fillItemCategory(((dev.xkmc.fruitsdelight.init.food.FDFood) f.food()).overlay, out::accept);
						} else out.accept(item);
					}
				}).build());
	}

}
