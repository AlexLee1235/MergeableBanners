package com.watermelon0117.mergeablebanners.init;

import com.watermelon0117.mergeablebanners.MergeableBanners;
import com.watermelon0117.mergeablebanners.recipe.MergeableBannerConversionRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class RecipeInit {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, MergeableBanners.MODID);

    public static final RegistryObject<RecipeSerializer<MergeableBannerConversionRecipe>> MERGEABLE_BANNER_CONVERSION = RECIPE_SERIALIZERS.register("crafting_special_mergeable_banner_conversion",
            () -> new SimpleCraftingRecipeSerializer<>(MergeableBannerConversionRecipe::new));
}
