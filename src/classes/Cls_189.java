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

public class Cls_189 extends Cls_733 {
    private class_284 id_3640;
    private class_284 id_3641;
    private class_284 id_3642;
    private class_284 id_3643;
    private static final int udkz9sycm0 = 1305730159;
    private static final int z475bckwqx3n = 1579438929;

    public Cls_189(class_2960 var1) {
        super(var1, class_290.field_1575);
    }



    @Override
    protected void id_3644() {
        this.id_3640 = this.id_1958("FogParams");
        this.id_3641 = this.id_1958("BlurStrength");
        this.id_3642 = this.id_1958("BlurFloor");
        this.id_3643 = this.id_1958("SkipSky");
        super.id_3644();
    }

    public void id_3645(float var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
        if (this.id_3640 != null) {
            this.id_3640.method_35657(var1, var2, var3, var4);
        }

        if (this.id_3641 != null) {
            this.id_3641.method_1251(var5);
        }

        if (this.id_3642 != null) {
            this.id_3642.method_1251(var6);
        }

        if (this.id_3643 != null) {
            this.id_3643.method_1251(var7 ? 1.0F : 0.0F);
        }
    }

    private static String[] pc40qz95(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite vp26t46une3we(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ udkz9sycm0 ^ var1.hashCode() ^ var5 + z475bckwqx3n ^ var8 * 705532895 ^ udkz9sycm0, 11)
                        ^ z475bckwqx3n
                );
            }

            String[] var9 = pc40qz95(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
