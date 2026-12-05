package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_609 implements Cls_714 {
    private final String id_9314;
    private static final int t39u801s5p9 = -1744647657;
    private static final int v8ei9odmlf = -185469668;

    public Cls_609(String message) {
        this.id_9314 = message;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = -34739288;
        var2 = Integer.rotateLeft(var2 * -553234681, 20) ^ 1056383254;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 24);
        int var3 = var2 ^ 972202022;
        if ((var3 ^ var2) != 972202022) {
            int var10000 = (-1004582002 ^ var2) - 482468866;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_609 that)) return false;
        return java.util.Objects.equals(this.id_9314, that.id_9314);
    }

    @Override
    public final String toString() {
        int var1 = 482299563;
        var1 = Integer.rotateLeft(var1 * 1220613853, 20) ^ -326274293;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -828182819;
        if ((var2 ^ var1) != -828182819) {
            int var10000 = (-769810314 ^ var1) + -877331522;
        }

        return "Cls_609[" + "id_9314=" + this.id_9314 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 1064254587;
        var1 = Integer.rotateLeft(var1 * -61414493, 14) ^ 891810889;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1653511463;
        if ((var2 ^ var1) != -1653511463) {
            int var10000 = (-1575070046 ^ var1) - 2022524098;
        }

        return java.util.Objects.hash(this.id_9314);
    }

    public String message() {
        int var1 = -1767366245;
        var1 = Integer.rotateLeft(var1 * -1400332009, 23) ^ -588100049;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1580217040;
        if ((var2 ^ var1) != 1580217040) {
            int var10000 = (-929557685 ^ var1) + -69155740;
        }

        return this.id_9314;
    }

    private static String[] w08n1pytl(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite j66ynxt12chf1i(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ t39u801s5p9 ^ var1.hashCode() ^ var5 + v8ei9odmlf ^ var8 * 637669797 ^ t39u801s5p9, 23) ^ v8ei9odmlf
                );
            }

            String[] var9 = w08n1pytl(new String(var7));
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
