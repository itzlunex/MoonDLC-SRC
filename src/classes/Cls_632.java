package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_632 {
    public double id_2930;
    public double id_0517;
    public double id_0852;
    public double id_2929;
    public double id_2931;
    public double id_2932;
    public double id_7446;
    public double id_9608;
    public double id_9470;
    public float id_2935;
    public final float id_9609;
    public final int id_9610;
    public final long id_9611;
    public final HitParticlesModule id_6395;
    private static final int id_7352 = -282524438;
    private static final int id_9612 = -756243428;
    private static final int vp4tefn = -281279448;
    private static final int dt0vsl511y210 = -537899984;

    public Cls_632(HitParticlesModule var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14, float var15, int var16) {
        this.id_6395 = var1;
        this.id_2930 = var2;
        this.id_0517 = var4;
        this.id_0852 = var6;
        this.id_2929 = var2;
        this.id_2931 = var4;
        this.id_2932 = var6;
        this.id_7446 = var8;
        this.id_9608 = var10;
        this.id_9470 = var12;
        this.id_2935 = var14;
        this.id_9609 = var15;
        this.id_9610 = var16;
        this.id_9611 = System.currentTimeMillis();
    }



    private static int id_6761(float var0) {
        int var1 = 1541843517;
        var1 = Integer.rotateLeft(var1 * -617210315, 6) ^ 220647717;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 1135121094;
        if ((var2 ^ var1) != 1135121094) {
            int var10000 = (407779579 ^ var1) + 1261832758;
        }

        return Math.round(var0);
    }

    public Color id_2933(float var1) {
        int var3 = 1349876230;
        var3 = Integer.rotateLeft(var3 * 242226555, 8) ^ 842898621;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 24);
        int var4 = var3 ^ -11860582;
        if ((var4 ^ var3) != -11860582) {
            int var10000 = (-1354858596 ^ var3) - -968891913;
        }

        Color var2 = this.id_6395.id_2915.id_0179()
            ? id_9613(
                (float)(
                        (
                                System.currentTimeMillis() / (-4774804385690036584L ^ -4774804385690036588L)
                                    + this.id_9610 * (1698295401533499786L ^ 1698295401533499780L)
                            )
                            % (-1047276753423953357L ^ -1047276753423953061L)
                    )
                    / Float.intBitsToFloat(-1542104511 - 1616992833),
                Float.intBitsToFloat(Integer.rotateLeft(539446460 ^ -1176578779, 5)),
                1.0F
            )
            : new Color(this.id_6395.id_2908.id_0337().Cls_623(), true);
        return new Color(var2.getRed(), id_9614(var2), var2.getBlue(), Math.max(0, Math.min(Integer.reverse(418057557) ^ -1431250969, id_6761(var2.getAlpha() * var1))));
    }

    public float Cls_789() {
        int var6 = -824139166;
        var6 = Integer.rotateLeft(var6 * -919791787, 28) ^ -451610658;
        var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 22);
        int var7 = var6 ^ 802972143;
        if ((var7 ^ var6) != 802972143) {
            int var10000 = (-516111475 ^ var6) - -1479340413;
        }

        long var1 = System.currentTimeMillis() - this.id_9611;
        long var3 = Math.max(1L, Math.round(this.id_6395.id_2911.id_0175() * id_9615(234442687 + 914403393)));
        float var5 = Math.min(1.0F, (float)var1 / (float)var3);
        return (float)Math.pow(Math.max(0.0F, 1.0F - var5), this.id_6395.id_2914.id_0175());
    }

    private static int id_9614(Color var0) {
        int var1 = -356196815;
        var1 = Integer.rotateLeft(var1 * 569706711, 23) ^ -1395150844;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ 25246266;
        if ((var2 ^ var1) != 25246266) {
            int var10000 = (-347741173 ^ var1) + -232773970;
        }

        return var0.getGreen();
    }

    private static String[] t46erxefub5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_9616(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 127857485;
            var15 = Integer.rotateLeft(var15 * 905887769, 27) ^ 455450760;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 29);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -122732972;
            if ((var16 ^ var15) != -122732972) {
                int var10000 = (-13513447 ^ var15) - 1135894806;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_7352 ^ var1.hashCode() ^ var5 + id_9612 ^ var8 * 2011978763 ^ id_7352, 14) ^ id_9612);
            }

            String[] var9 = id_9617(new String(var7));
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

    public boolean id_2925() {
        this.id_2929 = this.id_2930;
        this.id_2931 = this.id_0517;
        this.id_2932 = this.id_0852;
        this.id_2930 = this.id_2930 + this.id_7446;
        this.id_0517 = this.id_0517 + this.id_9608;
        this.id_0852 = this.id_0852 + this.id_9470;
        this.id_9608 = this.id_9608 - this.id_6395.id_2913.id_0175();
        this.id_7446 *= 0.98;
        this.id_9608 *= 0.98;
        this.id_9470 *= 0.98;
        this.id_2935 = this.id_2935 + this.id_9609 * 0.05F;
        return System.currentTimeMillis() - this.id_9611 >= Math.round(this.id_6395.id_2911.id_0175() * 1000.0F);
    }

    private static CallSite lslp5dvqk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ vp4tefn ^ var1.hashCode() ^ var5 + dt0vsl511y210 + var8 * 491347561) + vp4tefn) ^ dt0vsl511y210
                );
            }

            String[] var9 = t46erxefub5(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] id_9617(String var0) {
        int var5 = 1753491000;
        var5 = Integer.rotateLeft(var5 * 378829209, 17) ^ 1852165136;
        int var6 = var5 ^ 321046784;
        if ((var6 ^ var5) != 321046784) {
            int var10000 = (2074537784 ^ var5) + 1627315030;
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

    private static Color id_9613(float var0, float var1, float var2) {
        int var3 = id_9618.id_9619(1160310762);
        var3 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var3, 12);
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ 302425134;
        if ((var4 ^ var3) != 302425134) {
            int var10000 = Integer.rotateLeft(1462651844 ^ var3, 13) - -1829188617;
        }

        return Color.getHSBColor(var0, var1, var2);
    }

    private static float id_9615(int var0) {
        int var1 = 97965123;
        var1 = Integer.rotateLeft(var1 * -1533341935, 15) ^ -1206567121;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 519949454;
        if ((var2 ^ var1) != 519949454) {
            int var10000 = (455809229 ^ var1) + 953549636;
        }

        return Float.intBitsToFloat(var0);
    }
}
