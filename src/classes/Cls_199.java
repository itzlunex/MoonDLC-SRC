package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import org.lwjgl.glfw.GLFW;
import us.movy.moondlc.Moondlc;

public class Cls_199 {
    private static final int id_1482 = 1756842441;
    private static final int id_3941 = 208901134;
    private static final int id_3942 = 1640581331;
    private static final int id_3943 = -1825301885;
    private static final int edc7meklt5gpg = -168906979;
    private static final int jrbngrvya = -190132127;



    private static void id_3944(class_2561 var0) {
        int var1 = -301294533;
        var1 = Integer.rotateLeft(var1 * 111251669, 25) ^ 1173452054;
        int var2 = var1 ^ -1625113905;
        if ((var2 ^ var1) != -1625113905) {
            int var10000 = (1898456820 ^ var1) - -440151683;
        }

        id_0847.id_0850(var0);
    }

    public Cls_046 id_3945() {
        try {
            int var3 = 2018443432;
            var3 = Integer.rotateLeft(var3 * -2125237225, 6) ^ 980875;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ -390487140;
            if ((var4 ^ var3) != -390487140) {
                int var10000 = (-1862884556 ^ var3) - 1348422150;
            }

            if ((425 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        List var1 = Moondlc.getInstance().getModuleManager().id_1400().stream().map(Cls_199::id_3946).toList();
        List var2 = this.id_3947();
        return id_3948(id_3303(Cls_242("bind", s -> id_3949((Cls_104)s)), "action", p -> id_3950((Cls_142)p)).id_0854("module", p -> id_3951(var1, (Cls_142)p)).id_0854("key", p -> id_3952(var2, (Cls_142)p)), this::id_3953).id_0839();
    }

    private static Cls_104 id_3303(Cls_104 var0, String var1, Consumer var2) {
        int var3 = 1057377611;
        var3 = Integer.rotateLeft(var3 * 987088155, 6) ^ -636766120;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 824260707;
        if ((var4 ^ var3) != 824260707) {
            int var10000 = (237466920 ^ var3) - -170480157;
        }

        return var0.id_0854(var1, var2);
    }

    private int id_1651(String var1) {
        try {
            int var3 = -159087933;
            var3 = Integer.rotateLeft(var3 * -1767559043, 14) ^ 415403788;
            int var4 = var3 ^ 1687603829;
            if ((var4 ^ var3) != 1687603829) {
                int var10000 = (-1844295498 ^ var3) - -1340417987;
            }

            if ((961 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_3954();
        }

        if (var1 != null && !var1.isBlank()) {
            var1 = var1.toUpperCase(Locale.ROOT).replace(" ", id_3955("몠", id_3956(-1432187823) ^ -239270916, -408222173 + 1609458265, 1618443889 ^ -595973785));

            try {
                return (Integer)GLFW.class.getDeclaredField("GLFW_KEY_" + var1).get(null);
            } catch (Exception var5) {
                return -1;
            }
        } else {
            return -1;
        }
    }

    private static CallSite id_3957(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1854824221;
            var15 = Integer.rotateLeft(var15 * 1700254055, 16) ^ -147273264;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = var4 ^ var15;
            int var16 = var15 ^ 1505354832;
            if ((var16 ^ var15) != 1505354832) {
                int var10000 = (-926399309 ^ var15) - 1970734232;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_3942 ^ var1.hashCode()) + var5 + id_3943 + var8 ^ id_3942, 15) + id_3943);
            }

            String[] var9 = id_3958(new String(var7));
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

    private static Cls_104 id_3948(Cls_104 var0, Cls_719 var1) {
        int var2 = -2068296990;
        var2 = Integer.rotateLeft(var2 * -2091681245, 17) ^ 1737503454;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 24);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 29);
        int var3 = var2 ^ -491695981;
        if ((var3 ^ var2) != -491695981) {
            int var10000 = (1711872625 ^ var2) - 947960423;
        }

        return var0.id_0855(var1);
    }

    private static void id_3954() {
        int var0 = Cls_038.id_0972(-328979507);
        int var1 = var0 ^ -841527326;
        if ((var1 ^ var0) != -841527326) {
            int var10000 = Integer.rotateRight(565404719 ^ var0, 7) - 420921580;
        }

        Cls_834.id_0022();
    }

    private static List id_3959(Cls_041 var0) {
        int var1 = -627995049;
        var1 = Integer.rotateLeft(var1 * -454588547, 10) ^ -1282828870;
        int var2 = var1 ^ -582946193;
        if ((var2 ^ var1) != -582946193) {
            int var10000 = (131169336 ^ var1) - 1612158394;
        }

        return var0.arguments();
    }

    private static String id_3960(String var0, int var1, int var2, int var3) {
        int var4 = Cls_038.id_0972(-1764305497);
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -76982133;
        if ((var5 ^ var4) != -76982133) {
            int var10000 = Integer.rotateLeft(1841270060 ^ var4, 16) - 1318041487;
        }

        return id_3955(var0, var1, var2, var3);
    }

    private static String Cls_426(String var0, int var1, int var2, int var3) {
        int var4 = 1459891566;
        var4 = Integer.rotateLeft(var4 * 158609285, 4) ^ -1783977470;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 29);
        var4 = Integer.rotateLeft(var2 ^ var4, 14);
        int var5 = var4 ^ 376773484;
        if ((var5 ^ var4) != 376773484) {
            int var10000 = (1097938434 ^ var4) + 1016292946;
        }

        return id_3955(var0, var1, var2, var3);
    }

    private static class_2561 id_3961(String var0) {
        int var1 = 629004145;
        var1 = Integer.rotateLeft(var1 * 761745325, 28) ^ -883159910;
        int var2 = var1 ^ -91608;
        if ((var2 ^ var1) != -91608) {
            int var10000 = (-628929191 ^ var1) + 1119356679;
        }

        return class_2561.method_30163(var0);
    }

    private static void id_3951(List var0, Cls_142 var1) {
        int var2 = Cls_038.id_0972(462652881);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1029784227;
        if ((var3 ^ var2) != -1029784227) {
            int var10000 = Integer.rotateLeft(-653444980 ^ var2, 14) - 1291286575;
        }

        var1.id_0827().id_0828(Cls_142.id_2802).id_2808(var0);
    }

    private static String id_3946(IModule var0) {
        int var1 = -1807850649;
        var1 = Integer.rotateLeft(var1 * -858497359, 14) ^ 603667629;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 529500259;
        if ((var2 ^ var1) != 529500259) {
            int var10000 = (-1951274236 ^ var1) + 2087131320;
        }

        return var0.getName().replace(" ", "");
    }

    private static void id_3949(Cls_104 var0) {
        try {
            int var1 = 1879691994;
            var1 = Integer.rotateLeft(var1 * -836597201, 9) ^ -628302490;
            int var2 = var1 ^ 1331757367;
            if ((var2 ^ var1) != 1331757367) {
                int var10000 = (1063834605 ^ var1) - -260488619;
            }

            if ((552 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        var0.VehicleBoostModule("binds").WaypointsModule("Bind a module".concat(" to a key"));
    }

    private static CallSite kg99l9yx(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ edc7meklt5gpg ^ var1.hashCode()) + var5 + jrbngrvya + var8 ^ edc7meklt5gpg, 7) + jrbngrvya
                );
            }

            String[] var9 = a9kk5ond(new String(var7));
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

    private static void id_3950(Cls_142 var0) {
        int var3 = 0;
        int var1 = 1539318831;
        var1 = Integer.rotateLeft(var1 * 1878754879, 12) ^ -220500418;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = -1558983207 * 208022539 + -1912167656 ^ var1;

        while (true) {
            var3 = ((var2 ^ var1) - -1912167656) * 404357027;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -1407571088) {
                        int var70 = Integer.rotateLeft(1468248044 ^ var1, 13) - -1655706417;
                        var0.id_0831("add", "delete", "remove", "create", "list");
                        return;
                    }

                    if (var3 == -498555040) {
                        int var67 = Integer.rotateRight(1737093806 ^ var1, 15) - -1911422387;
                        var2 = (943904445 * 208022539 + -1912167656 ^ var1) + 1948951257 - 1948951257;
                        var67 = (Integer.rotateLeft(-631819459 ^ var1, 14) - 1961677726) * -631819459;
                        var67 = (int)(1794012650570836815L ^ var1 ^ -4075613514310771686L);
                        var2 = (int)(-1558983207 * 208022539 + -1912167656 ^ var1 ^ -6461242276091962247L ^ -6461242276091962247L);
                        var3 += 3;
                        continue;
                    }

                    int var60 = (Integer.rotateLeft(446153365 ^ var1, 6) - 1019096902) * 446153365;
                    var60 = (int)(-2871769717900252337L ^ var1 ^ 2603224733079575963L);
                    if (var3 == 1217161736) {
                        var60 = Integer.rotateLeft(65733896 ^ var1, 3) + 2110995251;
                        var60 = (int)(7725297122625408157L ^ var1 ^ 8424608095398624186L);
                        var2 = 1245969773 * 208022539 + -1912167656 ^ var1;
                        var60 = (int)(4890111425416351526L ^ var1 ^ -6220108005872293269L);
                        var2 = Integer.reverse(Integer.reverse(-1558983207 * 208022539 + -1912167656 ^ var1));
                        var3 += 2;
                        continue;
                    }
                    break;
                case 1:
                    if (var3 == 1802423313) {
                        int var59 = Integer.rotateRight(264630339 ^ var1, 4) + -313149608;

                        try {
                            var3 += 4;
                            var2 = Integer.reverse(Integer.reverse(-1558983207 * 208022539 + -1912167656 ^ var1));
                        } catch (IllegalArgumentException var6) {
                            var2 = (-1558983207 * 208022539 + -1912167656 ^ var1) + -396581842 - -396581842;
                        }

                        var3 -= 2;
                        continue;
                    }

                    if (var3 == -1650617415) {
                        int var56 = (Integer.rotateLeft(2021234644 ^ var1, 18) - -1692991001) * 2021234645;
                        var56 = (int)(-9023712215921938741L ^ var1 ^ 6226773554800666715L);
                        var2 = (int)(-1464787427 * 208022539 + -1912167656 ^ var1 ^ -9016687335735152341L ^ -9016687335735152341L);
                        var56 = (int)(-5876526970652916598L ^ var1 ^ 4523090420656435509L);
                        var2 = (int)(-1558983207 * 208022539 + -1912167656 ^ var1 ^ -2552672275177415664L ^ -2552672275177415664L);
                        var3 += 3;
                        continue;
                    }

                    int var51 = (Integer.rotateLeft(-1942319651 ^ var1, 4) - -9122562) * -1942319651;
                    var51 = (int)(5658812377438939983L ^ var1 ^ -4994347838294380351L);
                    if (var3 == -366249199) {
                        var51 = Integer.rotateRight(-664993298 ^ var1, 14) - 933288717;

                        try {
                            var3 -= 4;
                            if ((670593854360029837L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = -1558983207 * 208022539 + -1912167656 ^ var1;
                        } catch (ArithmeticException var5) {
                            var2 = -1558983207 * 208022539 + -1912167656 ^ var1 ^ 1702089065 ^ 1702089065;
                        }
                        continue;
                    }

                    if (var3 == -1558983207) {
                        var51 = Integer.rotateRight(-1098968562 ^ var1, 10) - 364957421;
                        if (Cls_834.id_0021()) {
                            try {
                                var3 -= 3;
                                if ((8955254991831999417L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = (-1407571088 * 208022539 + -1912167656 ^ var1) + 1431079651 - 1431079651;
                            } catch (NoSuchElementException var7) {
                                var2 = -1407571088 * 208022539 + -1912167656 ^ var1 ^ -1532260179 ^ -1532260179;
                            }

                            var3 += 4;
                        } else {
                            var2 = 825657479 * 208022539 + -1912167656 ^ var1 ^ -1742247288 ^ -1742247288;
                            var51 = (Integer.rotateRight(-324565961 ^ var1, 16) - -1398365724) * -324565961;
                            var2 = (-1207740476 * 208022539 + -1912167656 ^ var1) + -665475392 - -665475392;
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var3 == 866216378) {
                        int var49 = Integer.rotateRight(-64951834 ^ var1, 18) - -1940262379;
                        var2 = Integer.reverse(Integer.reverse(469003045 * 208022539 + -1912167656 ^ var1));
                        var49 = Integer.rotateRight(-1452596885 ^ var1, 8) + -2007586000;
                        var2 = (int)(-1558983207 * 208022539 + -1912167656 ^ var1 ^ -27906356457473089L ^ -27906356457473089L);
                        var3 -= 2;
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == -1419523268) {
                        int var46 = Integer.rotateRight(2111728331 ^ var1, 18) + 1112313296;
                        var2 = 195183420 * 208022539 + -1912167656 ^ var1 ^ 1529371269 ^ 1529371269;
                        var46 = (Integer.rotateLeft(413430384 ^ var1, 6) + 4684491) * 413430385;
                        var46 = (int)(-5001340631595973482L ^ var1 ^ -6119277749249320706L);
                        var2 = Integer.reverse(Integer.reverse(-1558983207 * 208022539 + -1912167656 ^ var1));
                        continue;
                    }

                    if (var3 == -1207740476) {
                        int var45 = Integer.rotateLeft(-1466914300 ^ var1, 8) - 1843541431;
                        Cls_834.id_0022();
                        throw null;
                    }

                    int var39 = Integer.rotateLeft(1590493709 ^ var1, 14) - 2133909198;
                    var39 = (int)(-7169822758923867313L ^ var1 ^ -6552593309364611794L);
                    if (var3 == 1173780412) {
                        var39 = Integer.rotateLeft(1422141676 ^ var1, 13) - 1209963471;
                        var2 = Integer.reverse(Integer.reverse(-525164745 * 208022539 + -1912167656 ^ var1));
                        var39 = Integer.rotateRight(1502695726 ^ var1, 14) - -587828275;
                        var39 = (int)(-5104641933820260614L ^ var1 ^ -6117833764252754048L);
                        var2 = 931837381 * 208022539 + -1912167656 ^ var1;
                        var39 = (int)(2293243322633467827L ^ var1 ^ -8917841366738693513L);
                        var2 = -1558983207 * 208022539 + -1912167656 ^ var1;
                        var3++;
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == -1932256467) {
                        int var34 = (Integer.rotateRight(430089819 ^ var1, 6) + 521126976) * 430089819;
                        var2 = 915416111 * 208022539 + -1912167656 ^ var1 ^ -1565598700 ^ -1565598700;
                        var34 = (Integer.rotateLeft(-877232527 ^ var1, 12) + -1351160086) * -877232527;
                        var34 = (int)(649873271752551247L ^ var1 ^ 6766802588583706584L);
                        var34 = (int)(-5505767261544525861L ^ var1 ^ -2971931687118648578L);
                        var2 = (2106911130 * 208022539 + -1912167656 ^ var1) + 324695703 - 324695703;
                        var34 = (int)(-687723503282075550L ^ var1 ^ -7832627346465996488L);
                        var2 = -1558983207 * 208022539 + -1912167656 ^ var1;
                        var3 += 5;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 1106611015) {
                        int var10000 = Integer.rotateRight(-1415104209 ^ var1, 8) - -845313044;
                        var2 = (-341069235 * 208022539 + -1912167656 ^ var1) + -1973447592 - -1973447592;
                        var10000 = Integer.rotateLeft(506368101 ^ var1, 6) - -1409213578;
                        var10000 = (int)(-2550094740652233905L ^ var1 ^ -9097127098828974871L);

                        try {
                            var3 -= 2;
                            var2 = (-1558983207 * 208022539 + -1912167656 ^ var1) + 1849032756 - 1849032756;
                        } catch (ArithmeticException var4) {
                            var2 = -1558983207 * 208022539 + -1912167656 ^ var1;
                        }
                        continue;
                    }
            }

            int var62 = (Integer.rotateLeft(-792994703 ^ var1, 13) + 1260212458) * -792994703;
            var62 = (int)(1299695638884445007L ^ var1 ^ 1866886194004593091L);
            var2 = -1558983207 * 208022539 + -1912167656 ^ var1 ^ 535447947 ^ 535447947;
        }
    }

    private static void id_3952(List var0, Cls_142 var1) {
        int var2 = 884271412;
        var2 = Integer.rotateLeft(var2 * -1244437993, 22) ^ 1470269047;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1916535034;
        if ((var3 ^ var2) != -1916535034) {
            int var10000 = (-1183377870 ^ var2) - 228975483;
        }

        var1.id_0827().id_0828(Cls_199::id_3962).id_2808(var0);
    }

    private void id_3953(Cls_041 var1) {
        int var8 = -772303064;
        var8 = Integer.rotateLeft(var8 * 1689628345, 22) ^ -754869729;
        var8 = System.identityHashCode(this) ^ var8;
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        int var9 = var8 ^ -245769091;
        if ((var9 ^ var8) != -245769091) {
            int var10000 = (548293461 ^ var8) - 819198560;
        }

        String var2 = (String)id_3963(var1).getFirst();
        IModule var3 = (IModule)var1.arguments().get(1);
        String var4 = (String)id_3959(var1).get(2);
        if (var2.equalsIgnoreCase("list")) {
            List var5 = Moondlc.getInstance().getModuleManager().id_1400().stream().filter(Cls_199::id_3964).toList();
            if (var5.isEmpty()) {
                id_0847.id_0848(class_2561.method_30163("Bind list i".concat("s empty")));
            } else {
                id_0847.id_0848(id_3965("Bind list:"));

                for (int var6 = 0; var6 < var5.size(); var6++) {
                    IModule var7 = (IModule)var5.get(var6);
                    id_0847.id_0848(
                        class_2561.method_30163(
                            id_3966(class_124.field_1080)
                                + "["
                                + (var6 + 1)
                                + "] "
                                + class_124.field_1068
                                + var7.getName()
                                + Cls_404(class_124.field_1080)
                                + " ("
                                + id_3556.id_3557(var7.id_2791())
                                + ")"
                        )
                    );
                }
            }
        } else if (var3 == null) {
            id_3944(class_2561.method_30163("Module not specified"));
        } else if (!var2.equalsIgnoreCase("add") && !id_3967(var2, "create")) {
            if (var2.equalsIgnoreCase("delete") || var2.equalsIgnoreCase("remove")) {
                var3.id_0942(-1);
                id_3968(id_3961("Bind removed from module " + var3.getName()));
            }
        } else {
            if (var4 == null) {
                id_0847.id_0850(class_2561.method_30163("Key not ".concat("specified")));
                return;
            }

            int var10 = this.id_1651(var4);
            if (var10 == -1) {
                id_3969(class_2561.method_30163("Unknown key: " + var4));
                return;
            }

            var3.id_0942(var10);
            id_0847.id_0848(id_3970("Bind set to key " + id_3556.id_3557(var10)));
        }
    }

    private static boolean id_3964(IModule var0) {
        int var1 = 1401698878;
        var1 = Integer.rotateLeft(var1 * 1977435919, 28) ^ -968034616;
        int var2 = var1 ^ -1675168597;
        if ((var2 ^ var1) != -1675168597) {
            int var10000 = (-810889579 ^ var1) + -1190714278;
        }

        return var0.id_2791() != -1;
    }

    private static Cls_104 Cls_242(String var0, Consumer var1) {
        int var2 = -222385426;
        var2 = Integer.rotateLeft(var2 * 250505991, 21) ^ -1526613380;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 14);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ 1024545363;
        if ((var3 ^ var2) != 1024545363) {
            int var10000 = (-810551107 ^ var2) - -1238631499;
        }

        return Cls_104.id_0856(var0, var1);
    }

    private static String id_3971(String var0, int var1, int var2, int var3) {
        int var4 = -2039774877;
        var4 = Integer.rotateLeft(var4 * 1068923613, 13) ^ 1542493678;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 12);
        int var5 = var4 ^ 1200549098;
        if ((var5 ^ var4) != 1200549098) {
            int var10000 = (-1041928823 ^ var4) - 218499200;
        }

        return id_3955(var0, var1, var2, var3);
    }

    private static String id_3955(String var0, int var1, int var2, int var3) {
        int var6 = 748814881;
        var6 = Integer.rotateLeft(var6 * 689904189, 25) ^ 777301182;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 116052678;
        if ((var7 ^ var6) != 116052678) {
            int var10000 = (709415143 ^ var6) - -1649558174;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -590173321 ^ var2 - var5) + id_3941, 5) ^ id_1482 + var5 * -46875665);
        }

        return new String(var4);
    }

    private static List id_3963(Cls_041 var0) {
        int var1 = 151867466;
        var1 = Integer.rotateLeft(var1 * 456920303, 15) ^ -1846565682;
        int var2 = var1 ^ 1181642698;
        if ((var2 ^ var1) != 1181642698) {
            int var10000 = (1331904384 ^ var1) + 285522182;
        }

        return var0.arguments();
    }

    private static String id_3972(String var0, int var1, int var2, int var3) {
        int var4 = -1565410362;
        var4 = Integer.rotateLeft(var4 * -2085809983, 10) ^ 662830205;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 28);
        var4 = Integer.rotateRight(var2 ^ var4, 13);
        int var5 = var4 ^ -96536547;
        if ((var5 ^ var4) != -96536547) {
            int var10000 = (1485784027 ^ var4) - -1589551246;
        }

        return id_3955(var0, var1, var2, var3);
    }

    private static Cls_714 id_3962(String var0) {
        try {
            int var1 = 533537227;
            var1 = Integer.rotateLeft(var1 * -511110761, 24) ^ -1809345056;
            var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
            int var2 = var1 ^ 146283482;
            if ((var2 ^ var1) != 146283482) {
                int var10000 = (393558545 ^ var1) - 1186526066;
            }

            if ((593 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return (Cls_714)(var0.isBlank() ? Cls_714.id_0857("key is".concat(" empty")) : Cls_714.Cls_521(var0));
        }
    }

    private static class_2561 id_3970(String var0) {
        int var1 = -1094725448;
        var1 = Integer.rotateLeft(var1 * 518197783, 3) ^ -443992879;
        int var2 = var1 ^ 1030505321;
        if ((var2 ^ var1) != 1030505321) {
            int var10000 = (-2083286063 ^ var1) + -1343799333;
        }

        return class_2561.method_30163(var0);
    }

    private static boolean id_3967(String var0, String var1) {
        int var2 = 50377793;
        var2 = Integer.rotateLeft(var2 * -1490017991, 26) ^ 1886699056;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 12);
        int var3 = var2 ^ -664669595;
        if ((var3 ^ var2) != -664669595) {
            int var10000 = (-614382044 ^ var2) - 362732257;
        }

        return var0.equalsIgnoreCase(var1);
    }

    private List id_3947() {
        try {
            int var1 = -1555121824;
            var1 = Integer.rotateLeft(var1 * 804905257, 22) ^ -1789389275;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1942030252;
            if ((var2 ^ var1) != -1942030252) {
                int var10000 = (795885876 ^ var1) + -1216634495;
            }

            if ((251 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return Stream.of(id_3973(GLFW.class)).map(Field::getName).filter(Cls_199::id_3974).map(Cls_199::id_3975).filter(Cls_199::id_3976).collect(Collectors.toList());
    }

    private static boolean id_3974(String var0) {
        int var1 = Cls_038.id_0972(-1538553118);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 228493446;
        if ((var2 ^ var1) != 228493446) {
            int var10000 = Integer.rotateLeft(-1445658012 ^ var1, 8) - -1792480937;
        }

        return var0.startsWith("GLFW_KEY_");
    }

    private static class_2561 id_3965(String var0) {
        int var1 = 1378525764;
        var1 = Integer.rotateLeft(var1 * -737978113, 20) ^ 318155567;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ -1856648000;
        if ((var2 ^ var1) != -1856648000) {
            int var10000 = (-1015058812 ^ var1) - -1255173173;
        }

        return class_2561.method_30163(var0);
    }

    private static String id_3966(Object var0) {
        int var1 = Cls_038.id_0972(166217786);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -342115860;
        if ((var2 ^ var1) != -342115860) {
            int var10000 = (Integer.rotateRight(-495717930 ^ var1, 15) - 1885857829) * -495717929;
        }

        return String.valueOf(var0);
    }

    private static String Cls_404(Object var0) {
        int var1 = -297744618;
        var1 = Integer.rotateLeft(var1 * -1639002765, 16) ^ 661351244;
        int var2 = var1 ^ 794701429;
        if ((var2 ^ var1) != 794701429) {
            int var10000 = (-1054938781 ^ var1) + 1233664009;
        }

        return String.valueOf(var0);
    }

    private static void id_3968(class_2561 var0) {
        int var1 = Cls_038.id_0972(1271005941);
        int var2 = var1 ^ 451017393;
        if ((var2 ^ var1) != 451017393) {
            int var10000 = Integer.rotateLeft(1361311812 ^ var1, 13) - -675762313;
        }

        id_0847.id_0848(var0);
    }

    private static void id_3969(class_2561 var0) {
        int var1 = -48628199;
        var1 = Integer.rotateLeft(var1 * 1143425949, 19) ^ 1531344980;
        int var2 = var1 ^ -857656565;
        if ((var2 ^ var1) != -857656565) {
            int var10000 = (838389010 ^ var1) + -392498565;
        }

        id_0847.id_0850(var0);
    }

    private static int id_3956(int var0) {
        int var1 = 2102072417;
        var1 = Integer.rotateLeft(var1 * 589185207, 4) ^ 1247128009;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 787211048;
        if ((var2 ^ var1) != 787211048) {
            int var10000 = (1403057993 ^ var1) - 195579847;
        }

        return Integer.reverse(var0);
    }

    private static String[] id_3958(String var0) {
        int var5 = 147801001;
        var5 = Integer.rotateLeft(var5 * -1443586095, 7) ^ 61878150;
        int var6 = var5 ^ 1419596687;
        if ((var6 ^ var5) != 1419596687) {
            int var10000 = (1548881958 ^ var5) - -256132640;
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

    private static String[] a9kk5ond(String var0) {
        return var0.split("\u0003\u0017", -1);
    }

    private static String id_3975(String var0) {
        int var1 = -1989278797;
        var1 = Integer.rotateLeft(var1 * -1079119527, 28) ^ -1922917295;
        int var2 = var1 ^ -1931034398;
        if ((var2 ^ var1) != -1931034398) {
            int var10000 = (92848977 ^ var1) + -373342778;
        }

        return var0.substring("GLFW_KEY_".length());
    }

    private static boolean id_3976(String var0) {
        int var1 = -2090936726;
        var1 = Integer.rotateLeft(var1 * 889419557, 16) ^ -1236150996;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ 931520309;
        if ((var2 ^ var1) != 931520309) {
            int var10000 = (-1260713633 ^ var1) + 1254413941;
        }

        return !var0.matches("LAST|UNKNOWN".concat("|WORLD_\\d+"));
    }

    private static Field[] id_3973(Class var0) {
        int var1 = Cls_038.id_0972(-1295933128);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -555396970;
        if ((var2 ^ var1) != -555396970) {
            int var10000 = Integer.rotateRight(1814360494 ^ var1, 16) - 483844941;
        }

        return var0.getFields();
    }
}
