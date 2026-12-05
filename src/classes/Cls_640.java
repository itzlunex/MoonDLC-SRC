package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_640 {
    private final id_1775 Cls_704;
    private final String id_9674;
    private final String id_9675;
    private final float id_6943;
    private final String id_6269;
    private final double id_9676;
    private final double id_0996;
    private final String id_9677;
    private final long Cls_324;
    private static final int Cls_674 = 133731740;
    private static final int id_9033 = -890769429;
    private static final int id_8630 = -1740998181;
    private static final int id_9678 = -893934808;
    private static final int hfqthqazmwz4 = -940937253;
    private static final int guomt5iet8lp = -1143758648;

    public Cls_640(id_1775 var1, String var2, String var3, float var4, String var5, double var6, double var8, String var10) {
        this.Cls_704 = var1;
        this.id_9674 = var2;
        this.id_9675 = var3;
        this.id_6943 = Math.min(1.0F, Math.max(0.0F, var4));
        this.id_6269 = var5;
        this.id_9676 = var6;
        this.id_0996 = var8;
        this.id_9677 = var10;
        this.Cls_324 = System.currentTimeMillis();
    }



    public float id_5370() {
        int var1 = -840201833;
        var1 = Integer.rotateLeft(var1 * -1551225729, 26) ^ 174042402;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1113446078;
        if ((var2 ^ var1) != 1113446078) {
            int var10000 = (-1883873495 ^ var1) + 1709495624;
        }

        return this.id_6943;
    }

    public String id_5363() {
        int var1 = id_6136.id_5638(1919899898);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1667993090;
        if ((var2 ^ var1) != -1667993090) {
            int var10000 = Integer.rotateLeft(-285529852 ^ var1, 16) - -188246345;
        }

        return this.id_9674;
    }

    public String id_5373(boolean var1) {
        int var5 = id_6136.id_5638(-1985682674);
        var5 = System.identityHashCode(this) ^ var5;
        var5 = Integer.rotateLeft((var1 ? 1 : 0) ^ var5, 25);
        int var6 = var5 ^ 1803360863;
        if ((var6 ^ var5) != 1803360863) {
            int var10000 = (Integer.rotateLeft(-489031343 ^ var5, 15) + 2093142026) * -489031343;
            var10000 = (int)(2336056953758083919L ^ var5 ^ 6028212249694956807L);
        }

        int var2 = Math.round(this.id_6943 * Float.intBitsToFloat(Integer.reverse(619315872) ^ 1200117540));
        String var3 = var2 >= Integer.rotateLeft(-1166318086 ^ 981165520, 1)
            ? "§4"
            : (var2 >= -912486269 - -912486329 ? Cls_441("放퀑", FireworkESPModule(-1218195821) ^ -88720350, 1340295336 ^ -1204262143, -1853465045 ^ 1885979142) : "§e");
        StringBuilder var4 = new StringBuilder();
        id_2967(id_9679(var4, "§8[§6Physic".concat("sAuditor§8] ")).append(this.Cls_704.getPrefix()).append(" §8| §f[").append(this.id_9674), "] §7")
            .append(this.id_9675)
            .append(" ")
            .append(var3)
            .append("(")
            .append(var2)
            .append("% conf)§f: ")
            .append(this.id_6269);
        if (var1 && this.id_9677 != null && !this.id_9677.isEmpty()) {
            var4.append(
                    "\n  §8↳ "
                        .concat(
                            Cls_441(
                                "ꋀ啽\uefc5㪥䖣끇試id_9680Ô",
                                id_9681(821132338 ^ -1531779692, 17),
                                Integer.rotateLeft(-1966814721 ^ 1586307202, 18),
                                Integer.rotateLeft(1592270593 ^ 1074912735, 28)
                            )
                        )
                )
                .append(this.id_9677);
        }

        return var4.toString();
    }

    public String id_5011() {
        int var1 = id_6136.id_5638(-1960067187);
        int var2 = var1 ^ -1434850953;
        if ((var2 ^ var1) != -1434850953) {
            int var10000 = (Integer.rotateRight(559044346 ^ var1, 7) + 223750017) * 559044347;
        }

        return this.id_9675;
    }

    private static StringBuilder id_2967(StringBuilder var0, String var1) {
        int var2 = 1861417772;
        var2 = Integer.rotateLeft(var2 * -1848784969, 10) ^ -856739586;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1957850381;
        if ((var3 ^ var2) != 1957850381) {
            int var10000 = (440440353 ^ var2) - 983298168;
        }

        return var0.append(var1);
    }

    private static String id_8128(String var0, int var1, int var2, int var3) {
        int var4 = -1355855471;
        var4 = Integer.rotateLeft(var4 * 147758031, 10) ^ -795544076;
        var4 = Integer.rotateRight(var3 ^ var4, 16);
        int var5 = var4 ^ -655237242;
        if ((var5 ^ var4) != -655237242) {
            int var10000 = (2011076119 ^ var4) - 950497598;
        }

        return Cls_441(var0, var1, var2, var3);
    }

    public double id_9682() {
        int var1 = 1757265433;
        var1 = Integer.rotateLeft(var1 * -1411284371, 20) ^ -508937183;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -184683879;
        if ((var2 ^ var1) != -184683879) {
            int var10000 = (-1673507712 ^ var1) - 1584755572;
        }

        return this.id_9676;
    }

    public String Cls_730() {
        int var1 = id_6136.id_5638(756808320);
        int var2 = var1 ^ 379137097;
        if ((var2 ^ var1) != 379137097) {
            int var10000 = Integer.rotateLeft(998430409 ^ var1, 10) + 959816082;
            var10000 = (int)(-490759369347765425L ^ var1 ^ 907619473374601137L);
        }

        return this.id_6269;
    }

    private static CallSite id_9683(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1595777472;
            var15 = Integer.rotateLeft(var15 * 1316741527, 10) ^ 1610145846;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 20);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 235553151;
            if ((var16 ^ var15) != 235553151) {
                int var10000 = (-1360519361 ^ var15) + 675500512;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_8630 ^ var1.hashCode() ^ var5 + id_9678 + var8 * 840345867) + id_8630) ^ id_9678);
            }

            String[] var9 = Cls_178(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public id_1775 id_2593() {
        int var1 = id_6136.id_5638(511249286);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ 194281409;
        if ((var2 ^ var1) != 194281409) {
            int var10000 = Integer.rotateRight(367883335 ^ var1, 5) - -1407274028;
        }

        return this.Cls_704;
    }

    public String id_9684() {
        int var1 = 1201834558;
        var1 = Integer.rotateLeft(var1 * -2075601257, 20) ^ -1272066950;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 986665981;
        if ((var2 ^ var1) != 986665981) {
            int var10000 = (2104351171 ^ var1) - -254416254;
        }

        return this.id_9677;
    }

    public double id_7554() {
        int var1 = 1136112030;
        var1 = Integer.rotateLeft(var1 * 621630031, 22) ^ 141488347;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2026733511;
        if ((var2 ^ var1) != 2026733511) {
            int var10000 = (997903961 ^ var1) + 1314047117;
        }

        return this.id_0996;
    }

    public long id_9685() {
        int var1 = id_6136.id_5638(309605828);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ -108119375;
        if ((var2 ^ var1) != -108119375) {
            int var10000 = (Integer.rotateLeft(-335933579 ^ var1, 16) - -1750761882) * -335933579;
            var10000 = (int)(2974804885156195151L ^ var1 ^ -4620549069222576320L);
        }

        return this.Cls_324;
    }

    private static String[] Cls_178(String var0) {
        int var5 = id_6136.id_5638(-1572651736);
        int var6 = var5 ^ 1390926669;
        if ((var6 ^ var5) != 1390926669) {
            int var10000 = Integer.rotateLeft(-257628571 ^ var5, 17) - 676693366;
            var10000 = (int)(3609151694846618447L ^ var5 ^ 7908465094122129917L);
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_9681(int var0, int var1) {
        int var2 = 1450180429;
        var2 = Integer.rotateLeft(var2 * -830748329, 18) ^ -1434466806;
        var2 = Integer.rotateLeft(var0 ^ var2, 10);
        int var3 = var2 ^ 569769870;
        if ((var3 ^ var2) != 569769870) {
            int var10000 = (2006581443 ^ var2) + 890842097;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int FireworkESPModule(int var0) {
        int var1 = -1603756574;
        var1 = Integer.rotateLeft(var1 * 1878892187, 25) ^ -1080998392;
        int var2 = var1 ^ 520156916;
        if ((var2 ^ var1) != 520156916) {
            int var10000 = (-1083675882 ^ var1) + -872298034;
        }

        return Integer.reverse(var0);
    }

    private static StringBuilder id_9679(StringBuilder var0, String var1) {
        int var2 = 2114023656;
        var2 = Integer.rotateLeft(var2 * 272647189, 11) ^ -749996257;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 2);
        int var3 = var2 ^ 1105431330;
        if ((var3 ^ var2) != 1105431330) {
            int var10000 = (1071840202 ^ var2) - -428296266;
        }

        return var0.append(var1);
    }

    private static String Cls_441(String var0, int var1, int var2, int var3) {
        int var6 = id_6136.id_5638(590931383);
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 25);
        var6 = Integer.rotateRight(var1 ^ var6, 6);
        int var7 = var6 ^ -369781785;
        if ((var7 ^ var6) != -369781785) {
            int var10000 = (Integer.rotateLeft(-892504496 ^ var6, 12) + -1824591125) * -892504495;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -360229921) + Cls_674 ^ Integer.reverse(var2 + var5 * -72210077), 18) - id_9033);
        }

        return new String(var4);
    }

    private static String[] pgm60wrgq8dk(String var0) {
        return var0.split("\u0004\u0014", -1);
    }

    private static CallSite zwyq47r1u51p(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ hfqthqazmwz4 ^ var1.hashCode() ^ var5 + guomt5iet8lp + var8 * -462883573) + hfqthqazmwz4)
                        ^ guomt5iet8lp
                );
            }

            String[] var9 = pgm60wrgq8dk(new String(var7));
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
}
