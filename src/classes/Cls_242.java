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

    @Override
    public void id_2787() {
        JsonObject var1 = new JsonObject();
        var1.addProperty(
            id_4941("\u1978┫懃궎\ue824㓱炃뽑", Integer.reverse(1272249002) ^ 325877587, 493918593, 166909948), mc.getSession().getUsername()
        );
        var1.addProperty(id_4941("淓冚ᕩ\ud93b鲅", -795119245, 573295417, Integer.reverse(-127849595) ^ -1473883677), Moondlc.getInstance().getThemeManager().id_2364().name());
        var1.addProperty(
            id_4941("舥빲瀞㛂獻꾰", Integer.rotateLeft(-66389740, 3), 1056377874, 166909948),
            Moondlc.getInstance().getCommandManager().id_4970()
        );
        var1.add("hudElements", this.id_4969());
        var1.add("colorPickerPresets", this.id_4950());
        String var2 = Cls_067.id_0873().id_1378();
        if (var2 != null) {
            var1.addProperty("lastConfig", var2);
        }

        try {
            FileWriter var3 = new FileWriter(this.id_2781);

            try {
                var3.write(Cls_586.id_4952.toJson(var1));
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
                    String var3 = var2.get("username").getAsString();
                    new Session(var3, UUID.randomUUID(), "", Optional.empty(), Optional.empty(), AccountType.MOJANG);
                }

                if (var2.has("theme")) {
                    String var11 = var2.get("theme").getAsString();

                    try {
                        Cls_410 var4 = Cls_410.valueOf(var11);
                        Moondlc.getInstance().getThemeManager().id_2503(var4);
                    } catch (IllegalArgumentException var8) {
                        Moondlc.getInstance().getThemeManager().id_2503(Cls_410.id_0523);
                    }
                }

                if (var2.has("prefix")) {
                    Moondlc.getInstance().getCommandManager().id_4958(var2.get("prefix").getAsString());
                }

                if (var2.has("colorPickerPresets")) {
                    this.id_4959(var2.getAsJsonArray("colorPickerPresets"));
                }

                if (var2.has(id_4941("첰\uf0e8됄硙㷘\ue12eꕑ檃⸺퉮", Integer.rotateLeft(1588982511, 9), 303060025, 1054870821))) {
                    String var12 = var2.get(
                            id_4941("歚圂Ꮾ\udfb3騲䛄ʻ쵩觐疄", 1641882865, -1179003893, Integer.rotateLeft(-1207744177, 26))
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

    private JsonArray id_4969() {
        return new JsonArray();
    }

    private static void id_4953(FileWriter var0) {
        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }

    private JsonArray id_4950() {
        return new JsonArray();
    }

    private void id_4959(JsonArray var1) {
    }

    private static String id_4941(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1598357444 ^ var2 ^ var5 * 1581990853 ^ id_4936, 4) ^ id_4937);
        }

        return new String(var4);
    }
}
