package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_717 {
    private double Cls_479;
    private double id_10602;
    private double id_10603;
    private double id_8197;
    private double id_4333;
    private boolean id_10483;
    private static final int g6nj3ia = -1208221618;
    private static final int fr7ro8g3imnns = 679204953;

    public Cls_717(double var1, double var3, double var5, double var7, double var9, boolean var11) {
        this.Cls_479 = var1;
        this.id_10602 = var3;
        this.id_10603 = var5;
        this.id_8197 = var7;
        this.id_4333 = var9;
        this.id_10483 = var11;
    }



    public Cls_717 Cls_045(double var1) {
        int var3 = 270451363;
        var3 = Integer.rotateLeft(var3 * 2042202619, 28) ^ -527943197;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ -1544552204;
        if ((var4 ^ var3) != -1544552204) {
            int var10000 = (-1276198313 ^ var3) + -437093720;
        }

        this.id_8197 = var1;
        return this;
    }

    public double id_10604() {
        int var1 = 1918800687;
        var1 = Integer.rotateLeft(var1 * 1969948041, 17) ^ 236756842;
        int var2 = var1 ^ 288284746;
        if ((var2 ^ var1) != 288284746) {
            int var10000 = (1668313957 ^ var1) + 165805267;
        }

        return this.Cls_479;
    }

    public double id_10605() {
        int var1 = 2056375343;
        var1 = Integer.rotateLeft(var1 * -603098231, 10) ^ -679405139;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1594539924;
        if ((var2 ^ var1) != 1594539924) {
            int var10000 = (630944699 ^ var1) + -718632255;
        }

        return this.id_10602;
    }

    public double id_10606() {
        int var1 = 1565231282;
        var1 = Integer.rotateLeft(var1 * 1751409797, 14) ^ -7355560;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ 1538924436;
        if ((var2 ^ var1) != 1538924436) {
            int var10000 = (116496166 ^ var1) + 1412034677;
        }

        return this.id_10603;
    }

    private static String[] miwo79waa7(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_10607() {
        int var1 = -798544756;
        var1 = Integer.rotateLeft(var1 * -1836867, 5) ^ 646218564;
        int var2 = var1 ^ -2068996454;
        if ((var2 ^ var1) != -2068996454) {
            int var10000 = (1422570006 ^ var1) - -1522851872;
        }

        return this.id_10483;
    }

    public Cls_717 id_10608(double var1) {
        int var3 = -1387472637;
        var3 = Integer.rotateLeft(var3 * 1432276549, 9) ^ 2004304029;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (int)Double.doubleToLongBits(var1) ^ var3;
        int var4 = var3 ^ 1912416557;
        if ((var4 ^ var3) != 1912416557) {
            int var10000 = (-592318418 ^ var3) + -579273697;
        }

        this.id_10602 = var1;
        return this;
    }

    public Cls_717 id_10609(double var1) {
        int var3 = -1686015964;
        var3 = Integer.rotateLeft(var3 * -329835237, 25) ^ 1067157159;
        var3 = (int)Double.doubleToLongBits(var1) ^ var3;
        int var4 = var3 ^ -2000606137;
        if ((var4 ^ var3) != -2000606137) {
            int var10000 = (322985059 ^ var3) + 1684513650;
        }

        this.id_10603 = var1;
        return this;
    }

    public Cls_717 id_6418(double var1) {
        int var3 = 549368278;
        var3 = Integer.rotateLeft(var3 * -534333279, 28) ^ 1696888650;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 14);
        var3 = Integer.rotateLeft((int)Double.doubleToLongBits(var1) ^ var3, 11);
        int var4 = var3 ^ 1036339909;
        if ((var4 ^ var3) != 1036339909) {
            int var10000 = (494664467 ^ var3) - -1153048302;
        }

        this.Cls_479 = var1;
        return this;
    }

    public Cls_717 id_10610(double var1) {
        int var3 = 961684480;
        var3 = Integer.rotateLeft(var3 * 1057020843, 15) ^ 975763620;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (int)Double.doubleToLongBits(var1) ^ var3;
        int var4 = var3 ^ 715077612;
        if ((var4 ^ var3) != 715077612) {
            int var10000 = (332207084 ^ var3) + -757851471;
        }

        this.id_4333 = var1;
        return this;
    }

    public double id_0560() {
        int var1 = 1960513504;
        var1 = Integer.rotateLeft(var1 * 1444074949, 24) ^ 461870895;
        int var2 = var1 ^ -1354895334;
        if ((var2 ^ var1) != -1354895334) {
            int var10000 = (-605618182 ^ var1) + -1364821869;
        }

        return this.id_4333;
    }

    public double id_0371() {
        int var1 = 1034516541;
        var1 = Integer.rotateLeft(var1 * -505255453, 9) ^ 241943125;
        int var2 = var1 ^ -177887375;
        if ((var2 ^ var1) != -177887375) {
            int var10000 = (-926097588 ^ var1) + 995841854;
        }

        return this.id_8197;
    }

    public Cls_717 id_9622(boolean var1) {
        int var2 = -810373341;
        var2 = Integer.rotateLeft(var2 * 2137291019, 17) ^ 629041299;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -1507082837;
        if ((var3 ^ var2) != -1507082837) {
            int var10000 = (1771639432 ^ var2) + -1613788791;
        }

        this.id_10483 = var1;
        return this;
    }

    private static CallSite ngr6j5bnzowxzw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ g6nj3ia ^ var1.hashCode()) + var5 + fr7ro8g3imnns + var8 ^ g6nj3ia, 21) + fr7ro8g3imnns
                );
            }

            String[] var9 = miwo79waa7(new String(var7));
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
