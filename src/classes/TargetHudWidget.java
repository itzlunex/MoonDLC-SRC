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

public class TargetHudWidget extends AbstractWidget {
    private LivingEntity entity;
    private DrawContext context;
    private float partialTicks;
    private float id_5628;
    private float id_5629;
    private float current2;
    private final List<TargetHudParticle> targetHudParticles = new ArrayList<>();
    private LivingEntity entity2;
    private float totalHealth = -1.0F;
    private boolean id_0909;
    private float x;
    private float y;
    private float current4 = 0.0F;
    private float current3 = 0.0F;
    private float current5 = 0.0F;
    private final ModeWidgetSetting equipmentPos = new ModeWidgetSetting("Equipment Pos", List.of("Above", "Below"), "Above");
    private final ModeWidgetSetting healthBar = new ModeWidgetSetting("Health Bar", List.of("Below", "Above"), "Below");
    private final ModeWidgetSetting handsItems = new ModeWidgetSetting("Hands items", List.of("Right", "Left"), "Right");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Target Info";
    }

    public TargetHudWidget() {
        super(135.0F, 44.0F);
        this.widgetSize.onChange(v -> this.id_2274((Float)v));
        this.addSetting(this.equipmentPos);
        this.addSetting(this.healthBar);
        this.addSetting(this.handsItems);
        this.addSetting(this.widgetSize);
    }

    private void drawPlayer(
        MatrixStack matrices,
        PlayerEntity player,
        int i2,
        int var4,
        float x3,
        float y,
        float width,
        float height,
        float width2,
        float var10,
        float var11,
        float scale2,
        float current
    ) {
        if (!(current <= 0.001F)) {
            float scale = scale2 * current;
            float x = x3 + width * 0.5F;
            float var16 = y + height * 0.5F;
            float var17 = this.smoothStep(current);
            float x2 = 0.72F + var17 * 0.28F;
            float var19 = (1.0F - var17) * 5.0F;
            matrices.push();
            matrices.translate(x, var16 + var19, 0.0F);
            matrices.scale(x2, x2, 1.0F);
            matrices.translate(-x, -var16, 0.0F);
            MaskStack.drawGlass(matrices, x3, y, width, height, scale, 4.0F);
            MaskStack.drawRoundedRect(matrices, x3, y, width, height, 4.0F, 0.24F, scale);
            float x4 = x3 + var11;

            for (int i = i2; i < i2 + var4; i++) {
                this.render(this.computeStack(player, i), matrices, x4, y + var11, width2, scale);
                x4 += width2 + var10;
            }

            matrices.pop();
        }
    }

    private float id_3432(LivingEntity entity) {
        float maxHealth = Math.max(1.0F, entity.getMaxHealth());
        return MathHelper.clamp(entity.getAbsorptionAmount() / maxHealth, 0.0F, 1.0F);
    }

    private void id_5643(float x, float y) {
        if (!this.id_0909) {
            this.id_2031(x, y);
        } else {
            float var3 = x - this.x;
            float var4 = y - this.y;
            if (Math.abs(var3) > 0.001F || Math.abs(var4) > 0.001F) {
                for (TargetHudParticle targetHudParticle : this.targetHudParticles) {
                    targetHudParticle.id_3531(var3, var4);
                }
            }

            this.id_2031(x, y);
        }
    }

    private Vector2f createVector2f(float x, float y) {
        return new Vector2f(x + 17.5F, y + 17.5F);
    }

    private void drawEntity(float x, float y, int size, LivingEntity entity) {
        if (this.context != null) {
            Quaternionf quaternionf = new Quaternionf().rotateZ(3.1415927F);
            quaternionf.mul(new Quaternionf().rotateX(-0.5235988F));
            float bodyYaw = entity.bodyYaw;
            float yaw = entity.getYaw();
            float pitch = entity.getPitch();
            float prevHeadYaw = entity.prevHeadYaw;
            float headYaw = entity.headYaw;
            entity.bodyYaw = 180.0F;
            entity.setYaw(180.0F);
            entity.setPitch(0.0F);
            entity.headYaw = 180.0F;
            entity.prevHeadYaw = 180.0F;
            InventoryScreen.drawEntity(this.context, x, y, size, new Vector3f(0.0F, 0.0F, 0.0F), quaternionf, null, entity);
            entity.bodyYaw = bodyYaw;
            entity.setYaw(yaw);
            entity.setPitch(pitch);
            entity.prevHeadYaw = prevHeadYaw;
            entity.headYaw = headYaw;
        }
    }

    @Override
    public void render(WidgetDrawContext context) {
        this.context = context.context();
        this.partialTicks = context.partialTicks();
        this.drawAction(context.matrixStack(), () -> this.id_5474(context));
        this.context = null;
    }

    @Override
    public void render(MatrixStack matrices) {
    }

    private void drawEntity(MatrixStack matrices, LivingEntity entity, float x2, float y, float width, float scale) {
        matrices.push();
        if (entity != null && entity.hurtTime > 0) {
            float var7 = (entity.hurtTime - this.partialTicks) / 10.0F;
            if (var7 > 0.0F) {
                float var8 = MathHelper.sin(var7 * 3.1415927F * 2.0F) * 4.0F;
                matrices.translate(x2 + width / 2.0F, y + width / 2.0F, 0.0F);
                matrices.multiply(new Quaternionf().rotateZ((float)Math.toRadians(var8)));
                float x = 1.0F + MathHelper.sin(var7 * 3.1415927F) * 0.05F;
                matrices.scale(x, x, 1.0F);
                matrices.translate(-(x2 + width / 2.0F), -(y + width / 2.0F), 0.0F);
            }
        }

        if (entity instanceof PlayerEntity orCreatePreviewPlayer) {
            int var11 = Math.min(140, orCreatePreviewPlayer.hurtTime * 16);
            RenderHelpers.textureQuadRenderer.drawPlayer(matrices, orCreatePreviewPlayer, x2, y, width, width, 0.85F, 5.0F, new Color(255, 255 - var11, 255 - var11, Math.round(255.0F * scale)));
        } else {
            this.drawEntity(x2 + width / 2.0F, y + width - 1.0F, Math.round(width / 1.55F), entity);
        }

        matrices.pop();
    }

    private void id_5647(float x, float y, float var3) {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        int var5 = 24 + Math.round(var3 * 14.0F);

        while (this.targetHudParticles.size() > 80) {
            this.targetHudParticles.remove(0);
        }

        for (int i = 0; i < var5; i++) {
            double var7 = current.nextDouble(6.283185307179586);
            float var9 = current.nextFloat(62.0F, 118.0F) + var3 * 48.0F;
            float var10 = (float)Math.cos(var7) * var9;
            float var11 = (float)Math.sin(var7) * var9;
            float var12 = current.nextFloat(4.2F, 7.4F);
            float var13 = current.nextFloat(0.62F, 0.92F);
            float var14 = current.nextFloat(0.0F, 4.0F);
            this.targetHudParticles.add(new TargetHudParticle(x + (float)Math.cos(var7) * var14, y + (float)Math.sin(var7) * var14, var10, var11, var12, var13, current.nextBoolean()));
        }
    }

    private float getTotalHealth(LivingEntity entity) {
        return entity.getHealth() + entity.getAbsorptionAmount();
    }

    private void render(MatrixStack matrices, float x, float y, float width, float height, float scale) {
        MaskStack.drawGlass(matrices, x, y, width, height, scale, 7.0F);
        MaskStack.drawRoundedRect(matrices, x, y, width, height, 7.0F, 0.24F, scale);
    }

    private Vector2f computeVector2f(LivingEntity entity, float var2) {
        if (HUDModule.getInstance().targetHUDTracking.getValue() && entity != null && entity != mc.player) {
            double x2 = RandomMath.lerp(entity.prevX, entity.getX(), this.partialTicks);
            double y = RandomMath.lerp(entity.prevY, entity.getY(), this.partialTicks) + entity.getHeight() * 0.55;
            double z = RandomMath.lerp(entity.prevZ, entity.getZ(), this.partialTicks);
            double var9 = Math.max(0.28, entity.getWidth() * 0.5);
            ScreenProjector.begin();

            try {
                Vector2f vector2f = ScreenProjector.computeVector2f(new Vec3d(x2, y, z));
                if (vector2f.x == 3.4028235E38F) {
                    return null;
                }

                Vector2f vector2f2 = ScreenProjector.computeVector2f(new Vec3d(x2 + var9, y, z));
                Vector2f vector2f3 = ScreenProjector.computeVector2f(new Vec3d(x2 - var9, y, z));
                float x = vector2f.x;
                if (vector2f2.x != 3.4028235E38F) {
                    x = Math.max(x, vector2f2.x);
                }

                if (vector2f3.x != 3.4028235E38F) {
                    x = Math.max(x, vector2f3.x);
                }

                return new Vector2f(x + 8.0F, vector2f.y - var2 * 0.55F);
            } finally {
                ScreenProjector.end();
            }
        } else {
            return null;
        }
    }

    private void id_5474(WidgetDrawContext context) {
        this.id_5650(context.matrixStack());
    }

    private void id_5650(MatrixStack matrices) {
        LivingEntity entity = this.getEntity();
        if (entity != null) {
            this.entity = entity;
        }

        float deltaTime = this.getDeltaTime();
        float scale = this.computeCurrent(entity != null, deltaTime);
        boolean var5 = entity != null && entity instanceof PlayerEntity && HUDModule.getInstance().moonDLCArmorBar.getValue();
        this.current2 = this.smoothTo(this.current2, var5 ? 1.0F : 0.0F, deltaTime, var5 ? 14.0F : 28.0F);
        if (this.isShown() && this.entity != null) {
            float x = this.roundToHalf(this.getDraggable().getX());
            float y = this.roundToHalf(this.getDraggable().getY());
            Vector2f vector2f2 = this.computeVector2f(this.entity, 36.0F);
            if (vector2f2 != null) {
                x = vector2f2.x;
                y = vector2f2.y;
            }

            matrices.push();
            float x2 = 0.92F + 0.08F * scale;
            matrices.translate(x + 56.0F, y + 18.0F, 0.0F);
            matrices.scale(x2, x2, 1.0F);
            matrices.translate(-(x + 56.0F), -(y + 18.0F), 0.0F);
            Vector2f vector2f = this.createVector2f(x, y);
            this.id_5652(this.entity, vector2f.x, vector2f.y, deltaTime, entity != null);
            this.id_1744(matrices, this.entity, x, y, scale, deltaTime);
            matrices.pop();
            this.getDraggable().setWidth(112.0F);
            this.getDraggable().setHeight(36.0F);
        } else {
            if (scale <= 0.01F) {
                this.entity = null;
                this.id_5628 = 0.0F;
                this.current2 = 0.0F;
            }
        }
    }

    private LivingEntity getEntity() {
        LivingEntity entity = TargetUtil.getEntity();
        if (entity != null) {
            return entity;
        } else {
            return mc.currentScreen instanceof ChatScreen ? mc.player : null;
        }
    }

    private void id_5652(LivingEntity entity, float x, float y, float deltaTime, boolean var5) {
        if (entity == null) {
            this.entity2 = null;
            this.totalHealth = -1.0F;
            this.targetHudParticles.clear();
            this.id_0909 = false;
        } else if (entity != this.entity2) {
            this.entity2 = entity;
            this.totalHealth = this.getTotalHealth(entity);
            this.targetHudParticles.clear();
            this.id_2031(x, y);
        } else {
            this.id_5643(x, y);
            float totalHealth = this.getTotalHealth(entity);
            if (var5 && this.totalHealth >= 0.0F && totalHealth < this.totalHealth - 0.05F) {
                this.id_5647(x, y, Math.min(1.0F, (this.totalHealth - totalHealth) / 6.0F));
            }

            this.totalHealth = totalHealth;

            for (TargetHudParticle targetHudParticle : this.targetHudParticles) {
                targetHudParticle.id_3530(deltaTime);
            }

            this.targetHudParticles.removeIf(TargetHudParticle::id_3528);
        }
    }

    private void id_1744(MatrixStack matrices, LivingEntity entity, float x, float y, float scale, float deltaTime) {
        float width = 112.0F;
        float height = 36.0F;
        this.render(matrices, x, y, width, height, scale);
        this.drawRoundedRect(matrices, scale);
        this.drawEntity(matrices, entity, x + 5.0F, y + 5.0F, 25.0F, scale);
        float x2 = x + 34.0F;
        this.current3 = this.smoothTo(this.current3, this.healthBar.isSelected("Above") ? 1.0F : 0.0F, deltaTime, 12.0F);
        float y2 = y + 5.0F * (1.0F - this.current3) + 16.0F * this.current3;
        float y3 = y + 24.0F * (1.0F - this.current3) + 6.5F * this.current3;
        this.drawEntity(matrices, entity, x2, y2, width - 40.0F, 7.2F, scale);
        this.drawEntity(matrices, entity, x2, y3, width - 42.0F, 4.5F, scale, false);
        if (entity instanceof PlayerEntity player && this.current2 > 0.01F) {
            this.drawPlayer(matrices, player, x, y, width, scale, this.current2, deltaTime);
        }
    }

    private void drawRoundedRect(MatrixStack matrices, float scale) {
        if (!this.targetHudParticles.isEmpty()) {
            Color themeColor = ThemeColorUtil.getThemeColor();

            for (TargetHudParticle targetHudParticle : this.targetHudParticles) {
                float var6 = targetHudParticle.id_3529();
                float var7 = scale * (1.0F - var6) * (targetHudParticle.nextBoolean ? 1.0F : 0.72F);
                if (!(var7 <= 0.01F)) {
                    Color color2 = targetHudParticle.nextBoolean
                        ? new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(255.0F * var7))
                        : new Color(255, 255, 255, Math.round(230.0F * var7));
                    float width2 = targetHudParticle.id_3524 * (1.0F - var6 * 0.35F);
                    float width = width2 * 2.25F;
                    Color color = new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), Math.round(color2.getAlpha() * 0.22F));
                    RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, targetHudParticle.id_3522 - width / 2.0F, targetHudParticle.id_3523 - width / 2.0F, width, width, width / 2.0F, color);
                    RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, targetHudParticle.id_3522 - width2 / 2.0F, targetHudParticle.id_3523 - width2 / 2.0F, width2, width2, width2 / 2.0F, color2);
                }
            }
        }
    }

    private void drawEntity(MatrixStack matrices, LivingEntity entity, float x, float y, float var5, float size, float alpha) {
        String text = this.trimToWidth(this.getSfMediumFont(), entity.getName().getString(), size, var5);
        this.getSfMediumFont().draw(matrices, text, x, y, size, MaskStack.whiteWithAlpha(alpha), 0.0F);
        String text2 = "Distance: " + String.format("%.1f", mc.player.distanceTo(entity));
        this.getSfSemiboldFont().draw(matrices, this.trimToWidth(this.getSfSemiboldFont(), text2, 6.0F, var5), x, y + 9.2F, 6.0F, MaskStack.createColor(0.82F * alpha), 0.0F);
    }

    private float id_5658(LivingEntity entity) {
        float maxHealth = Math.max(1.0F, entity.getMaxHealth());
        return MathHelper.clamp(this.getTotalHealth(entity) / maxHealth, 0.0F, 1.0F);
    }

    private void id_2274(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    private void drawEntity(MatrixStack matrices, LivingEntity entity, float x, float y, float width, float height, float scale, boolean var8) {
        float dragStartX = this.id_5658(entity);
        float dragStartX2 = this.id_3432(entity);
        this.id_5628 = RandomMath.id_1903(this.id_5628, dragStartX, 0.2F);
        this.id_5629 = RandomMath.id_1903(this.id_5629, dragStartX2, 0.14F);
        float radius = 1.2F;
        long now = System.currentTimeMillis();
        float var14 = (float)Math.sin(now * 0.0025) * 0.15F;
        int var15 = ColorUtil.interpolate(new Color(241, 196, 15).getRGB(), new Color(46, 204, 113).getRGB(), 0.2F + var14);
        int var16 = ColorUtil.interpolate(new Color(46, 204, 113).getRGB(), new Color(26, 188, 156).getRGB(), 0.5F + var14);
        Color color = new Color(var15, true);
        Color color2 = new Color(var16, true);
        Color color3 = new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.round(235.0F * scale));
        Color color4 = new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), Math.round(235.0F * scale));
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, radius, new Color(15, 17, 22, Math.round(160.0F * scale)));
        RenderHelpers.gradientOutlineRenderer.addQuad(matrices, x, y, width * this.id_5628, height, radius, color3, color4, color3, color4);
        if (this.id_5629 > 0.01F) {
            float width2 = width * Math.min(1.0F, this.id_5629);
            float x2 = x + width - width2;
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x2, y, width2, height, radius, new Color(255, 215, 80, Math.round(180.0F * scale)));
        }

        if (var8) {
            String text = String.format("%.1f hp", this.getTotalHealth(entity));
            this.getSfSemiboldFont().draw(matrices, text, x + width - this.getSfSemiboldFont().getWidth(text, 5.8F), y - 7.1F, 5.8F, MaskStack.createColor(0.9F * scale), 0.0F);
        }
    }

    private void drawPlayer(MatrixStack matrices, PlayerEntity player, float x3, float y2, float width3, float scale, float current2, float deltaTime) {
        float width4 = 8.0F;
        float var10 = 1.5F;
        float var11 = 2.0F;
        float width = 4.0F * width4 + 3.0F * var10 + var11 * 2.0F;
        float width2 = 2.0F * width4 + 1.0F * var10 + var11 * 2.0F;
        float height = width4 + var11 * 2.0F + 1.0F;
        this.current4 = this.smoothTo(this.current4, this.equipmentPos.isSelected("Below") ? 1.0F : 0.0F, deltaTime, 12.0F);
        this.current5 = this.smoothTo(this.current5, this.handsItems.isSelected("Left") ? 1.0F : 0.0F, deltaTime, 12.0F);
        float var15 = y2 - height - 1.5F;
        float var16 = y2 + 36.0F + 1.5F;
        float y = var15 * (1.0F - this.current4) + var16 * this.current4;
        float x32 = x3;
        float var19 = x3 + width3 - width;
        float x = x32 * (1.0F - this.current5) + var19 * this.current5;
        float var21 = x3 + width3 - width2;
        float x33 = x3;
        float x2 = var21 * (1.0F - this.current5) + x33 * this.current5;
        float current = this.smoothStep(current2);
        float current3 = this.smoothStep(current2);
        this.drawPlayer(matrices, player, 2, 4, x, y, width, height, width4, var10, var11, scale, current);
        this.drawPlayer(matrices, player, 0, 2, x2, y, width2, height, width4, var10, var11, scale, current3);
    }

    private float smoothStep(float current2) {
        return current2 * current2 * (3.0F - 2.0F * current2);
    }

    private void render(ItemStack item, MatrixStack matrices2, float x, float y, float width2, float alpha) {
        if (item.isEmpty()) {
            Color color = new Color(130, 130, 130, Math.round(180.0F * alpha));
            RenderHelpers.ARC_RENDERER.addQuad(matrices2, x + 1.5F, y + 1.5F, x + width2 - 1.5F, y + width2 - 1.5F, color, 0.8F);
            RenderHelpers.ARC_RENDERER.addQuad(matrices2, x + width2 - 1.5F, y + 1.5F, x + 1.5F, y + width2 - 1.5F, color, 0.8F);
        } else if (this.context != null) {
            float x2 = width2 / 16.0F;
            MatrixStack matrices = this.context.getMatrices();
            matrices.push();
            matrices.translate(x, y, 0.0F);
            matrices.scale(x2, x2, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha);
            this.context.drawItem(item, 0, 0);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            matrices.pop();
            if (item.isDamageable()) {
                float var9 = 1.0F - (float)item.getDamage() / item.getMaxDamage();
                float width = width2;
                float height = 1.0F;
                float y2 = y + width2 + 0.5F;
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y2, width, height, 0.5F, new Color(20, 20, 20, Math.round(200.0F * alpha)));
                int var13 = MathHelper.hsvToRgb(var9 / 3.0F, 1.0F, 1.0F);
                RenderHelpers.ARC_RENDERER
                    .drawRoundedRect(
                        matrices, x, y2, width * var9, height, 0.5F, new Color(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, Math.round(255.0F * alpha))
                    );
            }
        }
    }

    private ItemStack computeStack(PlayerEntity player, int i) {
        if (i == 0) {
            return player.getMainHandStack();
        }

        if (i == 1) {
            return player.getOffHandStack();
        }

        int index = 5 - i;
        return index >= 0 && index < player.getInventory().armor.size() ? (ItemStack)player.getInventory().armor.get(index) : ItemStack.EMPTY;
    }

    private void id_2031(float x, float y) {
        this.x = x;
        this.y = y;
        this.id_0909 = true;
    }
}
