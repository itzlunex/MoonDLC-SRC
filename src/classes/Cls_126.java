package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

public enum Cls_126 {
    INSTANCE;

    private final Cls_364 Cls_470 = new Cls_364();
    private final Cls_082 id_2651 = new Cls_082();
    private final Cls_222 id_2652 = new Cls_222();
    private Cls_716 id_2653;
    private boolean id_2654;
    private static final Cls_126[] id_2655 = $values();
    private static final int id_2656 = -449457445;
    private static final int id_2657 = 2075240548;

    public static Cls_126 getInstance() {
        return INSTANCE;
    }

    public static Identifier id(String var0) {
        return Identifier.of("moondlc", var0);
    }

    public void init() {
        if (!this.id_2654) {
            this.id_2654 = true;

            try {
                vxi71ns9u(Cls_411.id_1619());
            } catch (Exception var4) {
            }

            Cls_358.id_2659();
            loadShadersIfReady();
            this.Cls_470.Cls_614();
        }
    }

    private static Cls_126[] $values() {
        return new Cls_126[]{INSTANCE};
    }

    public Cls_082 getThemeManager() {
        return this.id_2651;
    }

    public Cls_222 getDiscordManager() {
        return this.id_2652;
    }

    private static void loadShadersIfReady() {
        try {
            if (MinecraftClient.getInstance().getShaderLoader() != null) {
                Cls_461.id_2661();
            }
        } catch (RuntimeException var3) {
        }
    }

    public Screen createMenuScreen() {
        Cls_716 var1 = null;

        hb3f4qkzh(this);
        loadShadersIfReady();
        febp2axs6b80(this.Cls_470);
        if (this.id_2653 == null) {
            this.id_2653 = new Cls_716();
        }

        Cls_580.id_2662(Cls_580.id_2663);
        var1 = this.id_2653;
        return var1;
    }

    private static String ark23dkdrc7q(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -2016870672) + var5 ^ id_2656, 15) ^ var2 + id_2657);
        }

        return new String(var4);
    }

    public Cls_716 getFigmaMenuScreen() {
        this.init();
        return this.id_2653;
    }

    private static void febp2axs6b80(Cls_364 var0) {
        var0.Cls_614();
    }

    private static void vxi71ns9u(Cls_411 var0) {
        var0.id_1621();
    }

    private static String[] h9xp522oa(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void hb3f4qkzh(Cls_126 var0) {
        var0.init();
    }

    public Cls_364 getModuleManager() {
        return this.Cls_470;
    }
}
