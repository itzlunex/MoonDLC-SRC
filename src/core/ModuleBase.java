package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import us.movy.moondlc.Moondlc;

public abstract class ModuleBase implements IModule {
    private final ModuleInfo id_5586 = this.getClass().getAnnotation(ModuleInfo.class);
    private int id_1376;
    private ModuleCategory id_2211;
    private boolean id_5587;
    private boolean id_5588;
    private boolean id_5589 = false;
    private String id_5590;
    private List id_5591 = new ArrayList();
    private final Cls_740 Cls_063 = new Cls_740(1071051056852866435L ^ 1071051056852866223L, 0.0F, Cls_546.id_0201);
    private static final int id_5592 = 958895131;
    private static final int Cls_627 = -187196671;
    private static final int id_1685 = -1077917090;
    private static final int id_1331 = -1634909248;
    private static final int d1yrgrmvo52h = -23813599;
    private static final int dargd944u = -416374991;

    @Override
    public String getName() {
        int var1 = Cls_498.id_5593(2028127630);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -393835794;
        if ((var2 ^ var1) != -393835794) {
            int var10000 = Integer.rotateLeft(-1872474272 ^ var1, 5) + -2138883109;
        }

        return this.id_5590;
    }

    public ModuleBase() {
        this.id_5590 = id_5594(this.id_5586.name());
        ModuleInfo var10001 = this.id_5586;
        this.id_2211 = id_5595(this.id_5586.name(), var10001.category());
        this.id_1376 = this.id_5586.key();
    }



    @Override
    public void nt() {
        int var1 = Cls_498.id_5593(-534236703);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1003281689;
        if ((var2 ^ var1) != 1003281689) {
            int var10000 = (Integer.rotateLeft(-605754120 ^ var1, 14) + -1525264061) * -605754119;
        }
    }

    @Override
    public void nc() {
        int var1 = -253209528;
        var1 = Integer.rotateLeft(var1 * -454809551, 19) ^ 1121366592;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 67429578;
        if ((var2 ^ var1) != 67429578) {
            int var10000 = (-185814910 ^ var1) - 1681695341;
        }
    }

    @Override
    public void Cls_368(boolean var1) {
        int var4 = 0;
        int var2 = -2032332757;
        var2 = Integer.rotateLeft(var2 * -1767394597, 27) ^ 1756081557;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 ? 1 : 0) ^ var2, 28);
        int var3 = -1284248517 + var2;

        while (true) {
            var4 = var3 - var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 400155128) {
                        int var60 = (Integer.rotateRight(228961814 ^ var2, 4) - -1418873883) * 228961815;
                        var3 = -1938871350 + var2 ^ 230283512 ^ 230283512;
                        var60 = Integer.rotateRight(1519712910 ^ var2, 14) - -60295571;
                        var3 = -1284248517 + var2 + -770873989 - -770873989;
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == -1235046544) {
                        int var56 = (Integer.rotateLeft(1739405533 ^ var2, 15) - -1839758850) * 1739405533;
                        var56 = (int)(-6548349443688305841L ^ var2 ^ -3409080769459984402L);
                        var3 = Integer.reverse(Integer.reverse(2063267082 + var2));
                        var56 = (Integer.rotateLeft(1497982076 ^ var2, 14) - -733951425) * 1497982077;
                        var56 = (int)(1701885298329727467L ^ var2 ^ 7071234695571276525L);
                        var3 = (int)(-1284248517 + var2 ^ -1178274448811428477L ^ -1178274448811428477L);
                        var4 -= 5;
                        continue;
                    }

                    int var51 = (Integer.rotateLeft(1597179321 ^ var2, 14) + -1953804126) * 1597179321;
                    var51 = (int)(-7097202953666892977L ^ var2 ^ -6163031941597063470L);
                    if (var4 == 757535576) {
                        var51 = (Integer.rotateRight(651400882 ^ var2, 7) + -1208164663) * 651400883;
                        var3 = -1284248517 + var2;
                        var4 += 4;
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == -1065698502) {
                        int var50 = Integer.rotateRight(-1554103898 ^ var2, 7) - -859336107;

                        try {
                            if ((-3277974816346938845L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = -1284248517 + var2;
                        } catch (NoSuchElementException var5) {
                            var3 = -1284248517 + var2 ^ -2118527502 ^ -2118527502;
                        }

                        var4 += 4;
                        continue;
                    }

                    if (var4 == 655553258) {
                        int var47 = Integer.rotateLeft(2104609229 ^ var2, 18) - 891621134;
                        var47 = (int)(-4628741710848660657L ^ var2 ^ 3643556247002206807L);
                        var3 = -1371835577 + var2;
                        var47 = Integer.rotateRight(964168239 ^ var2, 10) - -102311188;
                        var3 = (int)(-1284248517 + var2 ^ 6254903717967048026L ^ 6254903717967048026L);
                        var4 += 5;
                        continue;
                    }

                    int var45 = (Integer.rotateLeft(1448989496 ^ var2, 13) + 2042245891) * 1448989497;
                    if (var4 == -1987196462) {
                        var45 = Integer.rotateLeft(-1202521656 ^ var2, 10) + 1449778803;

                        try {
                            var3 = (int)(-1284248517 + var2 ^ 5839052018075445562L ^ 5839052018075445562L);
                        } catch (UnsupportedOperationException var6) {
                            var3 = Integer.reverse(Integer.reverse(-1284248517 + var2));
                        }

                        var4 += 3;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == -565936309) {
                        int var42 = Integer.rotateLeft(2007935168 ^ var2, 17) + -2105274757;
                        var3 = Integer.reverse(Integer.reverse(-1617739889 + var2));
                        var42 = (Integer.rotateLeft(-1084333935 ^ var2, 10) + 818630858) * -1084333935;
                        var42 = (int)(9073854588042668879L ^ var2 ^ 6928932175169017352L);
                        var3 = (int)(-1284248517 + var2 ^ -213556534041718645L ^ -213556534041718645L);
                        var4++;
                        continue;
                    }

                    if (var4 == -1284248517) {
                        int var39 = (Integer.rotateRight(-1714749518 ^ var2, 6) + -1544383031) * -1714749517;
                        if (!Cls_430()) {
                            var39 = (int)(4822333598679938144L ^ var2 ^ 4667892831982397449L);
                            var3 = Integer.reverse(Integer.reverse(72059286 + var2));
                            var4--;
                        } else {
                            var3 = (int)(-77307003 + var2 ^ 2227127519315135864L ^ 2227127519315135864L);
                            var39 = Integer.rotateRight(1927181291 ^ var2, 17) + -313677648;
                            var4 -= 4;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -323104076) {
                        int var36 = (Integer.rotateRight(-261881921 ^ var2, 17) - 544839516) * -261881921;
                        var3 = -1325942314 + var2;
                        var36 = (Integer.rotateRight(90785918 ^ var2, 3) - -1407359363) * 90785919;
                        var36 = (int)(6444863940627029479L ^ var2 ^ 9099471555828195120L);
                        var3 = -1284248517 + var2 + 1857075638 - 1857075638;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == -1721391971) {
                        int var33 = (Integer.rotateLeft(-368674567 ^ var2, 16) + 1529234786) * -368674567;
                        var33 = (int)(2933205395295234895L ^ var2 ^ 5834557465718029496L);
                        var3 = 1918997898 + var2 ^ 387236112 ^ 387236112;
                        var33 = Integer.rotateRight(-1237188474 ^ var2, 9) - 375107445;
                        var3 = (int)(-1284248517 + var2 ^ 4746884600225068178L ^ 4746884600225068178L);
                        continue;
                    }

                    if (var4 == -77307003) {
                        int var31 = Integer.rotateLeft(273275137 ^ var2, 5) + -45160870;
                        var31 = (int)(-3243868006340302001L ^ var2 ^ 1371490234993739815L);
                        this.id_1384((boolean)var1, true);
                        return;
                    }
                    break;
                case 6:
                    if (var4 == 72059286) {
                        int var29 = (Integer.rotateLeft(-328615371 ^ var2, 16) - -1523897434) * -328615371;
                        var29 = (int)(3376314370904877903L ^ var2 ^ -3071310797407129497L);
                        id_5596();
                        throw null;
                    }
                    break;
                case 7:
                    if (var4 == 2128592183) {
                        int var10000 = (Integer.rotateRight(-1292292909 ^ var2, 9) + -1333130040) * -1292292909;
                        var3 = -1382605620 + var2 + -1436547382 - -1436547382;
                        var10000 = (Integer.rotateLeft(-1470416932 ^ var2, 8) - 1734959839) * -1470416931;
                        var10000 = (int)(-3748238792920518906L ^ var2 ^ -3158639656763246042L);
                        var3 = -1284248517 + var2;
                        continue;
                    }
            }

            int var53 = (Integer.rotateLeft(-321337063 ^ var2, 16) + -1298269886) * -321337063;
            var53 = (int)(3344599078260763471L ^ var2 ^ 3690844043089670405L);
            var3 = -1284248517 + var2 + 1166696250 - 1166696250;
        }
    }

    @Override
    public void ncK() {
    }

    @Override
    public void id_2790() {
        int var1 = 2142556980;
        var1 = Integer.rotateLeft(var1 * -1229812449, 18) ^ 140273507;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2046391972;
        if ((var2 ^ var1) != 2046391972) {
            int var10000 = (105751952 ^ var1) - -119996359;
        }

        id_5597(this, false, false);
    }

    private static CallSite Cls_612(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 540454001;
            var15 = Integer.rotateLeft(var15 * -1041445907, 21) ^ -1682144602;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 27);
            int var16 = var15 ^ 578983597;
            if ((var16 ^ var15) != 578983597) {
                int var10000 = (45365980 ^ var15) - 1764892214;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_1685 ^ var1.hashCode()) + var5 + id_1331 + var8 ^ id_1685, 13) + id_1331);
            }

            String[] var9 = id_5598(new String(var7));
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

    @Override
    public void id_3000() {
        try {
            int var1 = 1746688585;
            var1 = Integer.rotateLeft(var1 * 238811309, 10) ^ 1892591554;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 2129015113;
            if ((var2 ^ var1) != 2129015113) {
                int var10000 = (385510144 ^ var1) - 1403387312;
            }

            if ((207 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_5599();
        }

        id_3861(this, !this.id_5587, false);
    }

    @Override
    public void Cls_149() {
        int var1 = 546265105;
        var1 = Integer.rotateLeft(var1 * -361083635, 24) ^ 129208466;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1371143986;
        if ((var2 ^ var1) != -1371143986) {
            int var10000 = (-1899407137 ^ var1) - 139490362;
        }

        Cls_221(this, true, false);
    }

    @Override
    public void id_1384(boolean var1, boolean var2) {
        int var3 = -2145728679;
        var3 = Integer.rotateLeft(var3 * -1598251545, 22) ^ 531175888;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft((var2 ? 1 : 0) ^ var3, 27);
        int var4 = var3 ^ -672054701;
        if ((var4 ^ var3) != -672054701) {
            int var10000 = (1475052810 ^ var3) - -203079958;
        }

        if (!id_5600()) {
            Cls_834.id_0022();
            throw null;
        }

        if (this.id_5587 != var1) {
            this.id_5587 = var1;
            if (!(this instanceof MenuModule) && !var2) {
                ToggleSoundsModule.id_0116(this.id_5587);
            }

            if (this.id_5587) {
                id_5601(Moondlc.getInstance()).id_3618(this);
                if (!var2) {
                    id_5602(
                        Moondlc.getInstance().getNotificationManager(),
                        Cls_754.id_0119,
                        this.id_5590.replace(" ", "")
                            + " "
                            + id_5603(id_5604("㨎㨅㨊㨉㨇㨎㨏", id_5605(-548202646 ^ 955267185, 21), Integer.rotateLeft(1464105821 ^ -1995251870, 9), 2146692228 ^ -1405091515))
                            + (Cls_681.id_5606() == Cls_474.Cls_259 ? id_3556.id_5607(this.id_5590) : "")
                    );
                }

                id_5608(this);
            } else {
                Moondlc.getInstance().getEventManager().id_2585(this);
                if (!var2) {
                    id_5609(Moondlc.getInstance())
                        .id_1397(
                            Cls_754.id_0120,
                            this.id_5590.replace(" ", "")
                                + " "
                                + id_5610(id_5611("㽼㽱㽫㽹㽺㽴㽽㽼", -1207568984 ^ 1685438027, id_5612(726338982 ^ -1411986164, 11), 499931541 + -1243114452))
                                + (id_5286() == Cls_474.Cls_259 ? id_3556.id_5607(this.id_5590) : "")
                        );
                }

                this.nc();
            }
        }
    }

    private static CallSite ee32156fmq51(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ d1yrgrmvo52h ^ var1.hashCode() ^ var5 + dargd944u + var8 * -843004377) + d1yrgrmvo52h) ^ dargd944u
                );
            }

            String[] var9 = euac73uddw(new String(var7));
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

    @Override
    public boolean id_0007() {
        int var1 = -333929580;
        var1 = Integer.rotateLeft(var1 * -1310228773, 6) ^ -2087681881;
        int var2 = var1 ^ 849668108;
        if ((var2 ^ var1) != 849668108) {
            int var10000 = (-558085224 ^ var1) + -1461077300;
        }

        return this.id_5587;
    }

    private static void id_5602(Cls_311 var0, Cls_754 var1, String var2) {
        int var3 = -198198384;
        var3 = Integer.rotateLeft(var3 * 1792100451, 13) ^ -1562619868;
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 3);
        int var4 = var3 ^ -412090940;
        if ((var4 ^ var3) != -412090940) {
            int var10000 = (322979412 ^ var3) + 2047891789;
        }

        var0.id_1397(var1, var2);
    }

    private static String id_5613(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1951374880;
            var6 = Integer.rotateLeft(var6 * 506402511, 6) ^ -1118779581;
            var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 25);
            var6 = Integer.rotateRight(var1 ^ var6, 22);
            int var7 = var6 ^ -1209912646;
            if ((var7 ^ var6) != -1209912646) {
                int var10000 = (-1012028262 ^ var6) + 1811763200;
            }

            if ((567 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -337256019) + var5 ^ id_5592, 12) ^ var2 + Cls_627);
        }

        return new String(var4);
    }

    private static boolean id_5600() {
        int var0 = Cls_498.id_5593(-832261988);
        int var1 = var0 ^ 676797251;
        if ((var1 ^ var0) != 676797251) {
            int var10000 = (Integer.rotateRight(-432821281 ^ var0, 15) - -459313348) * -432821281;
        }

        return Cls_834.id_0021();
    }

    private static boolean Cls_430() {
        int var0 = Cls_498.id_5593(-1928016940);
        int var1 = var0 ^ 711331967;
        if ((var1 ^ var0) != 711331967) {
            int var10000 = Integer.rotateRight(-1485644885 ^ var0, 7) + 1262893296;
        }

        return Cls_834.id_0021();
    }

    private static String Cls_352(ModuleBase var0) {
        int var1 = Cls_498.id_5593(-565360453);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 22);
        int var2 = var1 ^ 262326462;
        if ((var2 ^ var1) != 262326462) {
            int var10000 = Integer.rotateLeft(-772833275 ^ var1, 13) - 1885216726;
            var10000 = (int)(1395322278276033359L ^ var1 ^ -6845327285143630997L);
        }

        return var0.getName();
    }

    private static String id_5614(String var0, CharSequence var1, CharSequence var2) {
        int var3 = Cls_498.id_5593(-368794301);
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 6);
        int var4 = var3 ^ -2092802824;
        if ((var4 ^ var3) != -2092802824) {
            int var10000 = (Integer.rotateRight(1766259131 ^ var3, 16) + -1007297312) * 1766259131;
        }

        return var0.replace(var1, var2);
    }

    private static Cls_311 id_5609(Moondlc var0) {
        int var1 = -1938525391;
        var1 = Integer.rotateLeft(var1 * 1026473533, 19) ^ 121566826;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ -273051627;
        if ((var2 ^ var1) != -273051627) {
            int var10000 = (1674437412 ^ var1) + -234591026;
        }

        return var0.getNotificationManager();
    }

    private static String id_3433(String var0, int var1, int var2, int var3) {
        int var4 = 1657383423;
        var4 = Integer.rotateLeft(var4 * 1192959109, 26) ^ -677936248;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 6);
        var4 = Integer.rotateLeft(var1 ^ var4, 13);
        int var5 = var4 ^ -1439443526;
        if ((var5 ^ var4) != -1439443526) {
            int var10000 = (-923108283 ^ var4) + -1693516838;
        }

        return id_5613(var0, var1, var2, var3);
    }

    private static ModuleCategory id_5595(String var0, ModuleCategory var1) {
        int var5 = -715792160;
        var5 = Integer.rotateLeft(var5 * 2098739125, 4) ^ 1309864030;
        var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 26);
        int var6 = var5 ^ 1985180070;
        if ((var6 ^ var5) != 1985180070) {
            int var10000 = (-1559850682 ^ var5) - -1127600937;
        }

        String var2 = id_2793(var0);
        int var3 = var2.indexOf(0);
        if (var3 >= 0) {
            int var4 = var2.length() - 1;
            return var3 < var4 ? ModuleCategory.valueOf(var2.substring(var3 + 1)) : var1;
        } else {
            return var1;
        }
    }

    private static Cls_474 id_5286() {
        int var0 = Cls_498.id_5593(-1905037378);
        int var1 = var0 ^ 561654454;
        if ((var1 ^ var0) != 561654454) {
            int var10000 = Integer.rotateLeft(-1358347000 ^ var0, 8) + 914160435;
        }

        return Cls_681.id_5606();
    }

    private static int id_5615(int var0, int var1) {
        int var2 = -133244903;
        var2 = Integer.rotateLeft(var2 * -904415019, 7) ^ -2033394465;
        var2 = Integer.rotateLeft(var0 ^ var2, 22);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 806466457;
        if ((var3 ^ var2) != 806466457) {
            int var10000 = (-937464960 ^ var2) - 345532214;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_5616(String var0, int var1, int var2, int var3) {
        int var4 = 437117622;
        var4 = Integer.rotateLeft(var4 * 476122761, 22) ^ -427061145;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 4);
        int var5 = var4 ^ -1533642147;
        if ((var5 ^ var4) != -1533642147) {
            int var10000 = (-1097099029 ^ var4) - -329531223;
        }

        return id_5613(var0, var1, var2, var3);
    }

    private static int id_5612(int var0, int var1) {
        int var2 = 289107234;
        var2 = Integer.rotateLeft(var2 * 601793663, 20) ^ 2075042926;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 491742764;
        if ((var3 ^ var2) != 491742764) {
            int var10000 = (208931598 ^ var2) + 1758409628;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_5603(String var0) {
        int var1 = -1539796614;
        var1 = Integer.rotateLeft(var1 * -642672399, 3) ^ -47005087;
        int var2 = var1 ^ 776755273;
        if ((var2 ^ var1) != 776755273) {
            int var10000 = (-1972057805 ^ var1) + -1391439772;
        }

        return Cls_681.id_1398(var0);
    }

    private static void id_5596() {
        int var0 = -653772124;
        var0 = Integer.rotateLeft(var0 * 1719621633, 10) ^ 1048573880;
        int var1 = var0 ^ -1567042231;
        if ((var1 ^ var0) != -1567042231) {
            int var10000 = (2073096173 ^ var0) - 800805416;
        }

        Cls_834.id_0022();
    }

    private static void id_5597(ModuleBase var0, boolean var1, boolean var2) {
        int var3 = Cls_498.id_5593(-1313829329);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = (var1 ? 1 : 0) ^ var3;
        int var4 = var3 ^ 515581332;
        if ((var4 ^ var3) != 515581332) {
            int var10000 = (Integer.rotateRight(-1358189637 ^ var3, 8) + 919038688) * -1358189637;
        }

        var0.id_1384((boolean)var1, var2);
    }

    private static String id_5611(String var0, int var1, int var2, int var3) {
        int var4 = Cls_498.id_5593(173310306);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 445947894;
        if ((var5 ^ var4) != 445947894) {
            int var10000 = (Integer.rotateLeft(281026196 ^ var4, 5) - 195121959) * 281026197;
        }

        return id_5613(var0, var1, var2, var3);
    }

    private static String[] euac73uddw(String var0) {
        return var0.split("\u0005\u0015", -1);
    }

    private static String id_5610(String var0) {
        int var1 = -1664864157;
        var1 = Integer.rotateLeft(var1 * 1219261949, 3) ^ -116389885;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -1059030904;
        if ((var2 ^ var1) != -1059030904) {
            int var10000 = (1545881835 ^ var1) + -1554602523;
        }

        return Cls_681.id_1398(var0);
    }

    private static void id_3861(ModuleBase var0, boolean var1, boolean var2) {
        int var3 = 68625017;
        var3 = Integer.rotateLeft(var3 * -1939444803, 3) ^ 874799169;
        var3 = Integer.rotateRight((var1 ? 1 : 0) ^ var3, 14);
        var3 = Integer.rotateRight((var2 ? 1 : 0) ^ var3, 2);
        int var4 = var3 ^ -439701211;
        if ((var4 ^ var3) != -439701211) {
            int var10000 = (-505572516 ^ var3) - -2048117769;
        }

        var0.id_1384((boolean)var1, (boolean)var2);
    }

    private static String[] id_5598(String var0) {
        int var1 = -2067769736;
        var1 = Integer.rotateLeft(var1 * -714612759, 6) ^ -482552629;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -462922892;
        if ((var2 ^ var1) != -462922892) {
            int var10000 = (1621626124 ^ var1) - 1894879770;
        }

        return var0.split("\u0005\u001b", -1);
    }

    private static void id_5608(ModuleBase var0) {
        int var1 = Cls_498.id_5593(1241623989);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -234194945;
        if ((var2 ^ var1) != -234194945) {
            int var10000 = Integer.rotateRight(-1207182774 ^ var1, 10) + 1305284145;
        }

        var0.nt();
    }

    private static Cls_606 id_5601(Moondlc var0) {
        int var1 = Cls_498.id_5593(-1814450661);
        int var2 = var1 ^ 24360371;
        if ((var2 ^ var1) != 24360371) {
            int var10000 = Integer.rotateLeft(-1834345560 ^ var1, 5) + -956893037;
        }

        return var0.getEventManager();
    }

    private static String id_5604(String var0, int var1, int var2, int var3) {
        int var4 = -1837101165;
        var4 = Integer.rotateLeft(var4 * -158272513, 5) ^ 711495343;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 25);
        var4 = Integer.rotateRight(var3 ^ var4, 24);
        int var5 = var4 ^ -82728138;
        if ((var5 ^ var4) != -82728138) {
            int var10000 = (1771152549 ^ var4) - 1636562285;
        }

        return id_5613(var0, var1, var2, var3);
    }

    private static void id_5599() {
        int var0 = Cls_498.id_5593(1140526574);
        int var1 = var0 ^ -173033729;
        if ((var1 ^ var0) != -173033729) {
            int var10000 = (Integer.rotateLeft(-1235961071 ^ var0, 9) + 413156938) * -1235961071;
            var10000 = (int)(8423443432434101071L ^ var0 ^ -2942958208027114467L);
        }

        Cls_834.id_0022();
    }

    private static int id_5605(int var0, int var1) {
        int var2 = -489269912;
        var2 = Integer.rotateLeft(var2 * 487399747, 11) ^ 679337981;
        var2 = var0 ^ var2;
        int var3 = var2 ^ 1836851777;
        if ((var3 ^ var2) != 1836851777) {
            int var10000 = (-1884653783 ^ var2) - 1977641784;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static void Cls_221(ModuleBase var0, boolean var1, boolean var2) {
        int var3 = 1445840957;
        var3 = Integer.rotateLeft(var3 * -976651089, 13) ^ -613430538;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 3);
        var3 = (var2 ? 1 : 0) ^ var3;
        int var4 = var3 ^ 2091334058;
        if ((var4 ^ var3) != 2091334058) {
            int var10000 = (713748887 ^ var3) + -437553217;
        }

        var0.id_1384(var1, (boolean)var2);
    }

    @Override
    public List<Cls_113> id_1382() {
        int var1 = -1332894334;
        var1 = Integer.rotateLeft(var1 * 2145293605, 3) ^ 1260852046;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 98885951;
        if ((var2 ^ var1) != 98885951) {
            int var10000 = (-1251392323 ^ var1) - 1228250428;
        }

        return this.id_5591;
    }

    @Override
    public ModuleInfo id_2792() {
        int var1 = 116250946;
        var1 = Integer.rotateLeft(var1 * -1903937469, 20) ^ 1516749423;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -27410947;
        if ((var2 ^ var1) != -27410947) {
            int var10000 = (-122657601 ^ var1) + 139503656;
        }

        return this.id_5586;
    }

    public String id_0573(String var1) {
        int var2 = 1209236278;
        var2 = Integer.rotateLeft(var2 * -550930143, 20) ^ 236728383;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 11);
        int var3 = var2 ^ -711024128;
        if ((var3 ^ var2) != -711024128) {
            int var10000 = (-1651648202 ^ var2) - -1314286677;
        }

        return "modules.settings."
            + id_5614(
                Cls_352(this).toLowerCase(),
                id_3433("꺺", Integer.rotateLeft(1962800495 ^ -2038044042, 29), Integer.rotateLeft(-1479205874 ^ 1236997193, 17), id_5615(1381594419 ^ -1099279021, 3)),
                "_"
            )
            + "."
            + var1;
    }

    public void id_5617(ModuleCategory var1) {
        int var2 = 597615794;
        var2 = Integer.rotateLeft(var2 * 121880381, 22) ^ -2060787080;
        int var3 = var2 ^ -1915848343;
        if ((var3 ^ var2) != -1915848343) {
            int var10000 = (-1370448421 ^ var2) + -554626076;
        }

        this.id_2211 = var1;
    }

    @Override
    public boolean id_2794() {
        int var1 = Cls_498.id_5593(-136618368);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ 1436832154;
        if ((var2 ^ var1) != 1436832154) {
            int var10000 = (Integer.rotateRight(-1568731366 ^ var1, 7) + -1312787615) * -1568731365;
        }

        return this.id_5588;
    }

    @Override
    public int id_2791() {
        int var1 = Cls_498.id_5593(-597179467);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 292084861;
        if ((var2 ^ var1) != 292084861) {
            int var10000 = Integer.rotateLeft(-854646840 ^ var1, 12) + -651003789;
        }

        return this.id_1376;
    }

    @Override
    public Cls_740 id_2795() {
        int var1 = 1930760684;
        var1 = Integer.rotateLeft(var1 * -69488517, 8) ^ -1493503820;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -5358787;
        if ((var2 ^ var1) != -5358787) {
            int var10000 = (-1933890863 ^ var1) - -81164659;
        }

        return this.Cls_063;
    }

    @Override
    public void id_0942(int var1) {
        int var2 = Cls_498.id_5593(-359194395);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -879957080;
        if ((var3 ^ var2) != -879957080) {
            int var10000 = Integer.rotateLeft(555469645 ^ var2, 7) - 112934286;
            var10000 = (int)(-2041989423656801457L ^ var2 ^ 4003844217191819907L);
        }

        this.id_1376 = var1;
    }

    @Override
    public ModuleCategory id_2796() {
        int var1 = -1393310375;
        var1 = Integer.rotateLeft(var1 * -1950210585, 24) ^ 1607091679;
        int var2 = var1 ^ -589751884;
        if ((var2 ^ var1) != -589751884) {
            int var10000 = (1881857261 ^ var1) - -256599171;
        }

        return this.id_2211;
    }

    public void id_1612(boolean var1) {
        int var2 = -1849959999;
        var2 = Integer.rotateLeft(var2 * -537138285, 4) ^ -618523748;
        int var3 = var2 ^ -1276054647;
        if ((var3 ^ var2) != -1276054647) {
            int var10000 = (575351368 ^ var2) - 197102995;
        }

        this.id_5588 = var1;
    }

    public void id_5618(String var1) {
        int var2 = 1496840906;
        var2 = Integer.rotateLeft(var2 * 1263330989, 26) ^ 1684636082;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 24);
        int var3 = var2 ^ 1269738504;
        if ((var3 ^ var2) != 1269738504) {
            int var10000 = (312039106 ^ var2) - 305725114;
        }

        this.id_5590 = var1;
    }

    public void id_5619(List var1) {
        int var2 = Cls_498.id_5593(2046840619);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 11);
        int var3 = var2 ^ -940918306;
        if ((var3 ^ var2) != -940918306) {
            int var10000 = (Integer.rotateLeft(-1108674827 ^ var2, 10) - 64063206) * -1108674827;
            var10000 = (int)(9176181857452354383L ^ var2 ^ 5539571690125218657L);
        }

        this.id_5591 = var1;
    }

    @Override
    public boolean id_1408() {
        int var1 = 2118133518;
        var1 = Integer.rotateLeft(var1 * -1867990503, 8) ^ 120530921;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ -1313250660;
        if ((var2 ^ var1) != -1313250660) {
            int var10000 = (-805747310 ^ var1) + 1171978919;
        }

        return this.id_5589;
    }

    private static String id_2793(String var0) {
        try {
            int var11 = 1905658067;
            var11 = Integer.rotateLeft(var11 * -1316698689, 3) ^ -1946784720;
            int var12 = var11 ^ 90345524;
            if ((var12 ^ var11) != 90345524) {
                int var10000 = (1962186983 ^ var11) - -1391976659;
            }

            if ((591 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var13) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var0 == null) {
            return var0;
        }

        if (var0.length() < 2) {
            return var0;
        }

        if (var0.charAt(0) != (1752450942 ^ 1752459037)) {
            return var0;
        }

        int var1 = var0.charAt(1) - (-1730090032 - -1730147888);
        if (var1 >= 0 && var1 <= -1133828306 + 1133828561) {
            int var2 = var0.length() - 2;
            if ((var2 & 1) != 0) {
                return var0;
            }

            int var3 = var2 >> 1;
            char[] var4 = new char[var3];

            for (int var5 = 0; var5 < var3; var5++) {
                int var6 = 2 + (var5 << 1);
                int var7 = var0.charAt(var6) - (Integer.reverse(-1065173319) ^ -1652711165);
                int var8 = var0.charAt(var6 + 1) - (Integer.reverse(-1823144594) ^ 1990216649);
                int var9 = (var7 & 508285529 - 508285274) << Integer.rotateLeft(-1498810863 ^ -1565919727, 9) | var8 & -1846631853 + 1846632108;
                int var10 = (var1 * (-1070541782 - -1070541913) ^ var5 * Integer.rotateLeft(-1405008720 ^ -1405006800, 25) ^ -1957278193 - -1957302494)
                    & (Integer.reverse(1328541864) ^ 353307405);
                var4[var5] = (char)(var9 ^ var10);
            }

            return new String(var4);
        } else {
            return var0;
        }
    }

    private static String id_5594(String var0) {
        try {
            int var3 = -213164795;
            var3 = Integer.rotateLeft(var3 * 263857949, 25) ^ -1418373485;
            var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 20);
            int var4 = var3 ^ -2103302997;
            if ((var4 ^ var3) != -2103302997) {
                int var10000 = (1911126446 ^ var3) + -970236495;
            }

            if ((470 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        String var1 = id_2793(var0);
        int var2 = var1.indexOf(0);
        return var2 >= 0 ? var1.substring(0, var2) : var1;
    }

    @Override
    public void id_1381(boolean var1) {
        int var2 = 979083301;
        var2 = Integer.rotateLeft(var2 * -236007295, 17) ^ -2138092543;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 25);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -158195510;
        if ((var3 ^ var2) != -158195510) {
            int var10000 = (-859209489 ^ var2) + 522351448;
        }

        this.id_5589 = var1;
    }
}
