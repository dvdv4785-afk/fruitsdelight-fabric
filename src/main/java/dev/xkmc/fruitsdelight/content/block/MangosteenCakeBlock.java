package dev.xkmc.fruitsdelight.content.block;

import dev.xkmc.fruitsdelight.content.item.FoodEffects;
import dev.xkmc.fruitsdelight.init.food.FDFood;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MangosteenCakeBlock extends BaseCakeBlock {

	public static final int MAX_BITES = 3;
	public static final IntegerProperty BITES = IntegerProperty.create("bites", 0, MAX_BITES);
	protected static final VoxelShape[] SHAPE_BY_BITE = new VoxelShape[]{
			Block.box(1.0D, 0.0D, 1.0D, 15.0D, 2.0D, 15.0D),
			Block.box(1.0D, 0.0D, 1.0D, 15.0D, 5.0D, 15.0D),
			Block.box(1.0D, 0.0D, 1.0D, 15.0D, 5.0D, 15.0D),
			Block.box(1.0D, 0.0D, 1.0D, 15.0D, 5.0D, 15.0D)};

	public MangosteenCakeBlock(Properties properties) {
		super(properties, BITES, MAX_BITES, true);
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
		return SHAPE_BY_BITE[state.getValue(BITES)];
	}

	@Override
	protected void eat(Player player) {
		player.getFoodData().eat(3, 0.6F);
		if (player.level().isClientSide()) return;
		for (var e : FoodEffects.collect(FDFood.MANGOSTEEN_CAKE, ItemStack.EMPTY)) {
			if (player.level().getRandom().nextFloat() < e.chance()) {
				var ins = e.ins();
				player.addEffect(new MobEffectInstance(ins.getEffect(), ins.getDuration() / 3, ins.getAmplifier()));
			}
		}
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(BlockStateProperties.HORIZONTAL_FACING, BITES);
	}

}
