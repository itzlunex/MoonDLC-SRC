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

@ModuleInfo(name = "FriendRender", category = ModuleCategory.Cls_213, desc = "Renders extra friend visuals")
public class FriendRenderModule extends ModuleBase {
    private static FriendRenderModule id_9436;
    private final Cls_214 id_9437 = new Cls_214(this, "Crystal Marker").id_0305(true);
    private final Cls_208 id_9438 = new Cls_208(this, "Marker Color", this::id_9439)
        .id_0303(
            new Cls_349(
                55.0F,
                255.0F,
                95.0F,
                255.0F
            )
        );
    private final Cls_366 Cls_432 = new Cls_366(this, "Marker Alpha", this::Cls_715)
        .id_0154(0.1F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.86F);
    private final Cls_366 id_9440 = new Cls_366(this, "Marker Size", this::id_9441)
        .id_0154(0.12F)
        .id_0155(0.75F)
        .id_0156(0.02F)
        .id_0157(0.28F);
    private final Cls_366 id_0902 = new Cls_366(this, "Marker Height", this::id_9442)
        .id_0154(0.3F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(1.25F);
    private final Cls_366 id_9412 = new Cls_366(this, "Spin Speed", this::id_9443)
        .id_0154(0.0F)
        .id_0155(4.0F)
        .id_0156(0.1F)
        .id_0157(0.0F);
    private final Cls_366 id_9444 = new Cls_366(this, "Bob Amount", this::id_9445)
        .id_0154(0.0F)
        .id_0155(0.3F)
        .id_0156(0.01F)
        .id_0157(0.05F);
    private final Cls_214 id_9446 = new Cls_214(this, "Pulse", this::id_9447).id_0305(true);
    private final Cls_214 id_9448 = new Cls_214(this, "Marker Outline", this::Cls_147).id_0305(true);
    private final Cls_366 id_1390 = new Cls_366(this, "Outline Width", this::id_8292)
        .id_0154(0.5F)
        .id_0155(4.0F)
        .id_0156(0.1F)
        .id_0157(1.5F);
    private final Cls_214 id_7869 = new Cls_214(this, "Through Walls", this::id_4136).id_0305(false);
    private final Cls_214 id_9449 = new Cls_214(this, "Stylized Model").id_0305(true);
    private final Cls_366 id_9450 = new Cls_366(this, "Body Scale", this::id_9451)
        .id_0154(0.25F)
        .id_0155(1.1F)
        .id_0156(0.05F)
        .id_0157(0.55F);
    private final Cls_366 id_7100 = new Cls_366(this, "Head Scale", this::id_9452)
        .id_0154(1.0F)
        .id_0155(2.8F)
        .id_0156(0.05F)
        .id_0157(1.9F);
    private final Cls_366 id_9453 = new Cls_366(this, "Skin Layer Scale", this::id_9454)
        .id_0154(0.8F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(1.28F);
    private final Cls_366 id_4794 = new Cls_366(this, "Arm Scale", this::id_9455)
        .id_0154(0.35F)
        .id_0155(1.2F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_366 id_1479 = new Cls_366(this, "Leg Scale", this::id_9456)
        .id_0154(0.35F)
        .id_0155(1.2F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_214 id_9457 = new Cls_214(this, "Render Invisible").id_0305(false);
    private final Cls_214 id_6203 = new Cls_214(this, "Include Self").id_0305(false);
    private final Cls_366 id_9458 = new Cls_366(this, "Max Distance")
        .id_0154(8.0F)
        .id_0155(256.0F)
        .id_0156(4.0F)
        .id_0157(96.0F);
    private long id_8520;
    private final Cls_255<Cls_657> id_4007 = this::id_9459;
    private static final int id_9336 = -1130501938;
    private static final int id_9460 = -526706458;

    public FriendRenderModule() {
        id_9436 = this;
    }

    @Override
    public void nt() {
        this.id_8520 = System.nanoTime();
    }

    public static FriendRenderModule id_9250() {
        return id_9436;
    }

    private boolean id_4136() {
        int var5 = !this.id_9437.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 58094;
        }

        return var5 != 0;
    }

    public boolean id_0498(PlayerEntityRenderState var1) {
        if (this.id_0007() && this.id_9449.id_0179() && var1 != null && mc.player != null && mc.world != null) {
            if ((!var1.invisible || this.id_9457.id_0179()) && !var1.spectator && var1.name != null) {
                return var1.id != mc.player.getId()
                    ? this.id_9462(var1.name)
                    : this.id_6203.id_0179() && mc.options.getPerspective() != Perspective.FIRST_PERSON && id_9463(this, var1.name);
            } else {
                return false;
            }
        } else {
            int var7 = 0;
            if (Cls_834.id_0661() == 0) {
                var7 = 0 ^ '\u86F4';
            }

            return var7 != 0;
        }
    }

    private void id_9464(MatrixStack var1, float var2) {
        Camera var3 = mc.gameRenderer.getCamera();
        double var4 = MathHelper.square(this.id_9458.id_0175());
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        if (this.id_7869.id_0179()) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
        }

        for (PlayerEntity var7 : mc.world.getPlayers()) {
            if (this.id_9465(var7, var4)) {
                this.id_4076(var1, var7, var3, var2);
            }
        }

        RenderSystem.lineWidth(1.0F);
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_4076(MatrixStack var1, PlayerEntity var2, Camera var3, float var4) {
        Vec3d var5 = var3.getPos();
        double var6 = MathHelper.lerp(var4, var2.prevX, var2.getX()) - var5.x;
        double var8 = MathHelper.lerp(var4, var2.prevY, var2.getY()) - var5.y + var2.getHeight() + this.id_0902.id_0175();
        double var10 = MathHelper.lerp(var4, var2.prevZ, var2.getZ()) - var5.z;
        double var12 = (System.nanoTime() - this.id_8520) / 1.0E9;
        double var14 = var12 * 2.15 + var2.getId() * 0.73;
        float var16 = this.id_9444.id_0175() <= 0.0F ? 0.0F : (float)Math.sin(var14) * this.id_9444.id_0175();
        float var17 = var2.getId() * 19.0F;
        float var18 = this.id_9446.id_0179() ? (float)(0.9 + 0.1 * Math.sin(var12 * 2.65 + var2.getId() * 0.4)) : 1.0F;
        float var19 = this.id_9446.id_0179() ? (float)(1.0 + 0.055 * Math.sin(var12 * 2.25 + var2.getId() * 0.55)) : 1.0F;
        Cls_349 var20 = this.id_9438.id_0337();
        float var21 = this.id_1021(var20.id_0349() / 255.0F * var18);
        float var22 = this.id_1021(var20.id_0325() / 255.0F * var18);
        float var23 = this.id_1021(var20.id_0352() / 255.0F * var18);
        float var24 = this.Cls_432.id_0175();
        var1.push();
        var1.translate(var6, var8 + var16, var10);
        if (this.id_9412.id_0175() > 0.001F) {
            var17 += (float)(var12 * 120.0 * this.id_9412.id_0175());
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var17));
        }

        Matrix4f var25 = var1.peek().getPositionMatrix();
        float var26 = this.id_9440.id_0175() * var19;
        this.id_9466(var25, var26, var21, var22, var23, var24);
        if (this.id_9448.id_0179()) {
            this.id_9467(var25, var26, var21, var22, var23, Math.min(1.0F, var24 + 0.18F));
        }

        var1.pop();
    }

    private boolean id_9443() {
        return !this.id_9437.id_0179();
    }

    private boolean Cls_715() {
        return !this.id_9437.id_0179();
    }

    private boolean id_9441() {
        return !this.id_9437.id_0179();
    }

    private boolean id_9439() {
        return !this.id_9437.id_0179();
    }

    private boolean id_9442() {
        return !this.id_9437.id_0179();
    }

    private boolean id_9454() {
        return !this.id_9449.id_0179();
    }

    private boolean id_8292() {
        return !this.id_9437.id_0179() || !this.id_9448.id_0179();
    }

    private boolean id_9451() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_9449.id_0179();
        }
    }

    private boolean Cls_147() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_9437.id_0179();
        }
    }

    private boolean id_9447() {
        int var4 = !this.id_9437.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 63769;
        }

        return var4 != 0;
    }

    private boolean id_9452() {
        int var4 = !this.id_9449.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 33733;
        }

        return var4 != 0;
    }

    private boolean id_9445() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_9437.id_0179();
        }
    }

    private boolean id_9456() {
        return !this.id_9449.id_0179();
    }

    private void id_9459(Cls_657 var1) {
        if (this.id_9437.id_0179()) {
            if (mc.player != null) {
                if (mc.world != null) {
                    this.id_9464(var1.id_0335(), var1.id_0333());
                }
            }
        }
    }

    private boolean id_9455() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_9449.id_0179();
        }
    }

    private void id_9468(
        BufferBuilder var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12
    ) {
        if (!id_7169()) {
            Cls_834.id_0022();
            throw null;
        }

        var1.vertex(var2, var3, var4, var5).color(var9, var10, var11, var12);
        id_9469(var1, var2, var6, var7, var8).color(var9, var10, var11, var12);
    }

    private float id_1021(float var1) {
        return id_9470(var1, 0.0F, 1.0F);
    }

    private void id_9466(Matrix4f var1, float var2, float var3, float var4, float var5, float var6) {
        float var7 = var2 * 0.44F;
        float var8 = var2 * 0.78F;
        float var9 = -var2 * 0.64F;
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder var10 = Tessellator.getInstance().begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);

        for (int var11 = 0; var11 < 4; var11++) {
            float var12 = (float)(1.5707963267948966 * var11 + 0.7853981633974483);
            float var13 = var12 + 1.5707964F;
            float var14 = MathHelper.cos(var12) * var7;
            float var15 = MathHelper.sin(var12) * var7;
            float var16 = MathHelper.cos(var13) * var7;
            float var17 = MathHelper.sin(var13) * var7;
            var10.vertex(var1, 0.0F, var8, 0.0F).color(this.id_1021(var3 * 1.12F), this.id_1021(var4 * 1.12F), this.id_1021(var5 * 1.12F), var6);
            var10.vertex(var1, var14, 0.0F, var15).color(var3, var4, var5, var6);
            var10.vertex(var1, var16, 0.0F, var17).color(var3, var4, var5, var6);
            var10.vertex(var1, 0.0F, var9, 0.0F).color(this.id_1021(var3 * 0.82F), this.id_1021(var4 * 0.82F), this.id_1021(var5 * 0.82F), var6);
            var10.vertex(var1, var16, 0.0F, var17).color(var3, var4, var5, var6);
            var10.vertex(var1, var14, 0.0F, var15).color(var3, var4, var5, var6);
        }

        BufferRenderer.drawWithGlobalProgram(var10.end());
    }

    private void id_9467(Matrix4f var1, float var2, float var3, float var4, float var5, float var6) {
        float var7 = var2 * 0.44F;
        float var8 = var2 * 0.78F;
        float var9 = -var2 * 0.64F;
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.lineWidth(this.id_1390.id_0175());
        BufferBuilder var10 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        for (int var11 = 0; var11 < 4; var11++) {
            float var12 = (float)(1.5707963267948966 * var11 + 0.7853981633974483);
            float var13 = var12 + 1.5707964F;
            float var14 = MathHelper.cos(var12) * var7;
            float var15 = MathHelper.sin(var12) * var7;
            float var16 = MathHelper.cos(var13) * var7;
            float var17 = MathHelper.sin(var13) * var7;
            this.id_9468(var10, var1, 0.0F, var8, 0.0F, var14, 0.0F, var15, var3, var4, var5, var6);
            this.id_9468(var10, var1, 0.0F, var9, 0.0F, var14, 0.0F, var15, var3, var4, var5, var6);
            this.id_9468(var10, var1, var14, 0.0F, var15, var16, 0.0F, var17, var3, var4, var5, var6);
        }

        BufferRenderer.drawWithGlobalProgram(var10.end());
    }

    private boolean id_9465(PlayerEntity var1, double var2) {
        if (var1 == null || var1.isRemoved() || var1.isSpectator()) {
            return false;
        } else if (var1.isInvisible() && !this.id_9457.id_0179()) {
            return false;
        } else {
            return var1 == mc.player
                ? this.id_6203.id_0179() && mc.options.getPerspective() != Perspective.FIRST_PERSON && this.id_9462(var1.getName().getString())
                : this.id_9462(var1.getName().getString()) && mc.player.squaredDistanceTo(var1) <= var2;
        }
    }

    public Cls_362 id_9471(MatrixStack var1, BipedEntityModel var2) {
        if (var1 != null && var2 != null) {
            Cls_362 var3 = new Cls_362();
            float var4 = this.id_9450.id_0175();
            float var5 = this.id_4794.id_0175();
            float var6 = this.id_1479.id_0175();
            var3.id_2610(var1);
            var1.translate(0.0F, 1.5F * (1.0F - var4), 0.0F);
            var1.scale(var4, var4, var4);
            var3.NoDesyncModule(var2.head, this.id_7100.id_0175());
            var3.NoDesyncModule(var2.rightArm, var5);
            var3.NoDesyncModule(var2.leftArm, var5);
            var3.NoDesyncModule(var2.rightLeg, var6);
            var3.NoDesyncModule(var2.leftLeg, var6);
            if (var2 instanceof PlayerEntityModel var7) {
                var3.NoDesyncModule(var7.hat, this.id_9453.id_0175());
                var3.NoDesyncModule(var7.rightSleeve, var5);
                var3.NoDesyncModule(var7.leftSleeve, var5);
                var3.NoDesyncModule(var7.rightPants, var6);
                var3.NoDesyncModule(var7.leftPants, var6);
            }

            return var3;
        } else {
            return Cls_362.id_6360();
        }
    }

    private boolean id_9462(String var1) {
        return var1 != null && id_9472(Moondlc.getInstance()).id_0177(var1);
    }

    private static boolean id_9463(FriendRenderModule var0, String var1) {
        return var0.id_9462(var1);
    }

    private static boolean id_7169() {
        return Cls_834.id_0021();
    }

    private static String id_9473(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1070449228 ^ var2 ^ var5 * 2040015275 ^ id_9336, 6) ^ id_9460);
        }

        return new String(var4);
    }

    private static VertexConsumer id_9469(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.vertex(var1, var2, var3, var4);
    }

    private static float id_9470(float var0, float var1, float var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private static String[] id_1673(String var0) {
        return var0.split("\u0001\u001c", -1);
    }

    private static Cls_769 id_9472(Moondlc var0) {
        return var0.getFriendManager();
    }
}
