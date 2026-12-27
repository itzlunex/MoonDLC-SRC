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

@ModuleInfo(name = "BlockHighlight", category = ModuleCategory.Cls_213, desc = "Highlights the block you are looking at with custom styles")
public class BlockHighlightModule extends ModuleBase {
    public static Cls_733 id_0293 = new Cls_733(us.movy.moondlc.Moondlc.id("block_smoke"), VertexFormats.POSITION_COLOR);
    private static ShaderProgramKey id_0294 = id_0293.id_10025;
    private final Cls_575 id_0295 = new Cls_575(this, "Style");
    private final Cls_743 id_0296 = new Cls_743(this.id_0295, "Classic");
    private final Cls_743 id_0297 = new Cls_743(this.id_0295, "Smoke");
    private final Cls_575 id_0298 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_0299 = new Cls_743(this.id_0298, "Theme");
    private final Cls_743 id_0300 = new Cls_743(this.id_0298, "Custom");
    private final Cls_208 id_0301 = new Cls_208(this, "Custom Color", this::id_0302)
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_214 id_0304 = new Cls_214(this, "Filled").id_0305(true);
    private final Cls_214 id_0306 = new Cls_214(this, "Entity Hitbox").id_0305(false);
    private final Cls_366 id_0307 = new Cls_366(this, "Outline Alpha")
        .id_0154(20.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(180.0F);
    private final Cls_366 id_0308 = new Cls_366(this, "Fill Alpha", this::id_0309)
        .id_0154(0.0F)
        .id_0155(180.0F)
        .id_0156(5.0F)
        .id_0157(35.0F);
    private final Cls_366 id_0310 = new Cls_366(this, "Anim Speed")
        .id_0154(0.05F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.3F);
    private final Cls_366 id_0311 = new Cls_366(this, "Line Width")
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(0.25F)
        .id_0157(1.5F);
    private final Cls_366 id_0312 = new Cls_366(this, "Smoke Alpha", this::id_0313)
        .id_0154(15.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(175.0F);
    private final Cls_366 id_0314 = new Cls_366(this, "Smoke Speed", this::Cls_197)
        .id_0154(0.05F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.45F);
    private final Cls_366 id_0315 = new Cls_366(this, "Smoke Scale", this::id_0316)
        .id_0154(0.2F)
        .id_0155(1.5F)
        .id_0156(0.05F)
        .id_0157(0.55F);
    private Box id_0317;
    private final Cls_255<Cls_657> id_0318 = this::Cls_712;
    private static final int id_0319 = -507316566;
    private static final int id_0320 = -858009334;

    @Override
    public void nt() {
        this.id_0317 = null;
    }

    @Override
    public void nc() {
        this.id_0317 = null;
    }

    private void id_0323(BufferBuilder var1, Matrix4f var2, double var3, double var5, double var7, double var9, double var11, double var13, Cls_349 var15) {
        int var16 = (int)id_0324(var15);
        int var17 = (int)var15.id_0325();
        int var18 = (int)Cls_393(var15);
        int var19 = (int)var15.id_0326();
        var1.vertex(var2, (float)var3, (float)var5, (float)var7).color(var16, var17, var18, var19);
        id_0327(var1, var2, (float)var9, (float)var11, (float)var13).color(var16, var17, var18, var19);
    }

    private boolean id_0302() {
        return !this.id_0300.id_0328();
    }

    private static float id_0329(float var0, float var1, float var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private void id_0330(MatrixStack var1, Box var2, Cls_349 var3, float var4) {
        Vec3d var5 = mc.gameRenderer.getCamera().getPos();
        Box var6 = var2.offset(-var5.x, -var5.y, -var5.z);
        Matrix4f var7 = var1.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.lineWidth(var4);
        BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        this.id_0323(var8, var7, var6.minX, var6.minY, var6.minZ, var6.maxX, var6.minY, var6.minZ, var3);
        this.id_0323(var8, var7, var6.maxX, var6.minY, var6.minZ, var6.maxX, var6.minY, var6.maxZ, var3);
        this.id_0323(var8, var7, var6.maxX, var6.minY, var6.maxZ, var6.minX, var6.minY, var6.maxZ, var3);
        this.id_0323(var8, var7, var6.minX, var6.minY, var6.maxZ, var6.minX, var6.minY, var6.minZ, var3);
        this.id_0323(var8, var7, var6.minX, var6.maxY, var6.minZ, var6.maxX, var6.maxY, var6.minZ, var3);
        this.id_0323(var8, var7, var6.maxX, var6.maxY, var6.minZ, var6.maxX, var6.maxY, var6.maxZ, var3);
        this.id_0323(var8, var7, var6.maxX, var6.maxY, var6.maxZ, var6.minX, var6.maxY, var6.maxZ, var3);
        this.id_0323(var8, var7, var6.minX, var6.maxY, var6.maxZ, var6.minX, var6.maxY, var6.minZ, var3);
        this.id_0323(var8, var7, var6.minX, var6.minY, var6.minZ, var6.minX, var6.maxY, var6.minZ, var3);
        this.id_0323(var8, var7, var6.maxX, var6.minY, var6.minZ, var6.maxX, var6.maxY, var6.minZ, var3);
        this.id_0323(var8, var7, var6.minX, var6.minY, var6.maxZ, var6.minX, var6.maxY, var6.maxZ, var3);
        this.id_0323(var8, var7, var6.maxX, var6.minY, var6.maxZ, var6.maxX, var6.maxY, var6.maxZ, var3);
        BufferRenderer.drawWithGlobalProgram(var8.end());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private boolean id_0309() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0304.id_0179();
        }
    }

    private boolean Cls_197() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_0297.id_0328();
        }
    }

    private boolean id_0313() {
        return !this.id_0297.id_0328();
    }

    private boolean id_0316() {
        return !this.id_0297.id_0328();
    }

    private static String[] xw0n8shcuinl(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void Cls_712(Cls_657 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.world == null) {
            this.id_0317 = null;
        } else {
            Box var2 = null;
            List var3 = null;
            VoxelShape var4 = null;
            BlockPos var5 = null;
            if (mc.crosshairTarget instanceof BlockHitResult var6 && var6.getType() == Type.BLOCK) {
                var5 = var6.getBlockPos();
                var4 = mc.world.getBlockState(var5).getOutlineShape(mc.world, var5);
                if (!var4.isEmpty()) {
                    var2 = var4.getBoundingBox().offset(var5);
                    var3 = new ArrayList();

                    for (Box var22 : var4.getBoundingBoxes()) {
                        var3.add(var22.offset(var5));
                    }
                }
            } else if (this.id_0306.id_0179() && mc.crosshairTarget instanceof EntityHitResult var7 && var7.getType() == Type.ENTITY) {
                Entity var20 = var7.getEntity();
                if (var20 != null) {
                    double var9 = MathHelper.lerp(var1.id_0333(), var20.prevX, var20.getX());
                    double var11 = MathHelper.lerp(var1.id_0333(), var20.prevY, var20.getY());
                    double var13 = MathHelper.lerp(var1.id_0333(), var20.prevZ, var20.getZ());
                    Box var15 = var20.getBoundingBox().offset(var9 - var20.getX(), var11 - var20.getY(), var13 - var20.getZ());
                    var2 = var15;
                    var3 = Collections.singletonList(var15);
                }
            }

            if (var2 != null && var3 != null && !var3.isEmpty()) {
                Cls_349 var18 = this.id_0334();
                this.Cls_113(var1.id_0335(), var4, var5, var2, var3, var18);
            } else {
                this.id_0317 = null;
            }
        }
    }

    private void id_0336(
        BlockPos var1,
        Box var2,
        Box var3,
        double var4,
        double var6,
        double var8,
        BufferBuilder var10,
        Matrix4f var11,
        Vec3d var12,
        Cls_349 var13,
        double var14,
        double var16,
        double var18,
        double var20,
        double var22,
        double var24
    ) {
        double var26 = var14 + var1.getX();
        double var28 = var16 + var1.getY();
        double var30 = var18 + var1.getZ();
        double var32 = var20 + var1.getX();
        double var34 = var22 + var1.getY();
        double var36 = var24 + var1.getZ();
        double var38 = var2.minX + (var26 - var3.minX) * var4;
        double var40 = var2.minY + (var28 - var3.minY) * var6;
        double var42 = var2.minZ + (var30 - var3.minZ) * var8;
        double var44 = var2.minX + (var32 - var3.minX) * var4;
        double var46 = var2.minY + (var34 - var3.minY) * var6;
        double var48 = var2.minZ + (var36 - var3.minZ) * var8;
        this.id_0323(
            var10,
            var11,
            var38 - var12.x,
            var40 - var12.y,
            var42 - var12.z,
            var44 - var12.x,
            var46 - var12.y,
            var48 - var12.z,
            var13
        );
    }

    private Cls_349 id_0334() {
        return this.id_0299.id_0328() ? Cls_312.AutoToolModule() : this.id_0301.id_0337();
    }

    private Box id_0338(Box var1) {
        double var2 = 0.0;
        Box var4 = null;

        block1: {
            if (this.id_0317 != null) {
                if (!(id_0341(this.id_0317).squaredDistanceTo(id_0342(var1)) > 25.0)) {
                    var2 = this.id_0310.id_0175();
                    this.id_0317 = new Box(
                        id_0339(var2, this.id_0317.minX, var1.minX),
                        MathHelper.lerp(var2, this.id_0317.minY, var1.minY),
                        id_0340(var2, this.id_0317.minZ, var1.minZ),
                        MathHelper.lerp(var2, this.id_0317.maxX, var1.maxX),
                        MathHelper.lerp(var2, this.id_0317.maxY, var1.maxY),
                        MathHelper.lerp(var2, this.id_0317.maxZ, var1.maxZ)
                    );
                    break block1;
                }
            }

            this.id_0317 = var1;
        }

        var4 = this.id_0317;
        return var4;
    }

    private void Cls_113(MatrixStack var1, VoxelShape var2, BlockPos var3, Box var4, List<Box> var5, Cls_349 var6) {
        Box var7 = this.id_0338(var4);
        double var8 = var4.maxX - var4.minX;
        double var10 = var4.maxY - var4.minY;
        double var12 = var4.maxZ - var4.minZ;
        double var14 = var7.maxX - var7.minX;
        double var16 = var7.maxY - var7.minY;
        double var18 = var7.maxZ - var7.minZ;
        double var20 = var8 > 0.0 ? var14 / var8 : 1.0;
        double var22 = var10 > 0.0 ? var16 / var10 : 1.0;
        double var24 = var12 > 0.0 ? var18 / var12 : 1.0;

        for (Box var27 : var5) {
            double var28 = var7.minX + (var27.minX - var4.minX) * var20;
            double var30 = var7.minX + (var27.maxX - var4.minX) * var20;
            double var32 = var7.minY + (var27.minY - var4.minY) * var22;
            double var34 = var7.minY + (var27.maxY - var4.minY) * var22;
            double var36 = var7.minZ + (var27.minZ - var4.minZ) * var24;
            double var38 = var7.minZ + (var27.maxZ - var4.minZ) * var24;
            Box var40 = new Box(var28, var32, var36, var30, var34, var38);
            if (this.id_0295.id_0343() == this.id_0297) {
                Cls_349 var41 = this.id_0344(var6, 0.52F).id_0249(this.id_0308.id_0175());
                if (this.id_0304.id_0179()) {
                    this.id_0345(var1, var40, var41);
                }

                this.id_0346(var1, var40.expand(0.001), var6, this.id_0312.id_0175() / 255.0F, this.id_0315.id_0175(), 1.0F);
                this.id_0346(var1, var40.expand(0.0018), this.id_0347(var6, 1.25F, 255), this.id_0312.id_0175() / 255.0F * 0.55F, this.id_0315.id_0175() * 0.72F, 0.65F);
            } else if (this.id_0304.id_0179()) {
                this.id_0345(var1, var40, var6.id_0249(this.id_0308.id_0175()));
            }
        }

        Cls_349 var42 = var6.id_0249(this.id_0307.id_0175());
        float var43 = this.id_0311.id_0175();
        if (var43 > 0.0F) {
            if (var2 != null && var3 != null) {
                this.id_0348(var1, var2, var3, var4, var7.expand(0.002), var20, var22, var24, var42, var43);
            } else {
                this.id_0330(var1, var7.expand(0.002), var42, var43);
            }
        }
    }

    private Cls_349 id_0344(Cls_349 var1, float var2) {
        if (id_0354()) {
            throw null;
        }

        return new Cls_349(
            MathHelper.clamp(var1.id_0349() * var2, 0.0F, 255.0F),
            id_0350(var1.id_0325() * var2, 0.0F, 255.0F),
            id_0351(var1.id_0352() * var2, 0.0F, 255.0F),
            var1.id_0326()
        );
    }

    private void id_0345(MatrixStack var1, Box var2, Cls_349 var3) {
        Vec3d var4 = mc.gameRenderer.getCamera().getPos();
        Box var5 = var2.offset(-var4.x, -var4.y, -var4.z);
        Matrix4f var6 = var1.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder var7 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        this.id_0355(
            var7,
            var6,
            var5.minX,
            var5.minY,
            var5.minZ,
            var5.maxX,
            var5.minY,
            var5.minZ,
            var5.maxX,
            var5.maxY,
            var5.minZ,
            var5.minX,
            var5.maxY,
            var5.minZ,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.minX,
            var5.minY,
            var5.maxZ,
            var5.maxX,
            var5.minY,
            var5.maxZ,
            var5.maxX,
            var5.maxY,
            var5.maxZ,
            var5.minX,
            var5.maxY,
            var5.maxZ,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.minX,
            var5.minY,
            var5.minZ,
            var5.minX,
            var5.minY,
            var5.maxZ,
            var5.minX,
            var5.maxY,
            var5.maxZ,
            var5.minX,
            var5.maxY,
            var5.minZ,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.maxX,
            var5.minY,
            var5.minZ,
            var5.maxX,
            var5.minY,
            var5.maxZ,
            var5.maxX,
            var5.maxY,
            var5.maxZ,
            var5.maxX,
            var5.maxY,
            var5.minZ,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.minX,
            var5.minY,
            var5.minZ,
            var5.maxX,
            var5.minY,
            var5.minZ,
            var5.maxX,
            var5.minY,
            var5.maxZ,
            var5.minX,
            var5.minY,
            var5.maxZ,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.minX,
            var5.maxY,
            var5.minZ,
            var5.maxX,
            var5.maxY,
            var5.minZ,
            var5.maxX,
            var5.maxY,
            var5.maxZ,
            var5.minX,
            var5.maxY,
            var5.maxZ,
            var3
        );
        BufferRenderer.drawWithGlobalProgram(var7.end());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_0356(ShaderProgram var1, String var2, float var3, float var4, float var5) {
        if (var1.getUniform(var2) != null) {
            id_0357(id_0358(var1, var2), var3, var4, var5);
        }
    }

    private void id_0359(ShaderProgram var1, String var2, float var3) {
        if (var1.getUniform(var2) != null) {
            id_0360(var1.getUniform(var2), var3);
        }
    }

    private void id_0348(
        MatrixStack var1, VoxelShape var2, BlockPos var3, Box var4, Box var5, double var6, double var8, double var10, Cls_349 var12, float var13
    ) {
        Vec3d var14 = mc.gameRenderer.getCamera().getPos();
        Matrix4f var15 = var1.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.lineWidth(var13);
        BufferBuilder var16 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        var2.forEachEdge((varX1, varY1, varZ1, varX2, varY2, varZ2) -> this.id_0336(var3, var4, var5, var6, var8, var10, var16, var15, var14, var12, varX1, varY1, varZ1, varX2, varY2, varZ2));
        BufferRenderer.drawWithGlobalProgram(var16.end());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_0355(
        BufferBuilder var1,
        Matrix4f var2,
        double var3,
        double var5,
        double var7,
        double var9,
        double var11,
        double var13,
        double var15,
        double var17,
        double var19,
        double var21,
        double var23,
        double var25,
        Cls_349 var27
    ) {
        int var28 = (int)var27.id_0349();
        int var29 = (int)id_0361(var27);
        int var30 = (int)var27.id_0352();
        int var31 = (int)var27.id_0326();
        id_0362(var1, var2, (float)var3, (float)var5, (float)var7).color(var28, var29, var30, var31);
        var1.vertex(var2, (float)var9, (float)var11, (float)var13).color(var28, var29, var30, var31);
        var1.vertex(var2, (float)var15, (float)var17, (float)var19).color(var28, var29, var30, var31);
        id_0363(var1, var2, (float)var21, (float)var23, (float)var25).color(var28, var29, var30, var31);
    }

    private void id_0364(ShaderProgram var1, String var2, float var3, float var4) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var1.getUniform(var2) != null) {
            id_0365(id_0366(var1, var2), var3, var4);
        }
    }

    private Cls_349 id_0347(Cls_349 var1, float var2, int var3) {
        return new Cls_349(
            MathHelper.clamp(var1.id_0349() * var2, 0.0F, 255.0F),
            MathHelper.clamp(var1.id_0325() * var2, 0.0F, 255.0F),
            id_0329(var1.id_0352() * var2, 0.0F, 255.0F),
            MathHelper.clamp(var3, 0.0F, 255.0F)
        );
    }

    private void id_0346(MatrixStack var1, Box var2, Cls_349 var3, float var4, float var5, float var6) {
        Vec3d var7 = mc.gameRenderer.getCamera().getPos();
        Box var8 = var2.offset(-var7.x, -var7.y, -var7.z).expand(0.0015);
        Matrix4f var9 = var1.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        ShaderProgram var10 = RenderSystem.setShader(id_0294);
        if (var10 != null) {
            this.id_0359(var10, "Time", (float)(System.nanoTime() / 1.0E9) * this.id_0314.id_0175());
            this.id_0364(var10, "Resolution", mc.getWindow().getFramebufferWidth(), mc.getWindow().getFramebufferHeight());
            this.id_0356(var10, "SmokeColor", var3.id_0349() / 255.0F, var3.id_0325() / 255.0F, var3.id_0352() / 255.0F);
            this.id_0359(var10, "EffectAlpha", MathHelper.clamp(var4, 0.0F, 1.0F));
            this.id_0359(var10, "SmokeScale", Math.max(0.05F, var5));
            this.id_0359(var10, "SmokeIntensity", Math.max(0.0F, var6));
        }

        Cls_349 var11 = var3.id_0249(Math.round(var4 * 255.0F));
        BufferBuilder var12 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        this.id_0355(
            var12,
            var9,
            var8.minX,
            var8.minY,
            var8.minZ,
            var8.maxX,
            var8.minY,
            var8.minZ,
            var8.maxX,
            var8.maxY,
            var8.minZ,
            var8.minX,
            var8.maxY,
            var8.minZ,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.minX,
            var8.minY,
            var8.maxZ,
            var8.maxX,
            var8.minY,
            var8.maxZ,
            var8.maxX,
            var8.maxY,
            var8.maxZ,
            var8.minX,
            var8.maxY,
            var8.maxZ,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.minX,
            var8.minY,
            var8.minZ,
            var8.minX,
            var8.minY,
            var8.maxZ,
            var8.minX,
            var8.maxY,
            var8.maxZ,
            var8.minX,
            var8.maxY,
            var8.minZ,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.maxX,
            var8.minY,
            var8.minZ,
            var8.maxX,
            var8.minY,
            var8.maxZ,
            var8.maxX,
            var8.maxY,
            var8.maxZ,
            var8.maxX,
            var8.maxY,
            var8.minZ,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.minX,
            var8.minY,
            var8.minZ,
            var8.maxX,
            var8.minY,
            var8.minZ,
            var8.maxX,
            var8.minY,
            var8.maxZ,
            var8.minX,
            var8.minY,
            var8.maxZ,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.minX,
            var8.maxY,
            var8.minZ,
            var8.maxX,
            var8.maxY,
            var8.minZ,
            var8.maxX,
            var8.maxY,
            var8.maxZ,
            var8.minX,
            var8.maxY,
            var8.maxZ,
            var11
        );
        BufferRenderer.drawWithGlobalProgram(var12.end());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static float id_0361(Cls_349 var0) {
        return var0.id_0325();
    }

    private static VertexConsumer id_0362(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.vertex(var1, var2, var3, var4);
    }

    private static VertexConsumer id_0363(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.vertex(var1, var2, var3, var4);
    }

    private static void id_0360(GlUniform var0, float var1) {
        var0.set(var1);
    }

    private static GlUniform id_0366(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    private static void id_0365(GlUniform var0, float var1, float var2) {
        var0.set(var1, var2);
    }

    private static String id_0367(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 55915143) + id_0319 ^ Integer.reverse(var2 + var5 * 1182894999), 6) - id_0320);
        }

        return new String(var4);
    }

    private static Vec3d id_0341(Box var0) {
        return var0.getCenter();
    }

    private static Vec3d id_0342(Box var0) {
        return var0.getCenter();
    }

    private static double id_0339(double var0, double var2, double var4) {
        return MathHelper.lerp(var0, var2, var4);
    }

    private static double id_0340(double var0, double var2, double var4) {
        return MathHelper.lerp(var0, var2, var4);
    }

    private static float id_0324(Cls_349 var0) {
        return var0.id_0349();
    }

    private static float Cls_393(Cls_349 var0) {
        return var0.id_0352();
    }

    private static VertexConsumer id_0327(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.vertex(var1, var2, var3, var4);
    }

    private static GlUniform id_0358(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    private static float id_0351(float var0, float var1, float var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private static boolean id_0354() {
        return Cls_834.id_0025();
    }

    private static float id_0350(float var0, float var1, float var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private static void id_0357(GlUniform var0, float var1, float var2, float var3) {
        var0.set(var1, var2, var3);
    }
}
