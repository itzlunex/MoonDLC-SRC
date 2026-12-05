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
import net.minecraft.class_2248;
import net.minecraft.class_7923;

public final class Cls_589 extends Cls_515 {
    private final Cls_350 id_3725;
    private static final int id_9323 = 1480483069;
    private static final int id_9324 = 846944219;
    private static final int ruoieou2fs = 179678789;
    private static final int x54pihnqbz6 = -347657381;

    public Cls_589(Cls_350 var1, Cls_015 var2) {
        super(var1.getName(), var2::visible);
        this.id_3725 = var1;
    }



    @Override
    public List id_8503(int var1) {
        int var3 = id_0459.id_5445(-881731461);
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 791682550;
        if ((var4 ^ var3) != 791682550) {
            int var10000 = Integer.rotateLeft(-465451635 ^ var3, 15) - -1470854322;
            var10000 = (int)(2806705397108632399L ^ var3 ^ 3031066697679888439L);
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        List var2 = this.id_3725.id_3488();
        return var2.size() <= var1 ? var2 : new ArrayList(var2.subList(0, var1));
    }

    @Override
    public String id_8504(class_2248 var1) {
        int var2 = -832855696;
        var2 = Integer.rotateLeft(var2 * 938748403, 5) ^ 690397491;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1323281865;
        if ((var3 ^ var2) != 1323281865) {
            int var10000 = (-2138829639 ^ var2) - -1518388446;
        }

        return class_7923.field_41175.method_10221(var1).method_12832();
    }

    @Override
    public List id_8505(int var1) {
        int var7 = -358770711;
        var7 = Integer.rotateLeft(var7 * -618012151, 22) ^ 1275561803;
        var7 = Integer.rotateLeft(var1 ^ var7, 20);
        int var8 = var7 ^ -656452913;
        if ((var8 ^ var7) != -656452913) {
            int var10000 = (843236646 ^ var7) + -1066251742;
        }

        ArrayList var2 = new ArrayList();
        String var3 = this.id_8506().toLowerCase();

        for (class_2248 var5 : class_7923.field_41175) {
            String var6 = class_7923.field_41175.method_10221(var5).toString().toLowerCase();
            if (id_9325(var6, var3)) {
                var2.add(var5);
                if (var2.size() >= var1) {
                    break;
                }
            }
        }

        return var2;
    }

    private static CallSite id_9326(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 598116048;
            var15 = Integer.rotateLeft(var15 * -425259249, 23) ^ -470719174;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 28);
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 18);
            int var16 = var15 ^ -1661845387;
            if ((var16 ^ var15) != -1661845387) {
                int var10000 = (-1084963163 ^ var15) + 531383004;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_9323 ^ var1.hashCode()) + var5 + id_9324 + var8 ^ id_9323, 26) + id_9324);
            }

            String[] var9 = id_9327(new String(var7));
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

    private static CallSite o97p02oxqw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ ruoieou2fs ^ var1.hashCode() ^ var5 + x54pihnqbz6 ^ var8 * 1688871965 ^ ruoieou2fs, 15)
                        ^ x54pihnqbz6
                );
            }

            String[] var9 = ngn5d66owz9(new String(var7));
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

    private static void id_9328(Cls_350 var0, class_2248 var1) {
        int var2 = -1860898028;
        var2 = Integer.rotateLeft(var2 * 333177501, 12) ^ 753259604;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -207684665;
        if ((var3 ^ var2) != -207684665) {
            int var10000 = (1653213395 ^ var2) - -1214289540;
        }

        var0.id_6218(var1);
    }

    private static List id_9329(Cls_350 var0) {
        int var1 = 1920703182;
        var1 = Integer.rotateLeft(var1 * -1220172775, 13) ^ -897295402;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1053865633;
        if ((var2 ^ var1) != -1053865633) {
            int var10000 = (-1286286447 ^ var1) + 35888881;
        }

        return var0.id_3488();
    }

    private static boolean id_9330() {
        int var0 = 4734020;
        var0 = Integer.rotateLeft(var0 * -2101834399, 4) ^ -542378847;
        int var1 = var0 ^ -1926475115;
        if ((var1 ^ var0) != -1926475115) {
            int var10000 = (-1922797871 ^ var0) - 1723557503;
        }

        return Cls_834.id_0021();
    }

    private static void id_9331() {
        int var0 = 1526455043;
        var0 = Integer.rotateLeft(var0 * 1972280607, 11) ^ -1350278240;
        int var1 = var0 ^ 1234901543;
        if ((var1 ^ var0) != 1234901543) {
            int var10000 = (325108004 ^ var0) - 1709330136;
        }

        Cls_834.id_0022();
    }

    private static boolean id_9325(String var0, CharSequence var1) {
        int var2 = -1331394818;
        var2 = Integer.rotateLeft(var2 * -1623362499, 6) ^ 1182781683;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 7);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1115255172;
        if ((var3 ^ var2) != -1115255172) {
            int var10000 = (220334210 ^ var2) + 1290112013;
        }

        return var0.contains(var1);
    }

    private static String[] id_9327(String var0) {
        int var5 = 60091167;
        var5 = Integer.rotateLeft(var5 * 40807449, 26) ^ 1404902168;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1823011309;
        if ((var6 ^ var5) != 1823011309) {
            int var10000 = (1866210034 ^ var5) + -637926774;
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

    @Override
    public void id_4264() {
        try {
            int var4 = -1785300088;
            var4 = Integer.rotateLeft(var4 * -791314679, 15) ^ 1888428089;
            int var5 = var4 ^ -1669127961;
            if ((var5 ^ var4) != -1669127961) {
                int var10000 = (152394607 ^ var4) + -1142637563;
            }

            if ((168 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!id_9330()) {
            id_9331();
            throw null;
        }

        for (class_2248 var3 : new ArrayList<class_2248>(this.id_3725.id_3488())) {
            id_8675(this.id_3725, var3);
        }
    }

    private static void id_8675(Cls_350 var0, class_2248 var1) {
        int var2 = -846509921;
        var2 = Integer.rotateLeft(var2 * -1974489041, 16) ^ -882781219;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 16);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -605120391;
        if ((var3 ^ var2) != -605120391) {
            int var10000 = (375771366 ^ var2) + 1049317307;
        }

        var0.id_6218(var1);
    }

    @Override
    public boolean id_2719(class_2248 var1) {
        int var2 = 232497137;
        var2 = Integer.rotateLeft(var2 * -114785303, 8) ^ 700898640;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -2130196941;
        if ((var3 ^ var2) != -2130196941) {
            int var10000 = (-1931716158 ^ var2) + -1571736824;
        }

        return this.id_3725.id_5811(var1);
    }

    @Override
    public int id_6715() {
        int var1 = 715333900;
        var1 = Integer.rotateLeft(var1 * -1732377865, 24) ^ 1280203502;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 422364472;
        if ((var2 ^ var1) != 422364472) {
            int var10000 = (865068084 ^ var1) + -1911715805;
        }

        return id_9329(this.id_3725).size();
    }

    @Override
    public void id_4547(class_2248 var1) {
        int var4 = 0;
        int var2 = 1567905302;
        var2 = Integer.rotateLeft(var2 * 101157707, 28) ^ 1178244952;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = Integer.reverse(Integer.reverse((var2 ^ 1582702408 ^ -510316476) + -510316476));

        while (true) {
            var4 = var3 - -510316476 ^ -510316476 ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == -1512143144) {
                        int var63 = (Integer.rotateLeft(-514086083 ^ var2, 15) - 1316445086) * -514086083;
                        var63 = (int)(2587604959127464783L ^ var2 ^ -616849000490210813L);
                        return;
                    }

                    if (var4 == 1582702408) {
                        int var62 = Integer.rotateLeft(1971652388 ^ var2, 17) - 1064926359;
                        if (!this.id_3725.id_5811(var1)) {
                            try {
                                var4 -= 4;
                                if ((577645306434624827L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = Integer.reverse(Integer.reverse((var2 ^ 1734277195 ^ -510316476) + -510316476));
                            } catch (UnsupportedOperationException var9) {
                                var3 = (int)((var2 ^ 1734277195 ^ -510316476) + -510316476 ^ 2674068108053407098L ^ 2674068108053407098L);
                            }
                        } else {
                            try {
                                var4 -= 3;
                                if ((3881191058727346591L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(Integer.reverse((var2 ^ 1679077983 ^ -510316476) + -510316476));
                            } catch (ArithmeticException var8) {
                                var3 = (var2 ^ 1679077983 ^ -510316476) + -510316476;
                            }

                            var4 -= 3;
                        }
                        continue;
                    }

                    int var56 = (Integer.rotateRight(610198230 ^ var2, 7) - 1809520421) * 610198231;
                    if (var4 == 976576800) {
                        var56 = Integer.rotateLeft(2056363789 ^ var2, 18) - -603987506;
                        var56 = (int)(-5178241063649481905L ^ var2 ^ -6984938873592160873L);
                        var3 = (var2 ^ -567623307 ^ -510316476) + -510316476;
                        var56 = Integer.rotateRight(-602954805 ^ var2, 14) + -1438485296;
                        var3 = (int)((var2 ^ 1582702408 ^ -510316476) + -510316476 ^ -7203157527524584089L ^ -7203157527524584089L);
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 887141640) {
                        var56 = (Integer.rotateRight(2146777914 ^ var2, 18) + -2096116927) * 2146777915;
                        var3 = (int)((var2 ^ 1582702408 ^ -510316476) + -510316476 ^ -7458090523467251476L ^ -7458090523467251476L);
                        var4 -= 4;
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == -652314846) {
                        int var53 = (Integer.rotateLeft(748803837 ^ var2, 8) - 1811326942) * 748803837;
                        var53 = (int)(-1291555901427881137L ^ var2 ^ 932389271325143543L);
                        var53 = (int)(2584790010410529576L ^ var2 ^ -805187426976273809L);
                        var3 = (var2 ^ 1582702408 ^ -510316476) + -510316476 ^ -1004761436 ^ -1004761436;
                        var4 -= 2;
                        continue;
                    }

                    if (var4 == -71977710) {
                        int var50 = (Integer.rotateLeft(-381312072 ^ var2, 16) + 1137472131) * -381312071;
                        var3 = (var2 ^ -1823654307 ^ -510316476) + -510316476 ^ -80659153 ^ -80659153;
                        var50 = (Integer.rotateRight(-1551958790 ^ var2, 7) + -792837759) * -1551958789;
                        var3 = (var2 ^ 332788486 ^ -510316476) + -510316476 ^ 307470636 ^ 307470636;
                        var50 = (Integer.rotateLeft(1791542640 ^ var2, 16) + -223508533) * 1791542641;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1582702408 ^ -510316476) + -510316476));
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == 1734277195) {
                        int var49 = Integer.rotateRight(576868678 ^ var2, 7) - 776304309;
                        this.id_3725.id_6217(var1);

                        try {
                            var4 += 2;
                            if ((2887091482676987267L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (int)((var2 ^ -1512143144 ^ -510316476) + -510316476 ^ 5949023580009589886L ^ 5949023580009589886L);
                        } catch (IllegalArgumentException var7) {
                            var3 = (var2 ^ -1512143144 ^ -510316476) + -510316476;
                        }

                        var4 += 3;
                        continue;
                    }

                    if (var4 == 836585091) {
                        int var46 = (Integer.rotateRight(-810607617 ^ var2, 12) - 714212124) * -810607617;
                        var3 = (var2 ^ -425029990 ^ -510316476) + -510316476;
                        var46 = (Integer.rotateRight(-1900369037 ^ var2, 4) + 1291346472) * -1900369037;
                        var3 = (var2 ^ -289410150 ^ -510316476) + -510316476 + -274284244 - -274284244;
                        var46 = (Integer.rotateLeft(-536953296 ^ var2, 14) + 607561483) * -536953295;
                        var3 = (var2 ^ 1582702408 ^ -510316476) + -510316476;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == 1526191172) {
                        int var44 = (Integer.rotateLeft(-2047942832 ^ var2, 3) + 1011526123) * -2047942831;
                        var3 = (var2 ^ 1515850327 ^ -510316476) + -510316476;
                        var44 = Integer.rotateLeft(-1242893844 ^ var2, 9) - 198240975;
                        var3 = (var2 ^ 1582702408 ^ -510316476) + -510316476 ^ -859064298 ^ -859064298;
                        var4 -= 2;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == -2042933947) {
                        int var41 = (Integer.rotateLeft(785061912 ^ var2, 8) + -1359640029) * 785061913;
                        var3 = (var2 ^ -61816247 ^ -510316476) + -510316476 + -1682540079 - -1682540079;
                        var41 = (Integer.rotateLeft(1985378232 ^ var2, 17) + 1490427523) * 1985378233;
                        var41 = (int)(8877205410281694823L ^ var2 ^ -6060788761033614411L);
                        var3 = (var2 ^ 1582702408 ^ -510316476) + -510316476 + -1990100446 - -1990100446;
                        var4 += 4;
                        continue;
                    }

                    if (var4 == -442029227) {
                        int var40 = (Integer.rotateRight(-1015585581 ^ var2, 11) + -1345137464) * -1015585581;

                        try {
                            var4++;
                            var3 = (int)((var2 ^ 1582702408 ^ -510316476) + -510316476 ^ -6215932274848104282L ^ -6215932274848104282L);
                        } catch (IllegalArgumentException var5) {
                            var3 = (var2 ^ 1582702408 ^ -510316476) + -510316476;
                        }

                        var4 += 5;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == 1583592734) {
                        int var38 = (Integer.rotateLeft(-1712051491 ^ var2, 6) - -1460744194) * -1712051491;
                        var38 = (int)(6577090404096994127L ^ var2 ^ -815007384094565540L);

                        try {
                            if ((1521188374595781595L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (var2 ^ 1582702408 ^ -510316476) + -510316476;
                        } catch (NoSuchElementException var6) {
                            var3 = (int)((var2 ^ 1582702408 ^ -510316476) + -510316476 ^ -3244409024482301445L ^ -3244409024482301445L);
                        }

                        var4 -= 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 1679077983) {
                        int var36 = (Integer.rotateRight(-1774623242 ^ var2, 5) - 894498821) * -1774623241;
                        id_9328(this.id_3725, var1);
                        var36 = (int)(2840592210589792576L ^ var2 ^ 7084640877383508742L);
                        var3 = (var2 ^ -1512143144 ^ -510316476) + -510316476 + 1448770742 - 1448770742;
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -1525511617) {
                        int var33 = (Integer.rotateRight(-1155805030 ^ var2, 10) + -1396973087) * -1155805029;
                        var3 = (var2 ^ 1104399846 ^ -510316476) + -510316476 ^ 1859060171 ^ 1859060171;
                        var33 = (Integer.rotateLeft(1339559901 ^ var2, 12) - -1350071554) * 1339559901;
                        var33 = (int)(-8256608982717371569L ^ var2 ^ -4706117462142699772L);
                        var3 = (var2 ^ 1582702408 ^ -510316476) + -510316476;
                        continue;
                    }

                    int var10000 = Integer.rotateRight(-1878191293 ^ var2, 5) + 1978856536;
            }

            int var57 = (Integer.rotateRight(312544895 ^ var2, 5) - 1172201628) * 312544895;
            var3 = (var2 ^ 1582702408 ^ -510316476) + -510316476 ^ -870785552 ^ -870785552;
        }
    }

    private static String[] ngn5d66owz9(String var0) {
        return var0.split("\u0003\u001e", -1);
    }
}
