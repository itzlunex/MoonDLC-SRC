package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5498;
import net.minecraft.class_591;
import net.minecraft.class_742;
import net.minecraft.class_4597.class_4598;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Position Render", category = ModuleCategory.Cls_213, desc = "Periodically renders static player models at their past positions")
public class PositionRenderModule extends ModuleBase {
    private static PositionRenderModule id_9291;
    private static final String id_5219 = "Texture";
    private static final String id_4850 = "Classic";
    private static final String id_10058 = "Detailed";
    private static final String id_3723 = "Mirror";
    private static final String id_10059 = "Liquid";
    private static final String Cls_263 = "Glass";
    private static final String id_10060 = "Smoke";
    private static final String id_1157 = "Solid";
    private static ThreadLocal id_10061;
    public final Cls_575 id_2380 = new Cls_575(this, "Style");
    public final Cls_743 id_9402 = new Cls_743(this.id_2380, "Texture");
    public final Cls_743 id_4950 = new Cls_743(this.id_2380, "Classic");
    public final Cls_743 id_1152 = new Cls_743(this.id_2380, "Detailed");
    public final Cls_743 id_2317 = new Cls_743(this.id_2380, "Mirror");
    public final Cls_743 id_2787 = new Cls_743(this.id_2380, "Liquid");
    public final Cls_743 HitColorModule = new Cls_743(this.id_2380, "Glass");
    public final Cls_743 id_10062 = new Cls_743(this.id_2380, "Smoke");
    public final Cls_743 id_10063 = new Cls_743(this.id_2380, "Solid");
    public final Cls_214 id_8524 = new Cls_214(this, "Self").id_0305(true);
    public final Cls_214 id_2977 = new Cls_214(this, "Friends").id_0305(false);
    public final Cls_214 id_1835 = new Cls_214(this, "Others").id_0305(false);
    public final Cls_214 Cls_017 = new Cls_214(this, "Self F".concat("irst Person"), this::id_10064).id_0305(false);
    public final Cls_575 id_8613 = new Cls_575(this, "Color Mode");
    public final Cls_743 id_10065 = new Cls_743(this.id_8613, "Target");
    public final Cls_743 id_10066 = new Cls_743(this.id_8613, "Theme");
    public final Cls_743 id_10067 = new Cls_743(this.id_8613, "Custom");
    public final Cls_208 id_10068 = new Cls_208(this, "Custom C".concat("olor"), this::id_2909)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(37756541 ^ 1083973245),
                Float.intBitsToFloat(-909630011 ^ -1963907643),
                Float.intBitsToFloat(477459493 + 654937051),
                Float.intBitsToFloat(Integer.rotateLeft(799192913 ^ 799158773, 15))
            )
        );
    public final Cls_208 id_10069 = new Cls_208(this, "Self Color", this::id_5824)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-625485588 + 1750017812),
                Float.intBitsToFloat(Integer.reverse(1894481094) ^ 536925966),
                Float.intBitsToFloat(-176099832 - -1308496376),
                Float.intBitsToFloat(Integer.rotateLeft(48186145 ^ -1394654464, 25))
            )
        );
    public final Cls_208 id_10070 = new Cls_208(this, "Frie".concat("nd Color"), this::id_10071)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(1701684111 ^ 1701181135, 11)),
                Float.intBitsToFloat(Integer.reverse(-1791952520) ^ 1576275113),
                Float.intBitsToFloat(-935643939 - -2058668835),
                Float.intBitsToFloat(24205080 ^ 1110267672)
            )
        );
    public final Cls_208 id_7864 = new Cls_208(this, "Other Color", this::id_1649)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-796510977 ^ -1812384513),
                Float.intBitsToFloat(-1177657843 ^ -76521971),
                Float.intBitsToFloat(1519765929 + -398051753),
                Float.intBitsToFloat(-1300818867 + -1864045645)
            )
        );
    public final Cls_366 id_9728 = new Cls_366(this, "Interval (ms)")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1980452163) ^ -16437359))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1582442037) ^ -1777863291))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1689759191 ^ 1693836759, 8)))
        .id_0157(Float.intBitsToFloat(-647844242 ^ -1701269906));
    public final Cls_366 id_6241 = new Cls_366(this, "Durati".concat("on (s)"))
        .id_0154(Float.intBitsToFloat(Integer.reverse(1341766829) ^ -1975672846))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-22473176) ^ 1430820223))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-491841522 ^ -773821635, 10)))
        .id_0157(2.0F);
    public final Cls_366 id_10072 = new Cls_366(this, "Alpha")
        .id_0154(Float.intBitsToFloat(294143753 ^ 1353205513))
        .id_0155(Float.intBitsToFloat(Integer.reverse(67838433) ^ -990130144))
        .id_0156(Float.intBitsToFloat(-474263487 ^ -1558491071))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-283196449 ^ -137968675, 29)));
    public final Cls_366 id_7795 = new Cls_366(this, "Scale")
        .id_0154(Float.intBitsToFloat(1349462849 + -292498241))
        .id_0155(Float.intBitsToFloat(Integer.reverse(47951323) ^ -462038208))
        .id_0156(Float.intBitsToFloat(-1639272094 ^ -1559855697))
        .id_0157(1.0F);
    public final Cls_366 AmbienceModule = new Cls_366(this, "Fade Time".concat(" (ms)"))
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-690490704) ^ 1236659051))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-770305948 ^ -166326203, 25)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1745494960 ^ -1745497047, 19)));
    public final Cls_366 id_10073 = new Cls_366(this, "Max Distance")
        .id_0154(Float.intBitsToFloat(1437487395 - 338579747))
        .id_0155(Float.intBitsToFloat(2075699394 - 949528770))
        .id_0156(Float.intBitsToFloat(-1765248406 + -1447588458))
        .id_0157(Float.intBitsToFloat(-503865526 ^ -1553490102));
    public final Cls_366 id_4443 = new Cls_366(this, "Max Ghosts")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-1216890453 ^ -171984469))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(1774780012) ^ 2005865366));
    public final Cls_214 id_10074 = new Cls_214(this, "Thro".concat("ugh Walls")).id_0305(true);
    public final Cls_214 id_4116 = new Cls_214(this, "Full Bright").id_0305(true);
    public final Cls_214 id_6915 = new Cls_214(this, "Equipment").id_0305(false);
    public final Cls_214 id_7697 = new Cls_214(this, "Only When Moving").id_0305(true);
    public final Cls_366 id_10075 = new Cls_366(this, "Fill Alpha", this::id_10076)
        .id_0154(Float.intBitsToFloat(1382038680 + -297811096))
        .id_0155(Float.intBitsToFloat(619094884 + 509697180))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1853163940) ^ 2060407177))
        .id_0157(Float.intBitsToFloat(-1724865 - -1112428993));
    public final Cls_366 id_10077 = new Cls_366(this, "Line Width", this::id_6018)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-818551789) ^ -2004374285))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(990092077 ^ 1391328587, 5)))
        .id_0157(Float.intBitsToFloat(Integer.reverse(129375902) ^ 1187733203));
    public final Cls_366 id_10078 = new Cls_366(this, "Layers", this::id_1288)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1481443424) ^ 1169116645))
        .id_0156(1.0F)
        .id_0157(1.0F);
    public final Cls_366 id_10079 = new Cls_366(this, "Tint ".concat("Strength"), this::id_10080)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-1039292100 - -2067735441))
        .id_0157(Float.intBitsToFloat(-1476868900 - 1766502497));
    public final Cls_366 id_10081 = new Cls_366(this, "Color Opacity", this::id_10082)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1377746959) ^ -1297069192))
        .id_0157(Float.intBitsToFloat(-2020868595 + -1212939789));
    public final Cls_366 id_1171 = new Cls_366(this, "Liquid ".concat("Distortion"), this::Cls_776)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(606575710 ^ 428100436))
        .id_0156(Float.intBitsToFloat(279931802 ^ 732723701))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1788235392 ^ -653248329, 7)));
    public final Cls_366 id_0935 = new Cls_366(this, "Liquid Speed", this::id_9497)
        .id_0154(Float.intBitsToFloat(1994773662 ^ 1269373011))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(1037360209 + -28378439))
        .id_0157(Float.intBitsToFloat(327499171 ^ 765913769));
    public final Cls_208 id_0264 = new Cls_208(this, "Solid Color", this::id_9079)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(101689765 ^ -2045789942, 18)),
                Float.intBitsToFloat(-1697534237 + -1469624035),
                Float.intBitsToFloat(-1394426361 + -1768144391),
                Float.intBitsToFloat(Integer.reverse(-793592626) ^ 811683083)
            )
        );
    public final Cls_366 id_10083 = new Cls_366(this, "Glass Blur", this::id_7077)
        .id_0154(Float.intBitsToFloat(1051626774 ^ 2116979990))
        .id_0155(Float.intBitsToFloat(-1185083055 + -1986859345))
        .id_0156(2.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(609344072) ^ 1347127844));
    public final Cls_366 id_10084 = new Cls_366(this, "Glass Re".concat("fraction"), this::id_10085)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-35816022) ^ 1760720754))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-2132675900 ^ 427321912, 22)));
    public final Cls_366 BoatTpModule = new Cls_366(this, "Glass Brightness", this::id_3857)
        .id_0154(Float.intBitsToFloat(563802768 + 493161840))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(-1383084053 + -1883439902))
        .id_0157(Float.intBitsToFloat(1100910850 - 34551001));
    public final Cls_214 id_10086 = new Cls_214(this, "Glass ".concat("Chromatic"), this::id_5249).id_0305(true);
    public final Cls_208 id_10087 = new Cls_208(this, "Smoke Color", this::id_3993)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(771129926 ^ 1861059142),
                Float.intBitsToFloat(Integer.reverse(-1014444193) ^ -1176956477),
                Float.intBitsToFloat(1815886495 + -688405151),
                Float.intBitsToFloat(1404082905 - 274635481)
            )
        );
    public final Cls_366 id_10088 = new Cls_366(this, "Smoke".concat(" Intensity"), this::id_10089)
        .id_0154(Float.intBitsToFloat(90192379 - -946639570))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1302537450 ^ -1168319714, 27)))
        .id_0156(Float.intBitsToFloat(-453046735 - -1481490076))
        .id_0157(1.0F);
    public final Cls_366 id_3244 = new Cls_366(this, "Smoke Speed", this::id_10090)
        .id_0154(Float.intBitsToFloat(96194700 + 932248641))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(195033262 - -813948508))
        .id_0157(Float.intBitsToFloat(1408609286 + -353322400));
    public final List<Cls_761> id_10091 = new ArrayList<>();
    public final Map<Object, Long> id_10092 = new WeakHashMap<>();
    public final Map id_10093 = new WeakHashMap();
    public final Cls_805 id_10094 = new Cls_805();
    public final Cls_255<Cls_024> id_10095 = this::Cls_526;
    public final Cls_255<Cls_657> id_10096 = this::id_8579;
    private static final int id_10097 = 1523495626;
    private static final int id_5617 = -1229467275;
    private static final int id_5174 = -1999747368;
    private static final int id_10098 = -463378103;
    private static final int vzdhy1u = -362394776;
    private static final int gp5rsyrtxm = 105786618;

    public PositionRenderModule() {
        id_9291 = this;
    }



    @Override
    public void nt() {
        int var1 = -4787820;
        var1 = Integer.rotateLeft(var1 * -1127063187, 22) ^ -558474048;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ -100497115;
        if ((var2 ^ var1) != -100497115) {
            int var10000 = (95713457 ^ var1) + 514238174;
        }

        this.id_10091.clear();
        this.id_10092.clear();
        this.id_10093.clear();
    }

    @Override
    public void nc() {
        int var1 = 385701527;
        var1 = Integer.rotateLeft(var1 * -2031201077, 5) ^ 613272342;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -145361865;
        if ((var2 ^ var1) != -145361865) {
            int var10000 = (-509042016 ^ var1) - 411595262;
        }

        this.id_10091.clear();
        this.id_10092.clear();
        this.id_10093.clear();
        id_3446(this.id_10094);
        id_10061.remove();
    }

    private static String[] id_10099(String var0) {
        int var1 = 410874833;
        var1 = Integer.rotateLeft(var1 * 769965749, 15) ^ 503804163;
        int var2 = var1 ^ 887235579;
        if ((var2 ^ var1) != 887235579) {
            int var10000 = (748638250 ^ var1) + -861796217;
        }

        return var0.split("\u0007\u000f", -1);
    }

    public Cls_783 id_3394(class_742 var1) {
        int var3 = -1346037715;
        var3 = Integer.rotateLeft(var3 * -29318865, 8) ^ -447499926;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 20);
        int var4 = var3 ^ -1032681616;
        if ((var4 ^ var3) != -1032681616) {
            int var10000 = (1840750429 ^ var3) + 1600297539;
        }

        if (var1 == mc.field_1724) {
            return Cls_783.id_10100;
        }

        boolean var2 = id_10101(id_10102()).id_0177(id_10103(var1).getString());
        return var2 ? Cls_783.id_9339 : Cls_783.id_10104;
    }

    private static void id_3446(Cls_805 var0) {
        int var1 = id_2005.id_10105(1222491066);
        int var2 = var1 ^ 298511006;
        if ((var2 ^ var1) != 298511006) {
            int var10000 = Integer.rotateLeft(1494700324 ^ var1, 14) - -835685737;
        }

        var0.id_10106();
    }

    public boolean id_2909() {
        int var1 = id_2005.id_10105(-397342016);
        int var2 = var1 ^ 1507058654;
        if ((var2 ^ var1) != 1507058654) {
            int var10000 = (Integer.rotateRight(-1316820706 ^ var1, 9) - -2093491747) * -1316820705;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return this.id_8613.id_0343() != this.id_10067;
        }
    }

    private static boolean id_9715() {
        int var0 = -657547545;
        var0 = Integer.rotateLeft(var0 * 181460239, 4) ^ -2060025886;
        int var1 = var0 ^ 1838470920;
        if ((var1 ^ var0) != 1838470920) {
            int var10000 = (-1252374033 ^ var0) - -1832218958;
        }

        return Cls_834.id_0021();
    }

    public boolean id_9079() {
        int var1 = -40755683;
        var1 = Integer.rotateLeft(var1 * 579054469, 19) ^ -1970793673;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ 914568837;
        if ((var2 ^ var1) != 914568837) {
            int var10000 = (-888067944 ^ var1) + -1924605004;
        }

        return !this.id_10107();
    }

    public boolean id_9497() {
        int var1 = 1624314570;
        var1 = Integer.rotateLeft(var1 * 2050622139, 7) ^ -737831586;
        int var2 = var1 ^ 1746916048;
        if ((var2 ^ var1) != 1746916048) {
            int var10000 = (147767322 ^ var1) - 764156159;
        }

        return !this.id_9214();
    }

    public void id_10108() {
        int var1 = 0;
        int var4 = 0;
        int var2 = -2127150143;
        var2 = Integer.rotateLeft(var2 * 1506997047, 17) ^ 1219362970;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = Integer.reverse(Integer.reverse(var2 ^ 397383769));

        while (true) {
            switch (var3 ^ var2) {
                case -2073568018:
                    int var72 = Integer.rotateRight(1102500810 ^ var2, 11) + -108968783;
                    var3 = (int)(var2 ^ -1573559247 ^ 255744407210906942L ^ 255744407210906942L);
                    var72 = Integer.rotateLeft(-2055217588 ^ var2, 3) - 786008687;

                    try {
                        var4 += 2;
                        var3 = (int)(var2 ^ 397383769 ^ 3253993476775588858L ^ 3253993476775588858L);
                    } catch (ArithmeticException var6) {
                        var3 = (int)(var2 ^ 397383769 ^ 2477019903381893156L ^ 2477019903381893156L);
                    }
                    break;
                case -2057274071:
                    int var70 = (Integer.rotateLeft(1733344240 ^ var2, 15) + -2027658933) * 1733344241;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 679989023));
                    var70 = (Integer.rotateRight(127805598 ^ var2, 3) - -259749283) * 127805599;

                    try {
                        if ((4334291167719270329L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = var2 ^ 397383769 ^ -1587691991 ^ -1587691991;
                    } catch (IllegalArgumentException var12) {
                        var3 = var2 ^ 397383769;
                    }

                    var4--;
                    break;
                case -1818073868:
                    int var68 = Integer.rotateLeft(-1942149976 ^ var2, 4) + -3862637;
                    var3 = (int)(var2 ^ 1584541061 ^ -4197131784854134843L ^ -4197131784854134843L);
                    var68 = (Integer.rotateRight(-1987550470 ^ var2, 4) + -1411277951) * -1987550469;

                    try {
                        var4 += 5;
                        if ((8648127677368317313L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = var2 ^ 397383769;
                    } catch (IllegalArgumentException var9) {
                        var3 = (int)(var2 ^ 397383769 ^ 8022957461207437760L ^ 8022957461207437760L);
                    }
                    break;
                case -1377312405:
                    int var67 = Integer.rotateLeft(-1610906816 ^ var2, 6) + 1674740731;

                    try {
                        var4 += 3;
                        var3 = (int)(var2 ^ 397383769 ^ -6808585754544386235L ^ -6808585754544386235L);
                    } catch (NoSuchElementException var8) {
                        var3 = (int)(var2 ^ 397383769 ^ 3247869568850927742L ^ 3247869568850927742L);
                    }

                    var4++;
                    break;
                case -839400063:
                    int var65 = Integer.rotateLeft(-1500779283 ^ var2, 7) - 793726958;
                    var65 = (int)(7221876939254197071L ^ var2 ^ 8705602228166682019L);
                    return;
                case -582690178:
                    int var64 = Integer.rotateLeft(2112651308 ^ var2, 18) - 1140925583;
                    var3 = (var2 ^ 397383769) + 879303074 - 879303074;
                    break;
                case -481021768:
                    int var61 = Integer.rotateRight(-126134521 ^ var2, 18) - 458041620;
                    var3 = var2 ^ -1461875947;
                    var61 = (Integer.rotateLeft(-885281796 ^ var2, 12) - -1600687425) * -885281795;
                    var3 = (var2 ^ 933265645) + 218781008 - 218781008;
                    var61 = Integer.rotateRight(-1050747186 ^ var2, 11) - 1859820077;
                    var3 = var2 ^ 397383769;
                    var4 += 4;
                    break;
                case -400687594:
                    int var58 = Integer.rotateLeft(-35350647 ^ var2, 18) + -1022625582;
                    var58 = (int)(4563898718311738191L ^ var2 ^ -8207666172423187587L);
                    var3 = var2 ^ 1103478820 ^ -910695627 ^ -910695627;
                    var58 = Integer.rotateRight(-1778766014 ^ var2, 5) + 766072889;

                    try {
                        var4++;
                        var3 = (int)(var2 ^ 397383769 ^ 2553980784804182893L ^ 2553980784804182893L);
                    } catch (ArithmeticException var7) {
                        var3 = var2 ^ 397383769;
                    }

                    var4 += 5;
                    break;
                case -286398682:
                    int var56 = Integer.rotateLeft(-524620895 ^ var2, 15) + 989865914;
                    var56 = (int)(2452286534088715087L ^ var2 ^ 8523206443258210753L);
                    this.id_10091.removeFirst();
                    var3 = (int)(var2 ^ 335088118 ^ -4454851699410073692L ^ -4454851699410073692L);
                    var4 -= 5;
                    break;
                case -89865031:
                    int var55 = Integer.rotateLeft(-655472256 ^ var2, 14) + 1228441019;

                    try {
                        if ((4982737512439514213L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ 397383769));
                    } catch (UnsupportedOperationException var5) {
                        var3 = var2 ^ 397383769 ^ -284283890 ^ -284283890;
                    }

                    var4 += 5;
                    break;
                case -53051936:
                    int var52 = Integer.rotateLeft(-994606011 ^ var2, 11) - -694770794;
                    var52 = (int)(433799634663828303L ^ var2 ^ -6232837735821237797L);
                    var3 = var2 ^ 1025923622 ^ -137093448 ^ -137093448;
                    var52 = (Integer.rotateLeft(-566683364 ^ var2, 14) - -314070625) * -566683363;
                    var3 = var2 ^ 397383769 ^ 2138264703 ^ 2138264703;
                    var4 -= 4;
                    break;
                case 335088118:
                    int var49 = Integer.rotateLeft(-1239854611 ^ var2, 9) - 292457198;
                    var49 = (int)(8407094398903708495L ^ var2 ^ 202806131691177094L);
                    if (this.id_10091.size() > var1) {
                        try {
                            var4 += 5;
                            var3 = var2 ^ -286398682;
                        } catch (IllegalArgumentException var14) {
                            var3 = var2 ^ -286398682;
                        }
                    } else {
                        var49 = (int)(6566522820417881039L ^ var2 ^ 1017107294258273168L);
                        var3 = var2 ^ -839400063 ^ -1093359392 ^ -1093359392;
                        var4 -= 2;
                    }
                    break;
                case 397383769:
                    int var47 = Integer.rotateRight(-68471026 ^ var2, 18) - -2049357331;
                    var1 = Math.max(1, id_10109(id_10110(this.id_4443)));
                    if (this.id_10091.size() <= var1) {
                        var3 = var2 ^ 2143259582 ^ 726585628 ^ 726585628;
                        var47 = Integer.rotateRight(1786119587 ^ var2, 16) + -391623176;
                        var3 = var2 ^ 1718072167;
                    } else {
                        var3 = (int)(var2 ^ 1695020091 ^ -8260654032856010876L ^ -8260654032856010876L);
                    }
                    break;
                case 906597726:
                    int var44 = Integer.rotateRight(-827151161 ^ var2, 12) - 201362260;
                    var3 = var2 ^ -1255658872 ^ 217071370 ^ 217071370;
                    var44 = (Integer.rotateLeft(-1670332964 ^ var2, 6) - -167469857) * -1670332963;
                    var3 = (var2 ^ 1220209335) + -823973830 - -823973830;
                    var44 = (Integer.rotateLeft(-438773964 ^ var2, 15) - -643846521) * -438773963;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 397383769));
                    var4++;
                    break;
                case 1431861825:
                    int var41 = Integer.rotateLeft(557026341 ^ var2, 7) - 161191862;
                    var41 = (int)(-2053322467961410737L ^ var2 ^ -5097930629723952429L);
                    var3 = (int)(var2 ^ -1503875323 ^ 4493400513196757707L ^ 4493400513196757707L);
                    var41 = Integer.rotateRight(2075604070 ^ var2, 18) - -7538795;

                    try {
                        if ((114201970908625083L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = var2 ^ 397383769 ^ -449607026 ^ -449607026;
                    } catch (ArithmeticException var11) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 397383769));
                    }

                    var4 -= 4;
                    break;
                case 1695020091:
                    int var40 = (Integer.rotateRight(-643824557 ^ var2, 14) + 1589519688) * -643824557;
                    this.id_10091.sort(Comparator.comparingLong(Cls_761::spawnTime));

                    try {
                        var4 -= 5;
                        if ((2318301604946326129L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = var2 ^ 335088118;
                    } catch (NoSuchElementException var13) {
                        var3 = var2 ^ 335088118 ^ 383728339 ^ 383728339;
                    }

                    var4 += 2;
                    break;
                case 1709666391:
                    int var39 = (Integer.rotateRight(-463419694 ^ var2, 15) + -1407864151) * -463419693;
                    return;
                case 1718072167:
                    int var38 = (Integer.rotateRight(-1303446758 ^ var2, 9) + -1678899359) * -1303446757;
                    return;
                case 1967038308:
                    int var36 = (Integer.rotateLeft(-984834224 ^ var2, 11) + -391845397) * -984834223;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 572051484));
                    var36 = (Integer.rotateRight(605744095 ^ var2, 7) - 1671442236) * 605744095;

                    try {
                        if ((-3537642320462839877L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = var2 ^ 397383769;
                    } catch (ArithmeticException var10) {
                        var3 = var2 ^ 397383769 ^ 159043113 ^ 159043113;
                    }
                    break;
                case 2065841383:
                    int var33 = Integer.rotateRight(-1576554805 ^ var2, 7) + -1555314224;
                    var33 = (int)(-8412036980982355817L ^ var2 ^ 2066662405828033365L);
                    var3 = (var2 ^ -1878275209) + -986431496 - -986431496;
                    var33 = (int)(1571621708000749L ^ var2 ^ -2903783875958428198L);
                    var3 = var2 ^ 397383769 ^ -2099691740 ^ -2099691740;
                    var4 -= 3;
                    break;
                case 2111022133:
                    int var31 = (Integer.rotateLeft(2144554388 ^ var2, 18) - 2129921063) * 2144554389;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 750548807));
                    var31 = Integer.rotateLeft(1613508420 ^ var2, 15) - -1447602057;
                    var3 = (var2 ^ 397383769) + 70890251 - 70890251;
                    var4 += 3;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(-1133033236 ^ var2, 10) - -691047473;
                    var3 = (var2 ^ 397383769) + -23690382 - -23690382;
            }
        }
    }

    public static Cls_833 id_10111() {
        return (Cls_833)id_10061.get();
    }

    public static boolean id_8074() {
        Cls_833 var0 = (Cls_833)id_10061.get();
        return var0 != null && var0.id_10112();
    }

    public boolean id_1649() {
        int var1 = 132406020;
        var1 = Integer.rotateLeft(var1 * 195773377, 25) ^ 1778377936;
        int var2 = var1 ^ 1051445969;
        if ((var2 ^ var1) != 1051445969) {
            int var10000 = (961515989 ^ var1) + 907756575;
        }

        return this.id_8613.id_0343() != this.id_10065;
    }

    public boolean id_1701() {
        int var1 = 2103841339;
        var1 = Integer.rotateLeft(var1 * 1497689911, 28) ^ -1662539084;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ -1006899134;
        if ((var2 ^ var1) != -1006899134) {
            int var10000 = (-1096949127 ^ var1) + 2125347796;
        }

        return id_10113(this.id_2380) == this.HitColorModule;
    }

    private static CallSite Cls_156(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1666072452;
            var15 = Integer.rotateLeft(var15 * -633955575, 11) ^ -493438279;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 12);
            var15 = Integer.rotateLeft(var5 ^ var15, 17);
            int var16 = var15 ^ -1448070038;
            if ((var16 ^ var15) != -1448070038) {
                int var10000 = (-889320466 ^ var15) + 1955091134;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_5174 ^ var1.hashCode()) + var5 + id_10098 + var8 ^ id_5174, 14) + id_10098);
            }

            String[] var9 = id_10099(new String(var7));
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

    private static Cls_349 id_7441(Cls_208 var0) {
        int var1 = -434960327;
        var1 = Integer.rotateLeft(var1 * 222687333, 14) ^ -1051648235;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 938955907;
        if ((var2 ^ var1) != 938955907) {
            int var10000 = (-773563206 ^ var1) + 769731320;
        }

        return var0.id_0337();
    }

    public void id_10114() {
        id_10061.remove();
    }

    private static Cls_783 id_2504(Cls_761 var0) {
        int var1 = id_2005.id_10105(-2053778904);
        int var2 = var1 ^ 1586472748;
        if ((var2 ^ var1) != 1586472748) {
            int var10000 = Integer.rotateLeft(-619023100 ^ var1, 14) - -1936602441;
        }

        return var0.target();
    }

    public boolean id_10078() {
        int var1 = -675931691;
        var1 = Integer.rotateLeft(var1 * -1790383103, 7) ^ -1590074092;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1144100525;
        if ((var2 ^ var1) != 1144100525) {
            int var10000 = (-1819832456 ^ var1) - -685892756;
        }

        int var5 = !this.id_9361() && !id_10115(this) && !this.id_1701() && !this.id_8582() ? 0 : 1;
        if (id_10116() == 0) {
            var5 ^= 34525;
        }

        return var5 != 0;
    }

    public boolean id_10064() {
        int var1 = 1080352206;
        var1 = Integer.rotateLeft(var1 * -134480553, 25) ^ 1138798155;
        int var2 = var1 ^ -870325678;
        if ((var2 ^ var1) != -870325678) {
            int var10000 = (-1938079844 ^ var1) - 514256166;
        }

        return !this.id_8524.id_0179();
    }

    public boolean id_5824() {
        try {
            int var1 = 993655080;
            var1 = Integer.rotateLeft(var1 * 1377781023, 6) ^ 368448006;
            int var2 = var1 ^ -81978880;
            if ((var2 ^ var1) != -81978880) {
                int var10000 = (-1071324376 ^ var1) - -901167162;
            }

            if ((660 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return this.id_8613.id_0343() != this.id_10065;
    }

    public static PositionRenderModule id_0209() {
        int var0 = 1941699235;
        var0 = Integer.rotateLeft(var0 * 7152379, 10) ^ -1944132584;
        int var1 = var0 ^ -430180537;
        if ((var1 ^ var0) != -430180537) {
            int var10000 = (-1780478492 ^ var0) + 1877948641;
        }

        return id_9291;
    }

    private static CallSite ofgqjy5u(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ vzdhy1u ^ var1.hashCode()) + var5 + gp5rsyrtxm + var8 ^ vzdhy1u, 13) + gp5rsyrtxm);
            }

            String[] var9 = twbj8xq6(new String(var7));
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

    public boolean id_10071() {
        try {
            int var1 = -1049569948;
            var1 = Integer.rotateLeft(var1 * 1779489235, 12) ^ 304108529;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
            int var2 = var1 ^ -1952153110;
            if ((var2 ^ var1) != -1952153110) {
                int var10000 = (1255429262 ^ var1) + 145091978;
            }

            if ((508 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return this.id_8613.id_0343() != this.id_10065;
    }

    public boolean id_10076() {
        try {
            int var1 = 919659172;
            var1 = Integer.rotateLeft(var1 * 2093357751, 10) ^ -832544733;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 2);
            int var2 = var1 ^ -1324077752;
            if ((var2 ^ var1) != -1324077752) {
                int var10000 = (-2017144852 ^ var1) + 1120981542;
            }

            if ((270 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_10117();
        }
    }

    public boolean id_6018() {
        int var1 = 624435934;
        var1 = Integer.rotateLeft(var1 * -856978353, 4) ^ 671186382;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -687909112;
        if ((var2 ^ var1) != -687909112) {
            int var10000 = (-205031978 ^ var1) - 66581878;
        }

        return !this.id_10117();
    }

    public boolean id_7077() {
        int var1 = id_2005.id_10105(-880588741);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 433201876;
        if ((var2 ^ var1) != 433201876) {
            int var10000 = Integer.rotateRight(-766416145 ^ var1, 13) - 2084147756;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_1701();
    }

    public boolean id_1288() {
        int var1 = -151096053;
        var1 = Integer.rotateLeft(var1 * -2009471437, 5) ^ -1079149639;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ 662994839;
        if ((var2 ^ var1) != 662994839) {
            int var10000 = (-780531044 ^ var1) - 53791207;
        }

        return !this.id_10118();
    }

    public boolean id_10080() {
        int var1 = 677253347;
        var1 = Integer.rotateLeft(var1 * -512358013, 3) ^ 414719;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2104267;
        if ((var2 ^ var1) != 2104267) {
            int var10000 = (679349032 ^ var1) - -2081076490;
        }

        return !this.id_10078();
    }

    public boolean id_10082() {
        int var1 = -588942382;
        var1 = Integer.rotateLeft(var1 * -1682973669, 25) ^ 1840343047;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -721483726;
        if ((var2 ^ var1) != -721483726) {
            int var10000 = (135953376 ^ var1) - 1528788906;
        }

        return !this.id_10078();
    }

    public boolean Cls_776() {
        int var1 = id_2005.id_10105(-171626941);
        int var2 = var1 ^ -81182498;
        if ((var2 ^ var1) != -81182498) {
            int var10000 = (Integer.rotateLeft(250375837 ^ var1, 4) - -755039170) * 250375837;
            var10000 = (int)(-3720324448065885361L ^ var1 ^ 8948796608044610924L);
        }

        return !this.id_9214();
    }

    public void Cls_526(Cls_024 var1) {
        try {
            int var19 = 811109726;
            var19 = Integer.rotateLeft(var19 * -1929521951, 26) ^ 46474423;
            var19 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var19, 14);
            int var20 = var19 ^ -1870746381;
            if ((var20 ^ var19) != -1870746381) {
                int var10000 = (-1608113747 ^ var19) - -1083852543;
            }

            if ((249 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var21) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            long var2 = System.currentTimeMillis();
            long var4 = this.id_10119();
            double var6 = this.id_10073.id_0175() * this.id_10073.id_0175();
            class_243 var8 = mc.field_1724.method_19538();
            Iterator var9 = this.id_10091.iterator();

            while (var9.hasNext()) {
                Cls_761 var10 = (Cls_761)var9.next();
                if (var2 - var10.spawnTime() >= var4 || var10.position().method_1025(var8) > var6) {
                    var9.remove();
                }
            }

            long var22 = this.id_10120();

            for (class_742 var13 : mc.field_1687.method_18456()) {
                Cls_783 var14 = this.id_3394(var13);
                if (var14 != null
                    && (var14 != Cls_783.id_10100 || this.id_8524.id_0179())
                    && (var14 != Cls_783.id_9339 || this.id_2977.id_0179())
                    && (var14 != Cls_783.id_10104 || this.id_1835.id_0179())
                    && !var13.method_5767()
                    && var13.method_5805()) {
                    long var15 = this.id_10092.getOrDefault(var13, 0L);
                    if (var2 - var15 >= var22) {
                        class_243 var17 = var13.method_19538();
                        class_243 var18 = (class_243)this.id_10093.get(var13);
                        if (!this.id_7697.id_0179()
                            || var18 == null
                            || !(var17.method_1025(var18) < Double.longBitsToDouble(-61853547932603456L ^ -4566585804460179525L))) {
                            this.id_5665(var13, var14, var2);
                            this.id_10092.put(var13, var2);
                            this.id_10093.put(var13, var17);
                        }
                    }
                }
            }

            this.id_10108();
        } else {
            this.id_10091.clear();
            this.id_10092.clear();
            this.id_10093.clear();
        }
    }

    public void id_8579(Cls_657 var1) {
        try {
            int var14 = -159447698;
            var14 = Integer.rotateLeft(var14 * -1112881373, 25) ^ -913643838;
            var14 = Integer.rotateLeft(System.identityHashCode(this) ^ var14, 5);
            var14 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var14;
            int var15 = var14 ^ 118211259;
            if ((var15 ^ var14) != 118211259) {
                int var10000 = (-244004907 ^ var14) + 874246410;
            }

            if ((549 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var19) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (!this.id_10091.isEmpty() && mc.field_1773 != null) {
            class_243 var2 = mc.field_1773.method_19418().method_19326();
            class_4598 var3 = mc.method_22940().method_23000();
            long var4 = System.currentTimeMillis();
            long var6 = this.id_10119();

            for (Cls_761 var9 : List.copyOf(this.id_10091)) {
                float var10 = var9.alphaFactor(var4, var6, this.AmbienceModule.id_0175());
                if (!(var10 <= Float.intBitsToFloat(1124808119 - 115826349))) {
                    int var11 = this.id_4116.id_0179() ? -450821511 ^ -439287159 : mc.method_1561().method_23839(var9.player(), var1.id_0333());
                    var1.id_0335().method_22903();
                    var1.id_0335()
                        .method_22904(
                            var9.position().field_1352 - var2.field_1352,
                            var9.position().field_1351 - var2.field_1351,
                            var9.position().field_1350 - var2.field_1350
                        );
                    float var12 = this.id_7795.id_0175();
                    if (var12 != 1.0F) {
                        var1.id_0335().method_22905(var12, var12, var12);
                    }

                    this.id_10121(var9, var10);

                    try {
                        var9.renderer().method_4054(var9.state(), var1.id_0335(), var3, var11);
                    } finally {
                        this.id_10114();
                        var1.id_0335().method_22909();
                    }
                }
            }

            var3.method_22993();
        }
    }

    public boolean id_10085() {
        int var1 = 373350264;
        var1 = Integer.rotateLeft(var1 * 772577101, 12) ^ -704027580;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1319840165;
        if ((var2 ^ var1) != -1319840165) {
            int var10000 = (-1491859165 ^ var1) + -977921862;
        }

        return !this.id_1701();
    }

    public boolean id_3993() {
        int var1 = 6557023;
        var1 = Integer.rotateLeft(var1 * -704166405, 22) ^ 82838104;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 91972473;
        if ((var2 ^ var1) != 91972473) {
            int var10000 = (85945894 ^ var1) - 1463863214;
        }

        return !this.id_8582();
    }

    public boolean id_3857() {
        int var1 = -1698092250;
        var1 = Integer.rotateLeft(var1 * -609482523, 19) ^ 2139746202;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 1180664891;
        if ((var2 ^ var1) != 1180664891) {
            int var10000 = (-594104547 ^ var1) - -18039170;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_1701();
        }
    }

    public boolean id_10090() {
        int var1 = id_2005.id_10105(1857858912);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -517146849;
        if ((var2 ^ var1) != -517146849) {
            int var10000 = (Integer.rotateRight(-1886365057 ^ var1, 4) - 1725469852) * -1886365057;
        }

        return !this.id_8582();
    }

    public boolean id_5249() {
        int var1 = id_2005.id_10105(-1369907112);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -745972106;
        if ((var2 ^ var1) != -745972106) {
            int var10000 = Integer.rotateRight(2110897710 ^ var1, 18) - 1086564045;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_1701();
        }
    }

    public boolean id_10089() {
        int var1 = 856755192;
        var1 = Integer.rotateLeft(var1 * 698066227, 16) ^ -1358232395;
        int var2 = var1 ^ -653320420;
        if ((var2 ^ var1) != -653320420) {
            int var10000 = (-367127324 ^ var1) - 455427591;
        }

        return !this.id_8582();
    }

    public void id_2038(class_10055 var1) {
        var1.field_53337 = null;
        var1.field_53464 = null;
        var1.field_53338 = null;
        var1.field_53324 = null;
        var1.field_53335 = false;
        var1.field_53460 = false;
        var1.field_53462 = false;
        var1.field_53333 = false;
        var1.field_53461 = false;
        var1.field_53336 = class_243.field_1353;
        var1.field_53539 = 0;
        var1.field_53540 = 0;
        var1.field_53522 = false;
        var1.field_53532 = false;
        if (!this.id_6915.id_0179()) {
            var1.field_55309 = class_1799.field_8037;
            var1.field_53418 = class_1799.field_8037;
            var1.field_53419 = class_1799.field_8037;
            var1.field_53420 = class_1799.field_8037;
            var1.field_55305.method_65605();
            var1.field_55307.method_65605();
            var1.field_53467.method_65605();
            var1.field_55317.method_65605();
        }
    }

    public void id_5665(class_742 var1, Cls_783 var2, long var3) {
        int var9 = -1428382675;
        var9 = Integer.rotateLeft(var9 * 890962903, 17) ^ 1106987334;
        var9 = System.identityHashCode(this) ^ var9;
        var9 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var9, 10);
        int var10 = var9 ^ -154115341;
        if ((var10 ^ var9) != -154115341) {
            int var10000 = (1544355550 ^ var9) + -1142079584;
        }

        if (var2 != Cls_783.id_10100 || this.Cls_017.id_0179() || mc.field_1690.method_31044() != class_5498.field_26664) {
            if (mc.method_1561().method_3953(var1) instanceof class_1007 var6) {
                class_10055 var7 = var6.method_62608();
                id_10122(var6, var1, var7, 1.0F);
                class_243 var8 = new class_243(var7.field_53325, var7.field_53326, var7.field_53327);
                id_10123(this, var7);
                this.id_10091.add(new Cls_761(var1, var6, var7, var8, var2, var1.method_5477().getString(), var3));
                id_8494(this);
            }
        }
    }

    public static boolean id_10124() {
        return id_10061.get() != null;
    }

    public Cls_349 id_10125(Cls_761 var1) {
        int var2 = id_2005.id_10105(1393183367);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 24);
        int var3 = var2 ^ -1086327185;
        if ((var3 ^ var2) != -1086327185) {
            int var10000 = Integer.rotateLeft(-332022552 ^ var2, 16) + -1629520045;
        }

        if (this.id_8613.id_0343() == this.id_10066) {
            return Cls_312.AutoToolModule();
        }

        if (id_7064(this.id_8613) == this.id_10067) {
            return this.id_10068.id_0337();
        }

        return switch (id_2504(var1).ordinal()) {
            case 0 -> id_7441(this.id_10069);
            case 1 -> this.id_10070.id_0337();
            case 2 -> id_10126(this.id_7864);
            default -> throw new MatchException(null, null);
        };
    }

    public int id_10120() {
        int var1 = 1543999636;
        var1 = Integer.rotateLeft(var1 * -405404563, 5) ^ -904202230;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ 1688327508;
        if ((var2 ^ var1) != 1688327508) {
            int var10000 = (950420928 ^ var1) + -117866630;
        }

        return Math.max(1, Math.round(this.id_9728.id_0175()));
    }

    public static class_1921 id_10127(class_2960 var0, class_1921 var1) {
        Cls_833 var2 = (Cls_833)id_10061.get();
        return var2 == null ? var1 : var2.id_5285(var0, var1);
    }

    public boolean id_10117() {
        int var1 = id_2005.id_10105(1393232699);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1871557049;
        if ((var2 ^ var1) != -1871557049) {
            int var10000 = (Integer.rotateLeft(-1015462532 ^ var1, 11) - -1341322945) * -1015462531;
        }

        if (!id_9715()) {
            id_10128();
        }

        return this.id_2380.id_0343() == this.id_1152;
    }

    public int id_10119() {
        int var1 = id_2005.id_10105(1588818406);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -848671759;
        if ((var2 ^ var1) != -848671759) {
            int var10000 = (Integer.rotateRight(-1814480361 ^ var1, 5) - -341071868) * -1814480361;
        }

        return Math.max(1, Math.round(Cls_216(this.id_6241) * Float.intBitsToFloat(id_10129(-2106978732) ^ 1846171201)));
    }

    public void id_10121(Cls_761 var1, float var2) {
        id_10061.set(new Cls_833(this, var1, var2));
    }

    public boolean id_9361() {
        try {
            int var1 = -1967762361;
            var1 = Integer.rotateLeft(var1 * 2067259285, 14) ^ -655956470;
            int var2 = var1 ^ 32197753;
            if ((var2 ^ var1) != 32197753) {
                int var10000 = (-1956833218 ^ var1) - 77455774;
            }

            if ((334 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return id_10130(this.id_2380) == this.id_2317;
        }
    }

    public static int id_10131(int var0) {
        int var2 = id_2005.id_10105(-1141912250);
        var2 = var0 ^ var2;
        int var3 = var2 ^ 50912347;
        if ((var3 ^ var2) != 50912347) {
            int var10000 = (Integer.rotateLeft(-1192816355 ^ var2, 10) - 1750643134) * -1192816355;
            var10000 = (int)(8815161990475737935L ^ var2 ^ -8993544307399370374L);
        }

        Cls_833 var1 = (Cls_833)id_10061.get();
        return var1 == null ? var0 : var1.id_10132(var0);
    }

    public void id_10133(class_4587 var1, class_591 var2, class_10055 var3) {
        Cls_833 var4 = (Cls_833)id_10061.get();
        if (var4 != null && var4.id_9234()) {
            this.id_10094.id_8741(var1, var2, var4);
        }
    }

    public boolean id_10107() {
        try {
            int var1 = -250089544;
            var1 = Integer.rotateLeft(var1 * -1993731175, 8) ^ -1274026899;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
            int var2 = var1 ^ -1390779134;
            if ((var2 ^ var1) != -1390779134) {
                int var10000 = (1544391354 ^ var1) - 797417657;
            }

            if ((251 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return this.id_2380.id_0343() == this.id_10063;
        }
    }

    public static float id_10134(float var0) {
        int var2 = 592943686;
        var2 = Integer.rotateLeft(var2 * 2038333157, 3) ^ -291173190;
        var2 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var2, 16);
        int var3 = var2 ^ -789159298;
        if ((var3 ^ var2) != -789159298) {
            int var10000 = (-207488968 ^ var2) - 1312871782;
        }

        float var1 = class_3532.method_15363(var0, 0.0F, 1.0F);
        return 1.0F - (float)Math.pow(1.0F - var1, Double.longBitsToDouble(-728411442208718764L ^ -5337845660822421420L));
    }

    private static void id_8494(PositionRenderModule var0) {
        int var1 = id_2005.id_10105(640118652);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2066241213;
        if ((var2 ^ var1) != -2066241213) {
            int var10000 = (Integer.rotateRight(-1561278913 ^ var1, 7) - -1081761572) * -1561278913;
        }

        var0.id_10108();
    }

    private static void id_10122(class_1007 var0, class_742 var1, class_10055 var2, float var3) {
        int var4 = 1223746387;
        var4 = Integer.rotateLeft(var4 * -1568979733, 23) ^ -1230783714;
        var4 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 3);
        int var5 = var4 ^ -643400141;
        if ((var5 ^ var4) != -643400141) {
            int var10000 = (-1856594592 ^ var4) + -1020342001;
        }

        var0.method_62604(var1, var2, var3);
    }

    private static float id_10110(Cls_366 var0) {
        int var1 = id_2005.id_10105(-1011345717);
        int var2 = var1 ^ -268220755;
        if ((var2 ^ var1) != -268220755) {
            int var10000 = Integer.rotateRight(867913830 ^ var1, 9) - 1208769429;
        }

        return var0.id_0175();
    }

    private static Cls_769 id_10101(Moondlc var0) {
        int var1 = -303629135;
        var1 = Integer.rotateLeft(var1 * -525721265, 21) ^ 751485093;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -408917139;
        if ((var2 ^ var1) != -408917139) {
            int var10000 = (172398556 ^ var1) - -1504556562;
        }

        return var0.getFriendManager();
    }

    private static void id_10128() {
        int var0 = -760803557;
        var0 = Integer.rotateLeft(var0 * -1313236467, 6) ^ -1250154242;
        int var1 = var0 ^ 430958334;
        if ((var1 ^ var0) != 430958334) {
            int var10000 = (-888608283 ^ var0) + -1613404390;
        }

        Cls_834.id_0022();
    }

    public boolean id_9214() {
        try {
            int var1 = -1063934067;
            var1 = Integer.rotateLeft(var1 * -1046437785, 10) ^ 1330309308;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 12);
            int var2 = var1 ^ -1848706620;
            if ((var2 ^ var1) != -1848706620) {
                int var10000 = (1364942409 ^ var1) - -206490337;
            }

            if ((415 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (id_10135()) {
            throw null;
        } else {
            return this.id_2380.id_0343() == this.id_2787;
        }
    }

    private static boolean id_10135() {
        int var0 = 412065323;
        var0 = Integer.rotateLeft(var0 * 1332742947, 22) ^ 178630435;
        int var1 = var0 ^ 1177882654;
        if ((var1 ^ var0) != 1177882654) {
            int var10000 = (1589284405 ^ var0) + 458245970;
        }

        return Cls_834.id_0025();
    }

    private static Cls_743 id_7064(Cls_575 var0) {
        int var1 = 892179467;
        var1 = Integer.rotateLeft(var1 * 972097697, 28) ^ 1237897003;
        int var2 = var1 ^ 323819686;
        if ((var2 ^ var1) != 323819686) {
            int var10000 = (643861677 ^ var1) - -1884013322;
        }

        return var0.id_0343();
    }

    private static float Cls_216(Cls_366 var0) {
        int var1 = 372878621;
        var1 = Integer.rotateLeft(var1 * -501851533, 14) ^ 1892627371;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ -1289654038;
        if ((var2 ^ var1) != -1289654038) {
            int var10000 = (-1525096969 ^ var1) - -559911496;
        }

        return var0.id_0175();
    }

    private static void id_10123(PositionRenderModule var0, class_10055 var1) {
        int var2 = id_2005.id_10105(679277512);
        int var3 = var2 ^ -1192194325;
        if ((var3 ^ var2) != -1192194325) {
            int var10000 = Integer.rotateRight(-1869841117 ^ var2, 5) + -2057255304;
        }

        var0.id_2038(var1);
    }

    private static String id_10136(String var0, int var1, int var2, int var3) {
        int var6 = 1227157882;
        var6 = Integer.rotateLeft(var6 * -1484644317, 16) ^ 2022706196;
        var6 = Integer.rotateLeft(var3 ^ var6, 19);
        int var7 = var6 ^ -1517274140;
        if ((var7 ^ var6) != -1517274140) {
            int var10000 = (-323695970 ^ var6) - 924118743;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 875626495 ^ var2 - var5) + id_5617, 21) ^ id_10097 + var5 * 496344807);
        }

        return new String(var4);
    }

    private static Moondlc id_10102() {
        int var0 = -1424584954;
        var0 = Integer.rotateLeft(var0 * -1993315795, 19) ^ 1945018822;
        int var1 = var0 ^ 1718996003;
        if ((var1 ^ var0) != 1718996003) {
            int var10000 = (-849132763 ^ var0) - 1027539422;
        }

        return Moondlc.getInstance();
    }

    private static class_2561 id_10103(class_742 var0) {
        int var1 = 1238869824;
        var1 = Integer.rotateLeft(var1 * 2071199271, 28) ^ 1264519069;
        int var2 = var1 ^ -209144286;
        if ((var2 ^ var1) != -209144286) {
            int var10000 = (-1168174750 ^ var1) - -429434039;
        }

        return var0.method_5477();
    }

    private static int id_10129(int var0) {
        int var1 = -1160029087;
        var1 = Integer.rotateLeft(var1 * -483426561, 26) ^ -2087947502;
        int var2 = var1 ^ -1873764219;
        if ((var2 ^ var1) != -1873764219) {
            int var10000 = (713817316 ^ var1) + -742995538;
        }

        return Integer.reverse(var0);
    }

    private static Cls_743 id_10130(Cls_575 var0) {
        int var1 = -1739586436;
        var1 = Integer.rotateLeft(var1 * 477482973, 14) ^ -1632455529;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ -1397615286;
        if ((var2 ^ var1) != -1397615286) {
            int var10000 = (887230774 ^ var1) - 642722502;
        }

        return var0.id_0343();
    }

    private static Cls_743 id_10113(Cls_575 var0) {
        int var1 = id_2005.id_10105(-458898896);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -485180229;
        if ((var2 ^ var1) != -485180229) {
            int var10000 = Integer.rotateRight(129072779 ^ var1, 3) + -220466672;
        }

        return var0.id_0343();
    }

    private static boolean id_10115(PositionRenderModule var0) {
        int var1 = id_2005.id_10105(-640123834);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ -662824141;
        if ((var2 ^ var1) != -662824141) {
            int var10000 = (Integer.rotateLeft(27682677 ^ var1, 3) - 931407462) * 27682677;
            var10000 = (int)(-4389662425036297393L ^ var1 ^ 8061587481452620792L);
        }

        return var0.id_9214();
    }

    private static int id_10109(float var0) {
        int var1 = 707981144;
        var1 = Integer.rotateLeft(var1 * -1992905383, 12) ^ 1829616660;
        int var2 = var1 ^ 1184902363;
        if ((var2 ^ var1) != 1184902363) {
            int var10000 = (1821557635 ^ var1) - 1173326920;
        }

        return Math.round(var0);
    }

    private static Cls_349 id_10126(Cls_208 var0) {
        int var1 = -1460827952;
        var1 = Integer.rotateLeft(var1 * -1140386083, 12) ^ -351208438;
        int var2 = var1 ^ -735101994;
        if ((var2 ^ var1) != -735101994) {
            int var10000 = (2093134598 ^ var1) + 855213062;
        }

        return var0.id_0337();
    }

    public boolean id_10118() {
        int var1 = id_2005.id_10105(-165050057);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ 1082104743;
        if ((var2 ^ var1) != 1082104743) {
            int var10000 = (Integer.rotateLeft(-1235873136 ^ var1, 9) + 415882923) * -1235873135;
        }

        return this.id_10117() || this.id_10078() || this.id_10107();
    }

    public boolean id_8582() {
        int var1 = id_2005.id_10105(44427407);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 388092934;
        if ((var2 ^ var1) != 388092934) {
            int var10000 = Integer.rotateLeft(360987785 ^ var1, 5) + -1621036078;
            var10000 = (int)(-2939000404352636081L ^ var1 ^ -2875404213616639044L);
        }

        return this.id_2380.id_0343() == this.id_10062;
    }

    private static int id_10116() {
        int var0 = -758955089;
        var0 = Integer.rotateLeft(var0 * -1996107927, 3) ^ -1030351007;
        int var1 = var0 ^ -790700384;
        if ((var1 ^ var0) != -790700384) {
            int var10000 = (35495183 ^ var0) - 569502164;
        }

        return Cls_834.id_0661();
    }

    private static String[] twbj8xq6(String var0) {
        return var0.split("\u0004\u000e", -1);
    }
}
