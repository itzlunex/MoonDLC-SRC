package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public final class ChamsLayers {
    private ChamsLayers() {}

    public static RenderLayer getChamsThroughWalls(Identifier id) {
        return RenderLayer.getEntityCutoutNoCull(id);
    }

    public static RenderLayer getChamsNormal(Identifier id) {
        return RenderLayer.getEntityCutoutNoCull(id);
    }

    public static Identifier getTexture(Object obj) {
        return null;
    }

    public static RenderLayer getDepthOnlyLayer(Identifier id, Object a) {
        return RenderLayer.getEntityCutoutNoCull(id);
    }

    public static RenderLayer getReflectionLayer(Identifier id, Object a, Object b, Object c) {
        return RenderLayer.getEntityCutoutNoCull(id);
    }
}
