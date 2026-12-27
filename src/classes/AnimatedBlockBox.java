package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.client.util.math.MatrixStack;

public final class AnimatedBlockBox {
    private final BlockPos blockPos;
    private final Color lineColor;
    private final int lineWidth;
    private final Color fillColor;
    private final WorldLineAnimation animationMode;
    private final WorldBoxRenderMode renderMode;
    public final long effectDuration;

    public AnimatedBlockBox(BlockPos pos, Color lineColor, int lineWidth, Color fillColor, WorldLineAnimation animationMode, WorldBoxRenderMode renderMode, long effectDuration) {
        this.blockPos = pos;
        this.lineColor = lineColor;
        this.lineWidth = lineWidth;
        this.fillColor = fillColor;
        this.animationMode = animationMode;
        this.renderMode = renderMode;
        this.effectDuration = effectDuration;
    }

    public BlockPos pos() {
        return this.blockPos;
    }

    public int lineWidth() {
        return this.lineWidth;
    }

    private static Color injectAlpha(Color fillColor, int var1) {
        return new Color(fillColor.getRed(), fillColor.getGreen(), fillColor.getBlue(), Math.max(0, Math.min(255, var1)));
    }

    public void renderWithTime(Long var1, MatrixStack matrices) {
        float var3 = (float)var1.longValue();
        float effectDuration = (float)this.effectDuration;
        switch (this.animationMode) {
            case id_6230:
                Box box = new Box(
                    this.blockPos.getX(),
                    this.blockPos.getY(),
                    this.blockPos.getZ(),
                    this.blockPos.getX() + 1,
                    this.blockPos.getY() + 1,
                    this.blockPos.getZ() + 1
                );
                renderBox(var3, effectDuration, matrices, box, this.renderMode, this.lineColor, this.lineWidth, this.fillColor);
                break;
            case id_6231:
                float var16 = var3 / effectDuration;
                float var23 = var16 * 0.3F;
                Box box2 = new Box(
                    this.blockPos.getX(),
                    this.blockPos.getY() + var23,
                    this.blockPos.getZ(),
                    this.blockPos.getX() + 1,
                    this.blockPos.getY() + 1 + var23,
                    this.blockPos.getZ() + 1
                );
                queueBox(
                    box2,
                    this.renderMode,
                    injectAlpha(this.lineColor, (int)(this.lineColor.getAlpha() * (1.0F - var16))),
                    this.lineWidth,
                    injectAlpha(this.fillColor, (int)(this.fillColor.getAlpha() * (1.0F - var16)))
                );
                break;
            case id_6232:
                float var15 = var3 / effectDuration;
                float var22 = 1.0F - var15;
                Box box3 = new Box(
                    this.blockPos.getX(),
                    this.blockPos.getY(),
                    this.blockPos.getZ(),
                    this.blockPos.getX() + 1,
                    this.blockPos.getY() + 1,
                    this.blockPos.getZ() + 1
                );
                double var31 = (1.0 - var22) * 0.5;
                Box box4 = new Box(
                    box3.minX + var31,
                    box3.minY + var31,
                    box3.minZ + var31,
                    box3.maxX - var31,
                    box3.maxY - var31,
                    box3.maxZ - var31
                );
                queueBox(box4, this.renderMode, this.lineColor, this.lineWidth, injectAlpha(this.fillColor, (int)(this.fillColor.getAlpha() * var22)));
                break;
            case id_5098:
                queueBox(new Box(this.blockPos), this.renderMode, this.lineColor, this.lineWidth, this.fillColor);
                break;
            case id_6233:
                float var21 = effectDuration / 3.0F;
                float var14;
                if (var3 > var21) {
                    var14 = 1.0F - (var3 - var21) / (effectDuration - var21);
                } else {
                    var14 = var3 / var21;
                }

                double var27 = (1.0 - var14) * 0.5;
                Box box5 = new Box(
                    this.blockPos.getX(),
                    this.blockPos.getY(),
                    this.blockPos.getZ(),
                    this.blockPos.getX() + 1,
                    this.blockPos.getY() + 1,
                    this.blockPos.getZ() + 1
                );
                Box box6 = new Box(
                    box5.minX + var27,
                    box5.minY + var27,
                    box5.minZ + var27,
                    box5.maxX - var27,
                    box5.maxY - var27,
                    box5.maxZ - var27
                );
                queueBox(box6, this.renderMode, this.lineColor, this.lineWidth, injectAlpha(this.fillColor, (int)(this.fillColor.getAlpha() * var14)));
                break;
            case id_6234:
                float var13 = var3 / effectDuration;
                float var20 = var13;
                double var26 = (1.0 - var20) * 0.5;
                Box box7 = new Box(
                    this.blockPos.getX(),
                    this.blockPos.getY(),
                    this.blockPos.getZ(),
                    this.blockPos.getX() + 1,
                    this.blockPos.getY() + 1,
                    this.blockPos.getZ() + 1
                );
                Box box8 = new Box(
                    box7.minX + var26,
                    box7.minY + var26,
                    box7.minZ + var26,
                    box7.maxX - var26,
                    box7.maxY - var26,
                    box7.maxZ - var26
                );
                queueBox(box8, this.renderMode, this.lineColor, this.lineWidth, injectAlpha(this.fillColor, (int)(this.fillColor.getAlpha() * (1.0F - var13))));
                break;
            case id_6235:
                float var12 = var3 / effectDuration;
                float var19 = var12;
                double var25 = (1.0 - var19) * 0.5;
                Box box9 = new Box(
                    this.blockPos.getX(),
                    this.blockPos.getY(),
                    this.blockPos.getZ(),
                    this.blockPos.getX() + 1,
                    this.blockPos.getY() + 1,
                    this.blockPos.getZ() + 1
                );
                Box box10 = new Box(
                    box9.minX + var25,
                    box9.minY + var25,
                    box9.minZ + var25,
                    box9.maxX - var25,
                    box9.maxY - var25,
                    box9.maxZ - var25
                );
                queueBox(box10, this.renderMode, this.lineColor, this.lineWidth, injectAlpha(this.fillColor, (int)(this.fillColor.getAlpha() * var19)));
                break;
            case id_3974:
                float var11 = effectDuration * 0.4F;
                float var18;
                if (var3 < var11) {
                    var18 = 0.0F;
                } else {
                    var18 = (var3 - var11) / (effectDuration - var11) * 0.5F;
                }

                Box box11 = new Box(
                    this.blockPos.getX(),
                    this.blockPos.getY(),
                    this.blockPos.getZ(),
                    this.blockPos.getX() + 1,
                    this.blockPos.getY() + 1,
                    this.blockPos.getZ() + 1
                );
                Box box12 = new Box(
                    box11.minX - var18,
                    box11.minY - var18,
                    box11.minZ - var18,
                    box11.maxX + var18,
                    box11.maxY + var18,
                    box11.maxZ + var18
                );
                float var32 = Math.max(0.0F, 1.0F - var3 / effectDuration);
                queueBox(box12, this.renderMode, this.lineColor, this.lineWidth, injectAlpha(this.fillColor, (int)(this.fillColor.getAlpha() * var32)));
                break;
            case id_6236:
                float var5 = effectDuration * 0.4F;
                float var6;
                if (var3 < var5) {
                    var6 = (1.0F - var3 / var5) * 0.25F;
                } else {
                    var6 = 0.0F;
                }

                Box box13 = new Box(
                    this.blockPos.getX(),
                    this.blockPos.getY(),
                    this.blockPos.getZ(),
                    this.blockPos.getX() + 1,
                    this.blockPos.getY() + 1,
                    this.blockPos.getZ() + 1
                );
                Box box14 = new Box(
                    box13.minX - var6,
                    box13.minY - var6,
                    box13.minZ - var6,
                    box13.maxX + var6,
                    box13.maxY + var6,
                    box13.maxZ + var6
                );
                float var9 = Math.max(0.0F, 1.0F - var3 / effectDuration);
                queueBox(box14, this.renderMode, this.lineColor, this.lineWidth, injectAlpha(this.fillColor, (int)(this.fillColor.getAlpha() * var9)));
        }
    }

    public WorldLineAnimation animationMode() {
        return this.animationMode;
    }

    public long effectDuration() {
        return this.effectDuration;
    }

    public Color lineColor() {
        return this.lineColor;
    }

    private static void renderBox(float var0, float effectDuration, MatrixStack matrices, Box box, WorldBoxRenderMode renderMode, Color lineColor, int c, Color fillColor) {
        float var8 = Math.max(0.0F, 1.0F - var0 / effectDuration);
        queueBox(box, renderMode, injectAlpha(lineColor, (int)(lineColor.getAlpha() * var8)), c, injectAlpha(fillColor, (int)(fillColor.getAlpha() * var8)));
    }

    private static void queueBox(Box box2, WorldBoxRenderMode renderMode, Color d2, int c, Color d) {
        if (renderMode == WorldBoxRenderMode.BOTH || renderMode == WorldBoxRenderMode.FILL) {
            RenderHelpers.worldShapeRenderer
                .drawBox(
                    (float)box2.minX,
                    (float)box2.minY,
                    (float)box2.minZ,
                    (float)box2.maxX,
                    (float)box2.maxY,
                    (float)box2.maxZ,
                    1.0F,
                    d,
                    WorldLineDepthMode.id_5374,
                    0.0F
                );
        }

        if (renderMode == WorldBoxRenderMode.BOTH || renderMode == WorldBoxRenderMode.OUTLINE) {
            RenderHelpers.worldShapeRenderer
                .drawBox(
                    (float)box2.minX,
                    (float)box2.minY,
                    (float)box2.minZ,
                    (float)box2.maxX,
                    (float)box2.maxY,
                    (float)box2.maxZ,
                    c,
                    d2,
                    WorldLineDepthMode.id_4411,
                    0.0F
                );
        }
    }

    public Color fillColor() {
        return this.fillColor;
    }

    public WorldBoxRenderMode renderMode() {
        return this.renderMode;
    }
}
