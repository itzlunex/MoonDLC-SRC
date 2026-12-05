package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1309;
import net.minecraft.class_1671;
import net.minecraft.class_243;

public class Cls_212 extends Cls_395 {
    private final class_1309 id_4403;
    private class_243 id_4404;
    private final class_1671 id_0066;
    private static final int prebmxndydn = 1602167843;
    private static final int ot1x8g0kom = 1314776762;

    public Cls_212(class_1309 var1, class_243 var2, class_1671 var3) {
        this.id_4403 = var1;
        this.id_4404 = var2;
        this.id_0066 = var3;
    }



    public void id_2655(class_243 var1) {
        int var2 = -1995624499;
        var2 = Integer.rotateLeft(var2 * -121705005, 15) ^ 1899420034;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 29);
        int var3 = var2 ^ -993493585;
        if ((var3 ^ var2) != -993493585) {
            int var10000 = (1304777314 ^ var2) - 1203165303;
        }

        this.id_4404 = var1;
    }

    public class_1671 id_4405() {
        int var1 = 2128894708;
        var1 = Integer.rotateLeft(var1 * 1388767705, 7) ^ 223482537;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -1338864957;
        if ((var2 ^ var1) != -1338864957) {
            int var10000 = (-824782793 ^ var1) - 2049915430;
        }

        return this.id_0066;
    }

    public class_1309 id_4406() {
        int var1 = 1226053813;
        var1 = Integer.rotateLeft(var1 * 472132857, 27) ^ -558304164;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 124274574;
        if ((var2 ^ var1) != 124274574) {
            int var10000 = (1316773691 ^ var1) - -537700053;
        }

        return this.id_4403;
    }

    private static String[] sz6ohlg48(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public class_243 id_4407() {
        int var1 = id_2082.Cls_790(2130817239);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -391505036;
        if ((var2 ^ var1) != -391505036) {
            int var10000 = Integer.rotateRight(-1750357085 ^ var1, 5) + 1646749688;
        }

        return this.id_4404;
    }

    private static CallSite r0zrhjz7z8ff(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ prebmxndydn ^ var1.hashCode() ^ var5 + ot1x8g0kom ^ var8 * 1487879737 ^ prebmxndydn, 26)
                        ^ ot1x8g0kom
                );
            }

            String[] var9 = sz6ohlg48(new String(var7));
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
