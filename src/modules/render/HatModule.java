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

@ModuleInfo(name = "Hat", category = ModuleCategory.RENDER, desc = "Renders cosmetic hats (Crown / China Hat / Santa Hat) on players")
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

    public final ModeSetting type = new ModeSetting(this, "Type");
    public final ModeOption crown = new ModeOption(this.type, "Crown").select();
    public final ModeOption chinaHat = new ModeOption(this.type, "China Hat");
    public final ModeOption santaHat = new ModeOption(this.type, "Santa Hat");

    public final ColorSetting color1 = new ColorSetting(this, "Color 1", this::isSantaHat)
        .defaultColor(new ClientColor(255.0F, 220.0F, 255.0F, 255.0F));
    public final ColorSetting color2 = new ColorSetting(this, "Color 2", this::isSantaHat)
        .defaultColor(new ClientColor(130.0F, 92.0F, 255.0F, 255.0F));

    public final SliderSetting scale = new SliderSetting(this, "Scale")
        .min(0.5F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting glow = new SliderSetting(this, "Glow", this::isSantaHat)
        .min(0.1F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.7F);
    public final SliderSetting range = new SliderSetting(this, "Range", this::isNotCrown)
        .min(8.0F)
        .max(96.0F)
        .step(1.0F)
        .defaultValue(48.0F);

    public final BooleanSetting highDetail = new BooleanSetting(this, "High Detail", this::isNotCrown).defaultValue(true);
    public final BooleanSetting onSelf = new BooleanSetting(this, "On Self").defaultValue(true);
    public final BooleanSetting onFriends = new BooleanSetting(this, "On Friends").defaultValue(true);
    public final BooleanSetting onPlayers = new BooleanSetting(this, "On Players").defaultValue(false);

    private boolean renderErrorLogged;
    private final EventListener<Render3DEvent> onRender3D = this::handleRender3D;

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
        return this.type.isSelected(this.santaHat);
    }

    private boolean isNotCrown() {
        return !this.type.isSelected(this.crown);
    }

    private void handleRender3D(Render3DEvent event) {
        if (this.type.isSelected(this.crown)) {
            this.renderCrowns(event);
        }
    }

    private void renderChinaHats(Render3DEvent event) {
        if (mc.player == null || mc.world == null) {
            return;
        }
        if (!this.onSelf.isEnabled() && !this.onFriends.isEnabled() && !this.onPlayers.isEnabled()) {
            return;
        }

        Camera camera = mc.gameRenderer.getCamera();
        Vec3d camPos = camera.getPos();
        float tickDelta = MathHelper.clamp(event.getTickDelta(), 0.0F, 1.0F);
        float maxDistSq = this.range.getValue() * this.range.getValue();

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
                    this.renderPlayerChinaHat(event.getMatrices(), player, camPos, tickDelta, now);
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

        int segments = this.highDetail.isEnabled() && distSq < 1024.0 ? SEGMENTS_HIGH : SEGMENTS_LOW;
        float scaleVal = this.scale.getValue();
        float radius = 0.58F * scaleVal;
        float height = 0.28F * scaleVal;
        float baseY = player.getHeight() + 0.02F;

        int c1 = this.color1.getColor().toArgb();
        int c2 = this.color2.getColor().toArgb();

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

    private void renderSantaHats(Render3DEvent event) {
        if (mc.player == null || mc.world == null) {
            return;
        }
        if (!this.onSelf.isEnabled() && !this.onFriends.isEnabled() && !this.onPlayers.isEnabled()) {
            return;
        }

        Camera camera = mc.gameRenderer.getCamera();
        Vec3d camPos = camera.getPos();
        float tickDelta = MathHelper.clamp(event.getTickDelta(), 0.0F, 1.0F);
        float maxDistSq = this.range.getValue() * this.range.getValue();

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
                    this.renderPlayerSantaHat(event.getMatrices(), player, camPos, tickDelta);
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

        int segments = this.highDetail.isEnabled() && distSq < 1024.0 ? SEGMENTS_HIGH : SEGMENTS_LOW;
        float scaleVal = this.scale.getValue();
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

    private void renderCrowns(Render3DEvent event) {
        if (mc.player == null || mc.world == null) {
            return;
        }
        if (!this.onSelf.isEnabled() && !this.onFriends.isEnabled() && !this.onPlayers.isEnabled()) {
            return;
        }

        Camera camera = mc.gameRenderer.getCamera();
        Vec3d camPos = camera.getPos();
        float tickDelta = MathHelper.clamp(event.getTickDelta(), 0.0F, 1.0F);
        float maxDistSq = this.range.getValue() * this.range.getValue();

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
                    this.renderPlayerCrown(event.getMatrices(), player, camPos, camRot, tickDelta, now);
                }
            }

            this.renderErrorLogged = false;
        } catch (RuntimeException ex) {
            if (!this.renderErrorLogged) {
                Moondlc.LOGGER.error("Failed to render Hat crowns", ex);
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
            return this.onSelf.isEnabled() && !mc.options.getPerspective().isFirstPerson();
        }
        boolean isFriend = Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString());
        return isFriend ? this.onFriends.isEnabled() : this.onPlayers.isEnabled();
    }

    private void renderPlayerCrown(MatrixStack matrices, PlayerEntity player, Vec3d camPos, Quaternionf camRot, float tickDelta, long timeMs) {
        double x = MathHelper.lerp(tickDelta, player.prevX, player.getX());
        double y = MathHelper.lerp(tickDelta, player.prevY, player.getY());
        double z = MathHelper.lerp(tickDelta, player.prevZ, player.getZ());
        double distSq = camPos.squaredDistanceTo(x, y, z);

        int segments = this.highDetail.isEnabled() && distSq < 1024.0 ? SEGMENTS_HIGH : SEGMENTS_LOW;
        int layers = this.highDetail.isEnabled() && distSq < 1024.0 ? LAYERS_HIGH : LAYERS_LOW;

        float scaleVal = this.scale.getValue();
        float radius = BASE_RADIUS * scaleVal;
        float glowVal = this.glow.getValue();
        float headOffset = player.getHeight() + 0.25F;

        int c1 = this.color1.getColor().toArgb();
        int c2 = this.color2.getColor().toArgb();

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
