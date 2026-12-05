package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.class_1309;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public class Cls_174 {
    private final Deque id_3297 = new ArrayDeque();
    private final Deque id_3298 = new ArrayDeque();
    private final Deque id_3299 = new ArrayDeque();
    private final Deque<Float> id_3300 = new ArrayDeque<>();
    private float id_3301 = 0.0F;
    public float Cls_340 = 0.0F;
    public float id_3302 = 0.0F;
    public float id_3303 = 1.0F;
    public float id_3202 = 0.0F;
    private static final int id_3304 = -2144758323;
    private static final int id_3305 = 942124177;
    private static final int id_3306 = 1098472106;
    private static final int id_0946 = -717845599;
    private static final int x0fxeqgg2o = 2054330885;
    private static final int rq9fyllv0th = -1040918626;



    private static String id_3307(String var0, String var1) {
        int var2 = 233209384;
        var2 = Integer.rotateLeft(var2 * 1085182377, 8) ^ 1835914502;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ 990318225;
        if ((var3 ^ var2) != 990318225) {
            int var10000 = (920744121 ^ var2) + -9263351;
        }

        return var0.concat(var1);
    }

    private static int id_3308(int var0) {
        int var1 = id_3309.id_3310(-1960982858);
        var1 = Integer.rotateRight(var0 ^ var1, 23);
        int var2 = var1 ^ 1007508887;
        if ((var2 ^ var1) != 1007508887) {
            int var10000 = Integer.rotateLeft(-1223648479 ^ var1, 9) + 794847290;
            var10000 = (int)(8476395843708316495L ^ var1 ^ -7545637027199760747L);
        }

        return Integer.reverse(var0);
    }

    private static String Cls_406(String var0, String var1) {
        int var2 = -1583183008;
        var2 = Integer.rotateLeft(var2 * -524140931, 15) ^ -1701947420;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 753128101;
        if ((var3 ^ var2) != 753128101) {
            int var10000 = (-1925097019 ^ var2) + -777866329;
        }

        return var0.concat(var1);
    }

    private static String id_3311(String var0, int var1, int var2, int var3) {
        int var4 = 2078523106;
        var4 = Integer.rotateLeft(var4 * 1832345071, 25) ^ 948085033;
        var4 = Integer.rotateRight(var2 ^ var4, 22);
        int var5 = var4 ^ 347897554;
        if ((var5 ^ var4) != 347897554) {
            int var10000 = (1868546096 ^ var4) - 1181328741;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static String id_1441(String var0, int var1, int var2, int var3) {
        int var4 = 1004816237;
        var4 = Integer.rotateLeft(var4 * -910112911, 12) ^ 23440890;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -544878174;
        if ((var5 ^ var4) != -544878174) {
            int var10000 = (-463366449 ^ var4) + 1734744952;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3313(String var0, String var1) {
        int var2 = id_3309.id_3310(1905751717);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 26508725;
        if ((var3 ^ var2) != 26508725) {
            int var10000 = (Integer.rotateLeft(1879247632 ^ var2, 17) + -1799621077) * 1879247633;
        }

        return var0.concat(var1);
    }

    public void id_3314(float var1) {
        this.id_3298.add(Math.abs(var1));
        if (this.id_3298.size() > 15) {
            this.id_3298.removeFirst();
        }
    }

    public List id_3315(class_746 var1, class_1309 var2, float var3, float var4, float var5, float var6, String var7) {
        try {
            int var19 = 2115925464;
            var19 = Integer.rotateLeft(var19 * 1123782879, 26) ^ 2125993045;
            var19 = System.identityHashCode(this) ^ var19;
            var19 = Integer.rotateLeft(Float.floatToIntBits(var4) ^ var19, 2);
            int var20 = var19 ^ -1230543473;
            if ((var20 ^ var19) != -1230543473) {
                int var10000 = (-927395753 ^ var19) - 1716157864;
            }

            if ((483 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var21) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ArrayList var8 = new ArrayList();
        float var9 = Math.abs(var5);
        this.id_3297.add(var9);
        if (this.id_3297.size() > -358063100 + 358063130) {
            this.id_3297.removeFirst();
        }

        if (this.id_3301 != 0.0F && var9 > Float.intBitsToFloat(1090446155 - 62002814)) {
            boolean var10 = var5 * this.id_3301 < 0.0F;
            this.id_3300.add(var10 ? 1.0F : 0.0F);
            if (this.id_3300.size() > -2141329871 + 2141329891) {
                this.id_3300.removeFirst();
            }
        }

        if (this.id_3300.size() >= (869915784 ^ 869915800)) {
            float var22 = 0.0F;

            for (float var12 : this.id_3300) {
                var22 += var12;
            }

            float var26 = var22 / this.id_3300.size();
            this.id_3302 = var26;
            if (var26 > Float.intBitsToFloat(800534468 + 260121128) && var9 > Float.intBitsToFloat(1090151728 + -38220285)) {
                var8.add(
                    new Cls_640(
                        id_1775.id_3316,
                        "POLAR-ML-".concat("A-JITTER"),
                        "High-Frequency Alternating Jitter (Spectral Noise Flaw)",
                        Float.intBitsToFloat(id_0731(1823981917 ^ -1849204091, 30)),
                        String.format(
                            id_3307(
                                id_1441(
                                    "薦薝薝薒薇薆薁薒薟藓藁藃薻薉藓薀薚薔薝藓薜薀薐薚薟薟薒薇薚薜薝藓藛薠",
                                    id_3308(1084076769) ^ 1835465951,
                                    Integer.reverse(-1084367790) ^ 1767630820,
                                    538713471 - -364654352
                                ),
                                "ign-flip rate: %.1f%% > Max: 72.0%%)"
                            ),
                            var26 * id_0281(Integer.rotateLeft(-70254389 ^ -229173, 4))
                        ),
                        var26,
                        Double.longBitsToDouble(4827518930305363533L ^ 9014448192027162951L),
                        "Use low-frequency (8-12Hz) smooth tremor instead of alternating 1-tick direction flips."
                    )
                );
            }
        }

        if (this.id_3297.size() >= (1843324767 ^ 1843324747)) {
            float var23 = id_3317(this, this.id_3297, id_3318(2061603681) ^ -2033612970);
            this.Cls_340 = var23;
            if (var23 > Float.intBitsToFloat(452857091 - -624324062) && var7.equals("Polar Ente".concat("rprise"))) {
                var8.add(
                    new Cls_640(
                        id_1775.id_3316,
                        "POLAR-ML-A-ENTROPY",
                        id_3319(
                            id_3320(
                                "Synthetic ".concat("High Entropy ("),
                                id_3312("ꉀꉻꉼꉳꉺꉧꉸꈵꉛꉺꉼꉦꉰ", 302882191 - -1700111534, id_3321(-1355328245 ^ 310334588, 4), 205091577 + 698276246)
                            ),
                            id_3322(
                                "\uefbe\uefcd\ueff7\ueff9\ueff0\uefff\uefea\uefeb\uefec\ueffb\uefb7",
                                id_3323(1759856308 ^ -657406948, 29),
                                -1418934586 ^ -870510383,
                                Integer.rotateLeft(1292661554 ^ 1399309227, 7)
                            )
                        ),
                        Float.intBitsToFloat(Integer.rotateLeft(-1006707244 ^ -150737177, 6)),
                        String.format("Crosshair noise distribution matches unif".concat("orm RNG (Shannon Entropy: %.2f > Max: 2.82)"), var23),
                        var23,
                        Double.longBitsToDouble(-6144417311335442451L ^ -1532303187063417502L),
                        id_3313(
                            id_3312(
                                    "Ⳇ⳱ⳤ\u2cf8\u2cf5\u2cf7⳱Ⲵⳡ⳺⳽Ⳳ⳻⳦⳹Ⲵⳙ\u2cf5Ⳡ⳼Ⲻ⳦\u2cf5⳺⳰⳻⳹Ⲽⲽ",
                                    Integer.reverse(-1101551718) ^ 282483744,
                                    742453536 ^ -877987239,
                                    id_3324(1692344452) ^ 350009257
                                )
                                .concat(" jitter with 1/f Pink Nois"),
                            "e or BiomechanicalAimModel."
                        )
                    )
                );
            }
        }

        if (var2 != null && var2.method_5805()) {
            float var24 = id_3325(id_0406.id_3326(var2.method_5829().method_1005()));
            float var27 = id_0406.id_3326(var2.method_5829().method_1005()).id_0029();
            float var29 = (float)Math.hypot(id_0406.id_1475(var3, var24), var4 - var27);
            this.id_3299.add(var29);
            if (this.id_3299.size() > -1254093189 - -1254093209) {
                this.id_3299.removeFirst();
            }

            if (this.id_3299.size() >= 197140404 + -197140389) {
                float var13 = this.id_2584(this.id_3299);
                this.id_3303 = var13;
                boolean var14 = var1.method_18798().method_1027() > Double.longBitsToDouble(1117480207373695792L ^ 3528126872865468235L)
                    || var2.method_18798().method_1027() > Double.longBitsToDouble(934892143573035972L ^ 3714657784031575999L);

                double var15;
                if (id_3312(
                    "ꘗ꘨ꘫ꘦\ua635ꙧꘂ꘩\ua633꘢\ua635\ua637\ua635\ua62e\ua634꘢",
                    Integer.rotateLeft(1574610012 ^ -806054675, 13),
                    -1976310113 ^ -41584133,
                    id_2762(495656247) ^ -647979721
                ).equals(var7)) {
                    var15 = Double.longBitsToDouble(795567239631358184L ^ 3795996623872744595L);
                } else if ("Strict".equals(var7)) {
                    var15 = Double.longBitsToDouble(7214046674334138313L ^ 6594651541446043219L);
                } else {
                    var15 = Double.longBitsToDouble(-4904829115021094176L ^ -8906404152112387046L);
                }
                if (var14 && var13 < var15) {
                    var8.add(
                        new Cls_640(
                            id_1775.id_3316,
                            "POLAR".concat("-ML-B-LOCK"),
                            "Static Crosshair Lock (Target-Relative Offset Invariance)",
                            Float.intBitsToFloat(544231742 - -519443752),
                            String.format("Crosshair rigidly pinned to entity center during movement (Var: %.4f < Min: %.4f)", var13, var15),
                            var13,
                            var15,
                            "Enable orbit drift, deliberate multipoint targeting, or dynamic aim points across the hitbox."
                        )
                    );
                }
            }
        }

        if (this.id_3297.size() >= Integer.rotateLeft(1380909922 ^ -1303444637, 3) && this.id_3298.size() >= (id_3327(1028286711) ^ -283749702)) {
            float var25 = this.id_2584(this.id_3297);
            float var28 = id_3328(this, this.id_3298);
            if (var25 > Float.intBitsToFloat(Integer.rotateLeft(-1029453735 ^ -1029449799, 17)) && var28 < id_3329(990271459 + 58304541)) {
                float var30 = (1.0F - var28 / var25) * id_3330(353715958 - -766687498);
                this.id_3202 = var30;
                var8.add(
                    new Cls_640(
                        id_1775.id_3316,
                        "POLAR-ML-C-RNN",
                        Cls_406("Recurrent Seque", "nce Feature Co").concat("llapse [m3-rnn]"),
                        Float.intBitsToFloat(Integer.rotateLeft(141805717 ^ -38005571, 10)),
                        String.format("Crosshair noise collapsed by %.1f%% on attack ticks (Tracking Var: %.2f vs Attack Var: %.2f)", var30, var25, var28),
                        var30,
                        Double.longBitsToDouble(1852370846526545259L ^ 6476652870161735019L),
                        "Ensure rotational noise ".concat("& smoothing continue s").concat("eamlessly through attack").concat(" ticks without suppression.")
                    )
                );
            }
        }

        this.id_3301 = var5;
        return var8;
    }

    private static String id_3331(String var0, int var1, int var2, int var3) {
        int var4 = id_3309.id_3310(-1549926307);
        var4 = Integer.rotateLeft(var3 ^ var4, 7);
        int var5 = var4 ^ 1760863638;
        if ((var5 ^ var4) != 1760863638) {
            int var10000 = Integer.rotateRight(-882203189 ^ var4, 12) + -1505250608;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static float id_3329(int var0) {
        int var1 = id_3309.id_3310(-1937628810);
        var1 = Integer.rotateLeft(var0 ^ var1, 20);
        int var2 = var1 ^ 1437039681;
        if ((var2 ^ var1) != 1437039681) {
            int var10000 = (Integer.rotateRight(-651862729 ^ var1, 14) - 1340336356) * -651862729;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String id_3332(String var0, int var1, int var2, int var3) {
        int var4 = -1117728958;
        var4 = Integer.rotateLeft(var4 * -2016155359, 20) ^ 1902387793;
        var4 = var1 ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 19);
        int var5 = var4 ^ -551756736;
        if ((var5 ^ var4) != -551756736) {
            int var10000 = (1652298498 ^ var4) - -149830585;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private float id_2855(Deque<Float> var1, int var2) {
        if (var1.isEmpty()) {
            return 0.0F;
        }

        float var3 = 3.4028235E38F;
        float var4 = -3.4028235E38F;

        for (float var6 : var1) {
            if (var6 < var3) {
                var3 = var6;
            }

            if (var6 > var4) {
                var4 = var6;
            }
        }

        if (var4 - var3 < 1.0E-5) {
            return 0.0F;
        }

        int[] var13 = new int[var2];

        for (float var7 : var1) {
            int var8 = (int)((var7 - var3) / (var4 - var3) * (var2 - 1));
            var8 = class_3532.method_15340(var8, 0, var2 - 1);
            var13[var8]++;
        }

        int var15 = var1.size();
        float var16 = 0.0F;

        for (int var11 : var13) {
            if (var11 > 0) {
                float var12 = (float)var11 / var15;
                var16 = (float)(var16 - var12 * (Math.log(var12) / Math.log(2.0)));
            }
        }

        return var16;
    }

    private static CallSite rsw6ujzu1og9t(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ x0fxeqgg2o ^ var1.hashCode()) + var5 + rq9fyllv0th + var8 ^ x0fxeqgg2o, 24) + rq9fyllv0th
                );
            }

            String[] var9 = oev4jaty(new String(var7));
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

    private static int id_3321(int var0, int var1) {
        int var2 = id_3309.id_3310(-628480322);
        var2 = Integer.rotateLeft(var0 ^ var2, 23);
        var2 = Integer.rotateLeft(var1 ^ var2, 6);
        int var3 = var2 ^ -981382859;
        if ((var3 ^ var2) != -981382859) {
            int var10000 = Integer.rotateRight(520843147 ^ var2, 6) + -960487152;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public void id_3333() {
        int var1 = 839081691;
        var1 = Integer.rotateLeft(var1 * 1924547747, 5) ^ -210263396;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ 1112921097;
        if ((var2 ^ var1) != 1112921097) {
            int var10000 = (1884719826 ^ var1) + 1523803739;
        }

        this.id_3297.clear();
        this.id_3298.clear();
        this.id_3299.clear();
        this.id_3300.clear();
        this.id_3301 = 0.0F;
        this.Cls_340 = 0.0F;
        this.id_3302 = 0.0F;
        this.id_3303 = 1.0F;
        this.id_3202 = 0.0F;
    }

    private static CallSite id_3334(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 372906005;
            var15 = Integer.rotateLeft(var15 * -884536231, 17) ^ -802251022;
            var15 = Integer.rotateRight(var5 ^ var15, 9);
            var15 = (var6 != null ? System.identityHashCode(var6) : 0) ^ var15;
            int var16 = var15 ^ 1912925322;
            if ((var16 ^ var15) != 1912925322) {
                int var10000 = (1681847455 ^ var15) + -1199951015;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_3306 ^ var1.hashCode() ^ var5 + id_0946 ^ var8 * 625939751 ^ id_3306, 23) ^ id_0946);
            }

            String[] var9 = id_3335(new String(var7));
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

    private static String id_3336(String var0, int var1, int var2, int var3) {
        int var4 = -1020431072;
        var4 = Integer.rotateLeft(var4 * 78226865, 14) ^ -1876672321;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 17);
        var4 = Integer.rotateLeft(var1 ^ var4, 22);
        int var5 = var4 ^ -361657293;
        if ((var5 ^ var4) != -361657293) {
            int var10000 = (693958931 ^ var4) + 1588032414;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3322(String var0, int var1, int var2, int var3) {
        int var4 = id_3309.id_3310(-381877158);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 49013252;
        if ((var5 ^ var4) != 49013252) {
            int var10000 = (Integer.rotateRight(-338237858 ^ var4, 16) - -1822194531) * -338237857;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static int id_3324(int var0) {
        int var1 = -1270051209;
        var1 = Integer.rotateLeft(var1 * 643517669, 20) ^ -1438049443;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 884408765;
        if ((var2 ^ var1) != 884408765) {
            int var10000 = (-2130997302 ^ var1) - 34416999;
        }

        return Integer.reverse(var0);
    }

    private static String id_3337(String var0, int var1, int var2, int var3) {
        int var4 = 517663170;
        var4 = Integer.rotateLeft(var4 * 421003541, 11) ^ -1312290270;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 20);
        var4 = var1 ^ var4;
        int var5 = var4 ^ 803509418;
        if ((var5 ^ var4) != 803509418) {
            int var10000 = (826178920 ^ var4) + 1457707758;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3338(String var0, int var1, int var2, int var3) {
        int var4 = id_3309.id_3310(-589339458);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1829382645;
        if ((var5 ^ var4) != -1829382645) {
            int var10000 = (Integer.rotateLeft(1311421109 ^ var4, 12) - 2072593190) * 1311421109;
            var10000 = (int)(-8315865340830225585L ^ var4 ^ -4296289896051985183L);
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3339(String var0, int var1, int var2, int var3) {
        int var4 = -347491775;
        var4 = Integer.rotateLeft(var4 * 1541789591, 15) ^ 1189158431;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -905209000;
        if ((var5 ^ var4) != -905209000) {
            int var10000 = (557984025 ^ var4) - 805158806;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3320(String var0, String var1) {
        int var2 = id_3309.id_3310(-157609767);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1770205893;
        if ((var3 ^ var2) != 1770205893) {
            int var10000 = (Integer.rotateLeft(-1625808356 ^ var2, 6) - 1212792991) * -1625808355;
        }

        return var0.concat(var1);
    }

    private static String id_3340(String var0, int var1, int var2, int var3) {
        int var4 = 1034515802;
        var4 = Integer.rotateLeft(var4 * 238916457, 8) ^ 1415547788;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 26);
        var4 = Integer.rotateLeft(var1 ^ var4, 10);
        int var5 = var4 ^ -1969401693;
        if ((var5 ^ var4) != -1969401693) {
            int var10000 = (-1221319175 ^ var4) + 2072546375;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static int id_3327(int var0) {
        int var1 = -2137593613;
        var1 = Integer.rotateLeft(var1 * 1110357877, 16) ^ -1996877432;
        int var2 = var1 ^ 421070927;
        if ((var2 ^ var1) != 421070927) {
            int var10000 = (-1718624068 ^ var1) + 1490352515;
        }

        return Integer.reverse(var0);
    }

    private static float id_3328(Cls_174 var0, Deque var1) {
        int var2 = -805522969;
        var2 = Integer.rotateLeft(var2 * 1280722927, 22) ^ -946267946;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 11);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -392046860;
        if ((var3 ^ var2) != -392046860) {
            int var10000 = (660432659 ^ var2) + -1664302092;
        }

        return var0.id_2584(var1);
    }

    private float id_2584(Deque<Float> var1) {
        if (var1.isEmpty()) {
            return 0.0F;
        }

        float var2 = 0.0F;

        for (float var4 : var1) {
            var2 += var4;
        }

        float var8 = var2 / var1.size();
        float var9 = 0.0F;

        for (float var6 : var1) {
            float var7 = var6 - var8;
            var9 += var7 * var7;
        }

        return var9 / var1.size();
    }

    private static int id_3323(int var0, int var1) {
        int var2 = 1261686965;
        var2 = Integer.rotateLeft(var2 * -1872516739, 17) ^ 468443566;
        var2 = var0 ^ var2;
        int var3 = var2 ^ -508224765;
        if ((var3 ^ var2) != -508224765) {
            int var10000 = (-1434006602 ^ var2) + 1421270518;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_2762(int var0) {
        int var1 = id_3309.id_3310(-303085333);
        var1 = Integer.rotateLeft(var0 ^ var1, 5);
        int var2 = var1 ^ 865790253;
        if ((var2 ^ var1) != 865790253) {
            int var10000 = Integer.rotateRight(-562716218 ^ var1, 14) - -191089099;
        }

        return Integer.reverse(var0);
    }

    private static float id_3330(int var0) {
        int var1 = -1296379089;
        var1 = Integer.rotateLeft(var1 * 215644679, 12) ^ -1677778054;
        var1 = Integer.rotateRight(var0 ^ var1, 16);
        int var2 = var1 ^ -1515291184;
        if ((var2 ^ var1) != -1515291184) {
            int var10000 = (387231487 ^ var1) + 1894595151;
        }

        return Float.intBitsToFloat(var0);
    }

    private static int id_3318(int var0) {
        int var1 = -776867978;
        var1 = Integer.rotateLeft(var1 * -1487069519, 19) ^ 1078531110;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -44177233;
        if ((var2 ^ var1) != -44177233) {
            int var10000 = (753666009 ^ var1) - -154457833;
        }

        return Integer.reverse(var0);
    }

    private static String id_3319(String var0, String var1) {
        int var2 = id_3309.id_3310(447503445);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1101359556;
        if ((var3 ^ var2) != 1101359556) {
            int var10000 = (Integer.rotateLeft(1527330193 ^ var2, 14) + 175840202) * 1527330193;
            var10000 = (int)(-7369125201556739249L ^ var2 ^ -3879706930520219994L);
        }

        return var0.concat(var1);
    }

    private static float id_3325(Cls_772 var0) {
        int var1 = -150821625;
        var1 = Integer.rotateLeft(var1 * -1948830005, 4) ^ 1297965978;
        int var2 = var1 ^ 869684600;
        if ((var2 ^ var1) != 869684600) {
            int var10000 = (-992677761 ^ var1) + -464378417;
        }

        return var0.id_0036();
    }

    private static String[] id_3335(String var0) {
        int var1 = -218202743;
        var1 = Integer.rotateLeft(var1 * -1014470631, 26) ^ 1244570161;
        int var2 = var1 ^ 1543834464;
        if ((var2 ^ var1) != 1543834464) {
            int var10000 = (-1359251735 ^ var1) - -449670208;
        }

        return var0.split("\u0004\u0017", -1);
    }

    private static String[] oev4jaty(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_3341(String var0, int var1, int var2, int var3) {
        int var4 = -1638952525;
        var4 = Integer.rotateLeft(var4 * 1793412609, 27) ^ 1326195542;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 20);
        int var5 = var4 ^ 63944453;
        if ((var5 ^ var4) != 63944453) {
            int var10000 = (-1652545866 ^ var4) - -178092372;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static int id_0731(int var0, int var1) {
        int var2 = id_3309.id_3310(-396645450);
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1124383319;
        if ((var3 ^ var2) != 1124383319) {
            int var10000 = Integer.rotateLeft(-1419832863 ^ var2, 8) + -991901318;
            var10000 = (int)(7632967895744834383L ^ var2 ^ -9022817704977269238L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_3317(Cls_174 var0, Deque var1, int var2) {
        int var3 = -171041649;
        var3 = Integer.rotateLeft(var3 * -1853207571, 13) ^ -1174942336;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 3);
        int var4 = var3 ^ -1084493919;
        if ((var4 ^ var3) != -1084493919) {
            int var10000 = (1251341102 ^ var3) + 443777354;
        }

        return var0.id_2855(var1, var2);
    }

    private static float id_0281(int var0) {
        int var1 = id_3309.id_3310(2105564455);
        int var2 = var1 ^ -1249464257;
        if ((var2 ^ var1) != -1249464257) {
            int var10000 = (Integer.rotateLeft(-939070184 ^ var1, 12) + 1026839843) * -939070183;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String id_3312(String var0, int var1, int var2, int var3) {
        int var6 = 891670527;
        var6 = Integer.rotateLeft(var6 * -1583170887, 6) ^ -149417885;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 15);
        var6 = Integer.rotateRight(var1 ^ var6, 15);
        int var7 = var6 ^ 2098868840;
        if ((var7 ^ var6) != 2098868840) {
            int var10000 = (1212153239 ^ var6) + 1538525183;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1370374240) + var5 ^ id_3304, 13) ^ var2 + id_3305);
        }

        return new String(var4);
    }

    private static String id_3342(String var0, int var1, int var2, int var3) {
        int var4 = 1201273547;
        var4 = Integer.rotateLeft(var4 * -1521880711, 7) ^ -123889860;
        var4 = Integer.rotateRight(var1 ^ var4, 22);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -911424671;
        if ((var5 ^ var4) != -911424671) {
            int var10000 = (-1909114454 ^ var4) + -45873807;
        }

        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3343(String var0, int var1, int var2, int var3) {
        int var4 = id_3309.id_3310(1981624148);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 4);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 479785399;
        if ((var5 ^ var4) != 479785399) {
            int var10000 = Integer.rotateRight(1787158243 ^ var4, 16) + -359424840;
        }

        return id_3312(var0, var1, var2, var3);
    }
}
