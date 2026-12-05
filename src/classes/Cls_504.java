package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.StreamSupport;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2561;
import net.minecraft.class_320;
import net.minecraft.class_638;
import us.movy.moondlc.Moondlc;

public class Cls_504 implements Cls_412 {
    private class_1297 id_8448 = null;
    private final List id_8449 = new ArrayList();
    private static final int Cls_801 = 1513881329;
    private static final int id_8450 = 1231839401;
    private static final int id_8451 = -454670497;
    private static final int Cls_461 = -1813086093;
    private static final int wv2gb589whq5n = 1680011762;
    private static final int iult1ahmb = -783771465;



    public void id_8452() {
        int var1 = 0;
        int var5 = 0;
        int var3 = -1368474617;
        var3 = Integer.rotateLeft(var3 * 1953746169, 16) ^ 1799031285;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 29);
        int var4 = (var3 ^ 1204040186 ^ -914472426) + -914472426 ^ -1460786283 ^ -1460786283;

        while (true) {
            var5 = var4 - -914472426 ^ -914472426 ^ var3;
            switch (var5 & 7) {
                case 0:
                    if (var5 == -1548072768) {
                        int var93 = Integer.rotateLeft(-175628375 ^ var3, 17) + -1076267854;
                        var93 = (int)(3979688470616795983L ^ var3 ^ -7036730269306862684L);
                        var93 = (int)(-345684941100760680L ^ var3 ^ 4589623537946745782L);
                        var4 = (var3 ^ 1514414718 ^ -914472426) + -914472426;
                        var93 = (int)(7392596090947573511L ^ var3 ^ 8107760319724085502L);
                        var4 = (var3 ^ 1204040186 ^ -914472426) + -914472426 + 1317531941 - 1317531941;
                        var5 += 3;
                        continue;
                    }

                    if (var5 == -1147463080) {
                        int var92 = (Integer.rotateRight(-1153299850 ^ var3, 10) - -1319312507) * -1153299849;
                        return;
                    }

                    int var87 = Integer.rotateLeft(-129552383 ^ var3, 18) + 352087898;
                    var87 = (int)(4248475804697422671L ^ var3 ^ -4537232476116232134L);
                    if (var5 == 128138424) {
                        var87 = (Integer.rotateRight(-1596427237 ^ var3, 7) + 2123607680) * -1596427237;
                        var4 = (var3 ^ -388845475 ^ -914472426) + -914472426 + 1740381163 - 1740381163;
                        var87 = (Integer.rotateRight(1816153790 ^ var3, 16) - 539437117) * 1816153791;

                        try {
                            var5 += 3;
                            var4 = (int)((var3 ^ 1204040186 ^ -914472426) + -914472426 ^ 397658751094789412L ^ 397658751094789412L);
                        } catch (IllegalStateException var7) {
                            var4 = (var3 ^ 1204040186 ^ -914472426) + -914472426 + 1724560804 - 1724560804;
                        }
                        continue;
                    }
                    break;
                case 1:
                    if (var5 == -366020103) {
                        int var84 = Integer.rotateLeft(1340799757 ^ var3, 12) - -1311636018;
                        var84 = (int)(-8261759851096118449L ^ var3 ^ 6273658429386569569L);
                        var4 = (int)((var3 ^ 1204040186 ^ -914472426) + -914472426 ^ -8266228171803102291L ^ -8266228171803102291L);
                        var84 = Integer.rotateRight(-526570966 ^ var3, 15) + 929413713;
                        var5 += 4;
                        continue;
                    }

                    if (var5 == 1618474665) {
                        int var82 = (Integer.rotateRight(1405124094 ^ var3, 13) - 682418429) * 1405124095;
                        var4 = (var3 ^ 1762416192 ^ -914472426) + -914472426 + -99823493 - -99823493;
                        var82 = Integer.rotateLeft(-1262739284 ^ var3, 9) - -416967665;
                        var4 = (var3 ^ 1204040186 ^ -914472426) + -914472426 + -1830371604 - -1830371604;
                        var5 += 2;
                        continue;
                    }

                    if (var5 == 217194289) {
                        int var78 = (Integer.rotateRight(916549174 ^ var3, 9) - -1578502203) * 916549175;
                        var4 = (var3 ^ -1374271689 ^ -914472426) + -914472426 ^ 1294406784 ^ 1294406784;
                        var78 = (Integer.rotateLeft(349502393 ^ var3, 5) + -1977083230) * 349502393;
                        var78 = (int)(-2997614475876177073L ^ var3 ^ 6230874232926503197L);
                        var78 = (int)(-1497333398688226803L ^ var3 ^ 3682472299572525985L);
                        var4 = (var3 ^ 1204040186 ^ -914472426) + -914472426 + -433163850 - -433163850;
                        var5 -= 2;
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == -1750932742) {
                        int var76 = Integer.rotateLeft(759131876 ^ var3, 8) - 2131496151;
                        var4 = Integer.reverse(Integer.reverse((var3 ^ 1204040186 ^ -914472426) + -914472426));
                        var76 = Integer.rotateRight(-1517102166 ^ var3, 7) + 287717585;
                        var5--;
                        continue;
                    }

                    if (var5 == 692981826) {
                        int var70 = Integer.rotateLeft(-1643332247 ^ var3, 6) + 669552370;
                        var70 = (int)(6682800149230840655L ^ var3 ^ -2605188235974339411L);
                        var4 = (var3 ^ 955378555 ^ -914472426) + -914472426 + 1125249966 - 1125249966;
                        var70 = Integer.rotateLeft(985019717 ^ var3, 10) - 544084630;
                        var70 = (int)(-575163912029934769L ^ var3 ^ -3782879538531770920L);
                        var4 = (var3 ^ -764114353 ^ -914472426) + -914472426 ^ -1361348689 ^ -1361348689;
                        var70 = (Integer.rotateLeft(-2120467619 ^ var3, 3) - -1236742274) * -2120467619;
                        var70 = (int)(4840970889687526223L ^ var3 ^ -2904677611194471540L);
                        var4 = (int)((var3 ^ 1204040186 ^ -914472426) + -914472426 ^ -7588335014049902679L ^ -7588335014049902679L);
                        var5 -= 5;
                        continue;
                    }

                    int var66 = (Integer.rotateLeft(-362042947 ^ var3, 16) - 1734815006) * -362042947;
                    var66 = (int)(2943392078468803407L ^ var3 ^ -977136970679845789L);
                    if (var5 == 1204040186) {
                        var66 = (Integer.rotateLeft(-1999433900 ^ var3, 4) - -1779664281) * -1999433899;
                        if (this.id_8449.isEmpty()) {
                            var4 = Integer.reverse(Integer.reverse((var3 ^ 593340415 ^ -914472426) + -914472426));
                            var66 = (Integer.rotateLeft(1686763920 ^ var3, 15) + 823318443) * 1686763921;
                            var4 = (int)((var3 ^ 1674695973 ^ -914472426) + -914472426 ^ -5367591884521265692L ^ -5367591884521265692L);
                        } else {
                            try {
                                var5 -= 5;
                                if ((-8813695948167537723L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = (int)((var3 ^ 327933845 ^ -914472426) + -914472426 ^ 822249174672927645L ^ 822249174672927645L);
                            } catch (UnsupportedOperationException var9) {
                                var4 = (var3 ^ 327933845 ^ -914472426) + -914472426;
                            }
                        }
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == -948240845) {
                        int var64 = (Integer.rotateLeft(-109049512 ^ var3, 18) + 987676899) * -109049511;
                        String var2 = (String)this.id_8449.get(var1);
                        id_0847.id_0848(
                            class_2561.method_30163(
                                String.format(
                                    Cls_681.id_1398(
                                        "commands.targ"
                                            .concat(
                                                id_8453(
                                                    "นㆉ砝嚚鴽\u0fe6ꋗ\ue839얁ఫㅷ秚匐",
                                                    id_8454(-2136801700) ^ -1248413374,
                                                    -2050107740 - -2021199071,
                                                    id_8455(1200658570 ^ 1818686092, 14)
                                                )
                                            )
                                    ),
                                    CrystalTapModule(var1 + 1),
                                    var2
                                )
                            )
                        );
                        var1++;
                        var4 = (int)((var3 ^ 468391750 ^ -914472426) + -914472426 ^ 5233611098396428333L ^ 5233611098396428333L);
                        var64 = Integer.rotateRight(174261163 ^ var3, 4) + 1180373232;
                        continue;
                    }

                    if (var5 == -168115469) {
                        int var62 = (Integer.rotateRight(-856812098 ^ var3, 12) - -718126787) * -856812097;
                        var4 = Integer.reverse(Integer.reverse((var3 ^ 1204040186 ^ -914472426) + -914472426));
                        var62 = Integer.rotateRight(-561663218 ^ var3, 14) - -158446099;
                        var5 -= 4;
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == 152418740) {
                        int var61 = (Integer.rotateRight(-662168937 ^ var3, 14) - 1020843908) * -662168937;

                        try {
                            if ((3949411577087940893L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = Integer.reverse(Integer.reverse((var3 ^ 1204040186 ^ -914472426) + -914472426));
                        } catch (UnsupportedOperationException var6) {
                            var4 = (var3 ^ 1204040186 ^ -914472426) + -914472426 + -831736476 - -831736476;
                        }

                        var5 -= 2;
                        continue;
                    }

                    if (var5 == -1366221580) {
                        int var59 = Integer.rotateRight(-535967570 ^ var3, 15) - 638118989;
                        var4 = (var3 ^ -1128125659 ^ -914472426) + -914472426 + 499914140 - 499914140;
                        var59 = (Integer.rotateRight(1428724055 ^ var3, 13) - 1414017220) * 1428724055;
                        var4 = (int)((var3 ^ 1204040186 ^ -914472426) + -914472426 ^ 1030122091564697334L ^ 1030122091564697334L);
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == 1339108621) {
                        int var56 = (Integer.rotateRight(-1691553889 ^ var3, 6) - -825318532) * -1691553889;
                        var56 = (int)(-8485830793035667414L ^ var3 ^ 8558465060260985257L);
                        var4 = (var3 ^ 1578990725 ^ -914472426) + -914472426 + 1564659176 - 1564659176;
                        var56 = (int)(-8321433228473966277L ^ var3 ^ 6076017705500062937L);
                        var4 = (var3 ^ 1204040186 ^ -914472426) + -914472426 + 182771800 - 182771800;
                        continue;
                    }

                    if (var5 == 327933845) {
                        int var54 = Integer.rotateLeft(-767851103 ^ var3, 13) + 2039664058;
                        var54 = (int)(1191531526099364687L ^ var3 ^ -6176542740479111997L);
                        var1 = 0;

                        try {
                            var5 += 4;
                            if ((6721921452893011395L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (int)((var3 ^ 468391750 ^ -914472426) + -914472426 ^ 3112957045313642810L ^ 3112957045313642810L);
                        } catch (IllegalStateException var8) {
                            var4 = (var3 ^ 468391750 ^ -914472426) + -914472426 ^ -2072200710 ^ -2072200710;
                        }

                        var5 -= 2;
                        continue;
                    }

                    if (var5 == 1674695973) {
                        int var52 = Integer.rotateLeft(-523824252 ^ var3, 15) - 1014561847;
                        id_8456(class_2561.method_30163(id_8457("commands.target.empty")));
                        var52 = (int)(5812170560782750015L ^ var3 ^ 709790089292090496L);
                        var4 = (int)((var3 ^ -1147463080 ^ -914472426) + -914472426 ^ 7971115852390920746L ^ 7971115852390920746L);
                        var5 += 2;
                        continue;
                    }

                    if (var5 == -2036300931) {
                        int var51 = (Integer.rotateRight(-670488934 ^ var3, 14) + 762924001) * -670488933;
                        return;
                    }
                    break;
                case 6:
                    if (var5 == 468391750) {
                        int var50 = (Integer.rotateLeft(-674136304 ^ var3, 13) + 649855531) * -674136303;
                        if (var1 >= this.id_8449.size()) {
                            var4 = (var3 ^ -1147463080 ^ -914472426) + -914472426;
                            var5 -= 4;
                        } else {
                            try {
                                var5 += 3;
                                var4 = (var3 ^ -948240845 ^ -914472426) + -914472426 + 1047065564 - 1047065564;
                            } catch (ArithmeticException var10) {
                                var4 = (var3 ^ -948240845 ^ -914472426) + -914472426 ^ -1729302704 ^ -1729302704;
                            }
                        }
                        continue;
                    }

                    if (var5 == 1548756566) {
                        int var46 = (Integer.rotateLeft(-105589611 ^ var3, 18) - 1094933830) * -105589611;
                        var46 = (int)(4253221760739371855L ^ var3 ^ 585612100017707997L);
                        var46 = (int)(-8141962437651512002L ^ var3 ^ 2155780397141242834L);
                        var4 = (var3 ^ -723445567 ^ -914472426) + -914472426;
                        var46 = (int)(-2933676602480190946L ^ var3 ^ 299614881934082883L);
                        var4 = (var3 ^ 1204040186 ^ -914472426) + -914472426;
                        var5 += 3;
                        continue;
                    }

                    int var10000 = Integer.rotateRight(-664014581 ^ var3, 14) + 963628944;
                    if (var5 == 948579030) {
                        var10000 = Integer.rotateRight(1343974027 ^ var3, 13) + -1213233648;
                        var4 = (var3 ^ 1479296442 ^ -914472426) + -914472426 ^ 1868913230 ^ 1868913230;
                        var10000 = (Integer.rotateLeft(1820370588 ^ var3, 16) - 670157855) * 1820370589;
                        var10000 = (int)(-175731659916001153L ^ var3 ^ -6590515137678387506L);
                        var4 = (var3 ^ -2148235 ^ -914472426) + -914472426 ^ 16674507 ^ 16674507;
                        var10000 = (int)(7985835631696713246L ^ var3 ^ 4257229114196062327L);
                        var4 = Integer.reverse(Integer.reverse((var3 ^ 1204040186 ^ -914472426) + -914472426));
                        var5 -= 3;
                        continue;
                    }
                case 7:
            }

            int var89 = Integer.rotateRight(-767483186 ^ var3, 13) - 2051069485;
            var4 = (var3 ^ 1204040186 ^ -914472426) + -914472426 ^ -1695350558 ^ -1695350558;
        }
    }

    private Boolean id_8458(class_1297 var1) {
        int var2 = 803228795;
        var2 = Integer.rotateLeft(var2 * 486272269, 19) ^ 1338178833;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -2086143398;
        if ((var3 ^ var2) != -2086143398) {
            int var10000 = (-1404586463 ^ var2) - -1982263997;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_8449.contains(var1.method_5477().getString());
        }
    }

    public class_1297 id_8459(Cls_339 var1) {
        class_1297 var3 = null;
        int var6 = 0;
        int var4 = 858669716;
        var4 = Integer.rotateLeft(var4 * -195200061, 28) ^ 389723670;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 2);
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = 1775806401 + var4 ^ -1653903523 ^ -1653903523;

        while (true) {
            switch (var5 - var4) {
                case -2099347666:
                    int var62 = (Integer.rotateLeft(463461109 ^ var4, 6) - 1555636966) * 463461109;
                    var62 = (int)(-2797451390516663473L ^ var4 ^ 1504346424001175435L);
                    var5 = Integer.reverse(Integer.reverse(-168034572 + var4));
                    var62 = Integer.rotateLeft(1314859621 ^ var4, 12) - -2115780234;
                    var62 = (int)(-8291825824758961329L ^ var4 ^ -738446190429293558L);
                    var5 = -819003199 + var4 + 1544972070 - 1544972070;
                    var62 = (Integer.rotateRight(-376462797 ^ var4, 16) + 1287799656) * -376462797;
                    var5 = Integer.reverse(Integer.reverse(1775806401 + var4));
                    var6 -= 4;
                    break;
                case -2014265573:
                    return var3;
                case -1417770709:
                    int var60 = Integer.rotateLeft(582748709 ^ var4, 7) - 958585270;
                    var60 = (int)(-2301721935885309105L ^ var4 ^ -5386161005875663412L);

                    try {
                        var6 -= 4;
                        var5 = (int)(1775806401 + var4 ^ -7512109457568634390L ^ -7512109457568634390L);
                    } catch (ArithmeticException var11) {
                        var5 = 1775806401 + var4;
                    }

                    var6 += 3;
                    break;
                case -1327480301:
                    int var57 = (Integer.rotateRight(441652339 ^ var4, 6) + 879565096) * 441652339;
                    var5 = Integer.reverse(Integer.reverse(1061472310 + var4));
                    var57 = (Integer.rotateLeft(127075573 ^ var4, 3) - -282380058) * 127075573;
                    var57 = (int)(-4241921597367850161L ^ var4 ^ -6277873732095039598L);

                    try {
                        var6--;
                        var5 = 1775806401 + var4 ^ 383196419 ^ 383196419;
                    } catch (IllegalStateException var8) {
                        var5 = Integer.reverse(Integer.reverse(1775806401 + var4));
                    }
                    break;
                case -1238828461:
                    int var54 = Integer.rotateRight(-2054094270 ^ var4, 3) + 820831545;
                    var5 = (int)(513509227 + var4 ^ 4377683926863863243L ^ 4377683926863863243L);
                    var54 = Integer.rotateLeft(58899268 ^ var4, 3) - 1899121783;
                    var5 = 1775806401 + var4;
                    var54 = (Integer.rotateRight(-458933293 ^ var4, 15) + -1268785720) * -458933293;
                    var6--;
                    break;
                case -975670606:
                    int var52 = (Integer.rotateRight(-1468185926 ^ var4, 8) + 1804121025) * -1468185925;
                    var5 = 1151366223 + var4;
                    var52 = (Integer.rotateRight(-1198548333 ^ var4, 10) + 1572951816) * -1198548333;
                    var5 = 1775806401 + var4;
                    var6 -= 2;
                    break;
                case -720508681:
                    int var50 = Integer.rotateRight(671345167 ^ var4, 8) - -589891828;
                    var5 = -211998185 + var4 + -98748950 - -98748950;
                    var50 = (Integer.rotateLeft(1998078972 ^ var4, 17) - 1884150463) * 1998078973;
                    var5 = Integer.reverse(Integer.reverse(1775806401 + var4));
                    var6 += 4;
                    break;
                case -542071573:
                    int var47 = Integer.rotateLeft(594873733 ^ var4, 7) - 1334461014;
                    var47 = (int)(-2177591883472770225L ^ var4 ^ -5043887434195505570L);
                    var5 = Integer.reverse(Integer.reverse(-427627743 + var4));
                    var47 = Integer.rotateRight(1485070543 ^ var4, 14) - -1134208948;

                    try {
                        var6 -= 3;
                        if ((187211612529682867L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = (int)(1775806401 + var4 ^ 3174184733125850807L ^ 3174184733125850807L);
                    } catch (ArithmeticException var7) {
                        var5 = Integer.reverse(Integer.reverse(1775806401 + var4));
                    }

                    var6++;
                    break;
                case -432681275:
                    int var43 = (Integer.rotateLeft(690163985 ^ var4, 8) + -6508470) * 690163985;
                    var43 = (int)(-1472185406805710001L ^ var4 ^ -8995796107213112590L);
                    var5 = Integer.reverse(Integer.reverse(-680513941 + var4));
                    var43 = (Integer.rotateRight(1238696223 ^ var4, 12) - -181878276) * 1238696223;
                    var5 = 1775806401 + var4 + -1430783709 - -1430783709;
                    var43 = Integer.rotateLeft(198903244 ^ var4, 4) - 1944277743;
                    var6 += 5;
                    break;
                case -256462314:
                    int var41 = Integer.rotateLeft(-1289123991 ^ var4, 9) + -1234893582;
                    var41 = (int)(8186182189098265423L ^ var4 ^ -5775722373643153689L);

                    try {
                        if ((7294065899471382867L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = (int)(1775806401 + var4 ^ -1830395549514718797L ^ -1830395549514718797L);
                    } catch (ArithmeticException var10) {
                        var5 = 1775806401 + var4 + 1152712425 - 1152712425;
                    }

                    var6 += 3;
                    break;
                case 748836509:
                    int var37 = Integer.rotateLeft(-43459859 ^ var4, 18) - -1274011154;
                    var37 = (int)(4601118406682667855L ^ var4 ^ 1499842824373916261L);
                    var5 = Integer.reverse(Integer.reverse(458537155 + var4));
                    var37 = Integer.rotateRight(-258201561 ^ var4, 17) - 658930676;
                    var5 = -1426879747 + var4 ^ 1661945557 ^ 1661945557;
                    var37 = (Integer.rotateRight(1144309695 ^ var4, 11) - 1187106652) * 1144309695;
                    var5 = Integer.reverse(Integer.reverse(1775806401 + var4));
                    break;
                case 1263430764:
                    int var36 = Integer.rotateLeft(-1169495992 ^ var4, 10) + -1821392909;

                    try {
                        var6 -= 4;
                        if ((-176430749507946783L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = Integer.reverse(Integer.reverse(1775806401 + var4));
                    } catch (NoSuchElementException var9) {
                        var5 = (int)(1775806401 + var4 ^ 8828154659597341168L ^ 8828154659597341168L);
                    }

                    var6 -= 2;
                    break;
                case 1436473731:
                    int var34 = (Integer.rotateRight(1383470039 ^ var4, 13) - 11142724) * 1383470039;
                    Comparator var2 = Comparator.comparing(this::id_8458).thenComparing(var1.id_5013());
                    var3 = StreamSupport.<class_1297>stream(id_8460(mc.field_1687).spliterator(), false).filter(var1::id_4588).min((Comparator<class_1297>)var2).orElse(null);
                    var5 = (int)(-2113779396 + var4 ^ -2993304608379711585L ^ -2993304608379711585L);
                    var34 = Integer.rotateLeft(-126203668 ^ var4, 18) - 455898063;
                    var5 = -2014265573 + var4 ^ 1599179699 ^ 1599179699;
                    var6 -= 5;
                    break;
                case 1538678452:
                    int var33 = Integer.rotateLeft(-2116421084 ^ var4, 3) - -1111299689;
                    var3 = null;
                    var5 = -2014265573 + var4 ^ -317184385 ^ -317184385;
                    var6 -= 5;
                    break;
                case 1775806401:
                    int var29 = (Integer.rotateLeft(-1088349379 ^ var4, 10) - 694152094) * -1088349379;
                    var29 = (int)(9048775088590351183L ^ var4 ^ -7534378028131330314L);
                    if (mc.field_1687 != null) {
                        var5 = 768745053 + var4 ^ -1724152665 ^ -1724152665;
                        var29 = (Integer.rotateLeft(1338680537 ^ var4, 12) + -1377331838) * 1338680537;
                        var29 = (int)(-8252834342119347377L ^ var4 ^ -1677446712736041183L);
                        var5 = (int)(1436473731 + var4 ^ -6561957883961230250L ^ -6561957883961230250L);
                        var6 -= 3;
                    } else {
                        try {
                            var6 -= 4;
                            var5 = 1538678452 + var4;
                        } catch (NoSuchElementException var12) {
                            var5 = 1538678452 + var4 + -217052237 - -217052237;
                        }

                        var6 -= 2;
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-249328007 ^ var4, 17) + 934010850) * -249328007;
                    var10000 = (int)(3715786644655500111L ^ var4 ^ -4757908857857389837L);
                    var5 = 1775806401 + var4 + -1825733151 - -1825733151;
            }
        }
    }

    private static String id_8461(String var0, int var1, int var2, int var3) {
        int var4 = 1757279420;
        var4 = Integer.rotateLeft(var4 * 876730585, 25) ^ -283286608;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 27);
        var4 = Integer.rotateLeft(var1 ^ var4, 23);
        int var5 = var4 ^ 379373411;
        if ((var5 ^ var4) != 379373411) {
            int var10000 = (2116105183 ^ var4) - 401770929;
        }

        return id_8453(var0, var1, var2, var3);
    }

    public class_1297 id_5621() {
        int var1 = -1292339137;
        var1 = Integer.rotateLeft(var1 * -2104665863, 12) ^ -1515306871;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -1490362447;
        if ((var2 ^ var1) != -1490362447) {
            int var10000 = (366126990 ^ var1) + 650473375;
        }

        return this.id_8448;
    }

    private static String id_8462(String var0, int var1, int var2, int var3) {
        int var4 = 2119966175;
        var4 = Integer.rotateLeft(var4 * -148493251, 11) ^ 434047307;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 18);
        var4 = Integer.rotateRight(var1 ^ var4, 16);
        int var5 = var4 ^ -1060703353;
        if ((var5 ^ var4) != -1060703353) {
            int var10000 = (-1097142696 ^ var4) + 849895669;
        }

        return id_8453(var0, var1, var2, var3);
    }

    public class_1309 Cls_115() {
        int var3 = -555539240;
        var3 = Integer.rotateLeft(var3 * 650573775, 10) ^ 1270697406;
        int var4 = var3 ^ -1305310024;
        if ((var4 ^ var3) != -1305310024) {
            int var10000 = (1825679456 ^ var3) + -423205145;
        }

        return id_5408(id_7626().getTargetManager()) instanceof class_1309 var1 ? var1 : null;
    }

    private static class_2561 id_8463(String var0) {
        int var1 = id_7159.id_1191(-182406756);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ 1873593611;
        if ((var2 ^ var1) != 1873593611) {
            int var10000 = (Integer.rotateRight(-1702071145 ^ var1, 6) - -1151353468) * -1702071145;
        }

        return class_2561.method_30163(var0);
    }

    private static class_2561 id_8464(String var0) {
        int var1 = 1188448263;
        var1 = Integer.rotateLeft(var1 * -96328581, 28) ^ -259719909;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 882996446;
        if ((var2 ^ var1) != 882996446) {
            int var10000 = (1920416985 ^ var1) - -1851324527;
        }

        return class_2561.method_30163(var0);
    }

    private static class_2561 id_8465(String var0) {
        int var1 = id_7159.id_1191(133769253);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 4);
        int var2 = var1 ^ -453475208;
        if ((var2 ^ var1) != -453475208) {
            int var10000 = (Integer.rotateLeft(-486429603 ^ var1, 15) - -2121171330) * -486429603;
            var10000 = (int)(2428287236091210575L ^ var1 ^ -454719413904871753L);
        }

        return class_2561.method_30163(var0);
    }

    private static String id_8466(class_320 var0) {
        int var1 = -205133570;
        var1 = Integer.rotateLeft(var1 * 1207954617, 8) ^ 976683297;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 633647172;
        if ((var2 ^ var1) != 633647172) {
            int var10000 = (-704554822 ^ var1) - -233672049;
        }

        return var0.method_1676();
    }

    private static class_2561 id_8467(String var0) {
        int var1 = 856896362;
        var1 = Integer.rotateLeft(var1 * 57373349, 8) ^ -414296757;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1719616122;
        if ((var2 ^ var1) != 1719616122) {
            int var10000 = (1433170192 ^ var1) + -12177101;
        }

        return class_2561.method_30163(var0);
    }

    private static String id_8468(String var0, Object[] var1) {
        int var2 = id_7159.id_1191(-442427740);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 25);
        int var3 = var2 ^ 97232415;
        if ((var3 ^ var2) != 97232415) {
            int var10000 = (Integer.rotateRight(-529878853 ^ var2, 15) + 826869216) * -529878853;
        }

        return Cls_681.id_3153(var0, var1);
    }

    private static void id_3990(class_2561 var0) {
        int var1 = id_7159.id_1191(-1315069561);
        int var2 = var1 ^ -1221531223;
        if ((var2 ^ var1) != -1221531223) {
            int var10000 = Integer.rotateRight(112019502 ^ var1, 3) - -749118259;
        }

        id_0847.id_0848(var0);
    }

    private static int id_8454(int var0) {
        int var1 = id_7159.id_1191(1296184782);
        var1 = Integer.rotateRight(var0 ^ var1, 17);
        int var2 = var1 ^ -1962237801;
        if ((var2 ^ var1) != -1962237801) {
            int var10000 = (Integer.rotateLeft(-968321703 ^ var1, 11) + 120042754) * -968321703;
            var10000 = (int)(358664421680409423L ^ var1 ^ -8378802958263278555L);
        }

        return Integer.reverse(var0);
    }

    public void id_8469() {
        int var1 = -165496180;
        var1 = Integer.rotateLeft(var1 * -2111176281, 15) ^ -1699837112;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2048476534;
        if ((var2 ^ var1) != 2048476534) {
            int var10000 = (-1942224902 ^ var1) - -1353772671;
        }

        this.id_8448 = null;
    }

    public boolean id_8470(String var1) {
        int var2 = -301132369;
        var2 = Integer.rotateLeft(var2 * 1556811767, 21) ^ -1889955541;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 9);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -80537736;
        if ((var3 ^ var2) != -80537736) {
            int var10000 = (356385495 ^ var2) - -423752074;
        }

        return this.id_8449.contains(var1);
    }

    private static String id_8471(String var0, Object[] var1) {
        int var2 = -415712670;
        var2 = Integer.rotateLeft(var2 * -162741331, 13) ^ 1599917942;
        int var3 = var2 ^ -791128823;
        if ((var3 ^ var2) != -791128823) {
            int var10000 = (937488235 ^ var2) - 1833924517;
        }

        return Cls_681.id_3153(var0, var1);
    }

    public List id_8472() {
        return this.id_8449;
    }

    private static String id_8473(String var0, String var1) {
        int var2 = 546515470;
        var2 = Integer.rotateLeft(var2 * -1476324757, 8) ^ -872693356;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 485201034;
        if ((var3 ^ var2) != 485201034) {
            int var10000 = (1014546052 ^ var2) - -1162156623;
        }

        return var0.concat(var1);
    }

    private static void id_8456(class_2561 var0) {
        int var1 = id_7159.id_1191(1408416007);
        int var2 = var1 ^ 1098057391;
        if ((var2 ^ var1) != 1098057391) {
            int var10000 = Integer.rotateLeft(310493096 ^ var1, 5) + 1108595859;
        }

        id_0847.id_0848(var0);
    }

    private static int id_5740(int var0, int var1) {
        int var2 = id_7159.id_1191(-884703558);
        var2 = Integer.rotateLeft(var1 ^ var2, 18);
        int var3 = var2 ^ -1277516053;
        if ((var3 ^ var2) != -1277516053) {
            int var10000 = (Integer.rotateLeft(2023675985 ^ var2, 18) + -1617309430) * 2023675985;
            var10000 = (int)(-5031516476782875825L ^ var2 ^ 1272411043191642505L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_8453(String var0, int var1, int var2, int var3) {
        int var6 = -1507410430;
        var6 = Integer.rotateLeft(var6 * 1707948839, 23) ^ 2010037743;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 18);
        var6 = Integer.rotateRight(var2 ^ var6, 17);
        int var7 = var6 ^ 359208479;
        if ((var7 ^ var6) != 359208479) {
            int var10000 = (-1286625251 ^ var6) - 583210589;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1707662070) + Cls_801 ^ Integer.reverse(var2 + var5 * -1963378447), 26) - id_8450);
        }

        return new String(var4);
    }

    private static Cls_769 id_8474(Moondlc var0) {
        int var1 = 1347394312;
        var1 = Integer.rotateLeft(var1 * -1882706565, 8) ^ -1672813817;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -46767490;
        if ((var2 ^ var1) != -46767490) {
            int var10000 = (-1384515210 ^ var1) - 1194034212;
        }

        return var0.getFriendManager();
    }

    private static String id_2510(String var0) {
        int var1 = 819503881;
        var1 = Integer.rotateLeft(var1 * -1039095057, 23) ^ 1971564776;
        int var2 = var1 ^ 348502290;
        if ((var2 ^ var1) != 348502290) {
            int var10000 = (605887003 ^ var1) + 842005846;
        }

        return Cls_681.id_1398(var0);
    }

    private static String id_8457(String var0) {
        int var1 = 869315860;
        var1 = Integer.rotateLeft(var1 * -35588203, 20) ^ -312982908;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ -34242585;
        if ((var2 ^ var1) != -34242585) {
            int var10000 = (-836384013 ^ var1) - -2058738485;
        }

        return Cls_681.id_1398(var0);
    }

    private static class_1297 id_5408(Cls_504 var0) {
        int var1 = 1827605317;
        var1 = Integer.rotateLeft(var1 * 1820152907, 28) ^ 1503810235;
        int var2 = var1 ^ -1881998872;
        if ((var2 ^ var1) != -1881998872) {
            int var10000 = (-482479443 ^ var1) + 439586209;
        }

        return var0.id_5621();
    }

    private static Integer CrystalTapModule(int var0) {
        int var1 = 1543845633;
        var1 = Integer.rotateLeft(var1 * -633938853, 20) ^ 416084296;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 97837079;
        if ((var2 ^ var1) != 97837079) {
            int var10000 = (1506924310 ^ var1) + -856627451;
        }

        return var0;
    }

    private static String[] id_8475(String var0) {
        int var1 = 293092257;
        var1 = Integer.rotateLeft(var1 * -1251888103, 26) ^ -1642089839;
        int var2 = var1 ^ -734540062;
        if ((var2 ^ var1) != -734540062) {
            int var10000 = (-984615613 ^ var1) + 1401766723;
        }

        return var0.split("\u0006\u0016", -1);
    }

    private static Moondlc id_7626() {
        int var0 = -1517706488;
        var0 = Integer.rotateLeft(var0 * -1770249747, 14) ^ -995699511;
        int var1 = var0 ^ -275739026;
        if ((var1 ^ var0) != -275739026) {
            int var10000 = (1243164006 ^ var0) - -342303333;
        }

        return Moondlc.getInstance();
    }

    private static String[] i8uaelq6yd(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_8455(int var0, int var1) {
        int var2 = 1040079789;
        var2 = Integer.rotateLeft(var2 * -973855207, 22) ^ 169675809;
        var2 = Integer.rotateRight(var1 ^ var2, 20);
        int var3 = var2 ^ -560929532;
        if ((var3 ^ var2) != -560929532) {
            int var10000 = (-479281495 ^ var2) + 1193681878;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static Iterable<class_1297> id_8460(class_638 var0) {
        int var1 = -760022575;
        var1 = Integer.rotateLeft(var1 * 1931166061, 25) ^ -672851192;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -167038005;
        if ((var2 ^ var1) != -167038005) {
            int var10000 = (616155674 ^ var1) + -1657517093;
        }

        return var0.method_18112();
    }

    private static void Cls_583() {
        int var0 = 702886408;
        var0 = Integer.rotateLeft(var0 * 383125905, 27) ^ -1554924041;
        int var1 = var0 ^ -1660158468;
        if ((var1 ^ var0) != -1660158468) {
            int var10000 = (-1259417612 ^ var0) - -560412729;
        }

        Cls_834.id_0022();
    }

    private static int id_8476(int var0) {
        int var1 = id_7159.id_1191(1081939568);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -787745724;
        if ((var2 ^ var1) != -787745724) {
            int var10000 = (Integer.rotateLeft(-1854479820 ^ var1, 5) - -1581055097) * -1854479819;
        }

        return Integer.reverse(var0);
    }

    public void id_7699() {
        int var1 = id_7159.id_1191(-188706908);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1696145113;
        if ((var2 ^ var1) != -1696145113) {
            int var10000 = Integer.rotateRight(1848012419 ^ var1, 16) + 1527054616;
        }

        this.id_8448 = null;
    }

    public void id_5842() {
        int var3 = 0;
        int var1 = id_7159.id_1191(2083320803);
        int var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) ^ 801008266 ^ 801008266;

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ -1985840102;
            if (var3 == 309047512) {
                int var10000 = (Integer.rotateRight(-435519914 ^ var1, 15) - -542970971) * -435519913;
                var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -371267698 ^ -1985840102)));
                var10000 = (Integer.rotateRight(-393822690 ^ var1, 16) - 749642973) * -393822689;
                var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 911013814 ^ -1985840102)));
                var3 += 5;
            } else if (var3 != -797453358) {
                if (var3 != 476632642) {
                    switch (var3) {
                        case -1682909015:
                            int var89 = Integer.rotateRight(-51703957 ^ var1, 18) + -1529578192;
                            var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102);
                            var3 -= 2;
                            break;
                        case -1584746734:
                            int var88 = Integer.rotateRight(-1862583449 ^ var1, 5) - -1832267596;
                            if (!this.id_8449.isEmpty()) {
                                try {
                                    var3 -= 5;
                                    if ((-2345126970734730867L ^ var1 | 1L) == 0L) {
                                        throw new IllegalArgumentException();
                                    }

                                    var2 = Integer.reverse(var1 ^ 110058051 ^ -1985840102);
                                } catch (IllegalArgumentException var9) {
                                    var2 = (int)(Integer.reverse(var1 ^ 110058051 ^ -1985840102) ^ -7244087764252050008L ^ -7244087764252050008L);
                                }

                                var3 += 5;
                            } else {
                                try {
                                    var3 -= 4;
                                    if ((7653745619183849567L ^ var1 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 846962921 ^ -1985840102)));
                                } catch (NoSuchElementException var8) {
                                    var2 = Integer.reverse(var1 ^ 846962921 ^ -1985840102) ^ 1979993963 ^ 1979993963;
                                }
                            }
                            break;
                        case -1317977382:
                            int var86 = Integer.rotateLeft(999408041 ^ var1, 10) + 990122674;
                            var86 = (int)(-494428851966514353L ^ var1 ^ 2474872143699533719L);
                            Cls_834.id_0022();

                            try {
                                var3 += 5;
                                var2 = Integer.reverse(var1 ^ -1584746734 ^ -1985840102);
                            } catch (UnsupportedOperationException var7) {
                                var2 = Integer.reverse(var1 ^ -1584746734 ^ -1985840102) ^ 1472158492 ^ 1472158492;
                            }
                            break;
                        case -1284334971:
                            int var83 = Integer.rotateLeft(-1184562807 ^ var1, 10) + 2006503122;
                            var83 = (int)(8923794374955166543L ^ var1 ^ -6766514291664659842L);
                            var2 = Integer.reverse(var1 ^ -1615909194 ^ -1985840102) + 1213423332 - 1213423332;
                            var83 = Integer.rotateLeft(1695897544 ^ var1, 15) + 1106460787;
                            var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) ^ -1798007062 ^ -1798007062;
                            var3++;
                            break;
                        case -696941275:
                            int var79 = (Integer.rotateLeft(-279869251 ^ var1, 16) - -12767714) * -279869251;
                            var79 = (int)(3306528883286010703L ^ var1 ^ -5732938177183091177L);
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 796950642 ^ -1985840102)));
                            var79 = (Integer.rotateLeft(-1707902659 ^ var1, 6) - -1332130402) * -1707902659;
                            var79 = (int)(6377614943001570127L ^ var1 ^ 6012449650999106770L);
                            var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) ^ 1755918423 ^ 1755918423;
                            var3--;
                            break;
                        case -248381990:
                            int var77 = Integer.rotateLeft(-516818712 ^ var1, 15) + 1231733587;
                            var2 = Integer.reverse(var1 ^ -1806166033 ^ -1985840102) ^ 1740846461 ^ 1740846461;
                            var77 = (Integer.rotateLeft(1690429628 ^ var1, 15) - 936955391) * 1690429629;

                            try {
                                var3++;
                                var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 911013814 ^ -1985840102)));
                            } catch (UnsupportedOperationException var5) {
                                var2 = (int)(Integer.reverse(var1 ^ 911013814 ^ -1985840102) ^ -5105986618769514879L ^ -5105986618769514879L);
                            }

                            var3 -= 2;
                            break;
                        case -117333117:
                            int var71 = (Integer.rotateLeft(109031057 ^ var1, 3) + -841760054) * 109031057;
                            var71 = (int)(-4265752532647351473L ^ var1 ^ -276827228623854517L);
                            var2 = (int)(Integer.reverse(var1 ^ -1614230995 ^ -1985840102) ^ -3845893898671626198L ^ -3845893898671626198L);
                            var71 = (Integer.rotateLeft(780717585 ^ var1, 8) + -1494314166) * 780717585;
                            var71 = (int)(-1424720589346247857L ^ var1 ^ 4406916383841482149L);
                            var71 = (int)(-5276344692858251850L ^ var1 ^ -5937213364583612324L);
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -201069516 ^ -1985840102)));
                            var71 = (int)(8453437089304148534L ^ var1 ^ -5400411235427858576L);
                            var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) ^ 922811308 ^ 922811308;
                            var3 -= 4;
                            break;
                        case -3425991:
                            int var68 = Integer.rotateRight(864972847 ^ var1, 9) - 1117598956;
                            var68 = (int)(-1775269808196110148L ^ var1 ^ 1042309872669844328L);
                            var2 = Integer.reverse(var1 ^ -1380228044 ^ -1985840102);
                            var68 = (int)(4001735984329253123L ^ var1 ^ -708999061232827709L);
                            var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) + -1776499689 - -1776499689;
                            var3 -= 4;
                            break;
                        case 110058051:
                            int var65 = Integer.rotateRight(-1355763133 ^ var1, 8) + 994260312;
                            this.id_8449.clear();
                            id_0847.id_0848(
                                class_2561.method_30163(
                                    id_2510(
                                        id_8453(
                                            "编첼\uf6fb롹ቄ麍厢旷⢃ȟ춏\uf53e뭪\u0ffe鰪嚒摞⦗ŕ쬐\uf5bd룷㋄",
                                            1877019810 ^ -2035913089,
                                            id_8476(1431465129) ^ 339910962,
                                            Integer.rotateLeft(1461402429 ^ -982139583, 16)
                                        )
                                    )
                                )
                            );
                            var65 = (int)(1063048343628248302L ^ var1 ^ -7720041961478180784L);
                            var2 = (int)(Integer.reverse(var1 ^ -1249930509 ^ -1985840102) ^ -1479715929779030486L ^ -1479715929779030486L);
                            var65 = (int)(-8547296826997570766L ^ var1 ^ 3518513397262106386L);
                            var2 = (int)(Integer.reverse(var1 ^ 1467739733 ^ -1985840102) ^ 3441410770642348957L ^ 3441410770642348957L);
                            var3 += 4;
                            break;
                        case 846962921:
                            int var63 = (Integer.rotateLeft(1223627285 ^ var1, 12) - -649015354) * 1223627285;
                            var63 = (int)(-8476412042988426417L ^ var1 ^ -8853932718950925974L);
                            id_3990(
                                id_8464(
                                    Cls_681.id_1398(
                                        id_8453(
                                            "跐䅙\uea95Ꙕᐶ\udef4俬禺㝩讞쉉\ue8f3ꏘᔇ\udc94匏硪㒿踀뿅\ue907",
                                            id_5740(-2004059780 ^ 482590010, 26),
                                            Integer.rotateLeft(120959564 ^ -673258093, 27),
                                            Integer.reverse(-1936811141) ^ 1487266655
                                        )
                                    )
                                )
                            );
                            var2 = (int)(Integer.reverse(var1 ^ 1467739733 ^ -1985840102) ^ 2761580091874058998L ^ 2761580091874058998L);
                            var3++;
                            break;
                        case 911013814:
                            int var60 = (Integer.rotateRight(-1404508421 ^ var1, 8) + -516843616) * -1404508421;
                            if (Cls_834.id_0021()) {
                                var2 = (int)(Integer.reverse(var1 ^ -1465108547 ^ -1985840102) ^ 5275821956861218958L ^ 5275821956861218958L);
                                var60 = Integer.rotateLeft(-708437748 ^ var1, 13) - -413489233;
                                var2 = Integer.reverse(var1 ^ -1584746734 ^ -1985840102) + -1565846997 - -1565846997;
                                var3 -= 3;
                            } else {
                                var2 = Integer.reverse(var1 ^ -1967217153 ^ -1985840102) + 395518212 - 395518212;
                                var60 = (Integer.rotateRight(-343939402 ^ var1, 16) - -1998942395) * -343939401;
                                var2 = Integer.reverse(var1 ^ -1317977382 ^ -1985840102);
                                var3++;
                            }
                            break;
                        case 1233633723:
                            int var58 = Integer.rotateLeft(2142080364 ^ var1, 18) - 2053226319;
                            var2 = (int)(Integer.reverse(var1 ^ 911013814 ^ -1985840102) ^ -3914091644567808712L ^ -3914091644567808712L);
                            var58 = Integer.rotateRight(2026206443 ^ var1, 18) + -1538865232;
                            var3 += 5;
                            break;
                        case 1346171117:
                            int var56 = Integer.rotateRight(-1043117013 ^ var1, 11) + 2096355440;
                            var2 = Integer.reverse(var1 ^ 1373416807 ^ -1985840102) ^ -22634447 ^ -22634447;
                            var56 = (Integer.rotateLeft(2097890192 ^ var1, 18) + 683330987) * 2097890193;
                            var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102);
                            var3 += 4;
                            break;
                        case 1467739733:
                            int var55 = (Integer.rotateLeft(-81090924 ^ var1, 18) - 1854393127) * -81090923;
                            return;
                        case 1534900113:
                            int var53 = Integer.rotateLeft(136245540 ^ var1, 4) - 1888919;
                            var2 = Integer.reverse(var1 ^ 1263178650 ^ -1985840102) ^ -393146822 ^ -393146822;
                            var53 = (Integer.rotateRight(1644241239 ^ var1, 15) - -494884668) * 1644241239;
                            var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) ^ -408505541 ^ -408505541;
                            var3 -= 5;
                            break;
                        case 1578381575:
                            int var52 = (Integer.rotateRight(112253079 ^ var1, 3) - -741877372) * 112253079;
                            return;
                        case 1808196004:
                            int var51 = (Integer.rotateRight(-668422377 ^ var1, 14) - 826987268) * -668422377;

                            try {
                                var3++;
                                var2 = (int)(Integer.reverse(var1 ^ 911013814 ^ -1985840102) ^ 7315628708818321793L ^ 7315628708818321793L);
                            } catch (ArithmeticException var6) {
                                var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) + -1765492580 - -1765492580;
                            }

                            var3--;
                            break;
                        case 2007739950:
                            int var48 = (Integer.rotateRight(-881574925 ^ var1, 12) + -1485774424) * -881574925;
                            var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) + 920027382 - 920027382;
                            var48 = (Integer.rotateLeft(-1922658859 ^ var1, 4) - 600361990) * -1922658859;
                            var48 = (int)(5752262104066616143L ^ var1 ^ -4998851437921750407L);
                            var3 -= 2;
                            break;
                        default:
                            int var47 = Integer.rotateRight(-628325533 ^ var1, 14) + 2069989432;
                            var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) ^ -575276225 ^ -575276225;
                    }
                } else {
                    int var90 = Integer.rotateLeft(-1425547839 ^ var1, 8) + -1169065574;
                    var90 = (int)(7617121871604280143L ^ var1 ^ 1911922190278295227L);
                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -30367787 ^ -1985840102)));
                    var90 = Integer.rotateLeft(2013635969 ^ var1, 18) + -1928549926;
                    var90 = (int)(-4992508759166882993L ^ var1 ^ -1582871120561252161L);
                    var2 = (int)(Integer.reverse(var1 ^ 658840834 ^ -1985840102) ^ -5538276656457190603L ^ -5538276656457190603L);
                    var90 = Integer.rotateLeft(-1257356632 ^ var1, 9) + -250105453;
                    var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) + 1102525692 - 1102525692;
                    var3 -= 2;
                }
            } else {
                int var95 = (Integer.rotateRight(-666789893 ^ var1, 14) + 877594272) * -666789893;

                try {
                    var3 -= 5;
                    if ((-4558322454824436425L ^ var1 | 1L) == 0L) {
                        throw new IllegalStateException();
                    }

                    var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) + 821621793 - 821621793;
                } catch (IllegalStateException var4) {
                    var2 = Integer.reverse(var1 ^ 911013814 ^ -1985840102) + -1309023449 - -1309023449;
                }

                var3 += 2;
            }
        }
    }

    public void id_7747(class_1309 var1) {
        int var2 = -177394632;
        var2 = Integer.rotateLeft(var2 * -13372215, 28) ^ 1784575124;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2043961049;
        if ((var3 ^ var2) != 2043961049) {
            int var10000 = (-1934003487 ^ var2) - 726877169;
        }

        this.id_8448 = var1;
    }

    public void id_8477(Cls_339 var1) {
        this.id_8448 = this.id_8459(var1);
    }

    private static CallSite ji82tvhk9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ wv2gb589whq5n ^ var1.hashCode() ^ var5 + iult1ahmb ^ var8 * 1226621289 ^ wv2gb589whq5n, 27)
                        ^ iult1ahmb
                );
            }

            String[] var9 = i8uaelq6yd(new String(var7));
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

    public void id_1654(String var1) {
        try {
            int var2 = -38447496;
            var2 = Integer.rotateLeft(var2 * 1883532197, 26) ^ -1716447822;
            var2 = System.identityHashCode(this) ^ var2;
            int var3 = var2 ^ -671449570;
            if ((var3 ^ var2) != -671449570) {
                int var10000 = (709830758 ^ var2) + -997460260;
            }

            if ((127 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_583();
            throw null;
        }

        if (id_8474(Moondlc.getInstance()).id_1107().contains(var1)) {
            id_0847.id_0850(class_2561.method_30163(Cls_681.id_1398("commands.target.".concat("friend_error"))));
        } else if (this.id_8449.contains(var1)) {
            id_0847.id_0850(class_2561.method_30163(Cls_681.id_3153("commands.target.already_exists", var1)));
        } else if (var1.equalsIgnoreCase(id_8466(mc.method_1548()))) {
            id_0847.id_0850(id_8465(Cls_681.id_1398("commands.target.self_error")));
        } else {
            this.id_8449.add(var1);
            id_0847.id_0848(id_8467(id_8471(id_8473("commands.", "target.added"), new Object[]{var1})));
        }
    }

    private static CallSite id_8478(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1201047993;
            var15 = Integer.rotateLeft(var15 * -377802897, 14) ^ 1997921463;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 16);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -2090388998;
            if ((var16 ^ var15) != -2090388998) {
                int var10000 = (-990791613 ^ var15) + 44381849;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8451 ^ var1.hashCode() ^ var5 + Cls_461 ^ var8 * -288749991 ^ id_8451, 8) ^ Cls_461);
            }

            String[] var9 = id_8475(new String(var7));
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

    public void id_8479(String var1) {
        int var4 = 0;
        int var2 = -1744171393;
        var2 = Integer.rotateLeft(var2 * 1670282345, 22) ^ 28613132;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1480303542 ^ -212597179 ^ -212597179;

        while (true) {
            var4 = var3 ^ var2;
            if (var4 != -1480303542) {
                if (var4 == -953766116) {
                    int var74 = (Integer.rotateLeft(414105968 ^ var2, 6) + 25627595) * 414105969;
                    return;
                }

                int var39 = (Integer.rotateRight(904387134 ^ var2, 9) - -1955525443) * 904387135;
                switch (var4) {
                    case -2068181924:
                        var39 = Integer.rotateLeft(1756579556 ^ var2, 16) - -1307364137;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 1091792883));
                        var39 = Integer.rotateLeft(-1699754559 ^ var2, 6) + -1079539302;
                        var39 = (int)(6349340984313441103L ^ var2 ^ 4217765199491964395L);
                        var39 = (int)(2466058794464006023L ^ var2 ^ -7232778590399895133L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 1178331922));
                        var39 = (int)(-3695678937596733327L ^ var2 ^ 7087748809169843389L);
                        var3 = var2 ^ -1480303542;
                        var4 += 2;
                        break;
                    case -2046200978:
                        var39 = (Integer.rotateRight(1963361690 ^ var2, 17) + 807914721) * 1963361691;

                        try {
                            var4 += 2;
                            var3 = var2 ^ -1480303542 ^ -2023367260 ^ -2023367260;
                        } catch (UnsupportedOperationException var6) {
                            var3 = (int)(var2 ^ -1480303542 ^ 8579010146397136141L ^ 8579010146397136141L);
                        }
                        break;
                    case -1606946565:
                        var39 = Integer.rotateLeft(-2014283735 ^ var2, 3) + 2054958130;
                        var39 = (int)(4990786719135886159L ^ var2 ^ 5861579063482197844L);
                        id_0847.id_0850(id_8463(id_8468("commands.ta".concat("rget.not_found"), new Object[]{var1})));
                        var3 = var2 ^ -455174564 ^ 1756852949 ^ 1756852949;
                        var39 = (Integer.rotateRight(110704314 ^ var2, 3) + -789889087) * 110704315;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -953766116));
                        break;
                    case -1557003337:
                        var39 = (Integer.rotateLeft(20601980 ^ var2, 3) - 711905855) * 20601981;
                        var3 = var2 ^ -169623892 ^ -1573849945 ^ -1573849945;
                        var39 = Integer.rotateRight(866904263 ^ var2, 9) - 1177472852;
                        var3 = (int)(var2 ^ -1480303542 ^ 574877307693125050L ^ 574877307693125050L);
                        var39 = Integer.rotateRight(-1037820757 ^ var2, 11) + -2034427920;
                        var4 += 2;
                        break;
                    case -67992584:
                        var39 = Integer.rotateLeft(130254700 ^ var2, 3) - -183827121;
                        var3 = (int)(var2 ^ -1871772752 ^ 8930039248801766607L ^ 8930039248801766607L);
                        var39 = Integer.rotateLeft(1914600576 ^ var2, 17) + -703679813;

                        try {
                            var3 = (int)(var2 ^ -1480303542 ^ 3854502979542060897L ^ 3854502979542060897L);
                        } catch (IllegalStateException var7) {
                            var3 = var2 ^ -1480303542 ^ 938985654 ^ 938985654;
                        }
                        break;
                    case 318695645:
                        var39 = (Integer.rotateLeft(14945144 ^ var2, 3) + 536543939) * 14945145;
                        this.id_8449.remove(var1);
                        id_0847.id_0848(class_2561.method_30163(Cls_681.id_3153("commands.target.removed", var1)));

                        try {
                            if ((-3274860320220875025L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 ^ -953766116));
                        } catch (IllegalArgumentException var12) {
                            var3 = (var2 ^ -953766116) + -1966565471 - -1966565471;
                        }

                        var4 -= 4;
                        break;
                    case 593327169:
                        var39 = Integer.rotateRight(456838083 ^ var2, 6) + 1350323160;
                        var3 = var2 ^ 1840759588;
                        var39 = Integer.rotateLeft(1801046824 ^ var2, 16) + 71121171;
                        var39 = (int)(-1382123970573341775L ^ var2 ^ -7614346260463192974L);
                        var3 = var2 ^ -1480303542 ^ -1862691221 ^ -1862691221;
                        break;
                    case 683585443:
                        var39 = Integer.rotateRight(839118670 ^ var2, 9) - 316119469;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 170197773));
                        var39 = (Integer.rotateRight(-484286790 ^ var2, 15) + -2054744127) * -484286789;

                        try {
                            var3 = var2 ^ -1480303542 ^ 461035377 ^ 461035377;
                        } catch (IllegalArgumentException var9) {
                            var3 = var2 ^ -1480303542 ^ -1326723543 ^ -1326723543;
                        }

                        var4 += 2;
                        break;
                    case 1032432612:
                        var39 = (Integer.rotateLeft(1819628113 ^ var2, 16) + 647141130) * 1819628113;
                        var39 = (int)(-5852431649289737393L ^ var2 ^ 407719914736513118L);
                        var3 = (var2 ^ -1480303542) + 1611821782 - 1611821782;
                        var39 = (Integer.rotateLeft(1934759633 ^ var2, 17) + -78749046) * 1934759633;
                        var39 = (int)(-5629296209793062065L ^ var2 ^ -8311248963852775920L);
                        break;
                    case 1128244522:
                        var39 = (Integer.rotateRight(1457401471 ^ var2, 13) - -1991950180) * 1457401471;
                        var3 = (var2 ^ -1654491152) + -472415009 - -472415009;
                        var39 = (Integer.rotateLeft(-767307152 ^ var2, 13) + 2056526539) * -767307151;

                        try {
                            var4 -= 2;
                            if ((2494215561694443503L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = var2 ^ -1480303542 ^ 451703977 ^ 451703977;
                        } catch (IllegalStateException var10) {
                            var3 = var2 ^ -1480303542;
                        }
                        break;
                    case 1191895012:
                        var39 = Integer.rotateRight(1998531086 ^ var2, 17) - 1898165997;
                        var3 = var2 ^ 158894520;
                        var39 = Integer.rotateRight(191461666 ^ var2, 4) + 1713588825;

                        try {
                            var4 -= 2;
                            var3 = (var2 ^ -1480303542) + -289442884 - -289442884;
                        } catch (NoSuchElementException var8) {
                            var3 = var2 ^ -1480303542 ^ -426742515 ^ -426742515;
                        }

                        var4 += 4;
                        break;
                    case 1434686427:
                        var39 = Integer.rotateLeft(-1359559352 ^ var2, 8) + 876577523;
                        var3 = var2 ^ 1093735167 ^ -208821862 ^ -208821862;
                        var39 = Integer.rotateRight(958497102 ^ var2, 10) - -278116435;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1480303542));
                        var39 = Integer.rotateLeft(-1900108920 ^ var2, 4) + 1299410099;
                        var4 -= 5;
                        break;
                    case 1836768159:
                        var39 = Integer.rotateLeft(-221825083 ^ var2, 17) - 1786601494;
                        var39 = (int)(3491866377194892111L ^ var2 ^ -3566706756417893062L);

                        try {
                            var4 -= 3;
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1480303542));
                        } catch (IllegalStateException var5) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1480303542));
                        }

                        var4 += 2;
                        break;
                    default:
                        var39 = (Integer.rotateRight(1522466102 ^ var2, 14) - 25053381) * 1522466103;
                        var3 = var2 ^ -1480303542 ^ 352737645 ^ 352737645;
                }
            } else {
                int var10000 = (Integer.rotateRight(-1511920226 ^ var2, 7) - 448357725) * -1511920225;
                if (this.id_8449.contains(var1)) {
                    try {
                        var4 -= 5;
                        var3 = (var2 ^ 318695645) + 513450446 - 513450446;
                    } catch (UnsupportedOperationException var11) {
                        var3 = (int)(var2 ^ 318695645 ^ -1669508779863486429L ^ -1669508779863486429L);
                    }

                    var4 -= 5;
                } else {
                    var3 = (int)(var2 ^ 1321282252 ^ -131923594166420507L ^ -131923594166420507L);
                    var10000 = Integer.rotateLeft(-626045464 ^ var2, 14) + 2140671571;
                    var3 = (var2 ^ -1606946565) + -608093006 - -608093006;
                    var4 += 3;
                }
            }
        }
    }
}
