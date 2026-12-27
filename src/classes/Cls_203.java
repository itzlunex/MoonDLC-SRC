package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import net.minecraft.text.Style;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import net.minecraft.text.MutableText;
import net.minecraft.text.TextContent;
import net.minecraft.text.PlainTextContent.Literal;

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

    private static String id_4055(Session var0) {
        return var0.getUsername();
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

    public static Text id_3123(Text var0, String var1, String var2) {
        if (var0 != null && var1 != null && var2 != null) {
            MutableText var3 = Text.empty().setStyle(var0.getStyle());
            id_4063(var3, var0, var1, var2);
            return var3;
        } else {
            return var0;
        }
    }

    public static String id_4064(String var0) {
        return var0.replaceAll("ꔗ", Formatting.BLUE + "MODER")
            .replaceAll("ꔥ", Formatting.BLUE + "ST.MODER")
            .replaceAll("ꔡ", Formatting.LIGHT_PURPLE + "MODER+")
            .replaceAll("ꔀ", Formatting.GRAY + "PLAYER")
            .replaceAll("ꔉ", Formatting.YELLOW + "HELPER")
            .replaceAll("◆", "@")
            .replaceAll("┃", "|")
            .replaceAll("ꔳ", Formatting.AQUA + "ML.ADMIN")
            .replaceAll("ꔅ", Formatting.RED + "Y" + Formatting.WHITE + "T")
            .replaceAll("ꔂ", Formatting.BLUE + "D.MODER")
            .replaceAll("ꕠ", Formatting.YELLOW + "D.HELPER")
            .replaceAll("ꕄ", Formatting.RED + "DRACULA")
            .replaceAll("ꔖ", Formatting.AQUA + "OVERLORD")
            .replaceAll("ꕈ", Formatting.GREEN + "COBRA")
            .replaceAll("ꔨ", Formatting.LIGHT_PURPLE + "DRAGON")
            .replaceAll("ꔤ", Formatting.RED + "IMPERATOR")
            .replaceAll("ꔠ", Formatting.GOLD + "MAGISTER")
            .replaceAll("ꔄ", Formatting.BLUE + "HERO")
            .replaceAll("ꔒ", Formatting.GREEN + "AVENGER")
            .replaceAll("ꕒ", Formatting.WHITE + "RABBIT")
            .replaceAll("ꔈ", Formatting.YELLOW + "TITAN")
            .replaceAll("ꕀ", Formatting.DARK_GREEN + "HYDRA")
            .replaceAll("ꔶ", Formatting.GOLD + "TIGER")
            .replaceAll("ꔲ", Formatting.DARK_PURPLE + "BULL")
            .replaceAll("ꕖ", Formatting.BLACK + "BUNNY")
            .replaceAll("ꕗꕘ", Formatting.YELLOW + "SPONSOR")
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
                if (MinecraftClient.getInstance().getSession() != null && MinecraftClient.getInstance().getSession().getUsername() != null) {
                    var2 = var2.replace(id_4055(MinecraftClient.getInstance().getSession()), var1.Cls_557());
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

    public static Text id_2889(Text var0) {
        if (var0.getString().contains("ꔗ")) {
            var0 = id_3123(var0, "ꔗ", Formatting.BLUE + "MODER");
        }

        if (var0.getString().contains("ꔥ")) {
            var0 = id_3123(var0, "ꔥ", Formatting.BLUE + "ST.MODER");
        }

        if (var0.getString().contains("ꔡ")) {
            var0 = id_3123(var0, "ꔡ", Formatting.LIGHT_PURPLE + "MODER+");
        }

        if (var0.getString().contains("ꔀ")) {
            var0 = id_3123(var0, "ꔀ", Formatting.GRAY + "PLAYER");
        }

        if (var0.getString().contains("ꔉ")) {
            var0 = id_3123(var0, "ꔉ", Formatting.YELLOW + "HELPER");
        }

        if (var0.getString().contains("◆")) {
            var0 = id_3123(var0, "◆", "@");
        }

        if (var0.getString().contains("┃")) {
            var0 = id_3123(var0, "┃", "|");
        }

        if (var0.getString().contains("ꔳ")) {
            var0 = id_3123(var0, "ꔳ", Formatting.AQUA + "ML.ADMIN");
        }

        if (var0.getString().contains("ꔅ")) {
            var0 = id_3123(var0, "ꔅ", Formatting.RED + "Y" + Formatting.WHITE + "T");
        }

        if (var0.getString().contains("ꔂ")) {
            var0 = id_3123(var0, "ꔂ", Formatting.BLUE + "D.MODER");
        }

        if (var0.getString().contains("ꕠ")) {
            var0 = id_3123(var0, "ꕠ", Formatting.YELLOW + "D.HELPER");
        }

        if (var0.getString().contains("ꕄ")) {
            var0 = id_3123(var0, "ꕄ", Formatting.RED + "DRACULA");
        }

        if (var0.getString().contains("ꔖ")) {
            var0 = id_3123(var0, "ꔖ", Formatting.AQUA + "OVERLORD");
        }

        if (var0.getString().contains("ꕈ")) {
            var0 = id_3123(var0, "ꕈ", Formatting.GREEN + "COBRA");
        }

        if (var0.getString().contains("ꔨ")) {
            var0 = id_3123(var0, "ꔨ", Formatting.LIGHT_PURPLE + "DRAGON");
        }

        if (var0.getString().contains("ꔤ")) {
            var0 = id_3123(var0, "ꔤ", Formatting.RED + "IMPERATOR");
        }

        if (var0.getString().contains("ꔠ")) {
            var0 = id_3123(var0, "ꔠ", Formatting.GOLD + "MAGISTER");
        }

        if (var0.getString().contains("ꔄ")) {
            var0 = id_3123(var0, "ꔄ", Formatting.BLUE + "HERO");
        }

        if (var0.getString().contains("ꔒ")) {
            var0 = id_3123(var0, "ꔒ", Formatting.GREEN + "AVENGER");
        }

        if (var0.getString().contains("ꕒ")) {
            var0 = id_3123(var0, "ꕒ", Formatting.WHITE + "RABBIT");
        }

        if (var0.getString().contains("ꔈ")) {
            var0 = id_3123(var0, "ꔈ", Formatting.YELLOW + "TITAN");
        }

        if (var0.getString().contains("ꕀ")) {
            var0 = id_3123(var0, "ꕀ", Formatting.DARK_GREEN + "HYDRA");
        }

        if (var0.getString().contains("ꔶ")) {
            var0 = id_3123(var0, "ꔶ", Formatting.GOLD + "TIGER");
        }

        if (var0.getString().contains("ꔲ")) {
            var0 = id_3123(var0, "ꔲ", Formatting.DARK_PURPLE + "BULL");
        }

        if (var0.getString().contains("ꕖ")) {
            var0 = id_3123(var0, "ꕖ", Formatting.BLACK + "BUNNY");
        }

        if (var0.getString().contains("ꕗꕘ")) {
            var0 = id_3123(var0, "ꕗꕘ", Formatting.YELLOW + "SPONSOR");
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

    private static void id_4063(MutableText var0, Text var1, String var2, String var3) {
        TextContent var4 = var1.getContent();
        Style var5 = var1.getStyle();
        if (var4 instanceof Literal var6) {
            Pattern var7 = Pattern.compile(Pattern.quote(var2), 2);
            String var8 = var7.matcher(var6.string()).replaceAll(var3);
            var0.append(Text.literal(var8).setStyle(var5));
        }

        for (Text var10 : var1.getSiblings()) {
            id_4063(var0, var10, var2, var3);
        }
    }
}
