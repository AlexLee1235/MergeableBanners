package com.watermelon0117.mergeablebanners;

import com.watermelon0117.mergeablebanners.init.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;


@Mod(MergeableBanners.MODID)
public class MergeableBanners {
    public static final String MODID="mergeablebanners";

    public MergeableBanners(FMLJavaModLoadingContext context){
	IEventBus bus = context.getModEventBus();

        BlockInit.BLOCKS.register(bus);
        BlockInit.BLOCK_ITEMS.register(bus);
        ItemInit.ITEMS.register(bus);
        EntityInit.ENTITIES.register(bus);
        BlockEntityInit.BLOCK_ENTITIES.register(bus);
        RecipeInit.RECIPE_SERIALIZERS.register(bus);
        FluidInit.FLUID_TYPES.register(bus);
        FluidInit.FLUIDS.register(bus);
        CreativeModeTabInit.CREATIVE_MODE_TABS.register(bus);
    }
}
