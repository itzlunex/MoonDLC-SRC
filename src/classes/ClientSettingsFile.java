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

@ClientFileInfo(name = "client")
public class ClientSettingsFile extends ClientFile implements ClientAccess {
    private static final int id_4936 = -864217575;
    private static final int id_4937 = 447359761;

    @Override
    public void save() {
        JsonObject json = new JsonObject();
        json.addProperty(
            "username", mc.getSession().getUsername()
        );
        json.addProperty("theme", Moondlc.getInstance().getThemeManager().getTheme().name());
        json.addProperty(
            "prefix",
            Moondlc.getInstance().getCommandManager().getArguments2()
        );
        json.add("hudElements", this.createJsonArray());
        json.add("colorPickerPresets", this.getJsonArray());
        String name = ConfigManager.getInstance().getName();
        if (name != null) {
            json.addProperty("lastConfig", name);
        }

        try {
            FileWriter fileWriter = new FileWriter(this.file);

            try {
                fileWriter.write(FileManager.GSON.toJson(json));
            } catch (Throwable throwable) {
                try {
                    fileWriter.close();
                } catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }

                throw throwable;
            }

            id_4953(fileWriter);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public void load() {
        try {
            if (!LauncherSession.isVerified()) {
                LauncherSession.markUnverified();
            }

            try (FileReader fileReader = new FileReader(this.getFile())) {
                JsonObject json = (JsonObject)FileManager.GSON.fromJson(fileReader, JsonObject.class);
                if (json.has("username")) {
                    String username = json.get("username").getAsString();
                    new Session(username, UUID.randomUUID(), "", Optional.empty(), Optional.empty(), AccountType.MOJANG);
                }

                if (json.has("theme")) {
                    String text = json.get("theme").getAsString();

                    try {
                        ClientTheme clientTheme = ClientTheme.valueOf(text);
                        Moondlc.getInstance().getThemeManager().setClientTheme(clientTheme);
                    } catch (IllegalArgumentException exception) {
                        Moondlc.getInstance().getThemeManager().setClientTheme(ClientTheme.id_0523);
                    }
                }

                if (json.has("prefix")) {
                    Moondlc.getInstance().getCommandManager().setArguments2(json.get("prefix").getAsString());
                }

                if (json.has("colorPickerPresets")) {
                    this.id_4959(json.getAsJsonArray("colorPickerPresets"));
                }

                if (json.has("lastConfig")) {
                    String name = json.get(
                            "lastConfig"
                        )
                        .getAsString();
                    if (ConfigManager.getInstance().exists(name)) {
                        ConfigManager.getInstance().load(name);
                    }
                }
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private JsonArray createJsonArray() {
        return new JsonArray();
    }

    private static void id_4953(FileWriter fileWriter) {
        try {
            fileWriter.close();
        } catch (java.io.IOException ignored) {
        }
    }

    private JsonArray getJsonArray() {
        return new JsonArray();
    }

    private void id_4959(JsonArray colorPickerPresets) {
    }
}
