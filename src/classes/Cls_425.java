package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_425 implements Cls_290 {
    id_7190("SpeedModule change"),
    id_3637("Sunny"),
    id_1627("Rainy"),
    id_7191("Snowy"),
    id_7192("Thunder");

    private final String id_7193;
    private static final Cls_425[] Cls_114 = $values();
    private static final int id_7194 = 1511821898;
    private static final int id_7195 = -921194856;
    private static final int jg5jwmth1r7v8 = -569554576;
    private static final int eixx1cri = 951477501;

    @Override
    public String getName() {
        int var1 = -1860444366;
        var1 = Integer.rotateLeft(var1 * -175633993, 28) ^ 2123551409;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1903910324;
        if ((var2 ^ var1) != 1903910324) {
            int var10000 = (-530546042 ^ var1) - 1912063573;
        }

        return this.id_7193;
    }

    Cls_425(String var3) {
        this.id_7193 = var3;
    }

    private static Cls_425[] $values() {
        int var0 = Cls_611.id_7196(-2042949964);
        int var1 = var0 ^ -952769245;
        if ((var1 ^ var0) != -952769245) {
            int var10000 = (Integer.rotateRight(1091496855 ^ var0, 11) - -450091388) * 1091496855;
        }

        return new Cls_425[]{id_7190, id_3637, id_1627, id_7191, id_7192};
    }

    private static CallSite t83q33s5kj3s(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 468471656;
            var15 = Integer.rotateLeft(var15 * 1818506953, 27) ^ 46468744;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 7);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -97389526;
            if ((var16 ^ var15) != -97389526) {
                int var10000 = (-505562302 ^ var15) - 80769576;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_7194 ^ var1.hashCode()) + var5 + id_7195 + var8 ^ id_7194, 4) + id_7195);
            }

            String[] var9 = kd4znrj3(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] hklq070i1xs(String var0) {
        return var0.split("\u0007\u001c", -1);
    }

    private static CallSite egpb7wj7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ jg5jwmth1r7v8 ^ var1.hashCode()) + var5 + eixx1cri + var8 ^ jg5jwmth1r7v8, 16) + eixx1cri
                );
            }

            String[] var9 = hklq070i1xs(new String(var7));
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

    private static String[] kd4znrj3(String var0) {
        int var1 = Cls_611.id_7196(1739234435);
        int var2 = var1 ^ 1793572572;
        if ((var2 ^ var1) != 1793572572) {
            int var10000 = (Integer.rotateRight(223158879 ^ var1, 4) - -1598764868) * 223158879;
        }

        return var0.split("\u0005\u0015", -1);
    }
}
