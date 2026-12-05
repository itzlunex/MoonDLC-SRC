package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_284;
import net.minecraft.class_290;
import net.minecraft.class_2960;

public class Cls_755 extends Cls_733 {
    private class_284 Cls_268;
    private class_284 id_10926;
    private static final int lq0a9pl7 = 460058741;
    private static final int on96ijudvh = 1633428115;

    public Cls_755(class_2960 var1) {
        super(var1, class_290.field_1576);
    }



    @Override
    protected void id_3644() {
        this.Cls_268 = this.id_1958("Size");
        this.id_10926 = this.id_1958("Progress");
    }

    public void id_10927(float var1, float var2, float var3) {
        if (this.Cls_268 == null) {
            this.Cls_268 = this.id_1958("Size");
        }

        if (this.id_10926 == null) {
            this.id_10926 = this.id_1958("Progress");
        }

        if (this.Cls_268 != null) {
            this.Cls_268.method_1255(var1, var2);
        }

        if (this.id_10926 != null) {
            this.id_10926.method_1251(var3);
        }
    }

    private static CallSite hh7vut5l1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ lq0a9pl7 ^ var1.hashCode() ^ var5 + on96ijudvh + var8 * 338054143) + lq0a9pl7) ^ on96ijudvh
                );
            }

            String[] var9 = isutduya(new String(var7));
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

    private static String[] isutduya(String var0) {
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
