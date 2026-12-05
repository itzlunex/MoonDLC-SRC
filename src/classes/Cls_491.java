package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_491 {
    private int unicode;
    private float advance;
    private Cls_308 planeBounds;
    private Cls_308 atlasBounds;
    private static final int k1f446rq7nx = 1598919053;
    private static final int vo17bko2l445 = -289417349;



    public float advance() {
        int var1 = Cls_675.id_8339(-807931865);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 187235135;
        if ((var2 ^ var1) != 187235135) {
            int var10000 = (Integer.rotateLeft(-989918440 ^ var1, 11) + -549456093) * -989918439;
        }

        return this.advance;
    }

    public int unicode() {
        int var1 = 1645952018;
        var1 = Integer.rotateLeft(var1 * -20040025, 10) ^ -2032590571;
        int var2 = var1 ^ 385551500;
        if ((var2 ^ var1) != 385551500) {
            int var10000 = (1960849566 ^ var1) + -1613958651;
        }

        return this.unicode;
    }

    private static CallSite clgf5axmppz(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ k1f446rq7nx ^ var1.hashCode() ^ var5 + vo17bko2l445 ^ var8 * -753830599 ^ k1f446rq7nx, 15)
                        ^ vo17bko2l445
                );
            }

            String[] var9 = mjq27d6hpt(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] mjq27d6hpt(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_308 atlasBounds() {
        int var1 = 1521750249;
        var1 = Integer.rotateLeft(var1 * -241223189, 5) ^ -1491116590;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ 1133411896;
        if ((var2 ^ var1) != 1133411896) {
            int var10000 = (423259857 ^ var1) + 1824397190;
        }

        return this.atlasBounds;
    }

    public Cls_308 planeBounds() {
        int var1 = -2087244067;
        var1 = Integer.rotateLeft(var1 * -406286921, 28) ^ 1218595557;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -367617695;
        if ((var2 ^ var1) != -367617695) {
            int var10000 = (1770108860 ^ var1) + -1908690739;
        }

        return this.planeBounds;
    }
}
