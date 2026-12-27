package us.m0vy.moondlc.m0vyguard;

import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.util.Identifier;
import net.minecraft.resource.ResourceManager;
import us.movy.moondlc.Moondlc;

public class ShaderReloadListener implements SimpleSynchronousResourceReloadListener {
    private static final int id_4780 = 1574843066;
    private static final int id_10516 = 598986102;

    public ShaderReloadListener(Moondlc moondlc) {
    }

    public void reload(ResourceManager resourceManager) {
        MotionBlurRenderer.getInstance().unload();
        ShaderProgramHandle.id_7020();
        ShaderHandle.id_9382();
    }

    public Identifier getFabricId() {
        return Moondlc.id("after_shader_load");
    }
}
