package codechicken.translocators.client.render;

import codechicken.lib.model.DynamicallyBakedModel;
import codechicken.lib.render.CCModel;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.model.OBJParser;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.uv.IconTransformation;
import codechicken.translocators.client.TranslocatorModelData;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.resources.model.SimpleModelWrapper;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.jspecify.annotations.Nullable;

import java.util.List;

import static codechicken.translocators.Translocators.MOD_ID;
import static codechicken.translocators.init.TranslocatorTextures.TEXTURES;
import static java.util.Objects.requireNonNull;

/**
 * Created by covers1624 on 7/26/26.
 */
public class TranslocatorModel extends DynamicallyBakedModel<TranslocatorModelData> {

    public static final TranslocatorModel INSTANCE = new TranslocatorModel();

    private final CCModel[] plates = new CCModel[6];
    private @Nullable CCModel insert;

    public TranslocatorModel() {
        super(Identifier.fromNamespaceAndPath(MOD_ID, "models/model.obj"));
    }

    public CCModel getPlate(int side) {
        return requireNonNull(plates[side], "Models have not been loaded.");
    }

    public CCModel getInsert() {
        return requireNonNull(insert, "Models have not been loaded.");
    }

    @Override
    protected void reload(ResourceManager resourceManager) {
        var models = new OBJParser(resourceManager, identifier)
                .ignoreMtl()
                .quads()
                .swapYZ()
                .parse();
        plates[0] = requireNonNull(models.get("Plate"), "Model did not have a 'Plate' object.");
        insert = requireNonNull(models.get("Insert"), "Model did not have a 'Insert' object.");
        CCModel.generateSidedModels(plates, 0, Vector3.ZERO);
    }

    @Override
    protected List<BlockStateModelPart> bake(TranslocatorModelData state) {
        var ccrs = CCRenderState.instance();
        ccrs.reset();
        var builder = ccrs.bindBaking();
        plates[state.side()].render(
                ccrs,
                Vector3.CENTER.translation(),
                new IconTransformation(TEXTURES[state.type()][state.iconIndex()])
        );
        var quads = new QuadCollection.Builder();
        builder.getAsUnculled(quads);
        return List.of(new SimpleModelWrapper(
                quads.build(),
                true,
                new Material.Baked(TEXTURES[state.type()][state.iconIndex()], false)
        ));
    }
}
