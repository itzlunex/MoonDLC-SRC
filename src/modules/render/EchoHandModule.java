package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKey;
import com.mojang.blaze3d.systems.ProjectionType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.FilledMapItem;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Echo Hand", category = ModuleCategory.RENDER, desc = "Adds delayed glow around first-person hands and items")
public class EchoHandModule extends ModuleBase {
    private static EchoHandModule instance;
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption echoTrail = new ModeOption(this.mode, "Echo Trail");
    private final ModeOption flame = new ModeOption(this.mode, "Flame");
    public static ShaderProgramHandle handEchoTrailShader = new ShaderProgramHandle(Moondlc.id("hand_echo_trail"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey programKey = handEchoTrailShader.programKey;
    public static ShaderProgramHandle handFlameTrailShader = new ShaderProgramHandle(Moondlc.id("hand_flame_trail"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey programKey2 = handFlameTrailShader.programKey;
    private final BooleanSetting echoTrailEnabled = new BooleanSetting(this, "Echo Trail", this::Cls_488).defaultValue(true);
    private final SliderSetting strength = new SliderSetting(this, "Strength", this::id_3172)
        .min(0.05F)
        .max(1.5F)
        .step(0.05F)
        .defaultValue(0.75F);
    private final SliderSetting radius = new SliderSetting(this, "Radius", this::id_3177)
        .min(2.0F)
        .max(28.0F)
        .step(0.5F)
        .defaultValue(11.0F);
    private final SliderSetting trail = new SliderSetting(this, "Trail", this::id_3179)
        .min(0.55F)
        .max(0.96F)
        .step(0.01F)
        .defaultValue(0.84F);
    private final SliderSetting lag = new SliderSetting(this, "Lag", this::id_3181)
        .min(0.0F)
        .max(3.0F)
        .step(0.05F)
        .defaultValue(1.15F);
    private final ColorSetting color = new ColorSetting(this, "Color", this::id_3183).defaultColor(ClientColor.fromArgb(-924394030));
    private final BooleanSetting outsideOnly = new BooleanSetting(this, "Outside Only", this::id_3185).defaultValue(true);
    private final ModeSetting flameColor = new ModeSetting(this, "Flame Color", this::id_3187);
    private final ModeOption custom = new ModeOption(this.flameColor, "Custom");
    private final ModeOption client = new ModeOption(this.flameColor, "Client");
    private final ModeOption rainbow = new ModeOption(this.flameColor, "Rainbow");
    private final ColorSetting flameColorValue = new ColorSetting(this, "Flame Color Value", this::id_3191)
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                230.0F
            )
        );
    private final SliderSetting flameStrength = new SliderSetting(this, "Flame Strength", this::id_3193)
        .min(0.0F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.85F);
    private final SliderSetting riseSpeed = new SliderSetting(this, "Rise Speed", this::id_3195).min(0.0F).max(2.0F).step(0.05F).defaultValue(0.0F);
    private final SliderSetting wobble = new SliderSetting(this, "Wobble", this::id_3197)
        .min(0.0F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.65F);
    private final SliderSetting length = new SliderSetting(this, "Length", this::id_1589)
        .min(0.1F)
        .max(2.5F)
        .step(0.05F)
        .defaultValue(0.95F);
    private final SliderSetting flameBrightness = new SliderSetting(this, "Flame Brightness", this::id_3200)
        .min(0.0F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.9F);
    private final SliderSetting width = new SliderSetting(this, "Width", this::id_3202)
        .min(0.1F)
        .max(3.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final SliderSetting fire = new SliderSetting(this, "Fire", this::id_3204)
        .min(0.0F)
        .max(3.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final SliderSetting turbulence = new SliderSetting(this, "Turbulence", this::id_3205)
        .min(0.0F)
        .max(3.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final BooleanSetting onlyItems = new BooleanSetting(this, "Only Items", this::id_3206).defaultValue(false);
    private SimpleFramebuffer simpleFramebuffer;
    private SimpleFramebuffer simpleFramebuffer2;
    private SimpleFramebuffer simpleFramebuffer3;
    private SimpleFramebuffer simpleFramebuffer4;
    private float yaw;
    private float pitch;
    private float id_2141;
    private float id_1447;
    private float id_3211;
    private float id_3212;
    private boolean id_1492;
    private static final int id_3213 = -1032730072;
    private static final int id_3214 = 2087738627;

    public EchoHandModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        this.id_3266();
        this.reset();
    }

    private SimpleFramebuffer computeSimpleFramebuffer(SimpleFramebuffer simpleFramebuffer, int width, int height, boolean useDepth) {
        if (simpleFramebuffer == null) {
            simpleFramebuffer = new SimpleFramebuffer(width, height, useDepth);
            this.clearFramebuffer(simpleFramebuffer);
        } else if (simpleFramebuffer.textureWidth != width || simpleFramebuffer.textureHeight != height) {
            simpleFramebuffer.resize(width, height);
            this.clearFramebuffer(simpleFramebuffer);
        }

        this.id_3221(simpleFramebuffer);
        return simpleFramebuffer;
    }

    private boolean id_3204() {
        return !this.flame.isSelected();
    }

    private boolean id_3179() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.echoTrail.isSelected();
        }
    }

    private boolean id_1589() {
        return !this.flame.isSelected();
    }

    private boolean id_3183() {
        int var5 = !this.echoTrail.isSelected() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 16692;
        }

        return var5 != 0;
    }

    private ClientColor getColor() {
        float progress = 0.0F;
        ClientColor color = null;

        if (this.custom.isSelected()) {
            color = this.flameColorValue.getColor();
        } else if (this.client.isSelected()) {
            progress = (float)(
                (Math.sin(System.currentTimeMillis() / 520.0) + 1.0)
                    * 0.5
            );
            ClientColor color2 = new ClientColor(
                230.0F,
                80.0F,
                180.0F,
                230.0F
            );
            ClientColor other = new ClientColor(
                255.0F,
                50.0F,
                150.0F,
                230.0F
            );
            color = color2.interpolate(other, progress);
        } else if (!this.rainbow.isSelected()) {
            color = this.flameColorValue.getColor();
        } else {
            progress = (float)(System.currentTimeMillis() % 4000L)
                / 4000.0F;
            ClientColor color2 = ClientColor.create(progress, 0.72F, 1.0F);
            color = color2.withAlpha(230.0F);
        }

        return color;
    }

    public void Cls_530() {
        if (this.shouldRender()) {
            Framebuffer framebuffer = mc.getFramebuffer();
            if (framebuffer != null) {
                int textureWidth = framebuffer.textureWidth;
                int textureHeight = framebuffer.textureHeight;
                this.resizeFramebuffers(textureWidth, textureHeight);
                this.simpleFramebuffer.beginWrite(true);
                framebuffer.draw(textureWidth, textureHeight);
                this.simpleFramebuffer.copyDepthFrom(framebuffer);
                framebuffer.beginWrite(true);
                this.id_3229(framebuffer, textureWidth, textureHeight);
            }
        }
    }

    private boolean Cls_488() {
        return !this.echoTrail.isSelected();
    }

    public static EchoHandModule getInstance() {
        return instance;
    }

    private boolean id_3177() {
        return !this.echoTrail.isSelected();
    }

    private boolean id_3172() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.echoTrail.isSelected();
        }
    }

    private boolean id_3193() {
        return !this.flame.isSelected();
    }

    private boolean id_3195() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.flame.isSelected();
        }
    }

    private boolean id_3187() {
        return !this.flame.isSelected();
    }

    private boolean id_3181() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.echoTrail.isSelected();
    }

    private boolean id_3185() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.echoTrail.isSelected();
        }
    }

    private boolean id_3197() {
        return !this.flame.isSelected();
    }

    private boolean id_3191() {
        return !this.flame.isSelected() || !this.custom.isSelected();
    }

    private boolean id_3202() {
        return !this.flame.isSelected();
    }

    private boolean id_3206() {
        return !this.flame.isSelected();
    }

    private boolean id_3200() {
        return !this.flame.isSelected();
    }

    private boolean id_3205() {
        return !this.flame.isSelected();
    }

    private void id_3229(Framebuffer framebuffer, int x, int y) {
        this.id_3234();
        boolean flame = this.flame.isSelected();
        ShaderProgramKey shaderProgramKey = flame ? programKey2 : programKey;
        this.simpleFramebuffer4.beginWrite(true);
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
        this.bindTextures();
        ShaderProgram program = RenderSystem.setShader(shaderProgramKey);
        if (program != null) {
            if (flame) {
                this.setFlameUniforms(program, x, y, 0.0F);
            } else {
                this.setAuraUniforms(program, x, y, 0.0F);
            }

            this.drawFullscreenQuad(this.simpleFramebuffer4.textureWidth, this.simpleFramebuffer4.textureHeight);
        }

        SimpleFramebuffer simpleFramebuffer = this.simpleFramebuffer3;
        this.simpleFramebuffer3 = this.simpleFramebuffer4;
        this.simpleFramebuffer4 = simpleFramebuffer;
        framebuffer.beginWrite(true);
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        this.bindTextures();
        ShaderProgram program2 = RenderSystem.setShader(shaderProgramKey);
        if (program2 != null) {
            if (flame) {
                this.setFlameUniforms(program2, x, y, 1.0F);
            } else {
                this.setAuraUniforms(program2, x, y, 1.0F);
            }

            this.drawFullscreenQuad(x, y);
        }

        this.id_3238(5);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    private void bindTextures() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        RenderSystem.setShaderTexture(0, this.simpleFramebuffer.getColorAttachment());
        RenderSystem.setShaderTexture(1, this.simpleFramebuffer2.getColorAttachment());
        RenderSystem.setShaderTexture(2, this.simpleFramebuffer3.getColorAttachment());
        RenderSystem.setShaderTexture(3, this.simpleFramebuffer.getDepthAttachment());
        RenderSystem.setShaderTexture(4, this.simpleFramebuffer2.getDepthAttachment());
    }

    public void id_3242() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.shouldRender()) {
            Framebuffer framebuffer = mc.getFramebuffer();
            if (framebuffer != null) {
                this.resizeFramebuffers(framebuffer.textureWidth, framebuffer.textureHeight);
                this.simpleFramebuffer2.beginWrite(true);
                framebuffer.draw(this.simpleFramebuffer2.textureWidth, this.simpleFramebuffer2.textureHeight);
                this.simpleFramebuffer2.copyDepthFrom(framebuffer);
                framebuffer.beginWrite(true);
            }
        }
    }

    public boolean shouldRender() {
        if (!this.isEnabled()) {
            int var5 = 0;
            if (LauncherSession.getStateCode() == 0) {
                var5 = 0 ^ 27366;
            }

            return var5 != 0;
        } else if (this.echoTrail.isSelected() && !this.echoTrailEnabled.isEnabled()) {
            return false;
        } else if (mc.player == null || mc.options.getPerspective() != Perspective.FIRST_PERSON) {
            return false;
        } else if (this.isFilledMap()) {
            return false;
        } else {
            return this.flame.isSelected() && this.onlyItems.isEnabled() ? !mc.player.getMainHandStack().isEmpty() || !mc.player.getOffHandStack().isEmpty() : true;
        }
    }

    private void setAuraUniforms(ShaderProgram program, int x, int y, float value) {
        this.setUniform(program, "Resolution", x, y);
        this.setUniform(program, "Strength", this.strength.getValue());
        this.setUniform(program, "Radius", this.radius.getValue());
        this.setUniform(program, "TrailDecay", this.trail.getValue());
        this.setUniform(program, "Lag", this.lag.getValue());
        this.setUniform(program, "CameraShift", this.id_2141, this.id_1447);
        this.setUniform(program, "CompositeMode", value);
        this.setUniform(program, "Time", (float)System.nanoTime() / 1.0E9F);
        this.setUniform(program, "EchoColor", this.color.getColor());
        this.setUniform(program, "OuterOnly", this.outsideOnly.isEnabled() ? 1.0F : 0.0F);
    }

    private void setFlameUniforms(ShaderProgram program, int x, int y, float value) {
        this.setUniform(program, "Resolution", x, y);
        this.setUniform(program, "Strength", this.flameStrength.getValue());
        this.setUniform(program, "RiseSpeed", this.riseSpeed.getValue());
        this.setUniform(program, "Wobble", this.wobble.getValue());
        this.setUniform(
            program, "FlameLength", this.length.getValue()
        );
        this.setUniform(program, "Brightness", this.flameBrightness.getValue());
        this.setUniform(program, "FlameWidth", this.width.getValue());
        this.setUniform(program, "Fire", this.fire.getValue());
        this.setUniform(program, "Turbulence", this.turbulence.getValue());
        this.setUniform(program, "CameraShift", this.id_2141, this.id_1447);
        this.setUniform(program, "CompositeMode", value);
        this.setUniform(program, "Time", (float)System.nanoTime() / 1.0E9F);
        this.setUniform(program, "FlameColor", this.getColor());
    }

    private void id_3234() {
        if (mc.player == null) {
            this.reset();
        } else {
            float yaw = mc.player.getYaw();
            float pitch = mc.player.getPitch();
            if (!this.id_1492) {
                this.yaw = yaw;
                this.pitch = pitch;
                this.id_1492 = true;
            } else {
                float var3 = MathHelper.wrapDegrees(yaw - this.yaw);
                float var4 = pitch - this.pitch;
                this.yaw = yaw;
                this.pitch = pitch;
                float var5 = this.flame.isSelected() ? 1.0F : this.lag.getValue();
                float var6 = MathHelper.clamp(var3 * 0.002F * var5, -0.065F, 0.065F);
                float var7 = MathHelper.clamp(-var4 * 0.002F * var5, -0.065F, 0.065F);
                this.id_3211 = this.id_3211 + (var6 - this.id_2141) * 0.18F;
                this.id_3212 = this.id_3212 + (var7 - this.id_1447) * 0.18F;
                this.id_3211 *= 0.74F;
                this.id_3212 *= 0.74F;
                this.id_2141 = MathHelper.clamp((this.id_2141 + this.id_3211) * 0.92F, -0.075F, 0.075F);
                this.id_1447 = MathHelper.clamp((this.id_1447 + this.id_3212) * 0.92F, -0.075F, 0.075F);
            }
        }
    }

    private void reset() {
        this.id_1492 = false;
        this.yaw = 0.0F;
        this.pitch = 0.0F;
        this.id_2141 = 0.0F;
        this.id_1447 = 0.0F;
        this.id_3211 = 0.0F;
        this.id_3212 = 0.0F;
    }

    private void setUniform(ShaderProgram program, String name, float x, float y) {
        if (program.getUniform(name) != null) {
            program.getUniform(name).set(x, y);
        }
    }

    private void setUniform(ShaderProgram program, String name, float value) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (program.getUniform(name) != null) {
            program.getUniform(name).set(value);
        }
    }

    private void setUniform(ShaderProgram program, String name, ClientColor color) {
        if (program.getUniform(name) != null) {
            program.getUniform(name)
                .set(
                    color.getRed() / 255.0F,
                    color.getGreen() / 255.0F,
                    color.getBlue() / 255.0F,
                    color.getAlpha() / 255.0F
                );
        }
    }

    private void id_3221(SimpleFramebuffer simpleFramebuffer) {
        int var2 = -1530190903;
        var2 = Integer.rotateLeft(var2 * -1074789313, 17) ^ -478529680;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 17);

        GlStateManager._bindTexture(simpleFramebuffer.getColorAttachment());
        GlStateManager._texParameter(3553, 10241, 9729);
        GlStateManager._texParameter(3553, 10240, 9729);
        if (simpleFramebuffer.getDepthAttachment() != -1) {
            HashUtil.id_3265(-474791648, var2);
            GlStateManager._bindTexture(simpleFramebuffer.getDepthAttachment());
            GlStateManager._texParameter(3553, 10241, 9729);
            GlStateManager._texParameter(3553, 10240, 9729);
        }

        GlStateManager._bindTexture(0);
    }

    private void clearFramebuffer(SimpleFramebuffer simpleFramebuffer) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        simpleFramebuffer.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
        simpleFramebuffer.clear();
    }

    private void resizeFramebuffers(int width, int height) {
        int var3 = this.flame.isSelected() ? 1 : 2;
        int width2 = Math.max(1, width / var3);
        int height2 = Math.max(1, height / var3);
        this.simpleFramebuffer = this.computeSimpleFramebuffer(this.simpleFramebuffer, width, height, true);
        this.simpleFramebuffer2 = this.computeSimpleFramebuffer(this.simpleFramebuffer2, width, height, true);
        this.simpleFramebuffer3 = this.computeSimpleFramebuffer(this.simpleFramebuffer3, width2, height2, false);
        this.simpleFramebuffer4 = this.computeSimpleFramebuffer(this.simpleFramebuffer4, width2, height2, false);
    }

    private void drawFullscreenQuad(int x, int y) {
        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        modelViewStack.pushMatrix();
        modelViewStack.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, x, y, 0.0F, -1000.0F, 1000.0F), ProjectionType.ORTHOGRAPHIC);
        Matrix4f matrix = new Matrix4f();
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, 0.0F, 0.0F, 0.0F).color(-1);
        buffer.vertex(matrix, 0.0F, y, 0.0F).color(-1);
        buffer.vertex(matrix, x, y, 0.0F).color(-1);
        buffer.vertex(matrix, x, 0.0F, 0.0F).color(-1);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        modelViewStack.popMatrix();
    }

    private void id_3238(int var1) {
        int texture = 0;

        texture = 0;
        while (texture < var1) {
            RenderSystem.setShaderTexture(texture, 0);
            texture++;
        }
    }

    private void id_3266() {
        this.deleteFramebuffer(this.simpleFramebuffer);
        this.deleteFramebuffer(this.simpleFramebuffer2);
        this.deleteFramebuffer(this.simpleFramebuffer3);
        this.deleteFramebuffer(this.simpleFramebuffer4);
        this.simpleFramebuffer = null;
        this.simpleFramebuffer2 = null;
        this.simpleFramebuffer3 = null;
        this.simpleFramebuffer4 = null;
    }

    private void deleteFramebuffer(SimpleFramebuffer simpleFramebuffer) {
        if (simpleFramebuffer != null) {
            simpleFramebuffer.delete();
        }
    }

    private boolean isFilledMap() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return mc.player == null ? false : this.isFilledMap(mc.player.getMainHandStack()) || this.isFilledMap(mc.player.getOffHandStack());
        }
    }

    private boolean isFilledMap(ItemStack mainHandStack) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !mainHandStack.isEmpty() && mainHandStack.getItem() instanceof FilledMapItem;
        }
    }
}
