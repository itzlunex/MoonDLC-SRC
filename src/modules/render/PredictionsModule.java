package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Predictions", category = ModuleCategory.Cls_213, desc = "Predicts projectile trajectories")
public class PredictionsModule extends ModuleBase {
    private final Cls_214 id_9272 = new Cls_214(this, "Ender Pearl").id_0305(true);
    private final Cls_214 id_4523 = new Cls_214(this, "Trident").id_0305(false);
    private final Cls_214 Cls_266 = new Cls_214(this, "Arrow").id_0305(false);
    private final Cls_214 id_10467 = new Cls_214(this, "Through walls").id_0305(true);
    private final Cls_214 id_11691 = new Cls_214(this, "Friendly indicator").id_0305(false);
    private final Cls_208 id_4839 = new Cls_208(this, "Friend Color", this::id_11692)
        .id_0303(new Cls_349(0.0F, 255.0F, 0.0F, 255.0F));
    private final Cls_214 id_11693 = new Cls_214(this, "Show Thrower").id_0305(true);
    private final Cls_208 id_7757 = new Cls_208(this, "Panel Color")
        .id_0303(
            new Cls_349(
                18.0F,
                19.0F,
                24.0F,
                142.0F
            )
        );
    private final Cls_214 id_11161 = new Cls_214(this, "Liquid").id_0305(false);
    private final List<id_11693> id_3908 = new ArrayList<>();
    private final Cls_255<Cls_657> id_6447 = this::id_9638;
    private final Cls_255<Cls_021> id_11030 = this::id_11191;
    private static final int id_6185 = -510387573;
    private static final int Cls_031 = -1398970839;

    private void id_11191(Cls_021 var1) {
        this.id_11694(var1);
    }

    private Vec3d id_11217(Entity var1, Vec3d var2) {
        Vec3d var3 = var2;
        var3 = id_1283(var1)
            ? var3.multiply(0.8)
            : id_10070(var3, 0.99);
        if (!var1.hasNoGravity()) {
            var3 = var3.subtract(0.0, 0.03, 0.0);
        }

        return var3;
    }

    private void id_11696(Cls_657 var1) {
        MatrixStack var2 = var1.id_0335();
        this.id_3908.clear();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA, SrcFactor.ONE, DstFactor.ZERO);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);

        for (Entity var4 : mc.world.getEntities()) {
            boolean var5 = var4 instanceof EnderPearlEntity;
            boolean var6 = var4 instanceof TridentEntity var7 && !var7.isNoClip() && !var7.groundCollision;
            boolean var14 = var4 instanceof ArrowEntity;
            if ((var5 && this.id_9272.id_0179() || var6 && this.id_4523.id_0179() || var14 && this.Cls_266.id_0179())
                && (!var14 && !var6 || !(var4.getVelocity().lengthSquared() < 0.001))) {
                UUID var8 = ((ProjectileEntity)var4).getOwner() != null ? ((ProjectileEntity)var4).getOwner().getUuid() : null;
                PlayerEntity var9 = var8 != null ? mc.world.getPlayerByUuid(var8) : null;
                boolean var10 = false;
                String var11 = "Unknown";
                if (var9 != null) {
                    String var12 = var9.getName().getString();
                    var10 = Moondlc.getInstance().getFriendManager().id_0177(var12) || var12.equals(mc.getSession().getUsername());
                    var11 = mc.getSession().getUsername().equals(var12) ? "You" : var12;
                }

                ItemStack var15;
                if (var4 instanceof ThrownItemEntity var13) {
                    var15 = var13.getStack();
                } else if (var4 instanceof TridentEntity) {
                    var15 = new ItemStack(Items.TRIDENT);
                } else if (var4 instanceof ArrowEntity) {
                    var15 = new ItemStack(Items.ARROW);
                } else {
                    var15 = new ItemStack(Items.ENDER_PEARL);
                }

                this.id_10521(var4, var10, var15, var11, var2);
            }
        }

        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }

    private void id_11694(Cls_021 var1) {
        Cls_721 var2 = var1.id_0821();
        MatrixStack var3 = var2.getMatrices();
        Cls_481 var4 = Cls_295.id_2372.id_1295(7.0F);

        for (id_11693 var6 : this.id_3908) {
            Vec2f var7 = Cls_027.id_0878(new Vec3d(var6.id_1297.x, var6.id_1297.y, var6.id_1297.z));
            if (var7 != null) {
                float var8 = 4.0F;
                float var9 = 4.0F;
                float var10 = 1.0F;
                float var11 = 16.0F * var10;
                String var12 = String.format("%.1fs", var6.id_7160 * 50 / 1000.0);
                float var13 = var4.id_0234(var12);
                float var14 = Math.max(var11, var13) + var8 * 2.0F;
                float var15 = var9 * 2.0F + var11 + 2.0F + var4.id_8276();
                float var16 = var7.x - var14 / 2.0F;
                float var17 = var7.y;
                if (this.id_11161.id_0179()) {
                    var2.drawLiquidGlass(var16, var17, var14, var15, 1.0F, Cls_691.all(2.0F), this.id_7757.id_0337(), true);
                } else {
                    var2.drawRoundedRect(var16, var17, var14, var15, Cls_691.all(2.0F), this.id_7757.id_0337());
                }

                float var18 = var16 + (var14 - var11) / 2.0F;
                float var19 = var17 + var9;
                var2.drawItem(var6.id_5052, var18, var19, var10);
                float var20 = var16 + (var14 - var13) / 2.0F;
                float var21 = var17 + var9 + var11 + 2.0F;
                var2.drawText(var4, var12, var20, var21, Cls_312.id_2373());
                if (this.id_11693.id_0179() && !var6.id_10953.contains("Unknown")) {
                    float var22 = var4.id_0234(var6.id_10953);
                    float var23 = var7.x - var22 / 2.0F;
                    float var24 = var17 + var15 + 2.0F;
                    Cls_349 var25 = var6.id_8994 && this.id_11691.id_0179() ? this.id_4839.id_0337() : Cls_312.id_2373();
                    var2.drawText(var4, var6.id_10953, var23, var24, var25);
                }
            }
        }
    }

    private void id_9638(Cls_657 var1) {
        this.id_11696(var1);
    }

    private boolean id_11692() {
        return !this.id_11691.id_0179();
    }

    private static String[] id_11183(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Vec3d id_10070(Vec3d var0, double var1) {
        return var0.multiply(var1);
    }

    private static String id_11697(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1988552220) + var2 ^ var5 * -1331484375) ^ id_6185) + Cls_031);
        }

        return new String(var4);
    }

    private static String[] tn2x85h4q(String var0) {
        return var0.split("\u0003\u0014", -1);
    }

    private void id_10521(Entity var1, boolean var2, ItemStack var3, String var4, MatrixStack var5) {
        Cls_349 var6 = var2 && this.id_11691.id_0179() ? this.id_4839.id_0337() : Cls_312.AutoToolModule();
        Vec3d var7 = var1.getVelocity();
        Vec3d var8 = var1.getPos();
        int var10 = 0;
        float var11 = var6.id_0349() / 255.0F;
        float var12 = var6.id_0325() / 255.0F;
        float var13 = var6.id_0352() / 255.0F;
        float var14 = var6.id_0326() / 255.0F;

        for (int var15 = 0; var15 <= 149; var15++) {
            Vec3d var9 = var8;
            var8 = var8.add(var7);
            var7 = this.id_11217(var1, var7);
            boolean var16 = this.id_10467.id_0179();
            Matrix4f var17 = var5.peek().getPositionMatrix();
            BufferBuilder var18 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
            if (var16) {
                var18.vertex(var17, (float)var9.x, (float)var9.y, (float)var9.z).color(var11, var12, var13, var14);
            }

            BlockHitResult var19 = mc.world.raycast(new RaycastContext(var9, var8, ShapeType.COLLIDER, FluidHandling.NONE, var1));
            if (var19.getType() == Type.BLOCK) {
                var8 = var19.getPos();
            }

            if (var16) {
                var18.vertex(var17, (float)var8.x, (float)var8.y, (float)var8.z).color(var11, var12, var13, var14);
                BufferRenderer.drawWithGlobalProgram(var18.end());
            } else {
                var18.end();
            }

            if (var19.getType() == Type.BLOCK || var8.y < -128.0) {
                this.id_3908.add(new id_11693(var8, var10, var2, var3, var4));
                break;
            }

            var10++;
        }
    }

    private static boolean id_1283(Entity var0) {
        return var0.isTouchingWater();
    }
}
