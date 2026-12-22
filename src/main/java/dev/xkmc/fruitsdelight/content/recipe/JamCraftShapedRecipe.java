package dev.xkmc.fruitsdelight.content.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.xkmc.fruitsdelight.content.item.IFDFoodItem;
import dev.xkmc.fruitsdelight.init.data.TagGen;
import dev.xkmc.fruitsdelight.init.food.FruitType;
import dev.xkmc.fruitsdelight.init.registrate.FDItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;

import java.util.ArrayList;
import java.util.List;

/** Shaped recipe whose result records the jam fruits used. */
public class JamCraftShapedRecipe extends ShapedRecipe {

	private final String group_;
	private final CraftingBookCategory category_;
	private final ShapedRecipePattern pattern_;
	private final ItemStack result_;

	public JamCraftShapedRecipe(String group, CraftingBookCategory category, ShapedRecipePattern pattern, ItemStack result) {
		super(group, category, pattern, result);
		this.group_ = group;
		this.category_ = category;
		this.pattern_ = pattern;
		this.result_ = result;
	}

	@Override
	public ItemStack assemble(CraftingInput cont, HolderLookup.Provider access) {
		ItemStack stack = super.assemble(cont, access);
		List<FruitType> list = new ArrayList<>();
		for (int i = 0; i < cont.size(); i++) {
			ItemStack input = cont.getItem(i);
			if (!input.isEmpty() && input.getItem() instanceof IFDFoodItem item && input.is(TagGen.JAM)) {
				list.add(item.food().fruit());
			}
		}
		stack.set(FDItems.FRUITS, list);
		return stack;
	}

	@Override
	@SuppressWarnings({"unchecked", "rawtypes"})
	public RecipeSerializer<ShapedRecipe> getSerializer() {
		return (RecipeSerializer) FDRecipes.SHAPED;
	}

	public static final MapCodec<JamCraftShapedRecipe> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			Codec.STRING.optionalFieldOf("group", "").forGetter(e -> e.group_),
			CraftingBookCategory.CODEC.fieldOf("category").orElse(CraftingBookCategory.MISC).forGetter(e -> e.category_),
			ShapedRecipePattern.MAP_CODEC.forGetter(e -> e.pattern_),
			ItemStack.STRICT_CODEC.fieldOf("result").forGetter(e -> e.result_)
	).apply(i, JamCraftShapedRecipe::new));

}
