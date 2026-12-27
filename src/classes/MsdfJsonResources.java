package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Collectors;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceManager;
import us.movy.moondlc.Moondlc;

public final class MsdfJsonResources {
    private static ResourceManager resourceManager;
    private static Gson gson = new Gson();
    private static final int id_8642 = 1352290594;
    private static final int Cls_256 = 868654671;

    public static Identifier id(String text) {
        return Moondlc.id("core/" + text);
    }

    public static Object fromJson(Identifier id, Class type) {
        return gson.fromJson(computeLines(id), type);
    }

    public static String computeLines(Identifier id) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return computeLines(id, "\n");
    }

    public static String computeLines(Identifier id, String text) {
        try {
            try (
                InputStream inputStream = (resourceManager != null ? resourceManager : MinecraftClient.getInstance().getResourceManager()).open(id);
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            ) {
                return reader.lines().collect(Collectors.joining(text));
            }
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }
}
