package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_5250;
import net.minecraft.class_7417;
import net.minecraft.class_8828.class_2585;

public class Cls_203 {
    private static final int id_4045 = -2132262032;
    private static final int Cls_127 = -731674577;
    private static final int id_4046 = 1602195038;
    private static final int id_4047 = -1924538111;
    private static final int ehmmpqn = 931871527;
    private static final int yle4hsxrzdis = -977765821;



    private static String[] id_3393(String var0) {
        int var5 = 1375243367;
        var5 = Integer.rotateLeft(var5 * 491017463, 10) ^ 1774265872;
        int var6 = var5 ^ -378567531;
        if ((var6 ^ var5) != -378567531) {
            int var10000 = (-1198061326 ^ var5) - -1883200315;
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

    private static CallSite uged297hi1f1r(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ehmmpqn ^ var1.hashCode()) + var5 + yle4hsxrzdis + var8 ^ ehmmpqn, 20) + yle4hsxrzdis
                );
            }

            String[] var9 = je6819u4(new String(var7));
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

    private static CallSite id_4048(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -666376018;
            var15 = Integer.rotateLeft(var15 * -309317589, 5) ^ -1931725093;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 7);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -2086667565;
            if ((var16 ^ var15) != -2086667565) {
                int var10000 = (1540887165 ^ var15) - 186230843;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4046 ^ var1.hashCode() ^ var5 + id_4047 + var8 * 586241877) + id_4046) ^ id_4047);
            }

            String[] var9 = id_3393(new String(var7));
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

    private static boolean id_4049(String var0, CharSequence var1) {
        int var2 = 871607262;
        var2 = Integer.rotateLeft(var2 * -1791895547, 11) ^ -1123292140;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 14);
        int var3 = var2 ^ -149275287;
        if ((var3 ^ var2) != -149275287) {
            int var10000 = (-991324489 ^ var2) - -223178357;
        }

        return var0.contains(var1);
    }

    private static String id_2622(String var0, int var1, int var2, int var3) {
        int var4 = 1395612741;
        var4 = Integer.rotateLeft(var4 * 166376659, 28) ^ -1120270963;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1028409879;
        if ((var5 ^ var4) != -1028409879) {
            int var10000 = (-1851987540 ^ var4) - -447177816;
        }

        return id_4050(var0, var1, var2, var3);
    }

    private static Cls_214 id_4051(ProtectModule var0) {
        int var1 = -2093585097;
        var1 = Integer.rotateLeft(var1 * -539721949, 12) ^ 630360060;
        int var2 = var1 ^ 300472412;
        if ((var2 ^ var1) != 300472412) {
            int var10000 = (-1830898325 ^ var1) + -769596887;
        }

        return var0.id_1099();
    }

    private static String id_4052(String var0, int var1, int var2, int var3) {
        int var4 = 1852282083;
        var4 = Integer.rotateLeft(var4 * -591912893, 8) ^ 1610727381;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 399842546;
        if ((var5 ^ var4) != 399842546) {
            int var10000 = (2041743377 ^ var4) - -421746430;
        }

        return id_4050(var0, var1, var2, var3);
    }

    private static boolean id_4053(String var0, CharSequence var1) {
        int var2 = id_1424.id_4054(-1225726157);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 26);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -954134213;
        if ((var3 ^ var2) != -954134213) {
            int var10000 = Integer.rotateLeft(1909585416 ^ var2, 17) + -859149773;
        }

        return var0.contains(var1);
    }

    private static String id_4055(class_320 var0) {
        int var1 = id_1424.id_4054(-1280287868);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -783436066;
        if ((var2 ^ var1) != -783436066) {
            int var10000 = (Integer.rotateRight(1660808538 ^ var1, 15) + 18701601) * 1660808539;
        }

        return var0.method_1676();
    }

    private static String id_4056(String var0, int var1, int var2, int var3) {
        int var4 = -263419415;
        var4 = Integer.rotateLeft(var4 * -367965611, 17) ^ 939530486;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ -485878209;
        if ((var5 ^ var4) != -485878209) {
            int var10000 = (323395542 ^ var4) + -1528861854;
        }

        return id_4050(var0, var1, var2, var3);
    }

    private static String[] je6819u4(String var0) {
        return var0.split("\u0001\u0012", -1);
    }

    private static String id_4057(String var0, int var1, int var2, int var3) {
        int var4 = -2105102694;
        var4 = Integer.rotateLeft(var4 * 898538581, 11) ^ -2082317963;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 7);
        int var5 = var4 ^ 656948841;
        if ((var5 ^ var4) != 656948841) {
            int var10000 = (-1515286285 ^ var4) + 1945520206;
        }

        return id_4050(var0, var1, var2, var3);
    }

    private static boolean id_4058(Cls_214 var0) {
        int var1 = -1863631335;
        var1 = Integer.rotateLeft(var1 * -2077637069, 27) ^ 1280295623;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2108179384;
        if ((var2 ^ var1) != -2108179384) {
            int var10000 = (314344017 ^ var1) + 322124305;
        }

        return var0.id_0179();
    }

    private static boolean id_4059(Cls_214 var0) {
        int var1 = -1224278628;
        var1 = Integer.rotateLeft(var1 * -1960195953, 13) ^ -1210306708;
        int var2 = var1 ^ -1835820929;
        if ((var2 ^ var1) != -1835820929) {
            int var10000 = (630547939 ^ var1) - -1321565542;
        }

        return var0.id_0179();
    }

    private static ProtectModule id_4060() {
        int var0 = 2045813509;
        var0 = Integer.rotateLeft(var0 * 722440343, 8) ^ -848511962;
        int var1 = var0 ^ -1025268691;
        if ((var1 ^ var0) != -1025268691) {
            int var10000 = (-1156380888 ^ var0) + -2135159403;
        }

        return ProtectModule.id_1095();
    }

    private static int id_4061(int var0, int var1) {
        int var2 = id_1424.id_4054(-1433098921);
        var2 = var0 ^ var2;
        int var3 = var2 ^ 622521273;
        if ((var3 ^ var2) != 622521273) {
            int var10000 = Integer.rotateRight(-1886499090 ^ var2, 4) - 1721314829;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_4062(String var0, int var1, int var2, int var3) {
        int var4 = -1283424611;
        var4 = Integer.rotateLeft(var4 * 1097483557, 20) ^ -729005727;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 24);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -181144470;
        if ((var5 ^ var4) != -181144470) {
            int var10000 = (1186171639 ^ var4) - 1963228526;
        }

        return id_4050(var0, var1, var2, var3);
    }

    public static class_2561 id_3123(class_2561 var0, String var1, String var2) {
        if (var0 != null && var1 != null && var2 != null) {
            class_5250 var3 = class_2561.method_43473().method_10862(var0.method_10866());
            id_4063(var3, var0, var1, var2);
            return var3;
        } else {
            return var0;
        }
    }

    public static String id_4064(String var0) {
        return var0.replaceAll("ę”—", class_124.field_1078 + "MODER")
            .replaceAll("ę”Ą", class_124.field_1078 + "ST.MODER")
            .replaceAll("ę”ˇ", class_124.field_1076 + "MODER+")
            .replaceAll("ę”€", class_124.field_1080 + "PLAYER")
            .replaceAll("ę”‰", class_124.field_1054 + "HELPER")
            .replaceAll("â—†", "@")
            .replaceAll("â”\u0083", "|")
            .replaceAll("ę”ł", class_124.field_1075 + "ML.ADMIN")
            .replaceAll("ę”…", class_124.field_1061 + "Y" + class_124.field_1068 + "T")
            .replaceAll("ę”‚", class_124.field_1078 + "D.MODER")
            .replaceAll("ę• ", class_124.field_1054 + "D.HELPER")
            .replaceAll("ę•„", class_124.field_1061 + "DRACULA")
            .replaceAll("ę”–", class_124.field_1075 + "OVERLORD")
            .replaceAll("ę•\u0088", class_124.field_1060 + "COBRA")
            .replaceAll("ę”¨", class_124.field_1076 + "DRAGON")
            .replaceAll("ę”¤", class_124.field_1061 + "IMPERATOR")
            .replaceAll("ę” ", class_124.field_1065 + "MAGISTER")
            .replaceAll("ę”„", class_124.field_1078 + "HERO")
            .replaceAll("ę”’", class_124.field_1060 + "AVENGER")
            .replaceAll("ę•’", class_124.field_1068 + "RABBIT")
            .replaceAll("ę”\u0088", class_124.field_1054 + "TITAN")
            .replaceAll("ę•€", class_124.field_1077 + "HYDRA")
            .replaceAll("ę”¶", class_124.field_1065 + "TIGER")
            .replaceAll("ę”˛", class_124.field_1064 + "BULL")
            .replaceAll("ę•–", class_124.field_1074 + "BUNNY")
            .replaceAll("ę•—ę•\u0098", class_124.field_1054 + "SPONSOR")
            .replaceAll("\ud83d\udd25", "@")
            .replaceAll("á´€", "A")
            .replaceAll("Ę™", "B")
            .replaceAll("á´„", "C")
            .replaceAll("á´…", "D")
            .replaceAll("á´‡", "E")
            .replaceAll("Ň“", "F")
            .replaceAll("É˘", "G")
            .replaceAll("Ęś", "H")
            .replaceAll("ÉŞ", "I")
            .replaceAll("á´Š", "J")
            .replaceAll("á´‹", "K")
            .replaceAll("Ęź", "L")
            .replaceAll("á´Ť", "M")
            .replaceAll("É´", "N")
            .replaceAll("ęś±", "S")
            .replaceAll("á´Ź", "O")
            .replaceAll("á´\u0098", "P")
            .replaceAll("Ç«", "Q")
            .replaceAll("Ę€", "R")
            .replaceAll("á´›", "T")
            .replaceAll("á´ś", "U")
            .replaceAll("á´ ", "V")
            .replaceAll("á´ˇ", "W")
            .replaceAll("ęś°", "F")
            .replaceAll("ĘŹ", "Y")
            .replaceAll("á´˘", "Z");
    }

    public static String id_0623(String var0) {
        try {
            int var5 = -2129924080;
            var5 = Integer.rotateLeft(var5 * 495442715, 18) ^ 1902646337;
            int var6 = var5 ^ -630267461;
            if ((var6 ^ var5) != -630267461) {
                int var10000 = (1533350315 ^ var5) + -264680339;
            }

            if ((621 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        ProtectModule var1 = id_4060();
        if (var1 == null) {
            return var0;
        }

        String var2 = var0;
        if (var1.id_0007()) {
            if (id_4059(id_3986(var1))) {
                if (class_310.method_1551().method_1548() != null && class_310.method_1551().method_1548().method_1676() != null) {
                    var2 = var2.replace(id_4055(class_310.method_1551().method_1548()), var1.Cls_557());
                }

                if (id_4058(id_4065(var1))) {
                    for (String var4 : Cls_048(Cls_277.id_0149())) {
                        var2 = id_4066(var2, var4, var1.id_1100(var4));
                    }
                }
            }

            if (id_4051(var1).id_0179()) {
                String var8 = var2.toLowerCase();
                if (var8.contains("fun") || id_4049(var8, "time") && !var8.contains("r")) {
                    var2 = var2.replaceAll("(?i)fun", "Von").replaceAll("(?i)time", "Tam");
                }

                if (id_4053(var8, id_4050("璤轿쇻鉶ᳯ㙼槒荱", 2063795992 + -1985361065, id_4061(1605134917 ^ -663767283, 16), -767891042 ^ 1964301862))
                    || var8.contains(
                            id_4052("᷾\ue621ꢡ鎟疵弦\u0088\uea2b", Integer.reverse(896586580) ^ 1103505783, id_4067(897353252 ^ -225423756, 2), -966879907 - 523263397)
                        )
                        && !var8.contains("Ń€")) {
                    var2 = var2.replaceAll("(?i)fun", "Đ’ĐľĐ˝").replaceAll("(?i)time", "Đ˘Đ°ĐĽ");
                }
            }
        }

        return var2;
    }

    private static List<String> Cls_048(Cls_277 var0) {
        int var1 = id_1424.id_4054(185874209);
        int var2 = var1 ^ 1190455107;
        if ((var2 ^ var1) != 1190455107) {
            int var10000 = Integer.rotateRight(1306579042 ^ var1, 12) + 1922489113;
        }

        return var0.id_4068();
    }

    private static Cls_214 id_4065(ProtectModule var0) {
        int var1 = 343159705;
        var1 = Integer.rotateLeft(var1 * 2110624771, 12) ^ -795672959;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ -1926623212;
        if ((var2 ^ var1) != -1926623212) {
            int var10000 = (-1721883763 ^ var1) + 1319202845;
        }

        return var0.id_1102();
    }

    private static String id_4066(String var0, CharSequence var1, CharSequence var2) {
        int var3 = 950419405;
        var3 = Integer.rotateLeft(var3 * 1158923041, 10) ^ -738038012;
        int var4 = var3 ^ -103373034;
        if ((var4 ^ var3) != -103373034) {
            int var10000 = (-1049585445 ^ var3) + -1226836623;
        }

        return var0.replace(var1, var2);
    }

    private static String id_4050(String var0, int var1, int var2, int var3) {
        int var6 = -11178794;
        var6 = Integer.rotateLeft(var6 * -1858569683, 15) ^ -1742369617;
        var6 = Integer.rotateRight(var3 ^ var6, 7);
        int var7 = var6 ^ 219054286;
        if ((var7 ^ var6) != 219054286) {
            int var10000 = (-228856808 ^ var6) + 1135740802;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 440786202 ^ var2 ^ var5 * 1125697005 ^ id_4045, 9) ^ Cls_127);
        }

        return new String(var4);
    }

    public static class_2561 id_2889(class_2561 var0) {
        if (var0.getString().contains("ę”—")) {
            var0 = id_3123(var0, "ę”—", class_124.field_1078 + "MODER");
        }

        if (var0.getString().contains("ę”Ą")) {
            var0 = id_3123(var0, "ę”Ą", class_124.field_1078 + "ST.MODER");
        }

        if (var0.getString().contains("ę”ˇ")) {
            var0 = id_3123(var0, "ę”ˇ", class_124.field_1076 + "MODER+");
        }

        if (var0.getString().contains("ę”€")) {
            var0 = id_3123(var0, "ę”€", class_124.field_1080 + "PLAYER");
        }

        if (var0.getString().contains("ę”‰")) {
            var0 = id_3123(var0, "ę”‰", class_124.field_1054 + "HELPER");
        }

        if (var0.getString().contains("â—†")) {
            var0 = id_3123(var0, "â—†", "@");
        }

        if (var0.getString().contains("â”\u0083")) {
            var0 = id_3123(var0, "â”\u0083", "|");
        }

        if (var0.getString().contains("ę”ł")) {
            var0 = id_3123(var0, "ę”ł", class_124.field_1075 + "ML.ADMIN");
        }

        if (var0.getString().contains("ę”…")) {
            var0 = id_3123(var0, "ę”…", class_124.field_1061 + "Y" + class_124.field_1068 + "T");
        }

        if (var0.getString().contains("ę”‚")) {
            var0 = id_3123(var0, "ę”‚", class_124.field_1078 + "D.MODER");
        }

        if (var0.getString().contains("ę• ")) {
            var0 = id_3123(var0, "ę• ", class_124.field_1054 + "D.HELPER");
        }

        if (var0.getString().contains("ę•„")) {
            var0 = id_3123(var0, "ę•„", class_124.field_1061 + "DRACULA");
        }

        if (var0.getString().contains("ę”–")) {
            var0 = id_3123(var0, "ę”–", class_124.field_1075 + "OVERLORD");
        }

        if (var0.getString().contains("ę•\u0088")) {
            var0 = id_3123(var0, "ę•\u0088", class_124.field_1060 + "COBRA");
        }

        if (var0.getString().contains("ę”¨")) {
            var0 = id_3123(var0, "ę”¨", class_124.field_1076 + "DRAGON");
        }

        if (var0.getString().contains("ę”¤")) {
            var0 = id_3123(var0, "ę”¤", class_124.field_1061 + "IMPERATOR");
        }

        if (var0.getString().contains("ę” ")) {
            var0 = id_3123(var0, "ę” ", class_124.field_1065 + "MAGISTER");
        }

        if (var0.getString().contains("ę”„")) {
            var0 = id_3123(var0, "ę”„", class_124.field_1078 + "HERO");
        }

        if (var0.getString().contains("ę”’")) {
            var0 = id_3123(var0, "ę”’", class_124.field_1060 + "AVENGER");
        }

        if (var0.getString().contains("ę•’")) {
            var0 = id_3123(var0, "ę•’", class_124.field_1068 + "RABBIT");
        }

        if (var0.getString().contains("ę”\u0088")) {
            var0 = id_3123(var0, "ę”\u0088", class_124.field_1054 + "TITAN");
        }

        if (var0.getString().contains("ę•€")) {
            var0 = id_3123(var0, "ę•€", class_124.field_1077 + "HYDRA");
        }

        if (var0.getString().contains("ę”¶")) {
            var0 = id_3123(var0, "ę”¶", class_124.field_1065 + "TIGER");
        }

        if (var0.getString().contains("ę”˛")) {
            var0 = id_3123(var0, "ę”˛", class_124.field_1064 + "BULL");
        }

        if (var0.getString().contains("ę•–")) {
            var0 = id_3123(var0, "ę•–", class_124.field_1074 + "BUNNY");
        }

        if (var0.getString().contains("ę•—ę•\u0098")) {
            var0 = id_3123(var0, "ę•—ę•\u0098", class_124.field_1054 + "SPONSOR");
        }

        if (var0.getString().contains("\ud83d\udd25")) {
            var0 = id_3123(var0, "\ud83d\udd25", "@");
        }

        if (var0.getString().contains("á´€")) {
            var0 = id_3123(var0, "á´€", "A");
        }

        if (var0.getString().contains("Ę™")) {
            var0 = id_3123(var0, "Ę™", "B");
        }

        if (var0.getString().contains("á´„")) {
            var0 = id_3123(var0, "á´„", "C");
        }

        if (var0.getString().contains("á´…")) {
            var0 = id_3123(var0, "á´…", "D");
        }

        if (var0.getString().contains("á´‡")) {
            var0 = id_3123(var0, "á´‡", "E");
        }

        if (var0.getString().contains("Ň“")) {
            var0 = id_3123(var0, "Ň“", "F");
        }

        if (var0.getString().contains("É˘")) {
            var0 = id_3123(var0, "É˘", "G");
        }

        if (var0.getString().contains("Ęś")) {
            var0 = id_3123(var0, "Ęś", "H");
        }

        if (var0.getString().contains("ÉŞ")) {
            var0 = id_3123(var0, "ÉŞ", "I");
        }

        if (var0.getString().contains("á´Š")) {
            var0 = id_3123(var0, "á´Š", "J");
        }

        if (var0.getString().contains("á´‹")) {
            var0 = id_3123(var0, "á´‹", "K");
        }

        if (var0.getString().contains("Ęź")) {
            var0 = id_3123(var0, "Ęź", "L");
        }

        if (var0.getString().contains("á´Ť")) {
            var0 = id_3123(var0, "á´Ť", "M");
        }

        if (var0.getString().contains("É´")) {
            var0 = id_3123(var0, "É´", "N");
        }

        if (var0.getString().contains("ęś±")) {
            var0 = id_3123(var0, "ęś±", "S");
        }

        if (var0.getString().contains("á´Ź")) {
            var0 = id_3123(var0, "á´Ź", "O");
        }

        if (var0.getString().contains("á´\u0098")) {
            var0 = id_3123(var0, "á´\u0098", "P");
        }

        if (var0.getString().contains("Ç«")) {
            var0 = id_3123(var0, "Ç«", "Q");
        }

        if (var0.getString().contains("Ę€")) {
            var0 = id_3123(var0, "Ę€", "R");
        }

        if (var0.getString().contains("á´›")) {
            var0 = id_3123(var0, "á´›", "T");
        }

        if (var0.getString().contains("á´ś")) {
            var0 = id_3123(var0, "á´ś", "U");
        }

        if (var0.getString().contains("á´ ")) {
            var0 = id_3123(var0, "á´ ", "V");
        }

        if (var0.getString().contains("á´ˇ")) {
            var0 = id_3123(var0, "á´ˇ", "W");
        }

        if (var0.getString().contains("ęś°")) {
            var0 = id_3123(var0, "ęś°", "F");
        }

        if (var0.getString().contains("ĘŹ")) {
            var0 = id_3123(var0, "ĘŹ", "Y");
        }

        if (var0.getString().contains("á´˘")) {
            var0 = id_3123(var0, "á´˘", "Z");
        }

        return var0;
    }

    private static Cls_214 id_3986(ProtectModule var0) {
        int var1 = id_1424.id_4054(1055533313);
        int var2 = var1 ^ -1004059617;
        if ((var2 ^ var1) != -1004059617) {
            int var10000 = (Integer.rotateRight(-87200482 ^ var1, 18) - 1664996829) * -87200481;
        }

        return var0.id_1098();
    }

    private static int id_4067(int var0, int var1) {
        int var2 = -405843771;
        var2 = Integer.rotateLeft(var2 * -1891169811, 19) ^ -290300652;
        int var3 = var2 ^ 2039365802;
        if ((var3 ^ var2) != 2039365802) {
            int var10000 = (-1639903121 ^ var2) - -594934097;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_2863(String var0, int var1, int var2, int var3) {
        int var4 = 1775304545;
        var4 = Integer.rotateLeft(var4 * -748277049, 16) ^ -552633358;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1755678392;
        if ((var5 ^ var4) != -1755678392) {
            int var10000 = (-24476119 ^ var4) - -118224737;
        }

        return id_4050(var0, var1, var2, var3);
    }

    private static void id_4063(class_5250 var0, class_2561 var1, String var2, String var3) {
        class_7417 var4 = var1.method_10851();
        class_2583 var5 = var1.method_10866();
        if (var4 instanceof class_2585 var6) {
            Pattern var7 = Pattern.compile(Pattern.quote(var2), 2);
            String var8 = var7.matcher(var6.comp_737()).replaceAll(var3);
            var0.method_10852(class_2561.method_43470(var8).method_10862(var5));
        }

        for (class_2561 var10 : var1.method_10855()) {
            id_4063(var0, var10, var2, var3);
        }
    }
}
