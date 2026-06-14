package com.watermelon0117.mergeablebanners.init;

import com.watermelon0117.mergeablebanners.MergeableBanners;
import com.watermelon0117.mergeablebanners.block.MergeableBannerBlock;
import com.watermelon0117.mergeablebanners.block.MergeableWallBannerBlock;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;



public class BlockInit {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS,MergeableBanners.MODID);
    public static final DeferredRegister<Item> BLOCK_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MergeableBanners.MODID);

    private static final Map<DyeColor, RegistryObject<Block>> STANDING_BANNERS = new EnumMap<>(DyeColor.class);
    private static final Map<DyeColor, RegistryObject<Block>> WALL_BANNERS = new EnumMap<>(DyeColor.class);
    private static final Map<DyeColor, RegistryObject<Item>> BANNER_ITEMS = new EnumMap<>(DyeColor.class);

    public static final RegistryObject<Block> WHITE_MERGEABLE_BANNER = registerStanding("white", DyeColor.WHITE);
    public static final RegistryObject<Block> ORANGE_MERGEABLE_BANNER = registerStanding("orange", DyeColor.ORANGE);
    public static final RegistryObject<Block> MAGENTA_MERGEABLE_BANNER = registerStanding("magenta", DyeColor.MAGENTA);
    public static final RegistryObject<Block> LIGHT_BLUE_MERGEABLE_BANNER = registerStanding("light_blue", DyeColor.LIGHT_BLUE);
    public static final RegistryObject<Block> YELLOW_MERGEABLE_BANNER = registerStanding("yellow", DyeColor.YELLOW);
    public static final RegistryObject<Block> LIME_MERGEABLE_BANNER = registerStanding("lime", DyeColor.LIME);
    public static final RegistryObject<Block> PINK_MERGEABLE_BANNER = registerStanding("pink", DyeColor.PINK);
    public static final RegistryObject<Block> GRAY_MERGEABLE_BANNER = registerStanding("gray", DyeColor.GRAY);
    public static final RegistryObject<Block> LIGHT_GRAY_MERGEABLE_BANNER = registerStanding("light_gray", DyeColor.LIGHT_GRAY);
    public static final RegistryObject<Block> CYAN_MERGEABLE_BANNER = registerStanding("cyan", DyeColor.CYAN);
    public static final RegistryObject<Block> PURPLE_MERGEABLE_BANNER = registerStanding("purple", DyeColor.PURPLE);
    public static final RegistryObject<Block> BLUE_MERGEABLE_BANNER = registerStanding("blue", DyeColor.BLUE);
    public static final RegistryObject<Block> BROWN_MERGEABLE_BANNER = registerStanding("brown", DyeColor.BROWN);
    public static final RegistryObject<Block> GREEN_MERGEABLE_BANNER = registerStanding("green", DyeColor.GREEN);
    public static final RegistryObject<Block> RED_MERGEABLE_BANNER = registerStanding("red", DyeColor.RED);
    public static final RegistryObject<Block> BLACK_MERGEABLE_BANNER = registerStanding("black", DyeColor.BLACK);

    public static final RegistryObject<Block> WHITE_MERGEABLE_WALL_BANNER = registerWall("white", DyeColor.WHITE, WHITE_MERGEABLE_BANNER);
    public static final RegistryObject<Block> ORANGE_MERGEABLE_WALL_BANNER = registerWall("orange", DyeColor.ORANGE, ORANGE_MERGEABLE_BANNER);
    public static final RegistryObject<Block> MAGENTA_MERGEABLE_WALL_BANNER = registerWall("magenta", DyeColor.MAGENTA, MAGENTA_MERGEABLE_BANNER);
    public static final RegistryObject<Block> LIGHT_BLUE_MERGEABLE_WALL_BANNER = registerWall("light_blue", DyeColor.LIGHT_BLUE, LIGHT_BLUE_MERGEABLE_BANNER);
    public static final RegistryObject<Block> YELLOW_MERGEABLE_WALL_BANNER = registerWall("yellow", DyeColor.YELLOW, YELLOW_MERGEABLE_BANNER);
    public static final RegistryObject<Block> LIME_MERGEABLE_WALL_BANNER = registerWall("lime", DyeColor.LIME, LIME_MERGEABLE_BANNER);
    public static final RegistryObject<Block> PINK_MERGEABLE_WALL_BANNER = registerWall("pink", DyeColor.PINK, PINK_MERGEABLE_BANNER);
    public static final RegistryObject<Block> GRAY_MERGEABLE_WALL_BANNER = registerWall("gray", DyeColor.GRAY, GRAY_MERGEABLE_BANNER);
    public static final RegistryObject<Block> LIGHT_GRAY_MERGEABLE_WALL_BANNER = registerWall("light_gray", DyeColor.LIGHT_GRAY, LIGHT_GRAY_MERGEABLE_BANNER);
    public static final RegistryObject<Block> CYAN_MERGEABLE_WALL_BANNER = registerWall("cyan", DyeColor.CYAN, CYAN_MERGEABLE_BANNER);
    public static final RegistryObject<Block> PURPLE_MERGEABLE_WALL_BANNER = registerWall("purple", DyeColor.PURPLE, PURPLE_MERGEABLE_BANNER);
    public static final RegistryObject<Block> BLUE_MERGEABLE_WALL_BANNER = registerWall("blue", DyeColor.BLUE, BLUE_MERGEABLE_BANNER);
    public static final RegistryObject<Block> BROWN_MERGEABLE_WALL_BANNER = registerWall("brown", DyeColor.BROWN, BROWN_MERGEABLE_BANNER);
    public static final RegistryObject<Block> GREEN_MERGEABLE_WALL_BANNER = registerWall("green", DyeColor.GREEN, GREEN_MERGEABLE_BANNER);
    public static final RegistryObject<Block> RED_MERGEABLE_WALL_BANNER = registerWall("red", DyeColor.RED, RED_MERGEABLE_BANNER);
    public static final RegistryObject<Block> BLACK_MERGEABLE_WALL_BANNER = registerWall("black", DyeColor.BLACK, BLACK_MERGEABLE_BANNER);

    public static final RegistryObject<Item> WHITE_MERGEABLE_BANNER_ITEM = registerBannerItem("white", DyeColor.WHITE, WHITE_MERGEABLE_BANNER, WHITE_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> ORANGE_MERGEABLE_BANNER_ITEM = registerBannerItem("orange", DyeColor.ORANGE, ORANGE_MERGEABLE_BANNER, ORANGE_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> MAGENTA_MERGEABLE_BANNER_ITEM = registerBannerItem("magenta", DyeColor.MAGENTA, MAGENTA_MERGEABLE_BANNER, MAGENTA_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> LIGHT_BLUE_MERGEABLE_BANNER_ITEM = registerBannerItem("light_blue", DyeColor.LIGHT_BLUE, LIGHT_BLUE_MERGEABLE_BANNER, LIGHT_BLUE_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> YELLOW_MERGEABLE_BANNER_ITEM = registerBannerItem("yellow", DyeColor.YELLOW, YELLOW_MERGEABLE_BANNER, YELLOW_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> LIME_MERGEABLE_BANNER_ITEM = registerBannerItem("lime", DyeColor.LIME, LIME_MERGEABLE_BANNER, LIME_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> PINK_MERGEABLE_BANNER_ITEM = registerBannerItem("pink", DyeColor.PINK, PINK_MERGEABLE_BANNER, PINK_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> GRAY_MERGEABLE_BANNER_ITEM = registerBannerItem("gray", DyeColor.GRAY, GRAY_MERGEABLE_BANNER, GRAY_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> LIGHT_GRAY_MERGEABLE_BANNER_ITEM = registerBannerItem("light_gray", DyeColor.LIGHT_GRAY, LIGHT_GRAY_MERGEABLE_BANNER, LIGHT_GRAY_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> CYAN_MERGEABLE_BANNER_ITEM = registerBannerItem("cyan", DyeColor.CYAN, CYAN_MERGEABLE_BANNER, CYAN_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> PURPLE_MERGEABLE_BANNER_ITEM = registerBannerItem("purple", DyeColor.PURPLE, PURPLE_MERGEABLE_BANNER, PURPLE_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> BLUE_MERGEABLE_BANNER_ITEM = registerBannerItem("blue", DyeColor.BLUE, BLUE_MERGEABLE_BANNER, BLUE_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> BROWN_MERGEABLE_BANNER_ITEM = registerBannerItem("brown", DyeColor.BROWN, BROWN_MERGEABLE_BANNER, BROWN_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> GREEN_MERGEABLE_BANNER_ITEM = registerBannerItem("green", DyeColor.GREEN, GREEN_MERGEABLE_BANNER, GREEN_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> RED_MERGEABLE_BANNER_ITEM = registerBannerItem("red", DyeColor.RED, RED_MERGEABLE_BANNER, RED_MERGEABLE_WALL_BANNER);
    public static final RegistryObject<Item> BLACK_MERGEABLE_BANNER_ITEM = registerBannerItem("black", DyeColor.BLACK, BLACK_MERGEABLE_BANNER, BLACK_MERGEABLE_WALL_BANNER);

    public static RegistryObject<Block> getStandingBanner(DyeColor color) {
        return STANDING_BANNERS.get(color);
    }

    public static Collection<RegistryObject<Item>> getBannerItems() {
        return List.copyOf(BANNER_ITEMS.values());
    }

    public static Block[] getAllMergeableBannerBlocks() {
        return Stream.concat(STANDING_BANNERS.values().stream(), WALL_BANNERS.values().stream())
                .map(RegistryObject::get)
                .toArray(Block[]::new);
    }

    private static RegistryObject<Block> registerStanding(String colorName, DyeColor color) {
        RegistryObject<Block> block = BLOCKS.register(colorName + "_mergeable_banner",
                () -> new MergeableBannerBlock(color, bannerProperties()));
        STANDING_BANNERS.put(color, block);
        return block;
    }

    private static RegistryObject<Block> registerWall(String colorName, DyeColor color, Supplier<? extends Block> standingBlock) {
        RegistryObject<Block> block = BLOCKS.register(colorName + "_mergeable_wall_banner",
                () -> new MergeableWallBannerBlock(color, wallBannerProperties(standingBlock)));
        WALL_BANNERS.put(color, block);
        return block;
    }

    private static RegistryObject<Item> registerBannerItem(String colorName, DyeColor color, Supplier<? extends Block> standingBlock, Supplier<? extends Block> wallBlock) {
        RegistryObject<Item> item = BLOCK_ITEMS.register(colorName + "_mergeable_banner",
                () -> new BannerItem(standingBlock.get(), wallBlock.get(), new Item.Properties().tab(MergeableBanners.TAB).stacksTo(16)));
        BANNER_ITEMS.put(color, item);
        return item;
    }

    private static BlockBehaviour.Properties bannerProperties() {
        return BlockBehaviour.Properties.copy(Blocks.WHITE_BANNER);
    }

    private static BlockBehaviour.Properties wallBannerProperties(Supplier<? extends Block> standingBlock) {
        return BlockBehaviour.Properties.copy(Blocks.WHITE_WALL_BANNER).lootFrom(standingBlock);
    }
}
