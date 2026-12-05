package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import us.movy.moondlc.mixin.accessors.PlayerListEntryAccessor;

public class Cls_667 {
    public static Supplier id_0920;
    public static boolean id_0917;
    private static final int Cls_811 = -2065077904;
    private static final int id_6053 = -1638331420;
    private static final int id_8211 = 1881215597;
    private static final int id_7138 = 361532292;
    private static final int esxpuwqb134 = -2084279879;
    private static final int smv7hu21eh6 = -2066167999;



    public static Supplier id_2663() {
        int var0 = 1635153488;
        var0 = Integer.rotateLeft(var0 * 1953642665, 22) ^ 627415549;
        int var1 = var0 ^ 1085312292;
        if ((var1 ^ var0) != 1085312292) {
            int var10000 = (566688628 ^ var0) - 427111079;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_0917 ? id_0920 : null;
        }
    }

    private static class_2561 id_4726(String var0) {
        int var1 = Cls_643.id_9754(-928229255);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ 1791260293;
        if ((var2 ^ var1) != 1791260293) {
            int var10000 = (Integer.rotateLeft(-1570230532 ^ var1, 7) - -1359261761) * -1570230531;
        }

        return class_2561.method_30163(var0);
    }

    public Cls_046 id_8082() {
        int var1 = Cls_643.id_9754(2034130886);
        int var2 = var1 ^ -1233058689;
        if ((var2 ^ var1) != -1233058689) {
            int var10000 = (Integer.rotateLeft(-809542727 ^ var1, 12) + 747223714) * -809542727;
            var10000 = (int)(940677845143055183L ^ var1 ^ 1619188214499227594L);
        }

        return id_10009(id_10010(Cls_104.id_0856("skin", Cls_667::id_10011), "action", p -> id_10012((Cls_142)p)), "name", p -> id_10013((Cls_142)p)).id_0855(this::id_10014).id_0839();
    }

    private static String id_9565(String var0, int var1, int var2, int var3) {
        int var4 = -2129208902;
        var4 = Integer.rotateLeft(var4 * 2010961859, 24) ^ -1405658900;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 22);
        var4 = var1 ^ var4;
        int var5 = var4 ^ 367821458;
        if ((var5 ^ var4) != 367821458) {
            int var10000 = (-1795531992 ^ var4) - 1771335804;
        }

        return id_1951(var0, var1, var2, var3);
    }

    private static String id_9860(String var0, int var1, int var2, int var3) {
        int var4 = 1709037410;
        var4 = Integer.rotateLeft(var4 * -1964386009, 27) ^ 1028028346;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var3 ^ var4, 8);
        int var5 = var4 ^ 524668873;
        if ((var5 ^ var4) != 524668873) {
            int var10000 = (2056788139 ^ var4) + -1904639891;
        }

        return id_1951(var0, var1, var2, var3);
    }

    private static String id_7536(String var0, int var1, int var2, int var3) {
        int var4 = Cls_643.id_9754(-1525231844);
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 9);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -834489442;
        if ((var5 ^ var4) != -834489442) {
            int var10000 = Integer.rotateRight(1800699010 ^ var4, 16) + 60338937;
        }

        return id_1951(var0, var1, var2, var3);
    }

    private void id_10014(Cls_041 var1) {
        int var5 = -382497885;
        var5 = Integer.rotateLeft(var5 * 838560041, 11) ^ 1534671133;
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 21);
        var5 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 4);
        int var6 = var5 ^ -763395124;
        if ((var6 ^ var5) != -763395124) {
            int var10000 = (994838639 ^ var5) + -332950825;
        }

        if (!Cls_834.id_0021()) {
            id_10015();
        }

        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)Cls_315(var1).get(1);
        if ("off".equalsIgnoreCase(var2)) {
            if (!id_0917) {
                id_0847.id_0848(id_4726("Skin alr".concat("eady reset!")));
            } else {
                id_0920 = null;
                id_0917 = false;
                id_1722().id_0924(null);
                id_10016(class_2561.method_30163("Skin successf".concat("ully reset!")));
            }
        } else if ("set".equalsIgnoreCase(var2)) {
            if (var3 == null || var3.trim().isEmpty()) {
                id_0847.id_0850(id_10017("Please specify a skin name!"));
                return;
            }

            try {
                id_0920 = id_0051(var3);
                id_0917 = true;
                id_10018(Cls_033.id_0915(), var3);
                id_0847.id_0848(class_2561.method_30163("Skin set: " + var3));
            } catch (Exception var7) {
                id_0847.id_0850(
                    class_2561.method_30163(
                        id_7536(
                            "뚖\ue193\u18fd돛\uea3cԘ밾흕ྫྷꛆ퇻id_10019ꌹ\uda30畁궾쒞翴障셥砂",
                            id_10020(-2005952095) ^ -534899756,
                            Integer.rotateLeft(-205150840 ^ 348225574, 10),
                            Integer.rotateLeft(-2104943711 ^ 1516112785, 27)
                        )
                    )
                );
            }
        }
    }

    private static void id_10013(Cls_142 var0) {
        int var1 = 921194435;
        var1 = Integer.rotateLeft(var1 * -1255454273, 7) ^ 969715451;
        int var2 = var1 ^ -1117538537;
        if ((var2 ^ var1) != -1117538537) {
            int var10000 = (-1953761068 ^ var1) + -760979702;
        }

        var0.id_0827();
    }

    private static CallSite Cls_685(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1269799829;
            var15 = Integer.rotateLeft(var15 * -339001875, 6) ^ -531787928;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ 1426769186;
            if ((var16 ^ var15) != 1426769186) {
                int var10000 = (514154167 ^ var15) + 1205983713;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8211 ^ var1.hashCode() ^ var5 + id_7138 ^ var8 * 1761108589 ^ id_8211, 25) ^ id_7138);
            }

            String[] var9 = id_10021(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static void id_10011(Cls_104 var0) {
        int var3 = 0;
        int var1 = 1730527101;
        var1 = Integer.rotateLeft(var1 * 731279629, 9) ^ -1546188387;
        int var2 = Integer.reverse(Integer.reverse(1408841579 + var1));

        while (true) {
            switch (var2 - var1) {
                case -1898900110:
                    int var54 = Integer.rotateLeft(-1000372955 ^ var1, 11) - -873546058;
                    var54 = (int)(499102516455467855L ^ var1 ^ -6106736946254864373L);
                    var2 = 1408841579 + var1 ^ -1212118959 ^ -1212118959;
                    var3 += 3;
                    break;
                case -1097234255:
                    int var52 = Integer.rotateRight(323641703 ^ var1, 5) - 1516202676;
                    var2 = -850745268 + var1 ^ -1789977203 ^ -1789977203;
                    var52 = Integer.rotateLeft(-2087943072 ^ var1, 3) + -228481317;

                    try {
                        var3--;
                        if ((4598254624715017539L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = 1408841579 + var1;
                    } catch (IllegalArgumentException var8) {
                        var2 = 1408841579 + var1 ^ 797948481 ^ 797948481;
                    }
                    break;
                case -1056837776:
                    int var51 = Integer.rotateLeft(-702275040 ^ var1, 13) + -222445285;
                    Cls_834.id_0022();

                    try {
                        var3 -= 3;
                        if ((-377643705483670093L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = 1387985261 + var1 ^ -1646513529 ^ -1646513529;
                    } catch (ArithmeticException var9) {
                        var2 = 1387985261 + var1;
                    }

                    var3 -= 2;
                    break;
                case -618519547:
                    int var46 = (Integer.rotateLeft(-1750596111 ^ var1, 5) + 1639339882) * -1750596111;
                    var46 = (int)(6132402735948294991L ^ var1 ^ -6131506744205441052L);
                    var2 = -1755096217 + var1 + -1975927028 - -1975927028;
                    var46 = (Integer.rotateLeft(-1551174895 ^ var1, 7) + -768537014) * -1551174895;
                    var46 = (int)(7005451664603016015L ^ var1 ^ 5127492324220825505L);
                    var2 = 1519777916 + var1 ^ -1562246350 ^ -1562246350;
                    var46 = Integer.rotateRight(798547491 ^ var1, 8) + -941587080;
                    var2 = Integer.reverse(Integer.reverse(1408841579 + var1));
                    var3 += 3;
                    break;
                case -161739458:
                    int var43 = Integer.rotateLeft(-1109554939 ^ var1, 10) - 36779734;
                    var43 = (int)(9182601287371647823L ^ var1 ^ -5548290592460942577L);
                    var43 = (int)(-4371026449997183583L ^ var1 ^ 19347669912923004L);
                    var2 = (int)(1408841579 + var1 ^ 889667508388936578L ^ 889667508388936578L);
                    var3 -= 2;
                    break;
                case 366883253:
                    int var41 = Integer.rotateRight(-1411649977 ^ var1, 8) - -738231852;
                    var2 = Integer.reverse(Integer.reverse(-1329507677 + var1));
                    var41 = (Integer.rotateRight(157243126 ^ var1, 4) - 652814085) * 157243127;

                    try {
                        var3 += 4;
                        var2 = 1408841579 + var1 ^ -147188283 ^ -147188283;
                    } catch (IllegalStateException var7) {
                        var2 = (int)(1408841579 + var1 ^ 7110489380531239508L ^ 7110489380531239508L);
                    }

                    var3 += 4;
                    break;
                case 395228855:
                    int var37 = Integer.rotateRight(-344878197 ^ var1, 16) + -2028045040;
                    var2 = -313488750 + var1 + -874900029 - -874900029;
                    var37 = (Integer.rotateLeft(177859668 ^ var1, 4) - 1291926887) * 177859669;
                    var37 = (int)(4531655555963340940L ^ var1 ^ -6620538230682955754L);
                    var2 = Integer.reverse(Integer.reverse(-7379773 + var1));
                    var37 = (int)(-3408456630817088846L ^ var1 ^ -8579002049935307596L);
                    var2 = 1408841579 + var1;
                    var3 -= 4;
                    break;
                case 452316401:
                    int var34 = Integer.rotateRight(1189269158 ^ var1, 11) - -1714117291;
                    var2 = -1230354471 + var1 + 766561640 - 766561640;
                    var34 = Integer.rotateLeft(2092839405 ^ var1, 18) - 526756590;
                    var34 = (int)(-4752247790412436657L ^ var1 ^ -4408879886736240184L);

                    try {
                        var3 -= 2;
                        if ((6403479896087125881L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(Integer.reverse(1408841579 + var1));
                    } catch (UnsupportedOperationException var5) {
                        var2 = 1408841579 + var1;
                    }

                    var3 -= 3;
                    break;
                case 1196821287:
                    int var33 = Integer.rotateRight(-2131995354 ^ var1, 3) - -1594102059;

                    try {
                        var3 += 3;
                        if ((7184481011694602861L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = Integer.reverse(Integer.reverse(1408841579 + var1));
                    } catch (IllegalArgumentException var4) {
                        var2 = (int)(1408841579 + var1 ^ 4667423592982056850L ^ 4667423592982056850L);
                    }

                    var3 -= 2;
                    break;
                case 1277210728:
                    int var29 = (Integer.rotateLeft(828383281 ^ var1, 9) + -16677590) * 828383281;
                    var29 = (int)(-877482794524808369L ^ var1 ^ -2204367869138417036L);
                    var2 = Integer.reverse(Integer.reverse(-1614377459 + var1));
                    var29 = Integer.rotateRight(-708643798 ^ var1, 13) + -419876783;
                    var29 = (int)(7401359262657999677L ^ var1 ^ 3414536925373882556L);
                    var2 = Integer.reverse(Integer.reverse(1408841579 + var1));
                    var3 += 5;
                    break;
                case 1387985261:
                    int var28 = (Integer.rotateLeft(1796315088 ^ var1, 16) + -75562645) * 1796315089;
                    var0.WaypointsModule("Manage custom skin");
                    return;
                case 1408841579:
                    int var23 = (Integer.rotateLeft(-1674353603 ^ var1, 6) - -292109666) * -1674353603;
                    var23 = (int)(6809946213577976655L ^ var1 ^ 7597716719833518290L);
                    if (!Cls_834.id_0021()) {
                        var2 = 673475074 + var1 ^ 1030014341 ^ 1030014341;
                        var23 = (Integer.rotateLeft(1673255409 ^ var1, 15) + 404554602) * 1673255409;
                        var23 = (int)(-6842806440087458993L ^ var1 ^ 1362483035739058115L);
                        var2 = Integer.reverse(Integer.reverse(-1056837776 + var1));
                        var3 += 3;
                    } else {
                        var2 = 1387985261 + var1 ^ -2030103903 ^ -2030103903;
                        var23 = (Integer.rotateLeft(427573784 ^ var1, 6) + 443129891) * 427573785;
                    }
                    break;
                case 1605883340:
                    int var21 = (Integer.rotateLeft(189554524 ^ var1, 4) - 1654467423) * 189554525;
                    var2 = Integer.reverse(Integer.reverse(203586408 + var1));
                    var21 = (Integer.rotateLeft(-1762223984 ^ var1, 5) + 1278875819) * -1762223983;

                    try {
                        var3 += 4;
                        if ((737528911431427685L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(Integer.reverse(1408841579 + var1));
                    } catch (UnsupportedOperationException var6) {
                        var2 = (int)(1408841579 + var1 ^ -4711928324280943305L ^ -4711928324280943305L);
                    }
                    break;
                default:
                    int var10000 = Integer.rotateRight(-1912427666 ^ var1, 4) - 917528973;
                    var2 = (int)(1408841579 + var1 ^ -4767315848360567332L ^ -4767315848360567332L);
            }
        }
    }

    private static void id_10012(Cls_142 var0) {
        int var1 = Cls_643.id_9754(-1958294699);
        int var2 = var1 ^ 2086310654;
        if ((var2 ^ var1) != 2086310654) {
            int var10000 = Integer.rotateRight(-149136981 ^ var1, 17) + -255034640;
        }

        var0.id_0831("off", "set");
    }

    private static List Cls_315(Cls_041 var0) {
        int var1 = -2081424839;
        var1 = Integer.rotateLeft(var1 * 59969839, 7) ^ 877845697;
        int var2 = var1 ^ -585844927;
        if ((var2 ^ var1) != -585844927) {
            int var10000 = (1593527672 ^ var1) + 588095627;
        }

        return var0.arguments();
    }

    private static void id_10016(class_2561 var0) {
        int var1 = Cls_643.id_9754(162091120);
        int var2 = var1 ^ -299499968;
        if ((var2 ^ var1) != -299499968) {
            int var10000 = (Integer.rotateLeft(-410210768 ^ var1, 15) + 241612555) * -410210767;
        }

        id_0847.id_0848(var0);
    }

    private static Cls_104 id_10009(Cls_104 var0, String var1, Consumer var2) {
        int var3 = Cls_643.id_9754(-6091616);
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 29);
        int var4 = var3 ^ -1768150054;
        if ((var4 ^ var3) != -1768150054) {
            int var10000 = (Integer.rotateRight(1765746554 ^ var3, 16) + -1023187199) * 1765746555;
        }

        return var0.id_0854(var1, var2);
    }

    public static Supplier id_0921(String var0) {
        try {
            int var5 = 796804622;
            var5 = Integer.rotateLeft(var5 * 963339545, 3) ^ 1280532810;
            int var6 = var5 ^ 1023590277;
            if ((var6 ^ var5) != 1023590277) {
                int var10000 = (310180235 ^ var5) + 372701820;
            }

            if ((575 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        UUID var1 = new id_7851().uuidByName(var0);
        if (var1 == null) {
            var1 = id_10022(var0);
        }

        class_310 var2 = class_310.method_1551();
        ProfileResult var3 = var2.method_1495().fetchProfile(var1, false);
        GameProfile var4 = var3 == null ? null : var3.profile();
        if (var4 == null) {
            var4 = new GameProfile(var1, var0);
        }

        return PlayerListEntryAccessor.callTexturesSupplier(var4);
    }

    private static int id_10020(int var0) {
        int var1 = -918950770;
        var1 = Integer.rotateLeft(var1 * 798996849, 17) ^ 2088407994;
        int var2 = var1 ^ -1627017809;
        if ((var2 ^ var1) != -1627017809) {
            int var10000 = (1446789409 ^ var1) - -1538290859;
        }

        return Integer.reverse(var0);
    }

    private static String id_1951(String var0, int var1, int var2, int var3) {
        int var6 = -569536647;
        var6 = Integer.rotateLeft(var6 * 1045834037, 6) ^ -540689879;
        var6 = Integer.rotateRight(var1 ^ var6, 3);
        var6 = var2 ^ var6;
        int var7 = var6 ^ 425491787;
        if ((var7 ^ var6) != 425491787) {
            int var10000 = (-950930894 ^ var6) - -559744243;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1859240593 ^ var2 ^ var5 * -65681249 ^ Cls_811, 26) ^ id_6053);
        }

        return new String(var4);
    }

    private static Cls_104 id_10010(Cls_104 var0, String var1, Consumer var2) {
        int var3 = -199288296;
        var3 = Integer.rotateLeft(var3 * -77328803, 9) ^ 772757002;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 282467824;
        if ((var4 ^ var3) != 282467824) {
            int var10000 = (-456587288 ^ var3) + -1969965809;
        }

        return var0.id_0854(var1, var2);
    }

    private static class_2561 id_10017(String var0) {
        int var1 = 1580488255;
        var1 = Integer.rotateLeft(var1 * 69364363, 16) ^ 1600468836;
        int var2 = var1 ^ -268492011;
        if ((var2 ^ var1) != -268492011) {
            int var10000 = (-1312066262 ^ var1) - 1648565523;
        }

        return class_2561.method_30163(var0);
    }

    private static Cls_033 id_1722() {
        int var0 = 430172372;
        var0 = Integer.rotateLeft(var0 * -337807285, 18) ^ 1848411093;
        int var1 = var0 ^ 13311836;
        if ((var1 ^ var0) != 13311836) {
            int var10000 = (426309512 ^ var0) + -12936294;
        }

        return Cls_033.id_0915();
    }

    private static UUID id_10022(String var0) {
        int var1 = 1738941888;
        var1 = Integer.rotateLeft(var1 * -1882057131, 4) ^ -1891235080;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1210759398;
        if ((var2 ^ var1) != -1210759398) {
            int var10000 = (-797744422 ^ var1) - 660744422;
        }

        return id_8113.id_10023(var0);
    }

    private static String[] id_10021(String var0) {
        int var5 = -295283941;
        var5 = Integer.rotateLeft(var5 * -817946635, 25) ^ -2026325572;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 2);
        int var6 = var5 ^ 2061837320;
        if ((var6 ^ var5) != 2061837320) {
            int var10000 = (-1803323629 ^ var5) - -92600796;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Supplier id_0051(String var0) {
        int var1 = -822383592;
        var1 = Integer.rotateLeft(var1 * 1799566305, 7) ^ -1059130130;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1180251732;
        if ((var2 ^ var1) != -1180251732) {
            int var10000 = (2002625972 ^ var1) - 1211653097;
        }

        return id_0921(var0);
    }

    private static void id_10015() {
        int var0 = Cls_643.id_9754(300523660);
        int var1 = var0 ^ 1040531552;
        if ((var1 ^ var0) != 1040531552) {
            int var10000 = Integer.rotateLeft(804053228 ^ var0, 8) - -770909233;
        }

        Cls_834.id_0022();
    }

    private static void id_10018(Cls_033 var0, String var1) {
        int var2 = -1829808301;
        var2 = Integer.rotateLeft(var2 * 625563117, 20) ^ 735155895;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -340578655;
        if ((var3 ^ var2) != -340578655) {
            int var10000 = (2036103666 ^ var2) - 1904423193;
        }

        var0.id_0924(var1);
    }

    private static String id_10024(String var0, int var1, int var2, int var3) {
        int var4 = -2053352121;
        var4 = Integer.rotateLeft(var4 * 1175088119, 26) ^ -1947810659;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 8);
        var4 = Integer.rotateLeft(var1 ^ var4, 29);
        int var5 = var4 ^ 1976715238;
        if ((var5 ^ var4) != 1976715238) {
            int var10000 = (-263318879 ^ var4) + 446494574;
        }

        return id_1951(var0, var1, var2, var3);
    }

    private static String[] yue51ha63wjvyn(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static CallSite u7touj27emn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ esxpuwqb134 ^ var1.hashCode() ^ var5 + smv7hu21eh6 ^ var8 * -539052903 ^ esxpuwqb134, 3)
                        ^ smv7hu21eh6
                );
            }

            String[] var9 = yue51ha63wjvyn(new String(var7));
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
