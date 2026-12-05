package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_693 {
    public final int id_10318;
    public final Cls_320 id_4450;
    private static final int xvaqoehfbs = 1759213817;
    private static final int qw6jbfjxgm84v = 293701174;

    public int slot() {
        int var1 = -686303429;
        var1 = Integer.rotateLeft(var1 * 265486963, 18) ^ 635904759;
        int var2 = var1 ^ -1436714545;
        if ((var2 ^ var1) != -1436714545) {
            int var10000 = (2102046452 ^ var1) + -1658299098;
        }

        return this.id_10318;
    }

    public Cls_693(int slot, Cls_320 move) {
        this.id_10318 = slot;
        this.id_4450 = move;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = -552682999;
        var2 = Integer.rotateLeft(var2 * -287030685, 12) ^ 1246506294;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 3);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 3);
        int var3 = var2 ^ 2045263322;
        if ((var3 ^ var2) != 2045263322) {
            int var10000 = (-1494841389 ^ var2) - 781072007;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_693 that)) return false;
        return java.util.Objects.equals(this.id_10318, that.id_10318) && java.util.Objects.equals(this.id_4450, that.id_4450);
    }

    @Override
    public final String toString() {
        int var1 = -381309735;
        var1 = Integer.rotateLeft(var1 * 731733923, 14) ^ 63050103;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 916086576;
        if ((var2 ^ var1) != 916086576) {
            int var10000 = (-538971159 ^ var1) - -880293265;
        }

        return "Cls_693[" + "id_10318=" + this.id_10318 + ", " + "id_4450=" + this.id_4450 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 257850759;
        var1 = Integer.rotateLeft(var1 * 1220690129, 17) ^ -705878632;
        int var2 = var1 ^ 1214653357;
        if ((var2 ^ var1) != 1214653357) {
            int var10000 = (1194876458 ^ var1) + -991631620;
        }

        return java.util.Objects.hash(this.id_10318, this.id_4450);
    }

    public Cls_320 move() {
        int var1 = id_2259.id_7565(-989704551);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1396553338;
        if ((var2 ^ var1) != 1396553338) {
            int var10000 = Integer.rotateRight(-1774192413 ^ var1, 5) + 907854520;
        }

        return this.id_4450;
    }

    private static CallSite wtscgawycg(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ xvaqoehfbs ^ var1.hashCode() ^ var5 + qw6jbfjxgm84v ^ var8 * -802820059 ^ xvaqoehfbs, 24)
                        ^ qw6jbfjxgm84v
                );
            }

            String[] var9 = b3jjit90q4mb0(new String(var7));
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

    private static String[] b3jjit90q4mb0(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
