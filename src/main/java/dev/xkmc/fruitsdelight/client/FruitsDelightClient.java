package dev.xkmc.fruitsdelight.client;

import dev.xkmc.fruitsdelight.content.block.JamBlock;
import dev.xkmc.fruitsdelight.content.block.JelloBlock;
import dev.xkmc.fruitsdelight.content.cauldrons.FruitCauldronBlock;
import dev.xkmc.fruitsdelight.content.cauldrons.JamCauldronBlock;
import dev.xkmc.fruitsdelight.init.food.FDCauldrons;
import dev.xkmc.fruitsdelight.init.food.FruitType;
import dev.xkmc.fruitsdelight.init.plants.*;
import dev.xkmc.fruitsdelight.init.registrate.FDBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.world.level.block.Block;

public class FruitsDelightClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		dev.xkmc.fruitsdelight.events.ClientEffectHandlers.register();
		for (var e : FDTrees.values()) {
			cutout(e.getSapling());
			cutout(e.getLeaves());
		}
		for (var e : FDBushes.values()) cutout(e.getBush());
		for (var e : FDMelons.values()) cutout(e.getStem());
		for (var e : FDPineapple.values()) {
			cutout(e.getPlant());
			cutout(e.getWildPlant());
		}
		cutout(FDBlocks.FIG_PUDDING);
		cutout(Durian.FRUIT);
		for (FruitType t : FruitType.values()) {
			int i = t.ordinal();
			BlockRenderLayerMap.putBlock(FDBlocks.JAM[i], ChunkSectionLayer.TRANSLUCENT);
			BlockRenderLayerMap.putBlock(FDBlocks.JELLO[i], ChunkSectionLayer.TRANSLUCENT);
			ColorProviderRegistry.BLOCK.register((s, l, p, x) -> 0xFF000000 | t.color, FDBlocks.JAM[i], FDBlocks.JELLO[i]);
			cutout(FDCauldrons.FRUIT[i]);
			cutout(FDCauldrons.JAM[i]);
			cutout(FDCauldrons.JELLO[i]);
			ColorProviderRegistry.BLOCK.register((s, l, p, x) -> 0xFF000000 | t.color,
					FDCauldrons.JAM[i], FDCauldrons.JELLO[i]);
			ColorProviderRegistry.BLOCK.register((s, l, p, x) -> {
				int lv = s.getValue(FruitCauldronBlock.LEVEL);
				return 0xFF000000 | mix(0xFFFCB0, t.color, lv / 12f);
			}, FDCauldrons.FRUIT[i]);
		}
		cutout(FDCauldrons.LEMON);
		ColorProviderRegistry.BLOCK.register((s, l, p, x) -> 0xFF000000 | mix(0xFFFFFF, FruitType.LEMON.color, 0.3f), FDCauldrons.LEMON);
	}

	private static void cutout(Block block) {
		BlockRenderLayerMap.putBlock(block, ChunkSectionLayer.CUTOUT);
	}

	private static int mix(int x, int y, float f) {
		int r = Math.round(((x >> 16) & 255) * (1 - f) + ((y >> 16) & 255) * f);
		int g = Math.round(((x >> 8) & 255) * (1 - f) + ((y >> 8) & 255) * f);
		int b = Math.round((x & 255) * (1 - f) + (y & 255) * f);
		return r << 16 | g << 8 | b;
	}

}
