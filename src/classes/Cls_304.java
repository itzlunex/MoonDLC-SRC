package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class Cls_304 extends Cls_248 {
    private LivingEntity id_5625;
    private DrawContext id_5626;
    private float id_5627;
    private float id_5628;
    private float id_5629;
    private float id_5630;
    private final List<Cls_179> id_2439 = new ArrayList<>();
    private LivingEntity id_5631;
    private float Cls_265 = -1.0F;
    private boolean id_0909;
    private float id_5632;
    private float id_5633;
    private float id_5634 = 0.0F;
    private float id_5635 = 0.0F;
    private float id_5636 = 0.0F;
    private final Cls_619 ChestStealerModule = new Cls_619("Equipment Pos", List.of("Above", "Below"), "Above");
    private final Cls_619 id_5637 = new Cls_619("Health Bar", List.of("Below", "Above"), "Below");
    private final Cls_619 id_5638 = new Cls_619("Hands items", List.of("Right", "Left"), "Right");
    private final Cls_454 id_0855 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Target Info";
    }

    public Cls_304() {
        super(135.0F, 44.0F);
        this.id_0855.id_1769(v -> this.id_2274((Float)v));
        this.id_1771(this.ChestStealerModule);
        this.id_1771(this.id_5637);
        this.id_1771(this.id_5638);
        this.id_1771(this.id_0855);
    }

    private void id_5639(
        MatrixStack var1,
        PlayerEntity var2,
        int var3,
        int var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13
    ) {
        if (!(var13 <= 0.001F)) {
            float var14 = var12 * var13;
            float var15 = var5 + var7 * 0.5F;
            float var16 = var6 + var8 * 0.5F;
            float var17 = this.id_5640(var13);
            float var18 = 0.72F + var17 * 0.28F;
            float var19 = (1.0F - var17) * 5.0F;
            var1.push();
            var1.translate(var15, var16 + var19, 0.0F);
            var1.scale(var18, var18, 1.0F);
            var1.translate(-var15, -var16, 0.0F);
            Cls_373.id_4282(var1, var5, var6, var7, var8, var14, 4.0F);
            Cls_373.Cls_550(var1, var5, var6, var7, var8, 4.0F, 0.24F, var14);
            float var20 = var5 + var11;

            for (int var21 = var3; var21 < var3 + var4; var21++) {
                this.id_5641(this.id_5642(var2, var21), var1, var20, var6 + var11, var9, var14);
                var20 += var9 + var10;
            }

            var1.pop();
        }
    }

    private float id_3432(LivingEntity var1) {
        float var2 = Math.max(1.0F, var1.getMaxHealth());
        return MathHelper.clamp(var1.getAbsorptionAmount() / var2, 0.0F, 1.0F);
    }

    private void id_5643(float var1, float var2) {
        if (!this.id_0909) {
            this.id_2031(var1, var2);
        } else {
            float var3 = var1 - this.id_5632;
            float var4 = var2 - this.id_5633;
            if (Math.abs(var3) > 0.001F || Math.abs(var4) > 0.001F) {
                for (Cls_179 var6 : this.id_2439) {
                    var6.id_3531(var3, var4);
                }
            }

            this.id_2031(var1, var2);
        }
    }

    private Vector2f Cls_340(float var1, float var2) {
        return new Vector2f(var1 + 17.5F, var2 + 17.5F);
    }

    private void id_5644(float var1, float var2, int var3, LivingEntity var4) {
        if (this.id_5626 != null) {
            Quaternionf var5 = new Quaternionf().rotateZ(3.1415927F);
            var5.mul(new Quaternionf().rotateX(-0.5235988F));
            float var6 = var4.bodyYaw;
            float var7 = var4.getYaw();
            float var8 = var4.getPitch();
            float var9 = var4.prevHeadYaw;
            float var10 = var4.headYaw;
            var4.bodyYaw = 180.0F;
            var4.setYaw(180.0F);
            var4.setPitch(0.0F);
            var4.headYaw = 180.0F;
            var4.prevHeadYaw = 180.0F;
            InventoryScreen.drawEntity(this.id_5626, var1, var2, var3, new Vector3f(0.0F, 0.0F, 0.0F), var5, null, var4);
            var4.bodyYaw = var6;
            var4.setYaw(var7);
            var4.setPitch(var8);
            var4.prevHeadYaw = var9;
            var4.headYaw = var10;
        }
    }

    @Override
    public void id_1772(Cls_822 var1) {
        this.id_5626 = var1.context();
        this.id_5627 = var1.partialTicks();
        this.id_5473(var1.matrixStack(), () -> this.id_5474(var1));
        this.id_5626 = null;
    }

    @Override
    public void id_1772(MatrixStack var1) {
    }

    private void id_5645(MatrixStack var1, LivingEntity var2, float var3, float var4, float var5, float var6) {
        var1.push();
        if (var2 != null && var2.hurtTime > 0) {
            float var7 = (var2.hurtTime - this.id_5627) / 10.0F;
            if (var7 > 0.0F) {
                float var8 = MathHelper.sin(var7 * 3.1415927F * 2.0F) * 4.0F;
                var1.translate(var3 + var5 / 2.0F, var4 + var5 / 2.0F, 0.0F);
                var1.multiply(new Quaternionf().rotateZ((float)Math.toRadians(var8)));
                float var9 = 1.0F + MathHelper.sin(var7 * 3.1415927F) * 0.05F;
                var1.scale(var9, var9, 1.0F);
                var1.translate(-(var3 + var5 / 2.0F), -(var4 + var5 / 2.0F), 0.0F);
            }
        }

        if (var2 instanceof PlayerEntity var10) {
            int var11 = Math.min(140, var10.hurtTime * 16);
            Cls_058.id_1196.id_5646(var1, var10, var3, var4, var5, var5, 0.85F, 5.0F, new Color(255, 255 - var11, 255 - var11, Math.round(255.0F * var6)));
        } else {
            this.id_5644(var3 + var5 / 2.0F, var4 + var5 - 1.0F, Math.round(var5 / 1.55F), var2);
        }

        var1.pop();
    }

    private void id_5647(float var1, float var2, float var3) {
        ThreadLocalRandom var4 = ThreadLocalRandom.current();
        int var5 = 24 + Math.round(var3 * 14.0F);

        while (this.id_2439.size() > 80) {
            this.id_2439.remove(0);
        }

        for (int var6 = 0; var6 < var5; var6++) {
            double var7 = var4.nextDouble(6.283185307179586);
            float var9 = var4.nextFloat(62.0F, 118.0F) + var3 * 48.0F;
            float var10 = (float)Math.cos(var7) * var9;
            float var11 = (float)Math.sin(var7) * var9;
            float var12 = var4.nextFloat(4.2F, 7.4F);
            float var13 = var4.nextFloat(0.62F, 0.92F);
            float var14 = var4.nextFloat(0.0F, 4.0F);
            this.id_2439.add(new Cls_179(var1 + (float)Math.cos(var7) * var14, var2 + (float)Math.sin(var7) * var14, var10, var11, var12, var13, var4.nextBoolean()));
        }
    }

    private float id_5648(LivingEntity var1) {
        return var1.getHealth() + var1.getAbsorptionAmount();
    }

    private void Cls_398(MatrixStack var1, float var2, float var3, float var4, float var5, float var6) {
        Cls_373.id_4282(var1, var2, var3, var4, var5, var6, 7.0F);
        Cls_373.Cls_550(var1, var2, var3, var4, var5, 7.0F, 0.24F, var6);
    }

    private Vector2f id_5649(LivingEntity var1, float var2) {
        if (HUDModule.id_1874().Cls_600.id_0195() && var1 != null && var1 != mc.player) {
            double var3 = Cls_798.id_1130(var1.prevX, var1.getX(), this.id_5627);
            double var5 = Cls_798.id_1130(var1.prevY, var1.getY(), this.id_5627) + var1.getHeight() * 0.55;
            double var7 = Cls_798.id_1130(var1.prevZ, var1.getZ(), this.id_5627);
            double var9 = Math.max(0.28, var1.getWidth() * 0.5);
            Cls_602.id_1060();

            try {
                Vector2f var11 = Cls_602.FlameHandsModule(new Vec3d(var3, var5, var7));
                if (var11.x == 3.4028235E38F) {
                    return null;
                }

                Vector2f var12 = Cls_602.FlameHandsModule(new Vec3d(var3 + var9, var5, var7));
                Vector2f var13 = Cls_602.FlameHandsModule(new Vec3d(var3 - var9, var5, var7));
                float var14 = var11.x;
                if (var12.x != 3.4028235E38F) {
                    var14 = Math.max(var14, var12.x);
                }

                if (var13.x != 3.4028235E38F) {
                    var14 = Math.max(var14, var13.x);
                }

                return new Vector2f(var14 + 8.0F, var11.y - var2 * 0.55F);
            } finally {
                Cls_602.id_1061();
            }
        } else {
            return null;
        }
    }

    private void id_5474(Cls_822 var1) {
        this.id_5650(var1.matrixStack());
    }

    private void id_5650(MatrixStack var1) {
        LivingEntity var2 = this.id_5651();
        if (var2 != null) {
            this.id_5625 = var2;
        }

        float var3 = this.id_1773();
        float var4 = this.id_1775(var2 != null, var3);
        boolean var5 = var2 != null && var2 instanceof PlayerEntity && HUDModule.id_1874().Cls_643.id_0195();
        this.id_5630 = this.id_1776(this.id_5630, var5 ? 1.0F : 0.0F, var3, var5 ? 14.0F : 28.0F);
        if (this.id_0232() && this.id_5625 != null) {
            float var6 = this.id_1778(this.id_1768().getX());
            float var7 = this.id_1778(this.id_1768().getY());
            Vector2f var8 = this.id_5649(this.id_5625, 36.0F);
            if (var8 != null) {
                var6 = var8.x;
                var7 = var8.y;
            }

            var1.push();
            float var9 = 0.92F + 0.08F * var4;
            var1.translate(var6 + 56.0F, var7 + 18.0F, 0.0F);
            var1.scale(var9, var9, 1.0F);
            var1.translate(-(var6 + 56.0F), -(var7 + 18.0F), 0.0F);
            Vector2f var10 = this.Cls_340(var6, var7);
            this.id_5652(this.id_5625, var10.x, var10.y, var3, var2 != null);
            this.id_1744(var1, this.id_5625, var6, var7, var4, var3);
            var1.pop();
            this.id_1768().setWidth(112.0F);
            this.id_1768().setHeight(36.0F);
        } else {
            if (var4 <= 0.01F) {
                this.id_5625 = null;
                this.id_5628 = 0.0F;
                this.id_5630 = 0.0F;
            }
        }
    }

    private LivingEntity id_5651() {
        LivingEntity var1 = Cls_052.id_1118();
        if (var1 != null) {
            return var1;
        } else {
            return mc.currentScreen instanceof ChatScreen ? mc.player : null;
        }
    }

    private void id_5652(LivingEntity var1, float var2, float var3, float var4, boolean var5) {
        if (var1 == null) {
            this.id_5631 = null;
            this.Cls_265 = -1.0F;
            this.id_2439.clear();
            this.id_0909 = false;
        } else if (var1 != this.id_5631) {
            this.id_5631 = var1;
            this.Cls_265 = this.id_5648(var1);
            this.id_2439.clear();
            this.id_2031(var2, var3);
        } else {
            this.id_5643(var2, var3);
            float var6 = this.id_5648(var1);
            if (var5 && this.Cls_265 >= 0.0F && var6 < this.Cls_265 - 0.05F) {
                this.id_5647(var2, var3, Math.min(1.0F, (this.Cls_265 - var6) / 6.0F));
            }

            this.Cls_265 = var6;

            for (Cls_179 var8 : this.id_2439) {
                var8.id_3530(var4);
            }

            this.id_2439.removeIf(Cls_179::id_3528);
        }
    }

    private void id_1744(MatrixStack var1, LivingEntity var2, float var3, float var4, float var5, float var6) {
        float var7 = 112.0F;
        float var8 = 36.0F;
        this.Cls_398(var1, var3, var4, var7, var8, var5);
        this.id_5653(var1, var5);
        this.id_5645(var1, var2, var3 + 5.0F, var4 + 5.0F, 25.0F, var5);
        float var9 = var3 + 34.0F;
        this.id_5635 = this.id_1776(this.id_5635, this.id_5637.id_1782("Above") ? 1.0F : 0.0F, var6, 12.0F);
        float var10 = var4 + 5.0F * (1.0F - this.id_5635) + 16.0F * this.id_5635;
        float var11 = var4 + 24.0F * (1.0F - this.id_5635) + 6.5F * this.id_5635;
        this.id_5654(var1, var2, var9, var10, var7 - 40.0F, 7.2F, var5);
        this.id_5655(var1, var2, var9, var11, var7 - 42.0F, 4.5F, var5, false);
        if (var2 instanceof PlayerEntity var12 && this.id_5630 > 0.01F) {
            this.id_5656(var1, var12, var3, var4, var7, var5, this.id_5630, var6);
        }
    }

    private void id_5653(MatrixStack var1, float var2) {
        if (!this.id_2439.isEmpty()) {
            Color var3 = Cls_217.id_1905();

            for (Cls_179 var5 : this.id_2439) {
                float var6 = var5.id_3529();
                float var7 = var2 * (1.0F - var6) * (var5.id_3526 ? 1.0F : 0.72F);
                if (!(var7 <= 0.01F)) {
                    Color var8 = var5.id_3526
                        ? new Color(var3.getRed(), var3.getGreen(), var3.getBlue(), Math.round(255.0F * var7))
                        : new Color(255, 255, 255, Math.round(230.0F * var7));
                    float var9 = var5.id_3524 * (1.0F - var6 * 0.35F);
                    float var10 = var9 * 2.25F;
                    Color var11 = new Color(var8.getRed(), var8.getGreen(), var8.getBlue(), Math.round(var8.getAlpha() * 0.22F));
                    Cls_058.id_1192.id_1790(var1, var5.id_3522 - var10 / 2.0F, var5.id_3523 - var10 / 2.0F, var10, var10, var10 / 2.0F, var11);
                    Cls_058.id_1192.id_1790(var1, var5.id_3522 - var9 / 2.0F, var5.id_3523 - var9 / 2.0F, var9, var9, var9 / 2.0F, var8);
                }
            }
        }
    }

    private void id_5654(MatrixStack var1, LivingEntity var2, float var3, float var4, float var5, float var6, float var7) {
        String var8 = this.id_1785(this.Cls_574(), var2.getName().getString(), var6, var5);
        this.Cls_574().id_1789(var1, var8, var3, var4, var6, Cls_373.id_1788(var7), 0.0F);
        String var9 = "Distance: " + String.format("%.1f", mc.player.distanceTo(var2));
        this.id_1786().id_1789(var1, this.id_1785(this.id_1786(), var9, 6.0F, var5), var3, var4 + 9.2F, 6.0F, Cls_373.id_5657(0.82F * var7), 0.0F);
    }

    private float id_5658(LivingEntity var1) {
        float var2 = Math.max(1.0F, var1.getMaxHealth());
        return MathHelper.clamp(this.id_5648(var1) / var2, 0.0F, 1.0F);
    }

    private void id_2274(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private void id_5655(MatrixStack var1, LivingEntity var2, float var3, float var4, float var5, float var6, float var7, boolean var8) {
        float var9 = this.id_5658(var2);
        float var10 = this.id_3432(var2);
        this.id_5628 = Cls_798.id_1903(this.id_5628, var9, 0.2F);
        this.id_5629 = Cls_798.id_1903(this.id_5629, var10, 0.14F);
        float var11 = 1.2F;
        long var12 = System.currentTimeMillis();
        float var14 = (float)Math.sin(var12 * 0.0025) * 0.15F;
        int var15 = Cls_117.Cls_620(new Color(241, 196, 15).getRGB(), new Color(46, 204, 113).getRGB(), 0.2F + var14);
        int var16 = Cls_117.Cls_620(new Color(46, 204, 113).getRGB(), new Color(26, 188, 156).getRGB(), 0.5F + var14);
        Color var17 = new Color(var15, true);
        Color var18 = new Color(var16, true);
        Color var19 = new Color(var17.getRed(), var17.getGreen(), var17.getBlue(), Math.round(235.0F * var7));
        Color var20 = new Color(var18.getRed(), var18.getGreen(), var18.getBlue(), Math.round(235.0F * var7));
        Cls_058.id_1192.id_1790(var1, var3, var4, var5, var6, var11, new Color(15, 17, 22, Math.round(160.0F * var7)));
        Cls_058.id_1195.id_1877(var1, var3, var4, var5 * this.id_5628, var6, var11, var19, var20, var19, var20);
        if (this.id_5629 > 0.01F) {
            float var21 = var5 * Math.min(1.0F, this.id_5629);
            float var22 = var3 + var5 - var21;
            Cls_058.id_1192.id_1790(var1, var22, var4, var21, var6, var11, new Color(255, 215, 80, Math.round(180.0F * var7)));
        }

        if (var8) {
            String var23 = String.format("%.1f hp", this.id_5648(var2));
            this.id_1786().id_1789(var1, var23, var3 + var5 - this.id_1786().id_1795(var23, 5.8F), var4 - 7.1F, 5.8F, Cls_373.id_5657(0.9F * var7), 0.0F);
        }
    }

    private void id_5656(MatrixStack var1, PlayerEntity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
        float var9 = 8.0F;
        float var10 = 1.5F;
        float var11 = 2.0F;
        float var12 = 4.0F * var9 + 3.0F * var10 + var11 * 2.0F;
        float var13 = 2.0F * var9 + 1.0F * var10 + var11 * 2.0F;
        float var14 = var9 + var11 * 2.0F + 1.0F;
        this.id_5634 = this.id_1776(this.id_5634, this.ChestStealerModule.id_1782("Below") ? 1.0F : 0.0F, var8, 12.0F);
        this.id_5636 = this.id_1776(this.id_5636, this.id_5638.id_1782("Left") ? 1.0F : 0.0F, var8, 12.0F);
        float var15 = var4 - var14 - 1.5F;
        float var16 = var4 + 36.0F + 1.5F;
        float var17 = var15 * (1.0F - this.id_5634) + var16 * this.id_5634;
        float var18 = var3;
        float var19 = var3 + var5 - var12;
        float var20 = var18 * (1.0F - this.id_5636) + var19 * this.id_5636;
        float var21 = var3 + var5 - var13;
        float var22 = var3;
        float var23 = var21 * (1.0F - this.id_5636) + var22 * this.id_5636;
        float var24 = this.id_5640(var7);
        float var25 = this.id_5640(var7);
        this.id_5639(var1, var2, 2, 4, var20, var17, var12, var14, var9, var10, var11, var6, var24);
        this.id_5639(var1, var2, 0, 2, var23, var17, var13, var14, var9, var10, var11, var6, var25);
    }

    private float id_5640(float var1) {
        return var1 * var1 * (3.0F - 2.0F * var1);
    }

    private void id_5641(ItemStack var1, MatrixStack var2, float var3, float var4, float var5, float var6) {
        if (var1.isEmpty()) {
            Color var14 = new Color(130, 130, 130, Math.round(180.0F * var6));
            Cls_058.id_1192.id_4074(var2, var3 + 1.5F, var4 + 1.5F, var3 + var5 - 1.5F, var4 + var5 - 1.5F, var14, 0.8F);
            Cls_058.id_1192.id_4074(var2, var3 + var5 - 1.5F, var4 + 1.5F, var3 + 1.5F, var4 + var5 - 1.5F, var14, 0.8F);
        } else if (this.id_5626 != null) {
            float var7 = var5 / 16.0F;
            MatrixStack var8 = this.id_5626.getMatrices();
            var8.push();
            var8.translate(var3, var4, 0.0F);
            var8.scale(var7, var7, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var6);
            this.id_5626.drawItem(var1, 0, 0);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var8.pop();
            if (var1.isDamageable()) {
                float var9 = 1.0F - (float)var1.getDamage() / var1.getMaxDamage();
                float var10 = var5;
                float var11 = 1.0F;
                float var12 = var4 + var5 + 0.5F;
                Cls_058.id_1192.id_1790(var8, var3, var12, var10, var11, 0.5F, new Color(20, 20, 20, Math.round(200.0F * var6)));
                int var13 = MathHelper.hsvToRgb(var9 / 3.0F, 1.0F, 1.0F);
                Cls_058.id_1192
                    .id_1790(
                        var8, var3, var12, var10 * var9, var11, 0.5F, new Color(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, Math.round(255.0F * var6))
                    );
            }
        }
    }

    private ItemStack id_5642(PlayerEntity var1, int var2) {
        if (var2 == 0) {
            return var1.getMainHandStack();
        }

        if (var2 == 1) {
            return var1.getOffHandStack();
        }

        int var3 = 5 - var2;
        return var3 >= 0 && var3 < var1.getInventory().armor.size() ? (ItemStack)var1.getInventory().armor.get(var3) : ItemStack.EMPTY;
    }

    private void id_2031(float var1, float var2) {
        this.id_5632 = var1;
        this.id_5633 = var2;
        this.id_0909 = true;
    }

    private static String[] tvbpl2wls84(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
