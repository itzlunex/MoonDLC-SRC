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
        id_10517(id_10518());
        Cls_733.id_7020();
        id_0050();
    }

    private static String id_9235(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1602553082 ^ var2 ^ var5 * 190426957 ^ id_4780, 20) ^ id_10516);
        }

        return new String(var4);
    }

    private static String id_10350(String var0, int var1, int var2, int var3) {
        return id_9235(var0, var1, var2, var3);
    }

    public Identifier getFabricId() {
        return id_4026("after_shader_load");
    }

    private static void id_0050() {
        Cls_603.id_9382();
    }

    private static Identifier id_4026(String var0) {
        return Moondlc.id(var0);
    }

    private static String[] vb2pi0397fqs(String var0) {
        return var0.split("\u0003\u0018", -1);
    }

    private static void id_10517(Cls_535 var0) {
        var0.id_5301();
    }

    private static Cls_535 id_10518() {
        return Cls_535.id_5300();
    }
}
