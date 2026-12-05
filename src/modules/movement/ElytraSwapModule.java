package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1041;
import net.minecraft.class_1304;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_306;

@ModuleInfo(name = "Elytra Swap", category = ModuleCategory.id_2773, desc = "Safely swaps an elytra and chestplate")
public class ElytraSwapModule extends ModuleBase {
    private static final int id_9715 = 6;
    private static class_1792[] id_1284 = new class_1792[0];
    private final Cls_095 id_9716 = new Cls_095(this, "Swap Key");
    private Cls_221 id_8047 = Cls_221.id_4533;
    private boolean id_9717;
    private int id_9718 = -1;
    private class_304[] id_9719;
    private final Cls_255<Cls_024> id_9720 = this::id_9721;
    private static final int id_9421 = 49124344;
    private static final int id_9722 = -509968119;
    private static final int id_8164 = -1209731769;
    private static final int id_9723 = -2066006723;
    private static final int cudncpet85mm = 704806637;
    private static final int y8t48de = -1862971879;



    @Override
    public void nt() {
        int var1 = 291947828;
        var1 = Integer.rotateLeft(var1 * -1124340853, 12) ^ 863449084;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -813363943;
        if ((var2 ^ var1) != -813363943) {
            int var10000 = (-555497427 ^ var1) + -2008366502;
        }

        this.id_9717 = false;
        id_9724(this, false);
    }

    @Override
    public void nc() {
        int var1 = 2133657877;
        var1 = Integer.rotateLeft(var1 * 496131387, 21) ^ -894797569;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -938078730;
        if ((var2 ^ var1) != -938078730) {
            int var10000 = (-1220868893 ^ var1) - 723472035;
        }

        this.id_9725(true);
        this.id_9717 = false;
    }

    private void id_9726() {
        try {
            int var1 = 1037792382;
            var1 = Integer.rotateLeft(var1 * 1998102541, 20) ^ 1359178281;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1897447293;
            if ((var2 ^ var1) != 1897447293) {
                int var10000 = (1287899907 ^ var1) + 1066036946;
            }

            if ((750 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (this.id_9719 == null && mc.field_1690 != null) {
            class_304[] var10001 = new class_304[-702092958 + 702092964];
            var10001[0] = mc.field_1690.field_1894;
            var10001[1] = mc.field_1690.field_1881;
            var10001[2] = mc.field_1690.field_1913;
            var10001[3] = mc.field_1690.field_1849;
            var10001[4] = mc.field_1690.field_1903;
            var10001[5] = mc.field_1690.field_1867;
            this.id_9719 = var10001;
        }
    }

    private int id_9414() {
        int var6 = -190895469;
        var6 = Integer.rotateLeft(var6 * 492845483, 8) ^ 468104849;
        var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 18);
        int var7 = var6 ^ 1106546755;
        if ((var7 ^ var6) != 1106546755) {
            int var10000 = (-1251231024 ^ var6) - 478533118;
        }

        if (mc.field_1724 == null) {
            int var10 = -1;
            if (id_7163() == 0) {
                var10 = ~10896;
            }

            return var10;
        } else {
            if (!id_9727(mc.field_1724, class_1304.field_6174).method_31574(class_1802.field_8833)) {
                return this.id_9728(class_1802.field_8833);
            }

            for (class_1792 var4 : id_1284) {
                int var5 = this.id_9728(var4);
                if (var5 != -1) {
                    return var5;
                }
            }

            return -1;
        }
    }

    private static CallSite id_9729(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -940921683;
            var15 = Integer.rotateLeft(var15 * -1481407417, 3) ^ 1595369380;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 20);
            var15 = Integer.rotateRight(var4 ^ var15, 9);
            int var16 = var15 ^ -2107490080;
            if ((var16 ^ var15) != -2107490080) {
                int var10000 = (1166601293 ^ var15) - 1427451496;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_8164 ^ var1.hashCode() ^ var5 + id_9723 + var8 * -173018175) + id_8164) ^ id_9723);
            }

            String[] var9 = id_7214(new String(var7));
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

    private void id_9730() {
        int var3 = 0;
        int var1 = -577167138;
        var1 = Integer.rotateLeft(var1 * 1940776809, 4) ^ -41617541;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 25);
        int var2 = Integer.reverse(Integer.reverse(-613129309 * 1003238809 + 1647702663 ^ var1));

        while (true) {
            var3 = ((var2 ^ var1) - 1647702663) * 1849446057;
            if (var3 > -397205628) {
                if (var3 > 437602380) {
                    if (var3 > 1758207425) {
                        if (var3 == 1848916201) {
                            int var57 = (Integer.rotateLeft(-1877708396 ^ var1, 5) - 1993826343) * -1877708395;
                            if (mc.field_1724 == null) {
                                var57 = (int)(-2055746779341553629L ^ var1 ^ -642723022492374240L);
                                var2 = -942728954 * 1003238809 + 1647702663 ^ var1;
                            } else {
                                var2 = -800071208 * 1003238809 + 1647702663 ^ var1 ^ 617531550 ^ 617531550;
                                var57 = Integer.rotateLeft(-1833807764 ^ var1, 5) - -940221361;
                                var2 = -2047592265 * 1003238809 + 1647702663 ^ var1;
                                var3 += 5;
                            }
                            continue;
                        }

                        if (var3 == 1956964358) {
                            int var56 = Integer.rotateRight(-225064602 ^ var1, 17) - 1686176405;

                            try {
                                var2 = (int)(-613129309 * 1003238809 + 1647702663 ^ var1 ^ -5599262869188133566L ^ -5599262869188133566L);
                            } catch (UnsupportedOperationException var9) {
                                var2 = -613129309 * 1003238809 + 1647702663 ^ var1 ^ -1591650370 ^ -1591650370;
                            }
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(1248693309 ^ var1, 12) - 128031390) * 1248693309;
                        var10000 = (int)(-8584104980681266353L ^ var1 ^ -5084419830841820049L);
                        if (var3 == 2144540637) {
                            var10000 = (Integer.rotateRight(7746710 ^ var1, 3) - 313392485) * 7746711;
                            var2 = (904839258 * 1003238809 + 1647702663 ^ var1) + -765637131 - -765637131;
                            var10000 = (Integer.rotateLeft(-312592424 ^ var1, 16) + -1027186077) * -312592423;

                            try {
                                var3 -= 3;
                                var2 = (-613129309 * 1003238809 + 1647702663 ^ var1) + 1155294381 - 1155294381;
                            } catch (IllegalArgumentException var4) {
                                var2 = Integer.reverse(Integer.reverse(-613129309 * 1003238809 + 1647702663 ^ var1));
                            }
                            continue;
                        }
                    } else {
                        if (var3 == 1405407476) {
                            int var65 = Integer.rotateLeft(-272682812 ^ var1, 16) - 210011895;
                            var2 = -360426786 * 1003238809 + 1647702663 ^ var1 ^ 874398181 ^ 874398181;
                            var65 = (Integer.rotateRight(35747446 ^ var1, 3) - 1181415301) * 35747447;

                            try {
                                var3--;
                                if ((-292202964218899073L ^ var1 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var2 = Integer.reverse(Integer.reverse(-613129309 * 1003238809 + 1647702663 ^ var1));
                            } catch (ArithmeticException var12) {
                                var2 = (int)(-613129309 * 1003238809 + 1647702663 ^ var1 ^ 8757381859999329221L ^ 8757381859999329221L);
                            }

                            var3++;
                            continue;
                        }

                        if (var3 == 1462095341) {
                            int var62 = (Integer.rotateLeft(903303644 ^ var1, 9) - -1989113633) * 903303645;
                            if (mc.method_1562() != null) {
                                var2 = -521602534 * 1003238809 + 1647702663 ^ var1 ^ -1143097614 ^ -1143097614;
                                var62 = Integer.rotateRight(628744294 ^ var1, 7) - -1910518891;
                                var2 = 1758207425 * 1003238809 + 1647702663 ^ var1;
                                var3 += 2;
                            } else {
                                var62 = (int)(2528309422945836160L ^ var1 ^ 5006970725432028157L);
                                var2 = (int)(-942728954 * 1003238809 + 1647702663 ^ var1 ^ 3498828130865077114L ^ 3498828130865077114L);
                            }
                            continue;
                        }

                        if (var3 == 1758207425) {
                            int var60 = (Integer.rotateRight(-525042793 ^ var1, 15) - 976787076) * -525042793;
                            this.id_9718 = this.id_9414();
                            if (this.id_9718 == -1) {
                                var2 = Integer.reverse(Integer.reverse(-354637576 * 1003238809 + 1647702663 ^ var1));
                                var60 = (Integer.rotateRight(246319415 ^ var1, 4) - -880788252) * 246319415;
                                var2 = (int)(-832724422 * 1003238809 + 1647702663 ^ var1 ^ -3378557074239051103L ^ -3378557074239051103L);
                            } else {
                                try {
                                    var3 -= 2;
                                    if ((-1889762122946454617L ^ var1 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var2 = (-397205628 * 1003238809 + 1647702663 ^ var1) + 1666131820 - 1666131820;
                                } catch (UnsupportedOperationException var17) {
                                    var2 = (-397205628 * 1003238809 + 1647702663 ^ var1) + 1142112925 - 1142112925;
                                }

                                var3 -= 4;
                            }
                            continue;
                        }
                    }
                } else if (var3 > 132313832) {
                    if (var3 == 202315644) {
                        int var69 = Integer.rotateLeft(-1418807099 ^ var1, 8) - -960102634;
                        var69 = (int)(7627997123934743375L ^ var1 ^ -3422591568342057367L);
                        var69 = (int)(-1966324597626817092L ^ var1 ^ -7992668753699642179L);
                        var2 = -1209322837 * 1003238809 + 1647702663 ^ var1 ^ 1027248758 ^ 1027248758;
                        var69 = (int)(-897257475788361491L ^ var1 ^ 7446714729625307849L);
                        var2 = -613129309 * 1003238809 + 1647702663 ^ var1;
                        continue;
                    }

                    if (var3 == 237138353) {
                        int var68 = (Integer.rotateRight(226847510 ^ var1, 4) - -1484417307) * 226847511;

                        try {
                            var3 += 2;
                            if ((4410072639333898721L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = -613129309 * 1003238809 + 1647702663 ^ var1;
                        } catch (IllegalStateException var14) {
                            var2 = -613129309 * 1003238809 + 1647702663 ^ var1 ^ -1694678878 ^ -1694678878;
                        }
                        continue;
                    }

                    if (var3 == 437602380) {
                        int var67 = (Integer.rotateRight(-165323689 ^ var1, 17) - -756822588) * -165323689;

                        try {
                            if ((6557241709151160129L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (-613129309 * 1003238809 + 1647702663 ^ var1) + 742226200 - 742226200;
                        } catch (IllegalArgumentException var7) {
                            var2 = (int)(-613129309 * 1003238809 + 1647702663 ^ var1 ^ 4905851108617816827L ^ 4905851108617816827L);
                        }

                        var3 -= 2;
                        continue;
                    }
                } else {
                    if (var3 == -350347908) {
                        int var80 = Integer.rotateLeft(327493772 ^ var1, 5) - 1635616815;

                        try {
                            var3 -= 3;
                            var2 = -613129309 * 1003238809 + 1647702663 ^ var1 ^ -1757692201 ^ -1757692201;
                        } catch (IllegalStateException var5) {
                            var2 = Integer.reverse(Integer.reverse(-613129309 * 1003238809 + 1647702663 ^ var1));
                        }

                        var3++;
                        continue;
                    }

                    if (var3 == -94604291) {
                        int var78 = (Integer.rotateLeft(-721465636 ^ var1, 13) - -817353761) * -721465635;
                        var2 = -958376840 * 1003238809 + 1647702663 ^ var1 ^ -876104811 ^ -876104811;
                        var78 = (Integer.rotateLeft(-908289380 ^ var1, 12) - 1981044767) * -908289379;

                        try {
                            var3 -= 3;
                            if ((-3849840935383680967L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(-613129309 * 1003238809 + 1647702663 ^ var1));
                        } catch (NoSuchElementException var13) {
                            var2 = (-613129309 * 1003238809 + 1647702663 ^ var1) + 575882412 - 575882412;
                        }

                        var3 -= 4;
                        continue;
                    }

                    int var73 = (Integer.rotateLeft(-680662155 ^ var1, 13) - 447554150) * -680662155;
                    var73 = (int)(1576054570811190095L ^ var1 ^ 8638048233756132975L);
                    if (var3 == 132313832) {
                        var73 = Integer.rotateLeft(492107208 ^ var1, 6) + -1851301261;
                        var2 = (-468749643 * 1003238809 + 1647702663 ^ var1) + -1154430369 - -1154430369;
                        var73 = Integer.rotateRight(-274544157 ^ var1, 16) + 152310200;
                        var2 = Integer.reverse(Integer.reverse(-613129309 * 1003238809 + 1647702663 ^ var1));
                        var73 = Integer.rotateRight(-491808981 ^ var1, 15) + 2007035248;
                        var3 -= 2;
                        continue;
                    }
                }
            } else if (var3 > -942728954) {
                if (var3 > -832724422) {
                    if (var3 == -649070206) {
                        int var87 = (Integer.rotateRight(-743288870 ^ var1, 13) + -1493874015) * -743288869;

                        try {
                            var3 -= 3;
                            if ((-736600986530937439L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (int)(-613129309 * 1003238809 + 1647702663 ^ var1 ^ 7664814022342807857L ^ 7664814022342807857L);
                        } catch (NoSuchElementException var10) {
                            var2 = -613129309 * 1003238809 + 1647702663 ^ var1 ^ -105648776 ^ -105648776;
                        }

                        var3 += 4;
                        continue;
                    }

                    if (var3 == -613129309) {
                        int var84 = Integer.rotateRight(-533644434 ^ var1, 15) - 710136205;
                        if (Cls_834.id_0021()) {
                            try {
                                var3 += 4;
                                if ((6177600661138045397L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = (int)(1848916201 * 1003238809 + 1647702663 ^ var1 ^ -966696947195180601L ^ -966696947195180601L);
                            } catch (IllegalArgumentException var15) {
                                var2 = Integer.reverse(Integer.reverse(1848916201 * 1003238809 + 1647702663 ^ var1));
                            }

                            var3 -= 2;
                        } else {
                            var84 = (int)(-3996172112692714321L ^ var1 ^ -9208313184883557180L);
                            var2 = (int)(-123847588 * 1003238809 + 1647702663 ^ var1 ^ 1471211785025460398L ^ 1471211785025460398L);
                            var84 = (int)(4940739918853444318L ^ var1 ^ -1369638511176899341L);
                            var2 = (int)(-894928142 * 1003238809 + 1647702663 ^ var1 ^ 744834722541940997L ^ 744834722541940997L);
                        }
                        continue;
                    }

                    int var81 = Integer.rotateLeft(-1464080631 ^ var1, 8) + 1931385170;
                    var81 = (int)(7640718731166149455L ^ var1 ^ 8005292486110575043L);
                    if (var3 == -397205628) {
                        var81 = (Integer.rotateRight(-1885925386 ^ var1, 4) - 1739099653) * -1885925385;
                        mc.field_1724.method_5728(false);
                        this.id_9731();
                        this.id_8047 = Cls_221.id_4534;
                        return;
                    }
                } else {
                    if (var3 == -907430082) {
                        int var93 = Integer.rotateLeft(581205545 ^ var1, 7) + 910747186;
                        var93 = (int)(-2299421774739870897L ^ var1 ^ 6726270191937285628L);
                        var2 = Integer.reverse(Integer.reverse(-613129309 * 1003238809 + 1647702663 ^ var1));
                        var93 = (Integer.rotateLeft(-612242916 ^ var1, 14) - -1726416737) * -612242915;
                        var3 += 5;
                        continue;
                    }

                    if (var3 == -894928142) {
                        int var89 = Integer.rotateLeft(-411374971 ^ var1, 15) - 205522262;
                        var89 = (int)(2722501532478401359L ^ var1 ^ 8358825056859186753L);
                        Cls_834.id_0022();
                        var2 = (int)(-1836356638 * 1003238809 + 1647702663 ^ var1 ^ -6888852693730419198L ^ -6888852693730419198L);
                        var89 = Integer.rotateLeft(-1993024151 ^ var1, 4) + -1580962062;
                        var89 = (int)(5442164005006535503L ^ var1 ^ 2006497782453058269L);
                        var2 = (int)(1848916201 * 1003238809 + 1647702663 ^ var1 ^ -677554144600453084L ^ -677554144600453084L);
                        var3 += 5;
                        continue;
                    }

                    if (var3 == -832724422) {
                        int var88 = Integer.rotateRight(1215087979 ^ var1, 12) + -913733840;
                        return;
                    }
                }
            } else if (var3 > -1858422802) {
                if (var3 == -1676052118) {
                    int var100 = Integer.rotateLeft(1134413357 ^ var1, 11) - 880320174;
                    var100 = (int)(-9137970700314416305L ^ var1 ^ 3265253878303076239L);
                    var2 = -1389575555 * 1003238809 + 1647702663 ^ var1 ^ 717300268 ^ 717300268;
                    var100 = Integer.rotateLeft(-1598703027 ^ var1, 7) - 2053058190;
                    var100 = (int)(7063637012491070287L ^ var1 ^ -3057799998525052449L);

                    try {
                        var2 = (-613129309 * 1003238809 + 1647702663 ^ var1) + -1647986170 - -1647986170;
                    } catch (IllegalArgumentException var8) {
                        var2 = (-613129309 * 1003238809 + 1647702663 ^ var1) + -2143973953 - -2143973953;
                    }

                    var3++;
                    continue;
                }

                if (var3 == -1172688540) {
                    int var97 = (Integer.rotateLeft(1937464372 ^ var1, 17) - 5097863) * 1937464373;
                    var2 = -115761998 * 1003238809 + 1647702663 ^ var1;
                    var97 = (Integer.rotateLeft(-2079399183 ^ var1, 3) + 36379242) * -2079399183;
                    var97 = (int)(5097033318001863503L ^ var1 ^ 7271205746849161385L);

                    try {
                        var2 = -613129309 * 1003238809 + 1647702663 ^ var1 ^ -972205746 ^ -972205746;
                    } catch (IllegalArgumentException var6) {
                        var2 = Integer.reverse(Integer.reverse(-613129309 * 1003238809 + 1647702663 ^ var1));
                    }

                    var3 += 2;
                    continue;
                }

                if (var3 == -942728954) {
                    int var96 = (Integer.rotateRight(1011703319 ^ var1, 10) - 1371276292) * 1011703319;
                    return;
                }
            } else {
                if (var3 == -2047592265) {
                    int var111 = (Integer.rotateLeft(1847006420 ^ var1, 16) - 1495868647) * 1847006421;
                    if (mc.field_1761 != null) {
                        var111 = (int)(8076258798526900473L ^ var1 ^ -5162237807148315144L);
                        var2 = 1462095341 * 1003238809 + 1647702663 ^ var1 ^ -217204157 ^ -217204157;
                        var3 -= 3;
                    } else {
                        try {
                            var2 = (-942728954 * 1003238809 + 1647702663 ^ var1) + 1678620543 - 1678620543;
                        } catch (IllegalArgumentException var16) {
                            var2 = -942728954 * 1003238809 + 1647702663 ^ var1;
                        }

                        var3 -= 4;
                    }
                    continue;
                }

                if (var3 == -1926585285) {
                    int var109 = Integer.rotateLeft(-1734721020 ^ var1, 6) - 2131467703;
                    var2 = (int)(1640294877 * 1003238809 + 1647702663 ^ var1 ^ 6066616364728200390L ^ 6066616364728200390L);
                    var109 = Integer.rotateRight(274788938 ^ var1, 5) + 1766961;

                    try {
                        var3 += 2;
                        if ((-9127857674325963075L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (int)(-613129309 * 1003238809 + 1647702663 ^ var1 ^ 4463998426825438258L ^ 4463998426825438258L);
                    } catch (IllegalStateException var11) {
                        var2 = (int)(-613129309 * 1003238809 + 1647702663 ^ var1 ^ -1955434576570117926L ^ -1955434576570117926L);
                    }

                    var3++;
                    continue;
                }

                int var104 = (Integer.rotateLeft(-506668711 ^ var1, 15) + 1546383618) * -506668711;
                var104 = (int)(2557612910441720655L ^ var1 ^ 1421029830894938925L);
                if (var3 == -1858422802) {
                    var104 = Integer.rotateRight(437716774 ^ var1, 6) - 757562581;
                    return;
                }
            }

            int var106 = (Integer.rotateLeft(1453942037 ^ var1, 13) - -2099192634) * 1453942037;
            var106 = (int)(-7774396958397633713L ^ var1 ^ 7719313909772486118L);
            var2 = (-613129309 * 1003238809 + 1647702663 ^ var1) + 1409031575 - 1409031575;
        }
    }

    public void id_1819() {
        int var3 = 0;
        int var1 = id_9732.id_0539(-637141498);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.reverse(Integer.reverse(-1297320206 + var1));

        while (true) {
            var3 = var2 - var1;
            if (var3 > 530126114) {
                if (var3 > 1035193153) {
                    if (var3 > 1522775017) {
                        if (var3 == 1704925517) {
                            int var29 = (Integer.rotateLeft(-1167516944 ^ var1, 10) + -1760042421) * -1167516943;
                            this.id_9730();
                            var29 = (int)(4698525825655060579L ^ var1 ^ -738413431134015560L);
                            var2 = 1850438663 + var1 ^ -1964170897 ^ -1964170897;
                            continue;
                        }

                        if (var3 == 1850438663) {
                            int var10000 = (Integer.rotateLeft(2088993168 ^ var1, 18) + 407523243) * 2088993169;
                            return;
                        }
                    } else {
                        if (var3 == 1418326557) {
                            int var34 = (Integer.rotateRight(-1288567298 ^ var1, 9) - -1217636099) * -1288567297;

                            try {
                                var2 = Integer.reverse(Integer.reverse(-1297320206 + var1));
                            } catch (NoSuchElementException var6) {
                                var2 = Integer.reverse(Integer.reverse(-1297320206 + var1));
                            }

                            var3--;
                            continue;
                        }

                        if (var3 == 1522775017) {
                            int var32 = (Integer.rotateRight(-1876589026 ^ var1, 5) - 2028526813) * -1876589025;
                            var2 = -1282180163 + var1;
                            var32 = Integer.rotateRight(869201899 ^ var1, 9) + 1248699568;

                            try {
                                var2 = -1297320206 + var1 ^ -1722746488 ^ -1722746488;
                            } catch (IllegalArgumentException var4) {
                                var2 = -1297320206 + var1;
                            }
                            continue;
                        }

                        int var31 = Integer.rotateRight(-1427510170 ^ var1, 8) - -1229897835;
                    }
                } else {
                    if (var3 == 693638916) {
                        int var40 = (Integer.rotateLeft(-607603760 ^ var1, 14) + -1582602901) * -607603759;
                        var2 = 254549026 + var1 ^ 404083311 ^ 404083311;
                        var40 = Integer.rotateLeft(-13413687 ^ var1, 18) + -342579822;
                        var40 = (int)(4432101633879763791L ^ var1 ^ 331158721071273682L);
                        var2 = -1297320206 + var1;
                        continue;
                    }

                    if (var3 == 861533185) {
                        int var37 = Integer.rotateLeft(182202693 ^ var1, 4) - 1426560662;
                        var37 = (int)(-4004087680272635057L ^ var1 ^ -4359340290835202804L);
                        var2 = Integer.reverse(Integer.reverse(-1429233084 + var1));
                        var37 = (Integer.rotateLeft(863455992 ^ var1, 9) + 1070576451) * 863455993;
                        var2 = -1297320206 + var1;
                        var3 -= 2;
                        continue;
                    }

                    if (var3 == 1035193153) {
                        int var35 = Integer.rotateRight(285536551 ^ var1, 5) - 334942964;
                        var2 = 2007016877 + var1 + -1198540673 - -1198540673;
                        var35 = (Integer.rotateLeft(-590387468 ^ var1, 14) - -1048897849) * -590387467;
                        var2 = -1297320206 + var1;
                        continue;
                    }
                }
            } else if (var3 > -1297320206) {
                if (var3 > -12341412) {
                    if (var3 == 199989216) {
                        int var45 = Integer.rotateRight(-747622513 ^ var1, 13) - -1628216948;
                        var2 = Integer.reverse(Integer.reverse(-865467876 + var1));
                        var45 = Integer.rotateLeft(-695980087 ^ var1, 13) + -27301742;
                        var45 = (int)(1456494415141202767L ^ var1 ^ -101186843156314692L);
                        var2 = (int)(-1297320206 + var1 ^ -5327952517863698184L ^ -5327952517863698184L);
                        var45 = Integer.rotateLeft(1276228288 ^ var1, 12) + 981615739;
                        continue;
                    }

                    if (var3 == 530126114) {
                        int var44 = (Integer.rotateLeft(178631772 ^ var1, 4) - 1315862111) * 178631773;

                        try {
                            if ((-8736361637781470041L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = -1297320206 + var1;
                        } catch (IllegalStateException var5) {
                            var2 = Integer.reverse(Integer.reverse(-1297320206 + var1));
                        }

                        var3 += 4;
                        continue;
                    }

                    int var43 = Integer.rotateRight(513181258 ^ var1, 6) + -1198005711;
                } else {
                    if (var3 == -351429256) {
                        int var51 = (Integer.rotateRight(115102450 ^ var1, 3) + -653546871) * 115102451;
                        var51 = (int)(-8648175702207325119L ^ var1 ^ -470228984972139994L);
                        var2 = -1297320206 + var1 ^ -1384332856 ^ -1384332856;
                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -12341412) {
                        int var49 = (Integer.rotateRight(-2090580257 ^ var1, 3) - -310234052) * -2090580257;
                        var2 = 170693676 + var1 + 1375498020 - 1375498020;
                        var49 = (Integer.rotateRight(-11450694 ^ var1, 18) + -281727039) * -11450693;

                        try {
                            var2 = -1297320206 + var1 + 445033824 - 445033824;
                        } catch (NoSuchElementException var7) {
                            var2 = (int)(-1297320206 + var1 ^ -4811263165607145609L ^ -4811263165607145609L);
                        }

                        var3 -= 4;
                        continue;
                    }
                }
            } else {
                if (var3 == -1811779694) {
                    int var58 = Integer.rotateLeft(1142610085 ^ var1, 11) - 1134418742;
                    var58 = (int)(-8743608280664446129L ^ var1 ^ 1171080051575791745L);
                    var58 = (int)(-4107923524146283474L ^ var1 ^ -8083018879955492822L);
                    var2 = Integer.reverse(Integer.reverse(-1394045862 + var1));
                    var58 = (int)(4294268929811503053L ^ var1 ^ 6979781595016059617L);
                    var2 = (int)(-1297320206 + var1 ^ 2463949396095822779L ^ 2463949396095822779L);
                    var3++;
                    continue;
                }

                if (var3 == -1807747221) {
                    int var57 = Integer.rotateLeft(1523696036 ^ var1, 14) - 63181335;

                    try {
                        var3--;
                        var2 = (int)(-1297320206 + var1 ^ 5483704801389035905L ^ 5483704801389035905L);
                    } catch (NoSuchElementException var8) {
                        var2 = -1297320206 + var1;
                    }

                    var3 += 3;
                    continue;
                }

                if (var3 == -1297320206) {
                    int var55 = (Integer.rotateLeft(-927006404 ^ var1, 12) - 1400817023) * -927006403;
                    if (this.id_8047 != Cls_221.id_4533) {
                        var2 = Integer.reverse(Integer.reverse(-674074982 + var1));
                        var55 = (Integer.rotateLeft(-1944057520 ^ var1, 4) + -62996501) * -1944057519;
                        var2 = 1850438663 + var1 ^ 1295138376 ^ 1295138376;
                        var3--;
                    } else {
                        try {
                            var3 -= 3;
                            if ((-5650213881679790647L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (int)(1704925517 + var1 ^ 7146503178116566303L ^ 7146503178116566303L);
                        } catch (IllegalArgumentException var9) {
                            var2 = 1704925517 + var1;
                        }

                        var3 += 4;
                    }
                    continue;
                }
            }

            int var53 = (Integer.rotateLeft(664040561 ^ var1, 7) + -816334614) * 664040561;
            var53 = (int)(-1934618969288414385L ^ var1 ^ 5325650707825059740L);
            var2 = -1297320206 + var1;
        }
    }

    private void id_9721(Cls_024 var1) {
        int var3 = -1944492257;
        var3 = Integer.rotateLeft(var3 * 370307189, 16) ^ 1429448389;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 17);
        int var4 = var3 ^ 1988424030;
        if ((var4 ^ var3) != 1988424030) {
            int var10000 = (-90335679 ^ var3) + 65121347;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            if (this.id_8047 == Cls_221.id_4534) {
                this.id_7226();
                this.id_9733();
                this.id_8047 = Cls_221.id_4533;
                this.id_9718 = -1;
            }

            boolean var2 = this.id_9716.id_1934() != -1 && Cls_119.id_0080(this.id_9716.id_1934());
            if (var2 && !this.id_9717 && this.id_8047 == Cls_221.id_4533 && mc.field_1755 == null) {
                this.id_9730();
            }

            this.id_9717 = var2;
        } else {
            this.id_9725(false);
        }
    }

    private static CallSite mmp4rna3dh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ cudncpet85mm ^ var1.hashCode() ^ var5 + y8t48de + var8 * -1572802523) + cudncpet85mm) ^ y8t48de
                );
            }

            String[] var9 = zps0orj4p3w6(new String(var7));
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

    private int id_9728(class_1792 var1) {
        int var2 = 0;
        int var3 = 0;
        int var6 = 0;
        int var4 = 176422865;
        var4 = Integer.rotateLeft(var4 * -292024397, 7) ^ 373727110;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 - -1572534084 ^ 181945414 ^ 181945414;

        while (true) {
            var6 = var4 - var5;
            switch (var6 & 15) {
                case 0:
                    if (var6 == -884821072) {
                        int var99 = (Integer.rotateRight(402969523 ^ var4, 6) + -319602200) * 402969523;
                        var99 = (int)(-6820738221037181769L ^ var4 ^ 4612626099565293438L);
                        var5 = (int)(var4 - 1110290109 ^ -886514443825140898L ^ -886514443825140898L);
                        var99 = (int)(-6382263723420255640L ^ var4 ^ -5432939930442079478L);
                        var5 = var4 - -1572534084 + 1838344633 - 1838344633;
                        var6 -= 4;
                        continue;
                    }
                case 1:
                case 3:
                case 5:
                case 6:
                default:
                    break;
                case 2:
                    if (var6 == -248310046) {
                        int var95 = Integer.rotateRight(589610090 ^ var4, 7) + 1171288081;
                        var5 = (int)(var4 - 2094373444 ^ 4663044157206357581L ^ 4663044157206357581L);
                        var95 = (Integer.rotateRight(2090500798 ^ var4, 18) - 454259773) * 2090500799;

                        try {
                            var6 -= 4;
                            if ((5541851318064517479L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = var4 - -1572534084 ^ 1191308727 ^ 1191308727;
                        } catch (ArithmeticException var10) {
                            var5 = Integer.reverse(Integer.reverse(var4 - -1572534084));
                        }

                        var6 -= 5;
                        continue;
                    }

                    if (var6 == 367458354) {
                        int var94 = Integer.rotateRight(1826174283 ^ var4, 16) + 850072400;

                        try {
                            var6 += 5;
                            if ((-3723252056894418373L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = (int)(var4 - -1572534084 ^ -1967426828331635733L ^ -1967426828331635733L);
                        } catch (IllegalStateException var11) {
                            var5 = var4 - -1572534084;
                        }
                        continue;
                    }

                    if (var6 == 1016562098) {
                        int var91 = Integer.rotateLeft(-316211704 ^ var4, 16) + -1139383757;
                        var5 = var4 - -1572534084 + -1981906234 - -1981906234;
                        var91 = Integer.rotateLeft(-678458003 ^ var4, 13) - 515882862;
                        var91 = (int)(1530418275548457807L ^ var4 ^ -4913283045001689173L);
                        var6 -= 5;
                        continue;
                    }
                    break;
                case 4:
                    if (var6 > -20695948) {
                        if (var6 == 366584980) {
                            int var84 = Integer.rotateLeft(267012 ^ var4, 3) - 81521847;
                            var5 = var4 - -1234525115;
                            var84 = Integer.rotateRight(573806819 ^ var4, 7) + 681386680;
                            var84 = (int)(1284994051493843602L ^ var4 ^ -7790946720610546053L);
                            var5 = var4 - -1572534084 ^ 1835271133 ^ 1835271133;
                            continue;
                        }

                        if (var6 == 727228852) {
                            int var81 = Integer.rotateLeft(1964750540 ^ var4, 17) - 850969071;
                            var5 = var4 - -317511837;
                            var81 = (Integer.rotateRight(-1328598345 ^ var4, 9) - 1836368740) * -1328598345;
                            var81 = (int)(4789233185609979694L ^ var4 ^ 8150003655252846908L);
                            var5 = var4 - -1572534084 ^ 931116769 ^ 931116769;
                            var6 -= 5;
                            continue;
                        }

                        int var80 = Integer.rotateLeft(-2088984980 ^ var4, 3) - -260780465;
                    } else {
                        if (var6 == -174050828) {
                            int var90 = (Integer.rotateRight(-360343106 ^ var4, 16) - 1787510077) * -360343105;

                            try {
                                var6 -= 4;
                                if ((7499727166449957301L ^ var4 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var5 = Integer.reverse(Integer.reverse(var4 - -1572534084));
                            } catch (ArithmeticException var7) {
                                var5 = var4 - -1572534084;
                            }

                            var6 -= 3;
                            continue;
                        }

                        if (var6 == -20695948) {
                            int var88 = (Integer.rotateRight(-2033269417 ^ var4, 3) - 1466401988) * -2033269417;
                            var5 = var4 - 158717553 ^ 387271400 ^ 387271400;
                            var88 = (Integer.rotateRight(761481498 ^ var4, 8) + -2090632863) * 761481499;

                            try {
                                var6 -= 4;
                                var5 = (int)(var4 - -1572534084 ^ -2043678578697924106L ^ -2043678578697924106L);
                            } catch (IllegalStateException var12) {
                                var5 = (int)(var4 - -1572534084 ^ -239993593442323483L ^ -239993593442323483L);
                            }

                            var6 += 4;
                            continue;
                        }

                        int var87 = (Integer.rotateLeft(-1956293616 ^ var4, 4) + -442315477) * -1956293615;
                    }
                    break;
                case 7:
                    if (var6 == 858868135) {
                        return var3;
                    }

                    if (var6 == 1530499703) {
                        int var79 = Integer.rotateLeft(1068115532 ^ var4, 10) - -1174912401;
                        var2++;

                        try {
                            if ((-278352782364445311L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = (int)(var4 - 1328448943 ^ 779606841846063967L ^ 779606841846063967L);
                        } catch (NoSuchElementException var17) {
                            var5 = var4 - 1328448943 ^ 1024615429 ^ 1024615429;
                        }

                        var6 -= 5;
                        continue;
                    }
                    break;
                case 8:
                    if (var6 == -380408776) {
                        int var78 = (Integer.rotateRight(1553511706 ^ var4, 14) + 987467105) * 1553511707;

                        try {
                            var5 = var4 - -1572534084 + -132542002 - -132542002;
                        } catch (ArithmeticException var9) {
                            var5 = var4 - -1572534084;
                        }

                        var6 += 4;
                        continue;
                    }
                    break;
                case 9:
                    if (var6 == -1339494455) {
                        int var76 = Integer.rotateLeft(1020305580 ^ var4, 10) - 1637946383;
                        if (!id_9734(mc.field_1724).method_5438(var2).method_31574(var1)) {
                            var76 = (int)(-8056854696070936738L ^ var4 ^ 7484524298914926001L);
                            var5 = var4 - 1530499703 + 2096889221 - 2096889221;
                            var6 -= 5;
                        } else {
                            try {
                                var6 -= 2;
                                var5 = Integer.reverse(Integer.reverse(var4 - -1483445701));
                            } catch (NoSuchElementException var14) {
                                var5 = var4 - -1483445701;
                            }

                            var6 -= 5;
                        }
                        continue;
                    }

                    if (var6 == -749242551) {
                        int var74 = Integer.rotateRight(-1269267642 ^ var4, 9) - -619346763;
                        var74 = (int)(-5122216994129771905L ^ var4 ^ -8583746085294908411L);
                        var5 = var4 - -1572534084 + 1686156496 - 1686156496;
                        var6 += 3;
                        continue;
                    }

                    int var72 = Integer.rotateLeft(-1277738943 ^ var4, 9) + -881957094;
                    var72 = (int)(8171199315945253711L ^ var4 ^ 2416325348543778586L);
                    break;
                case 10:
                    if (var6 == 1989694762) {
                        int var71 = Integer.rotateRight(166948487 ^ var4, 4) - 953680276;

                        try {
                            var6--;
                            if ((-5693986234960649365L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = (int)(var4 - -1572534084 ^ -9183565876029732379L ^ -9183565876029732379L);
                        } catch (IllegalArgumentException var8) {
                            var5 = var4 - -1572534084;
                        }

                        var6 -= 2;
                        continue;
                    }
                    break;
                case 11:
                    if (var6 == -1483445701) {
                        int var69 = (Integer.rotateRight(1823280819 ^ var4, 16) + 760375016) * 1823280819;
                        var3 = var2;
                        var5 = (int)(var4 - -644937885 ^ 1768664893763099503L ^ 1768664893763099503L);
                        var69 = Integer.rotateLeft(56434476 ^ var4, 3) - 1822713231;
                        var5 = var4 - 858868135;
                        var6 -= 4;
                        continue;
                    }

                    if (var6 == -1586320965) {
                        int var68 = (Integer.rotateRight(-1685679269 ^ var4, 6) + -643205312) * -1685679269;
                        var3 = -1;

                        try {
                            if ((-8034291526510268335L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.reverse(Integer.reverse(var4 - 858868135));
                        } catch (ArithmeticException var15) {
                            var5 = var4 - 858868135 + -805456415 - -805456415;
                        }

                        var6 += 4;
                        continue;
                    }
                    break;
                case 12:
                    if (var6 == -1572534084) {
                        int var65 = Integer.rotateLeft(446014273 ^ var4, 6) + 1014785050;
                        var65 = (int)(-2871311410530030769L ^ var4 ^ -1763015105656119905L);
                        var2 = 0;
                        var5 = var4 - 377487371 + -2079418376 - -2079418376;
                        var65 = (Integer.rotateRight(1533628243 ^ var4, 14) + 371079752) * 1533628243;
                        var5 = var4 - 1328448943 + 1643747454 - 1643747454;
                        var6 += 3;
                        continue;
                    }
                    break;
                case 13:
                    if (var6 == -1805989219) {
                        int var64 = Integer.rotateRight(584302850 ^ var4, 7) + 1006763641;
                        var3 = var2;

                        try {
                            if ((-3289310050589128417L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = var4 - 858868135 ^ -2073305830 ^ -2073305830;
                        } catch (UnsupportedOperationException var16) {
                            var5 = var4 - 858868135 + 1786910821 - 1786910821;
                        }
                        continue;
                    }
                    break;
                case 14:
                    if (var6 == -1120678242) {
                        int var61 = Integer.rotateLeft(2039382156 ^ var4, 18) - -1130418129;
                        var5 = Integer.reverse(Integer.reverse(var4 - -1011840519));
                        var61 = Integer.rotateLeft(2037068940 ^ var4, 18) - -1202127825;
                        var5 = Integer.reverse(Integer.reverse(var4 - -1572534084));
                        var61 = (Integer.rotateRight(-471608621 ^ var4, 15) + -1661720888) * -471608621;
                        var6++;
                        continue;
                    }
                    break;
                case 15:
                    if (var6 == -416251761) {
                        int var57 = (Integer.rotateLeft(-1124058920 ^ var4, 10) + -412843677) * -1124058919;
                        var5 = Integer.reverse(Integer.reverse(var4 - 928014546));
                        var57 = (Integer.rotateLeft(1016823352 ^ var4, 10) + 1529997315) * 1016823353;
                        var57 = (int)(7620791203792567511L ^ var4 ^ 505122546002787925L);
                        var5 = Integer.reverse(Integer.reverse(var4 - 1010256987));
                        var57 = (int)(8185929792298381991L ^ var4 ^ 8862002993842179813L);
                        var5 = (int)(var4 - -1572534084 ^ 3700687307742077508L ^ 3700687307742077508L);
                        var6 += 4;
                        continue;
                    }

                    if (var6 == 160353695) {
                        int var55 = Integer.rotateLeft(1851247361 ^ var4, 16) + 1627337818;
                        var55 = (int)(-5988268820478497969L ^ var4 ^ 3965563620359205915L);
                        var5 = var4 - -1572534084 ^ 1693222225 ^ 1693222225;
                        var6 += 5;
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(-807504783 ^ var4, 12) + 810399978) * -807504783;
                    var10000 = (int)(967388040598448975L ^ var4 ^ 5325650707825145608L);
                    if (var6 == 1328448943) {
                        var10000 = Integer.rotateLeft(21766060 ^ var4, 3) - 747992335;
                        if (var2 < (-1638084207 ^ -1638084171)) {
                            var5 = var4 - -1339494455;
                            var6 += 3;
                        } else {
                            try {
                                var5 = var4 - -1586320965 + 567830446 - 567830446;
                            } catch (NoSuchElementException var13) {
                                var5 = var4 - -1586320965 + 1224366530 - 1224366530;
                            }

                            var6 -= 3;
                        }
                        continue;
                    }
            }

            int var97 = (Integer.rotateLeft(-412829775 ^ var4, 15) + 160423338) * -412829775;
            var97 = (int)(2726394714173795151L ^ var4 ^ -3573462155858942339L);
            var5 = var4 - -1572534084 ^ 364063486 ^ 364063486;
        }
    }

    private void id_7226() {
        int var3 = -241513508;
        var3 = Integer.rotateLeft(var3 * 1479207357, 14) ^ 1124085010;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 18);
        int var4 = var3 ^ -1597972023;
        if ((var4 ^ var3) != -1597972023) {
            int var10000 = (1364863509 ^ var3) + 2066637252;
        }

        if (this.id_9718 >= 0 && this.id_9718 < id_2654(-400259677 ^ -400252509, 24) && mc.field_1724 != null && mc.field_1761 != null) {
            int var1 = this.id_9718 < id_9735(827609352 ^ 1901351178, 2) ? 1176889837 + -1176889801 + this.id_9718 : this.id_9718;
            int var2 = mc.field_1724.field_7512.field_7763;
            mc.field_1761.method_2906(var2, var1, 0, class_1713.field_7790, mc.field_1724);
            mc.field_1761.method_2906(var2, -1644489412 ^ -1644489414, 0, class_1713.field_7790, mc.field_1724);
            mc.field_1761.method_2906(var2, var1, 0, class_1713.field_7790, mc.field_1724);
        }
    }

    private void id_9731() {
        try {
            int var5 = -114639603;
            var5 = Integer.rotateLeft(var5 * -1797794077, 8) ^ 1539747006;
            var5 = System.identityHashCode(this) ^ var5;
            int var6 = var5 ^ -1452749342;
            if ((var6 ^ var5) != -1452749342) {
                int var10000 = (1346531567 ^ var5) - 907225883;
            }

            if ((795 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        id_9736(this);
        if (this.id_9719 != null) {
            for (class_304 var4 : this.id_9719) {
                Cls_546(var4, false);
            }
        }
    }

    private void id_9733() {
        int var7 = 748629391;
        var7 = Integer.rotateLeft(var7 * -1606239515, 18) ^ -1244136254;
        var7 = System.identityHashCode(this) ^ var7;
        int var8 = var7 ^ 2058185804;
        if ((var8 ^ var7) != 2058185804) {
            int var10000 = (1446134211 ^ var7) - -1464191683;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_9726();
        if (this.id_9719 != null && id_9474(mc) != null) {
            long var1 = Cls_162(mc).method_4490();

            for (class_304 var6 : this.id_9719) {
                id_9737(var6, id_9738(var1, id_9739(var6.method_1429())));
            }
        }
    }

    private void id_9725(boolean var1) {
        int var4 = 0;
        int var2 = 726567180;
        var2 = Integer.rotateLeft(var2 * 365532441, 3) ^ 1486682099;
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779;

        while (true) {
            var4 = var3 - -1570723779 ^ -1570723779 ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == -76601784) {
                        int var68 = (Integer.rotateRight(1075763578 ^ var2, 11) + -937822975) * 1075763579;
                        var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779 + 23758737 - 23758737;
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 1887167784) {
                        int var65 = Integer.rotateLeft(-355162715 ^ var2, 16) - 1948102198;
                        var65 = (int)(2911026957272804175L ^ var2 ^ -1567108521865380579L);
                        var3 = (var2 ^ 2092772071 ^ -1570723779) + -1570723779 + -1548283310 - -1548283310;
                        var65 = (Integer.rotateLeft(-1658660 ^ var2, 18) - 21826015) * -1658659;
                        var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779 ^ 1995040942 ^ 1995040942;
                        continue;
                    }

                    if (var4 == -307080696) {
                        int var64 = (Integer.rotateRight(1645005335 ^ var2, 15) - -471197692) * 1645005335;

                        try {
                            var4 += 4;
                            var3 = (int)((var2 ^ -757231642 ^ -1570723779) + -1570723779 ^ -5931845433416340179L ^ -5931845433416340179L);
                        } catch (ArithmeticException var10) {
                            var3 = (int)((var2 ^ -757231642 ^ -1570723779) + -1570723779 ^ -6723091448165273452L ^ -6723091448165273452L);
                        }

                        var4 -= 3;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == -437874093) {
                        int var59 = (Integer.rotateLeft(1137977593 ^ var2, 11) + 990811490) * 1137977593;
                        var59 = (int)(-9122455818152383665L ^ var2 ^ -1082971561923137764L);
                        var3 = (var2 ^ -1022186089 ^ -1570723779) + -1570723779 + 1374352566 - 1374352566;
                        var59 = Integer.rotateRight(-1793356858 ^ var2, 5) - 313756725;

                        try {
                            var4 += 2;
                            if ((3419515428001856875L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779 ^ -1878233518 ^ -1878233518;
                        } catch (IllegalStateException var7) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -757231642 ^ -1570723779) + -1570723779));
                        }

                        var4 -= 2;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -1627643916) {
                        int var58 = (Integer.rotateLeft(786475152 ^ var2, 8) + -1315829589) * 786475153;
                        return;
                    }
                    break;
                case 5:
                    if (var4 == 1198563445) {
                        int var53 = Integer.rotateLeft(-1263077503 ^ var2, 9) + -427452454;
                        var53 = (int)(8504020661039328079L ^ var2 ^ 5622888283231568345L);
                        var3 = (int)((var2 ^ -1580274762 ^ -1570723779) + -1570723779 ^ 6378448853407504452L ^ 6378448853407504452L);
                        var53 = Integer.rotateRight(-165992441 ^ var2, 17) - -777553900;
                        var53 = (int)(7132412488053204417L ^ var2 ^ 3155905421892741159L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 242396313 ^ -1570723779) + -1570723779));
                        var53 = (int)(6576900255824185823L ^ var2 ^ 5958072731057068890L);
                        var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779 ^ 2029240253 ^ 2029240253;
                        var4++;
                        continue;
                    }

                    if (var4 == -682620163) {
                        int var51 = (Integer.rotateRight(-2111600806 ^ var2, 3) + -961871071) * -2111600805;
                        var3 = (var2 ^ -1066458334 ^ -1570723779) + -1570723779 + 636036569 - 636036569;
                        var51 = Integer.rotateRight(1617673510 ^ var2, 15) - -1318484267;

                        try {
                            var4--;
                            if ((-5006851499936584249L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779;
                        } catch (NoSuchElementException var8) {
                            var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779 ^ 304290076 ^ 304290076;
                        }

                        var4 -= 5;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == -1438359242) {
                        int var50 = Integer.rotateRight(-339343613 ^ var2, 16) + -1856472936;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -757231642 ^ -1570723779) + -1570723779));
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == -757231642) {
                        int var47 = Integer.rotateRight(-1847846553 ^ var2, 5) - -1375423820;
                        this.id_8047 = Cls_221.id_4533;
                        this.id_9718 = -1;
                        if (!var1) {
                            try {
                                if ((-6800208001700219235L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = (var2 ^ -1627643916 ^ -1570723779) + -1570723779 + -839483049 - -839483049;
                            } catch (ArithmeticException var11) {
                                var3 = (var2 ^ -1627643916 ^ -1570723779) + -1570723779 + -192898955 - -192898955;
                            }

                            var4 -= 4;
                        } else {
                            var3 = (var2 ^ -1252732930 ^ -1570723779) + -1570723779 ^ -2082591455 ^ -2082591455;
                            var47 = (Integer.rotateLeft(-649651083 ^ var2, 14) - 1408897382) * -649651083;
                            var47 = (int)(2014712431293819727L ^ var2 ^ -7358737642663863750L);
                        }
                        continue;
                    }

                    if (var4 == 658918366) {
                        int var46 = (Integer.rotateLeft(837253816 ^ var2, 9) + 258308995) * 837253817;

                        try {
                            var4 += 3;
                            var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779;
                        } catch (IllegalArgumentException var9) {
                            var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779 + 698161435 - 698161435;
                        }

                        var4++;
                        continue;
                    }

                    if (var4 == -1252732930) {
                        int var44 = (Integer.rotateRight(488799071 ^ var2, 6) - -1953853508) * 488799071;
                        if (mc.field_1724 == null) {
                            try {
                                var4 += 5;
                                if ((-2961464051935278309L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = (var2 ^ -1627643916 ^ -1570723779) + -1570723779 + -1659103582 - -1659103582;
                            } catch (UnsupportedOperationException var12) {
                                var3 = (int)((var2 ^ -1627643916 ^ -1570723779) + -1570723779 ^ -6448702559777601786L ^ -6448702559777601786L);
                            }

                            var4 += 4;
                        } else {
                            var44 = (int)(-6406523243676521661L ^ var2 ^ 1687691467547534335L);
                            var3 = (var2 ^ -363621137 ^ -1570723779) + -1570723779 + -463928777 - -463928777;
                            var4 -= 4;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 530547207) {
                        int var42 = (Integer.rotateRight(-1946926057 ^ var2, 4) - -151921148) * -1946926057;
                        var3 = (var2 ^ -795077291 ^ -1570723779) + -1570723779;
                        var42 = Integer.rotateLeft(-1518775128 ^ var2, 7) + 235855763;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -757231642 ^ -1570723779) + -1570723779));
                        continue;
                    }

                    if (var4 == 813036687) {
                        int var39 = (Integer.rotateLeft(855922577 ^ var2, 9) + 837040586) * 855922577;
                        var39 = (int)(-1029360947009623217L ^ var2 ^ 1020209464058859196L);
                        var3 = (var2 ^ -40779933 ^ -1570723779) + -1570723779;
                        var39 = (Integer.rotateLeft(-1721013700 ^ var2, 6) - -1738572673) * -1721013699;

                        try {
                            if ((-8445472443438836839L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse((var2 ^ -757231642 ^ -1570723779) + -1570723779));
                        } catch (UnsupportedOperationException var6) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -757231642 ^ -1570723779) + -1570723779));
                        }

                        var4 -= 2;
                        continue;
                    }

                    if (var4 == -363621137) {
                        int var36 = Integer.rotateLeft(-1837176891 ^ var2, 5) - -1044664298;
                        var36 = (int)(5822109748452191055L ^ var2 ^ 7962508289650527305L);
                        this.id_9733();
                        var36 = (int)(-3262764270113392381L ^ var2 ^ 6281677776959309985L);
                        var3 = (var2 ^ -1627643916 ^ -1570723779) + -1570723779;
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -1929765089) {
                        int var10000 = Integer.rotateRight(1706142763 ^ var2, 15) + 1424062576;

                        try {
                            var4 += 3;
                            if ((-6061260227837175377L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse((var2 ^ -757231642 ^ -1570723779) + -1570723779));
                        } catch (IllegalStateException var5) {
                            var3 = (int)((var2 ^ -757231642 ^ -1570723779) + -1570723779 ^ -8610071267281867393L ^ -8610071267281867393L);
                        }

                        var4 -= 4;
                        continue;
                    }
            }

            int var62 = (Integer.rotateLeft(645447129 ^ var2, 7) + -1392731006) * 645447129;
            var62 = (int)(-1960732817124693169L ^ var2 ^ -2686253029267053499L);
            var3 = (var2 ^ -757231642 ^ -1570723779) + -1570723779 ^ 252823444 ^ 252823444;
        }
    }

    private static class_1799 id_9727(class_746 var0, class_1304 var1) {
        int var2 = id_9732.id_0539(1930011521);
        int var3 = var2 ^ -1691793890;
        if ((var3 ^ var2) != -1691793890) {
            int var10000 = (Integer.rotateRight(-400497249 ^ var2, 16) - 542731644) * -400497249;
        }

        return var0.method_6118(var1);
    }

    private static String id_9740(String var0, int var1, int var2, int var3) {
        int var6 = -2017959850;
        var6 = Integer.rotateLeft(var6 * 203952559, 22) ^ 2088237089;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 1021090770;
        if ((var7 ^ var6) != 1021090770) {
            int var10000 = (-1151009916 ^ var6) - -1342862231;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 431507820 ^ var2 ^ var5 * -364421819 ^ id_9421, 23) ^ id_9722);
        }

        return new String(var4);
    }

    private static int id_9739(class_306 var0) {
        int var1 = -1272528688;
        var1 = Integer.rotateLeft(var1 * -1967977721, 6) ^ 602804433;
        int var2 = var1 ^ 1250003218;
        if ((var2 ^ var1) != 1250003218) {
            int var10000 = (-22591038 ^ var1) + 710565516;
        }

        return var0.method_1444();
    }

    private static void Cls_546(class_304 var0, boolean var1) {
        int var2 = id_9732.id_0539(-1969539022);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 26);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ 1442057342;
        if ((var3 ^ var2) != 1442057342) {
            int var10000 = Integer.rotateLeft(-546360244 ^ var2, 14) - 315946095;
        }

        var0.method_23481((boolean)var1);
    }

    private static class_1041 Cls_162(class_310 var0) {
        int var1 = 656924430;
        var1 = Integer.rotateLeft(var1 * -1866571679, 13) ^ -1436491674;
        int var2 = var1 ^ -150047707;
        if ((var2 ^ var1) != -150047707) {
            int var10000 = (-802575573 ^ var1) - 329173223;
        }

        return var0.method_22683();
    }

    private static int id_2654(int var0, int var1) {
        int var2 = -37516369;
        var2 = Integer.rotateLeft(var2 * 876238967, 8) ^ 1623464014;
        var2 = Integer.rotateLeft(var0 ^ var2, 13);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -844090373;
        if ((var3 ^ var2) != -844090373) {
            int var10000 = (812890196 ^ var2) + 452572752;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_7163() {
        int var0 = id_9732.id_0539(1635568568);
        int var1 = var0 ^ 289427562;
        if ((var1 ^ var0) != 289427562) {
            int var10000 = (Integer.rotateRight(1883020242 ^ var0, 17) + -1682670167) * 1883020243;
        }

        return Cls_834.id_0661();
    }

    private static int id_9735(int var0, int var1) {
        int var2 = 103815624;
        var2 = Integer.rotateLeft(var2 * 618969801, 3) ^ -814300791;
        var2 = Integer.rotateRight(var1 ^ var2, 8);
        int var3 = var2 ^ 630473792;
        if ((var3 ^ var2) != 630473792) {
            int var10000 = (597974408 ^ var2) - -1464719505;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static void id_9736(ElytraSwapModule var0) {
        int var1 = id_9732.id_0539(1776148171);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1829362585;
        if ((var2 ^ var1) != -1829362585) {
            int var10000 = Integer.rotateLeft(-81003860 ^ var1, 18) - 1857092111;
        }

        var0.id_9726();
    }

    private static boolean id_9738(long var0, int var2) {
        int var3 = 249826935;
        var3 = Integer.rotateLeft(var3 * -1882598505, 26) ^ -903823761;
        var3 = Integer.rotateLeft(var2 ^ var3, 18);
        int var4 = var3 ^ -847534586;
        if ((var4 ^ var3) != -847534586) {
            int var10000 = (-1012946831 ^ var3) + -373380205;
        }

        return class_3675.method_15987(var0, var2);
    }

    private static String[] id_7214(String var0) {
        int var1 = -724702185;
        var1 = Integer.rotateLeft(var1 * -1543361607, 12) ^ -1778510746;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1280397930;
        if ((var2 ^ var1) != 1280397930) {
            int var10000 = (-1734558083 ^ var1) - 1841944268;
        }

        return var0.split("\u0004\u001d", -1);
    }

    private static void id_9724(ElytraSwapModule var0, boolean var1) {
        int var2 = 451896075;
        var2 = Integer.rotateLeft(var2 * 869172931, 10) ^ 1083778644;
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -950498053;
        if ((var3 ^ var2) != -950498053) {
            int var10000 = (-575148048 ^ var2) + -1340406374;
        }

        var0.id_9725((boolean)var1);
    }

    private static class_1041 id_9474(class_310 var0) {
        int var1 = -1117680135;
        var1 = Integer.rotateLeft(var1 * 1229479417, 7) ^ 1728504830;
        int var2 = var1 ^ 1496902194;
        if ((var2 ^ var1) != 1496902194) {
            int var10000 = (-463902773 ^ var1) + -556350750;
        }

        return var0.method_22683();
    }

    private static class_1661 id_9734(class_746 var0) {
        int var1 = id_9732.id_0539(1704670426);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1240142902;
        if ((var2 ^ var1) != -1240142902) {
            int var10000 = (Integer.rotateLeft(-745545968 ^ var1, 13) + -1563844053) * -745545967;
        }

        return var0.method_31548();
    }

    private static void id_9737(class_304 var0, boolean var1) {
        int var2 = id_9732.id_0539(-993353345);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ 364645844;
        if ((var3 ^ var2) != 364645844) {
            int var10000 = Integer.rotateRight(-780751701 ^ var2, 13) + 1639745520;
        }

        var0.method_23481((boolean)var1);
    }

    private static String[] zps0orj4p3w6(String var0) {
        return var0.split("\u0007\u0011", -1);
    }
}
