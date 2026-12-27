package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "FriendRender", category = ModuleCategory.RENDER, desc = "Renders extra friend visuals")
public class FriendRenderModule extends ModuleBase {
    private static FriendRenderModule instance;
    private final BooleanSetting crystalMarker = new BooleanSetting(this, "Crystal Marker").defaultValue(true);
    private final ColorSetting markerColor = new ColorSetting(this, "Marker Color", this::id_9439)
        .defaultColor(
            new ClientColor(
                55.0F,
                255.0F,
                95.0F,
                255.0F
            )
        );
    private final SliderSetting markerAlpha = new SliderSetting(this, "Marker Alpha", this::Cls_715)
        .min(0.1F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.86F);
    private final SliderSetting markerSize = new SliderSetting(this, "Marker Size", this::id_9441)
        .min(0.12F)
        .max(0.75F)
        .step(0.02F)
        .defaultValue(0.28F);
    private final SliderSetting markerHeight = new SliderSetting(this, "Marker Height", this::id_9442)
        .min(0.3F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(1.25F);
    private final SliderSetting spinSpeed = new SliderSetting(this, "Spin Speed", this::id_9443)
        .min(0.0F)
        .max(4.0F)
        .step(0.1F)
        .defaultValue(0.0F);
    private final SliderSetting bobAmount = new SliderSetting(this, "Bob Amount", this::id_9445)
        .min(0.0F)
        .max(0.3F)
        .step(0.01F)
        .defaultValue(0.05F);
    private final BooleanSetting pulse = new BooleanSetting(this, "Pulse", this::id_9447).defaultValue(true);
    private final BooleanSetting markerOutline = new BooleanSetting(this, "Marker Outline", this::Cls_147).defaultValue(true);
    private final SliderSetting outlineWidth = new SliderSetting(this, "Outline Width", this::id_8292)
        .min(0.5F)
        .max(4.0F)
        .step(0.1F)
        .defaultValue(1.5F);
    private final BooleanSetting throughWalls = new BooleanSetting(this, "Through Walls", this::id_4136).defaultValue(false);
    private final BooleanSetting stylizedModel = new BooleanSetting(this, "Stylized Model").defaultValue(true);
    private final SliderSetting bodyScale = new SliderSetting(this, "Body Scale", this::id_9451)
        .min(0.25F)
        .max(1.1F)
        .step(0.05F)
        .defaultValue(0.55F);
    private final SliderSetting headScale = new SliderSetting(this, "Head Scale", this::id_9452)
        .min(1.0F)
        .max(2.8F)
        .step(0.05F)
        .defaultValue(1.9F);
    private final SliderSetting skinLayerScale = new SliderSetting(this, "Skin Layer Scale", this::id_9454)
        .min(0.8F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(1.28F);
    private final SliderSetting armScale = new SliderSetting(this, "Arm Scale", this::id_9455)
        .min(0.35F)
        .max(1.2F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final SliderSetting legScale = new SliderSetting(this, "Leg Scale", this::id_9456)
        .min(0.35F)
        .max(1.2F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final BooleanSetting renderInvisible = new BooleanSetting(this, "Render Invisible").defaultValue(false);
    private final BooleanSetting includeSelf = new BooleanSetting(this, "Include Self").defaultValue(false);
    private final SliderSetting maxDistance = new SliderSetting(this, "Max Distance")
        .min(8.0F)
        .max(256.0F)
        .step(4.0F)
        .defaultValue(96.0F);
    private long lastTime;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_9336 = -1130501938;
    private static final int id_9460 = -526706458;

    public FriendRenderModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        this.lastTime = System.nanoTime();
    }

    public static FriendRenderModule getInstance() {
        return instance;
    }

    private boolean id_4136() {
        int var5 = !this.crystalMarker.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 58094;
        }

        return var5 != 0;
    }

    public boolean isFriend(PlayerEntityRenderState playerEntityRenderState) {
        if (this.isEnabled() && this.stylizedModel.isEnabled() && playerEntityRenderState != null && mc.player != null && mc.world != null) {
            if ((!playerEntityRenderState.invisible || this.renderInvisible.isEnabled()) && !playerEntityRenderState.spectator && playerEntityRenderState.name != null) {
                return playerEntityRenderState.id != mc.player.getId()
                    ? this.isFriend(playerEntityRenderState.name)
                    : this.includeSelf.isEnabled() && mc.options.getPerspective() != Perspective.FIRST_PERSON && this.isFriend(playerEntityRenderState.name);
            } else {
                return false;
            }
        } else {
            int var7 = 0;
            if (LauncherSession.getStateCode() == 0) {
                var7 = 0 ^ '\u86F4';
            }

            return var7 != 0;
        }
    }

    private void drawPlayer(MatrixStack matrices, float delta) {
        Camera camera = mc.gameRenderer.getCamera();
        double var4 = MathHelper.square(this.maxDistance.getValue());
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        if (this.throughWalls.isEnabled()) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
        }

        for (PlayerEntity entity : mc.world.getPlayers()) {
            if (this.id_9465(entity, var4)) {
                this.drawPlayer(matrices, entity, camera, delta);
            }
        }

        RenderSystem.lineWidth(1.0F);
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void drawPlayer(MatrixStack matrices, PlayerEntity entity, Camera camera, float delta) {
        Vec3d pos = camera.getPos();
        double x = MathHelper.lerp(delta, entity.prevX, entity.getX()) - pos.x;
        double var8 = MathHelper.lerp(delta, entity.prevY, entity.getY()) - pos.y + entity.getHeight() + this.markerHeight.getValue();
        double z = MathHelper.lerp(delta, entity.prevZ, entity.getZ()) - pos.z;
        double var12 = (System.nanoTime() - this.lastTime) / 1.0E9;
        double var14 = var12 * 2.15 + entity.getId() * 0.73;
        float var16 = this.bobAmount.getValue() <= 0.0F ? 0.0F : (float)Math.sin(var14) * this.bobAmount.getValue();
        float deg = entity.getId() * 19.0F;
        float var18 = this.pulse.isEnabled() ? (float)(0.9 + 0.1 * Math.sin(var12 * 2.65 + entity.getId() * 0.4)) : 1.0F;
        float var19 = this.pulse.isEnabled() ? (float)(1.0 + 0.055 * Math.sin(var12 * 2.25 + entity.getId() * 0.55)) : 1.0F;
        ClientColor color = this.markerColor.getColor();
        float red = this.clamp01(color.getRed() / 255.0F * var18);
        float green = this.clamp01(color.getGreen() / 255.0F * var18);
        float blue = this.clamp01(color.getBlue() / 255.0F * var18);
        float markerAlpha = this.markerAlpha.getValue();
        matrices.push();
        matrices.translate(x, var8 + var16, z);
        if (this.spinSpeed.getValue() > 0.001F) {
            deg += (float)(var12 * 120.0 * this.spinSpeed.getValue());
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(deg));
        }

        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        float var26 = this.markerSize.getValue() * var19;
        this.id_9466(positionMatrix, var26, red, green, blue, markerAlpha);
        if (this.markerOutline.isEnabled()) {
            this.id_9467(positionMatrix, var26, red, green, blue, Math.min(1.0F, markerAlpha + 0.18F));
        }

        matrices.pop();
    }

    private boolean id_9443() {
        return !this.crystalMarker.isEnabled();
    }

    private boolean Cls_715() {
        return !this.crystalMarker.isEnabled();
    }

    private boolean id_9441() {
        return !this.crystalMarker.isEnabled();
    }

    private boolean id_9439() {
        return !this.crystalMarker.isEnabled();
    }

    private boolean id_9442() {
        return !this.crystalMarker.isEnabled();
    }

    private boolean id_9454() {
        return !this.stylizedModel.isEnabled();
    }

    private boolean id_8292() {
        return !this.crystalMarker.isEnabled() || !this.markerOutline.isEnabled();
    }

    private boolean id_9451() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.stylizedModel.isEnabled();
        }
    }

    private boolean Cls_147() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.crystalMarker.isEnabled();
        }
    }

    private boolean id_9447() {
        int var4 = !this.crystalMarker.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 63769;
        }

        return var4 != 0;
    }

    private boolean id_9452() {
        int var4 = !this.stylizedModel.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 33733;
        }

        return var4 != 0;
    }

    private boolean id_9445() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.crystalMarker.isEnabled();
        }
    }

    private boolean id_9456() {
        return !this.stylizedModel.isEnabled();
    }

    private void onRender3D(Render3DEvent event) {
        if (this.crystalMarker.isEnabled()) {
            if (mc.player != null) {
                if (mc.world != null) {
                    this.drawPlayer(event.getMatrices(), event.getTickDelta());
                }
            }
        }
    }

    private boolean id_9455() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.stylizedModel.isEnabled();
        }
    }

    private void addLine(
        BufferBuilder buffer,
        Matrix4f matrix,
        float x,
        float y,
        float z,
        float x2,
        float y2,
        float z2,
        float red,
        float green,
        float blue,
        float alpha
    ) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
    }

    private float clamp01(float value) {
        return MathHelper.clamp(value, 0.0F, 1.0F);
    }

    private void id_9466(Matrix4f matrix, float var2, float red, float green, float blue, float alpha) {
        float var7 = var2 * 0.44F;
        float y = var2 * 0.78F;
        float y2 = -var2 * 0.64F;
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);

        for (int i = 0; i < 4; i++) {
            float value = (float)(1.5707963267948966 * i + 0.7853981633974483);
            float value2 = value + 1.5707964F;
            float x = MathHelper.cos(value) * var7;
            float z = MathHelper.sin(value) * var7;
            float x2 = MathHelper.cos(value2) * var7;
            float z2 = MathHelper.sin(value2) * var7;
            buffer.vertex(matrix, 0.0F, y, 0.0F).color(this.clamp01(red * 1.12F), this.clamp01(green * 1.12F), this.clamp01(blue * 1.12F), alpha);
            buffer.vertex(matrix, x, 0.0F, z).color(red, green, blue, alpha);
            buffer.vertex(matrix, x2, 0.0F, z2).color(red, green, blue, alpha);
            buffer.vertex(matrix, 0.0F, y2, 0.0F).color(this.clamp01(red * 0.82F), this.clamp01(green * 0.82F), this.clamp01(blue * 0.82F), alpha);
            buffer.vertex(matrix, x2, 0.0F, z2).color(red, green, blue, alpha);
            buffer.vertex(matrix, x, 0.0F, z).color(red, green, blue, alpha);
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private void id_9467(Matrix4f matrix, float var2, float red, float green, float blue, float alpha) {
        float var7 = var2 * 0.44F;
        float y = var2 * 0.78F;
        float y2 = -var2 * 0.64F;
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.lineWidth(this.outlineWidth.getValue());
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        for (int i = 0; i < 4; i++) {
            float value = (float)(1.5707963267948966 * i + 0.7853981633974483);
            float value2 = value + 1.5707964F;
            float x = MathHelper.cos(value) * var7;
            float z = MathHelper.sin(value) * var7;
            float x2 = MathHelper.cos(value2) * var7;
            float z2 = MathHelper.sin(value2) * var7;
            this.addLine(buffer, matrix, 0.0F, y, 0.0F, x, 0.0F, z, red, green, blue, alpha);
            this.addLine(buffer, matrix, 0.0F, y2, 0.0F, x, 0.0F, z, red, green, blue, alpha);
            this.addLine(buffer, matrix, x, 0.0F, z, x2, 0.0F, z2, red, green, blue, alpha);
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private boolean id_9465(PlayerEntity entity, double var2) {
        if (entity == null || entity.isRemoved() || entity.isSpectator()) {
            return false;
        } else if (entity.isInvisible() && !this.renderInvisible.isEnabled()) {
            return false;
        } else {
            return entity == mc.player
                ? this.includeSelf.isEnabled() && mc.options.getPerspective() != Perspective.FIRST_PERSON && this.isFriend(entity.getName().getString())
                : this.isFriend(entity.getName().getString()) && mc.player.squaredDistanceTo(entity) <= var2;
        }
    }

    public ModelPartScaler computeModelPartScaler(MatrixStack matrices, BipedEntityModel bipedEntityModel) {
        if (matrices != null && bipedEntityModel != null) {
            ModelPartScaler modelPartScaler = new ModelPartScaler();
            float bodyScale = this.bodyScale.getValue();
            float armScale = this.armScale.getValue();
            float legScale = this.legScale.getValue();
            modelPartScaler.updateMatrices(matrices);
            matrices.translate(0.0F, 1.5F * (1.0F - bodyScale), 0.0F);
            matrices.scale(bodyScale, bodyScale, bodyScale);
            modelPartScaler.scale(bipedEntityModel.head, this.headScale.getValue());
            modelPartScaler.scale(bipedEntityModel.rightArm, armScale);
            modelPartScaler.scale(bipedEntityModel.leftArm, armScale);
            modelPartScaler.scale(bipedEntityModel.rightLeg, legScale);
            modelPartScaler.scale(bipedEntityModel.leftLeg, legScale);
            if (bipedEntityModel instanceof PlayerEntityModel playerEntityModel) {
                modelPartScaler.scale(playerEntityModel.hat, this.skinLayerScale.getValue());
                modelPartScaler.scale(playerEntityModel.rightSleeve, armScale);
                modelPartScaler.scale(playerEntityModel.leftSleeve, armScale);
                modelPartScaler.scale(playerEntityModel.rightPants, legScale);
                modelPartScaler.scale(playerEntityModel.leftPants, legScale);
            }

            return modelPartScaler;
        } else {
            return ModelPartScaler.createModelPartScaler();
        }
    }

    private boolean isFriend(String name) {
        return name != null && Moondlc.getInstance().getFriendManager().isFriend(name);
    }
}
