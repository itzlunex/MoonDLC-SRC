package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import net.minecraft.class_2561;
import us.movy.moondlc.Moondlc;

public class Cls_816 {
    private static final int id_0309 = -1089526824;
    private static final int id_3264 = -64980945;
    private static final int id_8785 = -1995223589;
    private static final int id_7045 = -1323365114;
    private static final int s2fs3iop = 898519239;
    private static final int kb869yols1 = 1692574476;



    private static String id_6127(String var0, int var1, int var2, int var3) {
        int var4 = 1404668463;
        var4 = Integer.rotateLeft(var4 * -2069085149, 3) ^ -1433974214;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 23);
        var4 = Integer.rotateLeft(var1 ^ var4, 2);
        int var5 = var4 ^ 560742635;
        if ((var5 ^ var4) != 560742635) {
            int var10000 = (1926613700 ^ var4) - -1506872269;
        }

        return id_11547(var0, var1, var2, var3);
    }

    private static void id_7323(class_2561 var0) {
        int var1 = id_7263.id_1971(49483116);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ 1991026190;
        if ((var2 ^ var1) != 1991026190) {
            int var10000 = Integer.rotateRight(1952426850 ^ var1, 17) + 468934681;
        }

        id_0847.id_0850(var0);
    }

    private static Cls_714 id_5520(String var0) {
        int var1 = 1383981635;
        var1 = Integer.rotateLeft(var1 * -1268695951, 12) ^ -1701328971;
        int var2 = var1 ^ -1267377638;
        if ((var2 ^ var1) != -1267377638) {
            int var10000 = (-435636135 ^ var1) - 1438440354;
        }

        return (Cls_714)(var0.length() > 1 ? Cls_714.id_0857(Cls_681.id_1398("commands.prefi".concat("x.invalid_length"))) : Cls_714.Cls_521(var0));
    }

    private void id_6436(Cls_041 var1) {
        int var9 = 967916920;
        var9 = Integer.rotateLeft(var9 * 899285405, 5) ^ -1042464084;
        var9 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var9, 27);
        int var10 = var9 ^ 1847751079;
        if ((var10 ^ var9) != 1847751079) {
            int var10000 = (1469271263 ^ var9) - 755515125;
        }

        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)id_6935(var1).get(1);
        Cls_812 var4 = id_7153().getCommandManager();
        String var5 = var4.id_4970();
        if (var2 == null) {
            id_0847.id_0848(class_2561.method_30163(Cls_681.id_3153("commands.prefix.current", var5)));
        } else {
            String var6 = var2.toLowerCase();
            String var7 = var6;
            byte var8 = -1;
            switch (var7.hashCode()) {
                case -1352294148:
                    if (var7.equals("create")) {
                        var8 = 5;
                    }
                    break;
                case 113762:
                    if (Cls_366(var7, id_6127("펚평팧", -1254312615 ^ -552932278, Integer.reverse(-121238450) ^ -1570446271, id_11548(1408277255) ^ -624202568))) {
                        var8 = 4;
                    }
                    break;
                case 3322014:
                    if (var7.equals(id_5684("ᗍᖍᕨᔪ", 842780840 ^ -1264525701, id_11549(1782959673 ^ -806891029, 21), Integer.rotateLeft(1778879580 ^ -69787833, 5)))) {
                        var8 = 0;
                    }
                    break;
                case 94746189:
                    if (var7.equals("clear")) {
                        var8 = 1;
                    }
                    break;
                case 108404047:
                    if (var7.equals(id_11547("㏄㎖㍿㌬㋶", 649846537 + 1985726214, -282196593 - -337076597, id_2521(-1777449315) ^ -2089807077))) {
                        var8 = 3;
                    }
                    break;
                case 1544803905:
                    if (var7.equals(id_11547("ᷞᶚᵦᴤ\u1cfbᲿᱠ", -1811041652 ^ -1593341731, id_10027(-1508878219) ^ 1625027841, id_11550(-1797433899) ^ -1850156965))) {
                        var8 = 2;
                    }
            }

            switch (var8) {
                case 0:
                    id_0847.id_0848(id_0583(Cls_681.id_3153("commands.prefix.current", var5)));
                    break;
                case 1:
                case 2:
                case 3:
                    var4.id_4958(".");
                    id_0847.id_0848(class_2561.method_30163(Cls_681.id_1398("commands.pre".concat("fix.reset"))));
                    break;
                case 4:
                case 5:
                    if (var3 == null || id_11551(var3)) {
                        id_7323(id_11552(id_11553(id_11554("commands.", "prefix.empty"))));
                        return;
                    }

                    var4.id_4958(var3);
                    id_11555(
                        id_11556(
                            Cls_681.id_3153(
                                "commands."
                                    .concat(
                                        id_11547(
                                            "\uf748\uf70f\uf7e7\uf7a1\uf665\uf629\uf6b8\uf6a8\uf685\uf551",
                                            Integer.reverse(-1675931302) ^ 749442202,
                                            id_10473(-226319066) ^ 234390576,
                                            2070669197 ^ 1098482943
                                        )
                                    ),
                                var3
                            )
                        )
                    );
            }
        }
    }

    private static int id_10473(int var0) {
        int var1 = 1962428268;
        var1 = Integer.rotateLeft(var1 * -895492747, 13) ^ 1995768411;
        int var2 = var1 ^ -1056520311;
        if ((var2 ^ var1) != -1056520311) {
            int var10000 = (-1241612059 ^ var1) + -1903150220;
        }

        return Integer.reverse(var0);
    }

    private static String id_8134(String var0, int var1, int var2, int var3) {
        int var4 = 837585534;
        var4 = Integer.rotateLeft(var4 * 32817289, 10) ^ 2066296116;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 28);
        int var5 = var4 ^ 596609781;
        if ((var5 ^ var4) != 596609781) {
            int var10000 = (308478091 ^ var4) - -99771364;
        }

        return id_11547(var0, var1, var2, var3);
    }

    private static int id_2521(int var0) {
        int var1 = 946851157;
        var1 = Integer.rotateLeft(var1 * 817366259, 27) ^ 1259640463;
        var1 = Integer.rotateLeft(var0 ^ var1, 6);
        int var2 = var1 ^ -865852818;
        if ((var2 ^ var1) != -865852818) {
            int var10000 = (-200544453 ^ var1) - 170831190;
        }

        return Integer.reverse(var0);
    }

    private static class_2561 id_0583(String var0) {
        int var1 = 1719597245;
        var1 = Integer.rotateLeft(var1 * 717666277, 17) ^ 850073745;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ -1814608703;
        if ((var2 ^ var1) != -1814608703) {
            int var10000 = (-173425540 ^ var1) - -1592703480;
        }

        return class_2561.method_30163(var0);
    }

    private void id_3201(Cls_104 var1) {
        int var2 = -1088803873;
        var2 = Integer.rotateLeft(var2 * -656610575, 14) ^ -1684402719;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1339796727;
        if ((var3 ^ var2) != 1339796727) {
            int var10000 = (-255752408 ^ var2) + 1854045765;
        }

        var1.WaypointsModule("commands.prefix.description").id_0854("action", Cls_816::id_11557).id_0854("new", Cls_816::id_11558).id_0855(this::id_6436);
    }

    private static List id_6935(Cls_041 var0) {
        int var1 = 232481915;
        var1 = Integer.rotateLeft(var1 * 1754142787, 21) ^ -297045134;
        int var2 = var1 ^ -598231976;
        if ((var2 ^ var1) != -598231976) {
            int var10000 = (-779300829 ^ var1) - 1884057761;
        }

        return var0.arguments();
    }

    private static String id_5684(String var0, int var1, int var2, int var3) {
        int var4 = -298035288;
        var4 = Integer.rotateLeft(var4 * -2071511211, 24) ^ 2060121342;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 21);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1285652103;
        if ((var5 ^ var4) != -1285652103) {
            int var10000 = (1566758609 ^ var4) + -1936176546;
        }

        return id_11547(var0, var1, var2, var3);
    }

    public Cls_046 id_11484() {
        int var1 = 1307683123;
        var1 = Integer.rotateLeft(var1 * 216949039, 28) ^ 1831338478;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -948119780;
        if ((var2 ^ var1) != -948119780) {
            int var10000 = (-1970438609 ^ var1) - -924823904;
        }

        return id_6327(Cls_104.id_0856("prefix", this::id_3201));
    }

    private static CallSite id_11559(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -163586965;
            var15 = Integer.rotateLeft(var15 * -97399355, 22) ^ -1985295637;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 17);
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 28);
            int var16 = var15 ^ -1516555836;
            if ((var16 ^ var15) != -1516555836) {
                int var10000 = (1403317679 ^ var15) + -1523588789;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_8785 ^ var1.hashCode()) + var5 + id_7045 + var8 ^ id_8785, 19) + id_7045);
            }

            String[] var9 = id_1534(new String(var7));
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

    private static String id_11547(String var0, int var1, int var2, int var3) {
        int var6 = 1039383671;
        var6 = Integer.rotateLeft(var6 * 1135719969, 9) ^ -1945363436;
        var6 = var1 ^ var6;
        var6 = var2 ^ var6;
        int var7 = var6 ^ 395890139;
        if ((var7 ^ var6) != 395890139) {
            int var10000 = (711684524 ^ var6) + 1258692729;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -282649278 ^ var2 - var5) + id_3264, 7) ^ id_0309 + var5 * -1319043131);
        }

        return new String(var4);
    }

    private static void id_11557(Cls_142 var0) {
        int var1 = -1502847779;
        var1 = Integer.rotateLeft(var1 * 2096879329, 16) ^ -133181351;
        int var2 = var1 ^ -734484324;
        if ((var2 ^ var1) != -734484324) {
            int var10000 = (1918170177 ^ var1) - 1452532618;
        }

        var0.id_0827().id_0831("list", "clear", "default", "set", "create");
    }

    private static void id_11558(Cls_142 var0) {
        int var1 = 1344031683;
        var1 = Integer.rotateLeft(var1 * -417014751, 23) ^ 827811918;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ 1785841492;
        if ((var2 ^ var1) != 1785841492) {
            int var10000 = (980257943 ^ var1) - 43543496;
        }

        var0.id_0827().id_0828(Cls_816::id_5520);
    }

    private static String id_11560(String var0, int var1, int var2, int var3) {
        int var4 = 326453728;
        var4 = Integer.rotateLeft(var4 * 1134892485, 8) ^ 722594473;
        var4 = Integer.rotateLeft(var2 ^ var4, 3);
        var4 = Integer.rotateRight(var3 ^ var4, 22);
        int var5 = var4 ^ 1226084111;
        if ((var5 ^ var4) != 1226084111) {
            int var10000 = (1516357359 ^ var4) - -2037694827;
        }

        return id_11547(var0, var1, var2, var3);
    }

    private static Cls_046 id_6327(Cls_104 var0) {
        int var1 = 2102621925;
        var1 = Integer.rotateLeft(var1 * -76876581, 23) ^ -213181441;
        int var2 = var1 ^ 1182749086;
        if ((var2 ^ var1) != 1182749086) {
            int var10000 = (992749435 ^ var1) + -1092441025;
        }

        return var0.id_0839();
    }

    private static int id_11549(int var0, int var1) {
        int var2 = -1504639884;
        var2 = Integer.rotateLeft(var2 * -994612887, 27) ^ 1641963426;
        var2 = var0 ^ var2;
        int var3 = var2 ^ 485510277;
        if ((var3 ^ var2) != 485510277) {
            int var10000 = (-1163835151 ^ var2) - -841913926;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_10027(int var0) {
        int var1 = 2057600138;
        var1 = Integer.rotateLeft(var1 * -988249183, 4) ^ -2019739904;
        int var2 = var1 ^ -1432426774;
        if ((var2 ^ var1) != -1432426774) {
            int var10000 = (-801465760 ^ var1) - 1890213573;
        }

        return Integer.reverse(var0);
    }

    private static String id_2342(String var0, int var1, int var2, int var3) {
        int var4 = -1325089136;
        var4 = Integer.rotateLeft(var4 * 1621183847, 19) ^ -1897097633;
        var4 = Integer.rotateLeft(var2 ^ var4, 22);
        int var5 = var4 ^ -164647412;
        if ((var5 ^ var4) != -164647412) {
            int var10000 = (1194004636 ^ var4) + -21999581;
        }

        return id_11547(var0, var1, var2, var3);
    }

    private static void id_11555(class_2561 var0) {
        int var1 = -57078303;
        var1 = Integer.rotateLeft(var1 * -395940469, 3) ^ 159781684;
        int var2 = var1 ^ -312465801;
        if ((var2 ^ var1) != -312465801) {
            int var10000 = (301542294 ^ var1) + 510885100;
        }

        id_0847.id_0848(var0);
    }

    private static int id_11548(int var0) {
        int var1 = -1449924708;
        var1 = Integer.rotateLeft(var1 * 527576073, 4) ^ -1580268826;
        int var2 = var1 ^ -471386685;
        if ((var2 ^ var1) != -471386685) {
            int var10000 = (1249170015 ^ var1) + -262759589;
        }

        return Integer.reverse(var0);
    }

    private static String[] id_1534(String var0) {
        int var1 = 493777992;
        var1 = Integer.rotateLeft(var1 * -853974335, 14) ^ 869452503;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1772190699;
        if ((var2 ^ var1) != -1772190699) {
            int var10000 = (-1959727011 ^ var1) - 293301046;
        }

        return var0.split("\u0005\u001b", -1);
    }

    private static boolean Cls_366(String var0, Object var1) {
        int var2 = -1013363341;
        var2 = Integer.rotateLeft(var2 * 1074318879, 3) ^ -1380741445;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 4);
        int var3 = var2 ^ 1829492074;
        if ((var3 ^ var2) != 1829492074) {
            int var10000 = (-1366124519 ^ var2) - 683279366;
        }

        return var0.equals(var1);
    }

    private static class_2561 id_11556(String var0) {
        int var1 = id_7263.id_1971(888505860);
        int var2 = var1 ^ 1666680368;
        if ((var2 ^ var1) != 1666680368) {
            int var10000 = (Integer.rotateLeft(1470234676 ^ var1, 13) - -1594120825) * 1470234677;
        }

        return class_2561.method_30163(var0);
    }

    private static boolean id_11551(String var0) {
        int var1 = -1577554054;
        var1 = Integer.rotateLeft(var1 * 1445811959, 28) ^ 166491248;
        int var2 = var1 ^ -675167905;
        if ((var2 ^ var1) != -675167905) {
            int var10000 = (1983491621 ^ var1) - -991452450;
        }

        return var0.isEmpty();
    }

    private static String id_11561(String var0, int var1, int var2, int var3) {
        int var4 = id_7263.id_1971(1588645301);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ -2059288439;
        if ((var5 ^ var4) != -2059288439) {
            int var10000 = (Integer.rotateLeft(-604959428 ^ var4, 14) - -1500628609) * -604959427;
        }

        return id_11547(var0, var1, var2, var3);
    }

    private static int id_11550(int var0) {
        int var1 = 542515701;
        var1 = Integer.rotateLeft(var1 * -2040740193, 4) ^ 1413791972;
        var1 = Integer.rotateLeft(var0 ^ var1, 28);
        int var2 = var1 ^ -1590050513;
        if ((var2 ^ var1) != -1590050513) {
            int var10000 = (-2123374374 ^ var1) + 2103924343;
        }

        return Integer.reverse(var0);
    }

    private static String id_11553(String var0) {
        int var1 = -2015635287;
        var1 = Integer.rotateLeft(var1 * 44191719, 18) ^ -834007128;
        int var2 = var1 ^ -1671987755;
        if ((var2 ^ var1) != -1671987755) {
            int var10000 = (462202236 ^ var1) + 777163028;
        }

        return Cls_681.id_1398(var0);
    }

    private static String[] thhjbrr1(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_11562(String var0, int var1, int var2, int var3) {
        int var4 = -1748224791;
        var4 = Integer.rotateLeft(var4 * -2121846955, 16) ^ 473300511;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ -1046790858;
        if ((var5 ^ var4) != -1046790858) {
            int var10000 = (1448544735 ^ var4) + -491667007;
        }

        return id_11547(var0, var1, var2, var3);
    }

    private static class_2561 id_11552(String var0) {
        int var1 = id_7263.id_1971(-1621531212);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1428021426;
        if ((var2 ^ var1) != -1428021426) {
            int var10000 = (Integer.rotateRight(901479162 ^ var1, 9) + -2045672575) * 901479163;
        }

        return class_2561.method_30163(var0);
    }

    private static String id_11554(String var0, String var1) {
        int var2 = -1409597168;
        var2 = Integer.rotateLeft(var2 * 691245371, 19) ^ 482590557;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 29);
        int var3 = var2 ^ -648844782;
        if ((var3 ^ var2) != -648844782) {
            int var10000 = (1923623682 ^ var2) + -413965363;
        }

        return var0.concat(var1);
    }

    private static Moondlc id_7153() {
        int var0 = id_7263.id_1971(-954725282);
        int var1 = var0 ^ -850320335;
        if ((var1 ^ var0) != -850320335) {
            int var10000 = Integer.rotateRight(172566639 ^ var0, 4) - 1127842988;
        }

        return Moondlc.getInstance();
    }

    private static CallSite yx3ykgvkjoa(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ s2fs3iop ^ var1.hashCode() ^ var5 + kb869yols1 ^ var8 * -533365149 ^ s2fs3iop, 26) ^ kb869yols1
                );
            }

            String[] var9 = thhjbrr1(new String(var7));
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
}
