package us.m0vy.moondlc.m0vyguard;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.SplittableRandom;
import java.util.concurrent.CancellationException;

public final class Cls_191 {
    private static final int id_3651 = 24;
    private static final int id_3652 = 2;
    private static final int id_3653 = 50;
    private static final int id_3654 = 30000;
    private static final int id_3655 = 64;
    private static final int id_3656 = 7;
    private final float[] id_3657;
    private final float[] id_3658;
    private final float[] id_3659;
    private final float[] CustomFogModule;
    private final float[] id_3660;
    private final float[] id_0748;
    private final int id_3661;
    private final int id_3662;
    private final float id_3663;
    private final float id_3664;
    private final float id_3665;
    private final float id_3666;
    private static final int id_3667 = -111713497;
    private static final int id_3668 = 829638157;
    private static final int id_1223 = -905190259;
    private static final int id_3669 = -688701026;
    private static final int an68lhxfm = -750254052;
    private static final int wpk5xk7kdy68r = -1049728295;

    private Cls_191(float[] var1, float[] var2, float[] var3, float[] var4, float[] var5, float[] var6, int var7, int var8, float var9, float var10, float var11) {
        this.id_3657 = var1;
        this.id_3658 = var2;
        this.id_3659 = var3;
        this.CustomFogModule = var4;
        this.id_3660 = var5;
        this.id_0748 = var6;
        this.id_3661 = var7;
        this.id_3662 = var8;
        this.id_3663 = var9;
        this.id_3664 = var10;
        this.id_3665 = var11;
        float var12 = 1.0F - (float)Math.exp(-var7 / Float.intBitsToFloat(-701476851 ^ -1832234995));
        float var13 = Cls_033(
            1.0F - (float)Math.sqrt(Math.max(0.0F, var9)) * Float.intBitsToFloat(Integer.reverse(-2055703230) ^ 2101901511),
            Float.intBitsToFloat(Integer.reverse(-124046700) ^ 385881554),
            1.0F
        );
        this.id_3666 = Math.min(Float.intBitsToFloat(Integer.rotateLeft(759133772 ^ -273618439, 17)), var12 * var13);
    }



    public int id_3670() {
        int var1 = id_3671.id_1867(-752093606);
        int var2 = var1 ^ 917714621;
        if ((var2 ^ var1) != 917714621) {
            int var10000 = Integer.rotateRight(-442973977 ^ var1, 15) - -774046924;
        }

        return this.id_3661;
    }

    private static String id_3672(String var0, int var1, int var2, int var3) {
        int var4 = -586208411;
        var4 = Integer.rotateLeft(var4 * 342355499, 26) ^ 1999060668;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 10);
        var4 = Integer.rotateLeft(var1 ^ var4, 9);
        int var5 = var4 ^ 666050534;
        if ((var5 ^ var4) != 666050534) {
            int var10000 = (-88329085 ^ var4) - 511887668;
        }

        return Cls_145(var0, var1, var2, var3);
    }

    public static Cls_191 id_3673(DataInput var0) throws IOException {
        int var14 = 781001466;
        var14 = Integer.rotateLeft(var14 * -1603452709, 16) ^ -453575501;
        int var15 = var14 ^ -1806584431;
        if ((var15 ^ var14) != -1806584431) {
            int var10000 = (-1159948437 ^ var14) + 534895290;
        }

        int var1 = var0.readInt();
        int var2 = var0.readInt();
        if (var1 == Integer.rotateLeft(-1610861134 ^ -1610680910, 19) && var2 == (id_3674(-183399621) ^ -590247753)) {
            float[] var3 = id_3675(var0, Integer.rotateLeft(72871391 ^ 75230687, 15));
            float[] var4 = id_3676(var0, Integer.rotateLeft(1670726200 ^ 1669546552, 16));
            float[] var5 = Cls_548(var0, 46510802 - 46510274);
            float[] var6 = id_3675(var0, Integer.reverse(-508968639) ^ -2105305697);
            float[] var7 = id_3347(var0, Integer.rotateLeft(345931105 ^ 396262753, 12));
            float[] var8 = id_3677(var0, 2);
            int var9 = var0.readInt();
            int var10 = var0.readInt();
            float var11 = var0.readFloat();
            float var12 = var0.readFloat();
            float var13 = var0.readFloat();
            if (var9 >= 0
                && var10 >= 0
                && Float.isFinite(var11)
                && !(var11 < 0.0F)
                && Float.isFinite(var12)
                && !(var12 <= 0.0F)
                && Float.isFinite(var13)
                && !(var13 <= 0.0F)) {
                return new Cls_191(var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
            } else {
                throw new IOException(
                    Cls_145(
                            "頦堊᠗\ud817預堕᠑\ud845頫堀᠐\ud817頊塅",
                            Integer.rotateLeft(-684832012 ^ -1404104256, 10),
                            id_3678(1006669483 ^ -1161114153, 12),
                            Integer.rotateLeft(-657451418 ^ -1130059250, 27)
                        )
                        .concat("model metadata")
                );
            }
        } else {
            throw new IOException("Unsupported Neuro model architecture");
        }
    }

    public void id_3679(DataOutput var1) throws IOException {
        int var2 = -822942529;
        var2 = Integer.rotateLeft(var2 * -1171554575, 11) ^ -1658445117;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 9);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -859695818;
        if ((var3 ^ var2) != -859695818) {
            int var10000 = (36761993 ^ var2) + -854165162;
        }

        var1.writeInt(Integer.reverse(-88514654) ^ 1174052169);
        var1.writeInt(-1600986625 ^ -1600986649);
        id_3680(var1, this.id_3657);
        id_3680(var1, this.id_3658);
        id_3680(var1, this.id_3659);
        id_3681(var1, this.CustomFogModule);
        id_3141(var1, this.id_3660);
        id_3680(var1, this.id_0748);
        var1.writeInt(this.id_3661);
        var1.writeInt(this.id_3662);
        var1.writeFloat(this.id_3663);
        var1.writeFloat(this.id_3664);
        var1.writeFloat(this.id_3665);
    }

    private static float[] id_3682(Cls_505 var0) {
        int var1 = -1876049282;
        var1 = Integer.rotateLeft(var1 * 89283035, 3) ^ -156461185;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 22);
        int var2 = var1 ^ -233346040;
        if ((var2 ^ var1) != -233346040) {
            int var10000 = (1648012918 ^ var1) + 1508297073;
        }

        return var0.id_3683();
    }

    private static float[] Cls_548(DataInput var0, int var1) {
        int var2 = 1130669149;
        var2 = Integer.rotateLeft(var2 * 1800218397, 16) ^ 1010012807;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 12);
        var2 = Integer.rotateLeft(var1 ^ var2, 8);
        int var3 = var2 ^ -681667584;
        if ((var3 ^ var2) != -681667584) {
            int var10000 = (-1808125859 ^ var2) + -1521346832;
        }

        try { return id_3675(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    public float id_1081() {
        int var1 = id_3671.id_1867(-340650165);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1758188253;
        if ((var2 ^ var1) != -1758188253) {
            int var10000 = Integer.rotateLeft(2089171560 ^ var1, 18) + 413053395;
        }

        return this.id_3665;
    }

    private static void id_3684(int[] var0, int var1, SplittableRandom var2) {
        try {
            int var6 = 1942659602;
            var6 = Integer.rotateLeft(var6 * -1449377505, 28) ^ 2096725266;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = var1 ^ var6;
            int var7 = var6 ^ 1135837968;
            if ((var7 ^ var6) != 1135837968) {
                int var10000 = (813244674 ^ var6) + 1605433907;
            }

            if ((448 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_3685();
        }

        for (int var3 = var1 - 1; var3 > 0; var3--) {
            int var4 = var2.nextInt(var3 + 1);
            int var5 = var0[var3];
            var0[var3] = var0[var4];
            var0[var4] = var5;
        }
    }

    private static void id_3681(DataOutput var0, float[] var1) {
        int var2 = 1702302126;
        var2 = Integer.rotateLeft(var2 * -548576837, 11) ^ 957679472;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 29);
        int var3 = var2 ^ 2018332955;
        if ((var3 ^ var2) != 2018332955) {
            int var10000 = (490356917 ^ var2) - 1194757572;
        }

        try { id_3680(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static String[] ljh82ul8l73t81(String var0) {
        return var0.split("\u0001\u000f", -1);
    }

    private static CallSite l1g1gimsk6yasl(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ an68lhxfm ^ var1.hashCode() ^ var5 + wpk5xk7kdy68r ^ var8 * 568652279 ^ an68lhxfm, 3)
                        ^ wpk5xk7kdy68r
                );
            }

            String[] var9 = ljh82ul8l73t81(new String(var7));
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

    private static void id_3680(DataOutput var0, float[] var1) throws IOException {
        int var6 = -585429531;
        var6 = Integer.rotateLeft(var6 * 1954534283, 28) ^ 532010280;
        int var7 = var6 ^ -1762209053;
        if ((var7 ^ var6) != -1762209053) {
            int var10000 = (1273880326 ^ var6) - 1696281386;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var0.writeInt(var1.length);

        for (float var5 : var1) {
            var0.writeFloat(var5);
        }
    }

    private static float id_3686(
        List var0,
        int[] var1,
        int var2,
        int var3,
        float[] var4,
        float[] var5,
        float[] var6,
        float[] var7,
        float[] var8,
        float[] var9,
        float[] var10,
        float[] var11
    ) {
        int var12 = -1232892040;
        var12 = Integer.rotateLeft(var12 * -438201003, 19) ^ 426894364;
        var12 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var12;
        var12 = Integer.rotateLeft((var6 != null ? System.identityHashCode(var6) : 0) ^ var12, 15);
        int var13 = var12 ^ -445428190;
        if ((var13 ^ var12) != -445428190) {
            int var10000 = (1408287066 ^ var12) - -147763900;
        }

        return id_3550(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
    }

    private static float[] id_3347(DataInput var0, int var1) {
        int var2 = id_3671.id_1867(1799945226);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 14);
        int var3 = var2 ^ -1124828779;
        if ((var3 ^ var2) != -1124828779) {
            int var10000 = (Integer.rotateRight(-675510881 ^ var2, 13) - 607243644) * -675510881;
        }

        try { return id_3675(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static String Cls_145(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -943691203;
            var6 = Integer.rotateLeft(var6 * 1163092723, 15) ^ -2094074984;
            var6 = var1 ^ var6;
            var6 = var2 ^ var6;
            int var7 = var6 ^ -1726610067;
            if ((var7 ^ var6) != -1726610067) {
                int var10000 = (1591111504 ^ var6) + 445044587;
            }

            if ((919 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1734992059) + var5 ^ id_3667, 18) ^ var2 + id_3668);
        }

        return new String(var4);
    }

    public float id_3687() {
        int var1 = id_3671.id_1867(-1748309472);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 405764084;
        if ((var2 ^ var1) != 405764084) {
            int var10000 = (Integer.rotateLeft(-1880777260 ^ var1, 4) - 1898691559) * -1880777259;
        }

        return this.id_3666;
    }

    private static float Cls_033(float var0, float var1, float var2) {
        int var3 = id_3671.id_1867(1156737356);
        var3 = Float.floatToIntBits(var0) ^ var3;
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ 1116723275;
        if ((var4 ^ var3) != 1116723275) {
            int var10000 = Integer.rotateRight(108900615 ^ var3, 3) - -845803756;
        }

        return Math.max(var1, Math.min(var2, var0));
    }

    private static int id_3688(int var0) {
        int var1 = 151779534;
        var1 = Integer.rotateLeft(var1 * 1295215107, 9) ^ 1151499438;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1338569973;
        if ((var2 ^ var1) != -1338569973) {
            int var10000 = (-1187187771 ^ var1) - 1913447959;
        }

        return Integer.reverse(var0);
    }

    private static String id_3689(String var0, String var1) {
        int var2 = id_3671.id_1867(-1702129901);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 12);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ 1404093631;
        if ((var3 ^ var2) != 1404093631) {
            int var10000 = Integer.rotateLeft(-918860884 ^ var2, 12) - 1653328143;
        }

        return var0.concat(var1);
    }

    private static String id_3690(String var0, int var1, int var2, int var3) {
        int var4 = id_3671.id_1867(-345125520);
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1701896653;
        if ((var5 ^ var4) != -1701896653) {
            int var10000 = Integer.rotateRight(1910690627 ^ var4, 17) + -824888232;
        }

        return Cls_145(var0, var1, var2, var3);
    }

    private static int id_3678(int var0, int var1) {
        int var2 = -766677292;
        var2 = Integer.rotateLeft(var2 * 657365077, 14) ^ -898098511;
        var2 = var0 ^ var2;
        var2 = Integer.rotateLeft(var1 ^ var2, 13);
        int var3 = var2 ^ -605664041;
        if ((var3 ^ var2) != -605664041) {
            int var10000 = (162210307 ^ var2) + 790335355;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_3691(int var0) {
        int var1 = -889399962;
        var1 = Integer.rotateLeft(var1 * 496693933, 7) ^ -328707152;
        int var2 = var1 ^ 487720500;
        if ((var2 ^ var1) != 487720500) {
            int var10000 = (-672214190 ^ var1) + 443937326;
        }

        return Float.intBitsToFloat(var0);
    }

    private static void id_3692(float[] var0, float[] var1, id_3693 var2, int var3, float var4, long var5, float var7) {
        int var8 = 749793532;
        var8 = Integer.rotateLeft(var8 * 1935949113, 17) ^ -1647742841;
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        var8 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var8;
        int var9 = var8 ^ 26080072;
        if ((var9 ^ var8) != 26080072) {
            int var10000 = (758973364 ^ var8) + -1241579755;
        }

        id_3694(var0, var1, var2, var3, var4, var5, var7);
    }

    private static void id_3685() {
        int var0 = -741331367;
        var0 = Integer.rotateLeft(var0 * 1749882595, 9) ^ -501342856;
        int var1 = var0 ^ -2124974779;
        if ((var1 ^ var0) != -2124974779) {
            int var10000 = (1384602396 ^ var0) - -1808609086;
        }

        Cls_834.id_0022();
    }

    private static void id_2721(Object var0, int var1, Object var2, int var3, int var4) {
        int var5 = id_3671.id_1867(2123020543);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        var5 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var5;
        int var6 = var5 ^ 1885556874;
        if ((var6 ^ var5) != 1885556874) {
            int var10000 = (Integer.rotateLeft(250210421 ^ var5, 4) - -760167066) * 250210421;
            var10000 = (int)(-3721303391371728049L ^ var5 ^ 8205702669528479079L);
        }

        System.arraycopy(var0, var1, var2, var3, var4);
    }

    private static float[] id_3677(DataInput var0, int var1) {
        int var2 = id_3671.id_1867(432271745);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 5);
        var2 = Integer.rotateRight(var1 ^ var2, 2);
        int var3 = var2 ^ -71629581;
        if ((var3 ^ var2) != -71629581) {
            int var10000 = (Integer.rotateRight(-495389326 ^ var2, 15) + 1896044553) * -495389325;
        }

        try { return id_3675(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static int id_2298(int var0, int var1) {
        int var2 = -1466094784;
        var2 = Integer.rotateLeft(var2 * -172594903, 20) ^ 722994328;
        var2 = Integer.rotateRight(var0 ^ var2, 14);
        var2 = Integer.rotateLeft(var1 ^ var2, 12);
        int var3 = var2 ^ 1425086590;
        if ((var3 ^ var2) != 1425086590) {
            int var10000 = (-60017858 ^ var2) + 1235376011;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_3674(int var0) {
        int var1 = -873904536;
        var1 = Integer.rotateLeft(var1 * 790993469, 26) ^ 1567700374;
        var1 = Integer.rotateRight(var0 ^ var1, 21);
        int var2 = var1 ^ 1856926906;
        if ((var2 ^ var1) != 1856926906) {
            int var10000 = (-1522060590 ^ var1) + -1822364612;
        }

        return Integer.reverse(var0);
    }

    private static void id_3695(int[] var0, int var1, SplittableRandom var2) {
        int var3 = id_3671.id_1867(-1526906121);
        var3 = var1 ^ var3;
        int var4 = var3 ^ 1857869681;
        if ((var4 ^ var3) != 1857869681) {
            int var10000 = Integer.rotateRight(-901671546 ^ var3, 12) - -2108769675;
        }

        id_3684(var0, var1, var2);
    }

    private static String id_3696(String var0, String var1) {
        int var2 = 710015449;
        var2 = Integer.rotateLeft(var2 * -2108321737, 12) ^ -699381037;
        int var3 = var2 ^ 1168839221;
        if ((var3 ^ var2) != 1168839221) {
            int var10000 = (1878715372 ^ var2) + 335536662;
        }

        return var0.concat(var1);
    }

    private static void id_3697(Object var0, int var1, Object var2, int var3, int var4) {
        int var5 = 304066226;
        var5 = Integer.rotateLeft(var5 * 295617547, 5) ^ 1567158927;
        var5 = var1 ^ var5;
        var5 = var3 ^ var5;
        int var6 = var5 ^ -1463158531;
        if ((var6 ^ var5) != -1463158531) {
            int var10000 = (-1160358321 ^ var5) - -294015422;
        }

        System.arraycopy(var0, var1, var2, var3, var4);
    }

    private static float id_3698(int var0) {
        int var1 = 1999903872;
        var1 = Integer.rotateLeft(var1 * 631018165, 24) ^ 414931213;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1363571761;
        if ((var2 ^ var1) != 1363571761) {
            int var10000 = (645032113 ^ var1) + -1502549612;
        }

        return Float.intBitsToFloat(var0);
    }

    private static void id_3699(float[] var0, float[] var1, id_3693 var2, int var3, float var4, long var5, float var7) {
        int var8 = 1673471262;
        var8 = Integer.rotateLeft(var8 * -1394600553, 25) ^ 1214204328;
        var8 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var8, 28);
        var8 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var8;
        int var9 = var8 ^ 604451676;
        if ((var9 ^ var8) != 604451676) {
            int var10000 = (1203246658 ^ var8) - -1877791451;
        }

        id_3694(var0, var1, var2, var3, var4, var5, var7);
    }

    private static String[] id_3700(String var0) {
        int var5 = 1915955862;
        var5 = Integer.rotateLeft(var5 * 1325589925, 14) ^ 800437942;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -162355788;
        if ((var6 ^ var5) != -162355788) {
            int var10000 = (-2073981150 ^ var5) - -302481008;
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

    private static float[] id_3676(DataInput var0, int var1) {
        int var2 = 115491385;
        var2 = Integer.rotateLeft(var2 * -1803774193, 18) ^ -970350212;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 4);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -2093310800;
        if ((var3 ^ var2) != -2093310800) {
            int var10000 = (-2049384823 ^ var2) + 1001645110;
        }

        try { return id_3675(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static String id_3701(String var0, int var1, int var2, int var3) {
        int var4 = 408015562;
        var4 = Integer.rotateLeft(var4 * 1262749767, 26) ^ -502635113;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 822329844;
        if ((var5 ^ var4) != 822329844) {
            int var10000 = (693244734 ^ var4) - 1506292709;
        }

        return Cls_145(var0, var1, var2, var3);
    }

    private static int id_3702(int var0, int var1) {
        int var2 = id_3671.id_1867(572973408);
        var2 = var0 ^ var2;
        int var3 = var2 ^ 289776885;
        if ((var3 ^ var2) != 289776885) {
            int var10000 = (Integer.rotateLeft(862143893 ^ var2, 9) - 1029901382) * 862143893;
            var10000 = (int)(-1021776532981093553L ^ var2 ^ 3035570297307156082L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_3703(int var0) {
        int var1 = id_3671.id_1867(600843418);
        var1 = Integer.rotateLeft(var0 ^ var1, 4);
        int var2 = var1 ^ 1084108010;
        if ((var2 ^ var1) != 1084108010) {
            int var10000 = (Integer.rotateLeft(1666058352 ^ var1, 15) + 181445835) * 1666058353;
        }

        return Integer.reverse(var0);
    }

    private static void id_3704() {
        int var0 = id_3671.id_1867(-638757414);
        int var1 = var0 ^ 410553448;
        if ((var1 ^ var0) != 410553448) {
            int var10000 = (Integer.rotateRight(-1047144014 ^ var0, 11) + 1971518409) * -1047144013;
        }

        id_3705();
    }

    private static int Cls_036(int var0) {
        int var1 = 1428256163;
        var1 = Integer.rotateLeft(var1 * -1782112227, 11) ^ -873324986;
        int var2 = var1 ^ -944052984;
        if ((var2 ^ var1) != -944052984) {
            int var10000 = (-1835298645 ^ var1) - 1880094024;
        }

        return Integer.reverse(var0);
    }

    private static int id_3706(int var0, int var1) {
        int var2 = 1107696812;
        var2 = Integer.rotateLeft(var2 * 950428537, 22) ^ 1078843920;
        var2 = var0 ^ var2;
        var2 = Integer.rotateLeft(var1 ^ var2, 18);
        int var3 = var2 ^ 1122931866;
        if ((var3 ^ var2) != 1122931866) {
            int var10000 = (15239222 ^ var2) - -1317498288;
        }

        return Math.min(var0, var1);
    }

    private static boolean id_3707(float var0) {
        int var1 = 1574192926;
        var1 = Integer.rotateLeft(var1 * 81509401, 21) ^ 1072822588;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 58770175;
        if ((var2 ^ var1) != 58770175) {
            int var10000 = (1582597601 ^ var1) - 1601106733;
        }

        return Float.isFinite(var0);
    }

    private static float id_3708(int var0) {
        int var1 = 1756232098;
        var1 = Integer.rotateLeft(var1 * 184977979, 17) ^ 1002190328;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1160178523;
        if ((var2 ^ var1) != 1160178523) {
            int var10000 = (764089081 ^ var1) - -947801053;
        }

        return Float.intBitsToFloat(var0);
    }

    private static void id_3141(DataOutput var0, float[] var1) {
        int var2 = id_3671.id_1867(-2054751794);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -691220059;
        if ((var3 ^ var2) != -691220059) {
            int var10000 = Integer.rotateRight(1397368939 ^ var2, 13) + 442008624;
        }

        try { id_3680(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static CallSite id_2596(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 620681104;
            var15 = Integer.rotateLeft(var15 * -1246351275, 17) ^ -134715622;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 2);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 6);
            int var16 = var15 ^ -2033351747;
            if ((var16 ^ var15) != -2033351747) {
                int var10000 = (-1573694419 ^ var15) + -718177912;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_1223 ^ var1.hashCode()) + var5 + id_3669 + var8 ^ id_1223, 18) + id_3669);
            }

            String[] var9 = id_3700(new String(var7));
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

    public void id_3709(float[] var1, float[] var2, float[] var3) {
        int var4 = 0;
        float var5 = 0.0F;
        int var6 = 0;
        int var7 = 0;
        float var8 = 0.0F;
        int var11 = 0;
        int var9 = -1638201180;
        var9 = Integer.rotateLeft(var9 * 886922431, 12) ^ -1448531608;
        var9 = Integer.rotateRight(System.identityHashCode(this) ^ var9, 14);
        var9 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var9;
        int var10 = -2078180708 + var9;

        while (true) {
            switch (var10 - var9) {
                case -2078180708:
                    int var135 = (Integer.rotateRight(-765509293 ^ var9, 13) + 2112260168) * -765509293;
                    if (var1.length != -520817421 - -520817443) {
                        var10 = -1675793575 + var9 + -1285480184 - -1285480184;
                        var135 = Integer.rotateRight(112047118 ^ var9, 3) - -748262163;
                    } else {
                        try {
                            var10 = -256356753 + var9 ^ 1967417707 ^ 1967417707;
                        } catch (NoSuchElementException var25) {
                            var10 = Integer.reverse(Integer.reverse(-256356753 + var9));
                        }
                    }
                    break;
                case -2058118679:
                    int var132 = Integer.rotateRight(1355036134 ^ var9, 13) - -870308331;
                    var3[var4] = (float)Math.tanh(var5);
                    var4++;
                    var132 = (int)(-6310444152290005954L ^ var9 ^ 7315045446380616968L);
                    var10 = 965983991 + var9;
                    var132 = (int)(-322173948152940852L ^ var9 ^ 3202160872763841247L);
                    var10 = Integer.reverse(Integer.reverse(-269177986 + var9));
                    break;
                case -2003157098:
                    int var130 = Integer.rotateRight(2016136743 ^ var9, 18) - -1851025932;
                    var5 += this.id_3660[var6 + var7] * var2[var7];
                    var7++;
                    var10 = -828190414 + var9;
                    var130 = (Integer.rotateLeft(1616805460 ^ var9, 15) - -1345393817) * 1616805461;
                    var10 = (int)(793931903 + var9 ^ -2981750497701996082L ^ -2981750497701996082L);
                    var11 -= 4;
                    break;
                case -1928831276:
                    int var125 = Integer.rotateLeft(-1416785824 ^ var9, 8) + -897443109;
                    var10 = (int)(-1037234972 + var9 ^ -1336510421291412909L ^ -1336510421291412909L);
                    var125 = (Integer.rotateLeft(955300317 ^ var9, 10) - -377216770) * 955300317;
                    var125 = (int)(-413741964256285873L ^ var9 ^ -3264965581384165035L);
                    var125 = (int)(-461414288786151282L ^ var9 ^ -8557822759349362976L);
                    var10 = 1019457667 + var9 ^ 871243515 ^ 871243515;
                    var125 = (int)(6780109785977394053L ^ var9 ^ 7974689777606529534L);
                    var10 = -2078180708 + var9 ^ 361262492 ^ 361262492;
                    var11--;
                    break;
                case -1894737657:
                    int var121 = Integer.rotateLeft(-2024957879 ^ var9, 3) + 1724059666;
                    var121 = (int)(5043809980190616399L ^ var9 ^ -7955464593290484177L);
                    var10 = (int)(-1240217220 + var9 ^ -2964186167916089748L ^ -2964186167916089748L);
                    var121 = (Integer.rotateLeft(663754324 ^ var9, 7) - -825207961) * 663754325;
                    var10 = -2078180708 + var9 ^ -1031211224 ^ -1031211224;
                    var121 = Integer.rotateLeft(922445740 ^ var9, 9) - -1395708657;
                    var11 += 4;
                    break;
                case -1831269495:
                    int var120 = (Integer.rotateRight(-1167146250 ^ var9, 10) - -1748550907) * -1167146249;
                    var5 = this.id_0748[var4];
                    var6 = var4 * (-332308429 + 332308453);
                    var7 = 0;

                    try {
                        var11 -= 5;
                        var10 = 793931903 + var9 + -626927557 - -626927557;
                    } catch (IllegalStateException var23) {
                        var10 = 793931903 + var9;
                    }

                    var11 += 3;
                    break;
                case -1675793575:
                    int var119 = Integer.rotateRight(864402543 ^ var9, 9) - 1099919532;
                    throw new IllegalArgumentException("Invalid Neuro inf".concat("erence buffer size"));
                case -1226270973:
                    int var116 = Integer.rotateRight(-1765908249 ^ var9, 5) - 1164663604;
                    var116 = (int)(4245366014843391174L ^ var9 ^ -2397221011613558780L);
                    var10 = -2083491888 + var9;
                    var116 = (int)(1623298810207329387L ^ var9 ^ -4168809596977053473L);
                    var10 = -2078180708 + var9;
                    var11 += 3;
                    break;
                case -1056920396:
                    int var115 = (Integer.rotateLeft(-1346283564 ^ var9, 8) - 1288126951) * -1346283563;

                    try {
                        if ((5935269227352600621L ^ var9 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var10 = -2078180708 + var9 + -990645533 - -990645533;
                    } catch (NoSuchElementException var19) {
                        var10 = -2078180708 + var9 ^ 1701502126 ^ 1701502126;
                    }

                    var11++;
                    break;
                case -1004450058:
                    int var113 = Integer.rotateRight(-2013315509 ^ var9, 3) + 2084973136;
                    var10 = 116042331 + var9;
                    var113 = Integer.rotateLeft(2000662184 ^ var9, 17) + 1964230035;

                    try {
                        var10 = (int)(-2078180708 + var9 ^ 4424866851599286915L ^ 4424866851599286915L);
                    } catch (NoSuchElementException var13) {
                        var10 = -2078180708 + var9;
                    }

                    var11++;
                    break;
                case -818246285:
                    int var110 = (Integer.rotateLeft(811317849 ^ var9, 9) + -545705982) * 811317849;
                    var110 = (int)(-943200226559857841L ^ var9 ^ -3046540999456700413L);
                    var10 = -518800193 + var9;
                    var110 = Integer.rotateRight(1885380299 ^ var9, 17) + -1609508400;

                    try {
                        var11 += 4;
                        var10 = -2078180708 + var9 + -942688060 - -942688060;
                    } catch (UnsupportedOperationException var21) {
                        var10 = (int)(-2078180708 + var9 ^ -5671119621732143809L ^ -5671119621732143809L);
                    }

                    var11 -= 2;
                    break;
                case -697402986:
                    int var108 = Integer.rotateRight(-441348125 ^ var9, 15) + -723645512;
                    var10 = (int)(-1509873584 + var9 ^ 5607093213485219881L ^ 5607093213485219881L);
                    var108 = (Integer.rotateRight(221628786 ^ var9, 4) + -1646197751) * 221628787;

                    try {
                        var10 = -2078180708 + var9;
                    } catch (NoSuchElementException var20) {
                        var10 = -2078180708 + var9 ^ -376566615 ^ -376566615;
                    }

                    var11 += 3;
                    break;
                case -546345741:
                    int var106 = Integer.rotateRight(1242987751 ^ var9, 12) - -48840908;
                    if (var4 >= id_3702(374413754 ^ 273750458, 10)) {
                        var10 = -538557302 + var9;
                        var106 = Integer.rotateRight(1520528011 ^ var9, 14) + -35027440;
                    } else {
                        try {
                            var11--;
                            if ((8184573179838259813L ^ var9 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var10 = 10798626 + var9;
                        } catch (UnsupportedOperationException var24) {
                            var10 = 10798626 + var9 + -1849408336 - -1849408336;
                        }

                        var11++;
                    }
                    break;
                case -538557302:
                    int var105 = (Integer.rotateLeft(-1168083624 ^ var9, 10) + -1777609501) * -1168083623;
                    var4 = 0;

                    try {
                        var11 += 5;
                        if ((-7467899364645230891L ^ var9 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var10 = -269177986 + var9 ^ -2053028281 ^ -2053028281;
                    } catch (UnsupportedOperationException var27) {
                        var10 = (int)(-269177986 + var9 ^ 3200355147958610727L ^ 3200355147958610727L);
                    }

                    var11 += 3;
                    break;
                case -407517596:
                    int var104 = (Integer.rotateLeft(-92405736 ^ var9, 18) + 1503633955) * -92405735;
                    var8 = (var1[var7] - this.id_3657[var7]) * this.id_3658[var7];
                    var5 += this.id_3659[var6 + var7] * var8;
                    var7++;

                    try {
                        var11++;
                        var10 = 1217566488 + var9;
                    } catch (ArithmeticException var22) {
                        var10 = (int)(1217566488 + var9 ^ 9146411867407853393L ^ 9146411867407853393L);
                    }

                    var11 -= 2;
                    break;
                case -269177986:
                    int var102 = (Integer.rotateLeft(-1253392036 ^ var9, 9) - -127202977) * -1253392035;
                    if (var4 < 2) {
                        try {
                            var11 -= 2;
                            var10 = -1831269495 + var9 + 1534126793 - 1534126793;
                        } catch (IllegalStateException var29) {
                            var10 = -1831269495 + var9;
                        }
                    } else {
                        var102 = (int)(2704978335895265434L ^ var9 ^ -315598424331000123L);
                        var10 = Integer.reverse(Integer.reverse(161407075 + var9));
                        var11 -= 2;
                    }
                    break;
                case -256356753:
                    int var100 = Integer.rotateLeft(1116766592 ^ var9, 11) + 333270459;
                    if (var2.length >= 1767933879 + -1767933855) {
                        try {
                            var10 = 402957493 + var9;
                        } catch (IllegalArgumentException var26) {
                            var10 = 402957493 + var9 + -524986887 - -524986887;
                        }
                    } else {
                        var10 = (int)(460988901 + var9 ^ 3838340550003981661L ^ 3838340550003981661L);
                        var100 = Integer.rotateRight(2075598310 ^ var9, 18) - -7717355;
                        var10 = (int)(-1675793575 + var9 ^ 3594469823037607157L ^ 3594469823037607157L);
                        var11--;
                    }
                    break;
                case 2217331:
                    int var98 = (Integer.rotateRight(-2099876646 ^ var9, 3) + -598422111) * -2099876645;
                    var10 = (int)(811809335 + var9 ^ -2034559756314371751L ^ -2034559756314371751L);
                    var98 = (Integer.rotateRight(2030656471 ^ var9, 18) - -1400914364) * 2030656471;
                    var10 = (int)(-2078180708 + var9 ^ -6862128847130827709L ^ -6862128847130827709L);
                    var11 -= 5;
                    break;
                case 10798626:
                    int var97 = Integer.rotateLeft(-509424212 ^ var9, 15) - 1460963087;
                    var5 = this.CustomFogModule[var4];
                    var6 = var4 * id_2298(-698365405 ^ -1906324957, 6);
                    var7 = 0;

                    try {
                        var11 += 4;
                        if ((93265276078472165L ^ var9 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var10 = 1217566488 + var9 + 1501621539 - 1501621539;
                    } catch (ArithmeticException var30) {
                        var10 = 1217566488 + var9 ^ 2085133222 ^ 2085133222;
                    }

                    var11 += 5;
                    break;
                case 161407075:
                    int var95 = Integer.rotateLeft(-1247201083 ^ var9, 9) - 64716566;
                    var95 = (int)(8582619507448933199L ^ var9 ^ -3422591568342072346L);
                    return;
                case 402957493:
                    int var92 = Integer.rotateRight(923822594 ^ var9, 9) + -1353026183;
                    if (var3.length < 2) {
                        var92 = (int)(-8796055686837321884L ^ var9 ^ -4712612731114576371L);
                        var10 = -1329744840 + var9 + 417405482 - 417405482;
                        var92 = (int)(3174184259959664809L ^ var9 ^ 1366958638298953160L);
                        var10 = (int)(-1675793575 + var9 ^ 3118101111320435730L ^ 3118101111320435730L);
                        var11 += 3;
                    } else {
                        try {
                            var11 += 3;
                            if ((3642463222591871295L ^ var9 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var10 = 551622079 + var9;
                        } catch (IllegalArgumentException var28) {
                            var10 = Integer.reverse(Integer.reverse(551622079 + var9));
                        }

                        var11 -= 5;
                    }
                    break;
                case 427938729:
                    int var89 = (Integer.rotateLeft(-305869191 ^ var9, 16) + -818765854) * -305869191;
                    var89 = (int)(3420026812876778319L ^ var9 ^ 4465463178997396285L);
                    var10 = Integer.reverse(Integer.reverse(850378316 + var9));
                    var89 = (Integer.rotateRight(93001206 ^ var9, 3) - -1338685435) * 93001207;
                    var10 = -2078180708 + var9 + 23718713 - 23718713;
                    break;
                case 483132412:
                    int var88 = (Integer.rotateLeft(2046549684 ^ var9, 18) - -908224761) * 2046549685;

                    try {
                        var11 -= 4;
                        if ((-1369418091789248139L ^ var9 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var10 = -2078180708 + var9;
                    } catch (IllegalStateException var16) {
                        var10 = -2078180708 + var9;
                    }
                    break;
                case 551622079:
                    int var86 = Integer.rotateRight(41796334 ^ var9, 3) - 1368930829;
                    var4 = 0;
                    var10 = -1033494549 + var9 ^ -1190538143 ^ -1190538143;
                    var86 = Integer.rotateRight(-1911774773 ^ var9, 4) + 937768656;
                    var10 = -546345741 + var9 ^ 154352746 ^ 154352746;
                    var11--;
                    break;
                case 646857136:
                    int var83 = Integer.rotateRight(-1588645138 ^ var9, 7) - -1930114547;
                    var83 = (int)(6754207468125851270L ^ var9 ^ 8836226772441437862L);
                    var10 = -761413798 + var9 ^ 243164122 ^ 243164122;
                    var83 = (int)(-3830063805130222607L ^ var9 ^ 4609087805287839840L);
                    var10 = Integer.reverse(Integer.reverse(-2078180708 + var9));
                    break;
                case 718338352:
                    int var78 = Integer.rotateLeft(-327013055 ^ var9, 16) + -1474225638;
                    var78 = (int)(3328304693894245199L ^ var9 ^ -321863224897441360L);
                    var10 = -662205120 + var9 + -664344244 - -664344244;
                    var78 = (Integer.rotateLeft(1372852189 ^ var9, 13) - -318010626) * 1372852189;
                    var78 = (int)(-7825389318396646577L ^ var9 ^ -4706117462142711012L);
                    var78 = (int)(-2072178218362747763L ^ var9 ^ -5424723274104018003L);
                    var10 = -2078180708 + var9 ^ 698252727 ^ 698252727;
                    var11 += 5;
                    break;
                case 793931903:
                    int var74 = Integer.rotateRight(-823124890 ^ var9, 12) - 326176661;
                    if (var7 >= (Integer.reverse(-543578416) ^ 191207907)) {
                        var74 = (int)(4976746741615855978L ^ var9 ^ 1506034624184395760L);
                        var10 = (int)(-1599174851 + var9 ^ 2449900469787048790L ^ 2449900469787048790L);
                        var74 = (int)(5066460369161535618L ^ var9 ^ -6860859801159392946L);
                        var10 = -2058118679 + var9;
                    } else {
                        var10 = -887481327 + var9;
                        var74 = (Integer.rotateRight(-1194696137 ^ var9, 10) - 1692369892) * -1194696137;
                        var10 = (int)(795304748 + var9 ^ -7626827523604611533L ^ -7626827523604611533L);
                    }
                    break;
                case 795304748:
                    int var72 = (Integer.rotateLeft(2035925180 ^ var9, 18) - -1237584385) * 2035925181;
                    var5 += this.id_3660[var6 + var7] * var2[var7];
                    var7++;
                    var72 = (int)(-1035524753738999508L ^ var9 ^ -2737363710854148461L);
                    var10 = 793931903 + var9 + 1270658788 - 1270658788;
                    var11 += 2;
                    break;
                case 1109571474:
                    int var68 = (Integer.rotateLeft(-2013235951 ^ var9, 4) + 2087439434) * -2013235951;
                    var68 = (int)(5382605487354473295L ^ var9 ^ 5415722700372523188L);
                    var10 = 1905759337 + var9 ^ 429479576 ^ 429479576;
                    var68 = Integer.rotateLeft(230739433 ^ var9, 4) + -1363767694;
                    var68 = (int)(-3498624197660972209L ^ var9 ^ 4240283197628756789L);

                    try {
                        var11 -= 2;
                        if ((7677108601394560667L ^ var9 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var10 = -2078180708 + var9 + -432932435 - -432932435;
                    } catch (NoSuchElementException var15) {
                        var10 = Integer.reverse(Integer.reverse(-2078180708 + var9));
                    }
                    break;
                case 1217566488:
                    int var64 = (Integer.rotateLeft(-564508452 ^ var9, 14) - -246648353) * -564508451;
                    if (var7 >= -1579292127 - -1579292149) {
                        var10 = 2058743833 + var9;
                        var64 = Integer.rotateLeft(406039748 ^ var9, 6) - -224425225;
                        var10 = 1970262509 + var9 ^ 1652314480 ^ 1652314480;
                        var11 -= 5;
                    } else {
                        var64 = (int)(-6426996984523517856L ^ var9 ^ -8221772727591706548L);
                        var10 = (int)(-1670200594 + var9 ^ -6978934867409394485L ^ -6978934867409394485L);
                        var64 = (int)(-491115268787991368L ^ var9 ^ -7496394901998379121L);
                        var10 = (int)(-407517596 + var9 ^ 5376141407825638646L ^ 5376141407825638646L);
                        var11++;
                    }
                    break;
                case 1342763884:
                    int var63 = (Integer.rotateRight(-1075274402 ^ var9, 10) - 1099476381) * -1075274401;

                    try {
                        var11++;
                        if ((-9116253397264875135L ^ var9 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var10 = -2078180708 + var9 + -100533337 - -100533337;
                    } catch (UnsupportedOperationException var17) {
                        var10 = Integer.reverse(Integer.reverse(-2078180708 + var9));
                    }

                    var11 -= 4;
                    break;
                case 1438935410:
                    int var62 = (Integer.rotateRight(1941769627 ^ var9, 17) + 138560768) * 1941769627;

                    try {
                        if ((6420086645159049971L ^ var9 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var10 = Integer.reverse(Integer.reverse(-2078180708 + var9));
                    } catch (ArithmeticException var18) {
                        var10 = -2078180708 + var9 + -1541223797 - -1541223797;
                    }
                    break;
                case 1878668770:
                    int var60 = Integer.rotateLeft(1535571652 ^ var9, 14) - 431325431;
                    var10 = Integer.reverse(Integer.reverse(268325457 + var9));
                    var60 = (Integer.rotateLeft(-1345609388 ^ var9, 8) - 1309026407) * -1345609387;

                    try {
                        var11++;
                        if ((1879865306702179623L ^ var9 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var10 = -2078180708 + var9 + -1106411924 - -1106411924;
                    } catch (IllegalStateException var14) {
                        var10 = -2078180708 + var9 + 1442472217 - 1442472217;
                    }

                    var11 += 3;
                    break;
                case 1970262509:
                    int var58 = Integer.rotateLeft(-1538197339 ^ var9, 7) - -366232778;
                    var58 = (int)(7413583148108540751L ^ var9 ^ 5782766070003228693L);
                    var2[var4] = (float)Math.tanh(var5);
                    var4++;
                    var10 = Integer.reverse(Integer.reverse(-546345741 + var9));
                    break;
                case 2118845747:
                    int var57 = Integer.rotateRight(1809888226 ^ var9, 16) + 345204633;

                    try {
                        var11 -= 4;
                        if ((7612177808624485553L ^ var9 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var10 = Integer.reverse(Integer.reverse(-2078180708 + var9));
                    } catch (IllegalStateException var12) {
                        var10 = -2078180708 + var9 + -760023578 - -760023578;
                    }

                    var11 -= 3;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-893740585 ^ var9, 12) - -1862909884) * -893740585;
                    var10 = Integer.reverse(Integer.reverse(-2078180708 + var9));
            }
        }
    }

    public static Cls_191 id_3710(List var0, id_1256 var1) {
        int var50 = 1525195850;
        var50 = Integer.rotateLeft(var50 * -157344029, 6) ^ -987417896;
        int var51 = var50 ^ -799830597;
        if ((var51 ^ var50) != -799830597) {
            int var10000 = (-1967445519 ^ var50) + 107366752;
        }

        if (var0.size() < (164837743 ^ 164837647)) {
            throw new IllegalArgumentException(
                id_3689("Not enough", Cls_145("ཪ伄輯켿༸伥轪켹༫伧輺켦༯伹", id_3703(844677638) ^ 180755987, 1016415792 ^ 513436906, 578323612 ^ 678767662))
            );
        }

        SplittableRandom var2 = new SplittableRandom(8348856282040300597L ^ 8348924704406289273L ^ var0.size());
        int[] var3 = id_3711(var0.size(), var2);
        int var4 = Math.min(var3.length, -261428775 ^ -261448471);
        int var5 = Math.max(
            Integer.rotateLeft(325036416 ^ 324774272, 18), Math.min(Integer.reverse(-742181872) ^ 137152627, var4 / (Integer.reverse(1055528631) ^ -311928970))
        );
        int var6 = var4 - var5;
        if (var6 < -1650909628 + 1650909676) {
            var5 = Math.max(259131904 + -259131896, var4 / (852592843 ^ 852592863));
            var6 = var4 - var5;
        }

        float[] var7 = id_1369(var0, var3, var4);
        float[] var8 = id_3712(var0, var3, var4, var7);
        float[] var9 = new float[Integer.reverse(-790591047) ^ -1651440357];
        float[] var10 = new float[Integer.reverse(-547584424) ^ 442579683];
        float[] var11 = new float[-2053516644 ^ -2053516628];
        float[] var12 = new float[2];
        id_3713(var9, var2, (float)Math.sqrt(Double.longBitsToDouble(5353842610540202451L ^ 8470172947776082136L)));
        id_3713(var11, var2, (float)Math.sqrt(Double.longBitsToDouble(1652684367917654264L ^ 2963943005580130406L)));
        id_3693 var13 = new id_3693(var9.length);
        id_3693 var14 = new id_3693(var10.length);
        id_3693 var15 = new id_3693(var11.length);
        id_3693 var16 = new id_3693(var12.length);
        float[] var17 = new float[var9.length];
        float[] var18 = new float[var10.length];
        float[] var19 = new float[var11.length];
        float[] var20 = new float[var12.length];
        float[] var21 = new float[Integer.reverse(2067221945) ^ -1649218362];
        float[] var22 = new float[2];
        float[] var23 = new float[Integer.rotateLeft(806301490 ^ 806301362, 28)];
        float[] var24 = (float[])var9.clone();
        float[] var25 = (float[])var10.clone();
        float[] var26 = (float[])var11.clone();
        float[] var27 = (float[])var12.clone();
        float var28 = id_3698(-125979497 ^ -2013416297);
        int var29 = 0;
        int var30 = 0;
        long var31 = 0L;

        for (int var33 = 1; var33 <= (Integer.reverse(641365191) ^ -483500970); var33++) {
            id_3704();
            id_3695(var3, var6, var2);
            float var34 = Float.intBitsToFloat(553122626 - -443376896)
                * (float)Math.pow(Double.longBitsToDouble(2702113010953903815L ^ 1914283024114871796L), var33 - 1);

            for (byte var35 = 0; var35 < var6; var35 += 64) {
                id_3705();
                int var36 = id_3706(var6, var35 + 1891804985 + -1891804921);
                int var37 = var36 - var35;
                Arrays.fill(var17, 0.0F);
                Arrays.fill(var18, 0.0F);
                Arrays.fill(var19, 0.0F);
                Arrays.fill(var20, 0.0F);

                for (int var38 = var35; var38 < var36; var38++) {
                    Cls_505 var39 = (Cls_505)var0.get(var3[var38]);
                    id_3714(id_3682(var39), var7, var8, var9, var10, var11, var12, var21, var22);
                    float var40 = var39.id_3715();
                    float var41 = var39.id_3716();
                    float var42 = 2.0F * (var22[0] - var40) * (1.0F - var22[0] * var22[0]);
                    float var43 = 2.0F * (var22[1] - var41) * (1.0F - var22[1] * var22[1]);

                    for (int var44 = 0; var44 < (id_3688(-286357728) ^ 81885039); var44++) {
                        var19[var44] += var42 * var21[var44];
                        var19[1749916982 - 1749916958 + var44] = var19[1749916982 - 1749916958 + var44] + var43 * var21[var44];
                        float var45 = var42 * var11[var44] + var43 * var11[-1117216847 - -1117216871 + var44];
                        var23[var44] = var45 * (1.0F - var21[var44] * var21[var44]);
                    }

                    var20[0] += var42;
                    var20[1] += var43;
                    float[] var54 = var39.id_3683();

                    for (int var55 = 0; var55 < 222277446 - 222277422; var55++) {
                        float var46 = var23[var55];
                        var18[var55] += var46;
                        int var47 = var55 * (531403944 - 531403922);

                        for (int var48 = 0; var48 < (Integer.reverse(2119527815) ^ -508122520); var48++) {
                            float var49 = (var54[var48] - var7[var48]) * var8[var48];
                            var17[var47 + var48] = var17[var47 + var48] + var46 * var49;
                        }
                    }
                }

                id_3694(var9, var17, var13, var37, var34, ++var31, id_3691(Integer.rotateLeft(-536644327 ^ 1944167170, 25)));
                id_3694(var10, var18, var14, var37, var34, var31, 0.0F);
                id_3692(var11, var19, var15, var37, var34, var31, Float.intBitsToFloat(Integer.reverse(246907720) ^ 635840732));
                id_3699(var12, var20, var16, var37, var34, var31, 0.0F);
            }

            float var53 = id_3686(var0, var3, var6, var5, var7, var8, var9, var10, var11, var12, var21, var22);
            var1.onProgress(var33, var53);
            if (var53 + id_3708(409964413 ^ 793266897) < var28) {
                var28 = var53;
                var29 = var33;
                id_3697(var9, 0, var24, 0, var9.length);
                id_2721(var10, 0, var25, 0, var10.length);
                System.arraycopy(var11, 0, var26, 0, var11.length);
                System.arraycopy(var12, 0, var27, 0, var12.length);
                var30 = 0;
            } else if (++var30 >= (-687318004 ^ -687318005)) {
                break;
            }
        }

        float[] var52 = id_3717(var0, var3, var4);
        return new Cls_191(var7, var8, var24, var25, var26, var27, var0.size(), var29, var28, var52[0], var52[1]);
    }

    private static void id_3714(float[] var0, float[] var1, float[] var2, float[] var3, float[] var4, float[] var5, float[] var6, float[] var7, float[] var8) {
        int var9 = 0;
        float var10 = 0.0F;
        int var11 = 0;
        int var12 = 0;
        int var15 = 0;
        int var13 = 252313280;
        var13 = Integer.rotateLeft(var13 * 1868339507, 6) ^ -39744546;
        var13 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var13;
        var13 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var13, 20);
        int var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ -1285494619 ^ -1919464027)));

        while (true) {
            var15 = Integer.reverse(var14) ^ var13 ^ -1919464027;
            if (var15 > 385278040) {
                if (var15 > 1016207777) {
                    if (var15 > 1318173763) {
                        if (var15 > 1777323823) {
                            if (var15 == 2045131546) {
                                int var79 = (Integer.rotateRight(-650968390 ^ var13, 14) + 1368060865) * -650968389;
                                var10 = var6[var9];
                                var11 = var9 * (18373785 ^ 18373761);
                                var12 = 0;
                                var14 = (int)(Integer.reverse(var13 ^ -1934771272 ^ -1919464027) ^ 1049750389040054933L ^ 1049750389040054933L);
                                var79 = (Integer.rotateLeft(346676464 ^ var13, 5) + -2064687029) * 346676465;
                                var14 = Integer.reverse(var13 ^ -997988500 ^ -1919464027) + -1651638481 - -1651638481;
                                var15 += 4;
                                continue;
                            }

                            if (var15 == 2136871281) {
                                int var10000 = (Integer.rotateRight(1402955730 ^ var13, 13) + 615199145) * 1402955731;
                                var10000 = (int)(-8448290790218319139L ^ var13 ^ -5340179432271464366L);
                                var14 = (int)(Integer.reverse(var13 ^ -1422640996 ^ -1919464027) ^ -7683560248969054879L ^ -7683560248969054879L);
                                var10000 = (int)(6193305741118422712L ^ var13 ^ -1660467945318971849L);
                                var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ -1285494619 ^ -1919464027)));
                                continue;
                            }
                        } else {
                            if (var15 == 1451469867) {
                                int var83 = (Integer.rotateLeft(-899808136 ^ var13, 12) + -2051003965) * -899808135;
                                if (var9 >= 2) {
                                    var14 = Integer.reverse(var13 ^ 924595823 ^ -1919464027) ^ -1430160080 ^ -1430160080;
                                    var83 = (Integer.rotateRight(-836540902 ^ var13, 12) + -89719711) * -836540901;
                                    var14 = (int)(Integer.reverse(var13 ^ -1299003944 ^ -1919464027) ^ 7847467968829525380L ^ 7847467968829525380L);
                                    var15 -= 5;
                                } else {
                                    var14 = (int)(Integer.reverse(var13 ^ 1920703339 ^ -1919464027) ^ -5452131734104693173L ^ -5452131734104693173L);
                                    var83 = (Integer.rotateLeft(-1602907663 ^ var13, 7) + 1922714474) * -1602907663;
                                    var83 = (int)(7117727882156501839L ^ var13 ^ -9013810505722533793L);
                                    var14 = Integer.reverse(var13 ^ 2045131546 ^ -1919464027) + -1602372291 - -1602372291;
                                    var15 += 4;
                                }
                                continue;
                            }

                            if (var15 == 1777323823) {
                                int var81 = Integer.rotateRight(1307686150 ^ var13, 12) - 1956809461;
                                var7[var9] = (float)Math.tanh(var10);
                                var9++;
                                var81 = (int)(-4411560638459209834L ^ var13 ^ 325037240118552668L);
                                var14 = Integer.reverse(var13 ^ 1029345083 ^ -1919464027);
                                var15 -= 2;
                                continue;
                            }
                        }
                    } else if (var15 > 1101932821) {
                        if (var15 == 1297693289) {
                            int var89 = (Integer.rotateRight(-1070753258 ^ var13, 11) - 1239631845) * -1070753257;
                            var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ 1784399074 ^ -1919464027)));
                            var89 = (Integer.rotateRight(-78888653 ^ var13, 18) + 1922663528) * -78888653;
                            var14 = Integer.reverse(var13 ^ 2058597449 ^ -1919464027);
                            var89 = (Integer.rotateLeft(1992367549 ^ var13, 17) - 1707096350) * 1992367549;
                            var89 = (int)(-5443810161555346609L ^ var13 ^ -7318205246017583818L);
                            var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ -1285494619 ^ -1919464027)));
                            var15 += 4;
                            continue;
                        }

                        if (var15 == 1318173763) {
                            int var88 = (Integer.rotateLeft(1895904188 ^ var13, 17) - -1283267841) * 1895904189;
                            var10 = var4[var9];
                            var11 = var9 * (Integer.reverse(231426649) ^ -1705847898);
                            var12 = 0;

                            try {
                                if ((3566124299368195981L ^ var13 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var14 = (int)(Integer.reverse(var13 ^ 1016207777 ^ -1919464027) ^ -6281875867712270347L ^ -6281875867712270347L);
                            } catch (NoSuchElementException var24) {
                                var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ 1016207777 ^ -1919464027)));
                            }

                            var15--;
                            continue;
                        }

                        int var87 = Integer.rotateRight(-373739093 ^ var13, 16) + 1372234480;
                    } else {
                        if (var15 == 1029345083) {
                            int var94 = Integer.rotateLeft(-1505839188 ^ var13, 7) - 636869903;
                            if (var9 < 1443821866 + -1443821842) {
                                var14 = Integer.reverse(var13 ^ 1318173763 ^ -1919464027) ^ 1664039635 ^ 1664039635;
                                var15 += 3;
                            } else {
                                var14 = Integer.reverse(var13 ^ -1592767244 ^ -1919464027) + 527251997 - 527251997;
                                var94 = Integer.rotateRight(1222122858 ^ var13, 12) + -695652591;
                                var14 = Integer.reverse(var13 ^ 1006481299 ^ -1919464027);
                            }
                            continue;
                        }

                        if (var15 == 1101932821) {
                            int var93 = (Integer.rotateLeft(-1663909068 ^ var13, 6) - 31670919) * -1663909067;

                            try {
                                if ((-8780676300767087525L ^ var13 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027) ^ -359166251 ^ -359166251;
                            } catch (UnsupportedOperationException var17) {
                                var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027) + 1533126221 - 1533126221;
                            }

                            var15 += 4;
                            continue;
                        }
                    }
                } else if (var15 > 487546549) {
                    if (var15 > 698657366) {
                        if (var15 == 1006481299) {
                            int var102 = (Integer.rotateRight(-1909195493 ^ var13, 4) + 1017726336) * -1909195493;
                            var9 = 0;
                            var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ 1764827473 ^ -1919464027)));
                            var102 = Integer.rotateLeft(-1938385467 ^ var13, 4) - 112837142;
                            var102 = (int)(5675727367399861071L ^ var13 ^ -8466623150997032871L);
                            var14 = Integer.reverse(var13 ^ 1451469867 ^ -1919464027) + 278525678 - 278525678;
                            var15 -= 4;
                            continue;
                        }

                        if (var15 == 1016207777) {
                            int var98 = (Integer.rotateRight(-89621450 ^ var13, 18) - 1589946821) * -89621449;
                            if (var12 < Integer.rotateLeft(1247614411 ^ 1247616715, 25)) {
                                var98 = (int)(-8866091155515368511L ^ var13 ^ 6869095814453830715L);
                                var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ 333086642 ^ -1919464027)));
                                var98 = (int)(6426443129692481591L ^ var13 ^ 7098897388379119503L);
                                var14 = Integer.reverse(var13 ^ 497626857 ^ -1919464027);
                                var15++;
                            } else {
                                var14 = Integer.reverse(var13 ^ 1777323823 ^ -1919464027) ^ -1696260343 ^ -1696260343;
                                var98 = (Integer.rotateRight(-51043682 ^ var13, 18) - -1509109667) * -51043681;
                            }
                            continue;
                        }

                        int var96 = (Integer.rotateLeft(-392853827 ^ var13, 16) - 779677726) * -392853827;
                        var96 = (int)(3037441004573879119L ^ var13 ^ -6021168553334802017L);
                    } else {
                        if (var15 == 497626857) {
                            int var108 = (Integer.rotateLeft(-1155234659 ^ var13, 10) - -1379291586) * -1155234659;
                            var108 = (int)(8761236992447277903L ^ var13 ^ -6327413327996035331L);
                            var10 += var3[var11 + var12] * (var0[var12] - var1[var12]) * var2[var12];
                            var12++;
                            var14 = Integer.reverse(var13 ^ 1016207777 ^ -1919464027);
                            var108 = Integer.rotateRight(-771195133 ^ var13, 13) + 1935999128;
                            var15 -= 3;
                            continue;
                        }

                        if (var15 == 698657366) {
                            int var105 = Integer.rotateLeft(-1133689503 ^ var13, 10) + -711391750;
                            var105 = (int)(9142284549623180111L ^ var13 ^ 3154915687432540270L);
                            var8[var9] = (float)Math.tanh(var10);
                            var9++;
                            var105 = (int)(-2977546810593117968L ^ var13 ^ -4857162657846394742L);
                            var14 = Integer.reverse(var13 ^ 1451469867 ^ -1919464027) + -442872891 - -442872891;
                            var15++;
                            continue;
                        }
                    }
                } else {
                    if (var15 == 437976780) {
                        int var116 = (Integer.rotateLeft(-1674954467 ^ var13, 6) - -310736450) * -1674954467;
                        var116 = (int)(6816364200388258639L ^ var13 ^ -3228936784365154080L);
                        var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ -579618421 ^ -1919464027)));
                        var116 = (Integer.rotateLeft(183201553 ^ var13, 4) + 1457525322) * 183201553;
                        var116 = (int)(-4009961597805728945L ^ var13 ^ 9162717590344711522L);
                        var14 = Integer.reverse(var13 ^ 1374188152 ^ -1919464027) ^ -1132868933 ^ -1132868933;
                        var116 = Integer.rotateRight(-974322430 ^ var13, 11) + -65979783;
                        var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027) ^ -1375041023 ^ -1375041023;
                        var15--;
                        continue;
                    }

                    if (var15 == 478209076) {
                        int var115 = Integer.rotateRight(-1197368185 ^ var13, 10) - 1609536404;
                        var10 = var4[var9];
                        var11 = var9 * (Integer.reverse(231426649) ^ -1705847898);
                        var12 = 0;

                        try {
                            var15 -= 4;
                            if ((5577382068289778657L ^ var13 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var14 = Integer.reverse(var13 ^ 1016207777 ^ -1919464027) + -1639109114 - -1639109114;
                        } catch (UnsupportedOperationException var23) {
                            var14 = (int)(Integer.reverse(var13 ^ 1016207777 ^ -1919464027) ^ -5781361942229325957L ^ -5781361942229325957L);
                        }

                        var15 += 4;
                        continue;
                    }

                    int var111 = (Integer.rotateLeft(755880469 ^ var13, 8) - 2030702534) * 755880469;
                    var111 = (int)(-1171080866184238257L ^ var13 ^ 369439317903831727L);
                    if (var15 == 487546549) {
                        var111 = Integer.rotateRight(1436485739 ^ var13, 13) + 1654629424;
                        var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ 1790046100 ^ -1919464027)));
                        var111 = Integer.rotateRight(-70989942 ^ var13, 18) + -2127443727;

                        try {
                            if ((-3517654041396760307L ^ var13 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var14 = (int)(Integer.reverse(var13 ^ -1285494619 ^ -1919464027) ^ -1185875536325456239L ^ -1185875536325456239L);
                        } catch (IllegalArgumentException var20) {
                            var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027);
                        }
                        continue;
                    }
                }
            } else if (var15 > -968351822) {
                if (var15 > -178619431) {
                    if (var15 > -99494270) {
                        if (var15 == 265911460) {
                            int var124 = (Integer.rotateLeft(-733618152 ^ var13, 13) + -1194081757) * -733618151;
                            var14 = Integer.reverse(var13 ^ -212533655 ^ -1919464027);
                            var124 = (Integer.rotateLeft(-1274765479 ^ var13, 9) + -789779710) * -1274765479;
                            var124 = (int)(8554078848471591759L ^ var13 ^ -6937651077504745283L);
                            var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027) ^ 498095024 ^ 498095024;
                            var124 = Integer.rotateRight(1186404259 ^ var13, 11) + -1802929160;
                            var15 += 2;
                            continue;
                        }

                        if (var15 == 385278040) {
                            int var122 = Integer.rotateLeft(1272682021 ^ var13, 12) - 871681462;
                            var122 = (int)(-8545237141560169649L ^ var13 ^ -8268464767392760061L);

                            try {
                                var15 -= 2;
                                if ((3763308085416728647L ^ var13 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027);
                            } catch (IllegalArgumentException var21) {
                                var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ -1285494619 ^ -1919464027)));
                            }

                            var15++;
                            continue;
                        }

                        int var121 = Integer.rotateRight(1141616622 ^ var13, 11) - 1103621389;
                    } else {
                        if (var15 == -155757521) {
                            int var130 = (Integer.rotateRight(2044010131 ^ var13, 18) + -986950904) * 2044010131;
                            var14 = Integer.reverse(var13 ^ -581893892 ^ -1919464027) + 373037736 - 373037736;
                            var130 = (Integer.rotateLeft(1862073812 ^ var13, 16) - 1962957799) * 1862073813;
                            var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027) ^ 248009125 ^ 248009125;
                            continue;
                        }

                        if (var15 == -99494270) {
                            int var128 = Integer.rotateRight(-751957877 ^ var13, 13) + -1762613232;
                            var14 = Integer.reverse(var13 ^ -705744541 ^ -1919464027) + 339549146 - 339549146;
                            var128 = Integer.rotateLeft(615498668 ^ var13, 7) - 1973833999;

                            try {
                                if ((-4652871468070224125L ^ var13 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027) + 656345232 - 656345232;
                            } catch (ArithmeticException var16) {
                                var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027);
                            }
                            continue;
                        }
                    }
                } else {
                    if (var15 == -639452497) {
                        int var138 = (Integer.rotateRight(-42133833 ^ var13, 18) - -1232904348) * -42133833;
                        var14 = Integer.reverse(var13 ^ 1121400546 ^ -1919464027) + 1959876885 - 1959876885;
                        var138 = Integer.rotateRight(-658279509 ^ var13, 14) + 1141416176;
                        var138 = (int)(1564174242030834853L ^ var13 ^ -2508554937237141829L);
                        var14 = (int)(Integer.reverse(var13 ^ -1899592280 ^ -1919464027) ^ 2881127461629622756L ^ 2881127461629622756L);
                        var138 = (int)(3178306416158429454L ^ var13 ^ -4268857896252738074L);
                        var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027);
                        var15 += 4;
                        continue;
                    }

                    if (var15 == -249106639) {
                        int var135 = Integer.rotateLeft(-1065744887 ^ var13, 11) + 1394891346;
                        var135 = (int)(200595125378018127L ^ var13 ^ -5973880757247432640L);
                        var135 = (int)(8282742115490783535L ^ var13 ^ -7974991696264345547L);
                        var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027);
                        var15 += 4;
                        continue;
                    }

                    if (var15 == -178619431) {
                        int var132 = Integer.rotateRight(1562248098 ^ var13, 14) + 1258295257;
                        var132 = (int)(86191992159338014L ^ var13 ^ -7844484451485896779L);
                        var14 = Integer.reverse(var13 ^ 1900803673 ^ -1919464027);
                        var132 = (int)(5608538460361966201L ^ var13 ^ -1335439023923710342L);
                        var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027);
                        var15++;
                        continue;
                    }
                }
            } else if (var15 > -1290825491) {
                if (var15 > -1093595452) {
                    if (var15 == -997988500) {
                        int var143 = Integer.rotateRight(-60674001 ^ var13, 18) - -1807649556;
                        if (var12 >= (Integer.reverse(921987585) ^ -2141835404)) {
                            var143 = (int)(-3967577637967216896L ^ var13 ^ 6278388345192463409L);
                            var14 = Integer.reverse(var13 ^ -953395125 ^ -1919464027) + -864408324 - -864408324;
                            var143 = (int)(4106922422337144343L ^ var13 ^ -8273461816730198996L);
                            var14 = Integer.reverse(var13 ^ 698657366 ^ -1919464027);
                            var15++;
                        } else {
                            try {
                                if ((-5806085066803678679L ^ var13 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var14 = Integer.reverse(var13 ^ -1317464527 ^ -1919464027);
                            } catch (NoSuchElementException var26) {
                                var14 = (int)(Integer.reverse(var13 ^ -1317464527 ^ -1919464027) ^ 4184272586443405511L ^ 4184272586443405511L);
                            }

                            var15 -= 2;
                        }
                        continue;
                    }

                    if (var15 == -968351822) {
                        int var142 = Integer.rotateRight(-1842864534 ^ var13, 5) + -1220981231;
                        var14 = (int)(Integer.reverse(var13 ^ -1285494619 ^ -1919464027) ^ -8230397472859444410L ^ -8230397472859444410L);
                        var15 += 2;
                        continue;
                    }
                } else {
                    if (var15 == -1285494619) {
                        int var150 = (Integer.rotateRight(281899326 ^ var13, 5) - 222188989) * 281899327;
                        var9 = 0;

                        try {
                            var15 += 4;
                            if ((-2742282353012534961L ^ var13 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var14 = Integer.reverse(var13 ^ 1029345083 ^ -1919464027) + -2131837168 - -2131837168;
                        } catch (ArithmeticException var22) {
                            var14 = (int)(Integer.reverse(var13 ^ 1029345083 ^ -1919464027) ^ -1801124905132099841L ^ -1801124905132099841L);
                        }

                        var15--;
                        continue;
                    }

                    if (var15 == -1093595452) {
                        int var147 = (Integer.rotateLeft(1562473168 ^ var13, 14) + 1265272427) * 1562473169;
                        var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ 1006229477 ^ -1919464027)));
                        var147 = (Integer.rotateLeft(1447243673 ^ var13, 13) + 1988125378) * 1447243673;
                        var147 = (int)(-7714242144666064049L ^ var13 ^ -128208440920603598L);

                        try {
                            var15 += 2;
                            if ((-7429420262723914231L ^ var13 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027) ^ -1391160417 ^ -1391160417;
                        } catch (IllegalStateException var18) {
                            var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027) + 1670104436 - 1670104436;
                        }

                        var15 -= 5;
                        continue;
                    }

                    int var146 = Integer.rotateLeft(492391748 ^ var13, 6) - -1842480521;
                }
            } else {
                if (var15 == -1317464527) {
                    int var154 = Integer.rotateLeft(-1920716060 ^ var13, 4) - 660588759;
                    var10 += var5[var11 + var12] * var7[var12];
                    var12++;

                    try {
                        var15 -= 2;
                        var14 = Integer.reverse(var13 ^ -997988500 ^ -1919464027) + -2085300160 - -2085300160;
                    } catch (NoSuchElementException var25) {
                        var14 = Integer.reverse(var13 ^ -997988500 ^ -1919464027) ^ 186954785 ^ 186954785;
                    }

                    var15++;
                    continue;
                }

                if (var15 == -1299003944) {
                    int var153 = Integer.rotateRight(1505929602 ^ var13, 14) + -487578119;
                    return;
                }

                if (var15 == -1290825491) {
                    int var152 = (Integer.rotateLeft(1217849428 ^ var13, 12) - -828128921) * 1217849429;

                    try {
                        var15 -= 3;
                        if ((-7962216087759760419L ^ var13 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ -1285494619 ^ -1919464027)));
                    } catch (IllegalArgumentException var19) {
                        var14 = (int)(Integer.reverse(var13 ^ -1285494619 ^ -1919464027) ^ -1618434712044055966L ^ -1618434712044055966L);
                    }
                    continue;
                }
            }

            int var151 = (Integer.rotateRight(1257741371 ^ var13, 12) + 408521312) * 1257741371;
            var14 = Integer.reverse(var13 ^ -1285494619 ^ -1919464027) ^ -19769685 ^ -19769685;
        }
    }

    private static float[] id_3717(List var0, int[] var1, int var2) {
        double var3 = 0.0;
        double var5 = 0.0;
        int var7 = 0;

        for (int var8 = 0; var8 < var2; var8++) {
            Cls_505 var9 = (Cls_505)var0.get(var1[var8]);
            float var10 = Math.abs(var9.id_3715() * 90.0F);
            float var11 = Math.abs(var9.id_3716() * 45.0F);
            if (var10 > 0.05F || var11 > 0.05F) {
                var3 += var10;
                var5 += var11;
                var7++;
            }
        }

        return var7 == 0
            ? new float[]{30.0F, 18.0F}
            : new float[]{Cls_033((float)(var3 / var7) * 2.5F, 8.0F, 90.0F), Cls_033((float)(var5 / var7) * 2.5F, 5.0F, 60.0F)};
    }

    private static int[] id_3711(int var0, SplittableRandom var1) {
        int var4 = id_3671.id_1867(115475591);
        var4 = var0 ^ var4;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 11);
        int var5 = var4 ^ -1317113139;
        if ((var5 ^ var4) != -1317113139) {
            int var10000 = Integer.rotateRight(-1214482870 ^ var4, 9) + 1078981169;
        }

        int[] var2 = new int[var0];
        int var3 = 0;

        while (var3 < var0) {
            var2[var3] = var3++;
        }

        id_3684(var2, var0, var1);
        return var2;
    }

    private static void id_3694(float[] var0, float[] var1, id_3693 var2, int var3, float var4, long var5, float var7) {
        double var8 = 1.0 - Math.pow(0.9, var5);
        double var10 = 1.0 - Math.pow(0.999, var5);
        float var12 = 1.0F / var3;

        for (int var13 = 0; var13 < var0.length; var13++) {
            float var14 = var1[var13] * var12 + var7 * var0[var13];
            var2.id_3718[var13] = 0.9F * var2.id_3718[var13] + 0.1F * var14;
            var2.id_2889[var13] = 0.999F * var2.id_2889[var13] + 0.001F * var14 * var14;
            double var15 = var2.id_3718[var13] / var8;
            double var17 = var2.id_2889[var13] / var10;
            var0[var13] -= var4 * (float)(var15 / (Math.sqrt(var17) + 1.0E-8));
        }
    }

    private static float id_3550(
        List var0,
        int[] var1,
        int var2,
        int var3,
        float[] var4,
        float[] var5,
        float[] var6,
        float[] var7,
        float[] var8,
        float[] var9,
        float[] var10,
        float[] var11
    ) {
        double var12 = 0.0;
        int var14 = var2 + var3;

        for (int var15 = var2; var15 < var14; var15++) {
            Cls_505 var16 = (Cls_505)var0.get(var1[var15]);
            id_3714(var16.id_3683(), var4, var5, var6, var7, var8, var9, var10, var11);
            float var17 = var11[0] - var16.id_3715();
            float var18 = var11[1] - var16.id_3716();
            var12 += var17 * var17 + var18 * var18;
        }

        return (float)(var12 / (var3 * 2));
    }

    private static float[] id_1369(List var0, int[] var1, int var2) {
        double[] var3 = new double[22];

        for (int var4 = 0; var4 < var2; var4++) {
            float[] var5 = ((Cls_505)var0.get(var1[var4])).id_3683();

            for (int var6 = 0; var6 < 22; var6++) {
                var3[var6] += var5[var6];
            }
        }

        float[] var7 = new float[22];

        for (int var8 = 0; var8 < 22; var8++) {
            var7[var8] = (float)(var3[var8] / var2);
        }

        return var7;
    }

    private static float[] id_3712(List var0, int[] var1, int var2, float[] var3) {
        double[] var4 = new double[22];

        for (int var5 = 0; var5 < var2; var5++) {
            float[] var6 = ((Cls_505)var0.get(var1[var5])).id_3683();

            for (int var7 = 0; var7 < 22; var7++) {
                double var8 = var6[var7] - var3[var7];
                var4[var7] += var8 * var8;
            }
        }

        float[] var10 = new float[22];

        for (int var11 = 0; var11 < 22; var11++) {
            double var12 = Math.sqrt(var4[var11] / Math.max(1, var2 - 1));
            var10[var11] = var12 < 1.0E-4 ? 1.0F : (float)(1.0 / var12);
        }

        return var10;
    }

    private static void id_3713(float[] var0, SplittableRandom var1, float var2) {
        int var3 = 0;
        int var6 = 0;
        int var4 = -1548506555;
        var4 = Integer.rotateLeft(var4 * 2022002559, 12) ^ -51266647;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 14);
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -776732862 ^ -392012106)));

        while (true) {
            var6 = Integer.reverse(var5) ^ var4 ^ -392012106;
            switch (var6 & 7) {
                case 0:
                    if (var6 == 1731727376) {
                        int var66 = (Integer.rotateLeft(1698799092 ^ var4, 15) - 1196408775) * 1698799093;

                        try {
                            var6--;
                            if ((4712173210862306337L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.reverse(var4 ^ -776732862 ^ -392012106) ^ 1100161561 ^ 1100161561;
                        } catch (ArithmeticException var9) {
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -776732862 ^ -392012106)));
                        }

                        var6--;
                        continue;
                    }
                    break;
                case 1:
                    if (var6 == 600321209) {
                        int var64 = (Integer.rotateRight(245950651 ^ var4, 4) + -892219936) * 245950651;
                        return;
                    }
                    break;
                case 2:
                    if (var6 == -1255083310) {
                        int var63 = Integer.rotateRight(-1516489905 ^ var4, 7) - 306697676;

                        try {
                            var6 += 2;
                            if ((1312283808063589331L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -776732862 ^ -392012106)));
                        } catch (IllegalStateException var10) {
                            var5 = Integer.reverse(var4 ^ -776732862 ^ -392012106) ^ -451671485 ^ -451671485;
                        }
                        continue;
                    }

                    if (var6 == -776732862) {
                        id_3671.id_3719(1905577472, var4);
                        int var61 = (int)(-1178896670108517355L ^ var4 ^ -7925717251082390890L);
                        var3 = 0;
                        var5 = Integer.reverse(var4 ^ -720645134 ^ -392012106) + -1206289471 - -1206289471;
                        var61 = (Integer.rotateRight(-357032749 ^ var4, 16) + 1890131144) * -357032749;
                        var5 = (int)(Integer.reverse(var4 ^ -701545678 ^ -392012106) ^ -3494011378830550630L ^ -3494011378830550630L);
                        var6 -= 4;
                        continue;
                    }

                    int var52 = (Integer.rotateRight(-969391014 ^ var4, 11) + 86894113) * -969391013;
                    if (var6 == -306806622) {
                        id_3671.id_3719(572794080, var4);
                        var52 = (int)(-4894465731052536811L ^ var4 ^ 5170750465311036919L);
                        var5 = Integer.reverse(var4 ^ 1689319423 ^ -392012106) + -1054849014 - -1054849014;
                        var52 = Integer.rotateRight(-1720656241 ^ var4, 6) - -1727491444;
                        var52 = (int)(-1334165096698250101L ^ var4 ^ -3268668208995862743L);
                        var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -776732862 ^ -392012106)));
                        continue;
                    }

                    if (var6 == -701545678) {
                        var52 = (Integer.rotateLeft(272126801 ^ var4, 5) + -80759286) * 272126801;
                        var52 = (int)(-3275527137992053937L ^ var4 ^ 551835102812309700L);
                        if (var3 >= var0.length) {
                            var52 = (int)(6939019717107524910L ^ var4 ^ 5631421427681553737L);
                            var5 = (int)(Integer.reverse(var4 ^ 1047478455 ^ -392012106) ^ 6733589902430546874L ^ 6733589902430546874L);
                            var52 = (int)(-7461587260797695699L ^ var4 ^ -4132602867423077065L);
                            var5 = (int)(Integer.reverse(var4 ^ 600321209 ^ -392012106) ^ 497759616038130470L ^ 497759616038130470L);
                            var6 -= 5;
                        } else {
                            var5 = Integer.reverse(var4 ^ 287167385 ^ -392012106) + -758338149 - -758338149;
                            var52 = (Integer.rotateRight(1973910815 ^ var4, 17) - 1134937596) * 1973910815;
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -1768654169 ^ -392012106)));
                            var6 += 5;
                        }
                        continue;
                    }
                case 3:
                default:
                    break;
                case 4:
                    if (var6 == 1008028860) {
                        int var51 = Integer.rotateRight(-2057826294 ^ var4, 3) + 705138801;
                        var5 = Integer.reverse(var4 ^ -776732862 ^ -392012106) + 659931159 - 659931159;
                        var6 += 5;
                        continue;
                    }
                    break;
                case 5:
                    if (var6 == -1377447595) {
                        int var48 = Integer.rotateRight(-921083262 ^ var4, 12) + 1584434425;
                        var5 = Integer.reverse(var4 ^ -358216437 ^ -392012106) ^ -688031446 ^ -688031446;
                        var48 = (Integer.rotateRight(-1889331042 ^ var4, 4) - 1633524317) * -1889331041;
                        var5 = Integer.reverse(var4 ^ -776732862 ^ -392012106) + -346904526 - -346904526;
                        var48 = (Integer.rotateLeft(-1742801700 ^ var4, 6) - 1880966623) * -1742801699;
                        var6 -= 5;
                        continue;
                    }

                    if (var6 == 1260040205) {
                        int var47 = Integer.rotateRight(-1946320849 ^ var4, 4) - -133159700;

                        try {
                            var6 += 2;
                            if ((1380235489686947041L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.reverse(var4 ^ -776732862 ^ -392012106) + 865908903 - 865908903;
                        } catch (ArithmeticException var7) {
                            var5 = Integer.reverse(var4 ^ -776732862 ^ -392012106) ^ -1451780924 ^ -1451780924;
                        }

                        var6 += 5;
                        continue;
                    }

                    if (var6 == 1494742325) {
                        int var45 = Integer.rotateRight(-1098297786 ^ var4, 10) - 385751477;
                        var5 = (int)(Integer.reverse(var4 ^ 1171310439 ^ -392012106) ^ -7089561449570939024L ^ -7089561449570939024L);
                        var45 = (Integer.rotateRight(859089334 ^ var4, 9) - 935210053) * 859089335;

                        try {
                            var6 += 3;
                            if ((8145476759556742925L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -776732862 ^ -392012106)));
                        } catch (NoSuchElementException var8) {
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -776732862 ^ -392012106)));
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var6 == 1190898166) {
                        int var41 = Integer.rotateLeft(-1795950367 ^ var4, 5) + 233357946;
                        var41 = (int)(6215344464309054287L ^ var4 ^ 5821046666835853651L);
                        var5 = Integer.reverse(var4 ^ 2046342668 ^ -392012106) ^ 1947878292 ^ 1947878292;
                        var41 = Integer.rotateLeft(-1801779412 ^ var4, 5) - 52657551;
                        var41 = (int)(2409470908304537439L ^ var4 ^ -5801717201897918671L);
                        var5 = Integer.reverse(var4 ^ -776732862 ^ -392012106);
                        continue;
                    }
                    break;
                case 7:
                    if (var6 == -1768654169) {
                        int var40 = (Integer.rotateRight(-694059073 ^ var4, 13) - 32249692) * -694059073;
                        var0[var3] = (float)var1.nextDouble(-var2, var2);
                        var3++;
                        var5 = (int)(Integer.reverse(var4 ^ -701545678 ^ -392012106) ^ 2141827658241108512L ^ 2141827658241108512L);
                        var6--;
                        continue;
                    }

                    if (var6 == 127388879) {
                        int var39 = (Integer.rotateRight(312275094 ^ var4, 5) - 1163837797) * 312275095;
                        var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -776732862 ^ -392012106)));
                        var6 += 5;
                        continue;
                    }

                    int var10000 = Integer.rotateLeft(-106708244 ^ var4, 18) - 1060256207;
                    if (var6 == 1236545519) {
                        var10000 = Integer.rotateLeft(1413175468 ^ var4, 13) - 932011023;
                        var5 = Integer.reverse(var4 ^ -658229540 ^ -392012106) + 452913527 - 452913527;
                        var10000 = Integer.rotateRight(284948807 ^ var4, 5) - 316722900;
                        var5 = Integer.reverse(var4 ^ -1065225233 ^ -392012106);
                        id_3671.id_3719(-1386907360, var4);
                        var10000 = (int)(3702522502917553173L ^ var4 ^ -269597884552459499L);
                        var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -776732862 ^ -392012106)));
                        var6 += 3;
                        continue;
                    }
            }

            int var65 = (Integer.rotateRight(1779093207 ^ var4, 16) - -609440956) * 1779093207;
            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -776732862 ^ -392012106)));
        }
    }

    private static void id_3705() {
        int var2 = 0;
        int var0 = 1102180432;
        var0 = Integer.rotateLeft(var0 * -686397603, 16) ^ 515878119;
        int var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ 1033401130 ^ 1033401130;

        while (true) {
            var2 = var1 - 1741095619 ^ 1741095619 ^ var0;
            if (var2 > -78168801) {
                if (var2 > 1089218741) {
                    if (var2 > 1698068337) {
                        if (var2 == 2020189156) {
                            int var36 = Integer.rotateRight(986324579 ^ var0, 10) + 584535352;
                            var1 = (var0 ^ 42497272 ^ 1741095619) + 1741095619 + -553298611 - -553298611;
                            var36 = (Integer.rotateLeft(1660845688 ^ var0, 15) + 19853251) * 1660845689;
                            var36 = (int)(627273692408971724L ^ var0 ^ -1061770564856726344L);
                            var1 = (int)((var0 ^ -413392457 ^ 1741095619) + 1741095619 ^ -5714576207828338268L ^ -5714576207828338268L);
                            var36 = (int)(4794855785859537240L ^ var0 ^ -9030422627007125308L);
                            var1 = (int)((var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ 7520855045800208278L ^ 7520855045800208278L);
                            var2++;
                            continue;
                        }

                        if (var2 == 2100094090) {
                            int var34 = (Integer.rotateRight(-432777194 ^ var0, 15) - -457946651) * -432777193;
                            var1 = (var0 ^ 1381577797 ^ 1741095619) + 1741095619 ^ 745500963 ^ 745500963;
                            var34 = Integer.rotateLeft(-1781742132 ^ var0, 5) - 673813231;

                            try {
                                var2 += 3;
                                var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ -169348193 ^ -169348193;
                            } catch (ArithmeticException var3) {
                                var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ 278558335 ^ 278558335;
                            }

                            var2--;
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(1038108861 ^ var0, 10) - -2105119202) * 1038108861;
                        var10000 = (int)(-48723207849186481L ^ var0 ^ 3490433859671577460L);
                    } else {
                        if (var2 == 1511070806) {
                            int var43 = (Integer.rotateRight(1521935091 ^ var0, 14) + 8592040) * 1521935091;

                            try {
                                var2 += 4;
                                if ((4333730525704179615L ^ var0 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ -545848322 ^ -545848322;
                            } catch (UnsupportedOperationException var4) {
                                var1 = Integer.reverse(Integer.reverse((var0 ^ -1385706105 ^ 1741095619) + 1741095619));
                            }

                            var2 += 5;
                            continue;
                        }

                        if (var2 == 1698068337) {
                            int var42 = (Integer.rotateRight(798804438 ^ var0, 8) - -933621723) * 798804439;
                            throw new CancellationException("Neuro train".concat("ing cancelled"));
                        }

                        int var40 = (Integer.rotateLeft(-1478834279 ^ var0, 7) + 1474022082) * -1478834279;
                        var40 = (int)(7307206549172448079L ^ var0 ^ 3330556072899995393L);
                    }
                } else {
                    if (var2 == 21163995) {
                        int var50 = Integer.rotateLeft(-1377719672 ^ var0, 8) + 313607603;
                        var1 = (var0 ^ -621956997 ^ 1741095619) + 1741095619 ^ -1913563321 ^ -1913563321;
                        var50 = Integer.rotateLeft(1185022368 ^ var0, 11) + -1845767781;
                        var1 = (var0 ^ 298499111 ^ 1741095619) + 1741095619 + -343140641 - -343140641;
                        var50 = (Integer.rotateRight(-685704937 ^ var0, 13) - 291227908) * -685704937;
                        var1 = (int)((var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ -783865687073781646L ^ -783865687073781646L);
                        var2 -= 5;
                        continue;
                    }

                    if (var2 == 934899197) {
                        int var48 = (Integer.rotateRight(2065971038 ^ var0, 18) - -306162787) * 2065971039;
                        var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ 1864383474 ^ 1864383474;
                        var48 = (Integer.rotateRight(1397888983 ^ var0, 13) - 458129988) * 1397888983;
                        var2 += 3;
                        continue;
                    }

                    int var44 = (Integer.rotateLeft(-2121258915 ^ var0, 3) - -1261272450) * -2121258915;
                    var44 = (int)(4837576697292581711L ^ var0 ^ -1031180166208345196L);
                    if (var2 == 1089218741) {
                        var44 = Integer.rotateRight(623745090 ^ var0, 7) + -2065494215;
                        var1 = (int)((var0 ^ -285007562 ^ 1741095619) + 1741095619 ^ 8770961847131232393L ^ 8770961847131232393L);
                        var44 = (Integer.rotateRight(-967190722 ^ var0, 11) - 155103165) * -967190721;
                        var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 + 2038465836 - 2038465836;
                        var2 -= 5;
                        continue;
                    }
                }
            } else if (var2 > -559516290) {
                if (var2 > -344150913) {
                    if (var2 == -170817991) {
                        int var56 = (Integer.rotateLeft(1882978033 ^ var0, 17) + -1683978646) * 1882978033;
                        var56 = (int)(-5581832629284181169L ^ var0 ^ 5541823489938868419L);

                        try {
                            if ((2801968773604486967L ^ var0 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ -39521884 ^ -39521884;
                        } catch (IllegalArgumentException var6) {
                            var1 = (int)((var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ -3204140475685046007L ^ -3204140475685046007L);
                        }
                        continue;
                    }

                    if (var2 == -78168801) {
                        int var55 = Integer.rotateLeft(-1245334048 ^ var0, 9) + 122594651;

                        try {
                            var2--;
                            if ((2119915491835656651L ^ var0 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 + 472692911 - 472692911;
                        } catch (IllegalStateException var5) {
                            var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 + -1557772024 - -1557772024;
                        }

                        var2 -= 2;
                        continue;
                    }

                    int var53 = (Integer.rotateLeft(-2013999371 ^ var0, 3) - 2063773414) * -2013999371;
                    var53 = (int)(4991783649764764495L ^ var0 ^ 4386650185518360413L);
                } else {
                    if (var2 == -403248899) {
                        int var62 = Integer.rotateLeft(-2143244352 ^ var0, 3) + -1942820997;
                        return;
                    }

                    if (var2 == -344150913) {
                        int var59 = Integer.rotateRight(-1222033853 ^ var0, 9) + 844900696;
                        var1 = (var0 ^ 1736578817 ^ 1741095619) + 1741095619 + 582424861 - 582424861;
                        var59 = Integer.rotateRight(-1041973237 ^ var0, 11) + 2131812496;
                        var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ -1720295131 ^ -1720295131;
                        var59 = (Integer.rotateRight(2146012822 ^ var0, 18) - -2119834779) * 2146012823;
                        var2 += 4;
                        continue;
                    }

                    int var58 = Integer.rotateRight(-450510742 ^ var0, 15) + -1007686639;
                }
            } else {
                if (var2 == -1875200239) {
                    int var72 = Integer.rotateRight(955626222 ^ var0, 10) - -367113715;
                    var1 = (var0 ^ 1677874267 ^ 1741095619) + 1741095619;
                    var72 = Integer.rotateRight(-1507276021 ^ var0, 7) + 592328080;
                    var1 = Integer.reverse(Integer.reverse((var0 ^ -1385706105 ^ 1741095619) + 1741095619));
                    var2 -= 4;
                    continue;
                }

                if (var2 == -1385706105) {
                    int var69 = Integer.rotateRight(193206403 ^ var0, 4) + 1767675672;
                    if (!Thread.currentThread().isInterrupted()) {
                        var69 = (int)(6933181887968252901L ^ var0 ^ -4245808432358265410L);
                        var1 = (var0 ^ -1729341264 ^ 1741095619) + 1741095619 + 355138863 - 355138863;
                        var69 = (int)(-6065281138738834213L ^ var0 ^ 7535016421337660022L);
                        var1 = (var0 ^ -403248899 ^ 1741095619) + 1741095619 ^ 769684609 ^ 769684609;
                        var2 += 2;
                    } else {
                        try {
                            var2 -= 5;
                            if ((-1769324579653740709L ^ var0 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var1 = Integer.reverse(Integer.reverse((var0 ^ 1698068337 ^ 1741095619) + 1741095619));
                        } catch (IllegalArgumentException var7) {
                            var1 = (var0 ^ 1698068337 ^ 1741095619) + 1741095619 + -1334717642 - -1334717642;
                        }

                        var2++;
                    }
                    continue;
                }

                if (var2 == -559516290) {
                    int var65 = Integer.rotateLeft(1888111748 ^ var0, 17) - -1524833481;
                    var1 = Integer.reverse(Integer.reverse((var0 ^ 1236643074 ^ 1741095619) + 1741095619));
                    var65 = Integer.rotateLeft(1912004868 ^ var0, 17) - -784146761;
                    var65 = (int)(5127955763853687355L ^ var0 ^ -6034106176456547451L);
                    var1 = (var0 ^ -1493132736 ^ 1741095619) + 1741095619 + -1288140626 - -1288140626;
                    var65 = (int)(6308038254607292667L ^ var0 ^ -5490228445221682492L);
                    var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ -984338434 ^ -984338434;
                    var2 -= 3;
                    continue;
                }
            }

            int var63 = Integer.rotateLeft(1068762945 ^ var0, 10) + -1154842598;
            var63 = (int)(-214297581544215729L ^ var0 ^ -5798240371780069412L);
            var1 = (var0 ^ -1385706105 ^ 1741095619) + 1741095619 ^ -1374729827 ^ -1374729827;
        }
    }

    public float id_3720() {
        int var1 = -1457460441;
        var1 = Integer.rotateLeft(var1 * 387810929, 19) ^ 1748823128;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -913365323;
        if ((var2 ^ var1) != -913365323) {
            int var10000 = (1622134162 ^ var1) - 1756047350;
        }

        return this.id_3664;
    }

    public float id_3721() {
        int var1 = id_3671.id_1867(681624144);
        int var2 = var1 ^ -255845242;
        if ((var2 ^ var1) != -255845242) {
            int var10000 = (Integer.rotateRight(-664740138 ^ var1, 14) - 941136677) * -664740137;
        }

        return this.id_3663;
    }

    public int id_3722() {
        int var1 = -1868226944;
        var1 = Integer.rotateLeft(var1 * -1015550915, 8) ^ -638005515;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1843058907;
        if ((var2 ^ var1) != -1843058907) {
            int var10000 = (41957797 ^ var1) + -214161527;
        }

        return this.id_3662;
    }

    private static float[] id_3675(DataInput var0, int var1) throws IOException {
        try {
            int var5 = 79718208;
            var5 = Integer.rotateLeft(var5 * -566227215, 10) ^ 125778469;
            int var6 = var5 ^ 955782922;
            if ((var6 ^ var5) != 955782922) {
                int var10000 = (1010331722 ^ var5) + 1167047994;
            }

            if ((213 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        int var2 = var0.readInt();
        if (var2 != var1) {
            throw new IOException(id_3696("Corrupt Neur", Cls_145("쁲耽䁪x쁴聺䁵i쀽聼䁯o쁼聤", Cls_036(-86733162) ^ 1649042088, 1371906568 + 1804611226, 1337163862 - 2145682298)));
        }

        float[] var3 = new float[var2];

        for (int var4 = 0; var4 < var2; var4++) {
            var3[var4] = var0.readFloat();
            if (!id_3707(var3[var4])) {
                throw new IOException("Non-finite valu".concat("e in Neuro model"));
            }
        }

        return var3;
    }
}
