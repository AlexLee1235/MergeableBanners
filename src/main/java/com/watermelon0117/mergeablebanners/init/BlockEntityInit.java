package com.watermelon0117.mergeablebanners.init;

import com.watermelon0117.mergeablebanners.MergeableBanners;
import com.watermelon0117.mergeablebanners.block.entity.MergeableBannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BlockEntityInit {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MergeableBanners.MODID);

    public static final RegistryObject<BlockEntityType<MergeableBannerBlockEntity>> MERGEABLE_BANNER = BLOCK_ENTITIES.register("mergeable_banner",
            () -> BlockEntityType.Builder.of(MergeableBannerBlockEntity::new, BlockInit.getAllMergeableBannerBlocks()).build(null));
}
