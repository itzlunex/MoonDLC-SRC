package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1268;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1829;
import net.minecraft.class_2596;
import net.minecraft.class_2886;
import net.minecraft.class_746;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "Upward Pearl", category = ModuleCategory.id_2772, desc = "Throws a pearl and wind charge upward in sequence")
public class UpwardPearlModule extends ModuleBase {
    private static final float id_0742 = -89.5F;
    private static final float id_1605 = 89.5F;
    private final Cls_095 id_5934 = new Cls_095(this, "Execute Key");
    private final Cls_095 id_0610 = new Cls_095(this, "Jump Execute Key");
    private final Cls_366 Cls_781 = new Cls_366(this, "Wind Delay").id_0154(1.0F).id_0155(Float.intBitsToFloat(Integer.rotateLeft(762814138 ^ 234331834, 1))).id_0156(1.0F).id_0157(2.0F);
    private final Cls_366 id_5935 = new Cls_366(this, "Hop Height")
        .id_0154(Float.intBitsToFloat(-2037798178 - 1203559953))
        .id_0155(Float.intBitsToFloat(-499721835 + 1575560811))
        .id_0156(Float.intBitsToFloat(349412686 ^ 698306947))
        .id_0157(1.0F);
    private final Cls_366 id_5936 = new Cls_366(this, "Hop Timeout")
        .id_0154(2.0F)
        .id_0155(Float.intBitsToFloat(-335241644 - -1436246444))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1287547955 - 197028915));
    private Cls_123 id_1268 = Cls_123.id_2608;
    private Cls_693 id_0825;
    private Cls_693 id_5539;
    private boolean id_4885;
    private boolean id_0757;
    private boolean id_5937;
    private boolean id_5938;
    private boolean id_5939;
    private boolean id_5940;
    private int id_5941 = -1;
    private int id_5942;
    private int id_2642;
    private double Cls_712;
    private float AutoTrapModule;
    private float id_5943;
    private final Cls_255<Cls_024> id_5944 = this::id_3158;
    private final Cls_255<Cls_055> id_5945 = this::id_5946;
    private static final int id_5947 = 95327083;
    private static final int id_5948 = -725968595;
    private static final int id_4188 = -1866489695;
    private static final int id_5949 = -345989216;
    private static final int dp9249lemlf75 = 468314171;
    private static final int yfy6qlh5mjr = 433830017;



    @Override
    public void nt() {
        int var3 = 0;
        int var1 = -1872470439;
        var1 = Integer.rotateLeft(var1 * 1410516917, 15) ^ -2005554309;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.reverse(Integer.reverse((var1 ^ -2131149239 ^ 1048537385) + 1048537385));

        while (true) {
            var3 = var2 - 1048537385 ^ 1048537385 ^ var1;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -1651889112) {
                        int var71 = Integer.rotateLeft(330525197 ^ var1, 5) - 1729590990;
                        var71 = (int)(-3386209733700162737L ^ var1 ^ 8435386250524364754L);
                        id_5950();
                        throw null;
                    }

                    if (var3 == 116185152) {
                        int var69 = Integer.rotateLeft(2096808581 ^ var1, 18) - 649801046;
                        var69 = (int)(-4735415469982028977L ^ var1 ^ 2594217533824880961L);

                        try {
                            var3 += 4;
                            if ((-1969770526333354137L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = (var1 ^ -2131149239 ^ 1048537385) + 1048537385 ^ -259877396 ^ -259877396;
                        } catch (ArithmeticException var4) {
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -2131149239 ^ 1048537385) + 1048537385));
                        }
                        continue;
                    }

                    int var66 = (Integer.rotateLeft(-296136943 ^ var1, 16) + -517066166) * -296136943;
                    var66 = (int)(3236928336958909263L ^ var1 ^ 4551031571917435910L);
                    break;
                case 1:
                    if (var3 == -1591150359) {
                        int var63 = Integer.rotateRight(-2047840185 ^ var1, 3) - 1014708180;
                        var2 = (int)((var1 ^ -494306640 ^ 1048537385) + 1048537385 ^ 6769721298329122220L ^ 6769721298329122220L);
                        var63 = Integer.rotateRight(495227234 ^ var1, 6) + -1754580455;
                        var2 = (var1 ^ -2131149239 ^ 1048537385) + 1048537385 + 825199289 - 825199289;
                        var63 = (Integer.rotateLeft(-998640744 ^ var1, 11) + -819847517) * -998640743;
                        continue;
                    }

                    if (var3 == -2131149239) {
                        int var58 = (Integer.rotateRight(-1803425774 ^ var1, 5) + 1620329) * -1803425773;
                        if (Cls_834.id_0021()) {
                            var58 = (int)(5913333050305726035L ^ var1 ^ 4564592468535871985L);
                            var2 = (int)((var1 ^ 455001566 ^ 1048537385) + 1048537385 ^ 7506813709429598116L ^ 7506813709429598116L);
                            var58 = (int)(8498063974838391317L ^ var1 ^ -7123875331008805361L);
                            var2 = (var1 ^ 1209354741 ^ 1048537385) + 1048537385;
                            var3++;
                        } else {
                            var2 = (var1 ^ -1651889112 ^ 1048537385) + 1048537385 ^ 1768303892 ^ 1768303892;
                            var58 = (Integer.rotateLeft(79048253 ^ var1, 3) - -1771226978) * 79048253;
                            var58 = (int)(-4178073816136357041L ^ var1 ^ -184503436262759976L);
                        }
                        continue;
                    }

                    if (var3 == -993179343) {
                        int var54 = Integer.rotateRight(1103773958 ^ var1, 11) - -69501195;
                        var2 = (var1 ^ -1122770496 ^ 1048537385) + 1048537385 + -69186932 - -69186932;
                        var54 = (Integer.rotateRight(1888111386 ^ var1, 17) + -1524844703) * 1888111387;
                        var54 = (int)(-7811149482045697647L ^ var1 ^ -8310237719535777053L);
                        var2 = (var1 ^ -1529857722 ^ 1048537385) + 1048537385;
                        var54 = (int)(-7012309273216346246L ^ var1 ^ 8560244710735777935L);
                        var2 = (var1 ^ -2131149239 ^ 1048537385) + 1048537385;
                        var3 += 4;
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == -1512951124) {
                        int var53 = (Integer.rotateLeft(1763437436 ^ var1, 16) - -1094769857) * 1763437437;

                        try {
                            if ((-8305943336535053237L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = (int)((var1 ^ -2131149239 ^ 1048537385) + 1048537385 ^ 8754768104656387039L ^ 8754768104656387039L);
                        } catch (ArithmeticException var5) {
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -2131149239 ^ 1048537385) + 1048537385));
                        }

                        var3 += 5;
                        continue;
                    }

                    if (var3 == 219517996) {
                        int var48 = (Integer.rotateLeft(-1401809739 ^ var1, 8) - -433184474) * -1401809739;
                        var48 = (int)(7980583633647102799L ^ var1 ^ -8619745538327613360L);
                        var2 = (int)((var1 ^ -1270217835 ^ 1048537385) + 1048537385 ^ 3005082328991128447L ^ 3005082328991128447L);
                        var48 = Integer.rotateLeft(-1015049340 ^ var1, 11) - -1328513993;
                        var48 = (int)(-3018871286540418924L ^ var1 ^ 6660457644837175780L);
                        var2 = (var1 ^ 2048570290 ^ 1048537385) + 1048537385;
                        var48 = (int)(5094547469548928770L ^ var1 ^ 1345493387828207799L);
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -2131149239 ^ 1048537385) + 1048537385));
                        var3 += 4;
                        continue;
                    }

                    if (var3 == 1906286572) {
                        int var45 = (Integer.rotateLeft(1570407348 ^ var1, 14) - 1511232007) * 1570407349;
                        var2 = (int)((var1 ^ -879936480 ^ 1048537385) + 1048537385 ^ -3147075755573868068L ^ -3147075755573868068L);
                        var45 = (Integer.rotateLeft(-1108461963 ^ var1, 10) - 70661990) * -1108461963;
                        var45 = (int)(9177377576347560783L ^ var1 ^ -3611742752691629208L);
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -2131149239 ^ 1048537385) + 1048537385));
                        var3--;
                        continue;
                    }

                    if (var3 == -7749036) {
                        int var41 = Integer.rotateLeft(581226857 ^ var1, 7) + 911407858;
                        var41 = (int)(-2299510560303813809L ^ var1 ^ 277115525542735357L);
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -1954555694 ^ 1048537385) + 1048537385));
                        var41 = (Integer.rotateLeft(259319353 ^ var1, 4) + -477790174) * 259319353;
                        var41 = (int)(-3619126067860280497L ^ var1 ^ 7888198895798859357L);

                        try {
                            var3 -= 3;
                            if ((-5501723751250327269L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (var1 ^ -2131149239 ^ 1048537385) + 1048537385 + -83130207 - -83130207;
                        } catch (NoSuchElementException var6) {
                            var2 = (var1 ^ -2131149239 ^ 1048537385) + 1048537385 ^ 2116583831 ^ 2116583831;
                        }

                        var3 -= 4;
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == 379311053) {
                        int var37 = Integer.rotateLeft(2122192041 ^ var1, 18) + 1436688306;
                        var37 = (int)(-4842290353843934385L ^ var1 ^ -8621997338141338552L);
                        var2 = (var1 ^ -2131149239 ^ 1048537385) + 1048537385 + -618873840 - -618873840;
                        var37 = Integer.rotateLeft(485326765 ^ var1, 6) - -2061494994;
                        var37 = (int)(-2422987657428276401L ^ var1 ^ 6796075986161504622L);
                        var3--;
                        continue;
                    }

                    if (var3 == 1209354741) {
                        int var36 = Integer.rotateRight(-780799473 ^ var1, 13) - 1638264588;
                        this.id_5939 = false;
                        this.id_5940 = false;
                        id_5951(this);
                        return;
                    }

                    int var34 = (Integer.rotateLeft(1242255385 ^ var1, 12) + -71544254) * 1242255385;
                    var34 = (int)(-8594558982619337905L ^ var1 ^ 87964341193194658L);
                    break;
                case 6:
                    if (var3 == 1406101326) {
                        int var30 = (Integer.rotateRight(-2118970822 ^ var1, 3) + -1190341567) * -2118970821;
                        var2 = (var1 ^ 1279740080 ^ 1048537385) + 1048537385 ^ 96644078 ^ 96644078;
                        var30 = Integer.rotateRight(-302102069 ^ var1, 16) + -701985072;
                        var2 = (var1 ^ -2131149239 ^ 1048537385) + 1048537385 + -2088978444 - -2088978444;
                        var30 = (Integer.rotateLeft(-841194343 ^ var1, 12) + -233976382) * -841194343;
                        var30 = (int)(1112048964398803791L ^ var1 ^ 7509896527099835148L);
                        continue;
                    }

                    if (var3 == -1806275194) {
                        int var10000 = Integer.rotateLeft(-348404284 ^ var1, 16) - -2137353737;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -957798232 ^ 1048537385) + 1048537385));
                        var10000 = Integer.rotateRight(1593676014 ^ var1, 14) - -2062406643;
                        var2 = (var1 ^ -2131149239 ^ 1048537385) + 1048537385 + -55337765 - -55337765;
                        var10000 = Integer.rotateRight(1040451406 ^ var1, 10) - -2032500307;
                        continue;
                    }
            }

            int var68 = (Integer.rotateRight(2146472638 ^ var1, 18) - -2105580483) * 2146472639;
            var2 = (var1 ^ -2131149239 ^ 1048537385) + 1048537385 + 1449267124 - 1449267124;
        }
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 626026565;
        var1 = Integer.rotateLeft(var1 * 1578017689, 24) ^ -1431005526;
        int var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807 ^ 1569984874 ^ 1569984874;

        while (true) {
            var3 = var2 - -2055502807 ^ -2055502807 ^ var1;
            switch (var3 & 7) {
                case 0:
                case 5:
                default:
                    break;
                case 1:
                    if (var3 == 872619017) {
                        int var59 = (Integer.rotateLeft(-1797182436 ^ var1, 5) - 195163807) * -1797182435;

                        try {
                            var3 -= 3;
                            if ((-4896933758863572673L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807 + -979814385 - -979814385;
                        } catch (NoSuchElementException var7) {
                            var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807 + -1119093210 - -1119093210;
                        }

                        var3 += 5;
                        continue;
                    }
                    break;
                case 2:
                    if (var3 == -476059070) {
                        int var57 = (Integer.rotateRight(-2102403149 ^ var1, 3) + -676743704) * -2102403149;
                        var2 = (int)((var1 ^ -1075928292 ^ -2055502807) + -2055502807 ^ -8608682457990154856L ^ -8608682457990154856L);
                        var57 = (Integer.rotateRight(12024702 ^ var1, 3) - 446010237) * 12024703;
                        var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807;
                        var3--;
                        continue;
                    }

                    if (var3 == 1334145666) {
                        int var54 = (Integer.rotateRight(-1131352005 ^ var1, 10) + -638929312) * -1131352005;
                        var2 = (var1 ^ 1850818754 ^ -2055502807) + -2055502807 ^ -194423160 ^ -194423160;
                        var54 = (Integer.rotateRight(1297463478 ^ var1, 12) - 1639906629) * 1297463479;
                        var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807 ^ -32820671 ^ -32820671;
                        var54 = (Integer.rotateLeft(-1485940588 ^ var1, 7) - 1253726503) * -1485940587;
                        var3 -= 5;
                        continue;
                    }

                    int var52 = Integer.rotateRight(-2006134162 ^ var1, 4) - -1987372403;
                    if (var3 == 1866640850) {
                        var52 = Integer.rotateLeft(-1485825660 ^ var1, 7) - 1257289271;
                        id_5952();
                        throw null;
                    }
                    break;
                case 3:
                    if (var3 == 1647973067) {
                        int var50 = Integer.rotateLeft(-1800394584 ^ var1, 5) + 95587219;
                        var2 = (var1 ^ -2101877443 ^ -2055502807) + -2055502807 ^ -986518670 ^ -986518670;
                        var50 = Integer.rotateRight(2028352007 ^ var1, 18) - -1472352748;
                        var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807 + -1054833246 - -1054833246;
                        var3 -= 4;
                        continue;
                    }

                    if (var3 == -634206965) {
                        int var49 = (Integer.rotateLeft(1321062160 ^ var1, 12) + -1923501525) * 1321062161;
                        id_5953(this);
                        this.id_5939 = false;
                        this.id_5940 = false;
                        return;
                    }
                    break;
                case 4:
                    if (var3 == -1849301028) {
                        int var48 = (Integer.rotateRight(1655634643 ^ var1, 15) + -141689144) * 1655634643;

                        try {
                            if ((-8303176581663896281L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1393111004 ^ -2055502807) + -2055502807));
                        } catch (ArithmeticException var6) {
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1393111004 ^ -2055502807) + -2055502807));
                        }
                        continue;
                    }

                    if (var3 == -1393111004) {
                        int var46 = Integer.rotateLeft(1218607812 ^ var1, 12) - -804619017;
                        if (id_1859()) {
                            var2 = (var1 ^ -634206965 ^ -2055502807) + -2055502807 ^ 2126339568 ^ 2126339568;
                            var3 += 3;
                        } else {
                            var2 = (var1 ^ 951907924 ^ -2055502807) + -2055502807 + 71052442 - 71052442;
                            var46 = (Integer.rotateRight(-515834217 ^ var1, 15) - 1262252932) * -515834217;
                            var2 = (var1 ^ 1866640850 ^ -2055502807) + -2055502807 + 46713935 - 46713935;
                            var3 -= 4;
                        }
                        continue;
                    }

                    int var45 = Integer.rotateLeft(-1366014776 ^ var1, 8) + 676459379;
                    break;
                case 6:
                    if (var3 == -169258074) {
                        int var41 = (Integer.rotateLeft(-1072110543 ^ var1, 11) + 1197556010) * -1072110543;
                        var41 = (int)(192047350184995663L ^ var1 ^ 7595464920019871877L);
                        var2 = (var1 ^ -2079320109 ^ -2055502807) + -2055502807 + -1162966832 - -1162966832;
                        var41 = Integer.rotateLeft(-1554258719 ^ var1, 7) + -864135558;
                        var41 = (int)(7055252600674118479L ^ var1 ^ 7550428923746151939L);

                        try {
                            if ((6796112264913543651L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807 + -1392455509 - -1392455509;
                        } catch (NoSuchElementException var4) {
                            var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807 ^ -968279327 ^ -968279327;
                        }
                        continue;
                    }

                    if (var3 == -1474545786) {
                        int var38 = Integer.rotateLeft(1882109344 ^ var1, 17) + -1710908005;
                        var2 = (var1 ^ 1619472858 ^ -2055502807) + -2055502807 ^ 1338098967 ^ 1338098967;
                        var38 = (Integer.rotateLeft(233106524 ^ var1, 4) - -1290387873) * 233106525;
                        var2 = (var1 ^ 1404331725 ^ -2055502807) + -2055502807 ^ 487696407 ^ 487696407;
                        var38 = Integer.rotateLeft(289389312 ^ var1, 5) + 454378555;
                        var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807 + -1203662901 - -1203662901;
                        var3 += 4;
                        continue;
                    }

                    int var33 = Integer.rotateLeft(-1015588435 ^ var1, 11) - -1345225938;
                    var33 = (int)(127780362965543759L ^ var1 ^ 1319698839279087194L);
                    if (var3 == -467625522) {
                        var33 = Integer.rotateRight(1889073990 ^ var1, 17) - -1495003979;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -1713985968 ^ -2055502807) + -2055502807));
                        var33 = Integer.rotateLeft(-932762304 ^ var1, 12) + 1222384123;

                        try {
                            var3 += 5;
                            if ((8254706913352406613L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1393111004 ^ -2055502807) + -2055502807));
                        } catch (ArithmeticException var8) {
                            var2 = (var1 ^ -1393111004 ^ -2055502807) + -2055502807 ^ 1940985824 ^ 1940985824;
                        }

                        var3 -= 2;
                        continue;
                    }

                    if (var3 == 184222174) {
                        var33 = (Integer.rotateRight(1498782942 ^ var1, 14) - -709124579) * 1498782943;

                        try {
                            var3 -= 5;
                            var2 = (int)((var1 ^ -1393111004 ^ -2055502807) + -2055502807 ^ 3949062563953823778L ^ 3949062563953823778L);
                        } catch (IllegalStateException var5) {
                            var2 = (int)((var1 ^ -1393111004 ^ -2055502807) + -2055502807 ^ 3980188000045680578L ^ 3980188000045680578L);
                        }

                        var3--;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 544984975) {
                        int var10000 = (Integer.rotateRight(-1013157446 ^ var1, 11) + -1269865279) * -1013157445;
                        var2 = (var1 ^ -629231905 ^ -2055502807) + -2055502807;
                        var10000 = (Integer.rotateLeft(672550968 ^ var1, 8) + -552511997) * 672550969;
                        var2 = (var1 ^ -536825256 ^ -2055502807) + -2055502807 ^ -794679322 ^ -794679322;
                        var10000 = (Integer.rotateLeft(-937425739 ^ var1, 12) - 1077817638) * -937425739;
                        var10000 = (int)(761858788739574607L ^ var1 ^ -6313902529113900812L);
                        var2 = (int)((var1 ^ -1393111004 ^ -2055502807) + -2055502807 ^ 8311737386915208225L ^ 8311737386915208225L);
                        continue;
                    }
            }

            int var60 = (Integer.rotateLeft(583670832 ^ var1, 7) + 987171083) * 583670833;
            var2 = (int)((var1 ^ -1393111004 ^ -2055502807) + -2055502807 ^ 465102831533545914L ^ 465102831533545914L);
        }
    }

    private static void id_5954(int var0, int var1) {
        int var2 = Cls_326.id_5876(-1729668536);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 441333383;
        if ((var3 ^ var2) != 441333383) {
            int var10000 = Integer.rotateRight(-2102825777 ^ var2, 3) - -689845172;
        }

        id_3873.id_5955(var0, var1);
    }

    private int id_4687(class_1792 var1) {
        int var2 = 0;
        int var3 = 0;
        int var6 = 0;
        int var4 = Cls_326.id_5876(1039144580);
        int var5 = 834895776 + var4 + -171070295 - -171070295;

        while (true) {
            var6 = var5 - var4;
            if (var6 == 1098397916) {
                int var10000 = Integer.rotateLeft(1241079437 ^ var4, 12) - -107998642;
                var10000 = (int)(-8409363239811093681L ^ var4 ^ 2022260381148822342L);
                var5 = (int)(834895776 + var4 ^ 9147316751496293756L ^ 9147316751496293756L);
                var6 -= 4;
            } else if (var6 != -1323938134) {
                int var41 = Integer.rotateLeft(-1907261343 ^ var4, 4) + 1077684986;
                var41 = (int)(5540322939935976271L ^ var4 ^ -6789032289801522153L);
                if (var6 != -1920848177) {
                    switch (var6) {
                        case -2108902971:
                            var41 = Integer.rotateLeft(601110220 ^ var4, 7) - 1527792111;
                            if (var2 < (Integer.reverse(-1918121200) ^ 148100501)) {
                                try {
                                    var6--;
                                    if ((1390995406794090311L ^ var4 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var5 = -1009675828 + var4 ^ -330241159 ^ -330241159;
                                } catch (UnsupportedOperationException var15) {
                                    var5 = -1009675828 + var4 + 681211032 - 681211032;
                                }
                            } else {
                                var5 = (int)(-1816510384 + var4 ^ -906659184585243041L ^ -906659184585243041L);
                                var41 = Integer.rotateRight(-1168438298 ^ var4, 10) - -1788604395;
                                var5 = (int)(-1589473270 + var4 ^ -1135885116245320522L ^ -1135885116245320522L);
                                var6 += 2;
                            }
                            break;
                        case -1873976683:
                            var41 = Integer.rotateRight(-1343724113 ^ var4, 8) - 1367469932;
                            var41 = (int)(5687866092008723599L ^ var4 ^ 4996388529727156239L);
                            var5 = Integer.reverse(Integer.reverse(834895776 + var4));
                            var6 += 5;
                            break;
                        case -1873648491:
                            var41 = (Integer.rotateLeft(-1067789776 ^ var4, 11) + 1331499787) * -1067789775;
                            var5 = (int)(834895776 + var4 ^ 5619503924233109302L ^ 5619503924233109302L);
                            var41 = (Integer.rotateLeft(1185323696 ^ var4, 11) + -1836426613) * 1185323697;
                            break;
                        case -1835973690:
                            var41 = (Integer.rotateLeft(6602197 ^ var4, 3) - 277912582) * 6602197;
                            var41 = (int)(-4407313297513845937L ^ var4 ^ -2693008428708124547L);
                            var5 = 834895776 + var4 ^ 858056323 ^ 858056323;
                            var6 -= 5;
                            break;
                        case -1589473270:
                            var41 = Integer.rotateLeft(1788320748 ^ var4, 16) - -323387185;
                            var3 = -1;

                            try {
                                var6 -= 3;
                                var5 = Integer.reverse(Integer.reverse(-606749128 + var4));
                            } catch (IllegalStateException var14) {
                                var5 = -606749128 + var4 + -608161415 - -608161415;
                            }

                            var6 += 4;
                            break;
                        case -1009675828:
                            var41 = (Integer.rotateRight(-1047751142 ^ var4, 11) + 1952697441) * -1047751141;
                            if (id_5956(mc.field_1724.method_31548().method_5438(var2), var1)) {
                                var5 = (int)(1383380148 + var4 ^ -1170292699733911286L ^ -1170292699733911286L);
                            } else {
                                var5 = -196124878 + var4;
                            }
                            break;
                        case -748227008:
                            var41 = (Integer.rotateLeft(1489228857 ^ var4, 14) + -1005301214) * 1489228857;
                            var41 = (int)(-7317933761233622193L ^ var4 ^ 682439492006091059L);
                            var3 = -1;
                            var41 = (int)(6121611127587687814L ^ var4 ^ 6104309686522807353L);
                            var5 = (int)(-1566987370 + var4 ^ 3542519091637159315L ^ 3542519091637159315L);
                            var41 = (int)(-6132087889144754346L ^ var4 ^ 1759610758134167581L);
                            var5 = -606749128 + var4 ^ 276563985 ^ 276563985;
                            var6 -= 3;
                            break;
                        case -606749128:
                            return var3;
                        case -513145811:
                            var41 = (Integer.rotateRight(929875162 ^ var4, 9) + -1165396575) * 929875163;

                            try {
                                var6 -= 5;
                                if ((-106523703466780637L ^ var4 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var5 = 834895776 + var4 ^ -1291695564 ^ -1291695564;
                            } catch (ArithmeticException var9) {
                                var5 = (int)(834895776 + var4 ^ 7826176410881625203L ^ 7826176410881625203L);
                            }

                            var6++;
                            break;
                        case -355331360:
                            var41 = Integer.rotateLeft(136890857 ^ var4, 4) + 21893746;
                            var41 = (int)(-3847648770735674545L ^ var4 ^ 3663822445325334757L);
                            var5 = -383213066 + var4 + 673810372 - 673810372;
                            var41 = (Integer.rotateLeft(57063065 ^ var4, 3) + 1842199490) * 57063065;
                            var41 = (int)(-4479928636004832433L ^ var4 ^ -3731088142817022343L);
                            var5 = 834895776 + var4 ^ -774975785 ^ -774975785;
                            break;
                        case -338795454:
                            var41 = Integer.rotateRight(-303302302 ^ var4, 16) + -739192295;

                            try {
                                var6 += 4;
                                if ((-3342231289806604189L ^ var4 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var5 = 834895776 + var4;
                            } catch (IllegalArgumentException var11) {
                                var5 = 834895776 + var4 ^ 878157902 ^ 878157902;
                            }

                            var6 -= 2;
                            break;
                        case -196124878:
                            var41 = (Integer.rotateRight(1079433151 ^ var4, 11) - -824066212) * 1079433151;
                            var2++;

                            try {
                                var6 -= 4;
                                var5 = -2108902971 + var4;
                            } catch (NoSuchElementException var12) {
                                var5 = (int)(-2108902971 + var4 ^ 3323491843390808242L ^ 3323491843390808242L);
                            }

                            var6 += 3;
                            break;
                        case 596752507:
                            var41 = Integer.rotateRight(-450056561 ^ var4, 15) - -993607028;
                            var41 = (int)(-8413205267569358871L ^ var4 ^ 7616841072231365549L);
                            var5 = Integer.reverse(Integer.reverse(-1907793977 + var4));
                            var41 = (int)(9087217360642862985L ^ var4 ^ 7883269059162493417L);
                            var5 = (int)(834895776 + var4 ^ -8108985280973378220L ^ -8108985280973378220L);
                            break;
                        case 755608474:
                            var41 = Integer.rotateLeft(-259243635 ^ var4, 17) - 626626382;
                            var41 = (int)(3620594690314005327L ^ var4 ^ 2454605945376459180L);
                            var5 = 1837906146 + var4;
                            var41 = (Integer.rotateRight(770307218 ^ var4, 8) + -1817035543) * 770307219;
                            var5 = (int)(834895776 + var4 ^ -778113273226576976L ^ -778113273226576976L);
                            var41 = (Integer.rotateLeft(-779617479 ^ var4, 13) + 1674906402) * -779617479;
                            var41 = (int)(1384105936822790991L ^ var4 ^ 6302931826964532155L);
                            var6 -= 4;
                            break;
                        case 834895776:
                            var41 = Integer.rotateLeft(269959488 ^ var4, 5) + -147945989;
                            var2 = -933426646 - -933426655;

                            try {
                                if ((7779103082980926083L ^ var4 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var5 = Integer.reverse(Integer.reverse(-2108902971 + var4));
                            } catch (IllegalArgumentException var13) {
                                var5 = -2108902971 + var4;
                            }

                            var6 -= 5;
                            break;
                        case 1383380148:
                            var41 = Integer.rotateLeft(-1283272728 ^ var4, 9) + -1053504429;
                            var3 = var2;
                            var41 = (int)(5199986144585150558L ^ var4 ^ -2106878318050853499L);
                            var5 = -606749128 + var4 ^ -2125144722 ^ -2125144722;
                            var6 += 2;
                            break;
                        case 2004349384:
                            var41 = Integer.rotateRight(639720971 ^ var4, 7) + -1570241904;

                            try {
                                var6 -= 2;
                                if ((4669498334102828219L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = (int)(834895776 + var4 ^ -245247365762138620L ^ -245247365762138620L);
                            } catch (IllegalStateException var8) {
                                var5 = 834895776 + var4 ^ 1346353917 ^ 1346353917;
                            }

                            var6 -= 5;
                            break;
                        default:
                            var41 = (Integer.rotateRight(-988646345 ^ var4, 11) - -510021148) * -988646345;
                            var5 = 834895776 + var4 ^ -1632585149 ^ -1632585149;
                    }
                } else {
                    var41 = (Integer.rotateRight(-390091598 ^ var4, 16) + 865306825) * -390091597;
                    var5 = 1878547950 + var4 + 681905204 - 681905204;
                    var41 = Integer.rotateLeft(206325633 ^ var4, 4) + -2120595494;
                    var41 = (int)(-3531128063480501425L ^ var4 ^ 3317045274017804332L);

                    try {
                        var6 -= 3;
                        if ((7931369344559266915L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = 834895776 + var4;
                    } catch (NoSuchElementException var7) {
                        var5 = 834895776 + var4;
                    }

                    var6 -= 3;
                }
            } else {
                int var80 = Integer.rotateRight(1831509926 ^ var4, 16) - 1015477333;
                var5 = 303181161 + var4;
                var80 = (Integer.rotateLeft(1817213365 ^ var4, 16) - 572283942) * 1817213365;
                var80 = (int)(-5844872386589693105L ^ var4 ^ 5935888457333796884L);

                try {
                    if ((-3136225536023438315L ^ var4 | 1L) == 0L) {
                        throw new IllegalArgumentException();
                    }

                    var5 = (int)(834895776 + var4 ^ 642145796603875465L ^ 642145796603875465L);
                } catch (IllegalArgumentException var10) {
                    var5 = Integer.reverse(Integer.reverse(834895776 + var4));
                }

                var6 -= 5;
            }
        }
    }

    private boolean id_5957(Cls_693 var1, class_1792 var2) {
        boolean var3 = false;
        int var6 = 0;
        int var4 = -1925071649;
        var4 = Integer.rotateLeft(var4 * -1132723823, 11) ^ -2096128753;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1833615409, 7)));

        while (true) {
            var6 = Integer.rotateRight(var5, 7) ^ var4;
            switch (var6 & 7) {
                case 0:
                    if (var6 == 332864672) {
                        int var84 = Integer.rotateLeft(-108797880 ^ var4, 18) + 995477491;
                        var5 = Integer.rotateLeft(var4 ^ -1062107381, 7);
                        var84 = (Integer.rotateRight(1540659574 ^ var4, 14) - 589051013) * 1540659575;

                        try {
                            if ((-2367121972128270267L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = (int)(Integer.rotateLeft(var4 ^ 1833615409, 7) ^ -926989361845935880L ^ -926989361845935880L);
                        } catch (UnsupportedOperationException var8) {
                            var5 = (int)(Integer.rotateLeft(var4 ^ 1833615409, 7) ^ -7861476400776959289L ^ -7861476400776959289L);
                        }

                        var6--;
                        continue;
                    }

                    if (var6 == 918410072) {
                        int var80 = Integer.rotateRight(-1193059797 ^ var4, 10) + 1743096432;
                        var5 = Integer.rotateLeft(var4 ^ -1662917021, 7) ^ -396810587 ^ -396810587;
                        var80 = (Integer.rotateRight(1345268510 ^ var4, 13) - -1173104675) * 1345268511;
                        var80 = (int)(2326910870981542050L ^ var4 ^ 5712654503311043908L);
                        var5 = Integer.rotateLeft(var4 ^ -2134830525, 7);
                        var80 = (int)(-6468019030317060205L ^ var4 ^ 620597672939676072L);
                        var5 = (int)(Integer.rotateLeft(var4 ^ 1833615409, 7) ^ 4616830543343297700L ^ 4616830543343297700L);
                        var6 += 5;
                        continue;
                    }

                    int var78 = (Integer.rotateRight(-1144533674 ^ var4, 10) - -1047561051) * -1144533673;
                    break;
                case 1:
                    if (var6 == 1607714025) {
                        int var77 = (Integer.rotateLeft(-903773832 ^ var4, 12) + 2121026755) * -903773831;
                        var5 = Integer.rotateLeft(var4 ^ 1833615409, 7) ^ 1559618917 ^ 1559618917;
                        var6--;
                        continue;
                    }

                    if (var6 == 1803686433) {
                        int var75 = Integer.rotateRight(1434937102 ^ var4, 13) - 1606621677;
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 263577690, 7)));
                        var75 = (Integer.rotateRight(-339771918 ^ var4, 16) + -1869750391) * -339771917;

                        try {
                            var6 += 5;
                            var5 = (int)(Integer.rotateLeft(var4 ^ 1833615409, 7) ^ 7983903419562629174L ^ 7983903419562629174L);
                        } catch (IllegalArgumentException var9) {
                            var5 = Integer.rotateLeft(var4 ^ 1833615409, 7) ^ 2117813146 ^ 2117813146;
                        }

                        var6 += 2;
                        continue;
                    }

                    if (var6 == 1833615409) {
                        int var72 = (Integer.rotateRight(-37216033 ^ var4, 18) - -1080452548) * -37216033;
                        if (var1 == null) {
                            var72 = (int)(-8247520478048065188L ^ var4 ^ 3086607234702948036L);
                            var5 = Integer.rotateLeft(var4 ^ -1278798853, 7) ^ -1987434365 ^ -1987434365;
                            var72 = (int)(-5570106721709079832L ^ var4 ^ -30034583911741257L);
                            var5 = Integer.rotateLeft(var4 ^ -1166307129, 7);
                            var6 += 2;
                        } else {
                            try {
                                var6 += 4;
                                var5 = Integer.rotateLeft(var4 ^ -460385101, 7);
                            } catch (UnsupportedOperationException var11) {
                                var5 = Integer.rotateLeft(var4 ^ -460385101, 7) ^ -985810174 ^ -985810174;
                            }
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var6 == 192057410) {
                        int var66 = (Integer.rotateLeft(1044505393 ^ var4, 10) + -1906826710) * 1044505393;
                        var66 = (int)(-219747242207810737L ^ var4 ^ 7451349731943928887L);
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1770792682, 7)));
                        var66 = Integer.rotateLeft(1185187969 ^ var4, 11) + -1840634150;
                        var66 = (int)(-8928906621651457201L ^ var4 ^ -5762211574761085443L);
                        var5 = Integer.rotateLeft(var4 ^ -1460438819, 7) + -689235196 - -689235196;
                        var66 = (Integer.rotateLeft(-1292797135 ^ var4, 9) + -1348761046) * -1292797135;
                        var66 = (int)(8089543603872131919L ^ var4 ^ 6298428227337145686L);
                        var5 = Integer.rotateLeft(var4 ^ 1833615409, 7) + -1347912681 - -1347912681;
                        continue;
                    }

                    if (var6 == 1622268498) {
                        int var65 = (Integer.rotateLeft(-1828413580 ^ var4, 5) - -773001657) * -1828413579;

                        try {
                            var6 += 2;
                            if ((-8266347464478848567L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.rotateLeft(var4 ^ 1833615409, 7) + -380988245 - -380988245;
                        } catch (ArithmeticException var10) {
                            var5 = Integer.rotateLeft(var4 ^ 1833615409, 7) + -408008764 - -408008764;
                        }

                        var6 += 5;
                        continue;
                    }

                    int var64 = Integer.rotateLeft(1734463628 ^ var4, 15) - -1992957905;
                    break;
                case 3:
                    if (var6 == -460385101) {
                        int var61 = (Integer.rotateLeft(809405272 ^ var4, 9) + -604995869) * 809405273;
                        if (!id_5958(id_5959(mc.field_1724.method_31548(), var1.slot()), var2)) {
                            var5 = Integer.rotateLeft(var4 ^ -158187203, 7) + -1929833108 - -1929833108;
                            var61 = Integer.rotateLeft(-1288948063 ^ var4, 9) + -1229439814;
                            var61 = (int)(8187148969056725839L ^ var4 ^ -3726584543189578004L);
                            var5 = Integer.rotateLeft(var4 ^ -1166307129, 7);
                            var6 -= 5;
                        } else {
                            try {
                                var6 -= 4;
                                if ((-4297097090057389315L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = (int)(Integer.rotateLeft(var4 ^ -1840878634, 7) ^ 2199281583677516280L ^ 2199281583677516280L);
                            } catch (IllegalStateException var13) {
                                var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -1840878634, 7)));
                            }

                            var6 -= 4;
                        }
                        continue;
                    }

                    if (var6 == 230584019) {
                        int var58 = (Integer.rotateRight(-40356453 ^ var4, 18) + -1177805568) * -40356453;
                        var5 = Integer.rotateLeft(var4 ^ 1718545133, 7) + -1667103961 - -1667103961;
                        var58 = Integer.rotateRight(-1174052093 ^ var4, 10) + -1962632040;
                        var5 = Integer.rotateLeft(var4 ^ 1833615409, 7);
                        var58 = Integer.rotateLeft(1424842016 ^ var4, 13) + 1293674011;
                        var6 += 4;
                        continue;
                    }
                    break;
                case 4:
                    if (var6 == -694228636) {
                        return var3;
                    }

                    if (var6 == -380605084) {
                        int var54 = Integer.rotateLeft(-631902335 ^ var4, 14) + 1959108570;
                        var54 = (int)(1794475252908354383L ^ var4 ^ 9081652797052132383L);
                        var54 = (int)(8946287508548619981L ^ var4 ^ -3504618890766494306L);
                        var5 = Integer.rotateLeft(var4 ^ -1024258386, 7);
                        var54 = (int)(3687591675502263186L ^ var4 ^ 1683890289930128264L);
                        var5 = (int)(Integer.rotateLeft(var4 ^ 1833615409, 7) ^ -7888870038625339012L ^ -7888870038625339012L);
                        var6++;
                        continue;
                    }

                    int var52 = Integer.rotateLeft(-377813659 ^ var4, 16) - 1245922934;
                    var52 = (int)(3155241409063480143L ^ var4 ^ -6070708149235877310L);
                case 5:
                default:
                    break;
                case 6:
                    if (var6 == -1782846658) {
                        int var50 = (Integer.rotateLeft(-1763340772 ^ var4, 5) - 1244255391) * -1763340771;
                        var5 = Integer.rotateLeft(var4 ^ 1723956377, 7);
                        var50 = (Integer.rotateRight(-1453834701 ^ var4, 8) + -2045958296) * -1453834701;

                        try {
                            var6--;
                            var5 = Integer.rotateLeft(var4 ^ 1833615409, 7);
                        } catch (IllegalStateException var7) {
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1833615409, 7)));
                        }

                        var6--;
                        continue;
                    }

                    if (var6 == -1840878634) {
                        int var49 = Integer.rotateLeft(-634083840 ^ var4, 14) + 1891481915;
                        ((ClientPlayerInteractionManagerAccessor)mc.field_1761).invokeSendSequencedPacket(mc.field_1687, this::id_5960);
                        id_5961(mc.field_1724, class_1268.field_5808);
                        var3 = true;
                        var5 = Integer.rotateLeft(var4 ^ -694228636, 7) + -53278375 - -53278375;
                        continue;
                    }

                    int var48 = (Integer.rotateRight(-190776297 ^ var4, 17) - -1545853436) * -190776297;
                    break;
                case 7:
                    if (var6 == -1855253881) {
                        int var45 = Integer.rotateRight(-646963258 ^ var4, 14) - 1492219957;
                        var5 = Integer.rotateLeft(var4 ^ -1561657796, 7) ^ 1620842104 ^ 1620842104;
                        var45 = (Integer.rotateRight(-1222647365 ^ var4, 9) + 825881824) * -1222647365;
                        var5 = Integer.rotateLeft(var4 ^ -1598644417, 7) + 833613170 - 833613170;
                        var45 = Integer.rotateRight(438277058 ^ var4, 6) + 774931385;
                        var5 = Integer.rotateLeft(var4 ^ 1833615409, 7) ^ -362513131 ^ -362513131;
                        continue;
                    }

                    if (var6 == -1166307129) {
                        int var44 = Integer.rotateRight(2106040650 ^ var4, 18) + 935995185;
                        this.id_5962();
                        var3 = false;

                        try {
                            var6 += 2;
                            if ((888345155669487435L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.rotateLeft(var4 ^ -694228636, 7) ^ -1031603405 ^ -1031603405;
                        } catch (ArithmeticException var12) {
                            var5 = Integer.rotateLeft(var4 ^ -694228636, 7);
                        }

                        var6 -= 2;
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(1505261232 ^ var4, 14) + -508297589) * 1505261233;
            }

            int var79 = Integer.rotateLeft(-206668468 ^ var4, 17) - -2038510737;
            var5 = Integer.rotateLeft(var4 ^ 1833615409, 7) + 61033178 - 61033178;
        }
    }

    private static int id_3047(Cls_320 var0) {
        int var1 = -801949877;
        var1 = Integer.rotateLeft(var1 * -1652184757, 15) ^ -1720880665;
        int var2 = var1 ^ 474860385;
        if ((var2 ^ var1) != 474860385) {
            int var10000 = (-864093142 ^ var1) - 687602178;
        }

        return var0.hotbarSlot();
    }

    private int id_2101(class_1792 var1) {
        int var2 = 0;
        int var3 = 0;
        int var6 = 0;
        int var4 = Cls_326.id_5876(26898092);
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 18);
        int var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ -1253032114 ^ -1253032114;

        while (true) {
            var6 = Integer.reverse(var5) ^ var4 ^ -775353133;
            if (var6 > -335698301) {
                if (var6 > 176133444) {
                    if (var6 > 850009667) {
                        if (var6 == 1177547504) {
                            int var57 = (Integer.rotateRight(-1834049094 ^ var4, 5) + -947702591) * -1834049093;
                            var5 = Integer.reverse(var4 ^ -437678346 ^ -775353133) ^ 1934508824 ^ 1934508824;
                            var57 = (Integer.rotateRight(-1621881673 ^ var4, 6) - 1334520164) * -1621881673;
                            var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ 1870496488 ^ 1870496488;
                            var6 += 2;
                            continue;
                        }

                        if (var6 == 1307178751) {
                            int var53 = Integer.rotateLeft(-36860640 ^ var4, 18) + -1069435365;
                            var5 = (int)(Integer.reverse(var4 ^ 6388290 ^ -775353133) ^ 3514120712948149647L ^ 3514120712948149647L);
                            var53 = (Integer.rotateLeft(108539633 ^ var4, 3) + -856994198) * 108539633;
                            var53 = (int)(-4266456082650174641L ^ var4 ^ -222784033095408572L);
                            var5 = Integer.reverse(var4 ^ -24866926 ^ -775353133);
                            var53 = Integer.rotateRight(2018248878 ^ var4, 18) - -1785549747;
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -1521013245 ^ -775353133)));
                            var6 -= 4;
                            continue;
                        }

                        int var10000 = Integer.rotateRight(-1917137529 ^ var4, 4) - 771523220;
                        if (var6 == 1777359367) {
                            var10000 = (Integer.rotateLeft(-653357387 ^ var4, 14) - 1294001958) * -653357387;
                            var10000 = (int)(1998508103801563983L ^ var4 ^ -4872750648355349847L);
                            var5 = (int)(Integer.reverse(var4 ^ 1346041230 ^ -775353133) ^ -514746949503256153L ^ -514746949503256153L);
                            var10000 = (Integer.rotateLeft(-664425931 ^ var4, 14) - 950877094) * -664425931;
                            var10000 = (int)(1934018998053432143L ^ var4 ^ -765467788193458049L);
                            var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133);
                            var6 -= 4;
                            continue;
                        }
                    } else {
                        if (var6 == 198686228) {
                            int var68 = (Integer.rotateLeft(1003162964 ^ var4, 10) - 1106525287) * 1003162965;
                            if (var2 >= -500151593 + 500151602) {
                                var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -168097667 ^ -775353133)));
                                var6 += 2;
                            } else {
                                try {
                                    var6 -= 3;
                                    if ((6311616436495391525L ^ var4 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 275888927 ^ -775353133)));
                                } catch (ArithmeticException var10) {
                                    var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 275888927 ^ -775353133)));
                                }

                                var6 += 3;
                            }
                            continue;
                        }

                        if (var6 == 275888927) {
                            int var63 = Integer.rotateLeft(-769225339 ^ var4, 13) - 1997062742;
                            var63 = (int)(1194619075009243983L ^ var4 ^ -5043887434195432199L);
                            if (id_5963(mc.field_1724).method_5438(var2).method_31574(var1)) {
                                var63 = (int)(2763568246472728653L ^ var4 ^ -6328688121298951835L);
                                var5 = Integer.reverse(var4 ^ 176133444 ^ -775353133) ^ 282388532 ^ 282388532;
                            } else {
                                var5 = Integer.reverse(var4 ^ 850009667 ^ -775353133) ^ 1839062549 ^ 1839062549;
                                var63 = (Integer.rotateLeft(-2605735 ^ var4, 18) + -7533310) * -2605735;
                                var63 = (int)(4425511642219211599L ^ var4 ^ -2614195435229030652L);
                            }
                            continue;
                        }

                        int var59 = Integer.rotateRight(-847350138 ^ var4, 12) - -424806027;
                        if (var6 == 850009667) {
                            var59 = Integer.rotateRight(242962530 ^ var4, 4) + -984851687;
                            var2++;
                            var59 = (int)(-710037264404030072L ^ var4 ^ 2075499048008565147L);
                            var5 = Integer.reverse(var4 ^ 222918452 ^ -775353133);
                            var59 = (int)(-1624781041335844510L ^ var4 ^ -4471935386957742282L);
                            var5 = Integer.reverse(var4 ^ 198686228 ^ -775353133) + -45926057 - -45926057;
                            var6--;
                            continue;
                        }
                    }
                } else if (var6 > -168097667) {
                    if (var6 == -40953891) {
                        int var70 = (Integer.rotateRight(1677938770 ^ var4, 15) + 549738793) * 1677938771;
                        var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -1521013245 ^ -775353133)));
                        var6--;
                        continue;
                    }

                    if (var6 == 170797642) {
                        return var3;
                    }

                    if (var6 == 176133444) {
                        int var69 = (Integer.rotateLeft(69357820 ^ var4, 3) - -2071630401) * 69357821;
                        var3 = var2;

                        try {
                            var6 -= 5;
                            if ((-2737328300652108131L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = Integer.reverse(var4 ^ 170797642 ^ -775353133);
                        } catch (NoSuchElementException var11) {
                            var5 = Integer.reverse(var4 ^ 170797642 ^ -775353133) + 1433761006 - 1433761006;
                        }

                        var6 += 2;
                        continue;
                    }
                } else {
                    if (var6 == -187785769) {
                        int var74 = (Integer.rotateRight(1393802490 ^ var4, 13) + 331448705) * 1393802491;
                        var5 = Integer.reverse(var4 ^ -552741397 ^ -775353133) ^ -1918781632 ^ -1918781632;
                        var74 = Integer.rotateLeft(585078281 ^ var4, 7) + 1030802002;
                        var74 = (int)(-2275100440094512305L ^ var4 ^ -8279723766461207285L);
                        var5 = (int)(Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ 7688529765201137195L ^ 7688529765201137195L);
                        var6 += 4;
                        continue;
                    }

                    if (var6 == -168097667) {
                        int var72 = Integer.rotateLeft(-1682464603 ^ var4, 6) - -543550666;
                        var72 = (int)(6414549290925222735L ^ var4 ^ -2287684462244716581L);
                        var3 = -1;

                        try {
                            if ((74038597174138487L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = Integer.reverse(var4 ^ 170797642 ^ -775353133) ^ 1892997328 ^ 1892997328;
                        } catch (IllegalArgumentException var12) {
                            var5 = Integer.reverse(var4 ^ 170797642 ^ -775353133) ^ -1122631913 ^ -1122631913;
                        }

                        var6 += 3;
                        continue;
                    }

                    int var71 = Integer.rotateRight(298291018 ^ var4, 5) + 730331441;
                }
            } else if (var6 > -1635007341) {
                if (var6 > -1196271603) {
                    if (var6 == -859907049) {
                        int var85 = Integer.rotateLeft(-1117272147 ^ var4, 10) - -202453714;
                        var85 = (int)(9211384680720689999L ^ var4 ^ 3337311472341045883L);
                        var5 = Integer.reverse(var4 ^ 936415961 ^ -775353133) ^ 1615407399 ^ 1615407399;
                        var85 = Integer.rotateLeft(633852452 ^ var4, 7) - -1752165993;
                        var85 = (int)(-908501044138054583L ^ var4 ^ 5425298901021510425L);
                        var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133);
                        var6 += 2;
                        continue;
                    }

                    if (var6 == -353336288) {
                        int var81 = (Integer.rotateRight(1083678066 ^ var4, 11) + -692473847) * 1083678067;
                        var5 = Integer.reverse(var4 ^ -102192111 ^ -775353133) + -947882551 - -947882551;
                        var81 = (Integer.rotateRight(-1980638765 ^ var4, 4) + -1197015096) * -1980638765;
                        var5 = Integer.reverse(var4 ^ -370389659 ^ -775353133) + -1783222791 - -1783222791;
                        var81 = Integer.rotateLeft(60877901 ^ var4, 3) - 1960459406;
                        var81 = (int)(-4534488825336632497L ^ var4 ^ 8759645423695048693L);
                        var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133);
                        var6++;
                        continue;
                    }

                    int var77 = (Integer.rotateLeft(899841972 ^ var4, 9) - -2096425465) * 899841973;
                    if (var6 == -335698301) {
                        var77 = Integer.rotateRight(1800233934 ^ var4, 16) - 45921581;
                        var5 = Integer.reverse(var4 ^ 4068716 ^ -775353133);
                        var77 = (Integer.rotateRight(-714429833 ^ var4, 13) - -599243868) * -714429833;
                        var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ 1540323768 ^ 1540323768;
                        var77 = (Integer.rotateRight(-1735901769 ^ var4, 6) - 2094864484) * -1735901769;
                        var6 -= 2;
                        continue;
                    }
                } else {
                    if (var6 == -1521013245) {
                        int var93 = (Integer.rotateLeft(-1722293104 ^ var4, 6) + -1778234197) * -1722293103;
                        var2 = 0;
                        var5 = Integer.reverse(var4 ^ 1732551501 ^ -775353133);
                        var93 = (Integer.rotateRight(189473146 ^ var4, 4) + 1651944705) * 189473147;
                        var5 = (int)(Integer.reverse(var4 ^ 198686228 ^ -775353133) ^ 9024660877006633962L ^ 9024660877006633962L);
                        continue;
                    }

                    if (var6 == -1196271603) {
                        int var89 = (Integer.rotateLeft(-865086243 ^ var4, 12) - -974625282) * -865086243;
                        var89 = (int)(1071147389543574351L ^ var4 ^ 626144496664031339L);
                        var5 = Integer.reverse(var4 ^ 1749423193 ^ -775353133) + -1352866125 - -1352866125;
                        var89 = (Integer.rotateRight(-534510081 ^ var4, 15) - 683301148) * -534510081;
                        var89 = (int)(-2487874457879273883L ^ var4 ^ 7766884300115154723L);
                        var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ -1825406902 ^ -1825406902;
                        var6 += 5;
                        continue;
                    }
                }
            } else if (var6 > -1909048548) {
                if (var6 == -1898893372) {
                    int var100 = Integer.rotateRight(-581626129 ^ var4, 14) - -777296340;
                    var5 = (int)(Integer.reverse(var4 ^ 1674245905 ^ -775353133) ^ -3774607634373409407L ^ -3774607634373409407L);
                    var100 = (Integer.rotateRight(1813413778 ^ var4, 16) + 454496745) * 1813413779;
                    var5 = (int)(Integer.reverse(var4 ^ -1110064882 ^ -775353133) ^ 8502824351623530706L ^ 8502824351623530706L);
                    var100 = (Integer.rotateRight(-91708514 ^ var4, 18) - 1525247837) * -91708513;
                    var5 = (int)(Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ 3985818546826018496L ^ 3985818546826018496L);
                    continue;
                }

                if (var6 == -1731450644) {
                    int var98 = (Integer.rotateRight(-2044406602 ^ var4, 3) - 1121149253) * -2044406601;
                    var3 = -1;
                    var5 = Integer.reverse(var4 ^ 472640087 ^ -775353133) + 1925816278 - 1925816278;
                    var98 = Integer.rotateRight(-509236657 ^ var4, 15) - 1466777292;
                    var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 170797642 ^ -775353133)));
                    var6++;
                    continue;
                }

                if (var6 == -1635007341) {
                    int var95 = Integer.rotateRight(1963260207 ^ var4, 17) - 804768748;
                    var5 = Integer.reverse(var4 ^ -1515632520 ^ -775353133);
                    var95 = Integer.rotateLeft(-74023711 ^ var4, 18) + 2073476730;
                    var95 = (int)(4117647802326379343L ^ var4 ^ 6397507419139334040L);

                    try {
                        var6++;
                        if ((6961794316741794261L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ 1192315998 ^ 1192315998;
                    } catch (NoSuchElementException var8) {
                        var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133) + -233589384 - -233589384;
                    }

                    var6 -= 4;
                    continue;
                }
            } else {
                if (var6 == -2128622165) {
                    int var106 = (Integer.rotateLeft(566058040 ^ var4, 7) + 441174531) * 566058041;

                    try {
                        if ((2799465063658347591L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133) + 970780227 - 970780227;
                    } catch (IllegalStateException var9) {
                        var5 = (int)(Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ 6396402514314699970L ^ 6396402514314699970L);
                    }

                    var6 += 4;
                    continue;
                }

                if (var6 == -1909048548) {
                    int var105 = Integer.rotateRight(-411004021 ^ var4, 15) + 217021712;

                    try {
                        var6 -= 3;
                        if ((-3418452111634790391L ^ var4 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var5 = (int)(Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ 1670036876493245872L ^ 1670036876493245872L);
                    } catch (UnsupportedOperationException var7) {
                        var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -1521013245 ^ -775353133)));
                    }

                    var6++;
                    continue;
                }

                int var103 = (Integer.rotateLeft(-2014416228 ^ var4, 3) - 2050850847) * -2014416227;
            }

            int var104 = Integer.rotateLeft(-265426812 ^ var4, 17) - 434947895;
            var5 = Integer.reverse(var4 ^ -1521013245 ^ -775353133) ^ -1890132763 ^ -1890132763;
        }
    }

    private class_2596 id_5960(int var1) {
        int var2 = 1211439104;
        var2 = Integer.rotateLeft(var2 * -1888239433, 7) ^ 721607349;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 19);
        int var3 = var2 ^ -320797952;
        if ((var3 ^ var2) != -320797952) {
            int var10000 = (-1529603328 ^ var2) - -1780239502;
        }

        return new class_2886(class_1268.field_5808, var1, this.AutoTrapModule, this.id_5943);
    }

    private void id_5946(Cls_055 var1) {
        try {
            int var2 = -1627074416;
            var2 = Integer.rotateLeft(var2 * 1880660015, 16) ^ 1034741841;
            int var3 = var2 ^ 253667943;
            if ((var3 ^ var2) != 253667943) {
                int var10000 = (-1877312777 ^ var2) - 1355072088;
            }

            if ((216 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (this.id_1268 != Cls_123.id_2608) {
            if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
                switch (this.id_1268) {
                    case id_2609:
                        if (this.id_0825.move() != null) {
                            id_3873.id_5955(this.id_0825.move().inventorySlot(), this.id_0825.move().hotbarSlot());
                            this.id_4885 = true;
                        }

                        this.id_1268 = Cls_123.id_2610;
                        break;
                    case id_2610:
                        if (this.id_5539.move() != null) {
                            id_3873.id_5955(this.id_5539.move().inventorySlot(), this.id_5539.move().hotbarSlot());
                            this.id_0757 = true;
                        }

                        this.id_1268 = this.id_5964();
                        break;
                    case id_2611:
                        if (!mc.field_1724.method_24828()) {
                            this.id_1268 = Cls_123.Cls_449;
                            return;
                        }

                        id_0432.id_3491(this.id_5539.slot());
                        this.id_1268 = Cls_123.id_2612;
                        break;
                    case id_2612:
                        if (this.id_5937 && this.id_5957(this.id_5539, class_1802.field_49098)) {
                            this.id_2642 = 0;
                            this.id_1268 = Cls_123.id_2613;
                        }

                        this.id_5937 = false;
                    case id_2613:
                    case id_0336:
                    default:
                        break;
                    case Cls_449:
                        id_0432.id_3491(this.id_0825.slot());
                        this.id_1268 = Cls_123.id_2614;
                        break;
                    case id_2614:
                        if (this.id_5937 && this.id_5957(this.id_0825, class_1802.field_8634)) {
                            this.id_5942 = Math.max(1, Math.round(this.Cls_781.id_0175()));
                            this.id_1268 = Cls_123.id_0336;
                        }

                        this.id_5937 = false;
                        break;
                    case id_2615:
                        id_0432.id_3491(this.id_5539.slot());
                        this.id_1268 = Cls_123.id_2616;
                        break;
                    case id_2616:
                        if (this.id_5937 && this.id_5957(this.id_5539, class_1802.field_49098)) {
                            this.id_1268 = Cls_123.id_0768;
                        }

                        this.id_5937 = false;
                        break;
                    case id_0768:
                        id_0432.id_3491(this.id_5941);
                        this.id_1268 = this.id_0757 ? Cls_123.id_1236 : (this.id_4885 ? Cls_123.id_2617 : Cls_123.id_2608);
                        if (this.id_1268 == Cls_123.id_2608) {
                            this.id_5632();
                        }
                        break;
                    case id_1236:
                        this.id_4287(this.id_5539);
                        this.id_0757 = false;
                        this.id_1268 = this.id_4885 ? Cls_123.id_2617 : Cls_123.id_2608;
                        if (this.id_1268 == Cls_123.id_2608) {
                            this.id_5632();
                        }
                        break;
                    case id_2617:
                        this.id_4287(this.id_0825);
                        this.id_4885 = false;
                        this.id_5632();
                }
            } else {
                this.id_5962();
            }
        }
    }

    private static CallSite id_1988(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1312790152;
            var15 = Integer.rotateLeft(var15 * -367161875, 9) ^ 602227620;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -1726159171;
            if ((var16 ^ var15) != -1726159171) {
                int var10000 = (685543365 ^ var15) - 807014634;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4188 ^ var1.hashCode() ^ var5 + id_5949 + var8 * -3225725) + id_4188) ^ id_5949);
            }

            String[] var9 = id_5965(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private Cls_123 id_5964() {
        int var1 = 1360834301;
        var1 = Integer.rotateLeft(var1 * 110406709, 4) ^ -1894436548;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 1847297897;
        if ((var2 ^ var1) != 1847297897) {
            int var10000 = (1057434004 ^ var1) + -901526616;
        }

        return this.id_5938 ? Cls_123.id_2611 : Cls_123.Cls_449;
    }

    private void id_5966() {
        if (this.id_1268 == Cls_123.id_2613) {
            this.id_2642++;
            double var1 = mc.field_1724.method_23318() - this.Cls_712;
            boolean var3 = this.id_2642 >= Math.round(this.id_5936.id_0175());
            boolean var4 = var1 >= this.id_5935.id_0175() && mc.field_1724.method_18798().field_1351 <= 0.08;
            if (var3 || var4) {
                this.id_1268 = Cls_123.Cls_449;
            }
        } else if (this.id_1268 == Cls_123.id_0336 && --this.id_5942 <= 0) {
            this.id_1268 = Cls_123.id_2615;
        }
    }

    private void id_4170(boolean var1) {
        int var7 = Cls_326.id_5876(964566543);
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 25);
        int var8 = var7 ^ -1826842754;
        if ((var8 ^ var7) != -1826842754) {
            int var10000 = (Integer.rotateLeft(-1436382863 ^ var7, 8) + -1504951318) * -1436382863;
            var10000 = (int)(7552579783139584847L ^ var7 ^ -5482988397864059791L);
        }

        boolean[] var2 = new boolean[-348395783 + 348395792];
        int var3 = Cls_353(this, class_1802.field_8634);
        int var4 = this.id_2101(class_1802.field_49098);
        if (var3 != -1) {
            var2[var3] = true;
        }

        if (var4 != -1) {
            var2[var4] = true;
        }

        Cls_693 var5 = this.id_5967(class_1802.field_8634, var3, var2);
        Cls_693 var6 = id_5968(this, class_1802.field_49098, var4, var2);
        if (var5 != null && var6 != null) {
            this.id_0825 = var5;
            this.id_5539 = var6;
            this.id_5941 = mc.field_1724.method_31548().field_7545;
            this.id_5938 = var1;
            this.id_1268 = Cls_123.id_2609;
        } else {
            id_5969(this);
        }
    }

    private void id_5970(float var1) {
        int var2 = 2106394890;
        var2 = Integer.rotateLeft(var2 * -2114554673, 4) ^ 1032033367;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -296713430;
        if ((var3 ^ var2) != -296713430) {
            int var10000 = (-1814197728 ^ var2) - 1723786870;
        }

        this.AutoTrapModule = mc.field_1724.method_36454();
        this.id_5943 = var1;
        Cls_187.id_0613(this.AutoTrapModule, this.id_5943);
        this.id_5937 = true;
    }

    private static void id_2616(UpwardPearlModule var0, float var1) {
        int var2 = 1785404650;
        var2 = Integer.rotateLeft(var2 * -994182927, 18) ^ 1004993945;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 9);
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 29);
        int var3 = var2 ^ 1542653574;
        if ((var3 ^ var2) != 1542653574) {
            int var10000 = (832051820 ^ var2) - -2059172407;
        }

        var0.id_5970(var1);
    }

    private void id_5971() {
        try {
            int var1 = 2129354979;
            var1 = Integer.rotateLeft(var1 * 2012178661, 12) ^ -1501558308;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1260874574;
            if ((var2 ^ var1) != 1260874574) {
                int var10000 = (902564781 ^ var1) - 756008866;
            }

            if ((124 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        this.id_5937 = false;
        if (this.id_1268 == Cls_123.id_2612) {
            if (!mc.field_1724.method_24828()) {
                this.id_1268 = Cls_123.Cls_449;
                return;
            }

            this.Cls_712 = mc.field_1724.method_23318();
            mc.field_1724.method_6043();
            this.id_5970(Float.intBitsToFloat(-529447693 ^ -1564326669));
        } else if (this.id_1268 == Cls_123.id_2614 || this.id_1268 == Cls_123.id_2616) {
            id_2616(this, Float.intBitsToFloat(1029965959 - 2058422407));
        }
    }

    private static CallSite onoyrsrcs6uu5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ dp9249lemlf75 ^ var1.hashCode() ^ var5 + yfy6qlh5mjr ^ var8 * -2138596681 ^ dp9249lemlf75, 17)
                        ^ yfy6qlh5mjr
                );
            }

            String[] var9 = co42wn20shg(new String(var7));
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

    private static String[] co42wn20shg(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_1661 id_5963(class_746 var0) {
        int var1 = Cls_326.id_5876(-2056922149);
        int var2 = var1 ^ -323227891;
        if ((var2 ^ var1) != -323227891) {
            int var10000 = (Integer.rotateRight(1776170198 ^ var1, 16) - -700054235) * 1776170199;
        }

        return var0.method_31548();
    }

    private void id_3158(Cls_024 var1) {
        int var4 = Cls_326.id_5876(-130034491);
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ 1910017365;
        if ((var5 ^ var4) != 1910017365) {
            int var10000 = (Integer.rotateLeft(-1981326960 ^ var4, 4) + -1218349141) * -1981326959;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            boolean var2 = this.id_5934.id_1934() != -1 && Cls_119.id_0080(this.id_5934.id_1934());
            if (var2 && !this.id_5939 && this.id_1268 == Cls_123.id_2608 && mc.field_1755 == null) {
                this.id_4170(false);
            }

            this.id_5939 = var2;
            boolean var3 = this.id_0610.id_1934() != -1 && Cls_119.id_0080(this.id_0610.id_1934());
            if (var3 && !this.id_5940 && this.id_1268 == Cls_123.id_2608 && mc.field_1755 == null) {
                this.id_4170(true);
            }

            this.id_5940 = var3;
            this.id_5966();
            this.id_5971();
        } else {
            this.id_5962();
        }
    }

    private Cls_693 id_5967(class_1792 var1, int var2, boolean[] var3) {
        int var4 = 0;
        int var5 = 0;
        Cls_693 var6 = null;
        int var9 = 0;
        int var7 = 1512664087;
        var7 = Integer.rotateLeft(var7 * 375410131, 17) ^ 2146390061;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 22);
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765;

        while (true) {
            switch (var8 - 1053513765 ^ 1053513765 ^ var7) {
                case -2004893397:
                    int var73 = Integer.rotateLeft(1176932396 ^ var7, 11) - -2096556913;
                    var8 = Integer.reverse(Integer.reverse((var7 ^ -2086204424 ^ 1053513765) + 1053513765));
                    var73 = Integer.rotateRight(-1618474938 ^ var7, 6) - 1440128949;
                    var8 = Integer.reverse(Integer.reverse((var7 ^ -200739063 ^ 1053513765) + 1053513765));
                    var73 = Integer.rotateRight(-1187382673 ^ var7, 10) - 1919087276;
                    var9 += 4;
                    break;
                case -1869593643:
                    int var71 = Integer.rotateRight(716910882 ^ var7, 8) + 822645337;
                    var71 = (int)(8953115575309749369L ^ var7 ^ 5416979357171537326L);
                    var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765 + 637206006 - 637206006;
                    break;
                case -1646510756:
                    int var69 = (Integer.rotateLeft(1175920860 ^ var7, 11) - -2127914529) * 1175920861;
                    var8 = (var7 ^ 1272049303 ^ 1053513765) + 1053513765 ^ 1459202571 ^ 1459202571;
                    var69 = Integer.rotateRight(518619398 ^ var7, 6) - -1029423371;

                    try {
                        var9++;
                        var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765 + -1381862762 - -1381862762;
                    } catch (UnsupportedOperationException var11) {
                        var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765;
                    }

                    var9++;
                    break;
                case -1634961830:
                    int var66 = Integer.rotateLeft(1416496072 ^ var7, 13) + 1034949747;
                    var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765;
                    var66 = (Integer.rotateLeft(-203941611 ^ var7, 17) - -1953978170) * -203941611;
                    var66 = (int)(3560859838484638543L ^ var7 ^ -7845126402419863804L);
                    break;
                case -1627017555:
                    int var65 = Integer.rotateRight(-1776920821 ^ var7, 5) + 823273872;
                    var8 = (int)((var7 ^ -200739063 ^ 1053513765) + 1053513765 ^ -6573900670710317586L ^ -6573900670710317586L);
                    var9 += 2;
                    break;
                case -1585326733:
                    int var63 = Integer.rotateRight(-1395821913 ^ var7, 8) - -247561868;
                    var8 = Integer.reverse(Integer.reverse((var7 ^ -200739063 ^ 1053513765) + 1053513765));
                    var63 = Integer.rotateRight(-876958101 ^ var7, 12) + -1342652880;
                    var9 += 4;
                    break;
                case -1424693503:
                    int var61 = (Integer.rotateLeft(1228448348 ^ var7, 12) - -499562401) * 1228448349;
                    var3[var5] = true;
                    var6 = new Cls_693(var5, new Cls_320(var4, var5));
                    if (!Cls_326.id_5877(var7, 136944331)) {
                        var61 = Integer.rotateRight(1786786723 ^ var7, 16) + -370941960;
                    }

                    var8 = Integer.reverse(Integer.reverse((var7 ^ 1655286120 ^ 1053513765) + 1053513765));
                    break;
                case -1380677817:
                    int var57 = (Integer.rotateLeft(515560797 ^ var7, 6) - -1124240002) * 515560797;
                    var57 = (int)(-2591685932636378289L ^ var7 ^ 842317278777710017L);
                    var5 = id_0207(this, var3);
                    if (var5 == -1) {
                        var57 = (int)(-4781983278086412949L ^ var7 ^ 749316253896726164L);
                        var8 = (var7 ^ 446208637 ^ 1053513765) + 1053513765;
                        var57 = (int)(-4323565008244086529L ^ var7 ^ -4296350304815273426L);
                        var8 = (var7 ^ 1613695679 ^ 1053513765) + 1053513765 ^ -2140217968 ^ -2140217968;
                        var9 -= 5;
                    } else {
                        try {
                            var9 += 3;
                            if ((5030190258672332697L ^ var7 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var8 = (int)((var7 ^ -1424693503 ^ 1053513765) + 1053513765 ^ -3827933527556267865L ^ -3827933527556267865L);
                        } catch (IllegalStateException var18) {
                            var8 = (var7 ^ -1424693503 ^ 1053513765) + 1053513765;
                        }

                        var9++;
                    }
                    break;
                case -1362270609:
                    int var54 = (Integer.rotateLeft(-1386576744 ^ var7, 8) + 39038371) * -1386576743;
                    var8 = (var7 ^ -126992132 ^ 1053513765) + 1053513765 + -1903811606 - -1903811606;
                    var54 = (Integer.rotateRight(441249523 ^ var7, 6) + 867077800) * 441249523;
                    var8 = Integer.reverse(Integer.reverse((var7 ^ 686357424 ^ 1053513765) + 1053513765));
                    var54 = (Integer.rotateRight(6003807 ^ var7, 3) - 259362492) * 6003807;
                    var8 = Integer.reverse(Integer.reverse((var7 ^ -200739063 ^ 1053513765) + 1053513765));
                    var9++;
                    break;
                case -1240120314:
                    int var52 = (Integer.rotateRight(1495524406 ^ var7, 14) - -810139195) * 1495524407;
                    var8 = (var7 ^ -1190705655 ^ 1053513765) + 1053513765 + 50063756 - 50063756;
                    var52 = Integer.rotateRight(1918944551 ^ var7, 17) - -569016588;

                    try {
                        var9++;
                        if ((-1213508374954612779L ^ var7 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var8 = (int)((var7 ^ -200739063 ^ 1053513765) + 1053513765 ^ 8246402585513102756L ^ 8246402585513102756L);
                    } catch (UnsupportedOperationException var12) {
                        var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765 + 937106534 - 937106534;
                    }

                    var9++;
                    break;
                case -847975964:
                    int var49 = (Integer.rotateLeft(294306264 ^ var7, 5) + 606804067) * 294306265;
                    var4 = id_5972(this, var1);
                    if (var4 == -1) {
                        try {
                            var9 -= 5;
                            var8 = (var7 ^ 820414158 ^ 1053513765) + 1053513765 ^ -72370010 ^ -72370010;
                        } catch (UnsupportedOperationException var15) {
                            var8 = Integer.reverse(Integer.reverse((var7 ^ 820414158 ^ 1053513765) + 1053513765));
                        }

                        var9++;
                    } else {
                        if (!Cls_326.id_5877(var7, 1267327814)) {
                            var49 = Integer.rotateLeft(-432184319 ^ var7, 15) + -439567526;
                            var49 = (int)(2634546666750143311L ^ var7 ^ 7568443322255664334L);
                        }

                        var8 = (var7 ^ -1380677817 ^ 1053513765) + 1053513765;
                        var9 += 5;
                    }
                    break;
                case -534188746:
                    int var48 = Integer.rotateRight(73835331 ^ var7, 3) + -1932827560;

                    try {
                        var9 += 3;
                        var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765;
                    } catch (IllegalArgumentException var10) {
                        var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765 + 1433094820 - 1433094820;
                    }
                    break;
                case -355580794:
                    int var46 = Integer.rotateRight(2041444687 ^ var7, 18) - -1066479668;
                    var46 = (int)(8139668565631329669L ^ var7 ^ 3435766094335134778L);
                    var8 = (int)((var7 ^ -200739063 ^ 1053513765) + 1053513765 ^ 2630415341802449648L ^ 2630415341802449648L);
                    var9--;
                    break;
                case -200739063:
                    int var44 = (Integer.rotateRight(-1959590277 ^ var7, 4) + -544511968) * -1959590277;
                    if (var2 != -1) {
                        var44 = (int)(2135271127343914099L ^ var7 ^ -72862139059956075L);
                        var8 = (var7 ^ 1704979620 ^ 1053513765) + 1053513765 + -646464868 - -646464868;
                        var9 += 3;
                    } else {
                        try {
                            if ((-6998246251581272929L ^ var7 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var8 = Integer.reverse(Integer.reverse((var7 ^ -847975964 ^ 1053513765) + 1053513765));
                        } catch (NoSuchElementException var16) {
                            var8 = (var7 ^ -847975964 ^ 1053513765) + 1053513765;
                        }

                        var9 -= 4;
                    }
                    break;
                case 5757192:
                    int var41 = Integer.rotateRight(-1577325049 ^ var7, 7) - -1579191788;
                    var8 = (var7 ^ -503566557 ^ 1053513765) + 1053513765 ^ 71710211 ^ 71710211;
                    var41 = Integer.rotateRight(-1866761498 ^ var7, 5) - -1961787115;
                    if (!Cls_326.id_5877(var7, 1493322774)) {
                        var41 = (Integer.rotateRight(-1391805665 ^ var7, 8) - -123058180) * -1391805665;
                    }

                    var8 = Integer.reverse(Integer.reverse((var7 ^ -200739063 ^ 1053513765) + 1053513765));
                    var9 -= 5;
                    break;
                case 177860158:
                    int var40 = Integer.rotateRight(604756618 ^ var7, 7) + 1640830449;
                    var6 = null;

                    try {
                        var9--;
                        if ((-6820863586274374979L ^ var7 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var8 = (var7 ^ 1655286120 ^ 1053513765) + 1053513765 + 1723521589 - 1723521589;
                    } catch (ArithmeticException var17) {
                        var8 = Integer.reverse(Integer.reverse((var7 ^ 1655286120 ^ 1053513765) + 1053513765));
                    }

                    var9 -= 3;
                    break;
                case 435907770:
                    int var36 = Integer.rotateRight(-843796830 ^ var7, 12) + -314653479;
                    var8 = Integer.reverse(Integer.reverse((var7 ^ -773383220 ^ 1053513765) + 1053513765));
                    var36 = Integer.rotateLeft(-1472552507 ^ var7, 8) - 1668757014;
                    var36 = (int)(7676403123347581775L ^ var7 ^ -2125554875659355967L);
                    var36 = (int)(6121163620109115784L ^ var7 ^ -8740389597538221004L);
                    var8 = Integer.reverse(Integer.reverse((var7 ^ -200739063 ^ 1053513765) + 1053513765));
                    var9 += 4;
                    break;
                case 643853870:
                    int var35 = (Integer.rotateRight(-1360974378 ^ var7, 8) - 832711717) * -1360974377;

                    try {
                        var9 += 4;
                        if ((314736435001941167L ^ var7 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765;
                    } catch (IllegalArgumentException var13) {
                        var8 = (int)((var7 ^ -200739063 ^ 1053513765) + 1053513765 ^ -7988893225923160441L ^ -7988893225923160441L);
                    }

                    var9 += 2;
                    break;
                case 820414158:
                    int var32 = (Integer.rotateLeft(792412825 ^ var7, 8) + -1131761726) * 792412825;
                    var32 = (int)(-1330272025124213937L ^ var7 ^ 2609980132520654530L);
                    var6 = null;
                    var8 = (var7 ^ 1655286120 ^ 1053513765) + 1053513765;
                    var32 = (Integer.rotateRight(1433185758 ^ var7, 13) - 1552330013) * 1433185759;
                    break;
                case 1613695679:
                    int var31 = Integer.rotateRight(-305506293 ^ var7, 16) + -807516016;
                    var6 = null;
                    var8 = (var7 ^ 1655286120 ^ 1053513765) + 1053513765 ^ -848729886 ^ -848729886;
                    var9 -= 4;
                    break;
                case 1655286120:
                    return var6;
                case 1704979620:
                    int var30 = (Integer.rotateLeft(684331260 ^ var7, 8) - -187322945) * 684331261;
                    var6 = new Cls_693(var2, null);

                    try {
                        var9 += 4;
                        if ((1709186230979353721L ^ var7 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var8 = Integer.reverse(Integer.reverse((var7 ^ 1655286120 ^ 1053513765) + 1053513765));
                    } catch (UnsupportedOperationException var14) {
                        var8 = (var7 ^ 1655286120 ^ 1053513765) + 1053513765;
                    }
                    break;
                default:
                    int var10000 = Integer.rotateRight(267985550 ^ var7, 4) - -209138067;
                    var8 = (var7 ^ -200739063 ^ 1053513765) + 1053513765;
            }
        }
    }

    private int id_5973(boolean[] var1) {
        int var3 = 2146561019;
        var3 = Integer.rotateLeft(var3 * 60472451, 26) ^ -1976403171;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 10);
        int var4 = var3 ^ 978921207;
        if ((var4 ^ var3) != 978921207) {
            int var10000 = (1168690444 ^ var3) + -1220655616;
        }

        for (int var2 = 0; var2 < 1940287203 + -1940287194; var2++) {
            if (!var1[var2] && id_5974(mc.field_1724.method_31548().method_5438(var2))) {
                int var10 = var2;
                if (id_5975() == 0) {
                    var10 = var2 ^ 48745;
                }

                return var10;
            }
        }

        for (int var5 = 0; var5 < (1903145163 ^ 1903145154); var5++) {
            if (!var1[var5] && var5 != id_5817(mc.field_1724).field_7545 && !(id_5976(mc.field_1724.method_31548(), var5).method_7909() instanceof class_1829)) {
                return var5;
            }
        }

        for (int var6 = 0; var6 < 2003404382 + -2003404373; var6++) {
            if (!var1[var6] && var6 != id_5977(mc.field_1724).field_7545) {
                return var6;
            }
        }

        for (int var7 = 0; var7 < (1997514241 ^ 1997514248); var7++) {
            if (!var1[var7]) {
                return var7;
            }
        }

        return -1;
    }

    private void id_5962() {
        int var3 = 0;
        int var1 = 1581651472;
        var1 = Integer.rotateLeft(var1 * 357824571, 21) ^ -1780608628;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.reverse(Integer.reverse(-1232690028 * 1057859283 + -1270331658 ^ var1));

        while (true) {
            switch (((var2 ^ var1) - -1270331658) * 804888923) {
                case -1232690032:
                    int var95 = (Integer.rotateRight(-1075909290 ^ var1, 10) - 1079794853) * -1075909289;
                    if (mc.field_1724 == null) {
                        var95 = (int)(1670901665313569661L ^ var1 ^ -8855022943246384207L);
                        var2 = (int)(-1232690026 * 1057859283 + -1270331658 ^ var1 ^ 215844096749932139L ^ 215844096749932139L);
                        var3--;
                    } else {
                        var2 = -1232690031 * 1057859283 + -1270331658 ^ var1;
                    }
                    break;
                case -1232690031:
                    int var92 = Integer.rotateRight(1370376203 ^ var1, 13) + -394766192;
                    if (mc.field_1761 == null) {
                        var2 = Integer.reverse(Integer.reverse(-1232690026 * 1057859283 + -1270331658 ^ var1));
                        var92 = Integer.rotateRight(592348327 ^ var1, 7) - 1256173428;
                    } else {
                        var2 = 151232394 * 1057859283 + -1270331658 ^ var1 ^ -1555852309 ^ -1555852309;
                        var92 = Integer.rotateRight(1922780047 ^ var1, 17) - -450116212;
                        var2 = -1232690020 * 1057859283 + -1270331658 ^ var1 ^ 1262020871 ^ 1262020871;
                    }
                    break;
                case -1232690030:
                    int var91 = Integer.rotateRight(825332079 ^ var1, 9) - -111264852;
                    this.id_4287(this.id_5539);

                    try {
                        var3 += 5;
                        if ((-7712183302354674739L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = -1232690025 * 1057859283 + -1270331658 ^ var1 ^ -360323359 ^ -360323359;
                    } catch (ArithmeticException var8) {
                        var2 = Integer.reverse(Integer.reverse(-1232690025 * 1057859283 + -1270331658 ^ var1));
                    }

                    var3 -= 3;
                    break;
                case -1232690029:
                    int var90 = Integer.rotateRight(1114088258 ^ var1, 11) + 250242105;
                    if (this.id_5941 >= 0) {
                        try {
                            var3--;
                            var2 = -1232690021 * 1057859283 + -1270331658 ^ var1 ^ -344701118 ^ -344701118;
                        } catch (IllegalStateException var7) {
                            var2 = Integer.reverse(Integer.reverse(-1232690021 * 1057859283 + -1270331658 ^ var1));
                        }

                        var3 += 3;
                    } else {
                        try {
                            var2 = -1232690023 * 1057859283 + -1270331658 ^ var1 ^ -177859823 ^ -177859823;
                        } catch (IllegalStateException var6) {
                            var2 = (int)(-1232690023 * 1057859283 + -1270331658 ^ var1 ^ -461481070683432632L ^ -461481070683432632L);
                        }

                        var3 += 3;
                    }
                    break;
                case -1232690028:
                    int var87 = (Integer.rotateLeft(1984901852 ^ var1, 17) - 1475659743) * 1984901853;
                    if (!id_5978()) {
                        var2 = -1741031638 * 1057859283 + -1270331658 ^ var1;
                        var87 = (Integer.rotateLeft(2023042268 ^ var1, 18) - -1636954657) * 2023042269;
                        var2 = (-1232690024 * 1057859283 + -1270331658 ^ var1) + -1848026575 - -1848026575;
                        var3 -= 5;
                    } else {
                        var87 = (int)(1317701575255682941L ^ var1 ^ 2901196253840640323L);
                        var2 = Integer.reverse(Integer.reverse(-1232690032 * 1057859283 + -1270331658 ^ var1));
                    }
                    break;
                case -1232690027:
                    int var85 = (Integer.rotateRight(1244567743 ^ var1, 12) - 138844) * 1244567743;
                    this.id_4287(this.id_0825);
                    var85 = (int)(-2987854914576890764L ^ var1 ^ -80223901177741117L);
                    var2 = (-1232690026 * 1057859283 + -1270331658 ^ var1) + -798991766 - -798991766;
                    var3 += 3;
                    break;
                case -1232690026:
                    int var84 = (Integer.rotateRight(799846355 ^ var1, 8) + -901322296) * 799846355;
                    this.id_5632();
                    return;
                case -1232690025:
                    int var79 = Integer.rotateLeft(1829423845 ^ var1, 16) - 950808822;
                    var79 = (int)(-5784762841813423281L ^ var1 ^ 3801182233960182433L);
                    if (!this.id_4885) {
                        var79 = (int)(-4281176206136068670L ^ var1 ^ -7734821873843559171L);
                        var2 = 501965954 * 1057859283 + -1270331658 ^ var1 ^ -1270200495 ^ -1270200495;
                        var79 = (int)(-5813357981319760785L ^ var1 ^ 7358347643555738484L);
                        var2 = (-1232690026 * 1057859283 + -1270331658 ^ var1) + 1740667762 - 1740667762;
                    } else {
                        var2 = 235551997 * 1057859283 + -1270331658 ^ var1 ^ -1502336508 ^ -1502336508;
                        Cls_326.id_5878(1376830272, var1);
                        var79 = (int)(-3735811785135326187L ^ var1 ^ -8610264394442721890L);
                        var2 = -1232690027 * 1057859283 + -1270331658 ^ var1;
                        var3 += 2;
                    }
                    break;
                case -1232690024:
                    int var77 = Integer.rotateLeft(715963853 ^ var1, 8) - 793287438;
                    var77 = (int)(-1720916085427606705L ^ var1 ^ -2697512028335473171L);
                    id_5979();

                    try {
                        if ((6685660576659433437L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (int)(-1232690032 * 1057859283 + -1270331658 ^ var1 ^ -3936672794628944889L ^ -3936672794628944889L);
                    } catch (IllegalStateException var12) {
                        var2 = (-1232690032 * 1057859283 + -1270331658 ^ var1) + 1740837416 - 1740837416;
                    }

                    var3 += 5;
                    break;
                case -1232690023:
                    int var75 = (Integer.rotateRight(455295131 ^ var1, 6) + 1302491648) * 455295131;
                    if (!this.id_0757) {
                        var2 = -1232690025 * 1057859283 + -1270331658 ^ var1;
                    } else {
                        var2 = (int)(1834562679 * 1057859283 + -1270331658 ^ var1 ^ -1665351837289049145L ^ -1665351837289049145L);
                        var75 = Integer.rotateRight(1627998626 ^ var1, 15) + -998405671;
                        var2 = (-1232690030 * 1057859283 + -1270331658 ^ var1) + 1254107129 - 1254107129;
                    }
                    break;
                case -1232690022:
                    int var74 = (Integer.rotateRight(-1291052449 ^ var1, 9) - -1294675780) * -1291052449;
                    id_0432.id_3491(this.id_5941);

                    try {
                        var3++;
                        if ((422944075302588861L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = -1232690023 * 1057859283 + -1270331658 ^ var1;
                    } catch (NoSuchElementException var11) {
                        var2 = (-1232690023 * 1057859283 + -1270331658 ^ var1) + -806051875 - -806051875;
                    }
                    break;
                case -1232690021:
                    int var73 = Integer.rotateLeft(-1931596316 ^ var1, 4) - 323300823;
                    if (this.id_5941 < Integer.rotateLeft(1652713068 ^ -226335124, 4)) {
                        try {
                            var3--;
                            if ((1665467298616392139L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (-1232690022 * 1057859283 + -1270331658 ^ var1) + -1586623706 - -1586623706;
                        } catch (IllegalArgumentException var10) {
                            var2 = -1232690022 * 1057859283 + -1270331658 ^ var1;
                        }

                        var3++;
                    } else {
                        try {
                            var3 -= 2;
                            var2 = Integer.reverse(Integer.reverse(-1232690023 * 1057859283 + -1270331658 ^ var1));
                        } catch (ArithmeticException var9) {
                            var2 = (-1232690023 * 1057859283 + -1270331658 ^ var1) + -1266366891 - -1266366891;
                        }

                        var3 += 4;
                    }
                    break;
                case -1232690020:
                    int var69 = Integer.rotateLeft(-670208671 ^ var1, 14) + 771612154;
                    var69 = (int)(1927473966110534479L ^ var1 ^ 8919523210466793646L);
                    if (this.id_5941 < 0) {
                        var2 = (-1232690023 * 1057859283 + -1270331658 ^ var1) + 1520819219 - 1520819219;
                        var3--;
                    } else {
                        var69 = (int)(178699166962325173L ^ var1 ^ 5085949736914888996L);
                        var2 = Integer.reverse(Integer.reverse(529003329 * 1057859283 + -1270331658 ^ var1));
                        var69 = (int)(1658030409813780019L ^ var1 ^ -85625781346008108L);
                        var2 = -1232690021 * 1057859283 + -1270331658 ^ var1;
                        var3 -= 5;
                    }
                    break;
                case -1232690019:
                    int var64 = (Integer.rotateLeft(196528401 ^ var1, 4) + 1870657610) * 196528401;
                    var64 = (int)(-3961928332834706609L ^ var1 ^ 3686340443462189017L);
                    var2 = -1191344389 * 1057859283 + -1270331658 ^ var1 ^ -948003368 ^ -948003368;
                    var64 = Integer.rotateLeft(344873612 ^ var1, 5) - -2120575441;
                    var2 = 1149152169 * 1057859283 + -1270331658 ^ var1;
                    var64 = Integer.rotateLeft(836101829 ^ var1, 9) - 222597398;
                    var64 = (int)(-907676569234511025L ^ var1 ^ 7818393101574621983L);
                    var2 = -1232690028 * 1057859283 + -1270331658 ^ var1 ^ 519978348 ^ 519978348;
                    var3 += 5;
                    break;
                case -1232690018:
                    int var61 = Integer.rotateLeft(304470765 ^ var1, 5) - 921903598;
                    var61 = (int)(-3416133354966946993L ^ var1 ^ 1499842824373800191L);
                    var2 = 638358363 * 1057859283 + -1270331658 ^ var1 ^ -2067434778 ^ -2067434778;
                    var61 = (Integer.rotateRight(-939791498 ^ var1, 11) - 1004479109) * -939791497;
                    var2 = (-1232690028 * 1057859283 + -1270331658 ^ var1) + -471900202 - -471900202;
                    break;
                case -1232690017:
                    int var59 = (Integer.rotateLeft(-579716264 ^ var1, 14) + -718090525) * -579716263;
                    var2 = -1232690028 * 1057859283 + -1270331658 ^ var1 ^ 1077127267 ^ 1077127267;
                    var59 = Integer.rotateLeft(37859652 ^ var1, 3) - 1246893687;
                    var3++;
                    break;
                case -1232690016:
                    int var55 = Integer.rotateLeft(-1302045304 ^ var1, 9) + -1635454285;
                    var2 = Integer.reverse(Integer.reverse(1464333407 * 1057859283 + -1270331658 ^ var1));
                    var55 = Integer.rotateRight(-1165935546 ^ var1, 10) - -1711019083;
                    var2 = (int)(-1232690028 * 1057859283 + -1270331658 ^ var1 ^ -4587080658222457669L ^ -4587080658222457669L);
                    var55 = Integer.rotateLeft(-1900916703 ^ var1, 4) + 1274368826;
                    var55 = (int)(5476656543763327823L ^ var1 ^ 92467940820596176L);
                    var3 -= 2;
                    break;
                case -1232690015:
                    int var53 = (Integer.rotateLeft(-376603427 ^ var1, 16) - 1283440126) * -376603427;
                    var53 = (int)(3116441327346445135L ^ var1 ^ 6390752019698285486L);

                    try {
                        var3--;
                        if ((-4714659414563531921L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = Integer.reverse(Integer.reverse(-1232690028 * 1057859283 + -1270331658 ^ var1));
                    } catch (IllegalArgumentException var5) {
                        var2 = -1232690028 * 1057859283 + -1270331658 ^ var1 ^ -1971770719 ^ -1971770719;
                    }

                    var3 -= 3;
                    break;
                case -1232690014:
                    int var51 = Integer.rotateRight(-1456657366 ^ var1, 8) + -2133460911;
                    var2 = 1701646529 * 1057859283 + -1270331658 ^ var1 ^ -259599973 ^ -259599973;
                    var51 = Integer.rotateLeft(1594850764 ^ var1, 14) - -2025989393;
                    var2 = (int)(-1232690028 * 1057859283 + -1270331658 ^ var1 ^ -6324615030856851398L ^ -6324615030856851398L);
                    break;
                case -1232690013:
                    int var48 = Integer.rotateRight(-682469050 ^ var1, 13) - 391540405;
                    var2 = (1792626472 * 1057859283 + -1270331658 ^ var1) + -1777564115 - -1777564115;
                    var48 = Integer.rotateLeft(-386260600 ^ var1, 16) + 984067763;
                    var2 = -835899366 * 1057859283 + -1270331658 ^ var1;
                    var48 = (Integer.rotateRight(-686102570 ^ var1, 13) - 278901285) * -686102569;
                    var2 = (-1232690028 * 1057859283 + -1270331658 ^ var1) + -1035665233 - -1035665233;
                    var3++;
                    break;
                case -1232690012:
                    int var46 = Integer.rotateRight(783361103 ^ var1, 8) - -1412365108;
                    var2 = 1045935066 * 1057859283 + -1270331658 ^ var1;
                    var46 = Integer.rotateRight(-991816734 ^ var1, 11) + -608303207;
                    var2 = Integer.reverse(Integer.reverse(-1232690028 * 1057859283 + -1270331658 ^ var1));
                    var3 -= 3;
                    break;
                case -1232690011:
                    int var43 = (Integer.rotateRight(-1017463173 ^ var1, 11) + -1403342816) * -1017463173;
                    var2 = (2063875477 * 1057859283 + -1270331658 ^ var1) + 1584536803 - 1584536803;
                    var43 = (Integer.rotateLeft(1822083348 ^ var1, 16) - 723253415) * 1822083349;
                    var2 = 1718990922 * 1057859283 + -1270331658 ^ var1 ^ 406389238 ^ 406389238;
                    var43 = (Integer.rotateLeft(-2018378052 ^ var1, 3) - 1928034303) * -2018378051;
                    var2 = -1232690028 * 1057859283 + -1270331658 ^ var1;
                    break;
                case -1232690010:
                    int var39 = (Integer.rotateLeft(-1429171975 ^ var1, 8) + -1281413790) * -1429171975;
                    var39 = (int)(7521643339864927055L ^ var1 ^ -9153422094171013867L);
                    var2 = (1154075001 * 1057859283 + -1270331658 ^ var1) + -433609608 - -433609608;
                    var39 = (Integer.rotateRight(1352148955 ^ var1, 13) + -959810880) * 1352148955;
                    var39 = (int)(-2571428249215274397L ^ var1 ^ 1888007215141361009L);
                    var2 = Integer.reverse(Integer.reverse(-1232690028 * 1057859283 + -1270331658 ^ var1));
                    break;
                case -1232690009:
                    int var37 = (Integer.rotateLeft(-28329987 ^ var1, 18) - -804985122) * -28329987;
                    var37 = (int)(4394697124476152655L ^ var1 ^ -3535181559026297813L);

                    try {
                        var3++;
                        if ((2565521875270615317L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(Integer.reverse(-1232690028 * 1057859283 + -1270331658 ^ var1));
                    } catch (UnsupportedOperationException var4) {
                        var2 = Integer.reverse(Integer.reverse(-1232690028 * 1057859283 + -1270331658 ^ var1));
                    }

                    var3 += 2;
                    break;
                case -1232690008:
                    int var34 = (Integer.rotateRight(1908281310 ^ var1, 17) - -899577059) * 1908281311;
                    var2 = Integer.reverse(Integer.reverse(805357836 * 1057859283 + -1270331658 ^ var1));
                    var34 = Integer.rotateLeft(-1836386452 ^ var1, 5) - -1020160689;
                    var34 = (int)(2410309964550109004L ^ var1 ^ -5388509004769005769L);
                    var2 = -1232690028 * 1057859283 + -1270331658 ^ var1 ^ 906868226 ^ 906868226;
                    var3--;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-975003531 ^ var1, 11) - -87093914) * -975003531;
                    var10000 = (int)(526936859471047503L ^ var1 ^ -2170590871933049999L);
                    var2 = -1232690028 * 1057859283 + -1270331658 ^ var1 ^ -1607210604 ^ -1607210604;
            }
        }
    }

    private static String id_4542(String var0, int var1, int var2, int var3) {
        int var6 = Cls_326.id_5876(1100663662);
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 19);
        var6 = Integer.rotateLeft(var1 ^ var6, 16);
        int var7 = var6 ^ -1960131671;
        if ((var7 ^ var6) != -1960131671) {
            int var10000 = Integer.rotateRight(-894433081 ^ var6, 12) - -1884377260;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1668200295 ^ var2 - var5) + id_5948, 14) ^ id_5947 + var5 * -1044916569);
        }

        return new String(var4);
    }

    private static int Cls_353(UpwardPearlModule var0, class_1792 var1) {
        int var2 = Cls_326.id_5876(-707510354);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 23);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1842965307;
        if ((var3 ^ var2) != 1842965307) {
            int var10000 = (Integer.rotateLeft(-1207085931 ^ var2, 10) - 1308286278) * -1207085931;
            var10000 = (int)(8845063793308658511L ^ var2 ^ 585612100017674414L);
        }

        return var0.id_2101(var1);
    }

    private static boolean id_5958(class_1799 var0, class_1792 var1) {
        int var2 = -717271484;
        var2 = Integer.rotateLeft(var2 * -522890997, 17) ^ 1591953059;
        int var3 = var2 ^ -546615693;
        if ((var3 ^ var2) != -546615693) {
            int var10000 = (173277239 ^ var2) - 2111737704;
        }

        return var0.method_31574(var1);
    }

    private static void id_5961(class_746 var0, class_1268 var1) {
        int var2 = Cls_326.id_5876(-175714971);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 4);
        int var3 = var2 ^ 449189323;
        if ((var3 ^ var2) != 449189323) {
            int var10000 = Integer.rotateRight(-280962898 ^ var2, 16) - -46670771;
        }

        var0.method_6104(var1);
    }

    private static int id_5972(UpwardPearlModule var0, class_1792 var1) {
        int var2 = 57291322;
        var2 = Integer.rotateLeft(var2 * -2010750811, 12) ^ -1478892984;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1825823103;
        if ((var3 ^ var2) != 1825823103) {
            int var10000 = (1874455365 ^ var2) - 1769016707;
        }

        return var0.id_4687(var1);
    }

    private static boolean id_5974(class_1799 var0) {
        int var1 = Cls_326.id_5876(-224636141);
        int var2 = var1 ^ -112880523;
        if ((var2 ^ var1) != -112880523) {
            int var10000 = Integer.rotateRight(198821734 ^ var1, 4) - 1941750933;
        }

        return var0.method_7960();
    }

    private static class_1661 id_5817(class_746 var0) {
        int var1 = Cls_326.id_5876(28681464);
        int var2 = var1 ^ -1667552885;
        if ((var2 ^ var1) != -1667552885) {
            int var10000 = (Integer.rotateRight(-1657893517 ^ var1, 6) + 218153000) * -1657893517;
        }

        return var0.method_31548();
    }

    private static class_1799 id_5976(class_1661 var0, int var1) {
        int var2 = Cls_326.id_5876(-136569975);
        int var3 = var2 ^ -609235185;
        if ((var3 ^ var2) != -609235185) {
            int var10000 = Integer.rotateRight(745788550 ^ var2, 8) - 1717853045;
        }

        return var0.method_5438(var1);
    }

    private static class_1661 id_5977(class_746 var0) {
        int var1 = Cls_326.id_5876(1014369994);
        int var2 = var1 ^ 1413504425;
        if ((var2 ^ var1) != 1413504425) {
            int var10000 = Integer.rotateRight(1748390755 ^ var1, 16) + -1561216968;
        }

        return var0.method_31548();
    }

    private static void id_5950() {
        int var0 = Cls_326.id_5876(1818324095);
        int var1 = var0 ^ -576094818;
        if ((var1 ^ var0) != -576094818) {
            int var10000 = Integer.rotateLeft(-1312288287 ^ var0, 9) + -1952986758;
            var10000 = (int)(8321174213802388303L ^ var0 ^ -9022817704977282268L);
        }

        Cls_834.id_0022();
    }

    private void id_5632() {
        int var1 = 1021196848;
        var1 = Integer.rotateLeft(var1 * -1318250149, 4) ^ 461069883;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -368894644;
        if ((var2 ^ var1) != -368894644) {
            int var10000 = (-690149508 ^ var1) - -275490751;
        }

        this.id_1268 = Cls_123.id_2608;
        this.id_0825 = null;
        this.id_5539 = null;
        this.id_4885 = false;
        this.id_0757 = false;
        this.id_5937 = false;
        this.id_5941 = -1;
        this.id_5942 = 0;
        this.id_2642 = 0;
        this.Cls_712 = 0.0;
        this.AutoTrapModule = 0.0F;
        this.id_5943 = 0.0F;
    }

    private static void id_5951(UpwardPearlModule var0) {
        int var1 = -1608693162;
        var1 = Integer.rotateLeft(var1 * 1995322905, 3) ^ 1116010531;
        int var2 = var1 ^ -1678037510;
        if ((var2 ^ var1) != -1678037510) {
            int var10000 = (1004955564 ^ var1) + 1767431546;
        }

        var0.id_5632();
    }

    private static boolean id_1859() {
        int var0 = Cls_326.id_5876(927455485);
        int var1 = var0 ^ 804703258;
        if ((var1 ^ var0) != 804703258) {
            int var10000 = Integer.rotateRight(414258407 ^ var0, 6) - 30353204;
        }

        return Cls_834.id_0021();
    }

    private static void id_5952() {
        int var0 = 1732925084;
        var0 = Integer.rotateLeft(var0 * 131393055, 21) ^ -2113522875;
        int var1 = var0 ^ 2128994089;
        if ((var1 ^ var0) != 2128994089) {
            int var10000 = (430934453 ^ var0) + 127880250;
        }

        Cls_834.id_0022();
    }

    private static Cls_693 id_5968(UpwardPearlModule var0, class_1792 var1, int var2, boolean[] var3) {
        int var4 = -1671289750;
        var4 = Integer.rotateLeft(var4 * -850563499, 20) ^ 365899095;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 12);
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ 433736633;
        if ((var5 ^ var4) != 433736633) {
            int var10000 = (-2051510317 ^ var4) - 1059637727;
        }

        return var0.id_5967(var1, var2, var3);
    }

    private static void id_5969(UpwardPearlModule var0) {
        int var1 = -1052808934;
        var1 = Integer.rotateLeft(var1 * 1543865271, 24) ^ 1484835817;
        int var2 = var1 ^ -1263919891;
        if ((var2 ^ var1) != -1263919891) {
            int var10000 = (1972729335 ^ var1) - 1001989192;
        }

        var0.id_5632();
    }

    private static int id_0207(UpwardPearlModule var0, boolean[] var1) {
        int var2 = -1827223443;
        var2 = Integer.rotateLeft(var2 * 1560396353, 6) ^ 2088985559;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 233921486;
        if ((var3 ^ var2) != 233921486) {
            int var10000 = (-1628990557 ^ var2) + 964488422;
        }

        return var0.id_5973(var1);
    }

    private static boolean id_5956(class_1799 var0, class_1792 var1) {
        int var2 = Cls_326.id_5876(1555821156);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 13);
        int var3 = var2 ^ -788161498;
        if ((var3 ^ var2) != -788161498) {
            int var10000 = Integer.rotateRight(-1916899774 ^ var2, 4) + 778893625;
        }

        return var0.method_31574(var1);
    }

    private static class_1799 id_5959(class_1661 var0, int var1) {
        int var2 = -296401918;
        var2 = Integer.rotateLeft(var2 * 1015460129, 6) ^ -1792615908;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 662395508;
        if ((var3 ^ var2) != 662395508) {
            int var10000 = (-919724426 ^ var2) + 1285122425;
        }

        return var0.method_5438(var1);
    }

    private static int id_5975() {
        int var0 = 522047734;
        var0 = Integer.rotateLeft(var0 * 340735767, 4) ^ 1724713093;
        int var1 = var0 ^ -1192213237;
        if ((var1 ^ var0) != -1192213237) {
            int var10000 = (-1477601795 ^ var0) + 2098183118;
        }

        return Cls_834.id_0661();
    }

    private static void id_5953(UpwardPearlModule var0) {
        int var1 = Cls_326.id_5876(-1056541742);
        int var2 = var1 ^ -773731606;
        if ((var2 ^ var1) != -773731606) {
            int var10000 = (Integer.rotateLeft(283621688 ^ var1, 5) + 275582211) * 283621689;
        }

        var0.id_5962();
    }

    private static boolean id_5978() {
        int var0 = -1120745064;
        var0 = Integer.rotateLeft(var0 * 1336324691, 21) ^ 1645939621;
        int var1 = var0 ^ -1764733192;
        if ((var1 ^ var0) != -1764733192) {
            int var10000 = (736266080 ^ var0) + -70304796;
        }

        return Cls_834.id_0021();
    }

    private static int id_5980(Cls_320 var0) {
        int var1 = 1038107517;
        var1 = Integer.rotateLeft(var1 * 456071609, 28) ^ -1204953741;
        int var2 = var1 ^ -636558824;
        if ((var2 ^ var1) != -636558824) {
            int var10000 = (-403791515 ^ var1) + -440187202;
        }

        return var0.inventorySlot();
    }

    private static Cls_320 id_5981(Cls_693 var0) {
        int var1 = 700556178;
        var1 = Integer.rotateLeft(var1 * -248640645, 20) ^ 1638270189;
        int var2 = var1 ^ -2050997800;
        if ((var2 ^ var1) != -2050997800) {
            int var10000 = (-1409162678 ^ var1) + 1414082054;
        }

        return var0.move();
    }

    private static String[] id_5965(String var0) {
        int var5 = 1363443939;
        var5 = Integer.rotateLeft(var5 * -1727208651, 5) ^ -248353195;
        int var6 = var5 ^ 332482208;
        if ((var6 ^ var5) != 332482208) {
            int var10000 = (1117111875 ^ var5) - -383198360;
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

    private static void id_5979() {
        int var0 = -852864924;
        var0 = Integer.rotateLeft(var0 * -1308449311, 9) ^ 951568386;
        int var1 = var0 ^ 1677633660;
        if ((var1 ^ var0) != 1677633660) {
            int var10000 = (-1361774568 ^ var0) + -1273930605;
        }

        Cls_834.id_0022();
    }

    private void id_4287(Cls_693 var1) {
        int var4 = 0;
        int var2 = 1991003491;
        var2 = Integer.rotateLeft(var2 * -1487874061, 22) ^ -1193695781;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = (int)(var2 ^ 1583741240 ^ 1715938399980561564L ^ 1715938399980561564L);

        while (true) {
            var4 = var3 ^ var2;
            if (var4 > 565605343) {
                if (var4 > 1244460656) {
                    if (var4 > 1583741240) {
                        if (var4 == 1715290263) {
                            int var53 = Integer.rotateLeft(-485764531 ^ var2, 15) - -2100554098;
                            var53 = (int)(2430110295089539919L ^ var2 ^ 400964515295522467L);
                            var3 = var2 ^ 1899901384;
                            var53 = Integer.rotateRight(-1110946589 ^ var2, 10) + -6361416;

                            try {
                                var4 += 2;
                                if ((-4830379377713241991L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = (var2 ^ 1583741240) + -1955219353 - -1955219353;
                            } catch (IllegalArgumentException var7) {
                                var3 = var2 ^ 1583741240;
                            }

                            var4 -= 5;
                            continue;
                        }

                        if (var4 == 1814877584) {
                            int var49 = (Integer.rotateLeft(-94009283 ^ var2, 18) - 1453923998) * -94009283;
                            var49 = (int)(4095784168226876239L ^ var2 ^ -5660880583145169793L);
                            if (var1 == null) {
                                try {
                                    var4 -= 2;
                                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1459280048));
                                } catch (IllegalStateException var8) {
                                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1459280048));
                                }
                            } else {
                                var3 = var2 ^ -589988173 ^ -1353131500 ^ -1353131500;
                                var49 = (Integer.rotateLeft(116109041 ^ var2, 3) + -622342550) * 116109041;
                                var49 = (int)(-4298403492506834097L ^ var2 ^ -222784033095408285L);
                                var3 = (var2 ^ 832050684) + 1650145568 - 1650145568;
                                var4 -= 2;
                            }
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-1288875821 ^ var2, 9) + -1227200312) * -1288875821;
                        if (var4 == 1907681782) {
                            var10000 = (Integer.rotateLeft(947765076 ^ var2, 10) - -610809241) * 947765077;
                            var3 = var2 ^ 515476604;
                            var10000 = Integer.rotateLeft(-1146427196 ^ var2, 10) - -1106260233;
                            var3 = var2 ^ -1656644812 ^ 2133695806 ^ 2133695806;
                            var10000 = (Integer.rotateLeft(-754487204 ^ var2, 13) - -1841022369) * -754487203;
                            var3 = (var2 ^ 1583741240) + 2065476335 - 2065476335;
                            continue;
                        }
                    } else {
                        if (var4 == 1295066926) {
                            int var59 = Integer.rotateLeft(-7340119 ^ var2, 18) + -154299214;
                            var59 = (int)(4412772906658229071L ^ var2 ^ 6798327785975306155L);
                            var3 = (var2 ^ 265758747) + -213207375 - -213207375;
                            var59 = Integer.rotateRight(652233166 ^ var2, 7) - -1182363859;
                            var3 = (var2 ^ -1852964992) + 1430674296 - 1430674296;
                            var59 = (Integer.rotateLeft(379189785 ^ var2, 5) + -1056774078) * 379189785;
                            var59 = (int)(-3158338199406449841L ^ var2 ^ 6140802240379094407L);
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1583741240));
                            var4 -= 3;
                            continue;
                        }

                        if (var4 == 1583741240) {
                            int var56 = (Integer.rotateRight(-684960290 ^ var2, 13) - 314311965) * -684960289;
                            if (!Cls_834.id_0025()) {
                                try {
                                    var4--;
                                    if ((4580382334911636623L ^ var2 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1814877584));
                                } catch (IllegalStateException var9) {
                                    var3 = (var2 ^ 1814877584) + 751589903 - 751589903;
                                }

                                var4 -= 2;
                            } else {
                                var3 = Integer.reverse(Integer.reverse(var2 ^ -1655826055));
                                var56 = Integer.rotateLeft(-796784563 ^ var2, 13) - 1142726798;
                                var56 = (int)(1310730492199627599L ^ var2 ^ -5651873383890450000L);
                            }
                            continue;
                        }
                    }
                } else if (var4 > 832050684) {
                    if (var4 == 946171153) {
                        int var69 = (Integer.rotateRight(1830350294 ^ var2, 16) - 979528741) * 1830350295;
                        if (var1.move() == null) {
                            try {
                                var4 += 5;
                                if ((1516702412068721959L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = (int)(var2 ^ -1459280048 ^ -6204917027399378294L ^ -6204917027399378294L);
                            } catch (IllegalStateException var10) {
                                var3 = (int)(var2 ^ -1459280048 ^ 6826849845410525457L ^ 6826849845410525457L);
                            }

                            var4--;
                        } else {
                            var69 = (int)(1808424160070474277L ^ var2 ^ 6706612786466496480L);
                            var3 = (int)(var2 ^ 851163729 ^ 8090473468001710697L ^ 8090473468001710697L);
                            var69 = (int)(3217663671666497922L ^ var2 ^ 2121111910062748831L);
                            var3 = var2 ^ -296650048 ^ -742225474 ^ -742225474;
                            var4 += 4;
                        }
                        continue;
                    }

                    if (var4 == 1109768704) {
                        int var68 = (Integer.rotateRight(-1551186221 ^ var2, 7) + -768888120) * -1551186221;

                        try {
                            var4++;
                            if ((-2883890168159993883L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (var2 ^ 1583741240) + 1856233605 - 1856233605;
                        } catch (IllegalArgumentException var5) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1583741240));
                        }

                        var4 -= 3;
                        continue;
                    }

                    int var64 = (Integer.rotateRight(1857968410 ^ var2, 16) + 1835690337) * 1857968411;
                    if (var4 == 1244460656) {
                        var64 = Integer.rotateRight(907479110 ^ var2, 9) - -1859674187;
                        var64 = (int)(-5623779586567521390L ^ var2 ^ 6482619035279347257L);
                        var3 = (var2 ^ -1606638681) + -1135994584 - -1135994584;
                        var64 = (int)(-9101874988503097360L ^ var2 ^ -5429304619844587890L);
                        var3 = var2 ^ 1583741240 ^ 1118411894 ^ 1118411894;
                        var4 += 3;
                        continue;
                    }
                } else {
                    if (var4 == 759481803) {
                        int var76 = (Integer.rotateRight(86418463 ^ var2, 3) - -1542750468) * 86418463;
                        var3 = (var2 ^ 1579881099) + -1109280153 - -1109280153;
                        var76 = Integer.rotateLeft(33648364 ^ var2, 3) - 1116343759;
                        var3 = (int)(var2 ^ 1583741240 ^ 765798944430385179L ^ 765798944430385179L);
                        continue;
                    }

                    if (var4 == 832050684) {
                        int var74 = (Integer.rotateLeft(-522302608 ^ var2, 15) + 1061732811) * -522302607;
                        if (var1.move() != null) {
                            try {
                                var4--;
                                if ((-2879540384196327211L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.reverse(Integer.reverse(var2 ^ -296650048));
                            } catch (IllegalStateException var11) {
                                var3 = var2 ^ -296650048 ^ -1691674573 ^ -1691674573;
                            }

                            var4 -= 2;
                        } else {
                            var3 = var2 ^ 1797458655 ^ 2089850844 ^ 2089850844;
                            var74 = (Integer.rotateLeft(-279783532 ^ var2, 16) - -10110425) * -279783531;
                            var3 = var2 ^ -1459280048 ^ 1553306780 ^ 1553306780;
                            var4 -= 4;
                        }
                        continue;
                    }

                    int var72 = (Integer.rotateLeft(-1960654787 ^ var2, 4) - -577511778) * -1960654787;
                    var72 = (int)(5300848912269372239L ^ var2 ^ 3562491453709565681L);
                }
            } else if (var4 > -1624992049) {
                if (var4 > -1302958168) {
                    if (var4 == -928735072) {
                        int var84 = (Integer.rotateLeft(792835829 ^ var2, 8) - -1118648602) * 792835829;
                        var84 = (int)(-1300668619439150257L ^ var2 ^ -3683800346729613769L);
                        var3 = var2 ^ -663038826 ^ 1993656462 ^ 1993656462;
                        var84 = Integer.rotateLeft(-1218692347 ^ var2, 9) - 948487382;
                        var84 = (int)(8497893615313677135L ^ var2 ^ -2954217207095540212L);
                        var3 = (int)(var2 ^ 1583741240 ^ -5260889254127032117L ^ -5260889254127032117L);
                        var84 = (Integer.rotateRight(270861170 ^ var2, 5) + -119993847) * 270861171;
                        var4 += 2;
                        continue;
                    }

                    if (var4 == -296650048) {
                        int var81 = Integer.rotateLeft(1551050789 ^ var2, 14) - 911178678;
                        var81 = (int)(-7007172106906178737L ^ var2 ^ -1062705363599978414L);
                        id_5954(id_5980(var1.move()), id_3047(id_5981(var1)));
                        var81 = (int)(-9047335522664271876L ^ var2 ^ 3313808296604772659L);
                        var3 = var2 ^ -1459280048 ^ -1816028661 ^ -1816028661;
                        var4 -= 2;
                        continue;
                    }

                    int var78 = Integer.rotateRight(1064921958 ^ var2, 10) - -1273913195;
                    if (var4 == 565605343) {
                        var78 = Integer.rotateRight(671056706 ^ var2, 7) + -598834119;
                        var3 = var2 ^ 172982586;
                        Cls_326.id_5878(1215902016, var2);
                        var78 = (int)(-3004383664989897707L ^ var2 ^ 7818867046204834125L);
                        var3 = (var2 ^ 1583741240) + 582529689 - 582529689;
                        var4 += 4;
                        continue;
                    }
                } else {
                    if (var4 == -1459280048) {
                        int var91 = (Integer.rotateLeft(691489204 ^ var2, 8) - 34573319) * 691489205;
                        return;
                    }

                    if (var4 == -1302958168) {
                        int var89 = Integer.rotateRight(241913991 ^ var2, 4) - -1017356396;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 1583741240));
                        var89 = (Integer.rotateRight(1851317434 ^ var2, 16) + 1629510081) * 1851317435;
                        var4 += 4;
                        continue;
                    }
                }
            } else if (var4 > -1914234977) {
                if (var4 == -1655826055) {
                    int var95 = (Integer.rotateLeft(-777829091 ^ var2, 13) - 1730346430) * -777829091;
                    var95 = (int)(1374137884664458063L ^ var2 ^ 3112131490972535794L);
                    throw null;
                }

                if (var4 == -1624992049) {
                    int var92 = (Integer.rotateLeft(103738905 ^ var2, 3) + -1005816766) * 103738905;
                    var92 = (int)(-4279475021877548209L ^ var2 ^ 9023106001896219881L);
                    var92 = (int)(-7409120517472392436L ^ var2 ^ -776080059684446326L);
                    var3 = var2 ^ 1583741240 ^ -292743053 ^ -292743053;
                    var4 -= 5;
                    continue;
                }
            } else {
                if (var4 == -2106835107) {
                    int var100 = (Integer.rotateRight(583726323 ^ var2, 7) + 988891304) * 583726323;
                    var3 = var2 ^ -257989549 ^ 853494689 ^ 853494689;
                    var100 = Integer.rotateLeft(-1200213752 ^ var2, 10) + 1521323827;
                    var3 = (var2 ^ -2147323949) + -2029072227 - -2029072227;
                    var100 = (Integer.rotateLeft(1868066264 ^ var2, 16) + -2146243485) * 1868066265;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1583741240));
                    var4 -= 3;
                    continue;
                }

                if (var4 == -1914234977) {
                    int var99 = Integer.rotateLeft(1431324164 ^ var2, 13) - 1494620599;

                    try {
                        if ((-2173603198565703553L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (int)(var2 ^ 1583741240 ^ -4993251119110899283L ^ -4993251119110899283L);
                    } catch (UnsupportedOperationException var6) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 1583741240));
                    }
                    continue;
                }
            }

            int var97 = Integer.rotateLeft(1911025197 ^ var2, 17) - -814516562;
            var97 = (int)(-5524438929768125617L ^ var2 ^ 9029861401337318267L);
            var3 = var2 ^ 1583741240 ^ 1155682088 ^ 1155682088;
        }
    }
}
