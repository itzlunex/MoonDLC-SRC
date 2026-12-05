package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Random;

public class Cls_507 extends Random {
    private long id_5883;
    private static final int id_4700 = 161945765;
    private static final int id_6345 = -372488670;
    private static final int riaf6okntv = -621683606;
    private static final int phptaeculzom = 1487082218;

    public Cls_507(long var1) {
        this.id_5883 = var1;
    }

    public Cls_507() {
        this(System.nanoTime());
    }



    @Override
    protected int next(int var1) {
        try {
            int var2 = 963204130;
            var2 = Integer.rotateLeft(var2 * 1613210325, 21) ^ 217927388;
            var2 = System.identityHashCode(this) ^ var2;
            var2 = var1 ^ var2;
            int var3 = var2 ^ -611511021;
            if ((var3 ^ var2) != -611511021) {
                int var10000 = (-488357583 ^ var2) + -1407375704;
            }

            if ((279 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        this.id_5883 = this.id_5883 ^ this.id_5883 << (1655749283 ^ 1655749294);
        this.id_5883 = this.id_5883 ^ this.id_5883 >>> -536061484 + 536061501;
        this.id_5883 = this.id_5883 ^ this.id_5883 << 5;
        return (int)(this.id_5883 & (1L << var1) - 1L);
    }

    private static String[] tmzyot6i4scv2o(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static double y2pkj7adpovb(Cls_507 var0) {
        int var1 = -373672773;
        var1 = Integer.rotateLeft(var1 * -1384116769, 6) ^ 1739630450;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ 2061690547;
        if ((var2 ^ var1) != 2061690547) {
            int var10000 = (-1822895608 ^ var1) + -999431834;
        }

        return var0.nextDouble();
    }

    private static CallSite b4hf2798anw0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ riaf6okntv ^ var1.hashCode() ^ var5 + phptaeculzom ^ var8 * 615656921 ^ riaf6okntv, 27)
                        ^ phptaeculzom
                );
            }

            String[] var9 = tmzyot6i4scv2o(new String(var7));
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

    private static String[] vanhdgu5huv3(String var0) {
        int var5 = Cls_103.id_2032(-2137805210);
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 17);
        int var6 = var5 ^ -1267437896;
        if ((var6 ^ var5) != -1267437896) {
            int var10000 = (Integer.rotateRight(887603422 ^ var5, 9) - 1819146781) * 887603423;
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

    public float randomInRange(float var1, float var2) {
        try {
            int var3 = -426078761;
            var3 = Integer.rotateLeft(var3 * -759419761, 25) ^ 1851621472;
            var3 = System.identityHashCode(this) ^ var3;
            var3 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var3, 7);
            int var4 = var3 ^ -2030178939;
            if ((var4 ^ var3) != -2030178939) {
                int var10000 = (1617387602 ^ var3) + 1860710840;
            }

            if ((264 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + this.nextFloat() * (var2 - var1);
        }
    }

    public int randomInRange(int var1, int var2) {
        try {
            int var3 = 326102654;
            var3 = Integer.rotateLeft(var3 * -726659169, 4) ^ -784507170;
            var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 24);
            var3 = var1 ^ var3;
            int var4 = var3 ^ -751743185;
            if ((var4 ^ var3) != -751743185) {
                int var10000 = (-1067540143 ^ var3) + -805958931;
            }

            if ((458 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1 != var2 && var1 <= var2 ? eh83sasvc0x(this, var2 - var1 + 1) + var1 : var1;
        }
    }

    public double randomInRange(double var1, double var3) {
        try {
            int var5 = -1886317823;
            var5 = Integer.rotateLeft(var5 * 1092322797, 15) ^ -1628546833;
            var5 = (int)Double.doubleToLongBits(var1) ^ var5;
            int var6 = var5 ^ 492285878;
            if ((var6 ^ var5) != 492285878) {
                int var10000 = (-1832469321 ^ var5) + -748564954;
            }

            if ((210 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + y2pkj7adpovb(this) * (var3 - var1);
        }
    }

    private static int eh83sasvc0x(Cls_507 var0, int var1) {
        int var2 = Cls_103.id_2032(1231428502);
        int var3 = var2 ^ -489045809;
        if ((var3 ^ var2) != -489045809) {
            int var10000 = (Integer.rotateLeft(-1413489831 ^ var2, 8) + -795267326) * -1413489831;
            var10000 = (int)(7569835621705116495L ^ var2 ^ 1709260207046623179L);
        }

        return var0.nextInt(var1);
    }

    private static CallSite n1j20ji43t1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -864806014;
            var15 = Integer.rotateLeft(var15 * 317474855, 21) ^ -391837538;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 11);
            var15 = var4 ^ var15;
            int var16 = var15 ^ 766521731;
            if ((var16 ^ var15) != 766521731) {
                int var10000 = (-507237887 ^ var15) + 1718336378;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_4700 ^ var1.hashCode() ^ var5 + id_6345 ^ var8 * 718843001 ^ id_4700, 22) ^ id_6345);
            }

            String[] var9 = vanhdgu5huv3(new String(var7));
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
}
