package com.watermelon0117.mergeablebanners.recipe;

import com.watermelon0117.mergeablebanners.block.MergeableBannerBlock;
import com.watermelon0117.mergeablebanners.init.BlockEntityInit;
import com.watermelon0117.mergeablebanners.init.BlockInit;
import com.watermelon0117.mergeablebanners.init.RecipeInit;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BannerBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class MergeableBannerConversionRecipe extends CustomRecipe {
    public MergeableBannerConversionRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        ItemStack banner = ItemStack.EMPTY;
        for (int i = 0; i < container.getContainerSize(); ++i) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }

            if (!banner.isEmpty() || !isConvertibleBanner(stack)) {
                return false;
            }

            banner = stack;
        }

        return !banner.isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        for (int i = 0; i < container.getContainerSize(); ++i) {
            ItemStack stack = container.getItem(i);
            if (isConvertibleBanner(stack)) {
                return convert(stack);
            }
        }

        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 1;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeInit.MERGEABLE_BANNER_CONVERSION.get();
    }

    private static boolean isConvertibleBanner(ItemStack stack) {
        return getTargetItem(stack) != null;
    }

    private static ItemStack convert(ItemStack source) {
        Item targetItem = getTargetItem(source);
        if (targetItem == null) {
            return ItemStack.EMPTY;
        }

        ItemStack result = new ItemStack(targetItem);
        if (source.hasTag()) {
            result.setTag(source.getTag().copy());
        }

        CompoundTag blockEntityData = BlockItem.getBlockEntityData(result);
        if (blockEntityData != null) {
            BlockEntityType<?> targetBlockEntity = isMergeableBannerItem(result) ? BlockEntityInit.MERGEABLE_BANNER.get() : BlockEntityType.BANNER;
            BlockItem.setBlockEntityData(result, targetBlockEntity, blockEntityData.copy());
        }

        return result;
    }

    private static Item getTargetItem(ItemStack stack) {
        if (!(stack.getItem() instanceof BannerItem bannerItem) || !(stack.getItem() instanceof BlockItem blockItem)) {
            return null;
        }

        Block block = blockItem.getBlock();
        DyeColor color = bannerItem.getColor();
        if (block instanceof MergeableBannerBlock) {
            return BannerBlock.byColor(color).asItem();
        }

        if (block instanceof BannerBlock) {
            return BlockInit.getStandingBanner(color).get().asItem();
        }

        return null;
    }

    private static boolean isMergeableBannerItem(ItemStack stack) {
        return stack.getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof MergeableBannerBlock;
    }
}
