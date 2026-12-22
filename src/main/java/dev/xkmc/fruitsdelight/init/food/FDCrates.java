package dev.xkmc.fruitsdelight.init.food;

import dev.xkmc.fruitsdelight.init.FDReg;
import dev.xkmc.fruitsdelight.init.plants.FDBushes;
import dev.xkmc.fruitsdelight.init.plants.FDPineapple;
import dev.xkmc.fruitsdelight.init.plants.FDTrees;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.Locale;

public class FDCrates {

	public static void register() {
		for (var e : FDTrees.values()) {
			if (e.genTree) crate(e.name().toLowerCase(Locale.ROOT));
		}
		for (var e : FDBushes.values()) {
			crate(e.name().toLowerCase(Locale.ROOT));
		}
		for (var e : FDPineapple.values()) {
			crate(e.name().toLowerCase(Locale.ROOT));
		}
		crate("apple");
	}

	private static void crate(String str) {
		String name = str + "_crate";
		var block = FDReg.block(name, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
				.strength(2.0F, 3.0F).sound(SoundType.WOOD), Block::new);
		FDReg.simpleBlockItem(name, block);
	}

}
