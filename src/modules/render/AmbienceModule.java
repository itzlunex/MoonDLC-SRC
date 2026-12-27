package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2960;

@ModuleInfo(name = "Ambience", category = ModuleCategory.Cls_213, desc = "Custom world time, weather and fog")
public class AmbienceModule extends ModuleBase {
    private static AmbienceModule id_10302;
    public final Cls_575 id_3494 = new Cls_575(this, "Time");
    public final Cls_575 id_10303 = new Cls_575(this, "Weather");
    private static final int id_10304 = -739243463;
    private static final int id_10305 = 814690548;

    public AmbienceModule() {
        id_10302 = this;

        for (Cls_823 var4 : Cls_823.values()) {
            new Cls_743(this.id_3494, var4.getName());
        }

        for (Cls_425 var8 : Cls_425.values()) {
            new Cls_743(this.id_10303, var8.getName());
        }

        this.id_3494.id_1215((Cls_743)this.id_3494.id_1202().get(1));
        this.id_10303.id_1215((Cls_743)this.id_10303.id_1202().get(1));
    }

    public float Cls_452() {
        return 0.0F;
    }

    public long id_7649(long var1) {
        long var3 = 0L;

        block1: {
            if (mc.field_1687 != null) {
                if (this.id_0007()) {
                    if (this.id_3494.id_1907("Dawn")) {
                        var3 = 23041L;
                        break block1;
                    }

                    if (!this.id_3494.id_1907("Day")) {
                        if (id_10308(this.id_3494, "Noon")) {
                            var3 = 6000L;
                            break block1;
                        }

                        if (this.id_3494.id_1907("Dusk")) {
                            var3 = 12610L;
                            break block1;
                        }

                        if (!this.id_3494.id_1907("Night")) {
                            if (this.id_3494.id_1907("Mid Night")) {
                                var3 = 18000L;
                                break block1;
                            }

                            var3 = var1;
                            break block1;
                        }

                        var3 = 13000L;
                        break block1;
                    }

                    var3 = 1000L;
                    break block1;
                }
            }

            var3 = var1;
        }

        return var3;
    }

    public boolean id_10309() {
        return false;
    }

    public boolean id_8572() {
        return false;
    }

    public Cls_349 id_3897() {
        return Cls_349.Cls_121;
    }

    public class_2960 id_0194() {
        return null;
    }

    public boolean id_2529() {
        return false;
    }

    public float id_10310() {
        return 1.0F;
    }

    public boolean id_3033() {
        return false;
    }

    public boolean id_10311() {
        return false;
    }

    public Cls_683 id_1138() {
        return null;
    }

    public Cls_349 id_10312() {
        return Cls_349.Cls_121;
    }

    public static AmbienceModule id_10313() {
        return id_10302;
    }

    private static String id_0213(String var0, int var1, int var2, int var3) {
        return id_10314(var0, var1, var2, var3);
    }

    private static String id_10314(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1643332254) + var5 ^ id_10304, 16) ^ var2 + id_10305);
        }

        return new String(var4);
    }

    private static String id_7813(String var0, int var1, int var2, int var3) {
        return id_10314(var0, var1, var2, var3);
    }

    private static String Cls_358(String var0, int var1, int var2, int var3) {
        return id_10314(var0, var1, var2, var3);
    }

    public boolean id_7114() {
        return false;
    }

    private static String[] id_5134(String var0) {
        return var0.split("\u0007\u0015", -1);
    }

    private static String id_7567(String var0, int var1, int var2, int var3) {
        return id_10314(var0, var1, var2, var3);
    }

    private static boolean id_10308(Cls_575 var0, String var1) {
        return var0.id_1907(var1);
    }

    public Cls_349 id_9049() {
        return Cls_349.Cls_121;
    }

    private static String[] bngtl1wsa00(String var0) {
        return var0.split("\u0006\u0014", -1);
    }
}
