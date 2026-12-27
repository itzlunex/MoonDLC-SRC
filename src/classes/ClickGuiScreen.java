package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.imageio.ImageIO;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Util;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.InputUtil.Key;
import us.movy.moondlc.Moondlc;

public class ClickGuiScreen extends AnimatedMenuScreen implements ClientAccess, ScreenSizeAccess {
    public static final float id_7478 = 600.0F;
    public static final float id_3019 = 390.0F;
    public static final float id_7479 = 6.0F;
    public static final float id_3250 = 14.0F;
    public static final float id_7480 = 14.0F;
    public static final float id_7129 = 34.0F;
    public static final float Cls_606 = 6.0F;
    public static final int id_7481 = 3;
    public static final float id_5126 = 35.0F;
    public static final float id_7482 = 150.0F;
    public static final float id_7483 = 6.0F;
    public static final float id_7484 = 40.0F;
    public static final float id_7485 = 2.1236362F;
    public static final float id_7486 = 20.0F;
    public static final float id_5491 = 1.150685F;
    public static ClientColor color = new ClientColor(250.0F, 250.0F, 252.0F, 255.0F);
    public static ClientColor color2 = new ClientColor(240.0F, 240.0F, 245.0F, 255.0F);
    public static ClientColor color3 = new ClientColor(24.0F, 24.0F, 30.0F, 255.0F);
    public static ClientColor color4 = new ClientColor(113.0F, 113.0F, 122.0F, 255.0F);
    public static ClientColor color5 = new ClientColor(220.0F, 220.0F, 228.0F, 255.0F);
    public static ClientColor color6 = new ClientColor(244.0F, 244.0F, 248.0F, 255.0F);
    public static ClientColor color7 = new ClientColor(34.0F, 197.0F, 94.0F, 255.0F);
    public static ClientColor color8 = new ClientColor(34.0F, 197.0F, 94.0F, 255.0F);
    public static ClientColor color9 = new ClientColor(245.0F, 158.0F, 11.0F, 255.0F);
    public static ClientColor color10 = new ClientColor(239.0F, 68.0F, 68.0F, 255.0F);
    public static ClientColor color11 = new ClientColor(24.0F, 24.0F, 28.0F, 255.0F);
    public static ClientColor color12 = new ClientColor(100.0F, 100.0F, 110.0F, 255.0F);
    private static Identifier identifier;
    private static Identifier identifier2;
    private static Identifier identifier3;
    private static Identifier identifier4;
    private static Identifier identifier5;
    private static Identifier paletteTexture = Identifier.of("moondlc", "textures/iconpack/palette.png");
    private static Identifier texture5;
    private static Identifier statusDndTexture = Identifier.of("moondlc", "textures/iconpack/status_dnd.png");
    private static Identifier statusInvisibleTexture = Identifier.of("moondlc", "textures/iconpack/status_invisible.png");
    private static Identifier identifier6;
    private static Identifier identifier7;
    private static Identifier identifier8;
    private static Identifier texture4;
    private static Identifier texture2;
    private static Identifier texture;
    private static Identifier texture3;
    private static Identifier identifier9;
    private static Identifier identifier10;
    private static Identifier identifier11;
    private static Identifier texture6;
    private static Identifier logoTexture = Identifier.of("moondlc", "textures/iconpack/logo.png");
    private final Map map = new HashMap();
    private MenuPage currentPage = MenuPage.MODULES;
    private MenuCategory combat = MenuCategory.COMBAT;
    private ModuleCard moduleCard = null;
    private final Bounds bounds;
    private float id_7510;
    private float id_7511;
    private boolean id_7512;
    private final ScrollHandler scrollHandler = new ScrollHandler();
    private final ScrollHandler scrollHandler2 = new ScrollHandler();
    private final List<ColorPickerPopup> list;
    private final List<CategoryButton> list2;
    private final List<ModuleSettingsPopup> list3;
    private final MenuSearchBar searchBar;
    private final MenuSearchBar configNameBar;
    private final MenuSearchBar descriptionBar;
    private final MenuSearchBar menuSearchBar;
    private final MenuSearchBar pngImagePathBar;
    private final MenuSearchBar configNameBar2;
    private final MenuSearchBar descriptionBar2;
    private final MenuSearchBar menuSearchBar2;
    private final MenuSearchBar pngImagePathBar2;
    private final MenuSearchBar usernameBar;
    private final MenuSearchBar friendAliasBar;
    private String unmodifiableList22 = null;
    private boolean id_2925 = false;
    private float id_7524;
    private float id_1980;
    private boolean id_7525 = false;
    private float id_7526;
    private float id_7527;
    private boolean id_4438 = false;
    private boolean id_7528 = false;
    private boolean id_7120 = false;
    private boolean id_7529 = false;
    private ConfigFile configFile = null;
    private float Cls_098;
    private float Cls_707;
    private boolean id_0231 = false;
    private float id_7531;
    private float id_6458;
    private boolean id_7532 = false;
    private boolean id_7533 = false;
    private boolean id_7534 = false;
    private boolean id_7535 = false;
    private boolean id_4653 = false;
    private BufferedImage bufferedImage3;
    private BufferedImage bufferedImage;
    private Identifier cfgThumbSrcTexture;
    private Identifier cfgThumbCropTexture;
    private float id_6917 = 1.0F;
    private float id_7536 = 0.0F;
    private float id_7537 = 0.0F;
    private final Animation animation2 = new Animation(260L, 0.0F, Easing.OVERSHOOT_MEDIUM);
    private final Animation animation3 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation4 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation5 = new Animation(260L, 0.0F, Easing.QUART_OUT);
    private final Animation animation6 = new Animation(350L, 0.0F, Easing.OVERSHOOT_STRONG);
    private final Animation animation7 = new Animation(240L, 0.0F, Easing.OVERSHOOT_MEDIUM);
    private final Animation animation8 = new Animation(240L, 0.0F, Easing.OVERSHOOT_MEDIUM);
    private final Animation animation9 = new Animation(260L, 0.0F, Easing.OVERSHOOT_MEDIUM);
    private final Animation animation10 = new Animation(240L, 1.0F, Easing.OVERSHOOT_MEDIUM);
    private final Animation animation11 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation12 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation13 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation14 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation15 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation16 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation17 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation18 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation19 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation20 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private boolean id_7549 = false;
    private float id_3483;
    private float id_5360;
    private float id_7550;
    private float ClickGUIModule;
    private boolean id_3635 = false;
    private final MenuSearchBar displayNameBar;
    private final MenuSearchBar pngPathBar;
    private UserStatus status = UserStatus.Cls_457;
    private boolean id_4525 = false;
    private ColorSetting colorSetting = null;
    private final float[] id_7554 = new float[3];
    private int id_6375 = -1;
    private KeyBindSetting keyBindSetting = null;
    private boolean Cls_621 = false;
    private boolean id_7556 = false;
    private boolean id_7557 = false;
    private boolean id_7558 = false;
    private boolean id_0097 = false;
    private final Animation animation21 = new Animation(240L, 0.0F, Easing.QUART_OUT);
    private final Animation animation22 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private final Animation animation23 = new Animation(180L, 0.0F, Easing.QUART_OUT);
    private ModuleCard moduleCard2 = null;
    private boolean id_4977 = false;
    private float id_2735;
    private float id_3919;
    private boolean id_4473 = false;
    private float id_7561;
    private float id_0099;
    private boolean Cls_613 = false;
    private SliderSetting slider = null;
    private boolean id_2828 = false;
    private String id_7563 = "";
    private Identifier localProfileSourceTexture;
    private Identifier localProfileAvatarTexture;
    private BufferedImage bufferedImage4;
    private BufferedImage bufferedImage2;
    private float id_7566 = 1.0F;
    private float id_7567 = 0.0F;
    private float id_7568 = 0.0F;
    private final AnimatedIcon searchIcon;
    private boolean focused;
    private final Animation animation25;
    private final Animation animation26;
    private final Animation animation27;
    private final Map<String, Animation> animationMap = new HashMap<>();
    public Timer timer;
    private final Map<BooleanSetting, Animation> animationMap2 = new HashMap<>();
    private final Map<SliderSetting, Animation> animationMap3 = new HashMap<>();
    private final Map<RangeSetting, Animation> animationMap4 = new HashMap<>();
    private final Map<RangeSetting, Animation> animationMap5 = new HashMap<>();
    private final Map<ModeSetting, Animation> animationMap6 = new HashMap<>();
    private final Map<Object, Float> map2 = new HashMap<>();
    private final Map<Object, Boolean> map3 = new HashMap<>();
    private final Map<Object, Float> map4 = new HashMap<>();
    private final Map<Object, Object> map5 = new HashMap<>();
    private RangeSetting rangeSetting = null;
    private int id_7580 = 0;
    private TextSetting textSetting = null;
    private final Map<ColorSetting, Animation> animationMap7 = new HashMap<>();
    private final Map<String, Animation> animationMap8 = new HashMap<>();
    private boolean id_7584 = false;
    private boolean id_5672 = false;
    private boolean Cls_090 = false;
    private final List<SettingsPanel> settingsPanels = new LinkedList<>();
    private ModuleCard moduleCard3 = null;
    private SettingsPanel settingsPanel = null;
    private final Animation animation24 = new Animation(280L, 0.0F, Easing.QUART_OUT);
    private long id_7589 = -1L;
    private float id_4604 = 0.0F;
    private SettingsPanel settingsPanel2 = null;
    private static Map map6 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Set newKeySet = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static Identifier friendSteveDefaultTexture;
    private static Map<String, String> map7 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Set<String> newKeySet2 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static boolean id_7595;

    public ClickGuiScreen() {
        this.list = new LinkedList();
        this.list2 = new ArrayList();
        this.list3 = new LinkedList();
        this.timer = new Timer();
        this.animation25 = new Animation(300L, Easing.OVERSHOOT_MEDIUM);
        this.animation26 = new Animation(350L, 0.0F, Easing.QUART_OUT);
        this.animation27 = new Animation(350L, 35.0F, Easing.QUART_OUT);
        float x = SCREEN_SIZE.getScaledWidth() / 2.0F - 300.0F;
        float y = SCREEN_SIZE.getScaledHeight() / 2.0F - 195.0F;
        this.bounds = new Bounds(x, y, 600.0F, 390.0F);

        for (MenuCategory menuCategory : MenuCategory.values()) {
            LinkedList list = new LinkedList();
            CategoryButton categoryButton = new CategoryButton(menuCategory, list);

            try {
                categoryButton.setAnimatedIcon(new AnimatedIcon(Moondlc.id("penises/" + menuCategory.getName().toLowerCase() + ".penis")));
            } catch (RuntimeException exception) {
            }

            this.list2.add(categoryButton);
            list.addAll(
                Moondlc.getInstance()
                    .getModuleManager()
                    .getModules()
                    .stream()
                    .sorted(Comparator.comparing(IModule::getName))
                    .filter(m -> ClickGuiScreen.lambdaInit0(menuCategory, m))
                    .map(m -> ClickGuiScreen.lambdaInit1(categoryButton, m))
                    .toList()
            );
        }

        this.searchBar = this.mkField("Search...");
        this.configNameBar = this.mkField("Config name...");
        this.descriptionBar = this.mkField("Description...");
        this.menuSearchBar = this.mkField("Tags (comma separated)...");
        this.pngImagePathBar = this.mkField("PNG image path...");
        this.configNameBar2 = this.mkField("Config name...");
        this.descriptionBar2 = this.mkField("Description...");
        this.menuSearchBar2 = this.mkField("Tags (comma separated)...");
        this.pngImagePathBar2 = this.mkField("PNG image path...");
        this.usernameBar = this.mkField("Username...");
        this.friendAliasBar = this.mkField("Friend alias...");
        this.displayNameBar = this.mkField("Display Name");
        this.pngPathBar = this.mkField("PNG path...");
        this.configNameBar.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.descriptionBar.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.menuSearchBar.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.pngImagePathBar.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.configNameBar2.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.descriptionBar2.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.menuSearchBar2.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.pngImagePathBar2.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.usernameBar.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.friendAliasBar.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.displayNameBar.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.pngPathBar.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
        this.displayNameBar.updateInstance('A');
        this.displayNameBar.updateInstance('l');
        this.displayNameBar.updateInstance('y');
        this.displayNameBar.updateInstance('a');
        this.loadProfileState();
        this.ensureFriendMetaLoaded();
        HashMap map = new HashMap();

        for (IModule module : Moondlc.getInstance().getModuleManager().getModules()) {
            PopupActions popupActions = new PopupActions(module::toggle, ClickGuiScreen::lambdaInit2);
            map.put(module.getName().replace(" ", ""), popupActions);
            map.put(module.getName(), popupActions);
        }

        this.searchBar.setMap2(map);
        this.searchIcon = new AnimatedIcon(Moondlc.id("penises/search.penis"));
        this.searchIcon.id_6092();
    }

    private static boolean lambdaInit0(MenuCategory menuCategory, IModule m) {
        return m.getCategory().equals(menuCategory.getCategory());
    }

    private static ModuleCard lambdaInit1(CategoryButton categoryButton, IModule m) {
        return new ModuleCard(m, categoryButton);
    }

    private static void lambdaInit2() {
    }

    public void tick() {
        this.handleMovementKeys();
        super.tick();
    }

    @Override
    public void render(UiDrawContext context) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        this.animation.animateTo(this.id_0005 ? 0.0F : 1.0F);
        this.animation.setEasing(!this.id_0005 ? Easing.OVERSHOOT_STRONG : Easing.ANTICIPATE);
        this.animation.setDuration((long)ThemeSettings.getInstance().getAnimationSpeedMs());
        if (this.id_0005 && this.animation.getValue() <= 0.01F) {
            this.finishCloseAnimation();
        } else {
            this.scrollHandler.update();
            this.scrollHandler2.update();
            if (this.id_4438 && this.currentPage != MenuPage.CONFIGS) {
                this.id_4438 = false;
            }

            if (this.id_7120 && this.currentPage != MenuPage.CONFIGS) {
                this.id_7120 = false;
                this.configFile = null;
                this.configNameBar2.setFocused(false);
            }

            if (this.id_7528 && this.currentPage != MenuPage.FRIENDS) {
                this.id_7528 = false;
            }

            if (this.id_7512) {
                this.bounds.setX(context.getMouseX() - this.id_7510);
                this.bounds.setY(context.getMouseY() - this.id_7511);
            }

            if (this.searchBar.isFocused() && !this.focused) {
                this.searchIcon.id_6094();
            }

            this.focused = this.searchBar.isFocused();
            float value = this.animation.getValue();
            float factor = MathHelper.clamp(value, 0.0F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            ThemeSettings themeSettings = ThemeSettings.getInstance();
            MenuAnimationType menuAnimationType = themeSettings.getMenuAnimationType();
            float x = this.bounds.getX();
            float y = this.bounds.getY();
            float scale = 0.5F + Math.max(0.0F, value) * 0.5F;
            if (menuAnimationType == MenuAnimationType.MultiTaskModule) {
                float factor2 = factor;
                float deg = (1.0F - factor2) * -22.0F;
                float deg2 = (1.0F - factor2) * 12.0F;
                context.getMatrices().push();
                context.getMatrices().translate(x + 300.0F, y + 195.0F, 0.0F);
                context.getMatrices().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(deg));
                context.getMatrices().multiply(RotationAxis.POSITIVE_X.rotationDegrees(deg2));
                context.getMatrices().scale(scale, scale, 1.0F);
                context.getMatrices().translate(-(x + 300.0F), -(y + 195.0F), 0.0F);
            } else {
                context.getMatrices().push();
                WorldRenderUtil.pushScaled(context.getMatrices(), x + 300.0F, y + 195.0F, scale);
            }

            float animation27 = this.animation27.getValue();
            float var24 = animation27 - 35.0F;
            float x2 = x - var24 / 2.0F;
            float width2 = 600.0F + var24;
            boolean mouseOver = MouseHoverUtil.isMouseOver(x2, y, animation27 + 6.0F, 390.0, context.getMouseX(), context.getMouseY());
            this.animation27.setDuration((long)themeSettings.getSidebarSpeedMs());
            this.animation27.animateTo(mouseOver ? 115.0F : 35.0F);
            float width = this.animation27.getValue();
            var24 = width - 35.0F;
            x2 = x - var24 / 2.0F;
            width2 = 600.0F + var24;
            ClientColor color2 = themeSettings.isDarkMode() ? new ClientColor(9.0F, 9.0F, 9.0F, 255.0F) : color;
            context.drawShadow(x2 - 12.0F, y - 12.0F, width2 + 24.0F, 414.0F, 24.0F, BorderRadius.all(12.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.12F * factor));
            float var16 = themeSettings.getBackgroundOpacity() / 100.0F;
            if (var16 < 0.995F) {
                context.drawRoundedRect(x2, y, width, 390.0F, BorderRadius.left(6.0F, 6.0F), color2.multiplyAlpha(factor));
                float var17 = 0.35F + 0.65F * (var16 * var16);
                float blurRadius = (1.0F - var16) * 16.0F;
                if (blurRadius > 0.5F) {
                    ClientColor color3 = themeSettings.isDarkMode() ? ThemeColorSetting.backgroundColor : color;
                    context.drawBlurredRect(x2 + width, y, width2 - width, 390.0F, blurRadius, BorderRadius.right(6.0F, 6.0F), color3.withAlpha(100.0F * factor * (1.0F - var16)));
                }

                context.drawRoundedRect(x2 + width, y, width2 - width, 390.0F, BorderRadius.right(6.0F, 6.0F), color2.multiplyAlpha(factor * var17));
                ClientColor color = themeSettings.isDarkMode() ? new ClientColor(35.0F, 35.0F, 40.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
                context.drawRoundedBorder(x2, y, width2, 390.0F, 0.18F, BorderRadius.all(6.0F), color.multiplyAlpha(factor));
            } else {
                context.drawRoundedRect(x2, y, width2, 390.0F, BorderRadius.all(6.0F), color2.multiplyAlpha(factor));
            }

            ClientColor color = themeSettings.isDarkMode() ? new ClientColor(24.0F, 24.0F, 24.0F, 255.0F) : new ClientColor(235.0F, 235.0F, 238.0F, 255.0F);
            context.drawRect(x2 + width, y + 10.0F, 0.5F, 370.0F, color.multiplyAlpha(factor));
            this.renderSidebar(context, x2, y, width, factor);
            float x3 = x2 + width + 12.0F;
            float width3 = 541.0F;
            float y2 = y + 14.0F;
            switch (this.currentPage) {
                case MODULES:
                    this.renderModulesView(context, x, y, x3, y2, width3, factor);
                    break;
                case WIDGETS:
                    this.renderFullSettingsPanel(context, x, y, x3, y2, width3, factor);
                    break;
                case CONFIGS:
                    this.renderSectionView(context, x, y, x3, y2, width3, factor, this::renderConfigsContent);
                    break;
                case FRIENDS:
                    this.renderSectionView(context, x, y, x3, y2, width3, factor, this::renderFriendsContent);
                    break;
                case THEMES:
                    this.renderSectionView(context, x, y, x3, y2, width3, factor, this::renderThemesContent);
                    break;
                case COSMETICS:
                    this.renderSectionView(context, x, y, x3, y2, width3, factor, this::lambdaRender5);
            }

            for (ModuleSettingsPopup moduleSettingsPopup : this.list3) {
                moduleSettingsPopup.render(context);
            }

            this.renderRipEffect(context, x, y);

            for (SettingsPanel settingsPanel : this.settingsPanels) {
                if (!settingsPanel.isDragging()) {
                    settingsPanel.setX(x2 + width2 + 8.0F);
                }

                settingsPanel.render(context);
            }

            this.settingsPanels.removeIf(ClickGuiScreen::lambdaRender6);

            for (ColorPickerPopup colorPickerPopup : this.list) {
                colorPickerPopup.render(context);
                if (colorPickerPopup.getText() != null) {
                    if (colorPickerPopup.getText().equals("Primary Accent")) {
                        themeSettings.updatePrimaryAccentColor(colorPickerPopup.getColor());
                    } else if (colorPickerPopup.getText().equals("Secondary Accent")) {
                        themeSettings.updateSecondaryAccentColor(colorPickerPopup.getColor());
                    }
                }
            }

            this.list3.removeIf(ClickGuiScreen::lambdaRender7);
            this.list.removeIf(ClickGuiScreen::lambdaRender8);
            if (this.id_4525) {
                this.renderProfileSettings(context, x, y);
            }

            if (this.Cls_621) {
                this.renderAvatarEditor(context);
            }

            if (this.id_7534) {
                this.renderConfigThumbnailEditor(context);
            }

            if (this.id_7120 && this.currentPage == MenuPage.CONFIGS) {
                this.renderConfigActionsModal(context);
            }

            if (this.id_4438 && this.currentPage == MenuPage.CONFIGS) {
                this.renderSaveConfigModal(context);
            }

            if (this.id_7528 && this.currentPage == MenuPage.FRIENDS) {
                this.renderAddFriendModal(context);
            }

            if (this.id_7558) {
                this.renderKeybindPopup(context);
            }

            context.getMatrices().pop();
        }
    }

    public Timer getTimer() {
        return this.timer;
    }

    public boolean shouldPause() {
        return false;
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.textSetting != null) {
            if (keyCode == 256 || keyCode == 257) {
                this.textSetting = null;
                return true;
            }

            if (keyCode == 259) {
                String text = this.textSetting.getText() != null ? this.textSetting.getText() : "";
                if (!text.isEmpty()) {
                    this.textSetting.setText(text.substring(0, text.length() - 1));
                }

                return true;
            }
        }

        if (this.id_7558) {
            if (this.id_4977 && this.moduleCard2 != null) {
                if (keyCode != 256 && keyCode != 261 && keyCode != 259) {
                    this.moduleCard2.getModule().setKey(keyCode);
                } else {
                    this.moduleCard2.getModule().setKey(-1);
                }

                this.id_4977 = false;
                return true;
            }

            if (keyCode == 256) {
                this.id_0097 = true;
                return true;
            }
        }

        for (CategoryButton categoryButton : this.list2) {
            for (ModuleCard moduleCard : categoryButton.getList()) {
                if (moduleCard.isBinding()) {
                    if (keyCode != 256 && keyCode != 259) {
                        moduleCard.getModule().setKey(keyCode);
                    } else {
                        moduleCard.getModule().setKey(0);
                    }

                    moduleCard.setBinding(false);
                    return true;
                }
            }
        }

        if (this.keyBindSetting != null) {
            if (keyCode != 256 && keyCode != 259) {
                this.keyBindSetting.updateKey(keyCode);
            } else {
                this.keyBindSetting.updateKey(0);
            }

            this.keyBindSetting = null;
            return true;
        } else {
            if (keyCode == 256 && this.id_7534) {
                this.id_7535 = true;
                this.id_4653 = false;
                return true;
            }

            if (keyCode == 256 && this.Cls_621) {
                this.id_7557 = true;
                this.Cls_613 = false;
                this.saveProfileState();
                return true;
            }

            if (keyCode == 256 && this.id_4525) {
                this.id_7556 = true;
                this.blurProfileFields();
                this.saveProfileState();
                return true;
            }

            if (keyCode == 256 && this.id_7120) {
                this.id_7529 = true;
                this.blurConfigFields();
                return true;
            }

            if (!this.searchBar.isFocused() && Screen.hasControlDown() && keyCode == 70) {
                this.searchBar.setFocused(true);
            }

            if (this.currentPage == MenuPage.WIDGETS) {
                this.scrollHandler2.onKeyPressed(keyCode);
            } else {
                this.scrollHandler.onKeyPressed(keyCode);
            }

            for (SettingsPanel settingsPanel : this.settingsPanels) {
                settingsPanel.onKeyPressed(keyCode, scanCode, modifiers);
            }

            if (this.settingsPanel != null && this.currentPage == MenuPage.MODULES) {
                this.settingsPanel.onKeyPressed(keyCode, scanCode, modifiers);
            }

            for (ModuleSettingsPopup moduleSettingsPopup : this.list3) {
                moduleSettingsPopup.onKeyPressed(keyCode, scanCode, modifiers);
            }

            for (ColorPickerPopup colorPickerPopup : this.list) {
                colorPickerPopup.onKeyPressed(keyCode, scanCode, modifiers);
            }

            if (this.searchBar.isFocused()) {
                this.searchBar.onKeyPressed(keyCode, scanCode, modifiers);
            }

            if (this.configNameBar.isFocused()) {
                if (keyCode == 257) {
                    this.focusOnly(this.menuSearchBar);
                } else {
                    this.configNameBar.onKeyPressed(keyCode, scanCode, modifiers);
                }
            }

            if (this.descriptionBar.isFocused()) {
                this.descriptionBar.onKeyPressed(keyCode, scanCode, modifiers);
            }

            if (this.menuSearchBar.isFocused()) {
                if (keyCode == 257) {
                    String configNameBar = this.configNameBar.getText().trim();
                    String menuSearchBar = this.menuSearchBar.getText().trim();
                    List list = menuSearchBar.isEmpty()
                        ? Collections.emptyList()
                        : Arrays.stream(menuSearchBar.split(",")).map(String::trim).filter(ClickGuiScreen::lambdaKeyPressed31).limit(3L).collect(Collectors.toList());
                    if (!configNameBar.isEmpty()) {
                        Moondlc.getInstance().getConfigManager().computeConfigFile(configNameBar, "", list, "");
                        this.configNameBar.reset();
                        this.menuSearchBar.reset();
                        Moondlc.getInstance().getNotificationManager().add(NotificationType.ENABLED, "Config created: " + configNameBar);
                        this.id_7532 = true;
                    }
                } else {
                    this.menuSearchBar.onKeyPressed(keyCode, scanCode, modifiers);
                }
            }

            if (this.pngImagePathBar.isFocused()) {
                this.pngImagePathBar.onKeyPressed(keyCode, scanCode, modifiers);
            }

            if (this.configNameBar2.isFocused()) {
                if (keyCode == 257) {
                    this.renameSelectedConfig();
                    this.configNameBar2.setFocused(false);
                } else {
                    this.configNameBar2.onKeyPressed(keyCode, scanCode, modifiers);
                }
            }

            if (this.descriptionBar2.isFocused()) {
                this.descriptionBar2.onKeyPressed(keyCode, scanCode, modifiers);
            }

            if (this.menuSearchBar2.isFocused()) {
                this.menuSearchBar2.onKeyPressed(keyCode, scanCode, modifiers);
            }

            if (this.pngImagePathBar2.isFocused()) {
                this.pngImagePathBar2.onKeyPressed(keyCode, scanCode, modifiers);
            }

            if (this.usernameBar.isFocused()) {
                if (keyCode == 257) {
                    String usernameBar = this.usernameBar.getText().trim();
                    if (!usernameBar.isEmpty()) {
                        Moondlc.getInstance().getFriendManager().addFriend(usernameBar);
                        if (this.id_2925) {
                            newKeySet2.add(usernameBar);
                            this.saveFriendMeta();
                        }

                        this.usernameBar.reset();
                    }

                    this.id_7533 = true;
                    this.usernameBar.setFocused(false);
                } else {
                    this.usernameBar.onKeyPressed(keyCode, scanCode, modifiers);
                }
            }

            if (this.friendAliasBar.isFocused()) {
                if (keyCode == 257) {
                    if (this.unmodifiableList22 != null) {
                        String friendAliasBar = this.friendAliasBar.getText().trim();
                        if (!friendAliasBar.isEmpty()) {
                            map7.put(this.unmodifiableList22, friendAliasBar);
                        } else {
                            map7.remove(this.unmodifiableList22);
                        }

                        this.saveFriendMeta();
                        this.unmodifiableList22 = null;
                    }

                    this.friendAliasBar.setFocused(false);
                } else {
                    this.friendAliasBar.onKeyPressed(keyCode, scanCode, modifiers);
                }
            }

            if (!this.id_3635 && !this.displayNameBar.isFocused()) {
                if (this.pngPathBar.isFocused()) {
                    if (keyCode != 257 && keyCode != 335) {
                        this.pngPathBar.onKeyPressed(keyCode, scanCode, modifiers);
                    } else {
                        boolean avatarFromPath = this.loadAvatarFromPath(true);
                        if (avatarFromPath) {
                            Moondlc.getInstance().getNotificationManager().add(NotificationType.ENABLED, "Avatar updated!");
                            this.id_7556 = true;
                            this.pngPathBar.setFocused(false);
                        } else {
                            Moondlc.getInstance().getNotificationManager().add(NotificationType.DISABLED, "Failed to load image");
                        }
                    }
                }

                return super.keyPressed(keyCode, scanCode, modifiers);
            } else {
                this.pngPathBar.setFocused(false);
                if (keyCode == 257 || keyCode == 335) {
                    this.id_3635 = false;
                    this.displayNameBar.setFocused(false);
                    if (this.displayNameBar.getText().trim().isEmpty()) {
                        this.setFieldText(this.displayNameBar, "Alya");
                    }

                    this.saveProfileState();
                    return true;
                } else if (keyCode == 256 && this.id_3635) {
                    this.id_3635 = false;
                    this.displayNameBar.setFocused(false);
                    this.loadProfileState();
                    return true;
                } else {
                    this.displayNameBar.setFocused(true);
                    this.displayNameBar.onKeyPressed(keyCode, scanCode, modifiers);
                    this.displayNameBar.setFocused(true);
                    this.saveProfileState();
                    return true;
                }
            }
        }
    }

    public boolean shouldCloseOnEsc() {
        return true;
    }

    public void close() {
        if (!this.id_0005) {
            this.id_0005 = true;
            this.animation.setEasing(Easing.ANTICIPATE);
            this.animation.setDuration((long)ThemeSettings.getInstance().getAnimationSpeedMs());
            UiSounds.uiSoundInstance2.play(0.8F);
            this.slider = null;
            this.id_7584 = false;
            this.id_5672 = false;
            this.Cls_090 = false;
            this.Cls_613 = false;
            this.id_7549 = false;
            this.blurProfileFields();
            this.saveProfileState();
            if (MenuSearchBar.instance != null) {
                MenuSearchBar.instance.setFocused(false);
            }
        }
    }

    protected void init() {
        this.id_0005 = false;
        this.id_2828 = false;
        this.slider = null;
        this.rangeSetting = null;
        this.animation.setEasing(Easing.OVERSHOOT_STRONG);
        this.animation.setDuration(400L);
        this.animation.setValue(0.0F);
        UiSounds.uiSoundInstance.play(0.8F);

        for (CategoryButton categoryButton : this.list2) {
            if (categoryButton.getAnimatedIcon() != null) {
                categoryButton.getAnimatedIcon().id_6092();
            }
        }

        super.init();
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (this.id_7534 && this.bufferedImage3 != null) {
            this.id_6917 = Math.max(0.5F, Math.min(4.0F, this.id_6917 + (float)vertical * 0.08F));
            this.updateCroppedConfigThumbnail();
            return true;
        }

        if (this.Cls_621 && this.bufferedImage4 != null) {
            this.id_7566 = Math.max(0.5F, Math.min(4.0F, this.id_7566 + (float)vertical * 0.08F));
            this.updateCroppedAvatar();
            this.saveProfileState();
            return true;
        }

        if (this.settingsPanel != null && this.currentPage == MenuPage.MODULES && MouseHoverUtil.isHovered(this.settingsPanel.getX(), this.settingsPanel.getY(), this.settingsPanel.getWidth(), this.settingsPanel.getHeight(), mouseX, mouseY)) {
            this.settingsPanel.onMouseScrolled(mouseX, mouseY, horizontal, vertical);
            return true;
        }

        for (SettingsPanel settingsPanel : this.settingsPanels) {
            settingsPanel.onMouseScrolled(mouseX, mouseY, horizontal, vertical);
        }

        for (ModuleSettingsPopup moduleSettingsPopup : this.list3) {
            moduleSettingsPopup.onMouseScrolled(mouseX, mouseY, horizontal, vertical);
        }

        if (MouseHoverUtil.isHovered(this.bounds, mouseX, mouseY)) {
            if (this.currentPage == MenuPage.WIDGETS) {
                this.scrollHandler2.scrollBy(vertical);
            } else {
                this.scrollHandler.scrollBy(vertical);
            }
        }

        return super.mouseScrolled(mouseX, mouseY, horizontal, vertical);
    }

    public boolean charTyped(char character, int modifiers) {
        boolean var3 = false;
        if (this.textSetting != null && character >= ' ' && character != 127) {
            String text = this.textSetting.getText() != null ? this.textSetting.getText() : "";
            this.textSetting.setText(text + character);
            UiSounds.uiSoundInstance5.play(0.7F);
            return true;
        }

        if (this.pngPathBar.isFocused()) {
            this.pngPathBar.onCharTyped(character, modifiers);
            this.saveProfileState();
            UiSounds.uiSoundInstance5.play(0.7F);
            return true;
        }

        if (this.searchBar.isFocused()) {
            this.searchBar.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.configNameBar.isFocused()) {
            this.configNameBar.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.descriptionBar.isFocused()) {
            this.descriptionBar.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.menuSearchBar.isFocused()) {
            this.menuSearchBar.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.pngImagePathBar.isFocused()) {
            this.pngImagePathBar.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.configNameBar2.isFocused()) {
            this.configNameBar2.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.descriptionBar2.isFocused()) {
            this.descriptionBar2.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.menuSearchBar2.isFocused()) {
            this.menuSearchBar2.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.pngImagePathBar2.isFocused()) {
            this.pngImagePathBar2.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.usernameBar.isFocused()) {
            this.usernameBar.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (this.friendAliasBar.isFocused()) {
            this.friendAliasBar.onCharTyped(character, modifiers);
            var3 = true;
        }

        if (var3) {
            UiSounds.uiSoundInstance5.play(0.7F);
        }

        for (SettingsPanel settingsPanel : this.settingsPanels) {
            if (settingsPanel.onCharTyped(character, modifiers)) {
                return true;
            }
        }

        if (this.settingsPanel != null && this.currentPage == MenuPage.MODULES && this.settingsPanel.onCharTyped(character, modifiers)) {
            return true;
        }

        for (ModuleSettingsPopup moduleSettingsPopup : this.list3) {
            moduleSettingsPopup.onCharTyped(character, modifiers);
        }

        for (ColorPickerPopup colorPickerPopup : this.list) {
            colorPickerPopup.onCharTyped(character, modifiers);
        }

        return super.charTyped(character, modifiers);
    }

    public void renderTooltip(DrawContext context, int var2, int var3, float var4) {
    }

    public void removed() {
        if (!this.id_0005) {
            this.close();
        }
    }

    private Identifier getIcon(String text, boolean var2) {
        return Moondlc.id("textures/iconpack/cat_" + text + (var2 ? "_on.png" : "_off.png"));
    }

    private static boolean lambdaOpenFlyingSettingsTab4(SettingsPanel settingsPanel) {
        return !settingsPanel.isOpen() && settingsPanel.getAnimation2().getValue() < 0.01F;
    }

    private void renderConfigThumbnailEditor(UiDrawContext context) {
        this.animation2.animateTo(this.id_7535 ? 0.0F : 1.0F);
        float factor = this.animation2.getValue();
        if (factor <= 0.01F && this.id_7535) {
            this.id_7534 = false;
            this.id_7535 = false;
            this.id_4653 = false;
        } else {
            boolean darkMode = ThemeSettings.getInstance().isDarkMode();
            ClientColor color2 = darkMode ? new ClientColor(24.0F, 24.0F, 27.0F, 255.0F) : color;
            ClientColor color7 = darkMode ? new ClientColor(39.0F, 39.0F, 42.0F, 255.0F) : color5;
            ClientColor color8 = darkMode ? color : color3;
            ClientColor color3 = darkMode ? new ClientColor(39.0F, 39.0F, 42.0F, 255.0F) : color6;
            ClientColor other = darkMode ? new ClientColor(55.0F, 55.0F, 60.0F, 255.0F) : color5;
            ClientColor color5 = ThemeSettings.getInstance().computeColor(SCREEN_SIZE.getScaledWidth() / 2.0F);
            float width = 260.0F;
            float height = 220.0F;
            float x2 = SCREEN_SIZE.getScaledWidth() / 2.0F - width / 2.0F;
            float y2 = SCREEN_SIZE.getScaledHeight() / 2.0F - height / 2.0F;
            context.pushMatrix();
            WorldRenderUtil.pushScaled(context.getMatrices(), x2 + width / 2.0F, y2 + height / 2.0F, 0.9F + 0.1F * factor);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            context.drawShadow(x2, y2 + 8.0F * (1.0F - factor), width, height, 26.0F, BorderRadius.all(8.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.26F * factor));
            context.drawRoundedRect(x2, y2, width, height, BorderRadius.all(8.0F), color7.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 1.0F, y2 + 1.0F, width - 2.0F, height - 2.0F, BorderRadius.all(7.0F), color2.multiplyAlpha(factor));
            context.drawText(MsdfFonts.SEMIBOLD.withSize(9.0F), "Edit config image", x2 + 14.0F, y2 + 12.0F, color8.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 14.0F, y2 + 24.0F, 24.0F, 2.0F, BorderRadius.all(1.0F), color5.multiplyAlpha(factor));
            float x = x2 + width / 2.0F - 48.0F;
            float y = y2 + 38.0F;
            context.drawRoundedRect(x - 4.0F, y - 4.0F, 104.0F, 104.0F, BorderRadius.all(10.0F), (darkMode ? new ClientColor(39.0F, 39.0F, 42.0F, 255.0F) : color6).multiplyAlpha(factor));
            if (this.cfgThumbCropTexture != null) {
                context.drawRoundedTexture(this.cfgThumbCropTexture, x, y, 96.0F, 96.0F, BorderRadius.all(8.0F), color.multiplyAlpha(factor));
            }

            context.drawCenteredText(MsdfFonts.REGULAR.withSize(6.5F), "Drag image. Scroll to resize.", x2 + width / 2.0F, y2 + 150.0F, color4.multiplyAlpha(factor));
            boolean hovered = MouseHoverUtil.isHovered(x2 + 42.0F, y2 + 178.0F, 52.0, 20.0, context);
            boolean hovered2 = MouseHoverUtil.isHovered(x2 + width - 94.0F, y2 + 178.0F, 52.0, 20.0, context);
            float progress = this.animation3.animateTo(hovered ? 1.0F : 0.0F);
            float var19 = this.animation4.animateTo(hovered2 ? 1.0F : 0.0F);
            context.drawRoundedRect(x2 + 42.0F, y2 + 178.0F - progress, 52.0F, 20.0F, BorderRadius.all(4.0F), color3.interpolate(other, progress).multiplyAlpha(factor));
            context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(7.0F), "Reset", x2 + 68.0F, y2 + 178.0F + 10.0F - 2.5F - progress, color8.multiplyAlpha(factor));
            this.renderAccentButton(context, x2 + width - 94.0F, y2 + 178.0F, 52.0F, 20.0F, "Done", var19, factor);
            if (hovered || hovered2 || MouseHoverUtil.isHovered(x, y, 96.0, 96.0, context)) {
                CursorManager.setCursor(CursorType.HAND);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            context.popMatrix();
        }
    }

    private static boolean lambdaOpenFloatingSettings3(ModuleCard moduleCard, ModuleSettingsPopup varW) {
        return varW.getModuleCard() == moduleCard;
    }

    private static void lambdaGetOrFetchFriendAvatar22(Identifier id, BufferedImage headImage2, String text) {
        try {
            mc.getTextureManager().registerTexture(id, new NativeImageBackedTexture(ImageUtil.findNativeImage(headImage2, true)));
            map6.put(text, id);
        } catch (Exception exception) {
        }
    }

    private boolean lambdaRenderFriendsContent21(String searchBar, List unmodifiableList, String varS) {
        return varS.toLowerCase().contains(searchBar) || this.getFriendDisplayName(varS, unmodifiableList.indexOf(varS)).toLowerCase().contains(searchBar);
    }

    private void saveConfigThumbnailToSelected() {
        if (this.configFile != null && this.bufferedImage != null) {
            String pngImagePathBar2 = this.pngImagePathBar2.getText().trim().replace("\"", "");
            if (pngImagePathBar2.isEmpty()) {
                File parentFile = this.configFile.toFile().getParentFile();
                File file = new File(parentFile, this.configFile.getName() + "_thumb.png");
                pngImagePathBar2 = file.getAbsolutePath();
            }

            try {
                File file = new File(pngImagePathBar2);
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }

                ImageIO.write(this.bufferedImage, "png", file);
            } catch (IOException exception) {
            }

            ConfigFile.clearMap();
            this.configFile.save(this.configFile.getDescription(), this.configFile.getTags(), pngImagePathBar2);
            this.setFieldText(this.pngImagePathBar2, pngImagePathBar2);
            Moondlc.getInstance().getConfigManager().id_1393();
        }
    }

    private static Animation lambdaGetOrCreateBoolAnim14(BooleanSetting booleanSetting, BooleanSetting varK) {
        return new Animation(240L, booleanSetting.isEnabled() ? 1.0F : 0.0F, Easing.QUART_OUT);
    }

    private boolean loadConfigThumbnailFromPath(String text) {
        text = text.trim().replace("\"", "");
        if (text.isEmpty()) {
            return false;
        }

        try {
            BufferedImage bufferedImage = ImageIO.read(new File(text));
            if (bufferedImage == null) {
                return false;
            }

            this.bufferedImage3 = bufferedImage;
            this.cfgThumbSrcTexture = Moondlc.id("cfg_thumb_src_" + System.currentTimeMillis());
            mc.getTextureManager().registerTexture(this.cfgThumbSrcTexture, new NativeImageBackedTexture(ImageUtil.findNativeImage(bufferedImage, true)));
            this.id_6917 = 1.0F;
            this.id_7536 = 0.0F;
            this.id_7537 = 0.0F;
            this.updateCroppedConfigThumbnail();
            return true;
        } catch (IOException exception) {
            return false;
        }
    }

    private void lambdaGetOrFetchFriendAvatar23(String text) {
        map6.put(text, this.getSteveHeadTexture());
    }

    private static Animation lambdaGetOrCreateSliderAnim15(float initialValue, SliderSetting varK) {
        return new Animation(150L, initialValue, Easing.QUART_OUT);
    }

    private void registerCroppedAvatarTexture() {
        if (this.bufferedImage2 != null) {
            this.localProfileAvatarTexture = Moondlc.id("local_profile_avatar_" + System.currentTimeMillis());
            mc.getTextureManager().registerTexture(this.localProfileAvatarTexture, new NativeImageBackedTexture(ImageUtil.findNativeImage(this.bufferedImage2, true)));
            UserAvatar.setIdentifier(this.localProfileAvatarTexture);
        }
    }

    private void updateCroppedConfigThumbnail() {
        if (this.bufferedImage3 != null) {
            BufferedImage bufferedImage = new BufferedImage(128, 128, 2);
            Graphics2D graphics = bufferedImage.createGraphics();
            graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            float var3 = Math.max(128.0F / this.bufferedImage3.getWidth(), 128.0F / this.bufferedImage3.getHeight());
            float var4 = var3 * this.id_6917;
            int var5 = Math.round(this.bufferedImage3.getWidth() * var4);
            int var6 = Math.round(this.bufferedImage3.getHeight() * var4);
            int var7 = Math.round((128 - var5) / 2.0F + this.id_7536);
            int var8 = Math.round((128 - var6) / 2.0F + this.id_7537);
            graphics.drawImage(this.bufferedImage3, var7, var8, var5, var6, null);
            graphics.dispose();
            this.bufferedImage = bufferedImage;
            this.cfgThumbCropTexture = Moondlc.id("cfg_thumb_crop_" + System.currentTimeMillis());
            mc.getTextureManager().registerTexture(this.cfgThumbCropTexture, new NativeImageBackedTexture(ImageUtil.findNativeImage(this.bufferedImage, true)));
        }
    }

    private static boolean lambdaRenderConfigsContent20(String searchBar, ConfigFile varC) {
        return varC.getName().toLowerCase().contains(searchBar) || varC.getDescription().toLowerCase().contains(searchBar);
    }

    private void lambdaGetOrFetchFriendAvatar24(String unmodifiableList22) {
        BufferedImage headImage = this.fetchHeadImage(unmodifiableList22);
        if (headImage != null) {
            BufferedImage headImage2 = headImage;
            String text = unmodifiableList22.toLowerCase().replaceAll("[^a-z0-9_]", "");
            if (text.isEmpty()) {
                text = "user";
            }

            Identifier friendAvatarTexture = Moondlc.id("friend_avatar_" + text);
            mc.execute(() -> ClickGuiScreen.lambdaGetOrFetchFriendAvatar22(friendAvatarTexture, headImage2, unmodifiableList22));
        } else {
            mc.execute(() -> this.lambdaGetOrFetchFriendAvatar23(unmodifiableList22));
        }
    }

    private static Animation lambdaRenderFullSettingsPanel13(boolean module2, String varK) {
        return new Animation(200L, module2 ? 1.0F : 0.0F, Easing.QUART_OUT);
    }

    private static Animation lambdaRenderDropdownOverlay18(ModeSetting modeSetting) {
        return new Animation(180L, 0.0F, Easing.QUART_OUT);
    }

    private float getOrCreateSliderAnim(SliderSetting slider, float target) {
        Animation animation = this.animationMap3.computeIfAbsent(slider, varK -> ClickGuiScreen.lambdaGetOrCreateSliderAnim15(target, varK));
        animation.animateTo(target);
        return animation.getValue();
    }

    private Identifier getOrFetchFriendAvatar(String unmodifiableList22) {
        if (unmodifiableList22 != null && !unmodifiableList22.trim().isEmpty()) {
            Identifier map62 = (Identifier)map6.get(unmodifiableList22);
            if (map62 != null) {
                return map62;
            }

            if (mc.player != null && mc.player.networkHandler != null) {
                for (PlayerListEntry playerListEntry : mc.player.networkHandler.getPlayerList()) {
                    if (playerListEntry.getProfile() != null && playerListEntry.getProfile().getName() != null && playerListEntry.getProfile().getName().equalsIgnoreCase(unmodifiableList22)) {
                        Identifier texture = playerListEntry.getSkinTextures().texture();
                        if (texture != null) {
                            map6.put(unmodifiableList22, texture);
                            return texture;
                        }
                    }
                }
            }

            if (!newKeySet.contains(unmodifiableList22)) {
                newKeySet.add(unmodifiableList22);
                CompletableFuture.runAsync(() -> this.lambdaGetOrFetchFriendAvatar24(unmodifiableList22));
            }

            return this.getSteveHeadTexture();
        } else {
            return this.getSteveHeadTexture();
        }
    }

    private void renderConfigsContent(UiDrawContext context, float var2, float var3, float var4, float var5, float factor) {
        List<ConfigFile> configFiles = Moondlc.getInstance().getConfigManager().getConfigs();
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color2 = darkMode ? new ClientColor(11.5F, 11.5F, 13.0F, 255.0F) : color;
        ClientColor color5 = darkMode ? color : color3;
        String searchBar = this.searchBar.getText().trim().toLowerCase();
        List<ConfigFile> configFiles2 = configFiles;
        if (!searchBar.isEmpty()) {
            configFiles2 = configFiles.stream().filter(varC -> ClickGuiScreen.lambdaRenderConfigsContent20(searchBar, varC)).collect(Collectors.toList());
        }

        if (configFiles2.isEmpty()) {
            this.renderEmpty(context, var2, var3, var4, var5, texture, "Nothing to find here.", "Please save a configuration first.", factor);
        } else {
            ScissorStack.push(context.getMatrices(), var2 - 2.0F, var3 - 4.0F, var4 + 4.0F, var5 + 8.0F);
            float var13 = 8.0F;
            float width6 = (var4 - var13 * 2.0F) / 3.0F;
            float var15 = 0.0F;
            float height = 48.0F;
            float var17 = (float)(-this.scrollHandler.getScroll());
            String name = Moondlc.getInstance().getConfigManager().getName();

            for (ConfigFile configFile : configFiles2) {
                float x = var2 + var15 * (width6 + var13);
                float y = var3 + var17;
                if (y + height > var3 && y < var3 + var5) {
                    boolean forward = MouseHoverUtil.isHovered(x, y, width6, height, context);
                    Animation cfgCardAnimation = this.getThemeAnim("cfg_card_" + configFile.getName());
                    cfgCardAnimation.animate(forward);
                    float cfgCardAnimation2 = cfgCardAnimation.getValue();
                    if (forward) {
                        CursorManager.setCursor(CursorType.HAND);
                    }

                    ClientColor color6 = ThemeSettings.getInstance().computeColor(x);
                    boolean var27 = configFile.getName().equalsIgnoreCase(name);
                    float y3 = y - cfgCardAnimation2 * 1.5F;
                    if (cfgCardAnimation2 > 0.01F) {
                        context.drawShadow(x, y3 + 2.0F, width6, height, 12.0F, BorderRadius.all(6.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.18F * cfgCardAnimation2 * factor));
                    }

                    context.drawRoundedRect(x, y3, width6, height, BorderRadius.all(6.0F), color2.multiplyAlpha(factor));
                    if (var27) {
                        context.drawRoundedBorder(x, y3, width6, height, 0.08F, BorderRadius.all(6.0F), color6.multiplyAlpha(factor));
                    }

                    Identifier configServerIcon = this.getConfigServerIcon(configFile);
                    float width8 = 34.0F;
                    float x3 = x + 7.0F;
                    float y4 = y3 + (height - width8) / 2.0F;
                    context.drawSquircleTexture(configServerIcon, x3, y4, width8, width8, 1.4F, BorderRadius.all(6.0F), color.multiplyAlpha(factor));
                    float x4 = x + 48.0F;
                    float y5 = y3 + 6.5F;
                    context.drawText(MsdfFonts.SEMIBOLD.withSize(7.5F), configFile.getName(), x4, y5, color5.multiplyAlpha(factor));
                    float y6 = y3 + 18.5F;
                    float width = MsdfFonts.LUCIDE.withSize(6.5F).getWidth("\ue426");
                    context.drawText(MsdfFonts.LUCIDE.withSize(6.5F), "\ue426", x4, y6 + 1.2F, (darkMode ? new ClientColor(150.0F, 150.0F, 160.0F, 255.0F) : color4).multiplyAlpha(factor));
                    float x5 = x4 + width + 4.0F;
                    List list = configFile.getTags();
                    if (list == null || list.isEmpty()) {
                        list = List.of("HvH", "Visuals");
                    }

                    ClientColor color7 = darkMode ? new ClientColor(170.0F, 170.0F, 180.0F, 255.0F) : color3.multiplyAlpha(0.8F);
                    float var40 = x + width6 - 6.0F;

                    for (int i = 0; i < Math.min(list.size(), 3); i++) {
                        String text = (String)list.get(i);
                        float width2 = MsdfFonts.REGULAR.withSize(5.5F).getWidth(text);
                        if (x5 + width2 > var40) {
                            break;
                        }

                        context.drawText(MsdfFonts.REGULAR.withSize(5.5F), text, x5, y6, color7.multiplyAlpha(factor));
                        x5 += width2 + 6.0F;
                    }

                    float var61 = y3 + 31.0F;
                    String text = var27 ? "Update" : "Load";
                    float width2 = MsdfFonts.LUCIDE.withSize(6.0F).getWidth("\ue0bd");
                    float width3 = MsdfFonts.SEMIBOLD.withSize(5.5F).getWidth(text);
                    float width7 = width2 + width3 + 10.0F;
                    float height2 = 12.0F;
                    float x2 = x + width6 - width7 - 6.0F;
                    float y2 = var61 - 1.0F;
                    boolean hovered = MouseHoverUtil.isHovered(x2, y2, width7, height2, context);
                    if (hovered) {
                        CursorManager.setCursor(CursorType.HAND);
                    }

                    ClientColor color3 = color6.multiplyAlpha(hovered ? 1.0F : 0.85F);
                    context.drawRoundedRect(x2, y2, width7, height2, BorderRadius.all(3.0F), color3.multiplyAlpha(factor));
                    float var51 = width2 + 2.5F + width3;
                    float x6 = x2 + (width7 - var51) / 2.0F;
                    context.drawText(MsdfFonts.LUCIDE.withSize(6.0F), "\ue0bd", x6, y2 + 4.2F, color.multiplyAlpha(factor));
                    context.drawText(MsdfFonts.SEMIBOLD.withSize(5.5F), text, x6 + width2 + 2.5F, y2 + 3.0F, color.multiplyAlpha(factor));
                    float width4 = MsdfFonts.LUCIDE.withSize(6.5F).getWidth("\ue058");
                    float x7 = x2 - width4 - 6.0F;
                    float y7 = y2 + 4.0F;
                    boolean hovered2 = MouseHoverUtil.isHovered(x7 - 2.0F, y7 - 2.0F, width4 + 4.0F, 13.0, context);
                    if (hovered2) {
                        CursorManager.setCursor(CursorType.HAND);
                    }

                    ClientColor color = hovered2 ? new ClientColor(255.0F, 60.0F, 60.0F, 255.0F) : color10;
                    context.drawText(MsdfFonts.LUCIDE.withSize(6.5F), "\ue058", x7, y7, color.multiplyAlpha(factor));
                    float width5 = MsdfFonts.LUCIDE.withSize(6.0F).getWidth("\ue24f");
                    context.drawText(MsdfFonts.LUCIDE.withSize(6.0F), "\ue24f", x4, var61 + 2.5F, (darkMode ? new ClientColor(150.0F, 150.0F, 160.0F, 255.0F) : color4).multiplyAlpha(factor));
                    float x8 = x4 + width5 + 3.5F;
                    String text2 = configFile.id_1237();
                    context.drawText(MsdfFonts.REGULAR.withSize(5.5F), text2, x8, var61 + 1.8F, (darkMode ? new ClientColor(150.0F, 150.0F, 160.0F, 255.0F) : color4).multiplyAlpha(factor));
                }

                if (++var15 >= 3.0F) {
                    var15 = 0.0F;
                    var17 += height + var13;
                }
            }

            if (var15 != 0.0F) {
                var17 += height + var13;
            }

            this.scrollHandler.setMinScroll(-(var17 - var5 + 8.0F));
            ScissorStack.pop();
        }
    }

    private void renderProfileStatus(UiDrawContext context, float var2, float var3, float var4, float factor) {
        this.animation10.animateTo(1.0F);
        float animation10 = this.animation10.getValue();
        float width = var4 * (0.72F + 0.28F * animation10);
        float x = var2 + var4 / 2.0F - width / 2.0F;
        float y = var3 + var4 / 2.0F - width / 2.0F;
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color2 = darkMode ? new ClientColor(24.0F, 24.0F, 27.0F, 255.0F) : color;
        context.drawRoundedRect(var2 - 1.0F, var3 - 1.0F, var4 + 2.0F, var4 + 2.0F, BorderRadius.all((var4 + 2.0F) / 2.0F), color2.multiplyAlpha(factor));
        if (this.status == UserStatus.Cls_457) {
            context.drawRoundedRect(x, y, width, width, BorderRadius.all(width / 2.0F), color8.multiplyAlpha(factor));
        } else if (this.status == UserStatus.id_7414) {
            context.drawRoundedTexture(statusDndTexture, x, y, width, width, BorderRadius.all(width / 2.0F), color.multiplyAlpha(factor));
        } else {
            context.drawRoundedTexture(statusInvisibleTexture, x, y, width, width, BorderRadius.all(width / 2.0F), color.multiplyAlpha(factor));
        }
    }

    private float getSidebarLogoSeparatorY(float var1) {
        return var1 + 5.0F + 48.0F + 5.0F;
    }

    private static Animation lambdaRenderRangeRow17(float initialValue, RangeSetting varK) {
        return new Animation(120L, initialValue, Easing.QUART_OUT);
    }

    private void renderThemeCardHeader(UiDrawContext context, float x, float y, float width, String text, String text2) {
        ThemeSettings themeSettings = ThemeSettings.getInstance();
        boolean darkMode = themeSettings.isDarkMode();
        ClientColor color2 = darkMode ? new ClientColor(16.0F, 16.0F, 18.0F, 255.0F) : color;
        ClientColor color = darkMode ? new ClientColor(26.0F, 26.0F, 28.0F, 255.0F) : color5;
        ClientColor black = darkMode ? new ClientColor(250.0F, 250.0F, 250.0F, 255.0F) : color3;
        ClientColor black2 = darkMode ? new ClientColor(161.0F, 161.0F, 170.0F, 255.0F) : color4;
        context.drawRoundedRect(x, y, width, 110.0F, BorderRadius.all(6.0F), color2);
        context.drawRoundedBorder(x, y, width, 110.0F, 0.18F, BorderRadius.all(6.0F), color);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), text, x + 10.0F, y + 8.0F, black);
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), text2, x + 10.0F, y + 20.0F, black2);
    }

    private static Animation lambdaGetThemeAnim25(String text) {
        return new Animation(150L, Easing.CUBIC_OUT);
    }

    private void renderFriendsContent(UiDrawContext context, float x, float y, float width2, float height, float factor) {
        List<String> unmodifiableList = Moondlc.getInstance().getFriendManager().unmodifiableList();
        String searchBar = this.searchBar.getText().trim().toLowerCase();
        List<String> unmodifiableList2 = unmodifiableList;
        if (!searchBar.isEmpty()) {
            unmodifiableList2 = unmodifiableList.stream().filter(varS -> this.lambdaRenderFriendsContent21(searchBar, unmodifiableList, varS)).collect(Collectors.toList());
        }

        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color5 = darkMode ? new ClientColor(16.0F, 16.0F, 18.0F, 255.0F) : new ClientColor(206.0F, 206.0F, 206.0F, 255.0F);
        ClientColor black = darkMode ? color : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        if (darkMode) {
            new ClientColor(135.0F, 135.0F, 145.0F, 255.0F);
        } else {
            new ClientColor(105.0F, 105.0F, 110.0F, 255.0F);
        }

        if (unmodifiableList2.isEmpty()) {
            float var44 = x + width2 / 2.0F;
            float var45 = y + height / 2.0F;
            ClientColor color2 = (darkMode ? color : color3).multiplyAlpha(factor);
            ClientColor color = (darkMode ? color4 : new ClientColor(120.0F, 120.0F, 125.0F, 255.0F)).multiplyAlpha(factor);
            context.drawTexture(texture, var44 - 22.0F, var45 - 38.0F, 44.0F, 44.0F, color);
            context.drawCenteredText(MsdfFonts.BOLD.withSize(11.0F), "U don’t have any Friends", var44, var45 + 14.0F, color2);
            context.drawCenteredText(MsdfFonts.REGULAR.withSize(7.5F), "Go find GF lmao stfu .", var44, var45 + 28.0F, color);
        } else {
            ScissorStack.push(context.getMatrices(), x, y, width2, height);
            float var14 = 8.0F;
            float width3 = (width2 - var14) / 2.0F;
            float var16 = 0.0F;
            float height2 = 36.0F;
            float var18 = (float)(-this.scrollHandler.getScroll());

            for (int i = 0; i < unmodifiableList2.size(); i++) {
                String unmodifiableList22 = (String)unmodifiableList2.get(i);
                int var21 = unmodifiableList.indexOf(unmodifiableList22);
                float x3 = x + var16 * (width3 + var14);
                float y2 = y + var18;
                if (y2 + height2 > y && y2 < y + height) {
                    if (!darkMode) {
                        context.drawShadow(x3, y2 + 1.0F, width3, height2, 6.0F, BorderRadius.all(5.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.1F * factor));
                    }

                    context.drawRoundedRect(x3, y2, width3, height2, BorderRadius.all(5.0F), color5.multiplyAlpha(factor));
                    if (!darkMode) {
                        context.drawRoundedBorder(x3, y2, width3, height2, 0.2F, BorderRadius.all(5.0F), new ClientColor(190.0F, 190.0F, 190.0F, 255.0F).multiplyAlpha(factor));
                    }

                    float width4 = 25.0F;
                    float x4 = x3 + 5.0F;
                    float y3 = y2 + (height2 - width4) / 2.0F;
                    ClientColor color2 = darkMode ? new ClientColor(24.0F, 24.0F, 28.0F, 255.0F) : new ClientColor(180.0F, 180.0F, 180.0F, 255.0F);
                    context.drawRoundedRect(x4, y3, width4, width4, BorderRadius.all(4.0F), color2.multiplyAlpha(factor));
                    Identifier orFetchFriendAvatar = this.getOrFetchFriendAvatar(unmodifiableList22);
                    if (orFetchFriendAvatar != null) {
                        context.drawRoundedTexture(orFetchFriendAvatar, x4, y3, width4, width4, BorderRadius.all(4.0F), color.multiplyAlpha(factor));
                    }

                    boolean friendOnline = this.isFriendOnline(unmodifiableList22);
                    ClientColor color4 = friendOnline ? new ClientColor(38.0F, 192.0F, 48.0F, 255.0F) : new ClientColor(178.0F, 11.0F, 11.0F, 255.0F);
                    float width5 = 6.0F;
                    float x5 = x4 + width4 - width5 + 0.5F;
                    float y4 = y3 + width4 - width5 + 0.5F;
                    context.drawRoundedRect(x5 - 0.8F, y4 - 0.8F, width5 + 1.6F, width5 + 1.6F, BorderRadius.all((width5 + 1.6F) / 2.0F), color5.multiplyAlpha(factor));
                    context.drawRoundedRect(x5, y4, width5, width5, BorderRadius.all(width5 / 2.0F), color4.multiplyAlpha(factor));
                    float x2 = x3 + width4 + 8.0F;
                    String text = this.getFriendDisplayName(unmodifiableList22, var21);
                    if (unmodifiableList22.equals(this.unmodifiableList22)) {
                        this.friendAliasBar.setX(x2);
                        this.friendAliasBar.setY(y2 + 1.5F);
                        this.friendAliasBar.setWidth(width3 - (x2 - x3) - 20.0F);
                        this.friendAliasBar.setHeight(14.0F);
                        this.friendAliasBar.setBlack(black);
                        this.friendAliasBar.render(context);
                    } else {
                        float width = MsdfFonts.BOLD.withSize(8.5F).getWidth(text);
                        context.drawText(MsdfFonts.BOLD.withSize(8.5F), text, x2, y2 + 6.0F, black.multiplyAlpha(factor));
                        float x6 = x2 + width + 3.5F;
                        float y5 = y2 + 5.0F;
                        float width6 = 7.5F;
                        boolean hovered = MouseHoverUtil.isHovered(x6 - 2.0F, y5 - 2.0F, width6 + 4.0F, width6 + 4.0F, context);
                        ClientColor color6 = hovered ? (darkMode ? color : color3) : (darkMode ? new ClientColor(180.0F, 180.0F, 190.0F, 255.0F) : new ClientColor(100.0F, 100.0F, 105.0F, 255.0F));
                        context.drawTexture(texture2, x6, y5, width6, width6, color6.multiplyAlpha(factor));
                        if (hovered) {
                            CursorManager.setCursor(CursorType.HAND);
                        }
                    }

                    ClientColor color = darkMode ? new ClientColor(165.0F, 165.0F, 175.0F, 255.0F) : new ClientColor(115.0F, 115.0F, 120.0F, 255.0F);
                    context.drawText(MsdfFonts.REGULAR.withSize(6.8F), "#" + unmodifiableList22, x2, y2 + 18.0F, color.multiplyAlpha(factor));
                    float width = 9.5F;
                    float x6 = x3 + width3 - width - 6.5F;
                    float y5 = y2 + 5.5F;
                    boolean forward = MouseHoverUtil.isHovered(x6 - 2.0F, y5 - 2.0F, width + 4.0F, width + 4.0F, context);
                    Animation friendRmAnimation = this.getThemeAnim("friend_rm_" + unmodifiableList22);
                    friendRmAnimation.animate(forward);
                    float progress = friendRmAnimation.getValue();
                    ClientColor color3 = (darkMode ? new ClientColor(160.0F, 160.0F, 170.0F, 255.0F) : new ClientColor(100.0F, 100.0F, 105.0F, 255.0F)).interpolate(color10, progress);
                    context.drawTexture(texture3, x6, y5, width, width, color3.multiplyAlpha(factor));
                    if (forward) {
                        CursorManager.setCursor(CursorType.HAND);
                    }
                }

                if (++var16 >= 2.0F) {
                    var16 = 0.0F;
                    var18 += height2 + var14;
                }
            }

            if (var16 != 0.0F) {
                var18 += height2 + var14;
            }

            this.scrollHandler.setMinScroll(-(var18 - height + 8.0F));
            ScissorStack.pop();
        }
    }

    private float getProfileTextAlpha(float var1) {
        return Math.max(0.0F, Math.min(1.0F, (var1 - 70.0F) / 80.0F));
    }

    public void closeDockedSettings() {
        this.moduleCard3 = null;
    }

    private void renderConfigActionsModal(UiDrawContext context) {
        this.animation7.animateTo(this.id_7529 ? 0.0F : 1.0F);
        float factor = this.animation7.getValue();
        if (factor <= 0.01F && this.id_7529) {
            this.id_7120 = false;
            this.id_7529 = false;
            this.configFile = null;
            this.blurConfigFields();
        } else if (this.configFile == null) {
            this.id_7529 = true;
        } else {
            if (this.id_0231) {
                this.Cls_098 = context.getMouseX() - this.id_7531;
                this.Cls_707 = context.getMouseY() - this.id_6458;
            }

            float x2 = this.Cls_098;
            float y3 = this.Cls_707;
            float width2 = 240.0F;
            float height2 = 154.0F;
            boolean darkMode = ThemeSettings.getInstance().isDarkMode();
            ClientColor color7 = ThemeSettings.getInstance().computeColor(x2);
            ClientColor color8 = darkMode ? new ClientColor(24.0F, 24.0F, 27.0F, 255.0F) : color;
            ClientColor color9 = darkMode ? new ClientColor(39.0F, 39.0F, 42.0F, 255.0F) : color5;
            ClientColor black = darkMode ? color : color3;
            ClientColor color3 = darkMode ? new ClientColor(32.0F, 32.0F, 36.0F, 255.0F) : color6;
            context.pushMatrix();
            WorldRenderUtil.pushScaled(context.getMatrices(), x2 + width2 / 2.0F, y3 + height2 / 2.0F, 0.9F + 0.1F * factor);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            context.drawShadow(x2, y3, width2, height2, 22.0F, BorderRadius.all(8.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.22F * factor));
            context.drawRoundedRect(x2, y3, width2, height2, BorderRadius.all(8.0F), color9.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 1.0F, y3 + 1.0F, width2 - 2.0F, height2 - 2.0F, BorderRadius.all(7.0F), color8.multiplyAlpha(factor));
            context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), "Config settings", x2 + 12.0F, y3 + 8.0F, black.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 12.0F, y3 + 21.0F, 28.0F, 2.0F, BorderRadius.all(1.0F), color7.multiplyAlpha(factor));
            float x = x2 + width2 - 18.0F;
            boolean hovered = MouseHoverUtil.isHovered(x, y3 + 7.5F, 10.0, 10.0, context);
            context.drawTexture(texture3, x, y3 + 7.5F, 10.0F, 10.0F, (hovered ? color10 : black).multiplyAlpha(factor));
            context.drawRect(x2, y3 + 25.0F, width2, 0.5F, (darkMode ? new ClientColor(45.0F, 45.0F, 50.0F, 255.0F) : color5).multiplyAlpha(factor));
            ClientColor color6 = this.configNameBar2.isFocused() ? color7 : (darkMode ? new ClientColor(50.0F, 50.0F, 55.0F, 255.0F) : color5);
            context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "Name", x2 + 12.0F, y3 + 34.0F, color4.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 50.0F, y3 + 30.0F, width2 - 62.0F, 16.0F, BorderRadius.all(4.0F), color6.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 51.0F, y3 + 31.0F, width2 - 64.0F, 14.0F, BorderRadius.all(3.0F), color3.multiplyAlpha(factor));
            this.configNameBar2.setBounds(x2 + 50.0F, y3 + 30.0F, width2 - 62.0F, 16.0F);
            this.configNameBar2.setBlack(black);
            this.configNameBar2.render(context);
            ClientColor color11 = this.descriptionBar2.isFocused() ? color7 : (darkMode ? new ClientColor(50.0F, 50.0F, 55.0F, 255.0F) : color5);
            context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "Desc", x2 + 12.0F, y3 + 54.0F, color4.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 50.0F, y3 + 50.0F, width2 - 62.0F, 16.0F, BorderRadius.all(4.0F), color11.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 51.0F, y3 + 51.0F, width2 - 64.0F, 14.0F, BorderRadius.all(3.0F), color3.multiplyAlpha(factor));
            this.descriptionBar2.setBounds(x2 + 50.0F, y3 + 50.0F, width2 - 62.0F, 16.0F);
            this.descriptionBar2.setBlack(black);
            this.descriptionBar2.render(context);
            ClientColor color12 = this.menuSearchBar2.isFocused() ? color7 : (darkMode ? new ClientColor(50.0F, 50.0F, 55.0F, 255.0F) : color5);
            context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "Tags", x2 + 12.0F, y3 + 74.0F, color4.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 50.0F, y3 + 70.0F, width2 - 62.0F, 16.0F, BorderRadius.all(4.0F), color12.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 51.0F, y3 + 71.0F, width2 - 64.0F, 14.0F, BorderRadius.all(3.0F), color3.multiplyAlpha(factor));
            this.menuSearchBar2.setBounds(x2 + 50.0F, y3 + 70.0F, width2 - 62.0F, 16.0F);
            this.menuSearchBar2.setBlack(black);
            this.menuSearchBar2.render(context);
            ClientColor color13 = this.pngImagePathBar2.isFocused() ? color7 : (darkMode ? new ClientColor(50.0F, 50.0F, 55.0F, 255.0F) : color5);
            context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "Image", x2 + 12.0F, y3 + 94.0F, color4.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 50.0F, y3 + 90.0F, width2 - 62.0F, 16.0F, BorderRadius.all(4.0F), color13.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 51.0F, y3 + 91.0F, width2 - 64.0F, 14.0F, BorderRadius.all(3.0F), color3.multiplyAlpha(factor));
            this.pngImagePathBar2.setBounds(x2 + 50.0F, y3 + 90.0F, width2 - 62.0F, 16.0F);
            this.pngImagePathBar2.setBlack(black);
            this.pngImagePathBar2.render(context);
            float y = y3 + 111.0F;
            float y2 = y3 + 128.0F;
            float height = 13.0F;
            float width = (width2 - 30.0F) / 2.0F;
            boolean hovered2 = MouseHoverUtil.isHovered(x2 + 10.0F, y, width, height, context);
            boolean hovered3 = MouseHoverUtil.isHovered(x2 + 20.0F + width, y, width, height, context);
            boolean hovered4 = MouseHoverUtil.isHovered(x2 + 10.0F, y2, width, height, context);
            boolean hovered5 = MouseHoverUtil.isHovered(x2 + 20.0F + width, y2, width, height, context);
            this.renderAccentButton(context, x2 + 10.0F, y, width, height, "Update", this.animation17.animateTo(hovered2 ? 1.0F : 0.0F), factor);
            this.renderAccentButton(context, x2 + 20.0F + width, y, width, height, "Rename", this.animation18.animateTo(hovered3 ? 1.0F : 0.0F), factor);
            this.renderAccentButton(context, x2 + 10.0F, y2, width, height, "Load", this.animation19.animateTo(hovered4 ? 1.0F : 0.0F), factor);
            float progress = this.animation20.animateTo(hovered5 ? 1.0F : 0.0F);
            ClientColor color4;
            ClientColor color5;
            if (darkMode) {
                ClientColor color2 = new ClientColor(40.0F, 24.0F, 27.0F, 255.0F);
                color4 = color2.interpolate(color10, progress);
                color5 = hovered5 ? color : color10;
            } else {
                ClientColor color2 = new ClientColor(254.0F, 226.0F, 226.0F, 255.0F);
                ClientColor other = new ClientColor(239.0F, 68.0F, 68.0F, 255.0F);
                color4 = color2.interpolate(other, progress);
                color5 = hovered5 ? color : new ClientColor(220.0F, 38.0F, 38.0F, 255.0F);
            }

            context.drawRoundedRect(x2 + 20.0F + width, y2, width, height, BorderRadius.all(3.0F), color4.multiplyAlpha(factor));
            if (!darkMode) {
                ClientColor color = new ClientColor(252.0F, 165.0F, 165.0F, 255.0F).interpolate(new ClientColor(220.0F, 38.0F, 38.0F, 255.0F), progress);
                context.drawRoundedBorder(x2 + 20.0F + width, y2, width, height, 0.18F, BorderRadius.all(3.0F), color.multiplyAlpha(factor));
            }

            context.drawTexture(texture4, x2 + 28.0F + width, y2 + 2.0F, 9.0F, 9.0F, color5.multiplyAlpha(factor));
            context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.2F), "Delete", x2 + 20.0F + width + width / 2.0F + 4.0F, y2 + 4.0F, color5.multiplyAlpha(factor));
            if (hovered || hovered2 || hovered3 || hovered4 || hovered5 || MouseHoverUtil.isHovered(x2 + 50.0F, y3 + 30.0F, width2 - 62.0F, 76.0, context)) {
                CursorManager.setCursor(CursorType.HAND);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            context.popMatrix();
        }
    }

    private static Animation lambdaRenderSidebar9(String text) {
        return new Animation(220L, 0.0F, Easing.QUART_OUT);
    }

    private File getProfileStateFile() {
        return new File(FileManager.FILE, "modern_profile.json");
    }

    private float getOrCreateBoolAnim(BooleanSetting booleanSetting) {
        Animation animation = this.animationMap2.computeIfAbsent(booleanSetting, varK -> ClickGuiScreen.lambdaGetOrCreateBoolAnim14(booleanSetting, varK));
        animation.animate(booleanSetting.isEnabled());
        return animation.getValue();
    }

    private float getProfileTextWidth(float var1, float var2) {
        return Math.max(0.0F, this.getProfileBrushX(var1, var2) - this.getProfileNameX(var1) - 6.0F);
    }

    private void renameSelectedConfig() {
        if (this.configFile != null) {
            String configNameBar2 = this.configNameBar2.getText().trim().replace("\"", "");
            if (!configNameBar2.isEmpty() && !configNameBar2.equalsIgnoreCase(this.configFile.getName())) {
                ConfigFile configFile = Moondlc.getInstance().getConfigManager().computeConfigFile(configNameBar2, true);
                if (configFile == null) {
                    File file = new File(this.configFile.toFile().getParentFile(), configNameBar2 + ".moon");
                    if (this.configFile.toFile().renameTo(file)) {
                        Moondlc.getInstance().getConfigManager().id_1393();
                        this.configFile = Moondlc.getInstance().getConfigManager().computeConfigFile(configNameBar2, true);
                        if (this.configFile != null) {
                            this.setFieldText(this.configNameBar2, this.configFile.getName());
                        }
                    }
                }
            }
        }
    }

    public void openFlyingSettingsTab(ModuleCard moduleCard, float mouseX, float y3) {
        if (moduleCard.hasVisibleSettings()) {
            for (SettingsPanel settingsPanel : this.settingsPanels) {
                if (settingsPanel.getModuleCard() == moduleCard && settingsPanel.isOpen()) {
                    settingsPanel.close();
                    return;
                }
            }

            for (SettingsPanel settingsPanel : this.settingsPanels) {
                settingsPanel.close();
            }

            this.settingsPanels.removeIf(ClickGuiScreen::lambdaOpenFlyingSettingsTab4);
            float scaledWidth = SCREEN_SIZE.getScaledWidth();
            float scaledHeight = SCREEN_SIZE.getScaledHeight();
            float var6 = 185.0F;
            float var7 = 10.0F;
            float var8 = 8.0F;
            float var9 = 600.0F + var7 + var6 + var8;
            if (this.bounds.getX() + var9 > scaledWidth) {
                float x = Math.max(var8, scaledWidth - var9);
                this.bounds.setX(x);
            }

            float x = Math.min(this.bounds.getX() + 600.0F + var7, scaledWidth - var6 - var8);
            float y = this.bounds.getY();
            float var12 = Math.min(250.0F, 200.0F);
            float y2 = y;
            if (y2 + var12 > scaledHeight - var8) {
                y2 = Math.max(var8, scaledHeight - var12 - var8);
            }

            SettingsPanel settingsPanel = new SettingsPanel(moduleCard, this, x, y2);
            this.settingsPanels.add(settingsPanel);
        }
    }

    private static Animation lambdaRenderSidebar10(String text) {
        return new Animation(220L, 0.0F, Easing.QUART_OUT);
    }

    public void openFloatingSettings(ModuleCard moduleCard, float x, float y) {
        this.list3.removeIf(varW -> ClickGuiScreen.lambdaOpenFloatingSettings3(moduleCard, varW));
        this.list3.add(new ModuleSettingsPopup(moduleCard, x, y));
    }

    private void renderProfileAvatar(UiDrawContext context, float x, float y, float width, float factor) {
        Identifier texture = this.localProfileAvatarTexture != null ? this.localProfileAvatarTexture : UserAvatar.getIdentifier();
        context.drawRoundedTexture(texture, x, y, width, width, BorderRadius.all(width / 2.0F), color.multiplyAlpha(factor));
    }

    private static boolean lambdaRenderModuleGrid12(ModuleCard moduleCard, ModuleSettingsPopup varW) {
        return varW.getModuleCard() == moduleCard;
    }

    private void renderFullSettingsPanel(UiDrawContext context, float x4, float y6, float x, float y, float width2, float factor2) {
        this.animation26.animateTo(1.0F);
        float factor = Math.min(1.0F, this.animation26.getValue()) * factor2;
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor black2 = (darkMode ? color : color3).multiplyAlpha(factor);
        ClientColor other = ThemeSettings.getInstance().computeColor(x).multiplyAlpha(factor);
        boolean hovered = MouseHoverUtil.isHovered(x, y, 52.0, 16.0, context);
        if (hovered) {
            CursorManager.setCursor(CursorType.HAND);
        }

        ClientColor black = (hovered ? (darkMode ? color : color3) : color4).multiplyAlpha(factor);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), "← Back", x, y + 1.0F, black);
        IModule module = this.moduleCard.getModule();
        context.drawText(MsdfFonts.BOLD.withSize(16.0F), module.getName(), x, y + 22.0F, black2);
        context.drawText(MsdfFonts.REGULAR.withSize(7.5F), module.getDescription(), x, y + 40.0F, color4.multiplyAlpha(factor));
        boolean module2 = module.isEnabled();
        Animation animation = this.animationMap.computeIfAbsent("mod_toggle_" + module.getName(), varK -> ClickGuiScreen.lambdaRenderFullSettingsPanel13(module2, varK));
        animation.animateTo(module2 ? 1.0F : 0.0F);
        float progress = animation.getValue();
        float width = 24.0F;
        float height = 14.0F;
        float x2 = x4 + 600.0F - 14.0F - 34.0F;
        float y2 = y + 22.0F;
        ClientColor color4 = (darkMode ? new ClientColor(45.0F, 45.0F, 50.0F, 255.0F) : new ClientColor(209.0F, 213.0F, 219.0F, 255.0F)).multiplyAlpha(factor);
        ClientColor color2 = color4.interpolate(other, progress);
        context.drawRoundedRect(x2, y2, width, height, BorderRadius.all(7.0F), color2);
        float width3 = 10.0F;
        float x3 = x2 + 2.0F + 10.0F * progress;
        ClientColor color3 = (darkMode ? (progress > 0.5F ? color : new ClientColor(18.0F, 18.0F, 20.0F, 255.0F)) : color).multiplyAlpha(factor);
        context.drawRoundedRect(x3, y2 + 2.0F, width3, width3, BorderRadius.all(5.0F), color3);
        if (MouseHoverUtil.isHovered(x2, y2, width, height, context)) {
            CursorManager.setCursor(CursorType.HAND);
        }

        float y4 = y + 56.0F;
        ClientColor color = (darkMode ? new ClientColor(36.0F, 36.0F, 40.0F, 150.0F) : color5).multiplyAlpha(factor);
        context.drawRect(x, y4, width2, 0.5F, color);
        float y3 = y4 + 4.0F;
        float height2 = 390.0F - (y3 - y6) - 14.0F + 6.0F;
        float var31 = (float)(-this.scrollHandler2.getScroll());
        ScissorStack.push(context.getMatrices(), x, y3, width2, height2);
        float y5 = y3 + var31;
        float var33 = 0.0F;
        ArrayList<ModeSetting> modeSettings = new ArrayList<>();

        for (Setting setting : module.getSettings()) {
            if (setting.isVisible()) {
                if (setting instanceof ModeSetting modeSetting) {
                    modeSettings.add(modeSetting);
                }

                float var40 = this.renderSettingRow(context, setting, x, y5, width2, y3, y3 + height2, factor, darkMode, other, black2);
                y5 += var40 + 4.0F;
                var33 += var40 + 4.0F;
            }
        }

        this.scrollHandler2.setMinScroll(-Math.max(0.0F, var33 - height2 + 8.0F));
        ScissorStack.pop();

        for (ModeSetting modeSetting : modeSettings) {
            this.renderDropdownOverlay(context, modeSetting, other, black2, factor, darkMode);
        }

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private boolean lambdaRenderModuleGrid11(CategoryButton categoryButton) {
        return categoryButton.getMenuCategory() == this.combat;
    }

    private static Animation lambdaRenderColorRow19(ColorSetting colorSetting) {
        return new Animation(220L, 0.0F, Easing.QUART_OUT);
    }

    private float getSidebarTextAlpha(float var1) {
        return Math.max(0.0F, Math.min(1.0F, (var1 - 35.0F) / 115.0F));
    }

    private void renderThemesContent(UiDrawContext context, float x14, float y9, float var4, float var5, float factor2) {
        ThemeSettings themeSettings = ThemeSettings.getInstance();
        boolean darkMode = themeSettings.isDarkMode();
        boolean forward2 = themeSettings.isAnimatedGradient();
        ClientColor black3 = (darkMode ? new ClientColor(250.0F, 250.0F, 250.0F, 255.0F) : color3).multiplyAlpha(factor2);
        ClientColor black = black3;
        ClientColor black2 = (darkMode ? new ClientColor(140.0F, 144.0F, 154.0F, 255.0F) : color4).multiplyAlpha(factor2);
        ClientColor color4 = (darkMode ? new ClientColor(20.0F, 20.0F, 23.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F)).multiplyAlpha(factor2);
        ClientColor color2 = (darkMode ? new ClientColor(11.5F, 11.5F, 13.0F, 255.0F) : color).multiplyAlpha(factor2);
        ClientColor other = themeSettings.computeColor(x14).multiplyAlpha(factor2);
        ClientColor color11 = (darkMode ? new ClientColor(18.0F, 18.0F, 21.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F)).multiplyAlpha(factor2);
        ClientColor color9 = (darkMode ? new ClientColor(16.0F, 16.0F, 18.5F, 255.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 255.0F)).multiplyAlpha(factor2);
        ClientColor color5 = (darkMode ? new ClientColor(140.0F, 140.0F, 150.0F, 255.0F) : new ClientColor(140.0F, 140.0F, 148.0F, 255.0F)).multiplyAlpha(factor2);
        float var19 = 8.0F;
        float width10 = Math.round((var4 - var19 * 2.0F) * 0.31F);
        float width11 = Math.round((var4 - var19 * 2.0F) * 0.38F);
        float width12 = var4 - var19 * 2.0F - width10 - width11;
        float x6 = x14;
        float x7 = x14 + width10 + var19;
        float x9 = x7 + width11 + var19;
        float y4 = y9;
        float height3 = 84.0F;
        context.drawRoundedRect(x6, y4, width10, height3, BorderRadius.all(6.0F), color2);
        context.drawRoundedBorder(x6, y4, width10, height3, 0.18F, BorderRadius.all(6.0F), color4);
        context.drawTexture(paletteTexture, x6 + 10.0F, y4 + 8.0F, 10.0F, 10.0F, color5);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), "Main color", x6 + 24.0F, y4 + 9.5F, black);
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "Choose the main gui theme.", x6 + 10.0F, y4 + 21.0F, black2);
        float width7 = (width10 - 26.0F) / 2.0F;
        float height = 36.0F;
        float x = x6 + 10.0F;
        float y = y4 + 33.0F;
        float x2 = x + width7 + 6.0F;
        boolean var33 = !darkMode;
        boolean darkMode2 = darkMode;
        Animation lightHovAnimation = this.getThemeAnim("light_hov");
        Animation darkHovAnimation = this.getThemeAnim("dark_hov");
        lightHovAnimation.animate(MouseHoverUtil.isHovered(x, y, width7, height, context));
        darkHovAnimation.animate(MouseHoverUtil.isHovered(x2, y, width7, height, context));
        float lightHovAnimation2 = lightHovAnimation.getValue();
        float darkHovAnimation2 = darkHovAnimation.getValue();
        if (lightHovAnimation2 > 0.01F || darkHovAnimation2 > 0.01F) {
            CursorManager.setCursor(CursorType.HAND);
        }

        ClientColor color6 = var33 ? other : color4.interpolate(other, lightHovAnimation2 * 0.5F);
        context.drawRoundedRect(x, y, width7, height, BorderRadius.all(6.0F), color.multiplyAlpha(factor2));
        context.drawRoundedBorder(x, y, width7, height, 0.18F, BorderRadius.all(6.0F), color6);
        context.drawRect(x + 5.0F, y + 4.0F, 8.0F, 28.0F, new ClientColor(244.0F, 244.0F, 245.0F, 255.0F).multiplyAlpha(factor2));
        context.drawRoundedRect(x + 16.0F, y + 7.0F, width7 - 22.0F, 3.5F, BorderRadius.all(1.75F), new ClientColor(228.0F, 228.0F, 231.0F, 255.0F).multiplyAlpha(factor2));
        context.drawRoundedRect(x + 16.0F, y + 14.0F, width7 - 22.0F, 3.5F, BorderRadius.all(1.75F), new ClientColor(228.0F, 228.0F, 231.0F, 255.0F).multiplyAlpha(factor2));
        context.drawRoundedRect(x + 16.0F, y + 21.0F, (width7 - 22.0F) * 0.6F, 3.5F, BorderRadius.all(1.75F), new ClientColor(228.0F, 228.0F, 231.0F, 255.0F).multiplyAlpha(factor2));
        context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.5F), "Light", x + width7 / 2.0F, y + height + 3.0F, var33 ? black : black2);
        ClientColor color7 = darkMode2 ? other : color4.interpolate(other, darkHovAnimation2 * 0.5F);
        context.drawRoundedRect(
            x2, y, width7, height, BorderRadius.all(6.0F), (darkMode ? new ClientColor(11.5F, 11.5F, 13.0F, 255.0F) : new ClientColor(18.0F, 18.0F, 20.0F, 255.0F)).multiplyAlpha(factor2)
        );
        context.drawRoundedBorder(x2, y, width7, height, 0.18F, BorderRadius.all(6.0F), color7);
        context.drawRect(x2 + 5.0F, y + 4.0F, 8.0F, 28.0F, new ClientColor(18.0F, 18.0F, 21.0F, 255.0F).multiplyAlpha(factor2));
        context.drawRoundedRect(x2 + 16.0F, y + 7.0F, width7 - 22.0F, 3.5F, BorderRadius.all(1.75F), new ClientColor(30.0F, 30.0F, 34.0F, 255.0F).multiplyAlpha(factor2));
        context.drawRoundedRect(x2 + 16.0F, y + 14.0F, width7 - 22.0F, 3.5F, BorderRadius.all(1.75F), new ClientColor(30.0F, 30.0F, 34.0F, 255.0F).multiplyAlpha(factor2));
        context.drawRoundedRect(x2 + 16.0F, y + 21.0F, (width7 - 22.0F) * 0.6F, 3.5F, BorderRadius.all(1.75F), new ClientColor(30.0F, 30.0F, 34.0F, 255.0F).multiplyAlpha(factor2));
        context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.5F), "Dark", x2 + width7 / 2.0F, y + height + 3.0F, darkMode2 ? black : black2);
        float y5 = y9;
        Animation gradExpandAnimation = this.getThemeAnim("grad_expand");
        gradExpandAnimation.animateTo(forward2 ? 1.0F : 0.0F);
        float factor = gradExpandAnimation.getValue();
        float height4 = 92.0F + factor * 28.0F;
        context.drawRoundedRect(x7, y5, width11, height4, BorderRadius.all(6.0F), color2);
        context.drawRoundedBorder(x7, y5, width11, height4, 0.18F, BorderRadius.all(6.0F), color4);
        ClientColor color8 = (darkMode ? color : color3).multiplyAlpha(factor2);
        context.drawTexture(texture5, x7 + 10.0F, y5 + 8.0F, 10.0F, 10.0F, color8);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), "Accent color", x7 + 24.0F, y5 + 9.5F, black);
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "Accent color of the gui.", x7 + 10.0F, y5 + 21.0F, black2);
        float var46 = x7 + 10.0F;
        float var47 = y5 + 34.0F;
        ClientColor[] colors = ThemeSettings.colors;
        float var49 = (width11 - 20.0F - 12.0F * colors.length) / Math.max(1, colors.length - 1);

        for (int i = 0; i < colors.length; i++) {
            ClientColor color = colors[i];
            float var52 = var46 + i * (12.0F + var49);
            boolean forward = MouseHoverUtil.isHovered(var52 - 1.0F, var47 - 1.0F, 14.0, 14.0, context);
            Animation themeAnim = this.getThemeAnim("sw_" + i);
            themeAnim.animate(forward);
            float themeAnim2 = themeAnim.getValue();
            if (forward) {
                CursorManager.setCursor(CursorType.HAND);
            }

            float width = 12.0F + themeAnim2 * 2.0F;
            float var57 = (width - 12.0F) / 2.0F;
            context.drawRoundedRect(var52 - var57, var47 - var57, width, width, BorderRadius.all(width / 2.0F), color.multiplyAlpha(factor2));
            boolean var58 = themeSettings.getPrimaryAccentColor().id_6171(color);
            if (var58) {
                float var59 = 3.0F;
                float width2 = width + var59 * 2.0F;
                context.drawRoundedBorder(var52 - var57 - var59, var47 - var57 - var59, width2, width2, 0.18F, BorderRadius.all(width2 / 2.0F), color.multiplyAlpha(factor2));
            }
        }

        float x3 = x7 + 10.0F;
        float y10 = y5 + 52.0F;
        float width8 = (width11 - 26.0F) / 2.0F;
        context.drawText(MsdfFonts.REGULAR.withSize(6.0F), "Primary", x3, y10, black2);
        context.drawText(MsdfFonts.REGULAR.withSize(6.0F), "Secondary", x3 + width8 + 6.0F, y10, black2);
        boolean hovered = MouseHoverUtil.isHovered(x3, y10 + 8.0F, width8, 15.0, context);
        boolean hovered2 = MouseHoverUtil.isHovered(x3 + width8 + 6.0F, y10 + 8.0F, width8, 15.0, context);
        if (hovered || hovered2) {
            CursorManager.setCursor(CursorType.HAND);
        }

        context.drawRoundedRect(x3, y10 + 8.0F, width8, 15.0F, BorderRadius.all(7.5F), color9);
        if (!darkMode) {
            context.drawRoundedBorder(x3, y10 + 8.0F, width8, 15.0F, 0.18F, BorderRadius.all(7.5F), color4);
        }

        context.drawRoundedRect(x3 + 4.0F, y10 + 11.5F, 8.0F, 8.0F, BorderRadius.all(4.0F), themeSettings.getPrimaryAccentColor().multiplyAlpha(factor2));
        context.drawText(MsdfFonts.SEMIBOLD.withSize(6.5F), themeSettings.getPrimaryAccentColor().toHex().substring(1, 7).toUpperCase(), x3 + 16.0F, y10 + 12.0F, black);
        context.drawRoundedRect(x3 + width8 + 6.0F, y10 + 8.0F, width8, 15.0F, BorderRadius.all(7.5F), color9);
        if (!darkMode) {
            context.drawRoundedBorder(x3 + width8 + 6.0F, y10 + 8.0F, width8, 15.0F, 0.18F, BorderRadius.all(7.5F), color4);
        }

        context.drawRoundedRect(x3 + width8 + 10.0F, y10 + 11.5F, 8.0F, 8.0F, BorderRadius.all(4.0F), themeSettings.getSecondaryAccentColor().multiplyAlpha(factor2));
        context.drawText(MsdfFonts.SEMIBOLD.withSize(6.5F), themeSettings.getSecondaryAccentColor().toHex().substring(1, 7).toUpperCase(), x3 + width8 + 22.0F, y10 + 12.0F, black);
        float x4 = x7 + width11 - 28.0F;
        float y2 = y10 + 27.0F;
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "Animation gradient", x3, y10 + 28.0F, black2);
        Animation gradSwitchAnimation = this.getThemeAnim("grad_switch");
        gradSwitchAnimation.animate(forward2);
        float progress = gradSwitchAnimation.getValue();
        boolean hovered3 = MouseHoverUtil.isHovered(x4, y2, 20.0, 11.0, context);
        if (hovered3) {
            CursorManager.setCursor(CursorType.HAND);
        }

        ClientColor color3 = (darkMode ? new ClientColor(18.0F, 18.0F, 21.0F, 255.0F) : color4).interpolate(themeSettings.computeColor(x4), progress).multiplyAlpha(factor2);
        context.drawRoundedRect(x4, y2, 20.0F, 11.0F, BorderRadius.all(5.5F), color3);
        float x8 = x4 + 1.0F + progress * 9.0F;
        context.drawRoundedRect(x8, y2 + 1.0F, 9.0F, 9.0F, BorderRadius.all(4.5F), color.multiplyAlpha(factor2));
        if (factor > 0.01F) {
            float x5 = x7 + 10.0F;
            float y3 = y5 + 92.0F + (height4 - 92.0F) - 18.0F;
            float width = width11 - 20.0F;
            float factor3 = factor2 * factor;
            context.drawRoundedRect(x5, y3, width, 8.0F, BorderRadius.all(4.0F), color11.multiplyAlpha(factor));
            context.drawRoundedRect(x5 + 1.0F, y3 + 1.0F, 6.0F, 6.0F, BorderRadius.left(3.0F, 3.0F), themeSettings.computeColor(x5).multiplyAlpha(factor3));
            context.drawRoundedRect(x5 + width - 7.0F, y3 + 1.0F, 6.0F, 6.0F, BorderRadius.right(3.0F, 3.0F), themeSettings.computeColor(x5 + width).multiplyAlpha(factor3));

            for (int i = 4; i < (int)(width - 8.0F); i++) {
                context.drawRect(x5 + 1.0F + i, y3 + 1.0F, 1.0F, 6.0F, themeSettings.computeColor(x5 + i).multiplyAlpha(factor3));
            }
        }

        float y6 = y9;
        float height5 = 72.0F;
        context.drawRoundedRect(x9, y6, width12, height5, BorderRadius.all(6.0F), color2);
        context.drawRoundedBorder(x9, y6, width12, height5, 0.18F, BorderRadius.all(6.0F), color4);
        context.drawTexture(paletteTexture, x9 + 10.0F, y6 + 8.0F, 10.0F, 10.0F, color5);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), "Animation", x9 + 24.0F, y6 + 9.5F, black);
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "Gui open/close animations.", x9 + 10.0F, y6 + 21.0F, black2);
        float y3 = y6 + 32.0F;
        float height2 = 18.0F;
        float width9 = (width12 - 23.0F) / 2.0F;
        String[] parts = new String[]{"Fade", "Tilt"};
        MenuAnimationType[] menuAnimationTypes = MenuAnimationType.values();

        for (int i = 0; i < parts.length; i++) {
            float x5 = x9 + 10.0F + i * (width9 + 3.0F);
            boolean var71 = themeSettings.getMenuAnimationType() == menuAnimationTypes[i];
            boolean hovered4 = MouseHoverUtil.isHovered(x5, y3, width9, height2, context);
            Animation animBtnAnimation = this.getThemeAnim("anim_btn_" + i);
            animBtnAnimation.animate(var71 || hovered4);
            float animBtnAnimation2 = animBtnAnimation.getValue();
            if (hovered4) {
                CursorManager.setCursor(CursorType.HAND);
            }

            ClientColor color13 = darkMode ? new ClientColor(16.0F, 16.0F, 18.5F, 255.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 255.0F);
            ClientColor color10 = color13.interpolate(themeSettings.computeColor(x5), var71 ? 1.0F : animBtnAnimation2 * 0.4F).multiplyAlpha(factor2);
            context.drawRoundedRect(x5, y3, width9, height2, BorderRadius.all(5.0F), color10);
            if (!darkMode && !var71) {
                context.drawRoundedBorder(x5, y3, width9, height2, 0.18F, BorderRadius.all(5.0F), color4);
            }

            ClientColor color12 = (var71 ? color : black.multiplyAlpha(0.7F + animBtnAnimation2 * 0.3F)).multiplyAlpha(factor2);
            context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.5F), parts[i], x5 + width9 / 2.0F, y3 + 4.5F, color12);
        }

        float animationSpeedMs = themeSettings.getAnimationSpeedMs();
        float var137 = (animationSpeedMs - 100.0F) / 900.0F;
        float x15 = x9 + 10.0F;
        float var139 = y6 + 54.0F;
        float var140 = var139 + 4.0F;
        float width = MsdfFonts.SEMIBOLD.withSize(7.0F).getFont().getWidth("Speed", 7.0F);
        String text = (int)animationSpeedMs + "ms";
        float width2 = MsdfFonts.REGULAR.withSize(6.5F).getFont().getWidth(text, 6.5F);
        float x16 = x9 + width12 - 10.0F - width2;
        context.drawText(MsdfFonts.SEMIBOLD.withSize(7.0F), "Speed", x15, var140 - 3.2F, black);
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), text, x16, var140 - 2.8F, black2);
        float x5 = x15 + width + 6.0F;
        float var79 = x16 - 6.0F;
        float width13 = Math.max(10.0F, var79 - x5);
        context.drawRoundedRect(x5, var140 - 1.5F, width13, 3.0F, BorderRadius.all(1.5F), color11);
        float width14 = Math.max(0.0F, width13 * var137);
        if (width14 > 0.0F) {
            BorderRadius borderRadius = width14 >= width13 - 2.0F ? BorderRadius.all(1.5F) : BorderRadius.left(1.5F, 1.5F);
            context.drawRoundedRect(x5, var140 - 1.5F, width14, 3.0F, borderRadius, other);
        }

        float var145 = x5 + width13 * var137;
        context.drawRoundedRect(var145 - 3.5F, var140 - 3.5F, 7.0F, 7.0F, BorderRadius.all(3.5F), color.multiplyAlpha(factor2));
        context.drawRoundedRect(var145 - 2.5F, var140 - 2.5F, 5.0F, 5.0F, BorderRadius.all(2.5F), other);
        boolean var83 = this.id_5672 || MouseHoverUtil.isHovered(x5 - 2.0F, var140 - 6.0F, width13 + 4.0F, 12.0, context);
        if (var83) {
            CursorManager.setCursor(CursorType.HAND);
        }

        float x10 = x6;
        float y7 = y4 + height3 + 8.0F;
        float height6 = 50.0F;
        context.drawRoundedRect(x10, y7, width10, height6, BorderRadius.all(6.0F), color2);
        context.drawRoundedBorder(x10, y7, width10, height6, 0.18F, BorderRadius.all(6.0F), color4);
        context.drawTexture(paletteTexture, x10 + 10.0F, y7 + 8.0F, 10.0F, 10.0F, color5);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), "Sidebar speed", x10 + 24.0F, y7 + 9.5F, black);
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "How fast side bar expands.", x10 + 10.0F, y7 + 21.0F, black2);
        float sidebarSpeedMs = themeSettings.getSidebarSpeedMs();
        float var88 = (sidebarSpeedMs - 10.0F) / 290.0F;
        float x17 = x10 + 10.0F;
        float var90 = y7 + 34.0F;
        float var91 = var90 + 4.0F;
        float width3 = MsdfFonts.SEMIBOLD.withSize(7.0F).getFont().getWidth("Speed", 7.0F);
        String text2 = (int)sidebarSpeedMs + "ms";
        float width4 = MsdfFonts.REGULAR.withSize(6.5F).getFont().getWidth(text2, 6.5F);
        float x18 = x10 + width10 - 10.0F - width4;
        context.drawText(MsdfFonts.SEMIBOLD.withSize(7.0F), "Speed", x17, var91 - 3.2F, black);
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), text2, x18, var91 - 2.8F, black2);
        float x11 = x17 + width3 + 6.0F;
        float var97 = x18 - 6.0F;
        float width15 = Math.max(10.0F, var97 - x11);
        context.drawRoundedRect(x11, var91 - 1.5F, width15, 3.0F, BorderRadius.all(1.5F), color11);
        float width16 = Math.max(0.0F, width15 * var88);
        if (width16 > 0.0F) {
            BorderRadius borderRadius = width16 >= width15 - 2.0F ? BorderRadius.all(1.5F) : BorderRadius.left(1.5F, 1.5F);
            context.drawRoundedRect(x11, var91 - 1.5F, width16, 3.0F, borderRadius, other);
        }

        float var146 = x11 + width15 * var88;
        context.drawRoundedRect(var146 - 3.5F, var91 - 3.5F, 7.0F, 7.0F, BorderRadius.all(3.5F), color.multiplyAlpha(factor2));
        context.drawRoundedRect(var146 - 2.5F, var91 - 2.5F, 5.0F, 5.0F, BorderRadius.all(2.5F), other);
        boolean var101 = this.id_7584 || MouseHoverUtil.isHovered(x11 - 2.0F, var91 - 6.0F, width15 + 4.0F, 12.0, context);
        if (var101) {
            CursorManager.setCursor(CursorType.HAND);
        }

        float x12 = x9;
        float y8 = y6 + height5 + 8.0F;
        float height7 = 50.0F;
        context.drawRoundedRect(x12, y8, width12, height7, BorderRadius.all(6.0F), color2);
        context.drawRoundedBorder(x12, y8, width12, height7, 0.18F, BorderRadius.all(6.0F), color4);
        context.drawTexture(paletteTexture, x12 + 10.0F, y8 + 8.0F, 10.0F, 10.0F, color5);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), "Transparent", x12 + 24.0F, y8 + 9.5F, black);
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), "Make ur gui transparent.", x12 + 10.0F, y8 + 21.0F, black2);
        float backgroundOpacity = themeSettings.getBackgroundOpacity();
        float var106 = backgroundOpacity / 100.0F;
        float x19 = x12 + 10.0F;
        float var108 = y8 + 34.0F;
        float var109 = var108 + 4.0F;
        float width5 = MsdfFonts.SEMIBOLD.withSize(7.0F).getFont().getWidth("Opacity", 7.0F);
        String text3 = (int)backgroundOpacity + "%";
        float width6 = MsdfFonts.REGULAR.withSize(6.5F).getFont().getWidth(text3, 6.5F);
        float x20 = x12 + width12 - 10.0F - width6;
        context.drawText(MsdfFonts.SEMIBOLD.withSize(7.0F), "Opacity", x19, var109 - 3.2F, black);
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), text3, x20, var109 - 2.8F, black2);
        float x13 = x19 + width5 + 6.0F;
        float var115 = x20 - 6.0F;
        float width17 = Math.max(10.0F, var115 - x13);
        context.drawRoundedRect(x13, var109 - 1.5F, width17, 3.0F, BorderRadius.all(1.5F), color11);
        float width18 = Math.max(0.0F, width17 * var106);
        if (width18 > 0.0F) {
            BorderRadius borderRadius = width18 >= width17 - 2.0F ? BorderRadius.all(1.5F) : BorderRadius.left(1.5F, 1.5F);
            context.drawRoundedRect(x13, var109 - 1.5F, width18, 3.0F, borderRadius, other);
        }

        float var147 = x13 + width17 * var106;
        context.drawRoundedRect(var147 - 3.5F, var109 - 3.5F, 7.0F, 7.0F, BorderRadius.all(3.5F), color.multiplyAlpha(factor2));
        context.drawRoundedRect(var147 - 2.5F, var109 - 2.5F, 5.0F, 5.0F, BorderRadius.all(2.5F), other);
        boolean var119 = this.Cls_090 || MouseHoverUtil.isHovered(x13 - 2.0F, var109 - 6.0F, width17 + 4.0F, 12.0, context);
        if (var119) {
            CursorManager.setCursor(CursorType.HAND);
        }
    }

    private void renderDropdownOverlay(UiDrawContext context, ModeSetting modeSetting, ClientColor other, ClientColor black2, float factor, boolean darkMode) {
        Boolean map3 = (Boolean)this.map3.get(modeSetting);
        boolean var8 = map3 != null && map3;
        Animation animation = this.animationMap6.computeIfAbsent(modeSetting, ClickGuiScreen::lambdaRenderDropdownOverlay18);
        animation.animateTo(var8 ? 1.0F : 0.0F);
        float animation2 = animation.getValue();
        if (!(animation2 < 0.01F)) {
            Float x = (Float)this.map2.get(modeSetting);
            Float map5 = (Float)this.map5.get(modeSetting);
            Float width = (Float)this.map4.get(modeSetting);
            if (x != null && map5 != null && width != null) {
                float height2 = 15.0F;
                float var15 = modeSetting.getOptions().size() * height2 + 4.0F;
                float height = var15 * animation2;
                float y = map5 + 16.0F + 2.0F;
                ClientColor color2 = darkMode ? new ClientColor(24.0F, 24.0F, 28.0F, 255.0F) : color;
                ClientColor color = darkMode ? new ClientColor(45.0F, 45.0F, 50.0F, 255.0F) : new ClientColor(220.0F, 220.0F, 225.0F, 255.0F);
                context.drawShadow(x - 2.0F, y - 2.0F, width + 4.0F, height + 4.0F, 10.0F, BorderRadius.all(4.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.2F * factor * animation2));
                context.drawRoundedRect(x, y, width, height, BorderRadius.all(4.0F), color2.multiplyAlpha(factor * animation2));
                context.drawRoundedBorder(x, y, width, height, 0.18F, BorderRadius.all(4.0F), color.multiplyAlpha(factor * animation2));
                ScissorStack.push(context.getMatrices(), x, y, width, height);
                float y2 = y + 2.0F;

                for (ModeOption modeOption : modeSetting.getOptions()) {
                    boolean hovered = MouseHoverUtil.isHovered(x.floatValue(), y2, width.floatValue(), height2, context);
                    if (hovered) {
                        context.drawRoundedRect(x + 2.0F, y2, width - 4.0F, height2, BorderRadius.all(2.5F), other.multiplyAlpha(0.2F * factor * animation2));
                        CursorManager.setCursor(CursorType.HAND);
                    }

                    boolean modeOption2 = modeOption.isSelected();
                    ClientColor color3 = modeOption2 ? other : black2;
                    context.drawText(
                        MsdfFonts.REGULAR.withSize(7.5F), this.formatSettingName(modeOption.getName()), x + 6.0F, y2 + (height2 - 7.5F) / 2.0F + 0.5F, color3.multiplyAlpha(factor * animation2)
                    );
                    if (modeOption2) {
                        context.drawTexture(texture6, x + width - 12.0F, y2 + 4.0F, 7.0F, 7.0F, other.multiplyAlpha(factor * animation2));
                    }

                    y2 += height2;
                }

                ScissorStack.pop();
            }
        }
    }

    private static Animation lambdaRenderRangeRow16(float initialValue, RangeSetting varK) {
        return new Animation(120L, initialValue, Easing.QUART_OUT);
    }

    private void updateCroppedAvatar() {
        if (this.bufferedImage4 != null) {
            BufferedImage bufferedImage = new BufferedImage(128, 128, 2);
            Graphics2D graphics = bufferedImage.createGraphics();
            graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            float var3 = Math.max(128.0F / this.bufferedImage4.getWidth(), 128.0F / this.bufferedImage4.getHeight());
            float var4 = var3 * this.id_7566;
            int var5 = Math.round(this.bufferedImage4.getWidth() * var4);
            int var6 = Math.round(this.bufferedImage4.getHeight() * var4);
            int var7 = Math.round((128 - var5) / 2.0F + this.id_7567);
            int var8 = Math.round((128 - var6) / 2.0F + this.id_7568);
            graphics.drawImage(this.bufferedImage4, var7, var8, var5, var6, null);
            graphics.dispose();
            this.bufferedImage2 = bufferedImage;
            this.registerCroppedAvatarTexture();
        }
    }

    @Override
    public void finishCloseAnimation() {
        if (!this.id_2828) {
            this.id_2828 = true;

            try {
                ((ModernClickGUIModule)Moondlc.getInstance().getModuleManager().getModule(ModernClickGUIModule.class)).disable();
            } catch (Exception exception) {
            }

            try {
                ((ClickGUIModule)Moondlc.getInstance().getModuleManager().getModule(ClickGUIModule.class)).disable();
            } catch (Exception exception) {
            }

            try {
                ((MenuModule)Moondlc.getInstance().getModuleManager().getModule(MenuModule.class)).disable();
            } catch (Exception exception) {
            }

            Moondlc.getInstance().getFileManager().save("client");
            if (Moondlc.getInstance().getConfigManager().getConfigFile() != null) {
                Moondlc.getInstance().getConfigManager().getConfigFile().save();
            }

            if (MenuSearchBar.instance != null) {
                MenuSearchBar.instance.setFocused(false);
            }

            mc.setScreen((Screen)null);
        }
    }

    private Identifier getConfigServerIcon(ConfigFile configFile) {
        String name = configFile.getName();
        if (this.map.containsKey(name)) {
            return (Identifier)this.map.get(name);
        }

        WorldSessionInfo worldSessionInfo = Moondlc.getInstance().getConfigManager().computeWorldSessionInfo(name);
        if (!worldSessionInfo.singleplayer() && worldSessionInfo.serverIconBase64() != null && !worldSessionInfo.serverIconBase64().isBlank()) {
            try {
                byte[] bytes = Base64.getDecoder().decode(worldSessionInfo.serverIconBase64());
                BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(bytes));
                if (bufferedImage != null) {
                    Identifier configServerIconTexture = Moondlc.id("config_server_icon_" + Math.abs(name.hashCode()));
                    mc.getTextureManager().registerTexture(configServerIconTexture, new NativeImageBackedTexture(ImageUtil.findNativeImage(bufferedImage, true)));
                    this.map.put(name, configServerIconTexture);
                    return configServerIconTexture;
                }
            } catch (Exception exception) {
            }

            this.map.put(name, logoTexture);
            return logoTexture;
        } else {
            this.map.put(name, logoTexture);
            return logoTexture;
        }
    }

    public static String getAccountUidFormatted() {
        long uid = LauncherSession.getInstance().getUid();
        if (uid <= 0L) {
            return "#001";
        } else if (uid < 10L) {
            return String.format("#%03d", uid);
        } else {
            return uid < 100L ? String.format("#%03d", uid) : "#" + uid;
        }
    }

    private void renderProfileSettings(UiDrawContext context, float x3, float y4) {
        this.animation8.setEasing(!this.id_7556 ? Easing.OVERSHOOT_STRONG : Easing.ANTICIPATE);
        this.animation8.setDuration((long)ThemeSettings.getInstance().getAnimationSpeedMs());
        this.animation8.animateTo(this.id_7556 ? 0.0F : 1.0F);
        float value = this.animation8.getValue();
        float factor = MathHelper.clamp(value, 0.0F, 1.0F);
        if (factor <= 0.01F && this.id_7556) {
            this.id_4525 = false;
            this.id_7556 = false;
            this.blurProfileFields();
            this.saveProfileState();
        } else {
            boolean darkMode = ThemeSettings.getInstance().isDarkMode();
            ClientColor color2 = ThemeSettings.getInstance().computeColor(x3);
            ClientColor color4 = darkMode ? new ClientColor(13.0F, 13.0F, 14.5F, 255.0F) : color;
            ClientColor black = darkMode ? color : color3;
            ClientColor color3 = darkMode ? new ClientColor(22.0F, 22.0F, 25.0F, 255.0F) : new ClientColor(240.0F, 240.0F, 243.0F, 255.0F);
            float width2 = 145.0F;
            float height2 = 44.0F;
            float x = x3 + 38.0F;
            float y2 = y4 + 390.0F - 52.0F;
            float scale = 0.5F + Math.max(0.0F, value) * 0.5F;
            context.pushMatrix();
            WorldRenderUtil.pushScaled(context.getMatrices(), x + width2 / 2.0F, y2 + height2 / 2.0F, scale);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            context.drawShadow(x, y2 + 2.0F, width2, height2, 8.0F, BorderRadius.all(5.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.25F * factor));
            context.drawRoundedRect(x, y2, width2, height2, BorderRadius.all(5.0F), color4.multiplyAlpha(factor));
            context.drawText(MsdfFonts.SEMIBOLD.withSize(7.2F), "Avatar Path", x + 8.5F, y2 + 7.5F, black.multiplyAlpha(factor));
            float width3 = 5.5F;
            float x2 = x + width2 - 9.5F;
            float y3 = y2 + 4.5F;
            boolean hovered = MouseHoverUtil.isHovered(x2 - 1.5, y3 - 1.5, width3 + 3.0, width3 + 3.0, context);
            ClientColor color5 = hovered ? new ClientColor(248.0F, 113.0F, 113.0F, 255.0F) : new ClientColor(239.0F, 68.0F, 68.0F, 255.0F);
            context.drawRoundedRect(x2, y3, width3, width3, BorderRadius.all(width3 / 2.0F), color5.multiplyAlpha(factor));
            context.drawCenteredText(MsdfFonts.BOLD.withSize(4.5F), "×", x2 + width3 / 2.0F, y3 + 0.3F, color.multiplyAlpha(factor));
            if (hovered) {
                CursorManager.setCursor(CursorType.HAND);
            }

            float width = width2 - 17.0F;
            float height = 15.0F;
            float y = y2 + 19.5F;
            context.drawRoundedRect(x + 8.5F, y, width, height, BorderRadius.all(3.0F), color3.multiplyAlpha(factor));
            if (this.pngPathBar.isFocused()) {
                context.drawRoundedBorder(x + 8.5F, y, width, height, 0.18F, BorderRadius.all(3.0F), color2.multiplyAlpha(factor));
            }

            this.pngPathBar.setBounds(x + 8.5F, y, width, height);
            this.pngPathBar.setBlack(black);
            this.pngPathBar.render(context);
            context.popMatrix();
        }
    }

    private void renderSaveConfigModal(UiDrawContext context) {
        this.animation5.setEasing(!this.id_7532 ? Easing.OVERSHOOT_STRONG : Easing.ANTICIPATE);
        this.animation5.setDuration((long)ThemeSettings.getInstance().getAnimationSpeedMs());
        this.animation5.animateTo(this.id_7532 ? 0.0F : 1.0F);
        float value = this.animation5.getValue();
        float factor = MathHelper.clamp(value, 0.0F, 1.0F);
        if (factor <= 0.01F && this.id_7532) {
            this.id_4438 = false;
            this.id_7532 = false;
        } else {
            if (this.id_7549 && this.currentPage == MenuPage.CONFIGS) {
                this.id_7550 = context.getMouseX() - this.id_3483;
                this.ClickGUIModule = context.getMouseY() - this.id_5360;
            }

            float width3 = 145.0F;
            float height3 = 82.0F;
            float x2 = this.id_7550;
            float y4 = this.ClickGUIModule;
            float scale = 0.5F + Math.max(0.0F, value) * 0.5F;
            boolean darkMode = ThemeSettings.getInstance().isDarkMode();
            ClientColor color2 = ThemeSettings.getInstance().computeColor(x2);
            ClientColor color4 = darkMode ? new ClientColor(13.0F, 13.0F, 14.5F, 255.0F) : color;
            ClientColor black = darkMode ? color : color3;
            ClientColor color3 = darkMode ? new ClientColor(22.0F, 22.0F, 25.0F, 255.0F) : new ClientColor(240.0F, 240.0F, 243.0F, 255.0F);
            context.pushMatrix();
            WorldRenderUtil.pushScaled(context.getMatrices(), x2 + width3 / 2.0F, y4 + height3 / 2.0F, scale);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            context.drawShadow(x2, y4 + 2.0F, width3, height3, 8.0F, BorderRadius.all(5.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.25F * factor));
            context.drawRoundedRect(x2, y4, width3, height3, BorderRadius.all(5.0F), color4.multiplyAlpha(factor));
            context.drawText(MsdfFonts.SEMIBOLD.withSize(7.2F), "Create config", x2 + 8.5F, y4 + 8.0F, black.multiplyAlpha(factor));
            float width4 = 5.5F;
            float x3 = x2 + width3 - 9.5F;
            float y5 = y4 + 4.5F;
            boolean hovered = MouseHoverUtil.isHovered(x3 - 1.5, y5 - 1.5, width4 + 3.0, width4 + 3.0, context);
            ClientColor color5 = hovered ? new ClientColor(248.0F, 113.0F, 113.0F, 255.0F) : new ClientColor(239.0F, 68.0F, 68.0F, 255.0F);
            context.drawRoundedRect(x3, y5, width4, width4, BorderRadius.all(width4 / 2.0F), color5.multiplyAlpha(factor));
            context.drawCenteredText(MsdfFonts.BOLD.withSize(4.5F), "×", x3 + width4 / 2.0F, y5 + 0.3F, color.multiplyAlpha(factor));
            if (hovered) {
                CursorManager.setCursor(CursorType.HAND);
            }

            float width = width3 - 17.0F;
            float height = 14.0F;
            float y = y4 + 19.5F;
            context.drawRoundedRect(x2 + 8.5F, y, width, height, BorderRadius.all(3.0F), color3.multiplyAlpha(factor));
            if (this.configNameBar.isFocused()) {
                context.drawRoundedBorder(x2 + 8.5F, y, width, height, 0.18F, BorderRadius.all(3.0F), color2.multiplyAlpha(factor));
            }

            this.configNameBar.setBounds(x2 + 8.5F, y, width, height);
            this.configNameBar.setBlack(black);
            this.configNameBar.render(context);
            float y2 = y4 + 36.5F;
            context.drawRoundedRect(x2 + 8.5F, y2, width, height, BorderRadius.all(3.0F), color3.multiplyAlpha(factor));
            if (this.menuSearchBar.isFocused()) {
                context.drawRoundedBorder(x2 + 8.5F, y2, width, height, 0.18F, BorderRadius.all(3.0F), color2.multiplyAlpha(factor));
            }

            this.menuSearchBar.setBounds(x2 + 8.5F, y2, width, height);
            this.menuSearchBar.setBlack(black);
            this.menuSearchBar.render(context);
            float width2 = width;
            float height2 = 14.0F;
            float x = x2 + 8.5F;
            float y3 = y4 + 54.5F;
            boolean hovered2 = MouseHoverUtil.isHovered(x, y3, width2, height2, context);
            if (hovered2) {
                CursorManager.setCursor(CursorType.HAND);
            }

            ClientColor color6 = color2.multiplyAlpha(hovered2 ? 1.0F : 0.88F);
            context.drawRoundedRect(x, y3, width2, height2, BorderRadius.all(3.0F), color6.multiplyAlpha(factor));
            context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.5F), "Create", x + width2 / 2.0F, y3 + 3.0F, color.multiplyAlpha(factor));
            context.popMatrix();
        }
    }

    private String getFriendDisplayName(String varS, int var2) {
        this.ensureFriendMetaLoaded();
        String map72 = (String)map7.get(varS);
        return map72 != null && !map72.trim().isEmpty() ? map72 : "Friend " + (var2 + 1);
    }

    private void ensureFriendMetaLoaded() {
        if (!id_7595) {
            id_7595 = true;

            try {
                File file = new File(FileManager.FILE, "friend_meta.json");
                if (!file.exists()) {
                    return;
                }

                try (FileReader fileReader = new FileReader(file)) {
                    JsonObject json = JsonParser.parseReader(fileReader).getAsJsonObject();
                    if (json.has("aliases")) {
                        JsonObject aliases = json.getAsJsonObject("aliases");

                        for (String text : aliases.keySet()) {
                            map7.put(text, aliases.get(text).getAsString());
                        }
                    }

                    if (json.has("trusted")) {
                        for (JsonElement jsonElement : json.getAsJsonArray("trusted")) {
                            newKeySet2.add(jsonElement.getAsString());
                        }
                    }
                }
            } catch (Exception exception) {
            }
        }
    }

    private Identifier getSteveHeadTexture() {
        if (friendSteveDefaultTexture != null) {
            return friendSteveDefaultTexture;
        }

        try {
            byte var1 = 8;
            BufferedImage bufferedImage = new BufferedImage(var1, var1, 2);
            int[] values = new int[]{
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -13953010,
                -13953010,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -1,
                -14141308,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -14141308,
                -1,
                -4818094,
                -4818094,
                -4818094,
                -7121353,
                -7121353,
                -4818094,
                -4818094,
                -4818094,
                -13953010,
                -13953010,
                -9881049,
                -9881049,
                -9881049,
                -9881049,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010
            };
            bufferedImage.setRGB(0, 0, var1, var1, values, 0, var1);
            friendSteveDefaultTexture = Moondlc.id("friend_steve_default");
            mc.getTextureManager().registerTexture(friendSteveDefaultTexture, new NativeImageBackedTexture(ImageUtil.findNativeImage(bufferedImage, true)));
            return friendSteveDefaultTexture;
        } catch (Exception exception) {
            return Moondlc.id("textures/mainmenu/steve.png");
        }
    }

    private void renderAddFriendModal(UiDrawContext context) {
        this.animation6.setEasing(!this.id_7533 ? Easing.OVERSHOOT_STRONG : Easing.ANTICIPATE);
        this.animation6.animateTo(this.id_7533 ? 0.0F : 1.0F);
        float value = this.animation6.getValue();
        float factor = MathHelper.clamp(value, 0.0F, 1.0F);
        if (factor <= 0.01F && this.id_7533) {
            this.id_7528 = false;
        } else {
            if (this.id_7525 && this.currentPage == MenuPage.FRIENDS) {
                this.id_7524 = context.getMouseX() - this.id_7526;
                this.id_1980 = context.getMouseY() - this.id_7527;
            }

            float width = 130.0F;
            float height = 36.0F;
            float x = this.id_7524;
            float y = this.id_1980;
            float scale = 0.5F + Math.max(0.0F, value) * 0.5F;
            boolean darkMode = ThemeSettings.getInstance().isDarkMode();
            ClientColor color2 = ThemeSettings.getInstance().computeColor(x);
            ClientColor color3 = darkMode ? new ClientColor(20.0F, 20.0F, 23.0F, 255.0F) : color;
            ClientColor color4 = darkMode ? new ClientColor(36.0F, 36.0F, 42.0F, 255.0F) : new ClientColor(222.0F, 222.0F, 226.0F, 255.0F);
            ClientColor black = darkMode ? color : new ClientColor(32.0F, 32.0F, 36.0F, 255.0F);
            ClientColor color5 = darkMode ? new ClientColor(30.0F, 30.0F, 35.0F, 255.0F) : new ClientColor(232.0F, 232.0F, 234.0F, 255.0F);
            ClientColor color6 = this.usernameBar.isFocused() ? color2 : (darkMode ? new ClientColor(45.0F, 45.0F, 52.0F, 255.0F) : new ClientColor(210.0F, 210.0F, 214.0F, 255.0F));
            ClientColor color7 = darkMode ? new ClientColor(150.0F, 150.0F, 160.0F, 255.0F) : new ClientColor(156.0F, 163.0F, 175.0F, 255.0F);
            context.pushMatrix();
            WorldRenderUtil.pushScaled(context.getMatrices(), x + width / 2.0F, y + height / 2.0F, scale);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            context.drawShadow(x, y, width, height, 14.0F, BorderRadius.all(6.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.2F * factor));
            if (!darkMode) {
                context.drawRoundedRect(x, y, width, height, BorderRadius.all(6.0F), color4.multiplyAlpha(factor));
                context.drawRoundedRect(x + 0.8F, y + 0.8F, width - 1.6F, height - 1.6F, BorderRadius.all(5.2F), color3.multiplyAlpha(factor));
            } else {
                context.drawRoundedRect(x, y, width, height, BorderRadius.all(6.0F), color3.multiplyAlpha(factor));
            }

            float x2 = x + 4.0F;
            float y2 = y + 4.0F;
            float width2 = width - 21.0F;
            float height2 = 13.5F;
            context.drawRoundedRect(x2, y2, width2, height2, BorderRadius.all(3.0F), color6.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 0.8F, y2 + 0.8F, width2 - 1.6F, height2 - 1.6F, BorderRadius.all(2.5F), color5.multiplyAlpha(factor));
            this.usernameBar.setX(x2 + 2.0F);
            this.usernameBar.setY(y2 + 0.5F);
            this.usernameBar.setWidth(width2 - 4.0F);
            this.usernameBar.setHeight(height2 - 1.0F);
            this.usernameBar.setBlack(black);
            this.usernameBar.render(context);
            float x3 = x + width - 13.0F;
            float y3 = y + 3.5F;
            float width3 = 9.0F;
            boolean hovered = MouseHoverUtil.isHovered(x3 - 2.0F, y3 - 2.0F, width3 + 4.0F, width3 + 4.0F, context);
            ClientColor color8 = hovered ? new ClientColor(248.0F, 80.0F, 80.0F, 255.0F) : new ClientColor(239.0F, 68.0F, 68.0F, 255.0F);
            context.drawRoundedRect(x3, y3, width3, width3, BorderRadius.all(width3 / 2.0F), color8.multiplyAlpha(factor));
            context.drawTexture(texture3, x3 + 1.8F, y3 + 1.8F, width3 - 3.6F, width3 - 3.6F, color.multiplyAlpha(factor));
            if (hovered) {
                CursorManager.setCursor(CursorType.HAND);
            }

            float x5 = x + 6.0F;
            float y5 = y + 23.0F;
            context.drawText(MsdfFonts.BOLD.withSize(6.8F), "Trusted", x5, y5, color7.multiplyAlpha(factor));
            float x4 = x + width - 15.0F;
            float y4 = y + 21.0F;
            float width4 = 10.5F;
            boolean hovered2 = MouseHoverUtil.isHovered(x4 - 2.0F, y4 - 2.0F, width4 + 4.0F, width4 + 4.0F, context);
            ClientColor color9 = this.id_2925
                ? (darkMode ? new ClientColor(18.0F, 18.0F, 22.0F, 255.0F) : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F))
                : (darkMode ? new ClientColor(26.0F, 26.0F, 30.0F, 255.0F) : new ClientColor(232.0F, 232.0F, 234.0F, 255.0F));
            ClientColor color10 = this.id_2925
                ? (darkMode ? new ClientColor(55.0F, 55.0F, 65.0F, 255.0F) : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F))
                : (darkMode ? new ClientColor(45.0F, 45.0F, 52.0F, 255.0F) : new ClientColor(200.0F, 200.0F, 204.0F, 255.0F));
            context.drawRoundedRect(x4, y4, width4, width4, BorderRadius.all(2.5F), color10.multiplyAlpha(factor));
            context.drawRoundedRect(x4 + 0.8F, y4 + 0.8F, width4 - 1.6F, width4 - 1.6F, BorderRadius.all(2.0F), color9.multiplyAlpha(factor));
            if (this.id_2925) {
                context.drawTexture(texture6, x4 + 1.2F, y4 + 1.2F, width4 - 2.4F, width4 - 2.4F, color.multiplyAlpha(factor));
            }

            if (hovered2) {
                CursorManager.setCursor(CursorType.HAND);
            }

            context.popMatrix();
        }
    }

    public float getDockedSplitProgress() {
        return this.animation24.getValue();
    }

    private float renderEmbeddedColorPicker(UiDrawContext context, ColorSetting colorSetting, float x3, float y2, float width3, ClientColor color6, boolean darkMode, float factor) {
        float height2 = colorSetting.isAlphaAllowed() ? 120.0F : 106.0F;
        ClientColor color2 = (darkMode ? new ClientColor(24.0F, 24.0F, 28.0F, 255.0F) : new ClientColor(242.0F, 242.0F, 246.0F, 255.0F)).multiplyAlpha(factor);
        ClientColor color4 = (darkMode ? new ClientColor(42.0F, 42.0F, 46.0F, 255.0F) : new ClientColor(225.0F, 225.0F, 230.0F, 255.0F)).multiplyAlpha(factor);
        context.drawRoundedRect(x3, y2, width3, height2, BorderRadius.all(6.0F), color2);
        context.drawRoundedBorder(x3, y2, width3, height2, 0.18F, BorderRadius.all(6.0F), color4);
        context.drawRoundedRect(x3 + 8.0F, y2 + 7.0F, 12.0F, 12.0F, BorderRadius.all(3.0F), colorSetting.getColor().multiplyAlpha(factor));
        String text = String.format("#%02X%02X%02X", (int)colorSetting.getColor().getRed(), (int)colorSetting.getColor().getGreen(), (int)colorSetting.getColor().getBlue());
        float width4 = MsdfFonts.MEDIUM.withSize(7.0F).getWidth(text) + 8.0F;
        float x4 = x3 + width3 - 8.0F - width4;
        ClientColor color5 = (darkMode ? new ClientColor(32.0F, 32.0F, 36.0F, 255.0F) : color).multiplyAlpha(factor);
        context.drawRoundedRect(x4, y2 + 6.0F, width4, 14.0F, BorderRadius.all(3.0F), color5);
        ClientColor black = (darkMode ? color : color3).multiplyAlpha(factor);
        context.drawText(MsdfFonts.MEDIUM.withSize(7.0F), text, x4 + 4.0F, y2 + 8.5F, black);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), this.formatSettingName(colorSetting.getName()), x3 + 24.0F, y2 + 8.0F, black);
        float x = x3 + 8.0F;
        float y = y2 + 24.0F;
        float width = width3 - 16.0F;
        float height = 56.0F;
        ClientColor bottomRightColor = ClientColor.create(this.id_7554[0], 1.0F, 1.0F).multiplyAlpha(factor);
        ClientColor topLeftColor = ThemeColorSetting.textColor.multiplyAlpha(factor);
        ClientColor bottomLeftColor = ThemeColorSetting.backgroundColor.multiplyAlpha(factor);
        RenderUtil.drawGradientRoundedRect(context.getMatrices(), x, y, width, height, BorderRadius.all(4.0F), topLeftColor, bottomLeftColor, bottomLeftColor, bottomRightColor);
        float var24 = x + width * this.id_7554[1];
        float var25 = y + height * (1.0F - this.id_7554[2]);
        context.drawRoundedRect(var24 - 4.5F, var25 - 4.5F, 9.0F, 9.0F, BorderRadius.all(4.5F), color6);
        context.drawRoundedRect(var24 - 2.5F, var25 - 2.5F, 5.0F, 5.0F, BorderRadius.all(2.5F), ThemeColorSetting.textColor.multiplyAlpha(factor));
        float x2 = x;
        float y3 = y + height + 5.0F;
        float width2 = width;
        float height3 = 8.0F;
        byte var30 = 48;

        for (int i = 0; i < var30; i++) {
            float progress = (float)i / (var30 - 1);
            ClientColor color = ClientColor.create(progress, 1.0F, 1.0F).multiplyAlpha(factor);
            context.drawRect(x2 + i * (width2 / var30), y3, width2 / var30 + 0.45F, height3, color);
        }

        float var37 = MathHelper.clamp(x2 + width2 * this.id_7554[0], x2 + 2.0F, x2 + width2 - 2.0F);
        context.drawRoundedRect(var37 - 3.0F, y3 - 1.5F, 6.0F, height3 + 3.0F, BorderRadius.all(3.0F), ThemeColorSetting.textColor.multiplyAlpha(factor));
        if (colorSetting.isAlphaAllowed()) {
            float y4 = y3 + height3 + 4.0F;
            float height4 = 8.0F;
            ClientColor color = new ClientColor(colorSetting.getColor().getRed(), colorSetting.getColor().getGreen(), colorSetting.getColor().getBlue(), 255.0F).multiplyAlpha(factor);
            context.drawRoundedRect(x2, y4, width2, height4, BorderRadius.all(3.0F), color);
            float var35 = colorSetting.getColor().getAlpha() / 255.0F;
            float var36 = MathHelper.clamp(x2 + width2 * var35, x2 + 2.0F, x2 + width2 - 2.0F);
            context.drawRoundedRect(var36 - 3.0F, y4 - 1.5F, 6.0F, height4 + 3.0F, BorderRadius.all(3.0F), ThemeColorSetting.textColor.multiplyAlpha(factor));
        }

        return height2;
    }

    private File getProfileAvatarFile() {
        return new File(FileManager.FILE, "modern_profile_avatar.png");
    }

    public Animation getCurrentCategoryAnim() {
        return this.animation25;
    }

    private static boolean lambdaOnMouseClicked28(String searchBar, ConfigFile varC) {
        return varC.getName().toLowerCase().contains(searchBar) || varC.getDescription().toLowerCase().contains(searchBar);
    }

    private static boolean lambdaKeyPressed31(String text) {
        return !text.isEmpty();
    }

    private static boolean lambdaOnMouseClicked27(String text) {
        return !text.isEmpty();
    }

    private static boolean lambdaOnMouseClicked26(String text) {
        return !text.isEmpty();
    }

    private boolean lambdaOnMouseClicked30(CategoryButton categoryButton) {
        return categoryButton.getMenuCategory() == this.combat;
    }

    private boolean lambdaOnMouseClicked29(String searchBar, List unmodifiableList, String varS) {
        return varS.toLowerCase().contains(searchBar) || this.getFriendDisplayName(varS, unmodifiableList.indexOf(varS)).toLowerCase().contains(searchBar);
    }

    private String formatSettingName(String key) {
        if (key != null && !key.isEmpty()) {
            String text = Localization.translate(key);
            if (text.equals(key) && (key.startsWith("setting.") || key.startsWith("module.") || key.startsWith("settings.") || key.startsWith("modules."))
                )
             {
                text = text.substring(text.lastIndexOf(46) + 1);
            }

            if (!text.matches(".*\\d+.*") || !text.contains(".") && !text.contains("+")) {
                text = text.replaceAll("([a-z])([A-Z])", "$1 $2");
                if (!text.isEmpty() && Character.isLowerCase(text.charAt(0))) {
                    text = Character.toUpperCase(text.charAt(0)) + text.substring(1);
                }

                return text;
            } else {
                return text;
            }
        } else {
            return "";
        }
    }

    private float getRowHeight(Setting setting) {
        if (setting instanceof SliderSetting || setting instanceof RangeSetting) {
            return 34.0F;
        } else if (setting instanceof BooleanSetting) {
            return 26.0F;
        } else if (setting instanceof ColorSetting colorSetting) {
            Animation animationMap7 = (Animation)this.animationMap7.get(colorSetting);
            float var15 = animationMap7 != null ? animationMap7.getValue() : (this.colorSetting == colorSetting ? 1.0F : 0.0F);
            float var16 = colorSetting.isAlphaAllowed() ? 152.0F : 138.0F;
            return 26.0F + (var16 - 26.0F) * var15;
        } else {
            if (setting instanceof KeyBindSetting || setting instanceof TextSetting) {
                return 26.0F;
            }

            if (setting instanceof ButtonSetting) {
                return 28.0F;
            }

            if (setting instanceof ModeSetting) {
                return 26.0F;
            }

            if (setting instanceof MultiSelectSetting multiSelectSetting) {
                float var3 = 600.0F - this.animation27.getValue() - 32.0F;
                float var4 = 10.0F;
                float var5 = 18.0F;
                float var6 = 16.0F;
                float var7 = var3 - 10.0F;
                float var8 = var5;

                for (MultiSelectOption multiSelectOption : multiSelectSetting.getOptions()) {
                    String text = this.formatSettingName(multiSelectOption.getName());
                    float var12 = MsdfFonts.SEMIBOLD.withSize(7.5F).getWidth(text) + 14.0F;
                    if (var4 + var12 > var7) {
                        var4 = 10.0F;
                        var5 += var6 + 4.0F;
                    }

                    var4 += var12 + 5.0F;
                    var8 = Math.max(var8, var5);
                }

                return var8 + var6 + 4.0F;
            } else {
                return 24.0F;
            }
        }
    }

    private float renderSettingRow(
        UiDrawContext context, Setting setting, float x, float y, float width, float y3, float var7, float factor, boolean darkMode, ClientColor other, ClientColor black
    ) {
        if (y + 34.0F < y3 || y > var7) {
            return this.getRowHeight(setting);
        } else if (setting instanceof BooleanSetting booleanSetting) {
            return this.renderBooleanRow(context, booleanSetting, x, y, width, factor, darkMode, other, black);
        } else if (setting instanceof SliderSetting slider) {
            return this.renderSliderRow(context, slider, x, y, width, factor, darkMode, other, black);
        } else if (setting instanceof RangeSetting rangeSetting) {
            return this.renderRangeRow(context, rangeSetting, x, y, width, factor, darkMode, other, black);
        } else if (setting instanceof ModeSetting modeSetting) {
            return this.renderModeRow(context, modeSetting, x, y, width, factor, darkMode, other, black);
        } else if (setting instanceof MultiSelectSetting multiSelectSetting) {
            return this.renderSelectRow(context, multiSelectSetting, x, y, width, factor, darkMode, other, black);
        } else if (setting instanceof TextSetting textSetting) {
            return this.renderStringRow(context, textSetting, x, y, width, factor, darkMode, other, black);
        } else if (setting instanceof ButtonSetting buttonSetting) {
            return this.renderButtonRow(context, buttonSetting, x, y, width, factor, darkMode, other, black);
        } else if (setting instanceof BlockListSetting blockListSetting) {
            return this.renderBlockListRow(context, blockListSetting, x, y, width, factor, darkMode, other, black);
        } else if (setting instanceof ColorSetting colorSetting) {
            return this.renderColorRow(context, colorSetting, x, y, width, factor, darkMode, other, black);
        } else if (setting instanceof KeyBindSetting keyBindSetting) {
            return this.renderBindRow(context, keyBindSetting, x, y, width, factor, darkMode, other, black);
        } else {
            return setting instanceof ClickGuiMarker
                ? this.renderGenericRow(context, setting, x, y, width, factor, darkMode, black)
                : this.renderGenericRow(context, setting, x, y, width, factor, darkMode, black);
        }
    }

    private float renderSliderRow(UiDrawContext context, SliderSetting slider, float x3, float y3, float width4, float factor, boolean darkMode, ClientColor color2, ClientColor black) {
        float var10 = 34.0F;
        ClientColor color = (darkMode ? new ClientColor(36.0F, 36.0F, 40.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F)).multiplyAlpha(factor);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(slider.getName()), x3 + 10.0F, y3 + 4.0F, black);
        float slider2 = slider.getValue();
        float target = (slider2 - slider.getMin()) / (slider.getMax() - slider.getMin());
        float orCreateSliderAnim = this.getOrCreateSliderAnim(slider, target);
        float x = x3 + 10.0F;
        float y = y3 + 22.0F;
        float width = width4 - 20.0F;
        context.drawRoundedRect(x, y, width, 4.0F, BorderRadius.all(2.0F), color);
        if (!darkMode) {
            context.drawRoundedBorder(x, y, width, 4.0F, 0.18F, BorderRadius.all(2.0F), color5.multiplyAlpha(factor));
        }

        float width2 = Math.max(0.0F, width * orCreateSliderAnim);
        if (width2 > 0.0F) {
            BorderRadius borderRadius = width2 >= width - 2.0F ? BorderRadius.all(2.0F) : BorderRadius.left(2.0F, 2.0F);
            context.drawRoundedRect(x, y, width2, 4.0F, borderRadius, color2);
        }

        float width3 = 8.0F;
        float x2 = x + width * orCreateSliderAnim - width3 / 2.0F;
        float y2 = y + 2.0F - width3 / 2.0F;
        context.drawShadow(x2, y2, width3, width3, 4.0F, BorderRadius.all(width3 / 2.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.22F * factor));
        context.drawRoundedRect(x2, y2, width3, width3, BorderRadius.all(width3 / 2.0F), ThemeColorSetting.textColor.multiplyAlpha(factor));
        context.drawRoundedBorder(
            x2,
            y2,
            width3,
            width3,
            0.4F,
            BorderRadius.all(width3 / 2.0F),
            (darkMode ? new ClientColor(55.0F, 55.0F, 60.0F, 255.0F) : new ClientColor(200.0F, 200.0F, 205.0F, 255.0F)).multiplyAlpha(factor)
        );
        context.drawRoundedRect(x2 + 2.0F, y2 + 2.0F, width3 - 4.0F, width3 - 4.0F, BorderRadius.all((width3 - 4.0F) / 2.0F), color2);
        String text = String.format(Locale.US, "%.1f%s", slider2, slider.getFormattedSuffix());
        context.drawRightText(MsdfFonts.REGULAR.withSize(7.0F), text, x3 + width4 - 10.0F, y3 + 4.0F, color4.multiplyAlpha(factor));
        if (MouseHoverUtil.isHovered(x, y - 5.0, width, 14.0, context)) {
            CursorManager.setCursor(CursorType.HAND);
        }

        return var10;
    }

    private float renderModeRow(UiDrawContext context, ModeSetting modeSetting, float x, float y, float width, float factor, boolean darkMode, ClientColor other, ClientColor black) {
        float height = 26.0F;
        boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
        if (hovered) {
            ClientColor color = (darkMode ? new ClientColor(32.0F, 32.0F, 36.0F, 160.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 180.0F)).multiplyAlpha(factor);
            context.drawRoundedRect(x, y, width, height, BorderRadius.all(5.0F), color);
        }

        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(modeSetting.getName()), x + 10.0F, y + (height - 8.5F) / 2.0F + 0.5F, black);
        float width2 = 110.0F;
        float height2 = 16.0F;
        float x2 = x + width - width2 - 10.0F;
        float y2 = y + (height - height2) / 2.0F;
        this.map2.put(modeSetting, x2);
        this.map5.put(modeSetting, y2);
        this.map4.put(modeSetting, width2);
        ClientColor color = (darkMode ? new ClientColor(32.0F, 32.0F, 36.0F, 255.0F) : new ClientColor(238.0F, 238.0F, 242.0F, 255.0F)).multiplyAlpha(factor);
        context.drawRoundedRect(x2, y2, width2, height2, BorderRadius.all(4.0F), color);
        if (!darkMode) {
            context.drawRoundedBorder(x2, y2, width2, height2, 0.18F, BorderRadius.all(4.0F), color5.multiplyAlpha(factor));
        }

        String text = modeSetting.getSelected() != null ? this.formatSettingName(modeSetting.getSelected().getName()) : "None";
        context.drawText(MsdfFonts.REGULAR.withSize(7.5F), text, x2 + 6.0F, y2 + (height2 - 7.5F) / 2.0F + 0.5F, black);
        boolean var18 = this.map3.getOrDefault(modeSetting, false);
        String text2 = var18 ? "▲" : "▼";
        context.drawText(MsdfFonts.REGULAR.withSize(6.5F), text2, x2 + width2 - 12.0F, y2 + 4.5F, color4.multiplyAlpha(factor));
        if (MouseHoverUtil.isHovered(x2, y2, width2, height2, context)) {
            CursorManager.setCursor(CursorType.HAND);
        }

        return height;
    }

    private void renderAvatarEditor(UiDrawContext context) {
        this.animation9.animateTo(this.id_7557 ? 0.0F : 1.0F);
        float factor = this.animation9.getValue();
        if (factor <= 0.01F && this.id_7557) {
            this.Cls_621 = false;
            this.id_7557 = false;
            this.saveProfileState();
        } else {
            boolean darkMode = ThemeSettings.getInstance().isDarkMode();
            ClientColor color2 = darkMode ? new ClientColor(24.0F, 24.0F, 27.0F, 255.0F) : color;
            ClientColor color7 = darkMode ? new ClientColor(39.0F, 39.0F, 42.0F, 255.0F) : color5;
            ClientColor color8 = darkMode ? color : color3;
            ClientColor color3 = darkMode ? new ClientColor(39.0F, 39.0F, 42.0F, 255.0F) : color6;
            ClientColor other = darkMode ? new ClientColor(55.0F, 55.0F, 60.0F, 255.0F) : color5;
            float width = 260.0F;
            float height = 220.0F;
            float x2 = SCREEN_SIZE.getScaledWidth() / 2.0F - width / 2.0F;
            float y2 = SCREEN_SIZE.getScaledHeight() / 2.0F - height / 2.0F;
            context.pushMatrix();
            WorldRenderUtil.pushScaled(context.getMatrices(), x2 + width / 2.0F, y2 + height / 2.0F, 0.9F + 0.1F * factor);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            context.drawShadow(x2, y2 + 8.0F * (1.0F - factor), width, height, 26.0F, BorderRadius.all(8.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.26F * factor));
            context.drawRoundedRect(x2, y2, width, height, BorderRadius.all(8.0F), color7.multiplyAlpha(factor));
            context.drawRoundedRect(x2 + 1.0F, y2 + 1.0F, width - 2.0F, height - 2.0F, BorderRadius.all(7.0F), color2.multiplyAlpha(factor));
            context.drawText(MsdfFonts.SEMIBOLD.withSize(9.0F), "Edit profile picture", x2 + 14.0F, y2 + 12.0F, color8.multiplyAlpha(factor));
            float x = x2 + width / 2.0F - 48.0F;
            float y = y2 + 42.0F;
            context.drawRoundedRect(x - 4.0F, y - 4.0F, 104.0F, 104.0F, BorderRadius.all(52.0F), (darkMode ? new ClientColor(39.0F, 39.0F, 42.0F, 255.0F) : color6).multiplyAlpha(factor));
            if (this.localProfileAvatarTexture != null) {
                context.drawRoundedTexture(this.localProfileAvatarTexture, x, y, 96.0F, 96.0F, BorderRadius.all(48.0F), color.multiplyAlpha(factor));
            }

            context.drawCenteredText(MsdfFonts.REGULAR.withSize(6.5F), "Drag image. Scroll to resize.", x2 + width / 2.0F, y2 + 150.0F, color4.multiplyAlpha(factor));
            boolean hovered = MouseHoverUtil.isHovered(x2 + 42.0F, y2 + 178.0F, 52.0, 20.0, context);
            boolean hovered2 = MouseHoverUtil.isHovered(x2 + width - 94.0F, y2 + 178.0F, 52.0, 20.0, context);
            float progress = this.animation13.animateTo(hovered ? 1.0F : 0.0F);
            float var18 = this.animation14.animateTo(hovered2 ? 1.0F : 0.0F);
            context.drawRoundedRect(x2 + 42.0F, y2 + 178.0F - progress, 52.0F, 20.0F, BorderRadius.all(4.0F), color3.interpolate(other, progress).multiplyAlpha(factor));
            context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(7.0F), "Reset", x2 + 68.0F, y2 + 184.0F - progress, color8.multiplyAlpha(factor));
            this.renderAccentButton(context, x2 + width - 94.0F, y2 + 178.0F, 52.0F, 20.0F, "Done", var18, factor);
            if (hovered || hovered2 || MouseHoverUtil.isHovered(x, y, 96.0, 96.0, context)) {
                CursorManager.setCursor(CursorType.HAND);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            context.popMatrix();
        }
    }

    private void focusProfileField(MenuSearchBar instance) {
        this.displayNameBar.setFocused(instance == this.displayNameBar);
        this.pngPathBar.setFocused(instance == this.pngPathBar);
        this.searchBar.setFocused(false);
        this.configNameBar.setFocused(false);
        this.usernameBar.setFocused(false);
        this.friendAliasBar.setFocused(false);
        MenuSearchBar.instance = instance;
    }

    private void blurProfileFields() {
        this.displayNameBar.setFocused(false);
        this.pngPathBar.setFocused(false);
    }

    private void lambdaRender5(UiDrawContext context, float var2, float var3, float var4, float var5, float factor) {
        this.renderEmpty(context, var2, var3, var4, var5, texture, "Cosmetics are coming next update.", "Check back in the next update", factor);
    }

    private void renderSectionView(UiDrawContext context, float x4, float y5, float x5, float y22, float width32, float factor, ContentRenderer contentRenderer) {
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor black = (darkMode ? color : color3).multiplyAlpha(factor);
        float y4 = y22 - 1.0F;
        String text = this.currentPage == MenuPage.CONFIGS ? "Configs" : (this.currentPage == MenuPage.THEMES ? "Themes" : (this.currentPage == MenuPage.COSMETICS ? "Cosmetics" : "Friends"));
        context.drawText(MsdfFonts.BOLD.withSize(13.0F), text, x5, y4 + 3.0F, black);
        float width = MsdfFonts.BOLD.withSize(13.0F).getFont().getWidth(text, 13.0F);
        if (this.currentPage == MenuPage.CONFIGS) {
            float x = x5 + width + 10.0F;
            float y = y4;
            float width4 = 110.0F;
            float height = 16.0F;
            ClientColor color2 = darkMode ? new ClientColor(16.0F, 16.0F, 17.0F, 255.0F) : color;
            context.drawRoundedRect(x, y, width4, height, BorderRadius.all(4.0F), color2.multiplyAlpha(factor));
            if (!darkMode) {
                context.drawRoundedBorder(x, y, width4, height, 0.18F, BorderRadius.all(4.0F), color5.multiplyAlpha(factor));
            }

            if (MouseHoverUtil.isHovered(x, y, width4, height, context)) {
                CursorManager.setCursor(CursorType.TEXT);
            }

            context.drawTexture(Moondlc.id("textures/iconpack/search.png"), x + 5.0F, y + 3.5F, 9.0F, 9.0F, color4.multiplyAlpha(factor));
            this.searchBar.setAlpha(factor);
            this.searchBar.setBounds(x + 11.5F, y, width4 - 13.0F, height);
            this.searchBar.setBlack(darkMode ? color : color3);
            float x2 = x + width4 + 6.0F;
            float y2 = y4;
            float width5 = 16.0F;
            boolean hovered = MouseHoverUtil.isHovered(x2, y2, width5, width5, context);
            if (hovered) {
                CursorManager.setCursor(CursorType.HAND);
            }

            ClientColor color5 = darkMode ? (hovered ? new ClientColor(28.0F, 28.0F, 32.0F, 255.0F) : new ClientColor(18.0F, 18.0F, 20.0F, 255.0F)) : (hovered ? color6 : color);
            context.drawRoundedRect(x2, y2, width5, width5, BorderRadius.all(4.0F), color5.multiplyAlpha(factor));
            float width2 = MsdfFonts.LUCIDE.withSize(8.0F).getWidth("\ue247");
            ClientColor color7 = hovered ? (darkMode ? color : color3) : color4;
            context.drawText(MsdfFonts.LUCIDE.withSize(8.0F), "\ue247", x2 + (width5 - width2) / 2.0F, y2 + 5.5F, color7.multiplyAlpha(factor));
            float x3 = x2 + width5 + 6.0F;
            float y3 = y4;
            float width6 = 16.0F;
            boolean hovered2 = MouseHoverUtil.isHovered(x3, y3, width6, width6, context);
            if (hovered2) {
                CursorManager.setCursor(CursorType.HAND);
            }

            ClientColor color8 = darkMode ? (hovered2 ? new ClientColor(28.0F, 28.0F, 32.0F, 255.0F) : new ClientColor(18.0F, 18.0F, 20.0F, 255.0F)) : (hovered ? color6 : color);
            context.drawRoundedRect(x3, y3, width6, width6, BorderRadius.all(4.0F), color8.multiplyAlpha(factor));
            float width3 = MsdfFonts.LUCIDE.withSize(8.0F).getWidth("\ue72d");
            ClientColor color6 = hovered2 ? (darkMode ? color : color3) : color4;
            context.drawText(MsdfFonts.LUCIDE.withSize(8.0F), "\ue72d", x3 + (width6 - width3) / 2.0F, y3 + 5.5F, color6.multiplyAlpha(factor));
        } else if (this.currentPage == MenuPage.FRIENDS) {
            float x = x5 + width + 8.0F;
            float y = y4;
            float width3 = 16.0F;
            boolean hovered = MouseHoverUtil.isHovered(x, y, width3, width3, context);
            if (hovered) {
                CursorManager.setCursor(CursorType.HAND);
            }

            ClientColor color2 = darkMode ? (hovered ? new ClientColor(28.0F, 28.0F, 32.0F, 255.0F) : new ClientColor(18.0F, 18.0F, 20.0F, 255.0F)) : (hovered ? color6 : color);
            context.drawRoundedRect(x, y, width3, width3, BorderRadius.all(4.0F), color2.multiplyAlpha(factor));
            float width2 = MsdfFonts.LUCIDE.withSize(8.0F).getWidth("\ue72d");
            ClientColor color5 = hovered ? (darkMode ? color : color3) : color4;
            context.drawText(MsdfFonts.LUCIDE.withSize(8.0F), "\ue72d", x + (width3 - width2) / 2.0F, y + 5.5F, color5.multiplyAlpha(factor));
        }

        float var34 = y22 + 20.0F;
        float var36 = 390.0F - (var34 - y5) - 10.0F;
        contentRenderer.render(context, x5, var34, width32, var36, factor);
    }

    public void mergeSettingsTab(SettingsPanel settingsPanel) {
        settingsPanel.close();
        this.moduleCard3 = settingsPanel.getModuleCard();
        this.settingsPanel = new SettingsPanel(this.moduleCard3, this, 0.0F, 0.0F);
        this.settingsPanel.id_7618(true);
        this.animation24.setValue(0.0F);
        this.currentPage = MenuPage.MODULES;
    }

    public static String getAccountUsername() {
        String text = LauncherSession.getInstance().getUsername();
        return text != null && !text.isEmpty() && !text.equalsIgnoreCase("Offline") && !text.equalsIgnoreCase("Unknown") ? text : "CrackedByLunex";
    }

    private void renderSearchBar(UiDrawContext context, float x4, float y4, float x2, float y3, float width2, float factor) {
        float width = Math.min(120.0F, Math.max(60.0F, width2 - 10.0F));
        float x = x2;
        float y = y3 - 2.0F;
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color2 = darkMode ? new ClientColor(16.0F, 16.0F, 17.0F, 255.0F) : color;
        ClientColor color52 = color5;
        ClientColor black = darkMode ? color : color3;
        context.drawRoundedRect(x, y, width, 16.0F, BorderRadius.all(4.0F), color2.multiplyAlpha(factor));
        if (!darkMode) {
            context.drawRoundedBorder(x, y, width, 16.0F, 0.18F, BorderRadius.all(4.0F), color52.multiplyAlpha(factor));
        }

        if (MouseHoverUtil.isHovered(x, y, width, 16.0, context)) {
            CursorManager.setCursor(CursorType.TEXT);
        }

        context.drawTexture(Moondlc.id("textures/iconpack/search.png"), x + 5.0F, y + 3.5F, 9.0F, 9.0F, color4.multiplyAlpha(factor));
        this.searchBar.setAlpha(factor);
        this.searchBar.setBounds(x + 11.5F, y, width - 13.0F, 16.0F);
        this.searchBar.setBlack(black);
        this.searchBar.render(context);
    }

    private void renderModuleGrid(UiDrawContext context, float x, float y, float width, float height, float var6, boolean var7) {
        ScissorStack.push(context.getMatrices(), x, y, width, height);
        int var8 = var7 ? 1 : 2;
        float width2 = var7 ? width : (width - 6.0F) / 2.0F;
        float var10 = 0.0F;
        float var11 = var6;
        boolean var12 = !this.searchBar.getText().trim().isEmpty();
        List<ModuleCard> moduleCards;
        if (var12) {
            moduleCards = new ArrayList<>();

            for (CategoryButton categoryButton : this.list2) {
                moduleCards.addAll(categoryButton.getList());
            }
        } else {
            CategoryButton first = this.list2.stream().filter(this::lambdaRenderModuleGrid11).findFirst().orElse(null);
            if (first == null) {
                ScissorStack.pop();
                return;
            }

            moduleCards = first.getList();
        }

        ArrayList<ModuleCard> moduleCards2 = new ArrayList<>();

        for (ModuleCard moduleCard : moduleCards) {
            if (!this.searchHides(moduleCard)) {
                boolean var17 = this.list3.stream().anyMatch(varW -> ClickGuiScreen.lambdaRenderModuleGrid12(moduleCard, varW));
                moduleCard.getAnimation().animate(!var17);
                moduleCard.getAnimation2().animate(!var17);
                float x2 = x + var10 * (width2 + 6.0F);
                float y2 = y + var11;
                moduleCard.setBounds(x2, y2, width2, 34.0F);
                if (y2 + 34.0F > y && y2 < y + height) {
                    moduleCards2.add(moduleCard);
                }

                if (++var10 >= var8) {
                    var10 = 0.0F;
                    var11 += 40.0F;
                }
            }
        }

        float animation = MathHelper.clamp(this.animation.getValue(), 0.0F, 1.0F);

        for (ModuleCard moduleCard : moduleCards2) {
            moduleCard.updateForward(context, animation);
            if (moduleCard.isHovered(context)) {
                CursorManager.setCursor(CursorType.HAND);
            }
        }

        for (ModuleCard moduleCard : moduleCards2) {
            moduleCard.drawRoundedRect(context, animation);
            moduleCard.drawToggle(context, animation);
        }

        MsdfTextBuffer msdfTextBuffer = new MsdfTextBuffer(VertexFormats.POSITION_TEXTURE_COLOR, MsdfFonts.SEMIBOLD);

        for (ModuleCard moduleCard : moduleCards2) {
            moduleCard.drawCenteredText(context, animation);
        }

        msdfTextBuffer.flush();

        for (ModuleCard moduleCard : moduleCards2) {
            moduleCard.render(context, animation);
        }

        float var31 = var11 + (var10 > 0.0F ? 40.0F : 0.0F) - var6;
        this.scrollHandler.setMinScroll(-Math.max(0.0F, var31 - height + 8.0F));
        ScissorStack.pop();
    }

    private float renderSelectRow(UiDrawContext context, MultiSelectSetting multiSelectSetting, float x2, float y3, float width2, float factor, boolean darkMode, ClientColor other, ClientColor black) {
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(multiSelectSetting.getName()), x2 + 10.0F, y3 + 4.0F, black);
        float x = x2 + 10.0F;
        float y = y3 + 18.0F;
        float height = 18.0F;
        float var13 = x2 + width2 - 10.0F;
        float y2 = y;

        for (MultiSelectOption multiSelectOption : multiSelectSetting.getOptions()) {
            if (!multiSelectOption.isHidden()) {
                String text = this.formatSettingName(multiSelectOption.getName());
                float width = MsdfFonts.REGULAR.withSize(8.0F).getWidth(text) + 16.0F;
                if (x + width > var13 && x > x2 + 10.0F) {
                    x = x2 + 10.0F;
                    y += height + 4.0F;
                }

                boolean multiSelectOption2 = multiSelectOption.isSelected();
                boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
                if (hovered) {
                    CursorManager.setCursor(CursorType.HAND);
                }

                ClientColor color6 = (hovered
                        ? (darkMode ? new ClientColor(82.0F, 82.0F, 86.0F, 255.0F) : new ClientColor(210.0F, 210.0F, 215.0F, 255.0F))
                        : (darkMode ? new ClientColor(68.0F, 68.0F, 72.0F, 255.0F) : new ClientColor(225.0F, 225.0F, 230.0F, 255.0F)))
                    .multiplyAlpha(factor);
                ClientColor color2 = multiSelectOption2 ? other : color6;
                context.drawRoundedRect(x, y, width, height, BorderRadius.all(5.0F), color2);
                if (!darkMode && !multiSelectOption2) {
                    context.drawRoundedBorder(x, y, width, height, 0.18F, BorderRadius.all(5.0F), color5.multiplyAlpha(factor));
                }

                ClientColor color4 = (multiSelectOption2 ? color : (darkMode ? color : color3)).multiplyAlpha(factor);
                context.drawCenteredText(MsdfFonts.REGULAR.withSize(8.0F), text, x + width / 2.0F, y + (height - 8.0F) / 2.0F + 0.5F, color4);
                x += width + 5.0F;
                y2 = Math.max(y2, y);
            }
        }

        return y2 - y3 + height + 4.0F;
    }

    private float renderStringRow(UiDrawContext context, TextSetting textSetting, float x2, float y2, float width2, float factor, boolean darkMode, ClientColor color2, ClientColor black) {
        float var10 = 26.0F;
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(textSetting.getName()), x2 + 10.0F, y2 + (var10 - 8.5F) / 2.0F + 0.5F, black);
        boolean var11 = this.textSetting == textSetting;
        String text = textSetting.getText() != null ? textSetting.getText() : "";
        if (var11) {
            long var13 = System.currentTimeMillis() / 400L;
            if (var13 % 2L == 0L) {
                text = text + "|";
            }
        }

        float width = 110.0F;
        float height = 16.0F;
        float x = x2 + width2 - width - 10.0F;
        float y = y2 + (var10 - height) / 2.0F;
        ClientColor color = (var11
                ? (darkMode ? new ClientColor(40.0F, 40.0F, 45.0F, 255.0F) : new ClientColor(245.0F, 245.0F, 250.0F, 255.0F))
                : (darkMode ? new ClientColor(30.0F, 30.0F, 34.0F, 255.0F) : new ClientColor(238.0F, 238.0F, 242.0F, 255.0F)))
            .multiplyAlpha(factor);
        context.drawRoundedRect(x, y, width, height, BorderRadius.all(4.0F), color);
        if (var11) {
            context.drawRoundedBorder(x, y, width, height, 0.18F, BorderRadius.all(4.0F), color2);
        } else if (!darkMode) {
            context.drawRoundedBorder(x, y, width, height, 0.18F, BorderRadius.all(4.0F), color5.multiplyAlpha(factor));
        }

        context.drawText(MsdfFonts.REGULAR.withSize(7.5F), text, x + 6.0F, y + (height - 7.5F) / 2.0F + 0.5F, black);
        if (MouseHoverUtil.isHovered(x, y, width, height, context)) {
            CursorManager.setCursor(CursorType.TEXT);
        }

        return var10;
    }

    private static boolean lambdaRender8(ColorPickerPopup colorPickerPopup) {
        return colorPickerPopup.getAnimation().getValue() == 0.0F && !colorPickerPopup.isForward2();
    }

    private float renderButtonRow(UiDrawContext context, ButtonSetting buttonSetting, float x2, float y2, float width2, float factor, boolean darkMode, ClientColor other, ClientColor color3) {
        float var10 = 28.0F;
        float width = width2 - 20.0F;
        float height = 20.0F;
        float x = x2 + 10.0F;
        float y = y2 + 4.0F;
        boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
        if (hovered) {
            CursorManager.setCursor(CursorType.HAND);
        }

        ClientColor color2 = (hovered ? other.multiplyAlpha(0.85F) : (darkMode ? new ClientColor(36.0F, 36.0F, 40.0F, 255.0F) : new ClientColor(235.0F, 235.0F, 240.0F, 255.0F))).multiplyAlpha(factor);
        context.drawRoundedRect(x, y, width, height, BorderRadius.all(4.0F), color2);
        if (!darkMode && !hovered) {
            context.drawRoundedBorder(x, y, width, height, 0.18F, BorderRadius.all(4.0F), color5.multiplyAlpha(factor));
        }

        context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(8.0F), this.formatSettingName(buttonSetting.getName()), x + width / 2.0F, y + 5.5F, hovered ? color.multiplyAlpha(factor) : color3);
        return var10;
    }

    private void renderRipEffect(UiDrawContext context, float x, float y) {
    }

    private float renderBooleanRow(UiDrawContext context, BooleanSetting booleanSetting, float x, float y, float width, float factor, boolean darkMode, ClientColor other, ClientColor black) {
        float height = 26.0F;
        boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
        if (hovered) {
            ClientColor color = (darkMode ? new ClientColor(32.0F, 32.0F, 36.0F, 160.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 180.0F)).multiplyAlpha(factor);
            context.drawRoundedRect(x, y, width, height, BorderRadius.all(5.0F), color);
            CursorManager.setCursor(CursorType.HAND);
        }

        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(booleanSetting.getName()), x + 10.0F, y + (height - 8.5F) / 2.0F + 0.5F, black);
        float progress = this.getOrCreateBoolAnim(booleanSetting);
        float width2 = 24.0F;
        float height2 = 14.0F;
        float x2 = x + width - width2 - 10.0F;
        float y2 = y + (height - height2) / 2.0F;
        ClientColor color4 = (darkMode ? new ClientColor(45.0F, 45.0F, 50.0F, 255.0F) : new ClientColor(209.0F, 213.0F, 219.0F, 255.0F)).multiplyAlpha(factor);
        ClientColor color2 = color4.interpolate(other, progress);
        context.drawRoundedRect(x2, y2, width2, height2, BorderRadius.all(7.0F), color2);
        float width3 = 10.0F;
        float x3 = x2 + 2.0F + 10.0F * progress;
        ClientColor color3 = (darkMode ? (progress > 0.5F ? color : new ClientColor(18.0F, 18.0F, 20.0F, 255.0F)) : color).multiplyAlpha(factor);
        context.drawRoundedRect(x3, y2 + 2.0F, width3, width3, BorderRadius.all(5.0F), color3);
        return height;
    }

    private void saveProfileState() {
        try {
            if (!FileManager.FILE.exists()) {
                FileManager.FILE.mkdirs();
            }

            JsonObject json = new JsonObject();
            json.addProperty("displayName", this.displayNameBar.getText());
            json.addProperty("avatarPath", this.pngPathBar.getText().trim().replace("\"", ""));
            json.addProperty("status", this.status.name());
            json.addProperty("avatarZoom", this.id_7566);
            json.addProperty("avatarOffsetX", this.id_7567);
            json.addProperty("avatarOffsetY", this.id_7568);
            FileWriter fileWriter = new FileWriter(this.getProfileStateFile());

            try {
                fileWriter.write(FileManager.GSON.toJson(json));
            } catch (Throwable throwable) {
                try {
                    fileWriter.close();
                } catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }

                throw throwable;
            }

            fileWriter.close();
            if (this.bufferedImage2 != null) {
                ImageIO.write(this.bufferedImage2, "png", this.getProfileAvatarFile());
            }
        } catch (IOException exception) {
        }
    }

    private float renderBlockListRow(UiDrawContext context, BlockListSetting blockListSetting, float x2, float y2, float width2, float factor, boolean darkMode, ClientColor other, ClientColor black) {
        float var10 = 26.0F;
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(blockListSetting.getName()), x2 + 10.0F, y2 + (var10 - 8.5F) / 2.0F + 0.5F, black);
        float width = 80.0F;
        float height = 16.0F;
        float x = x2 + width2 - width - 10.0F;
        float y = y2 + (var10 - height) / 2.0F;
        boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
        if (hovered) {
            CursorManager.setCursor(CursorType.HAND);
        }

        int var16 = blockListSetting.getBlocks() != null ? blockListSetting.getBlocks().size() : 0;
        String text = var16 + " blocks";
        ClientColor color2 = (hovered ? other.multiplyAlpha(0.85F) : (darkMode ? new ClientColor(32.0F, 32.0F, 36.0F, 255.0F) : new ClientColor(238.0F, 238.0F, 242.0F, 255.0F))).multiplyAlpha(factor);
        context.drawRoundedRect(x, y, width, height, BorderRadius.all(4.0F), color2);
        if (!darkMode && !hovered) {
            context.drawRoundedBorder(x, y, width, height, 0.18F, BorderRadius.all(4.0F), color5.multiplyAlpha(factor));
        }

        context.drawCenteredText(MsdfFonts.REGULAR.withSize(7.5F), text, x + width / 2.0F, y + 4.0F, hovered ? color.multiplyAlpha(factor) : black);
        return var10;
    }

    private float renderColorRow(UiDrawContext context, ColorSetting colorSetting, float x, float y, float width2, float factor, boolean darkMode, ClientColor color3, ClientColor black) {
        float height = 26.0F;
        boolean var11 = this.colorSetting == colorSetting;
        Animation animation = this.animationMap7.computeIfAbsent(colorSetting, ClickGuiScreen::lambdaRenderColorRow19);
        animation.animateTo(var11 ? 1.0F : 0.0F);
        float animation2 = animation.getValue();
        boolean hovered = MouseHoverUtil.isHovered(x, y, width2, height, context);
        if (hovered) {
            ClientColor color = (darkMode ? new ClientColor(32.0F, 32.0F, 36.0F, 160.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 180.0F)).multiplyAlpha(factor);
            context.drawRoundedRect(x, y, width2, height, BorderRadius.all(5.0F), color);
            CursorManager.setCursor(CursorType.HAND);
        }

        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(colorSetting.getName()), x + 10.0F, y + (height - 8.5F) / 2.0F + 0.5F, black);
        ClientColor color = colorSetting.getColor();
        float width3 = 16.0F;
        float x2 = x + width2 - width3 - 10.0F;
        float y2 = y + (height - width3) / 2.0F;
        String text = String.format("#%02X%02X%02X", (int)color.getRed(), (int)color.getGreen(), (int)color.getBlue());
        float width = MsdfFonts.MEDIUM.withSize(7.5F).getWidth(text);
        context.drawText(MsdfFonts.MEDIUM.withSize(7.5F), text, x2 - width - 8.0F, y + (height - 7.5F) / 2.0F + 0.5F, color4.multiplyAlpha(factor));
        context.drawRoundedRect(x2, y2, width3, width3, BorderRadius.all(4.0F), color.multiplyAlpha(factor));
        ClientColor color2 = (darkMode ? new ClientColor(55.0F, 55.0F, 60.0F, 255.0F) : new ClientColor(200.0F, 200.0F, 205.0F, 255.0F)).multiplyAlpha(factor);
        context.drawRoundedBorder(x2, y2, width3, width3, 0.18F, BorderRadius.all(4.0F), color2);
        if (animation2 > 0.005F) {
            float var22 = colorSetting.isAlphaAllowed() ? 120.0F : 106.0F;
            float height2 = var22 * animation2;
            ScissorStack.push(context.getMatrices(), x + 10.0F, y + height + 4.0F, width2 - 20.0F, height2);
            this.renderEmbeddedColorPicker(context, colorSetting, x + 10.0F, y + height + 4.0F, width2 - 20.0F, color3, darkMode, factor * animation2);
            ScissorStack.pop();
            return height + 4.0F + height2;
        } else {
            return height;
        }
    }

    private float renderBindRow(UiDrawContext context, KeyBindSetting keyBindSetting, float x, float y, float width, float factor, boolean darkMode, ClientColor other, ClientColor black) {
        float height = 26.0F;
        boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
        if (hovered) {
            ClientColor color = (darkMode ? new ClientColor(32.0F, 32.0F, 36.0F, 160.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 180.0F)).multiplyAlpha(factor);
            context.drawRoundedRect(x, y, width, height, BorderRadius.all(5.0F), color);
            CursorManager.setCursor(CursorType.HAND);
        }

        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(keyBindSetting.getName()), x + 10.0F, y + (height - 8.5F) / 2.0F + 0.5F, black);
        boolean var18 = this.keyBindSetting == keyBindSetting;
        String text = var18 ? "..." : (keyBindSetting.getKey() <= 0 ? "NONE" : KeyUtil.computeKey(keyBindSetting.getKey()));
        float width2 = Math.max(34.0F, MsdfFonts.MEDIUM.withSize(7.5F).getWidth(text) + 14.0F);
        float x2 = x + width - width2 - 10.0F;
        float y2 = y + (height - 14.0F) / 2.0F;
        ClientColor color2 = (var18 ? other : (darkMode ? new ClientColor(36.0F, 36.0F, 40.0F, 255.0F) : color7)).multiplyAlpha(factor);
        context.drawRoundedRect(x2, y2, width2, 14.0F, BorderRadius.all(4.0F), color2);
        context.drawCenteredText(MsdfFonts.MEDIUM.withSize(7.5F), text, x2 + width2 / 2.0F, y2 + 3.5F, color.multiplyAlpha(factor));
        return height;
    }

    private float renderGenericRow(UiDrawContext context, Setting setting, float x, float y, float width, float factor, boolean darkMode, ClientColor black) {
        float height = 24.0F;
        boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
        if (hovered) {
            ClientColor color = (darkMode ? new ClientColor(32.0F, 32.0F, 36.0F, 160.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 180.0F)).multiplyAlpha(factor);
            context.drawRoundedRect(x, y, width, height, BorderRadius.all(4.0F), color);
        }

        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(setting.getName()), x + 10.0F, y + 6.0F, black);
        return height;
    }

    public void undockSettingsTab(SettingsPanel settingsPanel) {
        ModuleCard moduleCard = settingsPanel.getModuleCard();
        this.moduleCard3 = null;
        float x = this.bounds.getX();
        float y = this.bounds.getY();
        this.openFlyingSettingsTab(moduleCard, x + 600.0F + 8.0F, y);
    }

    private static boolean lambdaRender6(SettingsPanel settingsPanel) {
        return !settingsPanel.isOpen() && settingsPanel.getAnimation2().getValue() < 0.01F;
    }

    private void setFieldText(MenuSearchBar displayNameBar, String pngImagePathBar2) {
        displayNameBar.reset();
        if (pngImagePathBar2 != null && !pngImagePathBar2.isEmpty()) {
            displayNameBar.insertText(pngImagePathBar2);
        }

        displayNameBar.setFocused(false);
    }

    private void renderKeybindPopup(UiDrawContext context) {
        this.animation21.setEasing(!this.id_0097 ? Easing.OVERSHOOT_STRONG : Easing.ANTICIPATE);
        this.animation21.setDuration((long)ThemeSettings.getInstance().getAnimationSpeedMs());
        this.animation21.animateTo(this.id_0097 ? 0.0F : 1.0F);
        float value = this.animation21.getValue();
        float factor = MathHelper.clamp(value, 0.0F, 1.0F);
        if (this.id_0097 && value <= 0.01F) {
            this.id_7558 = false;
            this.id_0097 = false;
            this.moduleCard2 = null;
            this.id_4977 = false;
        } else if (this.moduleCard2 != null) {
            IModule module = this.moduleCard2.getModule();
            if (this.id_4473) {
                this.id_2735 = context.getMouseX() - this.id_7561;
                this.id_3919 = context.getMouseY() - this.id_0099;
            }

            float width5 = 120.0F;
            float height3 = 48.0F;
            float x3 = this.id_2735;
            float y3 = this.id_3919;
            float scale = 0.5F + Math.max(0.0F, value) * 0.5F;
            context.pushMatrix();
            WorldRenderUtil.pushScaled(context.getMatrices(), x3 + width5 / 2.0F, y3 + height3 / 2.0F, scale);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            boolean darkMode = ThemeSettings.getInstance().isDarkMode();
            ClientColor color2 = darkMode ? new ClientColor(13.0F, 13.0F, 14.5F, 255.0F) : color;
            context.drawShadow(x3, y3 + 2.0F, width5, height3, 8.0F, BorderRadius.all(5.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.25F * factor));
            context.drawRoundedRect(x3, y3, width5, height3, BorderRadius.all(5.0F), color2.multiplyAlpha(factor));
            float width6 = 5.5F;
            float x4 = x3 + width5 - 9.5F;
            float y4 = y3 + 4.5F;
            boolean hovered = MouseHoverUtil.isHovered(x4 - 1.5, y4 - 1.5, width6 + 3.0, width6 + 3.0, context);
            ClientColor color3 = hovered ? new ClientColor(248.0F, 113.0F, 113.0F, 255.0F) : new ClientColor(239.0F, 68.0F, 68.0F, 255.0F);
            context.drawRoundedRect(x4, y4, width6, width6, BorderRadius.all(width6 / 2.0F), color3.multiplyAlpha(factor));
            context.drawCenteredText(MsdfFonts.BOLD.withSize(4.5F), "×", x4 + width6 / 2.0F, y4 + 0.3F, color.multiplyAlpha(factor));
            if (hovered) {
                CursorManager.setCursor(CursorType.HAND);
            }

            float x13 = x3 + 8.5F;
            float x8 = x13;
            float y8 = y3 + 8.5F;
            ClientColor color4 = darkMode ? color : new ClientColor(100.0F, 100.0F, 100.0F, 255.0F);
            context.drawText(MsdfFonts.SEMIBOLD.withSize(7.2F), module.getName(), x8, y8, color4.multiplyAlpha(factor));
            float width = MsdfFonts.SEMIBOLD.withSize(7.2F).getWidth(module.getName());
            float x = x13 + width + 6.0F;
            float y = y3 + 7.5F;
            float width3 = 18.0F;
            float height = 9.0F;
            this.animation22.animateTo(module.isEnabled() ? 1.0F : 0.0F);
            float progress = this.animation22.getValue();
            ClientColor color5 = darkMode ? new ClientColor(45.0F, 45.0F, 50.0F, 255.0F) : new ClientColor(185.0F, 185.0F, 185.0F, 255.0F);
            ClientColor other = ThemeSettings.getInstance().computeColor(x);
            ClientColor color6 = color5.interpolate(other, progress);
            context.drawRoundedRect(x, y, width3, height, BorderRadius.all(height / 2.0F), color6.multiplyAlpha(factor));
            float width7 = 6.6F;
            float x5 = x + 1.2F + progress * (width3 - width7 - 2.4F);
            float y5 = y + 1.2F;
            context.drawShadow(x5, y5, width7, width7, 2.5F, BorderRadius.all(width7 / 2.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.15F * factor));
            context.drawRoundedRect(x5, y5, width7, width7, BorderRadius.all(width7 / 2.0F), color.multiplyAlpha(factor));
            if (MouseHoverUtil.isHovered(x, y, width3, height, context)) {
                CursorManager.setCursor(CursorType.HAND);
            }

            float x9 = x13;
            float y9 = y3 + 21.5F;
            ClientColor color7 = darkMode ? new ClientColor(140.0F, 144.0F, 154.0F, 255.0F) : new ClientColor(141.0F, 141.0F, 141.0F, 255.0F);
            context.drawText(MsdfFonts.REGULAR.withSize(6.0F), "Keybind", x9, y9, color7.multiplyAlpha(factor));
            String text;
            if (this.id_4977) {
                text = "...";
            } else if (module.hasKey() && module.getKey() != 0 && module.getKey() != -1) {
                text = ModuleCard.getKeyLabel(module.getKey());
                if (text.isEmpty()) {
                    text = "n/a";
                }
            } else {
                text = "n/a";
            }

            SizedFont font = MsdfFonts.SEMIBOLD.withSize(5.5F);
            float width2 = font.getWidth(text);
            float width4 = Math.max(13.0F, width2 + 5.0F);
            float height2 = 9.0F;
            float x2 = x13 + MsdfFonts.REGULAR.withSize(6.0F).getWidth("Keybind") + 5.0F;
            float y2 = y3 + 20.0F;
            ClientColor color8 = this.id_4977
                ? new ClientColor(245.0F, 158.0F, 11.0F, 255.0F)
                : (darkMode ? new ClientColor(36.0F, 36.0F, 42.0F, 255.0F) : new ClientColor(54.0F, 54.0F, 54.0F, 255.0F));
            boolean hovered2 = MouseHoverUtil.isHovered(x2, y2, width4, height2, context);
            if (hovered2) {
                color8 = color8.interpolate(color, 0.15F);
                CursorManager.setCursor(CursorType.HAND);
            }

            context.drawRoundedRect(x2, y2, width4, height2, BorderRadius.all(2.0F), color8.multiplyAlpha(factor));
            context.drawCenteredText(font, text, x2 + width4 / 2.0F, y2 + 1.8F, color.multiplyAlpha(factor));
            float x10 = x13;
            float y10 = y3 + 34.5F;
            context.drawText(MsdfFonts.REGULAR.withSize(6.0F), "Keybind type", x10, y10, color7.multiplyAlpha(factor));
            boolean var47 = module.id_1408();
            float x11 = x13 + MsdfFonts.REGULAR.withSize(6.0F).getWidth("Keybind type") + 6.0F;
            float y11 = y3 + 34.5F;
            ClientColor color9 = darkMode ? color : new ClientColor(25.0F, 25.0F, 25.0F, 255.0F);
            ClientColor color10 = !var47 ? color9 : color7;
            context.drawText(!var47 ? MsdfFonts.SEMIBOLD.withSize(6.0F) : MsdfFonts.REGULAR.withSize(6.0F), "Toggle", x11, y11, color10.multiplyAlpha(factor));
            float x6 = x11 + MsdfFonts.SEMIBOLD.withSize(6.0F).getWidth("Toggle") + 4.0F;
            float y6 = y3 + 33.5F;
            float width8 = 18.0F;
            float height4 = 9.0F;
            this.animation23.animateTo(var47 ? 1.0F : 0.0F);
            float animation23 = this.animation23.getValue();
            ClientColor color11 = darkMode ? new ClientColor(45.0F, 45.0F, 50.0F, 255.0F) : new ClientColor(185.0F, 185.0F, 185.0F, 255.0F);
            context.drawRoundedRect(x6, y6, width8, height4, BorderRadius.all(height4 / 2.0F), color11.multiplyAlpha(factor));
            float x7 = x6 + 1.2F + animation23 * (width8 - width7 - 2.4F);
            float y7 = y6 + 1.2F;
            context.drawShadow(x7, y7, width7, width7, 2.5F, BorderRadius.all(width7 / 2.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.15F * factor));
            context.drawRoundedRect(x7, y7, width7, width7, BorderRadius.all(width7 / 2.0F), color.multiplyAlpha(factor));
            float x12 = x6 + width8 + 4.0F;
            float y12 = y3 + 34.5F;
            ClientColor color = var47 ? color9 : color7;
            context.drawText(var47 ? MsdfFonts.SEMIBOLD.withSize(6.2F) : MsdfFonts.REGULAR.withSize(6.2F), "Hold", x12, y12, color.multiplyAlpha(factor));
            boolean hovered3 = MouseHoverUtil.isHovered(x11 - 2.0F, y6 - 2.0F, x12 + 18.0F - x11, height4 + 4.0F, context);
            if (hovered3) {
                CursorManager.setCursor(CursorType.HAND);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            context.popMatrix();
        }
    }

    private float renderRangeRow(UiDrawContext context, RangeSetting rangeSetting, float x5, float y3, float width4, float factor, boolean darkMode, ClientColor color2, ClientColor black) {
        float var10 = 34.0F;
        ClientColor color = (darkMode ? new ClientColor(36.0F, 36.0F, 40.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F)).multiplyAlpha(factor);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.formatSettingName(rangeSetting.getName()), x5 + 10.0F, y3 + 4.0F, black);
        float target = (rangeSetting.getLower() - rangeSetting.getMinValue()) / (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
        float target2 = (rangeSetting.getUpper() - rangeSetting.getMinValue()) / (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
        Animation animation = this.animationMap4.computeIfAbsent(rangeSetting, varK -> ClickGuiScreen.lambdaRenderRangeRow16(target, varK));
        Animation animation2 = this.animationMap5.computeIfAbsent(rangeSetting, varK -> ClickGuiScreen.lambdaRenderRangeRow17(target2, varK));
        animation.animateTo(target);
        animation2.animateTo(target2);
        float animation3 = animation.getValue();
        float animation22 = animation2.getValue();
        String text = String.format(Locale.US, "%.1f - %.1f", rangeSetting.getLower(), rangeSetting.getUpper());
        context.drawRightText(MsdfFonts.REGULAR.withSize(7.0F), text, x5 + width4 - 10.0F, y3 + 4.0F, color4.multiplyAlpha(factor));
        float x = x5 + 10.0F;
        float y = y3 + 22.0F;
        float width = width4 - 20.0F;
        context.drawRoundedRect(x, y, width, 4.0F, BorderRadius.all(2.0F), color);
        if (!darkMode) {
            context.drawRoundedBorder(x, y, width, 4.0F, 0.18F, BorderRadius.all(2.0F), color5.multiplyAlpha(factor));
        }

        float x2 = x + width * animation3;
        float width2 = Math.max(0.0F, width * (animation22 - animation3));
        if (width2 > 0.0F) {
            context.drawRoundedRect(x2, y, width2, 4.0F, BorderRadius.all(2.0F), color2);
        }

        float width3 = 8.0F;
        float x3 = x + width * animation3 - width3 / 2.0F;
        float x4 = x + width * animation22 - width3 / 2.0F;
        float y2 = y + 2.0F - width3 / 2.0F;
        context.drawShadow(x3, y2, width3, width3, 4.0F, BorderRadius.all(width3 / 2.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.22F * factor));
        context.drawRoundedRect(x3, y2, width3, width3, BorderRadius.all(width3 / 2.0F), ThemeColorSetting.textColor.multiplyAlpha(factor));
        context.drawRoundedBorder(
            x3,
            y2,
            width3,
            width3,
            0.4F,
            BorderRadius.all(width3 / 2.0F),
            (darkMode ? new ClientColor(55.0F, 55.0F, 60.0F, 255.0F) : new ClientColor(200.0F, 200.0F, 205.0F, 255.0F)).multiplyAlpha(factor)
        );
        context.drawRoundedRect(x3 + 2.0F, y2 + 2.0F, width3 - 4.0F, width3 - 4.0F, BorderRadius.all((width3 - 4.0F) / 2.0F), color2);
        context.drawShadow(x4, y2, width3, width3, 4.0F, BorderRadius.all(width3 / 2.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.22F * factor));
        context.drawRoundedRect(x4, y2, width3, width3, BorderRadius.all(width3 / 2.0F), ThemeColorSetting.textColor.multiplyAlpha(factor));
        context.drawRoundedBorder(
            x4,
            y2,
            width3,
            width3,
            0.4F,
            BorderRadius.all(width3 / 2.0F),
            (darkMode ? new ClientColor(55.0F, 55.0F, 60.0F, 255.0F) : new ClientColor(200.0F, 200.0F, 205.0F, 255.0F)).multiplyAlpha(factor)
        );
        context.drawRoundedRect(x4 + 2.0F, y2 + 2.0F, width3 - 4.0F, width3 - 4.0F, BorderRadius.all((width3 - 4.0F) / 2.0F), color2);
        if (MouseHoverUtil.isHovered(x, y - 5.0, width, 14.0, context)) {
            CursorManager.setCursor(CursorType.HAND);
        }

        return var10;
    }

    private void loadProfileState() {
        File profileStateFile = this.getProfileStateFile();
        if (profileStateFile.exists()) {
            try (FileReader fileReader = new FileReader(profileStateFile)) {
                JsonObject json = JsonParser.parseReader(fileReader).getAsJsonObject();
                if (json.has("displayName")) {
                    this.setFieldText(this.displayNameBar, json.get("displayName").getAsString());
                }

                if (json.has("avatarPath")) {
                    this.setFieldText(this.pngPathBar, json.get("avatarPath").getAsString());
                }

                if (json.has("status")) {
                    this.status = UserStatus.valueOf(json.get("status").getAsString());
                }

                if (json.has("avatarZoom")) {
                    this.id_7566 = json.get("avatarZoom").getAsFloat();
                }

                if (json.has("avatarOffsetX")) {
                    this.id_7567 = json.get("avatarOffsetX").getAsFloat();
                }

                if (json.has("avatarOffsetY")) {
                    this.id_7568 = json.get("avatarOffsetY").getAsFloat();
                }

                String pngPathBar = this.pngPathBar.getText().trim();
                if (!pngPathBar.isEmpty()) {
                    this.loadAvatarFromPath(false);
                }
            } catch (Exception exception) {
            }
        }

        if (this.localProfileAvatarTexture == null) {
            File profileAvatarFile = this.getProfileAvatarFile();
            if (profileAvatarFile.exists()) {
                try {
                    this.bufferedImage2 = ImageIO.read(profileAvatarFile);
                    this.registerCroppedAvatarTexture();
                } catch (IOException exception) {
                }
            }
        }

        if (this.localProfileAvatarTexture != null) {
            UserAvatar.setIdentifier(this.localProfileAvatarTexture);
        }

        this.blurProfileFields();
    }

    public static ClickGuiScreen getCurrentScreen() {
        return mc.currentScreen instanceof ClickGuiScreen clickGuiScreen ? clickGuiScreen : null;
    }

    private void renderSidebar(UiDrawContext context, float x, float y, float width2, float factor) {
        MsdfFonts.ensureLoaded();
        ScissorStack.push(context.getMatrices(), x, y, width2, 390.0F);
        float var6 = MathHelper.clamp((width2 - 35.0F) / 80.0F, 0.0F, 1.0F);
        float factor2 = MathHelper.clamp(var6 * 1.6F, 0.0F, 1.0F) * factor;
        float var8 = (1.0F - var6) * -12.0F;
        float x4 = x + 30.0F + var8;
        float var10 = x + 17.5F;
        float y5 = y + 8.0F;
        float size = 22.0F;
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor black = (darkMode ? color : color3).multiplyAlpha(factor);
        float x2 = x + 6.5F;
        context.drawText(MsdfFonts.moonLogoFont.withSize(size), "A", x2, y5, black);
        if (factor2 > 0.005F) {
            float x3 = x2 + size + 6.0F + var8;
            context.drawText(MsdfFonts.BOLD.withSize(12.0F), "Moondlc", x3, y5 + 3.0F, black.multiplyAlpha(factor2));
            context.drawText(MsdfFonts.REGULAR.withSize(7.5F), "Version:", x3, y5 + 14.5F, new ClientColor(103.0F, 103.0F, 103.0F, 255.0F).multiplyAlpha(factor2));
            float width = MsdfFonts.REGULAR.withSize(7.5F).getWidth("Version: ");
            context.drawText(MsdfFonts.REGULAR.withSize(7.5F), "CrackedByLunex", x3 + width, y5 + 14.5F, ThemeSettings.getInstance().computeColor(x3).multiplyAlpha(factor2));
        }

        float y3 = y5 + size + 8.0F;
        ClientColor color2 = darkMode ? new ClientColor(36.0F, 36.0F, 40.0F, 150.0F) : new ClientColor(235.0F, 235.0F, 238.0F, 255.0F);
        context.drawRect(x + 8.0F, y3, width2 - 16.0F, 0.5F, color2.multiplyAlpha(factor2));
        float y2 = y3 + 10.0F;
        if (factor2 > 0.005F) {
            context.drawText(MsdfFonts.BOLD.withSize(7.5F), "FEATURES", x4 - 20.0F + var8, y2, new ClientColor(103.0F, 103.0F, 103.0F, 255.0F).multiplyAlpha(factor2));
        }

        y2 += 12.0F;
        String[] parts = new String[]{"Combat", "Movement", "Visuals", "Player", "Misc"};
        MenuCategory[] menuCategories = new MenuCategory[]{MenuCategory.COMBAT, MenuCategory.MOVEMENT, MenuCategory.VISUALS, MenuCategory.PLAYER, MenuCategory.OTHER};
        String[] parts2 = new String[]{"combat", "movement", "visuals", "player", "misc"};
        String[] parts3 = new String[]{"\ue65e", "\ue4f6", "\ue1dd", "\ue468", "\ue343"};

        for (int i = 0; i < menuCategories.length; i++) {
            boolean var24 = (this.currentPage == MenuPage.MODULES || this.currentPage == MenuPage.WIDGETS) && this.combat == menuCategories[i];
            boolean hovered = MouseHoverUtil.isHovered(x, y2, width2, 13.0, context);
            if (hovered) {
                CursorManager.setCursor(CursorType.HAND);
                ClientColor color = darkMode ? new ClientColor(39.0F, 39.0F, 42.0F, 100.0F) : color6.multiplyAlpha(0.4F);
                context.drawRoundedRect(x + 4.0F, y2 - 1.0F, width2 - 8.0F, 13.0F, BorderRadius.all(3.0F), color.multiplyAlpha(factor));
            }

            Animation animation = this.animationMap.computeIfAbsent(parts2[i], ClickGuiScreen::lambdaRenderSidebar9);
            animation.animateTo(var24 ? 1.0F : 0.0F);
            float progress = animation.getValue();
            ClientColor color42 = color4;
            ClientColor other = darkMode ? color : color3;
            ClientColor black2 = hovered ? other.multiplyAlpha(0.85F) : color42;
            black2 = black2.interpolate(other, progress).multiplyAlpha(factor);
            float width = MsdfFonts.LUCIDE.withSize(10.0F).getWidth(parts3[i]);
            context.drawText(MsdfFonts.LUCIDE.withSize(10.0F), parts3[i], var10 - width / 2.0F, y2 + 1.5F, black2);
            if (factor2 > 0.005F) {
                context.drawText(var24 ? MsdfFonts.SEMIBOLD.withSize(7.5F) : MsdfFonts.REGULAR.withSize(7.5F), parts[i], x4, y2 + 2.0F, black2.multiplyAlpha(factor2));
            }

            y2 += 14.0F;
        }

        y2 += 6.0F;
        if (factor2 > 0.005F) {
            context.drawText(MsdfFonts.BOLD.withSize(7.5F), "OTHERS", x4 - 20.0F + var8, y2, new ClientColor(103.0F, 103.0F, 103.0F, 255.0F).multiplyAlpha(factor2));
        }

        y2 += 12.0F;
        String[] parts4 = new String[]{"Configs", "Friends", "Themes", "Cosmetics"};
        MenuPage[] menuPages = new MenuPage[]{MenuPage.CONFIGS, MenuPage.FRIENDS, MenuPage.THEMES, MenuPage.COSMETICS};
        String[] parts5 = new String[]{"configs", "friends", "themes", "cosmetics"};
        String[] parts6 = new String[]{"\ue6fb", "\ue46e", "\ue2e7", "\ue5e3"};

        for (int i = 0; i < menuPages.length; i++) {
            boolean var48 = this.currentPage == menuPages[i];
            boolean hovered = MouseHoverUtil.isHovered(x, y2, width2, 13.0, context);
            if (hovered) {
                CursorManager.setCursor(CursorType.HAND);
                ClientColor color = darkMode ? new ClientColor(39.0F, 39.0F, 42.0F, 100.0F) : color6.multiplyAlpha(0.4F);
                context.drawRoundedRect(x + 4.0F, y2 - 1.0F, width2 - 8.0F, 13.0F, BorderRadius.all(3.0F), color.multiplyAlpha(factor));
            }

            Animation animation = this.animationMap.computeIfAbsent(parts5[i], ClickGuiScreen::lambdaRenderSidebar10);
            animation.animateTo(var48 ? 1.0F : 0.0F);
            float progress = animation.getValue();
            ClientColor color42 = color4;
            ClientColor other = darkMode ? color : color3;
            ClientColor black2 = hovered ? other.multiplyAlpha(0.85F) : color42;
            black2 = black2.interpolate(other, progress).multiplyAlpha(factor);
            float width = MsdfFonts.LUCIDE.withSize(10.0F).getWidth(parts6[i]);
            context.drawText(MsdfFonts.LUCIDE.withSize(10.0F), parts6[i], var10 - width / 2.0F, y2 + 1.5F, black2);
            if (factor2 > 0.005F) {
                context.drawText(var48 ? MsdfFonts.SEMIBOLD.withSize(7.5F) : MsdfFonts.REGULAR.withSize(7.5F), parts4[i], x4, y2 + 2.0F, black2.multiplyAlpha(factor2));
            }

            y2 += 14.0F;
        }

        float y4 = y + 390.0F - 30.0F;
        this.renderProfileAvatar(context, x + 6.0F, y4, 19.0F, factor);
        this.renderProfileStatus(context, x + 18.5F, y4 + 12.5F, 7.0F, factor);
        if (factor2 > 0.005F) {
            float x3 = x + 30.0F + var8;
            SizedFont font = MsdfFonts.SEMIBOLD.withSize(7.5F);
            ClientColor color5 = (darkMode ? color : color3).multiplyAlpha(factor);
            String accountUsername = getAccountUsername();
            String accountUidFormatted = getAccountUidFormatted();
            context.drawText(font, accountUsername, x3, y4 + 2.0F, color5.multiplyAlpha(factor2));
            context.drawText(MsdfFonts.SEMIBOLD.withSize(6.5F), accountUidFormatted, x3, y4 + 12.0F, color4.multiplyAlpha(factor2));
        }

        ScissorStack.pop();
    }

    private static boolean lambdaRender7(ModuleSettingsPopup moduleSettingsPopup) {
        return moduleSettingsPopup.getAnimation().getValue() == 0.0F && !moduleSettingsPopup.id_2205();
    }

    public void openModuleSettings(ModuleCard moduleCard) {
        this.moduleCard = moduleCard;
        this.scrollHandler2.reset();
        this.animation26.setValue(0.0F);
        this.currentPage = MenuPage.WIDGETS;
    }

    private void renderModulesView(UiDrawContext context, float x4, float y4, float x2, float y3, float width3, float factor) {
        float var8 = (float)(-this.scrollHandler.getScroll());
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color2 = darkMode ? color : color3;
        this.animation24.animateTo(this.moduleCard3 != null ? 1.0F : 0.0F);
        float animation24 = this.animation24.getValue();
        if (this.moduleCard3 == null && animation24 < 0.001F) {
            this.settingsPanel = null;
        }

        float var12 = 16.0F;
        float var13 = (width3 - 6.0F) / 2.0F;
        float var14 = (width3 - var12) * 0.44F;
        boolean var15 = this.moduleCard3 != null || animation24 > 0.001F;
        float width2 = var15 ? var13 + (var14 - var13) * animation24 : width3;
        boolean var17 = var15;
        this.renderSearchBar(context, x4, y4, x2, y3, width2, factor);
        boolean var18 = !this.searchBar.getText().trim().isEmpty();
        String text = var18 ? "All" : (this.combat == MenuCategory.OTHER ? "Misc" : this.combat.getName());
        context.drawText(MsdfFonts.BOLD.withSize(13.0F), text, x2, y3 + 22.0F, color2.multiplyAlpha(factor));
        float y2 = y3 + 38.0F;
        float height2 = 390.0F - (y2 - y4) - 10.0F;
        this.renderModuleGrid(context, x2, y2, width2, height2, var8, var17);
        if (animation24 > 0.001F && this.settingsPanel != null) {
            float x3 = x2 + width2 + var12 / 2.0F;
            ClientColor color = darkMode ? new ClientColor(24.0F, 24.0F, 24.0F, 255.0F) : new ClientColor(235.0F, 235.0F, 238.0F, 255.0F);
            context.drawRect(x3, y4 + 10.0F, 0.5F, 370.0F, color.multiplyAlpha(factor * animation24));
            float x = x3 + var12 / 2.0F + (1.0F - animation24) * 16.0F;
            float width = width3 - width2 - var12;
            float y = y3;
            float height = 390.0F - (y - y4) - 10.0F;
            this.settingsPanel.setBounds(x, y, width, height);
            ScissorStack.push(context.getMatrices(), x3 + 1.0F, y, width + var12, height);
            this.settingsPanel.render(context);
            ScissorStack.pop();
        }
    }

    private boolean searchHides(ModuleCard moduleCard) {
        String searchBar = this.searchBar.getText();
        if (searchBar != null && !searchBar.isBlank()) {
            String searchBar2 = searchBar.toLowerCase();
            String name = moduleCard.getModule().getName().toLowerCase();
            return !name.contains(searchBar2) && !name.replace(" ", "").contains(searchBar2);
        } else {
            return false;
        }
    }

    private void handleMovementKeys() {
        if (mc.player != null && !this.isTyping()) {
            long handle = mc.getWindow().getHandle();
            KeyBinding[] keyBindings = new KeyBinding[]{
                mc.options.forwardKey, mc.options.backKey, mc.options.leftKey, mc.options.rightKey, mc.options.jumpKey
            };

            for (KeyBinding keyBinding : keyBindings) {
                if (keyBinding != null) {
                    try {
                        String boundKeyTranslationKey = keyBinding.getBoundKeyTranslationKey();
                        Key key = InputUtil.fromTranslationKey(boundKeyTranslationKey);
                        int code = key.getCode();
                        KeyBinding.setKeyPressed(key, InputUtil.isKeyPressed(handle, code));
                    } catch (Exception exception) {
                    }
                }
            }

            if (mc.player.getAbilities().flying) {
                try {
                    String boundKeyTranslationKey = mc.options.sneakKey.getBoundKeyTranslationKey();
                    Key key = InputUtil.fromTranslationKey(boundKeyTranslationKey);
                    int code = key.getCode();
                    KeyBinding.setKeyPressed(key, InputUtil.isKeyPressed(handle, code));
                } catch (Exception exception) {
                }
            }
        }
    }

    private void renderAccentButton(UiDrawContext context, float x, float y, float width, float height, String text, float var7, float factor) {
        float var9 = 1.0F * var7;
        float scale = 1.0F + 0.025F * var7;
        ClientColor other = ThemeSettings.getInstance().computeColor(x);
        ClientColor color2 = ThemeSettings.getInstance().isDarkMode() ? new ClientColor(32.0F, 32.0F, 36.0F, 255.0F) : color3;
        ClientColor color3 = color2.interpolate(other, var7 * 0.75F + (var7 > 0.01F ? 0.2F : 0.0F));
        context.pushMatrix();
        WorldRenderUtil.pushScaled(context.getMatrices(), x + width / 2.0F, y + height / 2.0F, scale);
        context.drawShadow(x, y - var9, width, height, 8.0F + 4.0F * var7, BorderRadius.all(4.0F), ThemeColorSetting.backgroundColor.multiplyAlpha((0.1F + 0.1F * var7) * factor));
        context.drawRoundedRect(x, y - var9, width, height, BorderRadius.all(4.0F), color3.multiplyAlpha(factor));
        if (!text.isEmpty()) {
            context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(7.0F), text, x + width / 2.0F, y + height / 2.0F - 2.5F - var9, color.multiplyAlpha(factor));
        }

        context.popMatrix();
    }

    public void openKeybindPopup(ModuleCard moduleCard, float mouseX, float mouseY) {
        this.moduleCard2 = moduleCard;
        this.id_7558 = true;
        this.id_0097 = false;
        this.id_4977 = false;
        this.id_4473 = false;
        this.animation21.setEasing(Easing.OVERSHOOT_STRONG);
        this.animation21.setDuration((long)ThemeSettings.getInstance().getAnimationSpeedMs());
        this.animation21.setValue(0.0F);
        this.animation22.setValue(moduleCard.getModule().isEnabled() ? 1.0F : 0.0F);
        this.animation23.setValue(moduleCard.getModule().id_1408() ? 1.0F : 0.0F);
        float var4 = 120.0F;
        float var5 = 48.0F;
        float scaledWidth = mc.getWindow().getScaledWidth();
        float scaledHeight = mc.getWindow().getScaledHeight();
        this.id_2735 = MathHelper.clamp(mouseX - var4 / 2.0F, 10.0F, scaledWidth - var4 - 10.0F);
        this.id_3919 = MathHelper.clamp(mouseY - var5 / 2.0F, 10.0F, scaledHeight - var5 - 10.0F);
    }

    private void renderBlackButton(UiDrawContext context, float x, float y, float width, float height, String text, float var7, float factor) {
        this.renderAccentButton(context, x, y, width, height, text, var7, factor);
    }

    private void openConfigActions(ConfigFile configFile, float mouseX, float mouseY) {
        this.configFile = configFile;
        this.id_7120 = true;
        this.id_7529 = false;
        this.animation7.setValue(0.0F);
        this.Cls_098 = Math.max(this.bounds.getX() + 8.0F, Math.min(mouseX, this.bounds.getX() + 600.0F - 250.0F));
        this.Cls_707 = Math.max(this.bounds.getY() + 8.0F, Math.min(mouseY, this.bounds.getY() + 390.0F - 184.0F));
        this.setFieldText(this.configNameBar2, configFile.getName());
        this.setFieldText(this.descriptionBar2, configFile.getDescription());
        this.setFieldText(this.menuSearchBar2, String.join(", ", configFile.getTags()));
        this.setFieldText(this.pngImagePathBar2, configFile.getImagePath());
        this.blurConfigFields();
    }

    private float getProfileBrushX(float var1, float var2) {
        return var1 + Math.min(var2, 150.0F) - 18.0F;
    }

    private boolean isFriendOnline(String unmodifiableList22) {
        if (mc.player != null && mc.player.networkHandler != null && unmodifiableList22 != null) {
            for (PlayerListEntry playerListEntry : mc.player.networkHandler.getPlayerList()) {
                if (playerListEntry.getProfile() != null && playerListEntry.getProfile().getName() != null && playerListEntry.getProfile().getName().equalsIgnoreCase(unmodifiableList22)) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    private float getProfileNameX(float var1) {
        return var1 + 28.0F;
    }

    private void saveFriendMeta() {
        try {
            File file2 = FileManager.FILE;
            if (!file2.exists()) {
                file2.mkdirs();
            }

            File file = new File(file2, "friend_meta.json");
            JsonObject json = new JsonObject();
            JsonObject json2 = new JsonObject();

            for (Entry entry : map7.entrySet()) {
                json2.addProperty((String)entry.getKey(), (String)entry.getValue());
            }

            json.add("aliases", json2);
            JsonArray jsonArray = new JsonArray();

            for (String text : newKeySet2) {
                jsonArray.add(text);
            }

            json.add("trusted", jsonArray);

            try (FileWriter fileWriter = new FileWriter(file)) {
                fileWriter.write(json.toString());
            }
        } catch (Exception exception) {
        }
    }

    private boolean loadAvatarFromPath(boolean var1) {
        String pngPathBar = this.pngPathBar.getText().trim().replace("\"", "");
        if (pngPathBar.isEmpty()) {
            this.id_7563 = "No path";
            return false;
        }

        try {
            BufferedImage bufferedImage;
            if (!pngPathBar.startsWith("http://") && !pngPathBar.startsWith("https://")) {
                bufferedImage = ImageIO.read(new File(pngPathBar));
            } else {
                bufferedImage = ImageIO.read(new URI(pngPathBar).toURL());
            }

            if (bufferedImage == null) {
                this.id_7563 = "Not an image";
                return false;
            }

            this.bufferedImage4 = bufferedImage;
            this.localProfileSourceTexture = Moondlc.id("local_profile_source_" + System.currentTimeMillis());
            mc.getTextureManager().registerTexture(this.localProfileSourceTexture, new NativeImageBackedTexture(ImageUtil.findNativeImage(bufferedImage, true)));
            if (var1) {
                this.id_7566 = 1.0F;
                this.id_7567 = 0.0F;
                this.id_7568 = 0.0F;
            }

            this.updateCroppedAvatar();
            this.id_7563 = "Loaded";
            this.saveProfileState();
            return true;
        } catch (Exception exception) {
            this.id_7563 = "Load failed";
            return false;
        }
    }

    private boolean loadAvatarFromPath() {
        return this.loadAvatarFromPath(true);
    }

    private Animation getThemeAnim(String text) {
        return this.animationMap8.computeIfAbsent(text, ClickGuiScreen::lambdaGetThemeAnim25);
    }

    private void cycleProfileStatus() {
        this.status = this.status == UserStatus.Cls_457 ? UserStatus.id_7414 : (this.status == UserStatus.id_7414 ? UserStatus.id_7415 : UserStatus.Cls_457);
        this.animation10.setValue(0.0F);
        this.saveProfileState();
    }

    private void renderEmpty(UiDrawContext context, float var2, float var3, float var4, float var5, Identifier texture, String text, String text2, float factor) {
        float var10 = var2 + var4 / 2.0F;
        float var11 = var3 + var5 / 2.0F;
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color5 = (darkMode ? color : color3).multiplyAlpha(factor);
        ClientColor color2 = (darkMode ? color : color4).multiplyAlpha(factor);
        context.drawTexture(texture, var10 - 22.0F, var11 - 34.0F, 44.0F, 44.0F, color2);
        context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(10.0F), text, var10, var11 + 16.0F, color5);
        context.drawCenteredText(MsdfFonts.REGULAR.withSize(7.5F), text2, var10, var11 + 30.0F, color4.multiplyAlpha(factor));
    }

    private void blurConfigFields() {
        this.focusOnly(null);
    }

    private BufferedImage fetchHeadImage(String text) {
        String[] parts = new String[]{
            "https://mc-heads.net/avatar/" + text + "/128",
            "https://minotar.net/helm/" + text + "/128",
            "https://crafatar.com/avatars/" + text + "?size=128&overlay"
        };

        for (String text2 : parts) {
            try {
                URL url = URI.create(text2).toURL();
                HttpURLConnection openConnection = (HttpURLConnection)url.openConnection();
                openConnection.setConnectTimeout(3000);
                openConnection.setReadTimeout(3000);
                openConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
                if (openConnection.getResponseCode() == 200) {
                    BufferedImage bufferedImage = ImageIO.read(openConnection.getInputStream());
                    if (bufferedImage != null) {
                        return bufferedImage;
                    }
                }
            } catch (Exception exception) {
            }
        }

        return null;
    }

    public Bounds getMenuWindow() {
        return this.bounds;
    }

    @Override
    public void onMouseReleased(double mouseX, double mouseY, MouseButton button) {
        if (this.id_7512) {
            this.id_7512 = false;
        }

        if (this.id_7549) {
            this.id_7549 = false;
        }

        if (this.id_7525) {
            this.id_7525 = false;
        }

        if (this.id_0231) {
            this.id_0231 = false;
        }

        if (this.id_4473) {
            this.id_4473 = false;
        }

        if (this.id_7584) {
            this.id_7584 = false;
        }

        if (this.id_5672) {
            this.id_5672 = false;
        }

        if (this.Cls_090) {
            this.Cls_090 = false;
        }

        if (this.Cls_613) {
            this.Cls_613 = false;
            this.saveProfileState();
        }

        if (this.id_4653) {
            this.id_4653 = false;
        }

        this.slider = null;
        this.rangeSetting = null;
        this.id_7580 = 0;
        this.id_6375 = -1;

        for (SettingsPanel settingsPanel : this.settingsPanels) {
            settingsPanel.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.settingsPanel != null) {
            this.settingsPanel.onMouseReleased(mouseX, mouseY, button);
        }

        for (ModuleSettingsPopup moduleSettingsPopup : this.list3) {
            moduleSettingsPopup.onMouseReleased(mouseX, mouseY, button);
        }

        for (ColorPickerPopup colorPickerPopup : this.list) {
            colorPickerPopup.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.searchBar.isFocused()) {
            this.searchBar.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.configNameBar.isFocused()) {
            this.configNameBar.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.descriptionBar.isFocused()) {
            this.descriptionBar.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.menuSearchBar.isFocused()) {
            this.menuSearchBar.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.pngImagePathBar.isFocused()) {
            this.pngImagePathBar.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.configNameBar2.isFocused()) {
            this.configNameBar2.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.descriptionBar2.isFocused()) {
            this.descriptionBar2.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.menuSearchBar2.isFocused()) {
            this.menuSearchBar2.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.pngImagePathBar2.isFocused()) {
            this.pngImagePathBar2.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.usernameBar.isFocused()) {
            this.usernameBar.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.friendAliasBar.isFocused()) {
            this.friendAliasBar.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.displayNameBar.isFocused()) {
            this.displayNameBar.onMouseReleased(mouseX, mouseY, button);
        }

        if (this.pngPathBar.isFocused()) {
            this.pngPathBar.onMouseReleased(mouseX, mouseY, button);
        }

        super.onMouseReleased(mouseX, mouseY, button);
    }

    public boolean isBindingModule() {
        return false;
    }

    @Override
    public void onMouseDragged(double mouseX, double mouseY, MouseButton button, double var6, double var8) {
        if (this.id_7558 && this.id_4473 && button == MouseButton.LEFT) {
            this.id_2735 = (float)mouseX - this.id_7561;
            this.id_3919 = (float)mouseY - this.id_0099;
        } else if (this.id_7528 && this.id_7525 && button == MouseButton.LEFT && this.currentPage == MenuPage.FRIENDS) {
            this.id_7524 = (float)mouseX - this.id_7526;
            this.id_1980 = (float)mouseY - this.id_7527;
        } else if (this.Cls_621 && this.Cls_613 && button == MouseButton.LEFT) {
            this.id_7567 += (float)var6;
            this.id_7568 += (float)var8;
            this.updateCroppedAvatar();
        } else if (this.id_7534 && this.id_4653 && button == MouseButton.LEFT) {
            this.id_7536 += (float)var6;
            this.id_7537 += (float)var8;
            this.updateCroppedConfigThumbnail();
        } else if (this.id_7584 && button == MouseButton.LEFT && this.currentPage == MenuPage.THEMES) {
            float animation27 = this.animation27.getValue();
            float var39 = this.bounds.getX() - (animation27 - 35.0F) / 2.0F + animation27 + 12.0F;
            float var42 = 541.0F;
            float var45 = 8.0F;
            float var48 = Math.round((var42 - var45 * 2.0F) * 0.31F);
            float var51 = var39 + 10.0F;
            float width = MsdfFonts.SEMIBOLD.withSize(7.0F).getFont().getWidth("Speed", 7.0F);
            String text = (int)ThemeSettings.getInstance().getSidebarSpeedMs() + "ms";
            float width2 = MsdfFonts.REGULAR.withSize(6.5F).getFont().getWidth(text, 6.5F);
            float var63 = var51 + width + 6.0F;
            float var66 = var39 + var48 - 10.0F - width2 - 6.0F;
            float var69 = Math.max(10.0F, var66 - var63);
            float var72 = (float)Math.max(0.0, Math.min(1.0, (mouseX - var63) / var69));
            ThemeSettings.getInstance().setSidebarSpeedMs(10.0F + var72 * 290.0F);
        } else if (this.id_5672 && button == MouseButton.LEFT && this.currentPage == MenuPage.THEMES) {
            float animation27 = this.animation27.getValue();
            float var38 = this.bounds.getX() - (animation27 - 35.0F) / 2.0F + animation27 + 12.0F;
            float var41 = 541.0F;
            float var44 = 8.0F;
            float var47 = Math.round((var41 - var44 * 2.0F) * 0.31F);
            float var50 = Math.round((var41 - var44 * 2.0F) * 0.38F);
            float var53 = var41 - var44 * 2.0F - var47 - var50;
            float var56 = var38 + var47 + var44 + var50 + var44;
            float var59 = var56 + 10.0F;
            float width = MsdfFonts.SEMIBOLD.withSize(7.0F).getFont().getWidth("Speed", 7.0F);
            String text = (int)ThemeSettings.getInstance().getAnimationSpeedMs() + "ms";
            float width2 = MsdfFonts.REGULAR.withSize(6.5F).getFont().getWidth(text, 6.5F);
            float var71 = var59 + width + 6.0F;
            float var74 = var56 + var53 - 10.0F - width2 - 6.0F;
            float var78 = Math.max(10.0F, var74 - var71);
            float var82 = (float)Math.max(0.0, Math.min(1.0, (mouseX - var71) / var78));
            ThemeSettings.getInstance().setAnimationSpeedMs(100.0F + var82 * 900.0F);
        } else if (this.Cls_090 && button == MouseButton.LEFT && this.currentPage == MenuPage.THEMES) {
            float animation27 = this.animation27.getValue();
            float var37 = this.bounds.getX() - (animation27 - 35.0F) / 2.0F + animation27 + 12.0F;
            float var40 = 541.0F;
            float var43 = 8.0F;
            float var46 = Math.round((var40 - var43 * 2.0F) * 0.31F);
            float var49 = Math.round((var40 - var43 * 2.0F) * 0.38F);
            float var52 = var40 - var43 * 2.0F - var46 - var49;
            float var55 = var37 + var46 + var43 + var49 + var43;
            float var58 = var55;
            float var61 = var58 + 10.0F;
            float width = MsdfFonts.SEMIBOLD.withSize(7.0F).getFont().getWidth("Opacity", 7.0F);
            String text = (int)ThemeSettings.getInstance().getBackgroundOpacity() + "%";
            float width2 = MsdfFonts.REGULAR.withSize(6.5F).getFont().getWidth(text, 6.5F);
            float var73 = var61 + width + 6.0F;
            float var77 = var58 + var52 - 10.0F - width2 - 6.0F;
            float var81 = Math.max(10.0F, var77 - var73);
            float var85 = (float)Math.max(0.0, Math.min(1.0, (mouseX - var73) / var81));
            ThemeSettings.getInstance().setBackgroundOpacity(var85 * 100.0F);
        } else {
            for (SettingsPanel settingsPanel : this.settingsPanels) {
                settingsPanel.onMouseDragged(mouseX, mouseY, button, var6, var8);
            }

            if (this.settingsPanel != null && this.moduleCard3 != null && this.currentPage == MenuPage.MODULES) {
                this.settingsPanel.onMouseDragged(mouseX, mouseY, button, var6, var8);
            }

            if (this.currentPage == MenuPage.WIDGETS && button == MouseButton.LEFT && this.moduleCard != null) {
                float x = this.bounds.getX();
                float y = this.bounds.getY();
                float animation27 = this.animation27.getValue();
                float var13 = x - (animation27 - 35.0F) / 2.0F;
                float var14 = var13 + animation27 + 12.0F;
                float var15 = 541.0F;
                float var16 = y + 14.0F + 56.0F + 4.0F;
                float var17 = (float)(-this.scrollHandler2.getScroll());
                float var18 = var16 + var17;

                for (Setting setting : this.moduleCard.getModule().getSettings()) {
                    if (setting.isVisible()) {
                        float rowHeight = this.getRowHeight(setting);
                        if (setting instanceof SliderSetting slider) {
                            float x2 = var14 + 10.0F;
                            float var25 = var18 + 22.0F;
                            float width = var15 - 20.0F;
                            if (this.slider == slider || MouseHoverUtil.isHovered(x2, var25 - 6.0, width, 16.0, mouseX, mouseY)) {
                                float value2 = MathHelper.clamp((float)((mouseX - x2) / width), 0.0F, 1.0F);
                                float value = slider.getMin() + value2 * (slider.getMax() - slider.getMin());
                                float step = slider.getStep();
                                if (step > 0.0F) {
                                    value = slider.getMin() + Math.round((value - slider.getMin()) / step) * step;
                                }

                                slider.setValue(value);
                                Animation animationMap3 = (Animation)this.animationMap3.get(slider);
                                if (animationMap3 != null) {
                                    animationMap3.setValue(value2);
                                }
                            }
                        } else if (setting instanceof RangeSetting rangeSetting) {
                            float var75 = var14 + 10.0F;
                            float var79 = var15 - 20.0F;
                            if (this.rangeSetting == rangeSetting) {
                                float var83 = MathHelper.clamp((float)((mouseX - var75) / var79), 0.0F, 1.0F);
                                float var86 = rangeSetting.getMinValue() + var83 * (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
                                if (this.id_7580 == 1) {
                                    rangeSetting.id_5504(Math.min(var86, rangeSetting.getUpper()));
                                } else if (this.id_7580 == 2) {
                                    rangeSetting.id_7622(Math.max(var86, rangeSetting.getLower()));
                                }

                                float value = (rangeSetting.getLower() - rangeSetting.getMinValue()) / (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
                                float value2 = (rangeSetting.getUpper() - rangeSetting.getMinValue()) / (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
                                Animation animationMap4 = (Animation)this.animationMap4.get(rangeSetting);
                                Animation animationMap5 = (Animation)this.animationMap5.get(rangeSetting);
                                if (animationMap4 != null) {
                                    animationMap4.setValue(value);
                                }

                                if (animationMap5 != null) {
                                    animationMap5.setValue(value2);
                                }
                            }
                        } else if (setting == this.colorSetting && this.id_6375 >= 0 && button == MouseButton.LEFT) {
                            float var76 = var18 + 30.0F;
                            float var80 = var14 + 18.0F;
                            float var84 = var76 + 8.0F;
                            float var87 = var15 - 36.0F;
                            float var89 = 56.0F;
                            float var91 = var80;
                            float var93 = var87;
                            if (this.id_6375 == 0) {
                                this.id_7554[1] = MathHelper.clamp(((float)mouseX - var80) / var87, 0.0F, 1.0F);
                                this.id_7554[2] = 1.0F - MathHelper.clamp(((float)mouseY - var84) / var89, 0.0F, 1.0F);
                                int var94 = Color.HSBtoRGB(this.id_7554[0], this.id_7554[1], this.id_7554[2]);
                                this.colorSetting.setColor(new ClientColor(var94 >> 16 & 0xFF, var94 >> 8 & 0xFF, var94 & 0xFF, this.colorSetting.getColor().getAlpha()));
                            } else if (this.id_6375 == 1) {
                                this.id_7554[0] = MathHelper.clamp(((float)mouseX - var91) / var93, 0.0F, 1.0F);
                                int var95 = Color.HSBtoRGB(this.id_7554[0], this.id_7554[1], this.id_7554[2]);
                                this.colorSetting.setColor(new ClientColor(var95 >> 16 & 0xFF, var95 >> 8 & 0xFF, var95 & 0xFF, this.colorSetting.getColor().getAlpha()));
                            } else if (this.id_6375 == 2 && this.colorSetting.isAlphaAllowed()) {
                                float var96 = MathHelper.clamp(((float)mouseX - var91) / var93, 0.0F, 1.0F);
                                this.colorSetting.setColor(new ClientColor(this.colorSetting.getColor().getRed(), this.colorSetting.getColor().getGreen(), this.colorSetting.getColor().getBlue(), var96 * 255.0F));
                            }
                        }

                        var18 += rowHeight + 4.0F;
                    }
                }
            }

            super.onMouseDragged(mouseX, mouseY, button, var6, var8);
        }
    }

    public MenuCategory getCurrentCategory() {
        return this.combat;
    }

    public List getCategories() {
        return this.list2;
    }

    public ScrollHandler getScrollHandler() {
        return this.scrollHandler;
    }

    public boolean isPrevFocused() {
        return this.focused;
    }

    public AnimatedIcon getSearchPenis() {
        return this.searchIcon;
    }

    public List getColorPickers() {
        return this.list;
    }

    @Override
    public void onMouseClicked(double mouseX, double mouseY, MouseButton button) {
        for (ColorPickerPopup colorPickerPopup : this.list) {
            boolean forward = colorPickerPopup.isForward();
            colorPickerPopup.onMouseClicked(mouseX, mouseY, button);
            if (colorPickerPopup.isHovered(mouseX, mouseY) || forward) {
                return;
            }

            colorPickerPopup.setForward2(false);
        }

        for (CategoryButton categoryButton : this.list2) {
            for (ModuleCard moduleCard : categoryButton.getList()) {
                if (moduleCard.isBinding()) {
                    moduleCard.getModule().setKey(button.getButtonIndex());
                    moduleCard.setBinding(false);
                    return;
                }
            }
        }

        for (SettingsPanel settingsPanel : this.settingsPanels) {
            settingsPanel.onMouseClicked(mouseX, mouseY, button);
            if (settingsPanel.isHovered(mouseX, mouseY)) {
                return;
            }
        }

        for (ModuleSettingsPopup moduleSettingsPopup : this.list3) {
            moduleSettingsPopup.onMouseClicked(mouseX, mouseY, button);
            if (moduleSettingsPopup.isHovered(mouseX, mouseY)) {
                return;
            }
        }

        float x = this.bounds.getX();
        float y = this.bounds.getY();
        float width7 = this.animation27.getValue();
        float var115 = width7 - 35.0F;
        float x4 = x - var115 / 2.0F;
        float var23 = y + 8.0F;
        float var24 = 22.0F;
        if (this.id_7558 && this.moduleCard2 != null) {
            float x2 = this.id_2735;
            float y2 = this.id_3919;
            float width2 = 120.0F;
            float height = 48.0F;
            IModule module = this.moduleCard2.getModule();
            if (this.id_4977) {
                int key = button.getButtonIndex() - 100;
                module.setKey(key);
                this.id_4977 = false;
            } else if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(x2 + width2 - 13.0, y2 + 2.0, 11.0, 10.0, mouseX, mouseY)) {
                this.id_0097 = true;
            } else {
                float var148 = x2 + 8.5F;
                float width = MsdfFonts.SEMIBOLD.withSize(7.2F).getWidth(module.getName());
                float var153 = var148 + width + 6.0F;
                float var155 = y2 + 7.5F;
                float var167 = 18.0F;
                float var178 = 9.0F;
                if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(var153 - 1.0, var155 - 1.0, var167 + 2.0, var178 + 2.0, mouseX, mouseY)) {
                    module.toggle();
                } else {
                    String text = module.hasKey() && module.getKey() != 0 && module.getKey() != -1 ? ModuleCard.getKeyLabel(module.getKey()) : "n/a";
                    SizedFont sizedFont = MsdfFonts.SEMIBOLD.withSize(5.5F);
                    float var211 = Math.max(13.0F, sizedFont.getWidth(text) + 5.0F);
                    float var221 = 9.0F;
                    float var232 = var148 + MsdfFonts.REGULAR.withSize(6.0F).getWidth("Keybind") + 5.0F;
                    float var242 = y2 + 20.0F;
                    if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(var232 - 1.0, var242 - 1.0, var211 + 2.0, var221 + 2.0, mouseX, mouseY)) {
                        this.id_4977 = true;
                    } else {
                        float var253 = var148 + MsdfFonts.REGULAR.withSize(6.0F).getWidth("Keybind type") + 6.0F;
                        float var261 = var253 + MsdfFonts.SEMIBOLD.withSize(6.0F).getWidth("Toggle") + 4.0F;
                        float var269 = y2 + 33.5F;
                        float var277 = 9.0F;
                        float var285 = var261 + 18.0F + 4.0F;
                        if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(var253 - 2.0, var269 - 1.5, var285 + 16.0F - var253, var277 + 3.0, mouseX, mouseY)) {
                            module.id_1381(!module.id_1408());
                        } else if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(x2, y2, width2, 10.0, mouseX, mouseY)) {
                            this.id_4473 = true;
                            this.id_7561 = (float)mouseX - x2;
                            this.id_0099 = (float)mouseY - y2;
                        } else if (!MouseHoverUtil.isHovered(x2, y2, width2, height, mouseX, mouseY)) {
                            this.id_0097 = true;
                        }
                    }
                }
            }
        } else if (this.id_7534) {
            float width = 260.0F;
            float height = 220.0F;
            float x3 = SCREEN_SIZE.getScaledWidth() / 2.0F - width / 2.0F;
            float y3 = SCREEN_SIZE.getScaledHeight() / 2.0F - height / 2.0F;
            float x2 = x3 + width / 2.0F - 48.0F;
            float y2 = y3 + 38.0F;
            if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(x2, y2, 96.0, 96.0, mouseX, mouseY)) {
                this.id_4653 = true;
            } else if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(x3 + 42.0F, y3 + 178.0F, 52.0, 20.0, mouseX, mouseY)) {
                this.id_6917 = 1.0F;
                this.id_7536 = 0.0F;
                this.id_7537 = 0.0F;
                this.updateCroppedConfigThumbnail();
            } else if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(x3 + width - 94.0F, y3 + 178.0F, 52.0, 20.0, mouseX, mouseY)) {
                this.saveConfigThumbnailToSelected();
                this.id_7535 = true;
                this.id_4653 = false;
            } else if (!MouseHoverUtil.isHovered(x3, y3, width, height, mouseX, mouseY)) {
                this.id_7535 = true;
            }
        } else if (this.Cls_621) {
            float width = 260.0F;
            float height = 220.0F;
            float x3 = SCREEN_SIZE.getScaledWidth() / 2.0F - width / 2.0F;
            float y3 = SCREEN_SIZE.getScaledHeight() / 2.0F - height / 2.0F;
            float x2 = x3 + width / 2.0F - 48.0F;
            float y2 = y3 + 42.0F;
            if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(x2, y2, 96.0, 96.0, mouseX, mouseY)) {
                this.Cls_613 = true;
            } else if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(x3 + 42.0F, y3 + 178.0F, 52.0, 20.0, mouseX, mouseY)) {
                this.id_7566 = 1.0F;
                this.id_7567 = 0.0F;
                this.id_7568 = 0.0F;
                this.updateCroppedAvatar();
            } else if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(x3 + width - 94.0F, y3 + 178.0F, 52.0, 20.0, mouseX, mouseY)) {
                this.id_7557 = true;
                this.Cls_613 = false;
                this.saveProfileState();
            } else if (!MouseHoverUtil.isHovered(x3, y3, width, height, mouseX, mouseY)) {
                this.id_7557 = true;
            }
        } else {
            if (this.id_4525) {
                float x2 = x + 38.0F;
                float y3 = y + 390.0F - 52.0F;
                float width2 = 145.0F;
                float height2 = 44.0F;
                float var29 = 5.5F;
                float var30 = x2 + width2 - 9.5F;
                float var31 = y3 + 4.5F;
                if (MouseHoverUtil.isHovered(var30 - 1.5, var31 - 1.5, var29 + 3.0, var29 + 3.0, mouseX, mouseY)) {
                    this.id_7556 = true;
                    this.blurProfileFields();
                    this.saveProfileState();
                    return;
                }

                float width = width2 - 17.0F;
                float height = 15.0F;
                float y2 = y3 + 19.5F;
                if (MouseHoverUtil.isHovered(x2 + 8.5, y2, width, height, mouseX, mouseY)) {
                    this.focusOnly(this.pngPathBar);
                    this.pngPathBar.onMouseClicked(mouseX, mouseY, button);
                    return;
                }

                if (MouseHoverUtil.isHovered(x2, y3, width2, height2, mouseX, mouseY)) {
                    return;
                }

                this.id_7556 = true;
                this.blurProfileFields();
                this.saveProfileState();
            }

            float var116 = var23 + var24 + 8.0F;
            float y2 = var116 + 10.0F + 12.0F;

            for (MenuCategory combat : new MenuCategory[]{MenuCategory.COMBAT, MenuCategory.MOVEMENT, MenuCategory.VISUALS, MenuCategory.PLAYER, MenuCategory.OTHER}) {
                if (MouseHoverUtil.isHovered(x4, y2, width7, 13.0, mouseX, mouseY)) {
                    if (this.combat != combat || this.currentPage != MenuPage.MODULES) {
                        UiSounds.uiSoundInstance6.play(0.8F);
                    }

                    this.currentPage = MenuPage.MODULES;
                    this.combat = combat;
                    this.scrollHandler.reset();
                    this.slider = null;
                    return;
                }

                y2 += 14.0F;
            }

            y2 += 18.0F;

            for (MenuPage currentPage : new MenuPage[]{MenuPage.CONFIGS, MenuPage.FRIENDS, MenuPage.THEMES, MenuPage.COSMETICS}) {
                if (MouseHoverUtil.isHovered(x4, y2, width7, 13.0, mouseX, mouseY)) {
                    if (this.currentPage != currentPage) {
                        UiSounds.uiSoundInstance6.play(0.8F);
                    }

                    this.currentPage = currentPage;
                    this.scrollHandler.reset();
                    this.slider = null;
                    return;
                }

                y2 += 14.0F;
            }

            float var127 = y + 390.0F - 30.0F;
            float var133 = MathHelper.clamp((width7 - 35.0F) / 80.0F, 0.0F, 1.0F);
            if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(x4, var127 - 3.0F, width7, 27.0, mouseX, mouseY)) {
                this.cycleProfileStatus();
            } else if (button == MouseButton.RIGHT && MouseHoverUtil.isHovered(x4, var127 - 3.0F, width7, 27.0, mouseX, mouseY)) {
                this.id_4525 = true;
                this.id_7556 = false;
                this.animation8.setValue(0.0F);
            } else {
                float x6 = x4 + width7 + 12.0F;
                float width8 = 541.0F;
                float y6 = y + 14.0F;
                if (this.settingsPanel != null
                    && this.moduleCard3 != null
                    && this.currentPage == MenuPage.MODULES
                    && MouseHoverUtil.isHovered(this.settingsPanel.getX(), this.settingsPanel.getY(), this.settingsPanel.getWidth(), this.settingsPanel.getHeight(), mouseX, mouseY)) {
                    this.settingsPanel.onMouseClicked(mouseX, mouseY, button);
                } else {
                    if (this.currentPage == MenuPage.CONFIGS) {
                        float width = MsdfFonts.BOLD.withSize(13.0F).getFont().getWidth("Configs", 13.0F);
                        float x2 = x6 + width + 10.0F;
                        float y3 = y6 - 1.0F;
                        float width2 = 110.0F;
                        float height = 16.0F;
                        if (MouseHoverUtil.isHovered(x2, y3, width2, height, mouseX, mouseY)) {
                            this.focusOnly(this.searchBar);
                            this.searchBar.onMouseClicked(mouseX, mouseY, button);
                            return;
                        }

                        float x3 = x2 + width2 + 6.0F;
                        float y4 = y3;
                        float width3 = 16.0F;
                        if (MouseHoverUtil.isHovered(x3, y4, width3, width3, mouseX, mouseY)) {
                            if (button == MouseButton.LEFT) {
                                try {
                                    File file = new File(ClientPaths.ALTS_PATH);
                                    if (!file.exists()) {
                                        file.mkdirs();
                                    }

                                    Util.getOperatingSystem().open(file);
                                } catch (Exception exception) {
                                }
                            }

                            return;
                        }

                        float x5 = x3 + width3 + 6.0F;
                        float y5 = y3;
                        float width4 = 16.0F;
                        if (MouseHoverUtil.isHovered(x5, y5, width4, width4, mouseX, mouseY)) {
                            if (button == MouseButton.LEFT) {
                                if (this.id_4438) {
                                    this.id_7532 = true;
                                } else {
                                    this.id_4438 = true;
                                    this.id_7532 = false;
                                    this.animation5.setValue(0.0F);
                                    this.id_7550 = x6 + width8 / 2.0F - 72.5F;
                                    this.ClickGUIModule = y6 + 30.0F;
                                    this.configNameBar.reset();
                                    this.menuSearchBar.reset();
                                    this.focusOnly(this.configNameBar);
                                }
                            }

                            return;
                        }
                    } else if (this.currentPage == MenuPage.FRIENDS) {
                        float x2 = x6 + MsdfFonts.BOLD.withSize(13.0F).getFont().getWidth("Friends", 13.0F) + 8.0F;
                        float y3 = y6 - 1.0F;
                        float width = 16.0F;
                        if (MouseHoverUtil.isHovered(x2, y3, width, width, mouseX, mouseY)) {
                            if (button == MouseButton.LEFT) {
                                if (this.id_7528) {
                                    this.id_7533 = true;
                                } else {
                                    this.id_7528 = true;
                                    this.id_7533 = false;
                                    this.animation6.setValue(0.0F);
                                    this.id_7524 = x6 + 130.0F;
                                    this.id_1980 = y6 - 4.0F;
                                    this.usernameBar.reset();
                                    this.focusOnly(this.usernameBar);
                                }
                            }

                            return;
                        }
                    }

                    if (this.currentPage == MenuPage.WIDGETS && this.moduleCard != null) {
                        if (MouseHoverUtil.isHovered(x6, y6, 52.0, 16.0, mouseX, mouseY)) {
                            this.currentPage = MenuPage.MODULES;
                            this.animationMap2.clear();
                            this.slider = null;
                            this.rangeSetting = null;
                            this.textSetting = null;
                        } else {
                            float x2 = x + 600.0F - 14.0F - 34.0F;
                            float y3 = y6 + 22.0F;
                            if (MouseHoverUtil.isHovered(x2, y3, 26.0, 14.0, mouseX, mouseY) && button == MouseButton.LEFT) {
                                this.moduleCard.getModule().toggle();
                            } else {
                                for (Setting setting : this.moduleCard.getModule().getSettings()) {
                                    if (setting instanceof ModeSetting modeSetting && this.map3.getOrDefault(modeSetting, false)) {
                                        Float map2 = (Float)this.map2.get(modeSetting);
                                        Float map5 = (Float)this.map5.get(modeSetting);
                                        Float map4 = (Float)this.map4.get(modeSetting);
                                        if (map2 != null && map5 != null && map4 != null) {
                                            float height2 = 15.0F;
                                            float y4 = map5 + 16.0F + 2.0F;
                                            float height = modeSetting.getOptions().size() * height2 + 4.0F;
                                            if (MouseHoverUtil.isHovered(map2.floatValue(), y4, map4.floatValue(), height, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                float y5 = y4 + 2.0F;

                                                for (ModeOption modeOption : modeSetting.getOptions()) {
                                                    if (MouseHoverUtil.isHovered(map2.floatValue(), y5, map4.floatValue(), height2, mouseX, mouseY)) {
                                                        modeOption.select();
                                                        this.map3.put(modeSetting, false);
                                                        return;
                                                    }

                                                    y5 += height2;
                                                }

                                                return;
                                            }
                                        }
                                    }
                                }

                                float var189 = y6 + 56.0F + 4.0F;
                                float var200 = (float)(-this.scrollHandler2.getScroll());
                                float y4 = var189 + var200;

                                for (Setting setting : this.moduleCard.getModule().getSettings()) {
                                    if (setting.isVisible()) {
                                        float height = this.getRowHeight(setting);
                                        if (setting instanceof BooleanSetting booleanSetting) {
                                            if (MouseHoverUtil.isHovered(x6, y4, width8, height, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                booleanSetting.toggle();
                                                return;
                                            }
                                        } else if (setting instanceof SliderSetting slider) {
                                            float var316 = x6 + 10.0F;
                                            float var327 = width8 - 20.0F;
                                            if (MouseHoverUtil.isHovered(x6 + 10.0F, y4 + 16.0F, width8 - 20.0F, 14.0, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                float var346 = (float)((mouseX - var316) / var327);
                                                var346 = Math.max(0.0F, Math.min(1.0F, var346));
                                                slider.setValue(slider.getMin() + var346 * (slider.getMax() - slider.getMin()));
                                                this.slider = slider;
                                                return;
                                            }
                                        } else if (setting instanceof RangeSetting rangeSetting) {
                                            float x3 = x6 + 10.0F;
                                            float width = width8 - 20.0F;
                                            float var336 = y4 + 22.0F;
                                            if (MouseHoverUtil.isHovered(x3, var336 - 6.0, width, 14.0, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                float var345 = MathHelper.clamp((float)((mouseX - x3) / width), 0.0F, 1.0F);
                                                float var352 = rangeSetting.getMinValue() + var345 * (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
                                                float var357 = Math.abs(var352 - rangeSetting.getLower());
                                                float var362 = Math.abs(var352 - rangeSetting.getUpper());
                                                this.rangeSetting = rangeSetting;
                                                this.id_7580 = var357 <= var362 ? 1 : 2;
                                                if (this.id_7580 == 1) {
                                                    rangeSetting.id_5504(Math.min(var352, rangeSetting.getUpper()));
                                                } else {
                                                    rangeSetting.id_7622(Math.max(var352, rangeSetting.getLower()));
                                                }

                                                return;
                                            }
                                        } else if (setting instanceof ModeSetting modeSetting) {
                                            Float map2 = (Float)this.map2.get(modeSetting);
                                            Float map5 = (Float)this.map5.get(modeSetting);
                                            Float map4 = (Float)this.map4.get(modeSetting);
                                            if (map2 != null
                                                && map5 != null
                                                && map4 != null
                                                && MouseHoverUtil.isHovered(map2.floatValue(), map5.floatValue(), map4.floatValue(), 16.0, mouseX, mouseY)
                                                && button == MouseButton.LEFT) {
                                                this.map3.put(modeSetting, !this.map3.getOrDefault(modeSetting, false));
                                                return;
                                            }
                                        } else if (setting instanceof MultiSelectSetting multiSelectSetting) {
                                            float x3 = x6 + 10.0F;
                                            float y5 = y4 + 18.0F;
                                            float height2 = 16.0F;
                                            float var344 = x6 + width8 - 10.0F;

                                            for (MultiSelectOption multiSelectOption : multiSelectSetting.getOptions()) {
                                                String text = this.formatSettingName(multiSelectOption.getName());
                                                float width = MsdfFonts.SEMIBOLD.withSize(7.5F).getWidth(text) + 14.0F;
                                                if (x3 + width > var344) {
                                                    x3 = x6 + 10.0F;
                                                    y5 += height2 + 4.0F;
                                                }

                                                if (MouseHoverUtil.isHovered(x3, y5, width, height2, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                    multiSelectOption.select();
                                                    return;
                                                }

                                                x3 += width + 5.0F;
                                            }
                                        } else if (setting instanceof TextSetting textSetting) {
                                            float width = 110.0F;
                                            float height2 = 16.0F;
                                            float x3 = x6 + width8 - width - 10.0F;
                                            float y5 = y4 + (height - height2) / 2.0F;
                                            if (MouseHoverUtil.isHovered(x3, y5, width, height2, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                this.textSetting = textSetting;
                                                return;
                                            }
                                        } else if (setting instanceof ButtonSetting buttonSetting) {
                                            float width = width8 - 20.0F;
                                            float height2 = 20.0F;
                                            float x3 = x6 + 10.0F;
                                            float y5 = y4 + 4.0F;
                                            if (MouseHoverUtil.isHovered(x3, y5, width, height2, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                if (buttonSetting.getAction() != null) {
                                                    buttonSetting.getAction().run();
                                                }

                                                return;
                                            }
                                        } else if (setting instanceof ColorSetting colorSetting) {
                                            if (this.colorSetting == colorSetting) {
                                                float var311 = y4 + 30.0F;
                                                float x3 = x6 + 18.0F;
                                                float y5 = var311 + 8.0F;
                                                float width = width8 - 36.0F;
                                                float height2 = 56.0F;
                                                float x5 = x3;
                                                float y7 = y5 + height2 + 5.0F;
                                                float width2 = width;
                                                float height3 = 8.0F;
                                                float y8 = y7 + height3 + 4.0F;
                                                float height4 = 8.0F;
                                                if (MouseHoverUtil.isHovered(x3, y5, width, height2, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                    this.id_6375 = 0;
                                                    this.id_7554[1] = MathHelper.clamp(((float)mouseX - x3) / width, 0.0F, 1.0F);
                                                    this.id_7554[2] = 1.0F - MathHelper.clamp(((float)mouseY - y5) / height2, 0.0F, 1.0F);
                                                    int var373 = Color.HSBtoRGB(this.id_7554[0], this.id_7554[1], this.id_7554[2]);
                                                    colorSetting.setColor(new ClientColor(var373 >> 16 & 0xFF, var373 >> 8 & 0xFF, var373 & 0xFF, colorSetting.getColor().getAlpha()));
                                                    return;
                                                }

                                                if (MouseHoverUtil.isHovered(x5, y7, width2, height3, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                    this.id_6375 = 1;
                                                    this.id_7554[0] = MathHelper.clamp(((float)mouseX - x5) / width2, 0.0F, 1.0F);
                                                    int var372 = Color.HSBtoRGB(this.id_7554[0], this.id_7554[1], this.id_7554[2]);
                                                    colorSetting.setColor(new ClientColor(var372 >> 16 & 0xFF, var372 >> 8 & 0xFF, var372 & 0xFF, colorSetting.getColor().getAlpha()));
                                                    return;
                                                }

                                                if (colorSetting.isAlphaAllowed() && MouseHoverUtil.isHovered(x5, y8, width2, height4, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                    this.id_6375 = 2;
                                                    float var371 = MathHelper.clamp(((float)mouseX - x5) / width2, 0.0F, 1.0F);
                                                    colorSetting.setColor(new ClientColor(colorSetting.getColor().getRed(), colorSetting.getColor().getGreen(), colorSetting.getColor().getBlue(), var371 * 255.0F));
                                                    return;
                                                }
                                            }

                                            if (MouseHoverUtil.isHovered(x6, y4, width8, 26.0, mouseX, mouseY) && button == MouseButton.LEFT) {
                                                if (this.colorSetting == colorSetting) {
                                                    this.colorSetting = null;
                                                } else {
                                                    this.colorSetting = colorSetting;
                                                    ClientColor color = colorSetting.getColor();
                                                    Color.RGBtoHSB((int)color.getRed(), (int)color.getGreen(), (int)color.getBlue(), this.id_7554);
                                                }

                                                return;
                                            }
                                        } else if (setting instanceof KeyBindSetting keyBindSetting && MouseHoverUtil.isHovered(x6, y4, width8, 26.0, mouseX, mouseY) && button == MouseButton.LEFT) {
                                            this.keyBindSetting = this.keyBindSetting == keyBindSetting ? null : keyBindSetting;
                                            return;
                                        }

                                        y4 += height + 4.0F;
                                    }
                                }
                            }
                        }
                    } else {
                        if (button != MouseButton.MIDDLE) {
                            float x3 = x4 + width7 + 12.0F;
                            float width = 120.0F;
                            float x2 = x3;
                            float y3 = y6 - 2.0F;
                            if (MouseHoverUtil.isHovered(x2, y3, width, 16.0, mouseX, mouseY) && button == MouseButton.LEFT) {
                                this.focusOnly(this.searchBar);
                                this.searchBar.setFocused(true);
                            }

                            this.searchBar.onMouseClicked(mouseX, mouseY, button);
                            this.configNameBar.onMouseClicked(mouseX, mouseY, button);
                            this.descriptionBar.onMouseClicked(mouseX, mouseY, button);
                            this.menuSearchBar.onMouseClicked(mouseX, mouseY, button);
                            this.pngImagePathBar.onMouseClicked(mouseX, mouseY, button);
                            this.usernameBar.onMouseClicked(mouseX, mouseY, button);
                        }

                        if (this.id_7120 && this.currentPage == MenuPage.CONFIGS && !this.id_7529) {
                            float x2 = this.Cls_098;
                            float y3 = this.Cls_707;
                            float width = 250.0F;
                            float height2 = 184.0F;
                            if (MouseHoverUtil.isHovered(x2 + 50.0F, y3 + 30.0F, width - 62.0F, 16.0, mouseX, mouseY)) {
                                this.focusOnly(this.configNameBar2);
                                this.configNameBar2.onMouseClicked(mouseX, mouseY, button);
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x2 + 50.0F, y3 + 50.0F, width - 62.0F, 16.0, mouseX, mouseY)) {
                                this.focusOnly(this.descriptionBar2);
                                this.descriptionBar2.onMouseClicked(mouseX, mouseY, button);
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x2 + 50.0F, y3 + 70.0F, width - 62.0F, 16.0, mouseX, mouseY)) {
                                this.focusOnly(this.menuSearchBar2);
                                this.menuSearchBar2.onMouseClicked(mouseX, mouseY, button);
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x2 + 50.0F, y3 + 90.0F, width - 62.0F, 16.0, mouseX, mouseY)) {
                                this.focusOnly(this.pngImagePathBar2);
                                this.pngImagePathBar2.onMouseClicked(mouseX, mouseY, button);
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x2, y3, width, 25.0, mouseX, mouseY) && !MouseHoverUtil.isHovered(x2 + width - 18.0F, y3 + 7.5, 10.0, 10.0, mouseX, mouseY)) {
                                this.id_0231 = true;
                                this.id_7531 = (float)mouseX - x2;
                                this.id_6458 = (float)mouseY - y3;
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x2 + width - 18.0F, y3 + 7.5, 10.0, 10.0, mouseX, mouseY)) {
                                this.id_7529 = true;
                                return;
                            }

                            float y4 = y3 + 112.0F;
                            float y5 = y3 + 132.0F;
                            float height = 16.0F;
                            float width2 = (width - 30.0F) / 2.0F;
                            if (this.configFile != null && MouseHoverUtil.isHovered(x2 + 10.0F, y4, width2, height, mouseX, mouseY)) {
                                String configNameBar2 = this.configNameBar2.getText().trim().replace("\"", "");
                                String descriptionBar2 = this.descriptionBar2.getText().trim();
                                String menuSearchBar2 = this.menuSearchBar2.getText().trim();
                                String pngImagePathBar2 = this.pngImagePathBar2.getText().trim().replace("\"", "");
                                List list = menuSearchBar2.isEmpty()
                                    ? Collections.emptyList()
                                    : Arrays.stream(menuSearchBar2.split(",")).map(String::trim).filter(ClickGuiScreen::lambdaOnMouseClicked26).collect(Collectors.toList());
                                if (!configNameBar2.isEmpty() && !configNameBar2.equalsIgnoreCase(this.configFile.getName())) {
                                    this.renameSelectedConfig();
                                }

                                if (this.configFile != null) {
                                    this.configFile.save();
                                    this.configFile.save(descriptionBar2, list, pngImagePathBar2);
                                    Moondlc.getInstance().getConfigManager().id_1393();
                                }

                                return;
                            }

                            if (MouseHoverUtil.isHovered(x2 + 20.0F + width2, y4, width2, height, mouseX, mouseY)) {
                                this.renameSelectedConfig();
                                return;
                            }

                            if (this.configFile != null && MouseHoverUtil.isHovered(x2 + 10.0F, y5, width2, height, mouseX, mouseY)) {
                                this.configFile.id_1242();
                                return;
                            }

                            if (this.configFile != null && MouseHoverUtil.isHovered(x2 + 20.0F + width2, y5, width2, height, mouseX, mouseY)) {
                                this.configFile.delete();
                                Moondlc.getInstance().getConfigManager().id_1393();
                                this.id_7529 = true;
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x2, y3, width, height2, mouseX, mouseY)) {
                                return;
                            }

                            this.id_7529 = true;
                        }

                        if (this.id_4438 && this.currentPage == MenuPage.CONFIGS && !this.id_7532) {
                            float x3 = this.id_7550;
                            float y4 = this.ClickGUIModule;
                            float width3 = 145.0F;
                            float height3 = 82.0F;
                            float width = width3 - 17.0F;
                            float height = 14.0F;
                            if (MouseHoverUtil.isHovered(x3 + 8.5, y4 + 19.5, width, height, mouseX, mouseY)) {
                                this.focusOnly(this.configNameBar);
                                this.configNameBar.onMouseClicked(mouseX, mouseY, button);
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x3 + 8.5, y4 + 36.5, width, height, mouseX, mouseY)) {
                                this.focusOnly(this.menuSearchBar);
                                this.menuSearchBar.onMouseClicked(mouseX, mouseY, button);
                                return;
                            }

                            float width2 = width;
                            float height2 = 14.0F;
                            float x2 = x3 + 8.5F;
                            float y3 = y4 + 54.5F;
                            if (MouseHoverUtil.isHovered(x2, y3, width2, height2, mouseX, mouseY)) {
                                String configNameBar = this.configNameBar.getText().trim();
                                String menuSearchBar = this.menuSearchBar.getText().trim();
                                List list = menuSearchBar.isEmpty()
                                    ? Collections.emptyList()
                                    : Arrays.stream(menuSearchBar.split(","))
                                        .map(String::trim)
                                        .filter(ClickGuiScreen::lambdaOnMouseClicked27)
                                        .limit(3L)
                                        .collect(Collectors.toList());
                                if (!configNameBar.isEmpty()) {
                                    Moondlc.getInstance().getConfigManager().computeConfigFile(configNameBar, "", list, "");
                                    this.configNameBar.reset();
                                    this.menuSearchBar.reset();
                                    Moondlc.getInstance().getNotificationManager().add(NotificationType.ENABLED, "Config created: " + configNameBar);
                                }

                                this.id_7532 = true;
                                return;
                            }

                            float var223 = 5.5F;
                            float var234 = x3 + width3 - 9.5F;
                            float var244 = y4 + 4.5F;
                            if (MouseHoverUtil.isHovered(var234 - 1.5, var244 - 1.5, var223 + 3.0, var223 + 3.0, mouseX, mouseY)) {
                                this.id_7532 = true;
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x3, y4, width3, 18.0, mouseX, mouseY)) {
                                this.id_7549 = true;
                                this.id_3483 = (float)mouseX - x3;
                                this.id_5360 = (float)mouseY - y4;
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x3, y4, width3, height3, mouseX, mouseY)) {
                                return;
                            }
                        }

                        if (this.id_7528 && this.currentPage == MenuPage.FRIENDS && !this.id_7533) {
                            float x3 = this.id_7524;
                            float y4 = this.id_1980;
                            float width2 = 130.0F;
                            float height2 = 36.0F;
                            float var161 = x3 + width2 - 13.0F;
                            float var172 = y4 + 3.5F;
                            float var183 = 9.0F;
                            if (MouseHoverUtil.isHovered(var161 - 3.0F, var172 - 3.0F, var183 + 6.0F, var183 + 6.0F, mouseX, mouseY)) {
                                this.id_7533 = true;
                                return;
                            }

                            float x2 = x3 + 4.0F;
                            float y3 = y4 + 4.0F;
                            float width = width2 - 21.0F;
                            float height = 13.5F;
                            if (MouseHoverUtil.isHovered(x2, y3, width, height, mouseX, mouseY)) {
                                this.focusOnly(this.usernameBar);
                                this.usernameBar.onMouseClicked(mouseX, mouseY, button);
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x3 + 4.0F, y4 + 18.0F, width2 - 8.0F, 16.0, mouseX, mouseY)) {
                                this.id_2925 = !this.id_2925;
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x3, y4, width2, height2, mouseX, mouseY)) {
                                if (button == MouseButton.LEFT) {
                                    this.id_7525 = true;
                                    this.id_7526 = (float)mouseX - x3;
                                    this.id_7527 = (float)mouseY - y4;
                                }

                                return;
                            }
                        }

                        if (this.currentPage == MenuPage.CONFIGS) {
                            List<ConfigFile> configFiles = Moondlc.getInstance().getConfigManager().getConfigs();
                            String searchBar = this.searchBar.getText().trim().toLowerCase();
                            if (!searchBar.isEmpty()) {
                                configFiles = configFiles.stream().filter(varC -> ClickGuiScreen.lambdaOnMouseClicked28(searchBar, varC)).collect(Collectors.toList());
                            }

                            float var184 = 8.0F;
                            float width5 = (width8 - var184 * 2.0F) / 3.0F;
                            float var205 = 0.0F;
                            float var215 = (float)(-this.scrollHandler.getScroll());
                            float var225 = y6 + 20.0F;
                            float var235 = 390.0F - (var225 - y) - 10.0F;
                            float height2 = 48.0F;
                            String name = Moondlc.getInstance().getConfigManager().getName();

                            for (ConfigFile configFile : new ArrayList<>(configFiles)) {
                                float x3 = x6 + var205 * (width5 + var184);
                                float y4 = var225 + var215;
                                if (y4 + height2 > var225 && y4 < var225 + var235) {
                                    boolean var48 = configFile.getName().equalsIgnoreCase(name);
                                    String text = var48 ? "Update" : "Load";
                                    float width = MsdfFonts.LUCIDE.withSize(6.0F).getWidth("\ue0bd");
                                    float width2 = MsdfFonts.SEMIBOLD.withSize(5.5F).getWidth(text);
                                    float width4 = width + width2 + 10.0F;
                                    float height = 12.0F;
                                    float x2 = x3 + width5 - width4 - 6.0F;
                                    float y3 = y4 + 30.0F;
                                    float width3 = MsdfFonts.LUCIDE.withSize(6.5F).getWidth("\ue058");
                                    float var57 = x2 - width3 - 6.0F;
                                    float var58 = y3 + 4.0F;
                                    if (MouseHoverUtil.isHovered(x2, y3, width4, height, mouseX, mouseY)) {
                                        if (button == MouseButton.LEFT) {
                                            if (var48) {
                                                configFile.save();
                                                Moondlc.getInstance().getNotificationManager().add(NotificationType.ENABLED, "Config updated: " + configFile.getName());
                                            } else {
                                                configFile.id_1242();
                                            }
                                        }

                                        return;
                                    }

                                    if (MouseHoverUtil.isHovered(var57 - 2.0F, var58 - 2.0F, width3 + 4.0F, 13.0, mouseX, mouseY)) {
                                        if (button == MouseButton.LEFT) {
                                            configFile.delete();
                                            Moondlc.getInstance().getNotificationManager().add(NotificationType.INFO, "Config deleted: " + configFile.getName());
                                        }

                                        return;
                                    }

                                    if (MouseHoverUtil.isHovered(x3, y4, width5, height2, mouseX, mouseY)) {
                                        if (button == MouseButton.LEFT) {
                                            configFile.id_1242();
                                        } else if (button == MouseButton.RIGHT) {
                                            this.openConfigActions(configFile, (float)mouseX, (float)mouseY);
                                        }

                                        return;
                                    }
                                }

                                if (++var205 >= 3.0F) {
                                    var205 = 0.0F;
                                    var215 += height2 + var184;
                                }
                            }
                        }

                        if (this.currentPage == MenuPage.FRIENDS) {
                            FriendManager friendManager = Moondlc.getInstance().getFriendManager();
                            List<String> unmodifiableList = friendManager.unmodifiableList();
                            String searchBar = this.searchBar.getText().trim().toLowerCase();
                            List<String> unmodifiableList2 = unmodifiableList;
                            if (!searchBar.isEmpty()) {
                                unmodifiableList2 = unmodifiableList.stream().filter(varS -> this.lambdaOnMouseClicked29(searchBar, unmodifiableList, varS)).collect(Collectors.toList());
                            }

                            float var206 = 8.0F;
                            float width2 = (width8 - var206) / 2.0F;
                            float var226 = 0.0F;
                            float var236 = (float)(-this.scrollHandler.getScroll());
                            float height = 36.0F;
                            float var255 = y6 + 20.0F;
                            boolean var263 = false;

                            for (int i = 0; i < unmodifiableList2.size(); i++) {
                                String unmodifiableList22 = (String)unmodifiableList2.get(i);
                                int var286 = unmodifiableList.indexOf(unmodifiableList22);
                                float x2 = x6 + var226 * (width2 + var206);
                                float y3 = var255 + var236;
                                if (MouseHoverUtil.isHovered(x2, y3, width2, height, mouseX, mouseY)) {
                                    var263 = true;
                                }

                                if (unmodifiableList22.equals(this.unmodifiableList22)) {
                                    float var300 = 25.0F;
                                    float x3 = x2 + var300 + 8.0F;
                                    float width = width2 - (x3 - x2) - 20.0F;
                                    if (MouseHoverUtil.isHovered(x3, y3 + 1.5, width, 14.0, mouseX, mouseY)) {
                                        this.focusOnly(this.friendAliasBar);
                                        this.friendAliasBar.onMouseClicked(mouseX, mouseY, button);
                                        return;
                                    }
                                }

                                float var301 = 9.5F;
                                float x3 = x2 + width2 - var301 - 6.5F - 2.0F;
                                float y4 = y3 + 5.5F - 2.0F;
                                if (MouseHoverUtil.isHovered(x3, y4, var301 + 4.0, var301 + 4.0, mouseX, mouseY)) {
                                    friendManager.toggleFriend(unmodifiableList22);
                                    map7.remove(unmodifiableList22);
                                    newKeySet2.remove(unmodifiableList22);
                                    this.saveFriendMeta();
                                    if (unmodifiableList22.equals(this.unmodifiableList22)) {
                                        this.unmodifiableList22 = null;
                                    }

                                    return;
                                }

                                float var328 = 25.0F;
                                float var338 = x2 + var328 + 8.0F;
                                String text = this.getFriendDisplayName(unmodifiableList22, var286);
                                float width = MsdfFonts.BOLD.withSize(8.5F).getWidth(text);
                                float var358 = var338 + width + 3.5F;
                                float var363 = y3 + 5.0F;
                                float var59 = 7.5F;
                                if (MouseHoverUtil.isHovered(var358 - 2.0, var363 - 2.0, var59 + 4.0, var59 + 4.0, mouseX, mouseY)) {
                                    this.unmodifiableList22 = unmodifiableList22;
                                    this.setFieldText(this.friendAliasBar, text);
                                    this.focusOnly(this.friendAliasBar);
                                    this.friendAliasBar.setFocused(true);
                                    return;
                                }

                                if (++var226 >= 2.0F) {
                                    var226 = 0.0F;
                                    var236 += height + var206;
                                }
                            }

                            if (this.unmodifiableList22 != null) {
                                String friendAliasBar = this.friendAliasBar.getText().trim();
                                if (!friendAliasBar.isEmpty()) {
                                    map7.put(this.unmodifiableList22, friendAliasBar);
                                } else {
                                    map7.remove(this.unmodifiableList22);
                                }

                                this.saveFriendMeta();
                                this.unmodifiableList22 = null;
                                this.friendAliasBar.setFocused(false);
                            }

                            if (!var263 && button == MouseButton.LEFT && !this.id_7528 && MouseHoverUtil.isHovered(x6, y6 + 20.0, width8, 350.0, mouseX, mouseY)) {
                                this.id_7528 = true;
                                this.id_7533 = false;
                                this.animation6.setValue(0.0F);
                                this.id_7524 = x6 + 130.0F;
                                this.id_1980 = y6 - 4.0F;
                                this.usernameBar.reset();
                                this.focusOnly(this.usernameBar);
                                return;
                            }
                        }

                        if (this.currentPage == MenuPage.MODULES) {
                            float var164 = 16.0F;
                            float animation24 = this.animation24.getValue();
                            float var186 = (width8 - 6.0F) / 2.0F;
                            float var197 = (width8 - var164) * 0.44F;
                            boolean var207 = this.moduleCard3 != null || animation24 > 0.001F;
                            float x2 = x6;
                            float y3 = y6 + 38.0F;
                            float width = var207 ? var186 + (var197 - var186) * animation24 : width8;
                            float height = 390.0F - (y3 - y) - 10.0F;
                            boolean var256 = var207;
                            if (MouseHoverUtil.isHovered(x2, y3, width, height, mouseX, mouseY)) {
                                boolean var265 = !this.searchBar.getText().trim().isEmpty();
                                List<ModuleCard> moduleCards;
                                if (var265) {
                                    moduleCards = new ArrayList<>();

                                    for (CategoryButton categoryButton : this.list2) {
                                        moduleCards.addAll(categoryButton.getList());
                                    }
                                } else {
                                    CategoryButton first = this.list2.stream().filter(this::lambdaOnMouseClicked30).findFirst().orElse(null);
                                    moduleCards = first != null ? first.getList() : Collections.emptyList();
                                }

                                if (!moduleCards.isEmpty()) {
                                    int var281 = var256 ? 1 : 2;
                                    float width2 = var256 ? width : (width - 6.0F) / 2.0F;
                                    float var294 = 0.0F;
                                    float var298 = (float)(-this.scrollHandler.getScroll());

                                    for (ModuleCard moduleCard : moduleCards) {
                                        if (!this.searchHides(moduleCard)) {
                                            float x3 = x2 + var294 * (width2 + 6.0F);
                                            float y4 = y3 + var298;
                                            float height2 = 34.0F;
                                            moduleCard.setBounds(x3, y4, width2, height2);
                                            if (y4 + height2 > y3 && y4 < y3 + height && MouseHoverUtil.isHovered(x3, y4, width2, height2, mouseX, mouseY)) {
                                                moduleCard.onMouseClicked(mouseX, mouseY, button);
                                                return;
                                            }

                                            if (++var294 >= var281) {
                                                var294 = 0.0F;
                                                var298 += 40.0F;
                                            }
                                        }
                                    }
                                }

                                return;
                            }
                        }

                        if (this.currentPage == MenuPage.THEMES && button == MouseButton.LEFT) {
                            ThemeSettings themeSettings = ThemeSettings.getInstance();
                            float x9 = x4 + width7 + 12.0F;
                            float width12 = 541.0F;
                            float y7 = y + 14.0F;
                            float var208 = y7 + 20.0F;
                            float var218 = 8.0F;
                            float var228 = Math.round((width12 - var218 * 2.0F) * 0.31F);
                            float var238 = Math.round((width12 - var218 * 2.0F) * 0.38F);
                            float var248 = width12 - var218 * 2.0F - var228 - var238;
                            float x92 = x9;
                            float var264 = x9 + var228 + var218;
                            float var272 = var264 + var238 + var218;
                            float var279 = var208;
                            float var287 = var208;
                            float var293 = var208;
                            float width9 = (var228 - 26.0F) / 2.0F;
                            float height = 36.0F;
                            float x2 = x92 + 10.0F;
                            float y3 = var279 + 33.0F;
                            float x3 = x2 + width9 + 6.0F;
                            if (MouseHoverUtil.isHovered(x2, y3, width9, height, mouseX, mouseY)) {
                                themeSettings.setDarkMode(false);
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x3, y3, width9, height, mouseX, mouseY)) {
                                themeSettings.setDarkMode(true);
                                return;
                            }

                            float var339 = 84.0F;
                            float x922 = x92;
                            float var354 = var279 + var339 + 8.0F;
                            float var359 = x922 + 10.0F;
                            float var364 = var354 + 34.0F;
                            float var367 = var364 + 4.0F;
                            float width = MsdfFonts.SEMIBOLD.withSize(7.0F).getFont().getWidth("Speed", 7.0F);
                            String text = (int)themeSettings.getSidebarSpeedMs() + "ms";
                            float width2 = MsdfFonts.REGULAR.withSize(6.5F).getFont().getWidth(text, 6.5F);
                            float var63 = var359 + width + 6.0F;
                            float var64 = x922 + var228 - 10.0F - width2 - 6.0F;
                            float var65 = Math.max(10.0F, var64 - var63);
                            if (MouseHoverUtil.isHovered(var63 - 4.0F, var367 - 6.0F, var65 + 8.0F, 15.0, mouseX, mouseY)) {
                                float var374 = (float)Math.max(0.0, Math.min(1.0, (mouseX - var63) / var65));
                                themeSettings.setSidebarSpeedMs(10.0F + var374 * 290.0F);
                                this.id_7584 = true;
                                return;
                            }

                            float var66 = var264 + 10.0F;
                            float var67 = var287 + 34.0F;
                            ClientColor[] colors = ThemeSettings.colors;
                            float var69 = (var238 - 20.0F - 12.0F * colors.length) / Math.max(1, colors.length - 1);

                            for (int i = 0; i < colors.length; i++) {
                                float var71 = var66 + i * (12.0F + var69);
                                if (MouseHoverUtil.isHovered(var71 - 2.0F, var67 - 2.0F, 16.0, 16.0, mouseX, mouseY)) {
                                    themeSettings.updatePrimaryAccentColor(colors[i]);
                                    return;
                                }
                            }

                            float x5 = var264 + 10.0F;
                            float var376 = var287 + 52.0F;
                            float width10 = (var238 - 26.0F) / 2.0F;
                            if (MouseHoverUtil.isHovered(x5, var376 + 8.0F, width10, 15.0, mouseX, mouseY)) {
                                boolean var378 = false;

                                for (ColorPickerPopup colorPickerPopup : this.list) {
                                    if ("Primary Accent".equals(colorPickerPopup.getText()) && colorPickerPopup.isForward2()) {
                                        colorPickerPopup.setForward2(false);
                                        var378 = true;
                                    }
                                }

                                if (!var378) {
                                    this.list.clear();
                                    ColorPickerPopup primaryAccentPopup = new ColorPickerPopup(x5, var376 + 28.0F, 2.0F, false, themeSettings.getPrimaryAccentColor(), "Primary Accent");
                                    this.list.add(primaryAccentPopup);
                                }

                                return;
                            }

                            if (MouseHoverUtil.isHovered(x5 + width10 + 6.0F, var376 + 8.0F, width10, 15.0, mouseX, mouseY)) {
                                boolean var377 = false;

                                for (ColorPickerPopup colorPickerPopup : this.list) {
                                    if ("Secondary Accent".equals(colorPickerPopup.getText()) && colorPickerPopup.isForward2()) {
                                        colorPickerPopup.setForward2(false);
                                        var377 = true;
                                    }
                                }

                                if (!var377) {
                                    this.list.clear();
                                    ColorPickerPopup secondaryAccentPopup = new ColorPickerPopup(x5 + width10 + 6.0F, var376 + 28.0F, 2.0F, false, themeSettings.getSecondaryAccentColor(), "Secondary Accent");
                                    this.list.add(secondaryAccentPopup);
                                }

                                return;
                            }

                            float x7 = var264 + var238 - 28.0F;
                            float y4 = var376 + 27.0F;
                            if (MouseHoverUtil.isHovered(x7, y4, 20.0, 11.0, mouseX, mouseY)) {
                                themeSettings.updateAnimatedGradient(!themeSettings.isAnimatedGradient());
                                return;
                            }

                            float y5 = var293 + 32.0F;
                            float height2 = 18.0F;
                            float width11 = (var248 - 23.0F) / 2.0F;
                            MenuAnimationType[] menuAnimationTypes = MenuAnimationType.values();

                            for (int i = 0; i < menuAnimationTypes.length; i++) {
                                float x8 = var272 + 10.0F + i * (width11 + 3.0F);
                                if (MouseHoverUtil.isHovered(x8, y5, width11, height2, mouseX, mouseY)) {
                                    themeSettings.updateMenuAnimationType(menuAnimationTypes[i]);
                                    return;
                                }
                            }

                            float var385 = var272 + 10.0F;
                            float var386 = var293 + 54.0F;
                            float var81 = var386 + 4.0F;
                            float width3 = MsdfFonts.SEMIBOLD.withSize(7.0F).getFont().getWidth("Speed", 7.0F);
                            String text2 = (int)themeSettings.getAnimationSpeedMs() + "ms";
                            float width4 = MsdfFonts.REGULAR.withSize(6.5F).getFont().getWidth(text2, 6.5F);
                            float var85 = var385 + width3 + 6.0F;
                            float var86 = var272 + var248 - 10.0F - width4 - 6.0F;
                            float var87 = Math.max(10.0F, var86 - var85);
                            if (MouseHoverUtil.isHovered(var85 - 4.0F, var81 - 6.0F, var87 + 8.0F, 15.0, mouseX, mouseY)) {
                                float var387 = (float)Math.max(0.0, Math.min(1.0, (mouseX - var85) / var87));
                                themeSettings.setAnimationSpeedMs(100.0F + var387 * 900.0F);
                                this.id_5672 = true;
                                return;
                            }

                            float var88 = var272;
                            float var89 = var293 + 72.0F + 8.0F;
                            float var90 = var88 + 10.0F;
                            float var91 = var89 + 34.0F;
                            float var92 = var91 + 4.0F;
                            float width5 = MsdfFonts.SEMIBOLD.withSize(7.0F).getFont().getWidth("Opacity", 7.0F);
                            String text3 = (int)themeSettings.getBackgroundOpacity() + "%";
                            float width6 = MsdfFonts.REGULAR.withSize(6.5F).getFont().getWidth(text3, 6.5F);
                            float var96 = var90 + width5 + 6.0F;
                            float var97 = var88 + var248 - 10.0F - width6 - 6.0F;
                            float var98 = Math.max(10.0F, var97 - var96);
                            if (MouseHoverUtil.isHovered(var96 - 4.0F, var92 - 6.0F, var98 + 8.0F, 15.0, mouseX, mouseY)) {
                                float var99 = (float)Math.max(0.0, Math.min(1.0, (mouseX - var96) / var98));
                                themeSettings.setBackgroundOpacity(var99 * 100.0F);
                                this.Cls_090 = true;
                                return;
                            }

                            if (MouseHoverUtil.isHovered(x9, y7, width12, 460.0, mouseX, mouseY)) {
                                return;
                            }
                        }

                        if (button == MouseButton.LEFT && MouseHoverUtil.isHovered(this.bounds, mouseX, mouseY)) {
                            this.id_7512 = true;
                            this.id_7510 = (float)(mouseX - this.bounds.getX());
                            this.id_7511 = (float)(mouseY - this.bounds.getY());
                        }

                        super.onMouseClicked(mouseX, mouseY, button);
                    }
                }
            }
        }
    }

    public MenuSearchBar getSearchField() {
        return this.searchBar;
    }

    private MenuSearchBar mkField(String text) {
        MenuSearchBar menuSearchBar = new MenuSearchBar(MsdfFonts.SEMIBOLD.withSize(7.0F));
        menuSearchBar.setText3(text);
        return menuSearchBar;
    }

    private void focusOnly(MenuSearchBar usernameBar) {
        this.searchBar.setFocused(this.searchBar == usernameBar);
        this.configNameBar.setFocused(this.configNameBar == usernameBar);
        this.descriptionBar.setFocused(this.descriptionBar == usernameBar);
        this.menuSearchBar.setFocused(this.menuSearchBar == usernameBar);
        this.pngImagePathBar.setFocused(this.pngImagePathBar == usernameBar);
        this.configNameBar2.setFocused(this.configNameBar2 == usernameBar);
        this.descriptionBar2.setFocused(this.descriptionBar2 == usernameBar);
        this.menuSearchBar2.setFocused(this.menuSearchBar2 == usernameBar);
        this.pngImagePathBar2.setFocused(this.pngImagePathBar2 == usernameBar);
        this.usernameBar.setFocused(this.usernameBar == usernameBar);
        this.friendAliasBar.setFocused(this.friendAliasBar == usernameBar);
        this.displayNameBar.setFocused(this.displayNameBar == usernameBar);
        this.pngPathBar.setFocused(this.pngPathBar == usernameBar);
        if (usernameBar != null) {
            usernameBar.setFocused(true);
        }
    }

    private boolean isTyping() {
        return mc.currentScreen != null && MenuSearchBar.instance != null && MenuSearchBar.instance.isFocused();
    }

    private void render404(UiDrawContext context, float var2, float var3, float var4, float var5, String text, float factor) {
        float var8 = var2 + var4 / 2.0F;
        float var9 = var3 + var5 / 2.0F;
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color2 = (darkMode ? color : color3).multiplyAlpha(factor);
        context.drawTexture(Moondlc.id("textures/iconpack/404.png"), var8 - 18.0F, var9 - 36.0F, 36.0F, 36.0F, color2);
        context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(9.5F), text, var8, var9 + 8.0F, color2);
        context.drawCenteredText(MsdfFonts.REGULAR.withSize(7.5F), "Check back in the next update \ud83d\ude0e", var8, var9 + 22.0F, color4.multiplyAlpha(factor));
    }

    public List getWindows() {
        return this.list3;
    }
}
