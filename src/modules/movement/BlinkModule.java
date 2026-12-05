package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2813;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_2833;
import net.minecraft.class_2846;
import net.minecraft.class_2851;
import net.minecraft.class_2868;
import net.minecraft.class_287;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_293.class_5596;

@ModuleInfo(name = "Blink", category = ModuleCategory.id_2773, desc = "Queues movement packets and releases them later")
public class BlinkModule extends ModuleBase {
    private final Cls_575 id_4712 = new Cls_575(this, "Release");
    private final Cls_743 id_4713 = new Cls_743(this.id_4712, "Manual");
    private final Cls_743 id_4714 = new Cls_743(this.id_4712, "Pulse");
    private final Cls_366 id_3163 = new Cls_366(this, "Pulse Delay", this::id_4715)
        .id_0154(Float.intBitsToFloat(Integer.reverse(1330726990) ^ 811240178))
        .id_0155(Float.intBitsToFloat(1589541984 + -421674080))
        .id_0156(Float.intBitsToFloat(-1151821834 ^ -116353034))
        .id_0157(Float.intBitsToFloat(Integer.reverse(773696037) ^ -529647500));
    private final Cls_366 id_4716 = new Cls_366(this, "Packet Limit")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1144503208 ^ -1808286840, 25)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-934910830) ^ 224158227))
        .id_0156(Float.intBitsToFloat(996252538 - -96363654))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-2100680674 ^ -2101196962, 11)));
    private final Cls_214 id_4717 = new Cls_214(this, "Move Only").id_0305(true);
    private final Cls_214 id_4718 = new Cls_214(this, "Actions", this::Cls_337).id_0305(false);
    private final Cls_214 id_4719 = new Cls_214(this, "Hurt Release").id_0305(true);
    private final Cls_214 Cls_827 = new Cls_214(this, "Render").id_0305(true);
    private final Cls_208 id_4720 = new Cls_208(this, "Color", this::id_4721).id_0303(Cls_312.id_4282);
    private final Queue id_4722 = new ConcurrentLinkedQueue();
    private final Cls_447 Cls_083 = new Cls_447();
    private class_238 id_4723;
    private class_243 id_4724 = class_243.field_1353;
    private boolean id_4725;
    private int id_4726;
    private final Cls_255<Cls_729> id_4727 = this::id_4728;
    private final Cls_255<Cls_024> id_4729 = this::id_4730;
    private final Cls_255<Cls_657> id_4731 = this::id_4732;
    private static final int id_2641 = -1389110377;
    private static final int id_4733 = -314412348;
    private static final int id_4734 = 220748756;
    private static final int id_4735 = -1916754493;
    private static final int x6b1667rk8tt = -744538128;
    private static final int x6f29te = 898659080;



    @Override
    public void nt() {
        int var1 = 1984281202;
        var1 = Integer.rotateLeft(var1 * 1523241381, 11) ^ -1356423727;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1736331566;
        if ((var2 ^ var1) != 1736331566) {
            int var10000 = (289139548 ^ var1) - 662033856;
        }

        this.id_4722.clear();
        this.Cls_083.id_0237();
        id_4736(this);
        this.id_4726 = mc.field_1724 != null ? mc.field_1724.field_6235 : 0;
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = -739619246;
        var1 = Integer.rotateLeft(var1 * -419851875, 18) ^ 1569951057;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 5);
        int var2 = Integer.rotateLeft(var1 ^ 1950119899, 9) ^ 1231754677 ^ 1231754677;

        while (true) {
            var3 = Integer.rotateRight(var2, 9) ^ var1;
            if (var3 > 13025358) {
                if (var3 > 1406338939) {
                    if (var3 > 1826558945) {
                        if (var3 == 1950119899) {
                            int var29 = Integer.rotateLeft(117515049 ^ var1, 3) + -578756302;
                            var29 = (int)(-4200858909699413169L ^ var1 ^ -1776525904538229066L);
                            if (id_4737()) {
                                try {
                                    var3 -= 4;
                                    if ((6598118201669713541L ^ var1 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var2 = (int)(Integer.rotateLeft(var1 ^ 761157201, 9) ^ 9050378689223810622L ^ 9050378689223810622L);
                                } catch (ArithmeticException var6) {
                                    var2 = Integer.rotateLeft(var1 ^ 761157201, 9);
                                }

                                var3 -= 3;
                            } else {
                                var2 = Integer.rotateLeft(var1 ^ -189294901, 9) + 1320849952 - 1320849952;
                                var3 += 2;
                            }
                            continue;
                        }

                        if (var3 == 1975449765) {
                            int var27 = (Integer.rotateLeft(-2124089744 ^ var1, 3) + -1349028149) * -2124089743;
                            var2 = (int)(Integer.rotateLeft(var1 ^ 1950119899, 9) ^ 4284825689308904750L ^ 4284825689308904750L);
                            var27 = Integer.rotateRight(-692532537 ^ var1, 13) - 79572308;
                            var3 -= 3;
                            continue;
                        }

                        int var10000 = Integer.rotateLeft(2081293380 ^ var1, 18) - 168829815;
                    } else {
                        if (var3 == 1523677613) {
                            int var34 = Integer.rotateRight(-1111182322 ^ var1, 10) - -13669139;

                            try {
                                var3--;
                                if ((-8356305608687551769L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = Integer.rotateLeft(var1 ^ 1950119899, 9) ^ -1691660340 ^ -1691660340;
                            } catch (NoSuchElementException var4) {
                                var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1950119899, 9)));
                            }
                            continue;
                        }

                        if (var3 == 1826558945) {
                            int var32 = Integer.rotateLeft(-296017916 ^ var1, 16) - -513376329;
                            var2 = Integer.rotateLeft(var1 ^ 1885090319, 9) ^ -1817778013 ^ -1817778013;
                            var32 = Integer.rotateLeft(548487916 ^ var1, 7) - -103499313;
                            var2 = (int)(Integer.rotateLeft(var1 ^ 1950119899, 9) ^ -5317224068153822982L ^ -5317224068153822982L);
                            var3 -= 5;
                            continue;
                        }

                        int var31 = Integer.rotateRight(-217787453 ^ var1, 17) + 1911768024;
                    }
                } else {
                    if (var3 == 728564843) {
                        int var40 = Integer.rotateRight(-103049266 ^ var1, 18) - 1173684525;
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1666409274, 9)));
                        var40 = Integer.rotateRight(-1372015890 ^ var1, 8) - 490424845;
                        var40 = (int)(7543317979152307349L ^ var1 ^ -9076878801319920497L);
                        var2 = Integer.rotateLeft(var1 ^ 1950119899, 9);
                        var3 -= 3;
                        continue;
                    }

                    if (var3 == 761157201) {
                        int var39 = (Integer.rotateLeft(414730932 ^ var1, 6) - 45001479) * 414730933;
                        this.id_4738();
                        this.id_4722.clear();
                        this.id_4723 = null;
                        this.id_4724 = class_243.field_1353;
                        return;
                    }

                    if (var3 == 1406338939) {
                        int var35 = (Integer.rotateLeft(-478041063 ^ var1, 15) + -1861126590) * -478041063;
                        var35 = (int)(2392258181374208847L ^ var1 ^ -488496411110150217L);
                        var35 = (int)(3518807485631205902L ^ var1 ^ 6698894039011019899L);
                        var2 = Integer.rotateLeft(var1 ^ -1830650556, 9) ^ -1408243122 ^ -1408243122;
                        var35 = (int)(7230585950759575390L ^ var1 ^ -7329294640721730207L);
                        var2 = Integer.rotateLeft(var1 ^ 1950119899, 9);
                        var3 -= 3;
                        continue;
                    }
                }
            } else if (var3 > -1473421838) {
                if (var3 == -189294901) {
                    int var48 = (Integer.rotateRight(-1089859306 ^ var1, 10) - 647344357) * -1089859305;
                    Cls_834.id_0022();
                    throw null;
                }

                if (var3 == -126455006) {
                    int var46 = (Integer.rotateLeft(391122168 ^ var1, 5) + -686870205) * 391122169;
                    var46 = (int)(-5334097060687437243L ^ var1 ^ 614974693630068259L);
                    var2 = (int)(Integer.rotateLeft(var1 ^ 1950119899, 9) ^ -1297843868603551828L ^ -1297843868603551828L);
                    var3 += 2;
                    continue;
                }

                int var43 = (Integer.rotateRight(1062183699 ^ var1, 10) + -1358799224) * 1062183699;
                if (var3 == 13025358) {
                    var43 = Integer.rotateLeft(598919168 ^ var1, 7) + 1459869499;
                    var2 = (int)(Integer.rotateLeft(var1 ^ 842313383, 9) ^ -7619247681784071295L ^ -7619247681784071295L);
                    var43 = (Integer.rotateRight(1615947323 ^ var1, 15) + -1371996064) * 1615947323;

                    try {
                        var3 -= 3;
                        var2 = Integer.rotateLeft(var1 ^ 1950119899, 9);
                    } catch (IllegalArgumentException var5) {
                        var2 = Integer.rotateLeft(var1 ^ 1950119899, 9);
                    }

                    var3 -= 3;
                    continue;
                }
            } else {
                if (var3 == -1730602285) {
                    int var57 = Integer.rotateRight(-257644981 ^ var1, 17) + 676184656;
                    var2 = Integer.rotateLeft(var1 ^ 1950119899, 9);
                    var57 = (Integer.rotateRight(-76002094 ^ var1, 18) + 2012146857) * -76002093;
                    var3 -= 3;
                    continue;
                }

                if (var3 == -1500466955) {
                    int var54 = Integer.rotateLeft(-1027703935 ^ var1, 11) + -1720806438;
                    var54 = (int)(3612703819361103L ^ var1 ^ 6199349035535019464L);
                    var2 = Integer.rotateLeft(var1 ^ -1654790782, 9) + -1090998016 - -1090998016;
                    var54 = (Integer.rotateLeft(1067296412 ^ var1, 10) - -1200305121) * 1067296413;
                    var2 = Integer.rotateLeft(var1 ^ 1950119899, 9);
                    var3 -= 5;
                    continue;
                }

                int var49 = (Integer.rotateRight(-415705550 ^ var1, 15) + 71274313) * -415705549;
                if (var3 == -1473421838) {
                    var49 = (Integer.rotateRight(571911734 ^ var1, 7) - 622639045) * 571911735;
                    var2 = Integer.rotateLeft(var1 ^ 1950119899, 9) ^ 1781318878 ^ 1781318878;
                    var49 = (Integer.rotateRight(152065471 ^ var1, 4) - 492306780) * 152065471;
                    var3 += 4;
                    continue;
                }
            }

            int var50 = (Integer.rotateLeft(572672125 ^ var1, 7) - 646211166) * 572672125;
            var50 = (int)(-2265057449346798769L ^ var1 ^ 3598520250728475888L);
            var2 = Integer.rotateLeft(var1 ^ 1950119899, 9);
        }
    }

    private static void id_4739(Cls_447 var0) {
        int var1 = -479615922;
        var1 = Integer.rotateLeft(var1 * -503037953, 16) ^ -1693766848;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 844995464;
        if ((var2 ^ var1) != 844995464) {
            int var10000 = (-785104954 ^ var1) - -208127318;
        }

        var0.id_0237();
    }

    private boolean id_4740(class_2596 var1) {
        int var3 = -1613013176;
        var3 = Integer.rotateLeft(var3 * 1927178739, 23) ^ -1434937376;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 27);
        int var4 = var3 ^ -2123056559;
        if ((var4 ^ var3) != -2123056559) {
            int var10000 = (514843929 ^ var3) - -1007263015;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            boolean var2 = var1 instanceof class_2828 || var1 instanceof class_2851 || var1 instanceof class_2833;
            if (id_2780(this.id_4717)) {
                return var2;
            } else {
                return var2
                    ? true
                    : this.id_4718.id_0179()
                        && (
                            var1 instanceof class_2846
                                || var1 instanceof class_2885
                                || var1 instanceof class_2824
                                || var1 instanceof class_2886
                                || var1 instanceof class_2879
                                || var1 instanceof class_2868
                                || var1 instanceof class_2813
                        );
            }
        }
    }

    private boolean id_4715() {
        int var1 = 236210722;
        var1 = Integer.rotateLeft(var1 * 398239149, 28) ^ -1502400055;
        int var2 = var1 ^ 496534535;
        if ((var2 ^ var1) != 496534535) {
            int var10000 = (327994917 ^ var1) - 1910067028;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_4712.id_0172(this.id_4714);
    }

    private static CallSite Cls_069(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -990381155;
            var15 = Integer.rotateLeft(var15 * 869296231, 10) ^ -279655124;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -1858931277;
            if ((var16 ^ var15) != -1858931277) {
                int var10000 = (1438977582 ^ var15) - 773120465;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_4734 ^ var1.hashCode()) + var5 + id_4735 + var8 ^ id_4734, 7) + id_4735);
            }

            String[] var9 = id_4741(new String(var7));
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

    private void id_4732(Cls_657 var1) {
        int var10 = 0;
        int var8 = 389551529;
        var8 = Integer.rotateLeft(var8 * -275882613, 17) ^ 1750498662;
        var8 = Integer.rotateLeft(System.identityHashCode(this) ^ var8, 12);
        int var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594 + 1413756688 - 1413756688;

        while (true) {
            var10 = var9 - -1308802594 ^ -1308802594 ^ var8;
            if (var10 > -922265154) {
                if (var10 > 474416149) {
                    if (var10 > 1352571807) {
                        if (var10 == 1554560944) {
                            int var53 = Integer.rotateRight(2077333478 ^ var8, 18) - 46072853;
                            if (!this.Cls_827.id_0179()) {
                                var9 = Integer.reverse(Integer.reverse((var8 ^ -1056443776 ^ -1308802594) + -1308802594));
                                var10++;
                            } else {
                                try {
                                    if ((-6517454800672788511L ^ var8 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var9 = Integer.reverse(Integer.reverse((var8 ^ -418623670 ^ -1308802594) + -1308802594));
                                } catch (ArithmeticException var19) {
                                    var9 = (var8 ^ -418623670 ^ -1308802594) + -1308802594 + 514130727 - 514130727;
                                }

                                var10 -= 3;
                            }
                            continue;
                        }

                        if (var10 == 1615575606) {
                            int var51 = (Integer.rotateRight(127677462 ^ var8, 3) - -263721499) * 127677463;
                            if (mc.field_1724 != null) {
                                var51 = (int)(-5411736711692428335L ^ var8 ^ -5677754967968660454L);
                                var9 = (int)((var8 ^ -548486135 ^ -1308802594) + -1308802594 ^ 7964709562959928344L ^ 7964709562959928344L);
                                var10 += 3;
                            } else {
                                try {
                                    if ((-5994394334053268979L ^ var8 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var9 = (var8 ^ -1056443776 ^ -1308802594) + -1308802594 ^ 1901047595 ^ 1901047595;
                                } catch (UnsupportedOperationException var16) {
                                    var9 = (var8 ^ -1056443776 ^ -1308802594) + -1308802594 + 466492200 - 466492200;
                                }
                            }
                            continue;
                        }

                        if (var10 == 1647549037) {
                            int var10000 = Integer.rotateLeft(-1393684768 ^ var8, 8) + -181310373;
                            var10000 = (int)(-4896048273994093054L ^ var8 ^ -9123502956960623158L);
                            var9 = (int)((var8 ^ 1273952646 ^ -1308802594) + -1308802594 ^ 7607540419827771423L ^ 7607540419827771423L);
                            var10000 = (int)(578737272483158119L ^ var8 ^ -3348534118913032767L);
                            var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594 + -1473397747 - -1473397747;
                            continue;
                        }
                    } else {
                        if (var10 == 498143126) {
                            int var57 = (Integer.rotateLeft(1156388536 ^ var8, 11) + 1561550723) * 1156388537;

                            try {
                                var10 -= 5;
                                var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594 + -160317416 - -160317416;
                            } catch (IllegalArgumentException var15) {
                                var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594 + -1948178104 - -1948178104;
                            }
                            continue;
                        }

                        if (var10 == 635894210) {
                            int var56 = (Integer.rotateRight(2030624539 ^ var8, 18) + -1401904256) * 2030624539;

                            try {
                                if ((-6880680363365967761L ^ var8 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594;
                            } catch (IllegalArgumentException var11) {
                                var9 = (int)((var8 ^ -1223313777 ^ -1308802594) + -1308802594 ^ 4283873430972025020L ^ 4283873430972025020L);
                            }

                            var10 -= 4;
                            continue;
                        }

                        if (var10 == 1352571807) {
                            int var54 = (Integer.rotateRight(1228944831 ^ var8, 12) - -484171428) * 1228944831;
                            var9 = (var8 ^ 1991822917 ^ -1308802594) + -1308802594 ^ 342731540 ^ 342731540;
                            var54 = Integer.rotateRight(307337582 ^ var8, 5) - 1010774925;
                            var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594 ^ 1448399681 ^ 1448399681;
                            var10 -= 3;
                            continue;
                        }
                    }
                } else if (var10 > -548486135) {
                    if (var10 == -418623670) {
                        int var62 = (Integer.rotateRight(1109494259 ^ var8, 11) + 107828136) * 1109494259;
                        if (this.id_4723 != null) {
                            var9 = (var8 ^ -948146562 ^ -1308802594) + -1308802594 + -1151688975 - -1151688975;
                            var62 = Integer.rotateLeft(-1626983552 ^ var8, 6) + 1176361915;
                            var10 += 4;
                        } else {
                            var62 = (int)(7421987082473950108L ^ var8 ^ -7013238798605655087L);
                            var9 = Integer.reverse(Integer.reverse((var8 ^ -1056443776 ^ -1308802594) + -1308802594));
                        }
                        continue;
                    }

                    if (var10 == 462530189) {
                        int var60 = Integer.rotateRight(2030817190 ^ var8, 18) - -1395932075;
                        var9 = (int)((var8 ^ -2008157604 ^ -1308802594) + -1308802594 ^ -2346270191095649842L ^ -2346270191095649842L);
                        var60 = (Integer.rotateLeft(-1911782572 ^ var8, 4) - 937526887) * -1911782571;

                        try {
                            if ((2946901458679782849L ^ var8 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var9 = Integer.reverse(Integer.reverse((var8 ^ -1223313777 ^ -1308802594) + -1308802594));
                        } catch (NoSuchElementException var12) {
                            var9 = (int)((var8 ^ -1223313777 ^ -1308802594) + -1308802594 ^ 161578651471988436L ^ 161578651471988436L);
                        }
                        continue;
                    }

                    if (var10 == 474416149) {
                        int var58 = Integer.rotateLeft(1902957445 ^ var8, 17) - -1064616874;
                        var58 = (int)(-5485809066194965681L ^ var8 ^ 432489712687041133L);
                        Cls_349 var2 = this.id_4720.id_0337();
                        Cls_349 var3 = var2.id_0249(Float.intBitsToFloat(Integer.reverse(-1615849219) ^ -47444487));
                        Cls_349 var4 = var2.id_0249(Float.intBitsToFloat(-972685637 ^ -2057044293));
                        Cls_653.id_2174(false);
                        var1.id_0335().method_22903();
                        Cls_653.Cls_510(var1.id_0335());
                        class_289 var5 = class_289.method_1348();
                        class_287 var6 = var5.method_60827(class_5596.field_27382, class_290.field_1576);
                        id_1594.id_2175(var1.id_0335(), var6, this.id_4723, var3);
                        Cls_653.id_2176(var6);
                        class_287 var7 = var5.method_60827(class_5596.field_29344, class_290.field_1576);
                        id_1594.id_2177(var1.id_0335(), var7, this.id_4723, var4);
                        Cls_653.id_2176(var7);
                        var1.id_0335().method_22909();
                        Cls_653.id_2178();
                        return;
                    }
                } else {
                    if (var10 == -791099493) {
                        int var67 = Integer.rotateLeft(-755901980 ^ var8, 13) - -1884880425;
                        var67 = (int)(9193168197705360779L ^ var8 ^ -6991365660748983560L);
                        var9 = (int)((var8 ^ 1143544646 ^ -1308802594) + -1308802594 ^ 5539527024955505930L ^ 5539527024955505930L);
                        var67 = (int)(-529062303778771373L ^ var8 ^ 3762268056332557441L);
                        var9 = (int)((var8 ^ -1223313777 ^ -1308802594) + -1308802594 ^ 1560302705298583796L ^ 1560302705298583796L);
                        var10 -= 2;
                        continue;
                    }

                    if (var10 == -548486135) {
                        int var65 = Integer.rotateLeft(-1205643384 ^ var8, 10) + 1353005235;
                        if (this.id_4724 == class_243.field_1353) {
                            var65 = (int)(-2718193304576838137L ^ var8 ^ -1270455966480459425L);
                            var9 = (int)((var8 ^ -1056443776 ^ -1308802594) + -1308802594 ^ 891688495993617204L ^ 891688495993617204L);
                        } else {
                            var9 = (var8 ^ 474416149 ^ -1308802594) + -1308802594 + -792117496 - -792117496;
                            var10++;
                        }
                        continue;
                    }
                }
            } else if (var10 > -1463261860) {
                if (var10 > -1215272465) {
                    if (var10 == -1056443776) {
                        int var76 = Integer.rotateLeft(-1558971575 ^ var8, 7) + -1010234094;
                        var76 = (int)(7034998050302257999L ^ var8 ^ 6311939026219265683L);
                        return;
                    }

                    if (var10 == -948146562) {
                        int var75 = Integer.rotateRight(573733806 ^ var8, 7) - 679123277;
                        if (mc.field_1724 == null) {
                            try {
                                var10 += 2;
                                if ((7499045050317989189L ^ var8 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var9 = (var8 ^ -1056443776 ^ -1308802594) + -1308802594 + 744150771 - 744150771;
                            } catch (NoSuchElementException var18) {
                                var9 = (var8 ^ -1056443776 ^ -1308802594) + -1308802594 + 246859628 - 246859628;
                            }

                            var10 += 4;
                        } else {
                            try {
                                var10 -= 3;
                                if ((-7688642091146989303L ^ var8 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var9 = (var8 ^ -548486135 ^ -1308802594) + -1308802594 ^ -279131832 ^ -279131832;
                            } catch (ArithmeticException var17) {
                                var9 = (var8 ^ -548486135 ^ -1308802594) + -1308802594 ^ 1821929951 ^ 1821929951;
                            }

                            var10 += 3;
                        }
                        continue;
                    }

                    int var70 = Integer.rotateLeft(2005004449 ^ var8, 17) + 2098840250;
                    var70 = (int)(-5389860304256177329L ^ var8 ^ 4632096365210027959L);
                    if (var10 == -922265154) {
                        var70 = Integer.rotateLeft(1094149581 ^ var8, 11) - -367856882;
                        var70 = (int)(-8969538850517619889L ^ var8 ^ 7678781513126161114L);
                        var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594 ^ 73200223 ^ 73200223;
                        var70 = (Integer.rotateLeft(-567226952 ^ var8, 14) + -330921853) * -567226951;
                        var10 += 3;
                        continue;
                    }
                } else {
                    if (var10 == -1223313777) {
                        int var82 = Integer.rotateLeft(83059501 ^ var8, 3) - -1646878290;
                        var82 = (int)(-4160819111442191537L ^ var8 ^ 7444594332502860114L);
                        if (!Cls_834.id_0021()) {
                            var9 = (var8 ^ -683835315 ^ -1308802594) + -1308802594;
                            var82 = (Integer.rotateLeft(2136967472 ^ var8, 18) + 1894726667) * 2136967473;
                            var9 = Integer.reverse(Integer.reverse((var8 ^ -2113192145 ^ -1308802594) + -1308802594));
                        } else {
                            try {
                                if ((-2765017736692946439L ^ var8 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var9 = (var8 ^ 1554560944 ^ -1308802594) + -1308802594 + 1736533418 - 1736533418;
                            } catch (NoSuchElementException var20) {
                                var9 = (var8 ^ 1554560944 ^ -1308802594) + -1308802594;
                            }

                            var10 += 5;
                        }
                        continue;
                    }

                    if (var10 == -1215272465) {
                        int var80 = Integer.rotateLeft(-995847128 ^ var8, 11) + -733245421;
                        var9 = (var8 ^ 715810270 ^ -1308802594) + -1308802594 + -1365311224 - -1365311224;
                        var80 = Integer.rotateLeft(-1555063392 ^ var8, 7) + -889080421;

                        try {
                            var10 -= 3;
                            var9 = Integer.reverse(Integer.reverse((var8 ^ -1223313777 ^ -1308802594) + -1308802594));
                        } catch (UnsupportedOperationException var13) {
                            var9 = (int)((var8 ^ -1223313777 ^ -1308802594) + -1308802594 ^ 556521885624025566L ^ 556521885624025566L);
                        }

                        var10 += 3;
                        continue;
                    }

                    int var78 = (Integer.rotateLeft(-803276167 ^ var8, 13) + 941487074) * -803276167;
                    var78 = (int)(1345543040379710287L ^ var8 ^ 6194845435907639433L);
                }
            } else if (var10 > -2043794702) {
                if (var10 == -1737100792) {
                    int var89 = (Integer.rotateLeft(-1114298732 ^ var8, 10) - -110277849) * -1114298731;

                    try {
                        var10 -= 2;
                        if ((-455127612252098773L ^ var8 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594 ^ -168629064 ^ -168629064;
                    } catch (ArithmeticException var14) {
                        var9 = (int)((var8 ^ -1223313777 ^ -1308802594) + -1308802594 ^ 5949999484558435281L ^ 5949999484558435281L);
                    }
                    continue;
                }

                if (var10 == -1543712942) {
                    int var87 = (Integer.rotateRight(653713207 ^ var8, 7) - -1136482588) * 653713207;
                    var9 = (var8 ^ 1317072076 ^ -1308802594) + -1308802594 + -1080664393 - -1080664393;
                    var87 = (Integer.rotateRight(1768491450 ^ var8, 16) + -938095423) * 1768491451;
                    var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594;
                    continue;
                }

                if (var10 == -1463261860) {
                    int var85 = (Integer.rotateRight(-569989381 ^ var8, 14) + -416557152) * -569989381;
                    var9 = (var8 ^ 1951659082 ^ -1308802594) + -1308802594 + -33675582 - -33675582;
                    var85 = (Integer.rotateRight(394577911 ^ var8, 5) - -579742172) * 394577911;
                    var9 = (var8 ^ -1223313777 ^ -1308802594) + -1308802594;
                    continue;
                }
            } else {
                if (var10 == -2113192145) {
                    int var95 = (Integer.rotateLeft(-906696652 ^ var8, 12) - 2030419335) * -906696651;
                    Cls_834.id_0022();
                    throw null;
                }

                if (var10 == -2043794702) {
                    int var92 = Integer.rotateLeft(-126080672 ^ var8, 18) + 459710939;
                    var9 = (int)((var8 ^ -1188740485 ^ -1308802594) + -1308802594 ^ 5931291979414213052L ^ 5931291979414213052L);
                    var92 = Integer.rotateRight(-119863322 ^ var8, 18) - 652448789;
                    var9 = Integer.reverse(Integer.reverse((var8 ^ -1223313777 ^ -1308802594) + -1308802594));
                    var92 = (Integer.rotateLeft(1106157756 ^ var8, 11) - 4396543) * 1106157757;
                    var10++;
                    continue;
                }

                int var90 = (Integer.rotateLeft(-2055784584 ^ var8, 3) + 768431811) * -2055784583;
            }

            int var91 = (Integer.rotateRight(1449303231 ^ var8, 13) - 2051971676) * 1449303231;
            var9 = (int)((var8 ^ -1223313777 ^ -1308802594) + -1308802594 ^ -7966654651004670246L ^ -7966654651004670246L);
        }
    }

    private void id_4730(Cls_024 var1) {
        int var4 = 0;
        int var2 = -379336183;
        var2 = Integer.rotateLeft(var2 * -1751888021, 13) ^ 1935563506;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = Integer.reverse(Integer.reverse(586143773 * -394728703 + -1111172211 ^ var2));

        while (true) {
            switch (((var3 ^ var2) - -1111172211) * 1816139009) {
                case 586143767:
                    int var92 = Integer.rotateRight(728078790 ^ var2, 8) - 1168850485;
                    if (this.Cls_083.Cls_363((long)this.id_3163.id_0175())) {
                        try {
                            if ((-2404059539196809169L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = 586143771 * -394728703 + -1111172211 ^ var2 ^ -1399950997 ^ -1399950997;
                        } catch (IllegalStateException var15) {
                            var3 = (int)(586143771 * -394728703 + -1111172211 ^ var2 ^ 7976625919827025370L ^ 7976625919827025370L);
                        }

                        var4 += 3;
                    } else {
                        try {
                            var4 += 5;
                            if ((5489796171903005493L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (586143772 * -394728703 + -1111172211 ^ var2) + 86229417 - 86229417;
                        } catch (IllegalArgumentException var14) {
                            var3 = 586143772 * -394728703 + -1111172211 ^ var2;
                        }
                    }
                    break;
                case 586143768:
                    int var89 = Integer.rotateLeft(-1561786912 ^ var2, 7) + -1097509541;
                    this.id_4726 = mc.field_1724.field_6235;
                    if (!this.id_4712.id_0172(this.id_4714)) {
                        var89 = (int)(-3117291427769152663L ^ var2 ^ -5576555481248037717L);
                        var3 = (-1718978441 * -394728703 + -1111172211 ^ var2) + 1174539837 - 1174539837;
                        var89 = (int)(6550184409725283698L ^ var2 ^ 2411846133392545820L);
                        var3 = 586143772 * -394728703 + -1111172211 ^ var2;
                        var4 -= 2;
                    } else {
                        try {
                            var4--;
                            if ((3362802108282328217L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.reverse(Integer.reverse(586143767 * -394728703 + -1111172211 ^ var2));
                        } catch (ArithmeticException var13) {
                            var3 = (586143767 * -394728703 + -1111172211 ^ var2) + 2132841155 - 2132841155;
                        }

                        var4--;
                    }
                    break;
                case 586143769:
                    int var88 = (Integer.rotateRight(2003337594 ^ var2, 17) + 2047167745) * 2003337595;
                    return;
                case 586143770:
                    int var87 = Integer.rotateRight(-1375764606 ^ var2, 8) + 374214649;
                    this.id_4738();

                    try {
                        var4--;
                        if ((-8834019831647407039L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (586143768 * -394728703 + -1111172211 ^ var2) + 1054353433 - 1054353433;
                    } catch (IllegalArgumentException var17) {
                        var3 = Integer.reverse(Integer.reverse(586143768 * -394728703 + -1111172211 ^ var2));
                    }

                    var4 -= 2;
                    break;
                case 586143771:
                    int var85 = Integer.rotateLeft(-89794907 ^ var2, 18) - 1584569654;
                    var85 = (int)(4041831785486936911L ^ var2 ^ 882849675424161279L);
                    this.id_4738();

                    try {
                        var4++;
                        if ((-1795125863354390623L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = 586143772 * -394728703 + -1111172211 ^ var2 ^ -1421278696 ^ -1421278696;
                    } catch (UnsupportedOperationException var12) {
                        var3 = 586143772 * -394728703 + -1111172211 ^ var2;
                    }
                    break;
                case 586143772:
                    int var84 = Integer.rotateLeft(-167285428 ^ var2, 17) - -817636497;
                    return;
                case 586143773:
                    int var81 = Integer.rotateRight(988688903 ^ var2, 10) - 657829396;
                    if (mc.field_1724 == null) {
                        var3 = (-412969507 * -394728703 + -1111172211 ^ var2) + -1423942021 - -1423942021;
                        var81 = Integer.rotateRight(-996555922 ^ var2, 11) - -755218035;
                        var3 = (586143769 * -394728703 + -1111172211 ^ var2) + -685331072 - -685331072;
                        var4--;
                    } else {
                        var3 = -1400100563 * -394728703 + -1111172211 ^ var2 ^ -1529491238 ^ -1529491238;
                        var81 = Integer.rotateRight(923051050 ^ var2, 9) + -1376944047;
                        var3 = Integer.reverse(Integer.reverse(586143774 * -394728703 + -1111172211 ^ var2));
                        var4 -= 4;
                    }
                    break;
                case 586143774:
                    int var75 = Integer.rotateLeft(540748225 ^ var2, 7) + -343429734;
                    var75 = (int)(-2123016232258704561L ^ var2 ^ -970381571238893374L);
                    if (!this.id_4719.id_0179()) {
                        var3 = Integer.reverse(Integer.reverse(586143768 * -394728703 + -1111172211 ^ var2));
                        var75 = (Integer.rotateLeft(1763580509 ^ var2, 16) - -1090334594) * 1763580509;
                        var75 = (int)(-6076283472151516337L ^ var2 ^ -7660478817697727864L);
                        var4 += 5;
                    } else {
                        var75 = (int)(1437642724162076498L ^ var2 ^ -1328188580014355914L);
                        var3 = (int)(1689277550 * -394728703 + -1111172211 ^ var2 ^ -7794642415989093377L ^ -7794642415989093377L);
                        var75 = (int)(-8061630196444827651L ^ var2 ^ 5865973819899678191L);
                        var3 = 586143775 * -394728703 + -1111172211 ^ var2 ^ -1774073803 ^ -1774073803;
                        var4 += 2;
                    }
                    break;
                case 586143775:
                    int var73 = Integer.rotateRight(-1833146809 ^ var2, 5) - -919731756;
                    if (mc.field_1724.field_6235 > this.id_4726) {
                        var3 = 586143770 * -394728703 + -1111172211 ^ var2 ^ -1734966646 ^ -1734966646;
                        var73 = (Integer.rotateLeft(388761820 ^ var2, 5) - -760040993) * 388761821;
                        var4 += 5;
                    } else {
                        try {
                            var4 -= 2;
                            var3 = (586143768 * -394728703 + -1111172211 ^ var2) + 1311278882 - 1311278882;
                        } catch (ArithmeticException var16) {
                            var3 = (int)(586143768 * -394728703 + -1111172211 ^ var2 ^ 4165370943044811819L ^ 4165370943044811819L);
                        }

                        var4 -= 4;
                    }
                    break;
                case 586143776:
                    int var71 = Integer.rotateRight(461464494 ^ var2, 6) - 1493741901;
                    var3 = (1063556825 * -394728703 + -1111172211 ^ var2) + 319379077 - 319379077;
                    var71 = (Integer.rotateRight(1844348407 ^ var2, 16) - 1413470244) * 1844348407;
                    var3 = 586143773 * -394728703 + -1111172211 ^ var2;
                    break;
                case 586143777:
                    int var68 = (Integer.rotateRight(-1424714957 ^ var2, 8) + -1143246232) * -1424714957;
                    var3 = 1111679636 * -394728703 + -1111172211 ^ var2;
                    var68 = Integer.rotateLeft(159457544 ^ var2, 4) + 721461043;
                    var3 = 467433714 * -394728703 + -1111172211 ^ var2 ^ 1499412203 ^ 1499412203;
                    var68 = (Integer.rotateRight(-1088106113 ^ var2, 10) - 701693340) * -1088106113;
                    var3 = (int)(586143773 * -394728703 + -1111172211 ^ var2 ^ -279927073854867338L ^ -279927073854867338L);
                    var4 -= 3;
                    break;
                case 586143778:
                    int var65 = (Integer.rotateRight(968006430 ^ var2, 10) - 16672733) * 968006431;
                    var3 = 1954957551 * -394728703 + -1111172211 ^ var2;
                    var65 = Integer.rotateRight(1849444290 ^ var2, 16) + 1571442617;
                    var3 = -276789177 * -394728703 + -1111172211 ^ var2;
                    var65 = Integer.rotateRight(-1132319830 ^ var2, 10) + -668931887;
                    var3 = 586143773 * -394728703 + -1111172211 ^ var2;
                    var4 += 2;
                    break;
                case 586143779:
                    int var62 = (Integer.rotateRight(-1054734253 ^ var2, 11) + 1736221000) * -1054734253;
                    var3 = (int)(-1638385313 * -394728703 + -1111172211 ^ var2 ^ 8749831646774950964L ^ 8749831646774950964L);
                    var62 = (Integer.rotateLeft(-2037767015 ^ var2, 3) + 1326976450) * -2037767015;
                    var62 = (int)(4915831430922431311L ^ var2 ^ -1713475509754976864L);

                    try {
                        if ((-4737712546513191769L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = 586143773 * -394728703 + -1111172211 ^ var2 ^ -1104941974 ^ -1104941974;
                    } catch (IllegalArgumentException var11) {
                        var3 = Integer.reverse(Integer.reverse(586143773 * -394728703 + -1111172211 ^ var2));
                    }

                    var4 -= 3;
                    break;
                case 586143780:
                    int var61 = (Integer.rotateLeft(181934584 ^ var2, 4) + 1418249283) * 181934585;

                    try {
                        if ((4515270302973528881L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = 586143773 * -394728703 + -1111172211 ^ var2 ^ -1520001281 ^ -1520001281;
                    } catch (UnsupportedOperationException var10) {
                        var3 = 586143773 * -394728703 + -1111172211 ^ var2 ^ -735601806 ^ -735601806;
                    }

                    var4 -= 4;
                    break;
                case 586143781:
                    int var58 = Integer.rotateRight(-1448123902 ^ var2, 8) + -1868923527;
                    var3 = 135917977 * -394728703 + -1111172211 ^ var2 ^ -1953177985 ^ -1953177985;
                    var58 = (Integer.rotateLeft(-1320618600 ^ var2, 9) + 2083740835) * -1320618599;
                    var58 = (int)(-1927005461953568575L ^ var2 ^ 3461927506962310994L);
                    var3 = 586143773 * -394728703 + -1111172211 ^ var2;
                    var4++;
                    break;
                case 586143782:
                    int var57 = Integer.rotateLeft(-1987268704 ^ var2, 4) + -1402543205;

                    try {
                        var4 -= 5;
                        if ((-7047332459243183499L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (586143773 * -394728703 + -1111172211 ^ var2) + -2003989939 - -2003989939;
                    } catch (NoSuchElementException var9) {
                        var3 = 586143773 * -394728703 + -1111172211 ^ var2 ^ 1445896245 ^ 1445896245;
                    }
                    break;
                case 586143783:
                    int var54 = Integer.rotateRight(1440595658 ^ var2, 13) + 1782036913;
                    var3 = (int)(859078111 * -394728703 + -1111172211 ^ var2 ^ -4703883250965565936L ^ -4703883250965565936L);
                    var54 = (Integer.rotateLeft(-857036847 ^ var2, 12) + -725094006) * -857036847;
                    var54 = (int)(1033587024366725967L ^ var2 ^ -1249604748135779999L);
                    var3 = (int)(586143773 * -394728703 + -1111172211 ^ var2 ^ 4401627296563064114L ^ 4401627296563064114L);
                    var4 -= 2;
                    break;
                case 586143784:
                    int var52 = Integer.rotateRight(1565018823 ^ var2, 14) - 1344187732;
                    var3 = 1362661035 * -394728703 + -1111172211 ^ var2 ^ 743724095 ^ 743724095;
                    var52 = (Integer.rotateRight(70410366 ^ var2, 3) - -2039001475) * 70410367;

                    try {
                        var4 -= 3;
                        if ((-7557649497702176295L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = 586143773 * -394728703 + -1111172211 ^ var2 ^ -595324313 ^ -595324313;
                    } catch (UnsupportedOperationException var8) {
                        var3 = 586143773 * -394728703 + -1111172211 ^ var2;
                    }
                    break;
                case 586143785:
                    int var51 = Integer.rotateLeft(-220253720 ^ var2, 17) + 1835313747;

                    try {
                        var4 += 5;
                        if ((2835664158358688681L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = Integer.reverse(Integer.reverse(586143773 * -394728703 + -1111172211 ^ var2));
                    } catch (IllegalStateException var7) {
                        var3 = (586143773 * -394728703 + -1111172211 ^ var2) + -214565506 - -214565506;
                    }

                    var4 -= 2;
                    break;
                case 586143786:
                    int var47 = Integer.rotateLeft(509308709 ^ var2, 6) - -1318054730;
                    var47 = (int)(-2528277406300181681L ^ var2 ^ 9169472989785756674L);
                    var47 = (int)(-7581866258406675015L ^ var2 ^ 7272511850474143838L);
                    var3 = (int)(-1414113728 * -394728703 + -1111172211 ^ var2 ^ -4809887638980712413L ^ -4809887638980712413L);
                    var47 = (int)(7108260958316865538L ^ var2 ^ -4166794813202274150L);
                    var3 = (int)(586143773 * -394728703 + -1111172211 ^ var2 ^ -3603976262563444576L ^ -3603976262563444576L);
                    break;
                case 586143787:
                    int var45 = (Integer.rotateRight(-1442889729 ^ var2, 8) - -1706664164) * -1442889729;
                    var3 = -831856314 * -394728703 + -1111172211 ^ var2;
                    var45 = Integer.rotateLeft(-708811832 ^ var2, 13) + -425085837;

                    try {
                        var4 -= 5;
                        if ((-2568143413006751347L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = 586143773 * -394728703 + -1111172211 ^ var2;
                    } catch (NoSuchElementException var6) {
                        var3 = (586143773 * -394728703 + -1111172211 ^ var2) + -227972464 - -227972464;
                    }
                    break;
                case 586143788:
                    int var41 = Integer.rotateLeft(76702185 ^ var2, 3) + -1843955086;
                    var41 = (int)(-4170104744836797617L ^ var2 ^ 7122586959145869712L);
                    var3 = 2013531543 * -394728703 + -1111172211 ^ var2 ^ 2058448316 ^ 2058448316;
                    var41 = (Integer.rotateLeft(521170840 ^ var2, 6) + -950328669) * 521170841;
                    var3 = 1572477176 * -394728703 + -1111172211 ^ var2 ^ -772758342 ^ -772758342;
                    var41 = Integer.rotateRight(1522160354 ^ var2, 14) + 15575193;
                    var3 = 586143773 * -394728703 + -1111172211 ^ var2 ^ -821242786 ^ -821242786;
                    break;
                case 586143789:
                    int var39 = Integer.rotateRight(400279915 ^ var2, 5) + -402980048;
                    var3 = Integer.reverse(Integer.reverse(227474518 * -394728703 + -1111172211 ^ var2));
                    var39 = (Integer.rotateLeft(1878975764 ^ var2, 16) - -1808048985) * 1878975765;

                    try {
                        var4 -= 3;
                        if ((7120549572147856643L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (int)(586143773 * -394728703 + -1111172211 ^ var2 ^ -9110540478048513550L ^ -9110540478048513550L);
                    } catch (UnsupportedOperationException var5) {
                        var3 = (int)(586143773 * -394728703 + -1111172211 ^ var2 ^ -2741867760005441052L ^ -2741867760005441052L);
                    }

                    var4 -= 2;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(2101212841 ^ var2, 18) + 786333106;
                    var10000 = (int)(-4643395297449022641L ^ var2 ^ 5501291093292536527L);
                    var3 = Integer.reverse(Integer.reverse(586143773 * -394728703 + -1111172211 ^ var2));
            }
        }
    }

    private boolean Cls_337() {
        int var1 = id_4742.id_4743(1787776623);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -869728691;
        if ((var2 ^ var1) != -869728691) {
            int var10000 = Integer.rotateRight(-1498959838 ^ var1, 7) + 850129753;
        }

        return this.id_4717.id_0179();
    }

    private boolean id_4721() {
        int var1 = 1777864958;
        var1 = Integer.rotateLeft(var1 * -315631771, 21) ^ 2086451787;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -23002955;
        if ((var2 ^ var1) != -23002955) {
            int var10000 = (-1755770805 ^ var1) - -27340442;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.Cls_827.id_0179();
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void id_4738() {
        int var3 = 700043354;
        var3 = Integer.rotateLeft(var3 * -17328707, 5) ^ -2065019259;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ -2008131745;
        if ((var4 ^ var3) != -2008131745) {
            int var10000 = (-1577613563 ^ var3) - -811616607;
        }

        if (this.id_4722.isEmpty()) {
            id_4744(this.Cls_083);
            id_4745(this);
        } else {
            this.id_4725 = true;

            while (true) {
                boolean var6 = false /* VF: Semaphore variable */;

                try {
                    var6 = true;
                    class_2596 var1;
                    if ((var1 = (class_2596)this.id_4722.poll()) == null) {
                        var6 = false;
                        break;
                    }

                    this.id_4746(var1);
                } finally {
                    if (var6) {
                        this.id_4725 = false;
                        id_4747(this.Cls_083);
                        id_4748(this);
                    }
                }
            }

            this.id_4725 = false;
            id_4739(this.Cls_083);
            this.id_4749();
        }
    }

    private static boolean id_4737() {
        int var0 = -1898298568;
        var0 = Integer.rotateLeft(var0 * 866397029, 3) ^ 1130161507;
        int var1 = var0 ^ -1354498996;
        if ((var1 ^ var0) != -1354498996) {
            int var10000 = (563724148 ^ var0) + -1471397744;
        }

        return Cls_834.id_0021();
    }

    private static void id_4748(BlinkModule var0) {
        int var1 = 1415481958;
        var1 = Integer.rotateLeft(var1 * 49197621, 16) ^ -694787062;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 714173274;
        if ((var2 ^ var1) != 714173274) {
            int var10000 = (2127552828 ^ var1) - 320742908;
        }

        var0.id_4749();
    }

    private static class_634 Cls_007(class_310 var0) {
        int var1 = 1421848977;
        var1 = Integer.rotateLeft(var1 * 2052225799, 12) ^ -997374349;
        int var2 = var1 ^ 2145317232;
        if ((var2 ^ var1) != 2145317232) {
            int var10000 = (727793889 ^ var1) + -783596131;
        }

        return var0.method_1562();
    }

    private static void id_4736(BlinkModule var0) {
        int var1 = 1942185313;
        var1 = Integer.rotateLeft(var1 * -1329260895, 16) ^ 473442287;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ 581952569;
        if ((var2 ^ var1) != 581952569) {
            int var10000 = (1366065496 ^ var1) + 603808850;
        }

        var0.id_4749();
    }

    private static String[] id_4741(String var0) {
        int var1 = -1343112784;
        var1 = Integer.rotateLeft(var1 * -930856401, 18) ^ -2146142969;
        int var2 = var1 ^ 1141233439;
        if ((var2 ^ var1) != 1141233439) {
            int var10000 = (-336302417 ^ var1) + 1968887499;
        }

        return var0.split("\u0002\u000e", -1);
    }

    private static String[] old0bymeu(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_4750(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 384143341;
            var6 = Integer.rotateLeft(var6 * 931111345, 15) ^ -2020974208;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = var1 ^ var6;
            int var7 = var6 ^ -699570887;
            if ((var7 ^ var6) != -699570887) {
                int var10000 = (-1062671660 ^ var6) - -1698464895;
            }

            if ((437 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1079535148) + id_2641 ^ Integer.reverse(var2 + var5 * -807939), 24) - id_4733);
        }

        return new String(var4);
    }

    private void id_4749() {
        if (mc.field_1724 == null) {
            this.id_4723 = null;
            this.id_4724 = class_243.field_1353;
        } else {
            this.id_4723 = mc.field_1724.method_5829();
            this.id_4724 = mc.field_1724.method_19538();
        }
    }

    private static void id_4747(Cls_447 var0) {
        int var1 = 718261441;
        var1 = Integer.rotateLeft(var1 * 152272043, 14) ^ -1660033377;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 656325166;
        if ((var2 ^ var1) != 656325166) {
            int var10000 = (231831279 ^ var1) - 1672148858;
        }

        var0.id_0237();
    }

    private static void id_4744(Cls_447 var0) {
        int var1 = id_4742.id_4743(-2050425468);
        int var2 = var1 ^ -227566207;
        if ((var2 ^ var1) != -227566207) {
            int var10000 = Integer.rotateLeft(2007457797 ^ var1, 17) - -2120073258;
            var10000 = (int)(-5398181837751915697L ^ var1 ^ 6989730770138482682L);
        }

        var0.id_0237();
    }

    private static void id_4745(BlinkModule var0) {
        int var1 = -55504328;
        var1 = Integer.rotateLeft(var1 * -1141587351, 18) ^ 1619358991;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 19);
        int var2 = var1 ^ -901816081;
        if ((var2 ^ var1) != -901816081) {
            int var10000 = (915305175 ^ var1) - -776838662;
        }

        var0.id_4749();
    }

    private void id_4746(class_2596 var1) {
        try {
            int var4 = -1406290553;
            var4 = Integer.rotateLeft(var4 * 964032407, 17) ^ 1778227013;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 15);
            int var5 = var4 ^ 1777432783;
            if ((var5 ^ var4) != 1777432783) {
                int var10000 = (-975385272 ^ var4) - 2010061966;
            }

            if ((211 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (mc.method_1562() != null) {
            boolean var2 = Cls_768.id_4385;
            Cls_768.id_4385 = true;

            try {
                Cls_007(mc).method_52787(var1);
            } finally {
                Cls_768.id_4385 = var2;
            }
        }
    }

    private static CallSite bbg7gdhntdvpbb(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ x6b1667rk8tt ^ var1.hashCode() ^ var5 + x6f29te ^ var8 * 405331683 ^ x6b1667rk8tt, 16) ^ x6f29te
                );
            }

            String[] var9 = old0bymeu(new String(var7));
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

    private static boolean id_2780(Cls_214 var0) {
        int var1 = 1950672655;
        var1 = Integer.rotateLeft(var1 * 232118487, 9) ^ 11419453;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -372806192;
        if ((var2 ^ var1) != -372806192) {
            int var10000 = (-1652323617 ^ var1) - 683463114;
        }

        return var0.id_0179();
    }

    private void id_4728(Cls_729 var1) {
        int var3 = -1895996925;
        var3 = Integer.rotateLeft(var3 * 21554363, 27) ^ 1640790608;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 5);
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 11);
        int var4 = var3 ^ -1599914536;
        if ((var4 ^ var3) != -1599914536) {
            int var10000 = (777936859 ^ var3) - 516163780;
        }

        if (!this.id_4725 && mc.field_1724 != null && !mc.method_1542()) {
            class_2596 var2 = var1.id_2280();
            if (this.id_4740(var2)) {
                this.id_4722.add(var2);
                var1.id_4322();
                if (this.id_4722.size() >= this.id_4716.id_0175()) {
                    this.id_4738();
                }
            }
        }
    }
}
