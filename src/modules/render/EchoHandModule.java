package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_10156;
import net.minecraft.class_10366;
import net.minecraft.class_1799;
import net.minecraft.class_1806;
import net.minecraft.class_276;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import net.minecraft.class_5944;
import net.minecraft.class_6367;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Echo Hand", category = ModuleCategory.Cls_213, desc = "Adds delayed glow around first-person hands and items")
public class EchoHandModule extends ModuleBase {
    private static EchoHandModule id_3170;
    private static final int id_1600 = 2;
    private final Cls_575 id_3171 = new Cls_575(this, "Mode");
    private final Cls_743 ElytraHelperModule = new Cls_743(this.id_3171, "Echo Trail");
    private final Cls_743 id_3172 = new Cls_743(this.id_3171, "Flame");
    public static Cls_733 id_3173 = new Cls_733(Moondlc.id("hand_echo_trail"), class_290.field_1575);
    private static class_10156 id_3174 = id_3173.id_10025;
    public static Cls_733 id_0086 = new Cls_733(Moondlc.id("hand_flame_trail"), class_290.field_1575);
    private static class_10156 Cls_566 = id_0086.id_10025;
    private final Cls_214 Cls_491 = new Cls_214(this, "Echo Trail", this::Cls_488).id_0305(true);
    private final Cls_366 id_3175 = new Cls_366(this, "Strength", this::id_3172)
        .id_0154(Float.intBitsToFloat(-1107926355 ^ -2135249312))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-163943931 ^ 909797946, 24)))
        .id_0156(Float.intBitsToFloat(1291862740 - 263419399))
        .id_0157(Float.intBitsToFloat(Integer.reverse(353406605) ^ -1909389144));
    private final Cls_366 id_3176 = new Cls_366(this, "Radius", this::id_3177)
        .id_0154(2.0F)
        .id_0155(Float.intBitsToFloat(1040268749 - -64930355))
        .id_0156(Float.intBitsToFloat(880489560 - -176475048))
        .id_0157(Float.intBitsToFloat(-67236658 + 1160901426));
    private final Cls_366 id_3178 = new Cls_366(this, "Trail", this::id_3179)
        .id_0154(Float.intBitsToFloat(880064530 - -177738939))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1323697357 ^ -158973486, 9)))
        .id_0156(Float.intBitsToFloat(-1044506952 ^ -39992910))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1281084710 ^ 498218910, 13)));
    private final Cls_366 id_3180 = new Cls_366(this, "Lag", this::id_3181)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-1507543405 ^ -429607277))
        .id_0156(Float.intBitsToFloat(-2023613599 + -1242910356))
        .id_0157(Float.intBitsToFloat(234123976 - -832487531));
    private final Cls_208 id_3182 = new Cls_208(this, "Color", this::id_3183).id_0303(Cls_349.id_1261(-1916351966 - -991957936));
    private final Cls_214 id_3184 = new Cls_214(this, "Outside".concat(" Only"), this::id_3185).id_0305(true);
    private final Cls_575 id_3186 = new Cls_575(this, "Flame Color", this::id_3187);
    private final Cls_743 id_3188 = new Cls_743(this.id_3186, "Custom");
    private final Cls_743 id_3189 = new Cls_743(this.id_3186, "Client");
    private final Cls_743 id_2271 = new Cls_743(this.id_3186, "Rainbow");
    private final Cls_208 id_3190 = new Cls_208(this, "Flame Color Value", this::id_3191)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-2087546783) ^ -982103615),
                Float.intBitsToFloat(2144657106 + -1012260562),
                Float.intBitsToFloat(-1968440552 - 1194130200),
                Float.intBitsToFloat(Integer.rotateLeft(1912219254 ^ 1791633012, 29))
            )
        );
    private final Cls_366 id_3192 = new Cls_366(this, "Flame Str".concat("ength"), this::id_3193)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(1537026820 - 508583479))
        .id_0157(Float.intBitsToFloat(Integer.reverse(295606479) ^ -868163566));
    private final Cls_366 id_3194 = new Cls_366(this, "Rise Speed", this::id_3195).id_0154(0.0F).id_0155(2.0F).id_0156(Float.intBitsToFloat(606502122 - -421941219)).id_0157(0.0F);
    private final Cls_366 id_3196 = new Cls_366(this, "Wobble", this::id_3197)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(2112515130) ^ 1635425139))
        .id_0157(Float.intBitsToFloat(1892405251 ^ 1340978789));
    private final Cls_366 id_3198 = new Cls_366(this, "Length", this::id_1589)
        .id_0154(Float.intBitsToFloat(Integer.reverse(-68211364) ^ 125319954))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(532692239 ^ 532757903, 14)))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(736742413 ^ -14352162, 28)))
        .id_0157(Float.intBitsToFloat(-872429468 + 1936943823));
    private final Cls_366 id_3199 = new Cls_366(this, "Flame B".concat("rightness"), this::id_3200)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-798874889 ^ -1224964975, 9)))
        .id_0157(Float.intBitsToFloat(495076853 - -568598641));
    private final Cls_366 id_3201 = new Cls_366(this, "Width", this::id_3202)
        .id_0154(Float.intBitsToFloat(-1102773092 ^ -2088122287))
        .id_0155(Float.intBitsToFloat(-277991790 - -1355927918))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(2130143884 ^ -1950066248, 30)))
        .id_0157(1.0F);
    private final Cls_366 id_3203 = new Cls_366(this, "Fire", this::id_3204)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-77397566 - -1155333694))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-1245026217 ^ -90612892, 2)))
        .id_0157(1.0F);
    private final Cls_366 id_2645 = new Cls_366(this, "Turbulence", this::id_3205)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-915067945 ^ -1993004073))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1493046086) ^ 1618693160))
        .id_0157(1.0F);
    private final Cls_214 id_0703 = new Cls_214(this, "Only Items", this::id_3206).id_0305(false);
    private class_6367 Cls_267;
    private class_6367 id_3207;
    private class_6367 id_3208;
    private class_6367 id_3209;
    private float id_3210;
    private float id_1073;
    private float id_2141;
    private float id_1447;
    private float id_3211;
    private float id_3212;
    private boolean id_1492;
    private static final int id_3213 = -1032730072;
    private static final int id_3214 = 2087738627;
    private static final int id_3215 = 2035919724;
    private static final int id_1768 = 389633375;
    private static final int p8qnaolxxowo = 1677096143;
    private static final int kfwo6r7 = -641352800;

    public EchoHandModule() {
        id_3170 = this;
    }



    @Override
    public void nc() {
        int var1 = Cls_463.id_3216(-437806937);
        int var2 = var1 ^ 181476109;
        if ((var2 ^ var1) != 181476109) {
            int var10000 = Integer.rotateRight(-281640022 ^ var1, 16) + -67661615;
        }

        id_3217(this);
        this.id_3218();
    }

    private class_6367 id_3219(class_6367 var1, int var2, int var3, boolean var4) {
        try {
            int var5 = 401484913;
            var5 = Integer.rotateLeft(var5 * 1935545705, 5) ^ 1482479893;
            var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 14);
            var5 = Integer.rotateLeft((var4 ? 1 : 0) ^ var5, 17);
            int var6 = var5 ^ -919947661;
            if ((var6 ^ var5) != -919947661) {
                int var10000 = (-557540862 ^ var5) - 1801478648;
            }

            if ((652 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (var1 == null) {
            var1 = new class_6367(var2, var3, (boolean)var4);
            this.id_3220(var1);
        } else if (var1.field_1482 != var2 || var1.field_1481 != var3) {
            var1.method_1234(var2, var3);
            this.id_3220(var1);
        }

        this.id_3221(var1);
        return var1;
    }

    private static String id_3222(String var0, int var1, int var2, int var3) {
        int var4 = Cls_463.id_3216(1688037596);
        var4 = var2 ^ var4;
        var4 = Integer.rotateLeft(var3 ^ var4, 17);
        int var5 = var4 ^ 1294879820;
        if ((var5 ^ var4) != 1294879820) {
            int var10000 = (Integer.rotateLeft(699606160 ^ var4, 8) + 286198955) * 699606161;
        }

        return id_3223(var0, var1, var2, var3);
    }

    private static String id_1150(String var0, int var1, int var2, int var3) {
        int var4 = -929689947;
        var4 = Integer.rotateLeft(var4 * -967310443, 24) ^ 426125508;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -2070550719;
        if ((var5 ^ var4) != -2070550719) {
            int var10000 = (1275324900 ^ var4) - 1944714308;
        }

        return id_3223(var0, var1, var2, var3);
    }

    private boolean id_3204() {
        int var1 = -2119291618;
        var1 = Integer.rotateLeft(var1 * 433279687, 17) ^ 271819432;
        int var2 = var1 ^ -1299915910;
        if ((var2 ^ var1) != -1299915910) {
            int var10000 = (858453604 ^ var1) + -737482577;
        }

        return !this.id_3172.id_0328();
    }

    private boolean id_3179() {
        int var1 = -763282122;
        var1 = Integer.rotateLeft(var1 * 1892263471, 3) ^ 421926165;
        int var2 = var1 ^ -328542416;
        if ((var2 ^ var1) != -328542416) {
            int var10000 = (1055648262 ^ var1) - -1829042501;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.ElytraHelperModule.id_0328();
        }
    }

    private boolean id_1589() {
        try {
            int var1 = -2073092465;
            var1 = Integer.rotateLeft(var1 * -441070187, 25) ^ 1128515992;
            int var2 = var1 ^ 1556744691;
            if ((var2 ^ var1) != 1556744691) {
                int var10000 = (-660269188 ^ var1) - -53579488;
            }

            if ((811 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_3172.id_0328();
    }

    private boolean id_3183() {
        int var1 = 1263770798;
        var1 = Integer.rotateLeft(var1 * -74892027, 23) ^ -1978454353;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 944499930;
        if ((var2 ^ var1) != 944499930) {
            int var10000 = (1930981492 ^ var1) + -1305355719;
        }

        int var5 = !this.ElytraHelperModule.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 16692;
        }

        return var5 != 0;
    }

    private static void id_3224(class_6367 var0, boolean var1) {
        int var2 = 1056997447;
        var2 = Integer.rotateLeft(var2 * -1493849755, 10) ^ 327192901;
        var2 = Integer.rotateRight((var1 ? 1 : 0) ^ var2, 25);
        int var3 = var2 ^ -324486676;
        if ((var3 ^ var2) != -324486676) {
            int var10000 = (-743949909 ^ var2) - -814337532;
        }

        var0.method_1235(var1);
    }

    private static int Cls_487(int var0, int var1) {
        int var2 = 909052163;
        var2 = Integer.rotateLeft(var2 * -4836045, 18) ^ 1735958599;
        var2 = var0 ^ var2;
        int var3 = var2 ^ -1804744478;
        if ((var3 ^ var2) != -1804744478) {
            int var10000 = (-1572683295 ^ var2) - 1570588554;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] u6frdjit6cm6(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_3225(EchoHandModule var0, int var1, int var2) {
        int var3 = -425884061;
        var3 = Integer.rotateLeft(var3 * -1193105025, 15) ^ 138167189;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 16);
        int var4 = var3 ^ 238346063;
        if ((var4 ^ var3) != 238346063) {
            int var10000 = (-391554772 ^ var3) + -424485752;
        }

        var0.id_3226(var1, var2);
    }

    private Cls_349 id_1032() {
        float var1 = 0.0F;
        Cls_349 var4 = null;
        int var7 = 0;
        int var5 = 270323138;
        var5 = Integer.rotateLeft(var5 * -258574437, 4) ^ 1619164748;
        var5 = System.identityHashCode(this) ^ var5;
        int var6 = (int)((var5 ^ 1160580443 ^ 38452840) + 38452840 ^ 2408467136671764023L ^ 2408467136671764023L);

        while (true) {
            var7 = var6 - 38452840 ^ 38452840 ^ var5;
            switch (var7 & 15) {
                case 0:
                    if (var7 == -1898055536) {
                        int var107 = (Integer.rotateLeft(-1179382119 ^ var5, 10) + -2127862846) * -1179382119;
                        var107 = (int)(8864949543428746063L ^ var5 ^ -4884009647423792164L);
                        var6 = (var5 ^ 1613728231 ^ 38452840) + 38452840;
                        var107 = (Integer.rotateLeft(-949212227 ^ var5, 11) - 712436510) * -949212227;
                        var107 = (int)(422922200489978703L ^ var5 ^ -688906594528156052L);

                        try {
                            var7 += 3;
                            if ((6251030812846792849L ^ var5 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var6 = (int)((var5 ^ 1160580443 ^ 38452840) + 38452840 ^ 8646449797662742321L ^ 8646449797662742321L);
                        } catch (UnsupportedOperationException var11) {
                            var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840 + -2081796520 - -2081796520;
                        }

                        var7 += 2;
                        continue;
                    }
                    break;
                case 2:
                    if (var7 == -1821441614) {
                        int var104 = (Integer.rotateLeft(2031473616 ^ var5, 18) + -1375582869) * 2031473617;
                        var6 = (int)((var5 ^ 1859242324 ^ 38452840) + 38452840 ^ -7680159186226462974L ^ -7680159186226462974L);
                        var104 = (Integer.rotateRight(-148622949 ^ var5, 17) + -239099648) * -148622949;

                        try {
                            if ((-1150066909078657817L ^ var5 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var6 = (int)((var5 ^ 1160580443 ^ 38452840) + 38452840 ^ 3120025852958358582L ^ 3120025852958358582L);
                        } catch (NoSuchElementException var8) {
                            var6 = (int)((var5 ^ 1160580443 ^ 38452840) + 38452840 ^ -6781529565644314436L ^ -6781529565644314436L);
                        }

                        var7++;
                        continue;
                    }

                    if (var7 == 1959258322) {
                        return var4;
                    }

                    int var103 = Integer.rotateRight(-1564599894 ^ var5, 7) + -1184711983;
                    break;
                case 3:
                    if (var7 == -1444472109) {
                        int var99 = (Integer.rotateLeft(-707435107 ^ var5, 13) - -382407362) * -707435107;
                        var99 = (int)(1686540474197011279L ^ var5 ^ 7651759915361993502L);
                        var6 = (int)((var5 ^ -1368002081 ^ 38452840) + 38452840 ^ -3584244244979292734L ^ -3584244244979292734L);
                        var99 = (Integer.rotateLeft(702257364 ^ var5, 8) - 368386279) * 702257365;
                        var6 = (int)((var5 ^ 698774473 ^ 38452840) + 38452840 ^ 7436800527408926328L ^ 7436800527408926328L);
                        var99 = (Integer.rotateRight(432937779 ^ var5, 6) + 609413736) * 432937779;
                        var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840 ^ -890439401 ^ -890439401;
                        var7 -= 3;
                        continue;
                    }

                    if (var7 == -74553805) {
                        int var96 = Integer.rotateLeft(1501047329 ^ var5, 14) + -638928582;
                        var96 = (int)(-7220813796072953009L ^ var5 ^ -772223187634578876L);
                        var1 = (float)(System.currentTimeMillis() % (1012319992805056195L ^ 1012319992805052771L))
                            / Float.intBitsToFloat(Integer.rotateLeft(-1735975275 ^ 948378306, 20));
                        Cls_349 var22 = Cls_349.id_0686(var1, Float.intBitsToFloat(-1730848756 + -1503462944), 1.0F);
                        var4 = var22.id_0249(Float.intBitsToFloat(Integer.rotateLeft(617100282 ^ 348664289, 21)));
                        var6 = (var5 ^ 1769388084 ^ 38452840) + 38452840 + 1534645023 - 1534645023;
                        var96 = (Integer.rotateLeft(695341048 ^ var5, 8) + 153980483) * 695341049;
                        var6 = (int)((var5 ^ 1959258322 ^ 38452840) + 38452840 ^ 3392704175095971182L ^ 3392704175095971182L);
                        var7++;
                        continue;
                    }

                    int var95 = Integer.rotateRight(1282893710 ^ var5, 12) - 1188243821;
                    break;
                case 4:
                    if (var7 == -935421452) {
                        int var94 = Integer.rotateLeft(1328078884 ^ var5, 12) - -1705983081;
                        var6 = Integer.reverse(Integer.reverse((var5 ^ 1160580443 ^ 38452840) + 38452840));
                        var7 -= 5;
                        continue;
                    }

                    if (var7 == -97870332) {
                        int var88 = (Integer.rotateLeft(-1917235367 ^ var5, 4) + 768490242) * -1917235367;
                        var88 = (int)(5695893974021368655L ^ var5 ^ 4591563968563721158L);
                        var6 = (int)((var5 ^ 2007694343 ^ 38452840) + 38452840 ^ -3931418416566548794L ^ -3931418416566548794L);
                        var88 = (Integer.rotateLeft(1480858077 ^ var5, 14) - -1264795394) * 1480858077;
                        var88 = (int)(-7280429574229005489L ^ var5 ^ -7876651599811536836L);
                        var88 = (int)(-7451082682483077769L ^ var5 ^ 2521718527544040673L);
                        var6 = (int)((var5 ^ 695020097 ^ 38452840) + 38452840 ^ -6727799243612174171L ^ -6727799243612174171L);
                        var88 = (int)(-7668574013646149743L ^ var5 ^ 8957713651746506486L);
                        var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840 ^ -1602423450 ^ -1602423450;
                        var7++;
                        continue;
                    }

                    int var87 = Integer.rotateLeft(-2083607128 ^ var5, 3) + -94067053;
                    break;
                case 7:
                    if (var7 == 1619053479) {
                        int var84 = Integer.rotateLeft(1663939305 ^ var5, 15) + 115755378;
                        var84 = (int)(-6800685214779249841L ^ var5 ^ -4262512898846691601L);
                        if (!this.id_3189.id_0328()) {
                            var84 = (int)(-502228090021136581L ^ var5 ^ -8566452796401885218L);
                            var6 = Integer.reverse(Integer.reverse((var5 ^ -2120564373 ^ 38452840) + 38452840));
                        } else {
                            var6 = (int)((var5 ^ 1601201096 ^ 38452840) + 38452840 ^ -837386234904443988L ^ -837386234904443988L);
                            var7++;
                        }
                        continue;
                    }

                    if (var7 == 1602493703) {
                        int var83 = (Integer.rotateRight(-606144685 ^ var5, 14) + -1537371576) * -606144685;
                        var4 = this.id_3190.id_0337();

                        try {
                            var7 -= 2;
                            var6 = (var5 ^ 1959258322 ^ 38452840) + 38452840 + 1703254349 - 1703254349;
                        } catch (ArithmeticException var17) {
                            var6 = Integer.reverse(Integer.reverse((var5 ^ 1959258322 ^ 38452840) + 38452840));
                        }

                        var7 += 5;
                        continue;
                    }

                    int var80 = Integer.rotateLeft(1998451365 ^ var5, 17) - 1895694646;
                    var80 = (int)(-5354959623347180721L ^ var5 ^ 4918074941548054159L);
                    if (var7 == -488201497) {
                        var80 = (Integer.rotateLeft(659500912 ^ var5, 7) + -957063733) * 659500913;
                        var4 = this.id_3190.id_0337();

                        try {
                            var7 -= 3;
                            if ((-8437632009053579183L ^ var5 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var6 = (var5 ^ 1959258322 ^ 38452840) + 38452840 ^ -1920974043 ^ -1920974043;
                        } catch (ArithmeticException var18) {
                            var6 = (int)((var5 ^ 1959258322 ^ 38452840) + 38452840 ^ -6125593492522996308L ^ -6125593492522996308L);
                        }

                        var7 += 4;
                        continue;
                    }
                    break;
                case 8:
                    if (var7 == 1601201096) {
                        int var79 = (Integer.rotateRight(1094254303 ^ var5, 11) - -364610500) * 1094254303;
                        var1 = (float)(
                            (Math.sin(System.currentTimeMillis() / Double.longBitsToDouble(5972881523257032152L ^ 1325096339066502616L)) + 1.0)
                                * Double.longBitsToDouble(2714915394028843354L ^ 1895260261847413082L)
                        );
                        Cls_349 var2 = new Cls_349(
                            Float.intBitsToFloat(Integer.reverse(-476097934) ^ 221051335),
                            Float.intBitsToFloat(-396844987 + 1514627003),
                            Float.intBitsToFloat(Integer.reverse(75474328) ^ 1519517216),
                            Float.intBitsToFloat(Integer.reverse(-1014337901) ^ -1978641981)
                        );
                        Cls_349 var3 = new Cls_349(
                            Float.intBitsToFloat(Integer.rotateLeft(1751088054 ^ 1705212855, 30)),
                            Float.intBitsToFloat(Integer.rotateLeft(1921864245 ^ 1624068663, 29)),
                            Float.intBitsToFloat(Integer.reverse(-233570311) ^ -588658609),
                            Float.intBitsToFloat(Integer.rotateLeft(1344345355 ^ -937356282, 22))
                        );
                        var4 = var2.id_0248(var3, var1);

                        try {
                            var7 -= 5;
                            if ((-3724020407214766749L ^ var5 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var6 = Integer.reverse(Integer.reverse((var5 ^ 1959258322 ^ 38452840) + 38452840));
                        } catch (ArithmeticException var12) {
                            var6 = Integer.reverse(Integer.reverse((var5 ^ 1959258322 ^ 38452840) + 38452840));
                        }

                        var7 += 5;
                        continue;
                    }
                    break;
                case 9:
                    if (var7 == -961920135) {
                        int var77 = Integer.rotateRight(1300506210 ^ var5, 12) + 1734231321;
                        var77 = (int)(4789502773191912214L ^ var5 ^ -8378347839917708994L);
                        var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840 ^ 1513880300 ^ 1513880300;
                        var7 -= 5;
                        continue;
                    }

                    if (var7 == -1844905911) {
                        int var75 = Integer.rotateLeft(-1210106908 ^ var5, 9) - 1214635991;
                        var6 = (var5 ^ -491758698 ^ 38452840) + 38452840 ^ 287456610 ^ 287456610;
                        var75 = (Integer.rotateRight(425672635 ^ var5, 6) + 384194272) * 425672635;
                        var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840;
                        var7 += 3;
                        continue;
                    }
                    break;
                case 11:
                    if (var7 == 1160580443) {
                        int var74 = Integer.rotateRight(274607434 ^ var5, 5) + -3859663;
                        if (this.id_3188.id_0328()) {
                            try {
                                var6 = (int)((var5 ^ 1602493703 ^ 38452840) + 38452840 ^ -9207993569953717106L ^ -9207993569953717106L);
                            } catch (IllegalStateException var14) {
                                var6 = (int)((var5 ^ 1602493703 ^ 38452840) + 38452840 ^ -3158329524678065301L ^ -3158329524678065301L);
                            }
                        } else {
                            try {
                                var7 -= 2;
                                if ((2973172730397183295L ^ var5 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var6 = (var5 ^ -1021941157 ^ 38452840) + 38452840;
                            } catch (IllegalArgumentException var13) {
                                var6 = Integer.reverse(Integer.reverse((var5 ^ -1021941157 ^ 38452840) + 38452840));
                            }

                            var7 -= 2;
                        }
                        continue;
                    }

                    if (var7 == -2120564373) {
                        int var71 = Integer.rotateRight(-880189873 ^ var5, 12) - -1442837812;
                        if (!this.id_2271.id_0328()) {
                            var71 = (int)(1776984200968100218L ^ var5 ^ -4170824817008468861L);
                            var6 = (var5 ^ -1320949218 ^ 38452840) + 38452840;
                            var71 = (int)(803353572291255480L ^ var5 ^ -2967187846922257507L);
                            var6 = Integer.reverse(Integer.reverse((var5 ^ -488201497 ^ 38452840) + 38452840));
                        } else {
                            try {
                                var7 += 4;
                                if ((2856627724938892263L ^ var5 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var6 = (int)((var5 ^ -74553805 ^ 38452840) + 38452840 ^ 8985415944722950146L ^ 8985415944722950146L);
                            } catch (NoSuchElementException var19) {
                                var6 = Integer.reverse(Integer.reverse((var5 ^ -74553805 ^ 38452840) + 38452840));
                            }

                            var7 += 4;
                        }
                        continue;
                    }

                    if (var7 == -1021941157) {
                        int var69 = (Integer.rotateLeft(-359218115 ^ var5, 16) - 1822384798) * -359218115;
                        var69 = (int)(2892553409579510607L ^ var5 ^ 2986030701406191001L);
                        if (this.id_3189.id_0328()) {
                            try {
                                if ((-4423702714146541469L ^ var5 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var6 = (var5 ^ 1601201096 ^ 38452840) + 38452840;
                            } catch (IllegalStateException var16) {
                                var6 = Integer.reverse(Integer.reverse((var5 ^ 1601201096 ^ 38452840) + 38452840));
                            }
                        } else {
                            try {
                                var7 -= 5;
                                if ((-4483555828510454233L ^ var5 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var6 = (var5 ^ -2120564373 ^ 38452840) + 38452840;
                            } catch (ArithmeticException var15) {
                                var6 = (var5 ^ -2120564373 ^ 38452840) + 38452840 ^ 292575130 ^ 292575130;
                            }

                            var7 -= 5;
                        }
                        continue;
                    }

                    if (var7 == -1798512821) {
                        int var67 = Integer.rotateRight(-1967608281 ^ var5, 4) - -793070092;
                        var6 = (var5 ^ 963198833 ^ 38452840) + 38452840;
                        var67 = Integer.rotateRight(-1509119805 ^ var5, 7) + 535170776;

                        try {
                            var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840 ^ -831824766 ^ -831824766;
                        } catch (UnsupportedOperationException var9) {
                            var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840 ^ 788899107 ^ 788899107;
                        }

                        var7 += 2;
                        continue;
                    }
                    break;
                case 13:
                    if (var7 == 1119932749) {
                        int var64 = (Integer.rotateRight(106346651 ^ var5, 3) + -924976640) * 106346651;
                        var6 = Integer.reverse(Integer.reverse((var5 ^ 201795750 ^ 38452840) + 38452840));
                        var64 = Integer.rotateRight(-299022449 ^ var5, 16) - -606516852;
                        var6 = Integer.reverse(Integer.reverse((var5 ^ 1160580443 ^ 38452840) + 38452840));
                        var64 = (Integer.rotateLeft(-1253436296 ^ var5, 9) + -128575037) * -1253436295;
                        var7 += 2;
                        continue;
                    }

                    if (var7 == 1935418589) {
                        int var62 = Integer.rotateLeft(1119008420 ^ var5, 11) - 402767127;
                        var6 = (var5 ^ 208477822 ^ 38452840) + 38452840;
                        var62 = Integer.rotateRight(604107111 ^ var5, 7) - 1620695732;
                        var6 = (int)((var5 ^ 1160580443 ^ 38452840) + 38452840 ^ -8086380829788766801L ^ -8086380829788766801L);
                        var7 -= 3;
                        continue;
                    }
                    break;
                case 14:
                    if (var7 == -1494149138) {
                        int var60 = (Integer.rotateRight(643504251 ^ var5, 7) + -1452960224) * 643504251;
                        var6 = (var5 ^ 1178885244 ^ 38452840) + 38452840 ^ 836299503 ^ 836299503;
                        var60 = (Integer.rotateRight(87384819 ^ var5, 3) + -1512793432) * 87384819;
                        var6 = (int)((var5 ^ 1160580443 ^ 38452840) + 38452840 ^ -8335986115313045655L ^ -8335986115313045655L);
                        var7 += 4;
                        continue;
                    }

                    if (var7 == -1706974114) {
                        int var59 = (Integer.rotateRight(-1254006434 ^ var5, 9) - -146249315) * -1254006433;

                        try {
                            var7 -= 4;
                            if ((-6766006422760431017L ^ var5 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840;
                        } catch (NoSuchElementException var10) {
                            var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840 ^ 840503312 ^ 840503312;
                        }

                        var7 += 2;
                        continue;
                    }

                    int var10000 = Integer.rotateLeft(-769746392 ^ var5, 13) + 1980910099;
            }

            int var106 = (Integer.rotateRight(934490623 ^ var5, 9) - -1022317284) * 934490623;
            var6 = (var5 ^ 1160580443 ^ 38452840) + 38452840 + -1718627416 - -1718627416;
        }
    }

    public void Cls_530() {
        int var4 = Cls_463.id_3216(-1160259142);
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 11);
        int var5 = var4 ^ 1309261004;
        if ((var5 ^ var4) != 1309261004) {
            int var10000 = (Integer.rotateRight(-186751626 ^ var4, 17) - -1421088635) * -186751625;
        }

        if (this.id_3227()) {
            class_276 var1 = mc.method_1522();
            if (var1 != null) {
                int var2 = var1.field_1482;
                int var3 = var1.field_1481;
                this.id_3226(var2, var3);
                id_3224(this.Cls_267, true);
                Cls_467(var1, var2, var3);
                this.Cls_267.method_29329(var1);
                id_3228(var1, true);
                this.id_3229(var1, var2, var3);
            }
        }
    }

    private static boolean id_3230(EchoHandModule var0) {
        int var1 = -860111530;
        var1 = Integer.rotateLeft(var1 * -801853025, 12) ^ 1338729107;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -829117503;
        if ((var2 ^ var1) != -829117503) {
            int var10000 = (36640407 ^ var1) - -1415278419;
        }

        return var0.id_0007();
    }

    private static CallSite id_3231(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 896165903;
            var15 = Integer.rotateLeft(var15 * -887088597, 3) ^ -1435046817;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 520114532;
            if ((var16 ^ var15) != 520114532) {
                int var10000 = (711604587 ^ var15) - 606699687;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_3215 ^ var1.hashCode()) + var5 + id_1768 + var8 ^ id_3215, 17) + id_1768);
            }

            String[] var9 = id_3232(new String(var7));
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

    private boolean Cls_488() {
        int var1 = 387302991;
        var1 = Integer.rotateLeft(var1 * -520387865, 14) ^ -1560767873;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 1762443964;
        if ((var2 ^ var1) != 1762443964) {
            int var10000 = (2115568883 ^ var1) - 53071087;
        }

        return !this.ElytraHelperModule.id_0328();
    }

    public static EchoHandModule id_3233() {
        int var0 = -1576951323;
        var0 = Integer.rotateLeft(var0 * -116058785, 24) ^ 608594950;
        int var1 = var0 ^ -1715150654;
        if ((var1 ^ var0) != -1715150654) {
            int var10000 = (1002783015 ^ var0) + 1871232349;
        }

        return id_3170;
    }

    private boolean id_3177() {
        int var1 = Cls_463.id_3216(-1352727692);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ -1512735004;
        if ((var2 ^ var1) != -1512735004) {
            int var10000 = (Integer.rotateLeft(176848272 ^ var1, 4) + 1260573611) * 176848273;
        }

        return !this.ElytraHelperModule.id_0328();
    }

    private boolean id_3172() {
        try {
            int var1 = -90084412;
            var1 = Integer.rotateLeft(var1 * 1190202597, 25) ^ 1491957574;
            int var2 = var1 ^ 1618385637;
            if ((var2 ^ var1) != 1618385637) {
                int var10000 = (-1697124063 ^ var1) + 2068134795;
            }

            if ((595 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.ElytraHelperModule.id_0328();
        }
    }

    private static CallSite f8qsyhy3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ p8qnaolxxowo ^ var1.hashCode() ^ var5 + kfwo6r7 ^ var8 * -238775887 ^ p8qnaolxxowo, 14) ^ kfwo6r7
                );
            }

            String[] var9 = u6frdjit6cm6(new String(var7));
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

    private boolean id_3193() {
        int var1 = 869155728;
        var1 = Integer.rotateLeft(var1 * 2032059785, 17) ^ 425274611;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ -996689843;
        if ((var2 ^ var1) != -996689843) {
            int var10000 = (-145097763 ^ var1) - -1173409119;
        }

        return !this.id_3172.id_0328();
    }

    private boolean id_3195() {
        int var1 = 15162518;
        var1 = Integer.rotateLeft(var1 * 1295520767, 4) ^ -394288443;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -390752865;
        if ((var2 ^ var1) != -390752865) {
            int var10000 = (-397227767 ^ var1) - 1886833006;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_3172.id_0328();
        }
    }

    private boolean id_3187() {
        int var1 = 178275008;
        var1 = Integer.rotateLeft(var1 * -1456067759, 4) ^ -831713678;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 952458041;
        if ((var2 ^ var1) != 952458041) {
            int var10000 = (845486585 ^ var1) + -2145668017;
        }

        return !this.id_3172.id_0328();
    }

    private boolean id_3181() {
        int var1 = Cls_463.id_3216(-2058534117);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 449104787;
        if ((var2 ^ var1) != 449104787) {
            int var10000 = Integer.rotateLeft(-1618376568 ^ var1, 6) + 1443178419;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.ElytraHelperModule.id_0328();
    }

    private boolean id_3185() {
        int var1 = Cls_463.id_3216(1846411660);
        int var2 = var1 ^ 1297448665;
        if ((var2 ^ var1) != 1297448665) {
            int var10000 = (Integer.rotateLeft(593198933 ^ var1, 7) - 1282542214) * 593198933;
            var10000 = (int)(-2167971500327113905L ^ var1 ^ 6890651578336308738L);
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.ElytraHelperModule.id_0328();
        }
    }

    private boolean id_3197() {
        int var1 = Cls_463.id_3216(-1887204897);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ -1866460620;
        if ((var2 ^ var1) != -1866460620) {
            int var10000 = Integer.rotateRight(524524523 ^ var1, 6) + -846364496;
        }

        return !this.id_3172.id_0328();
    }

    private boolean id_3191() {
        int var1 = 988273896;
        var1 = Integer.rotateLeft(var1 * 1696196411, 25) ^ 551060387;
        int var2 = var1 ^ -349078573;
        if ((var2 ^ var1) != -349078573) {
            int var10000 = (-774461637 ^ var1) - 85716938;
        }

        return !this.id_3172.id_0328() || !this.id_3188.id_0328();
    }

    private boolean id_3202() {
        int var1 = -551294651;
        var1 = Integer.rotateLeft(var1 * -1958147649, 9) ^ 200270756;
        int var2 = var1 ^ -1156780956;
        if ((var2 ^ var1) != -1156780956) {
            int var10000 = (1680803105 ^ var1) - -693235575;
        }

        return !this.id_3172.id_0328();
    }

    private boolean id_3206() {
        try {
            int var1 = -1618801694;
            var1 = Integer.rotateLeft(var1 * -839705089, 9) ^ -109148530;
            int var2 = var1 ^ -641142683;
            if ((var2 ^ var1) != -641142683) {
                int var10000 = (1179384711 ^ var1) + 214452419;
            }

            if ((771 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_3172.id_0328();
    }

    private boolean id_3200() {
        int var1 = Cls_463.id_3216(-99725066);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ 1238852336;
        if ((var2 ^ var1) != 1238852336) {
            int var10000 = Integer.rotateRight(-1277611514 ^ var1, 9) - -878006795;
        }

        return !this.id_3172.id_0328();
    }

    private boolean id_3205() {
        int var1 = 805357646;
        var1 = Integer.rotateLeft(var1 * -459200001, 23) ^ -1876149999;
        int var2 = var1 ^ 116688587;
        if ((var2 ^ var1) != 116688587) {
            int var10000 = (921980549 ^ var1) + -1443668153;
        }

        return !this.id_3172.id_0328();
    }

    private void id_3229(class_276 var1, int var2, int var3) {
        this.id_3234();
        boolean var4 = this.id_3172.id_0328();
        class_10156 var5 = var4 ? Cls_566 : id_3174;
        this.id_3209.method_1235(true);
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
        this.id_3235();
        class_5944 var6 = RenderSystem.setShader(var5);
        if (var6 != null) {
            if (var4) {
                this.Cls_804(var6, var2, var3, 0.0F);
            } else {
                this.id_3236(var6, var2, var3, 0.0F);
            }

            this.id_3237(this.id_3209.field_1482, this.id_3209.field_1481);
        }

        class_6367 var7 = this.id_3208;
        this.id_3208 = this.id_3209;
        this.id_3209 = var7;
        var1.method_1235(true);
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        this.id_3235();
        class_5944 var8 = RenderSystem.setShader(var5);
        if (var8 != null) {
            if (var4) {
                this.Cls_804(var8, var2, var3, 1.0F);
            } else {
                this.id_3236(var8, var2, var3, 1.0F);
            }

            this.id_3237(var2, var3);
        }

        this.id_3238(5);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    private void id_3235() {
        int var3 = 0;
        int var1 = -787400450;
        var1 = Integer.rotateLeft(var1 * -816854349, 6) ^ 1711365728;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = (int)(1223434398 * -1998482433 + 27417550 ^ var1 ^ -6627062654842790285L ^ -6627062654842790285L);

        while (true) {
            switch (((var2 ^ var1) - 27417550) * -1181848577) {
                case -2034243769:
                    int var51 = Integer.rotateRight(987157447 ^ var1, 10) - 610354260;
                    var2 = -796748202 * -1998482433 + 27417550 ^ var1;
                    var51 = (Integer.rotateRight(663018679 ^ var1, 7) - -848012956) * 663018679;
                    var2 = Integer.reverse(Integer.reverse(1223434398 * -1998482433 + 27417550 ^ var1));
                    var51 = (Integer.rotateLeft(-579649736 ^ var1, 14) + -716028157) * -579649735;
                    break;
                case -1246177058:
                    int var50 = (Integer.rotateLeft(863100024 ^ var1, 9) + 1059541443) * 863100025;

                    try {
                        var3 += 4;
                        if ((-7304979345456460999L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = 1223434398 * -1998482433 + 27417550 ^ var1;
                    } catch (IllegalArgumentException var7) {
                        var2 = Integer.reverse(Integer.reverse(1223434398 * -1998482433 + 27417550 ^ var1));
                    }
                    break;
                case -893055757:
                    int var46 = Integer.rotateLeft(-348190580 ^ var1, 16) - -2130728913;
                    var2 = (-1455025421 * -1998482433 + 27417550 ^ var1) + 565087539 - 565087539;
                    var46 = (Integer.rotateRight(-506583393 ^ var1, 15) - 1549028476) * -506583393;
                    var2 = (1223434398 * -1998482433 + 27417550 ^ var1) + -1748994290 - -1748994290;
                    var46 = (Integer.rotateLeft(531932221 ^ var1, 6) - -616725858) * 531932221;
                    var46 = (int)(-2520315945682670769L ^ var1 ^ -1625655317021321251L);
                    break;
                case -415600857:
                    int var44 = Integer.rotateRight(1357033615 ^ var1, 13) - -808386420;
                    var2 = (int)(1470731821 * -1998482433 + 27417550 ^ var1 ^ 8544100199427420562L ^ 8544100199427420562L);
                    var44 = Integer.rotateRight(-327347001 ^ var1, 16) - -1484577964;
                    var2 = (1223434398 * -1998482433 + 27417550 ^ var1) + -197401694 - -197401694;
                    var3 -= 3;
                    break;
                case -390941811:
                    int var43 = Integer.rotateLeft(893503360 ^ var1, 9) + 2002044859;
                    RenderSystem.setShaderTexture(0, id_3239(this.Cls_267));
                    id_3240(1, this.id_3207.method_30277());
                    RenderSystem.setShaderTexture(2, this.id_3208.method_30277());
                    RenderSystem.setShaderTexture(3, this.Cls_267.method_30278());
                    RenderSystem.setShaderTexture(4, this.id_3207.method_30278());
                    return;
                case -331010746:
                    int var42 = Integer.rotateLeft(-742632984 ^ var1, 13) + -1473541549;
                    throw null;
                case -107161614:
                    int var40 = Integer.rotateRight(-1557373689 ^ var1, 7) - -960699628;
                    var2 = (int)(746636508 * -1998482433 + 27417550 ^ var1 ^ 432914217185142257L ^ 432914217185142257L);
                    var40 = (Integer.rotateRight(58184531 ^ var1, 3) + 1876964936) * 58184531;

                    try {
                        var3 -= 3;
                        if ((1454645508282020237L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(Integer.reverse(1223434398 * -1998482433 + 27417550 ^ var1));
                    } catch (UnsupportedOperationException var4) {
                        var2 = (1223434398 * -1998482433 + 27417550 ^ var1) + 61950097 - 61950097;
                    }
                    break;
                case 367350943:
                    int var36 = Integer.rotateLeft(-2027085051 ^ var1, 3) - 1658117334;
                    var36 = (int)(5016883782239972175L ^ var1 ^ -1801295702488701202L);
                    var2 = -916722194 * -1998482433 + 27417550 ^ var1;
                    var36 = (Integer.rotateRight(-51780226 ^ var1, 18) - -1531942531) * -51780225;
                    var36 = (int)(-5340023700274330726L ^ var1 ^ 2596805970194777625L);
                    var2 = 1223434398 * -1998482433 + 27417550 ^ var1 ^ 1618299162 ^ 1618299162;
                    var3 += 4;
                    break;
                case 791014691:
                    int var34 = Integer.rotateLeft(1176641249 ^ var1, 11) + -2105582470;
                    var34 = (int)(-8894414804449170609L ^ var1 ^ -7149320259991198480L);

                    try {
                        var3--;
                        if ((-6089034544169643007L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = (1223434398 * -1998482433 + 27417550 ^ var1) + 1178421606 - 1178421606;
                    } catch (IllegalArgumentException var5) {
                        var2 = (int)(1223434398 * -1998482433 + 27417550 ^ var1 ^ 7689113405112848852L ^ 7689113405112848852L);
                    }

                    var3++;
                    break;
                case 893429590:
                    int var31 = Integer.rotateLeft(271471629 ^ var1, 5) - -101069618;
                    var31 = (int)(-3270464144644183217L ^ var1 ^ 653166094428145896L);
                    var2 = 1223434398 * -1998482433 + 27417550 ^ var1;
                    var31 = Integer.rotateRight(850586371 ^ var1, 9) + 671618200;
                    var3++;
                    break;
                case 953689496:
                    int var28 = (Integer.rotateLeft(548276180 ^ var1, 7) - -110063129) * 548276181;
                    var2 = (int)(-1984650729 * -1998482433 + 27417550 ^ var1 ^ 2476874775055991698L ^ 2476874775055991698L);
                    var28 = Integer.rotateLeft(321639053 ^ var1, 5) - 1454120526;
                    var28 = (int)(-3343504152321529009L ^ var1 ^ 292878124238507747L);
                    var2 = 1223434398 * -1998482433 + 27417550 ^ var1 ^ 1970334713 ^ 1970334713;
                    var3 -= 3;
                    break;
                case 1153199003:
                    int var27 = Integer.rotateLeft(-1619251680 ^ var1, 6) + 1416049947;

                    try {
                        var2 = (int)(1223434398 * -1998482433 + 27417550 ^ var1 ^ 7339581052397915070L ^ 7339581052397915070L);
                    } catch (UnsupportedOperationException var6) {
                        var2 = Integer.reverse(Integer.reverse(1223434398 * -1998482433 + 27417550 ^ var1));
                    }

                    var3--;
                    break;
                case 1223434398:
                    int var24 = Integer.rotateLeft(1525419936 ^ var1, 14) + 116622235;
                    if (id_3241()) {
                        var24 = (int)(-6106266130039369153L ^ var1 ^ -6634379830276588715L);
                        var2 = -568967295 * -1998482433 + 27417550 ^ var1 ^ -263058100 ^ -263058100;
                        var24 = (int)(-4859341100155504050L ^ var1 ^ -5514911460054346511L);
                        var2 = Integer.reverse(Integer.reverse(-331010746 * -1998482433 + 27417550 ^ var1));
                        var3 -= 5;
                    } else {
                        try {
                            var3 -= 5;
                            if ((773566096603149839L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = Integer.reverse(Integer.reverse(-390941811 * -1998482433 + 27417550 ^ var1));
                        } catch (ArithmeticException var8) {
                            var2 = (int)(-390941811 * -1998482433 + 27417550 ^ var1 ^ 3787511203743518091L ^ 3787511203743518091L);
                        }

                        var3++;
                    }
                    break;
                case 1751834031:
                    int var20 = Integer.rotateLeft(1828241641 ^ var1, 16) + 914160498;
                    var20 = (int)(-5887771705353114801L ^ var1 ^ 2366785752642679109L);
                    var2 = Integer.reverse(Integer.reverse(-1315590040 * -1998482433 + 27417550 ^ var1));
                    var20 = Integer.rotateLeft(-927676372 ^ var1, 12) - 1380048015;
                    var2 = Integer.reverse(Integer.reverse(-565195111 * -1998482433 + 27417550 ^ var1));
                    var20 = Integer.rotateRight(1198161218 ^ var1, 11) + -1438463431;
                    var2 = 1223434398 * -1998482433 + 27417550 ^ var1;
                    var3 -= 5;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(2137473746 ^ var1, 18) + 1910421161) * 2137473747;
                    var2 = Integer.reverse(Integer.reverse(1223434398 * -1998482433 + 27417550 ^ var1));
            }
        }
    }

    public void id_3242() {
        try {
            int var2 = -1121715506;
            var2 = Integer.rotateLeft(var2 * -807536111, 8) ^ -1908823565;
            var2 = System.identityHashCode(this) ^ var2;
            int var3 = var2 ^ 1546921340;
            if ((var3 ^ var2) != 1546921340) {
                int var10000 = (-518529102 ^ var2) - 1459578024;
            }

            if ((363 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_3243();
        }

        if (this.id_3227()) {
            class_276 var1 = mc.method_1522();
            if (var1 != null) {
                id_3225(this, var1.field_1482, var1.field_1481);
                this.id_3207.method_1235(true);
                var1.method_1237(this.id_3207.field_1482, this.id_3207.field_1481);
                this.id_3207.method_29329(var1);
                var1.method_1235(true);
            }
        }
    }

    public boolean id_3227() {
        int var1 = Cls_463.id_3216(-72786199);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ 1985113200;
        if ((var2 ^ var1) != 1985113200) {
            int var10000 = (Integer.rotateLeft(-1912917351 ^ var1, 4) + 902348738) * -1912917351;
            var10000 = (int)(5713269831153019727L ^ var1 ^ -4307548895120379070L);
        }

        if (!id_3230(this)) {
            int var5 = 0;
            if (Cls_834.id_0661() == 0) {
                var5 = 0 ^ 27366;
            }

            return var5 != 0;
        } else if (this.ElytraHelperModule.id_0328() && !this.Cls_491.id_0179()) {
            return false;
        } else if (mc.field_1724 == null || mc.field_1690.method_31044() != class_5498.field_26664) {
            return false;
        } else if (this.id_3244()) {
            return false;
        } else {
            return this.id_3172.id_0328() && this.id_0703.id_0179() ? !mc.field_1724.method_6047().method_7960() || !mc.field_1724.method_6079().method_7960() : true;
        }
    }

    private void id_3236(class_5944 var1, int var2, int var3, float var4) {
        int var5 = Cls_463.id_3216(109410348);
        var5 = Integer.rotateLeft(var3 ^ var5, 28);
        var5 = Float.floatToIntBits(var4) ^ var5;
        int var6 = var5 ^ -48351971;
        if ((var6 ^ var5) != -48351971) {
            int var10000 = (Integer.rotateLeft(-73708239 ^ var5, 18) + 2083256362) * -73708239;
            var10000 = (int)(4119072975554407247L ^ var5 ^ 4280815594275200898L);
        }

        this.id_3245(var1, "Resolution", var2, var3);
        Cls_723(this, var1, "Strength", this.id_3175.id_0175());
        this.id_3246(var1, "Radius", this.id_3176.id_0175());
        this.id_3246(var1, "TrailDecay", this.id_3178.id_0175());
        id_3247(this, var1, "Lag", id_3248(this.id_3180));
        id_3249(this, var1, "CameraShift", this.id_2141, this.id_1447);
        id_3250(
            this,
            var1,
            id_3251(
                id_3223("ã‘¿\ud9f8çª§á±ì‡¯æŠˆ", Integer.reverse(1773703173) ^ 2005710829, 2069985831 - 480442897, id_3252(-644168346) ^ -1293241353),
                id_3223("â«œìªæ¦Ë©\udf66ç°–áª²", id_3253(752583726 ^ 1599239109, 19), 376577134 - 2118764553, Integer.reverse(-997523360) ^ -766952625)
            ),
            var4
        );
        Cls_505(this, var1, "Time", (float)System.nanoTime() / Float.intBitsToFloat(-1905813533 - 1073294523));
        this.id_3254(var1, "EchoColor", this.id_3182.id_0337());
        this.id_3246(var1, "OuterOnly", this.id_3184.id_0179() ? 1.0F : 0.0F);
    }

    private void Cls_804(class_5944 var1, int var2, int var3, float var4) {
        int var5 = Cls_463.id_3216(-1196852760);
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 9);
        var5 = var2 ^ var5;
        int var6 = var5 ^ 1493245721;
        if ((var6 ^ var5) != 1493245721) {
            int var10000 = (Integer.rotateLeft(-509057295 ^ var5, 15) + 1472337514) * -509057295;
            var10000 = (int)(2529554919889103695L ^ var5 ^ 7847666499152636900L);
        }

        this.id_3245(var1, "Resolution", var2, var3);
        this.id_3246(var1, "Strength", this.id_3192.id_0175());
        this.id_3246(var1, "RiseSpeed", this.id_3194.id_0175());
        id_3255(this, var1, id_3223("æŒ˜èº‹â·›ä¬¼éšŸã—­", 1679717194 - 775699221, id_3256(461440769) ^ -740179230, -1497755877 - 504536892), id_3257(this.id_3196));
        this.id_3246(
            var1, id_3223("íŠã»‹é¶›id_3258â›•è–‡\ue30bä»¯ê±ƒà¬‹ç›º", id_3259(2051918568) ^ -762448765, Integer.rotateLeft(864798240 ^ 559433473, 20), 499972641 ^ -1788111362), this.id_3198.id_0175()
        );
        this.id_3246(var1, "Brightness", id_3260(this.id_3199));
        this.id_3246(var1, "FlameWidth", this.id_3201.id_0175());
        this.id_3246(var1, "Fire", id_3261(this.id_3203));
        this.id_3246(var1, "Turbulence", this.id_2645.id_0175());
        id_3262(this, var1, "CameraShift", this.id_2141, this.id_1447);
        id_3263(
            this,
            var1,
            "Comp".concat(id_3223("ä£±ê•†\u0601æƒ»ëµ‡á¸”ç¢“í•·ãŸ“", Cls_487(-1080431805 ^ -705970373, 15), Integer.rotateLeft(525855018 ^ 1236639542, 24), 1003097871 - -1289576656)),
            var4
        );
        this.id_3246(var1, "Time", (float)System.nanoTime() / Float.intBitsToFloat(Integer.reverse(345082523) ^ -1757421056));
        this.id_3254(var1, "FlameColor", this.id_1032());
    }

    private void id_3234() {
        if (mc.field_1724 == null) {
            this.id_3218();
        } else {
            float var1 = mc.field_1724.method_36454();
            float var2 = mc.field_1724.method_36455();
            if (!this.id_1492) {
                this.id_3210 = var1;
                this.id_1073 = var2;
                this.id_1492 = true;
            } else {
                float var3 = class_3532.method_15393(var1 - this.id_3210);
                float var4 = var2 - this.id_1073;
                this.id_3210 = var1;
                this.id_1073 = var2;
                float var5 = this.id_3172.id_0328() ? 1.0F : this.id_3180.id_0175();
                float var6 = class_3532.method_15363(var3 * 0.002F * var5, -0.065F, 0.065F);
                float var7 = class_3532.method_15363(-var4 * 0.002F * var5, -0.065F, 0.065F);
                this.id_3211 = this.id_3211 + (var6 - this.id_2141) * 0.18F;
                this.id_3212 = this.id_3212 + (var7 - this.id_1447) * 0.18F;
                this.id_3211 *= 0.74F;
                this.id_3212 *= 0.74F;
                this.id_2141 = class_3532.method_15363((this.id_2141 + this.id_3211) * 0.92F, -0.075F, 0.075F);
                this.id_1447 = class_3532.method_15363((this.id_1447 + this.id_3212) * 0.92F, -0.075F, 0.075F);
            }
        }
    }

    private void id_3218() {
        this.id_1492 = false;
        this.id_3210 = 0.0F;
        this.id_1073 = 0.0F;
        this.id_2141 = 0.0F;
        this.id_1447 = 0.0F;
        this.id_3211 = 0.0F;
        this.id_3212 = 0.0F;
    }

    private void id_3245(class_5944 var1, String var2, float var3, float var4) {
        int var7 = 0;
        int var5 = 1038774781;
        var5 = Integer.rotateLeft(var5 * -1688573345, 4) ^ 1442735103;
        var5 = Integer.rotateLeft(Float.floatToIntBits(var4) ^ var5, 19);
        int var6 = Integer.reverse(var5 ^ 1671087500 ^ -277479180) ^ -561800567 ^ -561800567;

        while (true) {
            switch (Integer.reverse(var6) ^ var5 ^ -277479180) {
                case -1992050347:
                    int var50 = (Integer.rotateRight(1331130230 ^ var5, 12) - -1611391355) * 1331130231;
                    var6 = Integer.reverse(var5 ^ 1671087500 ^ -277479180) + 1707586518 - 1707586518;
                    var50 = Integer.rotateRight(-1992882109 ^ var5, 4) + -1576558760;
                    var7 += 5;
                    break;
                case -1733546863:
                    int var47 = Integer.rotateRight(-39818077 ^ var5, 18) + -1161115912;
                    var6 = Integer.reverse(Integer.reverse(Integer.reverse(var5 ^ -357191884 ^ -277479180)));
                    var47 = Integer.rotateLeft(560017828 ^ var5, 7) - 253927959;
                    var6 = (int)(Integer.reverse(var5 ^ -1785808819 ^ -277479180) ^ 8182809129465745048L ^ 8182809129465745048L);
                    var47 = Integer.rotateRight(-87393713 ^ var5, 18) - 1659006668;
                    var6 = (int)(Integer.reverse(var5 ^ 1671087500 ^ -277479180) ^ -3981085897844195416L ^ -3981085897844195416L);
                    var7 -= 4;
                    break;
                case -1557955367:
                    int var46 = Integer.rotateLeft(2139015560 ^ var5, 18) + 1958217395;

                    try {
                        var7 -= 3;
                        if ((8478633972849241845L ^ var5 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var6 = Integer.reverse(var5 ^ 1671087500 ^ -277479180) ^ -1878746372 ^ -1878746372;
                    } catch (IllegalStateException var9) {
                        var6 = Integer.reverse(var5 ^ 1671087500 ^ -277479180) + 1329528861 - 1329528861;
                    }

                    var7 += 5;
                    break;
                case -1477667465:
                    int var44 = Integer.rotateRight(-1184070397 ^ var5, 10) + 2021767832;
                    var44 = (int)(2204455240700594278L ^ var5 ^ 7334673680069005566L);
                    var6 = (int)(Integer.reverse(var5 ^ 1671087500 ^ -277479180) ^ -6928735957349109499L ^ -6928735957349109499L);
                    var7 += 4;
                    break;
                case -1158108618:
                    int var40 = Integer.rotateRight(-45447701 ^ var5, 18) + -1335634256;
                    var6 = Integer.reverse(var5 ^ 708830672 ^ -277479180) + 88904345 - 88904345;
                    var40 = (Integer.rotateRight(-932714693 ^ var5, 12) + 1223860064) * -932714693;
                    var40 = (int)(4817068146458045374L ^ var5 ^ -5865115780708095902L);
                    var6 = Integer.reverse(Integer.reverse(Integer.reverse(var5 ^ -12622629 ^ -277479180)));
                    var40 = (int)(9221073373486695794L ^ var5 ^ 6319034382053233214L);
                    var6 = Integer.reverse(var5 ^ 1671087500 ^ -277479180);
                    var7 += 4;
                    break;
                case -1098099712:
                    int var37 = Integer.rotateLeft(-1957278868 ^ var5, 4) - -472858289;
                    var6 = (int)(Integer.reverse(var5 ^ -2092693197 ^ -277479180) ^ -4613690670547852764L ^ -4613690670547852764L);
                    var37 = Integer.rotateLeft(2140081900 ^ var5, 18) - 1991273935;
                    var6 = Integer.reverse(var5 ^ 1671087500 ^ -277479180) + 1515632102 - 1515632102;
                    var37 = (Integer.rotateRight(237028379 ^ var5, 4) + -1168810368) * 237028379;
                    var7 += 4;
                    break;
                case -506461047:
                    int var32 = (Integer.rotateLeft(-1022245423 ^ var5, 11) + -1551592566) * -1022245423;
                    var32 = (int)(118056677266484047L ^ var5 ^ 3073850894139895447L);
                    var6 = Integer.reverse(var5 ^ 305317398 ^ -277479180) + -2092287811 - -2092287811;
                    var32 = (Integer.rotateLeft(227531037 ^ var5, 4) - -1463227970) * 227531037;
                    var32 = (int)(-3513521154288194737L ^ var5 ^ 1382749234062177195L);
                    var32 = (int)(-1154331375545954211L ^ var5 ^ 433861027795071524L);
                    var6 = (int)(Integer.reverse(var5 ^ 1671087500 ^ -277479180) ^ -7846007524556295441L ^ -7846007524556295441L);
                    break;
                case 517878050:
                    int var28 = (Integer.rotateRight(-536653229 ^ var5, 15) + 616863560) * -536653229;
                    var6 = Integer.reverse(var5 ^ -1072184647 ^ -277479180) + -1010580266 - -1010580266;
                    var28 = (Integer.rotateRight(-967581285 ^ var5, 11) + 142995712) * -967581285;
                    var6 = Integer.reverse(Integer.reverse(Integer.reverse(var5 ^ 1671087500 ^ -277479180)));
                    var28 = (Integer.rotateLeft(-835020943 ^ var5, 12) + -42600982) * -835020943;
                    var28 = (int)(903034724536347471L ^ var5 ^ -8077061783229451071L);
                    var7++;
                    break;
                case 656600028:
                    int var27 = (Integer.rotateRight(-1051935681 ^ var5, 11) - 1822976732) * -1051935681;
                    return;
                case 785445613:
                    int var25 = Integer.rotateLeft(819340748 ^ var5, 9) - -296996113;
                    var6 = Integer.reverse(var5 ^ 1671087500 ^ -277479180);
                    var25 = (Integer.rotateRight(1912025822 ^ var5, 17) - -783497187) * 1912025823;
                    var7 -= 2;
                    break;
                case 1671087500:
                    int var23 = (Integer.rotateRight(1203377559 ^ var5, 11) - -1276756860) * 1203377559;
                    if (var1.method_34582(var2) == null) {
                        var6 = Integer.reverse(var5 ^ 656600028 ^ -277479180);
                        var7 += 5;
                    } else {
                        var6 = Integer.reverse(Integer.reverse(Integer.reverse(var5 ^ 1685632093 ^ -277479180)));
                        var23 = (Integer.rotateLeft(28414264 ^ var5, 3) + 954086659) * 28414265;
                    }
                    break;
                case 1685632093:
                    int var21 = (Integer.rotateLeft(1743901105 ^ var5, 15) + -1700396118) * 1743901105;
                    var21 = (int)(-6538241994071413937L ^ var5 ^ 173532734113245015L);
                    var1.method_34582(var2).method_1255(var3, var4);

                    try {
                        var7++;
                        var6 = Integer.reverse(Integer.reverse(Integer.reverse(var5 ^ 656600028 ^ -277479180)));
                    } catch (ArithmeticException var10) {
                        var6 = Integer.reverse(Integer.reverse(Integer.reverse(var5 ^ 656600028 ^ -277479180)));
                    }

                    var7 -= 2;
                    break;
                case 1757862974:
                    int var20 = (Integer.rotateLeft(501979248 ^ var5, 6) + -1545268021) * 501979249;

                    try {
                        var7++;
                        var6 = Integer.reverse(var5 ^ 1671087500 ^ -277479180);
                    } catch (IllegalArgumentException var8) {
                        var6 = (int)(Integer.reverse(var5 ^ 1671087500 ^ -277479180) ^ -210003246058587744L ^ -210003246058587744L);
                    }

                    var7 -= 3;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-2075364065 ^ var5, 3) - 161467900) * -2075364065;
                    var6 = Integer.reverse(Integer.reverse(Integer.reverse(var5 ^ 1671087500 ^ -277479180)));
            }
        }
    }

    private void id_3246(class_5944 var1, String var2, float var3) {
        try {
            int var4 = 556709208;
            var4 = Integer.rotateLeft(var4 * 1533329595, 24) ^ 1857104986;
            var4 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 27);
            var4 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var4, 10);
            int var5 = var4 ^ 1538261271;
            if ((var5 ^ var4) != 1538261271) {
                int var10000 = (2057221199 ^ var4) + 1525423298;
            }

            if ((449 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var1.method_34582(var2) != null) {
            var1.method_34582(var2).method_1251(var3);
        }
    }

    private void id_3254(class_5944 var1, String var2, Cls_349 var3) {
        int var6 = 0;
        int var4 = -798161520;
        var4 = Integer.rotateLeft(var4 * 435484429, 3) ^ 1158283574;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 16);
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560);

        while (true) {
            var6 = Integer.reverse(var5) ^ var4 ^ 101268560;
            if (var6 > -1057825811) {
                if (var6 > 669035022) {
                    if (var6 > 928259705) {
                        if (var6 == 1954110336) {
                            int var36 = (Integer.rotateRight(577982271 ^ var4, 7) - 810825692) * 577982271;

                            try {
                                var6--;
                                var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560);
                            } catch (ArithmeticException var10) {
                                var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560) ^ 427978760 ^ 427978760;
                            }

                            var6 -= 5;
                            continue;
                        }

                        if (var6 == 2034264354) {
                            int var34 = Integer.rotateRight(1619615594 ^ var4, 15) + -1258279663;
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -1602343752 ^ 101268560)));
                            var34 = Integer.rotateRight(-1198883261 ^ var4, 10) + 1562569048;

                            try {
                                if ((-32439277899733571L ^ var4 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var5 = (int)(Integer.reverse(var4 ^ -1910979454 ^ 101268560) ^ -5137746681046377507L ^ -5137746681046377507L);
                            } catch (IllegalArgumentException var11) {
                                var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560);
                            }
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(-1724314479 ^ var4, 6) + -1840896822) * -1724314479;
                        var10000 = (int)(6596544939500563279L ^ var4 ^ -5176743623202891066L);
                    } else {
                        if (var6 == 831356431) {
                            int var41 = (Integer.rotateLeft(681517360 ^ var4, 8) + -274553845) * 681517361;
                            var5 = (int)(Integer.reverse(var4 ^ -842323166 ^ 101268560) ^ -100046450001521084L ^ -100046450001521084L);
                            var41 = (Integer.rotateRight(727882674 ^ var4, 8) + 1162770889) * 727882675;
                            var41 = (int)(651412300355754597L ^ var4 ^ 7882028046275690437L);
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 698873496 ^ 101268560)));
                            var41 = (int)(8352802691000775654L ^ var4 ^ -4114754326802773497L);
                            var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560) + -494517630 - -494517630;
                            continue;
                        }

                        if (var6 == 928259705) {
                            int var37 = Integer.rotateLeft(440682017 ^ var4, 6) + 849485114;
                            var37 = (int)(-2812805709621302449L ^ var4 ^ 3263002078489353276L);
                            var37 = (int)(6164734642945059854L ^ var4 ^ -1185165635983046966L);
                            var5 = Integer.reverse(var4 ^ 1369444172 ^ 101268560) + 1379096166 - 1379096166;
                            var37 = (int)(-8155078781195810452L ^ var4 ^ 6011296481208610935L);
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -1910979454 ^ 101268560)));
                            var6++;
                            continue;
                        }
                    }
                } else {
                    if (var6 == -910829746) {
                        int var49 = (Integer.rotateLeft(-2041752999 ^ var4, 3) + 1203410946) * -2041752999;
                        var49 = (int)(4971970020735511375L ^ var4 ^ 412223514363896878L);
                        var5 = (int)(Integer.reverse(var4 ^ 1972387874 ^ 101268560) ^ -7448010603437353276L ^ -7448010603437353276L);
                        var49 = (Integer.rotateLeft(1699616241 ^ var4, 15) + 1221740394) * 1699616241;
                        var49 = (int)(-6341987689728513201L ^ var4 ^ -8437349753419144664L);
                        var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560);
                        var6 -= 4;
                        continue;
                    }

                    if (var6 == -557611032) {
                        int var48 = Integer.rotateLeft(-1893849112 ^ var4, 4) + 1493464147;

                        try {
                            var6 += 5;
                            if ((7242762866870375749L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = (int)(Integer.reverse(var4 ^ -1910979454 ^ 101268560) ^ 6059242329028588052L ^ 6059242329028588052L);
                        } catch (IllegalArgumentException var9) {
                            var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560) + -2077230487 - -2077230487;
                        }
                        continue;
                    }

                    int var45 = Integer.rotateLeft(-1767423644 ^ var4, 5) - 1117686359;
                    if (var6 == 669035022) {
                        var45 = Integer.rotateRight(-115654553 ^ var4, 18) - 782920628;
                        var45 = (int)(2275089135190339896L ^ var4 ^ -8757352768960228620L);
                        var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560) ^ -326782874 ^ -326782874;
                        var6 += 4;
                        continue;
                    }
                }
            } else if (var6 > -1612635482) {
                if (var6 == -1198865121) {
                    int var55 = Integer.rotateLeft(-28226835 ^ var4, 18) - -801787410;
                    var55 = (int)(4387602044661590863L ^ var4 ^ 3805685833587610646L);
                    var1.method_34582(var2)
                        .method_35657(
                            var3.id_0349() / Float.intBitsToFloat(-1171167367 - 1991403385),
                            var3.id_0325() / Float.intBitsToFloat(-253944428 - -1386340972),
                            var3.id_0352() / Float.intBitsToFloat(-1979672187 ^ -914384507),
                            var3.id_0326() / Float.intBitsToFloat(1686700674 ^ 670433922)
                        );

                    try {
                        var6 += 4;
                        if ((-5437098943595892129L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = Integer.reverse(var4 ^ -1187434348 ^ 101268560) + 1824042491 - 1824042491;
                    } catch (IllegalStateException var12) {
                        var5 = (int)(Integer.reverse(var4 ^ -1187434348 ^ 101268560) ^ 3958458151744199284L ^ 3958458151744199284L);
                    }

                    var6 -= 3;
                    continue;
                }

                if (var6 == -1187434348) {
                    int var54 = (Integer.rotateLeft(-1892164400 ^ var4, 4) + 1545690219) * -1892164399;
                    return;
                }

                if (var6 == -1057825811) {
                    int var53 = (Integer.rotateRight(787084735 ^ var4, 8) - -1296932516) * 787084735;

                    try {
                        if ((-9044714307297221199L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560) ^ 856790720 ^ 856790720;
                    } catch (ArithmeticException var7) {
                        var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560) ^ 422590782 ^ 422590782;
                    }

                    var6++;
                    continue;
                }
            } else {
                if (var6 == -1910979454) {
                    int var62 = Integer.rotateLeft(1316264457 ^ var4, 12) + -2072230318;
                    var62 = (int)(-8302891464399721649L ^ var4 ^ -7703263014157765539L);
                    if (var1.method_34582(var2) == null) {
                        var62 = (int)(992855381567865807L ^ var4 ^ 6060679427081746015L);
                        var5 = Integer.reverse(var4 ^ -1986395789 ^ 101268560) ^ -1536316120 ^ -1536316120;
                        var62 = (int)(4493272796660737118L ^ var4 ^ 7127645101426987367L);
                        var5 = Integer.reverse(var4 ^ -1187434348 ^ 101268560) + -1769217409 - -1769217409;
                        var6 -= 2;
                    } else {
                        var5 = Integer.reverse(var4 ^ -1198865121 ^ 101268560);
                        var62 = Integer.rotateLeft(-748981280 ^ var4, 13) + -1670338725;
                        var6 += 2;
                    }
                    continue;
                }

                if (var6 == -1725846201) {
                    int var61 = (Integer.rotateRight(2045917179 ^ var4, 18) + -927832416) * 2045917179;

                    try {
                        var6--;
                        if ((-1054932964080421341L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560) ^ -121995886 ^ -121995886;
                    } catch (IllegalStateException var8) {
                        var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -1910979454 ^ 101268560)));
                    }
                    continue;
                }

                if (var6 == -1612635482) {
                    int var58 = Integer.rotateLeft(1338102724 ^ var4, 12) - -1395244041;
                    var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560) ^ 766642156 ^ 766642156;
                    var58 = (Integer.rotateLeft(1372778161 ^ var4, 13) + -320305494) * 1372778161;
                    var58 = (int)(-7827185181662057649L ^ var4 ^ 8964559206740429585L);
                    continue;
                }
            }

            int var57 = (Integer.rotateLeft(-475650800 ^ var4, 15) + -1787028437) * -475650799;
            var5 = Integer.reverse(var4 ^ -1910979454 ^ 101268560) ^ -1734087661 ^ -1734087661;
        }
    }

    private void id_3221(class_6367 var1) {
        int var4 = 0;
        int var2 = -1530190903;
        var2 = Integer.rotateLeft(var2 * -1074789313, 17) ^ -478529680;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 17);
        int var3 = (var2 ^ -1335024640 ^ 57396630) + 57396630;

        while (true) {
            var4 = var3 - 57396630 ^ 57396630 ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == -1335024640) {
                        int var75 = Integer.rotateRight(94220195 ^ var2, 3) + -1300896776;
                        GlStateManager._bindTexture(var1.method_30277());
                        GlStateManager._texParameter(-182581688 + 182585241, Integer.reverse(1726755945) ^ -1775493273, -357119771 ^ -357110044);
                        GlStateManager._texParameter(-821192754 + 821196307, Integer.reverse(-32284029) ^ -1052319617, Integer.reverse(-432596170) ^ 1826146918);
                        if (var1.method_30278() == -1) {
                            try {
                                var4 += 2;
                                if ((-104204288355783551L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = (var2 ^ -622688965 ^ 57396630) + 57396630;
                            } catch (IllegalStateException var11) {
                                var3 = (var2 ^ -622688965 ^ 57396630) + 57396630 + -1028404941 - -1028404941;
                            }
                        } else {
                            var75 = (int)(-6532726762197088003L ^ var2 ^ -3292547286955137153L);
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 1080383231 ^ 57396630) + 57396630));
                            var4 += 3;
                        }
                        continue;
                    }

                    if (var4 == -1063992752) {
                        int var70 = (Integer.rotateRight(962049970 ^ var2, 10) + -167977527) * 962049971;
                        var3 = (var2 ^ -668039498 ^ 57396630) + 57396630 ^ -905614341 ^ -905614341;
                        var70 = Integer.rotateLeft(1831490029 ^ var2, 16) - 1014860526;
                        var70 = (int)(-5793599651125597361L ^ var2 ^ 202806131691156192L);
                        var70 = (int)(-6095532810701853324L ^ var2 ^ 6852304291199122177L);
                        var3 = (var2 ^ -1437155082 ^ 57396630) + 57396630 ^ -62463086 ^ -62463086;
                        var70 = (int)(-5063099107851502432L ^ var2 ^ 8732311864549498537L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1335024640 ^ 57396630) + 57396630));
                        var4--;
                        continue;
                    }

                    if (var4 == 1144041088) {
                        int var68 = (Integer.rotateRight(-1807300654 ^ var2, 5) + -118500951) * -1807300653;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 628543693 ^ 57396630) + 57396630));
                        var68 = (Integer.rotateRight(1016740954 ^ var2, 10) + 1527442977) * 1016740955;

                        try {
                            var4 += 4;
                            var3 = (var2 ^ -1335024640 ^ 57396630) + 57396630;
                        } catch (IllegalArgumentException var8) {
                            var3 = (var2 ^ -1335024640 ^ 57396630) + 57396630 + -1257978170 - -1257978170;
                        }
                        continue;
                    }
                case 1:
                case 5:
                default:
                    break;
                case 2:
                    if (var4 == 724078250) {
                        int var65 = (Integer.rotateLeft(-1110455760 ^ var2, 10) + 8854283) * -1110455759;
                        var3 = (var2 ^ 1634330990 ^ 57396630) + 57396630 + 1726438098 - 1726438098;
                        var65 = (Integer.rotateRight(-573699626 ^ var2, 14) - -531574747) * -573699625;

                        try {
                            var4 -= 3;
                            if ((-1466005726225308139L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (var2 ^ -1335024640 ^ 57396630) + 57396630;
                        } catch (IllegalArgumentException var10) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1335024640 ^ 57396630) + 57396630));
                        }
                        continue;
                    }

                    if (var4 == -478850174) {
                        int var63 = Integer.rotateRight(-994106461 ^ var2, 11) + -679284744;
                        var3 = (var2 ^ -1510561275 ^ 57396630) + 57396630;
                        var63 = (Integer.rotateRight(838578203 ^ var2, 9) + 299364992) * 838578203;

                        try {
                            var4--;
                            if ((4512386007568667135L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)((var2 ^ -1335024640 ^ 57396630) + 57396630 ^ 941566216960142096L ^ 941566216960142096L);
                        } catch (IllegalStateException var5) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1335024640 ^ 57396630) + 57396630));
                        }

                        var4 += 3;
                        continue;
                    }

                    int var62 = Integer.rotateLeft(-818029784 ^ var2, 12) + 484124947;
                    break;
                case 3:
                    if (var4 == -622688965) {
                        int var61 = Integer.rotateRight(-708335153 ^ var2, 13) - -410308788;
                        GlStateManager._bindTexture(0);
                        return;
                    }

                    if (var4 == -1555829245) {
                        int var58 = (Integer.rotateLeft(1175155741 ^ var2, 11) - 2143334078) * 1175155741;
                        var58 = (int)(-8882828958369518769L ^ var2 ^ 5273859312110314658L);
                        var3 = (var2 ^ 1854739994 ^ 57396630) + 57396630 ^ -1461427956 ^ -1461427956;
                        var58 = (Integer.rotateRight(643060730 ^ var2, 7) + -1466709375) * 643060731;

                        try {
                            var4 += 4;
                            if ((8649577654926227765L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (var2 ^ -1335024640 ^ 57396630) + 57396630 + -423463099 - -423463099;
                        } catch (IllegalStateException var7) {
                            var3 = (var2 ^ -1335024640 ^ 57396630) + 57396630 + 1997181858 - 1997181858;
                        }

                        var4 += 3;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -1180803332) {
                        int var56 = (Integer.rotateRight(-1113213730 ^ var2, 10) - -76642787) * -1113213729;
                        var3 = (int)((var2 ^ 1737434688 ^ 57396630) + 57396630 ^ 1018072489266973073L ^ 1018072489266973073L);
                        var56 = (Integer.rotateLeft(1688896604 ^ var2, 15) - 889431647) * 1688896605;

                        try {
                            var4 -= 4;
                            if ((164410202092986547L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (int)((var2 ^ -1335024640 ^ 57396630) + 57396630 ^ -7900321958372671154L ^ -7900321958372671154L);
                        } catch (UnsupportedOperationException var6) {
                            var3 = (var2 ^ -1335024640 ^ 57396630) + 57396630 + -987503241 - -987503241;
                        }

                        var4--;
                        continue;
                    }

                    if (var4 == -1917389372) {
                        int var52 = (Integer.rotateLeft(102615324 ^ var2, 3) - -1040647777) * 102615325;
                        var3 = (var2 ^ 1005135666 ^ 57396630) + 57396630 + -677522846 - -677522846;
                        var52 = (Integer.rotateRight(1230316307 ^ var2, 12) + -441655672) * 1230316307;
                        if (Cls_463.id_3264(var2, 440254521)) {
                            var52 = (Integer.rotateLeft(-1437539271 ^ var2, 8) + -1540799966) * -1437539271;
                            var52 = (int)(7557684506389703503L ^ var2 ^ 7599968519647230997L);
                        }

                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1335024640 ^ 57396630) + 57396630));
                        var4--;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == 1116988526) {
                        int var49 = Integer.rotateLeft(170864901 ^ var2, 4) - 1075089110;
                        var49 = (int)(-3990858631245141169L ^ var2 ^ -4395369087854166806L);
                        var3 = (var2 ^ 66777281 ^ 57396630) + 57396630 + -1367394412 - -1367394412;
                        var49 = (Integer.rotateRight(-787802409 ^ var2, 13) - 1421173572) * -787802409;

                        try {
                            var4 += 2;
                            if ((7410762213782299433L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (var2 ^ -1335024640 ^ 57396630) + 57396630 + 484474321 - 484474321;
                        } catch (IllegalStateException var9) {
                            var3 = (int)((var2 ^ -1335024640 ^ 57396630) + 57396630 ^ 3299488943325115292L ^ 3299488943325115292L);
                        }

                        var4++;
                        continue;
                    }

                    if (var4 == 513012430) {
                        int var46 = (Integer.rotateRight(1377476498 ^ var2, 13) + -174657047) * 1377476499;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1080130468 ^ 57396630) + 57396630));
                        var46 = (Integer.rotateLeft(-905267460 ^ var2, 12) - 2074724287) * -905267459;
                        var46 = (int)(-2119629917712839707L ^ var2 ^ -2102289953732138758L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1335024640 ^ 57396630) + 57396630));
                        continue;
                    }

                    int var44 = (Integer.rotateLeft(1567791793 ^ var2, 14) + 1430149802) * 1567791793;
                    var44 = (int)(-6935485649582232753L ^ var2 ^ -7752802610058849711L);
                    break;
                case 7:
                    if (var4 == 1080383231) {
                        Cls_463.id_3265(-474791648, var2);
                        int var43 = (int)(9044416183583538197L ^ var2 ^ -8340048416800418087L);
                        GlStateManager._bindTexture(var1.method_30278());
                        GlStateManager._texParameter(-848125972 - -848129525, -1917275851 ^ -1917281996, 1200622235 ^ 1200630938);
                        GlStateManager._texParameter(-1445232547 + 1445236100, 1357920718 + -1357910478, -1364413883 - -1364423612);

                        try {
                            var4 -= 5;
                            if ((2162719270263833413L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.reverse(Integer.reverse((var2 ^ -622688965 ^ 57396630) + 57396630));
                        } catch (NoSuchElementException var12) {
                            var3 = (var2 ^ -622688965 ^ 57396630) + 57396630 + 2050817028 - 2050817028;
                        }

                        var4 -= 5;
                        continue;
                    }

                    if (var4 == -412980361) {
                        int var39 = (Integer.rotateLeft(193731517 ^ var2, 4) - 1783954206) * 193731517;
                        var39 = (int)(-3945516661501269169L ^ var2 ^ -7606435622169329748L);
                        var3 = (int)((var2 ^ 1608234528 ^ 57396630) + 57396630 ^ 3647963102055136412L ^ 3647963102055136412L);
                        var39 = (Integer.rotateRight(-1150757577 ^ var2, 10) - -1240502044) * -1150757577;
                        var3 = (int)((var2 ^ 531600247 ^ 57396630) + 57396630 ^ -8873299451697955723L ^ -8873299451697955723L);
                        var39 = Integer.rotateRight(-1883663765 ^ var2, 4) + 1809209904;
                        var3 = (int)((var2 ^ -1335024640 ^ 57396630) + 57396630 ^ 4134098459115986730L ^ 4134098459115986730L);
                        continue;
                    }

                    int var10000 = (Integer.rotateRight(-1943175490 ^ var2, 4) - -35653571) * -1943175489;
            }

            Cls_463.id_3265(1116415072, var2);
            int var67 = (int)(-2541052901018928107L ^ var2 ^ 5098692871273059497L);
            var3 = (int)((var2 ^ -1335024640 ^ 57396630) + 57396630 ^ -3981239157408433957L ^ -3981239157408433957L);
        }
    }

    private void id_3220(class_6367 var1) {
        try {
            int var2 = -691292303;
            var2 = Integer.rotateLeft(var2 * 11226953, 9) ^ -247387188;
            var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 16);
            var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 20);
            int var3 = var2 ^ 2107234411;
            if ((var3 ^ var2) != 2107234411) {
                int var10000 = (-1420660966 ^ var2) + -1327908266;
            }

            if ((846 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1.method_1236(0.0F, 0.0F, 0.0F, 0.0F);
        var1.method_1230();
    }

    private void id_3226(int var1, int var2) {
        int var6 = Cls_463.id_3216(754226287);
        var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 20);
        var6 = var2 ^ var6;
        int var7 = var6 ^ -1503763399;
        if ((var7 ^ var6) != -1503763399) {
            int var10000 = (Integer.rotateRight(-1968508842 ^ var6, 4) - -820987483) * -1968508841;
        }

        int var3 = this.id_3172.id_0328() ? 1 : 2;
        int var4 = Math.max(1, var1 / var3);
        int var5 = Math.max(1, var2 / var3);
        this.Cls_267 = this.id_3219(this.Cls_267, var1, var2, true);
        this.id_3207 = this.id_3219(this.id_3207, var1, var2, true);
        this.id_3208 = this.id_3219(this.id_3208, var4, var5, false);
        this.id_3209 = this.id_3219(this.id_3209, var4, var5, false);
    }

    private void id_3237(int var1, int var2) {
        Matrix4fStack var3 = RenderSystem.getModelViewStack();
        var3.pushMatrix();
        var3.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, var1, var2, 0.0F, -1000.0F, 1000.0F), class_10366.field_54954);
        Matrix4f var4 = new Matrix4f();
        class_287 var5 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var5.method_22918(var4, 0.0F, 0.0F, 0.0F).method_39415(-1);
        var5.method_22918(var4, 0.0F, var2, 0.0F).method_39415(-1);
        var5.method_22918(var4, var1, var2, 0.0F).method_39415(-1);
        var5.method_22918(var4, var1, 0.0F, 0.0F).method_39415(-1);
        class_286.method_43433(var5.method_60800());
        var3.popMatrix();
    }

    private void id_3238(int var1) {
        int var2 = 0;
        int var5 = 0;
        int var3 = -1486247739;
        var3 = Integer.rotateLeft(var3 * -1225023897, 14) ^ -596915952;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = (int)(Integer.rotateLeft(var3 ^ 35789465, 21) ^ -7938525258233863835L ^ -7938525258233863835L);

        while (true) {
            switch (Integer.rotateRight(var4, 21) ^ var3) {
                case -1780273385:
                    int var61 = Integer.rotateLeft(489382028 ^ var3, 6) - -1935781841;
                    if (var2 < var1) {
                        try {
                            var5 -= 2;
                            if ((3139709591127883877L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ -237100922, 21) + -1772669471 - -1772669471;
                        } catch (ArithmeticException var11) {
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -237100922, 21)));
                        }

                        var5 -= 5;
                    } else {
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -985989795, 21)));
                        var61 = Integer.rotateRight(-915961630 ^ var3, 12) + 1743205017;
                        var4 = Integer.rotateLeft(var3 ^ 263957735, 21) + 675954235 - 675954235;
                    }
                    break;
                case -1673130091:
                    int var58 = (Integer.rotateLeft(-2027308323 ^ var3, 3) - 1651195902) * -2027308323;
                    var58 = (int)(5015625562980674383L ^ var3 ^ -3120850393308256537L);
                    var4 = Integer.rotateLeft(var3 ^ -941811783, 21) + -858779330 - -858779330;
                    var58 = (Integer.rotateLeft(-131796072 ^ var3, 18) + 282533539) * -131796071;
                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 35789465, 21)));
                    var5 += 5;
                    break;
                case -785539448:
                    int var56 = Integer.rotateRight(-980346966 ^ var3, 11) + -252740399;
                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -2122620353, 21)));
                    var56 = Integer.rotateRight(-965216825 ^ var3, 11) - 216293972;

                    try {
                        var5 -= 3;
                        var4 = Integer.rotateLeft(var3 ^ 35789465, 21) + -920062044 - -920062044;
                    } catch (ArithmeticException var6) {
                        var4 = Integer.rotateLeft(var3 ^ 35789465, 21) ^ 543496745 ^ 543496745;
                    }

                    var5 += 3;
                    break;
                case -779384380:
                    int var53 = (Integer.rotateRight(-246235306 ^ var3, 17) - 1029884581) * -246235305;
                    var53 = (int)(-3596079612109873875L ^ var3 ^ -6036410204378353183L);
                    var4 = Integer.rotateLeft(var3 ^ 1238224669, 21);
                    var53 = (int)(-5494488514602940570L ^ var3 ^ -5553503547675718994L);
                    var4 = Integer.rotateLeft(var3 ^ 35789465, 21);
                    var5 += 4;
                    break;
                case -649316280:
                    int var51 = Integer.rotateRight(920457351 ^ var3, 9) - -1457348716;
                    var4 = Integer.rotateLeft(var3 ^ 586653522, 21) ^ -443909348 ^ -443909348;
                    var51 = (Integer.rotateRight(26127698 ^ var3, 3) + 883203113) * 26127699;

                    try {
                        if ((-3328410154712089953L ^ var3 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var4 = Integer.rotateLeft(var3 ^ 35789465, 21);
                    } catch (NoSuchElementException var8) {
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 35789465, 21)));
                    }
                    break;
                case -237100922:
                    int var49 = (Integer.rotateLeft(-157249799 ^ var3, 17) + -506531998) * -157249799;
                    var49 = (int)(3752097466406988623L ^ var3 ^ -4829966451895319051L);
                    RenderSystem.setShaderTexture(var2, 0);
                    var2++;

                    try {
                        var5 += 4;
                        var4 = (int)(Integer.rotateLeft(var3 ^ -1780273385, 21) ^ 4429768218848885091L ^ 4429768218848885091L);
                    } catch (UnsupportedOperationException var12) {
                        var4 = (int)(Integer.rotateLeft(var3 ^ -1780273385, 21) ^ -1094529828546418549L ^ -1094529828546418549L);
                    }

                    var5 -= 5;
                    break;
                case -224939482:
                    int var46 = (Integer.rotateRight(1978025623 ^ var3, 17) - 1262496644) * 1978025623;
                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1037056418, 21)));
                    var46 = Integer.rotateLeft(268116425 ^ var3, 4) + -205080942;
                    var46 = (int)(-3654231343831389361L ^ var3 ^ -2118799476218382526L);

                    try {
                        if ((5942702969549761053L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = Integer.rotateLeft(var3 ^ 35789465, 21) + 221768550 - 221768550;
                    } catch (IllegalArgumentException var9) {
                        var4 = (int)(Integer.rotateLeft(var3 ^ 35789465, 21) ^ 4112907837702668281L ^ 4112907837702668281L);
                    }

                    var5 += 5;
                    break;
                case -200923116:
                    int var42 = (Integer.rotateRight(292504535 ^ var3, 5) - 550950468) * 292504535;
                    var4 = Integer.rotateLeft(var3 ^ -411357365, 21) ^ 1861871414 ^ 1861871414;
                    var42 = Integer.rotateLeft(-891235771 ^ var3, 12) - -1785260650;
                    var42 = (int)(599678555899882319L ^ var3 ^ 396460915668139381L);
                    var4 = Integer.rotateLeft(var3 ^ 35789465, 21) + 1235379233 - 1235379233;
                    var42 = (Integer.rotateRight(598633535 ^ var3, 7) - 1451014876) * 598633535;
                    var5 -= 5;
                    break;
                case 35789465:
                    int var41 = (Integer.rotateRight(-424635338 ^ var3, 15) - -205549115) * -424635337;
                    var2 = 0;

                    try {
                        var5 -= 2;
                        if ((5640537233220495505L ^ var3 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var4 = (int)(Integer.rotateLeft(var3 ^ -1780273385, 21) ^ 4600494033579807613L ^ 4600494033579807613L);
                    } catch (IllegalStateException var10) {
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1780273385, 21)));
                    }

                    var5 += 5;
                    break;
                case 116304092:
                    int var39 = (Integer.rotateRight(-1337766658 ^ var3, 9) - 1552151037) * -1337766657;
                    var4 = Integer.rotateLeft(var3 ^ -1094570500, 21);
                    var39 = (Integer.rotateRight(-708172226 ^ var3, 13) - -405258051) * -708172225;
                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 35789465, 21)));
                    var5 += 2;
                    break;
                case 263957735:
                    int var38 = (Integer.rotateLeft(2077104764 ^ var3, 18) - 38982719) * 2077104765;
                    return;
                case 971157929:
                    int var36 = (Integer.rotateLeft(1606459157 ^ var3, 14) - -1666129210) * 1606459157;
                    var36 = (int)(-7101559613873132721L ^ var3 ^ -6980435273964808395L);
                    var4 = (int)(Integer.rotateLeft(var3 ^ 35789465, 21) ^ -5615166266339396191L ^ -5615166266339396191L);
                    var5--;
                    break;
                case 1021892271:
                    int var31 = Integer.rotateRight(1878476071 ^ var3, 16) - -1823539468;
                    var4 = Integer.rotateLeft(var3 ^ 844331690, 21);
                    var31 = (Integer.rotateLeft(937856573 ^ var3, 9) - -917972834) * 937856573;
                    var31 = (int)(-768954451333158065L ^ var3 ^ -4796189454690138247L);
                    var4 = Integer.rotateLeft(var3 ^ 35789465, 21) + 723566506 - 723566506;
                    var31 = Integer.rotateLeft(-710378387 ^ var3, 13) - -473649042;
                    var31 = (int)(1664874253974301519L ^ var3 ^ 6471816812990923748L);
                    var5 -= 4;
                    break;
                case 1232507007:
                    int var29 = (Integer.rotateRight(-55905678 ^ var3, 18) + -1659831543) * -55905677;
                    var29 = (int)(5899421474726779912L ^ var3 ^ 1465506607754841708L);
                    var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 35789465, 21)));
                    var5 += 4;
                    break;
                case 1502779519:
                    int var25 = Integer.rotateLeft(-408275031 ^ var3, 15) + 301620402;
                    var25 = (int)(2673055240446864207L ^ var3 ^ -3577965755486312480L);
                    var4 = Integer.rotateLeft(var3 ^ 1617705496, 21);
                    var25 = Integer.rotateLeft(370157933 ^ var3, 5) - -1336761490;
                    var25 = (int)(-3124786413106304177L ^ var3 ^ -878057778877823852L);

                    try {
                        var5 -= 4;
                        if ((1241253380011781791L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = Integer.rotateLeft(var3 ^ 35789465, 21) + 581829973 - 581829973;
                    } catch (UnsupportedOperationException var7) {
                        var4 = (int)(Integer.rotateLeft(var3 ^ 35789465, 21) ^ 5298798380723539489L ^ 5298798380723539489L);
                    }

                    var5 -= 3;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(69396891 ^ var3, 3) + -2070419200) * 69396891;
                    var4 = Integer.rotateLeft(var3 ^ 35789465, 21) ^ -1532092446 ^ -1532092446;
            }
        }
    }

    private void id_3266() {
        int var1 = 1019693198;
        var1 = Integer.rotateLeft(var1 * 1698350217, 19) ^ -933453143;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1054101762;
        if ((var2 ^ var1) != -1054101762) {
            int var10000 = (-34806160 ^ var1) + 1494447021;
        }

        this.id_3267(this.Cls_267);
        this.id_3267(this.id_3207);
        this.id_3267(this.id_3208);
        this.id_3267(this.id_3209);
        this.Cls_267 = null;
        this.id_3207 = null;
        this.id_3208 = null;
        this.id_3209 = null;
    }

    private void id_3267(class_6367 var1) {
        int var4 = 0;
        int var2 = -588717205;
        var2 = Integer.rotateLeft(var2 * 1001672479, 5) ^ -285698288;
        int var3 = 1683252513 + var2;

        while (true) {
            var4 = var3 - var2;
            if (var4 > -829052298) {
                if (var4 > 185800992) {
                    if (var4 > 881853621) {
                        if (var4 == 1683252513) {
                            int var34 = Integer.rotateLeft(-187738587 ^ var2, 17) - -1451684426;
                            var34 = (int)(3926567232768109391L ^ var2 ^ 954907269462081834L);
                            if (var1 != null) {
                                var3 = 1277538962 + var2 ^ 294912082 ^ 294912082;
                                var34 = Integer.rotateRight(906824363 ^ var2, 9) + -1879971344;
                                var3 = (int)(1979836303 + var2 ^ -8328527654438245775L ^ -8328527654438245775L);
                                var4 += 2;
                            } else {
                                try {
                                    var4 -= 2;
                                    if ((8026865408666114075L ^ var2 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var3 = -1417952810 + var2 ^ -1423701311 ^ -1423701311;
                                } catch (NoSuchElementException var9) {
                                    var3 = -1417952810 + var2 ^ -35148063 ^ -35148063;
                                }

                                var4--;
                            }
                            continue;
                        }

                        if (var4 == 1979836303) {
                            int var10000 = Integer.rotateLeft(646144197 ^ var2, 7) - -1371121898;
                            var10000 = (int)(-2003592793987683505L ^ var2 ^ 6953701973119493554L);
                            var1.method_1238();
                            var3 = -1417952810 + var2 + 1208667897 - 1208667897;
                            var10000 = (Integer.rotateRight(-1416793574 ^ var2, 8) + -897683359) * -1416793573;
                            var4 += 4;
                            continue;
                        }
                    } else {
                        if (var4 == 807561236) {
                            int var39 = Integer.rotateLeft(-10555968 ^ var2, 18) + -253990533;
                            var3 = 630829165 + var2 + -1740486875 - -1740486875;
                            var39 = Integer.rotateLeft(-1826773596 ^ var2, 5) - -722162153;
                            var39 = (int)(-7272433948797191315L ^ var2 ^ -4412042930966193161L);
                            var3 = 1352860182 + var2;
                            var39 = (int)(7272092261898064698L ^ var2 ^ -5785766344992267258L);
                            var3 = 1683252513 + var2 ^ 616893825 ^ 616893825;
                            var4 += 5;
                            continue;
                        }

                        if (var4 == 881853621) {
                            int var38 = Integer.rotateRight(-676643901 ^ var2, 13) + 572120024;

                            try {
                                var4--;
                                if ((-1980173641156890099L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = 1683252513 + var2 + 2088100490 - 2088100490;
                            } catch (NoSuchElementException var8) {
                                var3 = 1683252513 + var2 ^ 204705921 ^ 204705921;
                            }

                            var4 -= 2;
                            continue;
                        }

                        int var37 = (Integer.rotateRight(621956759 ^ var2, 7) - -2120932476) * 621956759;
                    }
                } else {
                    if (var4 == -466714743) {
                        int var47 = Integer.rotateLeft(1516539265 ^ var2, 14) + -158678566;
                        var47 = (int)(-7433714843899335857L ^ var2 ^ -5041635634381808515L);
                        var3 = (int)(1683252513 + var2 ^ -7524666889579456673L ^ -7524666889579456673L);
                        continue;
                    }

                    if (var4 == -361400849) {
                        int var45 = (Integer.rotateRight(-962852458 ^ var2, 11) - 289589349) * -962852457;
                        var45 = (int)(-8520101308433430274L ^ var2 ^ -616865279538184620L);
                        var3 = 1683252513 + var2 + 357614561 - 357614561;
                        continue;
                    }

                    if (var4 == 185800992) {
                        int var43 = (Integer.rotateRight(1943616314 ^ var2, 17) + 195808065) * 1943616315;
                        var3 = -1401453031 + var2 + 1070620023 - 1070620023;
                        var43 = (Integer.rotateLeft(1658454736 ^ var2, 15) + -54266261) * 1658454737;

                        try {
                            var4 -= 4;
                            if ((7846147249128417291L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = 1683252513 + var2;
                        } catch (UnsupportedOperationException var7) {
                            var3 = 1683252513 + var2 + -1618813251 - -1618813251;
                        }
                        continue;
                    }
                }
            } else if (var4 > -1417952810) {
                if (var4 == -1012814207) {
                    int var57 = Integer.rotateRight(1133357579 ^ var2, 11) + 847591056;
                    var3 = 1532763303 + var2 ^ -1188163680 ^ -1188163680;
                    var57 = Integer.rotateRight(892080871 ^ var2, 9) - 1957947700;
                    var57 = (int)(-7670035356731781683L ^ var2 ^ -2051712807753447732L);
                    var3 = -646672317 + var2;
                    var57 = (int)(1923089525529393291L ^ var2 ^ -6770919754032899919L);
                    var3 = 1683252513 + var2;
                    var4--;
                    continue;
                }

                if (var4 == -953515559) {
                    int var55 = Integer.rotateRight(-1297562558 ^ var2, 9) + -1496489159;
                    var3 = (int)(-76077533 + var2 ^ -8960397245831841728L ^ -8960397245831841728L);
                    var55 = Integer.rotateRight(1482536974 ^ var2, 14) - -1212749587;

                    try {
                        if ((-8502193637832791471L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = 1683252513 + var2;
                    } catch (IllegalArgumentException var5) {
                        var3 = Integer.reverse(Integer.reverse(1683252513 + var2));
                    }

                    var4 += 4;
                    continue;
                }

                int var49 = Integer.rotateRight(-766121078 ^ var2, 13) + 2093294833;
                if (var4 == -829052298) {
                    var49 = (Integer.rotateLeft(-1583327592 ^ var2, 7) + -1765270621) * -1583327591;
                    var3 = Integer.reverse(Integer.reverse(1211512850 + var2));
                    var49 = Integer.rotateLeft(123745325 ^ var2, 3) - -385617746;
                    var49 = (int)(-4192118908950090929L ^ var2 ^ -3940505525489752460L);
                    var49 = (int)(9031195391512563203L ^ var2 ^ 9063278966577649531L);
                    var3 = (int)(491957459 + var2 ^ -1180088381232650101L ^ -1180088381232650101L);
                    var49 = (int)(1952658914808609068L ^ var2 ^ -8885815479420085277L);
                    var3 = (int)(1683252513 + var2 ^ -3193613127120702778L ^ -3193613127120702778L);
                    var4 -= 2;
                    continue;
                }
            } else {
                if (var4 == -1926803603) {
                    int var66 = Integer.rotateRight(1394441290 ^ var2, 13) + 351251505;
                    var3 = -708174794 + var2;
                    var66 = Integer.rotateRight(-683441242 ^ var2, 13) - 361402453;

                    try {
                        var4 += 2;
                        if ((-6884584022988211831L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = 1683252513 + var2;
                    } catch (UnsupportedOperationException var6) {
                        var3 = (int)(1683252513 + var2 ^ 4254800246853884070L ^ 4254800246853884070L);
                    }

                    var4 -= 4;
                    continue;
                }

                if (var4 == -1462045287) {
                    int var64 = (Integer.rotateLeft(133926748 ^ var2, 3) - -69993633) * 133926749;
                    var64 = (int)(-626474408166626242L ^ var2 ^ 6683460620636537677L);
                    var3 = 1683252513 + var2;
                    continue;
                }

                if (var4 == -1417952810) {
                    int var62 = Integer.rotateLeft(-794223219 ^ var2, 13) - 1222128462;
                    var62 = (int)(1304834086217771855L ^ var2 ^ -7345226843781756442L);
                    return;
                }
            }

            int var61 = Integer.rotateRight(1245024111 ^ var2, 12) - 14286252;
            var3 = Integer.reverse(Integer.reverse(1683252513 + var2));
        }
    }

    private boolean id_3244() {
        int var1 = -61806575;
        var1 = Integer.rotateLeft(var1 * 1403151289, 3) ^ 516728770;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 1032976069;
        if ((var2 ^ var1) != 1032976069) {
            int var10000 = (-1044308268 ^ var1) + -434073028;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return mc.field_1724 == null ? false : this.id_3268(mc.field_1724.method_6047()) || this.id_3268(mc.field_1724.method_6079());
        }
    }

    private boolean id_3268(class_1799 var1) {
        int var2 = -146613166;
        var2 = Integer.rotateLeft(var2 * 2014554669, 6) ^ 1826089531;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -390785652;
        if ((var3 ^ var2) != -390785652) {
            int var10000 = (536332766 ^ var2) - 106576678;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !var1.method_7960() && var1.method_7909() instanceof class_1806;
        }
    }

    private static void id_3217(EchoHandModule var0) {
        int var1 = Cls_463.id_3216(-1514115242);
        int var2 = var1 ^ -978974158;
        if ((var2 ^ var1) != -978974158) {
            int var10000 = Integer.rotateLeft(1617323364 ^ var1, 15) - -1329338793;
        }

        var0.id_3266();
    }

    private static int id_3253(int var0, int var1) {
        int var2 = Cls_463.id_3216(-572423375);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -2092612517;
        if ((var3 ^ var2) != -2092612517) {
            int var10000 = Integer.rotateRight(1587857258 ^ var2, 14) + 2052179217;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_3269(String var0, int var1, int var2, int var3) {
        int var4 = -1233151358;
        var4 = Integer.rotateLeft(var4 * 774490393, 20) ^ 1255132294;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 18);
        var4 = var1 ^ var4;
        int var5 = var4 ^ 590252541;
        if ((var5 ^ var4) != 590252541) {
            int var10000 = (-1789848705 ^ var4) + 1460823455;
        }

        return id_3223(var0, var1, var2, var3);
    }

    private static void id_3247(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        int var4 = -519592465;
        var4 = Integer.rotateLeft(var4 * -216182117, 21) ^ 937346678;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        var4 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var4, 27);
        int var5 = var4 ^ -1511891708;
        if ((var5 ^ var4) != -1511891708) {
            int var10000 = (1155922155 ^ var4) - 649081384;
        }

        var0.id_3246(var1, var2, var3);
    }

    private static float id_3248(Cls_366 var0) {
        int var1 = Cls_463.id_3216(-819840734);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -357096692;
        if ((var2 ^ var1) != -357096692) {
            int var10000 = Integer.rotateRight(630528558 ^ var1, 7) - -1855206707;
        }

        return var0.id_0175();
    }

    private static void id_3250(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        int var4 = Cls_463.id_3216(1400420083);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 12);
        int var5 = var4 ^ 1792360222;
        if ((var5 ^ var4) != 1792360222) {
            int var10000 = Integer.rotateLeft(967674349 ^ var4, 10) - 6378222;
            var10000 = (int)(-351518470936663217L ^ var4 ^ -5561801391343117329L);
        }

        var0.id_3246(var1, var2, var3);
    }

    private static String id_3270(String var0, int var1, int var2, int var3) {
        int var4 = -416338362;
        var4 = Integer.rotateLeft(var4 * -348130511, 26) ^ -849722426;
        var4 = Integer.rotateRight(var1 ^ var4, 13);
        var4 = Integer.rotateLeft(var3 ^ var4, 7);
        int var5 = var4 ^ -1031012800;
        if ((var5 ^ var4) != -1031012800) {
            int var10000 = (631558150 ^ var4) - -778059501;
        }

        return id_3223(var0, var1, var2, var3);
    }

    private static void Cls_505(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        int var4 = 1902593668;
        var4 = Integer.rotateLeft(var4 * -1596296615, 27) ^ 73855260;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 5);
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 25);
        int var5 = var4 ^ -795780148;
        if ((var5 ^ var4) != -795780148) {
            int var10000 = (-1577706168 ^ var4) + 977410355;
        }

        var0.id_3246(var1, var2, var3);
    }

    private static float id_3257(Cls_366 var0) {
        int var1 = -423542337;
        var1 = Integer.rotateLeft(var1 * -403474071, 10) ^ -1640332759;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -1299052487;
        if ((var2 ^ var1) != -1299052487) {
            int var10000 = (1414744454 ^ var1) + -1742936638;
        }

        return var0.id_0175();
    }

    private static float id_3260(Cls_366 var0) {
        int var1 = Cls_463.id_3216(-410408149);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ 1351283110;
        if ((var2 ^ var1) != 1351283110) {
            int var10000 = Integer.rotateLeft(-1224516979 ^ var1, 9) - 767923790;
            var10000 = (int)(8480828610735041359L ^ var1 ^ 1445799628845434546L);
        }

        return var0.id_0175();
    }

    private static void id_3263(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        int var4 = Cls_463.id_3216(-755040430);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 15);
        int var5 = var4 ^ 2020781853;
        if ((var5 ^ var4) != 2020781853) {
            int var10000 = Integer.rotateRight(-1433644977 ^ var4, 8) - -1420076852;
        }

        var0.id_3246(var1, var2, var3);
    }

    private static String id_3223(String var0, int var1, int var2, int var3) {
        int var6 = 689584220;
        var6 = Integer.rotateLeft(var6 * 516647571, 24) ^ -319936514;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 21);
        var6 = var3 ^ var6;
        int var7 = var6 ^ -617461802;
        if ((var7 ^ var6) != -617461802) {
            int var10000 = (-232226934 ^ var6) + 72183885;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -84023276 ^ var2 - var5) + id_3214, 6) ^ id_3213 + var5 * 1387814235);
        }

        return new String(var4);
    }

    private static int id_3239(class_6367 var0) {
        int var1 = Cls_463.id_3216(363674402);
        int var2 = var1 ^ 1991572713;
        if ((var2 ^ var1) != 1991572713) {
            int var10000 = Integer.rotateRight(1662633931 ^ var1, 15) + 75288784;
        }

        return var0.method_30277();
    }

    private static String id_3251(String var0, String var1) {
        int var2 = 1528738918;
        var2 = Integer.rotateLeft(var2 * -614346731, 13) ^ 23285294;
        int var3 = var2 ^ 69182794;
        if ((var3 ^ var2) != 69182794) {
            int var10000 = (1593905452 ^ var2) - -871808674;
        }

        return var0.concat(var1);
    }

    private static int id_3259(int var0) {
        int var1 = Cls_463.id_3216(-1818423791);
        var1 = Integer.rotateRight(var0 ^ var1, 13);
        int var2 = var1 ^ -1092214516;
        if ((var2 ^ var1) != -1092214516) {
            int var10000 = (Integer.rotateLeft(763047709 ^ var1, 8) - -2042080322) * 763047709;
            var10000 = (int)(-1168260653218731185L ^ var1 ^ -58402646696365502L);
        }

        return Integer.reverse(var0);
    }

    private static void id_3228(class_276 var0, boolean var1) {
        int var2 = Cls_463.id_3216(393239415);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1170288038;
        if ((var3 ^ var2) != -1170288038) {
            int var10000 = Integer.rotateLeft(-1387362003 ^ var2, 8) - 14695342;
            var10000 = (int)(8069367582682311503L ^ var2 ^ -5525772594324082135L);
        }

        var0.method_1235(var1);
    }

    private static int id_3256(int var0) {
        int var1 = -1091303101;
        var1 = Integer.rotateLeft(var1 * -978520165, 21) ^ -2063626197;
        var1 = Integer.rotateLeft(var0 ^ var1, 24);
        int var2 = var1 ^ -1837068889;
        if ((var2 ^ var1) != -1837068889) {
            int var10000 = (745833700 ^ var1) - -1443328669;
        }

        return Integer.reverse(var0);
    }

    private static void id_3255(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        int var4 = -1631751988;
        var4 = Integer.rotateLeft(var4 * 1919986121, 15) ^ 289373065;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 5);
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 22);
        int var5 = var4 ^ -569674373;
        if ((var5 ^ var4) != -569674373) {
            int var10000 = (1085670839 ^ var4) - 1293494742;
        }

        var0.id_3246(var1, var2, var3);
    }

    private static boolean id_3241() {
        int var0 = Cls_463.id_3216(-379765554);
        int var1 = var0 ^ 2074824739;
        if ((var1 ^ var0) != 2074824739) {
            int var10000 = Integer.rotateLeft(-1829344019 ^ var0, 5) - -801845266;
            var10000 = (int)(5783962020727810895L ^ var0 ^ 8705602228166659416L);
        }

        return Cls_834.id_0025();
    }

    private static String[] id_3232(String var0) {
        int var5 = 1490752625;
        var5 = Integer.rotateLeft(var5 * 1970945795, 14) ^ -1501226094;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 19);
        int var6 = var5 ^ 804231978;
        if ((var6 ^ var5) != 804231978) {
            int var10000 = (1999933275 ^ var5) - -885317324;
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

    private static void Cls_723(EchoHandModule var0, class_5944 var1, String var2, float var3) {
        int var4 = 814848056;
        var4 = Integer.rotateLeft(var4 * -290987527, 19) ^ -2098721307;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        var4 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var4, 23);
        int var5 = var4 ^ 54526609;
        if ((var5 ^ var4) != 54526609) {
            int var10000 = (869374633 ^ var4) - 1114494927;
        }

        var0.id_3246(var1, var2, var3);
    }

    private static float id_3261(Cls_366 var0) {
        int var1 = 601420242;
        var1 = Integer.rotateLeft(var1 * -1402132993, 14) ^ 718688095;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -117767034;
        if ((var2 ^ var1) != -117767034) {
            int var10000 = (-618400428 ^ var1) + -378897437;
        }

        return var0.id_0175();
    }

    private static void id_3240(int var0, int var1) {
        int var2 = 86453261;
        var2 = Integer.rotateLeft(var2 * -315473289, 16) ^ 1206146982;
        var2 = Integer.rotateLeft(var1 ^ var2, 2);
        int var3 = var2 ^ 485366922;
        if ((var3 ^ var2) != 485366922) {
            int var10000 = (432615559 ^ var2) - 829100236;
        }

        RenderSystem.setShaderTexture(var0, var1);
    }

    private static void id_3249(EchoHandModule var0, class_5944 var1, String var2, float var3, float var4) {
        int var5 = Cls_463.id_3216(1380899101);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -366770353;
        if ((var6 ^ var5) != -366770353) {
            int var10000 = (Integer.rotateRight(-1200791982 ^ var5, 10) + 1503398697) * -1200791981;
        }

        var0.id_3245(var1, var2, var3, var4);
    }

    private static void id_3243() {
        int var0 = 1501109515;
        var0 = Integer.rotateLeft(var0 * 1025141057, 16) ^ -1384143040;
        int var1 = var0 ^ -935572666;
        if ((var1 ^ var0) != -935572666) {
            int var10000 = (-1857726899 ^ var0) + 1161261267;
        }

        Cls_834.id_0022();
    }

    private static int id_3252(int var0) {
        int var1 = Cls_463.id_3216(-607072580);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -993851872;
        if ((var2 ^ var1) != -993851872) {
            int var10000 = (Integer.rotateLeft(521390236 ^ var1, 6) - -943527393) * 521390237;
        }

        return Integer.reverse(var0);
    }

    private static void Cls_467(class_276 var0, int var1, int var2) {
        int var3 = Cls_463.id_3216(-1660624514);
        var3 = Integer.rotateLeft(var2 ^ var3, 26);
        int var4 = var3 ^ -1576885491;
        if ((var4 ^ var3) != -1576885491) {
            int var10000 = (Integer.rotateRight(1057374835 ^ var3, 10) + -1507874008) * 1057374835;
        }

        var0.method_1237(var1, var2);
    }

    private static void id_3262(EchoHandModule var0, class_5944 var1, String var2, float var3, float var4) {
        int var5 = -1293537025;
        var5 = Integer.rotateLeft(var5 * -1805354861, 24) ^ -1851211306;
        var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 19);
        var5 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var5, 27);
        int var6 = var5 ^ 589179890;
        if ((var6 ^ var5) != 589179890) {
            int var10000 = (-1846011123 ^ var5) - 110518341;
        }

        var0.id_3245(var1, var2, var3, var4);
    }
}
