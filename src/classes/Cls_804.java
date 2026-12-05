package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_804 {
    public final float Cls_648;
    public final float id_11397;
    public final float Cls_426;
    public final float id_6942;
    public final float id_11398;
    public final boolean id_7856;
    private static final int nv3in7q5b4 = -558245655;
    private static final int e1jrti6np1oa = 311955975;

    public Cls_804(float x, float y, float z, float u, float v, boolean valid) {
        this.Cls_648 = x;
        this.id_11397 = y;
        this.Cls_426 = z;
        this.id_6942 = u;
        this.id_11398 = v;
        this.id_7856 = valid;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = 1125545480;
        var2 = Integer.rotateLeft(var2 * -469759545, 4) ^ -1809605243;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ -1626683726;
        if ((var3 ^ var2) != -1626683726) {
            int var10000 = (-602099526 ^ var2) + 279406416;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_804 that)) return false;
        return java.util.Objects.equals(this.Cls_648, that.Cls_648) && java.util.Objects.equals(this.id_11397, that.id_11397) && java.util.Objects.equals(this.Cls_426, that.Cls_426) && java.util.Objects.equals(this.id_6942, that.id_6942) && java.util.Objects.equals(this.id_11398, that.id_11398) && java.util.Objects.equals(this.id_7856, that.id_7856);
    }

    @Override
    public final String toString() {
        int var1 = -803361515;
        var1 = Integer.rotateLeft(var1 * 1983954879, 15) ^ -1587722801;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ -1384012011;
        if ((var2 ^ var1) != -1384012011) {
            int var10000 = (2107378176 ^ var1) - 5297393;
        }

        return "Cls_804[" + "Cls_648=" + this.Cls_648 + ", " + "id_11397=" + this.id_11397 + ", " + "Cls_426=" + this.Cls_426 + ", " + "id_6942=" + this.id_6942 + ", " + "id_11398=" + this.id_11398 + ", " + "id_7856=" + this.id_7856 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -548905012;
        var1 = Integer.rotateLeft(var1 * 1972274795, 8) ^ -438579982;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -933035773;
        if ((var2 ^ var1) != -933035773) {
            int var10000 = (388718287 ^ var1) + 1707712138;
        }

        return java.util.Objects.hash(this.Cls_648, this.id_11397, this.Cls_426, this.id_6942, this.id_11398, this.id_7856);
    }

    public float x() {
        int var1 = 190964775;
        var1 = Integer.rotateLeft(var1 * 1323759169, 19) ^ 1007442166;
        int var2 = var1 ^ 1240009236;
        if ((var2 ^ var1) != 1240009236) {
            int var10000 = (1116270131 ^ var1) - -1309028018;
        }

        return this.Cls_648;
    }

    public float v() {
        int var1 = -1500816679;
        var1 = Integer.rotateLeft(var1 * -2032904469, 16) ^ 426248503;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ 1523667456;
        if ((var2 ^ var1) != 1523667456) {
            int var10000 = (-61208359 ^ var1) + 2041038268;
        }

        return this.id_11398;
    }

    public float z() {
        int var1 = -1183197138;
        var1 = Integer.rotateLeft(var1 * 1610550521, 26) ^ -558804982;
        int var2 = var1 ^ -1445255361;
        if ((var2 ^ var1) != -1445255361) {
            int var10000 = (279117585 ^ var1) + 1391162515;
        }

        return this.Cls_426;
    }

    public float u() {
        int var1 = 520623274;
        var1 = Integer.rotateLeft(var1 * -1736557703, 12) ^ -619181929;
        int var2 = var1 ^ -562032198;
        if ((var2 ^ var1) != -562032198) {
            int var10000 = (-1048050416 ^ var1) + -834566615;
        }

        return this.id_6942;
    }

    public float y() {
        int var1 = 1697520265;
        var1 = Integer.rotateLeft(var1 * -86431867, 17) ^ -1647222396;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -1220588681;
        if ((var2 ^ var1) != -1220588681) {
            int var10000 = (-770616834 ^ var1) + 1072086959;
        }

        return this.id_11397;
    }

    public boolean valid() {
        int var1 = Cls_357.id_2990(1322727290);
        int var2 = var1 ^ 2070003482;
        if ((var2 ^ var1) != 2070003482) {
            int var10000 = Integer.rotateLeft(901154912 ^ var1, 9) + -2055724325;
        }

        return this.id_7856;
    }

    private static CallSite zc81o7dmye7q(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ nv3in7q5b4 ^ var1.hashCode() ^ var5 + e1jrti6np1oa + var8 * -1709039115) + nv3in7q5b4) ^ e1jrti6np1oa
                );
            }

            String[] var9 = s4n83qgrt00kf(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] s4n83qgrt00kf(String var0) {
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
