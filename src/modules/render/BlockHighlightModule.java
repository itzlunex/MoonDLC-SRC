package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "BlockHighlight", category = ModuleCategory.RENDER, desc = "Highlights the block you are looking at with custom styles")
public class BlockHighlightModule extends ModuleBase {
    public static ShaderProgramHandle blockSmokeShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("block_smoke"), VertexFormats.POSITION_COLOR);
    private static ShaderProgramKey programKey = blockSmokeShader.programKey;
    private final ModeSetting style = new ModeSetting(this, "Style");
    private final ModeOption classic = new ModeOption(this.style, "Classic");
    private final ModeOption smoke = new ModeOption(this.style, "Smoke");
    private final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    private final ModeOption theme = new ModeOption(this.colorMode, "Theme");
    private final ModeOption custom = new ModeOption(this.colorMode, "Custom");
    private final ColorSetting customColor = new ColorSetting(this, "Custom Color", this::id_0302)
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final BooleanSetting filled = new BooleanSetting(this, "Filled").defaultValue(true);
    private final BooleanSetting entityHitbox = new BooleanSetting(this, "Entity Hitbox").defaultValue(false);
    private final SliderSetting outlineAlpha = new SliderSetting(this, "Outline Alpha")
        .min(20.0F)
        .max(255.0F)
        .step(5.0F)
        .defaultValue(180.0F);
    private final SliderSetting fillAlpha = new SliderSetting(this, "Fill Alpha", this::id_0309)
        .min(0.0F)
        .max(180.0F)
        .step(5.0F)
        .defaultValue(35.0F);
    private final SliderSetting animSpeed = new SliderSetting(this, "Anim Speed")
        .min(0.05F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.3F);
    private final SliderSetting lineWidth = new SliderSetting(this, "Line Width")
        .min(0.0F)
        .max(5.0F)
        .step(0.25F)
        .defaultValue(1.5F);
    private final SliderSetting smokeAlpha = new SliderSetting(this, "Smoke Alpha", this::id_0313)
        .min(15.0F)
        .max(255.0F)
        .step(5.0F)
        .defaultValue(175.0F);
    private final SliderSetting smokeSpeed = new SliderSetting(this, "Smoke Speed", this::Cls_197)
        .min(0.05F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.45F);
    private final SliderSetting smokeScale = new SliderSetting(this, "Smoke Scale", this::id_0316)
        .min(0.2F)
        .max(1.5F)
        .step(0.05F)
        .defaultValue(0.55F);
    private Box box;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_0319 = -507316566;
    private static final int id_0320 = -858009334;

    @Override
    public void onEnable() {
        this.box = null;
    }

    @Override
    public void onDisable() {
        this.box = null;
    }

    private void addBox(BufferBuilder buffer, Matrix4f matrix, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, ClientColor color) {
        int red = (int)color.getRed();
        int green = (int)color.getGreen();
        int blue = (int)color.getBlue();
        int alpha = (int)color.getAlpha();
        buffer.vertex(matrix, (float)minX, (float)minY, (float)minZ).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)maxX, (float)maxY, (float)maxZ).color(red, green, blue, alpha);
    }

    private boolean id_0302() {
        return !this.custom.isSelected();
    }

    private void addBox(MatrixStack matrices, Box box, ClientColor color, float width) {
        Vec3d pos = mc.gameRenderer.getCamera().getPos();
        Box box2 = box.offset(-pos.x, -pos.y, -pos.z);
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.lineWidth(width);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        this.addBox(buffer, matrix, box2.minX, box2.minY, box2.minZ, box2.maxX, box2.minY, box2.minZ, color);
        this.addBox(buffer, matrix, box2.maxX, box2.minY, box2.minZ, box2.maxX, box2.minY, box2.maxZ, color);
        this.addBox(buffer, matrix, box2.maxX, box2.minY, box2.maxZ, box2.minX, box2.minY, box2.maxZ, color);
        this.addBox(buffer, matrix, box2.minX, box2.minY, box2.maxZ, box2.minX, box2.minY, box2.minZ, color);
        this.addBox(buffer, matrix, box2.minX, box2.maxY, box2.minZ, box2.maxX, box2.maxY, box2.minZ, color);
        this.addBox(buffer, matrix, box2.maxX, box2.maxY, box2.minZ, box2.maxX, box2.maxY, box2.maxZ, color);
        this.addBox(buffer, matrix, box2.maxX, box2.maxY, box2.maxZ, box2.minX, box2.maxY, box2.maxZ, color);
        this.addBox(buffer, matrix, box2.minX, box2.maxY, box2.maxZ, box2.minX, box2.maxY, box2.minZ, color);
        this.addBox(buffer, matrix, box2.minX, box2.minY, box2.minZ, box2.minX, box2.maxY, box2.minZ, color);
        this.addBox(buffer, matrix, box2.maxX, box2.minY, box2.minZ, box2.maxX, box2.maxY, box2.minZ, color);
        this.addBox(buffer, matrix, box2.minX, box2.minY, box2.maxZ, box2.minX, box2.maxY, box2.maxZ, color);
        this.addBox(buffer, matrix, box2.maxX, box2.minY, box2.maxZ, box2.maxX, box2.maxY, box2.maxZ, color);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private boolean id_0309() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.filled.isEnabled();
        }
    }

    private boolean Cls_197() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.smoke.isSelected();
        }
    }

    private boolean id_0313() {
        return !this.smoke.isSelected();
    }

    private boolean id_0316() {
        return !this.smoke.isSelected();
    }

    private void onRender3D(Render3DEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.world == null) {
            this.box = null;
        } else {
            Box box = null;
            List list = null;
            VoxelShape outlineShape = null;
            BlockPos blockPos = null;
            if (mc.crosshairTarget instanceof BlockHitResult blockHitResult && blockHitResult.getType() == Type.BLOCK) {
                blockPos = blockHitResult.getBlockPos();
                outlineShape = mc.world.getBlockState(blockPos).getOutlineShape(mc.world, blockPos);
                if (!outlineShape.isEmpty()) {
                    box = outlineShape.getBoundingBox().offset(blockPos);
                    list = new ArrayList();

                    for (Box box2 : outlineShape.getBoundingBoxes()) {
                        list.add(box2.offset(blockPos));
                    }
                }
            } else if (this.entityHitbox.isEnabled() && mc.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getType() == Type.ENTITY) {
                Entity entity = entityHitResult.getEntity();
                if (entity != null) {
                    double var9 = MathHelper.lerp(event.getTickDelta(), entity.prevX, entity.getX());
                    double var11 = MathHelper.lerp(event.getTickDelta(), entity.prevY, entity.getY());
                    double var13 = MathHelper.lerp(event.getTickDelta(), entity.prevZ, entity.getZ());
                    Box box2 = entity.getBoundingBox().offset(var9 - entity.getX(), var11 - entity.getY(), var13 - entity.getZ());
                    box = box2;
                    list = Collections.singletonList(box2);
                }
            }

            if (box != null && list != null && !list.isEmpty()) {
                ClientColor color = this.getColor();
                this.addBox(event.getMatrices(), outlineShape, blockPos, box, list, color);
            } else {
                this.box = null;
            }
        }
    }

    private void addBox(
        BlockPos blockPos,
        Box box2,
        Box box,
        double var4,
        double var6,
        double var8,
        BufferBuilder buffer,
        Matrix4f matrix,
        Vec3d pos,
        ClientColor color,
        double varX1,
        double varY1,
        double varZ1,
        double varX2,
        double varY2,
        double varZ2
    ) {
        double var26 = varX1 + blockPos.getX();
        double var28 = varY1 + blockPos.getY();
        double var30 = varZ1 + blockPos.getZ();
        double var32 = varX2 + blockPos.getX();
        double var34 = varY2 + blockPos.getY();
        double var36 = varZ2 + blockPos.getZ();
        double var38 = box2.minX + (var26 - box.minX) * var4;
        double var40 = box2.minY + (var28 - box.minY) * var6;
        double var42 = box2.minZ + (var30 - box.minZ) * var8;
        double var44 = box2.minX + (var32 - box.minX) * var4;
        double var46 = box2.minY + (var34 - box.minY) * var6;
        double var48 = box2.minZ + (var36 - box.minZ) * var8;
        this.addBox(
            buffer,
            matrix,
            var38 - pos.x,
            var40 - pos.y,
            var42 - pos.z,
            var44 - pos.x,
            var46 - pos.y,
            var48 - pos.z,
            color
        );
    }

    private ClientColor getColor() {
        return this.theme.isSelected() ? ThemeColorSetting.AutoToolModule() : this.customColor.getColor();
    }

    private Box computeBox(Box box2) {
        double delta = 0.0;
        Box box = null;

        block1: {
            if (this.box != null) {
                if (!(this.box.getCenter().squaredDistanceTo(box2.getCenter()) > 25.0)) {
                    delta = this.animSpeed.getValue();
                    this.box = new Box(
                        MathHelper.lerp(delta, this.box.minX, box2.minX),
                        MathHelper.lerp(delta, this.box.minY, box2.minY),
                        MathHelper.lerp(delta, this.box.minZ, box2.minZ),
                        MathHelper.lerp(delta, this.box.maxX, box2.maxX),
                        MathHelper.lerp(delta, this.box.maxY, box2.maxY),
                        MathHelper.lerp(delta, this.box.maxZ, box2.maxZ)
                    );
                    break block1;
                }
            }

            this.box = box2;
        }

        box = this.box;
        return box;
    }

    private void addBox(MatrixStack matrices, VoxelShape outlineShape, BlockPos blockPos, Box box2, List<Box> list, ClientColor color2) {
        Box box3 = this.computeBox(box2);
        double var8 = box2.maxX - box2.minX;
        double var10 = box2.maxY - box2.minY;
        double var12 = box2.maxZ - box2.minZ;
        double var14 = box3.maxX - box3.minX;
        double var16 = box3.maxY - box3.minY;
        double var18 = box3.maxZ - box3.minZ;
        double var20 = var8 > 0.0 ? var14 / var8 : 1.0;
        double var22 = var10 > 0.0 ? var16 / var10 : 1.0;
        double var24 = var12 > 0.0 ? var18 / var12 : 1.0;

        for (Box box4 : list) {
            double x = box3.minX + (box4.minX - box2.minX) * var20;
            double x2 = box3.minX + (box4.maxX - box2.minX) * var20;
            double y = box3.minY + (box4.minY - box2.minY) * var22;
            double y2 = box3.minY + (box4.maxY - box2.minY) * var22;
            double z = box3.minZ + (box4.minZ - box2.minZ) * var24;
            double z2 = box3.minZ + (box4.maxZ - box2.minZ) * var24;
            Box box = new Box(x, y, z, x2, y2, z2);
            if (this.style.getSelected() == this.smoke) {
                ClientColor color = this.createColor(color2, 0.52F).withAlpha(this.fillAlpha.getValue());
                if (this.filled.isEnabled()) {
                    this.drawBox(matrices, box, color);
                }

                this.addQuad(matrices, box.expand(0.001), color2, this.smokeAlpha.getValue() / 255.0F, this.smokeScale.getValue(), 1.0F);
                this.addQuad(matrices, box.expand(0.0018), this.createColor(color2, 1.25F, 255), this.smokeAlpha.getValue() / 255.0F * 0.55F, this.smokeScale.getValue() * 0.72F, 0.65F);
            } else if (this.filled.isEnabled()) {
                this.drawBox(matrices, box, color2.withAlpha(this.fillAlpha.getValue()));
            }
        }

        ClientColor color = color2.withAlpha(this.outlineAlpha.getValue());
        float lineWidth = this.lineWidth.getValue();
        if (lineWidth > 0.0F) {
            if (outlineShape != null && blockPos != null) {
                this.drawVoxelShape(matrices, outlineShape, blockPos, box2, box3.expand(0.002), var20, var22, var24, color, lineWidth);
            } else {
                this.addBox(matrices, box3.expand(0.002), color, lineWidth);
            }
        }
    }

    private ClientColor createColor(ClientColor color2, float var2) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        return new ClientColor(
            MathHelper.clamp(color2.getRed() * var2, 0.0F, 255.0F),
            MathHelper.clamp(color2.getGreen() * var2, 0.0F, 255.0F),
            MathHelper.clamp(color2.getBlue() * var2, 0.0F, 255.0F),
            color2.getAlpha()
        );
    }

    private void drawBox(MatrixStack matrices, Box box, ClientColor color) {
        Vec3d pos = mc.gameRenderer.getCamera().getPos();
        Box box2 = box.offset(-pos.x, -pos.y, -pos.z);
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.maxY,
            box2.minZ,
            box2.minX,
            box2.maxY,
            box2.minZ,
            color
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.minY,
            box2.maxZ,
            box2.maxX,
            box2.minY,
            box2.maxZ,
            box2.maxX,
            box2.maxY,
            box2.maxZ,
            box2.minX,
            box2.maxY,
            box2.maxZ,
            color
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.minY,
            box2.minZ,
            box2.minX,
            box2.minY,
            box2.maxZ,
            box2.minX,
            box2.maxY,
            box2.maxZ,
            box2.minX,
            box2.maxY,
            box2.minZ,
            color
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.maxX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.minY,
            box2.maxZ,
            box2.maxX,
            box2.maxY,
            box2.maxZ,
            box2.maxX,
            box2.maxY,
            box2.minZ,
            color
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.minY,
            box2.maxZ,
            box2.minX,
            box2.minY,
            box2.maxZ,
            color
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.maxY,
            box2.minZ,
            box2.maxX,
            box2.maxY,
            box2.minZ,
            box2.maxX,
            box2.maxY,
            box2.maxZ,
            box2.minX,
            box2.maxY,
            box2.maxZ,
            color
        );
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_0356(ShaderProgram shaderProgram, String name, float var3, float var4, float var5) {
        if (shaderProgram.getUniform(name) != null) {
            shaderProgram.getUniform(name).set(var3, var4, var5);
        }
    }

    private void setUniform(ShaderProgram shaderProgram, String name, float value) {
        if (shaderProgram.getUniform(name) != null) {
            shaderProgram.getUniform(name).set(value);
        }
    }

    private void drawVoxelShape(
        MatrixStack matrices, VoxelShape outlineShape, BlockPos blockPos, Box box2, Box box, double var6, double var8, double var10, ClientColor color, float width
    ) {
        Vec3d pos = mc.gameRenderer.getCamera().getPos();
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.lineWidth(width);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        outlineShape.forEachEdge((varX1, varY1, varZ1, varX2, varY2, varZ2) -> this.addBox(blockPos, box2, box, var6, var8, var10, buffer, positionMatrix, pos, color, varX1, varY1, varZ1, varX2, varY2, varZ2));
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void addQuad(
        BufferBuilder buffer,
        Matrix4f matrix,
        double x,
        double y,
        double z,
        double x2,
        double y2,
        double z2,
        double x3,
        double y3,
        double z3,
        double x4,
        double y4,
        double z4,
        ClientColor color
    ) {
        int red = (int)color.getRed();
        int green = (int)color.getGreen();
        int blue = (int)color.getBlue();
        int alpha = (int)color.getAlpha();
        buffer.vertex(matrix, (float)x, (float)y, (float)z).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x2, (float)y2, (float)z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x3, (float)y3, (float)z3).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x4, (float)y4, (float)z4).color(red, green, blue, alpha);
    }

    private void id_0364(ShaderProgram shaderProgram, String name, float framebufferWidth, float framebufferHeight) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (shaderProgram.getUniform(name) != null) {
            shaderProgram.getUniform(name).set(framebufferWidth, framebufferHeight);
        }
    }

    private ClientColor createColor(ClientColor color2, float var2, int value) {
        return new ClientColor(
            MathHelper.clamp(color2.getRed() * var2, 0.0F, 255.0F),
            MathHelper.clamp(color2.getGreen() * var2, 0.0F, 255.0F),
            MathHelper.clamp(color2.getBlue() * var2, 0.0F, 255.0F),
            MathHelper.clamp(value, 0.0F, 255.0F)
        );
    }

    private void addQuad(MatrixStack matrices, Box box, ClientColor color, float value, float smokeScale, float var6) {
        Vec3d pos = mc.gameRenderer.getCamera().getPos();
        Box box2 = box.offset(-pos.x, -pos.y, -pos.z).expand(0.0015);
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        ShaderProgram shaderProgram = RenderSystem.setShader(programKey);
        if (shaderProgram != null) {
            this.setUniform(shaderProgram, "Time", (float)(System.nanoTime() / 1.0E9) * this.smokeSpeed.getValue());
            this.id_0364(shaderProgram, "Resolution", mc.getWindow().getFramebufferWidth(), mc.getWindow().getFramebufferHeight());
            this.id_0356(shaderProgram, "SmokeColor", color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F);
            this.setUniform(shaderProgram, "EffectAlpha", MathHelper.clamp(value, 0.0F, 1.0F));
            this.setUniform(shaderProgram, "SmokeScale", Math.max(0.05F, smokeScale));
            this.setUniform(shaderProgram, "SmokeIntensity", Math.max(0.0F, var6));
        }

        ClientColor color2 = color.withAlpha(Math.round(value * 255.0F));
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.maxY,
            box2.minZ,
            box2.minX,
            box2.maxY,
            box2.minZ,
            color2
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.minY,
            box2.maxZ,
            box2.maxX,
            box2.minY,
            box2.maxZ,
            box2.maxX,
            box2.maxY,
            box2.maxZ,
            box2.minX,
            box2.maxY,
            box2.maxZ,
            color2
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.minY,
            box2.minZ,
            box2.minX,
            box2.minY,
            box2.maxZ,
            box2.minX,
            box2.maxY,
            box2.maxZ,
            box2.minX,
            box2.maxY,
            box2.minZ,
            color2
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.maxX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.minY,
            box2.maxZ,
            box2.maxX,
            box2.maxY,
            box2.maxZ,
            box2.maxX,
            box2.maxY,
            box2.minZ,
            color2
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.minY,
            box2.minZ,
            box2.maxX,
            box2.minY,
            box2.maxZ,
            box2.minX,
            box2.minY,
            box2.maxZ,
            color2
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box2.minX,
            box2.maxY,
            box2.minZ,
            box2.maxX,
            box2.maxY,
            box2.minZ,
            box2.maxX,
            box2.maxY,
            box2.maxZ,
            box2.minX,
            box2.maxY,
            box2.maxZ,
            color2
        );
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
}
