package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_243;

public final class Cls_455 {
    public final class_243 id_7891;
    public final int id_7892;
    public final float id_0456;
    public final long id_1578;
    public final float id_7893;
    public final float id_7894;
    public final float id_5070;
    private static final int w5oe0902lu8t = 1538295901;
    private static final int vvymdzpnq = 759077359;

    public Cls_455(class_243 var1, int var2, float var3, long var4, float var6, float var7, float var8) {
        this.id_7891 = var1;
        this.id_7892 = var2;
        this.id_0456 = var3;
        this.id_1578 = var4;
        this.id_7893 = var6;
        this.id_7894 = var7;
        this.id_5070 = var8;
    }



    public float Cls_717(long var1) {
        int var3 = id_4972.id_1864(-137257216);
        int var4 = var3 ^ -1405577419;
        if ((var4 ^ var3) != -1405577419) {
            int var10000 = (Integer.rotateLeft(1541998645 ^ var3, 14) - 630562214) * 1541998645;
            var10000 = (int)(-7396135409067693233L ^ var3 ^ -5665384182772621466L);
        }

        return (float)(var1 - this.id_1578) / this.id_0456;
    }

    private static CallSite bacyvc7obh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ w5oe0902lu8t ^ var1.hashCode() ^ var5 + vvymdzpnq ^ var8 * 541095283 ^ w5oe0902lu8t, 6) ^ vvymdzpnq
                );
            }

            String[] var9 = un6ryaq9c6(new String(var7));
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

    private static String[] un6ryaq9c6(String var0) {
        return var0.split("\u0001\u001e", -1);
    }
}
