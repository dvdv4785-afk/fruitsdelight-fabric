package dev.xkmc.fruitsdelight.content.recipe;

import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;

@SuppressWarnings({"unchecked", "rawtypes"})
public class FDRecipes {

	public static final RecipeSerializer<JamCraftShapelessRecipe> SHAPELESS = Registry.register(
			BuiltInRegistries.RECIPE_SERIALIZER, FDReg.id("jam_craft_shapeless"),
			new RecipeSerializer<>(JamCraftShapelessRecipe.CODEC, (net.minecraft.network.codec.StreamCodec) RecipeSerializer.SHAPELESS_RECIPE.streamCodec()));

	public static final RecipeSerializer<JamCraftShapedRecipe> SHAPED = Registry.register(
			BuiltInRegistries.RECIPE_SERIALIZER, FDReg.id("jam_craft_shaped"),
			new RecipeSerializer<>(JamCraftShapedRecipe.CODEC, (net.minecraft.network.codec.StreamCodec) RecipeSerializer.SHAPED_RECIPE.streamCodec()));

	public static void register() {
	}

}
