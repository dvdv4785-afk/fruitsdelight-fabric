package dev.xkmc.fruitsdelight.content.block;

import com.mojang.serialization.MapCodec;
import dev.xkmc.fruitsdelight.init.data.TagGen;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;

public class WildPineappleBlock extends VegetationBlock {

	public WildPineappleBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
		return state.is(TagGen.PINEAPPLE_GROW);
	}

	@Override
	public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return level.getBlockState(pos.below()).is(TagGen.PINEAPPLE_GROW);
	}

	@Override
	protected MapCodec<? extends VegetationBlock> codec() {
		return null;
	}

}
