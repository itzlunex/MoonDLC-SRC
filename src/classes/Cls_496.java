package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;
import us.movy.moondlc.Moondlc;

public class Cls_496 implements Cls_412 {
    private static final Cls_740 id_3586 = new Cls_740(500L, Cls_546.id_8789);
    private static boolean id_0172;
    private static boolean id_6811;
    private static boolean id_8383;
    private final Cls_255<Cls_757> id_8384 = Cls_496::id_8385;
    private final Cls_255<Cls_166> Cls_510 = Cls_496::id_7834;
    private static final int Cls_152 = -328780068;
    private static final int id_8386 = -1578209006;

    public Cls_496() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    private static void id_7834(Cls_166 var0) {
        if (id_3586.id_0228() == 1.0 && !id_0172) {
            id_0172 = true;
        }

        id_3586.id_0255(id_0172 ? 0.0F : 1.0F);
        if (id_3586.id_0228() != 0.0F || !id_0172) {
            float var1 = 200.0F;
            float var2 = (mc.getWindow().getScaledWidth() - var1) / 2.0F;
            float var3 = (mc.getWindow().getScaledHeight() - var1) / 2.0F;
            Identifier var4 = Moondlc.id("icons/poshalko.png");
            var0.id_3160().drawTexture(var4, var2, var3, var1, var1, Cls_312.id_1988.id_0249(255.0F * id_3586.id_0228()));
        }
    }

    private static String[] og5uhgx9k(String var0) {
        return var0.split("\u0007\u0014", -1);
    }

    private static String id_8387(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -799742445 ^ var2 ^ var5 * -7831087 ^ Cls_152, 16) ^ id_8386);
        }

        return new String(var4);
    }

    private static void id_8385(Cls_757 var0) {
        int var1 = var0.id_2836();
        int var2 = var0.id_2835();
        if (var1 == (90)) {
            id_6811 = var2 != 0;
        } else if (var1 == (86)) {
            id_8383 = var2 != 0;
        }

        if (id_6811 && id_8383) {
            id_0172 = false;
            id_3586.id_0255(1.0F);
        }
    }
}
