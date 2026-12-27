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

public final class Cls_263 {
    private static ResourceManager id_5235;
    private static Gson id_5236 = new Gson();

    public static Object id_4593(Identifier var0, Class var1) {
        return id_5236.fromJson(id_5237(var0), var1);
    }

    public static Identifier id_5238(String var0) {
        return Identifier.of("moondlc", "core/" + var0);
    }

    public static String id_5237(Identifier var0) {
        return id_5239(var0, "\n");
    }

    public static String id_5239(Identifier var0, String var1) {
        try (
            InputStream var3 = (id_5235 != null ? id_5235 : MinecraftClient.getInstance().getResourceManager()).open(var0);
            BufferedReader var4 = new BufferedReader(new InputStreamReader(var3));
        ) {
            return var4.lines().collect(Collectors.joining(var1));
        } catch (IOException var11) {
            throw new RuntimeException(var11);
        }
    }

    private static String[] fnsbnzt0r(String var0) {
        return var0.split("\u0005\u0018", -1);
    }
}
