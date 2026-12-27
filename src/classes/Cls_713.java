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

public class Cls_713 {
    private static Gson id_10519 = new Gson();
    private static final int id_5602 = -771669795;
    private static final int id_3368 = -931616253;

    public static String id_4577(Identifier var0, String var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        InputStream var2 = null;
        MinecraftClient var3 = MinecraftClient.getInstance();
        if (var3 != null && var3.getResourceManager() != null) {
            try {
                var2 = var3.getResourceManager().open(var0);
            } catch (Exception var12) {
            }
        }

        if (var2 == null) {
            var2 = id_9675(var0.getPath());
        }

        if (var2 == null) {
            String var4 = "assets/" + var0.getNamespace() + "/" + var0.getPath();
            var2 = Cls_713.class.getClassLoader().getResourceAsStream(var4);
            if (var2 == null) {
                var2 = Thread.currentThread().getContextClassLoader().getResourceAsStream(var4);
            }

            if (var2 == null) {
                var2 = Cls_713.class.getResourceAsStream("/" + var4);
            }
        }

        if (var2 == null) {
            throw new RuntimeException(new FileNotFoundException("Resource not found: " + var0));
        }

        try (BufferedReader var13 = new BufferedReader(new InputStreamReader(var2))) {
            return var13.lines().collect(Collectors.joining(var1));
        } catch (IOException var11) {
            throw new RuntimeException(var11);
        }
    }

    public static String id_6637(Identifier var0) {
        return id_4577(var0, "\n");
    }

    public static Object id_2528(Identifier var0, Class var1) {
        return id_10519.fromJson(id_6637(var0), var1);
    }

    public static InputStream id_9675(String var0) {
        return Cls_713.class.getResourceAsStream("/assets/" + "MoonDLC".toLowerCase() + "/" + var0);
    }

    public static Identifier id_3822(String var0) {
        return Identifier.of("MoonDLC".toLowerCase(), "images/" + var0 + ".png");
    }

    public static Identifier id_2868(String var0) {
        return Identifier.of("MoonDLC".toLowerCase(), "core/" + var0);
    }
}
