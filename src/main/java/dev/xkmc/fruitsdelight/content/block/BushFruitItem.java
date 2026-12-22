package dev.xkmc.fruitsdelight.content.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/** Fruit item that plants its bush at age 0. Not registered as the block's own item. */
public class BushFruitItem extends BlockItem {

	public BushFruitItem(Block block, Properties properties) {
		super(block, properties.useItemDescriptionPrefix());
	}

	@Nullable
	@Override
	protected BlockState getPlacementState(BlockPlaceContext context) {
		BlockState ans = super.getPlacementState(context);
		if (ans == null) return null;
		return ans.setValue(FruitBushBlock.AGE, 0);
	}

}
