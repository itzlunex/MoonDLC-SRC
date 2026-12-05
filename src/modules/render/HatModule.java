package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hat", category = ModuleCategory.Cls_213, desc = "Renders cosmetic hats (Crown / China Hat / Santa Hat) on players")
public final class HatModule extends ModuleBase {
    private static final class_2960 GLOW_TEXTURE = class_2960.method_60655("moondlc", "textures/images/particles/glow.png");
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
        if (mc.field_1724 == null || mc.field_1687 == null) {
            return;
        }
        if (!this.onSelf.id_0179() && !this.onFriends.id_0179() && !this.onPlayers.id_0179()) {
            return;
        }

        class_4184 camera = mc.field_1773.method_19418();
        class_243 camPos = camera.method_19326();
        float tickDelta = class_3532.method_15363(event.id_0333(), 0.0F, 1.0F);
        float maxDistSq = this.range.id_0175() * this.range.id_0175();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        try {
            long now = System.currentTimeMillis();
            for (class_1657 player : mc.field_1687.method_18456()) {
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

    private void renderPlayerChinaHat(class_4587 matrices, class_1657 player, class_243 camPos, float tickDelta, long timeMs) {
        double x = class_3532.method_16436(tickDelta, player.field_6014, player.method_23317());
        double y = class_3532.method_16436(tickDelta, player.field_6036, player.method_23318());
        double z = class_3532.method_16436(tickDelta, player.field_5969, player.method_23321());
        double distSq = camPos.method_1028(x, y, z);

        int segments = this.highDetail.id_0179() && distSq < 1024.0 ? SEGMENTS_HIGH : SEGMENTS_LOW;
        float scaleVal = this.scale.id_0175();
        float radius = 0.58F * scaleVal;
        float height = 0.28F * scaleVal;
        float baseY = player.method_17682() + 0.02F;

        int c1 = this.color1.id_0337().Cls_623();
        int c2 = this.color2.id_0337().Cls_623();

        matrices.method_22903();
        matrices.method_22904(x - camPos.field_1352, y - camPos.field_1351 + baseY, z - camPos.field_1350);
        Matrix4f m = matrices.method_23760().method_23761();

        class_287 cone = class_289.method_1348().method_60827(class_5596.field_27381, class_290.field_1576);
        int tipColor = withAlpha(lerpAnimatedColor(c1, c2, 0.0F, timeMs), 0.72F);
        cone.method_22918(m, 0.0F, height, 0.0F).method_39415(tipColor);
        for (int i = 0; i <= segments; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / segments);
            float px = class_3532.method_15374(angle) * radius;
            float pz = class_3532.method_15362(angle) * radius;
            int rimColor = withAlpha(lerpAnimatedColor(c1, c2, (float) i / segments, timeMs), 0.42F);
            cone.method_22918(m, px, 0.0F, pz).method_39415(rimColor);
        }
        class_286.method_43433(cone.method_60800());

        class_287 rim = class_289.method_1348().method_60827(class_5596.field_29345, class_290.field_1576);
        for (int i = 0; i <= segments; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / segments);
            float px = class_3532.method_15374(angle) * radius;
            float pz = class_3532.method_15362(angle) * radius;
            int lineColor = withAlpha(lerpAnimatedColor(c1, c2, (float) i / segments, timeMs), 0.92F);
            rim.method_22918(m, px, 0.0F, pz).method_39415(lineColor);
        }
        class_286.method_43433(rim.method_60800());

        matrices.method_22909();
    }

    private void renderSantaHats(Cls_657 event) {
        if (mc.field_1724 == null || mc.field_1687 == null) {
            return;
        }
        if (!this.onSelf.id_0179() && !this.onFriends.id_0179() && !this.onPlayers.id_0179()) {
            return;
        }

        class_4184 camera = mc.field_1773.method_19418();
        class_243 camPos = camera.method_19326();
        float tickDelta = class_3532.method_15363(event.id_0333(), 0.0F, 1.0F);
        float maxDistSq = this.range.id_0175() * this.range.id_0175();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        try {
            for (class_1657 player : mc.field_1687.method_18456()) {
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

    private void renderPlayerSantaHat(class_4587 matrices, class_1657 player, class_243 camPos, float tickDelta) {
        double x = class_3532.method_16436(tickDelta, player.field_6014, player.method_23317());
        double y = class_3532.method_16436(tickDelta, player.field_6036, player.method_23318());
        double z = class_3532.method_16436(tickDelta, player.field_5969, player.method_23321());
        double distSq = camPos.method_1028(x, y, z);

        int segments = this.highDetail.id_0179() && distSq < 1024.0 ? SEGMENTS_HIGH : SEGMENTS_LOW;
        float scaleVal = this.scale.id_0175();
        float radius = 0.36F * scaleVal;
        float brimHeight = 0.09F * scaleVal;
        float coneHeight = 0.44F * scaleVal;
        float baseY = player.method_17682() + 0.01F;
        float tipX = -0.10F * scaleVal;
        float tipZ = 0.08F * scaleVal;

        matrices.method_22903();
        matrices.method_22904(x - camPos.field_1352, y - camPos.field_1351 + baseY, z - camPos.field_1350);
        Matrix4f m = matrices.method_23760().method_23761();

        // White fur brim band
        int furColor = 0xEEF8FAFF;
        class_287 brim = class_289.method_1348().method_60827(class_5596.field_27380, class_290.field_1576);
        for (int i = 0; i <= segments; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / segments);
            float px = class_3532.method_15374(angle) * radius;
            float pz = class_3532.method_15362(angle) * radius;
            brim.method_22918(m, px, brimHeight, pz).method_39415(furColor);
            brim.method_22918(m, px, 0.0F, pz).method_39415(furColor);
        }
        class_286.method_43433(brim.method_60800());

        // Red Santa hat cone
        int redTip = 0xE6B81620;
        int redBase = 0xE6DC2430;
        class_287 cone = class_289.method_1348().method_60827(class_5596.field_27381, class_290.field_1576);
        cone.method_22918(m, tipX, coneHeight, tipZ).method_39415(redTip);
        for (int i = 0; i <= segments; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / segments);
            float px = class_3532.method_15374(angle) * (radius * 0.94F);
            float pz = class_3532.method_15362(angle) * (radius * 0.94F);
            cone.method_22918(m, px, brimHeight, pz).method_39415(redBase);
        }
        class_286.method_43433(cone.method_60800());

        // White pom-pom at tip
        float pomR = 0.065F * scaleVal;
        class_287 pom = class_289.method_1348().method_60827(class_5596.field_27381, class_290.field_1576);
        pom.method_22918(m, tipX, coneHeight + pomR, tipZ).method_39415(0xFFFFFFFF);
        for (int i = 0; i <= 16; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / 16);
            pom.method_22918(m, tipX + class_3532.method_15374(angle) * pomR, coneHeight - pomR * 0.3F, tipZ + class_3532.method_15362(angle) * pomR).method_39415(0xEEF0F4FF);
        }
        class_286.method_43433(pom.method_60800());

        matrices.method_22909();
    }

    private void renderCrowns(Cls_657 event) {
        if (mc.field_1724 == null || mc.field_1687 == null) {
            return;
        }
        if (!this.onSelf.id_0179() && !this.onFriends.id_0179() && !this.onPlayers.id_0179()) {
            return;
        }

        class_4184 camera = mc.field_1773.method_19418();
        class_243 camPos = camera.method_19326();
        float tickDelta = class_3532.method_15363(event.id_0333(), 0.0F, 1.0F);
        float maxDistSq = this.range.id_0175() * this.range.id_0175();

        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, GLOW_TEXTURE);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        try {
            long now = System.currentTimeMillis();
            Quaternionf camRot = new Quaternionf(camera.method_23767());

            for (class_1657 player : mc.field_1687.method_18456()) {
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

    private boolean shouldRenderFor(class_1657 player, class_243 camPos, float maxDistSq) {
        if (!player.method_5805() || player.method_7325() || player.method_5767() || player.method_6128()) {
            return false;
        }
        if (camPos.method_1025(player.method_19538()) > maxDistSq) {
            return false;
        }
        if (player == mc.field_1724) {
            return this.onSelf.id_0179() && !mc.field_1690.method_31044().method_31034();
        }
        boolean isFriend = Moondlc.getInstance().getFriendManager().id_0177(player.method_5477().getString());
        return isFriend ? this.onFriends.id_0179() : this.onPlayers.id_0179();
    }

    private void renderPlayerCrown(class_4587 matrices, class_1657 player, class_243 camPos, Quaternionf camRot, float tickDelta, long timeMs) {
        double x = class_3532.method_16436(tickDelta, player.field_6014, player.method_23317());
        double y = class_3532.method_16436(tickDelta, player.field_6036, player.method_23318());
        double z = class_3532.method_16436(tickDelta, player.field_5969, player.method_23321());
        double distSq = camPos.method_1028(x, y, z);

        int segments = this.highDetail.id_0179() && distSq < 1024.0 ? SEGMENTS_HIGH : SEGMENTS_LOW;
        int layers = this.highDetail.id_0179() && distSq < 1024.0 ? LAYERS_HIGH : LAYERS_LOW;

        float scaleVal = this.scale.id_0175();
        float radius = BASE_RADIUS * scaleVal;
        float glowVal = this.glow.id_0175();
        float headOffset = player.method_17682() + 0.25F;

        int c1 = this.color1.id_0337().Cls_623();
        int c2 = this.color2.id_0337().Cls_623();

        matrices.method_22903();
        matrices.method_22904(x - camPos.field_1352, y - camPos.field_1351 + headOffset, z - camPos.field_1350);
        Matrix4f baseMatrix = new Matrix4f(matrices.method_23760().method_23761());
        class_287 buffer = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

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

        class_286.method_43433(buffer.method_60800());
        matrices.method_22909();
    }

    private static void drawBillboardQuad(class_287 buffer, Matrix4f matrix, float size, int color) {
        float half = size * 0.5F;
        buffer.method_22918(matrix, -half, -half, 0.0F).method_22913(0.0F, 1.0F).method_39415(color);
        buffer.method_22918(matrix, half, -half, 0.0F).method_22913(1.0F, 1.0F).method_39415(color);
        buffer.method_22918(matrix, half, half, 0.0F).method_22913(1.0F, 0.0F).method_39415(color);
        buffer.method_22918(matrix, -half, half, 0.0F).method_22913(0.0F, 0.0F).method_39415(color);
    }

    private static int lerpAnimatedColor(int c1, int c2, float phase, long timeMs) {
        float t = (phase + (float) (timeMs % 4000L) / 4000.0F) % 1.0F;
        float blend = t <= 0.5F ? t * 2.0F : (1.0F - t) * 2.0F;
        int r = Math.round(class_3532.method_48781(blend, (c1 >> 16) & 0xFF, (c2 >> 16) & 0xFF));
        int g = Math.round(class_3532.method_48781(blend, (c1 >> 8) & 0xFF, (c2 >> 8) & 0xFF));
        int b = Math.round(class_3532.method_48781(blend, c1 & 0xFF, c2 & 0xFF));
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private static int withAlpha(int argb, float alphaScale) {
        int a = class_3532.method_15340(Math.round((argb >>> 24) * class_3532.method_15363(alphaScale, 0.0F, 1.0F)), 0, 255);
        return (a << 24) | (argb & 0xFFFFFF);
    }

    private static float[] buildTrigTable(boolean sin) {
        float[] table = new float[SEGMENTS_HIGH];
        for (int i = 0; i < table.length; i++) {
            float angle = (float) (i * (Math.PI * 2.0) / table.length);
            table[i] = sin ? class_3532.method_15374(angle) : class_3532.method_15362(angle);
        }
        return table;
    }
}
