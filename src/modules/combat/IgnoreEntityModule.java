package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

@ModuleInfo(name = "Ignore Entity", category = ModuleCategory.id_2772, desc = "Ignore player hitboxes when placing or tracing through them")
public class IgnoreEntityModule extends ModuleBase {
    private static IgnoreEntityModule id_10003;
    private static final int ukdj8seoq = -1213646764;
    private static final int hsug4ic = -1958077474;



    public boolean id_1440(class_1297 var1) {
        return this.id_0007() && var1 != null && this.id_10004();
    }

    private static CallSite gi6k2jjf0tm1c3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ukdj8seoq ^ var1.hashCode() ^ var5 + hsug4ic + var8 * -1956708637) + ukdj8seoq) ^ hsug4ic
                );
            }

            String[] var9 = z8mz4skz(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public boolean id_10005(class_1297 var1) {
        int var2 = -896467845;
        var2 = Integer.rotateLeft(var2 * 518880071, 7) ^ -252322686;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 23);
        int var3 = var2 ^ 257617990;
        if ((var3 ^ var2) != 257617990) {
            int var10000 = (-976614339 ^ var2) + -2138245837;
        }

        return id_10006(this, var1);
    }

    private boolean id_10004() {
        return mc.field_1724 != null && mc.field_1687 != null && mc.field_1690 != null && mc.field_1690.field_1904.method_1434()
            ? this.id_10007(mc.field_1724.method_6047()) || this.id_10007(mc.field_1724.method_6079())
            : false;
    }

    private boolean id_10007(class_1799 var1) {
        return var1 != null
            && !var1.method_7960()
            && (
                var1.method_7909() instanceof class_1747
                    || var1.method_31574(class_1802.field_8301)
                    || var1.method_31574(class_1802.field_8705)
                    || var1.method_31574(class_1802.field_8187)
            );
    }

    private static String[] z8mz4skz(String var0) {
        return var0.split("\u0007\u0010", -1);
    }

    private static boolean id_10006(IgnoreEntityModule var0, class_1297 var1) {
        int var2 = Cls_559.id_5380(-937742002);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1680236451;
        if ((var3 ^ var2) != 1680236451) {
            int var10000 = Integer.rotateLeft(-1405260051 ^ var2, 8) - -540144146;
            var10000 = (int)(7966798266095692623L ^ var2 ^ 8993832604318396622L);
        }

        return var0.id_1440(var1);
    }

    public static IgnoreEntityModule id_10008() {
        int var0 = 1436945660;
        var0 = Integer.rotateLeft(var0 * -1150248477, 18) ^ 1104168873;
        int var1 = var0 ^ -859812783;
        if ((var1 ^ var0) != -859812783) {
            int var10000 = (-1721352019 ^ var0) + 1945075963;
        }

        return id_10003;
    }
}
