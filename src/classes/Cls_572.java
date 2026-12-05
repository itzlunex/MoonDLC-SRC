package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5603;
import net.minecraft.class_5605;
import net.minecraft.class_5606;
import net.minecraft.class_5609;
import net.minecraft.class_5610;
import net.minecraft.class_630;

public class Cls_572 {
    private final class_630 id_4501 = id_9189();
    private final class_630 id_9190 = this.id_4501.method_32086("santa_hat");
    private static final int ngydyt6flqeql = 384695843;
    private static final int t2h2l97pwfjd = 1005389988;



    private static String[] nce34vf73k5d(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_0176(class_4587 var1, class_4597 var2, int var3, class_2960 var4) {
        class_4588 var5 = var2.getBuffer(class_1921.method_23578(var4));
        this.id_4501.method_22698(var1, var5, var3, class_4608.field_21444);
    }

    private static class_630 id_9189() {
        class_5609 var0 = new class_5609();
        class_5610 var1 = var0.method_32111();
        class_5610 var2 = var1.method_32117("santa_hat", class_5606.method_32108(), class_5603.method_32091(0.0F, 0.0F, 0.0F, 0.0F, -1.5707964F, 0.0F));
        var2.method_32117(
            "sant_hat_top2",
            class_5606.method_32108().method_32101(0, 0).method_32097(-0.5F, 2.0F, -1.5F, 3.0F, 3.0F, 3.0F),
            class_5603.method_32091(0.53024F, 10.61642F, 0.0F, 0.0F, 0.0F, -1.0471976F)
        );
        var2.method_32117(
            "sant_hat_top1",
            class_5606.method_32108().method_32101(0, 0).method_32097(-3.0F, -1.0F, -3.0F, 6.0F, 4.0F, 6.0F),
            class_5603.method_32091(1.03024F, 9.75039F, 0.0F, 0.0F, 0.0F, -0.87266463F)
        );
        var2.method_32117(
            "santa_hat_top0",
            class_5606.method_32108().method_32101(0, 0).method_32097(-4.0F, -1.0F, -4.0F, 9.0F, 3.0F, 8.0F),
            class_5603.method_32091(0.2892F, 8.72718F, 0.0F, 0.0F, 0.0F, -0.34906584F)
        );
        var2.method_32117(
            "sant_hat_top3",
            class_5606.method_32108().method_32101(0, 16).method_32097(-0.90192F, -1.83013F, -2.0F, 4.0F, 4.0F, 4.0F),
            class_5603.method_32091(5.78024F, 12.11642F, 0.0F, 0.0F, 0.0F, 0.2617994F)
        );
        var2.method_32117(
            "santa_hat_base",
            class_5606.method_32108().method_32101(0, 16).method_32098(-4.5F, -3.0F, -4.5F, 10.0F, 4.0F, 9.0F, new class_5605(0.1F)),
            class_5603.method_32091(0.2892F, 8.72718F, 0.0F, 0.0F, 0.0F, -0.2617994F)
        );
        return var1.method_32112(64, 32);
    }

    private static CallSite g1gdxf7y(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ngydyt6flqeql ^ var1.hashCode()) + var5 + t2h2l97pwfjd + var8 ^ ngydyt6flqeql, 10) + t2h2l97pwfjd
                );
            }

            String[] var9 = nce34vf73k5d(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
