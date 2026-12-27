package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.CookieStorage;

public class Cls_063 extends Cls_395 {
    private final ServerAddress id_1308;
    private final ServerInfo id_1309;
    private final CookieStorage id_1310;

    public Cls_063(ServerAddress var1, ServerInfo var2, CookieStorage var3) {
        this.id_1308 = var1;
        this.id_1309 = var2;
        this.id_1310 = var3;
    }

    public ServerInfo id_1311() {
        return this.id_1309;
    }

    public CookieStorage id_1312() {
        return this.id_1310;
    }

    public ServerAddress id_1315() {
        return this.id_1308;
    }

    private static String[] buitqwlayj(String var0) {
        return var0.split("\u0006\u0018", -1);
    }
}
