package dev.xkmc.fruitsdelight.content.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class StickyRules {

	public static boolean isSticky(BlockState state) {
		var b = state.getBlock();
		return b == Blocks.SLIME_BLOCK || b == Blocks.HONEY_BLOCK || b instanceof JamBlock || b instanceof JelloBlock;
	}

}
