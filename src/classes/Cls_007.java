package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_007 {
    public int id_0184;
    public final int id_0185;
    public final Object id_0186;
    public final Object FallingStarsModule;
    private static final int id_0187 = 273532686;
    private static final int id_0188 = -394507323;
    private static final int xl0jr4ytc = -1907188045;
    private static final int kv2n7jvc5c = -328722274;

    public Cls_007(int var1, int var2, Object var3, Object var4) {
        this.id_0184 = var1;
        this.id_0185 = var2;
        this.id_0186 = var3;
        this.FallingStarsModule = var4;
    }



    private static String[] id_0189(String var0) {
        int var5 = 84285540;
        var5 = Integer.rotateLeft(var5 * -661806211, 23) ^ -111661672;
        int var6 = var5 ^ 2018901202;
        if ((var6 ^ var5) != 2018901202) {
            int var10000 = (2102650038 ^ var5) + 1467837981;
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

    public String Cls_413() {
        int var1 = 1368736458;
        var1 = Integer.rotateLeft(var1 * -92712085, 28) ^ 1188504332;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2110352988;
        if ((var2 ^ var1) != -2110352988) {
            int var10000 = (-744238226 ^ var1) - 837769980;
        }

        return "Task(expiresIn=" + this.id_0184 + ", priority=" + this.id_0185 + ", provider=" + this.id_0186 + ", value=" + this.FallingStarsModule + ")";
    }

    private static CallSite id_0190(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -509323455;
            var15 = Integer.rotateLeft(var15 * 712893963, 25) ^ -1715183865;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 5);
            var15 = Integer.rotateRight(var4 ^ var15, 7);
            int var16 = var15 ^ -1994592798;
            if ((var16 ^ var15) != -1994592798) {
                int var10000 = (1756936867 ^ var15) - -92398073;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_0187 ^ var1.hashCode() ^ var5 + id_0188 ^ var8 * -1736701649 ^ id_0187, 15) ^ id_0188);
            }

            String[] var9 = id_0189(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite twbtg62m(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ xl0jr4ytc ^ var1.hashCode() ^ var5 + kv2n7jvc5c ^ var8 * -775575083 ^ xl0jr4ytc, 14) ^ kv2n7jvc5c
                );
            }

            String[] var9 = yeo83c9vj9gv5(new String(var7));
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

    public void id_0191() {
        int var1 = id_0192.id_0193(-1042986345);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -311851822;
        if ((var2 ^ var1) != -311851822) {
            int var10000 = Integer.rotateLeft(750571077 ^ var1, 8) - 1866111382;
            var10000 = (int)(-1292989973828146353L ^ var1 ^ 4431686181792018893L);
        }
    }

    private static String[] yeo83c9vj9gv5(String var0) {
        return var0.split("\u0001\u0017", -1);
    }
}
