package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.class_2561;

public class Cls_453 {
    private static final int Cls_799 = 815790446;
    private static final int id_7860 = -618345840;

    private static boolean Cls_390(Cls_815 var0, String var1) {
        return var0.id_0150(var1);
    }

    private static class_2561 id_3424(String var0) {
        return class_2561.method_30163(var0);
    }

    private void id_4403(Cls_041 var1) {
        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)id_7861(var1).get(1);
        Cls_815 var4 = Cls_815.id_7862();
        switch (var2.toLowerCase()) {
            case "add":
                if (var3 == null || var3.isBlank()) {
                    id_0847.id_0850(
                        class_2561.method_30163(
                            id_5767("莪ᗣ騹⺀닅㼾질城ᰲ遲id_7863素\uf778懚\ude50䩤", 323168525, id_7168(-1812071750) ^ -2000315490, -852046447)
                                .concat(" player name")
                        )
                    );
                    return;
                }

                if (Cls_390(var4, var3)) {
                    id_0847.id_0848(class_2561.method_30163("Player is already in the staff list."));
                } else {
                    id_7864(var4, var3);
                    id_0847.id_0848(class_2561.method_30163(var3 + " added to the staff list."));
                }
                break;
            case "remove":
            case "del":
            case "delete":
                if (var3 == null || var3.isBlank()) {
                    id_0847.id_0850(id_7865("Please specify a player name"));
                    return;
                }

                if (!id_7866(var4, var3)) {
                    id_0847.id_0850(
                        id_7867(
                            id_7868(
                                "ꐤ㑭릳༖镝ᚧ\ue246繝쮣䇭\udb0a겡\u20ff衘㖐ꏯ⤄튘䛬쩿羜\ueded朳Ⴣ賏㰽끻⟑\udd26༽髂☒뉧㧕䍜",
                                1139641633,
                                id_7869(131561445) ^ -1532806212,
                                -852046447
                            )
                        )
                    );
                } else {
                    id_7870(var4, var3);
                    id_7871(id_3424(var3 + " removed from the staff list."));
                }
                break;
            case "clear":
                var4.Cls_534();
                id_0847.id_0848(
                    class_2561.method_30163(
                        id_5767("᮷跥ร몙⋎꽥嶚쏊琯\uf87d", -1189783925, 1776168297, id_7872(919441869, 24))
                            .concat(" cleared.")
                    )
                );
                break;
            case "list":
                List var7 = var4.id_4068();
                if (var7.isEmpty()) {
                    id_7873(class_2561.method_30163("Staff list is empty."));
                } else {
                    id_0847.id_0848(class_2561.method_30163("Staff list: " + String.join(", ", var7)));
                }
        }
    }

    private static int id_7872(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public Cls_046 id_6082() {
        return id_7874(
            Cls_104.id_0856(
                id_5767("᧶辄B듸Ⴏ鵗", id_5267(1698399303) ^ -497101181, -1881531405, 839206823),
                this::id_7875
            )
        );
    }

    private static int id_5267(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_7642(String var0, int var1, int var2, int var3) {
        return id_5767(var0, var1, var2, var3);
    }

    private static Cls_046 id_7874(Cls_104 var0) {
        return var0.id_0839();
    }

    private static void id_7876(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static int id_7869(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_7864(Cls_815 var0, String var1) {
        var0.id_3367(var1);
    }

    private static void id_7871(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static boolean id_7870(Cls_815 var0, String var1) {
        return var0.id_5898(var1);
    }

    private static void id_7873(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static String id_7877(String var0, int var1, int var2, int var3) {
        return id_5767(var0, var1, var2, var3);
    }

    private static class_2561 id_7865(String var0) {
        return class_2561.method_30163(var0);
    }

    private static List id_7861(Cls_041 var0) {
        return var0.arguments();
    }

    private static int id_7168(int var0) {
        return Integer.reverse(var0);
    }

    private static class_2561 id_7867(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String id_7878(String var0, int var1, int var2, int var3) {
        return id_5767(var0, var1, var2, var3);
    }

    private static String id_7868(String var0, int var1, int var2, int var3) {
        return id_5767(var0, var1, var2, var3);
    }

    private static String id_7880(String var0, int var1, int var2, int var3) {
        return id_5767(var0, var1, var2, var3);
    }

    private static boolean id_7866(Cls_815 var0, String var1) {
        return var0.id_0150(var1);
    }

    private static void id_7881(Cls_142 var0) {
        String[] var10001 = new String[6];
        var10001[0] = "add";
        var10001[1] = "remove";
        var10001[2] = "del";
        var10001[3] = "delete";
        var10001[4] = "clear";
        var10001[5] = "list";
        var0.id_0831(var10001);
    }

    private static String id_5767(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1303543007 ^ var2 - var5) + id_7860, 24) ^ Cls_799 + var5 * -64785235);
        }

        return new String(var4);
    }

    private void id_7875(Cls_104 var1) {
        var1.VehicleBoostModule("staff", "lohi").WaypointsModule("Controls the staff list").id_0854("action", Cls_453::id_7881).id_0854("player", Cls_453::id_7876).id_0855(this::id_4403);
    }

    private static String[] ptac1csh5jp(String var0) {
        return var0.split("\u0003\u0012", -1);
    }
}
