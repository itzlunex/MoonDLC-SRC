package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKey;
import com.mojang.blaze3d.systems.ProjectionType;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.Camera;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

@ModuleInfo(name = "SkyShader", category = ModuleCategory.RENDER, desc = "Draws shaders in the sky")
public class SkyShaderModule extends ModuleBase {
    private static SkyShaderModule instance;
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption water = new ModeOption(this.mode, "Water");
    private final ModeOption caustic = new ModeOption(this.mode, "Caustic");
    private final ModeOption nebula = new ModeOption(this.mode, "Nebula");
    private final ModeOption aurora = new ModeOption(this.mode, "Aurora");
    private final ModeOption starfall = new ModeOption(this.mode, "Starfall");
    private final ModeOption blackHole = new ModeOption(this.mode, "BlackHole");
    private final ModeOption plasma = new ModeOption(this.mode, "Plasma");
    private final ModeOption voronoi = new ModeOption(this.mode, "Voronoi");
    private final ModeOption stars = new ModeOption(this.mode, "Stars");
    private final ModeOption coreCaustic = new ModeOption(this.mode, "Core Caustic");
    private final ModeOption coreNebula = new ModeOption(this.mode, "Core Nebula");
    private final ModeOption radiant = new ModeOption(this.mode, "Radiant");
    private final ModeOption sunset = new ModeOption(this.mode, "Sunset");
    private final SliderSetting speed = new SliderSetting(this, "Speed")
        .min(0.1F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final SliderSetting scale = new SliderSetting(this, "Scale")
        .min(1.0F)
        .max(20.0F)
        .step(0.5F)
        .defaultValue(5.0F);
    private final SliderSetting intensity = new SliderSetting(this, "Intensity")
        .min(0.001F)
        .max(0.05F)
        .step(0.001F)
        .defaultValue(0.01F);
    private final SliderSetting alpha = new SliderSetting(this, "Alpha")
        .min(0.3F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final BooleanSetting themeColor = new BooleanSetting(this, "Theme Color").defaultValue(true);
    private final ColorSetting customColor = new ColorSetting(this, "Custom Color", this::id_2513)
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    public static ShaderProgramHandle waterShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("post/sky/water"), VertexFormats.POSITION);
    private static ShaderProgramKey programKey = waterShader.programKey;
    public static ShaderProgramHandle causticShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("post/sky/caustic"), VertexFormats.POSITION);
    private static ShaderProgramKey programKey2 = causticShader.programKey;
    public static ShaderProgramHandle nebulaShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("post/sky/nebula"), VertexFormats.POSITION);
    private static ShaderProgramKey programKey3 = nebulaShader.programKey;
    public static ShaderProgramHandle auroraShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("post/sky/aurora"), VertexFormats.POSITION);
    private static ShaderProgramKey programKey4 = auroraShader.programKey;
    public static ShaderProgramHandle starfallShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("post/sky/starfall"), VertexFormats.POSITION);
    private static ShaderProgramKey programKey5 = starfallShader.programKey;
    public static ShaderProgramHandle blackholeShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("post/sky/blackhole"), VertexFormats.POSITION);
    private static ShaderProgramKey programKey6 = blackholeShader.programKey;
    public static ShaderProgramHandle plasmaShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("post/sky/plasma"), VertexFormats.POSITION);
    private static ShaderProgramKey programKey7 = plasmaShader.programKey;
    public static ShaderProgramHandle voronoiShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("post/sky/voronoi"), VertexFormats.POSITION);
    private static ShaderProgramKey programKey8 = voronoiShader.programKey;
    public static ShaderProgramHandle starsShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("post/sky/stars"), VertexFormats.POSITION);
    private static ShaderProgramKey programKey9 = starsShader.programKey;
    private static ShaderProgramHandle skyCausticShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("sky_caustic/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey programKey10 = skyCausticShader.programKey;
    private static ShaderProgramHandle skyNebulaShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("sky_nebula/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey programKey11 = skyNebulaShader.programKey;
    private static ShaderProgramHandle skyRadiantShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("sky_radiant/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey programKey12 = skyRadiantShader.programKey;
    private static ShaderProgramHandle skySunsetShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("sky_sunset/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey programKey13 = skySunsetShader.programKey;
    private long lastTime = -1L;
    private static final int id_2534 = 2079226292;
    private static final int id_2535 = 1132132367;

    private final EventListener<Render3DEvent> onRender3D = e -> this.onRender3D();

    public SkyShaderModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.lastTime = -1L;
    }

    private static void setUniform(ShaderProgram shaderProgram, String name, float var2) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (shaderProgram.getUniform(name) != null) {
            shaderProgram.getUniform(name).set(var2);
        }
    }

    private static void id_2546(ShaderProgram shaderProgram, String name, float var2, float var3, float var4) {
        if (shaderProgram.getUniform(name) != null) {
            shaderProgram.getUniform(name).set(var2, var3, var4);
        }
    }

    private void id_2548(ShaderProgramKey shaderProgramKey, float var2, float framebufferWidth, float framebufferHeight, float var5, float var6, float var7) {
        Matrix4f matrix = new Matrix4f(RenderSystem.getProjectionMatrix());
        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        modelViewStack.pushMatrix();
        modelViewStack.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f(), ProjectionType.ORTHOGRAPHIC);

        try {
            ShaderProgram shaderProgram = RenderSystem.setShader(shaderProgramKey);
            if (shaderProgram != null) {
                if (shaderProgram.getUniform("uTime") != null) shaderProgram.getUniform("uTime").set(var2);
                if (shaderProgram.getUniform("uResolution") != null) shaderProgram.getUniform("uResolution").set(framebufferWidth, framebufferHeight);
                if (shaderProgram.getUniform("uColor") != null) shaderProgram.getUniform("uColor").set(var5, var6, var7);
                if (shaderProgram.getUniform("uAlpha") != null) shaderProgram.getUniform("uAlpha").set(this.alpha.getValue());
                if (shaderProgram.getUniform("uSpeed") != null) shaderProgram.getUniform("uSpeed").set(this.speed.getValue());
                if (shaderProgram.getUniform("uScale") != null) shaderProgram.getUniform("uScale").set(this.scale.getValue());
                if (shaderProgram.getUniform("uIntensity") != null) shaderProgram.getUniform("uIntensity").set(this.intensity.getValue());
                Camera camera = mc.gameRenderer.getCamera();
                if (shaderProgram.getUniform("uCameraDir") != null) shaderProgram.getUniform("uCameraDir").set((float)Math.toRadians(-camera.getYaw()), (float)Math.toRadians(camera.getPitch()));
                if (shaderProgram.getUniform("uFov") != null) shaderProgram.getUniform("uFov").set((float)((Integer)mc.options.getFov().getValue()).intValue());
                beginRendering();
                Matrix4f matrix2 = new Matrix4f();
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION);
                buffer.vertex(matrix2, -1.0F, -1.0F, 1.0F);
                buffer.vertex(matrix2, 1.0F, -1.0F, 1.0F);
                buffer.vertex(matrix2, 1.0F, 1.0F, 1.0F);
                buffer.vertex(matrix2, -1.0F, 1.0F, 1.0F);
                BufferRenderer.drawWithGlobalProgram(buffer.end());
                return;
            }
        } finally {
            endRendering(matrix);
            modelViewStack.popMatrix();
        }
    }

    private boolean id_2512() {
        return this.mode.getSelected() == this.coreCaustic || this.mode.getSelected() == this.coreNebula || this.mode.getSelected() == this.radiant || this.mode.getSelected() == this.sunset;
    }

    public static SkyShaderModule getInstance() {
        return instance;
    }

    private boolean id_2513() {
        int var5 = !this.themeColor.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 53307;
        }

        return var5 != 0;
    }

    private ShaderProgramKey getShaderProgramKey() {
        ShaderProgramKey programKey112 = null;

        if (this.mode.getSelected() != this.coreCaustic) {
            if (this.mode.getSelected() == this.coreNebula) {
                programKey112 = programKey11;
            } else if (this.mode.getSelected() != this.sunset) {
                programKey112 = programKey12;
            } else {
                programKey112 = programKey13;
            }
        } else {
            programKey112 = programKey10;
        }

        return programKey112;
    }

    private ShaderProgramKey id_2557() {
        if (this.mode.getSelected() == null) {
            return programKey;
        }

        String name = this.mode.getSelected().getName();
        int var2 = -1;
        switch (name.hashCode()) {
            case -2073142414:
                if (name.equals("Caustic")) {
                    var2 = 0;
                }
                break;
            case -1992528846:
                if (name.equals("Voronoi")) {
                    var2 = 6;
                }
                break;
            case -1965582497:
                if (name.equals("Nebula")) {
                    var2 = 1;
                }
                break;
            case -1901891230:
                if (name.equals("Plasma")) {
                    var2 = 5;
                }
                break;
            case -959053505:
                if (name.equals("BlackHole")) {
                    var2 = 4;
                }
                break;
            case 80204865:
                if (name.equals("Stars")) {
                    var2 = 7;
                }
                break;
            case 1381026029:
                if (name.equals("Starfall")) {
                    var2 = 3;
                }
                break;
            case 1972453248:
                if (name.equals("Aurora")) {
                    var2 = 2;
                }
        }
        return switch (var2) {
            case 0 -> programKey2;
            case 1 -> programKey3;
            case 2 -> programKey4;
            case 3 -> programKey5;
            case 4 -> programKey6;
            case 5 -> programKey7;
            case 6 -> programKey8;
            case 7 -> programKey9;
            default -> programKey;
        };
    }

    public void onRender3D() {
        if (mc.player != null && mc.world != null) {
            if (this.lastTime < 0L) {
                this.lastTime = System.currentTimeMillis();
            }

            float var1 = (float)(System.currentTimeMillis() - this.lastTime) / 1000.0F;
            float framebufferWidth = mc.getWindow().getFramebufferWidth();
            float framebufferHeight = mc.getWindow().getFramebufferHeight();
            ClientColor color = this.themeColor.isEnabled() ? ThemeColorSetting.AutoToolModule() : this.customColor.getColor();
            float var5 = color.getRed() / 255.0F;
            float var6 = color.getGreen() / 255.0F;
            float var7 = color.getBlue() / 255.0F;
            if (this.id_2512()) {
                this.id_2563(this.getShaderProgramKey(), var1, var5, var6, var7);
            } else {
                this.id_2548(this.id_2557(), var1, framebufferWidth, framebufferHeight, var5, var6, var7);
            }
        }
    }

    private void id_2563(ShaderProgramKey shaderProgramKey, float var2, float var3, float var4, float var5) {
        Matrix4f matrix = new Matrix4f(RenderSystem.getProjectionMatrix());
        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        modelViewStack.pushMatrix();
        modelViewStack.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f(), ProjectionType.ORTHOGRAPHIC);

        try {
            ShaderProgram shaderProgram = RenderSystem.setShader(shaderProgramKey);
            if (shaderProgram != null) {
                Camera camera = mc.gameRenderer.getCamera();
                setUniform(shaderProgram, "Time", var2 * this.speed.getValue());
                id_2546(shaderProgram, "Accent", var3, var4, var5);
                setUniform(shaderProgram, "CameraYaw", (float)Math.toRadians(-camera.getYaw()));
                setUniform(shaderProgram, "CameraPitch", (float)Math.toRadians(camera.getPitch()));
                if (shaderProgram.getUniform("ColorModulator") != null) {
                    shaderProgram.getUniform("ColorModulator").set(1.0F, 1.0F, 1.0F, this.alpha.getValue());
                }

                beginRendering();
                Matrix4f matrix2 = new Matrix4f();
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                buffer.vertex(matrix2, -1.0F, -1.0F, 1.0F).texture(0.0F, 0.0F).color(-1);
                buffer.vertex(matrix2, 1.0F, -1.0F, 1.0F).texture(1.0F, 0.0F).color(-1);
                buffer.vertex(matrix2, 1.0F, 1.0F, 1.0F).texture(1.0F, 1.0F).color(-1);
                buffer.vertex(matrix2, -1.0F, 1.0F, 1.0F).texture(0.0F, 1.0F).color(-1);
                BufferRenderer.drawWithGlobalProgram(buffer.end());
                return;
            }
        } finally {
            endRendering(matrix);
            modelViewStack.popMatrix();
        }
    }

    private static void beginRendering() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
    }

    private static void endRendering(Matrix4f projectionMatrix) {
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.depthFunc(515);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setProjectionMatrix(projectionMatrix, ProjectionType.PERSPECTIVE);
    }
}
