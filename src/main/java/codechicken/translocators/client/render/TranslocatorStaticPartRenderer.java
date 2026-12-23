package codechicken.translocators.client.render;

import codechicken.multipart.api.part.render.StaticPartRenderer;
import codechicken.translocators.client.TranslocatorModelData;
import codechicken.translocators.part.TranslocatorPart;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.neoforged.neoforge.model.data.ModelData;

import java.util.List;

/**
 * Created by covers1624 on 7/26/26.
 */
public class TranslocatorStaticPartRenderer implements StaticPartRenderer<TranslocatorPart> {

    @Override
    public void collectParts(ModelData modelData, BlockAndTintGetter level, BlockPos pos, RandomSource rand, List<BlockStateModelPart> parts) {
        var data = modelData.get(TranslocatorModelData.TYPE);
        if (data == null) return;

        TranslocatorModel.INSTANCE.collect(data, parts);
    }

    @Override
    public int materialFlags(ModelData modelData, BlockAndTintGetter level, BlockPos pos) {
        var data = modelData.get(TranslocatorModelData.TYPE);
        if (data == null) return 0;

        return TranslocatorModel.INSTANCE.materialFlags(data);
    }
}
