package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_9449;
import us.movy.moondlc.Moondlc;

public class Cls_599 implements Cls_412 {
    private final Cls_255<Cls_729> id_9360 = Cls_599::id_8553;
    private static final int id_7933 = 400588825;
    private static final int id_9361 = 379480554;
    private static final int f6plu5d0m7 = 1883644158;
    private static final int ll9xue3dz9 = 1676816136;

    public Cls_599() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }



    private static void id_8553(Cls_729 var0) {
        int var5 = 1301928035;
        var5 = Integer.rotateLeft(var5 * 2100488595, 28) ^ -1404451187;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 27);
        int var6 = var5 ^ 594530018;
        if ((var6 ^ var5) != 594530018) {
            int var10000 = (1861621377 ^ var5) - -856697124;
        }

        if (var0.id_2280() instanceof class_9449 var1) {
            if (mc.field_1724 == null) {
                return;
            }

            String var7 = var1.comp_2532();
            if (var7.startsWith("ah me")) {
                mc.field_1724.field_3944.method_45729("/ah " + mc.field_1724.method_5477().getString());
                var0.id_4322();
            }

            if (var7.startsWith("ah sell ")) {
                String var3 = var7.replaceFirst("ah sell ", "");
                String var4 = Cls_478.id_8253(var3);
                mc.field_1724.field_3944.method_45729("/ah sell " + Math.round(Float.parseFloat(var4)));
                var0.id_4322();
            }
        }
    }

    private static String[] w5l1vvz4hg47(String var0) {
        return var0.split("\u0002\u001a", -1);
    }

    private static CallSite u4zw5c24o(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ f6plu5d0m7 ^ var1.hashCode() ^ var5 + ll9xue3dz9 + var8 * -1166397167) + f6plu5d0m7) ^ ll9xue3dz9
                );
            }

            String[] var9 = w5l1vvz4hg47(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static String id_9362(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -26224219;
            var6 = Integer.rotateLeft(var6 * -1370120095, 12) ^ -1814327763;
            int var7 = var6 ^ 1707712441;
            if ((var7 ^ var6) != 1707712441) {
                int var10000 = (-1683601892 ^ var6) + 1761162340;
            }

            if ((493 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 2032695137 ^ var2 - var5) + id_9361, 27) ^ id_7933 + var5 * 1446396211);
        }

        return new String(var4);
    }
}
