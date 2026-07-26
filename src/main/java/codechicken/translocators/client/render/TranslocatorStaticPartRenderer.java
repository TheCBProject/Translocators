package codechicken.translocators.client.render;

import codechicken.multipart.api.part.render.StaticPartRenderer;
import codechicken.translocators.client.TranslocatorModelData;
import codechicken.translocators.part.TranslocatorPart;
import net.minecraft.client.renderer.block.model.BlockModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.neoforged.neoforge.model.data.ModelData;

import java.util.List;

/**
 * Created by covers1624 on 7/26/26.
 */
public class TranslocatorStaticPartRenderer implements StaticPartRenderer<TranslocatorPart> {

    @Override
    public void collectParts(ModelData modelData, BlockAndTintGetter level, BlockPos pos, RandomSource rand, List<BlockModelPart> parts) {
        var data = modelData.get(TranslocatorModelData.TYPE);
        if (data == null) return;

        TranslocatorModel.INSTANCE.collect(data, parts);
    }
}
