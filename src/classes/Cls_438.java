package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_438 {
    public final double id_0659;
    public final double id_0587;
    public final double id_0660;
    public final float id_0713;
    public final long id_0631;
    private static final int i1m3omizkwi = -836216526;
    private static final int qrkmoknyt = 1753545986;

    public Cls_438(double var1, double var3, double var5, float var7, long var8) {
        this.id_0659 = var1;
        this.id_0587 = var3;
        this.id_0660 = var5;
        this.id_0713 = var7;
        this.id_0631 = var8;
    }



    private static CallSite qj38jvbqj1yw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ i1m3omizkwi ^ var1.hashCode()) + var5 + qrkmoknyt + var8 ^ i1m3omizkwi, 4) + qrkmoknyt
                );
            }

            String[] var9 = q1b3nc7nk2wp(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] q1b3nc7nk2wp(String var0) {
        return var0.split("\u0007\u0018", -1);
    }

    public double id_0689(double var1, double var3, double var5) {
        int var13 = 1051491436;
        var13 = Integer.rotateLeft(var13 * -519412001, 16) ^ 1070644859;
        var13 = System.identityHashCode(this) ^ var13;
        var13 = (int)Double.doubleToLongBits(var1) ^ var13;
        int var14 = var13 ^ -329646756;
        if ((var14 ^ var13) != -329646756) {
            int var10000 = (-755662544 ^ var13) + 260136949;
        }

        double var7 = this.id_0659 - var1;
        double var9 = this.id_0587 - var3;
        double var11 = this.id_0660 - var5;
        return id_7465(var7 * var7 + var9 * var9 + var11 * var11);
    }

    private static double id_7465(double var0) {
        int var2 = id_7466.id_2436(-1011578230);
        int var3 = var2 ^ 1637035806;
        if ((var3 ^ var2) != 1637035806) {
            int var10000 = (Integer.rotateLeft(-1574460012 ^ var2, 7) - -1490375641) * -1574460011;
        }

        return Math.sqrt(var0);
    }
}
