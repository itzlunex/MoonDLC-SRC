package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2371;
import net.minecraft.class_243;
import net.minecraft.class_2848;
import net.minecraft.class_2848.class_2849;

@ModuleInfo(name = "ElytraMotion", category = ModuleCategory.id_2772, desc = "Freezes player when flying on elytra and close to Aura target")
public class ElytraMotionModule extends ModuleBase {
    private final Cls_366 id_8435 = new Cls_366(this, "Distance")
        .id_0154(Float.intBitsToFloat(632183005 - -404648944))
        .id_0155(Float.intBitsToFloat(-1683072731 - 1525569829))
        .id_0156(Float.intBitsToFloat(438095256 - -598736693))
        .id_0157(Float.intBitsToFloat(218278864 ^ 1296214992));
    private final Cls_214 id_4436 = new Cls_214(this, "Swap Chestplate").id_0305(true);
    private final Cls_214 id_5639 = new Cls_214(this, "Use F".concat("irework"), this::id_8436).id_0305(true);
    private final Cls_214 Cls_255 = new Cls_214(this, "Legit", this::Cls_827).id_0305(false);
    private boolean id_6793 = false;
    private final Cls_255<Cls_024> id_5525 = this::id_6399;
    private static final int id_8437 = 735873918;
    private static final int id_8438 = -1210306737;
    private static final int Cls_307 = 1338559519;
    private static final int id_8439 = 1670415073;
    private static final int ising2qeyb = 1032112162;
    private static final int vfbrbmed2 = -1101497009;



    @Override
    public void nt() {
        int var1 = -592207584;
        var1 = Integer.rotateLeft(var1 * 1254849577, 10) ^ 643380631;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ -1821478109;
        if ((var2 ^ var1) != -1821478109) {
            int var10000 = (1339937283 ^ var1) - -159489023;
        }

        this.id_6793 = false;
    }

    @Override
    public void nc() {
        try {
            int var1 = 1727271527;
            var1 = Integer.rotateLeft(var1 * -1414947897, 27) ^ 1297409136;
            int var2 = var1 ^ 1423427269;
            if ((var2 ^ var1) != 1423427269) {
                int var10000 = (841208994 ^ var1) + 1092365540;
            }

            if ((677 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_6793) {
            id_2036(this);
            this.id_6793 = false;
        }
    }

    private boolean id_8436() {
        int var1 = 550175641;
        var1 = Integer.rotateLeft(var1 * -1202918339, 7) ^ 2000266408;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ -268455650;
        if ((var2 ^ var1) != -268455650) {
            int var10000 = (-818630009 ^ var1) + 844012154;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_4436.id_0179();
        }
    }

    private static CallSite id_8440(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1938428271;
            var15 = Integer.rotateLeft(var15 * -618773659, 7) ^ 1940203565;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 12);
            int var16 = var15 ^ -1213310376;
            if ((var16 ^ var15) != -1213310376) {
                int var10000 = (-1004254409 ^ var15) + -185048161;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_307 ^ var1.hashCode()) + var5 + id_8439 + var8 ^ Cls_307, 25) + id_8439);
            }

            String[] var9 = id_8441(new String(var7));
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

    private static CallSite mpqse8g1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ising2qeyb ^ var1.hashCode()) + var5 + vfbrbmed2 + var8 ^ ising2qeyb, 21) + vfbrbmed2
                );
            }

            String[] var9 = pgnrxaoirl(new String(var7));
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

    private void id_8442() {
        int var1 = 0;
        int var4 = 0;
        int var2 = 361210866;
        var2 = Integer.rotateLeft(var2 * 2116626751, 4) ^ -867507804;
        int var3 = -1123996818 + var2 + 1908044967 - 1908044967;

        while (true) {
            var4 = var3 - var2;
            if (var4 > 471535135) {
                if (var4 > 1256134912) {
                    if (var4 > 1432697704) {
                        if (var4 == 1571712391) {
                            int var48 = Integer.rotateRight(-2033791550 ^ var2, 3) + 1450215865;
                            if (mc.field_1761 != null) {
                                try {
                                    var3 = (int)(-1973637115 + var2 ^ -3836705058429900509L ^ -3836705058429900509L);
                                } catch (UnsupportedOperationException var11) {
                                    var3 = Integer.reverse(Integer.reverse(-1973637115 + var2));
                                }
                            } else {
                                var48 = (int)(5800521645449523992L ^ var2 ^ -3307694620005692114L);
                                var3 = 1989260854 + var2;
                                var4 -= 5;
                            }
                            continue;
                        }

                        if (var4 == 1989260854) {
                            int var47 = Integer.rotateLeft(-1601266936 ^ var2, 7) + 1973577011;
                            return;
                        }

                        if (var4 == 2112894753) {
                            int var10000 = Integer.rotateRight(1796633067 ^ var2, 16) + -65705296;

                            try {
                                var4 += 5;
                                if ((4562091847047837569L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = -1123996818 + var2 ^ -1071314556 ^ -1071314556;
                            } catch (NoSuchElementException var5) {
                                var3 = -1123996818 + var2 ^ -520604139 ^ -520604139;
                            }

                            var4 += 2;
                            continue;
                        }
                    } else {
                        if (var4 == 1326530011) {
                            int var56 = Integer.rotateRight(-1165754873 ^ var2, 10) - -1705418220;
                            return;
                        }

                        if (var4 == 1379958932) {
                            int var51 = Integer.rotateRight(-282342678 ^ var2, 16) + -89443951;
                            var3 = Integer.reverse(Integer.reverse(-1861432924 + var2));
                            var51 = (Integer.rotateLeft(-1804415079 ^ var2, 5) + -29048126) * -1804415079;
                            var51 = (int)(6251103640461044559L ^ var2 ^ 4483477577506816081L);
                            var3 = -1123996818 + var2 + 864366984 - 864366984;
                            var51 = Integer.rotateLeft(-680838483 ^ var2, 13) - 442087982;
                            var51 = (int)(1574452891607165775L ^ var2 ^ -3147871991072455070L);
                            var4 += 5;
                            continue;
                        }

                        if (var4 == 1432697704) {
                            int var50 = (Integer.rotateLeft(481784308 ^ var2, 6) - 2123656135) * 481784309;

                            try {
                                var4 += 2;
                                var3 = -1123996818 + var2 ^ -516385472 ^ -516385472;
                            } catch (NoSuchElementException var10) {
                                var3 = -1123996818 + var2 ^ -663886723 ^ -663886723;
                            }

                            var4 -= 4;
                            continue;
                        }
                    }
                } else if (var4 > 573565678) {
                    if (var4 == 840787242) {
                        int var65 = (Integer.rotateLeft(-291194631 ^ var2, 16) + -363854494) * -291194631;
                        var65 = (int)(3176751618894129999L ^ var2 ^ -3388814571136748035L);
                        var3 = Integer.reverse(Integer.reverse(-384614137 + var2));
                        var65 = (Integer.rotateLeft(-1226022088 ^ var2, 9) + 721265411) * -1226022087;
                        var3 = 816312141 + var2 ^ -246754269 ^ -246754269;
                        var65 = (Integer.rotateRight(1281821939 ^ var2, 12) + 1155018920) * 1281821939;
                        var3 = -1123996818 + var2;
                        continue;
                    }

                    if (var4 == 1185068054) {
                        int var61 = (Integer.rotateLeft(1973518649 ^ var2, 17) + 1122780450) * 1973518649;
                        var61 = (int)(-5254804645316596913L ^ var2 ^ -6667435099862547465L);
                        var3 = (int)(1849385751 + var2 ^ -2097858723980387342L ^ -2097858723980387342L);
                        var61 = Integer.rotateLeft(-6067351 ^ var2, 18) + -114843406;
                        var61 = (int)(4400515276153875279L ^ var2 ^ 8635796433942468594L);
                        var3 = -1123996818 + var2 + 1407449773 - 1407449773;
                        continue;
                    }

                    int var57 = (Integer.rotateLeft(120980052 ^ var2, 3) - -471341209) * 120980053;
                    if (var4 == 1256134912) {
                        var57 = (Integer.rotateLeft(1558939549 ^ var2, 14) - 1155730238) * 1558939549;
                        var57 = (int)(-7036547174949917873L ^ var2 ^ -5895067763768520349L);
                        var3 = -1267875445 + var2 + -1318344887 - -1318344887;
                        var57 = (Integer.rotateRight(-1951868450 ^ var2, 4) - -305135331) * -1951868449;

                        try {
                            var4 += 4;
                            if ((-4453799414566129971L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = -1123996818 + var2;
                        } catch (IllegalStateException var6) {
                            var3 = -1123996818 + var2;
                        }

                        var4 -= 4;
                        continue;
                    }
                } else {
                    if (var4 == 498175879) {
                        int var71 = (Integer.rotateRight(383788158 ^ var2, 5) - -914224515) * 383788159;
                        mc.field_1761
                            .method_2906(
                                mc.field_1724.field_7512.field_7763, var1, Integer.reverse(-1745422357) ^ -672174097, class_1713.field_7791, mc.field_1724
                            );

                        try {
                            var4 += 5;
                            if ((-4341167286241946299L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)(573565678 + var2 ^ 7972308974802000486L ^ 7972308974802000486L);
                        } catch (IllegalStateException var12) {
                            var3 = 573565678 + var2 + -1328154215 - -1328154215;
                        }

                        var4++;
                        continue;
                    }

                    if (var4 == 573565678) {
                        int var70 = Integer.rotateRight(-2077950046 ^ var2, 3) + 81302489;
                        return;
                    }

                    int var69 = Integer.rotateLeft(308200324 ^ var2, 5) - 1037519927;
                }
            } else if (var4 > -1123996818) {
                if (var4 > -367484159) {
                    if (var4 == 303825159) {
                        int var77 = (Integer.rotateLeft(-1096726536 ^ var2, 10) + 434460227) * -1096726535;
                        var3 = -615506171 + var2 + -717409680 - -717409680;
                        var77 = (Integer.rotateRight(15425875 ^ var2, 3) + 551446600) * 15425875;
                        var77 = (int)(-8830027493368858121L ^ var2 ^ 2089306366207895355L);
                        var3 = 1527590001 + var2;
                        var77 = (int)(-4799556221754617123L ^ var2 ^ -1772297113278032104L);
                        var3 = -1123996818 + var2 ^ 1913399650 ^ 1913399650;
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 357999374) {
                        int var73 = (Integer.rotateLeft(997409885 ^ var2, 10) - 928179838) * 997409885;
                        var73 = (int)(-449820789054313649L ^ var2 ^ 3004045099915566674L);
                        var3 = -1262899347 + var2 ^ -888073849 ^ -888073849;
                        var73 = Integer.rotateLeft(1022905897 ^ var2, 10) + 1718556210;
                        var73 = (int)(-123039662627034289L ^ var2 ^ 4420427182723584324L);

                        try {
                            var4 += 4;
                            if ((-1409562436267630819L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = -1123996818 + var2 + -1207394605 - -1207394605;
                        } catch (IllegalArgumentException var9) {
                            var3 = -1123996818 + var2;
                        }
                        continue;
                    }

                    if (var4 == 471535135) {
                        int var72 = Integer.rotateRight(1985968430 ^ var2, 17) - 1508723661;

                        try {
                            var4 += 2;
                            if ((6861832718412636413L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse(-1123996818 + var2));
                        } catch (UnsupportedOperationException var8) {
                            var3 = -1123996818 + var2 ^ 1636738800 ^ 1636738800;
                        }

                        var4 -= 4;
                        continue;
                    }
                } else {
                    if (var4 == -395816979) {
                        int var84 = Integer.rotateRight(-1367159345 ^ var2, 8) - 640977740;
                        var3 = (int)(1255873666 + var2 ^ -5558678560805696728L ^ -5558678560805696728L);
                        var84 = (Integer.rotateRight(-1365153002 ^ var2, 8) - 703174373) * -1365153001;
                        var3 = -1123996818 + var2 + -1555824365 - -1555824365;
                        var84 = Integer.rotateRight(-1144170557 ^ var2, 10) + -1036304424;
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -367484159) {
                        int var83 = Integer.rotateRight(-1951787614 ^ var2, 4) + -302629415;
                        var3 = -1123996818 + var2 ^ 1146289256 ^ 1146289256;
                        var4--;
                        continue;
                    }

                    int var81 = (Integer.rotateLeft(1359704597 ^ var2, 13) - -725585978) * 1359704597;
                    var81 = (int)(-7801962814417605809L ^ var2 ^ 4981125336331225762L);
                }
            } else if (var4 > -1686080895) {
                if (var4 == -1340637506) {
                    int var91 = (Integer.rotateRight(-436989698 ^ var2, 15) - -588534275) * -436989697;
                    var3 = 1826450914 + var2 + 1430077816 - 1430077816;
                    var91 = Integer.rotateLeft(515103149 ^ var2, 6) - -1138427090;
                    var91 = (int)(-2593660449361433777L ^ var2 ^ 1319698839278982611L);
                    var3 = Integer.reverse(Integer.reverse(-1123996818 + var2));
                    var91 = Integer.rotateLeft(-1689954323 ^ var2, 6) - -775731986;
                    var91 = (int)(6482924861039897423L ^ var2 ^ 1067497260146302526L);
                    var4 -= 3;
                    continue;
                }

                if (var4 == -1280432633) {
                    int var89 = (Integer.rotateLeft(-1730546160 ^ var2, 6) + -2034078933) * -1730546159;
                    var3 = (int)(2049883730 + var2 ^ 4147085472873315512L ^ 4147085472873315512L);
                    var89 = Integer.rotateRight(-1661122230 ^ var2, 6) + 118062897;

                    try {
                        var4--;
                        if ((-3418949297002606105L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = Integer.reverse(Integer.reverse(-1123996818 + var2));
                    } catch (IllegalStateException var7) {
                        var3 = -1123996818 + var2;
                    }
                    continue;
                }

                int var87 = (Integer.rotateRight(-1008433197 ^ var2, 11) + -1123413560) * -1008433197;
                if (var4 == -1123996818) {
                    var87 = (Integer.rotateLeft(-965475532 ^ var2, 11) - 208274055) * -965475531;
                    if (mc.field_1724 == null) {
                        try {
                            var4 -= 2;
                            if ((5518317313102020161L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)(1326530011 + var2 ^ -5821076666174130713L ^ -5821076666174130713L);
                        } catch (IllegalStateException var14) {
                            var3 = (int)(1326530011 + var2 ^ -8211671389562176769L ^ -8211671389562176769L);
                        }
                    } else {
                        try {
                            var4 += 4;
                            var3 = Integer.reverse(Integer.reverse(1571712391 + var2));
                        } catch (IllegalArgumentException var13) {
                            var3 = 1571712391 + var2 + 1879793368 - 1879793368;
                        }

                        var4 += 2;
                    }
                    continue;
                }
            } else {
                if (var4 == -1973637115) {
                    int var99 = (Integer.rotateRight(-636584074 ^ var2, 14) - 1813974661) * -636584073;
                    class_1792[] var10001 = new class_1792[381502330 + -381502324];
                    var10001[0] = class_1802.field_22028;
                    var10001[1] = class_1802.field_8058;
                    var10001[2] = class_1802.field_8523;
                    var10001[3] = class_1802.field_8678;
                    var10001[4] = class_1802.field_8873;
                    var10001[5] = class_1802.field_8577;
                    var1 = id_7490(this, var10001);
                    if (var1 == -1) {
                        var3 = 573565678 + var2 ^ 1616377509 ^ 1616377509;
                        var99 = (Integer.rotateLeft(-813653424 ^ var2, 12) + 619792107) * -813653423;
                        var4 += 3;
                    } else {
                        var99 = (int)(947259370247183099L ^ var2 ^ 6030618759080818587L);
                        var3 = (int)(-159408134 + var2 ^ -7385710224265637593L ^ -7385710224265637593L);
                        var99 = (int)(-6968908503311220692L ^ var2 ^ 1168679073820349251L);
                        var3 = 498175879 + var2;
                        var4 += 5;
                    }
                    continue;
                }

                if (var4 == -1686080895) {
                    int var97 = (Integer.rotateRight(-220273513 ^ var2, 17) - 1834700164) * -220273513;
                    var97 = (int)(-6903608647669168629L ^ var2 ^ 1474579273920605619L);
                    var3 = Integer.reverse(Integer.reverse(-1123996818 + var2));
                    var4++;
                    continue;
                }
            }

            int var96 = Integer.rotateLeft(-541565596 ^ var2, 14) - 464580183;
            var3 = -1123996818 + var2 ^ -1138569260 ^ -1138569260;
        }
    }

    private void id_8443() {
        int var1 = 0;
        int var4 = 0;
        int var2 = 362328697;
        var2 = Integer.rotateLeft(var2 * 1033421101, 14) ^ 1680258303;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 6);
        int var3 = (int)(Integer.rotateLeft(var2 ^ -1762414821, 3) ^ -5177579038392879647L ^ -5177579038392879647L);

        while (true) {
            var4 = Integer.rotateRight(var3, 3) ^ var2;
            if (var4 == 43195556) {
                int var10000 = Integer.rotateRight(-498270966 ^ var2, 15) + 1806713713;
                mc.field_1724.method_23669();
                mc.field_1724.field_3944.method_52787(new class_2848(mc.field_1724, class_2849.field_12982));
                if (!this.id_5639.id_0179()) {
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1894524564, 3)));
                    var10000 = Integer.rotateRight(2004178926 ^ var2, 17) - 2073249037;
                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1264282689, 3)));
                    var4 += 2;
                } else {
                    try {
                        var4 -= 2;
                        var3 = (int)(Integer.rotateLeft(var2 ^ -1567131137, 3) ^ 7816006509914305312L ^ 7816006509914305312L);
                    } catch (IllegalStateException var12) {
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1567131137, 3)));
                    }

                    var4 -= 3;
                }
            } else if (var4 != 30316095) {
                if (var4 != -1762414821) {
                    if (var4 != 1643870844) {
                        if (var4 == 130629556) {
                            int var102 = (Integer.rotateLeft(-277027688 ^ var2, 16) + 75320739) * -277027687;
                            return;
                        }

                        if (var4 != -1466319663) {
                            if (var4 != -1567131137) {
                                if (var4 != -1370720752) {
                                    if (var4 != -1814573894) {
                                        if (var4 != -691055939) {
                                            if (var4 != -1550355165) {
                                                if (var4 != -247318541) {
                                                    if (var4 != -1865961285) {
                                                        if (var4 != -1592651445) {
                                                            int var54 = (Integer.rotateLeft(1065822933 ^ var2, 10) - -1245982970) * 1065822933;
                                                            var54 = (int)(-201108475712574641L ^ var2 ^ -819510983721986118L);
                                                            if (var4 != 2030263337) {
                                                                if (var4 != -2137235027) {
                                                                    if (var4 == -345110761) {
                                                                        var54 = (Integer.rotateRight(-1257848993 ^ var2, 9) - -265368644) * -1257848993;
                                                                        return;
                                                                    }

                                                                    var54 = Integer.rotateLeft(118660033 ^ var2, 3) + -543261798;
                                                                    var54 = (int)(-4206302694847747249L ^ var2 ^ -7599680222728280431L);
                                                                    if (var4 != 1030229895) {
                                                                        if (var4 != 358840973) {
                                                                            if (var4 == 1264282689) {
                                                                                var54 = (Integer.rotateRight(-251383053 ^ var2, 17) + 870304424) * -251383053;
                                                                                return;
                                                                            }

                                                                            var54 = Integer.rotateLeft(551843080 ^ var2, 7) + 510771;
                                                                            if (var4 != 1940577289) {
                                                                                if (var4 != 1337692786) {
                                                                                    var54 = Integer.rotateLeft(-1761773716 ^ var2, 5) - 1292834127;
                                                                                    var3 = (int)(
                                                                                        Integer.rotateLeft(var2 ^ -1762414821, 3)
                                                                                            ^ -2348358949460507830L
                                                                                            ^ -2348358949460507830L
                                                                                    );
                                                                                } else {
                                                                                    var54 = (Integer.rotateLeft(150592120 ^ var2, 4) + 446632899) * 150592121;
                                                                                    var3 = Integer.rotateLeft(var2 ^ -1613843075, 3);
                                                                                    var54 = Integer.rotateRight(-1370619446 ^ var2, 8) + 533714609;
                                                                                    var3 = Integer.reverse(
                                                                                        Integer.reverse(Integer.rotateLeft(var2 ^ -1762414821, 3))
                                                                                    );
                                                                                }
                                                                            } else {
                                                                                var54 = (Integer.rotateLeft(1946412048 ^ var2, 17) + 282475819) * 1946412049;
                                                                                var3 = Integer.rotateLeft(var2 ^ 1210928170, 3) + -1895819493 - -1895819493;
                                                                                var54 = (Integer.rotateLeft(-255897388 ^ var2, 17) - 730360039) * -255897387;
                                                                                var3 = Integer.rotateLeft(var2 ^ -1762414821, 3) ^ -621504111 ^ -621504111;
                                                                                var54 = (Integer.rotateLeft(1763273712 ^ var2, 16) + -1099845301) * 1763273713;
                                                                                var4--;
                                                                            }
                                                                        } else {
                                                                            var54 = Integer.rotateLeft(1958091337 ^ var2, 17) + 644533778;
                                                                            var54 = (int)(-5330937647922353329L ^ var2 ^ -7667234217138798120L);
                                                                            var3 = Integer.rotateLeft(var2 ^ -1941720357, 3) + 1472314291 - 1472314291;
                                                                            var54 = (Integer.rotateLeft(2034249329 ^ var2, 18) + -1289535766) * 2034249329;
                                                                            var54 = (int)(-4903715979678913713L ^ var2 ^ -150726439057434060L);

                                                                            try {
                                                                                var4 -= 2;
                                                                                if ((-5990883080698857901L ^ var2 | 1L) == 0L) {
                                                                                    throw new IllegalStateException();
                                                                                }

                                                                                var3 = Integer.rotateLeft(var2 ^ -1762414821, 3) + 690065303 - 690065303;
                                                                            } catch (IllegalStateException var10) {
                                                                                var3 = Integer.rotateLeft(var2 ^ -1762414821, 3);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        var54 = (Integer.rotateLeft(1019407157 ^ var2, 10) - 1610095270) * 1019407157;
                                                                        var54 = (int)(-112514089353942193L ^ var2 ^ 8602019436737089841L);

                                                                        try {
                                                                            var4++;
                                                                            if ((-1540987742253900643L ^ var2 | 1L) == 0L) {
                                                                                throw new IllegalArgumentException();
                                                                            }

                                                                            var3 = Integer.rotateLeft(var2 ^ -1762414821, 3) ^ 455455055 ^ 455455055;
                                                                        } catch (IllegalArgumentException var8) {
                                                                            var3 = Integer.rotateLeft(var2 ^ -1762414821, 3) ^ -1693384020 ^ -1693384020;
                                                                        }

                                                                        var4 += 5;
                                                                    }
                                                                } else {
                                                                    var54 = (Integer.rotateRight(-713953893 ^ var2, 13) + -584489728) * -713953893;

                                                                    try {
                                                                        var4 += 2;
                                                                        if ((6698923748478263673L ^ var2 | 1L) == 0L) {
                                                                            throw new ArithmeticException();
                                                                        }

                                                                        var3 = Integer.rotateLeft(var2 ^ -1762414821, 3);
                                                                    } catch (ArithmeticException var5) {
                                                                        var3 = Integer.rotateLeft(var2 ^ -1762414821, 3);
                                                                    }
                                                                }
                                                            } else {
                                                                var54 = Integer.rotateRight(991408902 ^ var2, 10) - 742149365;

                                                                try {
                                                                    if ((7640139656382243617L ^ var2 | 1L) == 0L) {
                                                                        throw new ArithmeticException();
                                                                    }

                                                                    var3 = (int)(
                                                                        Integer.rotateLeft(var2 ^ -1762414821, 3) ^ 5488257304533065913L ^ 5488257304533065913L
                                                                    );
                                                                } catch (ArithmeticException var11) {
                                                                    var3 = Integer.rotateLeft(var2 ^ -1762414821, 3) ^ -750860042 ^ -750860042;
                                                                }

                                                                var4 -= 5;
                                                            }
                                                        } else {
                                                            int var75 = (Integer.rotateRight(764182675 ^ var2, 8) + -2006896376) * 764182675;
                                                            var3 = Integer.rotateLeft(var2 ^ -981215760, 3);
                                                            var75 = Integer.rotateLeft(-496341439 ^ var2, 15) + 1866529050;
                                                            var75 = (int)(2366853243659938639L ^ var2 ^ 9045624000033188960L);
                                                            var75 = (int)(5001460229344781213L ^ var2 ^ 9104057562912597760L);
                                                            var3 = Integer.rotateLeft(var2 ^ -720832173, 3) ^ 2081920975 ^ 2081920975;
                                                            var75 = (int)(4382598849928259851L ^ var2 ^ -4490376113864715147L);
                                                            var3 = Integer.rotateLeft(var2 ^ -1762414821, 3) + 768733824 - 768733824;
                                                            var4 += 2;
                                                        }
                                                    } else {
                                                        int var80 = Integer.rotateLeft(1194236128 ^ var2, 11) + -1560141221;

                                                        try {
                                                            var4 += 2;
                                                            var3 = Integer.rotateLeft(var2 ^ -1762414821, 3);
                                                        } catch (ArithmeticException var6) {
                                                            var3 = (int)(Integer.rotateLeft(var2 ^ -1762414821, 3) ^ 722555357099455160L ^ 722555357099455160L);
                                                        }

                                                        var4 -= 4;
                                                    }
                                                } else {
                                                    int var81 = (Integer.rotateLeft(-1428217959 ^ var2, 8) + -1251839294) * -1428217959;
                                                    var81 = (int)(7524865871006985039L ^ var2 ^ -7045737468561621750L);
                                                    var3 = Integer.rotateLeft(var2 ^ -1762414821, 3) + -2132041243 - -2132041243;
                                                    var81 = (Integer.rotateRight(-1403032298 ^ var2, 8) - -471083803) * -1403032297;
                                                }
                                            } else {
                                                int var84 = Integer.rotateRight(-1983595965 ^ var2, 4) + -1288688296;

                                                try {
                                                    var4 += 4;
                                                    if ((-8643229774548438035L ^ var2 | 1L) == 0L) {
                                                        throw new IllegalStateException();
                                                    }

                                                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1762414821, 3)));
                                                } catch (IllegalStateException var9) {
                                                    var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1762414821, 3)));
                                                }

                                                var4 += 3;
                                            }
                                        } else {
                                            int var85 = (Integer.rotateRight(386408606 ^ var2, 5) - -832990627) * 386408607;
                                            var1 = this.id_7086(class_1802.field_8833);
                                            if (var1 == -1) {
                                                var3 = (int)(Integer.rotateLeft(var2 ^ -1223649958, 3) ^ -764495818325764316L ^ -764495818325764316L);
                                                var85 = (Integer.rotateLeft(2054397397 ^ var2, 18) - -664945658) * 2054397397;
                                                var85 = (int)(-5133765028031960241L ^ var2 ^ -7304694447135466413L);
                                                var3 = Integer.rotateLeft(var2 ^ 1264282689, 3) ^ -422942598 ^ -422942598;
                                                var4 -= 4;
                                            } else {
                                                var3 = Integer.rotateLeft(var2 ^ 30316095, 3) ^ -1350779824 ^ -1350779824;
                                                var4 -= 3;
                                            }
                                        }
                                    } else {
                                        int var88 = Integer.rotateLeft(1326996645 ^ var2, 12) - -1739532490;
                                        var88 = (int)(-8238505833003685041L ^ var2 ^ 1747540803879220868L);
                                        if (mc.field_1761 == null) {
                                            var3 = Integer.rotateLeft(var2 ^ -1766179759, 3) + 232718935 - 232718935;
                                            var88 = Integer.rotateLeft(-1995031611 ^ var2, 4) - -1643193322;
                                            var88 = (int)(5450646342077836111L ^ var2 ^ -2990246004114507112L);
                                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 130629556, 3)));
                                            var4 += 2;
                                        } else {
                                            var3 = Integer.rotateLeft(var2 ^ -1905202827, 3);
                                            var88 = Integer.rotateLeft(1677606025 ^ var2, 15) + 539423698;
                                            var88 = (int)(-6823918032913110193L ^ var2 ^ -2875404213616578744L);
                                            var3 = Integer.rotateLeft(var2 ^ -691055939, 3) + 475212809 - 475212809;
                                            var4 -= 5;
                                        }
                                    }
                                } else {
                                    int var94 = (Integer.rotateRight(1385892311 ^ var2, 13) - 86233156) * 1385892311;
                                    var3 = (int)(Integer.rotateLeft(var2 ^ 229277889, 3) ^ -2404120688134572516L ^ -2404120688134572516L);
                                    var94 = Integer.rotateRight(-1768179825 ^ var2, 5) - 1094244748;
                                    var3 = Integer.rotateLeft(var2 ^ -884712757, 3) ^ 601615597 ^ 601615597;
                                    var94 = Integer.rotateRight(2082197223 ^ var2, 18) - 196848948;
                                    var3 = Integer.rotateLeft(var2 ^ -1762414821, 3) + -1391905896 - -1391905896;
                                    var4 -= 3;
                                }
                            } else {
                                int var97 = (Integer.rotateRight(1276238195 ^ var2, 12) + 981922856) * 1276238195;
                                this.id_0516();
                                var3 = Integer.rotateLeft(var2 ^ 1264282689, 3) + 1305644662 - 1305644662;
                                var97 = Integer.rotateLeft(-1102735351 ^ var2, 10) + 248186962;
                                var97 = (int)(9004725577585060687L ^ var2 ^ -7991493390309436353L);
                                var4 += 2;
                            }
                        } else {
                            int var100 = (Integer.rotateRight(2134657811 ^ var2, 18) + 1823127176) * 2134657811;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1710958924, 3)));
                            var100 = (Integer.rotateRight(1492856350 ^ var2, 14) - -892848931) * 1492856351;

                            try {
                                var3 = Integer.rotateLeft(var2 ^ -1762414821, 3);
                            } catch (IllegalStateException var7) {
                                var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1762414821, 3)));
                            }
                        }
                    } else {
                        int var103 = (Integer.rotateLeft(-1296193796 ^ var2, 9) - -1454057537) * -1296193795;
                        var3 = (int)(Integer.rotateLeft(var2 ^ 1675431205, 3) ^ -1531069615310849033L ^ -1531069615310849033L);
                        var103 = (Integer.rotateLeft(755076381 ^ var2, 8) - 2005775806) * 755076381;
                        var103 = (int)(-1174556456799376561L ^ var2 ^ -4958319041275465033L);
                        var3 = Integer.rotateLeft(var2 ^ -1762414821, 3);
                        var103 = (Integer.rotateRight(907785498 ^ var2, 9) + -1850176159) * 907785499;
                        var4--;
                    }
                } else {
                    int var107 = Integer.rotateLeft(-2011807096 ^ var2, 4) + 2131733939;
                    if (mc.field_1724 == null) {
                        var107 = (int)(2617512976745623162L ^ var2 ^ 8155604925348570487L);
                        var3 = Integer.rotateLeft(var2 ^ 130629556, 3);
                        var4++;
                    } else {
                        var3 = Integer.rotateLeft(var2 ^ -100060753, 3);
                        var107 = (Integer.rotateLeft(-2106869228 ^ var2, 3) - -815192153) * -2106869227;
                        var3 = (int)(Integer.rotateLeft(var2 ^ -1814573894, 3) ^ -5126671210324407245L ^ -5126671210324407245L);
                        var4 -= 2;
                    }
                }
            } else {
                int var110 = (Integer.rotateRight(-632850858 ^ var2, 14) - 1929704357) * -632850857;
                mc.field_1761
                    .method_2906(mc.field_1724.field_7512.field_7763, var1, Integer.rotateLeft(1988095731 ^ 377482995, 4), class_1713.field_7791, mc.field_1724);
                if (mc.field_1724.method_6128()) {
                    try {
                        if ((2004971856010503407L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = Integer.rotateLeft(var2 ^ 1264282689, 3) + 718772174 - 718772174;
                    } catch (ArithmeticException var13) {
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1264282689, 3)));
                    }

                    var4 -= 5;
                } else {
                    var3 = Integer.rotateLeft(var2 ^ -77631165, 3) ^ 291961250 ^ 291961250;
                    var110 = Integer.rotateRight(-1217452754 ^ var2, 9) - 986914765;
                    var3 = Integer.rotateLeft(var2 ^ 43195556, 3) + 1992996215 - 1992996215;
                    var4--;
                }
            }
        }
    }

    private boolean Cls_827() {
        try {
            int var1 = -1294266147;
            var1 = Integer.rotateLeft(var1 * 514251259, 13) ^ 1223671834;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 10);
            int var2 = var1 ^ 105511849;
            if ((var2 ^ var1) != 105511849) {
                int var10000 = (-1265439884 ^ var1) + 1970195172;
            }

            if ((273 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_4436.id_0179() || !this.id_5639.id_0179();
    }

    private static void id_8444() {
        int var0 = -772904981;
        var0 = Integer.rotateLeft(var0 * 2004244121, 18) ^ -726905344;
        int var1 = var0 ^ 1537911469;
        if ((var1 ^ var0) != 1537911469) {
            int var10000 = (-1975202490 ^ var0) + 1995261992;
        }

        Cls_834.id_0022();
    }

    private static class_1799 id_8445(class_1661 var0, int var1) {
        int var2 = 1714874578;
        var2 = Integer.rotateLeft(var2 * -2070747429, 17) ^ -2137337416;
        int var3 = var2 ^ -884956759;
        if ((var3 ^ var2) != -884956759) {
            int var10000 = (-1384756869 ^ var2) - 399211756;
        }

        return var0.method_5438(var1);
    }

    private static int Cls_004(class_2371 var0) {
        int var1 = 667526487;
        var1 = Integer.rotateLeft(var1 * 1478381229, 10) ^ -1984185193;
        int var2 = var1 ^ 365782917;
        if ((var2 ^ var1) != 365782917) {
            int var10000 = (839172818 ^ var1) - 1749348718;
        }

        return var0.size();
    }

    private static String[] id_8441(String var0) {
        int var5 = 460952645;
        var5 = Integer.rotateLeft(var5 * -588869197, 20) ^ -70303797;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -1515003929;
        if ((var6 ^ var5) != -1515003929) {
            int var10000 = (-1093973086 ^ var5) + 1585833833;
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

    private static String[] pgnrxaoirl(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_0516() {
        try {
            int var4 = -37977373;
            var4 = Integer.rotateLeft(var4 * -1847752549, 27) ^ -887472623;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 13);
            int var5 = var4 ^ 778338742;
            if ((var5 ^ var4) != 778338742) {
                int var10000 = (-740818091 ^ var4) - 1252103647;
            }

            if ((276 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_8444();
        }

        int var1 = -1;

        for (int var2 = 0; var2 < 1446669372 - 1446669363; var2++) {
            class_1799 var3 = id_8445(mc.field_1724.method_31548(), var2);
            if (!var3.method_7960() && var3.method_7909() == class_1802.field_8639) {
                var1 = var2;
                break;
            }
        }

        if (var1 != -1) {
            int var7 = mc.field_1724.method_31548().field_7545;
            mc.field_1724.method_31548().field_7545 = var1;
            mc.field_1761.method_2919(mc.field_1724, class_1268.field_5808);
            mc.field_1724.method_6104(class_1268.field_5808);
            mc.field_1724.method_31548().field_7545 = var7;
        }
    }

    private int id_7086(class_1792... var1) {
        int var8 = -1103756842;
        var8 = Integer.rotateLeft(var8 * -607583543, 28) ^ -746090872;
        var8 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 20);
        int var9 = var8 ^ 334784211;
        if ((var9 ^ var8) != 334784211) {
            int var10000 = (-1379768571 ^ var8) - -867403857;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 == null) {
            return -1;
        }

        for (class_1792 var5 : var1) {
            for (int var6 = 0; var6 < Cls_004(mc.field_1724.field_7512.field_7761); var6++) {
                class_1799 var7 = mc.field_1724.field_7512.method_7611(var6).method_7677();
                if (!var7.method_7960() && var7.method_7909() == var5) {
                    return var6;
                }
            }
        }

        return -1;
    }

    private static String id_3728(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 2099526477;
            var6 = Integer.rotateLeft(var6 * 406608357, 16) ^ 702429518;
            var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 22);
            var6 = Integer.rotateLeft(var2 ^ var6, 7);
            int var7 = var6 ^ -1570385676;
            if ((var7 ^ var6) != -1570385676) {
                int var10000 = (-549327943 ^ var6) - 885587487;
            }

            if ((217 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 925379457 ^ var2 - var5) + id_8438, 12) ^ id_8437 + var5 * -1796832797);
        }

        return new String(var4);
    }

    private static void id_2036(ElytraMotionModule var0) {
        int var1 = id_8446.id_8447(-1185349935);
        int var2 = var1 ^ 300773726;
        if ((var2 ^ var1) != 300773726) {
            int var10000 = Integer.rotateRight(-1464496241 ^ var1, 8) - 1918501260;
        }

        var0.id_8443();
    }

    private static int id_7490(ElytraMotionModule var0, class_1792[] var1) {
        int var2 = 97862539;
        var2 = Integer.rotateLeft(var2 * 343375887, 27) ^ 292725609;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 27);
        int var3 = var2 ^ 1496449716;
        if ((var3 ^ var2) != 1496449716) {
            int var10000 = (1558659391 ^ var2) + -91013980;
        }

        return var0.id_7086(var1);
    }

    private void id_6399(Cls_024 var1) {
        try {
            int var6 = 1460096427;
            var6 = Integer.rotateLeft(var6 * 640634521, 15) ^ 1966073768;
            var6 = System.identityHashCode(this) ^ var6;
            var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
            int var7 = var6 ^ -1919606689;
            if ((var7 ^ var6) != -1919606689) {
                int var10000 = (-627937804 ^ var6) - -705569660;
            }

            if ((787 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_1309 var2 = AuraModule.id_4217().id_4673();
            if (var2 == null) {
                if (this.id_6793) {
                    this.id_8443();
                    this.id_6793 = false;
                }
            } else {
                class_243 var3 = var2.method_19538();
                float var4 = (float)var3.method_1022(mc.field_1724.method_33571());
                boolean var5 = mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833);
                if (var4 < this.id_8435.id_0175() && (this.id_6793 || mc.field_1724.method_6128())) {
                    if (var5 && this.id_4436.id_0179()) {
                        this.id_8442();
                        this.id_6793 = true;
                    }

                    mc.field_1724.method_18799(class_243.field_1353);
                } else if (this.id_6793) {
                    this.id_8443();
                    this.id_6793 = false;
                }
            }
        }
    }
}
