package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hat", category = ModuleCategory.Cls_213, desc = "Renders cosmetic hats (Crown / China Hat / Santa Hat) on players")
public final class HatModule extends ModuleBase {
    private static final Identifier GLOW_TEXTURE = Identifier.of("moondlc", "textures/images/particles/glow.png");
    private static final int SEGMENTS_HIGH = 48;
    private static final int SEGMENTS_LOW = 24;
    private static final int LAYERS_HIGH = 6;
    private static final int LAYERS_LOW = 4;
    private static final float BASE_RADIUS = 0.32F;
    private static final float PARTICLE_SIZE = 0.13F;
    private static final float LAYER_OFFSET = 0.045F;
    private static final float[] SIN_TABLE = buildTrigTable(true);
    private static final float[] COS_TABLE = buildTrigTable(false);

    private static HatModule instance;

    public final Cls_575 type = new Cls_575(this, "Type");
    public final Cls_743 crown = new Cls_743(this.type, "Crown").id_1416();
    public final Cls_743 chinaHat = new Cls_743(this.type, "China Hat");
    public final Cls_743 santaHat = new Cls_743(this.type, "Santa Hat");

    public final Cls_208 color1 = new Cls_208(this, "Color 1", this::isSantaHat)
        .id_0303(new Cls_349(255.0F, 220.0F, 255.0F, 255.0F));
    public final Cls_208 color2 = new Cls_208(this, "Color 2", this::isSantaHat)
        .id_0303(new Cls_349(130.0F, 92.0F, 255.0F, 255.0F));

    public final Cls_366 scale = new Cls_366(this, "Scale")
        .id_0154(0.5F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 glow = new Cls_366(this, "Glow", this::isSantaHat)
        .id_0154(0.1F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.7F);
    public final Cls_366 range = new Cls_366(this, "Range", this::isNotCrown)
        .id_0154(8.0F)
        .id_0155(96.0F)
        .id_0156(1.0F)
        .id_0157(48.0F);

    public final Cls_214 highDetail = new Cls_214(this, "High Detail", this::isNotCrown).id_0305(true);
    public final Cls_214 onSelf = new Cls_214(this, "On Self").id_0305(true);
    public final Cls_214 onFriends = new Cls_214(this, "On Friends").id_0305(true);
    public final Cls_214 onPlayers = new Cls_214(this, "On Players").id_0305(false);

    private boolean renderErrorLogged;
    private final Cls_255<Cls_657> onRender3D = this::handleRender3D;

    public HatModule() {
        instance = this;
    }

    public static HatModule getInstance() {
        return instance;
    }

    public static HatModule id_0170() {
        return instance;
    }

    private boolean isSantaHat() {
        return this.type.id_0172(this.santaHat);
    }

    private boolean isNotCrown() {
        return !this.type.id_0172(this.crown);
    }

    private void handleRender3D(Cls_657 event) {
        if (this.type.id_0172(this.crown)) {
            this.renderCrowns(event);
        }
    }

    private void renderChinaHats(Cls_657 event) {
        if (mc.player == null || mc.world == null) {
            return;
        }
        if (!this.onSelf.id_0179() && !this.onFriends.id_0179() && !this.onPlayers.id_0179()) {
            return;
        }

        Camera camera = mc.gameRenderer.getCamera();
        Vec3d camPos = camera.getPos();
        float tickDelta = MathHelper.clamp(event.id_0333(), 0.0F, 1.0F);
        float maxDistSq = this.range.id_0175() * this.range.id_0175();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        try {
            long now = System.currentTimeMillis();
            for (PlayerEntity player : mc.world.getPlayers()) {
                if (this.shouldRenderFor(player, camPos, maxDistSq)) {
                    this.renderPlayerChinaHat(event.id_0335(), player, camPos, tickDelta, now);
                }
            }
        } finally {
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.disableBlend();
        }
    }

    private void renderPlayerChinaHat(MatrixStack matrices, PlayerEntity player, Vec3d camPos, float tickDelta, long timeMs) {
        double x = MathHelper.lerp(tickDelta, player.prevX, player.getX());
        double y = MathHelper.lerp(tickDelta, player.prevY, player.getY());
        double z = MathHelper.lerp(tickDelta, player.prevZ, player.getZ());
        double distSq = camPos.squaredDistanceTo(x, y, z);

        int segments = this.highDetail.id_0179() && distSq < 1024.0 ? SEGMENTS_HIGH : SEGMENTS_LOW;
        float scaleVal = this.scale.id_0175();
        float radius = 0.58F * scaleVal;
        float height = 0.28F * scaleVal;
        float baseY = player.getHeight() + 0.02F;

        int c1 = this.color1.id_0337().Cls_623();
        int c2 = this.color2.id_0337().Cls_623();

        matrices.push();
        matrices.translate(x - camPos.x, y - camPos.y + baseY, z - camPos.z);
        Matrix4f m = matrices.peek().getPositionMatrix();

        BufferBuilder cone = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
        int tipColor = withAlpha(lerpAnimatedColor(c1, c2, 0.0F, timeMs), 0.72F);
        cone.vertex(m, 0.0F, height, 0.0F).color(tipColor);
        for (int i = 0; i <= segments; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / segments);
            float px = MathHelper.sin(angle) * radius;
            float pz = MathHelper.cos(angle) * radius;
            int rimColor = withAlpha(lerpAnimatedColor(c1, c2, (float) i / segments, timeMs), 0.42F);
            cone.vertex(m, px, 0.0F, pz).color(rimColor);
        }
        BufferRenderer.drawWithGlobalProgram(cone.end());

        BufferBuilder rim = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
        for (int i = 0; i <= segments; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / segments);
            float px = MathHelper.sin(angle) * radius;
            float pz = MathHelper.cos(angle) * radius;
            int lineColor = withAlpha(lerpAnimatedColor(c1, c2, (float) i / segments, timeMs), 0.92F);
            rim.vertex(m, px, 0.0F, pz).color(lineColor);
        }
        BufferRenderer.drawWithGlobalProgram(rim.end());

        matrices.pop();
    }

    private void renderSantaHats(Cls_657 event) {
        if (mc.player == null || mc.world == null) {
            return;
        }
        if (!this.onSelf.id_0179() && !this.onFriends.id_0179() && !this.onPlayers.id_0179()) {
            return;
        }

        Camera camera = mc.gameRenderer.getCamera();
        Vec3d camPos = camera.getPos();
        float tickDelta = MathHelper.clamp(event.id_0333(), 0.0F, 1.0F);
        float maxDistSq = this.range.id_0175() * this.range.id_0175();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        try {
            for (PlayerEntity player : mc.world.getPlayers()) {
                if (this.shouldRenderFor(player, camPos, maxDistSq)) {
                    this.renderPlayerSantaHat(event.id_0335(), player, camPos, tickDelta);
                }
            }
        } finally {
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.disableBlend();
        }
    }

    private void renderPlayerSantaHat(MatrixStack matrices, PlayerEntity player, Vec3d camPos, float tickDelta) {
        double x = MathHelper.lerp(tickDelta, player.prevX, player.getX());
        double y = MathHelper.lerp(tickDelta, player.prevY, player.getY());
        double z = MathHelper.lerp(tickDelta, player.prevZ, player.getZ());
        double distSq = camPos.squaredDistanceTo(x, y, z);

        int segments = this.highDetail.id_0179() && distSq < 1024.0 ? SEGMENTS_HIGH : SEGMENTS_LOW;
        float scaleVal = this.scale.id_0175();
        float radius = 0.36F * scaleVal;
        float brimHeight = 0.09F * scaleVal;
        float coneHeight = 0.44F * scaleVal;
        float baseY = player.getHeight() + 0.01F;
        float tipX = -0.10F * scaleVal;
        float tipZ = 0.08F * scaleVal;

        matrices.push();
        matrices.translate(x - camPos.x, y - camPos.y + baseY, z - camPos.z);
        Matrix4f m = matrices.peek().getPositionMatrix();

        // White fur brim band
        int furColor = 0xEEF8FAFF;
        BufferBuilder brim = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
        for (int i = 0; i <= segments; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / segments);
            float px = MathHelper.sin(angle) * radius;
            float pz = MathHelper.cos(angle) * radius;
            brim.vertex(m, px, brimHeight, pz).color(furColor);
            brim.vertex(m, px, 0.0F, pz).color(furColor);
        }
        BufferRenderer.drawWithGlobalProgram(brim.end());

        // Red Santa hat cone
        int redTip = 0xE6B81620;
        int redBase = 0xE6DC2430;
        BufferBuilder cone = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
        cone.vertex(m, tipX, coneHeight, tipZ).color(redTip);
        for (int i = 0; i <= segments; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / segments);
            float px = MathHelper.sin(angle) * (radius * 0.94F);
            float pz = MathHelper.cos(angle) * (radius * 0.94F);
            cone.vertex(m, px, brimHeight, pz).color(redBase);
        }
        BufferRenderer.drawWithGlobalProgram(cone.end());

        // White pom-pom at tip
        float pomR = 0.065F * scaleVal;
        BufferBuilder pom = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
        pom.vertex(m, tipX, coneHeight + pomR, tipZ).color(0xFFFFFFFF);
        for (int i = 0; i <= 16; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / 16);
            pom.vertex(m, tipX + MathHelper.sin(angle) * pomR, coneHeight - pomR * 0.3F, tipZ + MathHelper.cos(angle) * pomR).color(0xEEF0F4FF);
        }
        BufferRenderer.drawWithGlobalProgram(pom.end());

        matrices.pop();
    }

    private void renderCrowns(Cls_657 event) {
        if (mc.player == null || mc.world == null) {
            return;
        }
        if (!this.onSelf.id_0179() && !this.onFriends.id_0179() && !this.onPlayers.id_0179()) {
            return;
        }

        Camera camera = mc.gameRenderer.getCamera();
        Vec3d camPos = camera.getPos();
        float tickDelta = MathHelper.clamp(event.id_0333(), 0.0F, 1.0F);
        float maxDistSq = this.range.id_0175() * this.range.id_0175();

        RenderSystem.enableBlend();
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, GLOW_TEXTURE);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        try {
            long now = System.currentTimeMillis();
            Quaternionf camRot = new Quaternionf(camera.getRotation());

            for (PlayerEntity player : mc.world.getPlayers()) {
                if (this.shouldRenderFor(player, camPos, maxDistSq)) {
                    this.renderPlayerCrown(event.id_0335(), player, camPos, camRot, tickDelta, now);
                }
            }

            this.renderErrorLogged = false;
        } catch (RuntimeException ex) {
            if (!this.renderErrorLogged) {
                Moondlc.id_0872.error("Failed to render Hat crowns", ex);
                this.renderErrorLogged = true;
            }
        } finally {
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.disableBlend();
        }
    }

    private boolean shouldRenderFor(PlayerEntity player, Vec3d camPos, float maxDistSq) {
        if (!player.isAlive() || player.isSpectator() || player.isInvisible() || player.isGliding()) {
            return false;
        }
        if (camPos.squaredDistanceTo(player.getPos()) > maxDistSq) {
            return false;
        }
        if (player == mc.player) {
            return this.onSelf.id_0179() && !mc.options.getPerspective().isFirstPerson();
        }
        boolean isFriend = Moondlc.getInstance().getFriendManager().id_0177(player.getName().getString());
        return isFriend ? this.onFriends.id_0179() : this.onPlayers.id_0179();
    }

    private void renderPlayerCrown(MatrixStack matrices, PlayerEntity player, Vec3d camPos, Quaternionf camRot, float tickDelta, long timeMs) {
        double x = MathHelper.lerp(tickDelta, player.prevX, player.getX());
        double y = MathHelper.lerp(tickDelta, player.prevY, player.getY());
        double z = MathHelper.lerp(tickDelta, player.prevZ, player.getZ());
        double distSq = camPos.squaredDistanceTo(x, y, z);

        int segments = this.highDetail.id_0179() && distSq < 1024.0 ? SEGMENTS_HIGH : SEGMENTS_LOW;
        int layers = this.highDetail.id_0179() && distSq < 1024.0 ? LAYERS_HIGH : LAYERS_LOW;

        float scaleVal = this.scale.id_0175();
        float radius = BASE_RADIUS * scaleVal;
        float glowVal = this.glow.id_0175();
        float headOffset = player.getHeight() + 0.25F;

        int c1 = this.color1.id_0337().Cls_623();
        int c2 = this.color2.id_0337().Cls_623();

        matrices.push();
        matrices.translate(x - camPos.x, y - camPos.y + headOffset, z - camPos.z);
        Matrix4f baseMatrix = new Matrix4f(matrices.peek().getPositionMatrix());
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

        for (int seg = 0; seg < segments; seg++) {
            int tableIdx = seg * SEGMENTS_HIGH / segments;
            float px = SIN_TABLE[tableIdx] * radius;
            float pz = COS_TABLE[tableIdx] * radius;
            int color = lerpAnimatedColor(c1, c2, (float) seg / segments, timeMs);

            for (int layer = 0; layer < layers; layer++) {
                float bobAmp = Math.max(0.012F, 0.05F - layer * 0.006F) * scaleVal;
                float bob = (float) Math.sin(timeMs / 320.0 + seg * 0.5) * bobAmp;
                float py = 0.02F * scaleVal + bob - layer * LAYER_OFFSET * scaleVal;
                float quadSize = PARTICLE_SIZE * scaleVal * (1.0F - layer * 0.07F);
                float alpha = Math.max(0.08F, 0.5F - layer * 0.07F) * glowVal;

                Matrix4f quadMatrix = new Matrix4f(baseMatrix).translate(px, py, pz).rotate(camRot);
                drawBillboardQuad(buffer, quadMatrix, quadSize, withAlpha(color, alpha));
            }
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
        matrices.pop();
    }

    private static void drawBillboardQuad(BufferBuilder buffer, Matrix4f matrix, float size, int color) {
        float half = size * 0.5F;
        buffer.vertex(matrix, -half, -half, 0.0F).texture(0.0F, 1.0F).color(color);
        buffer.vertex(matrix, half, -half, 0.0F).texture(1.0F, 1.0F).color(color);
        buffer.vertex(matrix, half, half, 0.0F).texture(1.0F, 0.0F).color(color);
        buffer.vertex(matrix, -half, half, 0.0F).texture(0.0F, 0.0F).color(color);
    }

    private static int lerpAnimatedColor(int c1, int c2, float phase, long timeMs) {
        float t = (phase + (float) (timeMs % 4000L) / 4000.0F) % 1.0F;
        float blend = t <= 0.5F ? t * 2.0F : (1.0F - t) * 2.0F;
        int r = Math.round(MathHelper.lerp(blend, (c1 >> 16) & 0xFF, (c2 >> 16) & 0xFF));
        int g = Math.round(MathHelper.lerp(blend, (c1 >> 8) & 0xFF, (c2 >> 8) & 0xFF));
        int b = Math.round(MathHelper.lerp(blend, c1 & 0xFF, c2 & 0xFF));
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private static int withAlpha(int argb, float alphaScale) {
        int a = MathHelper.clamp(Math.round((argb >>> 24) * MathHelper.clamp(alphaScale, 0.0F, 1.0F)), 0, 255);
        return (a << 24) | (argb & 0xFFFFFF);
    }

    private static float[] buildTrigTable(boolean sin) {
        float[] table = new float[SEGMENTS_HIGH];
        for (int i = 0; i < table.length; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / table.length);
            table[i] = sin ? MathHelper.sin(angle) : MathHelper.cos(angle);
        }
        return table;
    }
}
