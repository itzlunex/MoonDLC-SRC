package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.class_1267;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;

public final class Cls_238 implements Cls_412 {
    public static boolean id_3784;
    public static int id_4869;
    public static int id_4870;
    private static final int id_4871 = 732626635;
    private static final int id_4872 = -742700177;
    private static final int id_4873 = 1011603040;
    private static final int id_4874 = 1070009874;
    private static final int y0txtb3nv0u = 520844382;
    private static final int w9pmdxyq7i8sa = 425942719;

    private Cls_238() {
        throw new UnsupportedOperationException("This is a uti".concat("lity class").concat(" and cannot ").concat("be instantiated"));
    }



    public static boolean id_4875() {
        try {
            int var0 = -154277027;
            var0 = Integer.rotateLeft(var0 * 1767527803, 10) ^ -366873066;
            int var1 = var0 ^ -1990216342;
            if ((var1 ^ var0) != -1990216342) {
                int var10000 = (2140298807 ^ var0) - 1605212117;
            }

            if ((782 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var2) {
            throw null;
        }

        return id_4876() || id_4877() || Cls_808();
    }

    public static boolean id_4878() {
        int var0 = 589055885;
        var0 = Integer.rotateLeft(var0 * 15873503, 11) ^ 1209939356;
        int var1 = var0 ^ -178567093;
        if ((var1 ^ var0) != -178567093) {
            int var10000 = (-699985978 ^ var0) - -1381324283;
        }

        return id_4879("sunw");
    }

    private static String id_3564(String var0, int var1, int var2, int var3) {
        int var4 = -1247141388;
        var4 = Integer.rotateLeft(var4 * -2115056413, 14) ^ -477968230;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 4);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -145823409;
        if ((var5 ^ var4) != -145823409) {
            int var10000 = (1122289851 ^ var4) - 408144070;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static String id_3066(String var0, int var1, int var2, int var3) {
        int var4 = id_1723.id_3982(-445503878);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 1206801120;
        if ((var5 ^ var4) != 1206801120) {
            int var10000 = (Integer.rotateRight(-1566804838 ^ var4, 7) + -1253065247) * -1566804837;
        }

        return id_4880(var0, var1, var2, var3);
    }

    public static boolean id_3048() {
        int var0 = id_1723.id_3982(786971585);
        int var1 = var0 ^ -1503560316;
        if ((var1 ^ var0) != -1503560316) {
            int var10000 = Integer.rotateLeft(-2004269499 ^ var0, 4) - -1929567850;
            var10000 = (int)(5349124585194580815L ^ var0 ^ 3278764677185223078L);
        }

        return id_4879("mineblaze") || id_4879("dexland");
    }

    private static CallSite xj9f5lfp8j5v(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ y0txtb3nv0u ^ var1.hashCode()) + var5 + w9pmdxyq7i8sa + var8 ^ y0txtb3nv0u, 11) + w9pmdxyq7i8sa
                );
            }

            String[] var9 = xhk01gxslx(new String(var7));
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

    private static boolean id_4881() {
        int var0 = -1994398393;
        var0 = Integer.rotateLeft(var0 * -1953845119, 19) ^ 288835232;
        int var1 = var0 ^ -343333878;
        if ((var1 ^ var0) != -343333878) {
            int var10000 = (1654047053 ^ var0) + 34211458;
        }

        return id_4882();
    }

    private static void id_4883(ArrayList var0, String var1) {
        int var2 = id_1723.id_3982(-65094458);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 15);
        int var3 = var2 ^ -143910685;
        if ((var3 ^ var2) != -143910685) {
            int var10000 = Integer.rotateLeft(192062501 ^ var2, 4) - 1732214710;
            var10000 = (int)(-3909113377693832369L ^ var2 ^ -1639166115903422895L);
        }

        var0.add(id_4884(var1));
    }

    public static boolean id_4885() {
        try {
            int var0 = 1522153376;
            var0 = Integer.rotateLeft(var0 * 401635495, 12) ^ 2106902020;
            int var1 = var0 ^ 1356116370;
            if ((var1 ^ var0) != 1356116370) {
                int var10000 = (175015474 ^ var0) - -464209362;
            }

            if ((349 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var2) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_4886();
            throw null;
        } else {
            return id_4879("sunmc");
        }
    }

    public static boolean id_4887() {
        int var0 = 718650964;
        var0 = Integer.rotateLeft(var0 * 1975217915, 16) ^ 2014012257;
        int var1 = var0 ^ 1905160046;
        if ((var1 ^ var0) != 1905160046) {
            int var10000 = (1532743994 ^ var0) + -1464292678;
        }

        return id_4879("holy")
            || id_4879(id_3066("몹싯樟鉉㯭", 1658063237 + 978991160, id_4888(1319716999 ^ -989666642, 8), Integer.reverse(1325821443) ^ -1053370053))
            || id_4879("playhw");
    }

    public static boolean id_4889() {
        try {
            int var0 = -1922727120;
            var0 = Integer.rotateLeft(var0 * -665778909, 25) ^ 1480912783;
            int var1 = var0 ^ 332779841;
            if ((var1 ^ var0) != 332779841) {
                int var10000 = (-1632611727 ^ var0) + -1722241977;
            }

            if ((583 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var2) {
            throw null;
        }

        return id_4879("funsky");
    }

    public static boolean id_4890() {
        try {
            int var0 = -217316778;
            var0 = Integer.rotateLeft(var0 * 379160875, 12) ^ -277626047;
            int var1 = var0 ^ -1622582055;
            if ((var1 ^ var0) != -1622582055) {
                int var10000 = (1816485519 ^ var0) + -383484312;
            }

            if ((927 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var2) {
            throw null;
        }

        int var4 = id_4879("cherry.pizza") ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 27400;
        }

        return var4 != 0;
    }

    private static CallSite id_4891(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2030597693;
            var15 = Integer.rotateLeft(var15 * 1658387799, 9) ^ -1364299921;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 10);
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 16);
            int var16 = var15 ^ -2133357270;
            if ((var16 ^ var15) != -2133357270) {
                int var10000 = (102761705 ^ var15) + -1475121134;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4873 ^ var1.hashCode() ^ var5 + id_4874 + var8 * 1190712627) + id_4873) ^ id_4874);
            }

            String[] var9 = id_4892(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public static boolean id_4893() {
        int var0 = -1963882503;
        var0 = Integer.rotateLeft(var0 * 501918091, 4) ^ -279511283;
        int var1 = var0 ^ 2116247707;
        if ((var1 ^ var0) != 2116247707) {
            int var10000 = (-187504798 ^ var0) - 130595777;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_4894() || id_4881() || Cls_288();
        }
    }

    public static boolean id_4879(String var0) {
        int var1 = -643820554;
        var1 = Integer.rotateLeft(var1 * -1562332867, 15) ^ 1720406380;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2048006133;
        if ((var2 ^ var1) != 2048006133) {
            int var10000 = (-1548614653 ^ var1) + 1745863281;
        }

        return id_4895().toLowerCase().contains(var0.toLowerCase());
    }

    private static String id_4896(String var0, boolean var1) {
        int var6 = -706132505;
        var6 = Integer.rotateLeft(var6 * -384989935, 23) ^ -1146411212;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        int var7 = var6 ^ -894439212;
        if ((var7 ^ var6) != -894439212) {
            int var10000 = (524727603 ^ var6) - -990942492;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var0 = var0.replace("-", "");
        ArrayList<Cls_215> var2 = new ArrayList<>();
        String[] var13 = new String[id_4897(1884734636 ^ 2069284012, 9)];
        var13[0] = "legacy";
        var13[1] = "bars";
        var13[2] = "world";
        var13[3] = "best";
        var13[4] = id_4880("ℶ奺\uf18d\u09d3ꁴ", id_4898(-1908685227) ^ 1050154398, -906671244 - 820470434, Integer.rotateLeft(212716162 ^ 977274834, 15));
        var13[5] = "time";
        var13[1807945101 ^ 1807945099] = "shine";
        var13[2028702156 + -2028702149] = "sky";
        var13[-1305677972 ^ -1305677980] = "lands";
        var13[1173266819 - 1173266810] = id_4880("쿹랥Ὑ\ue705", id_4899(-1240969335) ^ 1556170258, -385191367 ^ 1601268964, 1901112443 + 1968664315);
        var13[-1860387311 ^ -1860387301] = "trainer";
        var13[727341672 ^ 727341667] = "server";
        var13[Integer.reverse(-271756378) ^ 1707783163] = "blaze";
        var13[id_4900(925208745) ^ -1794530079] = "mine";
        var13[Integer.reverse(-2072257962) ^ 1784405551] = id_4880("Ⴗ棥쀋㡋", id_4901(598331193 ^ 1298696320, 28), 370245339 - -29727316, -1608107781 - -1182917243);
        var13[Integer.reverse(1953582905) ^ -1661825503] = "cube";
        var13[Integer.reverse(-1961226712) ^ 342907073] = "grief";
        var13[1668456761 + -1668456744] = "craft";
        var13[Integer.rotateLeft(880381715 ^ 880381491, 28)] = id_4880(
            "ɾ稴틝⪝", Integer.rotateLeft(150808346 ^ -258785123, 14), 279455789 ^ -1630970398, id_4902(1697154977 ^ -595426948, 2)
        );
        var13[-2081596035 ^ -2081596050] = "force";
        var13[-63143810 + 63143830] = "project";
        var13[-1009985291 + 1009985312] = "lite";
        String[] var3 = var13;
        Arrays.stream(var3).forEach(s -> id_4883(var2, s));
        Arrays.stream(new Cls_215[]{new Cls_215("mc", "MC", "-MC"), new Cls_215("hvh", "HVH", "-HVH"), new Cls_215("pvp", "PVP", "PVP")}).forEach(var2::add);
        if (mc.method_1542() && !var1) {
            var0 = "LocalHost";
        }

        if (id_4885()) {
            var0 = var1 ? "SR" : "SunRise";
        }

        if (id_4903()) {
            var0 = var1 ? "S-X" : "SaturnX";
        }

        if (id_4878()) {
            var0 = var1 ? "SW" : "SunWay";
        }

        for (Cls_215 var5 : var2) {
            if (var0.contains(var5.id_4417)) {
                if (var1) {
                    var0 = var0.substring(0, 1).toUpperCase() + var5.id_4419;
                } else {
                    var0 = var0.replace(var5.id_4417, var5.id_4418);
                    var0 = var0.substring(0, 1).toUpperCase() + var0.substring(1);
                }

                return var0;
            }
        }

        return var0.substring(0, 1).toUpperCase() + var0.substring(1);
    }

    public static String id_4904() {
        int var0 = id_1723.id_3982(1373011339);
        int var1 = var0 ^ 2096801616;
        if ((var1 ^ var0) != 2096801616) {
            int var10000 = (Integer.rotateRight(757914331 ^ var0, 8) + 2093752256) * 757914331;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return mc.field_1724 != null && mc.field_1724.field_3944.method_45734() != null
                ? mc.field_1724.field_3944.method_45734().field_3761
                : id_4880("\udde0ꖫൟ\uf500岺②", Integer.rotateLeft(-476636588 ^ -1345826386, 5), id_4905(-989825067 ^ -1926110576, 23), -476764149 ^ -955295396);
        }
    }

    private static boolean id_4876() {
        int var0 = 923048087;
        var0 = Integer.rotateLeft(var0 * 596827837, 6) ^ -54631405;
        int var1 = var0 ^ 1572912042;
        if ((var1 ^ var0) != 1572912042) {
            int var10000 = (1791238973 ^ var0) - 1208345288;
        }

        return id_0625();
    }

    private static boolean id_4906(String var0) {
        int var1 = 75359394;
        var1 = Integer.rotateLeft(var1 * -342886753, 13) ^ 908364155;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -898608998;
        if ((var2 ^ var1) != -898608998) {
            int var10000 = (-837962696 ^ var1) - 1297362964;
        }

        return id_4879(var0);
    }

    private static String id_4907(String var0, int var1, int var2, int var3) {
        int var4 = 1142454203;
        var4 = Integer.rotateLeft(var4 * -1919990183, 24) ^ -1404567360;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 13);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1144553057;
        if ((var5 ^ var4) != -1144553057) {
            int var10000 = (-2099676 ^ var4) - 1131305787;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static boolean id_4877() {
        int var0 = id_1723.id_3982(-901619688);
        int var1 = var0 ^ -203898006;
        if ((var1 ^ var0) != -203898006) {
            int var10000 = (Integer.rotateRight(966435698 ^ var0, 10) + -32019959) * 966435699;
        }

        return id_4908();
    }

    private static int id_4905(int var0, int var1) {
        int var2 = 963623405;
        var2 = Integer.rotateLeft(var2 * -528614227, 7) ^ 285311154;
        int var3 = var2 ^ -122801603;
        if ((var3 ^ var2) != -122801603) {
            int var10000 = (-1044280368 ^ var2) + 1130803043;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_4895() {
        int var0 = 1439419458;
        var0 = Integer.rotateLeft(var0 * 1560041233, 10) ^ 135751027;
        int var1 = var0 ^ -810666426;
        if ((var1 ^ var0) != -810666426) {
            int var10000 = (-1704592892 ^ var0) + -1598985978;
        }

        return id_4904();
    }

    private static boolean id_3549(String var0) {
        int var1 = id_1723.id_3982(824075326);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -152505781;
        if ((var2 ^ var1) != -152505781) {
            int var10000 = (Integer.rotateLeft(-940140939 ^ var1, 11) - 993646438) * -940140939;
            var10000 = (int)(379490151163030351L ^ var1 ^ -8223428771118995623L);
        }

        return id_4879(var0);
    }

    private static void id_4886() {
        int var0 = 1063648181;
        var0 = Integer.rotateLeft(var0 * -1763136193, 10) ^ -1633816759;
        int var1 = var0 ^ 518085585;
        if ((var1 ^ var0) != 518085585) {
            int var10000 = (562339940 ^ var0) + 868158828;
        }

        Cls_834.id_0022();
    }

    private static int id_4909(int var0, int var1) {
        int var2 = -295805956;
        var2 = Integer.rotateLeft(var2 * 1611361385, 3) ^ 2094923444;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1541391920;
        if ((var3 ^ var2) != -1541391920) {
            int var10000 = (1249796652 ^ var2) + -1066660564;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_4897(int var0, int var1) {
        int var2 = -1253542473;
        var2 = Integer.rotateLeft(var2 * -769937739, 24) ^ -561032386;
        var2 = Integer.rotateRight(var0 ^ var2, 24);
        var2 = Integer.rotateRight(var1 ^ var2, 28);
        int var3 = var2 ^ 2028009510;
        if ((var3 ^ var2) != 2028009510) {
            int var10000 = (-844591727 ^ var2) - -1873362675;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public static boolean id_4910() {
        int var3 = id_1723.id_3982(801266845);
        int var4 = var3 ^ -1909226983;
        if ((var4 ^ var3) != -1909226983) {
            int var10000 = Integer.rotateLeft(-1577984380 ^ var3, 7) - -1599631049;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var0 = mc.field_1724.method_24515();
            class_2248 var1 = mc.field_1687.method_8320(var0.method_10087(1)).method_26204();
            class_2248 var2 = mc.field_1687.method_8320(new class_2338(var0.method_10263(), 0, var0.method_10260())).method_26204();
            if (id_0625() && mc.field_1687.method_8407() == class_1267.field_5802) {
                return false;
            } else if (!id_0625() && !id_4908()) {
                return mc.field_1687.method_27983() != class_1937.field_25179 ? false : var2 == class_2246.field_9987 || var1 == class_2246.field_9987;
            } else {
                return var1 == class_2246.field_10124 || var2 == class_2246.field_10124;
            }
        } else {
            return false;
        }
    }

    private static String id_4911(String var0, int var1, int var2, int var3) {
        int var4 = -1978453843;
        var4 = Integer.rotateLeft(var4 * -512168613, 4) ^ -1936761406;
        var4 = Integer.rotateRight(var2 ^ var4, 12);
        var4 = Integer.rotateRight(var3 ^ var4, 29);
        int var5 = var4 ^ -1715218652;
        if ((var5 ^ var4) != -1715218652) {
            int var10000 = (332457865 ^ var4) + 1474202474;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static String[] xhk01gxslx(String var0) {
        return var0.split("\u0007\u000f", -1);
    }

    private static int id_4902(int var0, int var1) {
        int var2 = 1927828582;
        var2 = Integer.rotateLeft(var2 * 405286243, 17) ^ -1039244245;
        var2 = Integer.rotateLeft(var0 ^ var2, 26);
        var2 = Integer.rotateLeft(var1 ^ var2, 4);
        int var3 = var2 ^ -630526536;
        if ((var3 ^ var2) != -630526536) {
            int var10000 = (-1467827746 ^ var2) + -2088820222;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_4912(String var0, int var1, int var2, int var3) {
        int var4 = 721685797;
        var4 = Integer.rotateLeft(var4 * -165321177, 18) ^ -2002625690;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 10);
        var4 = Integer.rotateRight(var1 ^ var4, 21);
        int var5 = var4 ^ 1259045803;
        if ((var5 ^ var4) != 1259045803) {
            int var10000 = (1611632270 ^ var4) + -1939563177;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static String id_4913(String var0, int var1, int var2, int var3) {
        int var4 = id_1723.id_3982(-229267374);
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 21);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1474650830;
        if ((var5 ^ var4) != -1474650830) {
            int var10000 = Integer.rotateLeft(1515140448 ^ var4, 14) + -202041893;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static int id_4900(int var0) {
        int var1 = 1901269032;
        var1 = Integer.rotateLeft(var1 * -271786381, 22) ^ -553206395;
        int var2 = var1 ^ 1003285522;
        if ((var2 ^ var1) != 1003285522) {
            int var10000 = (1251998778 ^ var1) - -53601829;
        }

        return Integer.reverse(var0);
    }

    private static String[] id_4892(String var0) {
        int var5 = 1296597062;
        var5 = Integer.rotateLeft(var5 * 483363137, 21) ^ 1070688230;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 10);
        int var6 = var5 ^ 682818;
        if ((var6 ^ var5) != 682818) {
            int var10000 = (1296231172 ^ var5) - -31059213;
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

    private static String id_4914(String var0, int var1, int var2, int var3) {
        int var4 = -79658871;
        var4 = Integer.rotateLeft(var4 * 17114849, 12) ^ -957810728;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 854480976;
        if ((var5 ^ var4) != 854480976) {
            int var10000 = (-911288103 ^ var4) - -1818398688;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static int id_4901(int var0, int var1) {
        int var2 = 941616144;
        var2 = Integer.rotateLeft(var2 * -467531871, 26) ^ -227952448;
        int var3 = var2 ^ -1002390452;
        if ((var3 ^ var2) != -1002390452) {
            int var10000 = (-60862372 ^ var2) - -890284546;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_4915(String var0, int var1, int var2, int var3) {
        int var4 = -515644449;
        var4 = Integer.rotateLeft(var4 * -85218055, 9) ^ -1728607908;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 966146418;
        if ((var5 ^ var4) != 966146418) {
            int var10000 = (-657073491 ^ var4) + -784712365;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static boolean id_4894() {
        int var0 = 2121954200;
        var0 = Integer.rotateLeft(var0 * -228204693, 19) ^ 1482789866;
        int var1 = var0 ^ 1766120166;
        if ((var1 ^ var0) != 1766120166) {
            int var10000 = (389982590 ^ var0) - 267994254;
        }

        return id_0625();
    }

    private static Cls_215 id_4884(String var0) {
        try {
            int var1 = -1791413633;
            var1 = Integer.rotateLeft(var1 * 1985534645, 12) ^ 1895967307;
            var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 28);
            int var2 = var1 ^ 1367319021;
            if ((var2 ^ var1) != 1367319021) {
                int var10000 = (-1002007662 ^ var1) - 290479745;
            }

            if ((784 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return new Cls_215(var0, var0.substring(0, 1).toUpperCase() + var0.substring(1), var0.substring(0, 1).toUpperCase());
    }

    public static boolean id_0625() {
        int var0 = -1250751632;
        var0 = Integer.rotateLeft(var0 * -237769465, 10) ^ -1137827005;
        int var1 = var0 ^ 513421108;
        if ((var1 ^ var0) != 513421108) {
            int var10000 = (-1410784188 ^ var0) - 1249875363;
        }

        return id_4879("funtime") || id_4916("playft");
    }

    public static boolean id_4908() {
        try {
            int var0 = 1758271960;
            var0 = Integer.rotateLeft(var0 * 1438646521, 4) ^ -819572046;
            int var1 = var0 ^ 1711967347;
            if ((var1 ^ var0) != 1711967347) {
                int var10000 = (247961003 ^ var0) + -1281226452;
            }

            if ((282 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var2) {
            throw null;
        }

        return id_4906("spooky");
    }

    private static boolean Cls_288() {
        int var0 = 991908792;
        var0 = Integer.rotateLeft(var0 * 1423317189, 26) ^ -2050244757;
        int var1 = var0 ^ 87736056;
        if ((var1 ^ var0) != 87736056) {
            int var10000 = (1042672960 ^ var0) + -678676927;
        }

        return id_4889();
    }

    private static String id_4917(String var0, int var1, int var2, int var3) {
        int var4 = -2111729626;
        var4 = Integer.rotateLeft(var4 * -1016600083, 14) ^ -193967193;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var3 ^ var4, 14);
        int var5 = var4 ^ 428897273;
        if ((var5 ^ var4) != 428897273) {
            int var10000 = (-1682840609 ^ var4) + 258729736;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static String id_4918(String var0, int var1, int var2, int var3) {
        int var4 = id_1723.id_3982(-1815061976);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 5);
        int var5 = var4 ^ 2074240003;
        if ((var5 ^ var4) != 2074240003) {
            int var10000 = Integer.rotateRight(-395166165 ^ var4, 16) + 707995248;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static int id_4888(int var0, int var1) {
        int var2 = -1764708374;
        var2 = Integer.rotateLeft(var2 * -1542488477, 6) ^ 242629189;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1171169078;
        if ((var3 ^ var2) != 1171169078) {
            int var10000 = (-752996132 ^ var2) + 650857884;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public static String id_1029(boolean var0) {
        try {
            int var3 = -1868329132;
            var3 = Integer.rotateLeft(var3 * -290285005, 27) ^ -1220347580;
            int var4 = var3 ^ 1522789565;
            if ((var4 ^ var3) != 1522789565) {
                int var10000 = (-899652631 ^ var3) - 127502166;
            }

            if ((915 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        String var1 = id_4904();
        String[] var2 = var1.split("\\.");
        if (mc.method_1542()) {
            return id_4896(var1, var0);
        } else if (var2.length == 3) {
            return id_4896(var2[1], var0);
        } else if (var2.length == 2) {
            return id_4896(var2[0], var0);
        } else {
            return var1.contains(":")
                ? var1.split(id_4880("ຣ", 1531697732 - 1529643541, id_4909(1918141093 ^ 443545684, 26), Integer.reverse(-1608272964) ^ 1844884355))[0]
                : var1;
        }
    }

    private static String id_0552(String var0, int var1, int var2, int var3) {
        int var4 = 1160728855;
        var4 = Integer.rotateLeft(var4 * 509049935, 8) ^ 1337724682;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 2);
        int var5 = var4 ^ 861621763;
        if ((var5 ^ var4) != 861621763) {
            int var10000 = (1987321620 ^ var4) + -1176851608;
        }

        return id_4880(var0, var1, var2, var3);
    }

    public static boolean id_4903() {
        int var0 = -45583883;
        var0 = Integer.rotateLeft(var0 * -401390897, 19) ^ -667572744;
        int var1 = var0 ^ -557885947;
        if ((var1 ^ var0) != -557885947) {
            int var10000 = (603400176 ^ var0) + 1781615186;
        }

        return id_3549("saturn");
    }

    public static boolean id_4882() {
        try {
            int var0 = -1167890208;
            var0 = Integer.rotateLeft(var0 * 770920181, 15) ^ -2119473527;
            int var1 = var0 ^ -1574025223;
            if ((var1 ^ var0) != -1574025223) {
                int var10000 = (407711513 ^ var0) + -1906649513;
            }

            if ((657 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var2) {
            throw null;
        }

        int var4 = !id_4879("reallyworld") && !id_4879("playrw") ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 64521;
        }

        return var4 != 0;
    }

    private static String id_2479(String var0, int var1, int var2, int var3) {
        int var4 = 1093688210;
        var4 = Integer.rotateLeft(var4 * 1636132945, 9) ^ 1754150131;
        var4 = Integer.rotateRight(var1 ^ var4, 22);
        int var5 = var4 ^ -446600737;
        if ((var5 ^ var4) != -446600737) {
            int var10000 = (-1538182579 ^ var4) + -694751952;
        }

        return id_4880(var0, var1, var2, var3);
    }

    private static boolean Cls_808() {
        int var0 = id_1723.id_3982(-48554083);
        int var1 = var0 ^ -354718418;
        if ((var1 ^ var0) != -354718418) {
            int var10000 = (Integer.rotateRight(398488243 ^ var0, 5) + -458521880) * 398488243;
        }

        return id_4889();
    }

    private static String id_4880(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 554425137;
            var6 = Integer.rotateLeft(var6 * -1235643889, 6) ^ 1056616801;
            var6 = var1 ^ var6;
            var6 = var2 ^ var6;
            int var7 = var6 ^ 1611487465;
            if ((var7 ^ var6) != 1611487465) {
                int var10000 = (1090946008 ^ var6) + -505350369;
            }

            if ((327 & 0) != 0) {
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
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1851814037 ^ var2 ^ var5 * -1031052565 ^ id_4871, 13) ^ id_4872);
        }

        return new String(var4);
    }

    private static int id_4899(int var0) {
        int var1 = -1294310838;
        var1 = Integer.rotateLeft(var1 * -1103972071, 19) ^ -1296560521;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 680039395;
        if ((var2 ^ var1) != 680039395) {
            int var10000 = (-1705840215 ^ var1) + -1962692034;
        }

        return Integer.reverse(var0);
    }

    private static int id_4898(int var0) {
        int var1 = 1436378604;
        var1 = Integer.rotateLeft(var1 * 42797871, 26) ^ -1456032142;
        int var2 = var1 ^ -1563911876;
        if ((var2 ^ var1) != -1563911876) {
            int var10000 = (-145359664 ^ var1) - -455008351;
        }

        return Integer.reverse(var0);
    }

    public static void id_4919(int var0) {
        int var1 = 128584337;
        var1 = Integer.rotateLeft(var1 * 1572592815, 11) ^ 349792528;
        int var2 = var1 ^ 1702112873;
        if ((var2 ^ var1) != 1702112873) {
            int var10000 = (1658725624 ^ var1) + 2028020286;
        }

        id_4869 = var0;
    }

    public static void id_4920(boolean var0) {
        int var1 = 1762438001;
        var1 = Integer.rotateLeft(var1 * 1727275215, 19) ^ 739363031;
        var1 = Integer.rotateLeft((var0 ? 1 : 0) ^ var1, 11);
        int var2 = var1 ^ -305459047;
        if ((var2 ^ var1) != -305459047) {
            int var10000 = (-2067285016 ^ var1) + 2096829933;
        }

        id_3784 = (boolean)var0;
    }

    private static boolean id_4916(String var0) {
        int var1 = 1197538491;
        var1 = Integer.rotateLeft(var1 * -1246588303, 28) ^ 1954271260;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ 16960118;
        if ((var2 ^ var1) != 16960118) {
            int var10000 = (1180841677 ^ var1) + -970601272;
        }

        return id_4879(var0);
    }
}
