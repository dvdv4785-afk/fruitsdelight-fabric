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

/** Shapeless recipe whose result records the jam fruits used. */
public class JamCraftShapelessRecipe extends ShapelessRecipe {

	private final String group_;
	private final CraftingBookCategory category_;
	private final ItemStack result_;
	private final List<Ingredient> ingredients_;

	public JamCraftShapelessRecipe(String group, CraftingBookCategory category, ItemStack result, List<Ingredient> ingredients) {
		super(group, category, result, ingredients);
		this.group_ = group;
		this.category_ = category;
		this.result_ = result;
		this.ingredients_ = ingredients;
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
	public RecipeSerializer<ShapelessRecipe> getSerializer() {
		return (RecipeSerializer) FDRecipes.SHAPELESS;
	}

	public static final MapCodec<JamCraftShapelessRecipe> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			Codec.STRING.optionalFieldOf("group", "").forGetter(e -> e.group_),
			CraftingBookCategory.CODEC.fieldOf("category").orElse(CraftingBookCategory.MISC).forGetter(e -> e.category_),
			ItemStack.STRICT_CODEC.fieldOf("result").forGetter(e -> e.result_),
			Ingredient.CODEC.listOf(1, 9).fieldOf("ingredients").forGetter(e -> e.ingredients_)
	).apply(i, JamCraftShapelessRecipe::new));

}
