package dev.xkmc.fruitsdelight.init.food;

import dev.xkmc.fruitsdelight.content.cauldrons.*;
import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.Locale;
import java.util.function.BiFunction;

public class FDCauldrons {

	public static final FDCauldronBlock LEMON;
	public static final FruitCauldronBlock[] FRUIT;
	public static final JamCauldronBlock[] JAM;
	public static final JamCauldronBlock[] JELLO;

	static {
		LEMON = simple("lemonade_cauldron", FDCauldronBlock::new);
		int size = FruitType.values().length;
		FRUIT = new FruitCauldronBlock[size];
		JAM = new JamCauldronBlock[size];
		JELLO = new JamCauldronBlock[size];
		for (int i = 0; i < size; i++) {
			FruitType type = FruitType.values()[i];
			String name = type.name().toLowerCase(Locale.ROOT);
			FRUIT[i] = simple(name + "_cauldron", (p, s) -> new FruitCauldronBlock(p, type, s));
			JAM[i] = simple(name + "_jam_cauldron", (p, s) -> new JamCauldronBlock(p, type, s));
			JELLO[i] = simple(name + "_jello_cauldron", (p, s) -> new JamCauldronBlock(p, type, s));
		}
	}

	public static void register() {
	}

	/** Run at common setup time: all item references are resolved by then. */
	public static void init() {
		CauldronInteraction.WATER.map().put(FDFood.LEMON_SLICE.item,
				FDCauldronInteraction.of(state -> state.getValue(LayeredCauldronBlock.LEVEL) == 3 ?
						LEMON.defaultBlockState() : null));

		var fruitProp = FruitCauldronBlock.LEVEL;
		var jamProp = JamCauldronBlock.LEVEL;
		int max = FruitCauldronBlock.MAX;

		for (FruitType type : FruitType.values()) {
			int level = 4 / type.jamCost;
			int index = type.ordinal();
			var fruit = FRUIT[index];
			var jam = JAM[index];
			var jello = JELLO[index];

			CauldronInteraction.WATER.map().put(type.getJam(), FDCauldronInteraction.of(state ->
					state.getValue(LayeredCauldronBlock.LEVEL) == 3 ?
							fruit.defaultBlockState().setValue(fruitProp, 4) : null));

			LEMON.getInteractions().map().put(type.getFruit(), FDCauldronInteraction.withHeat(state ->
					fruit.defaultBlockState().setValue(fruitProp, level)));
			fruit.getInteractions().map().put(type.getFruit(), FDCauldronInteraction.withHeat(state ->
					state.getValue(fruitProp) == max ? null : state.setValue(fruitProp, Math.min(max, state.getValue(fruitProp) + level))));
			fruit.getInteractions().map().put(type.getJam(), FDCauldronInteraction.of(state ->
					state.getValue(fruitProp) == max ? null : state.setValue(fruitProp, Math.min(max, state.getValue(fruitProp) + 4))));
			fruit.getInteractions().map().put(Items.SUGAR, FDCauldronInteraction.withHeat(state ->
					state.getValue(fruitProp) == max ? jam.defaultBlockState() : null));
			jam.getInteractions().map().put(Items.SLIME_BALL, FDCauldronInteraction.withHeat(state ->
					jello.defaultBlockState().setValue(jamProp, state.getValue(jamProp))));
			jam.getInteractions().map().put(Items.GLASS_BOTTLE, FDCauldronInteraction.of(state ->
							state.getValue(jamProp) == 1 ? Blocks.CAULDRON.defaultBlockState() :
									state.setValue(jamProp, state.getValue(jamProp) - 1),
					type.getJam().getDefaultInstance(), SoundEvents.BOTTLE_FILL));
			jello.getInteractions().map().put(Items.BOWL, FDCauldronInteraction.of(state ->
							state.getValue(jamProp) == 1 ? Blocks.CAULDRON.defaultBlockState() :
									state.setValue(jamProp, state.getValue(jamProp) - 1),
					type.getJello().getDefaultInstance(), SoundEvents.BOTTLE_FILL));

			DispenserBlock.registerBehavior(type.getJam(), new CauldronDispenseBehavior());
		}
		DispenserBlock.registerBehavior(FDFood.LEMON_SLICE.item, new CauldronDispenseBehavior());
	}

	private static <T extends FDCauldronBlock> T simple(String id, BiFunction<BlockBehaviour.Properties, String, T> factory) {
		T block = FDReg.block(id, BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON),
				p -> factory.apply(p, FDReg.MODID_PREFIX + id));
		FDReg.hiddenItem(id, p -> new BlockItem(block, p.useBlockDescriptionPrefix()));
		return block;
	}

}
