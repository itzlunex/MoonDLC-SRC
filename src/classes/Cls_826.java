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

public class Cls_826 extends Cls_603 implements Cls_144 {
    private class_284 id_3253;
    private class_284 id_10928;
    private class_284 id_3233;
    private class_284 id_11617;
    private class_284 id_8048;
    private static final int wba1n6yv6 = -468452126;
    private static final int ykahhb173 = 670657654;

    public Cls_826(class_2960 var1) {
        super(var1, class_290.field_1575);
    }



    @Override
    protected void id_9384() {
        this.id_3253 = this.id_2891("Resolution");
        this.id_10928 = this.id_2891("Offset");
        this.id_3233 = this.id_2891("Saturation");
        this.id_11617 = this.id_2891("TintIntensity");
        this.id_8048 = this.id_2891("TintColor");
        super.id_9384();
    }

    public void id_5516(float var1, int var2, int var3) {
        this.id_10928.method_1251(var1);
        float var4 = var2 > 0 ? 1.0F / var2 : 0.0F;
        float var5 = var3 > 0 ? 1.0F / var3 : 0.0F;
        this.id_3253.method_1255(var4, var5);
        this.id_3233.method_1251(1.0F);
        this.id_11617.method_1251(0.0F);
        this.id_8048.method_1249(1.0F, 1.0F, 1.0F);
    }

    public void Cls_292(float var1) {
        this.id_10928.method_1251(var1);
        this.id_3253.method_1255(1.0F / id_2837.method_4486(), 1.0F / id_2837.method_4502());
        this.id_3233.method_1251(1.0F);
        this.id_11617.method_1251(0.0F);
        this.id_8048.method_1249(1.0F, 1.0F, 1.0F);
    }

    private static CallSite jw37821uk20lxp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ wba1n6yv6 ^ var1.hashCode() ^ var5 + ykahhb173 + var8 * -2044113667) + wba1n6yv6) ^ ykahhb173
                );
            }

            String[] var9 = a458cz60u(new String(var7));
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

    private static String[] a458cz60u(String var0) {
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
