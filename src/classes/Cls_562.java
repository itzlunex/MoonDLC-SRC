package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import us.movy.moondlc.Moondlc;

public class Cls_562 implements Cls_412, Cls_341 {
    private final Cls_255<Cls_021> id_9050 = this::id_9051;
    private static final int Cls_103 = -1215187454;
    private static final int id_9052 = 1338078499;
    private static final int id_9053 = 566382702;
    private static final int id_9054 = -1243931531;
    private static final int x6u0yjgm = 1893852381;
    private static final int t8zj19qsp = -55349338;

    public Cls_562() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }



    private static Cls_104 id_9055(Cls_104 var0, String[] var1) {
        int var2 = Cls_324.id_5870(1891460714);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 7);
        int var3 = var2 ^ 1107681543;
        if ((var3 ^ var2) != 1107681543) {
            int var10000 = Integer.rotateLeft(850954093 ^ var2, 9) - 683017582;
            var10000 = (int)(-1150061330597352625L ^ var2 ^ -5777974173456904763L);
        }

        return var0.VehicleBoostModule(var1);
    }

    private static List id_9056(Cls_041 var0) {
        int var1 = 1106962301;
        var1 = Integer.rotateLeft(var1 * -661794961, 10) ^ 812592185;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 968471713;
        if ((var2 ^ var1) != 968471713) {
            int var10000 = (2017678300 ^ var1) - 1237762451;
        }

        return var0.arguments();
    }

    private static void id_7646(Cls_142 var0) {
        try {
            int var1 = -1953332218;
            var1 = Integer.rotateLeft(var1 * -458300557, 4) ^ -895084604;
            int var2 = var1 ^ -333792245;
            if ((var2 ^ var1) != -333792245) {
                int var10000 = (1736980493 ^ var1) + -1815556915;
            }

            if ((311 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        var0.id_0831("add", "del", "clear");
    }

    private static Cls_104 id_4564(Cls_104 var0, String var1) {
        int var2 = -624637712;
        var2 = Integer.rotateLeft(var2 * -772611367, 7) ^ 1564662224;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 190096076;
        if ((var3 ^ var2) != 190096076) {
            int var10000 = (-779064772 ^ var2) + -1460981836;
        }

        return var0.WaypointsModule(var1);
    }

    public Cls_046 id_8104() {
        int var1 = -1580554115;
        var1 = Integer.rotateLeft(var1 * 925679083, 15) ^ 250087420;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ 2006559919;
        if ((var2 ^ var1) != 2006559919) {
            int var10000 = (-699202350 ^ var1) + -2064435661;
        }

        return id_9057(
                id_6956(
                    id_1478(id_4564(id_9055(Cls_104.id_2195("waypoint"), new String[]{"way"}), "Manage waypoints").id_0854("action", Cls_562::id_7646).id_0854("name", Cls_562::id_9058), "x", x -> this.id_9059((Cls_142)x))
                        .id_0854("y", this::id_3642),
                    SwingAnimationModule("燂", -1992013201 - 1538465738, 1180429409 + 1512294534, id_9060(-1170257918) ^ -579452537),
                    x -> this.id_9061((Cls_142)x)
                ),
                this::id_4024
            )
            .id_0839();
    }

    private static String id_8677(String var0, int var1, int var2, int var3) {
        int var4 = 1048745250;
        var4 = Integer.rotateLeft(var4 * 791802515, 26) ^ -1555305264;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 1666206856;
        if ((var5 ^ var4) != 1666206856) {
            int var10000 = (1574099370 ^ var4) - -1528372563;
        }

        return SwingAnimationModule(var0, var1, var2, var3);
    }

    private static Cls_104 id_1478(Cls_104 var0, String var1, Consumer var2) {
        int var3 = -2002918929;
        var3 = Integer.rotateLeft(var3 * 1467095145, 17) ^ -1094115544;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ 1415659529;
        if ((var4 ^ var3) != 1415659529) {
            int var10000 = (-587423258 ^ var3) + 1252259255;
        }

        return var0.id_0854(var1, var2);
    }

    private void Cls_484(Cls_021 var1, class_4587 var2) {
        for (Entry var4 : Moondlc.getInstance().getWayPointsManager().id_2493()) {
            String var5 = (String)var4.getKey();
            class_243 var6 = (class_243)var4.getValue();
            class_243 var7 = var6.method_1031(0.0, 0.5, 0.0);
            class_241 var8 = Cls_027.id_0878(var7);
            if (var8 != null) {
                float var9 = (float)mc.field_1724.method_19538().method_1022(var6.method_1031(0.5, 0.5, 0.5));
                float var10 = class_3532.method_15363(1.0F - var9 / 20.0F, 0.5F, 1.0F);
                var2.method_22903();
                var2.method_46416(var8.field_1343, var8.field_1342, 0.0F);
                var2.method_22905(var10, var10, 1.0F);
                int var11 = (int)Cls_295.id_2372.id_1295(11.0F).id_0234(var5 + " " + String.format("%.1f", mc.field_1724.method_19538().method_1022(var6)) + "m");
                int var12 = -var11 / 2;
                byte var13 = 5;
                var1.id_0821()
                    .drawText(
                        Cls_295.id_2372.id_1295(11.0F), var5 + " " + String.format("%.1f", mc.field_1724.method_19538().method_1022(var6)) + "m", var12, var13, Cls_349.Cls_121
                    );
                var2.method_22909();
            }
        }
    }

    private void id_9062(Cls_021 var1, class_4587 var2) {
        for (Entry var4 : Moondlc.getInstance().getWayPointsManager().id_2493()) {
            String var5 = (String)var4.getKey();
            class_243 var6 = (class_243)var4.getValue();
            class_243 var7 = var6.method_1031(0.0, 0.5, 0.0);
            class_241 var8 = Cls_027.id_0878(var7);
            if (var8 != null) {
                float var9 = (float)mc.field_1724.method_19538().method_1022(var6.method_1031(0.5, 0.5, 0.5));
                float var10 = class_3532.method_15363(1.0F - var9 / 20.0F, 0.5F, 1.0F);
                var2.method_22903();
                var2.method_46416(var8.field_1343, var8.field_1342, 0.0F);
                var2.method_22905(var10, var10, 1.0F);
                int var11 = (int)Cls_295.id_2372.id_1295(11.0F).id_0234(var5 + " " + String.format("%.1f", mc.field_1724.method_19538().method_1022(var6)) + "m");
                int var12 = -var11 / 2;
                byte var13 = 5;
                var1.id_0821().drawRect(var12 - 3, var13 - 3, var11 + 8, Cls_295.id_2372.id_1295(11.0F).id_0239() + 6.0F, new Cls_349(0.0F, 0.0F, 0.0F, 100.0F));
                var2.method_22909();
            }
        }
    }

    private void id_3642(Cls_142 var1) {
        int var4 = 0;
        int var2 = 1069082715;
        var2 = Integer.rotateLeft(var2 * 1424879897, 19) ^ 1169369969;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = Integer.reverse(Integer.reverse((var2 ^ 376406685 ^ -1183893623) + -1183893623));

        while (true) {
            switch (var3 - -1183893623 ^ -1183893623 ^ var2) {
                case -1877782274:
                    int var37 = Integer.rotateLeft(-1116834624 ^ var2, 10) + -188890501;
                    var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 + 848739915 - 848739915;
                    var37 = Integer.rotateRight(-2138965681 ^ var2, 3) - -1810182196;
                    var4--;
                    break;
                case -661414093:
                    int var36 = Integer.rotateLeft(-1130108768 ^ var2, 10) + -600388965;

                    try {
                        if ((-8963809211738235395L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ 870432270 ^ 870432270;
                    } catch (IllegalArgumentException var7) {
                        var3 = (int)((var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ 7732042711303981807L ^ 7732042711303981807L);
                    }

                    var4 -= 2;
                    break;
                case -652682065:
                    int var35 = Integer.rotateRight(-1831711925 ^ var2, 5) + -875250352;
                    throw null;
                case -527110333:
                    int var34 = (Integer.rotateLeft(-523792296 ^ var2, 15) + 1015552483) * -523792295;

                    try {
                        var4 += 4;
                        if ((3882872198712459001L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ -630891414 ^ -630891414;
                    } catch (NoSuchElementException var10) {
                        var3 = (int)((var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ -6334542932599475211L ^ -6334542932599475211L);
                    }
                    break;
                case -474513688:
                    int var31 = Integer.rotateLeft(2093217988 ^ var2, 18) - 538492663;
                    var3 = (var2 ^ 2037711889 ^ -1183893623) + -1183893623 ^ -1451722728 ^ -1451722728;
                    var31 = (Integer.rotateRight(-59741742 ^ var2, 18) + -1778749527) * -59741741;
                    var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ 371350240 ^ 371350240;
                    var31 = (Integer.rotateRight(-1396656745 ^ var2, 8) - -273441660) * -1396656745;
                    var4 -= 2;
                    break;
                case -25281924:
                    int var30 = (Integer.rotateRight(1725022907 ^ var2, 15) + 2009347040) * 1725022907;
                    var1.id_0827().id_0828(this::id_9063);
                    return;
                case 165805345:
                    int var27 = Integer.rotateRight(1104909614 ^ var2, 11) - -34295859;
                    var3 = (var2 ^ -1668211524 ^ -1183893623) + -1183893623;
                    var27 = Integer.rotateRight(647827182 ^ var2, 7) - -1318949363;
                    var3 = (int)((var2 ^ -1959678951 ^ -1183893623) + -1183893623 ^ 9121118570962888381L ^ 9121118570962888381L);
                    var27 = (Integer.rotateLeft(-119164004 ^ var2, 18) - 674127647) * -119164003;
                    var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ -1508414584 ^ -1508414584;
                    var4 += 5;
                    break;
                case 247013642:
                    int var25 = Integer.rotateLeft(-1598137975 ^ var2, 7) + 2070574802;
                    var25 = (int)(7065294268571904847L ^ var2 ^ 1303936240583272904L);

                    try {
                        if ((912134743563851361L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ -906638026 ^ -906638026;
                    } catch (UnsupportedOperationException var5) {
                        var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 + 353330409 - 353330409;
                    }
                    break;
                case 293249269:
                    int var24 = (Integer.rotateRight(338789874 ^ var2, 5) + 1985795977) * 338789875;

                    try {
                        var4 -= 5;
                        if ((-4466165808270252485L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ 335177816 ^ 335177816;
                    } catch (ArithmeticException var8) {
                        var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ 963949053 ^ 963949053;
                    }

                    var4 -= 4;
                    break;
                case 376406685:
                    int var23 = (Integer.rotateLeft(2045338360 ^ var2, 18) + -945775805) * 2045338361;
                    if (Cls_834.id_0025()) {
                        try {
                            var4 -= 4;
                            var3 = (var2 ^ -652682065 ^ -1183893623) + -1183893623 ^ -135054917 ^ -135054917;
                        } catch (IllegalStateException var12) {
                            var3 = (var2 ^ -652682065 ^ -1183893623) + -1183893623 ^ 70155144 ^ 70155144;
                        }

                        var4 -= 3;
                    } else {
                        try {
                            var4++;
                            if ((4230353773468030797L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse((var2 ^ -25281924 ^ -1183893623) + -1183893623));
                        } catch (IllegalStateException var11) {
                            var3 = (var2 ^ -25281924 ^ -1183893623) + -1183893623;
                        }
                    }
                    break;
                case 1178437043:
                    int var22 = (Integer.rotateRight(1830899319 ^ var2, 16) - 996548516) * 1830899319;

                    try {
                        var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623;
                    } catch (UnsupportedOperationException var9) {
                        var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 + 365830048 - 365830048;
                    }

                    var4++;
                    break;
                case 1467199378:
                    int var21 = (Integer.rotateRight(-2005760001 ^ var2, 4) - -1975773412) * -2005760001;

                    try {
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 376406685 ^ -1183893623) + -1183893623));
                    } catch (UnsupportedOperationException var6) {
                        var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ -1080249595 ^ -1080249595;
                    }

                    var4 -= 5;
                    break;
                case 2037649072:
                    int var19 = (Integer.rotateRight(1225478290 ^ var2, 12) + -591634199) * 1225478291;
                    var19 = (int)(-3475279534687079416L ^ var2 ^ 6497237575067382363L);
                    var3 = (int)((var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ 1399315768385308700L ^ 1399315768385308700L);
                    var4 += 3;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(1223330355 ^ var2, 12) + -658220184) * 1223330355;
                    var3 = (var2 ^ 376406685 ^ -1183893623) + -1183893623 ^ 164941302 ^ 164941302;
            }
        }
    }

    private void id_9059(Cls_142 var1) {
        int var2 = Cls_324.id_5870(211065050);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 685913458;
        if ((var3 ^ var2) != 685913458) {
            int var10000 = Integer.rotateLeft(611757480 ^ var2, 7) + 1857857171;
        }

        var1.id_0827().id_0828(this::id_9063);
    }

    private void id_4024(Cls_041 var1) {
        int var12 = 1038869454;
        var12 = Integer.rotateLeft(var12 * -1725215235, 17) ^ 1668433141;
        var12 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var12, 15);
        int var13 = var12 ^ -2110845286;
        if ((var13 ^ var12) != -2110845286) {
            int var10000 = (-1077613228 ^ var12) + -1943040630;
        }

        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)id_9064(var1).get(1);
        String var4 = (String)id_9056(var1).get(2);
        String var5 = (String)var1.arguments().get(3);
        String var6 = (String)id_9065(var1).get(4);
        Cls_696 var7 = Moondlc.getInstance().getWayPointsManager();
        String var8 = var2.toLowerCase();
        if ("add".equals(var8)) {
            if (var3 == null || var4 == null || var5 == null || var6 == null) {
                id_0847.id_0850(class_2561.method_30163("Specify name and coordinates (.way add \"name\" x y z)"));
                return;
            }

            try {
                id_7504(var7, var3, Integer.parseInt(var4), Integer.parseInt(var5), Integer.parseInt(var6));
            } catch (NumberFormatException var14) {
                id_0847.id_0850(class_2561.method_30163("Coordinates must be numbers"));
            }
        } else if (SwingAnimationModule("\ue31e\ue51f\ue716", id_9066(1960838270) ^ -315174221, -333208299 + 369875654, -1576254265 + -1769341187).equals(var8)) {
            if (var3 == null) {
                id_2378(id_9067("Specify name (.w".concat("ay del \"name\")")));
                return;
            }

            var7.id_8446(var3);
        } else if ("clear".equals(var8)) {
            var7.id_6664();
        }
    }

    private void id_9061(Cls_142 var1) {
        try {
            int var2 = -811092499;
            var2 = Integer.rotateLeft(var2 * 1705998243, 24) ^ 871085448;
            var2 = System.identityHashCode(this) ^ var2;
            int var3 = var2 ^ 1362310123;
            if ((var3 ^ var2) != 1362310123) {
                int var10000 = (-1634433530 ^ var2) - 1185985694;
            }

            if ((463 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1.id_0827().id_0828(this::id_9063);
    }

    private void id_9051(Cls_021 var1) {
        int var5 = 1049051138;
        var5 = Integer.rotateLeft(var5 * -534914969, 9) ^ 363244798;
        var5 = System.identityHashCode(this) ^ var5;
        var5 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 15);
        int var6 = var5 ^ 1593132950;
        if ((var6 ^ var5) != 1593132950) {
            int var10000 = (1618085780 ^ var5) + -1327830890;
        }

        class_4587 var2 = var1.id_0821().method_51448();
        Cls_252 var3 = new Cls_252(class_290.field_1576, var1.id_0821().method_51448());
        this.id_9062(var1, var2);
        var3.id_0253();
        Cls_057 var4 = new Cls_057(class_290.field_1575, Cls_295.id_2372);
        this.Cls_484(var1, var2);
        var4.id_0253();
    }

    private static CallSite id_9068(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -893667475;
            var15 = Integer.rotateLeft(var15 * -1232471237, 15) ^ 814135580;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 17);
            int var16 = var15 ^ -15903383;
            if ((var16 ^ var15) != -15903383) {
                int var10000 = (901177860 ^ var15) - 64427220;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_9053 ^ var1.hashCode()) + var5 + id_9054 + var8 ^ id_9053, 8) + id_9054);
            }

            String[] var9 = id_9069(new String(var7));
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

    private static void id_9058(Cls_142 var0) {
        int var1 = 1952234961;
        var1 = Integer.rotateLeft(var1 * -1189185089, 20) ^ 1512862933;
        int var2 = var1 ^ -821845890;
        if ((var2 ^ var1) != -821845890) {
            int var10000 = (-1151394385 ^ var1) + 111597888;
        }

        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private Cls_714 id_9063(String var1) {
        try {
            int var3 = 1760810898;
            var3 = Integer.rotateLeft(var3 * -2027764685, 24) ^ -193873680;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ -358035637;
            if ((var4 ^ var3) != -358035637) {
                int var10000 = (-2107959079 ^ var3) - -774681289;
            }

            Integer.parseInt(var1);
            return Cls_714.Cls_521(var1);
        } catch (NumberFormatException var5) {
            return Cls_714.id_0857("Invalid".concat(" number"));
        }
    }

    private static List id_9065(Cls_041 var0) {
        int var1 = -814369157;
        var1 = Integer.rotateLeft(var1 * -1224138401, 28) ^ -1902667413;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 608401545;
        if ((var2 ^ var1) != 608401545) {
            int var10000 = (-348729614 ^ var1) + -1797016171;
        }

        return var0.arguments();
    }

    private static String id_9070(String var0, int var1, int var2, int var3) {
        int var4 = Cls_324.id_5870(-438079246);
        var4 = Integer.rotateLeft(var3 ^ var4, 28);
        int var5 = var4 ^ -533003372;
        if ((var5 ^ var4) != -533003372) {
            int var10000 = Integer.rotateRight(98071398 ^ var4, 3) - -1181509483;
        }

        return SwingAnimationModule(var0, var1, var2, var3);
    }

    private static class_2561 id_9067(String var0) {
        int var1 = -970619982;
        var1 = Integer.rotateLeft(var1 * -1319428635, 16) ^ 938834749;
        int var2 = var1 ^ 2141224613;
        if ((var2 ^ var1) != 2141224613) {
            int var10000 = (-1182401257 ^ var1) + 1414576860;
        }

        return class_2561.method_30163(var0);
    }

    private static void id_2378(class_2561 var0) {
        int var1 = -828799457;
        var1 = Integer.rotateLeft(var1 * 937975237, 16) ^ -1844344536;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -623332574;
        if ((var2 ^ var1) != -623332574) {
            int var10000 = (339817789 ^ var1) - 1770035648;
        }

        id_0847.id_0850(var0);
    }

    private static Cls_104 id_6956(Cls_104 var0, String var1, Consumer var2) {
        int var3 = -1401517867;
        var3 = Integer.rotateLeft(var3 * 1824206323, 15) ^ -722966771;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 14);
        int var4 = var3 ^ -1219102429;
        if ((var4 ^ var3) != -1219102429) {
            int var10000 = (455307766 ^ var3) + 1689027577;
        }

        return var0.id_0854(var1, var2);
    }

    private static String[] id_9069(String var0) {
        int var1 = Cls_324.id_5870(-1418958063);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 453671652;
        if ((var2 ^ var1) != 453671652) {
            int var10000 = (Integer.rotateLeft(-1335488011 ^ var1, 9) - 1622789094) * -1335488011;
            var10000 = (int)(8274449281769073487L ^ var1 ^ -9016062305536227208L);
        }

        return var0.split("\u0001\u0016", -1);
    }

    private static int id_9060(int var0) {
        int var1 = 1346876033;
        var1 = Integer.rotateLeft(var1 * -913684085, 9) ^ 599054702;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1626810306;
        if ((var2 ^ var1) != 1626810306) {
            int var10000 = (816878915 ^ var1) - 1715239570;
        }

        return Integer.reverse(var0);
    }

    private static String SwingAnimationModule(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1427807951;
            var6 = Integer.rotateLeft(var6 * -727128123, 19) ^ -382010579;
            var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 26);
            int var7 = var6 ^ 483917242;
            if ((var7 ^ var6) != 483917242) {
                int var10000 = (1238197109 ^ var6) - 956172176;
            }

            if ((962 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -563150640) + var5 ^ Cls_103, 23) ^ var2 + id_9052);
        }

        return new String(var4);
    }

    private static String id_9071(String var0, int var1, int var2, int var3) {
        int var4 = -2036144032;
        var4 = Integer.rotateLeft(var4 * -131507585, 6) ^ 196245372;
        var4 = Integer.rotateLeft(var3 ^ var4, 4);
        int var5 = var4 ^ 407912655;
        if ((var5 ^ var4) != 407912655) {
            int var10000 = (-1628264273 ^ var4) - -819660642;
        }

        return SwingAnimationModule(var0, var1, var2, var3);
    }

    private static String[] z0kklf9h(String var0) {
        return var0.split("\u0007\u001b", -1);
    }

    private static Cls_104 id_9057(Cls_104 var0, Cls_719 var1) {
        int var2 = -26163886;
        var2 = Integer.rotateLeft(var2 * 1063803983, 28) ^ 1355405931;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 23);
        int var3 = var2 ^ 518126085;
        if ((var3 ^ var2) != 518126085) {
            int var10000 = (-527351977 ^ var2) - -1400169498;
        }

        return var0.id_0855(var1);
    }

    private static List id_9064(Cls_041 var0) {
        int var1 = 38326252;
        var1 = Integer.rotateLeft(var1 * 1923286133, 26) ^ 979355698;
        int var2 = var1 ^ 79727633;
        if ((var2 ^ var1) != 79727633) {
            int var10000 = (109593597 ^ var1) + 686673207;
        }

        return var0.arguments();
    }

    private static int id_9066(int var0) {
        int var1 = Cls_324.id_5870(1588792467);
        int var2 = var1 ^ -1344301300;
        if ((var2 ^ var1) != -1344301300) {
            int var10000 = (Integer.rotateRight(-244540513 ^ var1, 17) - 1082423164) * -244540513;
        }

        return Integer.reverse(var0);
    }

    private static String id_9072(String var0, int var1, int var2, int var3) {
        int var4 = 531729455;
        var4 = Integer.rotateLeft(var4 * 718527629, 8) ^ -232838525;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 24);
        int var5 = var4 ^ 227489399;
        if ((var5 ^ var4) != 227489399) {
            int var10000 = (306100824 ^ var4) + -1398622230;
        }

        return SwingAnimationModule(var0, var1, var2, var3);
    }

    private static String id_3671(String var0, int var1, int var2, int var3) {
        int var4 = Cls_324.id_5870(-673313230);
        var4 = Integer.rotateLeft(var1 ^ var4, 9);
        int var5 = var4 ^ 1352710594;
        if ((var5 ^ var4) != 1352710594) {
            int var10000 = (Integer.rotateLeft(-2021738512 ^ var4, 3) + 1823860043) * -2021738511;
        }

        return SwingAnimationModule(var0, var1, var2, var3);
    }

    private static void id_7504(Cls_696 var0, String var1, int var2, int var3, int var4) {
        int var5 = Cls_324.id_5870(-481267555);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ -1535288653;
        if ((var6 ^ var5) != -1535288653) {
            int var10000 = Integer.rotateRight(1194142254 ^ var5, 11) - -1563051315;
        }

        var0.id_9073(var1, var2, var3, var4);
    }

    private static CallSite uq1e9759bkd3w(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ x6u0yjgm ^ var1.hashCode() ^ var5 + t8zj19qsp ^ var8 * 1733546915 ^ x6u0yjgm, 24) ^ t8zj19qsp
                );
            }

            String[] var9 = z0kklf9h(new String(var7));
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
