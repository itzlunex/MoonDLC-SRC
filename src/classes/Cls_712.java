package us.m0vy.moondlc.m0vyguard;

import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.util.Identifier;
import net.minecraft.resource.ResourceManager;
import us.movy.moondlc.Moondlc;

public class Cls_712 implements SimpleSynchronousResourceReloadListener {
    private static final int id_4780 = 1574843066;
    private static final int id_10516 = 598986102;

    public Cls_712(Moondlc var1) {
    }

    public void reload(ResourceManager var1) {
        Cls_535.id_5300().id_5301();
        Cls_733.id_7020();
        Cls_603.id_9382();
    }

    public Identifier getFabricId() {
        return Moondlc.id("after_shader_load");
    }
}
