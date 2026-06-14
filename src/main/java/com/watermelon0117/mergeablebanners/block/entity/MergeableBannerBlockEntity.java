package com.watermelon0117.mergeablebanners.block.entity;

import com.mojang.datafixers.util.Pair;
import com.watermelon0117.mergeablebanners.MergeableBanners;
import com.watermelon0117.mergeablebanners.init.BlockEntityInit;
import com.watermelon0117.mergeablebanners.init.BlockInit;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Nameable;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.AbstractBannerBlock;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class MergeableBannerBlockEntity extends BlockEntity implements Nameable {
    @Nullable
    private Component name;
    private DyeColor baseColor;
    @Nullable
    private ListTag itemPatterns;
    @Nullable
    private List<Pair<Holder<BannerPattern>, DyeColor>> patterns;

    public MergeableBannerBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityInit.MERGEABLE_BANNER.get(), pos, state);
        this.baseColor = ((AbstractBannerBlock)state.getBlock()).getColor();
    }

    public MergeableBannerBlockEntity(BlockPos pos, BlockState state, DyeColor baseColor) {
        this(pos, state);
        this.baseColor = baseColor;
    }

    public void fromItem(ItemStack stack, DyeColor baseColor) {
        this.baseColor = baseColor;
        this.fromItem(stack);
    }

    public void fromItem(ItemStack stack) {
        this.itemPatterns = BannerBlockEntity.getItemPatterns(stack);
        this.patterns = null;
        this.name = stack.hasCustomHoverName() ? stack.getHoverName() : null;
    }

    @Override
    public Component getName() {
        return this.name != null ? this.name : Component.translatable("block." + MergeableBanners.MODID + "." + this.baseColor.getName() + "_mergeable_banner");
    }

    @Nullable
    @Override
    public Component getCustomName() {
        return this.name;
    }

    public void setCustomName(Component name) {
        this.name = name;
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        if (this.itemPatterns != null) {
            tag.put(BannerBlockEntity.TAG_PATTERNS, this.itemPatterns);
        }

        if (this.name != null) {
            tag.putString("CustomName", Component.Serializer.toJson(this.name));
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains("CustomName", CompoundTag.TAG_STRING)) {
            this.name = Component.Serializer.fromJson(tag.getString("CustomName"));
        }

        this.itemPatterns = tag.getList(BannerBlockEntity.TAG_PATTERNS, CompoundTag.TAG_COMPOUND);
        this.patterns = null;
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return this.saveWithoutMetadata();
    }

    public List<Pair<Holder<BannerPattern>, DyeColor>> getPatterns() {
        if (this.patterns == null) {
            this.patterns = BannerBlockEntity.createPatterns(this.baseColor, this.itemPatterns);
        }

        return this.patterns;
    }

    public ItemStack getItem() {
        ItemStack itemStack = new ItemStack(BlockInit.getStandingBanner(this.baseColor).get());
        if (this.itemPatterns != null && !this.itemPatterns.isEmpty()) {
            CompoundTag tag = new CompoundTag();
            tag.put(BannerBlockEntity.TAG_PATTERNS, this.itemPatterns.copy());
            BlockItem.setBlockEntityData(itemStack, this.getType(), tag);
        }

        if (this.name != null) {
            itemStack.setHoverName(this.name);
        }

        return itemStack;
    }

    public DyeColor getBaseColor() {
        return this.baseColor;
    }
}
