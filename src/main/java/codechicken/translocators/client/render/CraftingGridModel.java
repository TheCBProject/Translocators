package codechicken.translocators.client.render;

import codechicken.lib.render.CCModel;
import codechicken.lib.vec.Vertex5;
import com.mojang.blaze3d.vertex.VertexFormat;

/**
 * Created by covers1624 on 12/21/26.
 */
public class CraftingGridModel {

    public static final CCModel GRID_MODEL;

    static {
        GRID_MODEL = CCModel.newModel(VertexFormat.Mode.QUADS, 4);
        GRID_MODEL.verts[0] = new Vertex5(1, 0, 0, 0, 0);
        GRID_MODEL.verts[1] = new Vertex5(0, 0, 0, 0, 1);
        GRID_MODEL.verts[2] = new Vertex5(0, 0, 1, 1, 1);
        GRID_MODEL.verts[3] = new Vertex5(1, 0, 1, 1, 0);
        GRID_MODEL.computeNormals();
    }
}
