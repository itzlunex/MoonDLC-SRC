package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;

public class Cls_462 {
    private long id_7905;
    private float id_7906;
    private Cls_195 id_7907;
    private long id_7908;
    private float id_4497;
    private float id_3343;
    private boolean id_7909;
    private boolean id_7910;
    private static final int b44jjvodo = -732050381;
    private static final int o0gn5ozbz1p = -997854129;

    public Cls_462(long var1, float var3, Cls_195 var4) {
        this.id_7905 = var1;
        this.id_7907 = var4;
        this.id_7906 = var3;
        this.id_4497 = var3;
        this.id_3343 = var3;
        this.id_7909 = true;
    }

    public Cls_462(long var1, Cls_195 var3) {
        this(var1, 0.0F, var3);
    }



    public void id_7635(boolean var1) {
        int var2 = -1435125163;
        var2 = Integer.rotateLeft(var2 * -1478108137, 20) ^ 989986780;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 27);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -1442425567;
        if ((var3 ^ var2) != -1442425567) {
            int var10000 = (7597940 ^ var2) + -1676539249;
        }

        this.id_7909 = (boolean)var1;
    }

    public void id_2737(float var1) {
        int var4 = 0;
        int var2 = -1977469559;
        var2 = Integer.rotateLeft(var2 * -1532263275, 19) ^ 751301891;
        int var3 = var2 - -1122404687 + -625175069 - -625175069;

        while (true) {
            var4 = var2 - var3;
            if (var4 > -613868323) {
                if (var4 > 434484234) {
                    if (var4 > 886365359) {
                        if (var4 == 921794327) {
                            int var28 = (Integer.rotateLeft(-1856077123 ^ var2, 5) - -1630571490) * -1856077123;
                            var28 = (int)(6047257328587434831L ^ var2 ^ -6597629305638286839L);

                            try {
                                var4 -= 5;
                                if ((-7105487768265622303L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = var2 - -1122404687 ^ -2084074612 ^ -2084074612;
                            } catch (IllegalArgumentException var5) {
                                var3 = var2 - -1122404687 ^ -1022593916 ^ -1022593916;
                            }

                            var4--;
                            continue;
                        }

                        if (var4 == 1587221459) {
                            int var25 = (Integer.rotateRight(382739447 ^ var2, 5) - -946734556) * 382739447;
                            var25 = (int)(2617678980607053011L ^ var2 ^ 5125961270197085558L);
                            var3 = var2 - -107590038 + 1337935709 - 1337935709;
                            var25 = (int)(-610209449670973541L ^ var2 ^ -3599801897393831231L);
                            var3 = Integer.reverse(Integer.reverse(var2 - -1122404687));
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(1136696019 ^ var2, 11) + 951082696) * 1136696019;
                    } else {
                        if (var4 == 798843829) {
                            int var32 = (Integer.rotateLeft(-824389027 ^ var2, 12) - 286988414) * -824389027;
                            var32 = (int)(895790128320277327L ^ var2 ^ 409971714550248717L);
                            var32 = (int)(-2972881144090548905L ^ var2 ^ -7655096001693744979L);
                            var3 = var2 - 1784751639 + 1412248387 - 1412248387;
                            var32 = (int)(-1891587003268369928L ^ var2 ^ -8486527374121867602L);
                            var3 = Integer.reverse(Integer.reverse(var2 - -1122404687));
                            continue;
                        }

                        if (var4 == 886365359) {
                            int var30 = (Integer.rotateLeft(-1368044560 ^ var2, 8) + 613536075) * -1368044559;
                            var3 = var2 - 1989481332;
                            var30 = (Integer.rotateLeft(1396676284 ^ var2, 13) - 420536319) * 1396676285;
                            var3 = var2 - -1122404687 + -1725537267 - -1725537267;
                            continue;
                        }
                    }
                } else {
                    if (var4 == -256896436) {
                        int var43 = (Integer.rotateLeft(-1454862247 ^ var2, 8) + -2077812222) * -1454862247;
                        var43 = (int)(7780599906121870159L ^ var2 ^ -9099378898642568667L);
                        Cls_834.id_0022();
                        throw null;
                    }

                    if (var4 == -179204606) {
                        int var41 = Integer.rotateLeft(-1470234455 ^ var2, 8) + 1740616626;
                        var41 = (int)(7704725013870734159L ^ var2 ^ -6892615081231026168L);
                        var3 = var2 - -1122404687;
                        var4++;
                        continue;
                    }

                    int var36 = (Integer.rotateLeft(-102571427 ^ var2, 18) - 1188497534) * -102571427;
                    var36 = (int)(4274000022243437391L ^ var2 ^ 7327500742191340401L);
                    if (var4 == 434484234) {
                        var36 = Integer.rotateRight(372753347 ^ var2, 5) + -1256303656;
                        var36 = (int)(-1979216206064520127L ^ var2 ^ 3441122935981761729L);
                        var3 = var2 - 1565350299;
                        var36 = (int)(1607446179401426723L ^ var2 ^ 7701684486490128716L);
                        var3 = Integer.reverse(Integer.reverse(var2 - -1122404687));
                        var4 -= 3;
                        continue;
                    }
                }
            } else if (var4 > -1435594311) {
                if (var4 > -1114711149) {
                    if (var4 == -873987479) {
                        int var46 = Integer.rotateRight(628891938 ^ var2, 7) + -1905941927;
                        var3 = var2 - -1122404687 + -388562045 - -388562045;
                        var46 = (Integer.rotateLeft(877770325 ^ var2, 9) - 1514320774) * 877770325;
                        var46 = (int)(-656654285042029745L ^ var2 ^ -3629757151201181673L);
                        var4 += 4;
                        continue;
                    }

                    if (var4 == -613868323) {
                        int var45 = (Integer.rotateRight(-1760484810 ^ var2, 5) - 1332790213) * -1760484809;

                        try {
                            var4 -= 2;
                            var3 = var2 - -1122404687 + 1764169704 - 1764169704;
                        } catch (NoSuchElementException var6) {
                            var3 = (int)(var2 - -1122404687 ^ 10091583066941714L ^ 10091583066941714L);
                        }

                        var4 -= 5;
                        continue;
                    }
                } else {
                    if (var4 == -1122404687) {
                        int var52 = Integer.rotateRight(1757752230 ^ var2, 16) - -1271011243;
                        if (Cls_834.id_0021()) {
                            var3 = var2 - -1435594311 ^ -163113954 ^ -163113954;
                            var52 = (Integer.rotateLeft(1588439541 ^ var2, 14) - 2070229990) * 1588439541;
                            var52 = (int)(-7197025123271644337L ^ var2 ^ -945611773288344081L);
                            var4 -= 2;
                        } else {
                            var3 = var2 - -256896436 + -1853060172 - -1853060172;
                        }
                        continue;
                    }

                    if (var4 == -1114711149) {
                        int var50 = Integer.rotateLeft(-473021752 ^ var2, 15) + -1705527949;
                        var3 = var2 - -536205571 ^ -318556938 ^ -318556938;
                        var50 = Integer.rotateRight(539174766 ^ var2, 7) - -392206963;
                        var3 = var2 - -1122404687;
                        var4 += 5;
                        continue;
                    }

                    int var49 = (Integer.rotateRight(-700546090 ^ var2, 13) - -168847835) * -700546089;
                }
            } else {
                if (var4 == -1538325151) {
                    int var59 = Integer.rotateLeft(-334524023 ^ var2, 16) + -1707065646;
                    var59 = (int)(3367918139337927503L ^ var2 ^ -9072357300878315349L);
                    var3 = (int)(var2 - 1946499929 ^ -6766603852834666873L ^ -6766603852834666873L);
                    var59 = Integer.rotateLeft(-885779828 ^ var2, 12) - -1616126417;
                    var3 = Integer.reverse(Integer.reverse(var2 - -1122404687));
                    var4 += 5;
                    continue;
                }

                if (var4 == -1442085650) {
                    int var58 = (Integer.rotateLeft(1653450676 ^ var2, 15) - -209392121) * 1653450677;

                    try {
                        if ((7987393657043632285L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = var2 - -1122404687;
                    } catch (UnsupportedOperationException var7) {
                        var3 = var2 - -1122404687 + -1908822413 - -1908822413;
                    }

                    var4--;
                    continue;
                }

                if (var4 == -1435594311) {
                    int var57 = Integer.rotateLeft(2067967656 ^ var2, 18) + -244267629;
                    this.id_7906 = var1;
                    this.id_4497 = var1;
                    this.id_3343 = var1;
                    this.id_7909 = true;
                    return;
                }
            }

            int var55 = Integer.rotateLeft(-370163451 ^ var2, 16) - 1483079382;
            var55 = (int)(3124776003442109263L ^ var2 ^ 2522159939787029355L);
            var3 = (int)(var2 - -1122404687 ^ -5033157531131812697L ^ -5033157531131812697L);
        }
    }

    public boolean id_0588() {
        return this.id_7910;
    }

    public float id_3182() {
        int var1 = -1345236706;
        var1 = Integer.rotateLeft(var1 * 1691437613, 5) ^ 786507216;
        int var2 = var1 ^ -397389262;
        if ((var2 ^ var1) != -397389262) {
            int var10000 = (1199637292 ^ var1) - -1162128409;
        }

        return this.id_4497;
    }

    public long id_0468() {
        int var1 = id_7911.id_7912(957165940);
        int var2 = var1 ^ 1032149987;
        if ((var2 ^ var1) != 1032149987) {
            int var10000 = (Integer.rotateRight(76049047 ^ var1, 3) - -1864202364) * 76049047;
        }

        return this.id_7905;
    }

    public void id_3998(boolean var1) {
        this.id_2730(var1 ? 1.0F : 0.0F);
    }

    public float id_2732() {
        int var1 = -282989363;
        var1 = Integer.rotateLeft(var1 * 1990706343, 12) ^ -1326626091;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ -1030123340;
        if ((var2 ^ var1) != -1030123340) {
            int var10000 = (767065209 ^ var1) + -989672702;
        }

        return this.id_7906;
    }

    public float id_2730(float var1) {
        long var2 = System.currentTimeMillis();
        if (var1 != this.id_3343) {
            this.id_4497 = this.id_7906;
            this.id_3343 = var1;
            this.id_7908 = var2;
            this.id_7909 = false;
        }

        long var4 = var2 - this.id_7908;
        if (var4 >= this.id_7905) {
            this.id_7906 = this.id_3343;
            this.id_7909 = true;
            return this.id_7906;
        } else {
            float var6 = (float)var4 / (float)this.id_7905;
            float var7 = this.id_7907.ease(var6, 0.0F, 1.0F, 1.0F);
            this.id_7906 = this.id_4497 + (this.id_3343 - this.id_4497) * var7;
            return this.id_7906;
        }
    }

    public void id_7913() {
        int var3 = 0;
        int var1 = 789875306;
        var1 = Integer.rotateLeft(var1 * -1170345319, 3) ^ 340683530;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.reverse(Integer.reverse((var1 ^ -989195262 ^ -817501779) + -817501779));

        while (true) {
            switch (var2 - -817501779 ^ -817501779 ^ var1) {
                case -1652978652:
                    int var84 = (Integer.rotateRight(-1550162093 ^ var1, 7) + -737140152) * -1550162093;
                    this.id_2730(1.0F);

                    try {
                        var3 += 3;
                        var2 = (int)((var1 ^ 1311989278 ^ -817501779) + -817501779 ^ 3336131892212555367L ^ 3336131892212555367L);
                    } catch (IllegalStateException var13) {
                        var2 = (int)((var1 ^ 1311989278 ^ -817501779) + -817501779 ^ -3944001899118398429L ^ -3944001899118398429L);
                    }
                    break;
                case -1598013032:
                    int var82 = Integer.rotateRight(230788299 ^ var1, 4) + -1362252848;
                    if (this.id_7906 == 0.0F) {
                        var82 = (int)(-6503545530769561934L ^ var1 ^ 8856574402540791468L);
                        var2 = (var1 ^ -1068104164 ^ -817501779) + -817501779 + 573038708 - 573038708;
                        var3 += 3;
                    } else {
                        try {
                            if ((5832039007134920557L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse((var1 ^ 525086496 ^ -817501779) + -817501779));
                        } catch (NoSuchElementException var14) {
                            var2 = (int)((var1 ^ 525086496 ^ -817501779) + -817501779 ^ 5864271458091851614L ^ 5864271458091851614L);
                        }

                        var3 += 4;
                    }
                    break;
                case -1556815332:
                    int var79 = Integer.rotateRight(-1938247742 ^ var1, 4) + 117106617;
                    if (this.id_7910) {
                        try {
                            var3 += 4;
                            if ((2192734027096789495L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (var1 ^ -1652978652 ^ -817501779) + -817501779 ^ -139388667 ^ -139388667;
                        } catch (NoSuchElementException var11) {
                            var2 = (int)((var1 ^ -1652978652 ^ -817501779) + -817501779 ^ -9064840823131669303L ^ -9064840823131669303L);
                        }

                        var3 += 3;
                    } else {
                        var2 = (var1 ^ -629354210 ^ -817501779) + -817501779;
                        var79 = (Integer.rotateLeft(-1336170287 ^ var1, 9) + 1601638538) * -1336170287;
                        var79 = (int)(8280157001247681359L ^ var1 ^ -1105489560059951101L);
                        var2 = (var1 ^ 1620164624 ^ -817501779) + -817501779 + -372390904 - -372390904;
                    }
                    break;
                case -1456716301:
                    int var78 = (Integer.rotateRight(-77873870 ^ var1, 18) + 1954121801) * -77873869;
                    Cls_834.id_0022();

                    try {
                        var3++;
                        if ((2058714574132191399L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (int)((var1 ^ -1556815332 ^ -817501779) + -817501779 ^ -132378350610099120L ^ -132378350610099120L);
                    } catch (IllegalStateException var9) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -1556815332 ^ -817501779) + -817501779));
                    }

                    var3 += 2;
                    break;
                case -1068104164:
                    int var74 = (Integer.rotateLeft(107398965 ^ var1, 3) - -892354906) * 107398965;
                    var74 = (int)(-4263667463464096945L ^ var1 ^ 3413872666006267001L);
                    this.id_7910 = true;
                    var74 = (int)(-8499418576835807146L ^ var1 ^ 206294782728387014L);
                    var2 = (var1 ^ 1080148468 ^ -817501779) + -817501779 ^ 2131879040 ^ 2131879040;
                    var74 = (int)(8619288160498404466L ^ var1 ^ 4946274873086526186L);
                    var2 = (var1 ^ 525086496 ^ -817501779) + -817501779;
                    var3 -= 2;
                    break;
                case -1017370081:
                    int var69 = Integer.rotateRight(1080598318 ^ var1, 11) - -787946035;
                    var2 = (var1 ^ 732919621 ^ -817501779) + -817501779;
                    var69 = Integer.rotateLeft(-1199503963 ^ var1, 10) - 1543327286;
                    var69 = (int)(8805570366431095631L ^ var1 ^ -6178794540292810314L);
                    var69 = (int)(-4145328625851087671L ^ var1 ^ 6221451810275860768L);
                    var2 = (var1 ^ -207892800 ^ -817501779) + -817501779 ^ -662544811 ^ -662544811;
                    var69 = (int)(-4947450226545854449L ^ var1 ^ -4826080692482286721L);
                    var2 = (var1 ^ -989195262 ^ -817501779) + -817501779;
                    var3 += 3;
                    break;
                case -989195262:
                    int var66 = (Integer.rotateLeft(598003517 ^ var1, 7) - 1431484318) * 598003517;
                    var66 = (int)(-2227486312391972017L ^ var1 ^ 4571297770240503805L);
                    if (Cls_834.id_0021()) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -2002649904 ^ -817501779) + -817501779));
                        var66 = (Integer.rotateRight(462543614 ^ var1, 6) - 1527194621) * 462543615;
                        var2 = (var1 ^ -1556815332 ^ -817501779) + -817501779 ^ -1896116621 ^ -1896116621;
                        var3 -= 3;
                    } else {
                        try {
                            var3 -= 2;
                            var2 = (var1 ^ -1456716301 ^ -817501779) + -817501779;
                        } catch (UnsupportedOperationException var10) {
                            var2 = (var1 ^ -1456716301 ^ -817501779) + -817501779;
                        }

                        var3++;
                    }
                    break;
                case -848919085:
                    int var64 = Integer.rotateLeft(-85496159 ^ var1, 18) + 1717830842;
                    var64 = (int)(4059362416060066639L ^ var1 ^ 8955552007485775226L);
                    var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 ^ 1806720089 ^ 1806720089;
                    break;
                case -562718540:
                    int var63 = (Integer.rotateRight(-1538093890 ^ var1, 7) - -363025859) * -1538093889;

                    try {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -989195262 ^ -817501779) + -817501779));
                    } catch (ArithmeticException var6) {
                        var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 ^ -1933834272 ^ -1933834272;
                    }

                    var3--;
                    break;
                case -506981992:
                    int var60 = Integer.rotateLeft(1595079552 ^ var1, 14) + -2018896965;
                    var60 = (int)(2128396175142097864L ^ var1 ^ -2925617948943477054L);
                    var2 = (var1 ^ -891295398 ^ -817501779) + -817501779 + 1270703884 - 1270703884;
                    var60 = (int)(6249717244430009681L ^ var1 ^ 1441597695973458087L);
                    var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 ^ -1360805458 ^ -1360805458;
                    break;
                case -345796416:
                    int var55 = (Integer.rotateLeft(-2124354511 ^ var1, 3) + -1357235926) * -2124354511;
                    var55 = (int)(4887041165625715535L ^ var1 ^ 8748386424626686581L);
                    var2 = (var1 ^ -447021521 ^ -817501779) + -817501779;
                    var55 = (Integer.rotateRight(1241998783 ^ var1, 12) - -79498916) * 1241998783;
                    var2 = (var1 ^ 3255936 ^ -817501779) + -817501779 + -718005930 - -718005930;
                    var55 = (Integer.rotateLeft(-2056740559 ^ var1, 3) + 738796586) * -2056740559;
                    var55 = (int)(5177467266498095951L ^ var1 ^ -2060252681062505883L);
                    var2 = (int)((var1 ^ -989195262 ^ -817501779) + -817501779 ^ -5013689461149892105L ^ -5013689461149892105L);
                    var3--;
                    break;
                case -97262218:
                    int var53 = (Integer.rotateLeft(1935347956 ^ var1, 17) - -60511033) * 1935347957;
                    var2 = (var1 ^ -1841945195 ^ -817501779) + -817501779;
                    var53 = (Integer.rotateLeft(-1445246180 ^ var1, 8) - -1779714145) * -1445246179;
                    var2 = (var1 ^ -989195262 ^ -817501779) + -817501779;
                    var3 -= 3;
                    break;
                case 504938776:
                    int var51 = Integer.rotateLeft(-1260542040 ^ var1, 9) + -348853101;
                    var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 ^ -1853256704 ^ -1853256704;
                    var51 = (Integer.rotateLeft(277170960 ^ var1, 5) + 75609643) * 277170961;
                    break;
                case 508975498:
                    int var49 = (Integer.rotateLeft(773230680 ^ var1, 8) + -1726408221) * 773230681;
                    this.id_7910 = false;
                    var2 = (var1 ^ 525086496 ^ -817501779) + -817501779 + 971381338 - 971381338;
                    var49 = (Integer.rotateRight(215644063 ^ var1, 4) - -1831724164) * 215644063;
                    var3 -= 2;
                    break;
                case 525086496:
                    int var47 = Integer.rotateLeft(467582509 ^ var1, 6) - 1683400366;
                    var47 = (int)(-2779829208420652209L ^ var1 ^ -2499353644731195639L);
                    return;
                case 673776178:
                    int var43 = Integer.rotateLeft(1155560137 ^ var1, 11) + 1535870354;
                    var43 = (int)(-8767702583338538161L ^ var1 ^ 4942844739498582388L);
                    var2 = (int)((var1 ^ -275579862 ^ -817501779) + -817501779 ^ 8042907954868314163L ^ 8042907954868314163L);
                    var43 = (Integer.rotateLeft(1629291984 ^ var1, 15) + -958311573) * 1629291985;
                    var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 + 1428897013 - 1428897013;
                    var43 = (Integer.rotateRight(840864247 ^ var1, 9) - 370232356) * 840864247;
                    var3++;
                    break;
                case 881146445:
                    int var41 = (Integer.rotateLeft(-1082501192 ^ var1, 10) + 875445891) * -1082501191;
                    var2 = (var1 ^ 831092884 ^ -817501779) + -817501779 ^ 1604187342 ^ 1604187342;
                    var41 = (Integer.rotateLeft(1487275088 ^ var1, 14) + -1065868053) * 1487275089;

                    try {
                        var3 -= 4;
                        var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 + -1288558557 - -1288558557;
                    } catch (IllegalStateException var7) {
                        var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 ^ -909908699 ^ -909908699;
                    }
                    break;
                case 1050147730:
                    int var38 = (Integer.rotateRight(-2097382446 ^ var1, 3) + -521101911) * -2097382445;
                    var38 = (int)(-402538257578207850L ^ var1 ^ 3917011979181119746L);
                    var2 = (var1 ^ 1682348058 ^ -817501779) + -817501779 + 780034450 - 780034450;
                    var38 = (int)(-5034781745179074883L ^ var1 ^ 4912289500754663824L);
                    var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 + -566192902 - -566192902;
                    var3 += 4;
                    break;
                case 1311989278:
                    int var37 = Integer.rotateLeft(1998690468 ^ var1, 17) - 1903106839;
                    if (this.id_7906 == 1.0F) {
                        var2 = (var1 ^ 508975498 ^ -817501779) + -817501779;
                        var3 += 4;
                    } else {
                        try {
                            var3 += 3;
                            if ((-4059891192950800621L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (var1 ^ -1598013032 ^ -817501779) + -817501779 ^ 1947713774 ^ 1947713774;
                        } catch (NoSuchElementException var8) {
                            var2 = (var1 ^ -1598013032 ^ -817501779) + -817501779 + 293463078 - 293463078;
                        }
                    }
                    break;
                case 1362369103:
                    int var36 = (Integer.rotateRight(-324066285 ^ var1, 16) + -1382875768) * -324066285;

                    try {
                        var3 -= 4;
                        if ((-2628696666733025125L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = Integer.reverse(Integer.reverse((var1 ^ -989195262 ^ -817501779) + -817501779));
                    } catch (ArithmeticException var5) {
                        var2 = (var1 ^ -989195262 ^ -817501779) + -817501779;
                    }

                    var3 += 5;
                    break;
                case 1620164624:
                    int var35 = (Integer.rotateLeft(868087056 ^ var1, 9) + 1214139435) * 868087057;
                    this.id_2730(0.0F);

                    try {
                        if ((-4336795255124506865L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (var1 ^ 1311989278 ^ -817501779) + -817501779;
                    } catch (IllegalStateException var12) {
                        var2 = (var1 ^ 1311989278 ^ -817501779) + -817501779 + 1057664918 - 1057664918;
                    }

                    var3 += 5;
                    break;
                case 1628045216:
                    int var34 = (Integer.rotateLeft(-1261538052 ^ var1, 9) - -379729473) * -1261538051;

                    try {
                        var3++;
                        if ((-5371709060601371899L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 + -1766790208 - -1766790208;
                    } catch (UnsupportedOperationException var4) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -989195262 ^ -817501779) + -817501779));
                    }
                    break;
                case 1692933961:
                    int var32 = (Integer.rotateLeft(753629684 ^ var1, 8) - 1960928199) * 753629685;
                    var2 = (int)((var1 ^ -989195262 ^ -817501779) + -817501779 ^ -2472412957203387847L ^ -2472412957203387847L);
                    var32 = (Integer.rotateRight(-1820645217 ^ var1, 5) - -532182404) * -1820645217;
                    var3 += 2;
                    break;
                case 1962510092:
                    int var29 = (Integer.rotateLeft(-1155976424 ^ var1, 10) + -1402286301) * -1155976423;
                    this.id_7910 = true;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 525086496 ^ -817501779) + -817501779));
                    var29 = (Integer.rotateLeft(-1793222247 ^ var1, 5) + 317929666) * -1793222247;
                    var29 = (int)(6318329980406524751L ^ var1 ^ -7910428597016788337L);
                    var3 += 2;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(729432064 ^ var1, 8) + 1210801979;
                    var2 = (var1 ^ -989195262 ^ -817501779) + -817501779 + -790481793 - -790481793;
            }
        }
    }

    public void id_7914(float var1) {
        try {
            int var2 = -1088828698;
            var2 = Integer.rotateLeft(var2 * -1798966951, 9) ^ -757115638;
            var2 = System.identityHashCode(this) ^ var2;
            var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 29);
            int var3 = var2 ^ 1178922111;
            if ((var3 ^ var2) != 1178922111) {
                int var10000 = (-111335783 ^ var2) - -1841164957;
            }

            if ((662 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        this.id_7906 = var1;
        this.id_4497 = var1;
        this.id_3343 = var1;
        this.id_7909 = true;
    }

    public void id_7915() {
        int var1 = -1957874088;
        var1 = Integer.rotateLeft(var1 * -1262934449, 25) ^ -842677036;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ 1518696630;
        if ((var2 ^ var1) != 1518696630) {
            int var10000 = (-775401746 ^ var1) - 848781829;
        }

        this.id_7914(0.0F);
    }

    public Cls_195 id_7916() {
        int var1 = -1174009778;
        var1 = Integer.rotateLeft(var1 * 1802251239, 18) ^ -1695618117;
        int var2 = var1 ^ -2139653790;
        if ((var2 ^ var1) != -2139653790) {
            int var10000 = (980513068 ^ var1) + -2147345316;
        }

        return this.id_7907;
    }

    public void id_7917(Cls_195 var1) {
        int var2 = 623810547;
        var2 = Integer.rotateLeft(var2 * 1670734743, 12) ^ -505881156;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1337675767;
        if ((var3 ^ var2) != -1337675767) {
            int var10000 = (-1788205062 ^ var2) - -494278768;
        }

        this.id_7907 = var1;
    }

    public void id_7918(long var1) {
        int var3 = id_7911.id_7912(-1937584222);
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 27);
        var3 = (int)var1 ^ var3;
        int var4 = var3 ^ -1371947418;
        if ((var4 ^ var3) != -1371947418) {
            int var10000 = Integer.rotateLeft(582709700 ^ var3, 7) - 957375991;
        }

        this.id_7908 = var1;
    }

    public void id_7919(float var1) {
        int var2 = 441568304;
        var2 = Integer.rotateLeft(var2 * -174347001, 25) ^ 1073322399;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 2);
        int var3 = var2 ^ -984547418;
        if ((var3 ^ var2) != -984547418) {
            int var10000 = (-553569386 ^ var2) - -1107106700;
        }

        this.id_4497 = var1;
    }

    public float id_7920() {
        return this.id_3343;
    }

    public void id_7921(long var1) {
        int var3 = 1251423374;
        var3 = Integer.rotateLeft(var3 * -692571893, 7) ^ -1907441232;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 2);
        var3 = (int)var1 ^ var3;
        int var4 = var3 ^ 610227029;
        if ((var4 ^ var3) != 610227029) {
            int var10000 = (1858627547 ^ var3) + -1048637860;
        }

        this.id_7905 = var1;
    }

    public void id_7922(float var1) {
        int var2 = 280862101;
        var2 = Integer.rotateLeft(var2 * 2011240303, 19) ^ -1758530375;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1219915678;
        if ((var3 ^ var2) != -1219915678) {
            int var10000 = (-1477177865 ^ var2) + -1455267079;
        }

        this.id_3343 = var1;
    }

    public void id_7923(boolean var1) {
        this.id_7910 = var1;
    }

    public boolean id_6788() {
        int var1 = id_7911.id_7912(-119771842);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -631084802;
        if ((var2 ^ var1) != -631084802) {
            int var10000 = Integer.rotateLeft(582878656 ^ var1, 7) + 962613627;
        }

        return this.id_7909;
    }

    public long id_7582() {
        int var1 = 139211369;
        var1 = Integer.rotateLeft(var1 * 248011505, 21) ^ 1085990018;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 149726893;
        if ((var2 ^ var1) != 149726893) {
            int var10000 = (10523844 ^ var1) - 660330186;
        }

        return this.id_7908;
    }

    private static String[] x0pqemdwxf0u(String var0) {
        return var0.split("\u0007\u0010", -1);
    }

    private static CallSite c7669xo5zagq16(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ b44jjvodo ^ var1.hashCode()) + var5 + o0gn5ozbz1p + var8 ^ b44jjvodo, 15) + o0gn5ozbz1p
                );
            }

            String[] var9 = x0pqemdwxf0u(new String(var7));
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
}
