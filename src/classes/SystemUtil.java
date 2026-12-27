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

public class SystemUtil implements ClientHolder {
    private static final int id_8014 = 23875692;
    private static final int id_8015 = -177748264;

    public static ClientPlayerEntity getPlayer() {
        return MinecraftClient.getInstance().player;
    }

    private static Process computeProcess(Runtime runtime, String text) {
        try {
            return runtime.exec(text);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean id_3152(String text) {
        String text2 = id_8023().toLowerCase();

        try {
            if (text2.contains("win")) {
                computeProcess(Runtime.getRuntime(), "explorer \"" + text + "\"");
                return true;
            }

            if (text2.contains("mac")) {
                Runtime.getRuntime().exec(new String[]{"open", text});
                return true;
            }

            if (text2.contains("lin")) {
                String[] parts = new String[7];
                parts[0] = "thunar";
                parts[1] = "dolphin";
                parts[2] = "nautilus";
                parts[3] = "nemo";
                parts[4] = "pcmanfm";
                parts[5] = "caja";
                parts[6] = "konqueror";
                String[] parts2 = parts;

                for (String text3 : parts2) {
                    try {
                        Process process = Runtime.getRuntime().exec(new String[]{text3, text});
                        if (process.isAlive()) {
                            return true;
                        }
                    } catch (IOException exception) {
                    }
                }
            }
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        return false;
    }

    public static ClientWorld getWorld() {
        return MinecraftClient.getInstance().world;
    }

    public static boolean id_8026() {
        if (mc != null && mc.inGameHud != null) {
            BossBarHud bossBarHud = mc.inGameHud.getBossBarHud();
            Map<?, ClientBossBar> bossBars = ((BossBarHudAccessor)bossBarHud).getBossBars();

            for (ClientBossBar clientBossBar : bossBars.values()) {
                String text = clientBossBar.getName().getString().toLowerCase(Locale.ROOT);
                if (text.contains("pvp") || text.contains("пвп")) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public static String id_8023() {
        if (!System.getProperty("java.vendor").toLowerCase()
                .contains("android")
            && !System.getProperty("java.vm.vendor").toLowerCase().contains("android")) {
            String property = System.getProperty("os.name").toLowerCase();
            if (property.contains("win")) {
                return "Windows";
            } else if (property.contains("mac")) {
                return "MacOS";
            } else if (property.contains("lin")) {
                return "Linux";
            } else {
                return !property.contains("nix")
                        && !property.contains("nux")
                        && !property.contains(
                            "aix"
                        )
                    ? "Unknown"
                    : "Linux/Unix";
            }
        } else {
            return "Android";
        }
    }
}
