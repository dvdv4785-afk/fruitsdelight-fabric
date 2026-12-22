package dev.xkmc.fruitsdelight.init.registrate;

import dev.xkmc.fruitsdelight.content.block.*;
import dev.xkmc.fruitsdelight.init.FDReg;
import dev.xkmc.fruitsdelight.init.food.FDCrates;
import dev.xkmc.fruitsdelight.init.food.FDFood;
import dev.xkmc.fruitsdelight.init.food.FruitType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.Locale;

public class FDBlocks {

	public static final PineappleRiceBlock PINEAPPLE_RICE;
	public static final MangosteenCakeBlock MANGOSTEEN_CAKE;
	public static final FigPuddingBlock FIG_PUDDING;

	public static final JamBlock[] JAM;
	public static final JelloBlock[] JELLO;

	static {
		PINEAPPLE_RICE = FDReg.block("pineapple_fried_rice", BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL),
				p -> new PineappleRiceBlock(p, () -> FDFood.BOWL_OF_PINEAPPLE_FRIED_RICE.item, true));
		FDReg.hiddenItem("pineapple_fried_rice", p -> new net.minecraft.world.item.BlockItem(PINEAPPLE_RICE, p.useBlockDescriptionPrefix()));

		MANGOSTEEN_CAKE = FDReg.block("mangosteen_cake", BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL),
				MangosteenCakeBlock::new);

		FIG_PUDDING = FDReg.block("fig_pudding", BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL),
				FigPuddingBlock::new);
		FDReg.hiddenItem("fig_pudding", p -> new net.minecraft.world.item.BlockItem(FIG_PUDDING, p.useBlockDescriptionPrefix()));

		FDCrates.register();

		int size = FruitType.values().length;
		JAM = new JamBlock[size];
		JELLO = new JelloBlock[size];
		for (int i = 0; i < size; i++) {
			FruitType type = FruitType.values()[i];
			String name = type.name().toLowerCase(Locale.ROOT);
			JAM[i] = FDReg.block(name + "_jam_block", BlockBehaviour.Properties.ofFullCopy(Blocks.HONEY_BLOCK),
					p -> new JamBlock(p, type));
			FDReg.simpleBlockItem(name + "_jam_block", JAM[i]);
			JELLO[i] = FDReg.block(name + "_jello_block", BlockBehaviour.Properties.ofFullCopy(Blocks.SLIME_BLOCK),
					p -> new JelloBlock(p, type));
			FDReg.simpleBlockItem(name + "_jello_block", JELLO[i]);
		}
	}

	public static void register() {
	}

}
