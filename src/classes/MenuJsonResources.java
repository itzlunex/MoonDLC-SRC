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

public final class MenuJsonResources {
    private static ResourceManager resourceManager;
    private static Gson gson = new Gson();

    public static Object fromJson(Identifier id, Class type) {
        return gson.fromJson(computeLines(id), type);
    }

    public static Identifier computeIdentifier(String text) {
        return Identifier.of("moondlc", "core/" + text);
    }

    public static String computeLines(Identifier id) {
        return computeLines(id, "\n");
    }

    public static String computeLines(Identifier id, String text) {
        try (
            InputStream inputStream = (resourceManager != null ? resourceManager : MinecraftClient.getInstance().getResourceManager()).open(id);
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        ) {
            return reader.lines().collect(Collectors.joining(text));
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }
}
