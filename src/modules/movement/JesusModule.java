package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_243;
import net.minecraft.class_746;

@ModuleInfo(name = "Jesus", category = ModuleCategory.id_2773, desc = "Walk on water and lava")
public class JesusModule extends ModuleBase {
    private static final float id_4680 = 0.44F;
    private final Cls_575 id_4681 = new Cls_575(this, "Mode");
    private final Cls_743 id_0064 = new Cls_743(this.id_4681, "Solid");
    private final Cls_743 id_4682 = new Cls_743(this.id_4681, "Dolphin");
    private final Cls_743 Cls_581 = new Cls_743(this.id_4681, "Bounce");
    private final Cls_743 Cls_589 = new Cls_743(this.id_4681, "MetaHvH");
    private final Cls_255<Cls_024> id_4683 = this::id_4684;
    private static final int id_4685 = 213388326;
    private static final int id_4686 = 259506200;
    private static final int id_4687 = -1244008461;
    private static final int id_4688 = -278814744;
    private static final int wry60pwprkr7 = 339849430;
    private static final int i9rmruk86rp = -504291154;



    private static void id_4689(double var0) {
        int var2 = -606451838;
        var2 = Integer.rotateLeft(var2 * 1250835557, 15) ^ 423260684;
        int var3 = var2 ^ 1714666712;
        if ((var3 ^ var2) != 1714666712) {
            int var10000 = (-1108739238 ^ var2) + 775443994;
        }

        id_0508.id_4690(var0);
    }

    private static CallSite qzmn7dtg65(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ wry60pwprkr7 ^ var1.hashCode() ^ var5 + i9rmruk86rp ^ var8 * 1287678039 ^ wry60pwprkr7, 24)
                        ^ i9rmruk86rp
                );
            }

            String[] var9 = p2mglt1ga(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static class_243 id_4691(class_746 var0) {
        int var1 = 1767307733;
        var1 = Integer.rotateLeft(var1 * -1494670685, 24) ^ 1343514141;
        int var2 = var1 ^ -729796514;
        if ((var2 ^ var1) != -729796514) {
            int var10000 = (-1109997173 ^ var1) - 2068358239;
        }

        return var0.method_18798();
    }

    private void id_4684(Cls_024 var1) {
        int var4 = 0;
        int var2 = -1951598463;
        var2 = Integer.rotateLeft(var2 * 1913967955, 4) ^ 1018621616;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 28);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 10);
        int var3 = 1924821373 * -412166273 + -1927864830 ^ var2 ^ 848060561 ^ 848060561;

        while (true) {
            var4 = ((var3 ^ var2) - -1927864830) * 1598613631;
            switch (var4 & 15) {
                case 1:
                    if (var4 == 1062965937) {
                        int var111 = Integer.rotateRight(1280446923 ^ var2, 12) + 1112393424;
                        var3 = -1745415331 * -412166273 + -1927864830 ^ var2 ^ -858170840 ^ -858170840;
                        var111 = (Integer.rotateLeft(-1700249287 ^ var2, 6) + -1094875870) * -1700249287;
                        var111 = (int)(6348649425859308367L ^ var2 ^ 2555936936992251364L);
                        var111 = (int)(-8835703904032542306L ^ var2 ^ 8163068463701206803L);
                        var3 = (int)(711830266 * -412166273 + -1927864830 ^ var2 ^ -2697106128332118065L ^ -2697106128332118065L);
                        var111 = (int)(-8620519060545502655L ^ var2 ^ 8817429960167046506L);
                        var3 = Integer.reverse(Integer.reverse(1924821373 * -412166273 + -1927864830 ^ var2));
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == 776383378) {
                        int var106 = (Integer.rotateRight(-1758549062 ^ var2, 5) + 1392798401) * -1758549061;
                        var3 = (416710585 * -412166273 + -1927864830 ^ var2) + -1004661545 - -1004661545;
                        var106 = Integer.rotateLeft(-1245715284 ^ var2, 9) - 110776335;
                        var3 = (int)(1924821373 * -412166273 + -1927864830 ^ var2 ^ 677021908643838060L ^ 677021908643838060L);
                        var106 = (Integer.rotateRight(2096969595 ^ var2, 18) + 654792480) * 2096969595;
                        var4 += 2;
                        continue;
                    }

                    if (var4 == 419924850) {
                        int var104 = (Integer.rotateRight(782304535 ^ var2, 8) - -1445118716) * 782304535;
                        var3 = (int)(2118763578 * -412166273 + -1927864830 ^ var2 ^ -5373885250457818817L ^ -5373885250457818817L);
                        var104 = Integer.rotateRight(1752767590 ^ var2, 16) - -1425535083;

                        try {
                            var4 += 4;
                            if ((4779887023339735077L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (int)(1924821373 * -412166273 + -1927864830 ^ var2 ^ -2583534878303745732L ^ -2583534878303745732L);
                        } catch (NoSuchElementException var11) {
                            var3 = (1924821373 * -412166273 + -1927864830 ^ var2) + 615083621 - 615083621;
                        }

                        var4 -= 4;
                        continue;
                    }

                    int var101 = (Integer.rotateLeft(558894101 ^ var2, 7) - 219092422) * 558894101;
                    var101 = (int)(-2025878589012645041L ^ var2 ^ -5106937828978693612L);
                    if (var4 == -1481393086) {
                        var101 = Integer.rotateRight(-1825526166 ^ var2, 5) + -683491823;

                        try {
                            var4 += 3;
                            if ((-6227493285858818477L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.reverse(Integer.reverse(1924821373 * -412166273 + -1927864830 ^ var2));
                        } catch (NoSuchElementException var7) {
                            var3 = 1924821373 * -412166273 + -1927864830 ^ var2;
                        }

                        var4 += 3;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == 470664707) {
                        int var100 = Integer.rotateRight(-721871666 ^ var2, 13) - -829940691;
                        this.id_4692();
                        return;
                    }
                    break;
                case 4:
                    if (var4 == -2060584156) {
                        int var97 = Integer.rotateLeft(-376670811 ^ var2, 16) - 1281351222;
                        var97 = (int)(3116169438736739151L ^ var2 ^ 5350420505775700908L);
                        var3 = Integer.reverse(Integer.reverse(1924821373 * -412166273 + -1927864830 ^ var2));
                        var97 = (Integer.rotateLeft(-1488343460 ^ var2, 7) - 1179237471) * -1488343459;
                        var4--;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == 283454597) {
                        int var96 = Integer.rotateLeft(-1367076576 ^ var2, 8) + 643543579;

                        try {
                            var4 -= 2;
                            if ((-721628897662514179L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = 1924821373 * -412166273 + -1927864830 ^ var2 ^ 1157446799 ^ 1157446799;
                        } catch (IllegalStateException var10) {
                            var3 = (1924821373 * -412166273 + -1927864830 ^ var2) + -1112950419 - -1112950419;
                        }
                        continue;
                    }

                    if (var4 == 2020547589) {
                        int var94 = (Integer.rotateLeft(-1870601071 ^ var2, 5) + -2080813878) * -1870601071;
                        var94 = (int)(5922878563208719183L ^ var2 ^ 7505392927472421301L);

                        try {
                            if ((542805944708543503L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (int)(1924821373 * -412166273 + -1927864830 ^ var2 ^ -4744229278572242275L ^ -4744229278572242275L);
                        } catch (UnsupportedOperationException var8) {
                            var3 = (int)(1924821373 * -412166273 + -1927864830 ^ var2 ^ -8001493907752649734L ^ -8001493907752649734L);
                        }
                        continue;
                    }

                    int var93 = Integer.rotateRight(282588463 ^ var2, 5) - 243552236;
                    break;
                case 6:
                    if (var4 == -1977143754) {
                        int var90 = Integer.rotateLeft(451966273 ^ var2, 6) + 1199297050;
                        var90 = (int)(-2863485086763521201L ^ var2 ^ 5442744298136673620L);
                        if (mc.field_1724.method_5799()) {
                            try {
                                if ((6872631992685719291L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = (-450407959 * -412166273 + -1927864830 ^ var2) + 991390043 - 991390043;
                            } catch (NoSuchElementException var12) {
                                var3 = -450407959 * -412166273 + -1927864830 ^ var2;
                            }

                            var4 -= 2;
                        } else {
                            var3 = (int)(513145785 * -412166273 + -1927864830 ^ var2 ^ 7982975406848346157L ^ 7982975406848346157L);
                            var90 = (Integer.rotateRight(1506012371 ^ var2, 14) + -485012280) * 1506012371;
                            var3 = (-194431622 * -412166273 + -1927864830 ^ var2) + -622033119 - -622033119;
                            var4 += 4;
                        }
                        continue;
                    }
                    break;
                case 8:
                    if (var4 == -1657041896) {
                        int var87 = (Integer.rotateRight(-1152921026 ^ var2, 10) - -1307568963) * -1152921025;
                        var3 = Integer.reverse(Integer.reverse(923415100 * -412166273 + -1927864830 ^ var2));
                        var87 = (Integer.rotateLeft(-1694488295 ^ var2, 6) + -916285118) * -1694488295;
                        var87 = (int)(6463377004586920783L ^ var2 ^ -920841975337771340L);
                        var3 = Integer.reverse(Integer.reverse(1924821373 * -412166273 + -1927864830 ^ var2));
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == 508120216) {
                        int var85 = Integer.rotateLeft(-1224124571 ^ var2, 9) - 780088438;
                        var85 = (int)(8483648480103164751L ^ var2 ^ 1135051254556870310L);
                        return;
                    }

                    int var83 = (Integer.rotateLeft(-1775381483 ^ var2, 5) - 870993350) * -1775381483;
                    var83 = (int)(6097726733368486735L ^ var2 ^ 657669694055580911L);
                    break;
                case 9:
                    if (var4 == -67188119) {
                        int var81 = (Integer.rotateRight(2038813559 ^ var2, 18) - -1148044636) * 2038813559;
                        if (this.id_0064.id_0328()) {
                            var3 = -1977143754 * -412166273 + -1927864830 ^ var2 ^ 794161633 ^ 794161633;
                            var4 += 3;
                        } else {
                            var3 = (int)(-1076139490 * -412166273 + -1927864830 ^ var2 ^ -5269200236462748644L ^ -5269200236462748644L);
                            var81 = (Integer.rotateLeft(-1734271112 ^ var2, 6) + 2145414851) * -1734271111;
                            var3 = -194431622 * -412166273 + -1927864830 ^ var2 ^ 508681521 ^ 508681521;
                            var4 -= 5;
                        }
                        continue;
                    }

                    if (var4 == -450407959) {
                        int var79 = Integer.rotateRight(-242068978 ^ var2, 17) - 1159040749;
                        if (!mc.field_1724.method_5869()) {
                            var79 = (int)(-2702622823855484577L ^ var2 ^ 5244565761134434605L);
                            var3 = Integer.reverse(Integer.reverse(446763019 * -412166273 + -1927864830 ^ var2));
                            var4 -= 5;
                        } else {
                            var3 = -194431622 * -412166273 + -1927864830 ^ var2 ^ 1356447171 ^ 1356447171;
                        }
                        continue;
                    }

                    int var78 = (Integer.rotateRight(2144418259 ^ var2, 18) + 2125701064) * 2144418259;
                    break;
                case 10:
                    if (var4 == -194431622) {
                        int var77 = Integer.rotateLeft(844154760 ^ var2, 9) + 472238259;
                        return;
                    }
                    break;
                case 11:
                    if (var4 == 541603899) {
                        int var75 = (Integer.rotateRight(-1927750829 ^ var2, 4) + 442510920) * -1927750829;
                        var3 = (1650450635 * -412166273 + -1927864830 ^ var2) + -1298199249 - -1298199249;
                        var75 = Integer.rotateRight(-667381626 ^ var2, 14) - 859250549;

                        try {
                            var4++;
                            if ((1522306461170722417L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.reverse(Integer.reverse(1924821373 * -412166273 + -1927864830 ^ var2));
                        } catch (ArithmeticException var6) {
                            var3 = (1924821373 * -412166273 + -1927864830 ^ var2) + -612314523 - -612314523;
                        }
                        continue;
                    }

                    if (var4 == 446763019) {
                        int var72 = Integer.rotateRight(1696308650 ^ var2, 15) + 1119205073;
                        mc.field_1724
                            .method_18800(
                                mc.field_1724.method_18798().field_1352,
                                Double.longBitsToDouble(4272447555087140177L ^ 356718902361529547L),
                                mc.field_1724.method_18798().field_1350
                            );
                        var72 = (int)(-4854704264667332981L ^ var2 ^ -4822702743738067824L);
                        var3 = (1320174146 * -412166273 + -1927864830 ^ var2) + -1111769372 - -1111769372;
                        var72 = (int)(-8928328889657379584L ^ var2 ^ -7697935401911671327L);
                        var3 = (-194431622 * -412166273 + -1927864830 ^ var2) + 1627519405 - 1627519405;
                        var4 -= 2;
                        continue;
                    }
                    break;
                case 12:
                    if (var4 == 881715580) {
                        int var69 = Integer.rotateRight(-259381009 ^ var2, 17) - 622367788;
                        var3 = 1036232774 * -412166273 + -1927864830 ^ var2 ^ -1674258789 ^ -1674258789;
                        var69 = Integer.rotateRight(166691814 ^ var2, 4) - 945723413;
                        var3 = Integer.reverse(Integer.reverse(931115769 * -412166273 + -1927864830 ^ var2));
                        var69 = (Integer.rotateRight(-2073373989 ^ var2, 3) + 223160256) * -2073373989;
                        var3 = 1924821373 * -412166273 + -1927864830 ^ var2;
                        var4 += 4;
                        continue;
                    }
                    break;
                case 13:
                    if (var4 == 1924821373) {
                        int var68 = Integer.rotateLeft(-622833308 ^ var2, 14) - -2054718889;
                        if (mc.field_1724 != null) {
                            try {
                                var4 += 3;
                                var3 = (-330157394 * -412166273 + -1927864830 ^ var2) + -1051341908 - -1051341908;
                            } catch (NoSuchElementException var14) {
                                var3 = Integer.reverse(Integer.reverse(-330157394 * -412166273 + -1927864830 ^ var2));
                            }
                        } else {
                            try {
                                var4++;
                                if ((1955786528978478043L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = Integer.reverse(Integer.reverse(508120216 * -412166273 + -1927864830 ^ var2));
                            } catch (IllegalArgumentException var13) {
                                var3 = 508120216 * -412166273 + -1927864830 ^ var2 ^ 1405910453 ^ 1405910453;
                            }

                            var4 += 4;
                        }
                        continue;
                    }
                    break;
                case 14:
                    if (var4 == -330157394) {
                        int var64 = (Integer.rotateLeft(-850644975 ^ var2, 12) + -526945974) * -850644975;
                        var64 = (int)(1152532467137440591L ^ var2 ^ -4528225276861500884L);
                        if (this.Cls_589.id_0328()) {
                            var64 = (int)(-7391591450009185134L ^ var2 ^ 7497066717366099718L);
                            var3 = 470664707 * -412166273 + -1927864830 ^ var2 ^ -587430803 ^ -587430803;
                            var4 += 4;
                        } else {
                            var3 = Integer.reverse(Integer.reverse(-1659944343 * -412166273 + -1927864830 ^ var2));
                            var64 = Integer.rotateLeft(1297306560 ^ var2, 12) + 1635042171;
                            var3 = -67188119 * -412166273 + -1927864830 ^ var2;
                        }
                        continue;
                    }
                    break;
                case 15:
                    if (var4 == 978293087) {
                        int var61 = (Integer.rotateLeft(44319961 ^ var2, 3) + 1447163266) * 44319961;
                        var61 = (int)(-4605235303298045105L ^ var2 ^ 2934239305691311612L);
                        var3 = (int)(713256920 * -412166273 + -1927864830 ^ var2 ^ 556525061262176729L ^ 556525061262176729L);
                        var61 = Integer.rotateRight(-759885657 ^ var2, 13) - -2008374412;

                        try {
                            if ((539690005186357989L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = 1924821373 * -412166273 + -1927864830 ^ var2;
                        } catch (IllegalArgumentException var9) {
                            var3 = (int)(1924821373 * -412166273 + -1927864830 ^ var2 ^ 6064937372103778251L ^ 6064937372103778251L);
                        }

                        var4 += 3;
                        continue;
                    }

                    if (var4 == 314985743) {
                        int var58 = Integer.rotateLeft(-1947682808 ^ var2, 4) + -175380429;
                        var3 = Integer.reverse(Integer.reverse(390039249 * -412166273 + -1927864830 ^ var2));
                        var58 = Integer.rotateLeft(350478373 ^ var2, 5) - -1946827850;
                        var58 = (int)(-3003533610824963249L ^ var2 ^ 7007745168647913843L);
                        var3 = 1924821373 * -412166273 + -1927864830 ^ var2;
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 2140457647) {
                        int var55 = (Integer.rotateRight(53197942 ^ var2, 3) - 1722380677) * 53197943;
                        if (mc.field_1724.method_5799()) {
                            var3 = (-54349920 * -412166273 + -1927864830 ^ var2) + 444524821 - 444524821;
                            var55 = (Integer.rotateRight(-1271292865 ^ var2, 9) - -682128676) * -1271292865;
                            var3 = -450407959 * -412166273 + -1927864830 ^ var2 ^ 1567318028 ^ 1567318028;
                        } else {
                            var3 = (int)(658643570 * -412166273 + -1927864830 ^ var2 ^ 6996035040442861231L ^ 6996035040442861231L);
                            var55 = Integer.rotateRight(1502700714 ^ var2, 14) + -587673647;
                            var3 = (int)(-194431622 * -412166273 + -1927864830 ^ var2 ^ 6115256243326437070L ^ 6115256243326437070L);
                            var4--;
                        }
                        continue;
                    }

                    if (var4 == 504439855) {
                        int var10000 = (Integer.rotateRight(276328731 ^ var2, 5) + 49500544) * 276328731;

                        try {
                            if ((7025027351990813429L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = 1924821373 * -412166273 + -1927864830 ^ var2;
                        } catch (ArithmeticException var5) {
                            var3 = (int)(1924821373 * -412166273 + -1927864830 ^ var2 ^ -6978875708940190528L ^ -6978875708940190528L);
                        }
                        continue;
                    }
            }

            int var109 = (Integer.rotateLeft(1807848121 ^ var2, 16) + 281961378) * 1807848121;
            var109 = (int)(-6236574520676390065L ^ var2 ^ -8901220515038298313L);
            var3 = 1924821373 * -412166273 + -1927864830 ^ var2 ^ -690162408 ^ -690162408;
        }
    }

    private static class_243 id_4693(class_746 var0) {
        int var1 = id_3435.id_4694(-331875147);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2071856646;
        if ((var2 ^ var1) != 2071856646) {
            int var10000 = (Integer.rotateRight(-1756759373 ^ var1, 5) + 1448278760) * -1756759373;
        }

        return var0.method_18798();
    }

    private boolean id_4695(String var1) {
        int var2 = -2036814843;
        var2 = Integer.rotateLeft(var2 * -1334904289, 7) ^ -1244177613;
        int var3 = var2 ^ -909662138;
        if ((var3 ^ var2) != -909662138) {
            int var10000 = (1331627075 ^ var2) + -471881096;
        }

        return var1.contains("Melon") || var1.contains("Slice") || id_4696(var1, "Ð›Ð¾Ð¼Ñ‚Ð¸Ðº Ð”Ñ‹Ð½Ð¸");
    }

    private static int id_4697(class_1293 var0) {
        int var1 = id_3435.id_4694(-266741555);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -746253969;
        if ((var2 ^ var1) != -746253969) {
            int var10000 = Integer.rotateRight(597477794 ^ var1, 7) + 1415186905;
        }

        return var0.method_5578();
    }

    private static String id_4698(String var0, int var1, int var2, int var3) {
        int var6 = -1624542291;
        var6 = Integer.rotateLeft(var6 * -119394381, 8) ^ -816552360;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var2 ^ var6;
        int var7 = var6 ^ -175944536;
        if ((var7 ^ var6) != -175944536) {
            int var10000 = (1789411077 ^ var6) + 752083624;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1772340292) + var2 ^ var5 * -679791803) ^ id_4685) + id_4686);
        }

        return new String(var4);
    }

    private void id_4692() {
        int var5 = -1947723508;
        var5 = Integer.rotateLeft(var5 * 1862370375, 5) ^ -1526886867;
        var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 13);
        int var6 = var5 ^ 730611988;
        if ((var6 ^ var5) != 730611988) {
            int var10000 = (-1604036584 ^ var5) + 1175933565;
        }

        if (mc.field_1724 != null && (mc.field_1724.method_5799() || mc.field_1724.method_5771())) {
            class_1293 var1 = mc.field_1724.method_6112(class_1294.field_5904);
            class_1293 var2 = mc.field_1724.method_6112(class_1294.field_5909);
            String var3 = mc.field_1724.method_6079().method_7964().getString();
            float var4;
            if (id_4699(this, var3) && var1 != null && id_4700(var1) == 2) {
                var4 = Float.intBitsToFloat(Integer.reverse(-603389614) ^ 1954332384);
            } else if (var1 != null) {
                if (var1.method_5578() == 2) {
                    var4 = Float.intBitsToFloat(-286879265 - -1343944536);
                } else if (id_4697(var1) == 1) {
                    var4 = id_4701(Integer.reverse(244054890) ^ 1748932318);
                } else {
                    var4 = Float.intBitsToFloat(-1103271258 + -2136744696) * (1.0F + Float.intBitsToFloat(-436644544 - -1473476493) * (var1.method_5578() + 1));
                }
            } else {
                var4 = Float.intBitsToFloat(745406225 ^ 318033839);
            }

            if (var2 != null) {
                var4 *= Float.intBitsToFloat(Integer.reverse(-264556215) ^ -1378531947);
            }

            id_4689(var4);
            if (!id_0508.id_4702()) {
                mc.field_1724.method_18800(0.0, mc.field_1724.method_18798().field_1351, 0.0);
            }

            id_4703(
                mc.field_1724,
                id_4691(mc.field_1724).field_1352,
                mc.field_1690.field_1903.method_1434()
                    ? id_4704(3428919690998086573L ^ 1154765346334737014L)
                    : Double.longBitsToDouble(6319455878135104302L ^ 7555814043598274004L),
                id_4693(mc.field_1724).field_1350
            );
        }
    }

    private static boolean id_4699(JesusModule var0, String var1) {
        int var2 = -307132374;
        var2 = Integer.rotateLeft(var2 * -2016628659, 27) ^ 789847743;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 28);
        int var3 = var2 ^ 599181783;
        if ((var3 ^ var2) != 599181783) {
            int var10000 = (-838385155 ^ var2) + -1722799122;
        }

        return var0.id_4695(var1);
    }

    private static CallSite id_4705(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 688886636;
            var15 = Integer.rotateLeft(var15 * -908516479, 9) ^ 1032914061;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = var4 ^ var15;
            int var16 = var15 ^ -920744808;
            if ((var16 ^ var15) != -920744808) {
                int var10000 = (-535748620 ^ var15) + -1260164759;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_4687 ^ var1.hashCode() ^ var5 + id_4688 ^ var8 * -149055853 ^ id_4687, 27) ^ id_4688);
            }

            String[] var9 = Cls_425(new String(var7));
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

    private static int id_4700(class_1293 var0) {
        int var1 = id_3435.id_4694(178372463);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1116954537;
        if ((var2 ^ var1) != -1116954537) {
            int var10000 = (Integer.rotateLeft(-1211293896 ^ var1, 9) + 1177839363) * -1211293895;
        }

        return var0.method_5578();
    }

    private static float id_4701(int var0) {
        int var1 = id_3435.id_4694(439956194);
        int var2 = var1 ^ -638960214;
        if ((var2 ^ var1) != -638960214) {
            int var10000 = Integer.rotateLeft(-1009578168 ^ var1, 11) + -1158907661;
        }

        return Float.intBitsToFloat(var0);
    }

    private static double id_4704(long var0) {
        int var2 = id_3435.id_4694(1648470082);
        int var3 = var2 ^ -1931339811;
        if ((var3 ^ var2) != -1931339811) {
            int var10000 = (Integer.rotateRight(-291258465 ^ var2, 16) - -365833348) * -291258465;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] Cls_425(String var0) {
        int var1 = 1200123133;
        var1 = Integer.rotateLeft(var1 * 1054695375, 16) ^ 2035411422;
        int var2 = var1 ^ -1387039057;
        if ((var2 ^ var1) != -1387039057) {
            int var10000 = (-354739630 ^ var1) + -1217598;
        }

        return var0.split("\u0001\u0016", -1);
    }

    private static String[] p2mglt1ga(String var0) {
        return var0.split("\b\u0019", -1);
    }

    private static boolean id_4696(String var0, CharSequence var1) {
        int var2 = -129413071;
        var2 = Integer.rotateLeft(var2 * -2115148587, 18) ^ -62267895;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 92535290;
        if ((var3 ^ var2) != 92535290) {
            int var10000 = (-37049909 ^ var2) - -1270733888;
        }

        return var0.contains(var1);
    }

    private static void id_4703(class_746 var0, double var1, double var3, double var5) {
        int var7 = -279457586;
        var7 = Integer.rotateLeft(var7 * 794582103, 13) ^ -354181230;
        var7 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var7;
        var7 = (int)Double.doubleToLongBits(var1) ^ var7;
        int var8 = var7 ^ 1154671619;
        if ((var8 ^ var7) != 1154671619) {
            int var10000 = (-1417333555 ^ var7) - 1044966352;
        }

        var0.method_18800(var1, var3, var5);
    }
}
