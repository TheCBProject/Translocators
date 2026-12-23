package codechicken.translocators.client.render;

import codechicken.lib.raytracer.VoxelShapeBlockHitResult;
import codechicken.multipart.api.part.render.OutlinePartRenderer;
import codechicken.multipart.util.PartRayTraceResult;
import codechicken.translocators.part.TranslocatorPart;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.neoforge.client.CustomBlockOutlineRenderer;

import java.util.List;
import java.util.function.Consumer;

/**
 * Created by covers1624 on 7/26/26.
 */
public class TranslocatorPartOutlineRenderer implements OutlinePartRenderer<TranslocatorPart> {

    @Override
    public boolean extractPartOutline(TranslocatorPart part, PartRayTraceResult hit, LevelRenderer levelRenderer, LevelRenderState levelRenderState, Camera camera, CollisionContext collisionCtx, boolean isInTranslucentPass, boolean isHighContrast, Consumer<CustomBlockOutlineRenderer> cons) {
        if (!(hit.hit instanceof VoxelShapeBlockHitResult voxHit)) return false;
        if (voxHit.subHit != TranslocatorPart.HIT_INSERT) return false;

        levelRenderState.blockOutlineRenderState = new BlockOutlineRenderState(
                part.pos(),
                isInTranslucentPass,
                isHighContrast,
                voxHit.shape,
                List.of()
        );
        return true;
    }
}
