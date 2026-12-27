package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Comparator;
import java.util.Date;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Util;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.client.gui.screen.world.WorldIcon;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;
import us.movy.moondlc.Moondlc;

public class ModernClickGuiScreen extends Screen implements GuiClientHolder {
    public final GuiAnimation guiAnimation = new GuiAnimation(400L, us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_STRONG);
    public boolean Cls_077 = false;
    public Runnable action = null;
    private GuiCategory combat = GuiCategory.COMBAT;
    private final GuiAnimation guiAnimation2 = new GuiAnimation(200L, us.m0vy.moondlc.m0vyguard.GuiEasing.CUBIC_OUT);
    private float Cls_425 = 0.0F;
    private float id_10562 = 0.0F;
    private final EnumMap<GuiCategory, Float> map = new EnumMap<>(GuiCategory.class);
    private final EnumMap<GuiCategory, Float> map2 = new EnumMap<>(GuiCategory.class);
    private String id_10564 = "";
    private boolean id_10565 = false;
    private String id_1348 = "";
    private boolean id_10566 = false;
    private boolean id_10567 = false;
    private int i = 3;
    private boolean id_10569 = false;
    private String Cls_736 = "";
    private boolean id_10570 = false;
    private boolean booleanSetting = false;
    private final GuiAnimation guiAnimation3 = new GuiAnimation(300L, us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_SOFT);
    private String id_10121 = "";
    private boolean id_6934 = false;
    private float mx = 0.0F;
    private float my = 0.0F;
    private final Map<String, OtherClientPlayerEntity> otherClientPlayerEntityMap = new HashMap<>();
    private boolean booleanSetting2 = false;
    private boolean BlockHighlightModule = false;
    private boolean Cls_702 = false;
    private String id_7108 = "";
    private int rgb = new Color(19, 105, 4).getRGB();
    private int rgb2 = new Color(0, 255, 21).getRGB();
    private int id_10573 = 0;
    private int id_10574 = 1;
    private int colorPickerControl = -1;
    private final float[] values2 = new float[]{0.31F, 0.92F, 0.82F};
    private final GuiAnimation guiAnimation4 = new GuiAnimation(300L, us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_SOFT);
    private final GuiAnimation guiAnimation5 = new GuiAnimation(300L, us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_SOFT);
    private final GuiAnimation guiAnimation6 = new GuiAnimation(350L, us.m0vy.moondlc.m0vyguard.GuiEasing.CUBIC_OUT);
    private GuiTextFieldBase guiTextFieldBase = null;
    private String id_10576 = "";
    private boolean id_8695 = false;
    private float id_5310 = 0.0F;
    private float id_0566 = 0.0F;
    private final List<Block> blocks = new ArrayList<>();
    private final List list = new ArrayList();
    private final Map<GuiModuleAdapter, GuiAnimation> guiAnimationMap = new HashMap<>();
    private final Map<GuiModuleAdapter, Boolean> map3 = new HashMap<>();
    private final Map<GuiModuleAdapter, GuiAnimation> guiAnimationMap2 = new HashMap<>();
    private final Map<GuiComponent, GuiAnimation> guiAnimationMap3 = new HashMap<>();
    private final Map<Object, Integer> map4 = new HashMap<>();
    private GuiModuleAdapter visibleModules22 = null;
    private long id_6702 = 0L;
    private GuiComponent guiComponent = null;
    private float x2 = 0.0F;
    private boolean id_0125 = false;
    private GuiColorBase guiColorBase = null;
    private float[] values = new float[3];
    private float themeColorPickerX = 0.0F;
    private float themeColorPickerY = 0.0F;
    private float width3 = 0.0F;
    private int colorPickerControl2 = -1;
    private boolean id_0071 = false;
    private final GuiAnimation guiAnimation7 = new GuiAnimation(300L, us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_SOFT);
    private long lastTime = 0L;
    private GuiColor color = GuiColor.COLOR;
    private GuiBindBase guiBindBase = null;
    private GuiModuleAdapter visibleModules2 = null;
    private GuiTextComponent guiTextComponent = null;
    private static final Identifier MOON_TEXTURE = Identifier.of("moondlc", "textures/image/mainmenu/moon.png");
    private static final Identifier MOON_OUTLINE_PREVIEW_TEXTURE = Identifier.of("moondlc", "textures/image/mainmenu/moon_outline_preview.png");
    private static final Identifier UNKNOWN_SERVER_TEXTURE = Identifier.ofVanilla("textures/misc/unknown_server.png");
    private final LinkedHashMap map5 = new LinkedHashMap();
    private GuiModeBase guiModeBase = null;
    private int x = 0;
    private int id_6725 = 0;
    private int width2 = 0;

    public ModernClickGuiScreen() {
        super(Text.of("FigmaMenuScreen"));

        for (Block block : Registries.BLOCK) {
            if (block != Blocks.AIR && block.asItem() != null && !block.getName().getString().contains("Air")) {
                this.blocks.add(block);
            }
        }

        this.blocks.sort(Comparator.comparing(ModernClickGuiScreen::lambdaInit0));
        this.list.addAll(this.blocks);

        for (GuiCategory guiCategory : GuiCategory.values()) {
            this.map.put(guiCategory, 0.0F);
            this.map2.put(guiCategory, 0.0F);
        }
    }

    private static String lambdaInit0(Block block) {
        return block.getName().getString();
    }

    public boolean shouldPause() {
        return false;
    }

    public boolean keyPressed(int keyCode2, int var2, int var3) {
        if (Screen.hasControlDown() && keyCode2 == 70) {
            this.guiTextComponent = null;
            this.Cls_702 = false;
            if (this.guiTextFieldBase != null) {
                this.id_8695 = true;
                this.id_10565 = false;
                this.id_10566 = false;
            } else if (this.combat == GuiCategory.CONFIGS && this.BlockHighlightModule) {
                this.id_10565 = true;
                this.id_10566 = false;
                this.id_10570 = false;
            } else if (this.combat == GuiCategory.CONFIGS) {
                this.id_10566 = true;
                this.id_10565 = false;
                this.id_10570 = false;
            } else {
                this.id_10565 = true;
                this.id_10566 = false;
            }

            return true;
        } else {
            if (keyCode2 == 256 && this.visibleModules2 != null && this.guiBindBase == null) {
                this.visibleModules2.setKeyCode(-1);
                this.visibleModules2 = null;
                Sounds.play(Sounds.sound2);
                return true;
            }

            if (keyCode2 == 256 && this.guiBindBase != null) {
                this.guiBindBase.id_8524(-1);
                this.guiBindBase = null;
                Sounds.play(Sounds.sound2);
                return true;
            }

            if (keyCode2 == 256) {
                if (this.booleanSetting) {
                    this.booleanSetting = false;
                    this.id_6934 = false;
                    Sounds.play(Sounds.sound2);
                    return true;
                } else if (this.id_10573 != 0) {
                    this.id_10573 = 0;
                    this.colorPickerControl = -1;
                    return true;
                } else if (this.Cls_702) {
                    this.Cls_702 = false;
                    return true;
                } else if (this.combat == GuiCategory.CONFIGS && this.BlockHighlightModule) {
                    this.BlockHighlightModule = false;
                    this.Cls_425 = 0.0F;
                    this.id_10562 = 0.0F;
                    return true;
                } else if (this.id_10570) {
                    this.id_10570 = false;
                    return true;
                } else if (this.id_10566) {
                    this.id_10566 = false;
                    return true;
                } else if (this.guiTextComponent != null) {
                    this.guiTextComponent = null;
                    return true;
                } else if (this.id_10565) {
                    this.id_10565 = false;
                    return true;
                } else if (this.id_8695) {
                    this.id_8695 = false;
                    return true;
                } else {
                    this.close();
                    return true;
                }
            } else if (this.booleanSetting && this.id_6934) {
                if (keyCode2 == 259) {
                    if (!this.id_10121.isEmpty()) {
                        this.id_10121 = this.id_10121.substring(0, this.id_10121.length() - 1);
                        Sounds.play(1.2F);
                    }
                } else if (keyCode2 == 257 || keyCode2 == 335) {
                    if (!this.id_10121.trim().isEmpty()) {
                        Moondlc.getInstance().getFriendManager().addFriend(this.id_10121.trim());
                        this.id_10121 = "";
                    }

                    this.booleanSetting = false;
                    this.id_6934 = false;
                    Sounds.play(Sounds.sound);
                }

                return true;
            } else if (this.combat == GuiCategory.CONFIGS && this.BlockHighlightModule && this.Cls_702) {
                if (keyCode2 == 259) {
                    if (!this.id_7108.isEmpty()) {
                        this.id_7108 = this.id_7108.substring(0, this.id_7108.length() - 1);
                        Sounds.play(1.2F);
                    }
                } else if (keyCode2 == 257) {
                    this.createThemeFromDraft();
                }

                return true;
            } else if (this.id_10570) {
                if (keyCode2 == 259) {
                    if (!this.Cls_736.isEmpty()) {
                        this.Cls_736 = this.Cls_736.substring(0, this.Cls_736.length() - 1);
                        Sounds.play(1.2F);
                    }
                } else if (keyCode2 == 257) {
                    if (!this.Cls_736.trim().isEmpty()) {
                        ConfigManager.getInstance().save(this.Cls_736.trim());
                        this.id_10569 = false;
                        this.Cls_736 = "";
                        Sounds.play(Sounds.sound2);
                    }

                    this.id_10570 = false;
                }

                return true;
            } else if (this.id_10566) {
                if (keyCode2 == 259) {
                    if (!this.id_1348.isEmpty()) {
                        this.id_1348 = this.id_1348.substring(0, this.id_1348.length() - 1);
                        Sounds.play(1.2F);
                    }
                } else if (keyCode2 == 257) {
                    this.id_10566 = false;
                }

                return true;
            } else if (this.visibleModules2 != null && this.guiBindBase == null) {
                int keyCode = keyCode2;
                if (keyCode2 == 256 || keyCode2 == 261) {
                    keyCode = -1;
                }

                this.visibleModules2.setKeyCode(keyCode);
                this.visibleModules2 = null;
                Sounds.play(Sounds.sound2);
                return true;
            } else if (this.guiBindBase == null) {
                if (this.guiTextComponent != null) {
                    if (keyCode2 == 259) {
                        String text = this.guiTextComponent.getSettingText();
                        this.guiTextComponent.id_4409();
                        if (!text.equals(this.guiTextComponent.getSettingText())) {
                            Sounds.play(1.2F);
                        }
                    } else if (keyCode2 == 257) {
                        this.guiTextComponent = null;
                    }

                    return true;
                } else if (this.id_10565) {
                    if (keyCode2 == 259) {
                        if (!this.id_10564.isEmpty()) {
                            this.id_10564 = this.id_10564.substring(0, this.id_10564.length() - 1);
                            Sounds.play(1.2F);
                        }
                    } else if (keyCode2 == 257) {
                        this.id_10565 = false;
                    }

                    return true;
                } else if (this.guiTextFieldBase != null && this.id_8695) {
                    if (keyCode2 == 259) {
                        if (!this.id_10576.isEmpty()) {
                            this.id_10576 = this.id_10576.substring(0, this.id_10576.length() - 1);
                            this.filterBlocks();
                            Sounds.play(1.2F);
                        }
                    } else if (keyCode2 == 257) {
                        this.id_8695 = false;
                    }

                    return true;
                } else {
                    return super.keyPressed(keyCode2, var2, var3);
                }
            } else {
                int keyCode = keyCode2;
                if (keyCode2 == 256 || keyCode2 == 261) {
                    keyCode = -1;
                }

                this.guiBindBase.id_8524(keyCode);
                this.guiBindBase = null;
                Sounds.play(Sounds.sound2);
                return true;
            }
        }
    }

    public void render(DrawContext context, int mx, int my, float var4) {
        if (!this.Cls_077 || !(this.guiAnimation.getCategoryIndex() <= 0.01F)) {
            this.action = () -> this.lambdaRender5(context, mx, my, var4);
            this.renderContent(context, mx, my, var4);
        }
    }

    public void close() {
        this.startClosing();
        super.close();
    }

    protected void init() {
        this.Cls_077 = false;
        this.guiAnimation.setGuiEasing(us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_STRONG);
        this.guiAnimation.setValue(0.0F);
        this.guiAnimation.setCategoryIndex2(0.0F);
        this.guiAnimation.animate(true);
        this.guiAnimation2.setValue(this.getCategoryIndex(this.combat));
        this.guiAnimation2.setCategoryIndex2(this.getCategoryIndex(this.combat));
        this.guiAnimation2.animate(true);
        this.guiModeBase = null;
        this.guiTextComponent = null;
        this.id_10565 = false;
        this.id_8695 = false;
        this.id_1348 = "";
        this.id_10566 = false;
        this.id_10567 = false;
        this.id_10569 = false;
        this.Cls_736 = "";
        this.id_10570 = false;
        this.booleanSetting2 = false;
        this.Cls_702 = false;
        this.id_10573 = 0;
        this.colorPickerControl = -1;
        this.guiAnimation4.reset();
        this.guiAnimation5.reset();
        this.id_0071 = false;
        this.guiColorBase = null;
        this.colorPickerControl2 = -1;
        this.guiAnimation7.reset();
    }

    public boolean mouseClicked(double mx2, double my2, int keyCode) {
        if (keyCode >= 0 && keyCode <= 4) {
            if (this.visibleModules2 != null && this.guiBindBase == null) {
                this.visibleModules2.setKeyCode(keyCode);
                this.visibleModules2 = null;
                Sounds.play(Sounds.sound2);
                return true;
            }

            if (this.guiBindBase != null) {
                this.guiBindBase.id_8524(keyCode);
                this.guiBindBase = null;
                Sounds.play(Sounds.sound2);
                return true;
            }
        }

        int width = this.width;
        int height = this.height;
        float var8 = width * 0.9F / 760.0F;
        float var9 = height * 0.9F / 452.0F;
        float var10 = Math.min(0.85F, Math.min(var8, var9));
        float x7 = var10 * this.getClickGuiAnimationScale();
        float width22 = 760.0F * x7;
        float var13 = 452.0F * x7;
        float var14 = 135.0F * x7;
        float var15 = 56.0F * x7;
        float x32 = width / 2.0F - width22 / 2.0F;
        float y42 = height / 2.0F - var13 / 2.0F;
        int mx = (int)mx2;
        int my = (int)my2;
        if (this.booleanSetting) {
            float w = 110.0F * x7;
            float h = 57.0F * x7;
            float x = this.mx;
            float y3 = this.my;
            if (x + w > width - 10.0F * x7) {
                x = width - w - 10.0F * x7;
            }

            if (y3 + h > height - 10.0F * x7) {
                y3 = height - h - 10.0F * x7;
            }

            float y = y3 + 10.0F * x7;
            if (GuiHoverUtil.isHovered(mx, my, x + 8.0F * x7, y, 94.0F * x7, 19.0F * x7)) {
                this.id_6934 = true;
                Sounds.play(Sounds.sound2);
                return true;
            }

            float y2 = y3 + 35.0F * x7;
            if (GuiHoverUtil.isHovered(mx, my, x + 8.0F * x7, y2, 94.0F * x7, 13.0F * x7)) {
                if (!this.id_10121.trim().isEmpty()) {
                    Moondlc.getInstance().getFriendManager().addFriend(this.id_10121.trim());
                    this.id_10121 = "";
                }

                this.booleanSetting = false;
                this.id_6934 = false;
                Sounds.play(Sounds.sound);
                return true;
            } else {
                if (!GuiHoverUtil.isHovered(mx, my, x, y3, w, h)) {
                    this.booleanSetting = false;
                    this.id_6934 = false;
                    Sounds.play(Sounds.sound2);
                }

                return true;
            }
        } else {
            if (this.combat == GuiCategory.FRIENDS) {
                float x2 = x32 + var14 + 16.0F * x7;
                float y2 = y42 + var15 + 12.0F * x7;
                float w2 = width22 - var14 - 32.0F * x7;
                float h2 = var13 - var15 - 24.0F * x7;
                List unmodifiableList = Moondlc.getInstance().getFriendManager().unmodifiableList();
                if (!unmodifiableList.isEmpty()) {
                    float y22 = y2;
                    float h22 = h2;
                    float w = (w2 - 12.0F * x7) / 2.0F;
                    float h = 32.0F * x7;
                    float var29 = 12.0F * x7;
                    float var30 = 8.0F * x7;
                    float var31 = y22 + this.Cls_425;

                    for (int i = 0; i < unmodifiableList.size(); i++) {
                        String unmodifiableList2 = (String)unmodifiableList.get(i);
                        int var34 = i % 2;
                        int var35 = i / 2;
                        float x = x2 + var34 * (w + var29);
                        float y = var31 + var35 * (h + var30);
                        if (!(y + h < y22) && !(y > y22 + h22) && GuiHoverUtil.isHovered(mx, my, x, y, w, h) && keyCode == 1) {
                            Moondlc.getInstance().getFriendManager().toggleFriend(unmodifiableList2);
                            Sounds.play(Sounds.sound2);
                            return true;
                        }
                    }
                }

                if (keyCode == 0 && GuiHoverUtil.isHovered(mx, my, x2, y2, w2, h2)) {
                    this.mx = mx;
                    this.my = my;
                    this.booleanSetting = true;
                    this.id_6934 = true;
                    Sounds.play(Sounds.sound2);
                    return true;
                }
            }

            float x = x32 + width22 - 130.0F * x7;
            float y = y42 + 18.0F * x7;
            if (GuiHoverUtil.isHovered(mx, my, x, y, 130.0F * x7, 24.0F * x7)) {
                this.id_10565 = true;
                this.guiTextFieldBase = null;
                this.id_8695 = false;
                this.guiTextComponent = null;
                return true;
            }

            this.id_10565 = false;
            float y2 = y42 + var15 + 32.0F * x7;
            GuiCategory[] guiCategories = new GuiCategory[]{GuiCategory.COMBAT, GuiCategory.MOVEMENT, GuiCategory.PLAYER, GuiCategory.RENDER, GuiCategory.MISC};

            for (GuiCategory combat : guiCategories) {
                if (GuiHoverUtil.isHovered(mx, my, x32 + 8.0F * x7, y2, var14 - 16.0F * x7, 26.0F * x7)) {
                    this.BlockHighlightModule = false;
                    this.booleanSetting2 = false;
                    this.id_10573 = 0;
                    this.colorPickerControl = -1;
                    this.Cls_702 = false;
                    this.selectCategory(combat);
                    this.guiTextFieldBase = null;
                    this.id_8695 = false;
                    this.guiTextComponent = null;
                    this.closeModuleColorPicker();
                    Sounds.play(Sounds.sound2);
                    return true;
                }

                y2 += 32.0F * x7;
            }

            y2 = y42 + var13 - 136.0F * x7;
            GuiCategory[] guiCategories2 = new GuiCategory[]{GuiCategory.FRIENDS, GuiCategory.CONFIGS};

            for (GuiCategory combat : guiCategories2) {
                if (GuiHoverUtil.isHovered(mx, my, x32 + 8.0F * x7, y2, var14 - 16.0F * x7, 26.0F * x7)) {
                    this.BlockHighlightModule = false;
                    this.booleanSetting2 = false;
                    this.id_10573 = 0;
                    this.colorPickerControl = -1;
                    this.Cls_702 = false;
                    this.selectCategory(combat);
                    this.guiTextFieldBase = null;
                    this.id_8695 = false;
                    this.guiTextComponent = null;
                    this.closeModuleColorPicker();
                    Sounds.play(Sounds.sound2);
                    return true;
                }

                y2 += 32.0F * x7;
            }

            if (this.guiModeBase != null) {
                GuiModeBase guiModeBase = this.guiModeBase;
                int x2 = this.x;
                int y3 = this.id_6725;
                int w = this.width2;
                float categoryIndex = guiModeBase.getGuiAnimation2().getCategoryIndex();
                int guiModeOptionCount = Math.min(14, guiModeBase.getGuiModeOptions().size());
                int max = Math.max(0, guiModeBase.getGuiModeOptions().size() - guiModeOptionCount);
                int var101 = MathHelper.clamp(this.map4.getOrDefault(guiModeBase, 0), 0, max);
                float var107 = (guiModeOptionCount * 16 + 8) * x7;
                float h = var107 * categoryIndex;
                if (GuiHoverUtil.isHovered(mx, my, x2, y3, w, h)) {
                    for (int i = 0; i < guiModeOptionCount; i++) {
                        float y4 = y3 + (4.0F + i * 16.0F) * x7;
                        if (GuiHoverUtil.isHovered(mx, my, x2, y4, w, 16.0F * x7)) {
                            guiModeBase.select(((GuiModeOption)guiModeBase.getGuiModeOptions().get(var101 + i)).getName());
                            guiModeBase.setExpanded(false);
                            Sounds.play(Sounds.sound2);
                            return true;
                        }
                    }
                } else {
                    guiModeBase.setExpanded(false);
                }
            }

            if (this.combat == GuiCategory.CONFIGS) {
                float x3 = x32 + var14 + 16.0F * x7;
                float y3 = y42 + var15 + 12.0F * x7;
                float var87 = width22 - var14 - 32.0F * x7;
                float x6 = x3 + var87 - 150.0F * x7;
                float w = 68.0F * x7;
                float x2 = x3 + (var87 - w) / 2.0F;
                if (!this.BlockHighlightModule && GuiHoverUtil.isHovered(mx, my, x2, y3, w, 34.0F * x7)) {
                    this.BlockHighlightModule = true;
                    this.booleanSetting2 = false;
                    this.id_10573 = 0;
                    this.id_10566 = false;
                    this.id_10570 = false;
                    this.Cls_425 = 0.0F;
                    this.id_10562 = 0.0F;
                    Sounds.play(Sounds.sound2);
                    return true;
                }

                if (this.BlockHighlightModule) {
                    return this.handleThemesTabClick(mx2, my2, keyCode, x32, y42, width22, var13, var14, var15, x7);
                }

                float w2 = x2 - x3 - 8.0F * x7;
                if (GuiHoverUtil.isHovered(mx, my, x3, y3, w2, 34.0F * x7)) {
                    this.id_10566 = true;
                    this.id_10570 = false;
                    return true;
                }

                this.id_10566 = false;

                for (int i = 0; i < 4; i++) {
                    float x4 = x6 + i * 40.0F * x7;
                    if (GuiHoverUtil.isHovered(mx, my, x4, y3, 34.0F * x7, 34.0F * x7)) {
                        Sounds.play(Sounds.sound2);
                        if (i == 0) {
                            this.id_10569 = !this.id_10569;
                            this.id_10567 = false;
                            this.Cls_736 = "";
                        } else if (i == 1) {
                            Util.getOperatingSystem().open(new File(ClientPaths.ALTS_PATH));
                        } else if (i != 2 && i == 3) {
                            this.id_10567 = !this.id_10567;
                            this.id_10569 = false;
                        }

                        return true;
                    }
                }

                if (this.id_10567) {
                    float w3 = 108.0F * x7;
                    float h = 80.0F * x7;
                    float x4 = x6 + 120.0F * x7 - w3 + 34.0F * x7;
                    float y4 = y3 + 38.0F * x7;
                    if (GuiHoverUtil.isHovered(mx, my, x4, y4, w3, h)) {
                        for (int i = 0; i < 4; i++) {
                            if (GuiHoverUtil.isHovered(mx, my, x4, y4 + (6.0F + i * 17.0F) * x7, w3, 14.0F * x7)) {
                                this.i = i;
                                this.id_10567 = false;
                                Sounds.play(Sounds.sound2);
                                return true;
                            }
                        }

                        return true;
                    }

                    this.id_10567 = false;
                }

                if (this.id_10569) {
                    float w3 = 110.0F * x7;
                    float h = 57.0F * x7;
                    float x4 = x6;
                    float y4 = y3 + 38.0F * x7;
                    if (GuiHoverUtil.isHovered(mx, my, x4, y4, w3, h)) {
                        float y5 = y4 + 10.0F * x7;
                        if (GuiHoverUtil.isHovered(mx, my, x4 + 8.0F * x7, y5, 94.0F * x7, 19.0F * x7)) {
                            this.id_10570 = true;
                            return true;
                        }

                        this.id_10570 = false;
                        float y6 = y4 + 35.0F * x7;
                        if (GuiHoverUtil.isHovered(mx, my, x4 + 8.0F * x7, y6, 94.0F * x7, 13.0F * x7)) {
                            if (!this.Cls_736.trim().isEmpty()) {
                                ConfigManager.getInstance().save(this.Cls_736.trim());
                                this.id_10569 = false;
                                this.Cls_736 = "";
                                Sounds.play(Sounds.sound2);
                            }

                            return true;
                        }

                        return true;
                    }

                    this.id_10569 = false;
                    this.id_10570 = false;
                }

                ArrayList<String> strings = new ArrayList<>(ConfigManager.getInstance().getStrings());
                if (!this.id_1348.isEmpty()) {
                    strings.removeIf(this::lambdaMouseClicked11);
                }

                strings.sort(this::lambdaMouseClicked12);
                float var112 = y3 + 46.0F * x7;
                byte var118 = 13;
                boolean var124 = width22 >= 600.0F * x7;
                float w3 = var124 ? (var87 - var118 * x7) / 2.0F : var87;
                float h = 64.0F * x7;
                float var136 = var112 + this.Cls_425;
                float var138 = var112 + this.Cls_425;

                for (int i = 0; i < strings.size(); i++) {
                    String name = (String)strings.get(i);
                    boolean var145 = !var124 || var136 <= var138;
                    float x4 = var145 ? x3 : x3 + w3 + var118 * x7;
                    float y4 = var145 ? var136 : var138;
                    if (GuiHoverUtil.isHovered(mx, my, x4, y4, w3, h)) {
                        for (int j = 0; j < 3; j++) {
                            float x5 = x4 + 64.0F * x7 + j * 24.0F * x7;
                            float y5 = y4 + 42.0F * x7;
                            float w4 = 18.0F * x7;
                            float h2 = 14.0F * x7;
                            if (GuiHoverUtil.isHovered(mx, my, x5, y5, w4, h2)) {
                                Sounds.play(Sounds.sound2);
                                if (j == 0) {
                                    ConfigManager.getInstance().load(name);
                                } else if (j == 1) {
                                    ConfigManager.getInstance().save(name);
                                } else if (j == 2 && !"default".equalsIgnoreCase(name)) {
                                    ConfigManager.getInstance().delete(name);
                                }

                                return true;
                            }
                        }

                        return true;
                    }

                    if (var145) {
                        var136 += h + var118 * x7;
                    } else {
                        var138 += h + var118 * x7;
                    }
                }

                return true;
            } else {
                float var75 = x32 + var14 + 16.0F * x7;
                float var81 = y42 + var15 + 12.0F * x7;
                float var86 = width22 - var14 - 32.0F * x7;
                List visibleModules = this.getVisibleModules();
                byte var93 = 12;
                boolean var96 = width22 >= 600.0F * x7;
                float w = var96 ? (var86 - var93 * x7) / 2.0F : var86;
                float var102 = var81 + this.Cls_425;
                float var108 = var81 + this.Cls_425;

                for (int i = 0; i < visibleModules.size(); i++) {
                    GuiModuleAdapter visibleModules2 = (GuiModuleAdapter)visibleModules.get(i);
                    boolean var126 = !var96 || var102 <= var108;
                    float x2 = var126 ? var75 : var75 + w + var93 * x7;
                    float y3 = var126 ? var102 : var108;
                    GuiAnimation guiAnimationMap = (GuiAnimation)this.guiAnimationMap.get(visibleModules2);
                    float var40 = guiAnimationMap != null ? guiAnimationMap.getCategoryIndex() : 0.0F;
                    float var41 = 0.0F;
                    if (var40 > 0.01F) {
                        for (GuiComponent guiComponent : visibleModules2.getSettings()) {
                            if (guiComponent.isSupplier()) {
                                var41 += (this.getSettingHeight(guiComponent, w / x7) + 12.0F) * x7;
                            }
                        }

                        if (var41 > 0.0F) {
                            var41 += 8.0F * x7;
                        }
                    }

                    float h2 = 50.0F * x7;
                    float h = h2 + var41 * var40;
                    if (GuiHoverUtil.isHovered(mx, my, x2, y3, w, h)) {
                        if (GuiHoverUtil.isHovered(mx, my, x2, y3, w, h2)) {
                            if (keyCode == 0) {
                                String text = visibleModules2.getKeyCode() == -1 ? "NONE" : GLFW.glfwGetKeyName(visibleModules2.getKeyCode(), 0);
                                if (text == null) {
                                    text = "NONE";
                                }

                                float width2 = GuiFonts.GUI_FONTS.getWidth(text, 11.0F * x7);
                                float w2 = Math.max(32.0F * x7, width2 + 10.0F * x7);
                                float x3 = x2 + w - 14.0F * x7 - 24.0F * x7 - 8.0F * x7 - w2;
                                float y4 = y3 + 16.0F * x7;
                                if (GuiHoverUtil.isHovered(mx, my, x3, y4, w2, 18.0F * x7)) {
                                    this.visibleModules2 = visibleModules2;
                                    this.guiBindBase = null;
                                    this.guiTextComponent = null;
                                    return true;
                                }

                                float x4 = x2 + w - 36.0F * x7;
                                float y5 = y3 + 17.0F * x7;
                                float w3 = 24.0F * x7;
                                float h3 = 15.0F * x7;
                                if (GuiHoverUtil.isHovered(mx, my, x4, y5, w3, h3)) {
                                    visibleModules2.setToggled(!visibleModules2.isEnabled());
                                    Sounds.play(Sounds.sound3);
                                    return true;
                                }

                                visibleModules2.setToggled(!visibleModules2.isEnabled());
                                Sounds.play(Sounds.sound3);
                                return true;
                            }

                            if (keyCode == 1) {
                                if (!this.hasVisibleSettings(visibleModules2)) {
                                    this.visibleModules22 = visibleModules2;
                                    this.id_6702 = System.currentTimeMillis() + 1250L;
                                    Sounds.play(Sounds.sound4);
                                    return true;
                                }

                                boolean var149 = this.map3.getOrDefault(visibleModules2, false);
                                this.map3.put(visibleModules2, !var149);
                                if (var149 && this.guiColorBase != null && visibleModules2.getSettings().contains(this.guiColorBase)) {
                                    this.closeModuleColorPicker();
                                }

                                Sounds.play(Sounds.sound, 0.8F, 1.3F);
                                return true;
                            }
                        }

                        if (var40 > 0.9F && keyCode == 0) {
                            float y4 = y3 + h2 + 4.0F * x7;

                            for (GuiComponent guiComponent : visibleModules2.getSettings()) {
                                if (guiComponent.isSupplier()) {
                                    float h3 = this.getSettingHeight(guiComponent, w / x7) * x7;
                                    if (GuiHoverUtil.isHovered(mx, my, x2 + 14.0F * x7, y4, w - 28.0F * x7, h3)) {
                                        this.guiTextComponent = null;
                                        if (guiComponent instanceof GuiToggleBase guiToggleBase) {
                                            guiToggleBase.setValue(!guiToggleBase.isBooleanSetting());
                                            Sounds.play(Sounds.sound3);
                                            return true;
                                        }

                                        if (guiComponent instanceof GuiSliderBase) {
                                            float x3 = x2 + w - 14.0F * x7 - 120.0F * x7;
                                            if (GuiHoverUtil.isHovered(mx, my, x3, y4 + 2.0F * x7, 84.0F * x7, 16.0F * x7)) {
                                                this.guiComponent = guiComponent;
                                                this.x2 = x2;
                                                this.closeModuleColorPicker();
                                                this.updateNumberSettingFromMouse((GuiSliderBase)guiComponent, mx, x3, 84.0F * x7);
                                                return true;
                                            }
                                        } else if (guiComponent instanceof GuiRangeComponent guiRangeComponent) {
                                            float var177 = 120.0F * x7;
                                            float x3 = x2 + w - 14.0F * x7 - var177;
                                            float w2 = 66.0F * x7;
                                            if (GuiHoverUtil.isHovered(mx, my, x3, y4 + 2.0F * x7, w2, 16.0F * x7)) {
                                                this.guiComponent = guiComponent;
                                                this.x2 = x2;
                                                float var192 = (guiRangeComponent.getLowerValue() - guiRangeComponent.getMinValue()) / (guiRangeComponent.getMaxValue() - guiRangeComponent.getMinValue());
                                                float var194 = (guiRangeComponent.getUpperValue() - guiRangeComponent.getMinValue()) / (guiRangeComponent.getMaxValue() - guiRangeComponent.getMinValue());
                                                double var54 = mx - x3;
                                                double var56 = Math.abs(var54 - w2 * var192);
                                                double var58 = Math.abs(var54 - w2 * var194);
                                                this.id_0125 = var56 < var58;
                                                this.closeModuleColorPicker();
                                                this.updateRangeSettingFromMouse(guiRangeComponent, mx, x3, w2);
                                                return true;
                                            }
                                        } else if (guiComponent instanceof GuiModeBase guiModeBase) {
                                            float w2 = 110.0F * x7;
                                            float x3 = x2 + w - 14.0F * x7 - w2;
                                            if (GuiHoverUtil.isHovered(mx, my, x3, y4 + 2.0F * x7, w2, 16.0F * x7)) {
                                                guiModeBase.setExpanded(!guiModeBase.isExpanded());
                                                Sounds.play(Sounds.sound2);
                                                return true;
                                            }
                                        } else if (guiComponent instanceof GuiMultiSelectBase guiMultiSelectBase) {
                                            float x3 = x2 + 14.0F * x7;
                                            float y5 = y4 + 20.0F * x7;

                                            for (GuiMultiSelectOptionBase guiMultiSelectOptionBase : guiMultiSelectBase.getGuiMultiSelectOptionBases()) {
                                                float w2 = GuiFonts.GUI_FONTS2.getWidth(guiMultiSelectOptionBase.getName(), 10.0F * x7) + 12.0F * x7;
                                                if (x3 > x2 + 14.0F * x7 && x3 + w2 > x2 + w - 14.0F * x7) {
                                                    x3 = x2 + 14.0F * x7;
                                                    y5 += 20.0F * x7;
                                                }

                                                if (GuiHoverUtil.isHovered(mx, my, x3, y5, w2, 16.0F * x7)) {
                                                    guiMultiSelectOptionBase.setMultiSelectOption2(!guiMultiSelectOptionBase.isMultiSelectOption());
                                                    Sounds.play(Sounds.sound3);
                                                    return true;
                                                }

                                                x3 += w2 + 6.0F * x7;
                                            }
                                        } else if (guiComponent instanceof GuiColorBase guiColorBase) {
                                            float w2 = 110.0F * x7;
                                            float x3 = x2 + w - 14.0F * x7 - w2;
                                            float moduleColorPickerProgress = this.getModuleColorPickerProgress(guiColorBase);
                                            if (moduleColorPickerProgress > 0.85F) {
                                                this.positionEmbeddedModuleColorPicker(x2, w, y4, x7);
                                                if (this.handleModuleColorPickerClick(mx2, my2, keyCode, x7)) {
                                                    return true;
                                                }
                                            }

                                            if (GuiHoverUtil.isHovered(mx, my, x3, y4 + 1.0F * x7, w2, 22.0F * x7)) {
                                                this.openModuleColorPicker(guiColorBase);
                                                return true;
                                            }
                                        } else if (guiComponent instanceof GuiTextFieldBase guiTextFieldBase) {
                                            float w2 = 110.0F * x7;
                                            float x3 = x2 + w - 14.0F * x7 - w2;
                                            if (GuiHoverUtil.isHovered(mx, my, x3, y4 + 2.0F * x7, w2, 16.0F * x7)) {
                                                this.guiTextFieldBase = guiTextFieldBase;
                                                this.id_8695 = true;
                                                return true;
                                            }
                                        } else if (!(guiComponent instanceof GuiBindBase guiBindBase)) {
                                            if (guiComponent instanceof GuiTextComponent guiTextComponent) {
                                                float w2 = 120.0F * x7;
                                                float x3 = x2 + w - 14.0F * x7 - w2;
                                                if (GuiHoverUtil.isHovered(mx, my, x3, y4 + 2.0F * x7, w2, 18.0F * x7)) {
                                                    this.guiTextComponent = guiTextComponent;
                                                    return true;
                                                }
                                            }
                                        } else {
                                            String text = guiBindBase.getKeyName();
                                            if (text == null || text.isEmpty() || text.equalsIgnoreCase("none")) {
                                                text = "NONE";
                                            }

                                            text = text.toUpperCase();
                                            float width2 = GuiFonts.GUI_FONTS.getWidth(text, 12.0F * x7);
                                            float w2 = Math.max(36.0F * x7, width2 + 12.0F * x7);
                                            float x3 = x2 + w - 14.0F * x7 - w2;
                                            if (GuiHoverUtil.isHovered(mx, my, x3, y4 + 2.0F * x7, w2, 18.0F * x7)) {
                                                this.guiBindBase = guiBindBase;
                                                this.visibleModules2 = null;
                                                return true;
                                            }
                                        }
                                    }

                                    y4 += h3 + 12.0F * x7;
                                }
                            }
                        }
                    }

                    if (var126) {
                        var102 += h + var93 * x7;
                    } else {
                        var108 += h + var93 * x7;
                    }
                }

                if (this.guiTextFieldBase != null && this.guiAnimation6.getCategoryIndex() > 0.9F) {
                    float w2 = 236.0F * x7;
                    float h = 312.0F * x7;
                    float x2 = x32 - w2 - 10.0F * x7;
                    float y3 = y42 + var15 + 10.0F * x7;
                    if (GuiHoverUtil.isHovered(mx, my, x2, y3, w2, h)) {
                        this.guiTextComponent = null;
                        float var135 = x2 + 8.0F * x7;
                        float var137 = y3 + 8.0F * x7;
                        float var139 = w2 - 16.0F * x7;
                        float y4 = var137 + 8.0F * x7;
                        if (GuiHoverUtil.isHovered(mx, my, var135 + 8.0F * x7, y4, var139 - 16.0F * x7, 20.0F * x7)) {
                            this.id_10565 = false;
                            this.id_8695 = true;
                            return true;
                        }

                        float var147 = y4 + 28.0F * x7;

                        for (int i = 0; i < this.list.size(); i++) {
                            Block list = (Block)this.list.get(i);
                            float y5 = var147 + i * 26.0F * x7 + this.id_5310;
                            if (GuiHoverUtil.isHovered(mx, my, var135 + 8.0F * x7, y5, var139 - 16.0F * x7, 22.0F * x7)) {
                                this.guiTextFieldBase.id_4547(list);
                                Sounds.play(Sounds.sound2);
                                return true;
                            }
                        }

                        return true;
                    }

                    this.guiTextFieldBase = null;
                    this.id_8695 = false;
                }

                return super.mouseClicked(mx2, my2, keyCode);
            }
        }
    }

    public boolean mouseReleased(double var1, double var3, int var5) {
        this.guiComponent = null;
        this.colorPickerControl = -1;
        this.colorPickerControl2 = -1;
        return super.mouseReleased(var1, var3, var5);
    }

    public boolean mouseDragged(double mx, double my, int var5, double var6, double var8) {
        int width = this.width;
        int height = this.height;
        float var12 = width * 0.9F / 760.0F;
        float var13 = height * 0.9F / 452.0F;
        float var14 = Math.min(0.85F, Math.min(var12, var13));
        float x2 = var14 * this.getClickGuiAnimationScale();
        int mx2 = (int)mx;
        float width22 = 760.0F * x2;
        float var18 = 452.0F * x2;
        float var19 = 135.0F * x2;
        if (this.combat == GuiCategory.CONFIGS && this.BlockHighlightModule && this.id_10573 != 0 && this.colorPickerControl >= 0) {
            float x32 = width / 2.0F - width22 / 2.0F;
            float y42 = height / 2.0F - var18 / 2.0F;
            float themeCreatorPanelX = this.getThemeCreatorPanelX(x32, width22, x2);
            float themeCreatorPanelY = this.getThemeCreatorPanelY(y42, x2);
            float themeColorPickerX = this.getThemeColorPickerX(themeCreatorPanelX, x2);
            float themeColorPickerY = this.getThemeColorPickerY(themeCreatorPanelY, x2);
            this.updateThemeColorFromMouse((float)mx, (float)my, themeColorPickerX, themeColorPickerY, 184.0F * x2, x2);
            return true;
        } else if (this.guiColorBase != null && this.colorPickerControl2 >= 0) {
            this.updateModuleColorFromMouse((float)mx, (float)my, x2);
            return true;
        } else if (this.guiComponent instanceof GuiSliderBase guiSliderBase) {
            float var29 = width22 - var19 - 32.0F * x2;
            byte var31 = 12;
            boolean var33 = width22 >= 600.0F * x2;
            float var35 = var33 ? (var29 - var31 * x2) / 2.0F : var29;
            float x = this.x2 + var35 - 14.0F * x2 - 120.0F * x2;
            this.updateNumberSettingFromMouse(guiSliderBase, mx2, x, 84.0F * x2);
            return true;
        } else if (this.guiComponent instanceof GuiRangeComponent guiRangeComponent) {
            float var21 = 120.0F * x2;
            float var22 = width22 - var19 - 32.0F * x2;
            byte var23 = 12;
            boolean var24 = width22 >= 600.0F * x2;
            float var25 = var24 ? (var22 - var23 * x2) / 2.0F : var22;
            float x = this.x2 + var25 - 14.0F * x2 - var21;
            this.updateRangeSettingFromMouse(guiRangeComponent, mx2, x, 66.0F * x2);
            return true;
        } else {
            return super.mouseDragged(mx, my, var5, var6, var8);
        }
    }

    public boolean mouseScrolled(double mx2, double my2, double var5, double var7) {
        int width = this.width;
        int height = this.height;
        float var11 = width * 0.9F / 760.0F;
        float var12 = height * 0.9F / 452.0F;
        float var13 = Math.min(0.85F, Math.min(var11, var12));
        float var14 = var13 * this.getClickGuiAnimationScale();
        float var15 = 760.0F * var14;
        float var16 = 452.0F * var14;
        float var18 = 56.0F * var14;
        float var19 = width / 2.0F - var15 / 2.0F;
        float var20 = height / 2.0F - var16 / 2.0F;
        int mx = (int)mx2;
        int my = (int)my2;
        if (this.guiModeBase != null && this.guiModeBase.isExpanded()) {
            GuiModeBase guiModeBase = this.guiModeBase;
            int guiModeOptionCount = Math.min(14, guiModeBase.getGuiModeOptions().size());
            int max = Math.max(0, guiModeBase.getGuiModeOptions().size() - guiModeOptionCount);
            float h = (guiModeOptionCount * 16.0F + 8.0F) * var14;
            if (max > 0 && GuiHoverUtil.isHovered(mx, my, this.x, this.id_6725, this.width2, h)) {
                int var27 = this.map4.getOrDefault(guiModeBase, 0);
                int var28 = var7 < 0.0 ? 1 : (var7 > 0.0 ? -1 : 0);
                this.map4.put(guiModeBase, MathHelper.clamp(var27 + var28 * 3, 0, max));
                return true;
            }
        }

        if (this.guiTextFieldBase != null && this.guiAnimation6.getCategoryIndex() > 0.5F) {
            float w = 236.0F * var14;
            float h = 312.0F * var14;
            float x = var19 - w - 10.0F * var14;
            float y = var20 + var18 + 10.0F * var14;
            if (GuiHoverUtil.isHovered(mx, my, x, y, w, h)) {
                this.id_0566 = (float)(this.id_0566 + var7 * 24.0 * var14);
                return true;
            }
        }

        this.id_10562 = (float)(this.id_10562 + var7 * 24.0 * var14);
        return true;
    }

    public boolean charTyped(char var1, int var2) {
        if (this.booleanSetting && this.id_6934) {
            if (this.id_10121.length() < 16 && this.isValidConfigNameCharacter(var1)) {
                this.id_10121 = this.id_10121 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.combat == GuiCategory.CONFIGS && this.BlockHighlightModule && this.Cls_702) {
            if (this.id_7108.length() < 24 && this.isValidConfigNameCharacter(var1)) {
                this.id_7108 = this.id_7108 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.id_10570) {
            if (this.Cls_736.length() < 32 && this.isValidConfigNameCharacter(var1)) {
                this.Cls_736 = this.Cls_736 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.id_10566) {
            if (this.id_1348.length() < 48 && this.isValidInputCharacter(var1)) {
                this.id_1348 = this.id_1348 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.guiTextComponent != null) {
            if (this.guiTextComponent.getSettingText().length() < 128 && this.isValidInputCharacter(var1)) {
                this.guiTextComponent.setText(var1);
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.id_10565) {
            if (this.id_10564.length() < 48 && this.isValidInputCharacter(var1)) {
                this.id_10564 = this.id_10564 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.guiTextFieldBase != null && this.id_8695) {
            if (this.id_10576.length() < 48 && this.isValidInputCharacter(var1)) {
                this.id_10576 = this.id_10576 + var1;
                this.filterBlocks();
                this.playTypingSound(var1);
            }

            return true;
        } else {
            return super.charTyped(var1, var2);
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private int getCategoryIndex(GuiCategory combat) {
        return switch (ClientRevealTable.id_3505[combat.ordinal()]) {
            case 1 -> 0;
            case 2 -> 1;
            case 3 -> 2;
            case 4 -> 3;
            case 5 -> 4;
            case 6 -> 5;
            case 7 -> 6;
            default -> 0;
        };
    }

    private int getColorPickerControl(double mx, double my, float themeColorPickerX, float themeColorPickerY, float width3, float x3) {
        float x = getColorPickerSquareX(themeColorPickerX, x3);
        float w = getColorPickerTrackWidth(width3, x3);
        if (GuiHoverUtil.isHovered(mx, my, x, getColorPickerSquareY(themeColorPickerY, x3), w, 62.0F * x3)) {
            return 0;
        } else {
            return GuiHoverUtil.isHovered(mx, my, x, getColorPickerHueY(themeColorPickerY, x3), w, 9.0F * x3) ? 1 : -1;
        }
    }

    private boolean lambdaRenderConfigsTab8(String text) {
        return !text.toLowerCase().contains(this.id_1348.toLowerCase());
    }

    private float getThemeCreatorPanelY(float y42, float x7) {
        return y42 + 21.0F * x7;
    }

    private void renderHsvColorPicker(GuiDrawContext context, float x, float y, float width, float[] values, int rgb, String text2, float value2, float x7, float moduleColorPickerProgress) {
        float height = 118.0F * x7;
        float value = Math.max(0.0F, moduleColorPickerProgress);
        value2 *= MathHelper.clamp(value, 0.0F, 1.0F);
        MatrixStack matrices = context.getMatrices();
        beginHudWidgetTransform(matrices, x, y, width, height, value);
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(6.0F * x7), new GuiColor(32, 32, 32, (int)(value2 * 255.0F)));
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(6.0F * x7), new GuiColor(22, 22, 22, (int)(value2 * 120.0F)));
        GuiColor color3 = new GuiColor(rgb).withAlpha(value2 * 255.0F);
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x + 8.0F * x7, y + 6.0F * x7, 16.0F * x7, 16.0F * x7, GuiBorderRadius.all(4.0F * x7), color3);
        String text = this.formatThemeColor(rgb);
        float width5 = GuiFonts.GUI_FONTS.getWidth(text, 10.0F * x7);
        float width2 = width5 + 10.0F * x7;
        float x2 = x + width - 8.0F * x7 - width2;
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x2, y + 7.0F * x7, width2, 14.0F * x7, GuiBorderRadius.all(4.0F * x7), new GuiColor(32, 32, 32, (int)(value2 * 255.0F)));
        String text3 = this.ellipsizeEnd(text2, GuiFonts.GUI_FONTS3, 11.0F * x7, Math.max(0.0F, x2 - x - 38.0F * x7));
        context.drawText(GuiFonts.GUI_FONTS3.createGuiFontMetrics(11.0F * x7), text3, x + 31.0F * x7, y + 9.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
        context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x7), text, x2 + 5.0F * x7, y + 10.0F * x7, new GuiColor(170, 170, 170, (int)(value2 * 255.0F)));
        float colorPickerSquareX = getColorPickerSquareX(x, x7);
        float colorPickerSquareY = getColorPickerSquareY(y, x7);
        float colorPickerTrackWidth = getColorPickerTrackWidth(width, x7);
        float h = 62.0F * x7;
        GuiColor color5 = GuiColor.create(values[0], 1.0F, 1.0F).withAlpha(value2 * 255.0F);
        GuiColor color = new GuiColor(255, 255, 255, (int)(value2 * 255.0F));
        GuiColor color2 = new GuiColor(0, 0, 0, (int)(value2 * 255.0F));
        GuiRenderUtil.addQuad(context.getMatrices(), colorPickerSquareX, colorPickerSquareY, colorPickerTrackWidth, h, GuiBorderRadius.all(4.0F * x7), color, color2, color2, color5);
        float var27 = colorPickerSquareX + colorPickerTrackWidth * values[1];
        float var28 = colorPickerSquareY + h * (1.0F - values[2]);
        float width3 = 8.0F * x7;
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), var27 - width3 / 2.0F, var28 - width3 / 2.0F, width3, width3, GuiBorderRadius.all(width3 / 2.0F), this.themeAccent(value2 * 255.0F));
        float width4 = 4.0F * x7;
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), var27 - width4 / 2.0F, var28 - width4 / 2.0F, width4, width4, GuiBorderRadius.all(width4 / 2.0F), color);
        float colorPickerSquareX2 = colorPickerSquareX;
        float colorPickerHueY = getColorPickerHueY(y, x7);
        float colorPickerTrackWidth2 = colorPickerTrackWidth;
        float height2 = 9.0F * x7;
        GuiRenderUtil.drawRoundedRect(
            context.getMatrices(),
            colorPickerSquareX2 - 1.0F * x7,
            colorPickerHueY - 1.0F * x7,
            colorPickerTrackWidth2 + 2.0F * x7,
            height2 + 2.0F * x7,
            GuiBorderRadius.all(4.0F * x7),
            new GuiColor(32, 32, 32, (int)(value2 * 255.0F))
        );
        byte var35 = 48;

        for (int i = 0; i < var35; i++) {
            GuiColor color4 = GuiColor.create((float)i / (var35 - 1), 1.0F, 1.0F).withAlpha(value2 * 255.0F);
            GuiRenderUtil.addQuad(context.getMatrices(), colorPickerSquareX2 + i * colorPickerTrackWidth2 / var35, colorPickerHueY, colorPickerTrackWidth2 / var35 + 0.45F, height2, color4);
        }

        float var39 = colorPickerSquareX2 + colorPickerTrackWidth2 * values[0];
        GuiRenderUtil.drawRoundedRect(
            context.getMatrices(),
            var39 - 3.0F * x7,
            colorPickerHueY - 2.0F * x7,
            6.0F * x7,
            height2 + 4.0F * x7,
            GuiBorderRadius.all(3.0F * x7),
            this.themeAccent(value2 * 255.0F)
        );
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), var39 - 1.5F * x7, colorPickerHueY - 1.0F * x7, 3.0F * x7, height2 + 2.0F * x7, GuiBorderRadius.all(1.5F * x7), color);
        matrices.pop();
    }

    private static void beginHudWidgetTransform(MatrixStack matrices, float x3, float y2, float width, float height, float value) {
        float x2 = 0.5F + Math.max(0.0F, value) * 0.5F;
        float x = x3 + width * 0.5F;
        float y = y2 + height * 0.5F;
        matrices.push();
        matrices.translate(x, y, 0.0F);
        matrices.scale(x2, x2, 1.0F);
        matrices.translate(-x, -y, 0.0F);
    }

    private void updateModuleColorFromMouse(float mx, float my, float x2) {
        if (this.guiColorBase != null && this.colorPickerControl2 >= 0 && !(x2 <= 0.0F)) {
            this.updateHsbFromMouse(this.values, this.colorPickerControl2, mx, my, this.themeColorPickerX, this.themeColorPickerY, this.width3, x2);
            this.guiColorBase.updateDefaultColor(Color.HSBtoRGB(this.values[0], this.values[1], this.values[2]));
        }
    }

    private void renderOpenDropdownOverlay(GuiDrawContext context, float value2, float x7) {
        if (this.guiModeBase != null) {
            GuiModeBase guiModeBase = this.guiModeBase;
            int x = this.x;
            int y = this.id_6725;
            int width = this.width2;
            float categoryIndex = guiModeBase.getGuiAnimation2().getCategoryIndex();
            int guiModeOptionCount = Math.min(14, guiModeBase.getGuiModeOptions().size());
            int max = Math.max(0, guiModeBase.getGuiModeOptions().size() - guiModeOptionCount);
            int var11 = MathHelper.clamp(this.map4.getOrDefault(guiModeBase, 0), 0, max);
            this.map4.put(guiModeBase, var11);
            float height = (guiModeOptionCount * 16 + 8) * x7;
            float var13 = height * categoryIndex;
            context.enableScissor(x, y - 2, x + width, (int)(y + var13 + 2.0F));
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(4.0F * x7), new GuiColor(32, 32, 32, (int)(value2 * categoryIndex * 255.0F)));
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(4.0F * x7), new GuiColor(22, 22, 22, (int)(value2 * categoryIndex * 255.0F)));

            for (int i = 0; i < guiModeOptionCount; i++) {
                int var15 = var11 + i;
                GuiModeOption guiModeOptions = (GuiModeOption)guiModeBase.getGuiModeOptions().get(var15);
                boolean var17 = guiModeBase.id_1205(guiModeOptions.getName());
                GuiColor color = var17 ? new GuiColor(255, 255, 255, (int)(value2 * categoryIndex * 255.0F)) : new GuiColor(77, 77, 77, (int)(value2 * categoryIndex * 255.0F));
                context.drawText(GuiFonts.GUI_FONTS3.createGuiFontMetrics(12.0F * x7), guiModeOptions.getName(), x + 8.0F * x7, y + (4.0F + i * 16.0F) * x7, color);
            }

            if (max > 0) {
                float var19 = y + 4.0F * x7;
                float var20 = guiModeOptionCount * 16.0F * x7;
                float height2 = Math.max(14.0F * x7, var20 * guiModeOptionCount / guiModeBase.getGuiModeOptions().size());
                float y2 = var19 + (var20 - height2) * var11 / max;
                GuiRenderUtil.drawRoundedRect(context.getMatrices(), x + width - 3.0F * x7, y2, 1.5F * x7, height2, GuiBorderRadius.all(0.75F * x7), this.themeAccent(value2 * categoryIndex * 210.0F));
            }

            context.disableScissor();
        }
    }

    private void drawVanillaConfigIcon(GuiDrawContext context, float x, float y, float width, Identifier id, float value2, float x72) {
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, width, GuiBorderRadius.all(6.0F * x72), new GuiColor(255, 255, 255, (int)(12.0F * value2)));
        RenderHelpers.textureQuadRenderer.render(context.getMatrices(), x, y, width, width, 6.0F * x72, new Color(255, 255, 255, (int)(240.0F * value2)), 0.0F, 0.0F, 1.0F, 1.0F, id);
    }

    private float getClickGuiAnimationScale() {
        return 0.5F + Math.max(0.0F, this.guiAnimation.getCategoryIndex()) * 0.5F;
    }

    private static float getColorPickerSquareY(float y, float x7) {
        return y + 28.0F * x7;
    }

    private void updateThemeColorFromMouse(float mx, float my, float themeColorPickerX, float themeColorPickerY, float width, float x2) {
        if (this.id_10573 != 0 && this.colorPickerControl >= 0 && !(x2 <= 0.0F)) {
            this.updateHsbFromMouse(this.values2, this.colorPickerControl, mx, my, themeColorPickerX, themeColorPickerY, width, x2);
            int rgb = Color.HSBtoRGB(this.values2[0], this.values2[1], this.values2[2]);
            if (this.id_10573 == 1) {
                this.rgb = rgb;
            } else {
                this.rgb2 = rgb;
            }
        }
    }

    private String resolveLauncherUuid(LauncherSession launcherSession) {
        String text = this.normalizeUuid(launcherSession.id_10600());
        if (!text.isEmpty()) {
            return text;
        } else {
            return this.client != null && this.client.player != null ? this.client.player.getUuid().toString() : "";
        }
    }

    private float getThemeCreatorPanelX(float x32, float width22, float x7) {
        float var4 = 122.0F * x7;
        float var5 = x32 + width22 + 19.0F * x7;
        return var5 + var4 <= this.width - 4.0F ? var5 : x32 + width22 - var4 - 8.0F * x7;
    }

    private void rememberCurrentScroll() {
        this.map.put(this.combat, this.Cls_425);
        this.map2.put(this.combat, this.id_10562);
    }

    private static boolean lambdaDeleteTheme7(String name, GuiThemeCard t) {
        return t != null && t.getColorTheme() != null && t.getColorTheme().getName().equalsIgnoreCase(name);
    }

    private static GuiAnimation lambdaUpdateAnimations4(GuiComponent guiComponent) {
        return new GuiAnimation(200L, us.m0vy.moondlc.m0vyguard.GuiEasing.CUBIC_OUT);
    }

    private int lambdaMouseClicked12(String name, String name2) {
        WorldSessionInfo worldSessionInfo = ConfigManager.getInstance().computeWorldSessionInfo(name);
        WorldSessionInfo worldSessionInfo2 = ConfigManager.getInstance().computeWorldSessionInfo(name2);
        switch (this.i) {
            case 0:
                return name.compareToIgnoreCase(name2);
            case 1:
                return name2.compareToIgnoreCase(name);
            case 2:
                return Long.compare(worldSessionInfo.createdAt(), worldSessionInfo2.createdAt());
            case 3:
            default:
                return Long.compare(worldSessionInfo2.createdAt(), worldSessionInfo.createdAt());
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private GuiFont getCategoryIconFont(GuiCategory guiCategory) {
        switch (ClientRevealTable.id_3505[guiCategory.ordinal()]) {
            case 1:
            case 5:
            case 7:
                return GuiFonts.GUI_FONTS4;
            default:
                return GuiFonts.GUI_FONTS10;
        }
    }

    private float getThemeColorPickerY(float themeCreatorPanelY, float x7) {
        float value = themeCreatorPanelY + 89.0F * x7;
        return MathHelper.clamp(value, 4.0F, this.height - 118.0F * x7 - 4.0F);
    }

    private void drawPlayerPreviewModel(GuiDrawContext context, float x, float y, float size, float var5, LivingEntity entity) {
        if (entity != null && context != null) {
            float bodyYaw = entity.bodyYaw;
            float yaw = entity.getYaw();
            float pitch = entity.getPitch();
            float headYaw = entity.headYaw;
            float prevHeadYaw = entity.prevHeadYaw;
            entity.bodyYaw = 180.0F - var5;
            entity.setYaw(180.0F - var5);
            entity.setPitch(0.0F);
            entity.headYaw = 180.0F - var5;
            entity.prevHeadYaw = 180.0F - var5;
            Quaternionf quaternionf = new Quaternionf().rotationXYZ((float)Math.toRadians(5.0), (float)Math.toRadians(var5), (float)Math.toRadians(180.0));

            try {
                InventoryScreen.drawEntity(context, x, y, size, new Vector3f(0.0F, 0.0F, 0.0F), quaternionf, null, entity);
            } catch (Exception exception) {
            }

            entity.bodyYaw = bodyYaw;
            entity.setYaw(yaw);
            entity.setPitch(pitch);
            entity.headYaw = headYaw;
            entity.prevHeadYaw = prevHeadYaw;
        }
    }

    private static GuiAnimation lambdaUpdateAnimations3(GuiModuleAdapter guiModuleAdapter) {
        return new GuiAnimation(200L, us.m0vy.moondlc.m0vyguard.GuiEasing.CUBIC_OUT);
    }

    private void renderThemeCreatorPanel(GuiDrawContext context, float x32, float y42, float width22, int mx, int my, float value2, float x7) {
        float categoryIndex = this.guiAnimation4.getCategoryIndex();
        float value = Math.max(0.0F, categoryIndex);
        value2 *= MathHelper.clamp(value, 0.0F, 1.0F);
        float x = this.getThemeCreatorPanelX(x32, width22, x7);
        float y = this.getThemeCreatorPanelY(y42, x7);
        float width = 122.0F * x7;
        float height = 84.0F * x7;
        MatrixStack matrices = context.getMatrices();
        beginHudWidgetTransform(matrices, x, y, width, height, value);
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(5.0F * x7), new GuiColor(18, 18, 18, (int)(value2 * 255.0F)));
        float x2 = x + 5.0F * x7;
        float y2 = y + 5.0F * x7;
        float width2 = 112.0F * x7;
        float height2 = 17.0F * x7;
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x2, y2, width2, height2, GuiBorderRadius.all(2.0F * x7), new GuiColor(24, 24, 24, (int)(value2 * 255.0F)));
        String text = this.id_7108.isEmpty() && !this.Cls_702 ? "Enter theme name..." : this.id_7108 + (this.Cls_702 && System.currentTimeMillis() % 1000L > 500L ? "|" : "");
        text = this.fitTextFromEnd(text, GuiFonts.GUI_FONTS, 7.75F * x7, width2 - 8.0F * x7);
        context.drawText(
            GuiFonts.GUI_FONTS.createGuiFontMetrics(7.75F * x7),
            text,
            x2 + 4.0F * x7,
            y2 + 4.5F * x7,
            this.id_7108.isEmpty() && !this.Cls_702 ? new GuiColor(103, 103, 103, (int)(value2 * 255.0F)) : new GuiColor(255, 255, 255, (int)(value2 * 255.0F))
        );
        float y3 = y + 27.0F * x7;
        float width3 = 54.0F * x7;
        float height3 = 23.0F * x7;
        float x3 = x + 5.0F * x7;
        float x4 = x + 63.0F * x7;
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3, y3, width3, height3, GuiBorderRadius.all(4.0F * x7), new GuiColor(this.rgb).withAlpha(value2 * 255.0F));
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x4, y3, width3, height3, GuiBorderRadius.all(4.0F * x7), new GuiColor(this.rgb2).withAlpha(value2 * 255.0F));
        if (this.id_10573 != 0) {
            float x5 = this.id_10573 == 1 ? x3 : x4;
            GuiRenderUtil.drawRoundedBorder(context.getMatrices(), x5, y3, width3, height3, 1.0F * x7, GuiBorderRadius.all(4.0F * x7), new GuiColor(255, 255, 255, (int)(value2 * 230.0F)));
        }

        float x5 = x + 5.0F * x7;
        float y4 = y + 60.0F * x7;
        float width4 = 112.0F * x7;
        float height4 = 17.0F * x7;
        boolean hovered = GuiHoverUtil.isHovered(mx, my, x5, y4, width4, height4);
        GuiRenderUtil.drawRoundedRect(
            context.getMatrices(),
            x5,
            y4,
            width4,
            height4,
            GuiBorderRadius.all(2.0F * x7),
            hovered ? new GuiColor(28, 28, 28, (int)(value2 * 255.0F)) : new GuiColor(24, 24, 24, (int)(value2 * 255.0F))
        );
        context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(7.75F * x7), "Click to confirm", x5 + 4.0F * x7, y4 + 4.5F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
        matrices.pop();
        float moduleColorPickerProgress = this.guiAnimation5.getCategoryIndex();
        if (moduleColorPickerProgress > 0.01F) {
            this.renderThemeColorPicker(context, this.getThemeColorPickerX(x, x7), this.getThemeColorPickerY(y, x7), value2, x7, moduleColorPickerProgress);
        }
    }

    private void createThemeFromDraft() {
        String text = this.id_7108.trim();
        String name = this.uniqueThemeName(text.isEmpty() ? "Custom" : text);
        ColorTheme colorTheme = new ColorTheme(name);

        for (NamedColor namedColor : colorTheme.getNamedColors()) {
            if (namedColor.getName().equalsIgnoreCase("Primary")) {
                namedColor.setColor(new Color(this.rgb, true));
            } else if (namedColor.getName().equalsIgnoreCase("Secondary")) {
                namedColor.setColor(new Color(this.rgb2, true));
            }
        }

        CustomThemeStorage.getInstance().id_1643(colorTheme);
        GuiThemeManager.getInstance().getGuiThemeCards().add(new GuiThemeCard(colorTheme));
        GuiClient.getInstance().getThemeManager().reloadThemes();

        for (GuiTheme moonDLCTheme : GuiClient.getInstance().getThemeManager().getGuiThemes()) {
            if (moonDLCTheme.getName().equalsIgnoreCase(name)) {
                GuiClient.getInstance().getThemeManager().selectTheme(moonDLCTheme);
                break;
            }
        }

        this.id_7108 = "";
        this.booleanSetting2 = false;
        this.Cls_702 = false;
        this.id_10573 = 0;
        this.colorPickerControl = -1;
        Sounds.play(Sounds.sound2);
    }

    private Identifier getConfigServerIconTexture(WorldSessionInfo worldSessionInfo) {
        if (worldSessionInfo.serverIconBase64() != null && !worldSessionInfo.serverIconBase64().isBlank()) {
            String text = worldSessionInfo.name().toLowerCase(Locale.ROOT) + ":" + worldSessionInfo.serverIconBase64().hashCode();
            WorldIcon moondlcConfigIcon = (WorldIcon)this.map5.get(text);
            if (moondlcConfigIcon != null) {
                return moondlcConfigIcon.getTextureId();
            }

            try {
                byte[] bytes = Base64.getDecoder().decode(worldSessionInfo.serverIconBase64());
                moondlcConfigIcon = WorldIcon.forServer(MinecraftClient.getInstance().getTextureManager(), "moondlc-config-" + text);
                moondlcConfigIcon.load(NativeImage.read(bytes));
                this.map5.put(text, moondlcConfigIcon);
                return moondlcConfigIcon.getTextureId();
            } catch (Throwable throwable) {
                return null;
            }
        } else {
            return null;
        }
    }

    private void renderThemeColorPicker(GuiDrawContext context, float x, float y, float value2, float x7, float moduleColorPickerProgress) {
        int rgb = this.id_10574 == 1 ? this.rgb : this.rgb2;
        String text = this.id_10574 == 1 ? "Primary color" : "Secondary color";
        this.renderHsvColorPicker(context, x, y, 184.0F * x7, this.values2, rgb, text, value2, x7, moduleColorPickerProgress);
    }

    private static Boolean lambdaUpdateAnimations2(GuiModuleAdapter guiModuleAdapter) {
        return false;
    }

    private static float getColorPickerSquareX(float x, float x7) {
        return x + 8.0F * x7;
    }

    private static GuiAnimation lambdaUpdateAnimations1(GuiModuleAdapter guiModuleAdapter) {
        return new GuiAnimation(250L, us.m0vy.moondlc.m0vyguard.GuiEasing.CUBIC_OUT);
    }

    private void drawThemeWaveFeather(Matrix4f matrix, float[] values, float[] values2, float[] values3, float[] values4, GuiColor color3, GuiColor color22, float x7, float value2) {
        int var10 = values.length - 1;
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);
        float var12 = 1.45F * x7;
        float var13 = 0.18F * x7;
        float var14 = 0.62F * x7;

        for (int i = 0; i < var10; i++) {
            int var16 = i + 1;
            GuiColor color4 = GuiColor.create(color3, color22, (float)i / var10).withAlpha(value2 * 255.0F);
            GuiColor color5 = GuiColor.create(color3, color22, (float)var16 / var10).withAlpha(value2 * 255.0F);
            GuiColor color = color4.createColor(0);
            GuiColor color2 = color5.createColor(0);
            float x = values[i] - values3[i] * var12;
            float y = values2[i] - values4[i] * var12;
            float x2 = values[var16] - values3[var16] * var12;
            float y2 = values2[var16] - values4[var16] * var12;
            float x4 = values[i] - values3[i] * var13;
            float y4 = values2[i] - values4[i] * var13;
            float x3 = values[var16] - values3[var16] * var13;
            float y3 = values2[var16] - values4[var16] * var13;
            float x6 = values[i] + values3[i] * var14;
            float y6 = values2[i] + values4[i] * var14;
            float x5 = values[var16] + values3[var16] * var14;
            float y5 = values2[var16] + values4[var16] * var14;
            buffer.vertex(matrix, x, y, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x2, y2, 0.0F).color(color2.toArgb());
            buffer.vertex(matrix, x3, y3, 0.0F).color(color5.toArgb());
            buffer.vertex(matrix, x, y, 0.0F).color(color.toArgb());
            buffer.vertex(matrix, x3, y3, 0.0F).color(color5.toArgb());
            buffer.vertex(matrix, x4, y4, 0.0F).color(color4.toArgb());
            buffer.vertex(matrix, x4, y4, 0.0F).color(color4.toArgb());
            buffer.vertex(matrix, x3, y3, 0.0F).color(color5.toArgb());
            buffer.vertex(matrix, x5, y5, 0.0F).color(color5.toArgb());
            buffer.vertex(matrix, x4, y4, 0.0F).color(color4.toArgb());
            buffer.vertex(matrix, x5, y5, 0.0F).color(color5.toArgb());
            buffer.vertex(matrix, x6, y6, 0.0F).color(color4.toArgb());
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private void closeModuleColorPicker() {
        this.id_0071 = false;
        this.colorPickerControl2 = -1;
    }

    private float getThemeColorPickerX(float value, float x7) {
        return MathHelper.clamp(value, 4.0F, this.width - 184.0F * x7 - 4.0F);
    }

    private void drawConfigServerIcon(GuiDrawContext context, float x, float y, float width, WorldSessionInfo worldSessionInfo, float value2, float x72) {
        if (!worldSessionInfo.singleplayer() && !"default".equalsIgnoreCase(worldSessionInfo.name())) {
            Identifier configServerIconTexture = this.getConfigServerIconTexture(worldSessionInfo);
            if (configServerIconTexture != null) {
                this.drawVanillaConfigIcon(context, x, y, width, configServerIconTexture, value2, x72);
            } else {
                this.drawVanillaConfigIcon(context, x, y, width, UNKNOWN_SERVER_TEXTURE, value2, x72);
            }
        } else {
            this.drawVanillaConfigIcon(context, x, y, width, UNKNOWN_SERVER_TEXTURE, value2, x72);
        }
    }

    private OtherClientPlayerEntity getOrCreatePreviewPlayer(String text) {
        return this.client != null && this.client.world != null && text != null && !text.isEmpty()
            ? this.otherClientPlayerEntityMap.computeIfAbsent(text.toLowerCase(Locale.ROOT), text2 -> this.lambdaGetOrCreatePreviewPlayer10(text, text2))
            : null;
    }

    private boolean lambdaMouseClicked11(String text) {
        return !text.toLowerCase().contains(this.id_1348.toLowerCase());
    }

    private boolean isValidInputCharacter(char var1) {
        return !Character.isISOControl(var1);
    }

    private void openModuleColorPicker(GuiColorBase guiColorBase) {
        if (this.guiColorBase == guiColorBase && this.id_0071) {
            this.closeModuleColorPicker();
            Sounds.play(Sounds.sound5);
        } else {
            if (this.guiColorBase != guiColorBase) {
                this.guiAnimation7.reset();
            }

            this.guiColorBase = guiColorBase;
            this.id_0071 = true;
            this.colorPickerControl2 = -1;
            Color.RGBtoHSB(guiColorBase.getDefaultColor().getRed(), guiColorBase.getDefaultColor().getGreen(), guiColorBase.getDefaultColor().getBlue(), this.values);
            this.guiComponent = null;
            Sounds.play(Sounds.sound);
        }
    }

    private static boolean lambdaGetVisibleThemes6(String text, GuiTheme t) {
        return !t.getName().toLowerCase(Locale.ROOT).contains(text);
    }

    private boolean isValidConfigNameCharacter(char var1) {
        return Character.isLetterOrDigit(var1) || var1 == ' ' || var1 == '_' || var1 == '-' || var1 == '.';
    }

    private int lambdaRenderConfigsTab9(String name, String name2) {
        WorldSessionInfo worldSessionInfo = ConfigManager.getInstance().computeWorldSessionInfo(name);
        WorldSessionInfo worldSessionInfo2 = ConfigManager.getInstance().computeWorldSessionInfo(name2);
        switch (this.i) {
            case 0:
                return name.compareToIgnoreCase(name2);
            case 1:
                return name2.compareToIgnoreCase(name);
            case 2:
                return Long.compare(worldSessionInfo.createdAt(), worldSessionInfo2.createdAt());
            case 3:
            default:
                return Long.compare(worldSessionInfo2.createdAt(), worldSessionInfo.createdAt());
        }
    }

    private boolean handleThemesTabClick(
        double mx, double my, int keyCode, float x32, float y42, float width22, float var9, float var10, float var11, float x3
    ) {
        float x = x32 + var10 + 16.0F * x3;
        float y = y42 + var11 + 12.0F * x3;
        float w = width22 - var10 - 32.0F * x3;
        if (keyCode == 0 && GuiHoverUtil.isHovered(mx, my, x, y, w, 22.0F * x3)) {
            this.booleanSetting2 = !this.booleanSetting2;
            this.Cls_702 = false;
            this.id_10573 = 0;
            this.colorPickerControl = -1;
            Sounds.play(this.booleanSetting2 ? Sounds.sound : Sounds.sound5);
            return true;
        }

        if (this.booleanSetting2 && this.guiAnimation4.getCategoryIndex() > 0.85F) {
            float themeCreatorPanelX = this.getThemeCreatorPanelX(x32, width22, x3);
            float themeCreatorPanelY = this.getThemeCreatorPanelY(y42, x3);
            float x2 = themeCreatorPanelX + 5.0F * x3;
            float y2 = themeCreatorPanelY + 5.0F * x3;
            if (keyCode == 0 && GuiHoverUtil.isHovered(mx, my, x2, y2, 112.0F * x3, 17.0F * x3)) {
                this.Cls_702 = true;
                this.id_10573 = 0;
                return true;
            }

            float y3 = themeCreatorPanelY + 27.0F * x3;
            if (keyCode == 0 && GuiHoverUtil.isHovered(mx, my, themeCreatorPanelX + 5.0F * x3, y3, 54.0F * x3, 23.0F * x3)) {
                this.activateThemeColor(1);
                return true;
            }

            if (keyCode == 0 && GuiHoverUtil.isHovered(mx, my, themeCreatorPanelX + 63.0F * x3, y3, 54.0F * x3, 23.0F * x3)) {
                this.activateThemeColor(2);
                return true;
            }

            if (keyCode == 0 && GuiHoverUtil.isHovered(mx, my, themeCreatorPanelX + 5.0F * x3, themeCreatorPanelY + 60.0F * x3, 112.0F * x3, 17.0F * x3)) {
                this.createThemeFromDraft();
                return true;
            }

            if (this.id_10573 != 0 && this.guiAnimation5.getCategoryIndex() > 0.85F) {
                float themeColorPickerX = this.getThemeColorPickerX(themeCreatorPanelX, x3);
                float themeColorPickerY = this.getThemeColorPickerY(themeCreatorPanelY, x3);
                float width = 184.0F * x3;
                int colorPickerControl = this.getColorPickerControl(mx, my, themeColorPickerX, themeColorPickerY, width, x3);
                if (keyCode == 0 && colorPickerControl >= 0) {
                    this.colorPickerControl = colorPickerControl;
                    this.updateThemeColorFromMouse((float)mx, (float)my, themeColorPickerX, themeColorPickerY, width, x3);
                    return true;
                }
            }
        }

        this.Cls_702 = false;
        float var25 = y + 35.0F * x3;
        float var26 = 8.0F * x3;
        float var27 = 7.0F * x3;
        float w2 = (w - var26) / 2.0F;
        float h = 49.0F * x3;
        List visibleThemes = this.getVisibleThemes();

        for (int i = 0; i < visibleThemes.size(); i++) {
            float x2 = x + i % 2 * (w2 + var26);
            float y2 = var25 + this.Cls_425 + i / 2 * (h + var27);
            if (GuiHoverUtil.isHovered(mx, my, x2, y2, w2, h)) {
                if (keyCode == 0) {
                    GuiClient.getInstance().getThemeManager().selectTheme((GuiTheme)visibleThemes.get(i));
                    Sounds.play(Sounds.sound2);
                } else if (keyCode == 1) {
                    this.deleteTheme((GuiTheme)visibleThemes.get(i));
                }

                return true;
            }
        }

        return true;
    }

    private static float getColorPickerTrackWidth(float width, float x7) {
        return Math.max(1.0F, width - 16.0F * x7);
    }

    private String normalizeUuid(String text) {
        if (text != null && !text.isBlank()) {
            String text2 = text.trim().replace("{", "").replace("}", "");
            if (text2.length() == 32 && text2.indexOf(45) < 0) {
                text2 = text2.substring(0, 8)
                    + "-"
                    + text2.substring(8, 12)
                    + "-"
                    + text2.substring(12, 16)
                    + "-"
                    + text2.substring(16, 20)
                    + "-"
                    + text2.substring(20);
            }

            try {
                return UUID.fromString(text2).toString();
            } catch (IllegalArgumentException exception) {
                return text2;
            }
        } else {
            return "";
        }
    }

    private void updateHsbFromMouse(float[] values, int colorPickerControl2, float mx, float my, float x, float y, float width3, float x2) {
        float colorPickerSquareX = getColorPickerSquareX(x, x2);
        float colorPickerTrackWidth = getColorPickerTrackWidth(width3, x2);
        if (colorPickerControl2 == 0) {
            float colorPickerSquareY = getColorPickerSquareY(y, x2);
            float var12 = 62.0F * x2;
            values[1] = MathHelper.clamp((mx - colorPickerSquareX) / colorPickerTrackWidth, 0.0F, 1.0F);
            values[2] = 1.0F - MathHelper.clamp((my - colorPickerSquareY) / var12, 0.0F, 1.0F);
        } else if (colorPickerControl2 == 1) {
            values[0] = MathHelper.clamp((mx - colorPickerSquareX) / colorPickerTrackWidth, 0.0F, 1.0F);
        }
    }

    private void renderContent(DrawContext context, int mx, int my, float var4) {
        this.updateAnimations();
        GuiTheme guiTheme = GuiClient.getInstance().getThemeManager().getGuiTheme();
        this.color = guiTheme == null ? GuiColor.COLOR : guiTheme.Cls_140();
        float value = Math.max(0.0F, this.guiAnimation.getCategoryIndex());
        float value2 = MathHelper.clamp(value, 0.0F, 1.0F);
        int width = this.width;
        int height = this.height;
        float var10 = width * 0.9F / 760.0F;
        float var11 = height * 0.9F / 452.0F;
        float var12 = Math.min(0.85F, Math.min(var10, var11));
        float x7 = var12 * this.getClickGuiAnimationScale();
        float width2 = 760.0F * x7;
        float height2 = 452.0F * x7;
        float width3 = 135.0F * x7;
        float height3 = 56.0F * x7;
        float x = width / 2.0F - width2 / 2.0F;
        float y = height / 2.0F - height2 / 2.0F;
        GuiDrawContext context2 = GuiDrawContext.of(context);
        this.guiModeBase = null;
        GuiRenderUtil.addQuad(context.getMatrices(), x, y, width2, height2, 27.0F * value2 * x7, GuiBorderRadius.all(27.0F * x7), new GuiColor(255, 255, 255, value2 * 255.0F));
        GuiColor color = new GuiColor(0, 0, 0, (int)(value2 * 0.85F * 255.0F));
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width2, height2, GuiBorderRadius.all(27.0F * x7), color);
        GuiColor color2 = new GuiColor(18, 18, 18, (int)(value2 * 255.0F));
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width2, height3, new GuiBorderRadius(27.0F * x7, 27.0F * x7, 0.0F, 0.0F), color2);
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y + height3 - 1.0F * x7, width2, 1.0F * x7, GuiBorderRadius.borderRadius, new GuiColor(33, 33, 33, (int)(value2 * 120.0F)));
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y + height3, width3, height2 - height3, new GuiBorderRadius(0.0F, 0.0F, 0.0F, 27.0F * x7), color2);
        GuiRenderUtil.drawRoundedRect(
            context.getMatrices(), x + width3 - 1.0F * x7, y + height3, 1.0F * x7, height2 - height3, GuiBorderRadius.borderRadius, new GuiColor(33, 33, 33, (int)(value2 * 120.0F))
        );
        float width6 = GuiFonts.GUI_FONTS.getWidth("Moondlc", 16.0F * x7);
        float width7 = GuiFonts.GUI_FONTS2.getWidth("Version:", 10.0F * x7);
        float var25 = 3.0F * x7;
        float width8 = GuiFonts.GUI_FONTS2.getWidth("CrackedByLunex", 10.0F * x7);
        float var27 = Math.max(width6, width7 + var25 + width8);
        float var28 = 8.0F * x7;
        float y5 = y + 14.0F * x7;
        float width5 = 24.0F * x7;
        float var31 = width5 + var28 + var27;
        float x8 = x + (width3 - var31) / 2.0F;
        float x3 = x8 + width5 + var28;
        context2.drawTexture(MOON_TEXTURE, x8, y5, width5, width5, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
        context2.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(16.0F * x7), "Moondlc", x3, y5 - 2.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
        context2.drawText(GuiFonts.GUI_FONTS2.createGuiFontMetrics(10.0F * x7), "Version:", x3, y5 + 14.0F * x7, new GuiColor(103, 103, 103, (int)(value2 * 255.0F)));
        context2.drawText(GuiFonts.GUI_FONTS2.createGuiFontMetrics(10.0F * x7), "CrackedByLunex", x3 + width7 + var25, y5 + 14.0F * x7, this.themeAccent(value2 * 255.0F));
        this.renderSidebarTabs(context2, x, y, height2, width3, height3, mx, my, value2, x7);
        float height4 = 44.0F * x7;
        float y2 = y + height2 - height4;
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y2, width3, height4, new GuiBorderRadius(0.0F, 0.0F, 0.0F, 27.0F * x7), new GuiColor(18, 18, 18, (int)(value2 * 255.0F)));
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y2, width3, 1.0F * x7, GuiBorderRadius.borderRadius, new GuiColor(33, 33, 33, (int)(value2 * 120.0F)));
        LauncherSession launcherSession = LauncherSession.getInstance();
        String text2 = launcherSession.getUsername().isEmpty() ? "Username" : launcherSession.getUsername();
        String text3;
        if (launcherSession.getUid() >= 0L) {
            text3 = "Uid: #" + launcherSession.getUid();
        } else {
            String launcherUuid = this.resolveLauncherUuid(launcherSession);
            text3 = launcherUuid.isEmpty() ? "Uid: #---" : "UUID: " + launcherUuid;
        }

        float width4 = 18.0F * x7;
        Identifier id = UserAvatar.getIdentifier();
        boolean var41 = false;
        float x2 = x + 12.0F * x7;
        float y3 = y2 + (height4 - width4) / 2.0F;
        float x4 = x2 + width4 + 9.0F * x7;
        float var45 = width3 - 24.0F * x7 - width4 - 9.0F * x7;
        String text4 = this.ellipsizeEnd(text2, GuiFonts.GUI_FONTS, 12.0F * x7, var45);
        String text5 = this.ellipsizeEnd(text3, GuiFonts.GUI_FONTS3, 8.25F * x7, var45);
        if (id != null) {
            context2.drawTexture(id, (int)x2, (int)y3, (int)width4, (int)width4, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
            var41 = true;
        }

        if (!var41) {
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x2, y3, width4, width4, GuiBorderRadius.all(width4 / 2.0F), this.themeAccent(value2 * 255.0F));
            String text = text2.isEmpty() ? "M" : String.valueOf(text2.charAt(0)).toUpperCase();
            float width9 = GuiFonts.GUI_FONTS.getWidth(text, 10.0F * x7);
            context2.drawText(
                GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x7), text, x2 + (width4 - width9) / 2.0F, y3 + 4.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F))
            );
        }

        context2.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(12.0F * x7), text4, x4, y2 + 9.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
        context2.drawText(GuiFonts.GUI_FONTS3.createGuiFontMetrics(8.25F * x7), text5, x4, y2 + 24.0F * x7, new GuiColor(122, 122, 122, (int)(value2 * 255.0F)));
        float x6 = x + width2 - 130.0F * x7;
        float var58 = y + 18.0F * x7;
        float x5 = x + width3 + 16.0F * x7;
        float y4 = y + 18.0F * x7;
        if (this.combat == GuiCategory.FRIENDS) {
            int unmodifiableListCount = Moondlc.getInstance().getFriendManager().unmodifiableList().size();
            context2.drawText(GuiFonts.GUI_FONTS10.createGuiFontMetrics(14.0F * x7), "2", x5, y4 + 1.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
            float width9 = GuiFonts.GUI_FONTS10.getWidth("2", 14.0F * x7);
            context2.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(14.0F * x7), "Friends", x5 + width9 + 6.0F * x7, y4, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
            float width10 = GuiFonts.GUI_FONTS.getWidth("Friends", 14.0F * x7);
            String text = "•  Total friends " + unmodifiableListCount;
            context2.drawText(
                GuiFonts.GUI_FONTS2.createGuiFontMetrics(12.0F * x7),
                text,
                x5 + width9 + 6.0F * x7 + width10 + 10.0F * x7,
                y4 + 1.5F * x7,
                new GuiColor(140, 140, 140, (int)(value2 * 255.0F))
            );
        } else {
            context2.drawText(GuiFonts.GUI_FONTS12.createGuiFontMetrics(12.0F * x7), "\uf002", x6, var58 + 3.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
            String text = this.id_10564.isEmpty()
                ? (this.id_10565 ? "Search" + this.animatedSearchDots() : "Search...")
                : this.id_10564 + (this.id_10565 ? this.animatedSearchDots() : "");
            text = this.fitTextFromEnd(text, GuiFonts.GUI_FONTS2, 12.0F * x7, 100.0F * x7);
            GuiColor color3 = this.id_10564.isEmpty() && !this.id_10565 ? new GuiColor(103, 103, 103, (int)(value2 * 255.0F)) : new GuiColor(255, 255, 255, (int)(value2 * 255.0F));
            context2.drawText(GuiFonts.GUI_FONTS2.createGuiFontMetrics(12.0F * x7), text, x6 + 18.0F * x7, var58 + 3.0F * x7, color3);
        }

        if (this.combat == GuiCategory.CONFIGS && this.BlockHighlightModule) {
            this.renderThemesTab(context2, x, y, width2, height2, width3, height3, mx, my, value2, x7);
        } else if (this.combat == GuiCategory.CONFIGS) {
            this.renderConfigsTab(context2, x, y, width2, height2, width3, height3, mx, my, value2, x7);
        } else if (this.combat == GuiCategory.FRIENDS) {
            this.renderFriendsTab(context2, x, y, width2, height2, width3, height3, mx, my, value2, x7);
        } else {
            this.renderModules(context2, x, y, width2, height2, width3, height3, mx, my, value2, x7);
        }

        this.renderBlockPicker(context2, x, y, height3, mx, my, value2, x7);
        this.renderOpenDropdownOverlay(context2, value2, x7);
        if (this.guiAnimation3.getCategoryIndex() > 0.001F) {
            this.renderAddFriendModal(context2, width, height, mx, my, value2, x7);
        }
    }

    private void renderModules(GuiDrawContext context, float x3, float y3, float width2, float height2, float width3, float height3, int mx, int my, float value2, float x7) {
        float x = x3 + width3 + 16.0F * x7;
        float y = y3 + height3 + 12.0F * x7;
        float var14 = width2 - width3 - 32.0F * x7;
        float var15 = height2 - height3 - 24.0F * x7;
        context.enableScissor((int)x, (int)y, (int)(x + var14), (int)(y + var15));
        List visibleModules = this.getVisibleModules();
        byte var17 = 12;
        boolean var18 = width2 >= 600.0F * x7;
        float width = var18 ? (var14 - var17 * x7) / 2.0F : var14;
        float var20 = y + this.Cls_425;
        float var21 = y + this.Cls_425;

        for (int i = 0; i < visibleModules.size(); i++) {
            GuiModuleAdapter visibleModules2 = (GuiModuleAdapter)visibleModules.get(i);
            boolean var24 = !var18 || var20 <= var21;
            float x2 = var24 ? x : x + width + var17 * x7;
            float y2 = var24 ? var20 : var21;
            float var27 = this.renderModuleCard(context, x2, y2, width, visibleModules2, mx, my, value2, x7);
            if (var24) {
                var20 += var27 + var17 * x7;
            } else {
                var21 += var27 + var17 * x7;
            }
        }

        float min = -(Math.max(var20, var21) - this.Cls_425 - var15);
        if (min > 0.0F) {
            min = 0.0F;
        }

        this.id_10562 = MathHelper.clamp(this.id_10562, min, 0.0F);
        this.Cls_425 = this.Cls_425 + (this.id_10562 - this.Cls_425) * 0.15F;
        this.rememberCurrentScroll();
        context.disableScissor();
    }

    private void renderThemesTab(GuiDrawContext context, float x3, float y4, float width22, float height22, float width3, float height3, int mx, int my, float value2, float x7) {
        float x = x3 + width3 + 16.0F * x7;
        float y = y4 + height3 + 12.0F * x7;
        float width = width22 - width3 - 32.0F * x7;
        float var15 = height22 - height3 - 24.0F * x7;
        float height = 22.0F * x7;
        boolean hovered = GuiHoverUtil.isHovered(mx, my, x, y, width, height);
        GuiRenderUtil.drawRoundedRect(
            context.getMatrices(),
            x,
            y,
            width,
            height,
            GuiBorderRadius.all(4.0F * x7),
            hovered ? new GuiColor(24, 24, 24, (int)(value2 * 255.0F)) : new GuiColor(18, 18, 18, (int)(value2 * 255.0F))
        );
        float width4 = GuiFonts.GUI_FONTS.getWidth("Click to create new theme!", 11.0F * x7);
        context.drawText(
            GuiFonts.GUI_FONTS.createGuiFontMetrics(11.0F * x7),
            "Click to create new theme!",
            x + (width - width4) / 2.0F,
            y + 6.0F * x7,
            new GuiColor(255, 255, 255, (int)(value2 * 255.0F))
        );
        float y2 = y + 35.0F * x7;
        float var20 = var15 - 35.0F * x7;
        float var21 = 8.0F * x7;
        float var22 = 7.0F * x7;
        float width2 = (width - var21) / 2.0F;
        float height2 = 49.0F * x7;
        List visibleThemes = this.getVisibleThemes();
        context.enableScissor((int)x, (int)y2, (int)(x + width), (int)(y2 + var20));

        for (int i = 0; i < visibleThemes.size(); i++) {
            GuiTheme visibleThemes2 = (GuiTheme)visibleThemes.get(i);
            int var28 = i % 2;
            int var29 = i / 2;
            float x2 = x + var28 * (width2 + var21);
            float y3 = y2 + this.Cls_425 + var29 * (height2 + var22);
            if (!(y3 + height2 < y2) && !(y3 > y2 + var20)) {
                this.drawThemeCard(context, visibleThemes2, x2, y3, width2, height2, value2, x7);
            }
        }

        context.disableScissor();
        int var32 = (visibleThemes.size() + 1) / 2;
        float var33 = var32 == 0 ? 0.0F : var32 * height2 + Math.max(0, var32 - 1) * var22;
        float min = Math.min(0.0F, var20 - var33);
        this.id_10562 = MathHelper.clamp(this.id_10562, min, 0.0F);
        this.Cls_425 = this.Cls_425 + (this.id_10562 - this.Cls_425) * 0.15F;
        this.rememberCurrentScroll();
        if (this.guiAnimation4.getCategoryIndex() > 0.01F) {
            this.renderThemeCreatorPanel(context, x3, y4, width22, mx, my, value2, x7);
        }
    }

    private float themePreviewWave(float value) {
        value = MathHelper.clamp(value, 0.0F, 1.0F);
        if (value < 0.28F) {
            float var5 = value / 0.28F;
            return this.cubicWavePoint(0.08F, 0.5F, 0.76F, 0.72F, var5);
        } else if (value < 0.56F) {
            float var4 = (value - 0.28F) / 0.28F;
            return this.cubicWavePoint(0.72F, 0.68F, 0.52F, 0.52F, var4);
        } else {
            float var2 = (value - 0.56F) / 0.44F;
            return this.cubicWavePoint(0.52F, 0.52F, 0.74F, 0.98F, var2);
        }
    }

    private void activateThemeColor(int var1) {
        this.id_10573 = var1;
        this.id_10574 = var1;
        this.colorPickerControl = -1;
        this.Cls_702 = false;
        int var2 = var1 == 1 ? this.rgb : this.rgb2;
        Color color = new Color(var2, true);
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), this.values2);
        Sounds.play(Sounds.sound2);
    }

    private void selectCategory(GuiCategory combat) {
        if (combat != null && combat != this.combat) {
            this.rememberCurrentScroll();
            this.combat = combat;
            this.Cls_425 = this.map.getOrDefault(combat, 0.0F);
            this.id_10562 = this.map2.getOrDefault(combat, this.Cls_425);
        }
    }

    private void renderSetting(GuiDrawContext context, float x5, float width4, float y3, GuiComponent guiComponent, int mx, int my, float value, float x7) {
        float x4 = x5 + 14.0F * x7;
        float y2 = y3 + (guiComponent instanceof GuiColorBase ? 5.0F : 4.0F) * x7;
        context.drawText(GuiFonts.GUI_FONTS3.createGuiFontMetrics(13.0F * x7), guiComponent.getName(), x4, y2, new GuiColor(255, 255, 255, (int)(value * 255.0F)));
        float var12 = 120.0F * x7;
        float height2 = 16.0F * x7;
        float x3 = x5 + width4 - 14.0F * x7 - var12;
        if (guiComponent instanceof GuiToggleBase guiToggleBase) {
            GuiAnimation guiAnimationMap3 = (GuiAnimation)this.guiAnimationMap3.get(guiComponent);
            float progress = guiAnimationMap3 != null ? guiAnimationMap3.getCategoryIndex() : (guiToggleBase.isBooleanSetting() ? 1.0F : 0.0F);
            float x = x5 + width4 - 36.0F * x7;
            float y = y3 + 2.0F * x7;
            float width = 24.0F * x7;
            float height = 15.0F * x7;
            GuiColor color = GuiColorUtil.interpolate(new GuiColor(103, 103, 103, (int)(value * 255.0F)), this.themeAccent(value * 255.0F), progress);
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(7.5F * x7), color);
            float width2 = 11.0F * x7;
            float x2 = x + 2.0F * x7 + 9.0F * x7 * progress;
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x2, y3 + 4.0F * x7, width2, width2, GuiBorderRadius.all(5.5F * x7), new GuiColor(18, 18, 18, (int)(value * 255.0F)));
        } else if (guiComponent instanceof GuiSliderBase guiSliderBase) {
            float var36 = (guiSliderBase.getSlider() - guiSliderBase.getMin()) / (guiSliderBase.getMax() - guiSliderBase.getMin());
            float width = 84.0F * x7;
            float height = 6.0F * x7;
            float y = y3 + 7.0F * x7;
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3, y, width, height, GuiBorderRadius.all(3.0F * x7), new GuiColor(34, 34, 34, (int)(value * 255.0F)));
            float var68 = width * var36;
            float width2 = MathHelper.clamp(var68 + 3.0F * x7, 0.0F, width);
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3, y, width2, height, GuiBorderRadius.all(3.0F * x7), this.themeAccent(value * 255.0F));
            float width3 = 4.0F * x7;
            float var80 = MathHelper.clamp(x3 + var68 - 1.5F * x7, x3 + width3 / 2.0F, x3 + width - width3 / 2.0F);
            GuiRenderUtil.drawRoundedRect(
                context.getMatrices(),
                var80 - width3 / 2.0F,
                y + 1.0F * x7,
                width3,
                width3,
                GuiBorderRadius.all(width3 / 2.0F),
                new GuiColor(255, 255, 255, (int)(value * 255.0F))
            );
            String text = String.format(Locale.US, "%.1f", guiSliderBase.getSlider());
            float width5 = GuiFonts.GUI_FONTS.getWidth(text, 10.0F * x7);
            context.drawText(
                GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x7), text, x5 + width4 - 14.0F * x7 - width5, y3 + 5.0F * x7, new GuiColor(255, 255, 255, (int)(value * 255.0F))
            );
        } else if (guiComponent instanceof GuiRangeComponent guiRangeComponent) {
            float var37 = (guiRangeComponent.getLowerValue() - guiRangeComponent.getMinValue()) / (guiRangeComponent.getMaxValue() - guiRangeComponent.getMinValue());
            float var47 = (guiRangeComponent.getUpperValue() - guiRangeComponent.getMinValue()) / (guiRangeComponent.getMaxValue() - guiRangeComponent.getMinValue());
            float width = 66.0F * x7;
            float height = 6.0F * x7;
            float y = y3 + 7.0F * x7;
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3, y, width, height, GuiBorderRadius.all(3.0F * x7), new GuiColor(34, 34, 34, (int)(value * 255.0F)));
            float x = Math.max(x3, x3 + width * var37 - 3.0F * x7);
            float var78 = Math.min(x3 + width, x3 + width * var47 + 3.0F * x7);
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, var78 - x, height, GuiBorderRadius.all(3.0F * x7), this.themeAccent(value * 255.0F));
            float width2 = 4.0F * x7;
            float var83 = MathHelper.clamp(x3 + width * var37 - 1.5F * x7, x3 + width2 / 2.0F, x3 + width - width2 / 2.0F);
            float var84 = MathHelper.clamp(x3 + width * var47 - 1.5F * x7, x3 + width2 / 2.0F, x3 + width - width2 / 2.0F);
            GuiRenderUtil.drawRoundedRect(
                context.getMatrices(),
                var83 - width2 / 2.0F,
                y + 1.0F * x7,
                width2,
                width2,
                GuiBorderRadius.all(width2 / 2.0F),
                new GuiColor(255, 255, 255, (int)(value * 255.0F))
            );
            GuiRenderUtil.drawRoundedRect(
                context.getMatrices(),
                var84 - width2 / 2.0F,
                y + 1.0F * x7,
                width2,
                width2,
                GuiBorderRadius.all(width2 / 2.0F),
                new GuiColor(255, 255, 255, (int)(value * 255.0F))
            );
            String text = String.format(Locale.US, "%.1f-%.1f", guiRangeComponent.getLowerValue(), guiRangeComponent.getUpperValue());
            float width3 = GuiFonts.GUI_FONTS.getWidth(text, 10.0F * x7);
            context.drawText(
                GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x7), text, x5 + width4 - 14.0F * x7 - width3, y3 + 5.0F * x7, new GuiColor(255, 255, 255, (int)(value * 255.0F))
            );
        } else if (guiComponent instanceof GuiModeBase guiModeBase) {
            float width = 110.0F * x7;
            float x = x5 + width4 - 14.0F * x7 - width;
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y3 + 2.0F * x7, width, height2, GuiBorderRadius.all(4.0F * x7), new GuiColor(32, 32, 32, (int)(value * 255.0F)));
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y3 + 2.0F * x7, width, height2, GuiBorderRadius.all(4.0F * x7), new GuiColor(22, 22, 22, (int)(value * 120.0F)));
            context.drawText(GuiFonts.GUI_FONTS3.createGuiFontMetrics(12.0F * x7), guiModeBase.getSelectedName(), x + 8.0F * x7, y3 + 5.0F * x7, new GuiColor(255, 255, 255, (int)(value * 255.0F)));
            String text = guiModeBase.isExpanded() ? "u" : "d";
            context.drawText(GuiFonts.GUI_FONTS10.createGuiFontMetrics(10.0F * x7), text, x + width - 16.0F * x7, y3 + 6.0F * x7, new GuiColor(255, 255, 255, (int)(value * 255.0F)));
            float categoryIndex = guiModeBase.getGuiAnimation2().getCategoryIndex();
            if (categoryIndex > 0.01F) {
                this.guiModeBase = guiModeBase;
                this.x = (int)x;
                this.id_6725 = (int)(y3 + 20.0F * x7);
                this.width2 = (int)width;
            }
        } else if (guiComponent instanceof GuiMultiSelectBase guiMultiSelectBase) {
            float x = x4;
            float y = y3 + 20.0F * x7;

            for (GuiMultiSelectOptionBase guiMultiSelectOptionBase : guiMultiSelectBase.getGuiMultiSelectOptionBases()) {
                boolean multiSelectOption = guiMultiSelectOptionBase.isMultiSelectOption();
                GuiColor color = multiSelectOption ? this.themeAccent(value * 255.0F) : new GuiColor(103, 103, 103, (int)(value * 255.0F));
                float width = GuiFonts.GUI_FONTS2.getWidth(guiMultiSelectOptionBase.getName(), 10.0F * x7) + 12.0F * x7;
                if (x > x4 && x + width > x5 + width4 - 14.0F * x7) {
                    x = x4;
                    y += 20.0F * x7;
                }

                GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, 16.0F * x7, GuiBorderRadius.all(4.0F * x7), color);
                context.drawText(
                    GuiFonts.GUI_FONTS2.createGuiFontMetrics(10.0F * x7), guiMultiSelectOptionBase.getName(), x + 6.0F * x7, y + 4.0F * x7, new GuiColor(255, 255, 255, (int)(value * 255.0F))
                );
                x += width + 6.0F * x7;
            }
        } else if (guiComponent instanceof GuiColorBase guiColorBase) {
            float var40 = 110.0F * x7;
            float var50 = x5 + width4 - 14.0F * x7 - var40;
            if (this.guiColorBase == guiColorBase) {
                GuiRenderUtil.drawRoundedRect(
                    context.getMatrices(),
                    var50 - 4.0F * x7,
                    y3 + 1.0F * x7,
                    var40 + 4.0F * x7,
                    22.0F * x7,
                    GuiBorderRadius.all(4.0F * x7),
                    new GuiColor(32, 32, 32, (int)(value * 255.0F))
                );
            }

            GuiColor color = new GuiColor(guiColorBase.getDefaultColor().toArgb());
            GuiRenderUtil.drawRoundedRect(
                context.getMatrices(),
                var50 + var40 - 20.0F * x7,
                y3 + 2.0F * x7,
                20.0F * x7,
                20.0F * x7,
                GuiBorderRadius.all(4.0F * x7),
                color.createColor((int)(value * 255.0F))
            );
            GuiRenderUtil.drawRoundedBorder(
                context.getMatrices(),
                var50 + var40 - 20.0F * x7,
                y3 + 2.0F * x7,
                20.0F * x7,
                20.0F * x7,
                0.6F * x7,
                GuiBorderRadius.all(4.0F * x7),
                new GuiColor(255, 255, 255, (int)(value * 75.0F))
            );
            String text = String.format("#%06X", 16777215 & guiColorBase.getDefaultColor().toArgb());
            context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(12.0F * x7), text, var50 + var40 - 85.0F * x7, y3 + 7.0F * x7, new GuiColor(103, 103, 103, (int)(value * 255.0F)));
            float moduleColorPickerProgress = this.getModuleColorPickerProgress(guiColorBase);
            if (moduleColorPickerProgress > 0.01F) {
                this.positionEmbeddedModuleColorPicker(x5, width4, y3, x7);
                this.renderHsvColorPicker(context, this.themeColorPickerX, this.themeColorPickerY, this.width3, this.values, guiColorBase.toArgb(), guiColorBase.getName(), value, x7, moduleColorPickerProgress);
            }
        } else if (guiComponent instanceof GuiTextFieldBase guiTextFieldBase) {
            float width = 110.0F * x7;
            float x = x5 + width4 - 14.0F * x7 - width;
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y3 + 2.0F * x7, width, height2, GuiBorderRadius.all(4.0F * x7), this.themeAccent(value * 255.0F));
            context.drawText(GuiFonts.GUI_FONTS3.createGuiFontMetrics(12.0F * x7), "Configure...", x + 8.0F * x7, y3 + 5.0F * x7, new GuiColor(255, 255, 255, (int)(value * 255.0F)));
        } else if (guiComponent instanceof GuiBindBase guiBindBase) {
            String text = guiBindBase.getKeyName();
            if (text == null || text.isEmpty() || text.equalsIgnoreCase("none")) {
                text = "NONE";
            }

            text = text.toUpperCase();
            if (this.guiBindBase == guiBindBase) {
                text = this.animatedSearchDots();
            }

            float width2 = GuiFonts.GUI_FONTS.getWidth(text, 12.0F * x7);
            float width = Math.max(36.0F * x7, width2 + 12.0F * x7);
            float x = x5 + width4 - 14.0F * x7 - width;
            GuiColor color = this.guiBindBase == guiBindBase ? this.themeAccent(value * 255.0F) : new GuiColor(59, 59, 59, (int)(value * 255.0F));
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y3 + 2.0F * x7, width, 18.0F * x7, GuiBorderRadius.all(4.0F * x7), color);
            context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(12.0F * x7), text, x + (width - width2) / 2.0F, y3 + 5.0F * x7, new GuiColor(255, 255, 255, (int)(value * 255.0F)));
        } else if (guiComponent instanceof GuiTextComponent guiTextComponent) {
            String text = guiTextComponent.getSettingText();
            boolean var53 = this.guiTextComponent == guiTextComponent;
            if (var53) {
                text = text + this.animatedSearchDots();
            }

            float width = 120.0F * x7;
            float x = x5 + width4 - 14.0F * x7 - width;
            text = this.fitTextFromEnd(text, GuiFonts.GUI_FONTS2, 12.0F * x7, width - 16.0F * x7);
            GuiColor color = var53 ? this.themeAccent(value * 255.0F) : new GuiColor(44, 44, 44, (int)(value * 255.0F));
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y3 + 2.0F * x7, width, 18.0F * x7, GuiBorderRadius.all(4.0F * x7), color);
            context.drawText(GuiFonts.GUI_FONTS2.createGuiFontMetrics(12.0F * x7), text, x + 8.0F * x7, y3 + 5.0F * x7, new GuiColor(255, 255, 255, (int)(value * 255.0F)));
        }
    }

    private String ellipsizeEnd(String text, GuiFont guiFonts, float size, float var4) {
        if (text != null && !text.isEmpty() && !(var4 <= 0.0F)) {
            if (guiFonts.getWidth(text, size) <= var4) {
                return text;
            }

            String text2 = "...";
            float width = guiFonts.getWidth(text2, size);
            if (width > var4) {
                return "";
            }

            int var7 = 0;
            int textLength = text.length();

            while (var7 < textLength) {
                int var9 = var7 + textLength + 1 >>> 1;
                if (guiFonts.getWidth(text.substring(0, var9), size) + width <= var4) {
                    var7 = var9;
                } else {
                    textLength = var9 - 1;
                }
            }

            return text.substring(0, var7) + text2;
        } else {
            return "";
        }
    }

    private float getSettingHeight(GuiComponent guiComponent, float var2) {
        if (guiComponent instanceof GuiColorBase guiColorBase) {
            return 24.0F + 126.0F * this.getModuleColorPickerProgress(guiColorBase);
        } else if (!(guiComponent instanceof GuiMultiSelectBase guiMultiSelectBase)) {
            return 24.0F;
        } else {
            int var4 = 1;
            float var5 = 0.0F;
            float var6 = Math.max(40.0F, var2 - 28.0F);

            for (GuiMultiSelectOptionBase guiMultiSelectOptionBase : guiMultiSelectBase.getGuiMultiSelectOptionBases()) {
                float var9 = GuiFonts.GUI_FONTS2.getWidth(guiMultiSelectOptionBase.getName(), 10.0F) + 12.0F;
                float var10 = var5 == 0.0F ? var9 : var5 + 6.0F + var9;
                if (var5 > 0.0F && var10 > var6) {
                    var4++;
                    var5 = var9;
                } else {
                    var5 = var10;
                }
            }

            return 20.0F + var4 * 20.0F;
        }
    }

    private String fitTextFromEnd(String text, GuiFont guiFonts, float size, float var4) {
        if (text != null && !text.isEmpty() && !(var4 <= 0.0F)) {
            if (guiFonts.getWidth(text, size) <= var4) {
                return text;
            }

            String text2 = "...";
            float width = guiFonts.getWidth(text2, size);
            if (width > var4) {
                return "";
            }

            int var7 = 0;
            int textLength = text.length();

            while (var7 < textLength) {
                int var9 = var7 + textLength + 1 >>> 1;
                String text3 = text.substring(text.length() - var9);
                if (width + guiFonts.getWidth(text3, size) <= var4) {
                    var7 = var9;
                } else {
                    textLength = var9 - 1;
                }
            }

            return text2 + text.substring(text.length() - var7);
        } else {
            return "";
        }
    }

    private void renderConfigsTab(
        GuiDrawContext context, float x8, float y7, float width22, float height22, float width32, float height32, int mx, int my, float value2, float x72
    ) {
        float x = x8 + width32 + 16.0F * x72;
        float y = y7 + height32 + 12.0F * x72;
        float var14 = width22 - width32 - 32.0F * x72;
        float var15 = height22 - height32 - 24.0F * x72;
        float x6 = x + var14 - 150.0F * x72;
        float width2 = 68.0F * x72;
        float x2 = x + (var14 - width2) / 2.0F;
        float width = x2 - x - 8.0F * x72;
        float height = 34.0F * x72;
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(6.0F * x72), new GuiColor(18, 18, 18, (int)(value2 * 255.0F)));
        context.drawText(GuiFonts.GUI_FONTS12.createGuiFontMetrics(12.0F * x72), "\uf002", x + 10.0F * x72, y + 11.0F * x72, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
        String text2 = this.id_1348.isEmpty()
            ? (this.id_10566 ? "Search" + this.animatedSearchDots() : "Search...")
            : this.id_1348 + (this.id_10566 ? this.animatedSearchDots() : "");
        text2 = this.fitTextFromEnd(text2, GuiFonts.GUI_FONTS2, 12.0F * x72, width - 40.0F * x72);
        GuiColor color3 = this.id_1348.isEmpty() && !this.id_10566 ? new GuiColor(103, 103, 103, (int)(value2 * 255.0F)) : new GuiColor(255, 255, 255, (int)(value2 * 255.0F));
        context.drawText(GuiFonts.GUI_FONTS2.createGuiFontMetrics(12.0F * x72), text2, x + 28.0F * x72, y + 11.0F * x72, color3);
        boolean hovered = GuiHoverUtil.isHovered(mx, my, x2, y, width2, height);
        GuiRenderUtil.drawRoundedRect(
            context.getMatrices(),
            x2,
            y,
            width2,
            height,
            GuiBorderRadius.all(6.0F * x72),
            hovered ? this.themeAccent(value2 * 255.0F) : new GuiColor(18, 18, 18, (int)(value2 * 255.0F))
        );
        float width6 = GuiFonts.GUI_FONTS.getWidth("Themes", 11.0F * x72);
        context.drawText(
            GuiFonts.GUI_FONTS.createGuiFontMetrics(11.0F * x72), "Themes", x2 + (width2 - width6) / 2.0F, y + 11.0F * x72, new GuiColor(255, 255, 255, (int)(value2 * 255.0F))
        );

        for (int i = 0; i < 4; i++) {
            float x3 = x6 + i * 40.0F * x72;
            boolean hovered2 = GuiHoverUtil.isHovered(mx, my, x3, y, 34.0F * x72, 34.0F * x72);
            GuiColor color2 = hovered2 ? this.themeAccent(value2 * 255.0F) : new GuiColor(18, 18, 18, (int)(value2 * 255.0F));
            GuiColor color = new GuiColor(255, 255, 255, (int)(value2 * 255.0F));
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3, y, 34.0F * x72, 34.0F * x72, GuiBorderRadius.all(6.0F * x72), color2);
            String text = "";
            if (i == 0) {
                text = "\ue31f";
            } else if (i == 1) {
                text = "\ue247";
            } else if (i == 2) {
                text = "\ue423";
            } else if (i == 3) {
                text = "\ue0dd";
            }

            float size = 14.0F * x72;
            float width3 = GuiFonts.GUI_FONTS4.getWidth(text, size);
            float x4 = x3 + 34.0F * x72 / 2.0F - width3 / 2.0F + 1.0F * x72;
            float y2 = y + 15.0F * x72;
            context.drawText(GuiFonts.GUI_FONTS4.createGuiFontMetrics(size), text, x4, y2, color);
        }

        ArrayList<String> strings = new ArrayList<>(ConfigManager.getInstance().getStrings());
        if (!this.id_1348.isEmpty()) {
            strings.removeIf(this::lambdaRenderConfigsTab8);
        }

        strings.sort(this::lambdaRenderConfigsTab9);
        float y5 = y + 46.0F * x72;
        float var64 = var15 - 46.0F * x72;
        context.enableScissor((int)x, (int)y5, (int)(x + var14), (int)(y5 + var64));
        byte var65 = 13;
        boolean var66 = width22 >= 600.0F * x72;
        float width3 = var66 ? (var14 - var65 * x72) / 2.0F : var14;
        float height2 = 64.0F * x72;
        float var69 = y5 + this.Cls_425;
        float var70 = y5 + this.Cls_425;
        String name2 = ConfigManager.getInstance().getName();

        for (int i = 0; i < strings.size(); i++) {
            String name = (String)strings.get(i);
            boolean var37 = !var66 || var69 <= var70;
            float x3 = var37 ? x : x + width3 + var65 * x72;
            float y2 = var37 ? var69 : var70;
            if (y2 + height2 >= y5 && y2 <= y5 + var64) {
                boolean var40 = name.equalsIgnoreCase(name2);
                boolean hovered2 = GuiHoverUtil.isHovered(mx, my, x3, y2, width3, height2);
                GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3, y2, width3, height2, GuiBorderRadius.all(8.0F * x72), new GuiColor(18, 18, 18, (int)(value2 * 255.0F)));
                if (!var40 && hovered2) {
                    GuiRenderUtil.drawRoundedBorder(context.getMatrices(), x3, y2, width3, height2, 0.75F * x72, GuiBorderRadius.all(8.0F * x72), new GuiColor(112, 112, 112, (int)(value2 * 140.0F)));
                }

                float width5 = 44.0F * x72;
                float x7 = x3 + 10.0F * x72;
                float y6 = y2 + 10.0F * x72;
                WorldSessionInfo worldSessionInfo = ConfigManager.getInstance().computeWorldSessionInfo(name);
                this.drawConfigServerIcon(context, x7, y6, width5, worldSessionInfo, value2, x72);
                String text = this.ellipsizeEnd(name, GuiFonts.GUI_FONTS, 14.0F * x72, width3 - 96.0F * x72);
                context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(14.0F * x72), text, x3 + 64.0F * x72, y2 + 10.0F * x72, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
                String text3 = new SimpleDateFormat("dd.MM.yyyy").format(new Date(worldSessionInfo.createdAt()));
                context.drawText(GuiFonts.GUI_FONTS2.createGuiFontMetrics(9.0F * x72), text3, x3 + 64.0F * x72, y2 + 26.0F * x72, new GuiColor(103, 103, 103, (int)(value2 * 255.0F)));
                String[] parts = new String[]{"\ue45a", "\ue51f", "\ue666"};

                for (int j = 0; j < 3; j++) {
                    float x4 = x3 + 64.0F * x72 + j * 24.0F * x72;
                    float y3 = y2 + 42.0F * x72;
                    float width4 = 18.0F * x72;
                    float height3 = 14.0F * x72;
                    boolean hovered3 = GuiHoverUtil.isHovered(mx, my, x4, y3, width4, height3);
                    GuiColor color2 = hovered3 ? this.themeAccent(value2 * 255.0F) : new GuiColor(48, 48, 48, (int)(value2 * 255.0F));
                    GuiRenderUtil.drawRoundedRect(context.getMatrices(), x4, y3, width4, height3, GuiBorderRadius.all(3.0F * x72), color2);
                    GuiColor color = new GuiColor(255, 255, 255, (int)(value2 * 255.0F));
                    float size = 10.0F * x72;
                    float width7 = GuiFonts.GUI_FONTS4.getWidth(parts[j], size);
                    float x5 = x4 + width4 / 2.0F - width7 / 2.0F + 0.8F * x72;
                    float y4 = y3 + 5.5F * x72;
                    context.drawText(GuiFonts.GUI_FONTS4.createGuiFontMetrics(size), parts[j], x5, y4, color);
                }

                float width4 = 12.0F * x72;
                float x4 = x3 + width3 - 20.0F * x72;
                float y3 = y2 + 10.0F * x72;
                GuiColor color = var40 ? this.themeAccent(value2 * 255.0F).id_5178(0.22F) : new GuiColor(48, 48, 48, (int)(value2 * 255.0F));
                GuiColor color2 = var40 ? this.themeAccent(value2 * 255.0F) : new GuiColor(117, 117, 117, (int)(value2 * 255.0F));
                GuiRenderUtil.drawRoundedRect(context.getMatrices(), x4, y3, width4, width4, GuiBorderRadius.all(width4 / 2.0F), color);
                GuiRenderUtil.drawRoundedRect(
                    context.getMatrices(),
                    x4 + 2.0F * x72,
                    y3 + 2.0F * x72,
                    width4 - 4.0F * x72,
                    width4 - 4.0F * x72,
                    GuiBorderRadius.all((width4 - 4.0F * x72) / 2.0F),
                    color2
                );
            }

            if (var37) {
                var69 += height2 + var65 * x72;
            } else {
                var70 += height2 + var65 * x72;
            }
        }

        float min = -(Math.max(var69, var70) - this.Cls_425 - var64 - y5);
        if (min > 0.0F) {
            min = 0.0F;
        }

        this.id_10562 = MathHelper.clamp(this.id_10562, min, 0.0F);
        this.Cls_425 = this.Cls_425 + (this.id_10562 - this.Cls_425) * 0.15F;
        this.rememberCurrentScroll();
        context.disableScissor();
        if (this.id_10567) {
            float width4 = 108.0F * x72;
            float height3 = 80.0F * x72;
            float x3 = x6 + 120.0F * x72 - width4 + 34.0F * x72;
            float y2 = y + 38.0F * x72;
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3, y2, width4, height3, GuiBorderRadius.all(6.0F * x72), new GuiColor(21, 21, 21, (int)(value2 * 255.0F)));
            String[] parts = new String[]{"Sort for A-Z", "Sort for Z-A", "Sort for Oldest", "Sort for Newest"};

            for (int i = 0; i < 4; i++) {
                boolean var87 = this.i == i;
                float y3 = y2 + (4.0F + i * 17.0F) * x72;
                if (var87) {
                    GuiRenderUtil.drawRoundedRect(
                        context.getMatrices(), x3 + 3.0F * x72, y3, 102.0F * x72, 17.0F * x72, GuiBorderRadius.all(4.0F * x72), this.themeAccent(value2 * 255.0F)
                    );
                }

                GuiColor color = var87 ? new GuiColor(255, 255, 255, (int)(value2 * 255.0F)) : new GuiColor(180, 180, 180, (int)(value2 * 255.0F));
                context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(12.0F * x72), parts[i], x3 + 8.0F * x72, y3 + 4.0F * x72, color);
            }
        }

        if (this.id_10569) {
            float width4 = 110.0F * x72;
            float height3 = 57.0F * x72;
            float x3 = x6;
            float y2 = y + 38.0F * x72;
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3, y2, width4, height3, GuiBorderRadius.all(6.0F * x72), new GuiColor(21, 21, 21, (int)(value2 * 255.0F)));
            float y3 = y2 + 10.0F * x72;
            GuiRenderUtil.drawRoundedRect(
                context.getMatrices(),
                x3 + 8.0F * x72,
                y3,
                94.0F * x72,
                19.0F * x72,
                GuiBorderRadius.all(4.0F * x72),
                new GuiColor(27, 27, 27, (int)(value2 * 255.0F))
            );
            if (this.Cls_736.isEmpty() && !this.id_10570) {
                context.drawText(
                    GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x72), "Enter Name...", x3 + 12.0F * x72, y3 + 5.0F * x72, new GuiColor(103, 103, 103, (int)(value2 * 255.0F))
                );
            } else {
                String text = this.Cls_736 + (this.id_10570 ? this.animatedSearchDots() : "");
                text = this.fitTextFromEnd(text, GuiFonts.GUI_FONTS, 10.0F * x72, 86.0F * x72);
                context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x72), text, x3 + 12.0F * x72, y3 + 5.0F * x72, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
            }

            float y4 = y2 + 35.0F * x72;
            boolean hovered2 = GuiHoverUtil.isHovered(mx, my, x3 + 8.0F * x72, y4, 94.0F * x72, 13.0F * x72);
            GuiColor color = hovered2 ? this.themeAccent(value2 * 255.0F) : new GuiColor(27, 27, 27, (int)(value2 * 255.0F));
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3 + 8.0F * x72, y4, 94.0F * x72, 13.0F * x72, GuiBorderRadius.all(3.0F * x72), color);
            context.drawText(GuiFonts.GUI_FONTS10.createGuiFontMetrics(8.0F * x72), "s", x3 + 18.0F * x72, y4 + 3.0F * x72, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
            context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x72), "Confirm", x3 + 32.0F * x72, y4 + 3.0F * x72, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
        }
    }

    private String formatThemeColor(int rgb) {
        return String.format(Locale.ROOT, "#%06X", rgb & 16777215);
    }

    private void deleteTheme(GuiTheme visibleThemes) {
        if (visibleThemes != null && !this.isBuiltInTheme(visibleThemes.getName())) {
            String name = visibleThemes.getName();
            GuiThemeProvider themeManager = GuiClient.getInstance().getThemeManager();
            GuiTheme guiTheme = themeManager.getGuiTheme();
            boolean var5 = guiTheme != null && guiTheme.getName().equalsIgnoreCase(name);
            CustomThemeStorage customThemeStorage = CustomThemeStorage.getInstance();
            boolean var7 = customThemeStorage.id_3886(name);
            boolean var8 = GuiThemeManager.getInstance().getGuiThemeCards().removeIf(t -> ModernClickGuiScreen.lambdaDeleteTheme7(name, t));
            if (!var7 && !var8) {
                Moondlc.LOGGER.warn("Could not remove theme '{}' because it was not found", name);
            } else {
                if (!var7) {
                    Moondlc.LOGGER.warn("Theme '{}' was removed from the UI, but its file could not be deleted", name);
                }

                if (var5) {
                    GuiThemeManager guiThemeManager = GuiThemeManager.getInstance();
                    guiThemeManager.setMoondlcTheme2(guiThemeManager.getMoondlcTheme());
                    guiThemeManager.save(true);
                }

                themeManager.reloadThemes();
                if (var5) {
                    themeManager.selectTheme(themeManager.getMoonDLCTheme());
                }

                Sounds.play(Sounds.sound5);
            }
        }
    }

    private void drawThemeCard(GuiDrawContext context, GuiTheme visibleThemes2, float x, float y, float width, float height, float value2, float x7) {
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(4.0F * x7), new GuiColor(18, 18, 18, (int)(value2 * 255.0F)));
        String text = this.ellipsizeEnd(visibleThemes2.getName(), GuiFonts.GUI_FONTS, 11.0F * x7, width - 20.0F * x7);
        context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(11.0F * x7), text, x + 10.0F * x7, y + 4.5F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
        String text2 = this.formatThemeColor(visibleThemes2.getRgb()) + " - " + this.formatThemeColor(visibleThemes2.getRgb2());
        context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(7.75F * x7), text2, x + 10.0F * x7, y + 15.0F * x7, new GuiColor(103, 103, 103, (int)(value2 * 255.0F)));
        float var11 = x + 10.0F * x7;
        float var12 = y + 23.5F * x7;
        float var13 = width - 20.0F * x7;
        float var14 = height - 28.0F * x7;
        this.drawThemeWave(context, var11, var12, var13, var14, visibleThemes2.getRgb(), visibleThemes2.getRgb2(), value2, x7);
    }

    private boolean hasVisibleSettings(GuiModuleAdapter visibleModules2) {
        for (GuiComponent guiComponent : visibleModules2.getSettings()) {
            if (guiComponent.isSupplier()) {
                return true;
            }
        }

        return false;
    }

    private static float getColorPickerHueY(float y, float x7) {
        return y + 99.0F * x7;
    }

    private float cubicWavePoint(float var1, float var2, float var3, float var4, float var5) {
        float var6 = 1.0F - var5;
        return var6 * var6 * var6 * var1 + 3.0F * var6 * var6 * var5 * var2 + 3.0F * var6 * var5 * var5 * var3 + var5 * var5 * var5 * var4;
    }

    private String uniqueThemeName(String text) {
        String text2 = text.isBlank() ? "Custom" : text;
        HashSet set = new HashSet();

        for (GuiTheme guiTheme : GuiClient.getInstance().getThemeManager().getGuiThemes()) {
            set.add(guiTheme.getName().toLowerCase(Locale.ROOT));
        }

        String text3 = text2;
        int var7 = 2;

        while (set.contains(text3.toLowerCase(Locale.ROOT))) {
            text3 = text2 + " " + var7++;
        }

        return text3;
    }

    private void playTypingSound(char var1) {
        if (var1 == ' ') {
            Sounds.play(0.8F);
        } else {
            int var2 = Math.floorMod(Character.toLowerCase(var1) * '%', 401);
            Sounds.play(0.8F + var2 / 1000.0F);
        }
    }

    private void renderFriendsTab(
        GuiDrawContext context, float x4, float y4, float width2, float height2, float width3, float height3, int mx, int my, float value2, float x7
    ) {
        float x2 = x4 + width3 + 16.0F * x7;
        float y3 = y4 + height3 + 12.0F * x7;
        float var14 = width2 - width3 - 32.0F * x7;
        float var15 = height2 - height3 - 24.0F * x7;
        List unmodifiableList = Moondlc.getInstance().getFriendManager().unmodifiableList();
        float y2 = y3;
        float var18 = var15;
        if (unmodifiableList.isEmpty()) {
            float var19 = x2 + var14 / 2.0F;
            float var20 = y3 + var15 / 2.0F - 10.0F * x7;
            float width = GuiFonts.GUI_FONTS10.getWidth("2", 32.0F * x7);
            context.drawText(GuiFonts.GUI_FONTS10.createGuiFontMetrics(32.0F * x7), "2", var19 - width / 2.0F, var20 - 25.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
            String text = "No friends.";
            float width4 = GuiFonts.GUI_FONTS11.getWidth(text, 20.0F * x7);
            context.drawText(GuiFonts.GUI_FONTS11.createGuiFontMetrics(20.0F * x7), text, var19 - width4 / 2.0F, var20 + 12.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
            String text2 = "You don't have any friends right now! Click to add.";
            float width5 = GuiFonts.GUI_FONTS2.getWidth(text2, 11.0F * x7);
            context.drawText(GuiFonts.GUI_FONTS2.createGuiFontMetrics(11.0F * x7), text2, var19 - width5 / 2.0F, var20 + 38.0F * x7, new GuiColor(130, 130, 130, (int)(value2 * 255.0F)));
        } else {
            context.enableScissor((int)x2, (int)y2, (int)(x2 + var14), (int)(y2 + var18));
            float width = (var14 - 12.0F * x7) / 2.0F;
            float height = 32.0F * x7;
            float var38 = 12.0F * x7;
            float var39 = 8.0F * x7;
            float var40 = y2 + this.Cls_425;

            for (int i = 0; i < unmodifiableList.size(); i++) {
                String text = (String)unmodifiableList.get(i);
                int var26 = i % 2;
                int var27 = i / 2;
                float x = x2 + var26 * (width + var38);
                float y = var40 + var27 * (height + var39);
                if (!(y + height < y2) && !(y > y2 + var18)) {
                    boolean hovered = GuiHoverUtil.isHovered(mx, my, x, y, width, height);
                    GuiColor color = hovered ? new GuiColor(24, 24, 26, (int)(value2 * 255.0F)) : new GuiColor(18, 18, 19, (int)(value2 * 255.0F));
                    GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(6.0F * x7), color);
                    GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(6.0F * x7), new GuiColor(35, 35, 38, (int)(value2 * 100.0F)));
                    float width4 = 20.0F * x7;
                    float x5 = x + 6.0F * x7;
                    float y5 = y + (height - width4) / 2.0F;
                    this.drawPlayerHead(context, text, x5, y5, width4);
                    float x3 = x + 32.0F * x7;
                    context.drawText(
                        GuiFonts.GUI_FONTS.createGuiFontMetrics(11.5F * x7), text, x3, y + (height - 11.5F * x7) / 2.0F, new GuiColor(255, 255, 255, (int)(value2 * 255.0F))
                    );
                }
            }

            int var42 = (unmodifiableList.size() + 1) / 2;
            float var44 = var42 * height + Math.max(0, var42 - 1) * var39;
            float min = Math.min(0.0F, var18 - var44);
            this.id_10562 = MathHelper.clamp(this.id_10562, min, 0.0F);
            this.Cls_425 = this.Cls_425 + (this.id_10562 - this.Cls_425) * 0.15F;
            context.disableScissor();
        }
    }

    private GuiColor themeAccent(float value) {
        float alpha = MathHelper.clamp(value, 0.0F, 255.0F);
        return this.color.withAlpha(alpha);
    }

    private String animatedSearchDots() {
        int var1 = (int)(System.currentTimeMillis() / 220L % 4L);
        return ".".repeat(var1);
    }

    private void renderBlockPicker(GuiDrawContext context, float x5, float y6, float height3, int mx, int my, float value2, float x3) {
        float categoryIndex = this.guiAnimation6.getCategoryIndex();
        if (!(categoryIndex < 0.01F) && this.guiTextFieldBase != null) {
            float width = 236.0F * x3;
            float height = 312.0F * x3;
            float x = x5 - (width + 10.0F * x3) * categoryIndex;
            float y = y6 + height3 + 10.0F * x3;
            GuiRenderUtil.addQuad(context.getMatrices(), x, y, width, height, 27.0F * value2 * categoryIndex * x3, GuiBorderRadius.all(27.0F * x3), new GuiColor(255, 255, 255, value2 * 255.0F));
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(27.0F * x3), new GuiColor(0, 0, 0, (int)(value2 * categoryIndex * 0.85F * 255.0F)));
            float x2 = x + 8.0F * x3;
            float y2 = y + 8.0F * x3;
            float width2 = width - 16.0F * x3;
            float height2 = height - 16.0F * x3;
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x2, y2, width2, height2, GuiBorderRadius.all(15.0F * x3), new GuiColor(18, 18, 18, (int)(value2 * 255.0F)));
            float y3 = y2 + 8.0F * x3;
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x2 + 8.0F * x3, y3, width2 - 16.0F * x3, 20.0F * x3, GuiBorderRadius.all(4.0F * x3), this.themeAccent(value2 * 255.0F));
            context.drawText(GuiFonts.GUI_FONTS12.createGuiFontMetrics(10.0F * x3), "\uf002", x2 + 14.0F * x3, y3 + 5.0F * x3, new GuiColor(255, 255, 255, (int)(value2 * 180.0F)));
            String text = this.id_10576.isEmpty()
                ? (this.id_8695 ? "Search" + this.animatedSearchDots() : "Search...")
                : this.id_10576 + (this.id_8695 ? this.animatedSearchDots() : "");
            text = this.fitTextFromEnd(text, GuiFonts.GUI_FONTS, 12.0F * x3, width2 - 48.0F * x3);
            context.drawText(
                GuiFonts.GUI_FONTS.createGuiFontMetrics(12.0F * x3),
                text,
                x2 + 28.0F * x3,
                y3 + 4.0F * x3,
                new GuiColor(255, 255, 255, (int)(value2 * (this.id_10576.isEmpty() ? 180.0F : 255.0F)))
            );
            float y5 = y3 + 28.0F * x3;
            float var21 = height2 - 45.0F * x3;
            context.enableScissor((int)x2, (int)y5, (int)(x2 + width2), (int)(y5 + var21));
            float min = -(this.list.size() * 26.0F * x3 - var21);
            if (min > 0.0F) {
                min = 0.0F;
            }

            this.id_0566 = MathHelper.clamp(this.id_0566, min, 0.0F);
            this.id_5310 = this.id_5310 + (this.id_0566 - this.id_5310) * 0.15F;
            GuiDrawContext context2 = context;

            for (int i = 0; i < this.list.size(); i++) {
                Block item = (Block)this.list.get(i);
                float y4 = y5 + i * 26.0F * x3 + this.id_5310;
                if (!(y4 + 22.0F * x3 < y5) && !(y4 > y5 + var21)) {
                    boolean var27 = this.guiTextFieldBase.id_2719(item);
                    GuiColor color = var27 ? new GuiColor(32, 32, 32, (int)(value2 * 255.0F)) : new GuiColor(24, 24, 24, (int)(value2 * 80.0F));
                    GuiRenderUtil.drawRoundedRect(context.getMatrices(), x2 + 8.0F * x3, y4, width2 - 16.0F * x3, 22.0F * x3, GuiBorderRadius.all(4.0F * x3), color);
                    ItemStack stack = new ItemStack(item);
                    context.getMatrices().push();
                    context.getMatrices().translate(x2 + 12.0F * x3, y4 + 3.0F * x3, 0.0F);
                    context.getMatrices().scale(x3, x3, 1.0F);
                    context2.drawItem(stack, 0, 0);
                    context.getMatrices().pop();
                    String text2 = item.getName().getString();
                    context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(12.0F * x3), text2, x2 + 34.0F * x3, y4 + 6.0F * x3, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
                    float x4 = x2 + width2 - 24.0F * x3;
                    GuiColor color2 = var27 ? this.themeAccent(value2 * 255.0F) : new GuiColor(117, 117, 117, (int)(value2 * 255.0F));
                    GuiRenderUtil.drawRoundedRect(context.getMatrices(), x4, y4 + 3.0F * x3, 16.0F * x3, 16.0F * x3, GuiBorderRadius.all(4.0F * x3), color2);
                    String text3 = var27 ? "s" : "x";
                    context.drawText(GuiFonts.GUI_FONTS10.createGuiFontMetrics(8.0F * x3), text3, x4 + 4.0F * x3, y4 + 8.0F * x3, new GuiColor(255, 255, 255, (int)(value2 * 255.0F)));
                }
            }

            context.disableScissor();
        }
    }

    private float renderModuleCard(GuiDrawContext context, float x, float y, float width, GuiModuleAdapter visibleModules2, int mx, int my, float value2, float x7) {
        GuiAnimation guiAnimationMap = (GuiAnimation)this.guiAnimationMap.get(visibleModules2);
        float categoryIndex = guiAnimationMap.getCategoryIndex();
        float var12 = 0.0F;
        if (categoryIndex > 0.01F) {
            for (GuiComponent guiComponent : visibleModules2.getSettings()) {
                if (guiComponent.isSupplier()) {
                    var12 += (this.getSettingHeight(guiComponent, width / x7) + 12.0F) * x7;
                }
            }

            if (var12 > 0.0F) {
                var12 += 8.0F * x7;
            }
        }

        float var37 = 50.0F * x7;
        float height = var37 + var12 * categoryIndex;
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(10.0F * x7), new GuiColor(18, 18, 19, (int)(value2 * 255.0F)));
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(10.0F * x7), new GuiColor(33, 33, 33, (int)(value2 * 60.0F)));
        GuiColor color2 = visibleModules2.isEnabled() ? new GuiColor(255, 255, 255, (int)(value2 * 255.0F)) : new GuiColor(200, 200, 200, (int)(value2 * 255.0F));
        context.drawText(GuiFonts.GUI_FONTS3.createGuiFontMetrics(15.0F * x7), visibleModules2.getName(), x + 14.0F * x7, y + 11.0F * x7, color2);
        String text2 = I18n.translate(visibleModules2.getInfo().description(), new Object[0]);
        if (text2.startsWith("modules.description") || text2.contains("modules.description")) {
            text2 = "No description available.";
        }

        boolean var17 = visibleModules2 == this.visibleModules22 && System.currentTimeMillis() < this.id_6702;
        if (var17) {
            text2 = "No settings available";
        }

        String text = this.formatBindName(visibleModules2.getKeyCode());
        if (this.visibleModules2 == visibleModules2 && this.guiBindBase == null) {
            text = this.animatedSearchDots();
        }

        float width5 = GuiFonts.GUI_FONTS.getWidth(text, 11.0F * x7);
        float width2 = Math.max(32.0F * x7, width5 + 10.0F * x7);
        float height2 = 18.0F * x7;
        float x2 = x + width - 14.0F * x7 - 24.0F * x7 - 8.0F * x7 - width2;
        float y2 = y + 16.0F * x7;
        float var24 = Math.max(0.0F, x2 - x - 22.0F * x7);
        text2 = this.ellipsizeEnd(text2, GuiFonts.GUI_FONTS2, 10.0F * x7, var24);
        context.drawText(
            GuiFonts.GUI_FONTS2.createGuiFontMetrics(10.0F * x7),
            text2,
            x + 14.0F * x7,
            y + 28.0F * x7,
            var17 ? this.themeAccent(value2 * 255.0F) : new GuiColor(103, 103, 103, (int)(value2 * 255.0F))
        );
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x2, y2, width2, height2, GuiBorderRadius.all(4.0F * x7), new GuiColor(217, 217, 217, (int)(value2 * 255.0F)));
        context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(11.0F * x7), text, x2 + (width2 - width5) / 2.0F, y2 + 4.0F * x7, new GuiColor(0, 0, 0, (int)(value2 * 255.0F)));
        float x3 = x + width - 36.0F * x7;
        float y3 = y + 17.0F * x7;
        float width3 = 24.0F * x7;
        float height3 = 15.0F * x7;
        GuiAnimation guiAnimationMap2 = (GuiAnimation)this.guiAnimationMap2.get(visibleModules2);
        float progress = guiAnimationMap2 != null ? guiAnimationMap2.getCategoryIndex() : (visibleModules2.isEnabled() ? 1.0F : 0.0F);
        GuiColor color = GuiColorUtil.interpolate(new GuiColor(103, 103, 103, (int)(value2 * 255.0F)), this.themeAccent(value2 * 255.0F), progress);
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x3, y3, width3, height3, GuiBorderRadius.all(7.5F * x7), color);
        float width4 = 11.0F * x7;
        float x4 = x3 + 2.0F * x7 + 9.0F * x7 * progress;
        GuiRenderUtil.drawRoundedRect(context.getMatrices(), x4, y3 + 2.0F * x7, width4, width4, GuiBorderRadius.all(5.5F * x7), new GuiColor(18, 18, 18, (int)(value2 * 255.0F)));
        if (categoryIndex > 0.01F) {
            context.enableScissor((int)x, (int)(y + var37), (int)(x + width), (int)(y + height));
            float y4 = y + var37 + 4.0F * x7;
            GuiRenderUtil.drawRoundedRect(
                context.getMatrices(),
                x + 14.0F * x7,
                y + var37 - 1.0F * x7,
                width - 28.0F * x7,
                1.0F * x7,
                GuiBorderRadius.borderRadius,
                new GuiColor(33, 33, 33, (int)(value2 * 255.0F * categoryIndex))
            );

            for (GuiComponent guiComponent : visibleModules2.getSettings()) {
                if (guiComponent.isSupplier()) {
                    this.renderSetting(context, x, width, y4, guiComponent, mx, my, value2 * categoryIndex, x7);
                    y4 += (this.getSettingHeight(guiComponent, width / x7) + 12.0F) * x7;
                }
            }

            context.disableScissor();
        }

        return height;
    }

    private List getVisibleThemes() {
        String text = this.id_10564.trim().toLowerCase(Locale.ROOT);
        List<GuiTheme> guiThemes = GuiClient.getInstance().getThemeManager().getGuiThemes();
        if (!text.isEmpty()) {
            guiThemes.removeIf(t -> ModernClickGuiScreen.lambdaGetVisibleThemes6(text, t));
        }

        return guiThemes;
    }

    private void drawPlayerHead(GuiDrawContext context, String text, float x, float y, float width) {
        OtherClientPlayerEntity orCreatePreviewPlayer = this.getOrCreatePreviewPlayer(text);
        if (orCreatePreviewPlayer != null) {
            try {
                RenderHelpers.textureQuadRenderer.drawPlayer(context.getMatrices(), orCreatePreviewPlayer, x, y, width, width, 0.0F, 4.0F, Color.WHITE);
            } catch (Exception exception) {
            }
        }
    }

    private void renderSidebarTabs(GuiDrawContext context, float min, float y3, float height2, float width3, float height3, int value, int value2, float value22, float x7) {
        float min2 = y3 + height3 + 18.0F * x7;
        context.drawText(GuiFonts.GUI_FONTS11.createGuiFontMetrics(9.0F * x7), "FEATURES", min + 12.0F * x7, min2, new GuiColor(103, 103, 103, (int)(value22 * 255.0F)));
        min2 += 14.0F * x7;
        float categoryIndex = this.guiAnimation2.getCategoryIndex();
        float y;
        if (categoryIndex <= 4.0F) {
            y = y3 + height3 + 32.0F * x7 + categoryIndex * 32.0F * x7;
        } else {
            y = y3 + height2 - 136.0F * x7 + (categoryIndex - 5.0F) * 32.0F * x7;
        }

        GuiRenderUtil.drawRoundedRect(context.getMatrices(), min + 8.0F * x7, y, width3 - 16.0F * x7, 26.0F * x7, GuiBorderRadius.all(6.0F * x7), this.themeAccent(value22 * 255.0F));
        GuiCategory[] guiCategories = new GuiCategory[]{GuiCategory.COMBAT, GuiCategory.MOVEMENT, GuiCategory.PLAYER, GuiCategory.RENDER, GuiCategory.MISC};

        for (GuiCategory guiCategory : guiCategories) {
            boolean var19 = MathHelper.clamp(value, (int)min, (int)(min + width3)) == value
                && MathHelper.clamp(value2, (int)min2, (int)(min2 + 26.0F * x7)) == value2;
            boolean var20 = this.combat == guiCategory;
            GuiColor color = var20
                ? new GuiColor(255, 255, 255, (int)(value22 * 255.0F))
                : (var19 ? new GuiColor(200, 200, 200, (int)(value22 * 255.0F)) : new GuiColor(180, 180, 180, (int)(value22 * 255.0F)));
            String text = this.getCategoryIcon(guiCategory);
            GuiFont categoryIconFont = this.getCategoryIconFont(guiCategory);
            float size = categoryIconFont == GuiFonts.GUI_FONTS4 ? 14.5F * x7 : 12.0F * x7;
            float width = categoryIconFont.getWidth(text, size);
            float x = min + 18.0F * x7 - width / 2.0F;
            if (guiCategory == GuiCategory.COMBAT) {
                x += 1.0F * x7;
            }

            float y2 = categoryIconFont == GuiFonts.GUI_FONTS4 ? min2 + 7.0F * x7 + 0.5F * x7 : min2 + 7.0F * x7;
            context.drawText(categoryIconFont.createGuiFontMetrics(size), text, x, y2, color);
            String name = guiCategory.getName();
            if (guiCategory == GuiCategory.RENDER) {
                name = "Visuals";
            }

            if (guiCategory == GuiCategory.MISC) {
                name = "Others";
            }

            context.drawText(GuiFonts.GUI_FONTS3.createGuiFontMetrics(12.0F * x7), name, min + 36.0F * x7, min2 + 7.0F * x7, color);
            min2 += 32.0F * x7;
        }

        min2 = y3 + height2 - 150.0F * x7;
        context.drawText(GuiFonts.GUI_FONTS11.createGuiFontMetrics(9.0F * x7), "OTHERS", min + 12.0F * x7, min2, new GuiColor(103, 103, 103, (int)(value22 * 255.0F)));
        min2 += 14.0F * x7;
        GuiCategory[] guiCategories2 = new GuiCategory[]{GuiCategory.FRIENDS, GuiCategory.CONFIGS};

        for (GuiCategory guiCategory : guiCategories2) {
            boolean var37 = MathHelper.clamp(value, (int)min, (int)(min + width3)) == value
                && MathHelper.clamp(value2, (int)min2, (int)(min2 + 26.0F * x7)) == value2;
            boolean var38 = this.combat == guiCategory;
            GuiColor color = var38
                ? new GuiColor(255, 255, 255, (int)(value22 * 255.0F))
                : (var37 ? new GuiColor(200, 200, 200, (int)(value22 * 255.0F)) : new GuiColor(180, 180, 180, (int)(value22 * 255.0F)));
            String text = this.getCategoryIcon(guiCategory);
            GuiFont categoryIconFont = this.getCategoryIconFont(guiCategory);
            float size = categoryIconFont == GuiFonts.GUI_FONTS4 ? 14.5F * x7 : 12.0F * x7;
            float width = categoryIconFont.getWidth(text, size);
            float x = min + 18.0F * x7 - width / 2.0F;
            float y2 = categoryIconFont == GuiFonts.GUI_FONTS4 ? min2 + 7.0F * x7 + 0.5F * x7 : min2 + 7.0F * x7;
            context.drawText(categoryIconFont.createGuiFontMetrics(size), text, x, y2, color);
            context.drawText(GuiFonts.GUI_FONTS3.createGuiFontMetrics(12.0F * x7), guiCategory.getName(), min + 36.0F * x7, min2 + 7.0F * x7, color);
            min2 += 32.0F * x7;
        }
    }

    private void filterBlocks() {
        this.list.clear();
        String text = this.id_10576.toLowerCase();

        for (Block block : this.blocks) {
            if (block.getName().getString().toLowerCase().contains(text)) {
                this.list.add(block);
            }
        }
    }

    private void playSliderSound() {
        long now = System.currentTimeMillis();
        if (now - this.lastTime >= 40L) {
            this.lastTime = now;
            Sounds.play(Sounds.sound6);
        }
    }

    private String formatBindName(int keyCode) {
        if (keyCode == -1) {
            return "NONE";
        } else if (keyCode >= 0 && keyCode <= 4) {
            return "MOUSE" + (keyCode + 1);
        } else {
            String text = GLFW.glfwGetKeyName(keyCode, 0);
            if (text != null && !text.isBlank()) {
                return text.toUpperCase(Locale.ROOT);
            } else {
                String keyName = KeyCode.getKeyName(keyCode);
                if (keyName != null && !keyName.isBlank() && !keyName.equalsIgnoreCase("NONE")) {
                    return keyName.toUpperCase(Locale.ROOT);
                } else {
                    return keyCode == 256 ? "ESC" : "KEY_" + keyCode;
                }
            }
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private List getVisibleModules() {
        String text = this.id_10564.trim().toLowerCase(Locale.ROOT);
        boolean var2 = !text.isEmpty();
        ArrayList list = new ArrayList();

        for (GuiModuleAdapter guiModuleAdapter : GuiClient.getInstance().getModuleManager().getGuiModuleAdapters()) {
            boolean var6 = switch (ClientRevealTable.id_3505[guiModuleAdapter.getCategory().ordinal()]) {
                case 1, 2, 3, 4, 5 -> true;
                default -> false;
            };
            if (var6 && (var2 || guiModuleAdapter.getCategory() == this.combat) && (!var2 || guiModuleAdapter.getName().toLowerCase(Locale.ROOT).contains(text))) {
                list.add(guiModuleAdapter);
            }
        }

        return list;
    }

    private boolean isBuiltInTheme(String name) {
        return name == null || name.equalsIgnoreCase("MoonDLC") || name.equalsIgnoreCase("Dark") || name.equalsIgnoreCase("Light");
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private String getCategoryIcon(GuiCategory guiCategory) {
        switch (ClientRevealTable.id_3505[guiCategory.ordinal()]) {
            case 1:
                return "\ue65e";
            case 2:
                return "1";
            case 3:
                return "2";
            case 4:
                return "3";
            case 5:
                return "\ue0d7";
            case 6:
                return "2";
            case 7:
                return "\ue247";
            default:
                return "4";
        }
    }

    private void updateAnimations() {
        this.guiAnimation.setGuiEasing(this.Cls_077 ? us.m0vy.moondlc.m0vyguard.GuiEasing.ANTICIPATE : us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_STRONG);
        this.guiAnimation.animate(!this.Cls_077);
        this.guiAnimation6.animate(this.guiTextFieldBase != null);
        this.guiAnimation2.computeCategoryIndex(this.getCategoryIndex(this.combat));
        this.guiAnimation3.setGuiEasing(this.booleanSetting ? us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_SOFT : us.m0vy.moondlc.m0vyguard.GuiEasing.ANTICIPATE);
        this.guiAnimation3.animate(this.booleanSetting);
        this.guiAnimation4.setGuiEasing(this.booleanSetting2 ? us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_SOFT : us.m0vy.moondlc.m0vyguard.GuiEasing.ANTICIPATE);
        this.guiAnimation4.animate(this.booleanSetting2);
        this.guiAnimation5.setGuiEasing(this.booleanSetting2 && this.id_10573 != 0 ? us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_SOFT : us.m0vy.moondlc.m0vyguard.GuiEasing.ANTICIPATE);
        this.guiAnimation5.animate(this.booleanSetting2 && this.id_10573 != 0);
        this.guiAnimation7.setGuiEasing(this.id_0071 && this.guiColorBase != null ? us.m0vy.moondlc.m0vyguard.GuiEasing.OVERSHOOT_SOFT : us.m0vy.moondlc.m0vyguard.GuiEasing.ANTICIPATE);
        this.guiAnimation7.animate(this.id_0071 && this.guiColorBase != null);
        if (!this.id_0071 && this.guiAnimation7.getCategoryIndex() <= 0.001F) {
            this.guiColorBase = null;
        }

        for (GuiModuleAdapter guiModuleAdapter : GuiClient.getInstance().getModuleManager().getGuiModuleAdapters()) {
            GuiAnimation guiAnimation = this.guiAnimationMap.computeIfAbsent(guiModuleAdapter, ModernClickGuiScreen::lambdaUpdateAnimations1);
            boolean booleanSetting = this.map3.computeIfAbsent(guiModuleAdapter, ModernClickGuiScreen::lambdaUpdateAnimations2);
            guiAnimation.animate(booleanSetting);
            GuiAnimation guiAnimation2 = this.guiAnimationMap2.computeIfAbsent(guiModuleAdapter, ModernClickGuiScreen::lambdaUpdateAnimations3);
            guiAnimation2.animate(guiModuleAdapter.isEnabled());
            guiModuleAdapter.refreshAnimations();

            for (GuiComponent guiComponent : guiModuleAdapter.getSettings()) {
                if (guiComponent instanceof GuiToggleBase) {
                    GuiAnimation guiAnimation3 = this.guiAnimationMap3.computeIfAbsent(guiComponent, ModernClickGuiScreen::lambdaUpdateAnimations4);
                    guiAnimation3.animate(((GuiToggleBase)guiComponent).isBooleanSetting());
                }
            }
        }
    }

    private void drawThemeWave(GuiDrawContext context, float var2, float var3, float var4, float var5, int rgb, int rgb2, float value2, float x7) {
        Matrix4f matrix = context.getMatrices().peek().getPositionMatrix();
        GuiColor color = new GuiColor(rgb);
        GuiColor color2 = new GuiColor(rgb2);
        short var13 = 256;
        float[] values = new float[var13 + 1];
        float[] values2 = new float[var13 + 1];
        float[] values3 = new float[var13 + 1];
        float[] values4 = new float[var13 + 1];

        for (int i = 0; i <= var13; i++) {
            float value = (float)i / var13;
            values[i] = var2 + var4 * value;
            values2[i] = var3 + var5 * (1.0F - this.themePreviewWave(value));
        }

        for (int i = 0; i <= var13; i++) {
            int var37 = Math.max(0, i - 1);
            int var20 = Math.min(var13, i + 1);
            float var21 = values[var20] - values[var37];
            float var22 = values2[var20] - values2[var37];
            float var23 = Math.max(1.0E-4F, (float)Math.sqrt(var21 * var21 + var22 * var22));
            values3[i] = -var22 / var23;
            values4[i] = var21 / var23;
        }

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        GuiColor color3 = color.withAlpha(value2 * 225.0F);
        GuiColor color22 = color2.withAlpha(value2 * 225.0F);
        BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);

        for (int i = 0; i < var13; i++) {
            float var41 = (float)i / var13;
            float var42 = (float)(i + 1) / var13;
            GuiColor color4 = GuiColor.create(color3, color22, var41);
            GuiColor color5 = GuiColor.create(color3, color22, var42);
            float x = values[i];
            float var27 = values2[i];
            float x2 = values[i + 1];
            float var29 = values2[i + 1];
            float var30 = 0.58F * x7;
            float x4 = x + values3[i] * var30;
            float y2 = var27 + values4[i] * var30;
            float x3 = x2 + values3[i + 1] * var30;
            float y = var29 + values4[i + 1] * var30;
            buffer.vertex(matrix, x, var3 + var5, 0.0F).color(color4.toArgb());
            buffer.vertex(matrix, x2, var3 + var5, 0.0F).color(color5.toArgb());
            buffer.vertex(matrix, x3, y, 0.0F).color(color5.toArgb());
            buffer.vertex(matrix, x, var3 + var5, 0.0F).color(color4.toArgb());
            buffer.vertex(matrix, x3, y, 0.0F).color(color5.toArgb());
            buffer.vertex(matrix, x4, y2, 0.0F).color(color4.toArgb());
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
        this.drawThemeWaveFeather(matrix, values, values2, values3, values4, color, color2, x7, value2);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void updateRangeSettingFromMouse(GuiRangeComponent guiRangeComponent, float mx, float x3, float w2) {
        if (!(w2 <= 0.0F) && !(guiRangeComponent.getMaxValue() <= guiRangeComponent.getMinValue())) {
            double var5 = MathHelper.clamp((mx - x3) / w2, 0.0, 1.0);
            float var7 = (float)(guiRangeComponent.getMinValue() + var5 * (guiRangeComponent.getMaxValue() - guiRangeComponent.getMinValue()));
            float var8 = this.id_0125 ? guiRangeComponent.getLowerValue() : guiRangeComponent.getUpperValue();
            if (this.id_0125) {
                guiRangeComponent.setLowerValue(Math.min(var7, guiRangeComponent.getUpperValue()));
            } else {
                guiRangeComponent.setUpperValue(Math.max(var7, guiRangeComponent.getLowerValue()));
            }

            float var9 = this.id_0125 ? guiRangeComponent.getLowerValue() : guiRangeComponent.getUpperValue();
            if (Float.compare(var8, var9) != 0) {
                this.playSliderSound();
            }
        }
    }

    private float getModuleColorPickerProgress(GuiColorBase guiColorBase) {
        return this.guiColorBase == guiColorBase ? this.guiAnimation7.getCategoryIndex() : 0.0F;
    }

    private void positionEmbeddedModuleColorPicker(float x2, float w, float y4, float x7) {
        this.width3 = Math.max(144.0F * x7, w - 28.0F * x7);
        this.themeColorPickerX = x2 + (w - this.width3) / 2.0F;
        this.themeColorPickerY = y4 + 28.0F * x7;
    }

    private OtherClientPlayerEntity lambdaGetOrCreatePreviewPlayer10(String text, String text2) {
        UUID uuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + text).getBytes(StandardCharsets.UTF_8));
        GameProfile gameProfile = new GameProfile(uuid, text);
        return new OtherClientPlayerEntity(this.client.world, gameProfile);
    }

    private boolean handleModuleColorPickerClick(double mx, double my, int keyCode, float x) {
        if (this.guiColorBase == null) {
            return false;
        }

        float h = 118.0F * x;
        if (!GuiHoverUtil.isHovered(mx, my, this.themeColorPickerX, this.themeColorPickerY, this.width3, h)) {
            return false;
        }

        if (keyCode != 0) {
            return true;
        }

        int colorPickerControl = this.getColorPickerControl(mx, my, this.themeColorPickerX, this.themeColorPickerY, this.width3, x);
        if (colorPickerControl >= 0) {
            this.colorPickerControl2 = colorPickerControl;
            this.updateModuleColorFromMouse((float)mx, (float)my, x);
        }

        return true;
    }

    private void updateNumberSettingFromMouse(GuiSliderBase guiComponent, float mx, float x3, float var4) {
        if (!(var4 <= 0.0F) && !(guiComponent.getMax() <= guiComponent.getMin())) {
            float slider = guiComponent.getSlider();
            double var6 = MathHelper.clamp((mx - x3) / var4, 0.0, 1.0);
            guiComponent.id_2627((float)(guiComponent.getMin() + var6 * (guiComponent.getMax() - guiComponent.getMin())));
            if (Float.compare(slider, guiComponent.getSlider()) != 0) {
                this.playSliderSound();
            }
        }
    }

    private void renderAddFriendModal(GuiDrawContext context, float width2, float height2, int mx, int my, float value2, float x7) {
        float categoryIndex = this.guiAnimation3.getCategoryIndex();
        if (!(categoryIndex <= 0.001F)) {
            float width = 110.0F * x7;
            float height = 57.0F * x7;
            float x = this.mx;
            float y = this.my;
            if (x + width > width2 - 10.0F * x7) {
                x = width2 - width - 10.0F * x7;
            }

            if (y + height > height2 - 10.0F * x7) {
                y = height2 - height - 10.0F * x7;
            }

            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x, y, width, height, GuiBorderRadius.all(6.0F * x7), new GuiColor(21, 21, 21, (int)(value2 * 255.0F * categoryIndex)));
            float y2 = y + 10.0F * x7;
            GuiRenderUtil.drawRoundedRect(
                context.getMatrices(),
                x + 8.0F * x7,
                y2,
                94.0F * x7,
                19.0F * x7,
                GuiBorderRadius.all(4.0F * x7),
                new GuiColor(27, 27, 27, (int)(value2 * 255.0F * categoryIndex))
            );
            if (this.id_10121.isEmpty() && !this.id_6934) {
                context.drawText(
                    GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x7), "Enter Name...", x + 12.0F * x7, y2 + 5.0F * x7, new GuiColor(103, 103, 103, (int)(value2 * 255.0F * categoryIndex))
                );
            } else {
                String text = this.id_10121 + (this.id_6934 ? this.animatedSearchDots() : "");
                text = this.fitTextFromEnd(text, GuiFonts.GUI_FONTS, 10.0F * x7, 86.0F * x7);
                context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x7), text, x + 12.0F * x7, y2 + 5.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F * categoryIndex)));
            }

            float y3 = y + 35.0F * x7;
            boolean hovered = GuiHoverUtil.isHovered(mx, my, x + 8.0F * x7, y3, 94.0F * x7, 13.0F * x7);
            GuiColor color = hovered ? this.themeAccent(value2 * 255.0F * categoryIndex) : new GuiColor(27, 27, 27, (int)(value2 * 255.0F * categoryIndex));
            GuiRenderUtil.drawRoundedRect(context.getMatrices(), x + 8.0F * x7, y3, 94.0F * x7, 13.0F * x7, GuiBorderRadius.all(3.0F * x7), color);
            context.drawText(GuiFonts.GUI_FONTS10.createGuiFontMetrics(8.0F * x7), "s", x + 18.0F * x7, y3 + 3.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F * categoryIndex)));
            context.drawText(GuiFonts.GUI_FONTS.createGuiFontMetrics(10.0F * x7), "Confirm", x + 32.0F * x7, y3 + 3.0F * x7, new GuiColor(255, 255, 255, (int)(value2 * 255.0F * categoryIndex)));
        }
    }

    private void lambdaRender5(DrawContext context, int mx, int my, float var4) {
        this.renderContent(context, mx, my, var4);
    }

    public void startClosing() {
        if (!this.Cls_077) {
            this.Cls_077 = true;
            this.guiAnimation.setGuiEasing(us.m0vy.moondlc.m0vyguard.GuiEasing.ANTICIPATE);
            this.guiAnimation.animate(false);
            Sounds.play(Sounds.sound5);
        }
    }
}
