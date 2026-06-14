package com.watermelon0117.mergeablebanners.init;

import com.watermelon0117.mergeablebanners.MergeableBanners;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CreativeModeTabInit {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MergeableBanners.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = CREATIVE_MODE_TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + MergeableBanners.MODID))
                    .icon(() -> BlockInit.WHITE_MERGEABLE_BANNER_ITEM.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        BlockInit.getBannerItems().forEach((item) -> output.accept(item.get()));
                    })
                    .build());
}
