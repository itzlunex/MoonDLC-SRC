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
            "username", mc.getSession().getUsername()
        );
        var1.addProperty("theme", Moondlc.getInstance().getThemeManager().id_2364().name());
        var1.addProperty(
            "prefix",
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

                if (var2.has("lastConfig")) {
                    String var12 = var2.get(
                            "lastConfig"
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
}
