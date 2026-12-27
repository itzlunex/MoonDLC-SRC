package us.m0vy.moondlc.m0vyguard;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import javax.annotation.Nonnull;
import us.movy.moondlc.Moondlc;

public final class Cls_681 {
    private static Cls_474 Cls_023 = Cls_474.id_8213;
    private static Cls_474 id_0924 = Cls_474.id_8213;
    private static Map<String, String> id_8470 = new java.util.concurrent.ConcurrentHashMap<>();
    private static final int id_9171 = -953887808;
    private static final int id_10229 = -1787714662;

    private Cls_681() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void id_5994() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        String var0 = "/assets/" + Moondlc.id_2669 + "/lang/" + id_9035(id_0924) + ".lang";

        try {
            InputStream var1 = Cls_681.class.getResourceAsStream(var0);
            if (var1 == null) {
                id_8470.clear();
                return;
            }

            id_8470.clear();
            BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8));
            int var3 = 0;

            String var4;
            while ((var4 = var2.readLine()) != null) {
                var3++;
                var4 = id_10234(var4).trim();
                if (!var4.isEmpty()) {
                    id_10235(var4, var3, var0);
                }
            }

            var2.close();
            var1.close();
        } catch (IOException var7) {
            throw new RuntimeException("Failed to load translations for language: " + id_0924.getCode(), var7);
        }
    }

    public static String id_3153(String var0, Object... var1) {
        String var2 = id_8470.getOrDefault(var0, id_10236(var0, var0));
        return String.format(var2, var1);
    }

    private static int id_0296(int var0) {
        return Integer.reverse(var0);
    }

    private static boolean id_3054(String var0, Object var1) {
        return var0.equals(var1);
    }

    public static String id_1398(String var0) {
        return id_8470.getOrDefault(var0, id_10237(var0, var0));
    }

    public static Cls_474 id_5606() {
        return id_0924;
    }

    private static String id_10238(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_2124(String var0, String var1) {
        if (id_0924 == Cls_474.Cls_259) {
            String var2 = var0;
            int var3 = -1;
            switch (var2.hashCode()) {
                case -2112643119:
                    if (var2.equals("modules.settings.potion_combiner.potion.strength_speed")) {
                        var3 = 30;
                    }
                    break;
                case -1762542654:
                    if (id_10240(var2, "modules.settings.crop_farm.crop.nether_wart")) {
                        var3 = 13;
                    }
                    break;
                case -1739732522:
                    if (var2.equals("modules.descriptions.auto_farm")) {
                        var3 = 0;
                    }
                    break;
                case -1599767787:
                    if (var2.equals("modules.settings.auto_farm.modes.potion_combiner")) {
                        var3 = 5;
                    }
                    break;
                case -1568945744:
                    if (var2.equals("modules.settings.auto_farm.modes.apple")) {
                        var3 = 2;
                    }
                    break;
                case -1565613071:
                    if (var2.equals("modules.settings.potion_combiner.refill_to")) {
                        var3 = 33;
                    }
                    break;
                case -1552114605:
                    if (var2.equals("modules.settings.auto_farm.modes.sword")) {
                        var3 = 3;
                    }
                    break;
                case -1512794295:
                    if (var2.equals("modules.settings.potion_combiner.potion.strength")) {
                        var3 = 28;
                    }
                    break;
                case -1496304935:
                    if (var2.equals("modules.settings.crop_farm.use_hoe")) {
                        var3 = 22;
                    }
                    break;
                case -1402008618:
                    if (var2.equals("modules.settings.crop_farm.crop.wheat")) {
                        var3 = 14;
                    }
                    break;
                case -1337052985:
                    if (var2.equals("modules.settings.crop_farm.action_delay")) {
                        var3 = 26;
                    }
                    break;
                case -1085986244:
                    if (var2.equals(id_9120(id_10241("modules.se", "ttings.aut").concat("o_farm.sword.rel"), "ist_cooldown"))) {
                        var3 = 10;
                    }
                    break;
                case -1078983904:
                    if (var2.equals("modules.settings.potion_combiner.auto_exp")) {
                        var3 = 32;
                    }
                    break;
                case -1001353655:
                    if (var2.equals("modules.settings.auto_sell.relist_cooldown")) {
                        var3 = 36;
                    }
                    break;
                case -973353055:
                    if (var2.equals(
                        id_10100("鞕ꃟ넝䉗劇揱簮ധᶳ⻢㿊적\ud945\ue98d", 1247675417, 1921939336, id_10242(1609966939) ^ 1922431376)
                            .concat("gs.crop_farm")
                            .concat(
                                id_10100(
                                    "\uee73\ud96e좲㯺⬦ᩛփ瓳搀坑䙫",
                                    id_10243(-1034551882, 2),
                                    924505710,
                                    -1473145238
                                )
                            )
                    )) {
                        var3 = 25;
                    }
                    break;
                case -964047363:
                    if (var2.equals("modules.settings.auto_farm.modes.potion")) {
                        var3 = 4;
                    }
                    break;
                case -841108081:
                    if (var2.equals("modules.settings.auto_farm.mode")) {
                        var3 = 1;
                    }
                    break;
                case -468975413:
                    if (var2.equals("modules.settings.auto_farm.apple.bonemeal_delay")) {
                        var3 = 8;
                    }
                    break;
                case -460375423:
                    if (var2.equals("modules.settings.crop_farm.vertical_range")) {
                        var3 = 20;
                    }
                    break;
                case -417461448:
                    if (var2.equals(id_10244("modules.settings.auto_f", "arm.modes.auto_sell"))) {
                        var3 = 6;
                    }
                    break;
                case -328313281:
                    if (var2.equals("modules.settings.potion_combiner.potion.speed")) {
                        var3 = 29;
                    }
                    break;
                case -254117525:
                    if (var2.equals("modules.settings.crop_farm.replant")) {
                        var3 = 21;
                    }
                    break;
                case -251452187:
                    if (var2.equals(
                        "modules.setti"
                            .concat(
                                id_10100(
                                    "\u1a9bⷕ㰈켎\udf88\ueee3\uf12b聫邒ꏬ닒䔊呌擀",
                                    -800470337,
                                    2069575274,
                                    id_4429(1137469581) ^ 422028712
                                )
                            )
                            .concat("sword.craft_all")
                    )) {
                        var3 = 11;
                    }
                    break;
                case 44295417:
                    if (var2.equals("modules.settings.auto_sell.price")) {
                        var3 = 35;
                    }
                    break;
                case 55582662:
                    if (var2.equals("modules.settings.crop_farm.crop.potatoes")) {
                        var3 = 16;
                    }
                    break;
                case 185970791:
                    if (id_3054(
                        var2,
                        "modules.sett"
                            .concat(id_10238("\uedff\udabf쭿㠰⢤ᦖid_10245眈柞咶䖶뉺ꌰ", id_6625(-1892400648) ^ -82604788, 2078027208, -1473145238))
                            .concat("m.scan_radius")
                    )) {
                        var3 = id_3590(-1073741820, 2);
                    }
                    break;
                case 214945481:
                    if (var2.equals("modules.settings.crop_farm.pickup")) {
                        var3 = 23;
                    }
                    break;
                case 220909389:
                    if (var2.equals("modules.settings.potion_combiner.potions")) {
                        var3 = 27;
                    }
                    break;
                case 500634267:
                    if (var2.equals("modules.settings.crop_farm.auto_deposit")) {
                        var3 = 24;
                    }
                    break;
                case 531351679:
                    if (id_10246(var2, "modules.settings.crop_farm.crop.carrots")) {
                        var3 = 15;
                    }
                    break;
                case 880291357:
                    if (Cls_531(var2, "modules.settings.crop_farm.crop")) {
                        var3 = 12;
                    }
                    break;
                case 884403824:
                    if (var2.equals("modules.settings.auto_sell.confirm")) {
                        var3 = 37;
                    }
                    break;
                case 911527335:
                    if (var2.equals("modules.settings.potion_combiner.auto_open")) {
                        var3 = 31;
                    }
                    break;
                case 941839067:
                    if (var2.equals("modules.settings.auto_sell.quantity")) {
                        var3 = 34;
                    }
                    break;
                case 1123850318:
                    if (var2.equals(
                        id_10100(
                            "\ue726큣송㋫∻ፍಒ綔洀幑佹뢲꧶餾詎id_10247풕쐟㕇♡ិÇ瀷態劑䏉덓걕鵽躯￩\uef7c\ud849즉㫀⨊ᭅ瑧斮囮䘠",
                            978150803,
                            914738303,
                            id_0296(1920497852) ^ -1792047068
                        )
                    )) {
                        var3 = 17;
                    }
                    break;
                case 1322927276:
                    if (var2.equals("modules.settings.auto_farm.sword.price")) {
                        var3 = 9;
                    }
                    break;
                case 1334923642:
                    if (var2.equals(
                        id_10100(
                            "ך㊞⍜퀖샆\uf1b0\uee6f齩追벬궄婏䬋篃梳ᥬ㙨⛠ힽ쒇\uf555\ue23a鋊莶끬ꄴ冮亦羝汙ᴁො㫸⭲\ud82a죬了",
                            748776435,
                            id_10248(553376090) ^ -1792857884,
                            -1473145238
                        )
                    )) {
                        var3 = 7;
                    }
                    break;
                case 2072159343:
                    if (var2.equals("modules.settings.crop_farm.crop.sugar_cane")) {
                        var3 = id_10249(4608, 24);
                    }
            }
            return switch (var3) {
                case 0 -> "Объединённый автофарм: яблоки, мечи, зелья, объединение зелий, продажа и культуры";
                case 1 -> "Режим";
                case 2 -> "Фарм яблок";
                case 3 -> "Фарм мечей";
                case 4 -> "Варка зелий";
                case 5 -> "Объединение зелий";
                case 6 -> "Авто-продажа";
                case 7 -> "Фарм культур";
                case 8 -> "Задержка костной муки";
                case 9 -> "Цена продажи";
                case 10 -> "КД перевыставления";
                case 11 -> "Крафтить всё сразу";
                case 12 -> "Культура";
                case 13 -> "Адский нарост";
                case 14 -> "Пшеница";
                case 15 -> "Морковь";
                case 16 -> "Картофель";
                case 17 -> "Свёкла";
                case 18 -> "Тростник";
                case 19 -> "Радиус сканирования";
                case 20 -> "Вертикальный диапазон";
                case 21 -> "Засаживать обратно";
                case 22 -> "Собирать мотыгой";
                case 23 -> "Подбирать дроп";
                case 24 -> "Складывать в сундук";
                case 25 -> "Подсвечивать цель";
                case 26 -> "Задержка действий";
                case 27 -> "Зелья";
                case 28 -> "Зелье силы";
                case 29 -> "Зелье скорости";
                case 30 -> "Сила 3 + Скорость 3";
                case 31 -> "Авто открытие наковальни";
                case 32 -> "Авто бутылочки опыта";
                case 33 -> "Пополнять опыт до";
                case 34 -> "Количество";
                case 35 -> "Цена";
                case 36 -> "КД перевыставления";
                case 37 -> "Подтверждать продажу";
                default -> var1;
            };
        } else {
            return var1;
        }
    }

    private static String id_1568(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static int id_6625(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_3170(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10100(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1479434860 ^ var2 - var5) + id_10229, 7) ^ id_9171 + var5 * 1389433031);
        }

        return new String(var4);
    }

    private static int id_4429(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_10250(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_7546(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_9120(String var0, String var1) {
        return var0.concat(var1);
    }

    public static String id_10251(String var0) {
        return id_8470.getOrDefault(var0, id_2124(var0, " "));
    }

    public static void id_10252(@Nonnull Cls_474 var0) {
        id_0924 = var0;
        id_5994();
    }

    private static boolean id_10240(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String id_10253(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10254(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10255(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10241(String var0, String var1) {
        return var0.concat(var1);
    }

    private static int id_10249(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10256(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10257(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10258(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_9035(Cls_474 var0) {
        return var0.getCode();
    }

    private static void id_10235(String var0, int var1, String var2) {
        int var3 = var0.indexOf(61);
        if (var3 == -1) {
            Moondlc.id_0872.warn("Warning: Invalid line format at line {} in {}: {}", new Object[]{var1, var2, var0});
        } else {
            String var4 = var0.substring(0, var3).trim();
            String var5 = var0.substring(var3 + 1).trim();
            if (var4.isEmpty()) {
                Moondlc.id_0872.warn("Warning: Empty key at line {} in {}", var1, var2);
            } else {
                id_8470.put(var4, var5);
            }
        }
    }

    private static String id_10234(String var0) {
        int var1 = var0.indexOf("#");
        return var1 != -1 ? var0.substring(0, var1) : var0;
    }

    private static String id_10237(String var0, String var1) {
        return id_2124(var0, var1);
    }

    private static String id_10259(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10236(String var0, String var1) {
        return id_2124(var0, var1);
    }

    private static String id_10244(String var0, String var1) {
        return var0.concat(var1);
    }

    private static boolean Cls_531(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static int id_3590(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_10242(int var0) {
        return Integer.reverse(var0);
    }

    private static String[] id_10239(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_10246(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static int id_10243(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10260(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static int id_10248(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_10261(String var0, int var1, int var2, int var3) {
        return id_10100(var0, var1, var2, var3);
    }

    private static String[] owdr15nykww(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
