package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.TextColor;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;
import org.joml.Vector2f;

@ModuleInfo(name = "Item ESP", category = ModuleCategory.RENDER, desc = "Renders compact item labels and falling paths")
public final class ItemESPModule extends ModuleBase {
    private final BooleanSetting labels = new BooleanSetting(this, "Labels").defaultValue(true);
    private final BooleanSetting fallingTrajectories = new BooleanSetting(this, "Falling Trajectories").defaultValue(true);
    private final BooleanSetting themeTrajectoryColor = new BooleanSetting(this, "Theme Trajectory Color").defaultValue(true);
    private final SliderSetting range = new SliderSetting(this, "Range")
        .min(8.0F)
        .max(192.0F)
        .step(2.0F)
        .defaultValue(64.0F);
    private final SliderSetting maxLabels = new SliderSetting(this, "Max Labels")
        .min(1.0F)
        .max(80.0F)
        .step(1.0F)
        .defaultValue(36.0F);
    private final SliderSetting labelScale = new SliderSetting(this, "Label Scale")
        .min(0.55F)
        .max(1.8F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final SliderSetting maxTrajectories = new SliderSetting(this, "Max Trajectories")
        .min(1.0F)
        .max(16.0F)
        .step(1.0F)
        .defaultValue(8.0F);
    private final SliderSetting trajectoryLength = new SliderSetting(this, "Trajectory Length")
        .min(12.0F)
        .max(180.0F)
        .step(1.0F)
        .defaultValue(80.0F);
    private final SliderSetting trajectoryWidth = new SliderSetting(this, "Trajectory Width")
        .min(0.5F)
        .max(3.0F)
        .step(0.1F)
        .defaultValue(1.2F);
    private final SliderSetting trajectoryGlow = new SliderSetting(this, "Trajectory Glow")
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.65F);
    private final ColorSetting tagBackground = new ColorSetting(this, "Tag Background")
        .defaultColor(
            new ClientColor(
                8.0F,
                10.0F,
                15.0F,
                225.0F
            )
        );
    private final ColorSetting trajectoryColor = new ColorSetting(this, "Trajectory Color")
        .defaultColor(
            new ClientColor(
                118.0F,
                102.0F,
                255.0F,
                255.0F
            )
        );
    private final ItemEntity[] itemEntities = new ItemEntity[80];
    private final double[] values = new double[80];
    private final ItemEntity[] itemEntities2 = new ItemEntity[16];
    private final double[] values2 = new double[16];
    private final ItemPositionBuffer[] itemPositionBuffers = new ItemPositionBuffer[16];
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_2063 = -597350251;
    private static final int id_2064 = 1375803597;

    public ItemESPModule() {
        for (int i = 0; i < this.itemPositionBuffers.length; i++) {
            this.itemPositionBuffers[i] = new ItemPositionBuffer(96);
        }
    }

    private boolean isTouchingWater(ItemPositionBuffer itemPositionBuffer, ItemEntity entity, float delta, Vec3d vec, int trajectoryLength) {
        itemPositionBuffer.updateSize();
        Vec3d position = new Vec3d(
            MathHelper.lerp(delta, entity.prevX, entity.getX()),
            MathHelper.lerp(delta, entity.prevY, entity.getY()),
            MathHelper.lerp(delta, entity.prevZ, entity.getZ())
        );
        Vec3d velocity = entity.getVelocity();
        itemPositionBuffer.add(position.subtract(vec));

        for (int i = 0; i < trajectoryLength; i++) {
            Vec3d end = position.add(velocity);
            BlockHitResult blockHitResult = mc.world.raycast(new RaycastContext(position, end, ShapeType.COLLIDER, FluidHandling.NONE, entity));
            if (blockHitResult.getType() != Type.MISS) {
                itemPositionBuffer.add(blockHitResult.getPos().subtract(vec));
                return itemPositionBuffer.getSize() > 1;
            }

            itemPositionBuffer.add(end.subtract(vec));
            position = end;
            velocity = velocity.multiply(entity.isTouchingWater() ? 0.8 : 0.99).add(0.0, -entity.getFinalGravity(), 0.0);
            if (position.y < mc.world.getBottomY() - 2.0 || velocity.lengthSquared() < 1.0E-6) {
                break;
            }
        }

        return itemPositionBuffer.getSize() > 1;
    }

    private void drawStack(DrawContext context, ItemStack item, ItemScreenBounds itemScreenBounds) {
        String text = item.getName().getString();
        if (!text.isBlank()) {
            String text2 = item.getCount() > 1 ? " x" + item.getCount() : "";
            float labelScale = this.labelScale.getValue();
            float width = Fonts.PRODUCT_SANS_MEDIUM.getWidth(text, 6.5F);
            float width2 = Fonts.PRODUCT_SANS_MEDIUM.getWidth(text2, 6.5F);
            float width3 = 13.0F + width + width2 + 3.0F;
            float x = (itemScreenBounds.minX + itemScreenBounds.maxX - width3 * labelScale) * 0.5F;
            float y = itemScreenBounds.minY - 14.5F * labelScale;
            MatrixStack matrices = context.getMatrices();
            matrices.push();
            matrices.translate(x, y, 0.0F);
            matrices.scale(labelScale, labelScale, 1.0F);
            RenderUtil.drawRoundedRect(matrices, 0.0F, 0.0F, width3, 12.0F, BorderRadius.all(1.5F), ClientColor.fromArgb(this.tagBackground.getColor().toArgb()));
            matrices.push();
            matrices.translate(3.0F, 2.0F, 0.0F);
            matrices.scale(0.5F, 0.5F, 1.0F);
            context.drawItem(item, 0, 0);
            matrices.pop();
            float x2 = 13.0F;
            float y2 = 2.45F;
            Fonts.PRODUCT_SANS_MEDIUM.draw(matrices, text, x2, y2, 6.5F, this.computeColor(item), 0.0F);
            if (!text2.isEmpty()) {
                Fonts.PRODUCT_SANS_MEDIUM.draw(matrices, text2, x2 + width, y2, 6.5F, new Color(158, 162, 174), 0.0F);
            }

            matrices.pop();
        }
    }

    private void id_2079(Matrix4f matrix, int var2, Color color, float var4, float var5) {
        for (int i = 0; i < var2; i++) {
            ItemPositionBuffer itemPositionBuffer = this.itemPositionBuffers[i];
            int size = itemPositionBuffer.getSize();
            if (size >= 2) {
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

                for (int j = 0; j < size; j++) {
                    float var11 = (float)j / (size - 1);
                    float var12 = (float)Math.pow(1.0F - var11, 1.350000023841858);
                    float var13 = var12 * var5;
                    int value = MathHelper.clamp(Math.round(color.getAlpha() * var13), 0, 255);
                    int argb = id_2080(color, value);
                    float var16 = var4 * (0.22F + var12 * 0.78F);
                    int j3 = Math.max(0, j - 1);
                    int j2 = Math.min(size - 1, j + 1);
                    double var19 = itemPositionBuffer.getX(j2) - itemPositionBuffer.getX(j3);
                    double var21 = itemPositionBuffer.getY(j2) - itemPositionBuffer.getY(j3);
                    double var23 = itemPositionBuffer.getZ(j2) - itemPositionBuffer.getZ(j3);
                    double var25 = -itemPositionBuffer.getX(j);
                    double var27 = -itemPositionBuffer.getY(j);
                    double var29 = -itemPositionBuffer.getZ(j);
                    double var31 = var21 * var29 - var23 * var27;
                    double var33 = var23 * var25 - var19 * var29;
                    double var35 = var19 * var27 - var21 * var25;
                    double var37 = var31 * var31 + var33 * var33 + var35 * var35;
                    if (var37 < 1.0E-6) {
                        var31 = -var23;
                        var33 = 0.0;
                        var35 = var19;
                        var37 = var31 * var31 + var35 * var35;
                    }

                    double var39 = var37 > 1.0E-6 ? var16 / Math.sqrt(var37) : 0.0;
                    var31 *= var39;
                    var33 *= var39;
                    var35 *= var39;
                    double x = itemPositionBuffer.getX(j);
                    double y = itemPositionBuffer.getY(j);
                    double z = itemPositionBuffer.getZ(j);
                    buffer.vertex(matrix, (float)(x + var31), (float)(y + var33), (float)(z + var35)).color(argb);
                    buffer.vertex(matrix, (float)(x - var31), (float)(y - var33), (float)(z - var35)).color(argb);
                }

                BufferRenderer.drawWithGlobalProgram(buffer.end());
            }
        }
    }

    private void onRender2D(Render2DEvent event) {
        if (this.labels.isEnabled() && mc.player != null && mc.world != null && !mc.options.hudHidden) {
            int var2 = this.id_2086(this.itemEntities, this.values, Math.round(this.maxLabels.getValue()), false);
            if (var2 != 0) {
                WorldToScreen.begin();

                try {
                    ClientDrawContext context = event.getContext();
                    float delta = event.getTickDelta();

                    for (int i = 0; i < var2; i++) {
                        ItemEntity itemEntity = this.itemEntities[i];
                        this.itemEntities[i] = null;
                        if (itemEntity != null) {
                            ItemScreenBounds itemScreenBounds = this.findItemScreenBounds(itemEntity, delta);
                            if (itemScreenBounds != null) {
                                this.drawStack(context, itemEntity.getStack(), itemScreenBounds);
                            }
                        }
                    }
                } finally {
                    WorldToScreen.end();
                }
            }
        }
    }

    private Color computeColor(ItemStack item) {
        TextColor color = item.getName().getStyle().getColor();
        if (color != null) {
            return new Color(color.getRgb());
        }

        Integer colorValue = item.getRarity().getFormatting().getColorValue();
        return colorValue == null ? Color.WHITE : new Color(colorValue);
    }

    private boolean Cls_015(ItemEntity entity) {
        if (!entity.isOnGround() && !entity.isTouchingWater() && !entity.isSubmergedInWater()) {
            Vec3d velocity = entity.getVelocity();
            return velocity.y < -0.0025
                && velocity.lengthSquared() >= 3.9999998989515007E-4;
        } else {
            return false;
        }
    }

    private ItemScreenBounds findItemScreenBounds(ItemEntity itemEntity, float delta) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        double var3 = MathHelper.lerp(delta, itemEntity.prevX, itemEntity.getX());
        double var5 = MathHelper.lerp(delta, itemEntity.prevY, itemEntity.getY());
        double var7 = MathHelper.lerp((double)delta, itemEntity.prevZ, itemEntity.getZ());
        Box box = itemEntity.getBoundingBox().offset(var3 - itemEntity.getX(), var5 - itemEntity.getY(), var7 - itemEntity.getZ());
        float minX = 3.4028235E38F;
        float minY = 3.4028235E38F;
        float maxX = -3.4028235E38F;
        float maxY = -3.4028235E38F;
        boolean var14 = false;

        for (int i = 0; i < 8; i++) {
            double x = (i & 1) == 0 ? box.minX : box.maxX;
            double y = (i & 2) == 0 ? box.minY : box.maxY;
            double z = (i & 4) == 0 ? box.minZ : box.maxZ;
            Vector2f vector2f = WorldToScreen.computeVector2f(x, y, z);
            if (vector2f.x != 3.4028235E38F && vector2f.y != 3.4028235E38F) {
                var14 = true;
                minX = Math.min(minX, vector2f.x);
                minY = Math.min(minY, vector2f.y);
                maxX = Math.max(maxX, vector2f.x);
                maxY = Math.max(maxY, vector2f.y);
            }
        }

        return var14 ? new ItemScreenBounds(minX, minY, maxX, maxY) : null;
    }

    private void onRender3D(Render3DEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.fallingTrajectories.isEnabled() && mc.player != null && mc.world != null) {
            int var2 = this.id_2086(this.itemEntities2, this.values2, Math.round(this.maxTrajectories.getValue()), true);
            if (var2 != 0) {
                Vec3d pos = event.getCamera().getPos();
                int var4 = 0;
                int trajectoryLength = Math.round(this.trajectoryLength.getValue());

                for (int i = 0; i < var2; i++) {
                    ItemEntity entity = this.itemEntities2[i];
                    this.itemEntities2[i] = null;
                    if (entity != null) {
                        ItemPositionBuffer itemPositionBuffer = this.itemPositionBuffers[var4];
                        if (this.isTouchingWater(itemPositionBuffer, entity, event.getTickDelta(), pos, trajectoryLength)) {
                            var4++;
                        }
                    }
                }

                if (var4 > 0) {
                    this.Cls_238(event.getMatrices(), var4);
                }
            }
        }
    }

    private int id_2086(ItemEntity[] itemEntities, double[] values, int maxLabels, boolean var4) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        int var5 = Math.min(itemEntities.length, Math.max(1, maxLabels));
        int var6 = 0;
        double var7 = this.range.getValue() * this.range.getValue();

        for (Entity entity2 : mc.world.getEntities()) {
            if (entity2 instanceof ItemEntity entity && !entity.isRemoved() && !entity.getStack().isEmpty() && (!var4 || this.Cls_015(entity))) {
                double var12 = mc.player.squaredDistanceTo(entity);
                if (!(var12 > var7)) {
                    if (var6 < var5) {
                        itemEntities[var6] = entity;
                        values[var6] = var12;
                        var6++;
                    } else {
                        int i2 = 0;

                        for (int i = 1; i < var6; i++) {
                            if (values[i] > values[i2]) {
                                i2 = i;
                            }
                        }

                        if (var12 < values[i2]) {
                            itemEntities[i2] = entity;
                            values[i2] = var12;
                        }
                    }
                }
            }
        }

        return var6;
    }

    private static int id_2080(Color color, int value) {
        return MathHelper.clamp(value, 0, 255) << 24
            | color.getRGB() & (16777215);
    }

    private void Cls_238(MatrixStack matrices, int var2) {
        Color color = this.themeTrajectoryColor.isEnabled() ? new Color(ThemeColorUtil.getThemeColor().getRGB(), true) : new Color(this.trajectoryColor.getColor().toArgb(), true);
        float var4 = 0.06F + this.trajectoryWidth.getValue() * 0.07F;
        float trajectoryGlow = this.trajectoryGlow.getValue();
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        if (trajectoryGlow > 0.0F) {
            this.id_2079(positionMatrix, var2, color, var4 * 3.3F, 0.18F * trajectoryGlow);
            this.id_2079(positionMatrix, var2, color, var4 * 1.8F, 0.34F * trajectoryGlow);
        }

        this.id_2079(positionMatrix, var2, color, var4, 0.86F);
        RenderSystem.depthMask(true);
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
}
