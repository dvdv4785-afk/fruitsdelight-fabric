package dev.xkmc.fruitsdelight.content.cauldrons;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractCauldronBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.sounds.SoundSource;

public class FDCauldronBlock extends AbstractCauldronBlock {

	private final CauldronInteraction.InteractionMap fdInteractions;

	public FDCauldronBlock(Properties properties, String name) {
		this(properties, CauldronInteraction.newInteractionMap(name));
	}

	private FDCauldronBlock(Properties properties, CauldronInteraction.InteractionMap interactions) {
		super(properties, interactions);
		this.fdInteractions = interactions;
	}

	public CauldronInteraction.InteractionMap getInteractions() {
		return fdInteractions;
	}

	@Override
	protected double getContentHeight(BlockState state) {
		return 0.9375D;
	}

	@Override
	public boolean isFull(BlockState state) {
		return true;
	}

	@Override
	protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity,
								InsideBlockEffectApplier applier, boolean intersects) {
		if (entity instanceof ItemEntity item && entity.getY() < pos.getY() + getContentHeight(state) && entity.getBoundingBox().maxY > pos.getY() + 0.25D) {
			var action = fdInteractions.map().get(item.getItem().getItem());
			if (action instanceof FDCauldronInteraction act && act.perform(state, level, pos, item.getItem())) {
				if (!level.isClientSide()) {
					ItemStack remain = item.getItem().getItem().getCraftingRemainder();
					item.getItem().shrink(1);
					if (item.getItem().isEmpty()) item.discard();
					if (!act.result().isEmpty()) {
						Block.popResource(level, pos, act.result().getItem().getDefaultInstance());
						level.playSound(null, entity, act.sound(), SoundSource.BLOCKS, 1.0F, 1.0F);
					}
					if (!remain.isEmpty()) Block.popResource(level, pos, remain);
				}
			}
		}
	}

	@Override
	protected MapCodec<? extends AbstractCauldronBlock> codec() {
		return null;
	}

}
