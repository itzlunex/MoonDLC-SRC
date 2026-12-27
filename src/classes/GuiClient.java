package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

public enum GuiClient {
    INSTANCE;

    private final GuiModuleManager guiModuleManager = new GuiModuleManager();
    private final GuiThemeProvider guiThemeProvider = new GuiThemeProvider();
    private final DiscordManager discordManager = new DiscordManager();
    private ModernClickGuiScreen modernClickGuiScreen;
    private boolean id_2654;
    private static final GuiClient[] VALUES = $values();
    private static final int id_2656 = -449457445;
    private static final int id_2657 = 2075240548;

    public static GuiClient getInstance() {
        return INSTANCE;
    }

    public static Identifier id(String path) {
        return Identifier.of("moondlc", path);
    }

    public void init() {
        if (!this.id_2654) {
            this.id_2654 = true;

            try {
                GuiThemeManager.getInstance().load();
            } catch (Exception exception) {
            }

            GuiRenderUtil.id_2659();
            loadShadersIfReady();
            this.guiModuleManager.Cls_614();
        }
    }

    private static GuiClient[] $values() {
        return new GuiClient[]{INSTANCE};
    }

    public GuiThemeProvider getThemeManager() {
        return this.guiThemeProvider;
    }

    public DiscordManager getDiscordManager() {
        return this.discordManager;
    }

    private static void loadShadersIfReady() {
        try {
            if (MinecraftClient.getInstance().getShaderLoader() != null) {
                GuiShader.id_2661();
            }
        } catch (RuntimeException exception) {
        }
    }

    public Screen createMenuScreen() {
        ModernClickGuiScreen modernClickGuiScreen = null;

        this.init();
        loadShadersIfReady();
        this.guiModuleManager.Cls_614();
        if (this.modernClickGuiScreen == null) {
            this.modernClickGuiScreen = new ModernClickGuiScreen();
        }

        Sounds.play(Sounds.sound);
        modernClickGuiScreen = this.modernClickGuiScreen;
        return modernClickGuiScreen;
    }

    public ModernClickGuiScreen getFigmaMenuScreen() {
        this.init();
        return this.modernClickGuiScreen;
    }

    public GuiModuleManager getModuleManager() {
        return this.guiModuleManager;
    }
}
