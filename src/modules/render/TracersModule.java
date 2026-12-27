package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack.Entry;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Tracers", category = ModuleCategory.Cls_213, desc = "Draws lines to tracked entities")
public class TracersModule extends ModuleBase {
    private final Cls_214 id_6433 = new Cls_214(this, "Players").id_0305(true);
    private final Cls_214 id_6434 = new Cls_214(this, "Mobs").id_0305(false);
    private final Cls_214 id_5339 = new Cls_214(this, "Show Friends").id_0305(true);
    private final Cls_366 id_6435 = new Cls_366(this, "Max Distance")
        .id_0154(8.0F)
        .id_0155(256.0F)
        .id_0156(4.0F)
        .id_0157(64.0F);
    private final Cls_366 id_6436 = new Cls_366(this, "Line Width")
        .id_0154(0.0F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(1.5F);
    private final Cls_575 Cls_537 = new Cls_575(this, "Target Point");
    private final Cls_743 id_0485 = new Cls_743(this.Cls_537, "Head");
    private final Cls_743 Cls_802 = new Cls_743(this.Cls_537, "Body").id_1416();
    private final Cls_743 id_6437 = new Cls_743(this.Cls_537, "Legs");
    private final Cls_208 id_4983 = new Cls_208(this, "Player Color")
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_208 id_6438 = new Cls_208(this, "Friend Color")
        .id_0303(
            new Cls_349(
                0.0F,
                195.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_208 id_5927 = new Cls_208(this, "Mob Color")
        .id_0303(
            new Cls_349(
                255.0F,
                181.0F,
                71.0F,
                255.0F
            )
        );
    private final Cls_255<Cls_657> id_6439 = this::id_6440;
    private static final int id_6441 = -576449624;
    private static final int id_6442 = 712854276;

    @Override
    public void nt() {
    }

    @Override
    public void nc() {
    }

    private static String id_6446(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 293397094 ^ var2 ^ var5 * 392066273 ^ id_6441, 20) ^ id_6442);
        }

        return new String(var4);
    }

    private static int id_1428(Color var0) {
        return var0.getAlpha();
    }

    private static VertexConsumer Cls_575(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.vertex(var1, var2, var3, var4);
    }

    private boolean id_6449(LivingEntity var1) {
        if (var1 instanceof PlayerEntity var2) {
            if (!this.id_6433.id_0179()) {
                return false;
            } else {
                return id_6450(Moondlc.getInstance().getFriendManager(), var2.getName().getString()) && !id_6451(this.id_5339) ? false : !id_6452(var2);
            }
        } else {
            return this.id_6434.id_0179() && var1 instanceof MobEntity;
        }
    }

    private void id_6453(MatrixStack var1, float var2) {
        if (!mc.options.hudHidden && mc.player != null && mc.world != null) {
            if (!(this.id_6436.id_0175() <= 0.0F)) {
                Vec3d var3 = mc.gameRenderer.getCamera().getPos();
                Vec3d var4 = Vec3d.fromPolar(mc.player.getPitch(var2), mc.player.getYaw(var2));
                Vec3d var5 = var4.multiply(0.1);
                Entry var6 = var1.peek();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                GL11.glEnable(2848);
                GL11.glHint(3154, 4354);
                RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
                RenderSystem.lineWidth(this.id_6436.id_0175());
                BufferBuilder var7 = Tessellator.getInstance().begin(DrawMode.LINES, VertexFormats.LINES);
                boolean var8 = false;

                for (Entity var10 : mc.world.getEntities()) {
                    if (var10 instanceof LivingEntity var11 && var11 != mc.player && var11.isAlive() && this.id_6449(var11)) {
                        double var12 = mc.player.distanceTo(var11);
                        if (!(var12 > this.id_6435.id_0175())) {
                            Vec3d var14;
                            if (this.Cls_537.id_1907("Head")) {
                                var14 = var11.getLerpedPos(var2).add(0.0, var11.getEyeHeight(var11.getPose()), 0.0);
                            } else if (this.Cls_537.id_1907("Body")) {
                                var14 = var11.getLerpedPos(var2).add(0.0, var11.getHeight() / 2.0, 0.0);
                            } else {
                                var14 = var11.getLerpedPos(var2);
                            }

                            Color var15 = this.id_6454(var11);
                            this.id_6455(var7, var6, var5, var14.subtract(var3), var15);
                            var8 = true;
                        }
                    }
                }

                if (var8) {
                    BufferRenderer.drawWithGlobalProgram(var7.end());
                }

                GL11.glDisable(2848);
                RenderSystem.lineWidth(1.0F);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private void id_6455(BufferBuilder var1, Entry var2, Vec3d var3, Vec3d var4, Color var5) {
        Vector3f var6 = this.id_6456(
            (float)(var4.x - var3.x), (float)(var4.y - var3.y), (float)(var4.z - var3.z)
        );
        Cls_575(var1, var2.getPositionMatrix(), (float)var3.x, (float)var3.y, (float)var3.z)
            .color(var5.getRed(), var5.getGreen(), var5.getBlue(), id_1428(var5))
            .normal(var2, var6.x, var6.y, var6.z);
        var1.vertex(var2.getPositionMatrix(), (float)var4.x, (float)var4.y, (float)var4.z)
            .color(var5.getRed(), var5.getGreen(), id_6457(var5), id_6458(var5))
            .normal(var2, var6.x, var6.y, var6.z);
    }

    private Color id_6454(LivingEntity var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 instanceof PlayerEntity var2
                ? new Color((id_5451(id_6459()).id_0177(id_6460(var2).getString()) ? this.id_6438.id_0337() : id_6461(this.id_4983)).Cls_623(), true)
                : new Color(this.id_5927.id_0337().Cls_623(), true);
        }
    }

    private void id_6440(Cls_657 var1) {
        this.id_6453(var1.id_0335(), var1.id_0333());
    }

    private Vector3f id_6456(float var1, float var2, float var3) {
        float var4 = 0.0F;
        Vector3f var5 = null;

        var4 = id_6464(var1 * var1 + var2 * var2 + var3 * var3);
        if (var4 <= 1.0E-4F) {
            var5 = new Vector3f(0.0F, 1.0F, 0.0F);
        } else {
            var5 = new Vector3f(var1 / var4, var2 / var4, var3 / var4);
        }

        return var5;
    }

    private static boolean id_6452(PlayerEntity var0) {
        return var0.isSpectator();
    }

    private static Text id_6460(PlayerEntity var0) {
        return var0.getName();
    }

    private static int id_6458(Color var0) {
        return var0.getAlpha();
    }

    private static Moondlc id_6459() {
        return Moondlc.getInstance();
    }

    private static Cls_349 id_6461(Cls_208 var0) {
        return var0.id_0337();
    }

    private static int id_6457(Color var0) {
        return var0.getBlue();
    }

    private static Cls_769 id_5451(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static String[] id_6448(String var0) {
        return var0.split("\b\u000e", -1);
    }

    private static String[] nnu4uv9f0(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_6450(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static float id_6464(float var0) {
        return MathHelper.sqrt(var0);
    }

    private static boolean id_6451(Cls_214 var0) {
        return var0.id_0179();
    }
}
