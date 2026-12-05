package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "DashTrail", category = ModuleCategory.id_2773, desc = "Vega dash cubic trail")
public class DashTrailModule extends ModuleBase {
    private static final String id_8313 = "Self";
    private static final String id_5370 = "Players";
    private static final String Cls_418 = "Friends";
    private static final String id_6711 = "RandomPalette";
    private static final String id_2079 = "Custom";
    private static final String id_5016 = "Client";
    private static final String id_0288 = "Rainbow";
    private static final String id_0658 = "Mixed";
    private static final String Cls_075 = "Animated";
    private static final String id_11269 = "Static";
    private static final String id_8855 = "vegaline/modules/dashtrail/";
    private static final String id_0747 = "vegaline/modules/dashtrail/dashcubics/";
    private static final String id_11270 = "vegaline/modules/dashtrail/dashcubics/group_dashs/";
    private static int[] id_0068 = new int[0];
    private static final int id_10493 = 21;
    private static final double id_3827 = 0.08;
    private static final float id_9870 = 0.04F;
    private static DashTrailModule id_11271;
    public final Cls_214 Cls_500 = new Cls_214(this, "Self").id_0305(true);
    public final Cls_214 id_9159 = new Cls_214(this, "Players").id_0305(false);
    public final Cls_214 id_8287 = new Cls_214(this, "Friends").id_0305(true);
    public final Cls_575 Cls_032 = new Cls_575(this, "ColorMode");
    private final Cls_743 Cls_837 = new Cls_743(this.Cls_032, "RandomPalette");
    private final Cls_743 id_10107 = new Cls_743(this.Cls_032, "Custom");
    private final Cls_743 id_7460 = new Cls_743(this.Cls_032, "Client");
    private final Cls_743 id_9948 = new Cls_743(this.Cls_032, "Rainbow");
    public final Cls_208 id_3102 = new Cls_208(this, "PickColor")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-1432718470) ^ 501504341),
                Float.intBitsToFloat(Integer.rotateLeft(1950464768 ^ 1698806530, 29)),
                Float.intBitsToFloat(Integer.reverse(-1514565767) ^ -577856091),
                Float.intBitsToFloat(Integer.rotateLeft(-1628798811 ^ -1628923043, 13))
            )
        );
    public final Cls_366 id_3954 = new Cls_366(this, "MaxDistT".concat("oEntity"))
        .id_0154(Float.intBitsToFloat(1672944881 - 575085809))
        .id_0155(Float.intBitsToFloat(-1704979642 ^ -660073658))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1125566688 ^ 48154848));
    public final Cls_214 id_11272 = new Cls_214(this, "MotionsSmo".concat("othing")).id_0305(false);
    public final Cls_214 id_4822 = new Cls_214(this, "DashSegments").id_0305(false);
    public final Cls_214 id_11273 = new Cls_214(this, "DashDots").id_0305(true);
    public final Cls_214 id_11274 = new Cls_214(this, "Lighting").id_0305(true);
    public final Cls_366 id_1177 = new Cls_366(this, "DashLength")
        .id_0154(Float.intBitsToFloat(1473753844 + -416789236))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-893038126) ^ 1951048531))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1708242610 ^ -1883778853, 29)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(531458276 ^ -441620251, 29)));
    public final Cls_575 id_9002 = new Cls_575(this, "Texture Mode");
    private final Cls_743 id_5761 = new Cls_743(this.id_9002, "Mixed");
    private final Cls_743 id_11275 = new Cls_743(this.id_9002, "Animated");
    private final Cls_743 id_11276 = new Cls_743(this.id_9002, "Static");
    public final Cls_214 id_6149 = new Cls_214(this, "First Pe".concat("rson Self")).id_0305(true);
    public final Cls_214 id_3932 = new Cls_214(this, "Through".concat(" Walls")).id_0305(false);
    public final Cls_366 id_10624 = new Cls_366(this, "Dash Size")
        .id_0154(Float.intBitsToFloat(-496582813 + 1545158813))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(1446331876 ^ 372589924, 23)))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(527178845 ^ -2030672188, 15)))
        .id_0157(1.0F);
    public final Cls_366 id_7777 = new Cls_366(this, "Bloom Size")
        .id_0154(Float.intBitsToFloat(Integer.reverse(340761194) ^ 1759113768))
        .id_0155(Float.intBitsToFloat(1401938608 ^ 332391088))
        .id_0156(Float.intBitsToFloat(-149536760 ^ -900035387))
        .id_0157(1.0F);
    public final Cls_366 Cls_158 = new Cls_366(this, "Alpha")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-632887262) ^ 2044440214))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-2038100807 - 1228423148))
        .id_0157(1.0F);
    public final Cls_366 id_5744 = new Cls_366(this, "Spark Amount")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1662026907) ^ -1738606791))
        .id_0155(Float.intBitsToFloat(-385600009 - -1467730441))
        .id_0156(Float.intBitsToFloat(-217893700 + 1266469700))
        .id_0157(1.0F);
    public final Cls_366 id_11230 = new Cls_366(this, "Dot Size")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-288440699) ^ -1654741891))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(840363696 ^ -1677551777, 21)))
        .id_0156(Float.intBitsToFloat(Integer.reverse(690623973) ^ -1676967010))
        .id_0157(Float.intBitsToFloat(-501494351 ^ -552300136));
    public final Cls_366 id_11277 = new Cls_366(this, "Segment ".concat("Width"))
        .id_0154(Float.intBitsToFloat(-408082326 + 1465046934))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(1077611683 ^ 1077627939, 16)))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-972382207) ^ -1098559389))
        .id_0157(1.0F);
    public final Cls_366 id_11278 = new Cls_366(this, "Spawn Multiplier")
        .id_0154(Float.intBitsToFloat(Integer.reverse(1425038584) ^ 565841706))
        .id_0155(Float.intBitsToFloat(-904273830 + 1982209958))
        .id_0156(Float.intBitsToFloat(190117522 ^ 903149202))
        .id_0157(1.0F);
    public final Cls_366 id_11279 = new Cls_366(this, "Min Speed")
        .id_0154(Float.intBitsToFloat(622657520 ^ 434716031))
        .id_0155(Float.intBitsToFloat(-1219057259 - 2029347303))
        .id_0156(Float.intBitsToFloat(1626784854 - 617803084))
        .id_0157(Float.intBitsToFloat(722761642 ^ 381132960));
    public final Cls_366 id_11069 = new Cls_366(this, "Max Cubics")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-526461113) ^ -1600423673))
        .id_0155(Float.intBitsToFloat(226467429 + 920740251))
        .id_0156(Float.intBitsToFloat(-674703968 ^ -1771514464))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-116945762 ^ -117198402, 12)));
    public final List<Cls_383> id_0159 = new ArrayList<>();
    private final List<List<Cls_383>> id_11280 = new ArrayList<>();
    private final List<Cls_315> id_2034 = new ArrayList<>(-1164013511 + 1164014411);
    private final List id_11281 = new ArrayList(-1160741217 ^ -1160741605);
    private final Map<Integer, Object> id_8829 = new HashMap<>();
    private final Set id_7756 = new HashSet();
    public final Random id_0089 = new Random(8428998286530658510L ^ 8428998285315752477L);
    private final Cls_383 id_11282 = new Cls_383(class_2960.method_60655("minecraft", "vegaline/modul".concat("es/dashtrail/das").concat("hbloomsample.png")));
    private final Cls_255<Cls_832> id_11283 = this::id_10453;
    private final Cls_255<Cls_657> id_8549 = this::id_11284;
    private static final int id_6360 = 1750852176;
    private static final int id_1771 = -1495538739;
    private static final int id_6314 = 1718548938;
    private static final int id_5061 = -873690285;
    private static final int tr6eqs0 = 526388979;
    private static final int jmflm48 = -1179244939;

    public DashTrailModule() {
        id_11271 = this;
        this.id_11285();
    }



    @Override
    public void nt() {
        int var3 = 0;
        int var1 = -709563106;
        var1 = Integer.rotateLeft(var1 * -1174989523, 10) ^ 901573479;
        int var2 = (-2059053517 * -1929857833 + -1413953183 ^ var1) + 115457828 - 115457828;

        while (true) {
            switch (((var2 ^ var1) - -1413953183) * 1285914343) {
                case -2082811516:
                    int var41 = Integer.rotateLeft(32732036 ^ var1, 3) - 1087937591;
                    var2 = Integer.reverse(Integer.reverse(-1768908782 * -1929857833 + -1413953183 ^ var1));
                    var41 = (Integer.rotateLeft(1862385393 ^ var1, 16) + 1972616810) * 1862385393;
                    var41 = (int)(-5930377815289173169L ^ var1 ^ -2528627042309048649L);
                    var2 = -2059053517 * -1929857833 + -1413953183 ^ var1 ^ 189000502 ^ 189000502;
                    var41 = (Integer.rotateRight(759951862 ^ var1, 8) - -2138051579) * 759951863;
                    break;
                case -2059053517:
                    int var40 = Integer.rotateLeft(-1066285820 ^ var1, 11) - 1378122423;
                    if (!id_7668()) {
                        try {
                            var3 += 2;
                            if ((-6418866366261262347L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = -1064176171 * -1929857833 + -1413953183 ^ var1 ^ -697887722 ^ -697887722;
                        } catch (ArithmeticException var9) {
                            var2 = -1064176171 * -1929857833 + -1413953183 ^ var1;
                        }

                        var3++;
                    } else {
                        try {
                            var3 -= 2;
                            if ((7456335863263828531L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (int)(1966493128 * -1929857833 + -1413953183 ^ var1 ^ -4781405769894430181L ^ -4781405769894430181L);
                        } catch (IllegalStateException var8) {
                            var2 = (int)(1966493128 * -1929857833 + -1413953183 ^ var1 ^ 1846482744383688114L ^ 1846482744383688114L);
                        }

                        var3++;
                    }
                    break;
                case -1321850462:
                    int var39 = (Integer.rotateRight(-693428718 ^ var1, 13) + 51790697) * -693428717;
                    var2 = -2059053517 * -1929857833 + -1413953183 ^ var1;
                    var3++;
                    break;
                case -1304128467:
                    int var37 = (Integer.rotateLeft(51067868 ^ var1, 3) - 1656348383) * 51067869;
                    var2 = -2059053517 * -1929857833 + -1413953183 ^ var1 ^ -319665291 ^ -319665291;
                    var37 = Integer.rotateRight(650152967 ^ var1, 7) - -1246850028;
                    var3--;
                    break;
                case -1179426644:
                    int var35 = Integer.rotateRight(-533965013 ^ var1, 15) + 700198256;
                    var2 = -1041176100 * -1929857833 + -1413953183 ^ var1;
                    var35 = Integer.rotateLeft(60792904 ^ var1, 3) + 1957824499;
                    var2 = -2059053517 * -1929857833 + -1413953183 ^ var1 ^ 731563561 ^ 731563561;
                    var3 -= 5;
                    break;
                case -1064176171:
                    int var34 = Integer.rotateRight(-683972473 ^ var1, 13) - 344934292;
                    Cls_834.id_0022();

                    try {
                        var3--;
                        if ((-8273326311573463221L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = 1966493128 * -1929857833 + -1413953183 ^ var1;
                    } catch (ArithmeticException var7) {
                        var2 = (int)(1966493128 * -1929857833 + -1413953183 ^ var1 ^ -2270638417564912061L ^ -2270638417564912061L);
                    }

                    var3 -= 4;
                    break;
                case -408966936:
                    int var31 = Integer.rotateLeft(1319283209 ^ var1, 12) + -1978649006;
                    var31 = (int)(-8354172686719194289L ^ var1 ^ -785733986516683279L);
                    var2 = (1920572851 * -1929857833 + -1413953183 ^ var1) + -484416507 - -484416507;
                    var31 = (Integer.rotateRight(1788529939 ^ var1, 16) + -316902264) * 1788529939;
                    var2 = -2059053517 * -1929857833 + -1413953183 ^ var1 ^ -1803529643 ^ -1803529643;
                    var3--;
                    break;
                case 162686334:
                    int var28 = (Integer.rotateRight(820212767 ^ var1, 9) - -269963524) * 820212767;
                    var2 = Integer.reverse(Integer.reverse(-2060168259 * -1929857833 + -1413953183 ^ var1));
                    var28 = (Integer.rotateLeft(1852663121 ^ var1, 16) + 1671226378) * 1852663121;
                    var28 = (int)(-5989845313994298545L ^ var1 ^ 7757594506605163630L);
                    var2 = Integer.reverse(Integer.reverse(-2059053517 * -1929857833 + -1413953183 ^ var1));
                    var3--;
                    break;
                case 836864806:
                    int var27 = (Integer.rotateLeft(-942984580 ^ var1, 11) - 905493567) * -942984579;

                    try {
                        var3 -= 4;
                        if ((-5925091025926969785L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = Integer.reverse(Integer.reverse(-2059053517 * -1929857833 + -1413953183 ^ var1));
                    } catch (IllegalStateException var6) {
                        var2 = (-2059053517 * -1929857833 + -1413953183 ^ var1) + -729346919 - -729346919;
                    }

                    var3 -= 4;
                    break;
                case 953871649:
                    int var24 = Integer.rotateLeft(-846547296 ^ var1, 12) + -399917925;
                    var2 = Integer.reverse(Integer.reverse(1260810831 * -1929857833 + -1413953183 ^ var1));
                    var24 = (Integer.rotateRight(-1077254434 ^ var1, 10) - 1038095389) * -1077254433;
                    var24 = (int)(-2116620194182816311L ^ var1 ^ 9168042493264291985L);
                    var2 = -2059053517 * -1929857833 + -1413953183 ^ var1;
                    var3 += 5;
                    break;
                case 979768738:
                    int var22 = (Integer.rotateRight(-1938829321 ^ var1, 4) - 99077668) * -1938829321;
                    var2 = -622056566 * -1929857833 + -1413953183 ^ var1 ^ 864137383 ^ 864137383;
                    var22 = (Integer.rotateLeft(1765000920 ^ var1, 16) + -1046301853) * 1765000921;

                    try {
                        var3 += 2;
                        var2 = -2059053517 * -1929857833 + -1413953183 ^ var1 ^ 1357587763 ^ 1357587763;
                    } catch (UnsupportedOperationException var4) {
                        var2 = -2059053517 * -1929857833 + -1413953183 ^ var1;
                    }
                    break;
                case 1192523938:
                    int var20 = Integer.rotateLeft(-33464055 ^ var1, 18) + -964141230;
                    var20 = (int)(4374067486020397903L ^ var1 ^ 7140601357655463094L);

                    try {
                        var3 += 4;
                        var2 = Integer.reverse(Integer.reverse(-2059053517 * -1929857833 + -1413953183 ^ var1));
                    } catch (UnsupportedOperationException var5) {
                        var2 = (int)(-2059053517 * -1929857833 + -1413953183 ^ var1 ^ 4839010270743502825L ^ 4839010270743502825L);
                    }

                    var3 -= 2;
                    break;
                case 1876293563:
                    int var19 = (Integer.rotateRight(-854216162 ^ var1, 12) - -637652771) * -854216161;
                    var2 = (-2059053517 * -1929857833 + -1413953183 ^ var1) + -174046378 - -174046378;
                    var3 -= 4;
                    break;
                case 1966493128:
                    int var18 = (Integer.rotateLeft(586873972 ^ var1, 7) - 1086468423) * 586873973;
                    this.id_2034.clear();
                    this.id_11281.clear();
                    this.id_8829.clear();
                    this.id_7756.clear();
                    return;
                default:
                    int var10000 = (Integer.rotateLeft(-1628205103 ^ var1, 6) + 1138493834) * -1628205103;
                    var10000 = (int)(6647631823139826511L ^ var1 ^ -4708369261956360877L);
                    var2 = (int)(-2059053517 * -1929857833 + -1413953183 ^ var1 ^ -1148923230364069835L ^ -1148923230364069835L);
            }
        }
    }

    @Override
    public void nc() {
        try {
            int var1 = 639219905;
            var1 = Integer.rotateLeft(var1 * 1983707095, 12) ^ -2029713930;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
            int var2 = var1 ^ 1533808565;
            if ((var2 ^ var1) != 1533808565) {
                int var10000 = (2104866676 ^ var1) + -233493740;
            }

            if ((694 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        this.id_2034.clear();
        this.id_11281.clear();
        this.id_8829.clear();
        this.id_7756.clear();
    }

    private static int id_11021(Random var0, int var1) {
        int var2 = -642003452;
        var2 = Integer.rotateLeft(var2 * 1502904749, 27) ^ 2011223813;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight(var1 ^ var2, 6);
        int var3 = var2 ^ -331621674;
        if ((var3 ^ var2) != -331621674) {
            int var10000 = (897586386 ^ var2) - -564728967;
        }

        return var0.nextInt(var1);
    }

    private int id_2931() {
        int var1 = Cls_409.id_7017(-1932895241);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 1361550400;
        if ((var2 ^ var1) != 1361550400) {
            int var10000 = (Integer.rotateRight(-571619401 ^ var1, 14) - -467087772) * -571619401;
        }

        return (int)((-1822196734 - -1822197284 + this.id_0089.nextInt(Integer.rotateLeft(1006531219 ^ 511603347, 11))) * this.id_1177.id_0175());
    }

    private static double id_7066(double var0) {
        int var2 = 1436574411;
        var2 = Integer.rotateLeft(var2 * 136146915, 10) ^ 915518528;
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ 1067145423;
        if ((var3 ^ var2) != 1067145423) {
            int var10000 = (1782266372 ^ var2) + -235815097;
        }

        return Math.sqrt(var0);
    }

    private static boolean id_7668() {
        int var0 = 781979369;
        var0 = Integer.rotateLeft(var0 * -1253069339, 12) ^ 156734594;
        int var1 = var0 ^ -1902440754;
        if ((var1 ^ var0) != -1902440754) {
            int var10000 = (-1610153945 ^ var0) + 446638700;
        }

        return Cls_834.id_0021();
    }

    private static int id_4557(int var0, int var1, int var2) {
        int var3 = Cls_409.id_7017(-1565449407);
        var3 = var2 ^ var3;
        int var4 = var3 ^ 769178658;
        if ((var4 ^ var3) != 769178658) {
            int var10000 = Integer.rotateRight(-1888903325 ^ var3, 4) + 1646783544;
        }

        return class_3532.method_15340(var0, var1, var2);
    }

    private void id_7892(class_4587 var1, float var2) {
        if (!this.id_2034.isEmpty() && mc.field_1773 != null) {
            List var3 = this.id_11286();
            if (!var3.isEmpty()) {
                class_4184 var4 = mc.field_1773.method_19418();
                class_243 var5 = var4.method_19326();
                this.id_2535(false);
                if (this.id_11273.id_0179()) {
                    this.id_6784(var1, var4, var5, var3, var2);
                }

                if (this.id_4822.id_0179()) {
                    this.id_11287(var1, var5, var3, var2);
                }

                this.id_8565();
                this.id_2535(true);
                this.id_11288(var1, var4, var5, var3, var2);
                this.id_11289(var1, var4, var5, var3, var2);
                this.id_8565();
            }
        }
    }

    private void id_10453(Cls_832 var1) {
        int var2 = 1855133204;
        var2 = Integer.rotateLeft(var2 * 1868864369, 12) ^ -1051373085;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1897383746;
        if ((var3 ^ var2) != -1897383746) {
            int var10000 = (-528798038 ^ var2) + -2314160;
        }

        this.id_11290();
    }

    private static String id_1434(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -851742933;
            var6 = Integer.rotateLeft(var6 * 914767545, 20) ^ 1729725567;
            int var7 = var6 ^ -893900392;
            if ((var7 ^ var6) != -893900392) {
                int var10000 = (126043827 ^ var6) - -2097564680;
            }

            if ((243 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 995857844 ^ var2 ^ var5 * -1635150109 ^ id_6360, 26) ^ id_1771);
        }

        return new String(var4);
    }

    private static boolean id_10189(Cls_769 var0, String var1) {
        int var2 = -1360734048;
        var2 = Integer.rotateLeft(var2 * -585648801, 6) ^ 785091006;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1914978650;
        if ((var3 ^ var2) != 1914978650) {
            int var10000 = (-591357446 ^ var2) + 1572788304;
        }

        return var0.id_0177(var1);
    }

    private static String[] cc79aj83h(String var0) {
        return var0.split("\u0001\u0013", -1);
    }

    private static CallSite fibc2v08p(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ tr6eqs0 ^ var1.hashCode() ^ var5 + jmflm48 ^ var8 * 813016229 ^ tr6eqs0, 3) ^ jmflm48
                );
            }

            String[] var9 = cc79aj83h(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private void AnticheatDetectModule(class_287 var1, boolean var2) {
        class_9801 var3 = var1.method_60794();
        if (var2 && var3 != null) {
            class_286.method_43433(var3);
        }
    }

    private static String id_9105(Cls_743 var0) {
        int var1 = -1696555698;
        var1 = Integer.rotateLeft(var1 * -243670003, 4) ^ -2094800673;
        int var2 = var1 ^ -1906814971;
        if ((var2 ^ var1) != -1906814971) {
            int var10000 = (347655499 ^ var1) - 556765828;
        }

        return var0.getName();
    }

    private void Cls_198() {
        int var1 = 0;
        int var2 = 0;
        int var5 = 0;
        int var3 = -2099960818;
        var3 = Integer.rotateLeft(var3 * -1910429945, 13) ^ 1239090211;
        int var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 1990296882, 15)));

        while (true) {
            var5 = Integer.rotateRight(var4, 15) ^ var3;
            if (var5 == -18014305) {
                int var10000 = Integer.rotateLeft(-1721737527 ^ var3, 6) + -1761011310;
                var10000 = (int)(6616615733991631695L ^ var3 ^ 2060540977981495924L);
                var4 = (int)(Integer.rotateLeft(var3 ^ 2104186658, 15) ^ 3459359316179155359L ^ 3459359316179155359L);
                var10000 = Integer.rotateLeft(-1052232540 ^ var3, 11) - 1813774103;
                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) + -1581470938 - -1581470938;
            } else if (var5 != 764092112) {
                if (var5 != 1147474458) {
                    switch (var5) {
                        case -1642105044:
                            int var84 = (Integer.rotateLeft(1841364565 ^ var3, 16) - 1320971142) * 1841364565;
                            var84 = (int)(-5804488561452061873L ^ var3 ^ 6746536390260486965L);
                            var4 = Integer.rotateLeft(var3 ^ 614734279, 15) ^ 762389016 ^ 762389016;
                            var84 = (Integer.rotateLeft(661172340 ^ var3, 7) - -905249465) * 661172341;

                            try {
                                var5 += 3;
                                if ((-3708754731134897973L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) ^ -1040827482 ^ -1040827482;
                            } catch (IllegalArgumentException var9) {
                                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) ^ 723699106 ^ 723699106;
                            }

                            var5 -= 5;
                            break;
                        case -1367799048:
                            int var83 = (Integer.rotateRight(-987079297 ^ var3, 11) - -461442660) * -987079297;
                            Cls_834.id_0022();

                            try {
                                var5 += 4;
                                if ((-4363285452743765527L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = Integer.rotateLeft(var3 ^ -587100710, 15) ^ 557822550 ^ 557822550;
                            } catch (NoSuchElementException var11) {
                                var4 = Integer.rotateLeft(var3 ^ -587100710, 15) + -432897552 - -432897552;
                            }

                            var5 += 3;
                            break;
                        case -1054567301:
                            int var81 = Integer.rotateLeft(1784693253 ^ var3, 16) - -435839530;
                            var81 = (int)(-6281698804297831601L ^ var3 ^ 2666275127862819956L);

                            try {
                                var5 -= 4;
                                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15);
                            } catch (UnsupportedOperationException var7) {
                                var4 = (int)(Integer.rotateLeft(var3 ^ 1990296882, 15) ^ 4537978485011393727L ^ 4537978485011393727L);
                            }

                            var5 += 5;
                            break;
                        case -587100710:
                            int var76 = (Integer.rotateLeft(-1277240587 ^ var3, 9) - -866508058) * -1277240587;
                            var76 = (int)(8173035826781154127L ^ var3 ^ 1504346424001253129L);
                            var1 = Math.max(1, Math.round(this.id_11069.id_0175()));
                            var2 = this.id_2034.size() - var1;
                            if (var2 > 0) {
                                var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 1848011862, 15)));
                                var76 = (Integer.rotateRight(35362487 ^ var3, 3) - 1169481572) * 35362487;
                                var5++;
                            } else {
                                var4 = Integer.rotateLeft(var3 ^ -1169876853, 15) ^ 1150424193 ^ 1150424193;
                                var76 = (Integer.rotateLeft(-1210771019 ^ var3, 9) - 1194048550) * -1210771019;
                                var76 = (int)(8459932220450466639L ^ var3 ^ -7899169597948344546L);
                                var4 = Integer.rotateLeft(var3 ^ 1773133386, 15) ^ 1630670380 ^ 1630670380;
                                var5 += 4;
                            }
                            break;
                        case -509310644:
                            int var74 = (Integer.rotateLeft(-508065936 ^ var3, 15) + 1503069643) * -508065935;
                            var74 = (int)(-131060082938233695L ^ var3 ^ 4497368439465464205L);
                            var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) ^ 1185162289 ^ 1185162289;
                            var5 += 5;
                            break;
                        case -456169620:
                            int var71 = (Integer.rotateLeft(-717732976 ^ var3, 13) + -701641301) * -717732975;
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 1518414184, 15)));
                            var71 = (Integer.rotateLeft(-440754983 ^ var3, 15) + -705258110) * -440754983;
                            var71 = (int)(2812553922795072335L ^ var3 ^ -7442054235770199103L);

                            try {
                                var5--;
                                if ((-1887552907026802967L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15);
                            } catch (UnsupportedOperationException var10) {
                                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) + -1763106537 - -1763106537;
                            }

                            var5 += 3;
                            break;
                        case -397152160:
                            int var70 = (Integer.rotateLeft(482074452 ^ var3, 6) - 2132650599) * 482074453;

                            try {
                                var5 -= 2;
                                if ((2401827974693808913L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) ^ -1333841108 ^ -1333841108;
                            } catch (ArithmeticException var6) {
                                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15);
                            }

                            var5--;
                            break;
                        case 943799538:
                            int var68 = Integer.rotateLeft(-649178836 ^ var3, 14) - 1423537039;
                            var68 = (int)(-505676768848982508L ^ var3 ^ 1017839484886998055L);
                            var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) + -730989100 - -730989100;
                            var5 += 4;
                            break;
                        case 1110245439:
                            int var65 = (Integer.rotateLeft(1652769432 ^ var3, 15) + -230510685) * 1652769433;
                            var4 = Integer.rotateLeft(var3 ^ -1589269868, 15);
                            var65 = (Integer.rotateRight(-1632754533 ^ var3, 6) + 997461504) * -1632754533;
                            var65 = (int)(-5572077002949129481L ^ var3 ^ -33468567302649719L);
                            var4 = Integer.rotateLeft(var3 ^ 1990296882, 15);
                            var5 -= 4;
                            break;
                        case 1485838794:
                            int var61 = (Integer.rotateLeft(387429909 ^ var3, 5) - -801330234) * 387429909;
                            var61 = (int)(-3052006611727619249L ^ var3 ^ -3665785948220160357L);
                            var4 = (int)(Integer.rotateLeft(var3 ^ 741354210, 15) ^ 4812615004056689852L ^ 4812615004056689852L);
                            var61 = (Integer.rotateRight(11690686 ^ var3, 3) - 435655741) * 11690687;
                            var61 = (int)(8512593250802314279L ^ var3 ^ 7033411336837611924L);
                            var4 = Integer.rotateLeft(var3 ^ 1990296882, 15);
                            var5 -= 2;
                            break;
                        case 1622687372:
                            int var59 = Integer.rotateRight(-1887364310 ^ var3, 4) + 1694493009;
                            var4 = Integer.rotateLeft(var3 ^ -292928021, 15) + -181282030 - -181282030;
                            var59 = Integer.rotateRight(34257031 ^ var3, 3) - 1135212436;
                            var4 = Integer.rotateLeft(var3 ^ 1990296882, 15);
                            var5 -= 2;
                            break;
                        case 1773133386:
                            int var58 = Integer.rotateRight(1446610018 ^ var3, 13) + 1968482073;
                            return;
                        case 1848011862:
                            int var54 = (Integer.rotateLeft(388632733 ^ var3, 5) - -764042690) * 388632733;
                            var54 = (int)(-3055482752098571441L ^ var3 ^ -9209717089513240864L);
                            this.id_2034.subList(0, var2).clear();
                            var54 = (int)(528963783968615552L ^ var3 ^ 9148033835700036479L);
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -878621924, 15)));
                            var54 = (int)(-7340737118580779399L ^ var3 ^ 1263081971204266385L);
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 1773133386, 15)));
                            break;
                        case 1903241259:
                            int var51 = Integer.rotateLeft(952129737 ^ var3, 10) + -475504750;
                            var51 = (int)(-399985888381834417L ^ var3 ^ 1195849849526311220L);
                            var4 = Integer.rotateLeft(var3 ^ 374894935, 15) + 1736927611 - 1736927611;
                            var51 = Integer.rotateRight(-1859721269 ^ var3, 5) + -1743540016;

                            try {
                                var5 -= 2;
                                if ((3976310591932676621L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15);
                            } catch (IllegalArgumentException var8) {
                                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) + 67522008 - 67522008;
                            }

                            var5 += 3;
                            break;
                        case 1990296882:
                            int var48 = (Integer.rotateLeft(-594920367 ^ var3, 14) + -1189417718) * -594920367;
                            var48 = (int)(2177651413056023375L ^ var3 ^ -2762814222932274784L);
                            if (Cls_834.id_0021()) {
                                var4 = Integer.rotateLeft(var3 ^ -2106892261, 15) + 1908092162 - 1908092162;
                                var48 = Integer.rotateLeft(1437558336 ^ var3, 13) + 1687879931;
                                var4 = (int)(Integer.rotateLeft(var3 ^ -587100710, 15) ^ -3272824922988872505L ^ -3272824922988872505L);
                                var5 += 3;
                            } else {
                                try {
                                    var5 += 3;
                                    if ((-1944657485043695313L ^ var3 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var4 = Integer.rotateLeft(var3 ^ -1367799048, 15);
                                } catch (NoSuchElementException var12) {
                                    var4 = Integer.rotateLeft(var3 ^ -1367799048, 15);
                                }

                                var5 -= 4;
                            }
                            break;
                        default:
                            int var47 = Integer.rotateRight(95662763 ^ var3, 3) + -1256177168;
                            var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) + 2071121656 - 2071121656;
                    }
                } else {
                    int var87 = (Integer.rotateLeft(1308839481 ^ var3, 12) + 1992562722) * 1308839481;
                    var87 = (int)(-8308613529069098161L ^ var3 ^ 4429434381978350770L);
                    var4 = Integer.rotateLeft(var3 ^ 145079110, 15) + 1052691262 - 1052691262;
                    var87 = Integer.rotateRight(114133926 ^ var3, 3) - -683571115;
                    var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) ^ 1271125973 ^ 1271125973;
                    var5 += 5;
                }
            } else {
                int var90 = (Integer.rotateLeft(-571913135 ^ var3, 14) + -476193526) * -571913135;
                var90 = (int)(2259648592209046351L ^ var3 ^ 4154714804708807526L);
                var4 = Integer.rotateLeft(var3 ^ -1207899857, 15) ^ -94529387 ^ -94529387;
                var90 = Integer.rotateLeft(1161065352 ^ var3, 11) + 1706532019;
                var4 = Integer.rotateLeft(var3 ^ 1990296882, 15) + -660896289 - -660896289;
                var90 = Integer.rotateLeft(-836138003 ^ var3, 12) - -77229842;
                var90 = (int)(908361325796977487L ^ var3 ^ -5273571015191317273L);
                var5 += 3;
            }
        }
    }

    public int id_5729() {
        int var3 = -868353807;
        var3 = Integer.rotateLeft(var3 * 486276159, 12) ^ 78215187;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 6);
        int var4 = var3 ^ 779701964;
        if ((var4 ^ var3) != 779701964) {
            int var10000 = (-498813379 ^ var3) - 1757501326;
        }

        String var1 = id_9105(id_11291(this.Cls_032));
        byte var2 = -1;
        switch (id_11292(var1)) {
            case -1656737386:
                if (var1.equals("Rainbow")) {
                    var2 = 2;
                }
                break;
            case 2021122027:
                if (var1.equals("Client")) {
                    var2 = 0;
                }
                break;
            case 2029746065:
                if (var1.equals("Custom")) {
                    var2 = 1;
                }
        }

        switch (var2) {
            case 0:
                return id_11293(id_1878(this.id_0089.nextInt(Integer.reverse(-727555088) ^ 264651843)));
            case 1:
                return id_11294(this.id_3102.id_0337());
            case 2:
                return Color.getHSBColor(
                        (float)(System.currentTimeMillis() % (6082373954476684716L ^ 6082373954476684868L)) / Float.intBitsToFloat(2109940390 + -961094310),
                        Float.intBitsToFloat(-1649722860 ^ -1561856295),
                        1.0F
                    )
                    .getRGB();
            default:
                return Cls_434(Color.getHSBColor(this.id_0089.nextInt(1372618473 + -1372618218) / id_11295(1346984128 + -214587584), 1.0F, 1.0F));
        }
    }

    private void id_2535(boolean var1) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, var1 ? class_4534.ONE : class_4534.ONE_MINUS_SRC_ALPHA);
        RenderSystem.disableCull();
        if (this.id_3932.id_0179()) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.depthMask(false);
    }

    private void id_0595(class_1657 var1, class_243 var2, class_243 var3) {
        int var20 = Cls_409.id_7017(898487033);
        var20 = System.identityHashCode(this) ^ var20;
        var20 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var20, 4);
        int var21 = var20 ^ 1291423709;
        if ((var21 ^ var20) != 1291423709) {
            int var10000 = Integer.rotateLeft(2037669156 ^ var20, 18) - -1183521129;
        }

        double var4 = var3.field_1352 - var2.field_1352;
        double var6 = var3.field_1351 - var2.field_1351;
        double var8 = var3.field_1350 - var2.field_1350;
        double var10 = id_7066(var4 * var4 + var6 * var6 + var8 * var8);
        double var12 = Math.sqrt(var4 * var4 + var8 * var8);
        double var14 = Math.max(Double.longBitsToDouble(7440011666238074654L ^ 6345670267700791010L), this.id_11279.id_0175());
        if (!(var12 < var14)) {
            boolean var16 = this.id_4822.id_0179() || this.id_11273.id_0179();
            int var17 = class_3532.method_15340((int)(var10 / id_3194(-7950675241627079033L ^ -5900282725537072388L) * this.id_11278.id_0175()), 1, 281562443 ^ 281562459);

            for (int var18 = 0; var18 < var17; var18++) {
                id_5722 var19 = new id_5722(
                    this, var1, var2, var3, Float.intBitsToFloat(Integer.rotateLeft(87308717 ^ 462186564, 21)), new id_11296(this), (float)var18 / var17, id_8889(this)
                );
                this.id_2034.add(new Cls_315(this, var19, var16));
            }

            this.Cls_198();
        }
    }

    private static int id_8889(DashTrailModule var0) {
        int var1 = -1890051405;
        var1 = Integer.rotateLeft(var1 * 911683517, 16) ^ -855917837;
        int var2 = var1 ^ 1633755816;
        if ((var2 ^ var1) != 1633755816) {
            int var10000 = (-298239973 ^ var1) - 1129994407;
        }

        return var0.id_2931();
    }

    private static double id_3194(long var0) {
        int var2 = Cls_409.id_7017(-835305465);
        var2 = Integer.rotateLeft((int)var0 ^ var2, 20);
        int var3 = var2 ^ -209993089;
        if ((var3 ^ var2) != -209993089) {
            int var10000 = (Integer.rotateLeft(1028489848 ^ var2, 10) + 1891658691) * 1028489849;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String id_10063(String var0, int var1, int var2, int var3) {
        int var4 = Cls_409.id_7017(937180905);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 1602635536;
        if ((var5 ^ var4) != 1602635536) {
            int var10000 = (Integer.rotateLeft(1750759929 ^ var4, 16) + -1487772574) * 1750759929;
            var10000 = (int)(-6131413655183103153L ^ var4 ^ 5978672653793818624L);
        }

        return id_1434(var0, var1, var2, var3);
    }

    private static CallSite id_2336(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1332611120;
            var15 = Integer.rotateLeft(var15 * 1204473219, 8) ^ 1975830559;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = var4 ^ var15;
            int var16 = var15 ^ -807175101;
            if ((var16 ^ var15) != -807175101) {
                int var10000 = (2138213267 ^ var15) + 174524466;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6314 ^ var1.hashCode() ^ var5 + id_5061 + var8 * -1862923167) + id_6314) ^ id_5061);
            }

            String[] var9 = id_8343(new String(var7));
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

    private float id_11271(float var1) {
        var1 = class_3532.method_15363(var1, 0.0F, 1.0F);
        return var1 < 0.5F ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow(-2.0F * var1 + 2.0F, 2.0) / 2.0F;
    }

    private void id_11284(Cls_657 var1) {
        int var4 = 0;
        int var2 = -864076401;
        var2 = Integer.rotateLeft(var2 * -262817351, 14) ^ 357292863;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 25);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 24);
        int var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274) ^ -109349454 ^ -109349454;

        while (true) {
            var4 = Integer.reverse(var3) ^ var2 ^ -216576274;
            if (var4 > 189949178) {
                if (var4 > 289413187) {
                    if (var4 > 1043267180) {
                        if (var4 == 1548556625) {
                            int var35 = (Integer.rotateLeft(-204150404 ^ var2, 17) - -1960450753) * -204150403;
                            var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274);
                            var35 = (Integer.rotateLeft(-1523366060 ^ var2, 7) - 93536871) * -1523366059;
                            var4 += 5;
                            continue;
                        }

                        if (var4 == 1835022177) {
                            int var10000 = (Integer.rotateLeft(857685021 ^ var2, 9) - 891676350) * 857685021;
                            var10000 = (int)(-1032008072793101489L ^ var2 ^ -2796591220137636214L);
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1118520752 ^ -216576274)));
                            var10000 = Integer.rotateLeft(-1413116703 ^ var2, 8) + -783700358;
                            var10000 = (int)(7599581225167416143L ^ var2 ^ -5131707626929160385L);

                            try {
                                if ((6056295161279131769L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = (int)(Integer.reverse(var2 ^ -1058649754 ^ -216576274) ^ -8824121830465614102L ^ -8824121830465614102L);
                            } catch (IllegalArgumentException var5) {
                                var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274) ^ -163120720 ^ -163120720;
                            }
                            continue;
                        }
                    } else {
                        if (var4 == 431721491) {
                            int var40 = Integer.rotateLeft(2064545677 ^ var2, 18) - -350348978;
                            var40 = (int)(-5062932530465543345L ^ var2 ^ 5625140083045228200L);
                            var3 = Integer.reverse(var2 ^ 965148435 ^ -216576274) ^ 934952664 ^ 934952664;
                            var40 = (Integer.rotateRight(-1683634789 ^ var2, 6) + -579826432) * -1683634789;
                            var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274) + -329727342 - -329727342;
                            var4 -= 2;
                            continue;
                        }

                        if (var4 == 1043267180) {
                            int var37 = (Integer.rotateRight(502197471 ^ var2, 6) - -1538503108) * 502197471;
                            var3 = Integer.reverse(var2 ^ -359277441 ^ -216576274) ^ 1986050746 ^ 1986050746;
                            var37 = (Integer.rotateLeft(1730209041 ^ var2, 15) + -2124850102) * 1730209041;
                            var37 = (int)(-6516063057832776881L ^ var2 ^ 7721565709586196213L);

                            try {
                                var4 -= 4;
                                var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274) + -985443816 - -985443816;
                            } catch (ArithmeticException var6) {
                                var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274) + -1224114102 - -1224114102;
                            }

                            var4++;
                            continue;
                        }
                    }
                } else {
                    if (var4 == 208458887) {
                        int var46 = (Integer.rotateRight(-921102285 ^ var2, 12) + 1583844712) * -921102285;
                        var3 = (int)(Integer.reverse(var2 ^ 1326030016 ^ -216576274) ^ -8094206368071708579L ^ -8094206368071708579L);
                        var46 = Integer.rotateRight(-1216238193 ^ var2, 9) - 1024566156;
                        var3 = (int)(Integer.reverse(var2 ^ -1058649754 ^ -216576274) ^ -3715868737500243816L ^ -3715868737500243816L);
                        var4--;
                        continue;
                    }

                    if (var4 == 233817056) {
                        int var44 = Integer.rotateLeft(1647886117 ^ var2, 15) - -381893450;
                        var44 = (int)(-6878666685409858737L ^ var2 ^ -2359742056282657595L);
                        var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274);
                        var4 += 5;
                        continue;
                    }

                    if (var4 == 289413187) {
                        int var43 = (Integer.rotateRight(-270917833 ^ var2, 16) - 264726244) * -270917833;
                        this.id_7892(var1.id_0335(), var1.id_0333());
                        return;
                    }
                }
            } else if (var4 > -1617160832) {
                if (var4 > -459409848) {
                    if (var4 == -69428649) {
                        int var49 = (Integer.rotateRight(-161860398 ^ var2, 17) + -649460567) * -161860397;
                        var49 = (int)(7060457011337445712L ^ var2 ^ 7857705947824090662L);
                        var3 = Integer.reverse(var2 ^ 660356900 ^ -216576274) + 1966386548 - 1966386548;
                        var49 = (int)(-3584007032987850000L ^ var2 ^ -1990731565842943657L);
                        var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274);
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 189949178) {
                        int var48 = (Integer.rotateRight(-741303109 ^ var2, 13) + -1432315424) * -741303109;
                        var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274) ^ 1274793607 ^ 1274793607;
                        var4 += 4;
                        continue;
                    }
                } else {
                    if (var4 == -1058649754) {
                        int var54 = (Integer.rotateRight(-590565741 ^ var2, 14) + -1054424312) * -590565741;
                        if (Cls_834.id_0025()) {
                            var3 = Integer.reverse(var2 ^ -1951047871 ^ -216576274);
                            Cls_409.id_7016(-810619776, var2);
                            var54 = (int)(5879894862690155541L ^ var2 ^ -2953743262465323294L);
                            var3 = Integer.reverse(var2 ^ -1956885032 ^ -216576274) + 168958010 - 168958010;
                            var4 -= 4;
                        } else {
                            try {
                                var4 += 2;
                                if ((4533103309330001621L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = Integer.reverse(var2 ^ 289413187 ^ -216576274);
                            } catch (UnsupportedOperationException var8) {
                                var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 289413187 ^ -216576274)));
                            }
                        }
                        continue;
                    }

                    if (var4 == -459409848) {
                        int var53 = (Integer.rotateRight(1373553463 ^ var2, 13) - -296271132) * 1373553463;

                        try {
                            if ((5571931236863584321L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274);
                        } catch (IllegalStateException var7) {
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1058649754 ^ -216576274)));
                        }
                        continue;
                    }

                    int var52 = (Integer.rotateRight(-975960490 ^ var2, 11) - -116759643) * -975960489;
                }
            } else {
                if (var4 == -1956885032) {
                    int var64 = (Integer.rotateRight(981887166 ^ var2, 10) - 446975549) * 981887167;
                    throw null;
                }

                if (var4 == -1914611112) {
                    int var61 = (Integer.rotateLeft(-1252096548 ^ var2, 9) - -87042849) * -1252096547;
                    var61 = (int)(-1006321419779388574L ^ var2 ^ 6156689995498408384L);
                    var3 = Integer.reverse(var2 ^ 2138522652 ^ -216576274);
                    var61 = (int)(8838195330762488105L ^ var2 ^ -2677390487266699106L);
                    var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274) ^ 1659711837 ^ 1659711837;
                    var4 -= 2;
                    continue;
                }

                int var56 = (Integer.rotateRight(-1456337670 ^ var2, 8) + -2123550335) * -1456337669;
                if (var4 == -1617160832) {
                    var56 = (Integer.rotateLeft(-1520318892 ^ var2, 7) - 187999079) * -1520318891;
                    var3 = Integer.reverse(var2 ^ -114766275 ^ -216576274);
                    var56 = Integer.rotateLeft(-803802652 ^ var2, 13) - 925166039;
                    var56 = (int)(-7199904284912275527L ^ var2 ^ 7428403123830691320L);
                    var3 = Integer.reverse(var2 ^ -1058649754 ^ -216576274) ^ -438345455 ^ -438345455;
                    var4 -= 2;
                    continue;
                }
            }

            int var57 = (Integer.rotateRight(-328808590 ^ var2, 16) + -1529887223) * -328808589;
            var3 = (int)(Integer.reverse(var2 ^ -1058649754 ^ -216576274) ^ 6746892135934448971L ^ 6746892135934448971L);
        }
    }

    private void id_11285() {
        int var4 = 659092432;
        var4 = Integer.rotateLeft(var4 * 706110383, 21) ^ 1229304334;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ 1982895392;
        if ((var5 ^ var4) != 1982895392) {
            int var10000 = (1366845168 ^ var4) + 1018966348;
        }

        this.id_0159.clear();
        this.id_11280.clear();

        for (int var1 = 1; var1 <= (-863770772 ^ -863770759); var1++) {
            this.id_0159.add(new Cls_383(class_2960.method_60655("minecraft", "vegaline/modules/dashtrail/dashcubics/dashcubic" + var1 + ".png")));
        }

        for (int var6 = 1; var6 <= id_0068.length; var6++) {
            ArrayList var2 = new ArrayList();

            for (int var3 = 1; var3 <= id_0068[var6 - 1]; var3++) {
                var2.add(new Cls_383(id_11297("minecraft", "vegaline/modules/dashtrail/dashcubics/group_dashs/group" + var6 + "/dashcubic" + var3 + ".png")));
            }

            this.id_11280.add(var2);
        }
    }

    private void id_11290() {
        if (mc.field_1687 != null && mc.field_1724 != null) {
            if (!this.id_11298()) {
                this.id_2034.clear();
                this.id_11281.clear();
                this.id_8829.clear();
                this.id_7756.clear();
            } else {
                this.id_7756.clear();

                for (class_1657 var2 : mc.field_1687.method_18456()) {
                    if (this.id_11299(var2)) {
                        int var3 = var2.method_5628();
                        class_243 var4 = var2.method_19538();
                        class_243 var5 = (class_243)this.id_8829.get(var3);
                        if (var5 == null) {
                            var5 = new class_243(var2.field_6014, var2.field_6036, var2.field_5969);
                        }

                        this.id_0595(var2, var5, var4);
                        this.id_8829.put(var3, var4);
                        this.id_7756.add(var3);
                    }
                }

                this.id_8829.keySet().removeIf(this::id_11300);
                this.id_11301();
            }
        } else {
            this.id_2034.clear();
            this.id_11281.clear();
            this.id_8829.clear();
            this.id_7756.clear();
        }
    }

    private boolean id_11300(Integer var1) {
        return !this.id_7756.contains(var1);
    }

    private void id_11301() {
        for (Cls_315 var2 : this.id_2034) {
            if (var2.id_5731() >= 1.0F) {
                var2.id_3959 = 0.0F;
            }

            var2.id_5738();
        }

        this.id_2034.removeIf(DashTrailModule::id_11302);
        List var5 = this.id_11286();
        int var6 = this.id_11272.id_0179() ? var5.size() : -1;

        for (int var3 = 0; var3 < var5.size(); var3++) {
            Cls_315 var4 = var3 + 1 < var6 ? (Cls_315)var5.get(var3 + 1) : null;
            ((Cls_315)var5.get(var3)).id_5739(var4);
        }

        this.Cls_198();
    }

    private static boolean id_11302(Cls_315 var0) {
        return var0.id_5731() >= 1.0F && var0.id_3959 == 0.0F && var0.id_5726 < 0.02F;
    }

    private boolean Cls_281(class_287 var1, class_4587 var2, class_4184 var3, class_243 var4, Cls_315 var5, Cls_383 var6, float var7) {
        float var8 = var5.id_5726 * this.Cls_158.id_0175();
        if (var8 <= 0.01F) {
            return false;
        }

        float var9 = 0.033F * var8 * this.id_10624.id_0175();
        float var10 = var6.id_6670() * var9;
        float var11 = var6.id_4432() * var9;
        int var12 = this.id_11303(this.Cls_244(this.id_11304(var5.id_5723, -1, 0.4F), 0.55F + 0.45F * var8), var8);
        var2.method_22903();
        class_243 var13 = var5.id_5733(var7).method_1020(var4);
        var2.method_22904(var13.field_1352, var13.field_1351, var13.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(-var5.id_3378));
        var2.method_22907(class_7833.field_40714.rotationDegrees(var5.id_1691));
        var2.method_22905(-0.1F, -0.1F, 0.1F);
        Matrix4f var14 = var2.method_23760().method_23761();
        this.id_11305(var1, var14, -var10 / 2.0F, -var11 / 2.0F, var10 / 2.0F, var11 / 2.0F, var12);
        var2.method_22909();
        return true;
    }

    private Vector3f id_8342(class_243 var1, class_243 var2) {
        try {
            int var7 = 742151463;
            var7 = Integer.rotateLeft(var7 * -326674443, 14) ^ 646511195;
            var7 = System.identityHashCode(this) ^ var7;
            int var8 = var7 ^ 35467213;
            if ((var8 ^ var7) != 35467213) {
                int var10000 = (773946090 ^ var7) + -956998440;
            }

            if ((415 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            float var3 = (float)(var2.field_1352 - var1.field_1352);
            float var4 = (float)(var2.field_1351 - var1.field_1351);
            float var5 = (float)(var2.field_1350 - var1.field_1350);
            float var6 = class_3532.method_15355(var3 * var3 + var4 * var4 + var5 * var5);
            return var6 <= Float.intBitsToFloat(1767160083 + -813892092) ? new Vector3f(0.0F, 1.0F, 0.0F) : new Vector3f(var3 / var6, var4 / var6, var5 / var6);
        }
    }

    private void id_11287(class_4587 var1, class_243 var2, List<Cls_315> var3, float var4) {
        RenderSystem.setShader(class_10142.field_53864);
        RenderSystem.lineWidth(this.id_11277.id_0175());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        class_287 var5 = class_289.method_1348().method_60827(class_5596.field_27377, class_290.field_29337);
        boolean var6 = false;

        for (Cls_315 var8 : var3) {
            class_243 var9 = var8.id_5733(var4);

            for (id_5363 var11 : var8.id_4210) {
                class_243 var12 = var11.id_3146(var4);
                float var13 = this.id_11271((float)(var11.id_8788() * var8.id_5726)) * this.Cls_158.id_0175();
                int var14 = this.id_11303(this.id_11304(var8.id_5723, -1, 1.0F - var13), var13 / 3.0F);
                this.id_6230(var1, var5, var9.method_1019(var12).method_1020(var2), var9.method_1020(var12).method_1020(var2), var14);
                var6 = true;
            }
        }

        this.AnticheatDetectModule(var5, var6);
        RenderSystem.lineWidth(1.0F);
    }

    private int id_11303(int var1, float var2) {
        int var4 = 9131773;
        var4 = Integer.rotateLeft(var4 * 1385343405, 24) ^ -1447382144;
        var4 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var4, 9);
        int var5 = var4 ^ 655469121;
        if ((var5 ^ var4) != 655469121) {
            int var10000 = (664468668 ^ var4) + -1580220392;
        }

        int var3 = id_3859(
            Math.round(class_3532.method_15363(var2, 0.0F, 1.0F) * Float.intBitsToFloat(-1442014610 ^ -378299794)),
            0,
            Integer.rotateLeft(1580581194 ^ 1371914570, 12)
        );
        return var3 << -1565893049 - -1565893073 | var1 & 905814668 + -889037453;
    }

    private void id_11305(class_287 var1, Matrix4f var2, float var3, float var4, float var5, float var6, int var7) {
        int var8 = var7 >> 16 & 0xFF;
        int var9 = var7 >> 8 & 0xFF;
        int var10 = var7 & 0xFF;
        int var11 = var7 >> 24 & 0xFF;
        var1.method_22918(var2, var3, var4, 0.0F).method_22913(0.0F, 0.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var2, var3, var6, 0.0F).method_22913(0.0F, 1.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var2, var5, var6, 0.0F).method_22913(1.0F, 1.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var2, var5, var4, 0.0F).method_22913(1.0F, 0.0F).method_1336(var8, var9, var10, var11);
    }

    private void id_11289(class_4587 var1, class_4184 var2, class_243 var3, List<Cls_315> var4, float var5) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, this.id_11282.id_5624());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        class_287 var6 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        boolean var7 = false;

        for (Cls_315 var9 : var4) {
            var7 |= this.ChestStealerModule(var6, var1, var2, var3, var9, var5);
        }

        this.AnticheatDetectModule(var6, var7);
    }

    private void id_11306(class_287 var1, class_4587 var2, class_243 var3, class_4184 var4, float var5, int var6) {
        var2.method_22903();
        var2.method_22904(var3.field_1352, var3.field_1351, var3.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var4.method_19330()));
        var2.method_22907(class_7833.field_40714.rotationDegrees(-var4.method_19329()));
        Matrix4f var7 = var2.method_23760().method_23761();
        int var8 = var6 >> 16 & 0xFF;
        int var9 = var6 >> 8 & 0xFF;
        int var10 = var6 & 0xFF;
        int var11 = var6 >> 24 & 0xFF;
        var1.method_22918(var7, -var5, -var5, 0.0F).method_22913(0.0F, 0.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var7, -var5, var5, 0.0F).method_22913(0.0F, 1.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var7, var5, var5, 0.0F).method_22913(1.0F, 1.0F).method_1336(var8, var9, var10, var11);
        var1.method_22918(var7, var5, -var5, 0.0F).method_22913(1.0F, 0.0F).method_1336(var8, var9, var10, var11);
        var2.method_22909();
    }

    private void id_11288(class_4587 var1, class_4184 var2, class_243 var3, List<Cls_315> var4, float var5) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        class_2960 var6 = null;
        class_287 var7 = null;
        boolean var8 = false;

        for (Cls_315 var10 : var4) {
            Cls_383 var11 = var10.id_3269.id_4066.id_11307();
            if (var11 != null) {
                if (!var11.id_5624().equals(var6)) {
                    if (var8 && var7 != null) {
                        this.AnticheatDetectModule(var7, var8);
                    }

                    var6 = var11.id_5624();
                    RenderSystem.setShaderTexture(0, var6);
                    var7 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                    var8 = false;
                }

                var8 |= this.Cls_281(var7, var1, var2, var3, var10, var11, var5);
            }
        }

        if (var7 != null) {
            this.AnticheatDetectModule(var7, var8);
        }
    }

    private List id_11286() {
        try {
            int var3 = -1552917707;
            var3 = Integer.rotateLeft(var3 * 1247178165, 18) ^ -1920680515;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ 1559941380;
            if ((var4 ^ var3) != 1559941380) {
                int var10000 = (-7697871 ^ var3) - 825374604;
            }

            if ((625 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_11281.clear();

        for (Cls_315 var2 : this.id_2034) {
            if (var2 != null && var2.id_5726 > Float.intBitsToFloat(Integer.reverse(639062004) ^ 314451113)) {
                this.id_11281.add(var2);
            }
        }

        return this.id_11281;
    }

    private boolean ChestStealerModule(class_287 var1, class_4587 var2, class_4184 var3, class_243 var4, Cls_315 var5, float var6) {
        Cls_383 var7 = var5.id_3269.id_4066.id_11307();
        if (var7 == null) {
            return false;
        }

        float var8 = var5.id_5726 * this.Cls_158.id_0175();
        if (var8 <= 0.01F) {
            return false;
        }

        float var9 = 0.033F * var8 * this.id_10624.id_0175();
        float var10 = var7.id_6670() * var9;
        float var11 = var7.id_4432() * var9;
        float var12 = (float)Math.sqrt(var10 * var10 + var11 * var11) * this.id_7777.id_0175();
        float var13 = class_3532.method_15363(1.0F - var5.id_5731(), 0.0F, 1.0F);
        int var14 = this.id_11304(var5.id_5723, -1, 0.15F);
        var2.method_22903();
        class_243 var15 = var5.id_5733(var6).method_1020(var4);
        var2.method_22904(var15.field_1352, var15.field_1351, var15.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(-var3.method_19330()));
        var2.method_22907(class_7833.field_40714.rotationDegrees(var3.method_19329()));
        var2.method_22905(-0.1F, -0.1F, 0.1F);
        Matrix4f var16 = var2.method_23760().method_23761();
        float var17 = var12 / 1.75F;
        this.id_11305(var1, var16, -var17, -var17, var17, var17, this.id_11303(var14, 0.21568628F * var8));
        if (this.id_11274.id_0179()) {
            float var18 = var8;
            float var19 = var12 * (1.0F + 6.0F * var13 * var18);
            int var20 = this.id_11303(this.Cls_244(var14, var18 / 4.0F), 0.3529412F * var18);
            this.id_11305(var1, var16, -var19 / 2.0F, -var19 / 2.0F, var19 / 2.0F, var19 / 2.0F, var20);
        }

        var2.method_22909();
        return true;
    }

    private void id_6784(class_4587 var1, class_4184 var2, class_243 var3, List<Cls_315> var4, float var5) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, this.id_11282.id_5624());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        class_287 var6 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        boolean var7 = false;

        for (Cls_315 var9 : var4) {
            class_243 var10 = var9.id_5733(var5);

            for (id_5363 var12 : var9.id_4210) {
                class_243 var13 = var12.id_3146(var5);
                float var14 = this.id_11271((float)(var12.id_8788() * var9.id_5726)) * this.Cls_158.id_0175();
                int var15 = this.id_11303(this.id_11304(var9.id_5723, -1, var14), var14 / 1.33333F);
                this.id_11306(var6, var1, var10.method_1019(var13).method_1020(var3), var2, this.id_11230.id_0175(), var15);
                this.id_11306(var6, var1, var10.method_1020(var13).method_1020(var3), var2, this.id_11230.id_0175(), var15);
                var7 = true;
            }
        }

        this.AnticheatDetectModule(var6, var7);
    }

    private int id_11304(int var1, int var2, float var3) {
        int var9 = 1758121587;
        var9 = Integer.rotateLeft(var9 * -123263927, 17) ^ -788611448;
        int var10 = var9 ^ -1519219527;
        if ((var10 ^ var9) != -1519219527) {
            int var10000 = (-843562294 ^ var9) + 1518073304;
        }

        var3 = class_3532.method_15363(var3, 0.0F, 1.0F);
        float var4 = 1.0F - var3;
        int var5 = class_3532.method_15340(
            Math.round(
                (var1 >> (-1239835705 ^ -1239835689) & (671460615 ^ 671460856)) * var4 + (var2 >> 440502925 + -440502909 & 717676206 + -717675951) * var3
            ),
            0,
            Integer.rotateLeft(1447214290 ^ 1446853842, 17)
        );
        int var6 = id_11308(
            Math.round(
                (var1 >> id_1945(1158156250 ^ 1141379034, 11) & 1881584241 + -1881583986) * var4 + (var2 >> (-97382524 ^ -97382516) & (61538846 ^ 61539041)) * var3
            ),
            0,
            1806029845 - 1806029590
        );
        int var7 = class_3532.method_15340(
            Math.round((var1 & -1610037467 - -1610037722) * var4 + (var2 & 1674867740 - 1674867485) * var3), 0, -952303529 ^ -952303448
        );
        int var8 = id_4557(
            Math.round(
                (var1 >> -1302404106 + 1302404130 & id_11309(1591064109 ^ -1630161390, 2)) * var4
                    + (var2 >> -1230583738 - -1230583762 & 1874537005 - 1874536750) * var3
            ),
            0,
            Integer.reverse(6223698) ^ 1257208575
        );
        return var8 << (Integer.reverse(-488201986) ^ 2131060575) | var5 << (272316090 ^ 272316074) | var6 << -436787209 + 436787217 | var7;
    }

    private void id_6230(class_4587 var1, class_4588 var2, class_243 var3, class_243 var4, int var5) {
        class_4665 var6 = var1.method_23760();
        Matrix4f var7 = var6.method_23761();
        Vector3f var8 = this.id_8342(var3, var4);
        int var9 = var5 >> 16 & 0xFF;
        int var10 = var5 >> 8 & 0xFF;
        int var11 = var5 & 0xFF;
        int var12 = var5 >> 24 & 0xFF;
        var2.method_22918(var7, (float)var3.field_1352, (float)var3.field_1351, (float)var3.field_1350)
            .method_1336(var9, var10, var11, var12)
            .method_60831(var6, var8.x(), var8.y(), var8.z());
        var2.method_22918(var7, (float)var4.field_1352, (float)var4.field_1351, (float)var4.field_1350)
            .method_1336(var9, var10, var11, var12)
            .method_60831(var6, var8.x(), var8.y(), var8.z());
    }

    private int Cls_244(int var1, float var2) {
        int var6 = -2066236937;
        var6 = Integer.rotateLeft(var6 * -441496749, 13) ^ 1039878147;
        var6 = System.identityHashCode(this) ^ var6;
        var6 = Float.floatToIntBits(var2) ^ var6;
        int var7 = var6 ^ 1342332100;
        if ((var7 ^ var6) != 1342332100) {
            int var10000 = (-724179661 ^ var6) + -1897970491;
        }

        var2 = id_11310(var2, 0.0F, 1.0F);
        int var3 = class_3532.method_15340(
            Math.round((var1 >> (Integer.reverse(295880419) ^ -949795432) & -229718924 - -229719179) * var2), 0, -593164031 - -593164286
        );
        int var4 = class_3532.method_15340(
            Math.round((var1 >> (332272709 ^ 332272717) & Integer.rotateLeft(-902046873 ^ -902028441, 21)) * var2), 0, -1256292247 ^ -1256292202
        );
        int var5 = class_3532.method_15340(
            Math.round((var1 & Integer.rotateLeft(-1576026375 ^ -1576058375, 24)) * var2), 0, Integer.reverse(1738036319) ^ -97904359
        );
        int var12 = var1 & (Integer.reverse(755723356) ^ -986263372) | var3 << -270553948 - -270553964 | var4 << -1306502739 + 1306502747 | var5;
        if (Cls_834.id_0661() == 0) {
            var12 ^= 47640;
        }

        return var12;
    }

    private void id_8565() {
        RenderSystem.depthMask(true);
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.lineWidth(1.0F);
    }

    private boolean id_11299(class_1657 var1) {
        try {
            int var3 = -1287164245;
            var3 = Integer.rotateLeft(var3 * -1563940741, 4) ^ 1095936420;
            var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 22);
            var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 22);
            int var4 = var3 ^ -1826050573;
            if ((var4 ^ var3) != -1826050573) {
                int var10000 = (544195416 ^ var3) + -226156224;
            }

            if ((309 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (var1 == null || !var1.method_5805() || var1.method_5767()) {
            return false;
        } else if (var1 == mc.field_1724) {
            return this.Cls_500.id_0179() && (id_11311(this.id_6149) || mc.field_1690.method_31044() != class_5498.field_26664);
        } else if (mc.field_1724 != null && !(id_0263(mc.field_1724, var1) > id_5236(this.id_3954))) {
            boolean var2 = id_10189(id_11312().getFriendManager(), var1.method_5477().getString());
            return var2 && id_11313(this.id_8287) || !var2 && this.id_9159.id_0179();
        } else {
            return false;
        }
    }

    private boolean id_11298() {
        try {
            int var1 = -769428408;
            var1 = Integer.rotateLeft(var1 * -277733887, 19) ^ -550251402;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
            int var2 = var1 ^ -787462668;
            if ((var2 ^ var1) != -787462668) {
                int var10000 = (53686716 ^ var1) + -332147333;
            }

            if ((799 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return id_11314(this.Cls_500) || this.id_9159.id_0179() || id_11315(this.id_8287);
    }

    private Cls_383 id_6021() {
        Cls_383 var1 = null;
        int var4 = 0;
        int var2 = -272295129;
        var2 = Integer.rotateLeft(var2 * -250902135, 7) ^ -602960711;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 20);
        int var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077);

        while (true) {
            var4 = Integer.reverse(var3) ^ var2 ^ -188941077;
            if (var4 == -629205018) {
                int var10000 = (Integer.rotateRight(1733955542 ^ var2, 15) - -2008708571) * 1733955543;
                var3 = Integer.reverse(var2 ^ 1623252455 ^ -188941077) + -1544572235 - -1544572235;
                var10000 = Integer.rotateLeft(1201793281 ^ var2, 11) + -1325869478;
                var10000 = (int)(-8857657718415758513L ^ var2 ^ 8289019262634862583L);
                var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077) + -1568040566 - -1568040566;
                var4 -= 4;
            } else if (var4 != 1858418623) {
                int var33 = Integer.rotateLeft(-1127216699 ^ var2, 10) - -510734826;
                var33 = (int)(9107026080758557519L ^ var2 ^ -5584319389479907052L);
                if (var4 != 353343265) {
                    switch (var4) {
                        case -1445577479:
                            var33 = Integer.rotateRight(293329194 ^ var2, 5) + 576514897;
                            var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077) + 1265208733 - 1265208733;
                            break;
                        case -1369229394:
                            var33 = (Integer.rotateLeft(742298000 ^ var2, 8) + 1609645995) * 742298001;
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 965785114 ^ -188941077)));
                            var33 = (Integer.rotateRight(595839419 ^ var2, 7) + 1364397280) * 595839419;
                            var33 = (int)(-7539750895436562281L ^ var2 ^ 2626937341142926187L);
                            var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077) ^ -1983054161 ^ -1983054161;
                            var4 -= 4;
                            break;
                        case -1352215643:
                            return var1;
                        case -391680249:
                            var33 = (Integer.rotateRight(218800439 ^ var2, 4) - -1733876508) * 218800439;
                            var3 = (int)(Integer.reverse(var2 ^ -1842708367 ^ -188941077) ^ 3877345501028142877L ^ 3877345501028142877L);
                            var33 = Integer.rotateRight(1402984390 ^ var2, 13) - 616087605;
                            var33 = (int)(8451060841303719732L ^ var2 ^ -7246654031449340095L);
                            var3 = (int)(Integer.reverse(var2 ^ 1028544061 ^ -188941077) ^ 2232816972294832192L ^ 2232816972294832192L);
                            var4--;
                            break;
                        case -4937868:
                            var33 = (Integer.rotateRight(-1778533158 ^ var2, 5) + 773291425) * -1778533157;
                            var3 = (int)(Integer.reverse(var2 ^ 857690295 ^ -188941077) ^ 8950088681997578087L ^ 8950088681997578087L);
                            var33 = Integer.rotateLeft(1159044128 ^ var2, 11) + 1643874075;
                            var3 = Integer.reverse(var2 ^ 650937251 ^ -188941077) + 1691469844 - 1691469844;
                            var33 = (Integer.rotateRight(821702426 ^ var2, 9) + -223784095) * 821702427;
                            var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077);
                            var4++;
                            break;
                        case 330409366:
                            var33 = Integer.rotateRight(2010739523 ^ var2, 17) + -2018339752;
                            var3 = (int)(Integer.reverse(var2 ^ 1028544061 ^ -188941077) ^ -5711349096911406507L ^ -5711349096911406507L);
                            var4 -= 4;
                            break;
                        case 411803206:
                            var33 = Integer.rotateLeft(-622030807 ^ var2, 14) + -2029841358;
                            var33 = (int)(1755909161009605455L ^ var2 ^ -9126400496406782611L);
                            var1 = (Cls_383)this.id_0159.get(id_11021(this.id_0089, this.id_0159.size()));

                            try {
                                if ((5017194530961260449L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(var2 ^ -1352215643 ^ -188941077);
                            } catch (ArithmeticException var6) {
                                var3 = Integer.reverse(var2 ^ -1352215643 ^ -188941077) + 2094444195 - 2094444195;
                            }

                            var4 += 4;
                            break;
                        case 752730498:
                            var33 = (Integer.rotateLeft(-956915207 ^ var2, 11) + 473644130) * -956915207;
                            var33 = (int)(307388009724308303L ^ var2 ^ -2091777878454065831L);
                            var3 = Integer.reverse(var2 ^ -52593993 ^ -188941077) + -1886052398 - -1886052398;
                            var33 = (Integer.rotateLeft(48854964 ^ var2, 3) - 1587748359) * 48854965;
                            var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077) + 1407255327 - 1407255327;
                            break;
                        case 778004848:
                            var33 = (Integer.rotateLeft(-256103627 ^ var2, 17) - 723966630) * -256103627;
                            var33 = (int)(3606966621644843855L ^ var2 ^ -621352600117589556L);
                            var3 = Integer.reverse(var2 ^ -1121486412 ^ -188941077) ^ -1968455766 ^ -1968455766;
                            var33 = Integer.rotateRight(2045848838 ^ var2, 18) - -929950987;
                            var3 = Integer.reverse(var2 ^ 1926687814 ^ -188941077) + 1368700832 - 1368700832;
                            var33 = (Integer.rotateRight(683043223 ^ var2, 8) - -227252092) * 683043223;
                            var3 = (int)(Integer.reverse(var2 ^ 1028544061 ^ -188941077) ^ -3268790774950901742L ^ -3268790774950901742L);
                            var4 += 3;
                            break;
                        case 1028544061:
                            var33 = Integer.rotateRight(-34208594 ^ var2, 18) - -987221939;
                            if (this.id_0159.isEmpty()) {
                                var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 2143697618 ^ -188941077)));
                                var33 = (Integer.rotateLeft(-975550608 ^ var2, 11) + -104053301) * -975550607;
                                var3 = Integer.reverse(var2 ^ 1989386760 ^ -188941077) + -767438857 - -767438857;
                            } else {
                                var3 = (int)(Integer.reverse(var2 ^ 411803206 ^ -188941077) ^ -7873501884359615732L ^ -7873501884359615732L);
                                var33 = Integer.rotateLeft(-1145225056 ^ var2, 10) + -1068993893;
                            }
                            break;
                        case 1989386760:
                            var33 = Integer.rotateLeft(98342596 ^ var2, 3) - -1173102345;
                            var1 = null;
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1352215643 ^ -188941077)));
                            var4--;
                            break;
                        case 2138609249:
                            var33 = (Integer.rotateRight(220910035 ^ var2, 4) + -1668479032) * 220910035;
                            var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077) ^ 772694925 ^ 772694925;
                            var4 += 4;
                            break;
                        default:
                            var33 = (Integer.rotateRight(-2055028742 ^ var2, 3) + 791862913) * -2055028741;
                            var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077) + 547802926 - 547802926;
                    }
                } else {
                    var33 = Integer.rotateLeft(-1993048511 ^ var2, 4) + -1581717222;
                    var33 = (int)(5442266431386610511L ^ var2 ^ 6739780990819449564L);
                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1007565908 ^ -188941077)));
                    var33 = Integer.rotateLeft(522926440 ^ var2, 6) + -895905069;

                    try {
                        var4 -= 5;
                        if ((-3560758875574296047L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077);
                    } catch (UnsupportedOperationException var5) {
                        var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077);
                    }

                    var4 += 2;
                }
            } else {
                int var64 = (Integer.rotateRight(-1063316706 ^ var2, 11) - 1470164957) * -1063316705;
                var3 = Integer.reverse(var2 ^ 1028544061 ^ -188941077) + -1124336264 - -1124336264;
                var64 = Integer.rotateLeft(1677229740 ^ var2, 15) - 527758863;
                var4 += 2;
            }
        }
    }

    private List id_6919() {
        List var1 = null;
        int var4 = 0;
        int var2 = -878375685;
        var2 = Integer.rotateLeft(var2 * -1479766417, 20) ^ -1511234179;
        int var3 = Integer.reverse(Integer.reverse(1218605070 + var2));

        while (true) {
            var4 = var3 - var2;
            if (var4 == -92485107) {
                int var10000 = Integer.rotateLeft(1393811781 ^ var2, 13) - 331736726;
                var10000 = (int)(-7952988089476650161L ^ var2 ^ 7169874755233287827L);
                var3 = Integer.reverse(Integer.reverse(41008070 + var2));
                var10000 = (Integer.rotateRight(288461751 ^ var2, 5) - 425624164) * 288461751;

                try {
                    var4 += 5;
                    if ((5355085734631643169L ^ var2 | 1L) == 0L) {
                        throw new UnsupportedOperationException();
                    }

                    var3 = 1218605070 + var2;
                } catch (UnsupportedOperationException var7) {
                    var3 = 1218605070 + var2;
                }

                var4 -= 3;
            } else if (var4 != -654559335) {
                int var46 = Integer.rotateRight(-791929014 ^ var2, 13) + 1293248817;
                if (var4 != 1218605070) {
                    switch (var4) {
                        case -2140207125:
                            var46 = Integer.rotateLeft(-912191988 ^ var2, 12) - 1860063919;
                            var1 = (List)this.id_11280.get(id_8721(this.id_0089, this.id_11280.size()));

                            try {
                                var4 -= 2;
                                if ((-8848314459032635387L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = 877979702 + var2;
                            } catch (UnsupportedOperationException var12) {
                                var3 = 877979702 + var2;
                            }
                            break;
                        case -1803636749:
                            var46 = Integer.rotateLeft(1482837956 ^ var2, 14) - -1203419145;
                            var46 = (int)(2556780427029408589L ^ var2 ^ -436339852980655322L);
                            var3 = Integer.reverse(Integer.reverse(-307737024 + var2));
                            var46 = (int)(-4105547661515361905L ^ var2 ^ -6251531392359324707L);
                            var3 = Integer.reverse(Integer.reverse(1218605070 + var2));
                            var4--;
                            break;
                        case -1715430404:
                            var46 = Integer.rotateRight(-467961429 ^ var2, 15) + -1548657936;
                            var46 = (int)(-3091654640534568783L ^ var2 ^ -8824555201491630111L);
                            var3 = -638969714 + var2 ^ -1372583776 ^ -1372583776;
                            var46 = (int)(-462628876222853034L ^ var2 ^ 3425338809968647929L);
                            var3 = Integer.reverse(Integer.reverse(1218605070 + var2));
                            var4 -= 3;
                            break;
                        case -1645105903:
                            var46 = Integer.rotateLeft(1508473641 ^ var2, 14) + -408712910;
                            var46 = (int)(-7251968492405724337L ^ var2 ^ 6293924627709729638L);
                            var3 = Integer.reverse(Integer.reverse(-295827107 + var2));
                            var46 = Integer.rotateLeft(-976561527 ^ var2, 11) + -135391790;
                            var46 = (int)(538308472581974863L ^ var2 ^ 1448051428659143457L);
                            var3 = -518666176 + var2 ^ -2042005860 ^ -2042005860;
                            var46 = Integer.rotateRight(-1704012094 ^ var2, 6) + -1211522887;
                            var3 = 1218605070 + var2;
                            var4 += 3;
                            break;
                        case -1583435887:
                            var46 = Integer.rotateLeft(-2047143071 ^ var2, 3) + 1036318714;
                            var46 = (int)(5136845053495667535L ^ var2 ^ -8662529734787652798L);
                            var3 = Integer.reverse(Integer.reverse(1245154158 + var2));
                            var46 = Integer.rotateRight(-1856934810 ^ var2, 5) - -1657159787;

                            try {
                                var4 -= 3;
                                var3 = 1218605070 + var2 ^ -1996054293 ^ -1996054293;
                            } catch (IllegalStateException var8) {
                                var3 = 1218605070 + var2 + 626983799 - 626983799;
                            }

                            var4 -= 5;
                            break;
                        case -866740184:
                            var46 = (Integer.rotateRight(1877705267 ^ var2, 16) + -1847434392) * 1877705267;
                            var3 = (int)(-1214029690 + var2 ^ 3019839300710746904L ^ 3019839300710746904L);
                            var46 = Integer.rotateLeft(-1875005851 ^ var2, 5) - 2077605238;
                            var46 = (int)(5948974011405101903L ^ var2 ^ -161985438125848369L);

                            try {
                                var4 += 3;
                                var3 = 1218605070 + var2 + -165899039 - -165899039;
                            } catch (IllegalStateException var5) {
                                var3 = Integer.reverse(Integer.reverse(1218605070 + var2));
                            }

                            var4 += 2;
                            break;
                        case -118176327:
                            var46 = (Integer.rotateRight(-1333047209 ^ var2, 9) - 1698453956) * -1333047209;
                            var46 = (int)(-7360326103110745809L ^ var2 ^ 4737539052695756388L);
                            var3 = Integer.reverse(Integer.reverse(-1132540578 + var2));
                            var46 = (int)(6169133732690387648L ^ var2 ^ -6227557494153607445L);
                            var3 = 1218605070 + var2;
                            var4 += 2;
                            break;
                        case 20870926:
                            var46 = (Integer.rotateRight(1439053942 ^ var2, 13) - 1734243717) * 1439053943;
                            var3 = Integer.reverse(Integer.reverse(684006623 + var2));
                            var46 = Integer.rotateLeft(1818460648 ^ var2, 16) + 610949715;

                            try {
                                var4 += 4;
                                var3 = 1218605070 + var2 ^ 902160613 ^ 902160613;
                            } catch (IllegalArgumentException var6) {
                                var3 = 1218605070 + var2 ^ -1137228937 ^ -1137228937;
                            }

                            var4 -= 3;
                            break;
                        case 877979702:
                            return var1;
                        case 1045943611:
                            var46 = (Integer.rotateLeft(-1068585328 ^ var2, 11) + 1306837675) * -1068585327;
                            var3 = -458920324 + var2 + 1286380148 - 1286380148;
                            var46 = (Integer.rotateRight(-18895562 ^ var2, 18) - -512517947) * -18895561;

                            try {
                                var3 = Integer.reverse(Integer.reverse(1218605070 + var2));
                            } catch (UnsupportedOperationException var9) {
                                var3 = 1218605070 + var2;
                            }

                            var4 -= 4;
                            break;
                        case 1554122206:
                            var46 = (Integer.rotateRight(-1661129605 ^ var2, 6) + 117834272) * -1661129605;
                            var1 = List.of();

                            try {
                                var4 -= 5;
                                if ((-9029539689995707639L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = 877979702 + var2 + 165589427 - 165589427;
                            } catch (ArithmeticException var10) {
                                var3 = 877979702 + var2 + -1720545234 - -1720545234;
                            }

                            var4 -= 2;
                            break;
                        case 1926347548:
                            var46 = (Integer.rotateRight(481310523 ^ var2, 6) + 2108968800) * 481310523;
                            var3 = (int)(1097036263 + var2 ^ -1125537274872153123L ^ -1125537274872153123L);
                            var46 = Integer.rotateRight(-1359326874 ^ var2, 8) - 883784341;
                            var46 = (int)(-1325694517628549056L ^ var2 ^ -6716955491925854491L);
                            var3 = 797856822 + var2;
                            var46 = (int)(-3415517159153310796L ^ var2 ^ -5257367181375697694L);
                            var3 = (int)(1218605070 + var2 ^ -7234296678843262364L ^ -7234296678843262364L);
                            var4 -= 3;
                            break;
                        default:
                            var46 = Integer.rotateRight(-239378993 ^ var2, 17) - 1242430284;
                            var3 = 1218605070 + var2 + -1702137604 - -1702137604;
                    }
                } else {
                    var46 = (Integer.rotateRight(684324022 ^ var2, 8) - -187547323) * 684324023;
                    if (this.id_11280.isEmpty()) {
                        try {
                            var4 += 2;
                            if ((3076929447278211477L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = 1554122206 + var2 + 424066552 - 424066552;
                        } catch (UnsupportedOperationException var11) {
                            var3 = 1554122206 + var2;
                        }
                    } else {
                        var46 = (int)(4949635969036613030L ^ var2 ^ -5039027245399989072L);
                        var3 = (int)(-2140207125 + var2 ^ -2755411911102250800L ^ -2755411911102250800L);
                        var4 += 5;
                    }
                }
            } else {
                int var80 = (Integer.rotateLeft(-1491397955 ^ var2, 7) - 1084548126) * -1491397955;
                var80 = (int)(7325593527504923471L ^ var2 ^ -8903472314851957118L);
                var3 = (int)(868372071 + var2 ^ 6906127131842424633L ^ 6906127131842424633L);
                var80 = Integer.rotateRight(-254112666 ^ var2, 17) - 785686421;
                var80 = (int)(-146360633516009211L ^ var2 ^ -649027517781617119L);
                var3 = -2139855635 + var2 + -1132556057 - -1132556057;
                var80 = (int)(-883693365199244149L ^ var2 ^ 455203758439156393L);
                var3 = (int)(1218605070 + var2 ^ -8476028384389502262L ^ -8476028384389502262L);
                var4 -= 2;
            }
        }
    }

    private boolean id_2636() {
        int var3 = 1497024118;
        var3 = Integer.rotateLeft(var3 * 1956918521, 16) ^ -443931380;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 1915424731;
        if ((var4 ^ var3) != 1915424731) {
            int var10000 = (722586029 ^ var3) + 1830762814;
        }

        String var1 = this.id_9002.id_0343().getName();
        byte var2 = -1;
        switch (var1.hashCode()) {
            case -1808614770:
                if (var1.equals("Static")) {
                    var2 = 1;
                }
                break;
            case -730559037:
                if (id_4528(var1, "Animated")) {
                    var2 = 0;
                }
        }

        switch (var2) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return this.id_0089.nextInt(-1964981920 - -1964982020) > Integer.rotateLeft(29390894 ^ 1103132719, 5);
        }
    }

    private static float id_5236(Cls_366 var0) {
        int var1 = 649001787;
        var1 = Integer.rotateLeft(var1 * 356882109, 24) ^ 1187936497;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ 797116431;
        if ((var2 ^ var1) != 797116431) {
            int var10000 = (154006324 ^ var1) + 1160641287;
        }

        return var0.id_0175();
    }

    public static DashTrailModule id_11316() {
        int var0 = 1846044018;
        var0 = Integer.rotateLeft(var0 * -1017926507, 10) ^ -956304509;
        int var1 = var0 ^ 187551537;
        if ((var1 ^ var0) != 187551537) {
            int var10000 = (1696967235 ^ var0) + -206342462;
        }

        return id_11271;
    }

    private static int id_11294(Cls_349 var0) {
        int var1 = -310574256;
        var1 = Integer.rotateLeft(var1 * -1270674825, 18) ^ -696582714;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ 2127871659;
        if ((var2 ^ var1) != 2127871659) {
            int var10000 = (-1817592325 ^ var1) - -1232669620;
        }

        return var0.Cls_623();
    }

    private static boolean id_11313(Cls_214 var0) {
        int var1 = 1962716509;
        var1 = Integer.rotateLeft(var1 * -1148448373, 5) ^ 2051172289;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1005195335;
        if ((var2 ^ var1) != 1005195335) {
            int var10000 = (1326890266 ^ var1) - 1729174000;
        }

        return var0.id_0179();
    }

    private static int id_8721(Random var0, int var1) {
        int var2 = Cls_409.id_7017(-96322342);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 2);
        int var3 = var2 ^ 900548968;
        if ((var3 ^ var2) != 900548968) {
            int var10000 = (Integer.rotateRight(-806390350 ^ var2, 12) + 844947401) * -806390349;
        }

        return var0.nextInt(var1);
    }

    private static float id_11295(int var0) {
        int var1 = 1380818172;
        var1 = Integer.rotateLeft(var1 * -1623279145, 21) ^ -50212802;
        int var2 = var1 ^ 1781466336;
        if ((var2 ^ var1) != 1781466336) {
            int var10000 = (945985564 ^ var1) - -1288950683;
        }

        return Float.intBitsToFloat(var0);
    }

    private static int id_11293(Color var0) {
        int var1 = 1790693694;
        var1 = Integer.rotateLeft(var1 * 1754240013, 19) ^ -34250303;
        int var2 = var1 ^ -1414086128;
        if ((var2 ^ var1) != -1414086128) {
            int var10000 = (-1056107730 ^ var1) - -1087072981;
        }

        return var0.getRGB();
    }

    private static int id_11308(int var0, int var1, int var2) {
        int var3 = -1963373308;
        var3 = Integer.rotateLeft(var3 * -1962883859, 6) ^ 813229255;
        var3 = Integer.rotateRight(var1 ^ var3, 6);
        var3 = var2 ^ var3;
        int var4 = var3 ^ -91299477;
        if ((var4 ^ var3) != -91299477) {
            int var10000 = (1886891119 ^ var3) + -1652594853;
        }

        return class_3532.method_15340(var0, var1, var2);
    }

    private double id_11317(double var1, double var3) {
        int var5 = -618396094;
        var5 = Integer.rotateLeft(var5 * -1427506835, 14) ^ 1501895211;
        var5 = Integer.rotateRight((int)Double.doubleToLongBits(var1) ^ var5, 27);
        var5 = (int)Double.doubleToLongBits(var3) ^ var5;
        int var6 = var5 ^ 1629583025;
        if ((var6 ^ var5) != 1629583025) {
            int var10000 = (-1174048525 ^ var5) + 1000245978;
        }

        return var1 + this.id_0089.nextDouble() * (var3 - var1);
    }

    public float id_5751(float var1, float var2) {
        int var3 = Cls_409.id_7017(-1007529697);
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 15);
        int var4 = var3 ^ 103205853;
        if ((var4 ^ var3) != 103205853) {
            int var10000 = Integer.rotateRight(-975922494 ^ var3, 11) + -115581767;
        }

        return Math.abs(class_3532.method_15393(var1 - var2));
    }

    private static boolean id_11311(Cls_214 var0) {
        int var1 = 316578546;
        var1 = Integer.rotateLeft(var1 * -1193708915, 27) ^ 259584643;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -976701339;
        if ((var2 ^ var1) != -976701339) {
            int var10000 = (-686415209 ^ var1) + 1135204042;
        }

        return var0.id_0179();
    }

    private static int id_11292(String var0) {
        int var1 = Cls_409.id_7017(-392960826);
        int var2 = var1 ^ -965713392;
        if ((var2 ^ var1) != -965713392) {
            int var10000 = (Integer.rotateRight(786663126 ^ var1, 8) - -1310002395) * 786663127;
        }

        return var0.hashCode();
    }

    private static int Cls_434(Color var0) {
        int var1 = -204709914;
        var1 = Integer.rotateLeft(var1 * -1439305659, 17) ^ 1709464234;
        int var2 = var1 ^ -983157356;
        if ((var2 ^ var1) != -983157356) {
            int var10000 = (917138034 ^ var1) + -1762031151;
        }

        return var0.getRGB();
    }

    private static boolean id_11314(Cls_214 var0) {
        int var1 = -911646066;
        var1 = Integer.rotateLeft(var1 * 1614499493, 7) ^ 1449791715;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ -48806850;
        if ((var2 ^ var1) != -48806850) {
            int var10000 = (884876976 ^ var1) - 115635553;
        }

        return var0.id_0179();
    }

    private static int id_3859(int var0, int var1, int var2) {
        int var3 = -1996650964;
        var3 = Integer.rotateLeft(var3 * 1207654187, 23) ^ 1128684520;
        var3 = var0 ^ var3;
        var3 = Integer.rotateLeft(var2 ^ var3, 9);
        int var4 = var3 ^ -1387902923;
        if ((var4 ^ var3) != -1387902923) {
            int var10000 = (633064985 ^ var3) + 1208390833;
        }

        return class_3532.method_15340(var0, var1, var2);
    }

    private static Color id_1878(int var0) {
        int var1 = -678331133;
        var1 = Integer.rotateLeft(var1 * 855259155, 20) ^ -193691867;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -362073942;
        if ((var2 ^ var1) != -362073942) {
            int var10000 = (1039814057 ^ var1) - -916198794;
        }

        return Cls_217.id_1860(var0);
    }

    private static int id_11309(int var0, int var1) {
        int var2 = 332455896;
        var2 = Integer.rotateLeft(var2 * -1231871391, 24) ^ 325614564;
        int var3 = var2 ^ -1534560145;
        if ((var3 ^ var2) != -1534560145) {
            int var10000 = (-1218926665 ^ var2) - 500495083;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_4528(String var0, Object var1) {
        int var2 = -141648529;
        var2 = Integer.rotateLeft(var2 * -91573489, 11) ^ 1018731945;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 3);
        int var3 = var2 ^ 1862012027;
        if ((var3 ^ var2) != 1862012027) {
            int var10000 = (-1720545004 ^ var2) + 496106306;
        }

        return var0.equals(var1);
    }

    private static class_2960 id_11297(String var0, String var1) {
        int var2 = 145111180;
        var2 = Integer.rotateLeft(var2 * -1953590091, 25) ^ 122267743;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 593152081;
        if ((var3 ^ var2) != 593152081) {
            int var10000 = (737997021 ^ var2) + -1170045042;
        }

        return class_2960.method_60655(var0, var1);
    }

    private static float id_0263(class_746 var0, class_1297 var1) {
        int var2 = -2142974538;
        var2 = Integer.rotateLeft(var2 * 38238911, 16) ^ 2051711796;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1244915194;
        if ((var3 ^ var2) != -1244915194) {
            int var10000 = (898160560 ^ var2) - 37977660;
        }

        return var0.method_5739(var1);
    }

    private static Moondlc id_11312() {
        int var0 = 1815938565;
        var0 = Integer.rotateLeft(var0 * -1152308879, 18) ^ -624994416;
        int var1 = var0 ^ 140474148;
        if ((var1 ^ var0) != 140474148) {
            int var10000 = (1684173089 ^ var0) - 1347305567;
        }

        return Moondlc.getInstance();
    }

    private static Cls_743 id_11291(Cls_575 var0) {
        int var1 = -1044507460;
        var1 = Integer.rotateLeft(var1 * 805476211, 14) ^ 2067033126;
        int var2 = var1 ^ 1512151170;
        if ((var2 ^ var1) != 1512151170) {
            int var10000 = (-1684042690 ^ var1) + 1991699564;
        }

        return var0.id_0343();
    }

    private static String Cls_327(String var0, int var1, int var2, int var3) {
        int var4 = -450217769;
        var4 = Integer.rotateLeft(var4 * 1878719681, 17) ^ -811621115;
        var4 = Integer.rotateLeft(var2 ^ var4, 28);
        var4 = Integer.rotateLeft(var3 ^ var4, 22);
        int var5 = var4 ^ -2005027020;
        if ((var5 ^ var4) != -2005027020) {
            int var10000 = (1834455011 ^ var4) + -1728737733;
        }

        return id_1434(var0, var1, var2, var3);
    }

    private static float id_11310(float var0, float var1, float var2) {
        int var3 = -698149119;
        var3 = Integer.rotateLeft(var3 * -393112009, 11) ^ 365524484;
        int var4 = var3 ^ 95164972;
        if ((var4 ^ var3) != 95164972) {
            int var10000 = (-741405395 ^ var3) - 1277339960;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static int id_1945(int var0, int var1) {
        int var2 = 565317893;
        var2 = Integer.rotateLeft(var2 * -1260784455, 15) ^ 137605130;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1280881344;
        if ((var3 ^ var2) != -1280881344) {
            int var10000 = (-1844093883 ^ var2) + 887215862;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_11315(Cls_214 var0) {
        int var1 = 248030436;
        var1 = Integer.rotateLeft(var1 * -148674649, 10) ^ -1506542544;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ -1975922610;
        if ((var2 ^ var1) != -1975922610) {
            int var10000 = (-2064550742 ^ var1) - -866887863;
        }

        return var0.id_0179();
    }

    public float id_5749(double var1, double var3) {
        int var6 = Cls_409.id_7017(-376293052);
        var6 = System.identityHashCode(this) ^ var6;
        var6 = Integer.rotateLeft((int)Double.doubleToLongBits(var1) ^ var6, 10);
        int var7 = var6 ^ -466483899;
        if ((var7 ^ var6) != -466483899) {
            int var10000 = Integer.rotateLeft(228604929 ^ var6, 4) + -1429937318;
            var10000 = (int)(-3525594771213718705L ^ var6 ^ -2807850219206069260L);
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        float var5 = (float)Math.toDegrees(Math.atan2(var3, var1) - Double.longBitsToDouble(-2537882732932757574L ^ -7164909137590876230L));
        return var5 < 0.0F ? var5 + Float.intBitsToFloat(Integer.rotateLeft(-538130666 ^ 1810679637, 24)) : var5;
    }

    private static String[] id_8343(String var0) {
        int var5 = Cls_409.id_7017(-1896492115);
        int var6 = var5 ^ -399724261;
        if ((var6 ^ var5) != -399724261) {
            int var10000 = (Integer.rotateRight(1725522614 ^ var5, 15) - 2024837957) * 1725522615;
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
}
