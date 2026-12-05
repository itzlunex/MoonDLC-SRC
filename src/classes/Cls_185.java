package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_5944;

public class Cls_185 extends Cls_733 {
    private static final int y0kwyw3ep = 2124369369;
    private static final int lxvs2jdy9 = 2036980760;

    public Cls_185(class_2960 var1, class_293 var2) {
        super(var1, var2);
    }



    @Override
    public void Cls_756(class_5944 var1) {
        try {
            int var2 = 2128913072;
            var2 = Integer.rotateLeft(var2 * -602424525, 13) ^ -867835537;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 17);
            var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
            int var3 = var2 ^ 344888139;
            if ((var3 ^ var2) != 344888139) {
                int var10000 = (1785344507 ^ var2) + 1852279746;
            }

            if ((308 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (id_3566()) {
            throw null;
        }

        if (ChamsModule.id_3561 != null) {
            ChamsModule.id_3561.id_2120(var1, Color.WHITE, 0.0F);
        }
    }

    private static String[] ss05kin06oo(String var0) {
        return var0.split("\b\u0012", -1);
    }

    private static boolean id_3566() {
        int var0 = 1118326330;
        var0 = Integer.rotateLeft(var0 * -1863300703, 14) ^ -510900738;
        int var1 = var0 ^ -515919962;
        if ((var1 ^ var0) != -515919962) {
            int var10000 = (-1550327396 ^ var0) - -1367059585;
        }

        return Cls_834.id_0025();
    }

    private static CallSite r7bpu7j8f(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ y0kwyw3ep ^ var1.hashCode()) + var5 + lxvs2jdy9 + var8 ^ y0kwyw3ep, 21) + lxvs2jdy9
                );
            }

            String[] var9 = ss05kin06oo(new String(var7));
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
}
