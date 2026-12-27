package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Jump Circles", category = ModuleCategory.RENDER, desc = "Draws animated Vega circles when you jump")
public final class JumpCirclesModule extends ModuleBase {
    private static final Identifier circleTexture = texture("default/circle.png");
    private static final Identifier konchalTexture = texture("default/konchal.png");
    private static final Identifier leanTexture = Moondlc.id("images/circle/lean.png");
    private static final Identifier glowTexture = Moondlc.id("images/circle/glow_fat.png");
    private static final Identifier[] cubicalFrames = frames("animation1", 100);
    private static final Identifier[] leechesFrames = frames("animation2", 200);
    private final SliderSetting maxTime = new SliderSetting(this, "Max Time", this::id_5831)
        .min(2000.0F)
        .max(8000.0F)
        .step(100.0F)
        .defaultValue(3500.0F)
        .suffix("ms");
    private final SliderSetting range = new SliderSetting(this, "Range", this::id_5831)
        .min(1.0F)
        .max(3.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    private final ModeSetting texture = new ModeSetting(this, "Texture");
    private final ModeOption circle = new ModeOption(this.texture, "Circle");
    private final ModeOption konchalEbal = new ModeOption(this.texture, "KonchalEbal");
    private final ModeOption cubicalPieces = new ModeOption(this.texture, "CubicalPieces");
    private final ModeOption leeches = new ModeOption(this.texture, "Leeches");
    private final ModeOption lean = new ModeOption(this.texture, "Lean");
    private final ModeOption glow = new ModeOption(this.texture, "Glow");
    private final ModeOption mercury = new ModeOption(this.texture, "Mercury");
    private final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    private final ModeOption client = new ModeOption(this.colorMode, "Client");
    private final ModeOption rainbow = new ModeOption(this.colorMode, "Rainbow").select();
    private final ModeOption picker = new ModeOption(this.colorMode, "Picker");
    private final ModeOption pickerFade = new ModeOption(this.colorMode, "Picker Fade");
    private final ColorSetting primaryColor = new ColorSetting(this, "Primary Color", this::id_11053)
        .defaultColor(
            new ClientColor(
                255.0F, 80.0F, 0.0F, 255.0F
            )
        );
    private final ColorSetting secondaryColor = new ColorSetting(this, "Secondary Color", this::id_11054)
        .defaultColor(
            new ClientColor(
                255.0F,
                142.0F,
                0.0F,
                255.0F
            )
        );
    private final BooleanSetting deepestLight = new BooleanSetting(this, "Deepest Light", this::id_5831).defaultValue(true);
    private final SliderSetting mercuryLayers = new SliderSetting(this, "Mercury Layers", this::Cls_006)
        .min(2.0F)
        .max(18.0F)
        .step(1.0F)
        .defaultValue(14.0F);
    private final SliderSetting mercuryHeight = new SliderSetting(this, "Mercury Height", this::id_5705)
        .min(0.01F)
        .max(0.08F)
        .step(0.005F)
        .defaultValue(0.03F);
    private final SliderSetting size = new SliderSetting(this, "Size", this::id_10196)
        .min(0.1F)
        .max(3.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    private final SliderSetting lifeTime = new SliderSetting(this, "Life Time", this::id_11058)
        .min(1.0F)
        .max(30.0F)
        .step(1.0F)
        .defaultValue(10.0F);
    private final SliderSetting spawnDur = new SliderSetting(this, "Spawn Dur", this::id_11059)
        .min(1.0F)
        .max(30.0F)
        .step(1.0F)
        .defaultValue(6.0F);
    private final SliderSetting dyingDur = new SliderSetting(this, "Dying Dur", this::id_11060)
        .min(1.0F)
        .max(30.0F)
        .step(1.0F)
        .defaultValue(4.0F);
    private final List<JumpCircle> jumpCircles = new ArrayList<>();
    private int id_8931;
    private long lastTime;
    private int Cls_065;
    private boolean id_7770;
    private final EventListener<EntityJumpEvent> entityJumpListener = this::onEntityJump;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_11063 = -2045827420;
    private static final int id_9903 = -227169343;

    private static Identifier texture(String path) {
        return Identifier.of("minecraft", "vegaline/modules/jumpcircles/" + path);
    }

    private static Identifier[] frames(String animation, int count) {
        Identifier[] frames = new Identifier[count];
        for (int i = 0; i < count; i++) {
            frames[i] = texture("animated/" + animation + "/circleframe_" + (i + 1) + ".png");
        }

        return frames;
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.jumpCircles.clear();
        this.id_8931 = 0;
        this.id_7770 = false;
    }

    private int getColorAt(int var1, float value) {
        int color;
        if (this.rainbow.isSelected()) {
            float var4 = (float)(this.lastTime % 3000L) / 3000.0F
                + var1 / 360.0F;
            color = -16777216
                | Color.HSBtoRGB(var4 - (float)Math.floor(var4), 0.72F, 1.0F) & 16777215;
        } else if (this.picker.isSelected()) {
            color = this.primaryColor.getColor().toArgb();
        } else if (this.pickerFade.isSelected()) {
            float delta = 0.5F
                + 0.5F
                    * (float)Math.sin(
                        this.lastTime / 300.0
                            + var1 * 0.045
                    );
            color = interpolateColor(this.primaryColor.getColor().toArgb(), this.secondaryColor.getColor().toArgb(), delta);
        } else {
            color = this.Cls_065;
        }

        color = interpolateColor(color, -1, 0.125F);
        int var9 = MathHelper.clamp(Math.round((color >>> 24) * MathHelper.clamp(value, 0.0F, 1.0F)), 0, 255);
        int var12 = var9 << 24 | color & 16777215;
        if (LauncherSession.getStateCode() == 0) {
            var12 ^= 51364;
        }

        return var12;
    }

    private boolean id_5831() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.lean != null && this.glow != null && (this.lean.isSelected() || this.glow.isSelected());
        }
    }

    private boolean id_11054() {
        int var6 = !this.pickerFade.isSelected() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 37543;
        }

        return var6 != 0;
    }

    private boolean Cls_006() {
        return !this.mercury.isSelected();
    }

    private boolean id_11053() {
        int var6 = !this.picker.isSelected() && !this.pickerFade.isSelected() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 34245;
        }

        return var6 != 0;
    }

    private void onRender3D(Render3DEvent event) {
        if (!this.jumpCircles.isEmpty() && mc.player != null && mc.world != null) {
            this.lastTime = System.currentTimeMillis();
            Iterator iterator = this.jumpCircles.iterator();

            while (iterator.hasNext()) {
                if (((JumpCircle)iterator.next()).getProgress(this.lastTime) >= 1.0F) {
                    iterator.remove();
                }
            }

            if (!this.jumpCircles.isEmpty()) {
                this.Cls_065 = ThemeColorSetting.AutoToolModule().toArgb();
                RenderSystem.enableBlend();
                if (this.id_5831()) {
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.depthMask(false);
                RenderSystem.disableCull();
                RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                try {
                    Vec3d pos = mc.gameRenderer.getCamera().getPos();

                    for (JumpCircle jumpCircle : this.jumpCircles) {
                        this.id_11070(event.getMatrices(), jumpCircle, pos);
                    }

                    this.id_7770 = false;
                } catch (RuntimeException exception) {
                    if (!this.id_7770) {
                        Moondlc.LOGGER.error("Failed to render Jump Circles", exception);
                        this.id_7770 = true;
                    }
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.enableDepthTest();
                    RenderSystem.enableCull();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableBlend();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                }
            }
        }
    }

    private boolean id_11059() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.id_5831();
    }

    private boolean id_11060() {
        return !this.id_5831();
    }

    private void onEntityJump(EntityJumpEvent event) {
        if (event.getEntity() == mc.player && mc.player != null && mc.world != null) {
            if (this.jumpCircles.size() >= 128) {
                this.jumpCircles.removeFirst();
            }

            long now = System.currentTimeMillis();
            if (this.id_5831()) {
                float var4 = this.spawnDur.getValue() * 50.0F;
                float var5 = this.lifeTime.getValue() * 50.0F;
                float var6 = this.dyingDur.getValue() * 50.0F;
                this.jumpCircles
                    .add(
                        new JumpCircle(
                            mc.player.getPos().add(0.0, 0.15, 0.0),
                            this.id_8931++,
                            var4 + var5 + var6,
                            now,
                            var4,
                            var5,
                            var6
                        )
                    );
            } else {
                Vec3d velocity = mc.player.getVelocity();
                Vec3d position = mc.player
                    .getPos()
                    .add(
                        velocity.x * 2.0,
                        0.0,
                        velocity.z * 2.0
                    );
                this.jumpCircles.add(new JumpCircle(this.computePosition(position), this.id_8931++, this.maxTime.getValue(), now, 0.0F, 0.0F, 0.0F));
            }
        }
    }

    private Vec3d computePosition(Vec3d position) {
        BlockPos pos = BlockPos.ofFloored(position.x, position.y - 0.05, position.z);
        BlockState blockState = mc.world.getBlockState(pos);
        VoxelShape collisionShape = blockState.getCollisionShape(mc.world, pos);
        double y = position.y + 0.01;
        if (!collisionShape.isEmpty()) {
            y = pos.getY() + collisionShape.getMax(Axis.Y) + 0.01;
        } else if (blockState.isOf(Blocks.SNOW) || blockState.isOf(Blocks.SOUL_SAND)) {
            y += 0.14;
        }

        return new Vec3d(position.x, y, position.z);
    }

    private boolean id_5705() {
        int var6 = !this.mercury.isSelected() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 31925;
        }

        return var6 != 0;
    }

    private boolean id_11058() {
        int var5 = !this.id_5831() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 761;
        }

        return var5 != 0;
    }

    private static float triangleWave(float progress) {
        return (progress > 0.5F ? 1.0F - progress : progress) * 2.0F;
    }

    private void drawJumpCircle(MatrixStack matrices, JumpCircle jumpCircle, Vec3d pos) {
        float var4 = (float)(this.lastTime - jumpCircle.lastTime);
        float value2;
        if (var4 < jumpCircle.id_7893) {
            value2 = (float)Math.sin(
            MathHelper.clamp(var4 / jumpCircle.id_7893, 0.0F, 1.0F)
                * 3.141592653589793
                * 0.5
        );
        } else if (var4 < jumpCircle.id_7893 + jumpCircle.id_7894) {
            value2 = 1.0F;
        } else {
            float value = (var4 - jumpCircle.id_7893 - jumpCircle.id_7894) / jumpCircle.id_5070;
            value2 = 1.0F - ((float)Math.sin(
            MathHelper.clamp(MathHelper.clamp(value, 0.0F, 1.0F), 0.0F, 1.0F)
                * 3.141592653589793
                * 0.5
        ));
        }

        if (!(value2 <= 0.001F)) {
            RenderSystem.setShaderTexture(0, this.lean.isSelected() ? leanTexture : glowTexture);
            matrices.push();
            matrices.translate(jumpCircle.position.x - pos.x, jumpCircle.position.y - pos.y, jumpCircle.position.z - pos.z);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var4 * 0.1F));
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            float x = this.size.getValue() * value2;
            int argb = id_11075(this.Cls_065, value2);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x, 0.0F, -x).texture(0.0F, 1.0F).color(argb);
            buffer.vertex(matrix, -x, 0.0F, -x).texture(1.0F, 1.0F).color(argb);
            buffer.vertex(matrix, -x, 0.0F, x).texture(1.0F, 0.0F).color(argb);
            buffer.vertex(matrix, x, 0.0F, x).texture(0.0F, 0.0F).color(argb);
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            matrices.pop();
        }
    }

    private static float easeOutBack(float var0) {
        float var1 = 0.0F;
        float var2 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        var1 = var0 - 1.0F;
        var2 = 1.0F
            + 2.70158F * var1 * var1 * var1
            + 1.70158F * var1 * var1;
        return var2;
    }

    private void id_11076(Matrix4f matrix, float z2, int var3, float value2) {
        float var5 = this.Cls_397();
        if (!(var5 <= 0.0F)) {
            int var6 = Math.max(2, Math.round(18.0F * value2));
            if (!(value2 * var5 * (1.0F - 1.0F / var6) <= 0.003921569F)) {
                float var7 = z2 * value2 * 0.5F;
                float var8 = z2 / 6.0F;
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

                for (int i = 1; i <= var6; i++) {
                    float delta = (float)i / var6;
                    float value = MathHelper.lerp(delta, value2 * var5, 0.0F);
                    if (!(value <= 0.003921569F)) {
                        float var13 = easeOutCirc(triangleWave(MathHelper.clamp(delta - 1.5F / var6, 0.0F, 1.0F))) * var8;
                        float z = z2 + var13;
                        float y = var7 * delta;
                        buffer.vertex(matrix, -z, y, -z).texture(0.0F, 0.0F).color(darken(this.getColorAt(var3, value)));
                        buffer.vertex(matrix, -z, y, z).texture(0.0F, 1.0F).color(darken(this.getColorAt(var3 + 324, value)));
                        buffer.vertex(matrix, z, y, z).texture(1.0F, 1.0F).color(darken(this.getColorAt(var3 + 648, value)));
                        buffer.vertex(matrix, z, y, -z).texture(1.0F, 0.0F).color(darken(this.getColorAt(var3 + 972, value)));
                    }
                }

                BufferRenderer.drawWithGlobalProgram(buffer.end());
            }
        }
    }

    private static float id_7560(float var0) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (var0 <= 0.0F) {
            return 0.0F;
        }

        if (var0 >= 1.0F) {
            return 1.0F;
        }

        double var1 = 1.3962634015954636;
        return var0 < 0.5F
            ? (float)(
                -(
                        Math.pow(
                                2.0,
                                20.0F * var0 - 10.0F
                            )
                            * Math.sin(
                                (20.0F * var0 - 11.125F) * var1
                            )
                    )
                    * 0.5
            )
            : (float)(
                Math.pow(
                            2.0,
                            -20.0F * var0
                                + 10.0F
                        )
                        * Math.sin(
                            (20.0F * var0 - 11.125F) * var1
                        )
                        * 0.5
                    + 1.0
            );
    }

    private Identifier computeIdentifier(int var1, float var2) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else if (this.cubicalPieces.isSelected()) {
            int value = (int)(
                (this.lastTime + var1 * 30L)
                    % 1500L
                    * cubicalFrames.length
                    / 1500L
            );
            return cubicalFrames[MathHelper.clamp(value, 0, cubicalFrames.length - 1)];
        } else if (this.leeches.isSelected()) {
            float var3 = (var2 + 0.6F) % 1.0F;
            int var4 = Math.min((int)(var3 * (leechesFrames.length - 0.5F)), leechesFrames.length - 1);
            return leechesFrames[Math.max(0, var4)];
        } else {
            return this.konchalEbal.isSelected() ? konchalTexture : circleTexture;
        }
    }

    private float Cls_397() {
        float var1 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (this.circle.isSelected()) {
            var1 = 0.05F;
        } else if (!this.konchalEbal.isSelected()) {
            if (!this.cubicalPieces.isSelected()) {
                var1 = 0.15F;
            } else {
                var1 = 0.08F;
            }
        } else {
            var1 = 0.04F;
        }

        return var1;
    }

    private static float id_6427(float var0) {
        float var1 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (var0 <= 0.0F) {
            var1 = 0.0F;
        } else if (!(var0 >= 1.0F)) {
            var1 = (float)(
                Math.pow(2.0, -10.0F * var0)
                        * Math.sin(
                            (var0 * 10.0F - 0.75F)
                                * 2.0943951023931953
                        )
                    + 1.0
            );
        } else {
            var1 = 1.0F;
        }

        return var1;
    }

    private static int id_11075(int var0, float value) {
        int var2 = MathHelper.clamp(Math.round((var0 >>> 24) * MathHelper.clamp(value, 0.0F, 1.0F)), 0, 255);
        return var2 << 24 | var0 & 16777215;
    }

    private void id_11070(MatrixStack matrices, JumpCircle jumpCircle, Vec3d pos) {
        if (this.id_5831()) {
            this.drawJumpCircle(matrices, jumpCircle, pos);
        } else if (this.mercury.isSelected()) {
            this.id_2589(matrices, jumpCircle, pos);
        } else {
            float progress = jumpCircle.getProgress(this.lastTime);
            float var5 = 1.0F - progress;
            float var6 = triangleWave(progress);
            float value = easeOutCirc(var6);
            if (var5 < 0.5F) {
                value *= id_11086(value);
            }

            float var8 = (var5 > 0.5F ? id_6427(var6 * var6) : easeOutBack(var6)) * this.range.getValue();
            if (!(var8 <= 0.001F) && !(value <= 0.001F)) {
                float deg = id_7560(var6) * 90.0F / (1.0F + var6);
                Identifier id = this.computeIdentifier(jumpCircle.id_7892, var5);
                RenderSystem.setShaderTexture(0, id);
                matrices.push();
                matrices.translate(jumpCircle.position.x - pos.x, jumpCircle.position.y - pos.y, jumpCircle.position.z - pos.z);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(deg));
                Matrix4f matrix = matrices.peek().getPositionMatrix();
                float z = var8 * 0.5F;
                int var13 = jumpCircle.id_7892 * 30;
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                buffer.vertex(matrix, -z, 0.0F, -z).texture(0.0F, 0.0F).color(this.getColorAt(var13, value));
                buffer.vertex(matrix, -z, 0.0F, z).texture(0.0F, 1.0F).color(this.getColorAt(var13 + 324, value));
                buffer.vertex(matrix, z, 0.0F, z).texture(1.0F, 1.0F).color(this.getColorAt(var13 + 648, value));
                buffer.vertex(matrix, z, 0.0F, -z).texture(1.0F, 0.0F).color(this.getColorAt(var13 + 972, value));
                BufferRenderer.drawWithGlobalProgram(buffer.end());
                if (this.deepestLight.isEnabled()) {
                    this.id_11076(matrix, z, var13, value);
                }

                matrices.pop();
            }
        }
    }

    private void id_2589(MatrixStack matrices, JumpCircle jumpCircle, Vec3d pos) {
        float progress = jumpCircle.getProgress(this.lastTime);
        float var5 = easeOutBack(MathHelper.clamp((float)(this.lastTime - jumpCircle.lastTime) / 700.0F, 0.0F, 1.0F));
        float var6 = progress <= 0.55F ? 1.0F : 1.0F - (float)Math.pow(MathHelper.clamp((progress - 0.55F) / 0.45F, 0.0F, 1.0F), 3.0);
        float var7 = this.range.getValue() * var5 * 0.5F;
        if (!(var7 <= 0.001F) && !(var6 <= 0.001F)) {
            RenderSystem.setShaderTexture(0, circleTexture);
            matrices.push();
            matrices.translate(jumpCircle.position.x - pos.x, jumpCircle.position.y - pos.y, jumpCircle.position.z - pos.z);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float)(this.lastTime - jumpCircle.lastTime) * 0.018F));
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            int var9 = jumpCircle.id_7892 * 30;
            int mercuryLayers = Math.round(this.mercuryLayers.getValue());
            float mercuryHeight = this.mercuryHeight.getValue();
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

            for (int i = 0; i < mercuryLayers; i++) {
                float var14 = (float)i / mercuryLayers;
                float value = var6 * (1.0F - var14) * 0.5F;
                if (!(value <= 0.003921569F)) {
                    float z = var7 * (1.0F + var14 * 0.08F);
                    float y = i * mercuryHeight;
                    buffer.vertex(matrix, -z, y, -z).texture(0.0F, 0.0F).color(this.getColorAt(var9 + 90, value));
                    buffer.vertex(matrix, -z, y, z).texture(0.0F, 1.0F).color(this.getColorAt(var9 + 360, value));
                    buffer.vertex(matrix, z, y, z).texture(1.0F, 1.0F).color(this.getColorAt(var9 + 630, value));
                    buffer.vertex(matrix, z, y, -z).texture(1.0F, 0.0F).color(this.getColorAt(var9 + 900, value));
                }
            }

            BuiltBuffer built = buffer.endNullable();
            if (built != null) {
                BufferRenderer.drawWithGlobalProgram(built);
            }

            matrices.pop();
        }
    }

    private static float easeOutCirc(float var0) {
        return (float)Math.sqrt(Math.max(0.0F, 1.0F - (var0 - 1.0F) * (var0 - 1.0F)));
    }

    private static float id_11086(float value) {
        if (value <= 0.0F) {
            return 0.0F;
        } else if (value >= 1.0F) {
            return 1.0F;
        } else {
            return value < 0.5F
                ? (float)Math.pow(
                        2.0,
                        20.0F * value
                            - 10.0F
                    )
                    * 0.5F
                : (
                        2.0F
                            - (float)Math.pow(
                                2.0,
                                -20.0F * value + 10.0F
                            )
                    )
                    * 0.5F;
        }
    }

    private static int interpolateColor(int color, int color2, float delta) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        delta = MathHelper.clamp(delta, 0.0F, 1.0F);
        var3 = Math.round((float)MathHelper.lerp(delta, color >>> 24, color2 >>> 24));
        var4 = Math.round(
            MathHelper.lerp(
                delta,
                color >> 16 & 255,
                color2 >> 16 & 255
            )
        );
        var5 = Math.round(
            MathHelper.lerp(
                delta,
                color >> 8 & 255,
                color2 >> 8 & 255
            )
        );
        var6 = Math.round(
            MathHelper.lerp(delta, color & 255, color2 & 255)
        );
        var7 = var3 << 24 | var4 << 16 | var5 << 8 | var6;
        return var7;
    }

    private static int darken(int colorAt) {
        int var1 = colorAt >>> 24;
        int var2 = Math.round(
            (colorAt >> 16 & 255) * 0.28F
        );
        int var3 = Math.round((colorAt >> 8 & 255) * 0.28F);
        int var4 = Math.round((colorAt & 255) * 0.28F);
        return var1 << 24 | var2 << 16 | var3 << 8 | var4;
    }

    private boolean id_10196() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.id_5831();
        }
    }
}
