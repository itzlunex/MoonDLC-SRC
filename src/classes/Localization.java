package us.m0vy.moondlc.m0vyguard;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import javax.annotation.Nonnull;
import us.movy.moondlc.Moondlc;

public final class Localization {
    private static Language enUs = Language.EN_US;
    private static Language enUs2 = Language.EN_US;
    private static Map<String, String> translations = new java.util.concurrent.ConcurrentHashMap<>();
    private static final int id_9171 = -953887808;
    private static final int id_10229 = -1787714662;

    private Localization() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void load() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        String text = "/assets/" + Moondlc.NAMESPACE + "/lang/" + enUs2.getCode() + ".lang";

        try {
            InputStream resourceAsStream = Localization.class.getResourceAsStream(text);
            if (resourceAsStream == null) {
                translations.clear();
                return;
            }

            translations.clear();
            BufferedReader reader = new BufferedReader(new InputStreamReader(resourceAsStream, StandardCharsets.UTF_8));
            int var3 = 0;

            String line;
            while ((line = reader.readLine()) != null) {
                var3++;
                line = id_10234(line).trim();
                if (!line.isEmpty()) {
                    id_10235(line, var3, text);
                }
            }

            reader.close();
            resourceAsStream.close();
        } catch (IOException exception) {
            throw new RuntimeException("Failed to load translations for language: " + enUs2.getCode(), exception);
        }
    }

    public static String id_3153(String key, Object... objects) {
        String text = translations.getOrDefault(key, fallback(key, key));
        return String.format(text, objects);
    }

    public static String translate(String key) {
        return translations.getOrDefault(key, fallback(key, key));
    }

    public static Language getLanguage() {
        return enUs2;
    }

    private static String fallback(String key, String defaultValue) {
        if (enUs2 == Language.RU_RU) {
            String key2 = key;
            int var3 = -1;
            switch (key2.hashCode()) {
                case -2112643119:
                    if (key2.equals("modules.settings.potion_combiner.potion.strength_speed")) {
                        var3 = 30;
                    }
                    break;
                case -1762542654:
                    if (key2.equals("modules.settings.crop_farm.crop.nether_wart")) {
                        var3 = 13;
                    }
                    break;
                case -1739732522:
                    if (key2.equals("modules.descriptions.auto_farm")) {
                        var3 = 0;
                    }
                    break;
                case -1599767787:
                    if (key2.equals("modules.settings.auto_farm.modes.potion_combiner")) {
                        var3 = 5;
                    }
                    break;
                case -1568945744:
                    if (key2.equals("modules.settings.auto_farm.modes.apple")) {
                        var3 = 2;
                    }
                    break;
                case -1565613071:
                    if (key2.equals("modules.settings.potion_combiner.refill_to")) {
                        var3 = 33;
                    }
                    break;
                case -1552114605:
                    if (key2.equals("modules.settings.auto_farm.modes.sword")) {
                        var3 = 3;
                    }
                    break;
                case -1512794295:
                    if (key2.equals("modules.settings.potion_combiner.potion.strength")) {
                        var3 = 28;
                    }
                    break;
                case -1496304935:
                    if (key2.equals("modules.settings.crop_farm.use_hoe")) {
                        var3 = 22;
                    }
                    break;
                case -1402008618:
                    if (key2.equals("modules.settings.crop_farm.crop.wheat")) {
                        var3 = 14;
                    }
                    break;
                case -1337052985:
                    if (key2.equals("modules.settings.crop_farm.action_delay")) {
                        var3 = 26;
                    }
                    break;
                case -1085986244:
                    if (key2.equals("modules.settings.auto_farm.sword.relist_cooldown")) {
                        var3 = 10;
                    }
                    break;
                case -1078983904:
                    if (key2.equals("modules.settings.potion_combiner.auto_exp")) {
                        var3 = 32;
                    }
                    break;
                case -1001353655:
                    if (key2.equals("modules.settings.auto_sell.relist_cooldown")) {
                        var3 = 36;
                    }
                    break;
                case -973353055:
                    if (key2.equals(
                        "modules.settings.crop_farm.target_esp"
                    )) {
                        var3 = 25;
                    }
                    break;
                case -964047363:
                    if (key2.equals("modules.settings.auto_farm.modes.potion")) {
                        var3 = 4;
                    }
                    break;
                case -841108081:
                    if (key2.equals("modules.settings.auto_farm.mode")) {
                        var3 = 1;
                    }
                    break;
                case -468975413:
                    if (key2.equals("modules.settings.auto_farm.apple.bonemeal_delay")) {
                        var3 = 8;
                    }
                    break;
                case -460375423:
                    if (key2.equals("modules.settings.crop_farm.vertical_range")) {
                        var3 = 20;
                    }
                    break;
                case -417461448:
                    if (key2.equals("modules.settings.auto_farm.modes.auto_sell")) {
                        var3 = 6;
                    }
                    break;
                case -328313281:
                    if (key2.equals("modules.settings.potion_combiner.potion.speed")) {
                        var3 = 29;
                    }
                    break;
                case -254117525:
                    if (key2.equals("modules.settings.crop_farm.replant")) {
                        var3 = 21;
                    }
                    break;
                case -251452187:
                    if (key2.equals(
                        "modules.settings.auto_farm.sword.craft_all"
                    )) {
                        var3 = 11;
                    }
                    break;
                case 44295417:
                    if (key2.equals("modules.settings.auto_sell.price")) {
                        var3 = 35;
                    }
                    break;
                case 55582662:
                    if (key2.equals("modules.settings.crop_farm.crop.potatoes")) {
                        var3 = 16;
                    }
                    break;
                case 185970791:
                    if (key2.equals("modules.settings.crop_farm.scan_radius")) {
                        var3 = 19;
                    }
                    break;
                case 214945481:
                    if (key2.equals("modules.settings.crop_farm.pickup")) {
                        var3 = 23;
                    }
                    break;
                case 220909389:
                    if (key2.equals("modules.settings.potion_combiner.potions")) {
                        var3 = 27;
                    }
                    break;
                case 500634267:
                    if (key2.equals("modules.settings.crop_farm.auto_deposit")) {
                        var3 = 24;
                    }
                    break;
                case 531351679:
                    if (key2.equals("modules.settings.crop_farm.crop.carrots")) {
                        var3 = 15;
                    }
                    break;
                case 880291357:
                    if (key2.equals("modules.settings.crop_farm.crop")) {
                        var3 = 12;
                    }
                    break;
                case 884403824:
                    if (key2.equals("modules.settings.auto_sell.confirm")) {
                        var3 = 37;
                    }
                    break;
                case 911527335:
                    if (key2.equals("modules.settings.potion_combiner.auto_open")) {
                        var3 = 31;
                    }
                    break;
                case 941839067:
                    if (key2.equals("modules.settings.auto_sell.quantity")) {
                        var3 = 34;
                    }
                    break;
                case 1123850318:
                    if (key2.equals(
                        "modules.settings.crop_farm.crop.beetroots"
                    )) {
                        var3 = 17;
                    }
                    break;
                case 1322927276:
                    if (key2.equals("modules.settings.auto_farm.sword.price")) {
                        var3 = 9;
                    }
                    break;
                case 1334923642:
                    if (key2.equals(
                        "modules.settings.auto_farm.modes.crop"
                    )) {
                        var3 = 7;
                    }
                    break;
                case 2072159343:
                    if (key2.equals("modules.settings.crop_farm.crop.sugar_cane")) {
                        var3 = 18;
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
                default -> defaultValue;
            };
        } else {
            return defaultValue;
        }
    }

    public static String id_10251(String key) {
        return translations.getOrDefault(key, fallback(key, " "));
    }

    public static void id_10252(@Nonnull Language enUs) {
        enUs2 = enUs;
        load();
    }

    private static void id_10235(String line, int var1, String text) {
        int var3 = line.indexOf(61);
        if (var3 == -1) {
            Moondlc.LOGGER.warn("Warning: Invalid line format at line {} in {}: {}", new Object[]{var1, text, line});
        } else {
            String text2 = line.substring(0, var3).trim();
            String text3 = line.substring(var3 + 1).trim();
            if (text2.isEmpty()) {
                Moondlc.LOGGER.warn("Warning: Empty key at line {} in {}", var1, text);
            } else {
                translations.put(text2, text3);
            }
        }
    }

    private static String id_10234(String line) {
        int var1 = line.indexOf("#");
        return var1 != -1 ? line.substring(0, var1) : line;
    }
}
