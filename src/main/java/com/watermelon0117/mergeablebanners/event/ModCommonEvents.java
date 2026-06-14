package com.watermelon0117.mergeablebanners.event;

import com.watermelon0117.mergeablebanners.MergeableBanners;
import com.watermelon0117.mergeablebanners.init.BlockInit;
import com.watermelon0117.mergeablebanners.init.EntityInit;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.ModLifecycleEvent;

@Mod.EventBusSubscriber(modid = MergeableBanners.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModCommonEvents {

}
