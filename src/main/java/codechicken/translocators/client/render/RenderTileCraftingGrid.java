package codechicken.translocators.client.render;

import codechicken.lib.render.CCRenderEventHandler;
import codechicken.lib.util.ClientUtils;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Transformation;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.uv.IconTransformation;
import codechicken.translocators.init.TranslocatorTextures;
import codechicken.translocators.tile.TileCraftingGrid;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class RenderTileCraftingGrid implements BlockEntityRenderer<TileCraftingGrid, RenderTileCraftingGrid.RenderState> {

    private final ItemModelResolver itemModelResolver;

    public RenderTileCraftingGrid(BlockEntityRendererProvider.Context ctx) {
        itemModelResolver = ctx.itemModelResolver();
    }

    @Override
    public RenderState createRenderState() {
        return new RenderState();
    }

    @Override
    public void extractRenderState(TileCraftingGrid tile, RenderState state, float partialTick, Vec3 camera, @Nullable ModelFeatureRenderer.CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(tile, state, partialTick, camera, breakProgress);
        state.rotation = tile.rotation;
        int posSeed = ((int) tile.getBlockPos().asLong());

        if (!tile.result.isEmpty()) {
            state.result = new ItemStackRenderState();
            itemModelResolver.updateForTopItem(state.result, tile.result, ItemDisplayContext.FIXED, tile.getLevel(), null, posSeed);
        }

        for (int i = 0; i < tile.items.length; i++) {
            var stack = tile.items[i];
            if (stack.isEmpty()) continue;

            var itemState = new ItemStackRenderState();
            itemModelResolver.updateForTopItem(itemState, stack, ItemDisplayContext.FIXED, tile.getLevel(), null, posSeed);

            state.gridItems.add(new GridItemSnapshot(itemState, i));
        }
    }

    @Override
    public void submit(RenderState state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        pose.pushPose();
        pose.translate(0, 0.001, 0);
        collector.cc$submitCCRS(pose, RenderTypes.cutoutMovingBlock(), (mat, ccrs) -> {
            ccrs.brightness = state.lightCoords;
            ccrs.overlay = OverlayTexture.NO_OVERLAY;
            CraftingGridModel.GRID_MODEL.render(ccrs, mat, new IconTransformation(TranslocatorTextures.CRAFTING_GRID));
        });
        pose.popPose();

        pose.pushPose();
        pose.translate(0.5, 0, 0.5);

        if (state.result != null) {
            pose.pushPose();
            pose.translate(0, 0.6 + 0.02 * Math.sin(ClientUtils.getRenderTime() / 10), 0);
            pose.scale(0.8F, 0.8F, 0.8F);
            float spin = (float) (ClientUtils.getRenderTime() * 9 / Math.PI);
            float bob = (float) (Math.sin(((float) CCRenderEventHandler.renderTime + spin) / 20.0F) * 0.1F + 0.1F);
            pose.translate(0, bob + 0.25, 0);
            pose.mulPose(Axis.YP.rotation(((float) CCRenderEventHandler.renderTime + spin) / 30.0F));
            state.result.submit(pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            pose.popPose();
        }

        Transformation orient = Rotation.quarterRotations[state.rotation];
        for (GridItemSnapshot item : state.gridItems) {
            int row = item.slot / 3;
            int col = item.slot % 3;

            Vector3 pos = new Vector3((col - 1) * 5 / 16D, 0.1 + 0.01 * Math.sin(item.slot * 1.7 + ClientUtils.getRenderTime() / 5), (row - 1) * 5 / 16D).apply(orient);
            pose.pushPose();
            pose.translate(pos.x, pos.y, pos.z);
            pose.scale(0.35f, 0.35f, 0.35f);
            item.state.submit(pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            pose.popPose();
        }

        pose.popPose();
    }

    public static class RenderState extends BlockEntityRenderState {

        public int rotation = 0;
        public @Nullable ItemStackRenderState result;
        public final List<GridItemSnapshot> gridItems = new ArrayList<>();
    }

    public record GridItemSnapshot(ItemStackRenderState state, int slot) {
    }
}
