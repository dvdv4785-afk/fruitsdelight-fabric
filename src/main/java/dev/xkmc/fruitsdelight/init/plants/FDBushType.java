package dev.xkmc.fruitsdelight.init.plants;

import dev.xkmc.fruitsdelight.content.block.DoubleFruitBushBlock;
import dev.xkmc.fruitsdelight.content.block.FruitBushBlock;
import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public enum FDBushType {
	CROSS,
	BLOCK,
	TALL;

	public Block build(String name, FDBushes bush) {
		return switch (this) {
			case CROSS -> FDReg.block(name, BlockBehaviour.Properties.of().mapColor(net.minecraft.world.level.material.MapColor.PLANT).randomTicks().noCollision().sound(net.minecraft.world.level.block.SoundType.SWEET_BERRY_BUSH).pushReaction(net.minecraft.world.level.material.PushReaction.DESTROY),
					p -> new FruitBushBlock(p, bush::getFruit, this));
			case BLOCK -> {
				var ans = FDReg.block(name, BlockBehaviour.Properties.ofFullCopy(Blocks.AZALEA),
						p -> new FruitBushBlock(p, bush::getFruit, this));
				FDReg.simpleBlockItem(name, ans);
				yield ans;
			}
			case TALL -> {
				var ans = FDReg.block(name, BlockBehaviour.Properties.ofFullCopy(Blocks.AZALEA),
						p -> new DoubleFruitBushBlock(p, bush::getFruit, this));
				FDReg.simpleBlockItem(name, ans);
				yield ans;
			}
		};
	}

}
