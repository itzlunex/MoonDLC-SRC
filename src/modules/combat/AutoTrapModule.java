package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Auto Trap", category = ModuleCategory.id_2772, desc = "Automatically places traps around targets")
public class AutoTrapModule extends Cls_672 {
    private static AutoTrapModule id_0037;
    public boolean id_4616 = false;
    private final Cls_255<Cls_024> id_4650 = new Cls_689(this);
    private static final int id_4651 = -686527327;
    private static final int id_4652 = 1187803654;
    private static final int xut2sblwd = -702481362;
    private static final int psxtqmbi = -1547584578;

    private AutoTrapModule() {
    }



    @Override
    public void nc() {
        int var1 = Cls_198.id_2288(536635165);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2141545884;
        if ((var2 ^ var1) != 2141545884) {
            int var10000 = Integer.rotateLeft(1616446081 ^ var1, 15) + -1356534566;
            var10000 = (int)(-6707077295916127409L ^ var1 ^ -6626902703216203770L);
        }

        this.id_4616 = false;
        super.nc();
    }

    private static String[] oetlmm0rwh5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_4653(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 792904133;
            var15 = Integer.rotateLeft(var15 * 1853939709, 23) ^ -237898344;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            var15 = Integer.rotateRight(var4 ^ var15, 13);
            int var16 = var15 ^ 314549845;
            if ((var16 ^ var15) != 314549845) {
                int var10000 = (1040017296 ^ var15) - 1974447004;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4651 ^ var1.hashCode() ^ var5 + id_4652 + var8 * -102822345) + id_4651) ^ id_4652);
            }

            String[] var9 = id_4654(new String(var7));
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

    private float id_0974(float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = 681220699;
        var4 = Integer.rotateLeft(var4 * 862261931, 12) ^ -1277422673;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 23);
        int var5 = Integer.rotateLeft(var4 ^ -771048821, 20) ^ -1551022470 ^ -1551022470;

        while (true) {
            var6 = Integer.rotateRight(var5, 20) ^ var4;
            if (var6 > -367654984) {
                if (var6 > 518164491) {
                    if (var6 > 599184943) {
                        if (var6 == 872811704) {
                            int var52 = Integer.rotateLeft(-750731580 ^ var4, 13) - -1724598025;
                            var5 = Integer.rotateLeft(var4 ^ -2034672017, 20);
                            var52 = Integer.rotateLeft(948377536 ^ var4, 10) + -591822981;

                            try {
                                var6 -= 3;
                                if ((-2603548765130780681L ^ var4 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -771048821, 20)));
                            } catch (IllegalArgumentException var9) {
                                var5 = Integer.rotateLeft(var4 ^ -771048821, 20) + 1934820435 - 1934820435;
                            }

                            var6--;
                            continue;
                        }

                        if (var6 == 1996437355) {
                            int var50 = Integer.rotateRight(-647113206 ^ var4, 14) + 1487571569;
                            var2 -= Float.intBitsToFloat(Integer.reverse(-2088690076) ^ 1707901377);
                            var5 = Integer.rotateLeft(var4 ^ -1697878943, 20) ^ -39519285 ^ -39519285;
                            var50 = (Integer.rotateRight(-1457751366 ^ var4, 8) + 2127592385) * -1457751365;
                            continue;
                        }

                        int var10000 = Integer.rotateLeft(-1112486207 ^ var4, 10) + -54089574;
                        var10000 = (int)(9151984028886559567L ^ var4 ^ 4361880387567834069L);
                        if (var6 == 2146592137) {
                            var10000 = (Integer.rotateRight(-458342154 ^ var4, 15) - -1250460411) * -458342153;
                            var2 = var1 % Float.intBitsToFloat(807590648 - -328279304);
                            if (!(var2 >= Float.intBitsToFloat(Integer.reverse(1177060580) ^ 1679103074))) {
                                try {
                                    var6 -= 5;
                                    if ((-6102663584279666621L ^ var4 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -1697878943, 20)));
                                } catch (NoSuchElementException var7) {
                                    var5 = (int)(Integer.rotateLeft(var4 ^ -1697878943, 20) ^ -7715592354798751158L ^ -7715592354798751158L);
                                }

                                var6 -= 4;
                            } else {
                                try {
                                    var6 += 3;
                                    if ((-2066493408384451701L ^ var4 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1996437355, 20)));
                                } catch (IllegalStateException var12) {
                                    var5 = Integer.rotateLeft(var4 ^ 1996437355, 20) + -1077974173 - -1077974173;
                                }
                            }
                            continue;
                        }
                    } else {
                        if (var6 == 518373173) {
                            int var58 = (Integer.rotateLeft(-1836682571 ^ var4, 5) - -1029340378) * -1836682571;
                            var58 = (int)(5779486699165117263L ^ var4 ^ 4927082140802813368L);
                            var5 = Integer.rotateLeft(var4 ^ -771048821, 20);
                            var6 += 5;
                            continue;
                        }

                        if (var6 == 552622055) {
                            int var56 = (Integer.rotateLeft(-1245218827 ^ var4, 9) - 126166502) * -1245218827;
                            var56 = (int)(8608025716473523023L ^ var4 ^ 5683686878201070394L);

                            try {
                                var6 += 4;
                                if ((-5807559941242945257L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = Integer.rotateLeft(var4 ^ -771048821, 20) ^ 225204906 ^ 225204906;
                            } catch (IllegalStateException var8) {
                                var5 = Integer.rotateLeft(var4 ^ -771048821, 20) + 1694850326 - 1694850326;
                            }
                            continue;
                        }

                        if (var6 == 599184943) {
                            int var54 = (Integer.rotateLeft(1791312760 ^ var4, 16) + -230634813) * 1791312761;
                            var2 += Float.intBitsToFloat(192560205 + 943309747);
                            var5 = (int)(Integer.rotateLeft(var4 ^ 1668553813, 20) ^ 7305112121572799032L ^ 7305112121572799032L);
                            var54 = Integer.rotateRight(2113063271 ^ var4, 18) - 1153696436;
                            var5 = Integer.rotateLeft(var4 ^ -216467295, 20);
                            var6 += 5;
                            continue;
                        }
                    }
                } else if (var6 > -213343090) {
                    if (var6 == -75133030) {
                        int var62 = (Integer.rotateLeft(583604952 ^ var4, 7) + 985128803) * 583604953;
                        var5 = Integer.rotateLeft(var4 ^ -6603436, 20) + 293385012 - 293385012;
                        var62 = (Integer.rotateRight(1759261975 ^ var4, 16) - -1224209148) * 1759261975;
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -771048821, 20)));
                        var62 = (Integer.rotateLeft(943235409 ^ var4, 10) + -751228918) * 943235409;
                        var62 = (int)(-393485060242347185L ^ var4 ^ -2042238282553075515L);
                        continue;
                    }

                    if (var6 == 456678247) {
                        int var61 = (Integer.rotateRight(1594249810 ^ var4, 14) + -2044618967) * 1594249811;
                        throw null;
                    }

                    if (var6 == 518164491) {
                        int var60 = Integer.rotateRight(874846447 ^ var4, 9) - 1423680556;
                        throw null;
                    }
                } else {
                    if (var6 == -216467295) {
                        int var70 = Integer.rotateRight(-631030577 ^ var4, 14) - 1986133068;
                        var3 = var2;
                        var5 = Integer.rotateLeft(var4 ^ -568057915, 20);
                        var70 = Integer.rotateRight(-812259313 ^ var4, 12) - 663009548;
                        var5 = Integer.rotateLeft(var4 ^ -1909477546, 20) ^ -839917338 ^ -839917338;
                        var6 -= 5;
                        continue;
                    }

                    if (var6 == -213343090) {
                        int var66 = (Integer.rotateRight(-1285972965 ^ var4, 9) + -1137211776) * -1285972965;
                        var5 = (int)(Integer.rotateLeft(var4 ^ 1714017727, 20) ^ -6548617929047426591L ^ -6548617929047426591L);
                        var66 = Integer.rotateRight(1370280455 ^ var4, 13) - -397734380;
                        var5 = (int)(Integer.rotateLeft(var4 ^ -771048821, 20) ^ 9041134136753622893L ^ 9041134136753622893L);
                        var66 = (Integer.rotateLeft(41930353 ^ var4, 3) + 1373085418) * 41930353;
                        var66 = (int)(-4553877767999657137L ^ var4 ^ 4460959579369909323L);
                        var6++;
                        continue;
                    }
                }
            } else if (var6 > -1276217995) {
                if (var6 > -880692713) {
                    if (var6 == -771048821) {
                        int var77 = (Integer.rotateLeft(642399577 ^ var4, 7) + -1487205118) * 642399577;
                        var77 = (int)(-1947644780463461553L ^ var4 ^ -2614195435229125600L);
                        if (id_4655()) {
                            try {
                                if ((-7668452980388770751L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = Integer.rotateLeft(var4 ^ 456678247, 20) ^ 1261581553 ^ 1261581553;
                            } catch (IllegalStateException var14) {
                                var5 = Integer.rotateLeft(var4 ^ 456678247, 20);
                            }
                        } else {
                            try {
                                var5 = Integer.rotateLeft(var4 ^ 2146592137, 20);
                            } catch (UnsupportedOperationException var13) {
                                var5 = Integer.rotateLeft(var4 ^ 2146592137, 20) + 326896076 - 326896076;
                            }
                        }
                        continue;
                    }

                    if (var6 == -754247571) {
                        int var73 = (Integer.rotateLeft(2139689105 ^ var4, 18) + 1979097290) * 2139689105;
                        var73 = (int)(-4811042130303325361L ^ var4 ^ -9211968889326872666L);
                        var5 = Integer.rotateLeft(var4 ^ 1212481189, 20) ^ 104486555 ^ 104486555;
                        var73 = (Integer.rotateLeft(1045655677 ^ var4, 10) - -1871167906) * 1045655677;
                        var73 = (int)(-224654139264275633L ^ var4 ^ 4751441755335316498L);
                        var5 = (int)(Integer.rotateLeft(var4 ^ -771048821, 20) ^ -5668845309555965261L ^ -5668845309555965261L);
                        var6 -= 2;
                        continue;
                    }

                    if (var6 == -367654984) {
                        int var72 = Integer.rotateRight(-116406877 ^ var4, 18) + 759598584;
                        var5 = Integer.rotateLeft(var4 ^ -771048821, 20) + -147704862 - -147704862;
                        var6 += 3;
                        continue;
                    }
                } else {
                    if (var6 == -1050211191) {
                        int var82 = (Integer.rotateLeft(2043959313 ^ var4, 18) + -988526262) * 2043959313;
                        var82 = (int)(-4942992871485281457L ^ var4 ^ 1236382246172678940L);
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1999075220, 20)));
                        var82 = Integer.rotateRight(-1343729598 ^ var4, 8) + 1367299897;
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 2092868149, 20)));
                        var82 = (Integer.rotateRight(863027422 ^ var4, 9) - 1057290781) * 863027423;
                        var5 = Integer.rotateLeft(var4 ^ -771048821, 20) ^ -621323053 ^ -621323053;
                        var6++;
                        continue;
                    }

                    if (var6 == -880692713) {
                        int var80 = Integer.rotateRight(-616178553 ^ var4, 14) - -1848421484;
                        var5 = Integer.rotateLeft(var4 ^ 1350479019, 20) ^ -1744988543 ^ -1744988543;
                        var80 = Integer.rotateLeft(-1520648856 ^ var4, 7) + 177770195;
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -771048821, 20)));
                        var6 -= 3;
                        continue;
                    }

                    int var79 = Integer.rotateRight(-165476209 ^ var4, 17) - -761550708;
                }
            } else if (var6 > -1697878943) {
                if (var6 == -1345553201) {
                    int var97 = Integer.rotateLeft(-1494701720 ^ var4, 7) + 982131411;
                    var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -2093934988, 20)));
                    var97 = Integer.rotateRight(-2111532469 ^ var4, 3) + -959752624;
                    var5 = Integer.rotateLeft(var4 ^ -771048821, 20);
                    continue;
                }

                if (var6 == -1335804333) {
                    int var93 = (Integer.rotateRight(601363666 ^ var4, 7) + 1535648937) * 601363667;
                    var5 = Integer.rotateLeft(var4 ^ 723941598, 20);
                    var93 = (Integer.rotateRight(-1142981610 ^ var4, 10) - -999447067) * -1142981609;
                    var5 = (int)(Integer.rotateLeft(var4 ^ -1875805838, 20) ^ 93893395085971186L ^ 93893395085971186L);
                    var93 = (Integer.rotateLeft(1895588441 ^ var4, 17) + -1293055998) * 1895588441;
                    var93 = (int)(-5598312556237886641L ^ var4 ^ 7329752542004955468L);
                    var5 = (int)(Integer.rotateLeft(var4 ^ -771048821, 20) ^ 459146609244142028L ^ 459146609244142028L);
                    var6 -= 5;
                    continue;
                }

                int var86 = Integer.rotateLeft(1949147625 ^ var4, 17) + 367278706;
                var86 = (int)(-5287490033633924273L ^ var4 ^ -2100785077708865297L);
                if (var6 == -1276217995) {
                    var86 = Integer.rotateLeft(-695394655 ^ var4, 13) + -9153350;
                    var86 = (int)(1459078989020982095L ^ var4 ^ -7185349057010104914L);
                    var5 = Integer.rotateLeft(var4 ^ -511069227, 20) ^ -441982596 ^ -441982596;
                    var86 = Integer.rotateLeft(-1666917556 ^ var4, 6) - -61592209;
                    var86 = (int)(8928320046064084740L ^ var4 ^ 8862778401177426462L);
                    var5 = (int)(Integer.rotateLeft(var4 ^ 1787395689, 20) ^ 2058109440657345436L ^ 2058109440657345436L);
                    var86 = (int)(2021985312165716257L ^ var4 ^ -1392828549913274930L);
                    var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -771048821, 20)));
                    var6 -= 4;
                    continue;
                }
            } else {
                if (var6 == -1909477546) {
                    return var3;
                }

                if (var6 == -1697878943) {
                    int var100 = Integer.rotateRight(-1418105913 ^ var4, 8) - -938365868;
                    if (!(var2 < Float.intBitsToFloat(-557681662 ^ 502690818))) {
                        try {
                            var6 += 5;
                            if ((-8735006155492481061L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = Integer.rotateLeft(var4 ^ -216467295, 20);
                        } catch (UnsupportedOperationException var11) {
                            var5 = Integer.rotateLeft(var4 ^ -216467295, 20);
                        }

                        var6 += 3;
                    } else {
                        try {
                            var6--;
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 599184943, 20)));
                        } catch (IllegalArgumentException var10) {
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 599184943, 20)));
                        }

                        var6 += 2;
                    }
                    continue;
                }
            }

            int var99 = Integer.rotateLeft(913671308 ^ var4, 9) - -1667716049;
            var5 = Integer.rotateLeft(var4 ^ -771048821, 20) + -763800765 - -763800765;
        }
    }

    private double id_4656(class_1657 var1) {
        int var16 = Cls_198.id_2288(415362759);
        var16 = System.identityHashCode(this) ^ var16;
        int var17 = var16 ^ -245301157;
        if ((var17 ^ var16) != -245301157) {
            int var10000 = (Integer.rotateLeft(-375329124 ^ var16, 16) - 1322943519) * -375329123;
        }

        class_310 var2 = id_4657();
        if (var2.field_1724 == null) {
            return Double.longBitsToDouble(-5569881549088381281L ^ -953269718568556897L);
        }

        class_243 var3 = id_4658(var2.field_1724);
        double var4 = var1.method_23317() - var3.field_1352;
        double var6 = var1.method_23318()
            + var1.method_5829().method_17940() / Double.longBitsToDouble(-496384027100665450L ^ -5108070045528053354L)
            - var3.field_1351;
        double var8 = var1.method_23321() - var3.field_1350;
        double var10 = Math.sqrt(var4 * var4 + var8 * var8);
        float var12 = (float)Math.toDegrees(Math.atan2(var8, var4)) - Float.intBitsToFloat(1803182037 - 684089301);
        float var13 = (float)(-Math.toDegrees(Math.atan2(var6, var10)));
        float var14 = Math.abs(this.id_0974(id_4659(var2.field_1724) - var12));
        float var15 = id_4660(var2.field_1724.method_36455() - var13);
        return Math.sqrt(var14 * var14 + var15 * var15);
    }

    private static class_2561 id_4661(class_1657 var0) {
        int var1 = Cls_198.id_2288(717144121);
        int var2 = var1 ^ 1470030310;
        if ((var2 ^ var1) != 1470030310) {
            int var10000 = (Integer.rotateRight(2099257823 ^ var1, 18) - 725727548) * 2099257823;
        }

        return var0.method_5477();
    }

    private static float id_4660(float var0) {
        int var1 = -1714848099;
        var1 = Integer.rotateLeft(var1 * -1323583163, 15) ^ -561012448;
        var1 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var1, 2);
        int var2 = var1 ^ 1245199745;
        if ((var2 ^ var1) != 1245199745) {
            int var10000 = (-739163364 ^ var1) + -1410685288;
        }

        return Math.abs(var0);
    }

    private static boolean id_4662(class_1657 var0) {
        int var1 = -1698220576;
        var1 = Integer.rotateLeft(var1 * -554047807, 21) ^ 1546779397;
        int var2 = var1 ^ -1042932312;
        if ((var2 ^ var1) != -1042932312) {
            int var10000 = (1527851080 ^ var1) - 2099726614;
        }

        return var0.method_5805();
    }

    private static boolean id_4663(Cls_769 var0, String var1) {
        int var2 = Cls_198.id_2288(1103848522);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1398218403;
        if ((var3 ^ var2) != -1398218403) {
            int var10000 = (Integer.rotateRight(-312244969 ^ var2, 16) - -1016414972) * -312244969;
        }

        return var0.id_0177(var1);
    }

    private static double id_4664(long var0) {
        int var2 = -691783164;
        var2 = Integer.rotateLeft(var2 * 455873769, 6) ^ 1233312347;
        int var3 = var2 ^ 260141464;
        if ((var3 ^ var2) != 260141464) {
            int var10000 = (-649770084 ^ var2) - 909370411;
        }

        return Double.longBitsToDouble(var0);
    }

    private static boolean id_4665(AutoTrapModule var0) {
        int var1 = 1863039490;
        var1 = Integer.rotateLeft(var1 * 1729373419, 7) ^ 580491813;
        int var2 = var1 ^ 726637114;
        if ((var2 ^ var1) != 726637114) {
            int var10000 = (1145315384 ^ var1) - -170392325;
        }

        return var0 != null && var0.id_0007();
    }

    private static class_243 id_4658(class_746 var0) {
        int var1 = 1255526364;
        var1 = Integer.rotateLeft(var1 * 1917987633, 8) ^ 398065613;
        int var2 = var1 ^ 5213526;
        if ((var2 ^ var1) != 5213526) {
            int var10000 = (1251623562 ^ var1) - 1681098713;
        }

        return var0.method_33571();
    }

    private static Cls_769 id_4666(Moondlc var0) {
        int var1 = Cls_198.id_2288(1671025214);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ 393531266;
        if ((var2 ^ var1) != 393531266) {
            int var10000 = (Integer.rotateLeft(1961696700 ^ var1, 17) - 756300031) * 1961696701;
        }

        return var0.getFriendManager();
    }

    private static double id_4667(AutoTrapModule var0, class_1657 var1) {
        int var2 = Cls_198.id_2288(1310123687);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -722354528;
        if ((var3 ^ var2) != -722354528) {
            int var10000 = Integer.rotateRight(-1696114681 ^ var2, 6) - -966703084;
        }

        return var0.id_4656(var1);
    }

    private static float id_4668(Cls_366 var0) {
        int var1 = 82464521;
        var1 = Integer.rotateLeft(var1 * 963533027, 23) ^ -71019618;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2113734764;
        if ((var2 ^ var1) != 2113734764) {
            int var10000 = (2031568741 ^ var1) - 1124308338;
        }

        return var0.id_0175();
    }

    private static boolean id_4655() {
        int var0 = -457299812;
        var0 = Integer.rotateLeft(var0 * -70264283, 6) ^ -1346369161;
        int var1 = var0 ^ 1435952965;
        if ((var1 ^ var0) != 1435952965) {
            int var10000 = (-1322725415 ^ var0) - -515432745;
        }

        return Cls_834.id_0025();
    }

    private static float id_4659(class_746 var0) {
        int var1 = -1316767944;
        var1 = Integer.rotateLeft(var1 * -487539873, 10) ^ -440821127;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 19);
        int var2 = var1 ^ -650241591;
        if ((var2 ^ var1) != -650241591) {
            int var10000 = (1757261553 ^ var1) + 183412521;
        }

        return var0.method_36454();
    }

    private static class_310 id_4657() {
        int var0 = 1073530290;
        var0 = Integer.rotateLeft(var0 * 116156077, 22) ^ 28599143;
        int var1 = var0 ^ 1017461105;
        if ((var1 ^ var0) != 1017461105) {
            int var10000 = (56229059 ^ var0) + -2115476293;
        }

        return class_310.method_1551();
    }

    private static String[] id_4654(String var0) {
        int var5 = Cls_198.id_2288(9715997);
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 19);
        int var6 = var5 ^ 1997051020;
        if ((var6 ^ var5) != 1997051020) {
            int var10000 = (Integer.rotateLeft(2006766993 ^ var5, 17) + -2141488182) * 2006766993;
            var10000 = (int)(-5391235724583048369L ^ var5 ^ 731979087907178381L);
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

    public boolean id_4669() {
        return this.id_0007() && this.id_4616;
    }

    private static CallSite blqe7flxtw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ xut2sblwd ^ var1.hashCode()) + var5 + psxtqmbi + var8 ^ xut2sblwd, 10) + psxtqmbi);
            }

            String[] var9 = oetlmm0rwh5(new String(var7));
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

    public static boolean id_4670() {
        int var0 = 347609979;
        var0 = Integer.rotateLeft(var0 * -1620916335, 20) ^ 681673414;
        int var1 = var0 ^ -1215354309;
        if ((var1 ^ var0) != -1215354309) {
            int var10000 = (-1556664000 ^ var0) + 1514017155;
        }

        return id_4665(id_0037) && id_0037.id_4616;
    }

    public static AutoTrapModule id_4671() {
        int var0 = Cls_198.id_2288(-1490148415);
        int var1 = var0 ^ -803387576;
        if ((var1 ^ var0) != -803387576) {
            int var10000 = Integer.rotateLeft(1999856777 ^ var0, 17) + 1939262418;
            var10000 = (int)(-5367786405737731249L ^ var0 ^ 7500889327845033682L);
        }

        return id_0037;
    }

    public class_1657 id_4672() {
        int var14 = 1734294637;
        var14 = Integer.rotateLeft(var14 * 588856653, 10) ^ 1693356044;
        var14 = Integer.rotateLeft(System.identityHashCode(this) ^ var14, 10);
        int var15 = var14 ^ -2133196280;
        if ((var15 ^ var14) != -2133196280) {
            int var10000 = (-410698139 ^ var14) + 1405100187;
        }

        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 != null && var1.field_1687 != null) {
            AuraModule var2 = AuraModule.id_4217();
            if (var2.id_0007() && var2.id_4673() instanceof class_1657 var3 && id_4662(var3) && !var3.method_7325() && !AntiBotModule.id_3137(var3)) {
                double var17 = var1.field_1724.method_5858(var3);
                double var6 = this.id_3431.id_0175() + 1.0;
                if (var17 <= var6 * var6) {
                    return var3;
                }
            }

            class_1657 var16 = null;
            double var18 = id_4664(-260512135598943074L ^ -4898516064348777314L);
            double var19 = id_4668(this.id_3431) * this.id_3431.id_0175();

            for (class_1657 var9 : var1.field_1687.method_18456()) {
                if (var9 != var1.field_1724
                    && var9.method_5805()
                    && !var9.method_7325()
                    && !AntiBotModule.id_3137(var9)
                    && !id_4663(id_4666(Moondlc.getInstance()), id_4661(var9).getString())) {
                    double var10 = var1.field_1724.method_5858(var9);
                    if (var10 <= var19) {
                        double var12 = id_4667(this, var9);
                        if (var12 < var18) {
                            var18 = var12;
                            var16 = var9;
                        }
                    }
                }
            }

            return var16;
        } else {
            return null;
        }
    }
}
