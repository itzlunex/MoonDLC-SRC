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
import java.util.NoSuchElementException;
import java.util.function.ToLongFunction;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2663;
import net.minecraft.class_2960;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5498;
import net.minecraft.class_591;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import net.minecraft.class_897;
import net.minecraft.class_898;
import net.minecraft.class_4597.class_4598;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "TotemAnimation", category = ModuleCategory.id_2772, desc = "Renders a soul model when a player pops a totem")
public class TotemAnimationModule extends ModuleBase {
    private static TotemAnimationModule id_2747;
    private static final String id_9682 = "Texture";
    private static final String id_7459 = "Classic";
    private static final String id_10619 = "Detailed";
    private static final String id_4204 = "Mirror";
    private static final String id_6155 = "Liquid";
    private static final String id_10954 = "Glass";
    private static final String id_10910 = "Smoke";
    private static final String id_11571 = "Solid";
    private static final ThreadLocal id_10758 = new ThreadLocal();
    public final Cls_575 Cls_742 = new Cls_575(this, "Style");
    public final Cls_743 id_8310 = new Cls_743(this.Cls_742, "Texture");
    public final Cls_743 Cls_514 = new Cls_743(this.Cls_742, "Classic");
    public final Cls_743 id_0927 = new Cls_743(this.Cls_742, "Detailed");
    public final Cls_743 id_11572 = new Cls_743(this.Cls_742, "Mirror");
    public final Cls_743 id_10468 = new Cls_743(this.Cls_742, "Liquid");
    public final Cls_743 id_3223 = new Cls_743(this.Cls_742, "Glass");
    public final Cls_743 Cls_218 = new Cls_743(this.Cls_742, "Smoke");
    public final Cls_743 id_9270 = new Cls_743(this.Cls_742, "Solid");
    public final Cls_214 id_7601 = new Cls_214(this, "Self").id_0305(true);
    public final Cls_214 Cls_459 = new Cls_214(this, "Friends").id_0305(true);
    public final Cls_214 id_11456 = new Cls_214(this, "Others").id_0305(true);
    public final Cls_214 id_11357 = new Cls_214(this, "Self F".concat("irst Person"), this::id_10573).id_0305(false);
    public final Cls_575 id_4206 = new Cls_575(this, "Color Mode");
    public final Cls_743 id_6419 = new Cls_743(this.id_4206, "Target");
    public final Cls_743 id_5282 = new Cls_743(this.id_4206, "Theme");
    public final Cls_743 id_4475 = new Cls_743(this.id_4206, "Custom");
    public final Cls_208 id_11358 = new Cls_208(this, "Custom ".concat("Color"), this::id_11573)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-1895166591 + -1278086529),
                Float.intBitsToFloat(-1171404465 - 1995753807),
                Float.intBitsToFloat(-1845300077 - 1317270675),
                Float.intBitsToFloat(-1907231716 ^ -855378916)
            )
        );
    public final Cls_208 id_0918 = new Cls_208(this, "Self Color", this::id_9241)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(1484797980) ^ 2065367322),
                Float.intBitsToFloat(-1975557953 - 1191272639),
                Float.intBitsToFloat(1246061189 ^ 154821253),
                Float.intBitsToFloat(375913288 + 754189496)
            )
        );
    public final Cls_208 id_11516 = new Cls_208(this, "Friend Color", this::id_11574)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-341242205) ^ -2015717929),
                Float.intBitsToFloat(-994782299 ^ -2015374427),
                Float.intBitsToFloat(-1415484615 ^ -380540103),
                Float.intBitsToFloat(1766904207 - 636801423)
            )
        );
    public final Cls_208 id_11575 = new Cls_208(this, "Other Color", this::id_7837)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-607892316 ^ -1732555612),
                Float.intBitsToFloat(-2023526338 + -1151692862),
                Float.intBitsToFloat(Integer.reverse(-1116249296) ^ 1310387901),
                Float.intBitsToFloat(Integer.reverse(1186650847) ^ -1207476894)
            )
        );
    public final Cls_366 id_8308 = new Cls_366(this, "Alpha")
        .id_0154(Float.intBitsToFloat(158029926 ^ 1212897382))
        .id_0155(Float.intBitsToFloat(696437824 + 435958720))
        .id_0156(Float.intBitsToFloat(350945269 - -733282315))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1070170746 ^ -1071203514, 10)));
    public final Cls_366 id_7734 = new Cls_366(this, "Duration")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(515104228 ^ 525065700, 5)))
        .id_0155(Float.intBitsToFloat(743968575 ^ 1824001855))
        .id_0156(Float.intBitsToFloat(614203198 ^ 425145331))
        .id_0157(Float.intBitsToFloat(Integer.reverse(1745815243) ^ -1820759668));
    public final Cls_366 id_9274 = new Cls_366(this, "Rise Speed")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(632581678 ^ 1705899956))
        .id_0156(Float.intBitsToFloat(-856557368 + 1873927746))
        .id_0157(Float.intBitsToFloat(-1474718069 + -1759593631));
    public final Cls_366 id_7674 = new Cls_366(this, "Scale")
        .id_0154(Float.intBitsToFloat(-1828990510 + -1410689900))
        .id_0155(Float.intBitsToFloat(-1242639658 - 1980263536))
        .id_0156(Float.intBitsToFloat(Integer.reverse(1346502797) ^ -1941139769))
        .id_0157(1.0F);
    public final Cls_366 id_0835 = new Cls_366(this, "Fade Time")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-1862812907 ^ -734020843))
        .id_0156(Float.intBitsToFloat(1729385025 - 628380225))
        .id_0157(Float.intBitsToFloat(-291122192 - -1428958224));
    public final Cls_366 id_4207 = new Cls_366(this, "Bobbing")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(1982908323 + -934332323))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-295033400 ^ 1415009643, 28)))
        .id_0157(Float.intBitsToFloat(1310879541 + -286462732));
    public final Cls_366 id_3092 = new Cls_366(this, "Spin")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-501238204) ^ -514197433))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1410534169 ^ -1410567537, 15)))
        .id_0156(Float.intBitsToFloat(977128916 - -107098668))
        .id_0157(0.0F);
    public final Cls_366 id_11576 = new Cls_366(this, "Max D".concat("istance"))
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1053165469) ^ -2019582845))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1672176232) ^ 1519987257))
        .id_0156(Float.intBitsToFloat(1019119536 - -63010896))
        .id_0157(Float.intBitsToFloat(-1886743737 + -1291490119));
    public final Cls_366 id_6306 = new Cls_366(this, "Max Souls")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-101473837 ^ -1141661229))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(-1748278700) ^ 1795609577));
    public final Cls_214 id_8319 = new Cls_214(this, "Through Walls").id_0305(true);
    public final Cls_214 id_4903 = new Cls_214(this, "Full Bright").id_0305(true);
    public final Cls_214 id_4747 = new Cls_214(this, "Equipment").id_0305(false);
    public final Cls_366 id_6000 = new Cls_366(this, "Fill Alpha", this::id_9690)
        .id_0154(Float.intBitsToFloat(-1100048900 - 2110690812))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-438824807) ^ -633332825))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-864330354 ^ -864346834, 16)))
        .id_0157(Float.intBitsToFloat(Integer.reverse(653693457) ^ -897749148));
    public final Cls_366 id_8332 = new Cls_366(this, "Line Width", this::id_11577)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-617508251 ^ -1684958619))
        .id_0156(Float.intBitsToFloat(22400221 - -1014431728))
        .id_0157(Float.intBitsToFloat(1581785640 ^ 1643843867));
    public final Cls_366 id_8327 = new Cls_366(this, "Layers", this::id_7591).id_0154(1.0F).id_0155(Float.intBitsToFloat(Integer.reverse(297220838) ^ 656207240)).id_0156(1.0F).id_0157(1.0F);
    public final Cls_366 id_8328 = new Cls_366(this, "Tint St".concat("rength"), this::Cls_403)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1856432406) ^ 1780766276))
        .id_0157(Float.intBitsToFloat(217757335 + 833838564));
    public final Cls_366 id_8330 = new Cls_366(this, "Color Opacity", this::id_2989)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(1147434387) ^ -186455313))
        .id_0157(Float.intBitsToFloat(-1351922050 + -1881886334));
    public final Cls_366 id_3034 = new Cls_366(this, "Liquid ".concat("Distortion"), this::id_4096)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1655321541 ^ -1993438315, 7)))
        .id_0156(Float.intBitsToFloat(Integer.reverse(844300481) ^ -1207707613))
        .id_0157(Float.intBitsToFloat(-1506470713 - 1768978721));
    public final Cls_366 id_8331 = new Cls_366(this, "Liquid Speed", this::id_6506)
        .id_0154(Float.intBitsToFloat(-518215423 - -1546658764))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-806431940 - -1815413710))
        .id_0157(Float.intBitsToFloat(-698661473 + 1741197675));
    public final Cls_208 id_6156 = new Cls_208(this, "Solid Color", this::id_11578)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-691629717) ^ -1808309397),
                Float.intBitsToFloat(251980686 ^ 1279126414),
                Float.intBitsToFloat(310643044 - -821753500),
                Float.intBitsToFloat(Integer.reverse(-1596567690) ^ 766405381)
            )
        );
    public final Cls_366 id_8325 = new Cls_366(this, "Glass Blur", this::id_11579)
        .id_0154(Float.intBitsToFloat(648664450 ^ 1714017666))
        .id_0155(Float.intBitsToFloat(838133860 ^ 1929701476))
        .id_0156(2.0F)
        .id_0157(Float.intBitsToFloat(-855387994 + 1963732826));
    public final Cls_366 id_2731 = new Cls_366(this, "Glass ".concat("Refraction"), this::id_5922)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(2114999906 + -1086556565))
        .id_0157(Float.intBitsToFloat(Integer.reverse(660104377) ^ -1577026430));
    public final Cls_366 id_4065 = new Cls_366(this, "Glass Brightness", this::id_10325)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-1996992274 ^ -2000203538, 8)))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(-850743182 - -1879186523))
        .id_0157(Float.intBitsToFloat(-1686384873 - 1542222574));
    public final Cls_214 Cls_410 = new Cls_214(this, "Glass Chromatic", this::id_11580).id_0305(true);
    public final Cls_208 id_8326 = new Cls_208(this, "Smoke Color", this::id_4385)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(-376282040 ^ -376215516, 14)),
                Float.intBitsToFloat(-1531416811 - 1636724501),
                Float.intBitsToFloat(Integer.rotateLeft(-2084950054 ^ -2086947366, 9)),
                Float.intBitsToFloat(1845417659 - 715970235)
            )
        );
    public final Cls_366 id_8304 = new Cls_366(this, "Smoke Int".concat("ensity"), this::id_11581)
        .id_0154(Float.intBitsToFloat(391952012 - -644879937))
        .id_0155(Float.intBitsToFloat(845058152 - -232877976))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-317242999 ^ 539626821, 8)))
        .id_0157(1.0F);
    public final Cls_366 id_4006 = new Cls_366(this, "Smoke Speed", this::id_8071)
        .id_0154(Float.intBitsToFloat(-209758384 + 1238201725))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(987758942 ^ 113497684))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-667492028) ^ 476121725));
    public final List<Cls_567> Cls_768 = new ArrayList<>();
    public final Cls_020 id_11582 = new Cls_020();
    public final Cls_255<Cls_261> id_9889 = this::id_6176;
    public final Cls_255<Cls_024> id_9443 = this::Cls_662;
    public final Cls_255<Cls_657> id_8599 = this::id_11583;
    private static final int id_0781 = -1644194780;
    private static final int id_0678 = -1255328870;
    private static final int id_8022 = -401036243;
    private static final int id_11584 = 1515848526;
    private static final int teejy1w = -1907529358;
    private static final int jgqow6iy = 167981536;

    public TotemAnimationModule() {
        id_2747 = this;
        id_2747 = this;
    }



    @Override
    public void nt() {
        int var1 = -759179056;
        var1 = Integer.rotateLeft(var1 * -1093669881, 13) ^ -1536750556;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ -875144673;
        if ((var2 ^ var1) != -875144673) {
            int var10000 = (426345167 ^ var1) + 1460767858;
        }

        this.Cls_768.clear();
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = -314068213;
        var1 = Integer.rotateLeft(var1 * -1719742595, 14) ^ -270354759;
        int var2 = Integer.reverse(Integer.reverse(-1315622844 * -1882099243 + -1284911460 ^ var1));

        while (true) {
            var3 = ((var2 ^ var1) - -1284911460) * 1893220221;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -2099641504) {
                        int var81 = Integer.rotateLeft(-1758334592 ^ var1, 5) + 1399446971;
                        var2 = (int)(-434463366 * -1882099243 + -1284911460 ^ var1 ^ 5019286034907089199L ^ 5019286034907089199L);
                        var81 = Integer.rotateLeft(109727333 ^ var1, 3) - -820175498;
                        var81 = (int)(-4307446374349870257L ^ var1 ^ 4449700580301481376L);

                        try {
                            var3 -= 5;
                            if ((-788195816722086005L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = (-1315622844 * -1882099243 + -1284911460 ^ var1) + 222802683 - 222802683;
                        } catch (ArithmeticException var5) {
                            var2 = (int)(-1315622844 * -1882099243 + -1284911460 ^ var1 ^ -7643692684053557259L ^ -7643692684053557259L);
                        }

                        var3 -= 4;
                        continue;
                    }
                    break;
                case 1:
                    if (var3 == -1637697255) {
                        int var75 = Integer.rotateLeft(-1885924351 ^ var1, 4) + 1739131738;
                        var75 = (int)(5559054082587814735L ^ var1 ^ -8572457742240237670L);
                        var2 = (398853960 * -1882099243 + -1284911460 ^ var1) + 750496085 - 750496085;
                        var75 = Integer.rotateLeft(829476357 ^ var1, 9) - 17207766;
                        var75 = (int)(-882036782708495537L ^ var1 ^ 4395657384773044821L);
                        var75 = (int)(3813915624278255699L ^ var1 ^ 9037462651600487434L);
                        var2 = (-1315622844 * -1882099243 + -1284911460 ^ var1) + -1594892995 - -1594892995;
                        var3 += 3;
                        continue;
                    }

                    if (var3 == 1253008465) {
                        int var71 = (Integer.rotateLeft(265844605 ^ var1, 4) - -275507362) * 265844605;
                        var71 = (int)(-3644862078833595569L ^ var1 ^ 5760248071866300164L);
                        var2 = Integer.reverse(Integer.reverse(-784228445 * -1882099243 + -1284911460 ^ var1));
                        var71 = Integer.rotateLeft(724001097 ^ var1, 8) + 1042442002;
                        var71 = (int)(-1615156793551033521L ^ var1 ^ 7176630154674339578L);

                        try {
                            var3 += 4;
                            if ((2334866055108499523L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = Integer.reverse(Integer.reverse(-1315622844 * -1882099243 + -1284911460 ^ var1));
                        } catch (UnsupportedOperationException var8) {
                            var2 = (-1315622844 * -1882099243 + -1284911460 ^ var1) + -82717423 - -82717423;
                        }
                        continue;
                    }

                    int var69 = Integer.rotateLeft(1497270217 ^ var1, 14) + -756019054;
                    var69 = (int)(-7238364372474205361L ^ var1 ^ -5865794366190609719L);
                    break;
                case 2:
                    if (var3 == -1274704630) {
                        int var66 = Integer.rotateRight(2049044331 ^ var1, 18) + -830890704;
                        var2 = 2122396218 * -1882099243 + -1284911460 ^ var1 ^ -91070114 ^ -91070114;
                        var66 = Integer.rotateLeft(-2122357692 ^ var1, 3) - -1295334537;
                        var2 = Integer.reverse(Integer.reverse(-1315622844 * -1882099243 + -1284911460 ^ var1));
                        var66 = Integer.rotateRight(1679585954 ^ var1, 15) + 600801497;
                        var3 -= 5;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == 1229925763) {
                        int var61 = (Integer.rotateLeft(1849555669 ^ var1, 16) - 1574895366) * 1849555669;
                        var61 = (int)(-6012493621438911665L ^ var1 ^ 6098018043919135951L);
                        var2 = Integer.reverse(Integer.reverse(-176819901 * -1882099243 + -1284911460 ^ var1));
                        var61 = Integer.rotateRight(248355975 ^ var1, 4) - -817654892;
                        var61 = (int)(2459959254761175205L ^ var1 ^ -963340131862976106L);
                        var2 = 110641928 * -1882099243 + -1284911460 ^ var1 ^ 842605266 ^ 842605266;
                        var61 = (int)(2987981210382121970L ^ var1 ^ 2258603658424090431L);
                        var2 = (-1315622844 * -1882099243 + -1284911460 ^ var1) + 1281534644 - 1281534644;
                        var3 -= 4;
                        continue;
                    }

                    if (var3 == -1919577693) {
                        int var60 = (Integer.rotateLeft(1326568252 ^ var1, 12) - -1752812673) * 1326568253;
                        Cls_834.id_0022();
                        throw null;
                    }
                    break;
                case 4:
                    if (var3 == -181802036) {
                        int var58 = (Integer.rotateLeft(2123475548 ^ var1, 18) - 1476477023) * 2123475549;
                        var2 = (259860709 * -1882099243 + -1284911460 ^ var1) + 1055187518 - 1055187518;
                        var58 = Integer.rotateRight(-1086422546 ^ var1, 10) - 753883917;
                        var2 = (int)(-1315622844 * -1882099243 + -1284911460 ^ var1 ^ 910024532923676060L ^ 910024532923676060L);
                        var3 += 5;
                        continue;
                    }

                    if (var3 == -1315622844) {
                        int var55 = (Integer.rotateRight(943039282 ^ var1, 10) + -757308855) * 943039283;
                        if (!id_11585()) {
                            try {
                                var3++;
                                if ((3312688956582873767L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = (-1919577693 * -1882099243 + -1284911460 ^ var1) + -1163311540 - -1163311540;
                            } catch (IllegalArgumentException var9) {
                                var2 = (-1919577693 * -1882099243 + -1284911460 ^ var1) + -567853515 - -567853515;
                            }

                            var3 += 5;
                        } else {
                            var55 = (int)(-4946732828803016025L ^ var1 ^ -6623048553635194014L);
                            var2 = (1210712890 * -1882099243 + -1284911460 ^ var1) + 1928257864 - 1928257864;
                            var55 = (int)(-4155494691663833641L ^ var1 ^ -7908120809572916872L);
                            var2 = (int)(-1042377587 * -1882099243 + -1284911460 ^ var1 ^ 5372160423383282886L ^ 5372160423383282886L);
                            var3--;
                        }
                        continue;
                    }

                    int var54 = (Integer.rotateRight(-750869698 ^ var1, 13) - -1728879683) * -750869697;
                    break;
                case 5:
                    if (var3 == -350243939) {
                        int var52 = Integer.rotateLeft(-393951123 ^ var1, 16) - 745661550;
                        var52 = (int)(3041731092787030863L ^ var1 ^ 3589513051473836477L);

                        try {
                            var3--;
                            if ((-3730636855156150239L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(-1315622844 * -1882099243 + -1284911460 ^ var1));
                        } catch (NoSuchElementException var4) {
                            var2 = -1315622844 * -1882099243 + -1284911460 ^ var1 ^ 2062275784 ^ 2062275784;
                        }

                        var3 += 4;
                        continue;
                    }

                    if (var3 == 1017488269) {
                        int var49 = Integer.rotateLeft(99429804 ^ var1, 3) - -1139398897;
                        var2 = -656474246 * -1882099243 + -1284911460 ^ var1;
                        var49 = (Integer.rotateLeft(986389625 ^ var1, 10) + 586551778) * 986389625;
                        var49 = (int)(-542206274325648561L ^ var1 ^ -7351982243222889182L);

                        try {
                            var3 -= 2;
                            var2 = Integer.reverse(Integer.reverse(-1315622844 * -1882099243 + -1284911460 ^ var1));
                        } catch (ArithmeticException var6) {
                            var2 = (int)(-1315622844 * -1882099243 + -1284911460 ^ var1 ^ -338644181996354145L ^ -338644181996354145L);
                        }

                        var3++;
                        continue;
                    }

                    if (var3 == -1042377587) {
                        int var47 = Integer.rotateLeft(-1217129659 ^ var1, 9) - 996930710;
                        var47 = (int)(8486678871588268879L ^ var1 ^ -8682795933110811044L);
                        this.Cls_768.clear();
                        this.id_11582.id_0781();
                        id_10758.remove();
                        return;
                    }

                    if (var3 == -266442643) {
                        int var44 = Integer.rotateLeft(-65676087 ^ var1, 18) + -1962714222;
                        var44 = (int)(4514703544428063567L ^ var1 ^ 1772310601829830815L);
                        var2 = -1186755746 * -1882099243 + -1284911460 ^ var1 ^ -862437561 ^ -862437561;
                        var44 = (Integer.rotateRight(1346186107 ^ var1, 13) + -1144659168) * 1346186107;

                        try {
                            var3 -= 4;
                            if ((-5521790038018696103L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = (int)(-1315622844 * -1882099243 + -1284911460 ^ var1 ^ -2636589671034531315L ^ -2636589671034531315L);
                        } catch (UnsupportedOperationException var7) {
                            var2 = Integer.reverse(Integer.reverse(-1315622844 * -1882099243 + -1284911460 ^ var1));
                        }

                        var3 += 2;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == -977198513) {
                        int var40 = (Integer.rotateRight(39428926 ^ var1, 3) - 1295541181) * 39428927;
                        var2 = 1061048462 * -1882099243 + -1284911460 ^ var1 ^ 2026192217 ^ 2026192217;
                        var40 = (Integer.rotateLeft(934492337 ^ var1, 9) + -1022264150) * 934492337;
                        var40 = (int)(-792186530732643505L ^ var1 ^ -3429346967783192622L);
                        var2 = (int)(1971581397 * -1882099243 + -1284911460 ^ var1 ^ 8478019762592702755L ^ 8478019762592702755L);
                        var40 = (Integer.rotateLeft(625915316 ^ var1, 7) - -1998217209) * 625915317;
                        var2 = -1315622844 * -1882099243 + -1284911460 ^ var1 ^ 345196773 ^ 345196773;
                        var3 -= 4;
                        continue;
                    }

                    if (var3 == 795112279) {
                        int var38 = Integer.rotateLeft(-1287437532 ^ var1, 9) - -1182613353;
                        var2 = -73189879 * -1882099243 + -1284911460 ^ var1 ^ -698790055 ^ -698790055;
                        var38 = (Integer.rotateLeft(1212035996 ^ var1, 12) - -1008345313) * 1212035997;
                        var2 = (int)(-1315622844 * -1882099243 + -1284911460 ^ var1 ^ -5340396965322363365L ^ -5340396965322363365L);
                        var3 += 4;
                        continue;
                    }

                    int var10000 = (Integer.rotateRight(-1976209222 ^ var1, 4) + -1059699263) * -1976209221;
            }

            int var80 = Integer.rotateLeft(1033373696 ^ var1, 10) + 2043057979;
            var2 = -1315622844 * -1882099243 + -1284911460 ^ var1 ^ -1311802844 ^ -1311802844;
        }
    }

    public boolean id_9241() {
        try {
            int var1 = -183776164;
            var1 = Integer.rotateLeft(var1 * 644846357, 14) ^ 1300327783;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1402556390;
            if ((var2 ^ var1) != 1402556390) {
                int var10000 = (-1500347462 ^ var1) + -1997081534;
            }

            if ((663 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = this.id_4206.id_0343() != this.id_6419 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 63621;
        }

        return var6 != 0;
    }

    public boolean id_10325() {
        int var1 = -90012926;
        var1 = Integer.rotateLeft(var1 * 143378485, 6) ^ 1641937218;
        int var2 = var1 ^ 1427603597;
        if ((var2 ^ var1) != 1427603597) {
            int var10000 = (-1347091569 ^ var1) - -250224025;
        }

        return !this.id_8315();
    }

    public void id_6176(Cls_261 var1) {
        int var4 = -1779906966;
        var4 = Integer.rotateLeft(var4 * 1939360527, 25) ^ 2133529428;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ 1246410612;
        if ((var5 ^ var4) != 1246410612) {
            int var10000 = (-543002338 ^ var4) + 1722011694;
        }

        if (var1.id_1704() instanceof class_2663 var2 && var2.method_11470() == Integer.rotateLeft(2050272589 ^ 2050236749, 22)) {
            mc.execute(() -> this.id_6884(var2));
        }
    }

    private static Cls_743 id_6174(Cls_575 var0) {
        int var1 = 196781299;
        var1 = Integer.rotateLeft(var1 * 1566368657, 15) ^ -1666825645;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ -1021304134;
        if ((var2 ^ var1) != -1021304134) {
            int var10000 = (-929397175 ^ var1) + 438191931;
        }

        return var0.id_0343();
    }

    public boolean id_7837() {
        try {
            int var1 = -1316663152;
            var1 = Integer.rotateLeft(var1 * 676814463, 18) ^ -193145590;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
            int var2 = var1 ^ 904683240;
            if ((var2 ^ var1) != 904683240) {
                int var10000 = (-2073489800 ^ var1) - -1113430961;
            }

            if ((444 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return this.id_4206.id_0343() != this.id_6419;
    }

    public void id_10345() {
        int var1 = 0;
        int var4 = 0;
        int var2 = -538998300;
        var2 = Integer.rotateLeft(var2 * -375024977, 3) ^ -2045020779;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = 1451144479 + var2 + -1066214482 - -1066214482;

        while (true) {
            switch (var3 - var2) {
                case -2112030538:
                    int var76 = (Integer.rotateRight(-248001222 ^ var2, 17) + 975141185) * -248001221;
                    this.Cls_768.sort(java.util.Comparator.comparingLong(Cls_567::spawnTime));

                    try {
                        var4 += 4;
                        var3 = (int)(-1700373540 + var2 ^ 7093622285275428349L ^ 7093622285275428349L);
                    } catch (ArithmeticException var15) {
                        var3 = -1700373540 + var2 + -219762737 - -219762737;
                    }

                    var4--;
                    break;
                case -2001648163:
                    int var75 = Integer.rotateRight(-911922610 ^ var2, 12) - 1868414637;
                    this.Cls_768.sort(java.util.Comparator.comparingLong(Cls_567::spawnTime));
                    var3 = Integer.reverse(Integer.reverse(-1700373540 + var2));
                    var4 += 5;
                    break;
                case -1905639438:
                    int var74 = (Integer.rotateRight(1655614047 ^ var2, 15) - -142327620) * 1655614047;
                    this.Cls_768.removeFirst();
                    var3 = Integer.reverse(Integer.reverse(-1700373540 + var2));
                    var4--;
                    break;
                case -1810053698:
                    int var71 = Integer.rotateRight(-847336890 ^ var2, 12) - -424395339;
                    var3 = -1784780406 + var2 + 1872163659 - 1872163659;
                    var71 = (Integer.rotateLeft(-1826177003 ^ var2, 5) - -703667770) * -1826177003;
                    var71 = (int)(5878444532371352399L ^ var2 ^ 2387051950965853945L);
                    var3 = 1451144479 + var2 ^ -562521449 ^ -562521449;
                    var4 += 4;
                    break;
                case -1700373540:
                    int var68 = Integer.rotateRight(-1793619997 ^ var2, 5) + 305599416;
                    if (this.Cls_768.size() > var1) {
                        var3 = 1910953077 + var2 + 1462445792 - 1462445792;
                        var68 = Integer.rotateLeft(-562358619 ^ var2, 14) - -180003530;
                        var68 = (int)(2074392067023629135L ^ var2 ^ -8340522361430633406L);
                        var3 = Integer.reverse(Integer.reverse(-1905639438 + var2));
                    } else {
                        try {
                            var4--;
                            var3 = -494517692 + var2;
                        } catch (IllegalArgumentException var14) {
                            var3 = Integer.reverse(Integer.reverse(-494517692 + var2));
                        }

                        var4 -= 4;
                    }
                    break;
                case -1330136330:
                    int var65 = (Integer.rotateRight(-2144334410 ^ var2, 3) - -1976612795) * -2144334409;
                    var3 = Integer.reverse(Integer.reverse(-1096847312 + var2));
                    var65 = (Integer.rotateLeft(1942182513 ^ var2, 17) + 151360234) * 1942182513;
                    var65 = (int)(-5660474648705045681L ^ var2 ^ 1578655817852833586L);

                    try {
                        var4 += 4;
                        var3 = Integer.reverse(Integer.reverse(1451144479 + var2));
                    } catch (IllegalArgumentException var10) {
                        var3 = 1451144479 + var2 ^ -516504116 ^ -516504116;
                    }

                    var4 -= 2;
                    break;
                case -1163243082:
                    int var62 = (Integer.rotateLeft(1954765592 ^ var2, 17) + 541435683) * 1954765593;
                    var3 = -994416321 + var2 + -1669398328 - -1669398328;
                    var62 = Integer.rotateLeft(-1117053567 ^ var2, 10) + -195677734;
                    var62 = (int)(9212592133466549071L ^ var2 ^ -7347478643595455902L);

                    try {
                        if ((3869815630350292205L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = 1451144479 + var2 + -673340573 - -673340573;
                    } catch (ArithmeticException var7) {
                        var3 = 1451144479 + var2;
                    }
                    break;
                case -705517647:
                    int var61 = Integer.rotateRight(324479243 ^ var2, 5) + 1542166416;
                    throw null;
                case -494517692:
                    int var60 = Integer.rotateRight(1891323334 ^ var2, 17) - -1425274315;
                    return;
                case -143002150:
                    int var59 = Integer.rotateRight(-734856818 ^ var2, 13) - -1232480403;

                    try {
                        var3 = Integer.reverse(Integer.reverse(1451144479 + var2));
                    } catch (IllegalStateException var11) {
                        var3 = 1451144479 + var2;
                    }

                    var4 -= 5;
                    break;
                case -7454692:
                    int var55 = Integer.rotateLeft(135839877 ^ var2, 4) - -10686634;
                    var55 = (int)(-3843137594785993905L ^ var2 ^ 2305987157673130117L);
                    var3 = Integer.reverse(Integer.reverse(888552314 + var2));
                    var55 = (Integer.rotateLeft(1576322545 ^ var2, 14) + 1694603114) * 1576322545;
                    var55 = (int)(-6969764848723498161L ^ var2 ^ 3091865292649304925L);

                    try {
                        if ((-2244143749574266253L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = 1451144479 + var2;
                    } catch (NoSuchElementException var9) {
                        var3 = 1451144479 + var2 ^ -1765663279 ^ -1765663279;
                    }
                    break;
                case 318637039:
                    int var54 = (Integer.rotateLeft(416085588 ^ var2, 6) - 86995815) * 416085589;

                    try {
                        var4++;
                        if ((-2632810430192769117L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = 1451144479 + var2 ^ 662621732 ^ 662621732;
                    } catch (UnsupportedOperationException var6) {
                        var3 = (int)(1451144479 + var2 ^ -92938516447231758L ^ -92938516447231758L);
                    }

                    var4 -= 5;
                    break;
                case 588356380:
                    int var51 = (Integer.rotateLeft(-1807454051 ^ var2, 5) - -123256258) * -1807454051;
                    var51 = (int)(6266440710977022799L ^ var2 ^ 4625340965768986684L);
                    var3 = -2060763253 + var2;
                    var51 = Integer.rotateRight(1627759822 ^ var2, 15) - -1005808595;

                    try {
                        var4 += 2;
                        if ((8683880810276978587L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse(1451144479 + var2));
                    } catch (UnsupportedOperationException var8) {
                        var3 = 1451144479 + var2 + 1828921673 - 1828921673;
                    }

                    var4++;
                    break;
                case 942623267:
                    int var49 = Integer.rotateRight(1536420750 ^ var2, 14) - 457647469;
                    var1 = Math.max(1, Math.round(AutoMessageModule(this.id_6306)));
                    if (this.Cls_768.size() <= var1) {
                        try {
                            if ((1992093348046375487L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (int)(1714545713 + var2 ^ -1159992173339692431L ^ -1159992173339692431L);
                        } catch (IllegalArgumentException var16) {
                            var3 = Integer.reverse(Integer.reverse(1714545713 + var2));
                        }

                        var4 += 4;
                    } else {
                        var3 = -242655408 + var2 ^ 743189514 ^ 743189514;
                        var49 = (Integer.rotateLeft(-1762503560 ^ var2, 5) + 1270208963) * -1762503559;
                        var3 = -2112030538 + var2 ^ 1086541153 ^ 1086541153;
                        var4 -= 2;
                    }
                    break;
                case 1091657388:
                    int var46 = (Integer.rotateRight(-790254726 ^ var2, 13) + 1345151745) * -790254725;
                    var3 = 167596586 + var2 + -2015139432 - -2015139432;
                    var46 = Integer.rotateRight(-1159328409 ^ var2, 10) - -1506197836;
                    var3 = Integer.reverse(Integer.reverse(1451144479 + var2));
                    var46 = Integer.rotateLeft(1971582956 ^ var2, 17) - 1062773967;
                    var4 -= 3;
                    break;
                case 1404085638:
                    int var45 = (Integer.rotateLeft(-247558628 ^ var2, 17) - 988861599) * -247558627;

                    try {
                        var4 -= 3;
                        var3 = 1451144479 + var2 ^ 776029607 ^ 776029607;
                    } catch (IllegalArgumentException var12) {
                        var3 = 1451144479 + var2;
                    }

                    var4 -= 4;
                    break;
                case 1418068834:
                    int var41 = (Integer.rotateLeft(-1599136932 ^ var2, 7) - 2039607135) * -1599136931;
                    var3 = 52801684 + var2 + -509448549 - -509448549;
                    var41 = Integer.rotateRight(-1161364286 ^ var2, 10) + -1569310023;
                    var41 = (int)(774864022787025133L ^ var2 ^ 4612418658964977744L);
                    var3 = 1414407997 + var2 ^ 1774990760 ^ 1774990760;
                    var41 = (int)(-3381381758793793338L ^ var2 ^ 3105687739944275956L);
                    var3 = 1451144479 + var2 ^ -1258916711 ^ -1258916711;
                    var4 += 3;
                    break;
                case 1451144479:
                    int var38 = (Integer.rotateLeft(1528199384 ^ var2, 14) + 202785123) * 1528199385;
                    if (Cls_834.id_0025()) {
                        var38 = (int)(1188178148429214196L ^ var2 ^ 9081203747133033771L);
                        var3 = (int)(-432744793 + var2 ^ -1244420607344064842L ^ -1244420607344064842L);
                        var38 = (int)(1405769883432804633L ^ var2 ^ 7346883212529208021L);
                        var3 = -705517647 + var2;
                    } else {
                        var3 = 942623267 + var2;
                        var4 -= 2;
                    }
                    break;
                case 1454023560:
                    int var37 = (Integer.rotateLeft(117664688 ^ var2, 3) + -574117493) * 117664689;

                    try {
                        var4 += 2;
                        if ((-8782922585933832613L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = 1451144479 + var2 ^ -1238403879 ^ -1238403879;
                    } catch (IllegalArgumentException var5) {
                        var3 = Integer.reverse(Integer.reverse(1451144479 + var2));
                    }

                    var4++;
                    break;
                case 1506893174:
                    int var34 = (Integer.rotateLeft(50745084 ^ var2, 3) - 1646342079) * 50745085;
                    var3 = Integer.reverse(Integer.reverse(44218139 + var2));
                    var34 = (Integer.rotateRight(962558742 ^ var2, 10) - -152205595) * 962558743;
                    var34 = (int)(3118652278324730463L ^ var2 ^ -6484519668439975074L);
                    var3 = 1451144479 + var2;
                    break;
                case 1700771576:
                    int var33 = (Integer.rotateRight(-1930658021 ^ var2, 4) + 352387968) * -1930658021;

                    try {
                        var4 += 2;
                        if ((-4556497150514340687L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.reverse(Integer.reverse(1451144479 + var2));
                    } catch (ArithmeticException var13) {
                        var3 = 1451144479 + var2 + -935384537 - -935384537;
                    }

                    var4++;
                    break;
                case 1714545713:
                    int var32 = Integer.rotateRight(464639683 ^ var2, 6) + 1592172760;
                    return;
                default:
                    int var10000 = (Integer.rotateLeft(240737717 ^ var2, 4) - -1053820890) * 240737717;
                    var10000 = (int)(-3680580504335881393L ^ var2 ^ 1900663191209784326L);
                    var3 = 1451144479 + var2 ^ 980746009 ^ 980746009;
            }
        }
    }

    public Cls_385 id_6130(class_742 var1) {
        int var3 = 2036315609;
        var3 = Integer.rotateLeft(var3 * -1778386897, 21) ^ 180480884;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 6);
        int var4 = var3 ^ -548599323;
        if ((var4 ^ var3) != -548599323) {
            int var10000 = (-1508721604 ^ var3) - 2060826418;
        }

        if (var1 == mc.field_1724) {
            return Cls_385.id_6679;
        }

        boolean var2 = id_11587().getFriendManager().id_0177(id_1753(var1).getString());
        return var2 ? Cls_385.id_1220 : Cls_385.id_1640;
    }

    public void id_8796(Cls_567 var1, float var2) {
        id_10758.set(new Cls_488(this, var1, var2));
    }

    public boolean Cls_403() {
        int var1 = -1036204570;
        var1 = Integer.rotateLeft(var1 * -1950480585, 7) ^ -2113122084;
        int var2 = var1 ^ 402589194;
        if ((var2 ^ var1) != 402589194) {
            int var10000 = (-708590612 ^ var1) - 1539979045;
        }

        return !this.id_3168();
    }

    public boolean id_4385() {
        int var1 = 339595910;
        var1 = Integer.rotateLeft(var1 * 1277378481, 13) ^ -470117226;
        int var2 = var1 ^ -1807861201;
        if ((var2 ^ var1) != -1807861201) {
            int var10000 = (-2147227479 ^ var1) - -877183947;
        }

        int var4 = !this.id_8314() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 26989;
        }

        return var4 != 0;
    }

    private static void id_6439(class_1007 var0, class_742 var1, class_10055 var2, float var3) {
        int var4 = -545992224;
        var4 = Integer.rotateLeft(var4 * 1706049411, 18) ^ 1614833489;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        var4 = Float.floatToIntBits(var3) ^ var4;
        int var5 = var4 ^ -2060727072;
        if ((var5 ^ var4) != -2060727072) {
            int var10000 = (1516182784 ^ var4) - -148253662;
        }

        var0.method_62604(var1, var2, var3);
    }

    private static float AutoMessageModule(Cls_366 var0) {
        int var1 = Cls_434.id_7431(-1249859516);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ 1002904169;
        if ((var2 ^ var1) != 1002904169) {
            int var10000 = Integer.rotateLeft(-1907903955 ^ var1, 4) - 1057764014;
            var10000 = (int)(5545369371889953615L ^ var1 ^ -4228735901641395141L);
        }

        return var0.id_0175();
    }

    public void Cls_072(class_1297 var1) {
        int var8 = -323462993;
        var8 = Integer.rotateLeft(var8 * -1306959873, 21) ^ -1656719000;
        var8 = System.identityHashCode(this) ^ var8;
        int var9 = var8 ^ -1906804723;
        if ((var9 ^ var8) != -1906804723) {
            int var10000 = (1658855586 ^ var8) - 486094409;
        }

        if (!Cls_834.id_0021()) {
            id_5628();
            throw null;
        }

        if (var1 instanceof class_742 var2 && mc.field_1687 != null && mc.field_1724 != null) {
            Cls_385 var3 = this.id_6130(var2);
            if (var3 != Cls_385.id_6679 || this.id_7601.id_0179() && (this.id_11357.id_0179() || id_9960(mc.field_1690) != class_5498.field_26664)) {
                if (var3 != Cls_385.id_1220 || this.Cls_459.id_0179()) {
                    if (var3 != Cls_385.id_1640 || this.id_11456.id_0179()) {
                        if (Cls_158(mc.method_1561(), var2) instanceof class_1007 var5) {
                            class_10055 var6 = var5.method_62608();
                            id_6439(var5, var2, var6, 1.0F);
                            class_243 var7 = new class_243(var6.field_53325, var6.field_53326, var6.field_53327);
                            this.id_11588(var6);
                            this.Cls_768.add(new Cls_567(var2, var5, var6, var7, var3, var2.method_5477().getString(), System.currentTimeMillis(), this.Cls_768.size()));
                            id_11589(this);
                        }
                    }
                }
            }
        }
    }

    public void Cls_662(Cls_024 var1) {
        try {
            int var11 = -708844930;
            var11 = Integer.rotateLeft(var11 * 1093463989, 15) ^ 1918120903;
            var11 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var11, 28);
            int var12 = var11 ^ 1150888546;
            if ((var12 ^ var11) != 1150888546) {
                int var10000 = (-1859729380 ^ var11) - -1210553584;
            }

            if ((634 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var13) {
            throw null;
        }

        if (mc.field_1724 == null) {
            this.Cls_768.clear();
        } else {
            long var2 = System.currentTimeMillis();
            long var4 = this.id_11590();
            double var6 = this.id_11576.id_0175() * this.id_11576.id_0175();
            class_243 var8 = mc.field_1724.method_19538();
            Iterator var9 = this.Cls_768.iterator();

            while (var9.hasNext()) {
                Cls_567 var10 = (Cls_567)var9.next();
                if (var2 - var10.spawnTime() >= var4 || var10.position().method_1025(var8) > var6) {
                    var9.remove();
                }
            }

            this.id_10345();
        }
    }

    private static String id_8076(String var0, int var1, int var2, int var3) {
        int var6 = Cls_434.id_7431(603790035);
        var6 = Integer.rotateRight(var2 ^ var6, 15);
        int var7 = var6 ^ -507773612;
        if ((var7 ^ var6) != -507773612) {
            int var10000 = Integer.rotateRight(-1035540601 ^ var6, 11) - -1963743084;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1418757283) + var2 ^ var5 * -2108216105) ^ id_0781) + id_0678);
        }

        return new String(var4);
    }

    public boolean id_8071() {
        int var1 = -1141744211;
        var1 = Integer.rotateLeft(var1 * 1961074207, 7) ^ 576378219;
        int var2 = var1 ^ 1625247867;
        if ((var2 ^ var1) != 1625247867) {
            int var10000 = (-617804330 ^ var1) + 1840372113;
        }

        return !this.id_8314();
    }

    public boolean id_9690() {
        int var1 = -1475983517;
        var1 = Integer.rotateLeft(var1 * 1514696925, 10) ^ 2052402490;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1667655103;
        if ((var2 ^ var1) != 1667655103) {
            int var10000 = (-882892068 ^ var1) - 1149945321;
        }

        return !this.id_8316();
    }

    public boolean id_6506() {
        int var1 = -1616776527;
        var1 = Integer.rotateLeft(var1 * 17017971, 23) ^ 1305642577;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 680807330;
        if ((var2 ^ var1) != 680807330) {
            int var10000 = (-1221215981 ^ var1) + 1632276372;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_8333();
        }
    }

    private static boolean id_6499(TotemAnimationModule var0) {
        int var1 = -1409953825;
        var1 = Integer.rotateLeft(var1 * 261675655, 14) ^ -1818387158;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 1218711051;
        if ((var2 ^ var1) != 1218711051) {
            int var10000 = (-481181228 ^ var1) + 381449374;
        }

        return var0.id_3168();
    }

    private static CallSite kdj2in3qukbdg(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ teejy1w ^ var1.hashCode()) + var5 + jgqow6iy + var8 ^ teejy1w, 28) + jgqow6iy);
            }

            String[] var9 = elgaxd91f(new String(var7));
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

    public boolean id_10573() {
        int var1 = -1267436808;
        var1 = Integer.rotateLeft(var1 * 1321960277, 17) ^ 1694044763;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -42198815;
        if ((var2 ^ var1) != -42198815) {
            int var10000 = (1225288217 ^ var1) - -396689765;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_7601.id_0179();
    }

    private static CallSite id_11591(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -659140349;
            var15 = Integer.rotateLeft(var15 * -159888827, 13) ^ -1048983253;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1014857499;
            if ((var16 ^ var15) != -1014857499) {
                int var10000 = (456446438 ^ var15) - 980156698;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_8022 ^ var1.hashCode()) + var5 + id_11584 + var8 ^ id_8022, 17) + id_11584);
            }

            String[] var9 = id_11592(new String(var7));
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

    public static TotemAnimationModule id_0928() {
        int var0 = 193527877;
        var0 = Integer.rotateLeft(var0 * -327153991, 27) ^ -1411365487;
        int var1 = var0 ^ 1438702621;
        if ((var1 ^ var0) != 1438702621) {
            int var10000 = (1581898840 ^ var0) - -1927420058;
        }

        return id_2747;
    }

    public boolean id_11574() {
        int var1 = 1299825057;
        var1 = Integer.rotateLeft(var1 * 1942462723, 13) ^ 1750645958;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ 1298431866;
        if ((var2 ^ var1) != 1298431866) {
            int var10000 = (1949403 ^ var1) + 723648175;
        }

        return this.id_4206.id_0343() != this.id_6419;
    }

    public boolean id_11573() {
        int var1 = 480736620;
        var1 = Integer.rotateLeft(var1 * -123117785, 7) ^ -1121552294;
        int var2 = var1 ^ -365875919;
        if ((var2 ^ var1) != -365875919) {
            int var10000 = (-157919139 ^ var1) - -1805719013;
        }

        return this.id_4206.id_0343() != this.id_4475;
    }

    public boolean id_2989() {
        int var1 = -1615227830;
        var1 = Integer.rotateLeft(var1 * -458863153, 19) ^ 92233802;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -1125396699;
        if ((var2 ^ var1) != -1125396699) {
            int var10000 = (592599919 ^ var1) - 238911540;
        }

        int var5 = !this.id_3168() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 35205;
        }

        return var5 != 0;
    }

    public boolean id_11577() {
        int var1 = Cls_434.id_7431(-1937012929);
        int var2 = var1 ^ 655990241;
        if ((var2 ^ var1) != 655990241) {
            int var10000 = (Integer.rotateRight(-1416488226 ^ var1, 8) - -888217571) * -1416488225;
        }

        return !this.id_8316();
    }

    public boolean id_7591() {
        int var1 = 1016741592;
        var1 = Integer.rotateLeft(var1 * -898664535, 23) ^ 2089379321;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ 303878546;
        if ((var2 ^ var1) != 303878546) {
            int var10000 = (780595018 ^ var1) + -81146592;
        }

        return !this.id_8306();
    }

    public boolean id_5922() {
        int var1 = Cls_434.id_7431(848834242);
        int var2 = var1 ^ 813881486;
        if ((var2 ^ var1) != 813881486) {
            int var10000 = Integer.rotateLeft(35321420 ^ var1, 3) - 1168208495;
        }

        return !this.id_8315();
    }

    public boolean id_11579() {
        int var1 = 659878933;
        var1 = Integer.rotateLeft(var1 * -1154720653, 17) ^ -1362642639;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ 832668473;
        if ((var2 ^ var1) != 832668473) {
            int var10000 = (385185580 ^ var1) + 771430807;
        }

        int var5 = !this.id_8315() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 22800;
        }

        return var5 != 0;
    }

    public boolean id_11580() {
        int var1 = 749885759;
        var1 = Integer.rotateLeft(var1 * 1414734653, 16) ^ 987700962;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 745164749;
        if ((var2 ^ var1) != 745164749) {
            int var10000 = (14161650 ^ var1) + -605749149;
        }

        int var5 = !this.id_8315() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 30419;
        }

        return var5 != 0;
    }

    public boolean id_11578() {
        int var1 = -593640744;
        var1 = Integer.rotateLeft(var1 * -1353198481, 18) ^ -814560746;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2014221799;
        if ((var2 ^ var1) != -2014221799) {
            int var10000 = (1533847745 ^ var1) + -1369415519;
        }

        return !this.id_8311();
    }

    public boolean id_4096() {
        try {
            int var1 = 676762083;
            var1 = Integer.rotateLeft(var1 * -858551587, 14) ^ 871681305;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
            int var2 = var1 ^ -67780557;
            if ((var2 ^ var1) != -67780557) {
                int var10000 = (-744271408 ^ var1) - 2127086025;
            }

            if ((772 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_8333();
        }
    }

    public boolean id_11581() {
        int var1 = 1468129743;
        var1 = Integer.rotateLeft(var1 * -1677919165, 16) ^ -856597534;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 260538479;
        if ((var2 ^ var1) != 260538479) {
            int var10000 = (1476813216 ^ var1) - -1379400098;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_8314();
        }
    }

    public void id_11583(Cls_657 var1) {
        int var20 = 1211854211;
        var20 = Integer.rotateLeft(var20 * -695680451, 16) ^ 389409232;
        var20 = Integer.rotateLeft(System.identityHashCode(this) ^ var20, 21);
        var20 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var20;
        int var21 = var20 ^ 1316008545;
        if ((var21 ^ var20) != 1316008545) {
            int var10000 = (105635810 ^ var20) + -1526938404;
        }

        if (!this.Cls_768.isEmpty() && mc.field_1773 != null) {
            class_243 var2 = mc.field_1773.method_19418().method_19326();
            class_4598 var3 = mc.method_22940().method_23000();
            long var4 = System.currentTimeMillis();
            long var6 = this.id_11590();

            for (Cls_567 var9 : List.copyOf(this.Cls_768)) {
                float var10 = var9.alphaFactor(var4, var6, this.id_0835.id_0175());
                if (!(var10 <= Float.intBitsToFloat(Integer.rotateLeft(467674886 ^ 1799611707, 12)))) {
                    float var11 = (float)(var4 - var9.spawnTime()) / Float.intBitsToFloat(462030619 ^ 1609565979);
                    float var12 = class_3532.method_15363((float)(var4 - var9.spawnTime()) / (float)var6, 0.0F, 1.0F);
                    double var13 = this.id_9274.id_0175() * var11;
                    double var15 = Math.sin(
                            var12
                                * Double.longBitsToDouble(-4547544391604889444L ^ -9157294123544857212L)
                                * Double.longBitsToDouble(-8210418133727705746L ^ -3598732115300317842L)
                        )
                        * this.id_4207.id_0175();
                    float var17 = this.id_7674.id_0175()
                        * (Float.intBitsToFloat(Integer.reverse(1977036838) ^ 1534667041) + id_9124(var12) * Float.intBitsToFloat(1108694491 ^ 2134278865));
                    int var18 = this.id_4903.id_0179() ? -917126504 + 932855384 : mc.method_1561().method_23839(var9.player(), var1.id_0333());
                    var1.id_0335().method_22903();
                    var1.id_0335()
                        .method_22904(
                            var9.position().field_1352 - var2.field_1352,
                            var9.position().field_1351 + var13 + var15 - var2.field_1351,
                            var9.position().field_1350 - var2.field_1350
                        );
                    if (this.id_3092.id_0175() != 0.0F) {
                        var1.id_0335().method_22907(class_7833.field_40716.rotationDegrees(var11 * this.id_3092.id_0175()));
                    }

                    if (var17 != 1.0F) {
                        var1.id_0335().method_22905(var17, var17, var17);
                    }

                    this.id_8796(var9, var10);

                    try {
                        var9.renderer().method_4054(var9.state(), var1.id_0335(), var3, var18);
                    } finally {
                        this.id_10530();
                        var1.id_0335().method_22909();
                    }
                }
            }

            var3.method_22993();
        }
    }

    public void id_11588(class_10055 var1) {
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
        if (!this.id_4747.id_0179()) {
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

    public static Cls_488 id_6221() {
        return (Cls_488)id_10758.get();
    }

    public void id_10530() {
        id_10758.remove();
    }

    public static int id_11593(int var0) {
        try {
            int var2 = 1371299530;
            var2 = Integer.rotateLeft(var2 * -1703516237, 20) ^ 1648264417;
            var2 = var0 ^ var2;
            int var3 = var2 ^ -1085708533;
            if ((var3 ^ var2) != -1085708533) {
                int var10000 = (-285918783 ^ var2) - -1528272488;
            }

            if ((630 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        Cls_488 var1 = (Cls_488)id_10758.get();
        return var1 == null ? var0 : id_11594(var1, var0);
    }

    public static boolean id_7748() {
        Cls_488 var0 = (Cls_488)id_10758.get();
        return var0 != null && var0.id_8320();
    }

    public Cls_349 id_8312(Cls_567 var1) {
        try {
            int var3 = 2055433375;
            var3 = Integer.rotateLeft(var3 * -542336177, 11) ^ -1920671597;
            var3 = System.identityHashCode(this) ^ var3;
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            int var4 = var3 ^ 224858767;
            if ((var4 ^ var3) != 224858767) {
                int var10000 = (2011463184 ^ var3) + -599111566;
            }

            if ((233 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_0396();
        }

        if (this.id_4206.id_0343() == this.id_5282) {
            return Cls_312.AutoToolModule();
        }

        if (id_8671(this.id_4206) == this.id_4475) {
            return id_11595(this.id_11358);
        }

        return switch (id_9677(var1).ordinal()) {
            case 0 -> this.id_0918.id_0337();
            case 1 -> Cls_672(this.id_11516);
            case 2 -> this.id_11575.id_0337();
            default -> throw new MatchException(null, null);
        };
    }

    public static boolean id_8386() {
        return id_10758.get() != null;
    }

    public void id_5881(class_4587 var1, class_591 var2, class_10055 var3) {
        Cls_488 var4 = (Cls_488)id_10758.get();
        if (var4 != null && var4.id_8305()) {
            this.id_11582.id_0751(var1, var2, var4);
        }
    }

    public static class_1921 id_11596(class_2960 var0, class_1921 var1) {
        Cls_488 var2 = (Cls_488)id_10758.get();
        return var2 == null ? var1 : var2.id_8323(var0, var1);
    }

    public boolean id_8316() {
        int var1 = 1745111814;
        var1 = Integer.rotateLeft(var1 * -1880416999, 7) ^ -278437385;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -1633190433;
        if ((var2 ^ var1) != -1633190433) {
            int var10000 = (-157075751 ^ var1) - -2136785817;
        }

        return id_9893(this.Cls_742) == this.id_0927;
    }

    public boolean id_3854() {
        try {
            int var1 = 2126174617;
            var1 = Integer.rotateLeft(var1 * -840153723, 9) ^ -741408058;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 12);
            int var2 = var1 ^ 781888933;
            if ((var2 ^ var1) != 781888933) {
                int var10000 = (1344304188 ^ var1) + 1576695384;
            }

            if ((864 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return id_11597(this.Cls_742) == this.id_11572;
    }

    public boolean id_8333() {
        try {
            int var1 = -1137593531;
            var1 = Integer.rotateLeft(var1 * -1520529401, 3) ^ 319925551;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
            int var2 = var1 ^ 841759097;
            if ((var2 ^ var1) != 841759097) {
                int var10000 = (-1910666692 ^ var1) + 880301034;
            }

            if ((488 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return this.Cls_742.id_0343() == this.id_10468;
    }

    public boolean id_8314() {
        int var1 = 216032426;
        var1 = Integer.rotateLeft(var1 * 738197191, 18) ^ -450430119;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1646918602;
        if ((var2 ^ var1) != -1646918602) {
            int var10000 = (-1858707300 ^ var1) - -463802165;
        }

        return this.Cls_742.id_0343() == this.Cls_218;
    }

    public boolean id_3168() {
        try {
            int var1 = -967630169;
            var1 = Integer.rotateLeft(var1 * -784522437, 6) ^ 711764598;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1908779259;
            if ((var2 ^ var1) != -1908779259) {
                int var10000 = (1214870946 ^ var1) - -668823673;
            }

            if ((785 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return this.id_3854() || this.id_8333() || this.id_8315() || this.id_8314();
    }

    public int id_11590() {
        int var1 = -1863136011;
        var1 = Integer.rotateLeft(var1 * 388454601, 24) ^ 1724223886;
        int var2 = var1 ^ -1839072382;
        if ((var2 ^ var1) != -1839072382) {
            int var10000 = (43202423 ^ var1) - -775648766;
        }

        return Math.max(1, Math.round(id_11598(this.id_7734) * Float.intBitsToFloat(-250820887 ^ -1250507031)));
    }

    public static float id_9124(float var0) {
        try {
            int var2 = -1642017363;
            var2 = Integer.rotateLeft(var2 * 1220587111, 24) ^ -524477915;
            int var3 = var2 ^ -557507269;
            if ((var3 ^ var2) != -557507269) {
                int var10000 = (1088802966 ^ var2) + -2056902402;
            }

            if ((686 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        float var1 = class_3532.method_15363(var0, 0.0F, 1.0F);
        return 1.0F - (float)Math.pow(1.0F - var1, id_11599(-6254686067266122894L ^ -1640748249025049742L));
    }

    public void id_6884(class_2663 var1) {
        int var3 = 1098442080;
        var3 = Integer.rotateLeft(var3 * 1361753601, 9) ^ 1011506144;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 1152591253;
        if ((var4 ^ var3) != 1152591253) {
            int var10000 = (97239285 ^ var3) - 133709653;
        }

        if (mc.field_1687 != null) {
            class_1297 var2 = var1.method_11469(mc.field_1687);
            if (var2 != null) {
                this.Cls_072(var2);
            }
        }
    }

    public boolean id_8311() {
        int var1 = 575750539;
        var1 = Integer.rotateLeft(var1 * -1016570247, 13) ^ -859822688;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -222582625;
        if ((var2 ^ var1) != -222582625) {
            int var10000 = (-789911276 ^ var1) + 1460573380;
        }

        if (id_3273()) {
            throw null;
        } else {
            return id_6174(this.Cls_742) == this.id_9270;
        }
    }

    public boolean id_8306() {
        int var1 = Cls_434.id_7431(-809881771);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ 1515317176;
        if ((var2 ^ var1) != 1515317176) {
            int var10000 = Integer.rotateLeft(-1779709715 ^ var1, 5) - 736818158;
            var10000 = (int)(6294174998434474831L ^ var1 ^ 3517455457435845475L);
        }

        if (!Cls_834.id_0021()) {
            id_11600();
            throw null;
        } else {
            return this.id_8316() || id_6499(this) || this.id_8311();
        }
    }

    private static boolean id_11585() {
        int var0 = -676022395;
        var0 = Integer.rotateLeft(var0 * -145383313, 13) ^ 757479334;
        int var1 = var0 ^ -1508607948;
        if ((var1 ^ var0) != -1508607948) {
            int var10000 = (1906364337 ^ var0) + -703892001;
        }

        return Cls_834.id_0021();
    }

    public boolean id_8315() {
        int var1 = -1264656330;
        var1 = Integer.rotateLeft(var1 * -609159753, 19) ^ -1438360251;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -218963699;
        if ((var2 ^ var1) != -218963699) {
            int var10000 = (1181483323 ^ var1) - 201089009;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.Cls_742.id_0343() == this.id_3223;
        }
    }

    private static void id_5628() {
        int var0 = Cls_434.id_7431(-445862362);
        int var1 = var0 ^ -768649388;
        if ((var1 ^ var0) != -768649388) {
            int var10000 = (Integer.rotateRight(927201650 ^ var0, 9) + -1248275447) * 927201651;
        }

        Cls_834.id_0022();
    }

    private static class_5498 id_9960(class_315 var0) {
        int var1 = 942981296;
        var1 = Integer.rotateLeft(var1 * -341364417, 19) ^ -533417457;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ -2014451464;
        if ((var2 ^ var1) != -2014451464) {
            int var10000 = (-1076287416 ^ var1) - -914813176;
        }

        return var0.method_31044();
    }

    private static Cls_349 Cls_672(Cls_208 var0) {
        int var1 = 1375887466;
        var1 = Integer.rotateLeft(var1 * -397732219, 25) ^ -1220080579;
        int var2 = var1 ^ 1889809497;
        if ((var2 ^ var1) != 1889809497) {
            int var10000 = (581325875 ^ var1) + -720473283;
        }

        return var0.id_0337();
    }

    private static Cls_743 id_9893(Cls_575 var0) {
        int var1 = 1847031676;
        var1 = Integer.rotateLeft(var1 * -1446009675, 10) ^ -594881024;
        int var2 = var1 ^ -1869242444;
        if ((var2 ^ var1) != -1869242444) {
            int var10000 = (-24975160 ^ var1) + -70968065;
        }

        return var0.id_0343();
    }

    private static double id_11599(long var0) {
        int var2 = -1157820127;
        var2 = Integer.rotateLeft(var2 * -2019961009, 3) ^ 943582636;
        var2 = Integer.rotateRight((int)var0 ^ var2, 15);
        int var3 = var2 ^ -922918038;
        if ((var3 ^ var2) != -922918038) {
            int var10000 = (1912631883 ^ var2) - -338302234;
        }

        return Double.longBitsToDouble(var0);
    }

    private static boolean id_3273() {
        int var0 = Cls_434.id_7431(1744377420);
        int var1 = var0 ^ 1659564301;
        if ((var1 ^ var0) != 1659564301) {
            int var10000 = Integer.rotateLeft(85190465 ^ var0, 3) + -1580818406;
            var10000 = (int)(-4061884591318439089L ^ var0 ^ 8036817683502080659L);
        }

        return Cls_834.id_0025();
    }

    private static float id_11598(Cls_366 var0) {
        int var1 = Cls_434.id_7431(-1116901889);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ -173418003;
        if ((var2 ^ var1) != -173418003) {
            int var10000 = (Integer.rotateRight(1220850706 ^ var1, 12) + -735089303) * 1220850707;
        }

        return var0.id_0175();
    }

    private static void id_11600() {
        int var0 = 1805525620;
        var0 = Integer.rotateLeft(var0 * 2022156035, 4) ^ -573949162;
        int var1 = var0 ^ 1961092144;
        if ((var1 ^ var0) != 1961092144) {
            int var10000 = (528336452 ^ var0) - 708658811;
        }

        Cls_834.id_0022();
    }

    private static Cls_385 id_9677(Cls_567 var0) {
        int var1 = -741813678;
        var1 = Integer.rotateLeft(var1 * 652709725, 13) ^ 2098967716;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 12);
        int var2 = var1 ^ 689479026;
        if ((var2 ^ var1) != 689479026) {
            int var10000 = (-87011552 ^ var1) - -1013710248;
        }

        return var0.target();
    }

    private static String[] elgaxd91f(String var0) {
        return var0.split("\u0005\u0016", -1);
    }

    private static String[] id_11592(String var0) {
        int var5 = 1163835480;
        var5 = Integer.rotateLeft(var5 * -1802617859, 24) ^ 1043155367;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -1988516321;
        if ((var6 ^ var5) != -1988516321) {
            int var10000 = (-869851577 ^ var5) - -1676492352;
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

    private static void id_11589(TotemAnimationModule var0) {
        int var1 = Cls_434.id_7431(-1167190325);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -162384019;
        if ((var2 ^ var1) != -162384019) {
            int var10000 = Integer.rotateRight(1279009190 ^ var1, 12) - 1067823701;
        }

        var0.id_10345();
    }

    private static Comparator id_11586(ToLongFunction var0) {
        int var1 = 1530262041;
        var1 = Integer.rotateLeft(var1 * -160837957, 11) ^ 1648717029;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -758333153;
        if ((var2 ^ var1) != -758333153) {
            int var10000 = (-1980157178 ^ var1) - -824474884;
        }

        return Comparator.comparingLong(var0);
    }

    private static Cls_743 id_11597(Cls_575 var0) {
        int var1 = -238553509;
        var1 = Integer.rotateLeft(var1 * -1136425605, 24) ^ -29082868;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 566355865;
        if ((var2 ^ var1) != 566355865) {
            int var10000 = (-804908606 ^ var1) - 1236083203;
        }

        return var0.id_0343();
    }

    private static Moondlc id_11587() {
        int var0 = Cls_434.id_7431(-528645069);
        int var1 = var0 ^ 1916086265;
        if ((var1 ^ var0) != 1916086265) {
            int var10000 = Integer.rotateRight(-1840733238 ^ var0, 5) + -1154911055;
        }

        return Moondlc.getInstance();
    }

    private static class_2561 id_1753(class_742 var0) {
        int var1 = Cls_434.id_7431(1255659754);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 90029500;
        if ((var2 ^ var1) != 90029500) {
            int var10000 = (Integer.rotateRight(1334469974 ^ var1, 12) - -1507859291) * 1334469975;
        }

        return var0.method_5477();
    }

    private static Cls_349 id_11595(Cls_208 var0) {
        int var1 = -578287119;
        var1 = Integer.rotateLeft(var1 * -1621337921, 15) ^ -1275227072;
        int var2 = var1 ^ -1110996212;
        if ((var2 ^ var1) != -1110996212) {
            int var10000 = (1615823613 ^ var1) + 2106086677;
        }

        return var0.id_0337();
    }

    private static class_897 Cls_158(class_898 var0, class_1297 var1) {
        int var2 = 368535197;
        var2 = Integer.rotateLeft(var2 * -638518613, 24) ^ 813422578;
        int var3 = var2 ^ -1171878277;
        if ((var3 ^ var2) != -1171878277) {
            int var10000 = (-1345197850 ^ var2) + -1795959348;
        }

        return var0.method_3953(var1);
    }

    private static Cls_743 id_8671(Cls_575 var0) {
        int var1 = -1922311800;
        var1 = Integer.rotateLeft(var1 * -874934195, 10) ^ 669949704;
        int var2 = var1 ^ 865734188;
        if ((var2 ^ var1) != 865734188) {
            int var10000 = (-1091446876 ^ var1) - -2042903520;
        }

        return var0.id_0343();
    }

    private static void id_0396() {
        int var0 = Cls_434.id_7431(-587706340);
        int var1 = var0 ^ -1019639192;
        if ((var1 ^ var0) != -1019639192) {
            int var10000 = (Integer.rotateLeft(532798068 ^ var0, 6) - -589884601) * 532798069;
        }

        Cls_834.id_0022();
    }

    private static int id_11594(Cls_488 var0, int var1) {
        int var2 = -266388405;
        var2 = Integer.rotateLeft(var2 * 1019946503, 13) ^ -805870242;
        int var3 = var2 ^ 1413916911;
        if ((var3 ^ var2) != 1413916911) {
            int var10000 = (-1537633116 ^ var2) - 1392790638;
        }

        return var0.id_8307(var1);
    }
}
