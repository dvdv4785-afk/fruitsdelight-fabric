package dev.xkmc.fruitsdelight.content.block;

import dev.xkmc.fruitsdelight.init.food.IFruitType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.level.block.state.BlockState;

public class JelloBlock extends SlimeBlock {

	public final IFruitType fruit;

	public JelloBlock(Properties properties, IFruitType fruit) {
		super(properties);
		this.fruit = fruit;
	}

	/** Sticky rules for pistons; wired up through a mixin. */
	public boolean canStickTo(BlockState other) {
		if (other.getBlock() instanceof JamBlock jam) {
			return jam.fruit == fruit;
		}
		if (other.getBlock() instanceof JelloBlock jello) {
			return jello == this;
		}
		return false;
	}

	@Override
	public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
	}

}
