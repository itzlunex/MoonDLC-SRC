package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Removals", category = ModuleCategory.Cls_213, desc = "Removes bad visual and sound effects")
public class RemovalsModule extends ModuleBase {
    private static RemovalsModule id_9770;
    private final Cls_019 id_3957 = new Cls_019(this, "effects");
    private final Cls_658 id_0081 = new Cls_658(this.id_3957, "hurtCam").id_0577();
    private final Cls_658 id_0779 = new Cls_658(this.id_3957, "scoreboard");
    private final Cls_658 Cls_355 = new Cls_658(this.id_3957, "bossBar");
    private final Cls_658 id_2564 = new Cls_658(this.id_3957, "portal");
    private final Cls_658 Cls_278 = new Cls_658(this.id_3957, "fire");
    private final Cls_658 Cls_054 = new Cls_658(this.id_3957, "clip");
    private final Cls_658 id_5978 = new Cls_658(this.id_3957, "water");
    private final Cls_658 Cls_754 = new Cls_658(this.id_3957, "nausea");
    private final Cls_658 id_9771 = new Cls_658(this.id_3957, "blindness");
    private final Cls_658 id_6668 = new Cls_658(this.id_3957, "darkness");
    private final Cls_658 id_9772 = new Cls_658(this.id_3957, "pumpkin");
    private final Cls_658 id_4918 = new Cls_658(this.id_3957, "fov");
    private final Cls_658 id_7602 = new Cls_658(this.id_3957, "breakPa".concat("rticles"));
    private final Cls_658 id_9773 = new Cls_658(this.id_3957, "weather");
    private final Cls_658 id_4888 = new Cls_658(this.id_3957, "glowing");
    private final Cls_658 id_7738 = new Cls_658(this.id_3957, "lava");
    private final Cls_019 id_9774 = new Cls_019(this, "sounds");
    private final Cls_658 id_2315 = new Cls_658(this.id_9774, "beacon");
    private final Cls_658 id_4115 = new Cls_658(this.id_9774, "weatherSound");
    private final Cls_658 id_1098 = new Cls_658(this.id_9774, "phantoms");
    private final Cls_658 id_0701 = new Cls_658(this.id_9774, "waterSound");
    private final Cls_658 id_1228 = new Cls_658(this.id_9774, "lavaSound");
    private static final int id_6723 = -231942159;
    private static final int id_9775 = -85023323;
    private static final int id_6450 = -1486061136;
    private static final int Cls_217 = 1889907923;
    private static final int hhlpwyx9 = 63054820;
    private static final int acxv7bog = 2000673402;

    public RemovalsModule() {
        id_9770 = this;
        this.id_1612(false);
    }



    public Cls_658 id_2932() {
        int var1 = Cls_810.id_8563(-1685884798);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -218439514;
        if ((var2 ^ var1) != -218439514) {
            int var10000 = Integer.rotateLeft(1769574436 ^ var1, 16) - -904522857;
        }

        return this.id_0081;
    }

    public static RemovalsModule id_9776() {
        int var0 = -1294995146;
        var0 = Integer.rotateLeft(var0 * 657335347, 19) ^ 1173074077;
        int var1 = var0 ^ -45482494;
        if ((var1 ^ var0) != -45482494) {
            int var10000 = (1334185780 ^ var0) - -1307466632;
        }

        return id_9770;
    }

    public boolean id_9777() {
        try {
            int var1 = -169976075;
            var1 = Integer.rotateLeft(var1 * 1015166875, 26) ^ 1085430140;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1951669811;
            if ((var2 ^ var1) != 1951669811) {
                int var10000 = (-2121645882 ^ var1) + 2104029920;
            }

            if ((689 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return id_9778(this) && this.id_4888.id_0525();
    }

    private static boolean id_9779(Cls_658 var0) {
        int var1 = Cls_810.id_8563(-833896772);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1050694549;
        if ((var2 ^ var1) != 1050694549) {
            int var10000 = Integer.rotateLeft(-252973783 ^ var1, 17) + 820991794;
            var10000 = (int)(3628004728670317391L ^ var1 ^ 8887998013075212643L);
        }

        return var0.id_0525();
    }

    public Cls_658 id_1096() {
        int var1 = 213093498;
        var1 = Integer.rotateLeft(var1 * 106873601, 10) ^ -2047473281;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ 1749099052;
        if ((var2 ^ var1) != 1749099052) {
            int var10000 = (1693625942 ^ var1) - -321077277;
        }

        return this.id_9772;
    }

    public boolean id_9780() {
        int var1 = 1161672483;
        var1 = Integer.rotateLeft(var1 * 741126387, 3) ^ 1184900419;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -1627296264;
        if ((var2 ^ var1) != -1627296264) {
            int var10000 = (-633546021 ^ var1) - 1527766916;
        }

        if (id_0274()) {
            throw null;
        } else {
            return this.id_0007() && id_9779(this.id_0779);
        }
    }

    public Cls_658 id_9781() {
        int var1 = 1999240176;
        var1 = Integer.rotateLeft(var1 * -893032999, 11) ^ -1449715199;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ -932670913;
        if ((var2 ^ var1) != -932670913) {
            int var10000 = (-1086232113 ^ var1) + -999696861;
        }

        return this.id_2564;
    }

    private static CallSite id_4387(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1064117255;
            var15 = Integer.rotateLeft(var15 * -1393931253, 16) ^ -1107984136;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 10);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 530091673;
            if ((var16 ^ var15) != 530091673) {
                int var10000 = (552970910 ^ var15) - 1121233744;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_6450 ^ var1.hashCode() ^ var5 + Cls_217 ^ var8 * 1556275237 ^ id_6450, 20) ^ Cls_217);
            }

            String[] var9 = id_9782(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public boolean Cls_239() {
        int var1 = Cls_810.id_8563(-761215443);
        int var2 = var1 ^ 528346647;
        if ((var2 ^ var1) != 528346647) {
            int var10000 = (Integer.rotateRight(-841144262 ^ var1, 12) + -232423871) * -841144261;
        }

        return this.id_0007() && this.id_5978.id_0525();
    }

    public Cls_658 id_9453() {
        int var1 = -1256187143;
        var1 = Integer.rotateLeft(var1 * -782707053, 17) ^ -188162449;
        int var2 = var1 ^ -1694267406;
        if ((var2 ^ var1) != -1694267406) {
            int var10000 = (774085899 ^ var1) + -1368391381;
        }

        return this.id_1098;
    }

    public Cls_658 id_8597() {
        int var1 = -692808522;
        var1 = Integer.rotateLeft(var1 * -2038950161, 27) ^ -1688678741;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ 1844304337;
        if ((var2 ^ var1) != 1844304337) {
            int var10000 = (-1151775385 ^ var1) - -1982613030;
        }

        return this.id_2315;
    }

    public Cls_658 id_9783() {
        int var1 = 892984396;
        var1 = Integer.rotateLeft(var1 * 441390749, 8) ^ -795616713;
        int var2 = var1 ^ 439333686;
        if ((var2 ^ var1) != 439333686) {
            int var10000 = (789999482 ^ var1) - -905847511;
        }

        return this.id_0701;
    }

    public Cls_658 id_9784() {
        int var1 = 158924675;
        var1 = Integer.rotateLeft(var1 * 858706017, 9) ^ 878642247;
        int var2 = var1 ^ -1687883049;
        if ((var2 ^ var1) != -1687883049) {
            int var10000 = (-1843655340 ^ var1) - -441551267;
        }

        return this.id_9771;
    }

    public Cls_658 id_9785() {
        int var1 = Cls_810.id_8563(1450553175);
        int var2 = var1 ^ 1004648552;
        if ((var2 ^ var1) != 1004648552) {
            int var10000 = (Integer.rotateRight(1838421823 ^ var1, 16) - 1229746140) * 1838421823;
        }

        return this.id_1228;
    }

    public Cls_658 id_9786() {
        int var1 = 1623368090;
        var1 = Integer.rotateLeft(var1 * 902499991, 25) ^ -1384449065;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 1869209212;
        if ((var2 ^ var1) != 1869209212) {
            int var10000 = (262897638 ^ var1) - -2074862265;
        }

        return this.id_5978;
    }

    public Cls_658 id_9787() {
        int var1 = -1940522894;
        var1 = Integer.rotateLeft(var1 * -1180676253, 14) ^ 2126403829;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -702161889;
        if ((var2 ^ var1) != -702161889) {
            int var10000 = (1517298797 ^ var1) + -1111851260;
        }

        return this.id_9773;
    }

    public Cls_658 id_9788() {
        int var1 = -1200939436;
        var1 = Integer.rotateLeft(var1 * -669264117, 8) ^ -22751618;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 1699615150;
        if ((var2 ^ var1) != 1699615150) {
            int var10000 = (-584773638 ^ var1) + -1214046023;
        }

        return this.id_0779;
    }

    public Cls_658 id_9789() {
        int var1 = 1589899153;
        var1 = Integer.rotateLeft(var1 * 857653533, 21) ^ 400575271;
        int var2 = var1 ^ 1899984203;
        if ((var2 ^ var1) != 1899984203) {
            int var10000 = (805083866 ^ var1) - 1117860662;
        }

        return this.Cls_054;
    }

    public Cls_658 id_9790() {
        int var1 = -2076248853;
        var1 = Integer.rotateLeft(var1 * -680659243, 27) ^ -335624789;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -693904430;
        if ((var2 ^ var1) != -693904430) {
            int var10000 = (1386032953 ^ var1) - 83999041;
        }

        return this.id_4115;
    }

    public Cls_658 id_9791() {
        int var1 = -1895598687;
        var1 = Integer.rotateLeft(var1 * -1868762825, 18) ^ 248434785;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 1965800683;
        if ((var2 ^ var1) != 1965800683) {
            int var10000 = (-97990326 ^ var1) + 152246079;
        }

        return this.id_7602;
    }

    public Cls_658 id_9792() {
        int var1 = Cls_810.id_8563(-1884150135);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ 1186278085;
        if ((var2 ^ var1) != 1186278085) {
            int var10000 = Integer.rotateLeft(-922284980 ^ var1, 12) - 1547181167;
        }

        return this.id_9773;
    }

    public Cls_658 id_2633() {
        int var1 = 1020980778;
        var1 = Integer.rotateLeft(var1 * 1355009829, 26) ^ -1027698339;
        int var2 = var1 ^ 738242279;
        if ((var2 ^ var1) != 738242279) {
            int var10000 = (282738893 ^ var1) - 52083364;
        }

        return this.id_0081;
    }

    public Cls_658 id_9793() {
        int var1 = Cls_810.id_8563(1620819630);
        int var2 = var1 ^ -87765119;
        if ((var2 ^ var1) != -87765119) {
            int var10000 = Integer.rotateRight(-1705021137 ^ var1, 6) - -1242803220;
        }

        return this.Cls_355;
    }

    public Cls_658 id_9181() {
        int var1 = 1592670810;
        var1 = Integer.rotateLeft(var1 * 673505427, 26) ^ -1569717811;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ 1306479735;
        if ((var2 ^ var1) != 1306479735) {
            int var10000 = (322008621 ^ var1) + 1196426451;
        }

        return this.Cls_754;
    }

    public Cls_658 CameraClipModule() {
        int var1 = -846980102;
        var1 = Integer.rotateLeft(var1 * -1213948587, 6) ^ 1131337002;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ 886057368;
        if ((var2 ^ var1) != 886057368) {
            int var10000 = (-111922590 ^ var1) - -729262141;
        }

        return this.id_4918;
    }

    public Cls_658 id_9794() {
        int var1 = -597490550;
        var1 = Integer.rotateLeft(var1 * 1478785221, 26) ^ 537024528;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ 1216382892;
        if ((var2 ^ var1) != 1216382892) {
            int var10000 = (-1797029082 ^ var1) + 834372890;
        }

        return this.Cls_054;
    }

    public boolean id_0713() {
        try {
            int var1 = 555872202;
            var1 = Integer.rotateLeft(var1 * -1523950083, 4) ^ -1194606020;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 867742505;
            if ((var2 ^ var1) != 867742505) {
                int var10000 = (312040675 ^ var1) - 72149779;
            }

            if ((854 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (id_9795()) {
            throw null;
        } else {
            return id_9796(this) && this.id_0081.id_0525();
        }
    }

    public boolean id_9797() {
        try {
            int var1 = -905604055;
            var1 = Integer.rotateLeft(var1 * 364817181, 15) ^ -1512820105;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1952649871;
            if ((var2 ^ var1) != 1952649871) {
                int var10000 = (-1100577114 ^ var1) - 468664790;
            }

            if ((873 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = this.id_0007() && this.Cls_054.id_0525() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 24827;
        }

        return var6 != 0;
    }

    public boolean id_9798() {
        int var1 = 1543931578;
        var1 = Integer.rotateLeft(var1 * -1400027323, 11) ^ -1848560761;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ -285879379;
        if ((var2 ^ var1) != -285879379) {
            int var10000 = (-1292675817 ^ var1) + 525478804;
        }

        return this.id_0007() && id_3198(this.Cls_278);
    }

    public Cls_658 id_9799() {
        int var1 = -949717440;
        var1 = Integer.rotateLeft(var1 * 1349231057, 11) ^ 1588019116;
        int var2 = var1 ^ -1237694437;
        if ((var2 ^ var1) != -1237694437) {
            int var10000 = (1902001755 ^ var1) + 1827022199;
        }

        return this.id_9773;
    }

    public Cls_658 id_7213() {
        int var1 = Cls_810.id_8563(153862726);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -175381413;
        if ((var2 ^ var1) != -175381413) {
            int var10000 = (Integer.rotateLeft(-56613347 ^ var1, 18) - -1681769282) * -56613347;
            var10000 = (int)(4472787051620920143L ^ var1 ^ -1355439339378978316L);
        }

        return this.id_7602;
    }

    public Cls_658 id_6537() {
        int var1 = -942734034;
        var1 = Integer.rotateLeft(var1 * -336830053, 3) ^ -559975876;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ 136245255;
        if ((var2 ^ var1) != 136245255) {
            int var10000 = (-808323799 ^ var1) - -950942771;
        }

        return this.Cls_278;
    }

    private static boolean id_9800(Cls_658 var0) {
        int var1 = 1417611832;
        var1 = Integer.rotateLeft(var1 * 2040574517, 15) ^ 1934514662;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 964197869;
        if ((var2 ^ var1) != 964197869) {
            int var10000 = (1829205973 ^ var1) - 123978128;
        }

        return var0.id_0525();
    }

    private static boolean id_9795() {
        int var0 = -1837190723;
        var0 = Integer.rotateLeft(var0 * 1851570747, 8) ^ -232891451;
        int var1 = var0 ^ 295145649;
        if ((var1 ^ var0) != 295145649) {
            int var10000 = (-2081873652 ^ var0) - -2077548406;
        }

        return Cls_834.id_0025();
    }

    public boolean id_9801() {
        int var1 = 158845437;
        var1 = Integer.rotateLeft(var1 * 347269939, 3) ^ 41255193;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -397174096;
        if ((var2 ^ var1) != -397174096) {
            int var10000 = (-517713075 ^ var1) + -1923406105;
        }

        return this.id_0007() && (id_9802(this.Cls_754) || this.id_9771.id_0525() || id_9800(this.id_6668));
    }

    private static String id_9632(String var0, int var1, int var2, int var3) {
        int var6 = -1684985127;
        var6 = Integer.rotateLeft(var6 * -786579523, 26) ^ -2031189302;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight(var1 ^ var6, 9);
        int var7 = var6 ^ -1989698749;
        if ((var7 ^ var6) != -1989698749) {
            int var10000 = (318157210 ^ var6) - -595713573;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1277769241 ^ var2 - var5) + id_9775, 17) ^ id_6723 + var5 * -340158625);
        }

        return new String(var4);
    }

    private static boolean id_9802(Cls_658 var0) {
        int var1 = -1426204247;
        var1 = Integer.rotateLeft(var1 * -5291957, 16) ^ -1940463247;
        int var2 = var1 ^ -304775948;
        if ((var2 ^ var1) != -304775948) {
            int var10000 = (1193846109 ^ var1) + 1549230325;
        }

        return var0.id_0525();
    }

    private static boolean id_3198(Cls_658 var0) {
        int var1 = -1935235073;
        var1 = Integer.rotateLeft(var1 * 290912999, 13) ^ -477967888;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ 1885977063;
        if ((var2 ^ var1) != 1885977063) {
            int var10000 = (-53535208 ^ var1) - 318258687;
        }

        return var0.id_0525();
    }

    public boolean id_9803() {
        int var1 = -1829728385;
        var1 = Integer.rotateLeft(var1 * 839684933, 26) ^ -1875563777;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1660113391;
        if ((var2 ^ var1) != 1660113391) {
            int var10000 = (-268181872 ^ var1) - -484349569;
        }

        return this.id_0007() && this.Cls_355.id_0525();
    }

    private static String[] z6pj0m67vb(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] id_9782(String var0) {
        int var5 = -109289020;
        var5 = Integer.rotateLeft(var5 * 1086534021, 28) ^ 748441484;
        int var6 = var5 ^ -141810421;
        if ((var6 ^ var5) != -141810421) {
            int var10000 = (250627279 ^ var5) + -1464407113;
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

    private static boolean id_9778(RemovalsModule var0) {
        int var1 = -450465947;
        var1 = Integer.rotateLeft(var1 * -1912807047, 22) ^ 840213991;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -8139879;
        if ((var2 ^ var1) != -8139879) {
            int var10000 = (447063292 ^ var1) - -587833443;
        }

        return var0.id_0007();
    }

    private static boolean id_9796(RemovalsModule var0) {
        int var1 = Cls_810.id_8563(224456410);
        int var2 = var1 ^ 153869420;
        if ((var2 ^ var1) != 153869420) {
            int var10000 = (Integer.rotateRight(72037046 ^ var1, 3) - -1988574395) * 72037047;
        }

        return var0.id_0007();
    }

    private static boolean id_0274() {
        int var0 = 223467155;
        var0 = Integer.rotateLeft(var0 * -240656281, 9) ^ -1779650034;
        int var1 = var0 ^ -1614143364;
        if ((var1 ^ var0) != -1614143364) {
            int var10000 = (-1835272465 ^ var0) + -309048920;
        }

        return Cls_834.id_0025();
    }

    private static CallSite j9sf4w92bo8vp5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ hhlpwyx9 ^ var1.hashCode() ^ var5 + acxv7bog + var8 * -1063941805) + hhlpwyx9) ^ acxv7bog
                );
            }

            String[] var9 = z6pj0m67vb(new String(var7));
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
}
