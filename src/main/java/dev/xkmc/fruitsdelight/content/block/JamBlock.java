package dev.xkmc.fruitsdelight.content.block;

import dev.xkmc.fruitsdelight.init.food.IFruitType;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.HoneyBlock;
import net.minecraft.world.level.block.state.BlockState;

public class JamBlock extends HoneyBlock {

	public final IFruitType fruit;

	public JamBlock(Properties properties, IFruitType fruit) {
		super(properties);
		this.fruit = fruit;
	}

	/** Sticky rules for pistons; wired up through a mixin. */
	public boolean canStickTo(BlockState other) {
		if (other.getBlock() instanceof JelloBlock jello) {
			return jello.fruit == fruit;
		}
		return !(StickyRules.isSticky(other) && other.getBlock() != this);
	}

	public void showJamSlideParticles(Entity entity) {
		if (entity.level().isClientSide()) showParticles(entity, 5);
		else dev.xkmc.fruitsdelight.events.BlockEffectPayload.send(this, entity, 0);
	}

	public void showJamJumpParticles(Entity entity) {
		if (entity.level().isClientSide()) showParticles(entity, 10);
		else dev.xkmc.fruitsdelight.events.BlockEffectPayload.send(this, entity, 1);
	}

	public void showParticles(Entity entity, int count) {
		if (entity.level().isClientSide()) {
			BlockState state = defaultBlockState();
			for (int i = 0; i < count; ++i) {
				entity.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, state),
						entity.getX(), entity.getY(), entity.getZ(), 0, 0, 0);
			}
		}
	}

}
