package dev.xkmc.fruitsdelight.content.block;

import dev.xkmc.fruitsdelight.init.data.FDModConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;

import java.util.Locale;

public class PassableLeavesBlock extends BaseLeavesBlock implements BonemealableBlock {

	public enum State implements StringRepresentable {
		LEAVES, FLOWERS, FRUITS;

		@Override
		public String getSerializedName() {
			return name().toLowerCase(Locale.ROOT);
		}
	}

	public static final EnumProperty<State> STATE = EnumProperty.create("type", State.class);

	public PassableLeavesBlock(Properties props) {
		super(props);
	}

	@Override
	protected InteractionResult doClick(Level level, BlockPos pos, BlockState state) {
		if (state.getValue(STATE) == State.FRUITS) {
			if (level instanceof ServerLevel sl) {
				dropFruit(state, sl, pos, level.getRandom());
			}
			return InteractionResult.SUCCESS;
		}
		return InteractionResult.PASS;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(STATE);
	}

	protected void doDropFruit(BlockState state, ServerLevel level, BlockPos pos) {
		dropResources(state, level, pos);
	}

	protected void dropFruit(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		doDropFruit(state, level, pos);
		level.setBlockAndUpdate(pos, state.setValue(STATE, State.LEAVES));
	}

	@Override
	public boolean isRandomlyTicking(BlockState state) {
		if (state.getValue(PERSISTENT)) return false;
		if (state.getValue(STATE) != State.LEAVES) return true;
		return super.isRandomlyTicking(state);
	}

	@Override
	public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		if (!state.getValue(PERSISTENT) && !decaying(state)) {
			State st = state.getValue(STATE);
			if (st == State.FLOWERS) {
				if (random.nextDouble() < FDModConfig.SERVER.fruitsGrowChance) {
					level.setBlockAndUpdate(pos, state.setValue(STATE, State.FRUITS));
					var next = findNextFlowerTarget(level, pos,
							e -> !e.getValue(PERSISTENT) && e.getValue(STATE) == State.LEAVES);
					if (next != null) {
						var ns = level.getBlockState(next);
						level.setBlockAndUpdate(next, ns.setValue(STATE, State.FLOWERS));
					}
					return;
				}
			}
			if (st == State.FRUITS) {
				if (random.nextDouble() < FDModConfig.SERVER.fruitsDropChance) {
					dropFruit(state, level, pos, random);
					return;
				}
			}
		}
		super.randomTick(state, level, pos, random);
	}

	@Override
	public BlockState flowerState() {
		return defaultBlockState().setValue(PassableLeavesBlock.STATE, PassableLeavesBlock.State.FLOWERS);
	}

	@Override
	public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
		return state.getValue(PERSISTENT) || state.getValue(STATE) == State.FLOWERS;
	}

	@Override
	public boolean isBonemealSuccess(Level level, RandomSource r, BlockPos pos, BlockState state) {
		return true;
	}

	@Override
	public void performBonemeal(ServerLevel level, RandomSource r, BlockPos pos, BlockState state) {
		level.setBlockAndUpdate(pos, state.cycle(STATE));
	}

}
