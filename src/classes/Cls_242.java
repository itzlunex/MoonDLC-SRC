package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.Session.AccountType;
import us.movy.moondlc.Moondlc;

@Cls_399(name = "client")
public class Cls_242 extends Cls_141 implements Cls_412 {
    private static final int id_4936 = -864217575;
    private static final int id_4937 = 447359761;

    private static String id_4940(Cls_410 var0) {
        return var0.name();
    }

    @Override
    public void id_2787() {
        JsonObject var1 = new JsonObject();
        var1.addProperty(
            id_4941("\u1978┫懃궎\ue824㓱炃뽑", id_4942(1272249002) ^ 325877587, 493918593, 166909948), mc.getSession().getUsername()
        );
        id_4943(
            var1,
            id_4944("淓冚ᕩ\ud93b鲅", -795119245, 573295417, id_4945(-127849595) ^ -1473883677),
            id_4940(Moondlc.getInstance().getThemeManager().id_2364())
        );
        var1.addProperty(
            id_4941("舥빲瀞㛂獻꾰", id_4946(-66389740, 3), 1056377874, 166909948),
            id_4947(id_4948(Moondlc.getInstance()))
        );
        var1.add("hudElements", id_4949(this));
        var1.add("colorPickerPresets", this.id_4950());
        String var2 = Cls_067.id_0873().id_1378();
        if (var2 != null) {
            id_4951(var1, "lastConfig", var2);
        }

        try {
            FileWriter var3 = new FileWriter(this.id_2781);

            try {
                var3.write(id_4078(Cls_586.id_4952, var1));
            } catch (Throwable var9) {
                try {
                    var3.close();
                } catch (Throwable var8) {
                    var9.addSuppressed(var8);
                }

                throw var9;
            }

            id_4953(var3);
        } catch (Exception var10) {
            var10.printStackTrace();
        }
    }

    @Override
    public void id_1431() {
        try {
            if (!Cls_834.id_0021()) {
                Cls_834.id_0022();
            }

            try (FileReader var1 = new FileReader(this.id_2786())) {
                JsonObject var2 = (JsonObject)Cls_586.id_4952.fromJson(var1, JsonObject.class);
                if (var2.has("username")) {
                    String var3 = id_4954(var2, "username").getAsString();
                    new Session(var3, UUID.randomUUID(), "", Optional.empty(), Optional.empty(), AccountType.MOJANG);
                }

                if (id_4955(var2, "theme")) {
                    String var11 = var2.get("theme").getAsString();

                    try {
                        Cls_410 var4 = id_4956(var11);
                        Moondlc.getInstance().getThemeManager().id_2503(var4);
                    } catch (IllegalArgumentException var8) {
                        id_4088(Moondlc.getInstance()).id_2503(Cls_410.id_0523);
                    }
                }

                if (var2.has("prefix")) {
                    id_4957(Moondlc.getInstance()).id_4958(var2.get("prefix").getAsString());
                }

                if (var2.has("colorPickerPresets")) {
                    this.id_4959(var2.getAsJsonArray("colorPickerPresets"));
                }

                if (id_4960(var2, id_4941("첰\uf0e8됄硙㷘\ue12eꕑ檃⸺퉮", id_4961(1588982511, 9), 303060025, 1054870821))) {
                    String var12 = var2.get(
                            id_4962("歚圂Ꮾ\udfb3騲䛄ʻ쵩觐疄", 1641882865, -1179003893, id_4963(-1207744177, 26))
                        )
                        .getAsString();
                    if (Cls_067.id_0873().id_1375(var12)) {
                        Cls_067.id_0873().id_0874(var12);
                    }
                }
            }
        } catch (Exception var10) {
            var10.printStackTrace();
        }
    }

    private static String id_4964(String var0, int var1, int var2, int var3) {
        return id_4941(var0, var1, var2, var3);
    }

    private static int id_4961(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_4960(JsonObject var0, String var1) {
        return var0.has(var1);
    }

    private static String id_4965(String var0, int var1, int var2, int var3) {
        return id_4941(var0, var1, var2, var3);
    }

    private static int id_4963(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_4945(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_4944(String var0, int var1, int var2, int var3) {
        return id_4941(var0, var1, var2, var3);
    }

    private static void id_4943(JsonObject var0, String var1, String var2) {
        var0.addProperty(var1, var2);
    }

    private static String id_4967(String var0, int var1, int var2, int var3) {
        return id_4941(var0, var1, var2, var3);
    }

    private static int id_4942(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_4968(String var0, int var1, int var2, int var3) {
        return id_4941(var0, var1, var2, var3);
    }

    private JsonArray id_4969() {
        return new JsonArray();
    }

    private static void id_4951(JsonObject var0, String var1, String var2) {
        var0.addProperty(var1, var2);
    }

    private static String id_4962(String var0, int var1, int var2, int var3) {
        return id_4941(var0, var1, var2, var3);
    }

    private static String[] cw7uilqkdv(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_4947(Cls_812 var0) {
        return var0.id_4970();
    }

    private static Cls_476 id_4088(Moondlc var0) {
        return var0.getThemeManager();
    }

    private static String[] AntiBotModule(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_4953(FileWriter var0) {
        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }

    private static JsonElement id_4954(JsonObject var0, String var1) {
        return var0.get(var1);
    }

    private JsonArray id_4950() {
        return new JsonArray();
    }

    private static int id_4946(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private void id_4959(JsonArray var1) {
    }

    private static Cls_812 id_4957(Moondlc var0) {
        return var0.getCommandManager();
    }

    private static JsonArray id_4949(Cls_242 var0) {
        return var0.id_4969();
    }

    private static String id_4941(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1598357444 ^ var2 ^ var5 * 1581990853 ^ id_4936, 4) ^ id_4937);
        }

        return new String(var4);
    }

    private static String id_4078(Gson var0, JsonElement var1) {
        return var0.toJson(var1);
    }

    private static Cls_812 id_4948(Moondlc var0) {
        return var0.getCommandManager();
    }

    private static boolean id_4955(JsonObject var0, String var1) {
        return var0.has(var1);
    }

    private static Cls_410 id_4956(String var0) {
        return Cls_410.valueOf(var0);
    }
}
