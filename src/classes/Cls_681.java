package us.m0vy.moondlc.m0vyguard;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import us.movy.moondlc.Moondlc;

public final class Cls_681 {
    private static Cls_474 Cls_023 = Cls_474.id_8213;
    private static Cls_474 id_0924 = Cls_474.id_8213;
    private static Map<String, String> id_8470 = new java.util.concurrent.ConcurrentHashMap<>();
    private static final int id_9171 = -953887808;
    private static final int id_10229 = -1787714662;
    private static final int id_2478 = -1951059534;
    private static final int id_10230 = -2098530969;
    private static final int q99h4m9t9m = 254304800;
    private static final int pve7wk6a2r = 1159285574;

    private Cls_681() {
        throw new UnsupportedOperationException("This is a utility class".concat(" and cannot be instantiated"));
    }



    public static void id_5994() {
        int var5 = 904904599;
        var5 = Integer.rotateLeft(var5 * 312946689, 26) ^ -332576492;
        int var6 = var5 ^ -1421664262;
        if ((var6 ^ var5) != -1421664262) {
            int var10000 = (-1632853907 ^ var5) - 242230949;
        }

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
        int var3 = 1208016786;
        var3 = Integer.rotateLeft(var3 * 663464825, 23) ^ 198652133;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 22);
        int var4 = var3 ^ -14128625;
        if ((var4 ^ var3) != -14128625) {
            int var10000 = (-1222068835 ^ var3) - -804645371;
        }

        String var2 = id_8470.getOrDefault(var0, id_10236(var0, var0));
        return String.format(var2, var1);
    }

    private static int id_0296(int var0) {
        int var1 = Cls_273.id_5318(852368246);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -965539976;
        if ((var2 ^ var1) != -965539976) {
            int var10000 = Integer.rotateRight(-188933106 ^ var1, 17) - -1488714515;
        }

        return Integer.reverse(var0);
    }

    private static boolean id_3054(String var0, Object var1) {
        int var2 = -1182398812;
        var2 = Integer.rotateLeft(var2 * 1400945319, 14) ^ 1899344684;
        int var3 = var2 ^ -985741079;
        if ((var3 ^ var2) != -985741079) {
            int var10000 = (2092486221 ^ var2) + -854202542;
        }

        return var0.equals(var1);
    }

    public static String id_1398(String var0) {
        int var1 = 1078508637;
        var1 = Integer.rotateLeft(var1 * 2083386275, 12) ^ 769159629;
        int var2 = var1 ^ -2073567842;
        if ((var2 ^ var1) != -2073567842) {
            int var10000 = (-1003527741 ^ var1) + 1720869279;
        }

        return id_8470.getOrDefault(var0, id_10237(var0, var0));
    }

    public static Cls_474 id_5606() {
        int var0 = 506909521;
        var0 = Integer.rotateLeft(var0 * 670514999, 5) ^ 249792225;
        int var1 = var0 ^ -382121976;
        if ((var1 ^ var0) != -382121976) {
            int var10000 = (-149972135 ^ var0) - -164624464;
        }

        return id_0924;
    }

    private static String id_10238(String var0, int var1, int var2, int var3) {
        int var4 = Cls_273.id_5318(1332416032);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 26);
        int var5 = var4 ^ 501663796;
        if ((var5 ^ var4) != 501663796) {
            int var10000 = (Integer.rotateLeft(1385022996 ^ var4, 13) - 59284391) * 1385022997;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static CallSite id_10190(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1297696189;
            var15 = Integer.rotateLeft(var15 * -640454775, 17) ^ 1078263918;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            var15 = Integer.rotateRight(var4 ^ var15, 2);
            int var16 = var15 ^ -1131668837;
            if ((var16 ^ var15) != -1131668837) {
                int var10000 = (-237674714 ^ var15) - -625388605;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_2478 ^ var1.hashCode() ^ var5 + id_10230 ^ var8 * -73994289 ^ id_2478, 13) ^ id_10230);
            }

            String[] var9 = id_10239(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String id_2124(String var0, String var1) {
        int var4 = -1856924651;
        var4 = Integer.rotateLeft(var4 * -1680471975, 5) ^ 1522972477;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ 63251743;
        if ((var5 ^ var4) != 63251743) {
            int var10000 = (-1835749110 ^ var4) + -1783294505;
        }

        if (id_0924 == Cls_474.Cls_259) {
            String var2 = var0;
            int var3 = -1;
            switch (var2.hashCode()) {
                case -2112643119:
                    if (var2.equals("modules.sett".concat("ings.potion_").concat("combiner.potion").concat(".strength_speed"))) {
                        var3 = -490031410 + 490031440;
                    }
                    break;
                case -1762542654:
                    if (id_10240(var2, "modules.settings.cr".concat("op_farm.crop.nether_wart"))) {
                        var3 = Integer.reverse(398995517) ^ -1140059163;
                    }
                    break;
                case -1739732522:
                    if (var2.equals("modules.descript".concat("ions.auto_farm"))) {
                        var3 = 0;
                    }
                    break;
                case -1599767787:
                    if (var2.equals("modules.setti".concat("ngs.auto_f").concat("arm.modes.poti").concat("on_combiner"))) {
                        var3 = 5;
                    }
                    break;
                case -1568945744:
                    if (var2.equals("modules.settings.auto_farm.modes.apple")) {
                        var3 = 2;
                    }
                    break;
                case -1565613071:
                    if (var2.equals("modules.setti".concat("ngs.potion_com").concat("biner.refill_to"))) {
                        var3 = -1700638365 + 1700638398;
                    }
                    break;
                case -1552114605:
                    if (var2.equals("modules.settings.auto_farm.modes.sword")) {
                        var3 = 3;
                    }
                    break;
                case -1512794295:
                    if (var2.equals("modules.settings.potion_combiner.potion.strength")) {
                        var3 = Integer.rotateLeft(-397423699 ^ -394802259, 15);
                    }
                    break;
                case -1496304935:
                    if (var2.equals("modules.settings.crop_farm.use_hoe")) {
                        var3 = 979770662 + -979770640;
                    }
                    break;
                case -1402008618:
                    if (var2.equals("modules.setti".concat("ngs.crop_f").concat("arm.crop.wheat"))) {
                        var3 = 41361150 - 41361136;
                    }
                    break;
                case -1337052985:
                    if (var2.equals("modules.set".concat("tings.crop_farm").concat(".action_delay"))) {
                        var3 = 1975022624 + -1975022598;
                    }
                    break;
                case -1085986244:
                    if (var2.equals(id_9120(id_10241("modules.se", "ttings.aut").concat("o_farm.sword.rel"), "ist_cooldown"))) {
                        var3 = 72058954 + -72058944;
                    }
                    break;
                case -1078983904:
                    if (var2.equals("modules.setti".concat("ngs.potion_c").concat("ombiner.auto_exp"))) {
                        var3 = Integer.rotateLeft(1154630653 ^ 1154630652, 5);
                    }
                    break;
                case -1001353655:
                    if (var2.equals("modules.settings.auto_sell.relist_cooldown")) {
                        var3 = Integer.reverse(-1231349070) ^ 1297668425;
                    }
                    break;
                case -973353055:
                    if (var2.equals(
                        id_10100("鞕ꃟ넝䉗劇揱簮ധᶳ⻢㿊적\ud945\ue98d", Integer.rotateLeft(1683595774 ^ -203905108, 26), 879175416 + 1042763920, id_10242(1609966939) ^ 1922431376)
                            .concat("gs.crop_farm")
                            .concat(
                                id_10100(
                                    "\uee73\ud96e좲㯺⬦ᩛփ瓳搀坑䙫",
                                    id_10243(-1333530925 ^ 1926632293, 2),
                                    1806187176 ^ 1555229894,
                                    Integer.rotateLeft(-1111004352 ^ 2074001888, 22)
                                )
                            )
                    )) {
                        var3 = Integer.rotateLeft(-2133993626 ^ -2133995930, 24);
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
                        var3 = 175020672 ^ 175020680;
                    }
                    break;
                case -460375423:
                    if (var2.equals("modules.settings.crop_farm.vertical_range")) {
                        var3 = 1843579457 + -1843579437;
                    }
                    break;
                case -417461448:
                    if (var2.equals(id_10244("modules.settings.auto_f", "arm.modes.auto_sell"))) {
                        var3 = -877699363 + 877699369;
                    }
                    break;
                case -328313281:
                    if (var2.equals("modules.settings.potion_combiner.potion.speed")) {
                        var3 = 1714107786 - 1714107757;
                    }
                    break;
                case -254117525:
                    if (var2.equals("modules.settings.crop_farm.replant")) {
                        var3 = -266113358 - -266113379;
                    }
                    break;
                case -251452187:
                    if (var2.equals(
                        "modules.setti"
                            .concat(
                                id_10100(
                                    "\u1a9bⷕ㰈켎\udf88\ueee3\uf12b聫邒ꏬ닒䔊呌擀",
                                    -1001786054 ^ 335560581,
                                    Integer.reverse(-104449009) ^ -1956162059,
                                    id_4429(1137469581) ^ 422028712
                                )
                            )
                            .concat("sword.craft_all")
                    )) {
                        var3 = -794899724 - -794899735;
                    }
                    break;
                case 44295417:
                    if (var2.equals("modules.settings.auto_sell.price")) {
                        var3 = -1851115588 - -1851115623;
                    }
                    break;
                case 55582662:
                    if (var2.equals("modules.settings.c".concat("rop_farm.crop.potatoes"))) {
                        var3 = 288227742 + -288227726;
                    }
                    break;
                case 185970791:
                    if (id_3054(
                        var2,
                        "modules.sett"
                            .concat(id_10238("\uedff\udabf쭿㠰⢤ᦖid_10245眈柞咶䖶뉺ꌰ", id_6625(-1892400648) ^ -82604788, -74352974 - 2142587114, 573319588 ^ -1977761842))
                            .concat("m.scan_radius")
                    )) {
                        var3 = id_3590(-2001487068 ^ 1219738400, 2);
                    }
                    break;
                case 214945481:
                    if (var2.equals("modules.settings.crop_farm.pickup")) {
                        var3 = -986393190 ^ -986393203;
                    }
                    break;
                case 220909389:
                    if (var2.equals("modules.sett".concat("ings.potion_comb").concat("iner.potions"))) {
                        var3 = 1863235692 + -1863235665;
                    }
                    break;
                case 500634267:
                    if (var2.equals("modules.settings.crop_farm.auto_deposit")) {
                        var3 = -1950481730 + 1950481754;
                    }
                    break;
                case 531351679:
                    if (id_10246(var2, "modules.settings.crop_farm.crop.carrots")) {
                        var3 = -1621989266 + 1621989281;
                    }
                    break;
                case 880291357:
                    if (Cls_531(var2, "modules.settings.crop_farm.crop")) {
                        var3 = Integer.rotateLeft(-262807171 ^ -263331459, 15);
                    }
                    break;
                case 884403824:
                    if (var2.equals("modules.settings.auto_sell.confirm")) {
                        var3 = Integer.rotateLeft(1380292045 ^ 306550212, 2);
                    }
                    break;
                case 911527335:
                    if (var2.equals("modules.settings.potion_combiner.auto_open")) {
                        var3 = Integer.rotateLeft(-207383577 ^ -207381401, 25);
                    }
                    break;
                case 941839067:
                    if (var2.equals("modules.settings.auto_sell.quantity")) {
                        var3 = Integer.reverse(186510837) ^ -1346914062;
                    }
                    break;
                case 1123850318:
                    if (var2.equals(
                        id_10100(
                            "\ue726큣송㋫∻ፍಒ綔洀幑佹뢲꧶餾詎id_10247풕쐟㕇♡ិÇ瀷態劑䏉덓걕鵽躯￩\uef7c\ud849즉㫀⨊ᭅ瑧斮囮䘠",
                            -653721983 + 1631872786,
                            1979144384 - 1064406081,
                            id_0296(1920497852) ^ -1792047068
                        )
                    )) {
                        var3 = -1986949246 - -1986949263;
                    }
                    break;
                case 1322927276:
                    if (var2.equals("modules.sett".concat("ings.auto_fa").concat("rm.sword.price"))) {
                        var3 = Integer.reverse(1078590269) ^ -1126198773;
                    }
                    break;
                case 1334923642:
                    if (var2.equals(
                        id_10100(
                            "ך㊞⍜퀖샆\uf1b0\uee6f齩追벬궄婏䬋篃梳ᥬ㙨⛠ힽ쒇\uf555\ue23a鋊莶끬ꄴ冮亦羝汙ᴁො㫸⭲\ud82a죬了",
                            202371914 + 546404521,
                            id_10248(553376090) ^ -1792857884,
                            Integer.rotateLeft(637903962 ^ -1334899605, 16)
                        )
                    )) {
                        var3 = 670165134 + -670165127;
                    }
                    break;
                case 2072159343:
                    if (var2.equals("modules.sett".concat("ings.crop_farm").concat(".crop.sugar_cane"))) {
                        var3 = id_10249(-1685922503 ^ -1685926087, 24);
                    }
            }
            return switch (var3) {
                case 0 -> "ĐžĐ±ŃŠĐµĐ´Đ¸Đ˝Ń‘Đ˝Đ˝Ń‹Đą Đ°Đ˛Ń‚ĐľŃ„Đ°Ń€ĐĽ: ŃŹĐ±Đ»ĐľĐşĐ¸, ĐĽĐµŃ‡Đ¸, Đ·ĐµĐ»ŃŚŃŹ, ĐľĐ±ŃŠĐµĐ´Đ¸Đ˝ĐµĐ˝Đ¸Đµ Đ·ĐµĐ»Đ¸Đą, ĐżŃ€ĐľĐ´Đ°Đ¶Đ° Đ¸ ĐşŃ\u0083Đ»ŃŚŃ‚Ń\u0083Ń€Ń‹";
                case 1 -> "Đ ĐµĐ¶Đ¸ĐĽ";
                case 2 -> "Đ¤Đ°Ń€ĐĽ ŃŹĐ±Đ»ĐľĐş";
                case 3 -> "Đ¤Đ°Ń€ĐĽ ĐĽĐµŃ‡ĐµĐą";
                case 4 -> "Đ’Đ°Ń€ĐşĐ° ".concat("Đ·ĐµĐ»Đ¸Đą");
                case 5 -> "ĐžĐ±ŃŠĐµĐ´Đ¸Đ˝ĐµĐ˝Đ¸Đµ Đ·ĐµĐ»Đ¸Đą";
                case 6 -> "Đ\u0090Đ˛Ń‚Đľ-Đż".concat("Ń€ĐľĐ´Đ°Đ¶Đ°");
                case 7 -> "Đ¤Đ°Ń€ĐĽ ĐşŃ\u0083Đ»ŃŚŃ‚Ń\u0083Ń€";
                case 8 -> "Đ—Đ°Đ´ĐµŃ€Đ".concat("¶ĐşĐ° ĐşĐľŃ\u0081Ń").concat("‚Đ˝ĐľĐą ĐĽŃ\u0083ĐşĐ¸");
                case 9 -> "Đ¦ĐµĐ˝Đ° ĐżŃ€ĐľĐ´Đ°Đ¶Đ¸";
                case 10 -> "ĐšĐ” ĐżĐµŃ€ĐµĐ˛Ń‹Ń\u0081".concat("Ń‚Đ°Đ˛Đ»ĐµĐ˝Đ¸ŃŹ");
                case 11 -> "ĐšŃ€Đ°Ń„Ń‚Đ¸Ń‚ŃŚ Đ˛Ń\u0081Ń‘ Ń\u0081Ń€Đ°Đ·Ń\u0083";
                case 12 -> "ĐšŃ\u0083Đ»ŃŚ".concat("Ń‚Ń\u0083Ń€Đ°");
                case 13 -> "Đ\u0090Đ´Ń\u0081ĐşĐ¸Đą Đ".concat("˝Đ°Ń€ĐľŃ\u0081Ń‚");
                case 14 -> "ĐźŃ\u0088ĐµĐ˝".concat("Đ¸Ń†Đ°");
                case 15 -> "ĐśĐľŃ€Đş".concat("ĐľĐ˛ŃŚ");
                case 16 -> "ĐšĐ°Ń€Ń‚Đ".concat("ľŃ„ĐµĐ»ŃŚ");
                case 17 -> "ĐˇĐ˛Ń‘ĐşĐ»Đ°";
                case 18 -> "Đ˘Ń€ĐľŃ\u0081Ń‚".concat("Đ˝Đ¸Đş");
                case 19 -> "Đ Đ°Đ´Đ¸Ń\u0083Ń\u0081 Ń\u0081ĐşĐ°Đ˝Đ¸Ń€ĐľĐ˛Đ°Đ˝Đ¸ŃŹ";
                case 20 -> "Đ’ĐµŃ€Ń‚Đ¸Đ".concat("şĐ°Đ»ŃŚĐ˝Ń‹Đą Đ").concat("´Đ¸Đ°ĐżĐ°Đ·ĐľĐ˝");
                case 21 -> "Đ—Đ°Ń\u0081Đ°Đ¶Đ¸Đ˛Đ°Ń".concat("‚ŃŚ ĐľĐ±Ń€Đ°Ń‚Đ˝Đľ");
                case 22 -> "ĐˇĐľĐ±Đ¸Ń€Đ°Ń‚".concat("ŃŚ ĐĽĐľŃ‚Ń‹ĐłĐľĐą");
                case 23 -> "ĐźĐľĐ´Đ±Đ¸Ń€Đ°Ń‚ŃŚ Đ´Ń€ĐľĐż";
                case 24 -> "ĐˇĐşĐ»Đ°Đ´Ń‹Đ˛Đ°Ń‚ŃŚ Đ˛ Ń\u0081Ń\u0083Đ˝Đ´Ń\u0083Đş";
                case 25 -> "ĐźĐľĐ´Ń\u0081Đ˛ĐµŃ‡Đ¸Đ".concat("˛Đ°Ń‚ŃŚ Ń†ĐµĐ»ŃŚ");
                case 26 -> "Đ—Đ°Đ´ĐµŃ€Đ¶Đş".concat("Đ° Đ´ĐµĐąŃ\u0081Ń‚Đ˛Đ¸Đą");
                case 27 -> "Đ—ĐµĐ»ŃŚŃŹ";
                case 28 -> "Đ—ĐµĐ»Ń".concat("ŚĐµ Ń\u0081Đ¸Đ»Ń‹");
                case 29 -> "Đ—ĐµĐ»ŃŚĐµ Ń\u0081ĐşĐľŃ€ĐľŃ\u0081Ń‚Đ¸";
                case 30 -> "ĐˇĐ¸Đ»Đ° 3 + ĐˇĐşĐľŃ€ĐľŃ\u0081Ń‚ŃŚ 3";
                case 31 -> "Đ\u0090Đ˛Ń‚Đľ ĐľŃ‚ĐşŃ".concat("€Ń‹Ń‚Đ¸Đµ Đ˝Đ").concat("°ĐşĐľĐ˛Đ°Đ»ŃŚĐ˝Đ¸");
                case 32 -> "Đ\u0090Đ˛Ń‚Đľ Đ±Ń\u0083Ń‚Ń‹Đ»ĐľŃ‡ĐşĐ¸ ĐľĐżŃ‹Ń‚Đ°";
                case 33 -> "ĐźĐľĐżĐľĐ»Đ˝ŃŹŃ‚Ń".concat("Ś ĐľĐżŃ‹Ń‚ Đ´Đľ");
                case 34 -> "ĐšĐľĐ»Đ¸Ń‡ĐµŃ\u0081Ń‚Đ˛Đľ";
                case 35 -> "Đ¦ĐµĐ˝Đ°";
                case 36 -> "ĐšĐ” ĐżĐµŃ€ĐµĐ˛Ń‹Ń\u0081Ń‚Đ°Đ˛Đ»ĐµĐ˝Đ¸ŃŹ";
                case 37 -> "ĐźĐľĐ´Ń‚Đ˛ĐµŃ€Đ¶Đ´Đ°Ń‚ŃŚ ĐżŃ€ĐľĐ´Đ°Đ¶Ń\u0083";
                default -> var1;
            };
        } else {
            return var1;
        }
    }

    private static String id_1568(String var0, int var1, int var2, int var3) {
        int var4 = -1742605780;
        var4 = Integer.rotateLeft(var4 * 644881319, 25) ^ -933610057;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 12);
        int var5 = var4 ^ 419902051;
        if ((var5 ^ var4) != 419902051) {
            int var10000 = (-2128166833 ^ var4) + -613239270;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static int id_6625(int var0) {
        int var1 = -1688481863;
        var1 = Integer.rotateLeft(var1 * -395897417, 8) ^ 1175205508;
        int var2 = var1 ^ 937998548;
        if ((var2 ^ var1) != 937998548) {
            int var10000 = (-1397524627 ^ var1) + 1260560227;
        }

        return Integer.reverse(var0);
    }

    private static String id_3170(String var0, int var1, int var2, int var3) {
        int var4 = 1632337463;
        var4 = Integer.rotateLeft(var4 * -1543627319, 23) ^ -1887908672;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 591258674;
        if ((var5 ^ var4) != 591258674) {
            int var10000 = (1115068933 ^ var4) - -1946998537;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10100(String var0, int var1, int var2, int var3) {
        int var6 = 1896010941;
        var6 = Integer.rotateLeft(var6 * -1967214613, 25) ^ 1194921847;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateLeft(var3 ^ var6, 3);
        int var7 = var6 ^ -659368511;
        if ((var7 ^ var6) != -659368511) {
            int var10000 = (-1448083076 ^ var6) + -861717437;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1479434860 ^ var2 - var5) + id_10229, 7) ^ id_9171 + var5 * 1389433031);
        }

        return new String(var4);
    }

    private static int id_4429(int var0) {
        int var1 = -1453501297;
        var1 = Integer.rotateLeft(var1 * 925145799, 3) ^ 1284531847;
        int var2 = var1 ^ 2111943345;
        if ((var2 ^ var1) != 2111943345) {
            int var10000 = (-725817794 ^ var1) + -1693759218;
        }

        return Integer.reverse(var0);
    }

    private static String id_10250(String var0, int var1, int var2, int var3) {
        int var4 = -613334753;
        var4 = Integer.rotateLeft(var4 * 856663463, 17) ^ 18436135;
        var4 = Integer.rotateRight(var1 ^ var4, 16);
        var4 = var2 ^ var4;
        int var5 = var4 ^ 1298185026;
        if ((var5 ^ var4) != 1298185026) {
            int var10000 = (-1777206691 ^ var4) + -1889198783;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_7546(String var0, int var1, int var2, int var3) {
        int var4 = -547026982;
        var4 = Integer.rotateLeft(var4 * 1789090365, 27) ^ -118133023;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 20);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1745037098;
        if ((var5 ^ var4) != -1745037098) {
            int var10000 = (1218043660 ^ var4) + -1147126287;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_9120(String var0, String var1) {
        int var2 = Cls_273.id_5318(-209427020);
        int var3 = var2 ^ 1446228697;
        if ((var3 ^ var2) != 1446228697) {
            int var10000 = Integer.rotateLeft(-1514678419 ^ var2, 7) - 362853742;
            var10000 = (int)(7423472945962740559L ^ var2 ^ 1139554854184248283L);
        }

        return var0.concat(var1);
    }

    public static String id_10251(String var0) {
        int var1 = 1240317455;
        var1 = Integer.rotateLeft(var1 * 268494875, 14) ^ -594283716;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1533094835;
        if ((var2 ^ var1) != 1533094835) {
            int var10000 = (311203260 ^ var1) + 869267738;
        }

        return id_8470.getOrDefault(var0, id_2124(var0, " "));
    }

    public static void id_10252(@Nonnull Cls_474 var0) {
        int var1 = -1633043542;
        var1 = Integer.rotateLeft(var1 * -1902976923, 7) ^ 703300620;
        int var2 = var1 ^ -1074213082;
        if ((var2 ^ var1) != -1074213082) {
            int var10000 = (558986380 ^ var1) - 1183790818;
        }

        id_0924 = var0;
        id_5994();
    }

    private static boolean id_10240(String var0, Object var1) {
        int var2 = -323216122;
        var2 = Integer.rotateLeft(var2 * -1954515833, 9) ^ -615829616;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 23);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 23);
        int var3 = var2 ^ 656330310;
        if ((var3 ^ var2) != 656330310) {
            int var10000 = (-878521536 ^ var2) + -993192215;
        }

        return var0.equals(var1);
    }

    private static String id_10253(String var0, int var1, int var2, int var3) {
        int var4 = -2057298196;
        var4 = Integer.rotateLeft(var4 * -1872792369, 21) ^ -1527955233;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 14);
        var4 = Integer.rotateRight(var1 ^ var4, 16);
        int var5 = var4 ^ 1629191566;
        if ((var5 ^ var4) != 1629191566) {
            int var10000 = (-461675678 ^ var4) + -2075262510;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10254(String var0, int var1, int var2, int var3) {
        int var4 = Cls_273.id_5318(1712764901);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 7);
        int var5 = var4 ^ 258159980;
        if ((var5 ^ var4) != 258159980) {
            int var10000 = Integer.rotateLeft(1769308809 ^ var4, 16) + -912757294;
            var10000 = (int)(-6068832820584453297L ^ var4 ^ -6622399103588828577L);
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10255(String var0, int var1, int var2, int var3) {
        int var4 = -1857493435;
        var4 = Integer.rotateLeft(var4 * 1035306029, 15) ^ -1923921269;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -2098209337;
        if ((var5 ^ var4) != -2098209337) {
            int var10000 = (329726850 ^ var4) + 804713284;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10241(String var0, String var1) {
        int var2 = 1795430230;
        var2 = Integer.rotateLeft(var2 * 816699365, 24) ^ -830154685;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1495404333;
        if ((var3 ^ var2) != 1495404333) {
            int var10000 = (841357435 ^ var2) - -965266941;
        }

        return var0.concat(var1);
    }

    private static int id_10249(int var0, int var1) {
        int var2 = Cls_273.id_5318(1851953243);
        var2 = Integer.rotateLeft(var0 ^ var2, 3);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1221729133;
        if ((var3 ^ var2) != -1221729133) {
            int var10000 = Integer.rotateLeft(-649104184 ^ var2, 14) + 1425851251;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10256(String var0, int var1, int var2, int var3) {
        int var4 = Cls_273.id_5318(-1463789772);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1339775830;
        if ((var5 ^ var4) != -1339775830) {
            int var10000 = (Integer.rotateRight(417657758 ^ var4, 6) - 135733085) * 417657759;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10257(String var0, int var1, int var2, int var3) {
        int var4 = 2044020650;
        var4 = Integer.rotateLeft(var4 * 1715662819, 23) ^ -783402493;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 28);
        var4 = Integer.rotateLeft(var2 ^ var4, 16);
        int var5 = var4 ^ 602336187;
        if ((var5 ^ var4) != 602336187) {
            int var10000 = (1513335825 ^ var4) + 1809472844;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10258(String var0, int var1, int var2, int var3) {
        int var4 = 1139716634;
        var4 = Integer.rotateLeft(var4 * 2037866311, 11) ^ 893523987;
        var4 = Integer.rotateLeft(var1 ^ var4, 29);
        int var5 = var4 ^ -848714454;
        if ((var5 ^ var4) != -848714454) {
            int var10000 = (-1903749328 ^ var4) - -1734398810;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_9035(Cls_474 var0) {
        int var1 = -164989427;
        var1 = Integer.rotateLeft(var1 * 1839890079, 17) ^ -1446436476;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 918427100;
        if ((var2 ^ var1) != 918427100) {
            int var10000 = (-1064016943 ^ var1) - -408752170;
        }

        return var0.getCode();
    }

    private static void id_10235(String var0, int var1, String var2) {
        int var6 = Cls_273.id_5318(-1607620697);
        int var7 = var6 ^ -153950273;
        if ((var7 ^ var6) != -153950273) {
            int var10000 = (Integer.rotateLeft(1459568664 ^ var6, 13) + -1924767197) * 1459568665;
        }

        int var3 = var0.indexOf(Integer.rotateLeft(304881979 ^ 304882127, 30));
        if (var3 == -1) {
            Moondlc.id_0872.warn("Warning: Invalid ".concat("line format at l").concat("ine {} in {}: {}"), new Object[]{var1, var2, var0});
        } else {
            String var4 = var0.substring(0, var3).trim();
            String var5 = var0.substring(var3 + 1).trim();
            if (var4.isEmpty()) {
                Moondlc.id_0872.warn("Warning: Empty ke".concat("y at line {} in {}"), var1, var2);
            } else {
                id_8470.put(var4, var5);
            }
        }
    }

    private static String id_10234(String var0) {
        int var2 = Cls_273.id_5318(-1132843647);
        int var3 = var2 ^ 1287266192;
        if ((var3 ^ var2) != 1287266192) {
            int var10000 = (Integer.rotateLeft(-255839727 ^ var2, 17) + 732147530) * -255839727;
            var10000 = (int)(3635139562702170959L ^ var2 ^ -4239994900709783244L);
        }

        int var1 = var0.indexOf("#");
        return var1 != -1 ? var0.substring(0, var1) : var0;
    }

    private static String id_10237(String var0, String var1) {
        int var2 = 2014865953;
        var2 = Integer.rotateLeft(var2 * -1155171545, 22) ^ -1277762389;
        int var3 = var2 ^ -1280549421;
        if ((var3 ^ var2) != -1280549421) {
            int var10000 = (-877381646 ^ var2) - -645562636;
        }

        return id_2124(var0, var1);
    }

    private static String id_10259(String var0, int var1, int var2, int var3) {
        int var4 = 2138229429;
        var4 = Integer.rotateLeft(var4 * 653606797, 9) ^ 1533405812;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 13);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1786942241;
        if ((var5 ^ var4) != -1786942241) {
            int var10000 = (-368073110 ^ var4) - -1509464444;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static String id_10236(String var0, String var1) {
        int var2 = -1913831202;
        var2 = Integer.rotateLeft(var2 * 2023231739, 25) ^ 1058583001;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1563313103;
        if ((var3 ^ var2) != -1563313103) {
            int var10000 = (792526063 ^ var2) - -1723182774;
        }

        return id_2124(var0, var1);
    }

    private static String id_10244(String var0, String var1) {
        int var2 = -2105558886;
        var2 = Integer.rotateLeft(var2 * 570278091, 12) ^ 2101309695;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 19);
        int var3 = var2 ^ 230991873;
        if ((var3 ^ var2) != 230991873) {
            int var10000 = (-1883565925 ^ var2) + 1455048594;
        }

        return var0.concat(var1);
    }

    private static boolean Cls_531(String var0, Object var1) {
        int var2 = -781185314;
        var2 = Integer.rotateLeft(var2 * -2081749913, 21) ^ -2088348911;
        int var3 = var2 ^ -943970368;
        if ((var3 ^ var2) != -943970368) {
            int var10000 = (382478622 ^ var2) + -1372844862;
        }

        return var0.equals(var1);
    }

    private static int id_3590(int var0, int var1) {
        int var2 = 1259237024;
        var2 = Integer.rotateLeft(var2 * -1047138577, 19) ^ -1397821002;
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -2086311043;
        if ((var3 ^ var2) != -2086311043) {
            int var10000 = (-928315939 ^ var2) - 1932639887;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_10242(int var0) {
        int var1 = -1124239712;
        var1 = Integer.rotateLeft(var1 * 1903711507, 5) ^ 1514406949;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1233959389;
        if ((var2 ^ var1) != -1233959389) {
            int var10000 = (177090691 ^ var1) + -916718838;
        }

        return Integer.reverse(var0);
    }

    private static String[] id_10239(String var0) {
        int var5 = Cls_273.id_5318(-1753628534);
        int var6 = var5 ^ -15939764;
        if ((var6 ^ var5) != -15939764) {
            int var10000 = Integer.rotateRight(1752500166 ^ var5, 16) - -1433825227;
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

    private static boolean id_10246(String var0, Object var1) {
        int var2 = -206757395;
        var2 = Integer.rotateLeft(var2 * 345659799, 10) ^ 1555825259;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = var2 ^ -1973481663;
        if ((var3 ^ var2) != -1973481663) {
            int var10000 = (2045914796 ^ var2) + 1055437996;
        }

        return var0.equals(var1);
    }

    private static int id_10243(int var0, int var1) {
        int var2 = -1164073573;
        var2 = Integer.rotateLeft(var2 * 51542109, 4) ^ 444280724;
        var2 = Integer.rotateLeft(var0 ^ var2, 28);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 303466137;
        if ((var3 ^ var2) != 303466137) {
            int var10000 = (-1467276542 ^ var2) - -1486806719;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10260(String var0, int var1, int var2, int var3) {
        int var4 = 1808655962;
        var4 = Integer.rotateLeft(var4 * -1960382937, 25) ^ 227273592;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1476022712;
        if ((var5 ^ var4) != -1476022712) {
            int var10000 = (-1010284526 ^ var4) - 1786505194;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static int id_10248(int var0) {
        int var1 = -1630991921;
        var1 = Integer.rotateLeft(var1 * 1288327665, 9) ^ -1023891313;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1489512925;
        if ((var2 ^ var1) != 1489512925) {
            int var10000 = (-973004782 ^ var1) + 1446752342;
        }

        return Integer.reverse(var0);
    }

    private static String id_10261(String var0, int var1, int var2, int var3) {
        int var4 = 69811676;
        var4 = Integer.rotateLeft(var4 * -1575653135, 13) ^ -1124708193;
        var4 = var2 ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1649930279;
        if ((var5 ^ var4) != -1649930279) {
            int var10000 = (-1719586299 ^ var4) + -435041583;
        }

        return id_10100(var0, var1, var2, var3);
    }

    private static CallSite d8gghgr4kip(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ q99h4m9t9m ^ var1.hashCode() ^ var5 + pve7wk6a2r + var8 * -822316791) + q99h4m9t9m) ^ pve7wk6a2r
                );
            }

            String[] var9 = owdr15nykww(new String(var7));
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
