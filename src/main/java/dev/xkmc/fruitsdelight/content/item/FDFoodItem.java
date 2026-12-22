package dev.xkmc.fruitsdelight.content.item;

import dev.xkmc.fruitsdelight.init.data.LangData;
import dev.xkmc.fruitsdelight.init.data.TagGen;
import dev.xkmc.fruitsdelight.init.food.FruitType;
import dev.xkmc.fruitsdelight.init.food.IFDFood;
import dev.xkmc.fruitsdelight.init.registrate.FDItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class FDFoodItem extends Item implements IFDFoodItem {

	public final IFDFood food;

	public FDFoodItem(Properties props, IFDFood food) {
		super(props);
		this.food = food;
	}

	public static int color(ItemStack stack, int layer) {
		var list = FoodEffects.getFruits(stack);
		if (layer == 0 || list.isEmpty()) return -1;
		return list.get(layer % list.size()).color();
	}

	public static ItemStack setContent(FDFoodItem item, FruitType e) {
		var stack = item.getDefaultInstance();
		stack.set(FDItems.FRUITS, List.of(e));
		return stack;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		FoodEffects.apply(food, stack, entity);
		return super.finishUsingItem(stack, level, entity);
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext ctx, TooltipDisplay display,
								Consumer<Component> list, TooltipFlag flag) {
		var types = FoodEffects.getFruits(stack);
		if (!types.isEmpty()) {
			list.accept(LangData.JAM_CONTENT.get());
			for (var type : types) {
				list.accept(type.getJam().getName().copy().withStyle(ChatFormatting.GRAY));
			}
		} else if (stack.is(TagGen.ALLOW_JAM)) {
			list.accept(LangData.ALLOW_JAM.get());
		}
		FoodEffects.addTooltip(food, stack, list);
	}

	/** Creative tab variants carrying jam contents. */
	public void fillItemCategory(int size, Consumer<ItemStack> tab) {
		for (FruitType fruit : FruitType.values()) {
			ItemStack stack = new ItemStack(this);
			List<FruitType> list = new ArrayList<>();
			for (int i = 0; i < size; i++) list.add(fruit);
			stack.set(FDItems.FRUITS, list);
			tab.accept(stack);
		}
	}

	@Override
	public IFDFood food() {
		return food;
	}

}
