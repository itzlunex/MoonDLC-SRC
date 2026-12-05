package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1799;
import net.minecraft.class_1829;
import net.minecraft.class_1835;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import net.minecraft.class_9362;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hitbox", category = ModuleCategory.id_2772, desc = "Expands targeting bounds with reach-safe aim correction")
public final class HitboxModule extends ModuleBase {
    private static final float id_2543 = 0.4F;
    private static final long id_3023 = 1000L;
    private static final double id_3024 = 0.1;
    private static HitboxModule id_3025;
    private final Cls_575 id_3026 = new Cls_575(this, "Target Scope");
    private final Cls_743 id_3027 = new Cls_743(this.id_3026, "Players").id_1416();
    private final Cls_743 id_3028 = new Cls_743(this.id_3026, "Creatures");
    private final Cls_743 id_3029 = new Cls_743(this.id_3026, "Any Living");
    private final Cls_214 id_2874 = new Cls_214(this, "Combat Item Check").id_0305(false);
    private final Cls_214 id_3030 = new Cls_214(this, "Protected Pl".concat("ayers Only"), this::id_3031).id_0305(false);
    private final Cls_214 id_3032 = new Cls_214(this, "Remember Struck Target").id_0305(false);
    private final Cls_366 id_3033 = new Cls_366(this, "Targe".concat("t Memory"), this::id_3034)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(1148730011) ^ -1715724766))
        .id_0156(Float.intBitsToFloat(Integer.reverse(9684217) ^ -1608267520))
        .id_0157(Float.intBitsToFloat(1038971543 - -38964585));
    private final Cls_214 id_3035 = new Cls_214(this, "Concealed Debug Box").id_0305(false);
    private final Cls_214 id_3036 = new Cls_214(this, "Suppress Exten".concat("ded Indicator")).id_0305(true);
    private final Cls_214 id_3037 = new Cls_214(this, "Preset Expansion").id_0305(true);
    private final Cls_366 id_2007 = new Cls_366(this, "Preset Amount", this::id_3038)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-132709932 + 1196385426))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(2005580463 ^ -300737274, 19)))
        .id_0157(Float.intBitsToFloat(1204309745 + -150700580));
    private final Cls_366 id_3039 = new Cls_366(this, "Adjustabl".concat("e Amount"), this.id_3037::id_0179)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(1369409259 + -285810821))
        .id_0156(Float.intBitsToFloat(Integer.reverse(869981887) ^ -1070098687))
        .id_0157(Float.intBitsToFloat(1618896464 + -565287299));
    private final Cls_366 id_2545 = new Cls_366(this, "Adjustment".concat(" Floor"), this.id_3037::id_0179)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(479834169 + 548609172))
        .id_0157(0.0F);
    private final Cls_366 id_3040 = new Cls_366(this, "Adjustment Ceiling", this.id_3037::id_0179)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1960645776 ^ 1960667792, 15)))
        .id_0155(Float.intBitsToFloat(680884370 - -402714068))
        .id_0156(Float.intBitsToFloat(707454085 + 329377864))
        .id_0157(Float.intBitsToFloat(-740199227 + 1811424469));
    private final Cls_366 id_3041 = new Cls_366(this, "Adjustment Increment", this.id_3037::id_0179)
        .id_0154(Float.intBitsToFloat(1399724082 ^ 1847776511))
        .id_0155(Float.intBitsToFloat(-1848370711 + -1389631977))
        .id_0156(Float.intBitsToFloat(2120758369 - 1092315028))
        .id_0157(Float.intBitsToFloat(-1064984690 + 2101816639));
    private final Cls_214 id_3042 = new Cls_214(this, "Debug Box Tr".concat("ansition")).id_0305(true);
    private final Cls_366 id_0223 = new Cls_366(this, "Transition Re".concat("sponsiveness"), this::id_0135)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(1304543065 - 206683993))
        .id_0156(Float.intBitsToFloat(-2005315187 - 1232687501))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-60360965) ^ -1615894977));
    private final Cls_095 id_3043 = new Cls_095(this, "Grow Key");
    private final Cls_095 id_3044 = new Cls_095(this, "Shrink Key");
    private final Cls_095 id_3045 = new Cls_095(this, "Restore Key");
    private final Cls_214 id_3046 = new Cls_214(this, "Reset While Using").id_0305(true);
    private final Cls_214 id_3047 = new Cls_214(this, "Server Bo".concat("x Correction")).id_0305(true);
    private final Cls_575 id_3048 = new Cls_575(this, "Correction".concat(" Profile"), this::id_3049);
    private final Cls_743 id_3050 = new Cls_743(this.id_3048, "Smooth Pull").id_1416();
    private final Cls_743 id_3051 = new Cls_743(this.id_3048, "Humani".concat("zed Pull"));
    private final Cls_366 id_3052 = new Cls_366(this, "Correctio".concat("n Scan Range"), this::id_3053)
        .id_0154(Float.intBitsToFloat(Integer.reverse(-28381976) ^ 1467445887))
        .id_0155(Float.intBitsToFloat(1128034312 + -35418120))
        .id_0156(Float.intBitsToFloat(-1363682267 + -1874320421))
        .id_0157(Float.intBitsToFloat(Integer.reverse(278580697) ^ -619489016));
    private final Cls_366 id_3054 = new Cls_366(this, "Correction Pull", this::id_3055)
        .id_0154(Float.intBitsToFloat(1166956864 - 130124915))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(777683437 ^ 320228640))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1598152114 ^ -1819449947, 19)));
    private final Cls_366 id_3056 = new Cls_366(this, "Correction".concat(" Tracking"), this::id_3057)
        .id_0154(Float.intBitsToFloat(1413788433 - 376956484))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(-2135971681 - 1130552274))
        .id_0157(Float.intBitsToFloat(1309763633 - 246926999));
    private final Cls_214 id_3058 = new Cls_214(this, "Server R".concat("each Guard")).id_0305(true);
    private final Cls_366 id_3059 = new Cls_366(this, "Accepted ".concat("Server Reach"), this::id_3060)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1234179586) ^ 1071117933))
        .id_0156(Float.intBitsToFloat(991689676 + 17292094))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-123265372 ^ -125925571, 30)));
    private final Cls_214 id_3061 = new Cls_214(this, "Animate Rejected Hit", this::Cls_702).id_0305(true);
    private class_1309 id_3062;
    private long id_3063;
    private boolean id_3064;
    private float id_1156;
    private long id_3065;
    private boolean id_3066;
    private class_1309 id_3067;
    private long id_3068;
    private float id_3069;
    private float Cls_018;
    private boolean id_3070;
    private boolean Cls_161;
    private boolean id_3071;
    private boolean id_3072;
    private final Cls_255<Cls_024> id_3073 = this::id_3074;
    private final Cls_255<Cls_055> id_3075 = this::NoWebModule;
    private static final int id_3076 = 1174262794;
    private static final int id_3077 = -1455799186;
    private static final int id_3078 = -1544942330;
    private static final int Cls_666 = 435821400;
    private static final int wqdxd04u = -630143530;
    private static final int zvkb0y2qr2cm = -397922236;

    public HitboxModule() {
        id_3025 = this;
    }



    @Override
    public void nt() {
        int var1 = -903232945;
        var1 = Integer.rotateLeft(var1 * -1287775947, 10) ^ 167923656;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ -1891931943;
        if ((var2 ^ var1) != -1891931943) {
            int var10000 = (1158851222 ^ var1) - -329355402;
        }

        this.id_3079();
        this.id_3080();
        this.id_3081();
        id_3082(this);
        Cls_021(this);
    }

    @Override
    public void nc() {
        try {
            int var1 = -1585514386;
            var1 = Integer.rotateLeft(var1 * 155722349, 22) ^ -1113871487;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 8);
            int var2 = var1 ^ 2123059262;
            if ((var2 ^ var1) != 2123059262) {
                int var10000 = (-537548720 ^ var1) - -988122040;
            }

            if ((983 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (id_3083()) {
            throw null;
        }

        id_3084(this);
        id_3085(this);
        this.id_3081();
        this.id_3086();
        this.id_3064 = false;
    }

    private boolean id_3087(class_1309 var1) {
        int var3 = -633941725;
        var3 = Integer.rotateLeft(var3 * 1243306027, 11) ^ -635938441;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 978074691;
        if ((var4 ^ var3) != 978074691) {
            int var10000 = (-528814752 ^ var3) + -670959252;
        }

        if (this.id_3088(var1) && (!this.id_2874.id_0179() || this.id_3089())) {
            return this.id_3032.id_0179() && var1 != this.id_3062 ? false : !(var1 instanceof class_1657 var2 && this.id_3030.id_0179() && !this.id_3090(var2));
        } else {
            return false;
        }
    }

    private void id_3091() {
        boolean var1 = false;
        boolean var2 = false;
        boolean var3 = false;
        float var4 = 0.0F;
        float var5 = 0.0F;
        int var8 = 0;
        int var6 = 1718994321;
        var6 = Integer.rotateLeft(var6 * -1351275381, 4) ^ 1315525700;
        int var7 = Integer.reverse(Integer.reverse(-1951036981 * -369482171 + 559096840 ^ var6));

        while (true) {
            switch (((var7 ^ var6) - 559096840) * 548011149) {
                case -2092367147:
                    int var88 = (Integer.rotateRight(548786751 ^ var6, 7) - -94235428) * 548786751;
                    var7 = Integer.reverse(Integer.reverse(-1251821523 * -369482171 + 559096840 ^ var6));
                    var88 = (Integer.rotateRight(844545691 ^ var6, 9) + 484357120) * 844545691;

                    try {
                        var8 += 2;
                        if ((8687616896262443019L ^ var6 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var7 = Integer.reverse(Integer.reverse(-1951036981 * -369482171 + 559096840 ^ var6));
                    } catch (ArithmeticException var12) {
                        var7 = -1951036981 * -369482171 + 559096840 ^ var6;
                    }

                    var8 -= 5;
                    break;
                case -2087851458:
                    int var87 = Integer.rotateRight(573677539 ^ var6, 7) + 677379000;

                    try {
                        if ((2634425773364091455L ^ var6 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var7 = -1951036981 * -369482171 + 559096840 ^ var6 ^ 1648801163 ^ 1648801163;
                    } catch (IllegalArgumentException var13) {
                        var7 = -1951036981 * -369482171 + 559096840 ^ var6 ^ -1131528250 ^ -1131528250;
                    }

                    var8++;
                    break;
                case -1970596579:
                    int var84 = Integer.rotateRight(-430327326 ^ var6, 15) + -382000743;
                    var84 = (int)(-4419276120868421890L ^ var6 ^ -2675038977683478394L);
                    var7 = (int)(1217064530 * -369482171 + 559096840 ^ var6 ^ -696727770188687429L ^ -696727770188687429L);
                    var84 = (int)(-2704867095867651829L ^ var6 ^ 4475145258198374717L);
                    var7 = (int)(-1951036981 * -369482171 + 559096840 ^ var6 ^ 2461542026545924195L ^ 2461542026545924195L);
                    var8 += 3;
                    break;
                case -1951036981:
                    int var82 = (Integer.rotateRight(-12229385 ^ var6, 18) - -305866460) * -12229385;
                    var1 = this.id_3092(this.id_3043);
                    var2 = this.id_3092(this.id_3044);
                    var3 = this.id_3092(this.id_3045);
                    if (this.id_3037.id_0179()) {
                        var7 = -889034578 * -369482171 + 559096840 ^ var6 ^ 197787065 ^ 197787065;
                        var82 = (Integer.rotateLeft(1310855960 ^ var6, 12) + 2055073571) * 1310855961;
                        var8 += 3;
                    } else {
                        try {
                            var8++;
                            if ((5736907678414619983L ^ var6 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var7 = 1850735715 * -369482171 + 559096840 ^ var6;
                        } catch (UnsupportedOperationException var22) {
                            var7 = 1850735715 * -369482171 + 559096840 ^ var6 ^ -1025727978 ^ -1025727978;
                        }

                        var8 += 2;
                    }
                    break;
                case -1716494919:
                    int var81 = (Integer.rotateRight(945779547 ^ var6, 10) + -672360640) * 945779547;
                    var7 = -1951036981 * -369482171 + 559096840 ^ var6;
                    var8 += 5;
                    break;
                case -1247993584:
                    int var80 = (Integer.rotateRight(-1971917222 ^ var6, 4) + -926647263) * -1971917221;
                    this.id_3039.id_2628(Math.min(var5, this.id_3039.id_0175() + this.id_3041.id_0175()));

                    try {
                        if ((5041646545936852345L ^ var6 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var7 = (2122446533 * -369482171 + 559096840 ^ var6) + 448783796 - 448783796;
                    } catch (UnsupportedOperationException var15) {
                        var7 = 2122446533 * -369482171 + 559096840 ^ var6 ^ -1939983354 ^ -1939983354;
                    }

                    var8++;
                    break;
                case -894690980:
                    int var78 = (Integer.rotateLeft(-262651651 ^ var6, 17) - 520977886) * -262651651;
                    var78 = (int)(3669007355516087119L ^ var6 ^ 2373541152083789828L);
                    this.id_3039.id_2628(Float.intBitsToFloat(Integer.reverse(-567587927) ^ -1424090954));
                    var7 = -889034578 * -369482171 + 559096840 ^ var6 ^ -1224008502 ^ -1224008502;
                    var8 += 5;
                    break;
                case -889034578:
                    int var77 = (Integer.rotateRight(-462412070 ^ var6, 15) + -1376627807) * -462412069;
                    this.Cls_161 = var1;
                    this.id_3071 = var2;
                    this.id_3072 = var3;
                    return;
                case -546438221:
                    int var74 = Integer.rotateLeft(-1555275219 ^ var6, 7) - -895647058;
                    var74 = (int)(7061305635523324751L ^ var6 ^ 7300479144427089452L);
                    var7 = Integer.reverse(Integer.reverse(-1347468909 * -369482171 + 559096840 ^ var6));
                    var74 = Integer.rotateRight(-342815549 ^ var6, 16) + -1964102952;

                    try {
                        var8 -= 2;
                        if ((-481542993249578485L ^ var6 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var7 = Integer.reverse(Integer.reverse(-1951036981 * -369482171 + 559096840 ^ var6));
                    } catch (ArithmeticException var14) {
                        var7 = Integer.reverse(Integer.reverse(-1951036981 * -369482171 + 559096840 ^ var6));
                    }
                    break;
                case -531995122:
                    int var73 = (Integer.rotateLeft(66507128 ^ var6, 3) + 2134965443) * 66507129;
                    if (!this.Cls_161) {
                        var7 = (int)(-1247993584 * -369482171 + 559096840 ^ var6 ^ 383483149901753843L ^ 383483149901753843L);
                        var8 += 2;
                    } else {
                        var7 = Integer.reverse(Integer.reverse(2122446533 * -369482171 + 559096840 ^ var6));
                        var8 -= 4;
                    }
                    break;
                case -478393572:
                    int var68 = Integer.rotateLeft(-1612070647 ^ var6, 6) + 1638661970;
                    var68 = (int)(6727092738205215567L ^ var6 ^ 2528915339228026727L);
                    var7 = -1528402342 * -369482171 + 559096840 ^ var6;
                    var68 = Integer.rotateLeft(900901773 ^ var6, 9) - -2063571634;
                    var68 = (int)(-648512092200703153L ^ var6 ^ -715928192292469807L);
                    var7 = (-121686397 * -369482171 + 559096840 ^ var6) + 2020007817 - 2020007817;
                    var68 = Integer.rotateLeft(1507547372 ^ var6, 14) - -437427249;
                    var7 = (int)(-1951036981 * -369482171 + 559096840 ^ var6 ^ -8908075517431898144L ^ -8908075517431898144L);
                    var8 -= 3;
                    break;
                case -83085987:
                    int var65 = Integer.rotateLeft(987991360 ^ var6, 10) + 636205563;
                    if (!this.id_3072) {
                        var65 = (int)(-7518461647124696108L ^ var6 ^ -2261335035740257661L);
                        var7 = (int)(1003735701 * -369482171 + 559096840 ^ var6 ^ -415323777427862240L ^ -415323777427862240L);
                        var65 = (int)(-1008369276515753558L ^ var6 ^ -1763070145482044974L);
                        var7 = (-894690980 * -369482171 + 559096840 ^ var6) + -1302586936 - -1302586936;
                        var8 += 4;
                    } else {
                        try {
                            if ((-4993418738564127151L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = -889034578 * -369482171 + 559096840 ^ var6 ^ -769646321 ^ -769646321;
                        } catch (IllegalStateException var16) {
                            var7 = (int)(-889034578 * -369482171 + 559096840 ^ var6 ^ -6745722038170291335L ^ -6745722038170291335L);
                        }

                        var8 += 4;
                    }
                    break;
                case 29397949:
                    int var64 = (Integer.rotateRight(-1546544737 ^ var6, 7) - -625002116) * -1546544737;
                    if (!var3) {
                        try {
                            var8 += 5;
                            if ((-2640237432887436847L ^ var6 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var7 = (-889034578 * -369482171 + 559096840 ^ var6) + -1481927781 - -1481927781;
                        } catch (UnsupportedOperationException var21) {
                            var7 = (-889034578 * -369482171 + 559096840 ^ var6) + 1822156347 - 1822156347;
                        }
                    } else {
                        var7 = (int)(755509633 * -369482171 + 559096840 ^ var6 ^ 482569345324004799L ^ 482569345324004799L);
                    }
                    break;
                case 294402545:
                    int var59 = (Integer.rotateRight(54506015 ^ var6, 3) - 1762930940) * 54506015;
                    var7 = Integer.reverse(Integer.reverse(-837746439 * -369482171 + 559096840 ^ var6));
                    var59 = Integer.rotateLeft(1846007245 ^ var6, 16) - 1464894222;
                    var59 = (int)(-6001754657010685105L ^ var6 ^ 761252485485098171L);
                    var7 = -1951036981 * -369482171 + 559096840 ^ var6;
                    var59 = (Integer.rotateLeft(507279189 ^ var6, 6) - -1380969850) * 507279189;
                    var59 = (int)(-2553864897304401073L ^ var6 ^ 5737730073729438924L);
                    var8 -= 5;
                    break;
                case 343635309:
                    int var56 = (Integer.rotateLeft(1712208500 ^ var6, 15) - 1612100423) * 1712208501;
                    if (this.id_3071) {
                        try {
                            var8 -= 2;
                            if ((-1406742065951474959L ^ var6 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var7 = (29397949 * -369482171 + 559096840 ^ var6) + -95744772 - -95744772;
                        } catch (NoSuchElementException var20) {
                            var7 = (29397949 * -369482171 + 559096840 ^ var6) + 11099685 - 11099685;
                        }

                        var8 -= 5;
                    } else {
                        var56 = (int)(3424289638104709356L ^ var6 ^ -585412823320890662L);
                        var7 = Integer.reverse(Integer.reverse(-1223671602 * -369482171 + 559096840 ^ var6));
                        var56 = (int)(319612777671891446L ^ var6 ^ 86044678097184015L);
                        var7 = (int)(2057158910 * -369482171 + 559096840 ^ var6 ^ -2081229104610182838L ^ -2081229104610182838L);
                        var8++;
                    }
                    break;
                case 523331820:
                    int var55 = (Integer.rotateRight(-999656457 ^ var6, 11) - -851334620) * -999656457;

                    try {
                        var8 += 5;
                        var7 = (int)(-1951036981 * -369482171 + 559096840 ^ var6 ^ -1667277627714020059L ^ -1667277627714020059L);
                    } catch (UnsupportedOperationException var10) {
                        var7 = (int)(-1951036981 * -369482171 + 559096840 ^ var6 ^ 7983155558649874530L ^ 7983155558649874530L);
                    }

                    var8 += 4;
                    break;
                case 755509633:
                    int var52 = (Integer.rotateRight(781448818 ^ var6, 8) + -1471645943) * 781448819;
                    if (this.id_3072) {
                        try {
                            var8++;
                            if ((3037898029639809111L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = -889034578 * -369482171 + 559096840 ^ var6;
                        } catch (IllegalStateException var17) {
                            var7 = -889034578 * -369482171 + 559096840 ^ var6 ^ -1979658274 ^ -1979658274;
                        }

                        var8 -= 5;
                    } else {
                        var7 = -2113845562 * -369482171 + 559096840 ^ var6;
                        var52 = (Integer.rotateLeft(582687061 ^ var6, 7) - 956674182) * 582687061;
                        var52 = (int)(-2303108076450550961L ^ var6 ^ -7809097605400990270L);
                        var7 = -894690980 * -369482171 + 559096840 ^ var6;
                        var8 -= 4;
                    }
                    break;
                case 879497449:
                    int var50 = (Integer.rotateLeft(313193589 ^ var6, 5) - 1192311142) * 313193589;
                    var50 = (int)(-3451909848427074737L ^ var6 ^ 5323398908011351521L);

                    try {
                        var8 -= 4;
                        if ((-5983575352616427209L ^ var6 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var7 = -1951036981 * -369482171 + 559096840 ^ var6 ^ 1647217042 ^ 1647217042;
                    } catch (IllegalStateException var11) {
                        var7 = (int)(-1951036981 * -369482171 + 559096840 ^ var6 ^ 5518333432420589617L ^ 5518333432420589617L);
                    }

                    var8 += 4;
                    break;
                case 1850735715:
                    int var49 = (Integer.rotateRight(25671711 ^ var6, 3) - 869067516) * 25671711;
                    var4 = Math.min(this.id_2545.id_0175(), this.id_3040.id_0175());
                    var5 = Math.max(this.id_2545.id_0175(), this.id_3040.id_0175());
                    if (var1) {
                        try {
                            if ((-181240591159969005L ^ var6 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var7 = Integer.reverse(Integer.reverse(-531995122 * -369482171 + 559096840 ^ var6));
                        } catch (NoSuchElementException var19) {
                            var7 = (-531995122 * -369482171 + 559096840 ^ var6) + 1797098407 - 1797098407;
                        }

                        var8++;
                    } else {
                        try {
                            var8 -= 3;
                            if ((-8524787427129017383L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = 2122446533 * -369482171 + 559096840 ^ var6;
                        } catch (IllegalStateException var18) {
                            var7 = 2122446533 * -369482171 + 559096840 ^ var6 ^ 11759476 ^ 11759476;
                        }
                    }
                    break;
                case 1866689817:
                    int var47 = (Integer.rotateLeft(-665757743 ^ var6, 14) + 909590922) * -665757743;
                    var47 = (int)(1937667057375308623L ^ var6 ^ 1056238261077907478L);
                    var7 = -1951036981 * -369482171 + 559096840 ^ var6;
                    var8--;
                    break;
                case 1945320633:
                    int var45 = (Integer.rotateLeft(-1025679463 ^ var6, 11) + -1658047806) * -1025679463;
                    var45 = (int)(31509409760078671L ^ var6 ^ 2177634568293166350L);

                    try {
                        var8 += 4;
                        if ((7725599776187228961L ^ var6 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var7 = -1951036981 * -369482171 + 559096840 ^ var6;
                    } catch (ArithmeticException var9) {
                        var7 = -1951036981 * -369482171 + 559096840 ^ var6;
                    }

                    var8 -= 2;
                    break;
                case 2057158910:
                    int var43 = Integer.rotateRight(-506233406 ^ var6, 15) + 1559878073;
                    this.id_3039.id_2628(Math.max(var4, this.id_3039.id_0175() - this.id_3041.id_0175()));
                    var7 = (int)(-578415235 * -369482171 + 559096840 ^ var6 ^ 70817653568013372L ^ 70817653568013372L);
                    var43 = Integer.rotateRight(-2020700498 ^ var6, 3) - 1856038477;
                    var7 = Integer.reverse(Integer.reverse(29397949 * -369482171 + 559096840 ^ var6));
                    var8++;
                    break;
                case 2112663598:
                    int var40 = (Integer.rotateRight(876406290 ^ var6, 9) + 1472035689) * 876406291;
                    var40 = (int)(6974111860679391570L ^ var6 ^ -656940641757729725L);
                    var7 = 1634433494 * -369482171 + 559096840 ^ var6 ^ -1564092308 ^ -1564092308;
                    var40 = (int)(-884737309388249353L ^ var6 ^ 7873796771095792288L);
                    var7 = Integer.reverse(Integer.reverse(-1951036981 * -369482171 + 559096840 ^ var6));
                    var8 -= 2;
                    break;
                case 2122446533:
                    int var36 = Integer.rotateLeft(718954121 ^ var6, 8) + 885985746;
                    var36 = (int)(-1699844202779317425L ^ var6 ^ 2024512180962491648L);
                    if (!var2) {
                        var7 = Integer.reverse(Integer.reverse(-1099218758 * -369482171 + 559096840 ^ var6));
                        var36 = Integer.rotateLeft(1294731653 ^ var6, 12) - 1555220054;
                        var36 = (int)(-8097850670581486769L ^ var6 ^ -5620348186498911508L);
                        var7 = (29397949 * -369482171 + 559096840 ^ var6) + 487463762 - 487463762;
                        var8--;
                    } else {
                        var7 = (343635309 * -369482171 + 559096840 ^ var6) + -845456897 - -845456897;
                        var8 -= 3;
                    }
                    break;
                default:
                    int var10000 = Integer.rotateLeft(674884396 ^ var6, 8) - -480175729;
                    var7 = (-1951036981 * -369482171 + 559096840 ^ var6) + -1194171190 - -1194171190;
            }
        }
    }

    private static CallSite rtrni42u(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ wqdxd04u ^ var1.hashCode()) + var5 + zvkb0y2qr2cm + var8 ^ wqdxd04u, 7) + zvkb0y2qr2cm
                );
            }

            String[] var9 = y0jw5jmnnk(new String(var7));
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

    private static CallSite id_3093(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1380596455;
            var15 = Integer.rotateLeft(var15 * 544479273, 6) ^ -1179618691;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 10);
            int var16 = var15 ^ 1759881233;
            if ((var16 ^ var15) != 1759881233) {
                int var10000 = (984584950 ^ var15) - 568812286;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_3078 ^ var1.hashCode() ^ var5 + Cls_666 + var8 * -4291647) + id_3078) ^ Cls_666);
            }

            String[] var9 = id_3094(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private boolean id_3031() {
        int var1 = -615343121;
        var1 = Integer.rotateLeft(var1 * 1386984519, 26) ^ -533147813;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 808944709;
        if ((var2 ^ var1) != 808944709) {
            int var10000 = (-345694294 ^ var1) - -1994796469;
        }

        return this.id_3028.id_0328();
    }

    private boolean id_3038() {
        int var1 = -1754728617;
        var1 = Integer.rotateLeft(var1 * 667563043, 27) ^ -1017322788;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -268307412;
        if ((var2 ^ var1) != -268307412) {
            int var10000 = (1734935419 ^ var1) - -419533568;
        }

        return !this.id_3037.id_0179();
    }

    private boolean id_3034() {
        int var1 = -1567257013;
        var1 = Integer.rotateLeft(var1 * 1357371757, 11) ^ 1133035800;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ -62570111;
        if ((var2 ^ var1) != -62570111) {
            int var10000 = (1590742986 ^ var1) - 599151708;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_3032.id_0179();
        }
    }

    private static boolean id_3095(HitboxModule var0, class_1309 var1) {
        int var2 = 2071271026;
        var2 = Integer.rotateLeft(var2 * -1428368425, 4) ^ -1595408950;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -634503362;
        if ((var3 ^ var2) != -634503362) {
            int var10000 = (-1587861172 ^ var2) + 1459002436;
        }

        return var0.id_3087(var1);
    }

    public float id_3096(class_1297 var1) {
        int var3 = Cls_268.id_3097(444586540);
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 15);
        int var4 = var3 ^ 1257189267;
        if ((var4 ^ var3) != 1257189267) {
            int var10000 = (Integer.rotateRight(1351677375 ^ var3, 13) - -974429860) * 1351677375;
        }

        return id_3098(this) && !this.id_3064 && var1 instanceof class_1309 var2 && this.id_3087(var2) ? this.id_3099() : 0.0F;
    }

    public static HitboxModule id_3100() {
        int var0 = Cls_268.id_3097(908969768);
        int var1 = var0 ^ 1537772376;
        if ((var1 ^ var0) != 1537772376) {
            int var10000 = (Integer.rotateLeft(1837452400 ^ var0, 16) + 1199694027) * 1837452401;
        }

        return id_3025;
    }

    private static boolean id_3101(HitboxModule var0, class_1309 var1) {
        int var2 = 1633473649;
        var2 = Integer.rotateLeft(var2 * -1346049785, 6) ^ -372552316;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 17);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -482273505;
        if ((var3 ^ var2) != -482273505) {
            int var10000 = (-2111978642 ^ var2) - 539246733;
        }

        return var0.id_3102(var1);
    }

    private static void id_3082(HitboxModule var0) {
        int var1 = Cls_268.id_3097(-334004070);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ 251783908;
        if ((var2 ^ var1) != 251783908) {
            int var10000 = (Integer.rotateRight(-485070210 ^ var1, 15) - -2079030147) * -485070209;
        }

        var0.id_3086();
    }

    private boolean id_0135() {
        int var1 = Cls_268.id_3097(2125731605);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1561909025;
        if ((var2 ^ var1) != 1561909025) {
            int var10000 = (Integer.rotateLeft(598523956 ^ var1, 7) - 1447617927) * 598523957;
        }

        return !this.id_3042.id_0179();
    }

    private boolean id_3060() {
        int var1 = -485327316;
        var1 = Integer.rotateLeft(var1 * -119231357, 18) ^ 695871922;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2033928769;
        if ((var2 ^ var1) != -2033928769) {
            int var10000 = (1708575635 ^ var1) + 2011966718;
        }

        return !this.id_3058.id_0179();
    }

    private boolean id_3057() {
        int var1 = -1613793323;
        var1 = Integer.rotateLeft(var1 * 649925959, 12) ^ 1333249717;
        int var2 = var1 ^ 33909125;
        if ((var2 ^ var1) != 33909125) {
            int var10000 = (-1647698352 ^ var1) - -1502751047;
        }

        return !this.id_3047.id_0179();
    }

    private boolean id_3053() {
        int var1 = -243430320;
        var1 = Integer.rotateLeft(var1 * -1544055813, 4) ^ 782867694;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1777117527;
        if ((var2 ^ var1) != 1777117527) {
            int var10000 = (-1735318265 ^ var1) - -1228074641;
        }

        return !this.id_3047.id_0179();
    }

    private boolean id_3049() {
        int var1 = 1120336802;
        var1 = Integer.rotateLeft(var1 * -1552490949, 16) ^ 1293726247;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1031312644;
        if ((var2 ^ var1) != -1031312644) {
            int var10000 = (-2143186594 ^ var1) - -1848418853;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_3047.id_0179();
    }

    private boolean id_3055() {
        try {
            int var1 = 2021568634;
            var1 = Integer.rotateLeft(var1 * -1949871035, 21) ^ -767796411;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1428613263;
            if ((var2 ^ var1) != -1428613263) {
                int var10000 = (-760764661 ^ var1) - -1247111216;
            }

            if ((962 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_3047.id_0179();
    }

    private void NoWebModule(Cls_055 var1) {
        int var2 = 2009351352;
        var2 = Integer.rotateLeft(var2 * -515146013, 4) ^ -1529551835;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 986594781;
        if ((var3 ^ var2) != 986594781) {
            int var10000 = (1292532069 ^ var2) - -664017003;
        }

        this.id_3103();
    }

    public void id_3104(class_1297 var1) {
        try {
            int var3 = 743682223;
            var3 = Integer.rotateLeft(var3 * -1578229853, 13) ^ -1123768822;
            var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 11);
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            int var4 = var3 ^ -400428764;
            if ((var4 ^ var3) != -400428764) {
                int var10000 = (-999145077 ^ var3) - -481863808;
            }

            if ((299 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (id_3105()) {
            throw null;
        }

        if (Cls_680(this) && this.id_3032.id_0179() && var1 instanceof class_1309 var2 && this.id_3088(var2)) {
            this.id_3062 = var2;
            this.id_3063 = System.currentTimeMillis() + Math.round(id_3106(this.id_3033) * Float.intBitsToFloat(Integer.rotateLeft(-750477488 ^ 658808792, 23)));
        }
    }

    private boolean Cls_702() {
        int var1 = Cls_268.id_3097(1131357611);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1120075386;
        if ((var2 ^ var1) != 1120075386) {
            int var10000 = (Integer.rotateLeft(28171217 ^ var1, 3) + 946552202) * 28171217;
            var10000 = (int)(-4386657854894576817L ^ var1 ^ 1632699013381237743L);
        }

        return !this.id_3058.id_0179() && !this.id_3047.id_0179();
    }

    public class_238 id_3107(class_1297 var1, class_238 var2, float var3) {
        try {
            int var6 = -485290507;
            var6 = Integer.rotateLeft(var6 * 1437411251, 3) ^ -1082700300;
            var6 = System.identityHashCode(this) ^ var6;
            var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
            int var7 = var6 ^ 519431901;
            if ((var7 ^ var6) != 519431901) {
                int var10000 = (-35198168 ^ var6) + 819901973;
            }

            if ((422 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var2 != null && this.id_0007() && !this.id_3035.id_0179() && var1 instanceof class_1309 var4 && id_3108(this, var4)) {
            if (!this.id_3066) {
                this.id_3066 = true;
                this.id_1156 = 0.0F;
                this.id_3065 = System.nanoTime();
            }

            float var5 = this.id_3064 ? 0.0F : id_3109(this);
            this.id_3110(var5);
            return this.id_1156 <= Float.intBitsToFloat(Integer.reverse(-505988755) ^ -1907532656) ? var2 : id_3111(var2, this.id_1156);
        } else {
            return var2;
        }
    }

    private void id_3074(Cls_024 var1) {
        int var4 = 0;
        int var2 = -189796912;
        var2 = Integer.rotateLeft(var2 * 1570491491, 27) ^ 390730480;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = Integer.reverse(Integer.reverse(var2 ^ -1866098150));

        while (true) {
            var4 = var3 ^ var2;
            if (var4 == -460579214) {
                int var10000 = Integer.rotateRight(-307650685 ^ var2, 16) + -873992168;
                if (mc.field_1687 == null) {
                    try {
                        var4 += 5;
                        if ((4989160080235203405L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = var2 ^ -283823458 ^ -1512262497 ^ -1512262497;
                    } catch (ArithmeticException var12) {
                        var3 = (var2 ^ -283823458) + 1906960944 - 1906960944;
                    }
                } else {
                    var10000 = (int)(6970481654477794323L ^ var2 ^ -4813031067462046551L);
                    var3 = (int)(var2 ^ -19423953 ^ -6522731177984163784L ^ -6522731177984163784L);
                    var10000 = (int)(1234238600442156564L ^ var2 ^ 4008004037592977296L);
                    var3 = (int)(var2 ^ -1513884603 ^ -2768692670993293734L ^ -2768692670993293734L);
                    var4 += 3;
                }
            } else if (var4 != 1549627891) {
                switch (var4) {
                    case -1923718385:
                        int var70 = Integer.rotateLeft(-1474726299 ^ var2, 8) - 1601369462;
                        var70 = (int)(7686475062174870351L ^ var2 ^ 5602622084908415110L);
                        var3 = var2 ^ 1457485665 ^ -1734754509 ^ -1734754509;
                        var70 = (Integer.rotateRight(-819875942 ^ var2, 12) + 426894049) * -819875941;
                        var3 = var2 ^ 515872622;
                        var70 = (Integer.rotateLeft(-1550181959 ^ var2, 7) + -737755998) * -1550181959;
                        var70 = (int)(7001047398979267407L ^ var2 ^ -7892414198507278464L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1866098150));
                        var4 -= 3;
                        break;
                    case -1866098150:
                        int var66 = (Integer.rotateLeft(1133503417 ^ var2, 11) + 852112034) * 1133503417;
                        var66 = (int)(-9134059239238210737L ^ var2 ^ 7383795737533394859L);
                        if (mc.field_1724 == null) {
                            var66 = (int)(-6868509733216156405L ^ var2 ^ -5700587226099815283L);
                            var3 = (int)(var2 ^ -1192536938 ^ -6821304436772326276L ^ -6821304436772326276L);
                            var66 = (int)(300955648237707345L ^ var2 ^ -7614927238285908597L);
                            var3 = (var2 ^ -283823458) + -811935330 - -811935330;
                        } else {
                            try {
                                if ((-1429332354637917445L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(Integer.reverse(var2 ^ -460579214));
                            } catch (ArithmeticException var11) {
                                var3 = (int)(var2 ^ -460579214 ^ -3740611960625903095L ^ -3740611960625903095L);
                            }
                        }
                        break;
                    case -1820634168:
                        int var63 = Integer.rotateLeft(-1448767808 ^ var2, 8) + -1888884613;
                        var3 = (var2 ^ -1369265232) + -1237287585 - -1237287585;
                        var63 = Integer.rotateLeft(1401217729 ^ var2, 13) + 561321114;
                        var63 = (int)(-7983108643583890609L ^ var2 ^ 7244184149084901309L);
                        var3 = var2 ^ -1866098150;
                        var4 += 2;
                        break;
                    case -1513884603:
                        int var62 = Integer.rotateRight(1148203951 ^ var2, 11) - 1307828588;
                        this.id_3112();
                        this.id_3113();
                        this.id_1760();
                        this.id_3091();
                        return;
                    case -1154348448:
                        int var61 = (Integer.rotateRight(26123930 ^ var2, 3) + 883086305) * 26123931;

                        try {
                            var4--;
                            if ((6998472535915744359L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = (var2 ^ -1866098150) + -450575731 - -450575731;
                        } catch (ArithmeticException var9) {
                            var3 = (var2 ^ -1866098150) + 1417719036 - 1417719036;
                        }
                        break;
                    case -561392921:
                        int var58 = (Integer.rotateLeft(999041049 ^ var2, 10) + 978745922) * 999041049;
                        var58 = (int)(-486804219864224945L ^ var2 ^ -1064957163413676116L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 1388859258));
                        var58 = (Integer.rotateRight(-1318894241 ^ var2, 9) - 2137195964) * -1318894241;

                        try {
                            if ((-928305102934863455L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = var2 ^ -1866098150 ^ 2040725794 ^ 2040725794;
                        } catch (NoSuchElementException var7) {
                            var3 = var2 ^ -1866098150;
                        }
                        break;
                    case -283823458:
                        int var56 = Integer.rotateLeft(-676638039 ^ var2, 13) + 572301746;
                        var56 = (int)(1520524062467877711L ^ var2 ^ 313144322561771490L);
                        this.id_3079();
                        this.id_3080();
                        this.id_3081();
                        this.id_3086();
                        this.id_3064 = false;
                        return;
                    case 214144188:
                        int var53 = (Integer.rotateRight(1519472603 ^ var2, 14) + -67745088) * 1519472603;
                        var3 = (var2 ^ -1391145757) + 1130194204 - 1130194204;
                        var53 = (Integer.rotateRight(1754214806 ^ var2, 16) - -1380671387) * 1754214807;
                        var53 = (int)(5484572368736600932L ^ var2 ^ -4146334916907420181L);
                        var3 = (int)(var2 ^ -1866098150 ^ -4144220523374205021L ^ -4144220523374205021L);
                        var4 -= 2;
                        break;
                    case 618890342:
                        int var51 = Integer.rotateRight(269598403 ^ var2, 5) + -159139624;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 1262947357));
                        var51 = Integer.rotateLeft(1560938216 ^ var2, 14) + 1217688915;

                        try {
                            var4 -= 5;
                            if ((-7457310396797966517L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (var2 ^ -1866098150) + 1221436545 - 1221436545;
                        } catch (NoSuchElementException var8) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1866098150));
                        }
                        break;
                    case 638316556:
                        int var49 = (Integer.rotateRight(1117068635 ^ var2, 11) + 342633792) * 1117068635;
                        var49 = (int)(3481389516443993152L ^ var2 ^ 4599042048965201265L);
                        var3 = var2 ^ -1866098150;
                        var4++;
                        break;
                    case 1721785081:
                        int var46 = Integer.rotateLeft(-1841611196 ^ var2, 5) - -1182127753;
                        var3 = (var2 ^ -533911606) + -867361264 - -867361264;
                        var46 = Integer.rotateRight(-458458329 ^ var2, 15) - -1254061836;
                        var3 = var2 ^ -278285729;
                        var46 = (Integer.rotateLeft(494227516 ^ var2, 6) - -1785571713) * 494227517;
                        var3 = var2 ^ -1866098150 ^ 2141166151 ^ 2141166151;
                        var4--;
                        break;
                    case 1888549548:
                        int var43 = (Integer.rotateLeft(-12254339 ^ var2, 18) - -306640034) * -12254339;
                        var43 = (int)(4465228046618913615L ^ var2 ^ -6345427726505486786L);
                        var3 = (var2 ^ -1981889753) + -1869378585 - -1869378585;
                        var43 = (Integer.rotateLeft(58616020 ^ var2, 3) - 1890341095) * 58616021;

                        try {
                            var4 -= 5;
                            if ((3460327489524229535L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = var2 ^ -1866098150;
                        } catch (IllegalStateException var5) {
                            var3 = (var2 ^ -1866098150) + 1039779373 - 1039779373;
                        }

                        var4 += 4;
                        break;
                    case 2054662023:
                        int var42 = Integer.rotateLeft(-1389294936 ^ var2, 8) + -45225581;

                        try {
                            var3 = var2 ^ -1866098150;
                        } catch (UnsupportedOperationException var6) {
                            var3 = var2 ^ -1866098150 ^ 1265111772 ^ 1265111772;
                        }

                        var4 -= 3;
                        break;
                    default:
                        int var41 = (Integer.rotateRight(-79009838 ^ var2, 18) + 1918906793) * -79009837;
                        var3 = var2 ^ -1866098150 ^ 1786961668 ^ 1786961668;
                }
            } else {
                int var75 = Integer.rotateRight(-1467960186 ^ var2, 8) - 1811118965;

                try {
                    var4 -= 3;
                    if ((2223753852686451885L ^ var2 | 1L) == 0L) {
                        throw new ArithmeticException();
                    }

                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1866098150));
                } catch (ArithmeticException var10) {
                    var3 = var2 ^ -1866098150;
                }

                var4 += 3;
            }
        }
    }

    public boolean id_3114(class_1297 var1) {
        int var3 = Cls_268.id_3097(977982873);
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 22);
        int var4 = var3 ^ -1995930666;
        if ((var4 ^ var3) != -1995930666) {
            int var10000 = Integer.rotateRight(-1287498161 ^ var3, 9) - -1184492852;
        }

        if (!this.id_0007() || !(mc.field_1724 != null && var1 instanceof class_1309 var2) || this.id_3096(var2) <= 0.0F) {
            return false;
        } else if (this.id_3058.id_0179() && id_3115(id_3116(mc.field_1724), id_3117(var2)) > id_3118(this.id_3059.id_0175())) {
            return true;
        } else {
            return this.id_3047.id_0179() && id_3101(this, var2)
                ? this.id_3067 != var2 || !this.id_3070 || !this.id_3119(var2.method_5829(), mc.field_1724.method_33571(), id_3120(this.id_3069, this.Cls_018), this.id_3052.id_0175())
                : false;
        }
    }

    private void id_1760() {
        boolean var1 = mc.method_1561().method_3958();
        if (var1 && !this.id_3066) {
            this.id_1156 = 0.0F;
            this.id_3065 = System.nanoTime();
        } else if (!var1) {
            this.id_1156 = 0.0F;
            this.id_3065 = 0L;
        }

        this.id_3066 = var1;
    }

    private void id_3110(float var1) {
        if (!this.id_3042.id_0179()) {
            this.id_1156 = var1;
            this.id_3065 = System.nanoTime();
        } else {
            long var2 = System.nanoTime();
            if (this.id_3065 == 0L) {
                this.id_3065 = var2;
                this.id_1156 = 0.0F;
            } else {
                double var4 = Math.min(0.1, (var2 - this.id_3065) / 1.0E9);
                if (!(var4 < 0.001)) {
                    this.id_3065 = var2;
                    float var6 = 1.0F - (float)Math.exp(-this.id_0223.id_0175() * var4);
                    this.id_1156 = this.id_1156 + (var1 - this.id_1156) * var6;
                    if (Math.abs(var1 - this.id_1156) < 1.0E-4F) {
                        this.id_1156 = var1;
                    }
                }
            }
        }
    }

    public void id_3121() {
        int var3 = 0;
        int var1 = 1423857743;
        var1 = Integer.rotateLeft(var1 * 585530263, 18) ^ -2069821990;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = 1184795566 * -2096158131 + 454962349 ^ var1;

        while (true) {
            var3 = ((var2 ^ var1) - 454962349) * -1412292987;
            switch (var3 & 7) {
                case 0:
                    if (var3 == 1057548120) {
                        int var73 = Integer.rotateRight(-698690329 ^ var1, 13) - -111319244;
                        var2 = (int)(1203310029 * -2096158131 + 454962349 ^ var1 ^ 3165260401422567585L ^ 3165260401422567585L);
                        var73 = Integer.rotateLeft(1261920357 ^ var1, 12) - 538069878;
                        var73 = (int)(-8537190640590197937L ^ var1 ^ 7043773965666926298L);

                        try {
                            var3 += 5;
                            var2 = 1184795566 * -2096158131 + 454962349 ^ var1;
                        } catch (IllegalArgumentException var6) {
                            var2 = 1184795566 * -2096158131 + 454962349 ^ var1;
                        }

                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -1138065984) {
                        int var72 = (Integer.rotateRight(-1932759817 ^ var1, 4) - 287232292) * -1932759817;

                        try {
                            var3 += 2;
                            if ((-3977138350881787919L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = 1184795566 * -2096158131 + 454962349 ^ var1 ^ 1854844345 ^ 1854844345;
                        } catch (NoSuchElementException var9) {
                            var2 = Integer.reverse(Integer.reverse(1184795566 * -2096158131 + 454962349 ^ var1));
                        }

                        var3++;
                        continue;
                    }

                    if (var3 == -1002397720) {
                        int var71 = (Integer.rotateLeft(-693660496 ^ var1, 13) + 44605579) * -693660495;

                        try {
                            var3 -= 3;
                            if ((1112054116676599469L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = 1184795566 * -2096158131 + 454962349 ^ var1 ^ -1987540763 ^ -1987540763;
                        } catch (UnsupportedOperationException var5) {
                            var2 = Integer.reverse(Integer.reverse(1184795566 * -2096158131 + 454962349 ^ var1));
                        }

                        var3 += 5;
                        continue;
                    }
                    break;
                case 1:
                    if (var3 == 1644575049) {
                        int var65 = Integer.rotateLeft(10332833 ^ var1, 3) + 393562298;
                        var65 = (int)(-4454336437716456625L ^ var1 ^ -844280781672535665L);
                        var2 = (int)(-323040824 * -2096158131 + 454962349 ^ var1 ^ 5105622333188271690L ^ 5105622333188271690L);
                        var65 = (Integer.rotateLeft(-1422748483 ^ var1, 8) - -1082285538) * -1422748483;
                        var65 = (int)(7602140493099887439L ^ var1 ^ -8615241938700239151L);
                        var2 = (1184795566 * -2096158131 + 454962349 ^ var1) + 1161404923 - 1161404923;
                        var3 -= 2;
                        continue;
                    }
                    break;
                case 2:
                    if (var3 == 198600378) {
                        int var63 = Integer.rotateLeft(-1989296475 ^ var1, 4) - -1465404106;
                        var63 = (int)(5467106718340410191L ^ var1 ^ -2575914838396421521L);
                        return;
                    }
                    break;
                case 3:
                    if (var3 == 293233971) {
                        int var62 = (Integer.rotateLeft(-2106114316 ^ var1, 3) - -791789881) * -2106114315;

                        try {
                            var3 -= 4;
                            var2 = (int)(1184795566 * -2096158131 + 454962349 ^ var1 ^ -5742688892595572299L ^ -5742688892595572299L);
                        } catch (ArithmeticException var7) {
                            var2 = 1184795566 * -2096158131 + 454962349 ^ var1 ^ -1059868328 ^ -1059868328;
                        }

                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -724824869) {
                        int var59 = (Integer.rotateLeft(-79421831 ^ var1, 18) + 1906135010) * -79421831;
                        var59 = (int)(4176719511205243727L ^ var1 ^ -7063751867071078852L);
                        var2 = (int)(1215302901 * -2096158131 + 454962349 ^ var1 ^ -2927079921648905555L ^ -2927079921648905555L);
                        var59 = (Integer.rotateRight(1447145658 ^ var1, 13) + 1985086913) * 1447145659;

                        try {
                            if ((4804127777291724051L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (int)(1184795566 * -2096158131 + 454962349 ^ var1 ^ 138528825385364005L ^ 138528825385364005L);
                        } catch (IllegalStateException var8) {
                            var2 = 1184795566 * -2096158131 + 454962349 ^ var1 ^ 835071474 ^ 835071474;
                        }

                        var3 -= 3;
                        continue;
                    }

                    int var58 = Integer.rotateRight(-517709141 ^ var1, 15) + 1204130288;
                    break;
                case 4:
                    if (var3 == 1216312452) {
                        int var56 = Integer.rotateRight(1942776294 ^ var1, 17) - 169767445;
                        var2 = (-1692273848 * -2096158131 + 454962349 ^ var1) + -2137666662 - -2137666662;
                        var56 = Integer.rotateLeft(1002445448 ^ var1, 10) + 1084282291;
                        var2 = (1184795566 * -2096158131 + 454962349 ^ var1) + -990895050 - -990895050;
                        var3 += 4;
                        continue;
                    }

                    if (var3 == 1731898972) {
                        int var53 = (Integer.rotateRight(-1425552961 ^ var1, 8) - -1169224356) * -1425552961;
                        var2 = Integer.reverse(Integer.reverse(-1867942596 * -2096158131 + 454962349 ^ var1));
                        var53 = (Integer.rotateLeft(-383182576 ^ var1, 16) + 1079486507) * -383182575;
                        var53 = (int)(7553768433543603690L ^ var1 ^ 4452940085208513657L);
                        var2 = (int)(1184795566 * -2096158131 + 454962349 ^ var1 ^ -8774973276076801332L ^ -8774973276076801332L);
                        var3 += 4;
                        continue;
                    }

                    int var49 = Integer.rotateLeft(-736883995 ^ var1, 13) - -1295322890;
                    var49 = (int)(1632173163256539983L ^ var1 ^ -5422189802894557028L);
                    if (var3 == -786332892) {
                        var49 = (Integer.rotateLeft(929048432 ^ var1, 9) + -1191025205) * 929048433;
                        var2 = 369232298 * -2096158131 + 454962349 ^ var1 ^ 1146085352 ^ 1146085352;
                        var49 = (Integer.rotateRight(-728860078 ^ var1, 13) + -1046581463) * -728860077;
                        var2 = 1184795566 * -2096158131 + 454962349 ^ var1 ^ 2050788975 ^ 2050788975;
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == 1458709917) {
                        int var45 = (Integer.rotateLeft(-890026311 ^ var1, 12) + -1747767390) * -890026311;
                        var45 = (int)(595012280091208527L ^ var1 ^ 3204455283333643602L);
                        if (mc.field_1724 == null) {
                            var2 = (int)(259646736 * -2096158131 + 454962349 ^ var1 ^ -7462906626242509257L ^ -7462906626242509257L);
                            var45 = (Integer.rotateLeft(-73469347 ^ var1, 18) - 2090662014) * -73469347;
                            var45 = (int)(4119769327192042319L ^ var1 ^ 5021657732977647497L);
                            var2 = Integer.reverse(Integer.reverse(198600378 * -2096158131 + 454962349 ^ var1));
                            var3 += 3;
                        } else {
                            try {
                                var3 -= 5;
                                if ((-4566687418177484193L ^ var1 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var2 = (int)(-1114355481 * -2096158131 + 454962349 ^ var1 ^ -1462763071117994001L ^ -1462763071117994001L);
                            } catch (ArithmeticException var10) {
                                var2 = (-1114355481 * -2096158131 + 454962349 ^ var1) + 1736420475 - 1736420475;
                            }

                            var3 += 3;
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == 1184795566) {
                        int var40 = Integer.rotateLeft(-1493823219 ^ var1, 7) - 1009364942;
                        var40 = (int)(7225109915756718927L ^ var1 ^ -9002551506654108328L);
                        if (this.id_3061.id_0179()) {
                            var2 = Integer.reverse(Integer.reverse(1458709917 * -2096158131 + 454962349 ^ var1));
                            var40 = (Integer.rotateLeft(-969300748 ^ var1, 11) - 89692359) * -969300747;
                            var3 -= 4;
                        } else {
                            var2 = 198600378 * -2096158131 + 454962349 ^ var1 ^ -768879363 ^ -768879363;
                            var40 = (Integer.rotateLeft(-53604391 ^ var1, 18) + -1588491646) * -53604391;
                            var40 = (int)(4502651728756534095L ^ var1 ^ -4703865662328942296L);
                            var3 += 4;
                        }
                        continue;
                    }

                    if (var3 == -9339690) {
                        int var36 = Integer.rotateLeft(1092611404 ^ var1, 11) - -415540369;
                        var2 = 1304036027 * -2096158131 + 454962349 ^ var1 ^ -1057926638 ^ -1057926638;
                        var36 = (Integer.rotateLeft(-263073579 ^ var1, 17) - 507898118) * -263073579;
                        var36 = (int)(3666914057175493455L ^ var1 ^ 45180144733243415L);
                        var2 = 1184795566 * -2096158131 + 454962349 ^ var1 ^ 1213430202 ^ 1213430202;
                        var36 = Integer.rotateRight(779896290 ^ var1, 8) + -1519774311;
                        var3 -= 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == -1114355481) {
                        int var10000 = Integer.rotateRight(-209525498 ^ var1, 17) - -2127078667;
                        id_3122(mc.field_1724, class_1268.field_5808);
                        Cls_514(mc.field_1724);

                        try {
                            if ((-6215152227678344309L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = Integer.reverse(Integer.reverse(198600378 * -2096158131 + 454962349 ^ var1));
                        } catch (IllegalArgumentException var4) {
                            var2 = 198600378 * -2096158131 + 454962349 ^ var1 ^ -54082509 ^ -54082509;
                        }

                        var3 -= 3;
                        continue;
                    }
            }

            int var69 = Integer.rotateLeft(-132772499 ^ var1, 18) - 252264302;
            var69 = (int)(4225681915041344335L ^ var1 ^ -4913283045001668456L);
            var2 = 1184795566 * -2096158131 + 454962349 ^ var1;
        }
    }

    private void id_3103() {
        if (!this.id_3047.id_0179() || this.id_3064 || mc.field_1724 == null || mc.field_1687 == null) {
            this.id_3080();
        } else if (Cls_187.id_3123 != null) {
            this.id_3080();
        } else {
            class_1309 var1 = this.id_3124();
            if (var1 == null) {
                this.id_3080();
            } else {
                long var2 = System.currentTimeMillis();
                if (var1 != this.id_3067) {
                    this.id_3067 = var1;
                    this.id_3068 = var2;
                    this.id_3069 = mc.field_1724.method_36454();
                    this.Cls_018 = mc.field_1724.method_36455();
                    this.id_3070 = true;
                }

                class_243 var4 = this.id_3125(var1);
                float[] var5 = this.id_3126(var4);
                float var6 = class_3532.method_15393(var5[0] - this.id_3069);
                float var7 = var5[1] - this.Cls_018;
                double var8 = Math.hypot(var6, var7);
                float var10 = var8 > 2.0 ? this.id_3054.id_0175() : this.id_3056.id_0175();
                double var11 = class_3532.method_15363(var10, 0.05F, 1.0F);
                if (this.id_3051.id_0328()) {
                    double var13 = class_3532.method_15350((var2 - this.id_3068) / 200.0, 0.0, 1.0);
                    double var15 = var13 * var13 * (3.0 - 2.0 * var13);
                    double var17 = class_3532.method_15350(var8 / 15.0, 0.15, 1.0);
                    var11 = class_3532.method_15350(var10 * var15 * var17 * ThreadLocalRandom.current().nextDouble(0.9, 1.1), 0.01, 1.0);
                }

                float var19 = Math.max(Cls_009.id_0282(), 1.0E-4F);
                float var14 = WorldParticlesModule((float)(var6 * var11), var19);
                float var20 = WorldParticlesModule((float)(var7 * var11), var19);
                if (var14 == 0.0F && Math.abs(var6) > var19) {
                    var14 = Math.copySign(var19, var6);
                }

                if (var20 == 0.0F && Math.abs(var7) > var19) {
                    var20 = Math.copySign(var19, var7);
                }

                this.id_3069 = this.id_3069 + Math.copySign(Math.min(Math.abs(var14), Math.abs(var6)), var6);
                this.Cls_018 = class_3532.method_15363(this.Cls_018 + Math.copySign(Math.min(Math.abs(var20), Math.abs(var7)), var7), -90.0F, 90.0F);
                Cls_187.id_0613(this.id_3069, this.Cls_018);
            }
        }
    }

    private void id_3113() {
        if (mc.field_1724 != null && mc.field_1690 != null) {
            this.id_3064 = this.id_3046.id_0179() && (mc.field_1724.method_6115() || mc.field_1690.field_1904 != null && mc.field_1690.field_1904.method_1434());
            if (this.id_3064) {
                this.id_3080();
            }
        } else {
            this.id_3064 = false;
        }
    }

    private float[] id_3126(class_243 var1) {
        class_243 var2 = mc.field_1724.method_33571();
        double var3 = var1.field_1352 - var2.field_1352;
        double var5 = var1.field_1351 - var2.field_1351;
        double var7 = var1.field_1350 - var2.field_1350;
        double var9 = Math.sqrt(var3 * var3 + var7 * var7);
        return new float[]{(float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var5, var9)))};
    }

    private class_1309 id_3124() {
        int var15 = 2027092650;
        var15 = Integer.rotateLeft(var15 * 910370777, 15) ^ -680112554;
        var15 = System.identityHashCode(this) ^ var15;
        int var16 = var15 ^ -1321229867;
        if ((var16 ^ var15) != -1321229867) {
            int var10000 = (-907191425 ^ var15) - 426201923;
        }

        class_243 var1 = mc.field_1724.method_33571();
        class_243 var2 = mc.field_1724.method_5828(1.0F);
        double var3 = this.id_3052.id_0175();
        class_1309 var5 = null;
        double var6 = var3 * var3;

        for (class_1297 var9 : mc.field_1687.method_18112()) {
            if (var9 instanceof class_1309 var10 && id_3095(this, var10)) {
                float var11 = id_3127(this, var10);
                if (!(var11 <= 0.0F)) {
                    class_238 var12 = Cls_074(var10);
                    if (!id_3128(this, var12, var1, var2, var3) && this.id_3119(id_3129(var12, var11), var1, var2, var3)) {
                        double var13 = mc.field_1724.method_5858(var10);
                        if (var13 < var6) {
                            var6 = var13;
                            var5 = var10;
                        }
                    }
                }
            }
        }

        return var5;
    }

    private class_243 id_3125(class_1309 var1) {
        int var11 = Cls_268.id_3097(-15011564);
        var11 = System.identityHashCode(this) ^ var11;
        int var12 = var11 ^ -1532911370;
        if ((var12 ^ var11) != -1532911370) {
            int var10000 = Integer.rotateRight(1539002850 ^ var11, 14) + 537692569;
        }

        class_238 var2 = id_3130(var1);
        float var3 = this.id_3096(var1);
        class_243 var4 = id_3131(mc.field_1724);
        class_243 var5 = mc.field_1724.method_5828(1.0F);
        class_243 var6 = var4.method_1019(id_3132(var5, id_3133(this.id_3052)));
        class_243 var7 = id_1023(id_3134(var2, var3), var4, var6).orElse(var2.method_1005());
        double var8 = id_3135(
            Double.longBitsToDouble(-1334227328769620971L ^ -3264468947121463921L),
            Math.min(var2.method_17939(), var2.method_17941()) * id_3136(7733834630514996040L ^ 6090020766524765000L)
        );
        class_243 var10 = var7.method_1019(var1.method_18798().method_1021(Double.longBitsToDouble(2956301058127812413L ^ 1639167051552018087L)));
        return new class_243(
            class_3532.method_15350(var10.field_1352, var2.field_1323 + var8, var2.field_1320 - var8),
            class_3532.method_15350(
                var10.field_1351,
                var2.field_1322 + Double.longBitsToDouble(7512779623167655070L ^ 6335254997695653124L),
                var2.field_1325 - Double.longBitsToDouble(-7288963279725267059L ^ -6525153882471764457L)
            ),
            class_3532.method_15350(var10.field_1350, var2.field_1321 + var8, var2.field_1324 - var8)
        );
    }

    private boolean id_3102(class_1309 var1) {
        try {
            int var8 = -969743746;
            var8 = Integer.rotateLeft(var8 * -970949331, 23) ^ -1331268804;
            var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
            int var9 = var8 ^ 1781645286;
            if ((var9 ^ var8) != 1781645286) {
                int var10000 = (-1409065576 ^ var8) - 1540980339;
            }

            if ((296 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            float var2 = this.id_3096(var1);
            if (!(var2 <= 0.0F) && mc.field_1724 != null) {
                class_243 var3 = mc.field_1724.method_33571();
                class_243 var4 = mc.field_1724.method_5828(1.0F);
                double var5 = this.id_3052.id_0175();
                class_238 var7 = var1.method_5829();
                return !this.id_3119(var7, var3, var4, var5) && this.id_3119(id_3111(var7, var2), var3, var4, var5);
            } else {
                return false;
            }
        }
    }

    private boolean id_3088(class_1309 var1) {
        int var3 = Cls_268.id_3097(665618903);
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 22);
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 12);
        int var4 = var3 ^ 408735889;
        if ((var4 ^ var3) != 408735889) {
            int var10000 = Integer.rotateRight(1072716102 ^ var3, 10) - -1032294731;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null && var1 != mc.field_1724 && var1.method_5805() && !var1.method_31481()) {
            if (var1 instanceof class_1657 var2
                && (var2.method_7325() || AntiBotModule.id_3137(var2) || Moondlc.getInstance().getFriendManager().id_0177(var2.method_7334().getName()))) {
                return false;
            } else if (this.id_3029.id_0328()) {
                return true;
            } else {
                return this.id_3027.id_0328() ? var1 instanceof class_1657 : this.id_3028.id_0328() && var1 instanceof class_1308;
            }
        } else {
            return false;
        }
    }

    private boolean id_3090(class_1657 var1) {
        int var2 = 0;
        boolean var3 = false;
        int var6 = 0;
        int var4 = 847424759;
        var4 = Integer.rotateLeft(var4 * 1120043251, 12) ^ -316025414;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = (int)(Integer.rotateLeft(var4 ^ -471274939, 19) ^ 5550011939902948921L ^ 5550011939902948921L);

        while (true) {
            var6 = Integer.rotateRight(var5, 19) ^ var4;
            if (var6 > 369437697) {
                if (var6 > 1201293426) {
                    if (var6 > 1483063332) {
                        if (var6 == 1522165088) {
                            int var58 = (Integer.rotateRight(770627218 ^ var4, 8) + -1807115543) * 770627219;
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -471274939, 19)));
                            continue;
                        }

                        if (var6 == 1918057466) {
                            int var56 = (Integer.rotateRight(1525533623 ^ var4, 14) - 120146532) * 1525533623;
                            if (!((class_1799)var1.method_31548().field_7548.get(var2)).method_7960()) {
                                var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -1883694653, 19)));
                                var56 = (Integer.rotateRight(-2085831977 ^ var4, 3) - -163037372) * -2085831977;
                                var5 = Integer.rotateLeft(var4 ^ -193557534, 19);
                                var6 += 2;
                            } else {
                                try {
                                    var6 -= 3;
                                    var5 = Integer.rotateLeft(var4 ^ 375139287, 19) + 213071185 - 213071185;
                                } catch (NoSuchElementException var14) {
                                    var5 = (int)(Integer.rotateLeft(var4 ^ 375139287, 19) ^ 4958709073141350124L ^ 4958709073141350124L);
                                }

                                var6 += 4;
                            }
                            continue;
                        }

                        int var10000 = Integer.rotateLeft(-1887627447 ^ var4, 4) + 1686335762;
                        var10000 = (int)(5606903969635167055L ^ var4 ^ -8099579781366335922L);
                        if (var6 == 1959706317) {
                            var10000 = Integer.rotateRight(-1132175449 ^ var4, 10) - -664456076;
                            var5 = Integer.rotateLeft(var4 ^ 1663557232, 19);
                            var10000 = Integer.rotateRight(1185225934 ^ var4, 11) - -1839457235;
                            var5 = Integer.rotateLeft(var4 ^ -471274939, 19) ^ 689414343 ^ 689414343;
                            var10000 = (Integer.rotateRight(-262930829 ^ var4, 17) + 512323368) * -262930829;
                            var6 -= 4;
                            continue;
                        }
                    } else {
                        if (var6 == 1320743561) {
                            int var62 = Integer.rotateLeft(1377434948 ^ var4, 13) - -175945097;
                            var5 = (int)(Integer.rotateLeft(var4 ^ 778761321, 19) ^ 1982057875658637088L ^ 1982057875658637088L);
                            var62 = (Integer.rotateLeft(-1763382852 ^ var4, 5) - 1242950911) * -1763382851;
                            var5 = (int)(Integer.rotateLeft(var4 ^ -471274939, 19) ^ 7460843155812078326L ^ 7460843155812078326L);
                            continue;
                        }

                        if (var6 == 1449840714) {
                            int var61 = Integer.rotateRight(1043518859 ^ var4, 10) + -1937409264;

                            try {
                                if ((-2105723044122398751L ^ var4 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var5 = Integer.rotateLeft(var4 ^ -471274939, 19) + 2019417434 - 2019417434;
                            } catch (ArithmeticException var12) {
                                var5 = Integer.rotateLeft(var4 ^ -471274939, 19) + -867324612 - -867324612;
                            }
                            continue;
                        }

                        if (var6 == 1483063332) {
                            int var59 = (Integer.rotateRight(276238674 ^ var4, 5) + 46708777) * 276238675;
                            var5 = Integer.rotateLeft(var4 ^ -1281800772, 19);
                            var59 = Integer.rotateRight(110702158 ^ var4, 3) - -789955923;

                            try {
                                var6 += 5;
                                var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -471274939, 19)));
                            } catch (IllegalStateException var9) {
                                var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -471274939, 19)));
                            }
                            continue;
                        }
                    }
                } else if (var6 > 804791755) {
                    if (var6 == 855533527) {
                        int var69 = Integer.rotateRight(1722474926 ^ var4, 15) - 1930359629;

                        try {
                            var6++;
                            if ((8812377466411605349L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = (int)(Integer.rotateLeft(var4 ^ -471274939, 19) ^ -2614839393106402632L ^ -2614839393106402632L);
                        } catch (UnsupportedOperationException var8) {
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -471274939, 19)));
                        }

                        var6 += 2;
                        continue;
                    }

                    if (var6 == 891039494) {
                        return var3;
                    }

                    int var64 = Integer.rotateRight(1240601927 ^ var4, 12) - -122801452;
                    if (var6 == 1201293426) {
                        var64 = (Integer.rotateLeft(-2134313283 ^ var4, 3) - -1665957858) * -2134313283;
                        var64 = (int)(4790238461109267279L ^ var4 ^ 5508046492733614373L);
                        var64 = (int)(-5526710976479201376L ^ var4 ^ -6468064225940550837L);
                        var5 = Integer.rotateLeft(var4 ^ 1610879446, 19) + -1902406355 - -1902406355;
                        var64 = (int)(-7149509576692104016L ^ var4 ^ 5811379325815395422L);
                        var5 = (int)(Integer.rotateLeft(var4 ^ -471274939, 19) ^ -7743902357497507848L ^ -7743902357497507848L);
                        var6 -= 3;
                        continue;
                    }
                } else {
                    if (var6 == 375139287) {
                        int var72 = Integer.rotateRight(2131488686 ^ var4, 18) - 1724884301;
                        var2++;
                        var72 = (int)(6429563548999500344L ^ var4 ^ 3929321850166255525L);
                        var5 = (int)(Integer.rotateLeft(var4 ^ 100484831, 19) ^ -4599774065240197260L ^ -4599774065240197260L);
                        var6 += 2;
                        continue;
                    }

                    if (var6 == 804791755) {
                        int var71 = (Integer.rotateLeft(286078460 ^ var4, 5) - 351742143) * 286078461;

                        try {
                            var6 -= 2;
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -471274939, 19)));
                        } catch (IllegalStateException var7) {
                            var5 = (int)(Integer.rotateLeft(var4 ^ -471274939, 19) ^ 7033751488111425635L ^ 7033751488111425635L);
                        }

                        var6 += 3;
                        continue;
                    }

                    int var70 = (Integer.rotateLeft(-223891204 ^ var4, 17) - 1722551743) * -223891203;
                }
            } else if (var6 > -659652768) {
                if (var6 > -193557534) {
                    if (var6 == -39967094) {
                        int var80 = Integer.rotateRight(-1058972849 ^ var4, 11) - 1604824524;
                        var5 = Integer.rotateLeft(var4 ^ 1938830856, 19) ^ -728285346 ^ -728285346;
                        var80 = Integer.rotateLeft(439224269 ^ var4, 6) - 804294926;
                        var80 = (int)(-2838206816224744625L ^ var4 ^ -5868046166004327192L);
                        var80 = (int)(-2177802472845019214L ^ var4 ^ 3823611635084455516L);
                        var5 = Integer.rotateLeft(var4 ^ -471274939, 19) ^ -1893669912 ^ -1893669912;
                        var6 += 2;
                        continue;
                    }

                    if (var6 == 100484831) {
                        int var78 = Integer.rotateRight(1480113479 ^ var4, 14) - -1287877932;
                        if (var2 >= var1.method_31548().field_7548.size()) {
                            try {
                                var6++;
                                if ((-8638972305594370559L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -2048759949, 19)));
                            } catch (NoSuchElementException var16) {
                                var5 = Integer.rotateLeft(var4 ^ -2048759949, 19) + 909343530 - 909343530;
                            }

                            var6 -= 4;
                        } else {
                            var5 = Integer.rotateLeft(var4 ^ 369437697, 19) + -1864888598 - -1864888598;
                            var78 = (Integer.rotateLeft(-282602540 ^ var4, 16) - -97499673) * -282602539;
                            var6 -= 5;
                        }
                        continue;
                    }

                    if (var6 == 369437697) {
                        int var74 = Integer.rotateLeft(1858960801 ^ var4, 16) + 1866454458;
                        var74 = (int)(-6016857909507069105L ^ var4 ^ 6505593810196165934L);
                        if (((class_1799)var1.method_31548().field_7548.get(var2)).method_7960()) {
                            try {
                                var6 += 5;
                                if ((5933769657205928259L ^ var4 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var5 = (int)(Integer.rotateLeft(var4 ^ 375139287, 19) ^ -3389204861542745493L ^ -3389204861542745493L);
                            } catch (UnsupportedOperationException var13) {
                                var5 = Integer.rotateLeft(var4 ^ 375139287, 19) + 1150456012 - 1150456012;
                            }
                        } else {
                            var5 = Integer.rotateLeft(var4 ^ -1597134865, 19);
                            var74 = Integer.rotateLeft(2067264869 ^ var4, 18) - -266054026;
                            var74 = (int)(-5078552570606851249L ^ var4 ^ 5458506896832519899L);
                            var5 = Integer.rotateLeft(var4 ^ -193557534, 19);
                            var6 -= 3;
                        }
                        continue;
                    }
                } else {
                    if (var6 == -471274939) {
                        int var85 = Integer.rotateRight(646083942 ^ var4, 7) - -1372989803;
                        var2 = 0;

                        try {
                            if ((8053422014261998129L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.rotateLeft(var4 ^ 100484831, 19);
                        } catch (ArithmeticException var15) {
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 100484831, 19)));
                        }

                        var6 -= 2;
                        continue;
                    }

                    if (var6 == -193557534) {
                        int var84 = Integer.rotateRight(1336126278 ^ var4, 12) - -1456513867;
                        var3 = true;

                        try {
                            if ((-5855066936449192897L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = (int)(Integer.rotateLeft(var4 ^ 891039494, 19) ^ -304484901970764105L ^ -304484901970764105L);
                        } catch (NoSuchElementException var17) {
                            var5 = Integer.rotateLeft(var4 ^ 891039494, 19);
                        }

                        var6 += 3;
                        continue;
                    }
                }
            } else if (var6 > -1704416348) {
                if (var6 == -884416609) {
                    int var93 = (Integer.rotateLeft(805389012 ^ var4, 9) - -729499929) * 805389013;

                    try {
                        var6++;
                        if ((-8900355600036186357L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = Integer.rotateLeft(var4 ^ -471274939, 19);
                    } catch (ArithmeticException var10) {
                        var5 = (int)(Integer.rotateLeft(var4 ^ -471274939, 19) ^ 528187325426564999L ^ 528187325426564999L);
                    }

                    var6 += 5;
                    continue;
                }

                if (var6 == -707598466) {
                    int var89 = Integer.rotateLeft(909678721 ^ var4, 9) + -1791486246;
                    var89 = (int)(-825787399919047857L ^ var4 ^ -8068054583974804283L);
                    var5 = Integer.rotateLeft(var4 ^ 1512524129, 19);
                    var89 = (Integer.rotateRight(-929485802 ^ var4, 12) - 1323955685) * -929485801;
                    var5 = Integer.rotateLeft(var4 ^ 2124608328, 19);
                    var89 = (Integer.rotateRight(-185255046 ^ var4, 17) + -1374694655) * -185255045;
                    var5 = Integer.rotateLeft(var4 ^ -471274939, 19) + -761871706 - -761871706;
                    continue;
                }

                if (var6 == -659652768) {
                    int var86 = Integer.rotateRight(-721876817 ^ var4, 13) - -830100372;
                    var5 = Integer.rotateLeft(var4 ^ -1784583185, 19);
                    var86 = Integer.rotateLeft(-424453980 ^ var4, 15) - -199927017;
                    var5 = Integer.rotateLeft(var4 ^ 291614738, 19) ^ -1525697976 ^ -1525697976;
                    var86 = (Integer.rotateRight(1242754610 ^ var4, 12) + -56068279) * 1242754611;
                    var5 = Integer.rotateLeft(var4 ^ -471274939, 19) ^ -1735577751 ^ -1735577751;
                    var6 += 3;
                    continue;
                }
            } else {
                if (var6 == -2048759949) {
                    int var96 = (Integer.rotateLeft(710969904 ^ var4, 8) + 638475019) * 710969905;
                    var3 = false;
                    var5 = Integer.rotateLeft(var4 ^ 891039494, 19) ^ -782886426 ^ -782886426;
                    var6++;
                    continue;
                }

                if (var6 == -1704416348) {
                    int var95 = Integer.rotateLeft(-878494520 ^ var4, 12) + -1390281869;

                    try {
                        var6 -= 4;
                        if ((-7394951765674561133L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -471274939, 19)));
                    } catch (NoSuchElementException var11) {
                        var5 = (int)(Integer.rotateLeft(var4 ^ -471274939, 19) ^ -6022106141735163977L ^ -6022106141735163977L);
                    }
                    continue;
                }
            }

            int var94 = (Integer.rotateLeft(1189996212 ^ var4, 11) - -1691578617) * 1189996213;
            var5 = Integer.rotateLeft(var4 ^ -471274939, 19) ^ -871794423 ^ -871794423;
        }
    }

    private boolean id_3138(class_1799 var1) {
        int var2 = 546871443;
        var2 = Integer.rotateLeft(var2 * 658633445, 25) ^ 1181818014;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1010754372;
        if ((var3 ^ var2) != -1010754372) {
            int var10000 = (-480672721 ^ var2) + -2113421442;
        }

        return !var1.method_7960()
            && (
                var1.method_7909() instanceof class_1829
                    || var1.method_7909() instanceof class_1743
                    || var1.method_7909() instanceof class_1835
                    || var1.method_7909() instanceof class_9362
            );
    }

    private boolean id_3089() {
        int var1 = -519811050;
        var1 = Integer.rotateLeft(var1 * -554316713, 19) ^ -667546024;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -313112370;
        if ((var2 ^ var1) != -313112370) {
            int var10000 = (206706904 ^ var1) + -308561176;
        }

        return this.id_3138(mc.field_1724.method_6047()) || this.id_3138(mc.field_1724.method_6079());
    }

    private float id_3099() {
        int var1 = 734554497;
        var1 = Integer.rotateLeft(var1 * -194227651, 20) ^ -867603516;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -985982626;
        if ((var2 ^ var1) != -985982626) {
            int var10000 = (-286035745 ^ var1) - -163757596;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return Math.max(0.0F, this.id_3037.id_0179() ? this.id_2007.id_0175() : this.id_3039.id_0175());
        }
    }

    private void id_3112() {
        if (!this.id_3032.id_0179()) {
            this.id_3079();
        } else {
            if (this.id_3062 != null && (!this.id_3062.method_5805() || this.id_3062.method_31481() || System.currentTimeMillis() >= this.id_3063)) {
                this.id_3079();
            }
        }
    }

    private boolean id_3119(class_238 var1, class_243 var2, class_243 var3, double var4) {
        return var1.method_1006(var2) || var1.method_992(var2, var2.method_1019(var3.method_1021(var4))).isPresent();
    }

    private static class_238 id_3111(class_238 var0, double var1) {
        int var3 = Cls_268.id_3097(-1049554875);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ -682481723;
        if ((var4 ^ var3) != -682481723) {
            int var10000 = Integer.rotateLeft(371406720 ^ var3, 5) + -1298049093;
        }

        return new class_238(var0.field_1323 - var1, var0.field_1322, var0.field_1321 - var1, var0.field_1320 + var1, var0.field_1325, var0.field_1324 + var1);
    }

    private static class_243 id_3139(float var0, float var1) {
        int var5 = Cls_268.id_3097(-1030239937);
        var5 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var5, 12);
        int var6 = var5 ^ -123658829;
        if ((var6 ^ var5) != -123658829) {
            int var10000 = Integer.rotateLeft(976671884 ^ var5, 10) - 285301807;
        }

        float var2 = var1 * Float.intBitsToFloat(Integer.rotateLeft(-1938906568 ^ 1395131817, 19));
        float var3 = -var0 * Float.intBitsToFloat(-68499241 - -1084502366);
        float var4 = class_3532.method_15362(var2);
        return new class_243(class_3532.method_15374(var3) * var4, -class_3532.method_15374(var2), class_3532.method_15362(var3) * var4);
    }

    private void id_3086() {
        int var3 = 0;
        int var1 = 6063774;
        var1 = Integer.rotateLeft(var1 * -1734110325, 25) ^ -101741498;
        int var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297);

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ -569617297;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -571287400) {
                        int var69 = Integer.rotateRight(-1545799961 ^ var1, 7) - -601914060;
                        var2 = (int)(Integer.reverse(var1 ^ -1563896987 ^ -569617297) ^ 977389705118240074L ^ 977389705118240074L);
                        var69 = (Integer.rotateRight(960496347 ^ var1, 10) + -216139840) * 960496347;

                        try {
                            var3 += 4;
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -567603324 ^ -569617297)));
                        } catch (ArithmeticException var8) {
                            var2 = (int)(Integer.reverse(var1 ^ -567603324 ^ -569617297) ^ 4832785595438276905L ^ 4832785595438276905L);
                        }
                        continue;
                    }

                    if (var3 == 406341320) {
                        int var64 = Integer.rotateLeft(68767628 ^ var1, 3) - -2089926353;
                        var2 = Integer.reverse(var1 ^ -1445593394 ^ -569617297) + -1883720298 - -1883720298;
                        var64 = Integer.rotateLeft(-463577015 ^ var1, 15) + -1412741102;
                        var64 = (int)(2804843666224769871L ^ var1 ^ 7032514966598574088L);
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -567603324 ^ -569617297)));
                        var64 = (Integer.rotateLeft(1242478417 ^ var1, 12) + -64630262) * 1242478417;
                        var64 = (int)(-8593966036614321329L ^ var1 ^ -3483390163311608663L);
                        continue;
                    }
                    break;
                case 1:
                    if (var3 == 1631838273) {
                        int var61 = Integer.rotateLeft(-847311347 ^ var1, 12) - -423603506;
                        var61 = (int)(1138742409481743183L ^ var1 ^ -4823211052454268342L);

                        try {
                            var3 += 5;
                            if ((5530570940502803143L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297);
                        } catch (IllegalStateException var4) {
                            var2 = (int)(Integer.reverse(var1 ^ -567603324 ^ -569617297) ^ -1370226144307637041L ^ -1370226144307637041L);
                        }
                        continue;
                    }

                    if (var3 == -1108801911) {
                        int var57 = Integer.rotateLeft(855907041 ^ var1, 9) + 836558970;
                        var57 = (int)(-1029436607153509553L ^ var1 ^ -7725781012294644036L);
                        var2 = Integer.reverse(var1 ^ -1980065763 ^ -569617297) ^ -365257927 ^ -365257927;
                        var57 = Integer.rotateLeft(-1778080471 ^ var1, 5) + 787324722;
                        var57 = (int)(6104078526142802767L ^ var1 ^ -1488295528386460483L);

                        try {
                            var3 += 3;
                            if ((-3815409250553797831L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -567603324 ^ -569617297)));
                        } catch (UnsupportedOperationException var7) {
                            var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297) + -2141954117 - -2141954117;
                        }

                        var3++;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == -2122187261) {
                        int var53 = (Integer.rotateLeft(-917305103 ^ var1, 12) + 1701557354) * -917305103;
                        var53 = (int)(856148799948909391L ^ var1 ^ -5699161179977827822L);
                        var2 = (int)(Integer.reverse(var1 ^ 100598057 ^ -569617297) ^ 2389020819098474283L ^ 2389020819098474283L);
                        var53 = (Integer.rotateLeft(-1343456711 ^ var1, 8) + 1375759394) * -1343456711;
                        var53 = (int)(7880969512258169679L ^ var1 ^ 6158816638888671084L);
                        var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297) + -2026175542 - -2026175542;
                        var3 -= 4;
                        continue;
                    }

                    if (var3 == 1895574219) {
                        int var50 = Integer.rotateLeft(-1046903483 ^ var1, 11) - 1978974870;
                        var50 = (int)(228324001176677199L ^ var1 ^ -6088722547745379449L);
                        var2 = Integer.reverse(var1 ^ 175570656 ^ -569617297) ^ 1266393780 ^ 1266393780;
                        var50 = (Integer.rotateRight(1677749143 ^ var1, 15) - 543860356) * 1677749143;

                        try {
                            var3--;
                            if ((-5684550754303226793L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297);
                        } catch (IllegalStateException var6) {
                            var2 = (int)(Integer.reverse(var1 ^ -567603324 ^ -569617297) ^ -7757311839699623309L ^ -7757311839699623309L);
                        }

                        var3 -= 5;
                        continue;
                    }

                    if (var3 == 1640555939) {
                        int var49 = Integer.rotateLeft(-1071241688 ^ var1, 11) + 1224490515;
                        this.Cls_161 = false;
                        this.id_3071 = false;
                        this.id_3072 = false;
                        return;
                    }

                    if (var3 == -11338341) {
                        int var45 = Integer.rotateLeft(387100577 ^ var1, 5) + -811539526;
                        var45 = (int)(-3053438777162405041L ^ var1 ^ -123704841293265263L);
                        var2 = (int)(Integer.reverse(var1 ^ 1934171969 ^ -569617297) ^ 2925847637415910944L ^ 2925847637415910944L);
                        var45 = (Integer.rotateLeft(-1871863751 ^ var1, 5) + -2119956958) * -1871863751;
                        var45 = (int)(5971507041927490383L ^ var1 ^ -2199864269510997905L);

                        try {
                            var3 += 4;
                            var2 = (int)(Integer.reverse(var1 ^ -567603324 ^ -569617297) ^ 4837912441406678798L ^ 4837912441406678798L);
                        } catch (IllegalArgumentException var9) {
                            var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297) ^ -123638426 ^ -123638426;
                        }

                        var3 -= 4;
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == -567603324) {
                        int var42 = Integer.rotateLeft(1110581088 ^ var1, 11) + 141519835;
                        if (Cls_834.id_0025()) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -292586683 ^ -569617297)));
                            var42 = Integer.rotateRight(1612610018 ^ var1, 15) + -1475452519;
                            var2 = Integer.reverse(var1 ^ 1224321719 ^ -569617297) + 731330804 - 731330804;
                        } else {
                            var2 = Integer.reverse(var1 ^ 1640555939 ^ -569617297) + 1110597616 - 1110597616;
                            var42 = (Integer.rotateRight(-727048258 ^ var1, 13) - -990415043) * -727048257;
                            var3 += 2;
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == -975794971) {
                        int var40 = Integer.rotateRight(-1822664029 ^ var1, 5) + -594765576;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 880042518 ^ -569617297)));
                        var40 = (Integer.rotateRight(-1727697353 ^ var1, 6) - -1945765916) * -1727697353;
                        var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297) + -123432438 - -123432438;
                        continue;
                    }

                    if (var3 == -359734435) {
                        int var35 = (Integer.rotateLeft(350390261 ^ var1, 5) - -1949559322) * 350390261;
                        var35 = (int)(-3003855011817657521L ^ var1 ^ -5845528167867481743L);
                        var2 = Integer.reverse(var1 ^ 411517623 ^ -569617297) ^ -1382991313 ^ -1382991313;
                        var35 = (Integer.rotateLeft(-1296668748 ^ var1, 9) - -1468781049) * -1296668747;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -567603324 ^ -569617297)));
                        var35 = Integer.rotateLeft(1245368421 ^ var1, 12) - 24959862;
                        var35 = (int)(-8608491770628215985L ^ var1 ^ 126244938025843905L);
                        var3 -= 5;
                        continue;
                    }

                    int var34 = Integer.rotateLeft(-266988992 ^ var1, 17) + 386520315;
                    break;
                case 6:
                    if (var3 == 1082494918) {
                        int var33 = Integer.rotateRight(257827234 ^ var1, 4) + -524045863;

                        try {
                            var3 += 5;
                            var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297) + -390392267 - -390392267;
                        } catch (IllegalArgumentException var5) {
                            var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297);
                        }

                        var3--;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 1224321719) {
                        int var32 = (Integer.rotateRight(-137273966 ^ var1, 17) + 112718825) * -137273965;
                        throw null;
                    }

                    if (var3 == 1434675783) {
                        int var10000 = Integer.rotateLeft(-855375068 ^ var1, 12) - -673578857;
                        var10000 = (int)(-8641582148158264374L ^ var1 ^ 2365603549992369652L);
                        var2 = (int)(Integer.reverse(var1 ^ -567603324 ^ -569617297) ^ -4752708459753042992L ^ -4752708459753042992L);
                        var3 += 2;
                        continue;
                    }
            }

            int var63 = (Integer.rotateRight(-2123027526 ^ var1, 3) + -1316099391) * -2123027525;
            var2 = Integer.reverse(var1 ^ -567603324 ^ -569617297) ^ -989976189 ^ -989976189;
        }
    }

    private boolean id_3092(Cls_095 var1) {
        int var2 = -1607541132;
        var2 = Integer.rotateLeft(var2 * 2125056057, 9) ^ 287647746;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 12);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1756485890;
        if ((var3 ^ var2) != -1756485890) {
            int var10000 = (929101962 ^ var2) + -1451623160;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.id_1934() != -1 && Cls_119.id_0080(var1.id_1934()) && mc.field_1755 == null;
        }
    }

    private void id_3080() {
        int var1 = Cls_268.id_3097(793277195);
        int var2 = var1 ^ -30926202;
        if ((var2 ^ var1) != -30926202) {
            int var10000 = Integer.rotateLeft(-782210675 ^ var1, 13) - 1594517326;
            var10000 = (int)(1428423591226305359L ^ var1 ^ 8219213468410677876L);
        }

        this.id_3067 = null;
        this.id_3068 = 0L;
        this.id_3069 = 0.0F;
        this.Cls_018 = 0.0F;
        this.id_3070 = false;
    }

    private static double id_3115(class_243 var0, class_238 var1) {
        try {
            int var8 = 311079848;
            var8 = Integer.rotateLeft(var8 * -83672843, 9) ^ 473434270;
            int var9 = var8 ^ 595349606;
            if ((var9 ^ var8) != 595349606) {
                int var10000 = (838263758 ^ var8) - -814553715;
            }

            if ((842 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        double var2 = var0.field_1352 - class_3532.method_15350(var0.field_1352, var1.field_1323, var1.field_1320);
        double var4 = var0.field_1351 - class_3532.method_15350(var0.field_1351, var1.field_1322, var1.field_1325);
        double var6 = var0.field_1350 - class_3532.method_15350(var0.field_1350, var1.field_1321, var1.field_1324);
        return var2 * var2 + var4 * var4 + var6 * var6;
    }

    private static float WorldParticlesModule(float var0, float var1) {
        int var2 = Cls_268.id_3097(-2094687177);
        var2 = Float.floatToIntBits(var0) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 1754785407;
        if ((var3 ^ var2) != 1754785407) {
            int var10000 = Integer.rotateLeft(-340624824 ^ var2, 16) + -1896190477;
        }

        return Math.round(var0 / var1) * var1;
    }

    private void id_3079() {
        int var1 = -256097981;
        var1 = Integer.rotateLeft(var1 * 933990757, 15) ^ 1945728992;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ 1393478795;
        if ((var2 ^ var1) != 1393478795) {
            int var10000 = (-1548579384 ^ var1) + -1680613379;
        }

        this.id_3062 = null;
        this.id_3063 = 0L;
    }

    private void id_3081() {
        int var1 = Cls_268.id_3097(1187832663);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ -1154361475;
        if ((var2 ^ var1) != -1154361475) {
            int var10000 = Integer.rotateRight(-33737686 ^ var1, 18) + -972623791;
        }

        this.id_1156 = 0.0F;
        this.id_3065 = 0L;
        this.id_3066 = false;
    }

    private static boolean id_3098(HitboxModule var0) {
        int var1 = 35072042;
        var1 = Integer.rotateLeft(var1 * 32075833, 5) ^ -1457090240;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ 827584475;
        if ((var2 ^ var1) != 827584475) {
            int var10000 = (860145649 ^ var1) + 1910771884;
        }

        return var0.id_0007();
    }

    private static class_243 id_3116(class_746 var0) {
        int var1 = 708206387;
        var1 = Integer.rotateLeft(var1 * 645592767, 5) ^ 352969160;
        int var2 = var1 ^ -1921458422;
        if ((var2 ^ var1) != -1921458422) {
            int var10000 = (-1488027591 ^ var1) + -1357940321;
        }

        return var0.method_33571();
    }

    private static void id_3084(HitboxModule var0) {
        int var1 = Cls_268.id_3097(1405865621);
        int var2 = var1 ^ 1687547668;
        if ((var2 ^ var1) != 1687547668) {
            int var10000 = Integer.rotateLeft(928915841 ^ var1, 9) + -1195135526;
            var10000 = (int)(-726047401628603569L ^ var1 ^ -2159331872864713208L);
        }

        var0.id_3079();
    }

    private static String id_3140(String var0, int var1, int var2, int var3) {
        int var6 = 1977992463;
        var6 = Integer.rotateLeft(var6 * 143248555, 8) ^ 407546682;
        var6 = Integer.rotateLeft(var2 ^ var6, 12);
        var6 = var3 ^ var6;
        int var7 = var6 ^ 1166886792;
        if ((var7 ^ var6) != 1166886792) {
            int var10000 = (812155527 ^ var6) + 2030053592;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1063210387) + id_3076 ^ Integer.reverse(var2 + var5 * -712361471), 5) - id_3077);
        }

        return new String(var4);
    }

    private static float id_3106(Cls_366 var0) {
        int var1 = -2032061916;
        var1 = Integer.rotateLeft(var1 * -1324273783, 4) ^ -384143931;
        int var2 = var1 ^ -2024658386;
        if ((var2 ^ var1) != -2024658386) {
            int var10000 = (28514314 ^ var1) - 831946442;
        }

        return var0.id_0175();
    }

    private static class_243 id_3120(float var0, float var1) {
        int var2 = -569900714;
        var2 = Integer.rotateLeft(var2 * 2053496097, 3) ^ 544501850;
        var2 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var2, 18);
        int var3 = var2 ^ 1137965417;
        if ((var3 ^ var2) != 1137965417) {
            int var10000 = (-1646528449 ^ var2) - 196131847;
        }

        return id_3139(var0, var1);
    }

    private static void Cls_021(HitboxModule var0) {
        int var1 = Cls_268.id_3097(268931232);
        int var2 = var1 ^ 349512328;
        if ((var2 ^ var1) != 349512328) {
            int var10000 = Integer.rotateLeft(80917032 ^ var1, 3) + -1713294829;
        }

        var0.id_3113();
    }

    private static void id_3085(HitboxModule var0) {
        int var1 = Cls_268.id_3097(-1078071268);
        int var2 = var1 ^ 264019716;
        if ((var2 ^ var1) != 264019716) {
            int var10000 = (Integer.rotateLeft(-1342083304 ^ var1, 9) + 1418335011) * -1342083303;
        }

        var0.id_3080();
    }

    private static boolean id_3108(HitboxModule var0, class_1309 var1) {
        int var2 = Cls_268.id_3097(2033164670);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 2);
        int var3 = var2 ^ -1839487287;
        if ((var3 ^ var2) != -1839487287) {
            int var10000 = (Integer.rotateRight(-344717385 ^ var2, 16) - -2023059868) * -344717385;
        }

        return var0.id_3087(var1);
    }

    private static boolean id_3105() {
        int var0 = 1997211740;
        var0 = Integer.rotateLeft(var0 * -1594567255, 19) ^ 349960626;
        int var1 = var0 ^ -2074402823;
        if ((var1 ^ var0) != -2074402823) {
            int var10000 = (-212854875 ^ var0) - -526181649;
        }

        return Cls_834.id_0025();
    }

    private static float id_3118(float var0) {
        int var1 = -679686964;
        var1 = Integer.rotateLeft(var1 * -700305665, 20) ^ 663211552;
        var1 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var1, 19);
        int var2 = var1 ^ 1420360821;
        if ((var2 ^ var1) != 1420360821) {
            int var10000 = (-2083245895 ^ var1) + -23730348;
        }

        return class_3532.method_27285(var0);
    }

    private static float id_3109(HitboxModule var0) {
        int var1 = -940115909;
        var1 = Integer.rotateLeft(var1 * -610337045, 12) ^ -991452244;
        int var2 = var1 ^ -249613857;
        if ((var2 ^ var1) != -249613857) {
            int var10000 = (921291236 ^ var1) + -1730192415;
        }

        return var0.id_3099();
    }

    private static class_238 id_3117(class_1309 var0) {
        int var1 = 250386526;
        var1 = Integer.rotateLeft(var1 * -694014705, 18) ^ 952838672;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ 1131050490;
        if ((var2 ^ var1) != 1131050490) {
            int var10000 = (1300688292 ^ var1) + -1073208160;
        }

        return var0.method_5829();
    }

    private static void id_3122(class_746 var0, class_1268 var1) {
        int var2 = -1980098881;
        var2 = Integer.rotateLeft(var2 * -935244067, 17) ^ 1139185918;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 3);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1394182933;
        if ((var3 ^ var2) != 1394182933) {
            int var10000 = (-622617174 ^ var2) - -831359820;
        }

        var0.method_6104(var1);
    }

    private static boolean id_3083() {
        int var0 = -1851314250;
        var0 = Integer.rotateLeft(var0 * 120544351, 20) ^ 1931781435;
        int var1 = var0 ^ 1106260325;
        if ((var1 ^ var0) != 1106260325) {
            int var10000 = (-799596845 ^ var0) - 106768957;
        }

        return Cls_834.id_0025();
    }

    private static boolean Cls_680(HitboxModule var0) {
        int var1 = -1826787286;
        var1 = Integer.rotateLeft(var1 * 196358961, 8) ^ -482297309;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -362037933;
        if ((var2 ^ var1) != -362037933) {
            int var10000 = (2037828985 ^ var1) - 1853564915;
        }

        return var0.id_0007();
    }

    private static String[] id_3094(String var0) {
        int var1 = 650917548;
        var1 = Integer.rotateLeft(var1 * -1653154609, 21) ^ -1042100897;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -451213290;
        if ((var2 ^ var1) != -451213290) {
            int var10000 = (-1009303878 ^ var1) - 1813724143;
        }

        return var0.split("\u0006\u0018", -1);
    }

    private static double id_3135(double var0, double var2) {
        int var4 = 1747174474;
        var4 = Integer.rotateLeft(var4 * -945171183, 8) ^ -868875156;
        var4 = (int)Double.doubleToLongBits(var2) ^ var4;
        int var5 = var4 ^ 262622283;
        if ((var5 ^ var4) != 262622283) {
            int var10000 = (1736738817 ^ var4) + 1491578291;
        }

        return Math.min(var0, var2);
    }

    private static class_238 Cls_074(class_1309 var0) {
        int var1 = -516166296;
        var1 = Integer.rotateLeft(var1 * -183888137, 20) ^ 125286506;
        int var2 = var1 ^ -388267986;
        if ((var2 ^ var1) != -388267986) {
            int var10000 = (165702982 ^ var1) + 1532488992;
        }

        return var0.method_5829();
    }

    private static class_238 id_3134(class_238 var0, double var1) {
        int var3 = -2005916397;
        var3 = Integer.rotateLeft(var3 * 805058593, 4) ^ -922444919;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ 433464994;
        if ((var4 ^ var3) != 433464994) {
            int var10000 = (-1851391055 ^ var3) + -1490572979;
        }

        return id_3111(var0, var1);
    }

    private static class_243 id_3132(class_243 var0, double var1) {
        int var3 = 1759317685;
        var3 = Integer.rotateLeft(var3 * -38396055, 4) ^ -1050803406;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 28);
        var3 = Integer.rotateRight((int)Double.doubleToLongBits(var1) ^ var3, 11);
        int var4 = var3 ^ 879485962;
        if ((var4 ^ var3) != 879485962) {
            int var10000 = (1555491519 ^ var3) - -1374968902;
        }

        return var0.method_1021(var1);
    }

    private static float id_3133(Cls_366 var0) {
        int var1 = Cls_268.id_3097(833022892);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ -1730398627;
        if ((var2 ^ var1) != -1730398627) {
            int var10000 = (Integer.rotateLeft(-1451565583 ^ var1, 8) + -1975615638) * -1451565583;
            var10000 = (int)(7766584878079208271L ^ var1 ^ 1938943788042517057L);
        }

        return var0.id_0175();
    }

    private static class_243 id_3131(class_746 var0) {
        int var1 = 1788696884;
        var1 = Integer.rotateLeft(var1 * 1291779763, 11) ^ 1247853865;
        int var2 = var1 ^ -61292255;
        if ((var2 ^ var1) != -61292255) {
            int var10000 = (-1765435371 ^ var1) - 1962657122;
        }

        return var0.method_33571();
    }

    private static float id_3127(HitboxModule var0, class_1297 var1) {
        int var2 = 2042853352;
        var2 = Integer.rotateLeft(var2 * -1213665855, 22) ^ -1733510317;
        int var3 = var2 ^ -1118372899;
        if ((var3 ^ var2) != -1118372899) {
            int var10000 = (-996832203 ^ var2) - 832938238;
        }

        return var0.id_3096(var1);
    }

    private static class_238 id_3129(class_238 var0, double var1) {
        int var3 = -1849805185;
        var3 = Integer.rotateLeft(var3 * -1335671935, 9) ^ -1325427016;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ -437585068;
        if ((var4 ^ var3) != -437585068) {
            int var10000 = (1951714603 ^ var3) - 2147144001;
        }

        return id_3111(var0, var1);
    }

    private static void Cls_514(class_746 var0) {
        int var1 = Cls_268.id_3097(144776533);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -53783250;
        if ((var2 ^ var1) != -53783250) {
            int var10000 = (Integer.rotateRight(-194361221 ^ var1, 17) + -1656986080) * -194361221;
        }

        var0.method_7350();
    }

    private static Optional<class_243> id_1023(class_238 var0, class_243 var1, class_243 var2) {
        int var3 = Cls_268.id_3097(909389064);
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 11);
        int var4 = var3 ^ -64408259;
        if ((var4 ^ var3) != -64408259) {
            int var10000 = (Integer.rotateLeft(-904062923 ^ var3, 12) - 2112064934) * -904062923;
            var10000 = (int)(625919019372047183L ^ var3 ^ -7971227191986242418L);
        }

        return var0.method_992(var1, var2);
    }

    private static class_238 id_3130(class_1309 var0) {
        int var1 = -720145402;
        var1 = Integer.rotateLeft(var1 * -768759263, 27) ^ 1988976148;
        int var2 = var1 ^ -1332830900;
        if ((var2 ^ var1) != -1332830900) {
            int var10000 = (1704847690 ^ var1) + 1467998835;
        }

        return var0.method_5829();
    }

    private static boolean Cls_391(HitboxModule var0) {
        int var1 = 1002245302;
        var1 = Integer.rotateLeft(var1 * -1970640987, 10) ^ 1847102945;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -928713742;
        if ((var2 ^ var1) != -928713742) {
            int var10000 = (-216400060 ^ var1) - -1673088808;
        }

        return var0.id_0007();
    }

    private static double id_3136(long var0) {
        int var2 = 710784415;
        var2 = Integer.rotateLeft(var2 * 1228543343, 22) ^ -222067876;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ 2005521702;
        if ((var3 ^ var2) != 2005521702) {
            int var10000 = (1574199481 ^ var2) - -127355321;
        }

        return Double.longBitsToDouble(var0);
    }

    private static boolean id_3128(HitboxModule var0, class_238 var1, class_243 var2, class_243 var3, double var4) {
        int var6 = 1213658452;
        var6 = Integer.rotateLeft(var6 * -1472875707, 9) ^ -430910879;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var6, 2);
        int var7 = var6 ^ 1129641063;
        if ((var7 ^ var6) != 1129641063) {
            int var10000 = (184680755 ^ var6) + 1513820008;
        }

        return var0.id_3119(var1, var2, var3, var4);
    }

    private static String[] y0jw5jmnnk(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_2800() {
        int var3 = -1176253177;
        var3 = Integer.rotateLeft(var3 * 1021942435, 7) ^ 589668712;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 1353503518;
        if ((var4 ^ var3) != 1353503518) {
            int var10000 = (-380690919 ^ var3) + -975063192;
        }

        return Cls_391(this) && this.id_3036.id_0179() && mc.field_1692 instanceof class_1309 var1 && this.id_3087(var1) && this.id_3102(var1);
    }
}
