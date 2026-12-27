package us.m0vy.moondlc.m0vyguard;

import java.util.Comparator;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1531;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import us.movy.moondlc.Moondlc;

public class Cls_339 implements Cls_412 {
    private boolean id_6056 = false;
    private boolean id_6057 = false;
    private boolean id_6058 = false;
    private boolean id_6059 = false;
    private boolean id_6060 = false;
    private boolean Cls_713 = false;
    private boolean id_6061 = false;
    private float id_6062 = -1.0F;
    private Comparator<class_1297> id_6063 = (a, b) -> 0;

    public boolean id_4588(class_1297 var1) {
        if (!id_0617()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 == null || mc.field_1687 == null || var1 == null) {
            return false;
        }

        if (var1 instanceof class_1309 && var1 != mc.field_1724) {
            if (var1 instanceof class_1309 var2 && id_6067(var2)) {
                return false;
            } else {
                if (!this.id_6068(var1)) {
                    return false;
                }

                if (var1 instanceof class_1531) {
                    return this.id_6061;
                }

                if (!this.id_6059 && var1.method_5767()) {
                    return false;
                }

                if (var1 instanceof class_1657 var3) {
                    boolean var4 = id_6069(id_6070(id_4713()), id_6071(var3).getString());
                    if (!this.Cls_713 && var4) {
                        return false;
                    } else {
                        boolean var5 = this.id_3026(var3);
                        if (!this.id_6056 && !this.id_6060) {
                            return false;
                        } else if (this.id_6056 && this.id_6060) {
                            return true;
                        } else {
                            return this.id_6060 ? var5 : !var5;
                        }
                    }
                } else if (var1 instanceof class_1429) {
                    return this.id_6057;
                } else {
                    return var1 instanceof class_1308 ? this.id_6058 : false;
                }
            }
        } else {
            return false;
        }
    }

    public boolean id_6072() {
        return this.id_6056;
    }

    public boolean id_6073() {
        return this.id_6058;
    }

    public boolean id_4303() {
        return this.id_6059;
    }

    public boolean id_6074() {
        return this.id_6060;
    }

    public boolean id_6075() {
        return this.Cls_713;
    }

    public boolean id_6076() {
        return this.id_6061;
    }

    public float id_6077() {
        return this.id_6062;
    }

    private boolean id_3026(class_1657 var1) {
        for (class_1799 var3 : var1.method_56674()) {
            if (var3 != null && !id_6078(var3)) {
                return false;
            }
        }

        return true;
    }

    public boolean id_6079() {
        return this.id_6057;
    }

    public boolean id_6068(class_1297 var1) {
        return this.id_6077() <= 0.0F ? true : var1.method_5739(mc.field_1724) <= this.id_6077();
    }

    private static boolean id_0617() {
        return Cls_834.id_0021();
    }

    private static Cls_769 id_6070(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static String[] g621gjhe3(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_2561 id_6071(class_1657 var0) {
        return var0.method_5477();
    }

    public Comparator id_5013() {
        return this.id_6063;
    }

    private static String[] id_6081(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_6069(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static boolean id_6078(class_1799 var0) {
        return var0.method_7960();
    }

    private static Moondlc id_4713() {
        return Moondlc.getInstance();
    }

    private static boolean id_6067(class_1309 var0) {
        return var0.method_29504();
    }
}
