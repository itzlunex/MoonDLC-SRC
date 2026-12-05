package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2394;
import net.minecraft.class_2586;

@ModuleInfo(name = "Optimization", category = ModuleCategory.Cls_213, desc = "Reduces expensive client rendering work")
public class OptimizationModule extends ModuleBase {
    private final Cls_214 id_6919 = new Cls_214(this, "Disable Particles").id_0305(false);
    private final Cls_214 Cls_763 = new Cls_214(this, "Particl".concat("e Budget")).id_0305(true);
    private final Cls_366 id_6920 = new Cls_366(this, "Particles Per Tick", this::id_6921)
        .id_0154(Float.intBitsToFloat(-580697836 + 1679605484))
        .id_0155(Float.intBitsToFloat(188572144 ^ 1337811440))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-298678878) ^ 69291127))
        .id_0157(Float.intBitsToFloat(-1817577621 - 1344927595));
    private final Cls_214 id_6815 = new Cls_214(this, "Disable Block Entities").id_0305(false);
    private final Cls_214 id_6922 = new Cls_214(this, "Block Entity Distance").id_0305(true);
    private final Cls_366 id_6923 = new Cls_366(this, "Block En".concat("tity Range"), this::id_6924)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1505180747 ^ 1505179739, 20)))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(564860295 ^ 564862439, 19)))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(2020518474 ^ 2053810762, 5)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-314316874 ^ -314380874, 14)));
    private final Cls_214 id_6925 = new Cls_214(this, "Entity D".concat("istance")).id_0305(false);
    private final Cls_366 id_6926 = new Cls_366(this, "Entity Range", this::id_2337)
        .id_0154(Float.intBitsToFloat(-2088982342 ^ -1023629126))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(2125118107 ^ -22365480, 24)))
        .id_0156(Float.intBitsToFloat(-1896875726 - 1307572530))
        .id_0157(Float.intBitsToFloat(Integer.reverse(844512169) ^ -690197940));
    private final Cls_214 id_6927 = new Cls_214(this, "Cull Invisibl".concat("e Entities")).id_0305(false);
    private final Cls_214 id_6928 = new Cls_214(this, "Disable Weather").id_0305(false);
    private final Cls_214 id_6929 = new Cls_214(this, "Disable ".concat("Clouds")).id_0305(false);
    private final Cls_214 id_6930 = new Cls_214(this, "Disable E".concat("nchant Glint")).id_0305(false);
    private final Cls_214 id_6931 = new Cls_214(this, "Disable Nausea").id_0305(true);
    private int id_4129;
    private static OptimizationModule id_6932;
    private final Cls_255<Cls_024> id_6933 = this::id_6934;
    private static final int id_1399 = 11398020;
    private static final int id_6935 = 948421357;
    private static final int id_6936 = 438931448;
    private static final int id_2017 = 1756512858;
    private static final int t42wmdrt03o = 807587452;
    private static final int sotsm3b09 = 741934312;

    public OptimizationModule() {
        id_6932 = this;
    }



    private static String id_2782(String var0, int var1, int var2, int var3) {
        int var6 = -1809039946;
        var6 = Integer.rotateLeft(var6 * 808807261, 21) ^ 764363657;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 1499996799;
        if ((var7 ^ var6) != 1499996799) {
            int var10000 = (-851173431 ^ var6) + -2144922899;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -136442928) + var2 ^ var5 * -381242823) ^ id_1399) + id_6935);
        }

        return new String(var4);
    }

    public boolean id_6937() {
        int var1 = 1347055868;
        var1 = Integer.rotateLeft(var1 * 540416045, 27) ^ -569770687;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ 44972326;
        if ((var2 ^ var1) != 44972326) {
            int var10000 = (1390692826 ^ var1) + 1372738533;
        }

        return this.id_0007() && this.id_6930.id_0179();
    }

    public static OptimizationModule id_6938() {
        int var0 = 1703957098;
        var0 = Integer.rotateLeft(var0 * 990854495, 21) ^ -398963990;
        int var1 = var0 ^ -624991903;
        if ((var1 ^ var0) != -624991903) {
            int var10000 = (-1087425781 ^ var0) + -184295383;
        }

        return id_6932;
    }

    public boolean id_6939(class_2394 var1) {
        boolean var2 = false;
        int var5 = 0;
        int var3 = Cls_276.Cls_816(642063236);
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = -1784188395 + var3;

        while (true) {
            var5 = var4 - var3;
            if (var5 == 1005035437) {
                int var10000 = Integer.rotateLeft(-496404411 ^ var3, 15) - 1864576918;
                var10000 = (int)(2367721840666012495L ^ var3 ^ 5872838062550674534L);
                var4 = (int)(-2055780301 + var3 ^ 4747671784677768339L ^ 4747671784677768339L);
                Cls_276.id_5395(-930578336, var3);
                var10000 = (int)(6250989520352345109L ^ var3 ^ 1063467605149155502L);
                var10000 = (int)(8556014245448837433L ^ var3 ^ -2427705309610557269L);
                var4 = -1784188395 + var3 ^ -1179517784 ^ -1179517784;
                var5 += 4;
            } else if (var5 != 1006663515) {
                if (var5 != 494459023) {
                    if (var5 != 1261271149) {
                        if (var5 != -1677221384) {
                            switch (var5) {
                                case -2110637805:
                                    int var108 = (Integer.rotateRight(-1277361962 ^ var3, 9) - -870270683) * -1277361961;
                                    var2 = false;
                                    var4 = 986026190 + var3;
                                    var108 = Integer.rotateLeft(-160124723 ^ var3, 17) - -595654642;
                                    var108 = (int)(3802760952170212175L ^ var3 ^ -4571009473321515939L);
                                    var4 = (int)(787559012 + var3 ^ -2434204039257042058L ^ -2434204039257042058L);
                                    var5++;
                                    break;
                                case -1918338344:
                                    int var107 = (Integer.rotateRight(1476608094 ^ var3, 14) - -1396544867) * 1476608095;

                                    try {
                                        var4 = Integer.reverse(Integer.reverse(-1784188395 + var3));
                                    } catch (IllegalArgumentException var9) {
                                        var4 = -1784188395 + var3 ^ -1671962658 ^ -1671962658;
                                    }
                                    break;
                                case -1784188395:
                                    Cls_276.id_5395(-1729728384, var3);
                                    int var104 = (int)(491183976913468437L ^ var3 ^ -1224361005555015565L);
                                    if (this.id_0007()) {
                                        var104 = (int)(-8431421567751654603L ^ var3 ^ -2814149970137139158L);
                                        var4 = Integer.reverse(Integer.reverse(-546460383 + var3));
                                        var104 = (int)(-2553034884120902167L ^ var3 ^ 7343573453686183154L);
                                        var4 = -1021039606 + var3;
                                        var5 += 2;
                                    } else {
                                        try {
                                            var5 += 5;
                                            var4 = (int)(1517805126 + var3 ^ -8995867339182988994L ^ -8995867339182988994L);
                                        } catch (ArithmeticException var14) {
                                            var4 = Integer.reverse(Integer.reverse(1517805126 + var3));
                                        }

                                        var5 -= 5;
                                    }
                                    break;
                                case -1656448692:
                                    int var101 = (Integer.rotateLeft(-1275689667 ^ var3, 9) - -818429538) * -1275689667;
                                    var101 = (int)(8161695704370441039L ^ var3 ^ -6093226147372773543L);
                                    var2 = false;
                                    var4 = Integer.reverse(Integer.reverse(787559012 + var3));
                                    var101 = Integer.rotateRight(-822973201 ^ var3, 12) - 330879020;
                                    var5 -= 2;
                                    break;
                                case -1613136617:
                                    int var96 = Integer.rotateLeft(-753300891 ^ var3, 13) - -1804246666;
                                    var96 = (int)(1273151280706284367L ^ var3 ^ -5350132208856625529L);
                                    var4 = (int)(1470592253 + var3 ^ -2128935940437421551L ^ -2128935940437421551L);
                                    var96 = (Integer.rotateRight(2044015322 ^ var3, 18) + -986789983) * 2044015323;
                                    var96 = (int)(3764245122817942145L ^ var3 ^ 7822029818163479979L);
                                    var4 = -1793993305 + var3 ^ 621513499 ^ 621513499;
                                    var96 = (int)(-6907678258758686773L ^ var3 ^ 216589824322235796L);
                                    var4 = (int)(-1784188395 + var3 ^ 4799709016480357877L ^ 4799709016480357877L);
                                    break;
                                case -1576025743:
                                    int var94 = (Integer.rotateLeft(2067311573 ^ var3, 18) - -264606202) * 2067311573;
                                    var94 = (int)(-5077239135247996081L ^ var3 ^ -675395795646095675L);
                                    var4 = (int)(-1784188395 + var3 ^ 8885352008317030201L ^ 8885352008317030201L);
                                    break;
                                case -1460098399:
                                    int var93 = Integer.rotateLeft(-1693408600 ^ var3, 6) + -882814573;
                                    this.id_4129++;
                                    var2 = true;

                                    try {
                                        var4 = 787559012 + var3 + 333118956 - 333118956;
                                    } catch (IllegalArgumentException var11) {
                                        var4 = 787559012 + var3;
                                    }

                                    var5 += 3;
                                    break;
                                case -1021039606:
                                    int var89 = (Integer.rotateLeft(1063769881 ^ var3, 10) + -1309627582) * 1063769881;
                                    var89 = (int)(-156085415880365233L ^ var3 ^ 1096770657724159611L);
                                    if (!this.id_6919.id_0179()) {
                                        var4 = Integer.reverse(Integer.reverse(1006663515 + var3));
                                        var89 = Integer.rotateLeft(-646516991 ^ var3, 14) + 1506054234;
                                        var89 = (int)(2000795861081451343L ^ var3 ^ 9153710391090059865L);
                                        var5--;
                                    } else {
                                        var4 = Integer.reverse(Integer.reverse(-2110637805 + var3));
                                    }
                                    break;
                                case -453825051:
                                    int var86 = Integer.rotateLeft(-2044781460 ^ var3, 3) - 1109528655;
                                    var4 = 2040191185 + var3 ^ 2066160945 ^ 2066160945;
                                    var86 = (Integer.rotateLeft(-1081651951 ^ var3, 10) + 901772362) * -1081651951;
                                    var86 = (int)(9022367207292988239L ^ var3 ^ 4262801195765684154L);

                                    try {
                                        var5--;
                                        if ((7513673543592919921L ^ var3 | 1L) == 0L) {
                                            throw new NoSuchElementException();
                                        }

                                        var4 = -1784188395 + var3 ^ 503031785 ^ 503031785;
                                    } catch (NoSuchElementException var8) {
                                        var4 = (int)(-1784188395 + var3 ^ 5843200080448257978L ^ 5843200080448257978L);
                                    }

                                    var5 -= 5;
                                    break;
                                case -153189863:
                                    int var82 = Integer.rotateLeft(667211757 ^ var3, 7) - -718027538;
                                    var82 = (int)(-1912207056843773105L ^ var3 ^ 1067497260146255677L);
                                    var4 = (int)(-1634202593 + var3 ^ -9059629094232637034L ^ -9059629094232637034L);
                                    var82 = (Integer.rotateLeft(-1507849932 ^ var3, 7) - 574536839) * -1507849931;
                                    var82 = (int)(2552625616796149583L ^ var3 ^ -8970475741565555960L);
                                    var4 = -1784188395 + var3 + 804669802 - 804669802;
                                    var5 -= 3;
                                    break;
                                case 295558180:
                                    int var81 = Integer.rotateLeft(-1462202520 ^ var3, 8) + 1989606611;
                                    var2 = true;

                                    try {
                                        var5 -= 3;
                                        var4 = 787559012 + var3;
                                    } catch (IllegalStateException var12) {
                                        var4 = 787559012 + var3 ^ -1298645132 ^ -1298645132;
                                    }

                                    var5 += 5;
                                    break;
                                case 698523174:
                                    int var78 = Integer.rotateRight(669689354 ^ var3, 7) + -641222031;
                                    var4 = Integer.reverse(Integer.reverse(1480699714 + var3));
                                    var78 = Integer.rotateLeft(-640235028 ^ var3, 14) - 1700795087;
                                    var4 = Integer.reverse(Integer.reverse(1637394843 + var3));
                                    var78 = Integer.rotateRight(818419267 ^ var3, 9) + -325562024;
                                    var4 = Integer.reverse(Integer.reverse(-1784188395 + var3));
                                    var5 -= 3;
                                    break;
                                case 771719398:
                                    int var76 = (Integer.rotateRight(1895995447 ^ var3, 17) - -1280438812) * 1895995447;
                                    var4 = 97527063 + var3 + 1140394681 - 1140394681;
                                    var76 = (Integer.rotateLeft(-828589828 ^ var3, 12) - 156763583) * -828589827;
                                    var4 = -1784188395 + var3 + -923101753 - -923101753;
                                    break;
                                case 787559012:
                                    return var2;
                                case 1006566359:
                                    int var73 = (Integer.rotateLeft(-1501762823 ^ var3, 7) + 763237218) * -1501762823;
                                    var73 = (int)(7263818858267732815L ^ var3 ^ 8428630851083396173L);
                                    if (!this.Cls_763.id_0179()) {
                                        var73 = (int)(5288130608405460027L ^ var3 ^ -8000007628693356777L);
                                        var4 = 295558180 + var3 ^ -2106282000 ^ -2106282000;
                                        var5 += 4;
                                    } else {
                                        try {
                                            var5 -= 4;
                                            if ((5120006172769459301L ^ var3 | 1L) == 0L) {
                                                throw new IllegalArgumentException();
                                            }

                                            var4 = 1316332425 + var3 ^ 57298460 ^ 57298460;
                                        } catch (IllegalArgumentException var15) {
                                            var4 = 1316332425 + var3 + -367045117 - -367045117;
                                        }

                                        var5 -= 3;
                                    }
                                    break;
                                case 1018769880:
                                    int var71 = (Integer.rotateRight(-1313948362 ^ var3, 9) - -2004449083) * -1313948361;
                                    var4 = (int)(-1033605281 + var3 ^ 6117353333714708528L ^ 6117353333714708528L);
                                    var71 = (Integer.rotateLeft(-1662921516 ^ var3, 6) - 62285031) * -1662921515;

                                    try {
                                        var5 -= 3;
                                        if ((2599974985863325789L ^ var3 | 1L) == 0L) {
                                            throw new ArithmeticException();
                                        }

                                        var4 = -1784188395 + var3 + 1920089081 - 1920089081;
                                    } catch (ArithmeticException var7) {
                                        var4 = -1784188395 + var3 ^ 1577698436 ^ 1577698436;
                                    }
                                    break;
                                case 1064421002:
                                    int var69 = Integer.rotateRight(1044110443 ^ var3, 10) + -1919070160;
                                    var4 = 1355613789 + var3 ^ -587065912 ^ -587065912;
                                    var69 = (Integer.rotateRight(222498359 ^ var3, 4) - -1619240988) * 222498359;
                                    var4 = Integer.reverse(Integer.reverse(-1784188395 + var3));
                                    var5++;
                                    break;
                                case 1316332425:
                                    int var66 = (Integer.rotateLeft(-1494441571 ^ var3, 7) - 990196030) * -1494441571;
                                    var66 = (int)(7232235232141044559L ^ var3 ^ -2148072873796213395L);
                                    if (this.id_4129 < id_6940(this.id_6920.id_1840())) {
                                        var4 = -2031158601 + var3 + -536375875 - -536375875;
                                        var66 = Integer.rotateRight(1213685411 ^ var3, 12) + -957213448;
                                        var4 = Integer.reverse(Integer.reverse(-1460098399 + var3));
                                        var5 -= 2;
                                    } else {
                                        try {
                                            var5 -= 5;
                                            if ((6406949449428858277L ^ var3 | 1L) == 0L) {
                                                throw new UnsupportedOperationException();
                                            }

                                            var4 = -1656448692 + var3 ^ 906482954 ^ 906482954;
                                        } catch (UnsupportedOperationException var10) {
                                            var4 = -1656448692 + var3 + 1538831094 - 1538831094;
                                        }

                                        var5 -= 3;
                                    }
                                    break;
                                case 1517805126:
                                    int var65 = Integer.rotateRight(-312628318 ^ var3, 16) + -1028298791;
                                    var2 = true;

                                    try {
                                        var5 += 2;
                                        var4 = Integer.reverse(Integer.reverse(787559012 + var3));
                                    } catch (IllegalStateException var13) {
                                        var4 = 787559012 + var3 + -1417920388 - -1417920388;
                                    }
                                    break;
                                case 1813674969:
                                    int var62 = (Integer.rotateLeft(-736532652 ^ var3, 13) - -1284431257) * -736532651;
                                    var4 = 129373998 + var3 ^ 503598415 ^ 503598415;
                                    var62 = Integer.rotateLeft(187277960 ^ var3, 4) + 1583893939;
                                    var4 = -1784188395 + var3;
                                    var62 = Integer.rotateLeft(100226724 ^ var3, 3) - -1114694377;
                                    var5--;
                                    break;
                                default:
                                    int var61 = (Integer.rotateLeft(-1536211856 ^ var3, 7) + -304682805) * -1536211855;
                                    var4 = -1784188395 + var3;
                            }
                        } else {
                            int var111 = (Integer.rotateRight(1822308378 ^ var3, 16) + 730229345) * 1822308379;

                            try {
                                var5 -= 4;
                                if ((-2960532269488801467L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = (int)(-1784188395 + var3 ^ 4081566023916859534L ^ 4081566023916859534L);
                            } catch (NoSuchElementException var6) {
                                var4 = Integer.reverse(Integer.reverse(-1784188395 + var3));
                            }

                            var5 += 2;
                        }
                    } else {
                        int var112 = (Integer.rotateLeft(891661397 ^ var3, 9) - 1944944006) * 891661397;
                        var112 = (int)(-606012978489922737L ^ var3 ^ -459223013532351745L);
                        var4 = 896576717 + var3 ^ -1902651600 ^ -1902651600;
                        var112 = Integer.rotateRight(66385519 ^ var3, 3) - 2131195564;
                        var4 = Integer.reverse(Integer.reverse(754665788 + var3));
                        var112 = (Integer.rotateLeft(1240698417 ^ var3, 12) + -119810262) * 1240698417;
                        var112 = (int)(-8412407392371414193L ^ var3 ^ -4798441254503793837L);
                        var4 = -1784188395 + var3 ^ -147436865 ^ -147436865;
                        var5 += 3;
                    }
                } else {
                    int var117 = (Integer.rotateRight(1084282899 ^ var3, 11) + -673724024) * 1084282899;
                    var117 = (int)(-657616469809813130L ^ var3 ^ -6346467256833523602L);
                    var4 = Integer.reverse(Integer.reverse(713764214 + var3));
                    var117 = (int)(-8315715955326962256L ^ var3 ^ -5351516797285255968L);
                    var4 = -1784188395 + var3 + -154681727 - -154681727;
                }
            } else {
                int var120 = (Integer.rotateLeft(294572572 ^ var3, 5) - 615059615) * 294572573;
                if (!this.Cls_763.id_0179()) {
                    var4 = 295558180 + var3 ^ -255292936 ^ -255292936;
                    var120 = (Integer.rotateLeft(-530444547 ^ var3, 15) - 809332702) * -530444547;
                    var120 = (int)(2508681739607796559L ^ var3 ^ -4832218251708995472L);
                    var5 -= 5;
                } else {
                    var4 = -1073467366 + var3;
                    var120 = (Integer.rotateLeft(-1103689540 ^ var3, 10) - 218607103) * -1103689539;
                    var4 = 1316332425 + var3;
                }
            }
        }
    }

    public boolean id_6941() {
        int var1 = Cls_276.Cls_816(1601651988);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1795653079;
        if ((var2 ^ var1) != 1795653079) {
            int var10000 = Integer.rotateRight(879769795 ^ var1, 9) + 1576304344;
        }

        return this.id_0007() && this.id_6919.id_0179();
    }

    private static String[] lo4t5778v587v(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private boolean id_6921() {
        int var1 = Cls_276.Cls_816(-426803824);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 527296901;
        if ((var2 ^ var1) != 527296901) {
            int var10000 = (Integer.rotateLeft(-102591467 ^ var1, 18) - 1187876294) * -102591467;
            var10000 = (int)(4273979990515968847L ^ var1 ^ -8565702342799139983L);
        }

        int var5 = this.Cls_763.id_0179() && !this.id_6919.id_0179() ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 2773;
        }

        return var5 != 0;
    }

    private static CallSite qcvs57emf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ t42wmdrt03o ^ var1.hashCode() ^ var5 + sotsm3b09 ^ var8 * 979152587 ^ t42wmdrt03o, 15) ^ sotsm3b09
                );
            }

            String[] var9 = lo4t5778v587v(new String(var7));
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

    private static CallSite Cls_630(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1797947202;
            var15 = Integer.rotateLeft(var15 * 1642651073, 16) ^ -1929106689;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 23);
            int var16 = var15 ^ -542817425;
            if ((var16 ^ var15) != -542817425) {
                int var10000 = (1265681361 ^ var15) + 542074158;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6936 ^ var1.hashCode() ^ var5 + id_2017 + var8 * -710891117) + id_6936) ^ id_2017);
            }

            String[] var9 = id_6942(new String(var7));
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

    private void id_6934(Cls_024 var1) {
        int var2 = -1615868135;
        var2 = Integer.rotateLeft(var2 * -1070309523, 9) ^ 274775561;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -814468394;
        if ((var3 ^ var2) != -814468394) {
            int var10000 = (1356594639 ^ var2) + 885589515;
        }

        this.id_4129 = 0;
    }

    private boolean id_2337() {
        int var1 = 1306999643;
        var1 = Integer.rotateLeft(var1 * -2066444847, 27) ^ 425869168;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 507536217;
        if ((var2 ^ var1) != 507536217) {
            int var10000 = (1403475970 ^ var1) + -1117280720;
        }

        return !this.id_6925.id_0179();
    }

    private boolean id_6924() {
        try {
            int var1 = -1747263712;
            var1 = Integer.rotateLeft(var1 * 316214211, 6) ^ 910116891;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -584375939;
            if ((var2 ^ var1) != -584375939) {
                int var10000 = (1257373277 ^ var1) + 1860393184;
            }

            if ((791 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_6922.id_0179() || this.id_6815.id_0179();
        }
    }

    public boolean id_6943(class_2586 var1) {
        if (!this.id_0007() || var1 == null) {
            return true;
        } else if (this.id_6815.id_0179()) {
            return false;
        } else if (this.id_6922.id_0179() && mc.field_1724 != null) {
            double var2 = this.id_6923.id_1840();
            return mc.field_1724.method_5707(var1.method_11016().method_46558()) <= var2 * var2;
        } else {
            return true;
        }
    }

    public boolean id_6944(class_1297 var1) {
        if (!this.id_0007() || var1 == null || var1 == mc.field_1724 || var1 instanceof class_1657) {
            return true;
        } else if (this.id_6927.id_0179() && var1.method_5767()) {
            return false;
        } else if (this.id_6925.id_0179() && mc.field_1724 != null) {
            double var2 = this.id_6926.id_1840();
            return mc.field_1724.method_5858(var1) <= var2 * var2;
        } else {
            return true;
        }
    }

    private static String[] id_6942(String var0) {
        int var5 = Cls_276.Cls_816(-785433318);
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 14);
        int var6 = var5 ^ -597517907;
        if ((var6 ^ var5) != -597517907) {
            int var10000 = (Integer.rotateRight(223192247 ^ var5, 4) - -1597730460) * 223192247;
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

    public boolean id_6945() {
        int var1 = -1818133427;
        var1 = Integer.rotateLeft(var1 * 1775851755, 6) ^ 2075315765;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ 655972548;
        if ((var2 ^ var1) != 655972548) {
            int var10000 = (-1263000439 ^ var1) + 369938626;
        }

        return this.id_0007() && this.id_6931.id_0179();
    }

    public boolean id_6946() {
        int var1 = -585711279;
        var1 = Integer.rotateLeft(var1 * 1707479485, 14) ^ -1641858991;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 457617984;
        if ((var2 ^ var1) != 457617984) {
            int var10000 = (-967806191 ^ var1) + 277341634;
        }

        return id_6947(this) && this.id_6928.id_0179();
    }

    public boolean id_6948() {
        int var1 = -1879789532;
        var1 = Integer.rotateLeft(var1 * 1547982503, 9) ^ 1698513674;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2007638184;
        if ((var2 ^ var1) != -2007638184) {
            int var10000 = (128020348 ^ var1) - 1164984114;
        }

        return this.id_0007() && this.id_6929.id_0179();
    }

    private static int id_6940(float var0) {
        int var1 = Cls_276.Cls_816(-1807271913);
        int var2 = var1 ^ -6195039;
        if ((var2 ^ var1) != -6195039) {
            int var10000 = (Integer.rotateRight(1810251958 ^ var1, 16) - 356480325) * 1810251959;
        }

        return Math.round(var0);
    }

    private static boolean id_6947(OptimizationModule var0) {
        int var1 = Cls_276.Cls_816(1768671099);
        int var2 = var1 ^ 1072556895;
        if ((var2 ^ var1) != 1072556895) {
            int var10000 = Integer.rotateLeft(1451633700 ^ var1, 13) - 2124216215;
        }

        return var0.id_0007();
    }
}
