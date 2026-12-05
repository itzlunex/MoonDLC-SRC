package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import us.movy.moondlc.Moondlc;

public class Cls_448 implements Cls_412 {
    private final Cls_255<Cls_021> id_4253 = Cls_448::id_7097;
    private static final int zi768jnfq6nq = 1266041835;
    private static final int hgnlw6g = 1601013009;

    public Cls_448() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }



    private static void id_7097(Cls_021 var0) {
        Cls_002 var1 = Moondlc.getInstance().getMenuScreen();
        if (var1 != null) {
            var1.getMenuAnimation().id_0255(var1.isClosing() ? 0.0F : 1.0F);
            if (var1.isClosing() && !(mc.field_1755 instanceof Cls_002)) {
                if (var1.getMenuAnimation().id_0228() > 0.01F) {
                    Cls_128 var2 = Cls_128.of(var0.id_0821(), -1, -1, mc.method_61966().method_60637(false));
                    var1.render(var2);
                } else {
                    var1.finishCloseAnimation();
                }
            }
        }
    }

    private static CallSite gqyiodr20up(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ zi768jnfq6nq ^ var1.hashCode() ^ var5 + hgnlw6g + var8 * -998241891) + zi768jnfq6nq) ^ hgnlw6g
                );
            }

            String[] var9 = v4636kstgyk(new String(var7));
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

    private static String[] v4636kstgyk(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
