package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Collectors;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceManager;

public class BasicJsonResources {
    private static Gson gson = new Gson();
    private static final int id_5602 = -771669795;
    private static final int id_3368 = -931616253;

    public static String computeLines(Identifier id, String text) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        InputStream resourceAsStream = null;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.getResourceManager() != null) {
            try {
                resourceAsStream = client.getResourceManager().open(id);
            } catch (Exception exception) {
            }
        }

        if (resourceAsStream == null) {
            resourceAsStream = getResourceAsStream(id.getPath());
        }

        if (resourceAsStream == null) {
            String text2 = "assets/" + id.getNamespace() + "/" + id.getPath();
            resourceAsStream = BasicJsonResources.class.getClassLoader().getResourceAsStream(text2);
            if (resourceAsStream == null) {
                resourceAsStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(text2);
            }

            if (resourceAsStream == null) {
                resourceAsStream = BasicJsonResources.class.getResourceAsStream("/" + text2);
            }
        }

        if (resourceAsStream == null) {
            throw new RuntimeException(new FileNotFoundException("Resource not found: " + id));
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(resourceAsStream))) {
            return reader.lines().collect(Collectors.joining(text));
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    public static String computeLines(Identifier id) {
        return computeLines(id, "\n");
    }

    public static Object fromJson(Identifier id, Class type) {
        return gson.fromJson(computeLines(id), type);
    }

    public static InputStream getResourceAsStream(String path) {
        return BasicJsonResources.class.getResourceAsStream("/assets/" + "MoonDLC".toLowerCase() + "/" + path);
    }

    public static Identifier computeIdentifier(String text) {
        return Identifier.of("MoonDLC".toLowerCase(), "images/" + text + ".png");
    }

    public static Identifier id_2868(String text) {
        return Identifier.of("MoonDLC".toLowerCase(), "core/" + text);
    }
}
