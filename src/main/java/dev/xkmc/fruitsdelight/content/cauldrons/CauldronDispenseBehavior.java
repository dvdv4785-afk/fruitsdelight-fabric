package dev.xkmc.fruitsdelight.content.cauldrons;

import net.minecraft.core.BlockPos;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;

public class CauldronDispenseBehavior extends DefaultDispenseItemBehavior {

	@Override
	protected ItemStack execute(BlockSource source, ItemStack stack) {
		BlockPos pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
		ServerLevel level = source.level();
		BlockState state = level.getBlockState(pos);
		CauldronInteraction.InteractionMap map = null;
		if (state.getBlock() instanceof FDCauldronBlock b) map = b.getInteractions();
		else if (state.is(Blocks.WATER_CAULDRON)) map = CauldronInteraction.WATER;
		if (map != null && map.map().get(stack.getItem()) instanceof FDCauldronInteraction action) {
			if (action.perform(state, level, pos, stack)) {
				ItemStack remain = stack.getItem().getCraftingRemainder();
				stack.shrink(1);
				if (!action.result().isEmpty()) Block.popResource(level, pos, action.result().getItem().getDefaultInstance());
				if (!remain.isEmpty()) Block.popResource(level, pos, remain);
			}
		}
		return stack;
	}

}
