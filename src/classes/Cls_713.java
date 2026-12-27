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

    private static String id_3061(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 2014938355) + id_5602 ^ Integer.reverse(var2 + var5 * -1647608339), 7) - id_3368);
        }

        return new String(var4);
    }

    public static String id_4577(Identifier var0, String var1) {
        if (!id_10522()) {
            Cls_834.id_0022();
            throw null;
        }

        InputStream var2 = null;
        MinecraftClient var3 = MinecraftClient.getInstance();
        if (var3 != null && var3.getResourceManager() != null) {
            try {
                var2 = id_10523(var3).open(var0);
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

    private static String id_10429(String var0, int var1, int var2, int var3) {
        return id_3061(var0, var1, var2, var3);
    }

    public static Object id_2528(Identifier var0, Class var1) {
        return id_10519.fromJson(id_6637(var0), var1);
    }

    private static Identifier id_1855(String var0, String var1) {
        return Identifier.of(var0, var1);
    }

    public static InputStream id_9675(String var0) {
        return Cls_713.class.getResourceAsStream("/assets/" + "MoonDLC".toLowerCase() + "/" + var0);
    }

    public static Identifier id_3822(String var0) {
        return Identifier.of("MoonDLC".toLowerCase(), "images/" + var0 + ".png");
    }

    private static ResourceManager id_10523(MinecraftClient var0) {
        return var0.getResourceManager();
    }

    public static Identifier id_2868(String var0) {
        return id_1855("MoonDLC".toLowerCase(), "core/" + var0);
    }

    private static String[] xll0gdrbi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_10522() {
        return Cls_834.id_0021();
    }
}
