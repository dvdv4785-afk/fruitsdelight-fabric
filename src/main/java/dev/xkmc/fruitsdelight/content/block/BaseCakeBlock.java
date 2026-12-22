package dev.xkmc.fruitsdelight.content.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;

public abstract class BaseCakeBlock extends Block {

	public final IntegerProperty bite;
	public final int maxBite;
	public final boolean plate;

	public BaseCakeBlock(Properties properties, IntegerProperty bite, int max, boolean plate) {
		super(properties);
		this.bite = bite;
		this.maxBite = max;
		this.plate = plate;
		this.registerDefaultState(this.stateDefinition.any()
				.setValue(bite, max)
				.setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH));
	}

	protected abstract void eat(Player player);

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		return eat(level, pos, state, player);
	}

	protected InteractionResult eat(Level level, BlockPos pos, BlockState state, Player player) {
		if (!player.canEat(false)) return InteractionResult.PASS;
		if (level.isClientSide()) return InteractionResult.SUCCESS;
		int i = state.getValue(bite);
		if (i > 0) {
			eat(player);
			level.gameEvent(player, GameEvent.EAT, pos);
			level.setBlockAndUpdate(pos, state.setValue(bite, i - 1));
		} else {
			if (!plate) {
				eat(player);
				level.gameEvent(player, GameEvent.EAT, pos);
			}
			level.playSound(null, pos, SoundEvents.WOOD_BREAK, SoundSource.PLAYERS, 0.8F, 0.8F);
			level.destroyBlock(pos, true);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	public BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
								  Direction dir, BlockPos otherPos, BlockState other, RandomSource random) {
		return dir == Direction.DOWN && !state.canSurvive(level, pos) ? Blocks.AIR.defaultBlockState() :
				super.updateShape(state, level, ticks, pos, dir, otherPos, other, random);
	}

	@Override
	public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return level.getBlockState(pos.below()).isSolid();
	}

	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction dir) {
		return state.getValue(bite) * 2;
	}

	@Override
	protected boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	protected boolean isPathfindable(BlockState state, PathComputationType type) {
		return false;
	}

}
