package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1661;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;

@ModuleInfo(name = "AutoTool", category = ModuleCategory.id_2774, desc = "Automatically equips the best tool for breaking blocks")
public class AutoToolModule extends ModuleBase {
    private final Cls_214 id_7321 = new Cls_214(this, "ReturnToSlot").id_0305(true);
    private int id_7322 = -1;
    private int id_7323 = -1;
    private boolean id_3346 = false;
    private final Cls_255<Cls_024> id_0758 = this::Cls_639;
    private static final int id_7324 = 1909725920;
    private static final int id_6416 = -755395631;
    private static final int id_4668 = 266147478;
    private static final int id_7325 = -2069303719;
    private static final int nmsupnlzoi = -285123732;
    private static final int jwamxdjr1 = -342823065;



    @Override
    public void nc() {
        int var1 = 392290096;
        var1 = Integer.rotateLeft(var1 * -145926441, 19) ^ 1770530670;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2030091280;
        if ((var2 ^ var1) != 2030091280) {
            int var10000 = (1851876128 ^ var1) + -26976507;
        }

        id_7326(this);
    }

    private static String[] zm0r0lxfz(String var0) {
        return var0.split("\b\u001e", -1);
    }

    private static String[] id_7327(String var0) {
        int var1 = 2066854398;
        var1 = Integer.rotateLeft(var1 * -1141507547, 5) ^ -1190043602;
        int var2 = var1 ^ 328760385;
        if ((var2 ^ var1) != 328760385) {
            int var10000 = (1755958719 ^ var1) + -353737700;
        }

        return var0.split("\u0001\u001a", -1);
    }

    private int id_7328() {
        try {
            int var7 = 454551893;
            var7 = Integer.rotateLeft(var7 * -398467943, 12) ^ -1005638152;
            int var8 = var7 ^ -1445920225;
            if ((var8 ^ var7) != -1445920225) {
                int var10000 = (-1295586486 ^ var7) + -1722504192;
            }

            if ((450 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (mc.field_1765 instanceof class_3965 var1) {
            class_2248 var10 = id_7329(mc.field_1687, var1.method_17777()).method_26204();
            int var3 = mc.field_1724.method_31548().field_7545;
            float var4 = 1.0F;

            for (int var5 = 0; var5 < Integer.rotateLeft(2037370097 ^ 1567608049, 6); var5++) {
                float var6 = id_7330(mc.field_1724).method_5438(var5).method_7924(var10.method_9564());
                if (var6 > var4) {
                    var4 = var6;
                    var3 = var5;
                }
            }

            return var3;
        } else {
            int var12 = mc.field_1724.method_31548().field_7545;
            if (Cls_834.id_0661() == 0) {
                var12 ^= 51797;
            }

            return var12;
        }
    }

    private static CallSite id_7331(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1128479218;
            var15 = Integer.rotateLeft(var15 * 807017045, 12) ^ 1884119528;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 2);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 22);
            int var16 = var15 ^ -10840602;
            if ((var16 ^ var15) != -10840602) {
                int var10000 = (-1139168236 ^ var15) + 631839023;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_4668 ^ var1.hashCode()) + var5 + id_7325 + var8 ^ id_4668, 19) + id_7325);
            }

            String[] var9 = id_7327(new String(var7));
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

    private void Cls_639(Cls_024 var1) {
        boolean var2 = false;
        int var3 = 0;
        int var4 = 0;
        int var7 = 0;
        int var5 = 961674859;
        var5 = Integer.rotateLeft(var5 * 102362189, 21) ^ -1008504267;
        var5 = System.identityHashCode(this) ^ var5;
        int var6 = var5 ^ 1348927841 ^ -1663415833 ^ -1663415833;

        while (true) {
            var7 = var6 ^ var5;
            if (var7 > 168686003) {
                if (var7 > 980944491) {
                    if (var7 > 1550931521) {
                        if (var7 > 1604875060) {
                            if (var7 == 1631617710) {
                                int var81 = Integer.rotateRight(-1972586165 ^ var5, 4) + -947384496;
                                var6 = (int)(var5 ^ 1140189289 ^ 3416392861954874431L ^ 3416392861954874431L);
                                var81 = (Integer.rotateRight(778030587 ^ var5, 8) + -1577611104) * 778030587;
                                var6 = (int)(var5 ^ 1348927841 ^ -5625341186749625475L ^ -5625341186749625475L);
                                continue;
                            }

                            if (var7 == 1792906155) {
                                int var78 = (Integer.rotateLeft(-842945328 ^ var5, 12) + -288256917) * -842945327;
                                this.id_7322 = var3;
                                this.id_7323 = var3;
                                var6 = var5 ^ 254715713 ^ 122977994 ^ 122977994;
                                var78 = (Integer.rotateLeft(-1646997803 ^ var5, 6) - 555920134) * -1646997803;
                                var78 = (int)(6874288431444585295L ^ var5 ^ 4368635787008873245L);
                                var7--;
                                continue;
                            }

                            if (var7 == 2140761043) {
                                int var10000 = (Integer.rotateRight(-599861386 ^ var5, 14) - -1342589307) * -599861385;
                                var6 = var5 ^ -976717482 ^ 1325605496 ^ 1325605496;
                                var10000 = Integer.rotateLeft(1155321292 ^ var5, 11) - 1528466159;

                                try {
                                    var7 -= 3;
                                    var6 = (var5 ^ 1348927841) + -1617422447 - -1617422447;
                                } catch (NoSuchElementException var8) {
                                    var6 = var5 ^ 1348927841;
                                }

                                var7 -= 3;
                                continue;
                            }
                        } else {
                            if (var7 == 1588472124) {
                                int var85 = (Integer.rotateRight(1164483447 ^ var5, 11) - 1812492964) * 1164483447;
                                var85 = (int)(4460703974660121615L ^ var5 ^ -4020607088522045922L);
                                var6 = var5 ^ 1348927841 ^ -463794599 ^ -463794599;
                                continue;
                            }

                            if (var7 == 1604875060) {
                                int var83 = Integer.rotateRight(-258974554 ^ var5, 17) - 634967893;
                                if (!this.id_3346) {
                                    var6 = Integer.reverse(Integer.reverse(var5 ^ -1591769878));
                                    var83 = (Integer.rotateLeft(1919430812 ^ var5, 17) - -553942497) * 1919430813;
                                    var7 += 5;
                                } else {
                                    try {
                                        var7 += 3;
                                        if ((-5351699142929283949L ^ var5 | 1L) == 0L) {
                                            throw new NoSuchElementException();
                                        }

                                        var6 = var5 ^ -1157710422 ^ -96370834 ^ -96370834;
                                    } catch (NoSuchElementException var21) {
                                        var6 = (int)(var5 ^ -1157710422 ^ 6725696760668263573L ^ 6725696760668263573L);
                                    }
                                }
                                continue;
                            }
                        }
                    } else if (var7 > 1333190864) {
                        if (var7 == 1348927841) {
                            int var89 = (Integer.rotateLeft(-1085027436 ^ var5, 10) - 797132327) * -1085027435;
                            if (mc.field_1724 != null) {
                                var89 = (int)(6504407981980632479L ^ var5 ^ 7224579625947044185L);
                                var6 = (var5 ^ 905971777) + 1726806376 - 1726806376;
                            } else {
                                var6 = Integer.reverse(Integer.reverse(var5 ^ -1302754161));
                                var89 = Integer.rotateRight(236685382 ^ var5, 4) - -1179443275;
                                var7 += 3;
                            }
                            continue;
                        }

                        if (var7 == 1550931521) {
                            int var87 = Integer.rotateRight(-798982782 ^ var5, 13) + 1074582009;
                            var6 = Integer.reverse(Integer.reverse(var5 ^ 1226035977));
                            var87 = Integer.rotateRight(-900626929 ^ var5, 12) - -2076386548;
                            var6 = var5 ^ 1348927841;
                            continue;
                        }
                    } else {
                        if (var7 == 1083539139) {
                            int var95 = (Integer.rotateLeft(-1801782571 ^ var5, 5) - 52559622) * -1801782571;
                            var95 = (int)(6208305442407639887L ^ var5 ^ 6098018043919139201L);
                            if (var4 != var3) {
                                try {
                                    var7 += 3;
                                    if ((-2806709649716280909L ^ var5 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var6 = var5 ^ -478567663 ^ -708816791 ^ -708816791;
                                } catch (ArithmeticException var18) {
                                    var6 = var5 ^ -478567663;
                                }

                                var7 -= 2;
                            } else {
                                var6 = Integer.reverse(Integer.reverse(var5 ^ 1444561903));
                                var95 = (Integer.rotateLeft(1566854644 ^ var5, 14) - 1401098183) * 1566854645;
                                var6 = var5 ^ 155373993;
                            }
                            continue;
                        }

                        if (var7 == 1333190864) {
                            int var92 = Integer.rotateRight(1238282506 ^ var5, 12) + -194703503;
                            if (var3 != this.id_7323) {
                                var6 = (int)(var5 ^ -908220074 ^ 8937340628877002203L ^ 8937340628877002203L);
                                var92 = Integer.rotateLeft(120287809 ^ var5, 3) + -492800742;
                                var92 = (int)(-4208089950998697137L ^ var5 ^ 5010398733909108450L);
                                var6 = Integer.reverse(Integer.reverse(var5 ^ -1591769878));
                                var7 -= 5;
                            } else {
                                try {
                                    var7 += 4;
                                    var6 = (var5 ^ -1850967340) + 668202302 - 668202302;
                                } catch (IllegalStateException var19) {
                                    var6 = Integer.reverse(Integer.reverse(var5 ^ -1850967340));
                                }

                                var7 += 5;
                            }
                            continue;
                        }
                    }
                } else if (var7 > 603155371) {
                    if (var7 > 613279449) {
                        if (var7 == 791984107) {
                            int var103 = Integer.rotateRight(-407806686 ^ var5, 15) + 316139097;
                            this.id_3346 = false;
                            return;
                        }

                        if (var7 == 905971777) {
                            int var100 = (Integer.rotateLeft(-285697539 ^ var5, 16) - -193444642) * -285697539;
                            var100 = (int)(3191424584386931535L ^ var5 ^ -7858637201301965499L);
                            if (mc.field_1687 == null) {
                                try {
                                    if ((6502862884276647555L ^ var5 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var6 = (var5 ^ -1302754161) + 1601596297 - 1601596297;
                                } catch (ArithmeticException var16) {
                                    var6 = Integer.reverse(Integer.reverse(var5 ^ -1302754161));
                                }

                                var7 -= 3;
                            } else {
                                var6 = (int)(var5 ^ -1706355634 ^ 790309894603832009L ^ 790309894603832009L);
                                var100 = Integer.rotateLeft(1197228584 ^ var5, 11) + -1467375085;
                                var7 -= 2;
                            }
                            continue;
                        }

                        if (var7 == 980944491) {
                            int var98 = Integer.rotateLeft(-1129329024 ^ var5, 10) + -576216901;
                            var4 = this.id_7328();
                            if (var4 != -1) {
                                try {
                                    var6 = (var5 ^ 1083539139) + -308373976 - -308373976;
                                } catch (UnsupportedOperationException var17) {
                                    var6 = (var5 ^ 1083539139) + -96408380 - -96408380;
                                }

                                var7 += 2;
                            } else {
                                var6 = (var5 ^ -1560016827) + -1337093244 - -1337093244;
                                var98 = (Integer.rotateRight(-443927682 ^ var5, 15) - -803611779) * -443927681;
                                var6 = (var5 ^ 155373993) + 2139278642 - 2139278642;
                            }
                            continue;
                        }
                    } else {
                        if (var7 == 607834971) {
                            int var109 = Integer.rotateRight(710380782 ^ var5, 8) - 620212237;
                            var109 = (int)(-717911491654522390L ^ var5 ^ 1435050923351228867L);
                            var6 = var5 ^ 1348927841;
                            var7 -= 3;
                            continue;
                        }

                        if (var7 == 613279449) {
                            int var106 = Integer.rotateRight(-558702650 ^ var5, 14) - -66668491;
                            if (this.id_7322 != -1) {
                                var6 = (var5 ^ -1321751006) + 246724864 - 246724864;
                                var106 = (Integer.rotateLeft(-1417135332 ^ var5, 8) - -908277857) * -1417135331;
                                var6 = (var5 ^ 1333190864) + -1876000728 - -1876000728;
                                var7--;
                            } else {
                                var106 = (int)(-6241823975972241153L ^ var5 ^ -3376292470284812528L);
                                var6 = var5 ^ -1591769878;
                                var7 += 4;
                            }
                            continue;
                        }

                        int var104 = Integer.rotateLeft(-1811976019 ^ var5, 5) - -263437266;
                        var104 = (int)(5858583401003805519L ^ var5 ^ 4634348165023731530L);
                    }
                } else if (var7 > 254715713) {
                    if (var7 == 397849615) {
                        int var115 = (Integer.rotateLeft(1206268913 ^ var5, 11) + -1187124886) * 1206268913;
                        var115 = (int)(-8839266668454286513L ^ var5 ^ -4113894111143483528L);
                        var6 = var5 ^ 1989697106 ^ 29605111 ^ 29605111;
                        var115 = (Integer.rotateRight(797756346 ^ var5, 8) + -966112575) * 797756347;

                        try {
                            if ((-1033249115781534391L ^ var5 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var6 = (var5 ^ 1348927841) + -1894179871 - -1894179871;
                        } catch (ArithmeticException var10) {
                            var6 = (var5 ^ 1348927841) + -42776393 - -42776393;
                        }

                        var7 += 3;
                        continue;
                    }

                    if (var7 == 603155371) {
                        int var112 = Integer.rotateRight(1186075339 ^ var5, 11) + -1813125680;
                        var2 = mc.field_1761.method_2923();
                        var3 = mc.field_1724.method_31548().field_7545;
                        if (!var2) {
                            var6 = (int)(var5 ^ 768153905 ^ -6745699821775330755L ^ -6745699821775330755L);
                            var112 = Integer.rotateRight(112320815 ^ var5, 3) - -739777556;
                            var6 = (var5 ^ 254715713) + -1706323959 - -1706323959;
                            var7 -= 4;
                        } else {
                            var6 = (int)(var5 ^ -264020875 ^ 6373071019006781384L ^ 6373071019006781384L);
                            var112 = (Integer.rotateLeft(-1895979632 ^ var5, 4) + 1427418027) * -1895979631;
                            var6 = (var5 ^ -595440952) + -1604691538 - -1604691538;
                        }
                        continue;
                    }

                    int var111 = (Integer.rotateRight(-1154669893 ^ var5, 10) + -1361783840) * -1154669893;
                } else {
                    if (var7 == 180868525) {
                        int var121 = (Integer.rotateRight(-920595561 ^ var5, 12) - 1599553156) * -920595561;
                        if (!mc.field_1724.method_7337()) {
                            var6 = Integer.reverse(Integer.reverse(var5 ^ 603155371));
                            var7 += 3;
                        } else {
                            var6 = var5 ^ 180310004;
                            var121 = Integer.rotateRight(-1277140573 ^ var5, 9) + -863407624;
                            var6 = (int)(var5 ^ -1302754161 ^ -2485477248100677788L ^ -2485477248100677788L);
                            var7 -= 4;
                        }
                        continue;
                    }

                    if (var7 == 254715713) {
                        int var119 = (Integer.rotateRight(1000589438 ^ var5, 10) - 1026745981) * 1000589439;
                        if (!var2) {
                            var6 = (int)(var5 ^ 1604875060 ^ -2411611367367440923L ^ -2411611367367440923L);
                            var119 = Integer.rotateLeft(813167144 ^ var5, 9) + -488377837;
                            var7 -= 5;
                        } else {
                            try {
                                var7++;
                                if ((-5249615305920715353L ^ var5 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var6 = (var5 ^ -1591769878) + -1216002572 - -1216002572;
                            } catch (ArithmeticException var12) {
                                var6 = (int)(var5 ^ -1591769878 ^ -776729278895225595L ^ -776729278895225595L);
                            }

                            var7 += 3;
                        }
                        continue;
                    }

                    int var118 = (Integer.rotateLeft(-1991219304 ^ var5, 4) + -1525011805) * -1991219303;
                }
            } else if (var7 > -788060371) {
                if (var7 > -356194264) {
                    if (var7 > -275051314) {
                        if (var7 == 108831870) {
                            int var125 = Integer.rotateLeft(131651661 ^ var5, 3) - -140521330;
                            var125 = (int)(-4221431476629738673L ^ var5 ^ 1265655643750541061L);
                            var125 = (int)(1503920891165060026L ^ var5 ^ -190561932186254225L);
                            var6 = (var5 ^ 1226501769) + -680871034 - -680871034;
                            var125 = (int)(-2888527736343973568L ^ var5 ^ 4311934987787436546L);
                            var6 = (int)(var5 ^ 1348927841 ^ 1279450189256677783L ^ 1279450189256677783L);
                            var7 -= 3;
                            continue;
                        }

                        if (var7 == 155373993) {
                            int var124 = (Integer.rotateRight(-1534864737 ^ var5, 7) - -262922116) * -1534864737;
                            this.id_3346 = true;
                            return;
                        }

                        if (var7 == 168686003) {
                            int var123 = Integer.rotateLeft(-771215100 ^ var5, 13) - 1935380151;
                            this.id_3346 = false;
                            return;
                        }
                    } else {
                        if (var7 == -342873611) {
                            int var132 = (Integer.rotateRight(878741043 ^ var5, 9) + 1544413032) * 878741043;
                            mc.field_1724.method_31548().field_7545 = this.id_7322;
                            this.id_7154();
                            this.id_3346 = false;
                            return;
                        }

                        if (var7 == -275051314) {
                            int var129 = (Integer.rotateLeft(-485863816 ^ var5, 15) + -2103631933) * -485863815;
                            var129 = (int)(-5733454215105847130L ^ var5 ^ -6414896086411195124L);
                            var6 = Integer.reverse(Integer.reverse(var5 ^ -1759938945));
                            var129 = (int)(1902283748198891325L ^ var5 ^ 8398032955781257501L);
                            var6 = var5 ^ 1348927841;
                            continue;
                        }
                    }
                } else if (var7 > -595440952) {
                    if (var7 == -478567663) {
                        int var134 = Integer.rotateLeft(-497717435 ^ var5, 15) - 1823873174;
                        var134 = (int)(2371076450642357071L ^ var5 ^ 9187487388295359518L);
                        mc.field_1724.method_31548().field_7545 = var4;
                        this.id_7323 = var4;
                        var6 = (var5 ^ -1419074047) + -396304416 - -396304416;
                        var134 = Integer.rotateLeft(-797891667 ^ var5, 13) - 1108406574;
                        var134 = (int)(1352079963424353103L ^ var5 ^ -1850835298389751722L);
                        var6 = var5 ^ 155373993 ^ -1258796746 ^ -1258796746;
                        var7 -= 2;
                        continue;
                    }

                    if (var7 == -356194264) {
                        int var133 = (Integer.rotateRight(-1424952138 ^ var5, 8) - -1150598843) * -1424952137;

                        try {
                            var6 = var5 ^ 1348927841;
                        } catch (NoSuchElementException var11) {
                            var6 = (var5 ^ 1348927841) + 1763107478 - 1763107478;
                        }

                        var7 -= 2;
                        continue;
                    }
                } else {
                    if (var7 == -761760085) {
                        int var143 = Integer.rotateLeft(-951033536 ^ var5, 11) + 655975931;
                        var6 = (var5 ^ -127606036) + -548392720 - -548392720;
                        var143 = Integer.rotateRight(218988295 ^ var5, 4) - -1728052972;
                        var6 = (var5 ^ -850387087) + -545071339 - -545071339;
                        var143 = (Integer.rotateLeft(-994278279 ^ var5, 11) + -684611102) * -994278279;
                        var143 = (int)(436332686115924815L ^ var5 ^ -6199060738615959091L);
                        var6 = (var5 ^ 1348927841) + 1110828612 - 1110828612;
                        var7 -= 5;
                        continue;
                    }

                    if (var7 == -595440952) {
                        int var140 = Integer.rotateRight(-1506267542 ^ var5, 7) + 623590929;
                        if (!this.id_3346) {
                            var140 = (int)(-4631771885224986725L ^ var5 ^ -5371204770540236128L);
                            var6 = (int)(var5 ^ 871021628 ^ 7240211600843517625L ^ 7240211600843517625L);
                            var140 = (int)(680099259912819107L ^ var5 ^ -7482710389036040399L);
                            var6 = var5 ^ 1792906155;
                        } else {
                            try {
                                var7 -= 2;
                                var6 = var5 ^ 254715713;
                            } catch (ArithmeticException var20) {
                                var6 = Integer.reverse(Integer.reverse(var5 ^ 254715713));
                            }

                            var7--;
                        }
                        continue;
                    }

                    int var138 = (Integer.rotateLeft(-73195587 ^ var5, 18) - 2099148574) * -73195587;
                    var138 = (int)(4112263098748169039L ^ var5 ^ -7029974869865799694L);
                }
            } else if (var7 > -1302754161) {
                if (var7 > -1138469100) {
                    if (var7 == -998896301) {
                        int var151 = (Integer.rotateRight(780248791 ^ var5, 8) - -1508846780) * 780248791;
                        var6 = var5 ^ -834189795 ^ -2106363783 ^ -2106363783;
                        var151 = (Integer.rotateRight(688840731 ^ var5, 8) + -47529344) * 688840731;
                        var151 = (int)(7894016170627425112L ^ var5 ^ -6434299799413492021L);
                        var6 = (var5 ^ 861005267) + -707480837 - -707480837;
                        var151 = (int)(8832948630914408458L ^ var5 ^ 2487954474722875640L);
                        var6 = var5 ^ 1348927841;
                        continue;
                    }

                    if (var7 == -788060371) {
                        int var148 = (Integer.rotateRight(1594111899 ^ var5, 14) + -2048894208) * 1594111899;
                        var6 = var5 ^ -491853798;
                        var148 = (Integer.rotateRight(310084443 ^ var5, 5) + 1095927616) * 310084443;
                        var6 = Integer.reverse(Integer.reverse(var5 ^ 1348927841));
                        var148 = Integer.rotateRight(1816844327 ^ var5, 16) - 560843764;
                        continue;
                    }

                    int var147 = Integer.rotateRight(121726347 ^ var5, 3) + -448206064;
                } else {
                    if (var7 == -1157710422) {
                        int var159 = (Integer.rotateLeft(-871524195 ^ var5, 12) - -1174201794) * -871524195;
                        var159 = (int)(1062628098573658959L ^ var5 ^ -8056795584906284881L);
                        if (!this.id_7321.id_0179()) {
                            try {
                                var7 -= 5;
                                if ((386010005319735479L ^ var5 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var6 = Integer.reverse(Integer.reverse(var5 ^ -1591769878));
                            } catch (NoSuchElementException var13) {
                                var6 = (var5 ^ -1591769878) + 219058963 - 219058963;
                            }

                            var7 -= 3;
                        } else {
                            var6 = var5 ^ 613279449 ^ -87114273 ^ -87114273;
                            var159 = (Integer.rotateRight(1753343122 ^ var5, 16) + -1407693591) * 1753343123;
                        }
                        continue;
                    }

                    if (var7 == -1138469100) {
                        int var156 = Integer.rotateRight(2054251050 ^ var5, 18) + -669482415;
                        var6 = Integer.reverse(Integer.reverse(var5 ^ 1391081532));
                        var156 = (Integer.rotateLeft(1278365693 ^ var5, 12) - 1047875294) * 1278365693;
                        var156 = (int)(-8178288707886585009L ^ var5 ^ 4535268973221556432L);

                        try {
                            var7 -= 2;
                            if ((-2142520714727098593L ^ var5 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var6 = (int)(var5 ^ 1348927841 ^ -3462702118135202916L ^ -3462702118135202916L);
                        } catch (IllegalStateException var9) {
                            var6 = var5 ^ 1348927841 ^ 2142217935 ^ 2142217935;
                        }

                        var7 += 5;
                        continue;
                    }

                    int var155 = Integer.rotateLeft(1267074668 ^ var5, 12) - 697853519;
                }
            } else if (var7 > -1706355634) {
                if (var7 == -1591769878) {
                    int var164 = Integer.rotateRight(314475307 ^ var5, 5) + 1232044400;
                    if (!var2) {
                        var6 = (int)(var5 ^ 791984107 ^ -269710151381584871L ^ -269710151381584871L);
                        var164 = (Integer.rotateRight(-1592571170 ^ var5, 7) - -2051821539) * -1592571169;
                        var7 += 2;
                    } else {
                        var6 = (var5 ^ 980944491) + 1875448046 - 1875448046;
                        var7--;
                    }
                    continue;
                }

                if (var7 == -1302754161) {
                    int var163 = (Integer.rotateRight(415994006 ^ var5, 6) - 84156773) * 415994007;
                    this.id_7154();
                    return;
                }

                int var162 = Integer.rotateRight(-696897398 ^ var5, 13) + -55738383;
            } else {
                if (var7 == -1850967340) {
                    int var168 = (Integer.rotateLeft(-994417284 ^ var5, 11) - -688920257) * -994417283;
                    mc.field_1724.method_31548().field_7545 = this.id_7322;
                    this.id_7154();
                    this.id_3346 = false;
                    return;
                }

                if (var7 == -1706355634) {
                    int var167 = Integer.rotateRight(1591115654 ^ var5, 14) - -2141777803;
                    if (mc.field_1761 == null) {
                        try {
                            if ((-1757358178992292669L ^ var5 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var6 = (int)(var5 ^ -1302754161 ^ -7185930060596451384L ^ -7185930060596451384L);
                        } catch (IllegalArgumentException var15) {
                            var6 = (int)(var5 ^ -1302754161 ^ 5707814452115506282L ^ 5707814452115506282L);
                        }

                        var7 += 2;
                    } else {
                        try {
                            var7 -= 3;
                            if ((2413606892177831985L ^ var5 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var6 = var5 ^ 180868525;
                        } catch (UnsupportedOperationException var14) {
                            var6 = var5 ^ 180868525 ^ -1553015573 ^ -1553015573;
                        }

                        var7 -= 5;
                    }
                    continue;
                }
            }

            int var166 = (Integer.rotateLeft(-1368031020 ^ var5, 8) - 613955815) * -1368031019;
            var6 = var5 ^ 1348927841 ^ -1228861068 ^ -1228861068;
        }
    }

    private static class_1661 id_7330(class_746 var0) {
        int var1 = id_7332.id_7333(608329189);
        int var2 = var1 ^ -911870075;
        if ((var2 ^ var1) != -911870075) {
            int var10000 = Integer.rotateLeft(-303584672 ^ var1, 16) + -747945765;
        }

        return var0.method_31548();
    }

    private void id_7154() {
        int var1 = id_7332.id_7333(70767359);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1551242151;
        if ((var2 ^ var1) != 1551242151) {
            int var10000 = (Integer.rotateLeft(1480704344 ^ var1, 14) + -1269561117) * 1480704345;
        }

        this.id_7322 = -1;
        this.id_7323 = -1;
        this.id_3346 = false;
    }

    private static class_2680 id_7329(class_638 var0, class_2338 var1) {
        int var2 = 1985211760;
        var2 = Integer.rotateLeft(var2 * -943833391, 21) ^ 1158166241;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 5465668;
        if ((var3 ^ var2) != 5465668) {
            int var10000 = (1979747124 ^ var2) - -1414475628;
        }

        return var0.method_8320(var1);
    }

    private static String id_7334(String var0, int var1, int var2, int var3) {
        int var6 = 872352844;
        var6 = Integer.rotateLeft(var6 * -20264233, 24) ^ -568147167;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var3 ^ var6;
        int var7 = var6 ^ 1069791974;
        if ((var7 ^ var6) != 1069791974) {
            int var10000 = (205305514 ^ var6) - -26416012;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1746424209) + var5 ^ id_7324, 3) ^ var2 + id_6416);
        }

        return new String(var4);
    }

    private static void id_7326(AutoToolModule var0) {
        int var1 = -1625645282;
        var1 = Integer.rotateLeft(var1 * 644797701, 28) ^ 1719317972;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -889819602;
        if ((var2 ^ var1) != -889819602) {
            int var10000 = (1441591600 ^ var1) + 1791434227;
        }

        var0.id_7154();
    }

    private static CallSite praegtqj0w7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ nmsupnlzoi ^ var1.hashCode() ^ var5 + jwamxdjr1 ^ var8 * 1937289981 ^ nmsupnlzoi, 18) ^ jwamxdjr1
                );
            }

            String[] var9 = zm0r0lxfz(new String(var7));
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
