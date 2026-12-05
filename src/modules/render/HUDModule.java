package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "HUD", category = us.m0vy.moondlc.m0vyguard.ModuleCategory.Cls_213, enabledByDefault = true, desc = "Displays and configures HUD widgets")
public class HUDModule extends ModuleBase {
    private static HUDModule id_4075;
    public final Cls_019 id_4076 = new Cls_019(this, "Widgets").id_0528(true);
    public final Cls_658 id_4077 = new Cls_658(this.id_4076, "Watermark").id_0577();
    public final Cls_658 id_4078 = new Cls_658(this.id_4076, "Keybinds").id_0577();
    public final Cls_658 id_4079 = new Cls_658(this.id_4076, "Potions").id_0577();
    public final Cls_658 Cls_767 = new Cls_658(this.id_4076, "Cooldowns").id_0577();
    public final Cls_658 ModuleCategory = new Cls_658(this.id_4076, "Staffs").id_0577();
    public final Cls_658 id_0453 = new Cls_658(this.id_4076, "Target Info").id_0577();
    public final Cls_658 id_4080 = new Cls_658(this.id_4076, "Armor").id_0577();
    public final Cls_658 id_0782 = new Cls_658(this.id_4076, "Inventory").id_0577();
    public final Cls_658 id_4081 = new Cls_658(this.id_4076, "Radar");
    public final Cls_658 id_4082 = new Cls_658(this.id_4076, "Speed Graph");
    public final Cls_658 id_4083 = new Cls_658(this.id_4076, "XYZ").id_0577();
    public final Cls_658 id_0906 = new Cls_658(this.id_4076, "MusicBar");
    public final Cls_658 id_4084 = new Cls_658(this.id_4076, "Notifi".concat("cations")).id_0577();
    public final Cls_214 Cls_643 = new Cls_214(this, "MoonDL".concat("C Armor Bar"), this::id_3499).id_0305(true);
    public final Cls_214 Cls_600 = new Cls_214(this, "TargetHUD ".concat("Tracking"), this::id_4085).id_0305(true);
    public final Cls_575 id_4086 = new Cls_575(this, "HotBar");
    public final Cls_743 id_4087 = new Cls_743(this.id_4086, "Vanilla");
    public final Cls_743 id_4088 = new Cls_743(this.id_4086, "Modern");
    public final Cls_575 id_1906 = new Cls_575(this, "Status Bars Mode", this::id_4089);
    public final Cls_743 id_4090 = new Cls_743(this.id_1906, "Bars").id_1416();
    public final Cls_743 id_4091 = new Cls_743(this.id_1906, "Default");
    public final Cls_214 id_1695 = new Cls_214(this, "Show Binds", this::id_4092).id_0305(false);
    public final Cls_214 id_1876 = new Cls_214(this, "Bars Glow", this::id_4093).id_0305(true);
    public final Cls_214 id_1878 = new Cls_214(this, "Bars Text", this::id_4094).id_0305(true);
    public final Cls_214 id_1896 = new Cls_214(this, "Custom ".concat("XP Bar"), this::PhysicsAuditorModule).id_0305(true);
    public final Cls_019 id_1795 = new Cls_019(this, "Watermark Elements", this::id_4095);
    public final Cls_658 id_4096 = new Cls_658(this.id_1795, "Name").id_0577();
    public final Cls_658 id_4097 = new Cls_658(this.id_1795, "User").id_0577();
    public final Cls_658 id_4098 = new Cls_658(this.id_1795, "IP").id_0577();
    public final Cls_658 id_4099 = new Cls_658(this.id_1795, "FPS").id_0577();
    public final Cls_658 id_4100 = new Cls_658(this.id_1795, "Time").id_0577();
    public final Cls_658 id_4101 = new Cls_658(this.id_1795, "Lyrics").id_0577();
    public final Cls_366 ModuleBase = new Cls_366(this, "Scale")
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1218235372 ^ -788479374, 12)))
        .id_0154(Float.intBitsToFloat(Integer.reverse(-824818258) ^ 1253831401))
        .id_0155(Float.intBitsToFloat(Integer.reverse(1731709580) ^ 244575462))
        .id_0156(Float.intBitsToFloat(107607 + 1028335734));
    public final Cls_366 id_0432 = new Cls_366(this, "Glassy")
        .id_0157(Float.intBitsToFloat(-976060768 - -2029669933))
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-984097419) ^ -1820907922));
    public final Cls_366 id_4102 = new Cls_366(this, "Darkness")
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-626840328 ^ -1297928984, 26)))
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-940755561 - -2061159017))
        .id_0156(1.0F);
    public final Cls_575 id_4103 = new Cls_575(this, "Widget ".concat("Style"));
    public final Cls_743 id_4104 = new Cls_743(this.id_4103, "Liqu".concat("id Glass"));
    public final Cls_743 id_4105 = new Cls_743(this.id_4103, "Classic");
    public final Cls_743 id_2684 = new Cls_743(this.id_4103, "Transparent").id_1416();
    public final Cls_366 LogoutSpotModule = new Cls_366(this, "Passes")
        .id_0157(Float.intBitsToFloat(-1545886199 ^ -476338679))
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(640269744 + 443957840))
        .id_0156(1.0F);
    public final Cls_366 id_4106 = new Cls_366(this, "Offset")
        .id_0157(Float.intBitsToFloat(Integer.reverse(-1079072623) ^ -933923331))
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1982346525) ^ -2014057583))
        .id_0155(Float.intBitsToFloat(-1931398482 - 1259942574))
        .id_0156(1.0F);
    private static final int id_4107 = 1292676695;
    private static final int EchoHandModule = -799309418;
    private static final int id_4108 = 1881658095;
    private static final int id_3680 = 1785108842;
    private static final int soz8ly6wi6l = 1303224272;
    private static final int pnqqxxhvvq = -1473356961;

    public HUDModule() {
        id_4075 = this;
    }



    private boolean id_3499() {
        try {
            int var1 = -1484766607;
            var1 = Integer.rotateLeft(var1 * -1792047595, 15) ^ 1000988556;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1512527623;
            if ((var2 ^ var1) != 1512527623) {
                int var10000 = (-39381642 ^ var1) - -1432188229;
            }

            if ((931 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_4076.id_0524("Target Info");
        }
    }

    private static HUDModule id_4109() {
        int var0 = -1389031854;
        var0 = Integer.rotateLeft(var0 * 677080667, 14) ^ -2052754911;
        int var1 = var0 ^ 1129818280;
        if ((var1 ^ var0) != 1129818280) {
            int var10000 = (-295524614 ^ var0) + -421106983;
        }

        return id_1874();
    }

    public boolean id_4110() {
        int var1 = Cls_509.id_4111(-71090136);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -559160064;
        if ((var2 ^ var1) != -559160064) {
            int var10000 = Integer.rotateLeft(627615016 ^ var1, 7) + -1945526509;
        }

        return true;
    }

    public boolean id_1662() {
        int var1 = 486738229;
        var1 = Integer.rotateLeft(var1 * 1680526557, 17) ^ 1477271130;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -2011892784;
        if ((var2 ^ var1) != -2011892784) {
            int var10000 = (-1793590555 ^ var1) - 179879671;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_4112(this)
                && this.id_4086
                    .id_0343()
                    .getName()
                    .equals(id_4113("ê­Š\uf4f4è–…\udb53ì‡°\uec42", id_4114(-1107067697 ^ 1573686746, 9), -2146380755 ^ -395842626, Integer.reverse(-1560708570) ^ -861638820));
        }
    }

    private static boolean id_1253(Cls_575 var0, String var1) {
        int var2 = Cls_509.id_4111(-877060899);
        int var3 = var2 ^ -1599006136;
        if ((var3 ^ var2) != -1599006136) {
            int var10000 = (Integer.rotateLeft(1795688085 ^ var2, 16) - -94999738) * 1795688085;
            var10000 = (int)(-6216470895455311025L ^ var2 ^ -6043686551471718748L);
        }

        return var0.id_1907(var1);
    }

    private boolean PhysicsAuditorModule() {
        int var1 = 879847574;
        var1 = Integer.rotateLeft(var1 * -1922806779, 12) ^ -1047776413;
        int var2 = var1 ^ -1916520584;
        if ((var2 ^ var1) != -1916520584) {
            int var10000 = (-1179295762 ^ var1) - -1603961786;
        }

        return !this.id_4086.id_1907("Modern") || !this.id_1906.id_1907("Bars");
    }

    public static float id_4115() {
        int var0 = -1004657160;
        var0 = Integer.rotateLeft(var0 * -1028327599, 13) ^ -1080288462;
        int var1 = var0 ^ -134887920;
        if ((var1 ^ var0) != -134887920) {
            int var10000 = (871097320 ^ var0) - -38687458;
        }

        return id_1874().id_4102.id_1840();
    }

    private static int id_4116(int var0, int var1) {
        int var2 = -1471137420;
        var2 = Integer.rotateLeft(var2 * 846100989, 10) ^ -327433601;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1288654869;
        if ((var3 ^ var2) != -1288654869) {
            int var10000 = (459314847 ^ var2) - 996538698;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static CallSite j8ugvovzfavo7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ soz8ly6wi6l ^ var1.hashCode() ^ var5 + pnqqxxhvvq + var8 * 2102426909) + soz8ly6wi6l) ^ pnqqxxhvvq
                );
            }

            String[] var9 = mmayd9f10qlg(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] mmayd9f10qlg(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_4117(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1190095774;
            var15 = Integer.rotateLeft(var15 * 115763675, 9) ^ -1061744740;
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 15);
            var15 = var4 ^ var15;
            int var16 = var15 ^ -274502734;
            if ((var16 ^ var15) != -274502734) {
                int var10000 = (1454637008 ^ var15) - 1213702962;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4108 ^ var1.hashCode() ^ var5 + id_3680 + var8 * -1981181361) + id_4108) ^ id_3680);
            }

            String[] var9 = id_4118(new String(var7));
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

    public static HUDModule id_1874() {
        int var0 = 1036993581;
        var0 = Integer.rotateLeft(var0 * -139627655, 12) ^ -403948110;
        int var1 = var0 ^ -810682517;
        if ((var1 ^ var0) != -810682517) {
            int var10000 = (-228412602 ^ var0) - -1641551252;
        }

        return id_4075;
    }

    private boolean id_4093() {
        try {
            int var1 = 1351572433;
            var1 = Integer.rotateLeft(var1 * 2091637925, 20) ^ -1989459963;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 2033753188;
            if ((var2 ^ var1) != 2033753188) {
                int var10000 = (699910069 ^ var1) - -453567236;
            }

            if ((404 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_4086.id_1907("Modern") || !this.id_1906.id_1907("Bars");
        }
    }

    private boolean id_4094() {
        int var1 = -1276718146;
        var1 = Integer.rotateLeft(var1 * -1756519813, 23) ^ -1217992945;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1040443375;
        if ((var2 ^ var1) != -1040443375) {
            int var10000 = (1914358703 ^ var1) - -560003727;
        }

        return !this.id_4086.id_1907("Modern") || !this.id_1906.id_1907("Bars");
    }

    private boolean id_4085() {
        int var1 = Cls_509.id_4111(340293540);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1409723479;
        if ((var2 ^ var1) != 1409723479) {
            int var10000 = (Integer.rotateRight(1078909939 ^ var1, 11) + -840285784) * 1078909939;
        }

        return !this.id_4076.id_0524("Target Info");
    }

    private boolean id_4089() {
        int var1 = -1432355310;
        var1 = Integer.rotateLeft(var1 * -1112231287, 23) ^ 1859364787;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -509335891;
        if ((var2 ^ var1) != -509335891) {
            int var10000 = (1262213311 ^ var1) - -160295963;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_4086.id_1907("Modern");
    }

    private boolean id_4092() {
        int var1 = Cls_509.id_4111(132325215);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1718659211;
        if ((var2 ^ var1) != -1718659211) {
            int var10000 = Integer.rotateRight(-1637070806 ^ var1, 6) + 863657041;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_4086.id_1907("Modern");
    }

    private boolean id_4095() {
        int var1 = Cls_509.id_4111(-1052293036);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -118641496;
        if ((var2 ^ var1) != -118641496) {
            int var10000 = (Integer.rotateLeft(967501052 ^ var1, 10) - 1006015) * 967501053;
        }

        return !this.id_4076.id_0524("Watermark");
    }

    public void id_4119() {
        int var1 = 1694247026;
        var1 = Integer.rotateLeft(var1 * -1529446565, 23) ^ 2011660420;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -1526272786;
        if ((var2 ^ var1) != -1526272786) {
            int var10000 = (-1040530276 ^ var1) + 1076078021;
        }
    }

    public static float id_4120() {
        int var0 = 1168783756;
        var0 = Integer.rotateLeft(var0 * 985912665, 22) ^ -863614839;
        int var1 = var0 ^ -1765589796;
        if ((var1 ^ var0) != -1765589796) {
            int var10000 = (-748092080 ^ var0) - 229100820;
        }

        return 1.0F - id_1874().id_0432.id_1840();
    }

    public static boolean id_1887() {
        int var0 = -355513309;
        var0 = Integer.rotateLeft(var0 * 795729209, 10) ^ 442676955;
        int var1 = var0 ^ -654930833;
        if ((var1 ^ var0) != -654930833) {
            int var10000 = (842645580 ^ var0) - -1960341315;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return id_4121() != null && id_4122(id_1874()) && id_1874().id_4103.id_1907("Classic");
        }
    }

    public static boolean id_4123() {
        int var0 = 1665234885;
        var0 = Integer.rotateLeft(var0 * 1814581407, 12) ^ 30668815;
        int var1 = var0 ^ 1675974265;
        if ((var1 ^ var0) != 1675974265) {
            int var10000 = (10756540 ^ var0) + -756396404;
        }

        return id_1874() != null
            && id_4124().id_0007()
            && id_1874().id_4103.id_1907(id_4125("æ¦ˆãŽºä³á©ƒè€‚âµ‡í†¥èžˆ\ue4fbë¸·ì¬¿", id_4126(-1284123980) ^ 200571928, 1873918269 - 125716944, Integer.rotateLeft(1846167075 ^ -423371292, 15)));
    }

    public static float id_4127() {
        int var0 = -1124739226;
        var0 = Integer.rotateLeft(var0 * 352511673, 21) ^ -1443465145;
        int var1 = var0 ^ 51711030;
        if ((var1 ^ var0) != 51711030) {
            int var10000 = (-1075782832 ^ var0) - -938100412;
        }

        return id_4115();
    }

    public static float id_4128() {
        int var0 = -1468123019;
        var0 = Integer.rotateLeft(var0 * -884078557, 14) ^ 1214689608;
        int var1 = var0 ^ 1005836614;
        if ((var1 ^ var0) != 1005836614) {
            int var10000 = (-1819418317 ^ var0) + 259068085;
        }

        return id_1874().ModuleBase.id_1840();
    }

    public static boolean id_1884() {
        int var0 = -1055050942;
        var0 = Integer.rotateLeft(var0 * 266631937, 26) ^ 722109289;
        int var1 = var0 ^ -824720418;
        if ((var1 ^ var0) != -824720418) {
            int var10000 = (264958108 ^ var0) - -1673011673;
        }

        return id_1874() != null
            && id_1874().id_0007()
            && id_1253(
                id_1874().id_4103,
                "Liquid G"
                    .concat(
                        id_4129(
                            "à¼ƒå¤¢âˆŠç»­",
                            Integer.reverse(-1612167509) ^ 1458707764,
                            Integer.rotateLeft(-1227846166 ^ 1338025288, 24),
                            id_4116(-1255223244 ^ -82590715, 21)
                        )
                    )
            );
    }

    public static int Cls_777() {
        int var0 = -365119079;
        var0 = Integer.rotateLeft(var0 * -1300116213, 11) ^ 291073624;
        int var1 = var0 ^ 1688330723;
        if ((var1 ^ var0) != 1688330723) {
            int var10000 = (-1902290822 ^ var0) - 88881178;
        }

        return (int)id_4130().LogoutSpotModule.id_1840();
    }

    public static float id_4131() {
        int var0 = 612327323;
        var0 = Integer.rotateLeft(var0 * -1936133443, 27) ^ -853506131;
        int var1 = var0 ^ 1702282668;
        if ((var1 ^ var0) != 1702282668) {
            int var10000 = (1091148343 ^ var0) + -1117661831;
        }

        return id_4109().id_4106.id_1840();
    }

    public static String id_4132() {
        String var0 = null;
        int var3 = 0;
        int var1 = -1015074934;
        var1 = Integer.rotateLeft(var1 * -1858160405, 27) ^ 801386151;
        int var2 = 1639851869 * -1351758175 + -654752541 ^ var1;

        while (true) {
            var3 = ((var2 ^ var1) - -654752541) * 528586081;
            if (var3 > -67646651) {
                if (var3 > 428903375) {
                    if (var3 > 977603670) {
                        if (var3 == 1595401589) {
                            int var35 = Integer.rotateRight(714635395 ^ var1, 8) + 752105240;
                            Cls_834.id_0022();
                            throw null;
                        }

                        if (var3 == 1639851869) {
                            int var10000 = Integer.rotateRight(1199963403 ^ var1, 11) + -1382595696;
                            if (Cls_834.id_0021()) {
                                var2 = 88654370 * -1351758175 + -654752541 ^ var1;
                            } else {
                                try {
                                    var3 += 5;
                                    if ((6522460800255359251L ^ var1 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var2 = (1595401589 * -1351758175 + -654752541 ^ var1) + -1001513427 - -1001513427;
                                } catch (ArithmeticException var7) {
                                    var2 = Integer.reverse(Integer.reverse(1595401589 * -1351758175 + -654752541 ^ var1));
                                }

                                var3 -= 4;
                            }
                            continue;
                        }
                    } else {
                        if (var3 == 577274327) {
                            int var38 = (Integer.rotateRight(2128955194 ^ var1, 18) + 1646346049) * 2128955195;
                            var2 = (391295673 * -1351758175 + -654752541 ^ var1) + 703744030 - 703744030;
                            var38 = (Integer.rotateLeft(-270689003 ^ var1, 16) - 271819974) * -270689003;
                            var38 = (int)(3273891701681613647L ^ var1 ^ -7268665650116430065L);
                            var2 = Integer.reverse(Integer.reverse(-144755267 * -1351758175 + -654752541 ^ var1));
                            var38 = (Integer.rotateLeft(1052469073 ^ var1, 10) + -1659952630) * 1052469073;
                            var38 = (int)(-285475634999399601L ^ var1 ^ 8045824882756834754L);
                            var2 = Integer.reverse(Integer.reverse(1639851869 * -1351758175 + -654752541 ^ var1));
                            var3 += 4;
                            continue;
                        }

                        if (var3 == 977603670) {
                            return var0;
                        }

                        int var36 = (Integer.rotateLeft(1031292057 ^ var1, 10) + 1978527170) * 1031292057;
                        var36 = (int)(-14941657978574001L ^ var1 ^ 2898210508672356932L);
                    }
                } else {
                    if (var3 == 88654370) {
                        int var50 = Integer.rotateRight(1802072454 ^ var1, 16) - 102915701;
                        var0 = "Modern";
                        var2 = -1184405531 * -1351758175 + -654752541 ^ var1;
                        var50 = (Integer.rotateRight(729350207 ^ var1, 8) - 1208264412) * 729350207;
                        var2 = 977603670 * -1351758175 + -654752541 ^ var1 ^ 433761952 ^ 433761952;
                        var3++;
                        continue;
                    }

                    if (var3 == 161700388) {
                        int var46 = (Integer.rotateRight(2096439378 ^ var1, 18) + 638355753) * 2096439379;
                        var2 = Integer.reverse(Integer.reverse(450700868 * -1351758175 + -654752541 ^ var1));
                        var46 = (Integer.rotateLeft(-788848460 ^ var1, 13) - 1388745991) * -788848459;
                        var46 = (int)(-852584416020267443L ^ var1 ^ -537194357267348089L);
                        var2 = -777219178 * -1351758175 + -654752541 ^ var1;
                        var46 = (int)(-6602639856930151384L ^ var1 ^ -7971271161617652372L);
                        var2 = (int)(1639851869 * -1351758175 + -654752541 ^ var1 ^ -7557938513255328110L ^ -7557938513255328110L);
                        var3 -= 3;
                        continue;
                    }

                    int var43 = Integer.rotateRight(662223490 ^ var1, 7) + -872663815;
                    if (var3 == 428903375) {
                        var43 = (Integer.rotateRight(2053266298 ^ var1, 18) + -700009727) * 2053266299;
                        var2 = -482136609 * -1351758175 + -654752541 ^ var1;
                        var43 = (Integer.rotateRight(1012355643 ^ var1, 10) + 1391498336) * 1012355643;

                        try {
                            var3 += 5;
                            if ((455279331109178773L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (int)(1639851869 * -1351758175 + -654752541 ^ var1 ^ 1808320454417576376L ^ 1808320454417576376L);
                        } catch (IllegalStateException var5) {
                            var2 = 1639851869 * -1351758175 + -654752541 ^ var1 ^ 950130716 ^ 950130716;
                        }

                        var3 += 4;
                        continue;
                    }
                }
            } else if (var3 > -1226474964) {
                if (var3 > -928460309) {
                    if (var3 == -508873018) {
                        int var56 = Integer.rotateLeft(-326330131 ^ var1, 16) - -1453054994;
                        var56 = (int)(3332161041950108495L ^ var1 ^ -8011759588632563283L);
                        var2 = (int)(888658073 * -1351758175 + -654752541 ^ var1 ^ -6742230869843391233L ^ -6742230869843391233L);
                        var56 = (Integer.rotateRight(-948454086 ^ var1, 11) + 735938881) * -948454085;
                        var2 = 2107505577 * -1351758175 + -654752541 ^ var1 ^ 371587931 ^ 371587931;
                        var56 = Integer.rotateRight(-1674865654 ^ var1, 6) + -307983247;
                        var2 = Integer.reverse(Integer.reverse(1639851869 * -1351758175 + -654752541 ^ var1));
                        var3 += 2;
                        continue;
                    }

                    if (var3 == -67646651) {
                        int var53 = (Integer.rotateRight(1860640286 ^ var1, 16) - 1918518493) * 1860640287;
                        var53 = (int)(-4496763750297386683L ^ var1 ^ 8003914567386935009L);
                        var2 = 233674610 * -1351758175 + -654752541 ^ var1 ^ 1431599975 ^ 1431599975;
                        var53 = (int)(5507909194759427600L ^ var1 ^ -1078948770306640591L);
                        var2 = (int)(1639851869 * -1351758175 + -654752541 ^ var1 ^ 3314890566615797758L ^ 3314890566615797758L);
                        var3 -= 2;
                        continue;
                    }

                    int var52 = Integer.rotateRight(-844790133 ^ var1, 12) + -345445872;
                } else {
                    if (var3 == -1145824112) {
                        int var61 = Integer.rotateRight(-1899871646 ^ var1, 4) + 1306765593;
                        var2 = (int)(1061844631 * -1351758175 + -654752541 ^ var1 ^ 1766479125338188174L ^ 1766479125338188174L);
                        var61 = (Integer.rotateLeft(-3907527 ^ var1, 18) + -47888862) * -3907527;
                        var61 = (int)(4428953800808917839L ^ var1 ^ 7023507767343830844L);

                        try {
                            var3 -= 2;
                            if ((-3483215812226455481L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = 1639851869 * -1351758175 + -654752541 ^ var1 ^ -564724396 ^ -564724396;
                        } catch (IllegalStateException var6) {
                            var2 = 1639851869 * -1351758175 + -654752541 ^ var1 ^ 1432655993 ^ 1432655993;
                        }

                        var3++;
                        continue;
                    }

                    if (var3 == -928460309) {
                        int var60 = Integer.rotateRight(403054795 ^ var1, 6) + -316958768;
                        var2 = (int)(1639851869 * -1351758175 + -654752541 ^ var1 ^ 493894575046926483L ^ 493894575046926483L);
                        var3--;
                        continue;
                    }
                }
            } else {
                if (var3 == -1990016293) {
                    int var72 = (Integer.rotateLeft(-1844193071 ^ var1, 5) + -1262165878) * -1844193071;
                    var72 = (int)(5810055750937275215L ^ var1 ^ 1200353449153727635L);
                    var2 = 1639851869 * -1351758175 + -654752541 ^ var1 ^ 477247735 ^ 477247735;
                    var3 -= 5;
                    continue;
                }

                if (var3 == -1743106332) {
                    int var69 = Integer.rotateLeft(-1790032411 ^ var1, 5) - 416814582;
                    var69 = (int)(6340201689044544335L ^ var1 ^ 3080606293580907048L);
                    var2 = Integer.reverse(Integer.reverse(1373910129 * -1351758175 + -654752541 ^ var1));
                    var69 = Integer.rotateLeft(-1969312664 ^ var1, 4) + -845905965;

                    try {
                        if ((38339938655415039L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = Integer.reverse(Integer.reverse(1639851869 * -1351758175 + -654752541 ^ var1));
                    } catch (ArithmeticException var4) {
                        var2 = Integer.reverse(Integer.reverse(1639851869 * -1351758175 + -654752541 ^ var1));
                    }

                    var3--;
                    continue;
                }

                if (var3 == -1226474964) {
                    int var66 = Integer.rotateLeft(652616932 ^ var1, 7) - -1170467113;
                    var2 = -221790616 * -1351758175 + -654752541 ^ var1;
                    var66 = Integer.rotateRight(-1914316125 ^ var1, 4) + 858986744;
                    var2 = Integer.reverse(Integer.reverse(1142866043 * -1351758175 + -654752541 ^ var1));
                    var66 = Integer.rotateRight(-721458649 ^ var1, 13) - -817137164;
                    var2 = (1639851869 * -1351758175 + -654752541 ^ var1) + -267219969 - -267219969;
                    var3 += 3;
                    continue;
                }
            }

            int var64 = Integer.rotateLeft(218120617 ^ var1, 4) + -1754950990;
            var64 = (int)(-3480456142401508529L ^ var1 ^ 2474872143699522228L);
            var2 = Integer.reverse(Integer.reverse(1639851869 * -1351758175 + -654752541 ^ var1));
        }
    }

    public boolean id_0187() {
        int var1 = 989963038;
        var1 = Integer.rotateLeft(var1 * 1203733289, 7) ^ 1146511693;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1729347080;
        if ((var2 ^ var1) != -1729347080) {
            int var10000 = (-1544690970 ^ var1) - 492829437;
        }

        return id_4133(this);
    }

    private static String id_4134(String var0, int var1, int var2, int var3) {
        int var4 = 868522742;
        var4 = Integer.rotateLeft(var4 * 1689206277, 8) ^ -949766807;
        var4 = Integer.rotateRight(var1 ^ var4, 28);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1229845100;
        if ((var5 ^ var4) != -1229845100) {
            int var10000 = (-2055825566 ^ var4) - -1807122019;
        }

        return id_4129(var0, var1, var2, var3);
    }

    private static String id_4129(String var0, int var1, int var2, int var3) {
        int var6 = 1303302937;
        var6 = Integer.rotateLeft(var6 * 942113637, 12) ^ 1430631495;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 21);
        var6 = var2 ^ var6;
        int var7 = var6 ^ -1217054859;
        if ((var7 ^ var6) != -1217054859) {
            int var10000 = (-86252436 ^ var6) + 1725536789;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -881670889) + var2 ^ var5 * 777662079) ^ id_4107) + EchoHandModule);
        }

        return new String(var4);
    }

    private static boolean id_4133(HUDModule var0) {
        int var1 = Cls_509.id_4111(1131292178);
        int var2 = var1 ^ -1409780455;
        if ((var2 ^ var1) != -1409780455) {
            int var10000 = Integer.rotateRight(-392801525 ^ var1, 16) + 781299088;
        }

        return var0.id_4110();
    }

    private static int id_4114(int var0, int var1) {
        int var2 = -1522336640;
        var2 = Integer.rotateLeft(var2 * -1618462457, 7) ^ -972770157;
        var2 = Integer.rotateLeft(var0 ^ var2, 12);
        int var3 = var2 ^ -1386801126;
        if ((var3 ^ var2) != -1386801126) {
            int var10000 = (135652506 ^ var2) + -1005577154;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static HUDModule id_4130() {
        int var0 = 93489054;
        var0 = Integer.rotateLeft(var0 * 659924001, 18) ^ -1499606788;
        int var1 = var0 ^ -1348315336;
        if ((var1 ^ var0) != -1348315336) {
            int var10000 = (-1439641434 ^ var0) - -747006729;
        }

        return id_1874();
    }

    private static int id_4126(int var0) {
        int var1 = Cls_509.id_4111(30647096);
        int var2 = var1 ^ 187672777;
        if ((var2 ^ var1) != 187672777) {
            int var10000 = (Integer.rotateLeft(184290289 ^ var1, 4) + 1491276138) * 184290289;
            var10000 = (int)(-4013087921680356529L ^ var1 ^ -5266815615750357684L);
        }

        return Integer.reverse(var0);
    }

    private static HUDModule id_4121() {
        int var0 = 1523204508;
        var0 = Integer.rotateLeft(var0 * -718794933, 26) ^ -1966054944;
        int var1 = var0 ^ 1566436151;
        if ((var1 ^ var0) != 1566436151) {
            int var10000 = (127380139 ^ var0) + -1261468101;
        }

        return id_1874();
    }

    private static boolean id_4122(HUDModule var0) {
        int var1 = 2029860085;
        var1 = Integer.rotateLeft(var1 * 1977866963, 3) ^ -291119334;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -1752458568;
        if ((var2 ^ var1) != -1752458568) {
            int var10000 = (-277434803 ^ var1) + 1430286957;
        }

        return var0.id_0007();
    }

    private static String[] id_4118(String var0) {
        int var1 = -1104576938;
        var1 = Integer.rotateLeft(var1 * 1400073301, 14) ^ 126999125;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ 1531411040;
        if ((var2 ^ var1) != 1531411040) {
            int var10000 = (-445774794 ^ var1) + -1359862270;
        }

        return var0.split("\u0006\u0018", -1);
    }

    private static String id_4125(String var0, int var1, int var2, int var3) {
        int var4 = 1033978240;
        var4 = Integer.rotateLeft(var4 * 1950952701, 6) ^ -2090158287;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 26);
        int var5 = var4 ^ 477703547;
        if ((var5 ^ var4) != 477703547) {
            int var10000 = (567831803 ^ var4) - -167312746;
        }

        return id_4129(var0, var1, var2, var3);
    }

    private static String id_4113(String var0, int var1, int var2, int var3) {
        int var4 = -529134623;
        var4 = Integer.rotateLeft(var4 * -1483927267, 27) ^ -852704262;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1277486677;
        if ((var5 ^ var4) != -1277486677) {
            int var10000 = (1403851338 ^ var4) + -1978621297;
        }

        return id_4129(var0, var1, var2, var3);
    }

    private static boolean id_4112(HUDModule var0) {
        int var1 = -708729463;
        var1 = Integer.rotateLeft(var1 * -633454549, 24) ^ -1914114588;
        int var2 = var1 ^ -1312502871;
        if ((var2 ^ var1) != -1312502871) {
            int var10000 = (1678077472 ^ var1) - -807469086;
        }

        return var0.id_0007();
    }

    private static HUDModule id_4124() {
        int var0 = Cls_509.id_4111(-680569992);
        int var1 = var0 ^ -1780268274;
        if ((var1 ^ var0) != -1780268274) {
            int var10000 = (Integer.rotateRight(1116475510 ^ var0, 11) - 324246917) * 1116475511;
        }

        return id_1874();
    }
}
