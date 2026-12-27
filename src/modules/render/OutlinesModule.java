package us.m0vy.moondlc.m0vyguard;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.gl.ShaderLoader;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.DefaultFramebufferSet;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Outlines", category = ModuleCategory.RENDER, desc = "Player outlines and shader glow ESP effects")
public class OutlinesModule extends ModuleBase {
    private static OutlinesModule instance;
    private static Identifier entityOutlineTexture = Identifier.of("entity_outline");
    private static final float id_7336 = 0.2F;
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption outline = new ModeOption(this.mode, "Outline");
    private final ModeOption glow = new ModeOption(this.mode, "Glow");
    private final BooleanSetting showFriends = new BooleanSetting(this, "Show Friends").defaultValue(true);
    private final SliderSetting maxDistance = new SliderSetting(this, "Max Distance")
        .min(16.0F)
        .max(256.0F)
        .step(8.0F)
        .defaultValue(128.0F);
    private final ColorSetting outlineColor = new ColorSetting(this, "Outline Color", this::id_7341)
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final SliderSetting glowRadius = new SliderSetting(this, "Glow Radius", this::id_0865)
        .min(0.1F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final SliderSetting glowIntensity = new SliderSetting(this, "Glow Intensity", this::id_7037)
        .min(0.0F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(2.2F);
    private final SliderSetting outlineSharpness = new SliderSetting(this, "Outline Sharpness", this::id_6737)
        .min(0.0F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(1.1F);
    private final SliderSetting blurRadius = new SliderSetting(this, "Blur Radius", this::id_7343)
        .min(1.0F)
        .max(6.0F)
        .step(1.0F)
        .defaultValue(4.0F);
    private final SliderSetting brightness = new SliderSetting(this, "Brightness", this::id_7345)
        .min(0.5F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    private final SliderSetting saturation = new SliderSetting(this, "Saturation", this::id_7336).min(0.0F).max(2.0F).step(0.1F).defaultValue(1.0F);
    private final BooleanSetting autoColor = new BooleanSetting(this, "Auto Color", this::id_3826).defaultValue(true);
    private final BooleanSetting renderSelf = new BooleanSetting(this, "Render Self", this::id_7349).defaultValue(false);
    private final ColorSetting color1 = new ColorSetting(this, "Color 1", this::id_3611).defaultColor(ClientColor.fromHex("#8A98FFFF"));
    private final ColorSetting color2 = new ColorSetting(this, "Color 2", this::id_7350).defaultColor(ClientColor.fromHex("#FF6BACFF"));
    private final BooleanSetting rainbow = new BooleanSetting(this, "Rainbow", this::id_7351).defaultValue(false);
    private final SliderSetting rainbowSpeed = new SliderSetting(this, "Rainbow Speed", this::Cls_796)
        .min(0.1F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final SliderSetting rainbowScale = new SliderSetting(this, "Rainbow Scale", this::id_7352)
        .min(0.1F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final BooleanSetting outlineEnabled = new BooleanSetting(this, "Outline", this::id_3428).defaultValue(false);
    private final SliderSetting outlineWidth = new SliderSetting(this, "Outline Width", this::id_7355)
        .min(0.5F)
        .max(3.0F)
        .step(0.5F)
        .defaultValue(1.0F);
    private final ColorSetting outlineColorGlow = new ColorSetting(this, "Outline Color (Glow)", this::id_7357).defaultColor(ClientColor.fromHex("#8A98FFFF"));
    private final Set set = new HashSet();
    private boolean id_7359;
    private final EventListener<WorldChangeEvent> worldChangeListener = this::onWorldChange;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private final EventListener<OutlineRenderEvent> outlineRenderListener = this::onOutlineRender;
    private static final int id_7364 = -1440514868;
    private static final int id_7365 = 726397884;

    public OutlinesModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.set.clear();
        this.id_7359 = false;
        if (mc.world != null && mc.player != null) {
            if (this.mode.getSelected() == this.outline) {
                this.applyGlow();
            } else {
                this.resetOutline();
            }
        }
    }

    @Override
    public void onDisable() {
        this.set.clear();
        this.id_7359 = false;
        if (mc.world != null) {
            if (mc.player != null) {
                this.resetOutline();
            }
        }

        us.m0vy.moondlc.m0vyguard.id_1358.getInstance().id_7369();
    }

    private void onWorldChange(WorldChangeEvent event) {
        if (LauncherSession.isVerified()) {
            if (this.mode.getSelected() != this.outline) {
                if (!this.set.isEmpty()) {
                    this.set.clear();
                    this.resetOutline();
                }
            } else {
                this.id_6928();
                this.applyGlow();
            }

            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private boolean id_3428() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return this.mode.getSelected() != this.glow;
    }

    public BooleanSetting getRainbow() {
        return this.rainbow;
    }

    private void onRender3D(Render3DEvent event) {
        if (this.mode.getSelected() == this.glow) {
            us.m0vy.moondlc.m0vyguard.id_1358.getInstance().Cls_343(this, event.getMatrices(), event.getTickDelta());
        }
    }

    public static OutlinesModule getInstance() {
        return instance;
    }

    public boolean id_7374(Entity entity) {
        return this.isEnabled() && this.mode.getSelected() == this.outline && entity != null && this.set.contains(entity.getId());
    }

    private boolean id_0865() {
        return this.mode.getSelected() != this.outline;
    }

    private boolean id_3611() {
        return this.mode.getSelected() != this.glow || this.autoColor.isEnabled();
    }

    private boolean id_7336() {
        return this.mode.getSelected() != this.glow;
    }

    private boolean id_7037() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.mode.getSelected() != this.outline;
        }
    }

    private boolean id_7341() {
        int var5 = this.mode.getSelected() != this.outline ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 54694;
        }

        return var5 != 0;
    }

    private boolean id_7343() {
        int var4 = this.mode.getSelected() != this.glow ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 19210;
        }

        return var4 != 0;
    }

    private boolean id_3826() {
        return this.mode.getSelected() != this.glow;
    }

    private boolean id_7350() {
        return this.mode.getSelected() != this.glow || this.autoColor.isEnabled();
    }

    private boolean id_7349() {
        return this.mode.getSelected() != this.glow;
    }

    private boolean id_6737() {
        return this.mode.getSelected() != this.outline;
    }

    private boolean id_7345() {
        int var5 = this.mode.getSelected() != this.glow ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 33869;
        }

        return var5 != 0;
    }

    private boolean id_7352() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.mode.getSelected() != this.glow || this.autoColor.isEnabled() || !this.rainbow.isEnabled();
        }
    }

    private boolean id_7351() {
        return this.mode.getSelected() != this.glow || this.autoColor.isEnabled();
    }

    private boolean id_7355() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.mode.getSelected() != this.glow || !this.outlineEnabled.isEnabled();
        }
    }

    private boolean id_7357() {
        int var6 = this.mode.getSelected() == this.glow && this.outlineEnabled.isEnabled() && !this.autoColor.isEnabled() ? 0 : 1;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 36805;
        }

        return var6 != 0;
    }

    private void onOutlineRender(OutlineRenderEvent event) {
        if (this.mode.getSelected() == this.glow) {
            us.m0vy.moondlc.m0vyguard.id_1358.getInstance().id_2525(this);
        }
    }

    private boolean Cls_796() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return this.mode.getSelected() != this.glow || this.autoColor.isEnabled() || !this.rainbow.isEnabled();
    }

    public ClientColor getColor() {
        return this.outlineColor.getColor();
    }

    private void id_6928() {
        if (mc.world != null && mc.player != null) {
            HashSet set = new HashSet();
            boolean firstPerson = mc.options.getPerspective().isFirstPerson();
            double var3 = this.maxDistance.getValue() * this.maxDistance.getValue();

            for (PlayerEntity entity : mc.world.getPlayers()) {
                if (this.isFriend(entity, firstPerson, var3)) {
                    set.add(entity.getId());
                }
            }

            this.set.clear();
            this.set.addAll(set);
        } else {
            this.set.clear();
        }
    }

    private void applyGlow() {
        if (mc.world != null && mc.player != null && !this.id_7359) {
            this.setOutlineUniforms(2.0F * this.glowRadius.getValue(), this.glowIntensity.getValue() / 10.0F, this.outlineSharpness.getValue());
        }
    }

    private void setOutlineUniforms(float var1, float var2, float outlineSharpness) {
        if (mc.world != null && mc.player != null && mc.getShaderLoader() != null) {
            try {
                PostEffectProcessor postEffect = mc.getShaderLoader().loadPostEffect(entityOutlineTexture, DefaultFramebufferSet.MAIN_AND_ENTITY_OUTLINE);
                if (postEffect == null) {
                    return;
                }

                try {
                    postEffect.setUniforms("uRadius", Math.max(0.1F, var1));
                } catch (Exception exception) {
                }

                try {
                    postEffect.setUniforms("uIntensity", Math.max(0.0F, var2));
                } catch (Exception exception) {
                }

                try {
                    postEffect.setUniforms("uSharpness", Math.max(0.0F, outlineSharpness));
                } catch (Exception exception) {
                }

                try {
                    postEffect.setUniforms("GlowIntensity", Math.max(0.0F, var2 * 10.0F));
                } catch (Exception exception) {
                }

                try {
                    postEffect.setUniforms("OriginalIntensity", Math.max(0.0F, outlineSharpness));
                } catch (Exception exception) {
                }
            } catch (Exception exception) {
                System.err.println("[Outlines] Failed to load outline post effect: " + exception.getMessage());
                exception.printStackTrace();
                this.id_7359 = true;
            }
        }
    }

    private void resetOutline() {
        this.setOutlineUniforms(2.0F, 0.2F, 1.0F);
    }

    public ModeOption getGlow() {
        return this.glow;
    }

    public ModeSetting getMode() {
        return this.mode;
    }

    public ModeOption getOutline() {
        return this.outline;
    }

    private boolean isFriend(PlayerEntity entity, boolean firstPerson, double var3) {
        if (entity == null || !entity.isAlive()) {
            return false;
        }

        if (entity == mc.player && firstPerson) {
            return false;
        }

        boolean friend = Moondlc.getInstance().getFriendManager().isFriend(entity.getName().getString());
        return friend && !this.showFriends.isEnabled() ? false : mc.player.squaredDistanceTo(entity) <= var3;
    }

    public SliderSetting getRainbowScale() {
        return this.rainbowScale;
    }

    public BooleanSetting getRenderSelf() {
        return this.renderSelf;
    }

    public BooleanSetting getAutoColor() {
        return this.autoColor;
    }

    public ColorSetting getColor2() {
        return this.color2;
    }

    public ColorSetting getColor1() {
        return this.color1;
    }

    public BooleanSetting getOutlineEnabled() {
        return this.outlineEnabled;
    }

    public SliderSetting getMaxDistance() {
        return this.maxDistance;
    }

    public ColorSetting getOutlineColorGlow() {
        return this.outlineColorGlow;
    }

    public SliderSetting getOutlineWidth() {
        return this.outlineWidth;
    }

    public SliderSetting getBlurRadius() {
        return this.blurRadius;
    }

    public SliderSetting getRainbowSpeed() {
        return this.rainbowSpeed;
    }

    public SliderSetting getSaturation() {
        return this.saturation;
    }

    public SliderSetting getBrightness() {
        return this.brightness;
    }

    public BooleanSetting getShowFriends() {
        return this.showFriends;
    }
}
