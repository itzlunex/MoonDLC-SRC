package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_659 extends Cls_581 {
    private static final int wt0okgcsa = -225042553;
    private static final int jtm6814whp5 = -920393487;

    public Cls_659() {
    }

    public Cls_659(float var1) {
        super(var1);
    }



    private static String[] ygmj09wveaesqq(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    private static CallSite ea4hmhoueba(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ wt0okgcsa ^ var1.hashCode() ^ var5 + jtm6814whp5 ^ var8 * -2069714707 ^ wt0okgcsa, 13) ^ jtm6814whp5
                );
            }

            String[] var9 = ygmj09wveaesqq(new String(var7));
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

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        float var5 = this.id_2664();
        float var6;
        float var7;
        float var8;
        float var9;
        return (var6 = var1 / (var4 / 2.0F)) < 1.0F
            ? var3 / 2.0F * var6 * var6 * (((var8 = var5 * 1.525F) + 1.0F) * var6 - var8) + var2
            : var3 / 2.0F * ((var7 = var6 - 2.0F) * var7 * (((var9 = var5 * 1.525F) + 1.0F) * var7 + var9) + 2.0F) + var2;
    }
}
