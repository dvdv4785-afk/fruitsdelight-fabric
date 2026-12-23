package dev.xkmc.fruitsdelight.init.plants;

import dev.xkmc.fruitsdelight.content.block.DurianBlock;
import dev.xkmc.fruitsdelight.content.item.DurianHelmetItem;
import dev.xkmc.fruitsdelight.init.FDReg;
import dev.xkmc.fruitsdelight.init.food.FDFood;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class Durian {

	public static DurianBlock FRUIT;
	public static Item UPPER;
	public static Item LOWER;

	public static Supplier<Item> buildItem(String s) {
		FRUIT = FDReg.block(s, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).noOcclusion(), DurianBlock::new);
		var fruitItem = FDReg.simpleBlockItem(s, FRUIT);
		UPPER = FDReg.item("durian_helmet", p -> new DurianHelmetItem(
				p.component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).setAsset(net.minecraft.resources.ResourceKey.create(net.minecraft.world.item.equipment.EquipmentAssets.ROOT_ID, FDReg.id("durian_helmet"))).build())));
		LOWER = FDReg.item("durian_shell", Item::new);
		return () -> fruitItem;
	}

	public static Item getSlice() {
		return FDFood.DURIAN_FLESH.get();
	}

	public static void registerComposter(BiConsumer<Item, Float> builder) {
		builder.accept(UPPER, 0.3f);
		builder.accept(LOWER, 0.3f);
		builder.accept(getSlice(), 0.3f);
	}

}
