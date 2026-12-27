package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Collectors;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;

public final class Cls_263 {
    private static class_3300 id_5235;
    private static Gson id_5236 = new Gson();

    public static Object id_4593(class_2960 var0, Class var1) {
        return id_5236.fromJson(id_5237(var0), var1);
    }

    public static class_2960 id_5238(String var0) {
        return class_2960.method_60655("moondlc", "core/" + var0);
    }

    public static String id_5237(class_2960 var0) {
        return id_5239(var0, "\n");
    }

    public static String id_5239(class_2960 var0, String var1) {
        try (
            InputStream var3 = (id_5235 != null ? id_5235 : class_310.method_1551().method_1478()).open(var0);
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
