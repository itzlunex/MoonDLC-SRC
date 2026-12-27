package us.m0vy.moondlc.m0vyguard;

import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.mixin.accessors.BossBarHudAccessor;

public class Cls_470 implements Cls_595 {
    private static final int id_8014 = 23875692;
    private static final int id_8015 = -177748264;

    public static ClientPlayerEntity id_6019() {
        return MinecraftClient.getInstance().player;
    }

    private static Process Cls_507(Runtime var0, String var1) {
        try {
            return var0.exec(var1);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean id_3152(String var0) {
        String var1 = id_8023().toLowerCase();

        try {
            if (var1.contains("win")) {
                Cls_507(Runtime.getRuntime(), "explorer \"" + var0 + "\"");
                return true;
            }

            if (var1.contains(id_8018("嚠鮫椭", 1542581575, Integer.reverse(-2029573254) ^ -588623110, -1244115194))) {
                Runtime.getRuntime().exec(new String[]{"open", var0});
                return true;
            }

            if (var1.contains("lin")) {
                String[] var14 = new String[7];
                var14[0] = "thunar";
                var14[1] = "dolphin";
                var14[2] = "nautilus";
                var14[3] = "nemo";
                var14[4] = "pcmanfm";
                var14[5] = "caja";
                var14[6] = "konqueror";
                String[] var2 = var14;

                for (String var6 : var2) {
                    try {
                        Process var7 = Runtime.getRuntime().exec(new String[]{var6, var0});
                        if (var7.isAlive()) {
                            return true;
                        }
                    } catch (IOException var10) {
                    }
                }
            }
        } catch (IOException var11) {
            var11.printStackTrace();
        }

        return false;
    }

    public static ClientWorld id_8025() {
        return MinecraftClient.getInstance().world;
    }

    public static boolean id_8026() {
        if (mc != null && mc.inGameHud != null) {
            BossBarHud var0 = mc.inGameHud.getBossBarHud();
            Map<?, ClientBossBar> var1 = ((BossBarHudAccessor)var0).getBossBars();

            for (ClientBossBar var3 : var1.values()) {
                String var4 = var3.getName().getString().toLowerCase(Locale.ROOT);
                if (var4.contains("pvp") || var4.contains("пвп")) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public static String id_8023() {
        if (!System.getProperty(id_8018("寙雕聆갗죜ᶣ\uf334刹꛷桻㳒", Integer.reverse(2056103038) ^ -5960081, -502164555, 1929683553)).toLowerCase()
                .contains("android")
            && !System.getProperty("java.vm.vendor").toLowerCase().contains("android")) {
            String var0 = System.getProperty("os.name").toLowerCase();
            if (var0.contains("win")) {
                return "Windows";
            } else if (var0.contains(id_8018("㞑\uf09a⌜", 717498303, Integer.reverse(-1081564197) ^ -1444164807, 1929683553))) {
                return id_8018("䴩ꐂ熄뻮흶", Integer.rotateLeft(-2047690844, 10), -954456515, 1929683553);
            } else if (var0.contains(id_8018("䂀\ue782ḁ", 2143743987, Integer.rotateLeft(-734870897, 20), Integer.reverse(-15613055) ^ -221828450))) {
                return "Linux";
            } else {
                return !var0.contains("nix")
                        && !var0.contains("nux")
                        && !var0.contains(
                            id_8018("\u0087➈\ude1d", -908974219, 51558810, Integer.reverse(-983609389) ^ -1191814974)
                        )
                    ? "Unknown"
                    : "Linux/Unix";
            }
        } else {
            return "Android";
        }
    }

    private static String id_8018(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -107649349) + var2 ^ var5 * -522564329) ^ id_8014) + id_8015);
        }

        return new String(var4);
    }
}
