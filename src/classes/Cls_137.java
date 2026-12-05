package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2960;

public enum Cls_137 {
    id_2752(class_2960.method_60655("moondlc", "images/particles/star.png")),
    Cls_739(class_2960.method_60655("moondlc", "images/particles/heart.png")),
    id_2753(class_2960.method_60655("moondlc", "images/particles/bloom.png")),
    id_2754(class_2960.method_60655("moondlc", "images/particles/snowflake.png")),
    id_2755(class_2960.method_60655("moondlc", "images/particles/spark.png")),
    id_2756(class_2960.method_60655("moondlc", "images/particles/rhombus.png")),
    id_0737(class_2960.method_60655("moondlc", "images/particles/glow.png"));

    public final class_2960 id_2757;
    private static final Cls_137[] id_2758 = $values();
    private static final int id_2759 = 484553882;
    private static final int id_2760 = -251438023;
    private static final int svwy8cusxyf9e = 464243012;
    private static final int fqtin5ojrh = 486461829;

    Cls_137(class_2960 var3) {
        this.id_2757 = var3;
    }

    private static Cls_137[] $values() {
        int var0 = 948392131;
        var0 = Integer.rotateLeft(var0 * 1165360593, 7) ^ 284475068;
        int var1 = var0 ^ 593910242;
        if ((var1 ^ var0) != 593910242) {
            int var10000 = (467732769 ^ var0) + -1494911603;
        }

        Cls_137[] var3 = new Cls_137[711654091 - 711654084];
        var3[0] = id_2752;
        var3[1] = Cls_739;
        var3[2] = id_2753;
        var3[3] = id_2754;
        var3[4] = id_2755;
        var3[5] = id_2756;
        var3[Integer.reverse(-2071498300) ^ 596566311] = id_0737;
        return var3;
    }

    private static CallSite sc8do6mr6wc0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1332579311;
            var15 = Integer.rotateLeft(var15 * -967555827, 6) ^ -1525819226;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 11);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 11);
            int var16 = var15 ^ -1917976662;
            if ((var16 ^ var15) != -1917976662) {
                int var10000 = (-1027574715 ^ var15) + 428035811;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_2759 ^ var1.hashCode()) + var5 + id_2760 + var8 ^ id_2759, 14) + id_2760);
            }

            String[] var9 = lcj0qt8jls4e(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] lcj0qt8jls4e(String var0) {
        int var5 = -1867636160;
        var5 = Integer.rotateLeft(var5 * 629482471, 8) ^ -302061736;
        int var6 = var5 ^ 230250956;
        if ((var6 ^ var5) != 230250956) {
            int var10000 = (-1659405428 ^ var5) + -148679461;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] z5d4alsbgo1o(String var0) {
        return var0.split("\b\u001c", -1);
    }

    private static CallSite nmddqbwxfm9iq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ svwy8cusxyf9e ^ var1.hashCode() ^ var5 + fqtin5ojrh + var8 * -319007303) + svwy8cusxyf9e) ^ fqtin5ojrh
                );
            }

            String[] var9 = z5d4alsbgo1o(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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
