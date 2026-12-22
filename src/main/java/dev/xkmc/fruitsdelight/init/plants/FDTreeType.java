package dev.xkmc.fruitsdelight.init.plants;

import dev.xkmc.fruitsdelight.content.block.BaseLeavesBlock;
import dev.xkmc.fruitsdelight.content.block.DurianLeavesBlock;
import dev.xkmc.fruitsdelight.content.block.PassableLeavesBlock;
import dev.xkmc.fruitsdelight.content.block.PeachLeavesBlock;
import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public enum FDTreeType {
	NORMAL(PassableLeavesBlock::new),
	TALL(PassableLeavesBlock::new),
	FANCY(PassableLeavesBlock::new),
	PEACH(PeachLeavesBlock::new),
	DURIAN(DurianLeavesBlock::new),
	;

	private final Function<BlockBehaviour.Properties, BaseLeavesBlock> block;

	FDTreeType(Function<BlockBehaviour.Properties, BaseLeavesBlock> block) {
		this.block = block;
	}

	public BaseLeavesBlock buildLeave(String name) {
		var ans = FDReg.block(name + "_leaves", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), block);
		FDReg.simpleBlockItem(name + "_leaves", ans);
		return ans;
	}

}
