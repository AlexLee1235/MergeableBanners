package com.watermelon0117.mergeablebanners.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.datafixers.util.Pair;
import com.mojang.math.Matrix3f;
import com.mojang.math.Vector3f;
import com.watermelon0117.mergeablebanners.block.MergeableBannerBlock;
import com.watermelon0117.mergeablebanners.block.MergeableWallBannerBlock;
import com.watermelon0117.mergeablebanners.block.entity.MergeableBannerBlockEntity;
import java.util.List;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class MergeableBannerRenderer implements BlockEntityRenderer<MergeableBannerBlockEntity> {
    private static final int BANNER_WIDTH = 20;
    private static final int BANNER_HEIGHT = 40;
    private static final int MAX_PATTERNS = 16;
    public static final String FLAG = "flag";
    private static final String POLE = "pole";
    private static final String BAR = "bar";
    private final ModelPart flag;
    private final ModelPart pole;
    private final ModelPart bar;

    public MergeableBannerRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart modelPart = context.bakeLayer(ModelLayers.BANNER);
        this.flag = modelPart.getChild("flag");
        this.pole = modelPart.getChild("pole");
        this.bar = modelPart.getChild("bar");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition partDefinition = meshDefinition.getRoot();
        partDefinition.addOrReplaceChild("flag", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, 0.0F, -2.0F, 20.0F, 40.0F, 1.0F), PartPose.ZERO);
        partDefinition.addOrReplaceChild("pole", CubeListBuilder.create().texOffs(44, 0).addBox(-1.0F, -30.0F, -1.0F, 2.0F, 42.0F, 2.0F), PartPose.ZERO);
        partDefinition.addOrReplaceChild("bar", CubeListBuilder.create().texOffs(0, 42).addBox(-10.0F, -32.0F, -1.0F, 20.0F, 2.0F, 2.0F), PartPose.ZERO);
        return LayerDefinition.create(meshDefinition, 64, 64);
    }

    @Override
    public void render(MergeableBannerBlockEntity banner, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        MergeData mergeData = findMergeData(banner);
        if (!mergeData.root.equals(banner.getBlockPos())) {
            return;
        }

        List<Pair<Holder<BannerPattern>, DyeColor>> list = banner.getPatterns();
        boolean itemRender = banner.getLevel() == null;
        poseStack.pushPose();
        long gameTime;
        if (itemRender) {
            gameTime = 0L;
            poseStack.translate(0.5F, 0.5F, 0.5F);
            this.pole.visible = true;
        } else {
            gameTime = banner.getLevel().getGameTime();
            BlockState blockState = banner.getBlockState();
            if (blockState.getBlock() instanceof MergeableBannerBlock) {
                poseStack.translate(0.5F, 0.5F, 0.5F);
                float degrees = -segmentToDegrees(blockState.getValue(MergeableBannerBlock.ROTATION));
                poseStack.mulPose(Vector3f.YP.rotationDegrees(degrees));
                this.pole.visible = true;
            } else {
                poseStack.translate(0.5F, -0.16666667F, 0.5F);
                float degrees = -blockState.getValue(MergeableWallBannerBlock.FACING).toYRot();
                poseStack.mulPose(Vector3f.YP.rotationDegrees(degrees));
                poseStack.translate(0.0F, -0.3125F, -0.4375F);
                this.pole.visible = false;
            }
        }

        float oldFlagX = this.flag.x;
        float oldFlagY = this.flag.y;
        float oldFlagXScale = this.flag.xScale;
        float oldFlagYScale = this.flag.yScale;
        float oldFlagZScale = this.flag.zScale;
        float oldPoleY = this.pole.y;
        float oldPoleX = this.pole.x;
        float oldPoleYScale = this.pole.yScale;
        float oldBarX = this.bar.x;
        float oldBarY = this.bar.y;
        float oldBarXScale = this.bar.xScale;
        try {
            float mergeScale = mergeData.length;
            boolean standing = banner.getBlockState().getBlock() instanceof MergeableBannerBlock;
            float offset = mergeData.localDirectionSign * (mergeData.length - 1) * 12.0F;
            this.flag.x = offset;
            this.flag.y = -32.0F;
            this.flag.xScale = 1.0F;
            this.flag.yScale = 1.0F;
            this.flag.zScale = 1.0F;
            this.bar.x = offset;
            this.bar.xScale = mergeScale;
            if (standing) {
                float heightGrowth = BANNER_HEIGHT * (mergeScale - 1.0F);
                float poleScale = (42.0F + heightGrowth) / 42.0F;
                this.flag.y = -32.0F - heightGrowth;
                this.bar.y = -heightGrowth;
                this.pole.x = offset;
                this.pole.y = 12.0F * (1.0F - poleScale);
                this.pole.yScale = poleScale;
            }

            poseStack.pushPose();
            poseStack.scale(0.6666667F, -0.6666667F, -0.6666667F);
            VertexConsumer vertexConsumer = ModelBakery.BANNER_BASE.buffer(bufferSource, RenderType::entitySolid);
            this.pole.render(poseStack, vertexConsumer, packedLight, packedOverlay);
            this.bar.render(poseStack, vertexConsumer, packedLight, packedOverlay);
            BlockPos blockPos = banner.getBlockPos();
            float wave = ((float)Math.floorMod((long)(blockPos.getX() * 7 + blockPos.getY() * 9 + blockPos.getZ() * 13) + gameTime, 100L) + partialTick) / 100.0F;
            this.flag.xRot = (-0.0125F + 0.01F * Mth.cos(((float)Math.PI * 2F) * wave)) * (float)Math.PI;
            renderScaledPatterns(poseStack, bufferSource, packedLight, packedOverlay, this.flag, ModelBakery.BANNER_BASE, true, list, mergeScale);
            poseStack.popPose();
        } finally {
            this.flag.x = oldFlagX;
            this.flag.y = oldFlagY;
            this.flag.xScale = oldFlagXScale;
            this.flag.yScale = oldFlagYScale;
            this.flag.zScale = oldFlagZScale;
            this.pole.x = oldPoleX;
            this.pole.y = oldPoleY;
            this.pole.yScale = oldPoleYScale;
            this.bar.x = oldBarX;
            this.bar.y = oldBarY;
            this.bar.xScale = oldBarXScale;
            poseStack.popPose();
        }
    }

    private static void renderScaledPatterns(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay, ModelPart modelPart, Material material, boolean banner, List<Pair<Holder<BannerPattern>, DyeColor>> patterns, float scale) {
        if (scale == 1.0F) {
            renderPatterns(poseStack, bufferSource, packedLight, packedOverlay, modelPart, material, banner, patterns);
            return;
        }

        float oldX = modelPart.x;
        float oldY = modelPart.y;
        float oldZ = modelPart.z;
        float oldXRot = modelPart.xRot;
        float oldYRot = modelPart.yRot;
        float oldZRot = modelPart.zRot;
        float oldXScale = modelPart.xScale;
        float oldYScale = modelPart.yScale;
        float oldZScale = modelPart.zScale;
        poseStack.pushPose();
        try {
            poseStack.translate(modelPart.x / 16.0F, modelPart.y / 16.0F, modelPart.z / 16.0F);
            if (modelPart.zRot != 0.0F) {
                poseStack.mulPose(Vector3f.ZP.rotation(modelPart.zRot));
            }
            if (modelPart.yRot != 0.0F) {
                poseStack.mulPose(Vector3f.YP.rotation(modelPart.yRot));
            }
            if (modelPart.xRot != 0.0F) {
                poseStack.mulPose(Vector3f.XP.rotation(modelPart.xRot));
            }

            Matrix3f stableNormal = new Matrix3f(poseStack.last().normal());
            poseStack.scale(scale, scale, 1.0F);
            poseStack.last().normal().load(stableNormal);

            modelPart.x = 0.0F;
            modelPart.y = 0.0F;
            modelPart.z = 0.0F;
            modelPart.xRot = 0.0F;
            modelPart.yRot = 0.0F;
            modelPart.zRot = 0.0F;
            modelPart.xScale = 1.0F;
            modelPart.yScale = 1.0F;
            modelPart.zScale = 1.0F;
            renderPatterns(poseStack, bufferSource, packedLight, packedOverlay, modelPart, material, banner, patterns);
        } finally {
            modelPart.x = oldX;
            modelPart.y = oldY;
            modelPart.z = oldZ;
            modelPart.xRot = oldXRot;
            modelPart.yRot = oldYRot;
            modelPart.zRot = oldZRot;
            modelPart.xScale = oldXScale;
            modelPart.yScale = oldYScale;
            modelPart.zScale = oldZScale;
            poseStack.popPose();
        }
    }

    public static void renderPatterns(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay, ModelPart modelPart, Material material, boolean banner, List<Pair<Holder<BannerPattern>, DyeColor>> patterns) {
        renderPatterns(poseStack, bufferSource, packedLight, packedOverlay, modelPart, material, banner, patterns, false);
    }

    public static void renderPatterns(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay, ModelPart modelPart, Material material, boolean banner, List<Pair<Holder<BannerPattern>, DyeColor>> patterns, boolean foil) {
        modelPart.render(poseStack, material.buffer(bufferSource, RenderType::entitySolid, foil), packedLight, packedOverlay);

        for (int i = 0; i < 17 && i < patterns.size(); ++i) {
            Pair<Holder<BannerPattern>, DyeColor> pair = patterns.get(i);
            float[] colors = pair.getSecond().getTextureDiffuseColors();
            pair.getFirst().unwrapKey().map((patternKey) -> {
                return banner ? Sheets.getBannerMaterial(patternKey) : Sheets.getShieldMaterial(patternKey);
            }).ifPresent((patternMaterial) -> {
                modelPart.render(poseStack, patternMaterial.buffer(bufferSource, RenderType::entityNoOutline), packedLight, packedOverlay, colors[0], colors[1], colors[2], 1.0F);
            });
        }
    }

    public static BlockPos findRoot(MergeableBannerBlockEntity banner) {
        return findMergeData(banner).root;
    }

    public static BlockPos find_root(MergeableBannerBlockEntity banner) {
        return findRoot(banner);
    }

    private static MergeData findMergeData(MergeableBannerBlockEntity banner) {
        Level level = banner.getLevel();
        if (level == null) {
            return MergeData.single(banner.getBlockPos());
        }

        BlockPos pos = banner.getBlockPos();
        BlockState state = banner.getBlockState();
        boolean hasX = matches(level, pos.west(), state, banner) || matches(level, pos.east(), state, banner);
        boolean hasZ = matches(level, pos.north(), state, banner) || matches(level, pos.south(), state, banner);
        if (hasX == hasZ) {
            return MergeData.single(pos);
        }

        Direction.Axis axis = hasX ? Direction.Axis.X : Direction.Axis.Z;
        LocalAxis localAxis = getLocalAxis(state);
        if (localAxis.axis != axis || !canMergeInDirection(state, localAxis)) {
            return MergeData.single(pos);
        }

        Direction negative = axis == Direction.Axis.X ? Direction.WEST : Direction.NORTH;
        Direction positive = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;
        BlockPos root = walk(level, pos, negative, state, banner);
        BlockPos end = walk(level, pos, positive, state, banner);
        int length = axis == Direction.Axis.X ? end.getX() - root.getX() + 1 : end.getZ() - root.getZ() + 1;
        if (length <= 1 || hasBranch(level, root, positive, length, axis, state, banner)) {
            return MergeData.single(pos);
        }

        return new MergeData(root, length, localAxis.sign);
    }

    private static boolean canMergeInDirection(BlockState state, LocalAxis localAxis) {
        return !(state.getBlock() instanceof MergeableBannerBlock) || localAxis.cardinal;
    }

    private static BlockPos walk(Level level, BlockPos start, Direction direction, BlockState state, MergeableBannerBlockEntity banner) {
        BlockPos cursor = start;
        BlockPos next = cursor.relative(direction);
        while (matches(level, next, state, banner)) {
            cursor = next;
            next = cursor.relative(direction);
        }

        return cursor;
    }

    private static boolean hasBranch(Level level, BlockPos root, Direction step, int length, Direction.Axis axis, BlockState state, MergeableBannerBlockEntity banner) {
        Direction first = axis == Direction.Axis.X ? Direction.NORTH : Direction.WEST;
        Direction second = axis == Direction.Axis.X ? Direction.SOUTH : Direction.EAST;
        BlockPos cursor = root;
        for (int i = 0; i < length; ++i) {
            if (matches(level, cursor.relative(first), state, banner) || matches(level, cursor.relative(second), state, banner)) {
                return true;
            }
            cursor = cursor.relative(step);
        }

        return false;
    }

    private static boolean matches(Level level, BlockPos pos, BlockState state, MergeableBannerBlockEntity banner) {
        if (!level.getBlockState(pos).equals(state)) {
            return false;
        }

        return level.getBlockEntity(pos) instanceof MergeableBannerBlockEntity other
                && other.getBaseColor() == banner.getBaseColor()
                && other.getPatterns().equals(banner.getPatterns());
    }

    private static LocalAxis getLocalAxis(BlockState state) {
        float degrees;
        if (state.getBlock() instanceof MergeableBannerBlock) {
            degrees = -segmentToDegrees(state.getValue(MergeableBannerBlock.ROTATION));
        } else {
            degrees = -state.getValue(MergeableWallBannerBlock.FACING).toYRot();
        }

        double radians = Math.toRadians(degrees);
        double x = Math.cos(radians);
        double z = -Math.sin(radians);
        boolean cardinal = Math.abs(x) > 0.999D || Math.abs(z) > 0.999D;
        if (Math.abs(x) >= Math.abs(z)) {
            return new LocalAxis(Direction.Axis.X, x >= 0.0D ? 1 : -1, cardinal);
        }

        return new LocalAxis(Direction.Axis.Z, z >= 0.0D ? 1 : -1, cardinal);
    }

    private static class MergeData {
        private final BlockPos root;
        private final int length;
        private final int localDirectionSign;

        private MergeData(BlockPos root, int length, int localDirectionSign) {
            this.root = root;
            this.length = length;
            this.localDirectionSign = localDirectionSign;
        }

        private static MergeData single(BlockPos pos) {
            return new MergeData(pos, 1, 1);
        }
    }

    private static float segmentToDegrees(int segment) {
        return (float)segment * 360.0F / 16.0F;
    }

    private static class LocalAxis {
        private final Direction.Axis axis;
        private final int sign;
        private final boolean cardinal;

        private LocalAxis(Direction.Axis axis, int sign, boolean cardinal) {
            this.axis = axis;
            this.sign = sign;
            this.cardinal = cardinal;
        }
    }
}
