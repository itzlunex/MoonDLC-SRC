package us.m0vy.moondlc.m0vyguard;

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

    private static String[] id_3393(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_4049(String var0, CharSequence var1) {
        return var0.contains(var1);
    }

    private static String id_2622(String var0, int var1, int var2, int var3) {
        return id_4050(var0, var1, var2, var3);
    }

    private static Cls_214 id_4051(ProtectModule var0) {
        return var0.id_1099();
    }

    private static String id_4052(String var0, int var1, int var2, int var3) {
        return id_4050(var0, var1, var2, var3);
    }

    private static boolean id_4053(String var0, CharSequence var1) {
        return var0.contains(var1);
    }

    private static String id_4055(class_320 var0) {
        return var0.method_1676();
    }

    private static String id_4056(String var0, int var1, int var2, int var3) {
        return id_4050(var0, var1, var2, var3);
    }

    private static String[] je6819u4(String var0) {
        return var0.split("\u0001\u0012", -1);
    }

    private static String id_4057(String var0, int var1, int var2, int var3) {
        return id_4050(var0, var1, var2, var3);
    }

    private static boolean id_4058(Cls_214 var0) {
        return var0.id_0179();
    }

    private static boolean id_4059(Cls_214 var0) {
        return var0.id_0179();
    }

    private static ProtectModule id_4060() {
        return ProtectModule.id_1095();
    }

    private static int id_4061(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_4062(String var0, int var1, int var2, int var3) {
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
        return var0.replaceAll("ꔗ", class_124.field_1078 + "MODER")
            .replaceAll("ꔥ", class_124.field_1078 + "ST.MODER")
            .replaceAll("ꔡ", class_124.field_1076 + "MODER+")
            .replaceAll("ꔀ", class_124.field_1080 + "PLAYER")
            .replaceAll("ꔉ", class_124.field_1054 + "HELPER")
            .replaceAll("◆", "@")
            .replaceAll("┃", "|")
            .replaceAll("ꔳ", class_124.field_1075 + "ML.ADMIN")
            .replaceAll("ꔅ", class_124.field_1061 + "Y" + class_124.field_1068 + "T")
            .replaceAll("ꔂ", class_124.field_1078 + "D.MODER")
            .replaceAll("ꕠ", class_124.field_1054 + "D.HELPER")
            .replaceAll("ꕄ", class_124.field_1061 + "DRACULA")
            .replaceAll("ꔖ", class_124.field_1075 + "OVERLORD")
            .replaceAll("ꕈ", class_124.field_1060 + "COBRA")
            .replaceAll("ꔨ", class_124.field_1076 + "DRAGON")
            .replaceAll("ꔤ", class_124.field_1061 + "IMPERATOR")
            .replaceAll("ꔠ", class_124.field_1065 + "MAGISTER")
            .replaceAll("ꔄ", class_124.field_1078 + "HERO")
            .replaceAll("ꔒ", class_124.field_1060 + "AVENGER")
            .replaceAll("ꕒ", class_124.field_1068 + "RABBIT")
            .replaceAll("ꔈ", class_124.field_1054 + "TITAN")
            .replaceAll("ꕀ", class_124.field_1077 + "HYDRA")
            .replaceAll("ꔶ", class_124.field_1065 + "TIGER")
            .replaceAll("ꔲ", class_124.field_1064 + "BULL")
            .replaceAll("ꕖ", class_124.field_1074 + "BUNNY")
            .replaceAll("ꕗꕘ", class_124.field_1054 + "SPONSOR")
            .replaceAll("\ud83d\udd25", "@")
            .replaceAll("ᴀ", "A")
            .replaceAll("ʙ", "B")
            .replaceAll("ᴄ", "C")
            .replaceAll("ᴅ", "D")
            .replaceAll("ᴇ", "E")
            .replaceAll("ғ", "F")
            .replaceAll("ɢ", "G")
            .replaceAll("ʜ", "H")
            .replaceAll("ɪ", "I")
            .replaceAll("ᴊ", "J")
            .replaceAll("ᴋ", "K")
            .replaceAll("ʟ", "L")
            .replaceAll("ᴍ", "M")
            .replaceAll("ɴ", "N")
            .replaceAll("ꜱ", "S")
            .replaceAll("ᴏ", "O")
            .replaceAll("ᴘ", "P")
            .replaceAll("ǫ", "Q")
            .replaceAll("ʀ", "R")
            .replaceAll("ᴛ", "T")
            .replaceAll("ᴜ", "U")
            .replaceAll("ᴠ", "V")
            .replaceAll("ᴡ", "W")
            .replaceAll("ꜰ", "F")
            .replaceAll("ʏ", "Y")
            .replaceAll("ᴢ", "Z");
    }

    public static String id_0623(String var0) {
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

                if (id_4053(var8, id_4050("璤轿쇻鉶ᳯ㙼槒荱", 78434927, id_4061(-2017206968, 16), -1490143304))
                    || var8.contains(
                            id_4052("᷾\ue621ꢡ鎟疵弦\u0088\uea2b", 1796024283, id_4067(-940783536, 2), -1490143304)
                        )
                        && !var8.contains("р")) {
                    var2 = var2.replaceAll("(?i)fun", "Вон").replaceAll("(?i)time", "Там");
                }
            }
        }

        return var2;
    }

    private static List<String> Cls_048(Cls_277 var0) {
        return var0.id_4068();
    }

    private static Cls_214 id_4065(ProtectModule var0) {
        return var0.id_1102();
    }

    private static String id_4066(String var0, CharSequence var1, CharSequence var2) {
        return var0.replace(var1, var2);
    }

    private static String id_4050(String var0, int var1, int var2, int var3) {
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
        if (var0.getString().contains("ꔗ")) {
            var0 = id_3123(var0, "ꔗ", class_124.field_1078 + "MODER");
        }

        if (var0.getString().contains("ꔥ")) {
            var0 = id_3123(var0, "ꔥ", class_124.field_1078 + "ST.MODER");
        }

        if (var0.getString().contains("ꔡ")) {
            var0 = id_3123(var0, "ꔡ", class_124.field_1076 + "MODER+");
        }

        if (var0.getString().contains("ꔀ")) {
            var0 = id_3123(var0, "ꔀ", class_124.field_1080 + "PLAYER");
        }

        if (var0.getString().contains("ꔉ")) {
            var0 = id_3123(var0, "ꔉ", class_124.field_1054 + "HELPER");
        }

        if (var0.getString().contains("◆")) {
            var0 = id_3123(var0, "◆", "@");
        }

        if (var0.getString().contains("┃")) {
            var0 = id_3123(var0, "┃", "|");
        }

        if (var0.getString().contains("ꔳ")) {
            var0 = id_3123(var0, "ꔳ", class_124.field_1075 + "ML.ADMIN");
        }

        if (var0.getString().contains("ꔅ")) {
            var0 = id_3123(var0, "ꔅ", class_124.field_1061 + "Y" + class_124.field_1068 + "T");
        }

        if (var0.getString().contains("ꔂ")) {
            var0 = id_3123(var0, "ꔂ", class_124.field_1078 + "D.MODER");
        }

        if (var0.getString().contains("ꕠ")) {
            var0 = id_3123(var0, "ꕠ", class_124.field_1054 + "D.HELPER");
        }

        if (var0.getString().contains("ꕄ")) {
            var0 = id_3123(var0, "ꕄ", class_124.field_1061 + "DRACULA");
        }

        if (var0.getString().contains("ꔖ")) {
            var0 = id_3123(var0, "ꔖ", class_124.field_1075 + "OVERLORD");
        }

        if (var0.getString().contains("ꕈ")) {
            var0 = id_3123(var0, "ꕈ", class_124.field_1060 + "COBRA");
        }

        if (var0.getString().contains("ꔨ")) {
            var0 = id_3123(var0, "ꔨ", class_124.field_1076 + "DRAGON");
        }

        if (var0.getString().contains("ꔤ")) {
            var0 = id_3123(var0, "ꔤ", class_124.field_1061 + "IMPERATOR");
        }

        if (var0.getString().contains("ꔠ")) {
            var0 = id_3123(var0, "ꔠ", class_124.field_1065 + "MAGISTER");
        }

        if (var0.getString().contains("ꔄ")) {
            var0 = id_3123(var0, "ꔄ", class_124.field_1078 + "HERO");
        }

        if (var0.getString().contains("ꔒ")) {
            var0 = id_3123(var0, "ꔒ", class_124.field_1060 + "AVENGER");
        }

        if (var0.getString().contains("ꕒ")) {
            var0 = id_3123(var0, "ꕒ", class_124.field_1068 + "RABBIT");
        }

        if (var0.getString().contains("ꔈ")) {
            var0 = id_3123(var0, "ꔈ", class_124.field_1054 + "TITAN");
        }

        if (var0.getString().contains("ꕀ")) {
            var0 = id_3123(var0, "ꕀ", class_124.field_1077 + "HYDRA");
        }

        if (var0.getString().contains("ꔶ")) {
            var0 = id_3123(var0, "ꔶ", class_124.field_1065 + "TIGER");
        }

        if (var0.getString().contains("ꔲ")) {
            var0 = id_3123(var0, "ꔲ", class_124.field_1064 + "BULL");
        }

        if (var0.getString().contains("ꕖ")) {
            var0 = id_3123(var0, "ꕖ", class_124.field_1074 + "BUNNY");
        }

        if (var0.getString().contains("ꕗꕘ")) {
            var0 = id_3123(var0, "ꕗꕘ", class_124.field_1054 + "SPONSOR");
        }

        if (var0.getString().contains("\ud83d\udd25")) {
            var0 = id_3123(var0, "\ud83d\udd25", "@");
        }

        if (var0.getString().contains("ᴀ")) {
            var0 = id_3123(var0, "ᴀ", "A");
        }

        if (var0.getString().contains("ʙ")) {
            var0 = id_3123(var0, "ʙ", "B");
        }

        if (var0.getString().contains("ᴄ")) {
            var0 = id_3123(var0, "ᴄ", "C");
        }

        if (var0.getString().contains("ᴅ")) {
            var0 = id_3123(var0, "ᴅ", "D");
        }

        if (var0.getString().contains("ᴇ")) {
            var0 = id_3123(var0, "ᴇ", "E");
        }

        if (var0.getString().contains("ғ")) {
            var0 = id_3123(var0, "ғ", "F");
        }

        if (var0.getString().contains("ɢ")) {
            var0 = id_3123(var0, "ɢ", "G");
        }

        if (var0.getString().contains("ʜ")) {
            var0 = id_3123(var0, "ʜ", "H");
        }

        if (var0.getString().contains("ɪ")) {
            var0 = id_3123(var0, "ɪ", "I");
        }

        if (var0.getString().contains("ᴊ")) {
            var0 = id_3123(var0, "ᴊ", "J");
        }

        if (var0.getString().contains("ᴋ")) {
            var0 = id_3123(var0, "ᴋ", "K");
        }

        if (var0.getString().contains("ʟ")) {
            var0 = id_3123(var0, "ʟ", "L");
        }

        if (var0.getString().contains("ᴍ")) {
            var0 = id_3123(var0, "ᴍ", "M");
        }

        if (var0.getString().contains("ɴ")) {
            var0 = id_3123(var0, "ɴ", "N");
        }

        if (var0.getString().contains("ꜱ")) {
            var0 = id_3123(var0, "ꜱ", "S");
        }

        if (var0.getString().contains("ᴏ")) {
            var0 = id_3123(var0, "ᴏ", "O");
        }

        if (var0.getString().contains("ᴘ")) {
            var0 = id_3123(var0, "ᴘ", "P");
        }

        if (var0.getString().contains("ǫ")) {
            var0 = id_3123(var0, "ǫ", "Q");
        }

        if (var0.getString().contains("ʀ")) {
            var0 = id_3123(var0, "ʀ", "R");
        }

        if (var0.getString().contains("ᴛ")) {
            var0 = id_3123(var0, "ᴛ", "T");
        }

        if (var0.getString().contains("ᴜ")) {
            var0 = id_3123(var0, "ᴜ", "U");
        }

        if (var0.getString().contains("ᴠ")) {
            var0 = id_3123(var0, "ᴠ", "V");
        }

        if (var0.getString().contains("ᴡ")) {
            var0 = id_3123(var0, "ᴡ", "W");
        }

        if (var0.getString().contains("ꜰ")) {
            var0 = id_3123(var0, "ꜰ", "F");
        }

        if (var0.getString().contains("ʏ")) {
            var0 = id_3123(var0, "ʏ", "Y");
        }

        if (var0.getString().contains("ᴢ")) {
            var0 = id_3123(var0, "ᴢ", "Z");
        }

        return var0;
    }

    private static Cls_214 id_3986(ProtectModule var0) {
        return var0.id_1098();
    }

    private static int id_4067(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_2863(String var0, int var1, int var2, int var3) {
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
