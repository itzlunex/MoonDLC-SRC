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

public class RankPrefixFormatter {
    private static final int id_4045 = -2132262032;
    private static final int Cls_127 = -731674577;

    public static Text replaceText(Text source, String target, String replacement) {
        if (source != null && target != null && replacement != null) {
            MutableText result = Text.empty().setStyle(source.getStyle());
            appendReplaced(result, source, target, replacement);
            return result;
        } else {
            return source;
        }
    }

    public static String replaceAll(String text) {
        return text.replaceAll("ꔗ", Formatting.BLUE + "MODER")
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

    public static String protectNames(String text) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        ProtectModule protectModule = ProtectModule.getInstance();
        if (protectModule == null) {
            return text;
        }

        String text2 = text;
        if (protectModule.isEnabled()) {
            if (protectModule.getHideName().isEnabled()) {
                if (MinecraftClient.getInstance().getSession() != null && MinecraftClient.getInstance().getSession().getUsername() != null) {
                    text2 = text2.replace(MinecraftClient.getInstance().getSession().getUsername(), protectModule.Cls_557());
                }

                if (protectModule.getHideFriends().isEnabled()) {
                    for (String name : createList(FriendStorage.getInstance())) {
                        text2 = text2.replace(name, protectModule.protectFriendName(name));
                    }
                }
            }

            if (protectModule.getNoFunTime().isEnabled()) {
                String text22 = text2.toLowerCase();
                if (text22.contains("fun") || text22.contains("time") && !text22.contains("r")) {
                    text2 = text2.replaceAll("(?i)fun", "Von").replaceAll("(?i)time", "Tam");
                }

                if (text22.contains("Ń„Đ°ĐąĐĽ")
                    || text22.contains(
                            "Ń‚Đ°ĐąĐĽ"
                        )
                        && !text22.contains("р")) {
                    text2 = text2.replaceAll("(?i)fun", "Вон").replaceAll("(?i)time", "Там");
                }
            }
        }

        return text2;
    }

    private static List<String> createList(FriendStorage friendStorage) {
        return friendStorage.createList();
    }

    public static Text computeText(Text source) {
        if (source.getString().contains("ꔗ")) {
            source = replaceText(source, "ꔗ", Formatting.BLUE + "MODER");
        }

        if (source.getString().contains("ꔥ")) {
            source = replaceText(source, "ꔥ", Formatting.BLUE + "ST.MODER");
        }

        if (source.getString().contains("ꔡ")) {
            source = replaceText(source, "ꔡ", Formatting.LIGHT_PURPLE + "MODER+");
        }

        if (source.getString().contains("ꔀ")) {
            source = replaceText(source, "ꔀ", Formatting.GRAY + "PLAYER");
        }

        if (source.getString().contains("ꔉ")) {
            source = replaceText(source, "ꔉ", Formatting.YELLOW + "HELPER");
        }

        if (source.getString().contains("◆")) {
            source = replaceText(source, "◆", "@");
        }

        if (source.getString().contains("┃")) {
            source = replaceText(source, "┃", "|");
        }

        if (source.getString().contains("ꔳ")) {
            source = replaceText(source, "ꔳ", Formatting.AQUA + "ML.ADMIN");
        }

        if (source.getString().contains("ꔅ")) {
            source = replaceText(source, "ꔅ", Formatting.RED + "Y" + Formatting.WHITE + "T");
        }

        if (source.getString().contains("ꔂ")) {
            source = replaceText(source, "ꔂ", Formatting.BLUE + "D.MODER");
        }

        if (source.getString().contains("ꕠ")) {
            source = replaceText(source, "ꕠ", Formatting.YELLOW + "D.HELPER");
        }

        if (source.getString().contains("ꕄ")) {
            source = replaceText(source, "ꕄ", Formatting.RED + "DRACULA");
        }

        if (source.getString().contains("ꔖ")) {
            source = replaceText(source, "ꔖ", Formatting.AQUA + "OVERLORD");
        }

        if (source.getString().contains("ꕈ")) {
            source = replaceText(source, "ꕈ", Formatting.GREEN + "COBRA");
        }

        if (source.getString().contains("ꔨ")) {
            source = replaceText(source, "ꔨ", Formatting.LIGHT_PURPLE + "DRAGON");
        }

        if (source.getString().contains("ꔤ")) {
            source = replaceText(source, "ꔤ", Formatting.RED + "IMPERATOR");
        }

        if (source.getString().contains("ꔠ")) {
            source = replaceText(source, "ꔠ", Formatting.GOLD + "MAGISTER");
        }

        if (source.getString().contains("ꔄ")) {
            source = replaceText(source, "ꔄ", Formatting.BLUE + "HERO");
        }

        if (source.getString().contains("ꔒ")) {
            source = replaceText(source, "ꔒ", Formatting.GREEN + "AVENGER");
        }

        if (source.getString().contains("ꕒ")) {
            source = replaceText(source, "ꕒ", Formatting.WHITE + "RABBIT");
        }

        if (source.getString().contains("ꔈ")) {
            source = replaceText(source, "ꔈ", Formatting.YELLOW + "TITAN");
        }

        if (source.getString().contains("ꕀ")) {
            source = replaceText(source, "ꕀ", Formatting.DARK_GREEN + "HYDRA");
        }

        if (source.getString().contains("ꔶ")) {
            source = replaceText(source, "ꔶ", Formatting.GOLD + "TIGER");
        }

        if (source.getString().contains("ꔲ")) {
            source = replaceText(source, "ꔲ", Formatting.DARK_PURPLE + "BULL");
        }

        if (source.getString().contains("ꕖ")) {
            source = replaceText(source, "ꕖ", Formatting.BLACK + "BUNNY");
        }

        if (source.getString().contains("ꕗꕘ")) {
            source = replaceText(source, "ꕗꕘ", Formatting.YELLOW + "SPONSOR");
        }

        if (source.getString().contains("\ud83d\udd25")) {
            source = replaceText(source, "\ud83d\udd25", "@");
        }

        if (source.getString().contains("ᴀ")) {
            source = replaceText(source, "ᴀ", "A");
        }

        if (source.getString().contains("ʙ")) {
            source = replaceText(source, "ʙ", "B");
        }

        if (source.getString().contains("ᴄ")) {
            source = replaceText(source, "ᴄ", "C");
        }

        if (source.getString().contains("ᴅ")) {
            source = replaceText(source, "ᴅ", "D");
        }

        if (source.getString().contains("ᴇ")) {
            source = replaceText(source, "ᴇ", "E");
        }

        if (source.getString().contains("ғ")) {
            source = replaceText(source, "ғ", "F");
        }

        if (source.getString().contains("ɢ")) {
            source = replaceText(source, "ɢ", "G");
        }

        if (source.getString().contains("ʜ")) {
            source = replaceText(source, "ʜ", "H");
        }

        if (source.getString().contains("ɪ")) {
            source = replaceText(source, "ɪ", "I");
        }

        if (source.getString().contains("ᴊ")) {
            source = replaceText(source, "ᴊ", "J");
        }

        if (source.getString().contains("ᴋ")) {
            source = replaceText(source, "ᴋ", "K");
        }

        if (source.getString().contains("ʟ")) {
            source = replaceText(source, "ʟ", "L");
        }

        if (source.getString().contains("ᴍ")) {
            source = replaceText(source, "ᴍ", "M");
        }

        if (source.getString().contains("ɴ")) {
            source = replaceText(source, "ɴ", "N");
        }

        if (source.getString().contains("ꜱ")) {
            source = replaceText(source, "ꜱ", "S");
        }

        if (source.getString().contains("ᴏ")) {
            source = replaceText(source, "ᴏ", "O");
        }

        if (source.getString().contains("ᴘ")) {
            source = replaceText(source, "ᴘ", "P");
        }

        if (source.getString().contains("ǫ")) {
            source = replaceText(source, "ǫ", "Q");
        }

        if (source.getString().contains("ʀ")) {
            source = replaceText(source, "ʀ", "R");
        }

        if (source.getString().contains("ᴛ")) {
            source = replaceText(source, "ᴛ", "T");
        }

        if (source.getString().contains("ᴜ")) {
            source = replaceText(source, "ᴜ", "U");
        }

        if (source.getString().contains("ᴠ")) {
            source = replaceText(source, "ᴠ", "V");
        }

        if (source.getString().contains("ᴡ")) {
            source = replaceText(source, "ᴡ", "W");
        }

        if (source.getString().contains("ꜰ")) {
            source = replaceText(source, "ꜰ", "F");
        }

        if (source.getString().contains("ʏ")) {
            source = replaceText(source, "ʏ", "Y");
        }

        if (source.getString().contains("ᴢ")) {
            source = replaceText(source, "ᴢ", "Z");
        }

        return source;
    }

    private static void appendReplaced(MutableText result, Text source, String target, String replacement) {
        TextContent content = source.getContent();
        Style style = source.getStyle();
        if (content instanceof Literal literal) {
            Pattern pattern = Pattern.compile(Pattern.quote(target), 2);
            String string = pattern.matcher(literal.string()).replaceAll(replacement);
            result.append(Text.literal(string).setStyle(style));
        }

        for (Text source2 : source.getSiblings()) {
            appendReplaced(result, source2, target, replacement);
        }
    }
}
