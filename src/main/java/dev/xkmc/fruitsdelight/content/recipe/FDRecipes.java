package dev.xkmc.fruitsdelight.content.recipe;

import com.mojang.serialization.MapCodec;
import dev.xkmc.fruitsdelight.init.FDReg;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;

@SuppressWarnings({"unchecked", "rawtypes"})
public class FDRecipes {

	private static <T extends Recipe<?>> RecipeSerializer<T> make(MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, ? extends Recipe<?>> stream) {
		return new RecipeSerializer<T>() {
			@Override
			public MapCodec<T> codec() {
				return codec;
			}

			@Override
			public StreamCodec<RegistryFriendlyByteBuf, T> streamCodec() {
				return (StreamCodec) stream;
			}
		};
	}

	public static final RecipeSerializer<JamCraftShapelessRecipe> SHAPELESS = Registry.register(
			BuiltInRegistries.RECIPE_SERIALIZER, FDReg.id("jam_craft_shapeless"),
			make(JamCraftShapelessRecipe.CODEC, RecipeSerializer.SHAPELESS_RECIPE.streamCodec()));

	public static final RecipeSerializer<JamCraftShapedRecipe> SHAPED = Registry.register(
			BuiltInRegistries.RECIPE_SERIALIZER, FDReg.id("jam_craft_shaped"),
			make(JamCraftShapedRecipe.CODEC, RecipeSerializer.SHAPED_RECIPE.streamCodec()));

	public static void register() {
	}

}
