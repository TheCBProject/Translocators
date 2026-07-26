package codechicken.translocators.client.render;

import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.ExtentsContainer;
import codechicken.lib.vec.Matrix4;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.uv.IconTransformation;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Vector3fc;

import java.util.function.Consumer;

import static codechicken.lib.vec.Rotation.sideRotations;
import static codechicken.translocators.init.TranslocatorTextures.TEXTURES;

/**
 * Created by covers1624 on 18/11/2017.
 */
public final class RenderTranslocatorItem implements NoDataSpecialModelRenderer {

    private final int type;
    private final ExtentsContainer itemExtents = new ExtentsContainer();

    public RenderTranslocatorItem(int type) {
        this.type = type;
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        itemExtents.visitExtents(output, RenderTranslocatorItem::buildExtents);
    }

    public static void buildExtents(VertexConsumer cons) {
        var ccrs = CCRenderState.instance();
        ccrs.reset();
        ccrs.bind(cons, DefaultVertexFormat.POSITION);
        render(ccrs, ItemDisplayContext.NONE, new Matrix4(), 0, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
    }

    @Override
    public void submit(ItemDisplayContext ctx, PoseStack pStack, SubmitNodeCollector collector, int packedLight, int packedOverlay, boolean hasFoil, int outlineColor) {
        collector.cc$submitCCRS(pStack, Sheets.cutoutBlockSheet(), (mat, ccrs) -> render(ccrs, ctx, mat, type, packedLight, packedOverlay));
    }

    private static void render(CCRenderState ccrs, ItemDisplayContext ctx, Matrix4 mat, int type, int packedLight, int packedOverlay) {
        ccrs.brightness = packedLight;
        ccrs.overlay = packedOverlay;

        IconTransformation i_trans = new IconTransformation(TEXTURES[type][0]);
        mat.translate(Vector3.CENTER);
        mat.translate(0, 0, 0.5);
        if (ctx == ItemDisplayContext.GROUND) {
            mat.translate(0, 0.5, 0);
        }
        TranslocatorModel.INSTANCE.getPlate(2).render(ccrs, mat, i_trans);

        mat.apply(sideRotations[2]);
        mat.translate(new Vector3(0, -0.5, 0));
        mat.scale(new Vector3(1, 1D * 2 / 3 + 1 / 3D, 1));
        TranslocatorModel.INSTANCE.getInsert().render(ccrs, mat, i_trans);
    }

    public record Unbaked(int translocatorType) implements SpecialModelRenderer.Unbaked {

        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
                        Codec.INT.fieldOf("translocatorType").forGetter(Unbaked::translocatorType)
                ).apply(builder, Unbaked::new)
        );

        @Override
        public SpecialModelRenderer<?> bake(BakingContext context) {
            return new RenderTranslocatorItem(translocatorType);
        }

        @Override
        public MapCodec<? extends SpecialModelRenderer.Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
