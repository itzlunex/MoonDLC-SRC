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

public final class Cls_534 {
    private static ResourceManager id_2893;
    private static Gson id_8641 = new Gson();
    private static final int id_8642 = 1352290594;
    private static final int Cls_256 = 868654671;

    public static Identifier id_6415(String var0) {
        return Moondlc.id("core/" + var0);
    }

    public static Object id_1736(Identifier var0, Class var1) {
        return id_8641.fromJson(id_8645(var0), var1);
    }

    public static String id_8645(Identifier var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return id_8646(var0, "\n");
    }

    public static String id_8646(Identifier var0, String var1) {
        try {
            try (
                InputStream var2 = (id_2893 != null ? id_2893 : MinecraftClient.getInstance().getResourceManager()).open(var0);
                BufferedReader var3 = new BufferedReader(new InputStreamReader(var2));
            ) {
                return var3.lines().collect(Collectors.joining(var1));
            }
        } catch (IOException var12) {
            throw new RuntimeException(var12);
        }
    }
}
