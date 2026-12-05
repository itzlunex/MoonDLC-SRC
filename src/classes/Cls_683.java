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

public class Cls_683 extends Cls_733 {
    private class_284 Cls_524;
    private class_284 id_7718;
    private static final int iw8vt0o1pjpg = -124479165;
    private static final int p35oiskfc = -546140326;

    public Cls_683(class_2960 var1) {
        super(var1, class_290.field_1575);
    }



    private static CallSite n7xf4q4elfto(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ iw8vt0o1pjpg ^ var1.hashCode() ^ var5 + p35oiskfc ^ var8 * 672376537 ^ iw8vt0o1pjpg, 16) ^ p35oiskfc
                );
            }

            String[] var9 = k810x5hfct(new String(var7));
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

    public void id_4158(float var1, Cls_349 var2) {
        if (this.Cls_524 != null) {
            this.Cls_524.method_1251(var1);
        }

        if (this.id_7718 != null && var2 != null) {
            this.id_7718.method_1249(var2.id_0349() / 255.0F, var2.id_0325() / 255.0F, var2.id_0352() / 255.0F);
        }
    }

    @Override
    protected void id_3644() {
        this.Cls_524 = this.id_1958("Time");
        this.id_7718 = this.id_1958("Accent");
    }

    private static String[] k810x5hfct(String var0) {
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
