package dev.xkmc.fruitsdelight.init.registrate;

import dev.xkmc.fruitsdelight.content.block.JamBottleBlock;
import dev.xkmc.fruitsdelight.init.FDReg;
import dev.xkmc.fruitsdelight.init.food.FoodType;
import dev.xkmc.fruitsdelight.init.food.FruitType;
import dev.xkmc.fruitsdelight.init.food.RecordFood;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.List;
import java.util.Locale;

public class FDItems {

	public static final DataComponentType<List<FruitType>> FRUITS = Registry.register(
			BuiltInRegistries.DATA_COMPONENT_TYPE, FDReg.id("fruits"),
			DataComponentType.<List<FruitType>>builder()
					.persistent(FruitType.CODEC.listOf())
					.networkSynchronized(ByteBufCodecs.fromCodec(FruitType.CODEC.listOf()))
					.build());

	public static final JamBottleBlock[] JAM;
	public static final Item[] JELLO;

	static {
		int fruits = FruitType.values().length;
		JAM = new JamBottleBlock[fruits];
		JELLO = new Item[fruits];
		for (int j = 0; j < fruits; j++) {
			FruitType fruit = FruitType.values()[j];
			String name = fruit.name().toLowerCase(Locale.ROOT);
			JAM[j] = FDReg.block(name + "_jam", BlockBehaviour.Properties.of()
							.strength(0.3F).sound(SoundType.GLASS).noOcclusion(),
					p -> new JamBottleBlock(p, fruit));
			FDReg.blockItem(name + "_jam", p ->
					FoodType.JAM.build(p, new RecordFood(fruit, FoodType.JAM), JAM[fruit.ordinal()]));
		}
		for (int j = 0; j < fruits; j++) {
			FruitType fruit = FruitType.values()[j];
			String name = fruit.name().toLowerCase(Locale.ROOT);
			JELLO[j] = FDReg.item(name + "_jello", p -> FoodType.JELLO.build(p, new RecordFood(fruit, FoodType.JELLO)));
		}
	}

	/** Stores jam contents and mirrors the colour into custom model data so item tints can read it. */
	public static void setFruits(net.minecraft.world.item.ItemStack stack, List<FruitType> list) {
		stack.set(FRUITS, list);
		if (list.isEmpty()) {
			stack.remove(net.minecraft.core.component.DataComponents.CUSTOM_MODEL_DATA);
			return;
		}
		int c = list.get(1 % list.size()).color();
		stack.set(net.minecraft.core.component.DataComponents.CUSTOM_MODEL_DATA,
				new net.minecraft.world.item.component.CustomModelData(List.of(), List.of(), List.of(), List.of(0xFF000000 | c)));
	}

	public static void register() {
	}

}
