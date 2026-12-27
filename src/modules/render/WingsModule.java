package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Wings", category = ModuleCategory.Cls_213, desc = "Translucent wings behind your back")
public class WingsModule extends ModuleBase {
    private static WingsModule id_3727;
    private static Cls_607[] id_3730 = new Cls_607[] {
        new Cls_607(0.08F, 0.10F, 0.88F),
        new Cls_607(0.28F, 0.34F, 0.78F),
        new Cls_607(0.56F, 0.82F, 0.62F),
        new Cls_607(0.86F, 0.30F, 0.52F),
        new Cls_607(1.14F, 0.46F, 0.40F),
        new Cls_607(1.24F, 0.04F, 0.30F),
        new Cls_607(1.02F, -0.18F, 0.28F),
        new Cls_607(1.18F, -0.64F, 0.22F),
        new Cls_607(0.86F, -0.46F, 0.20F),
        new Cls_607(0.80F, -0.98F, 0.14F),
        new Cls_607(0.54F, -0.74F, 0.16F),
        new Cls_607(0.30F, -1.16F, 0.12F),
        new Cls_607(0.10F, -0.54F, 0.18F),
    };
    public final Cls_019 id_3731 = new Cls_019(this, "Show To");
    public final Cls_658 id_3732 = new Cls_658(this.id_3731, "Self").id_0577();
    public final Cls_658 id_3733 = new Cls_658(this.id_3731, "Friends").id_0577();
    public final Cls_658 id_1486 = new Cls_658(this.id_3731, "Others");
    private final Cls_366 id_3734 = new Cls_366(this, "Size")
        .id_0154(0.75F)
        .id_0155(1.35F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_214 id_3735 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_3736 = new Cls_208(this, "Color 1", this::id_3737)
        .id_0303(
            new Cls_349(
                255.0F,
                50.0F,
                150.0F,
                255.0F
            )
        );
    private final Cls_208 id_3738 = new Cls_208(this, "Color 2", this::id_3739)
        .id_0303(
            new Cls_349(
                50.0F,
                150.0F,
                255.0F,
                255.0F
            )
        );
    private float id_3740;
    private boolean Cls_215;
    private final Cls_255<Cls_657> id_1979 = this::Cls_157;
    private static final int id_3741 = -2119119841;
    private static final int id_3742 = 293139449;

    public WingsModule() {
        id_3727 = this;
    }

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            id_3745();
        }

        this.Cls_215 = false;
        super.nc();
    }

    private static int ElytraMotionModule(int var0) {
        return var0 >> 8 & 255;
    }

    private float id_3072(PlayerEntity var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;

        block1: {
            var3 = MathHelper.lerpAngleDegrees(var2, var1.prevBodyYaw, var1.bodyYaw);
            if (var1 == mc.player) {
                if (this.Cls_215) {
                    if (!(var1.age < 2)) {
                        this.id_3740 = id_3746(this.id_3740, var3, 14.0F);
                        var4 = this.id_3740;
                        break block1;
                    }
                }

                this.id_3740 = var3;
                this.Cls_215 = true;
                var4 = this.id_3740;
            } else {
                var4 = var3;
            }
        }

        return var4;
    }

    private static int M3DCubeModule(int var0, int var1, int var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private int id_3749(int var1) {
        return id_3750(
            id_0549(
                Cls_349.id_1261(var1),
                new Cls_349(
                    255.0F,
                    255.0F,
                    255.0F,
                    255.0F
                ),
                0.55F
            )
        );
    }

    private static Cls_349 KillEffectsModule(Cls_349 var0, Cls_349 var1, float var2) {
        return var0.id_0248(var1, var2);
    }

    private static int id_3752(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private boolean id_3753(PlayerEntity var1) {
        return var1.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
    }

    private static int id_1430(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_2118(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1163658776) + var2 ^ var5 * -1210864513) ^ id_3741) + id_3742);
        }

        return new String(var4);
    }

    private void id_2112(MatrixStack var1, float var2, float var3, int var4, int var5) {
        Matrix4f var6 = var1.peek().getPositionMatrix();
        BufferBuilder var7 = Tessellator.getInstance().begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);

        for (int var8 = 0; var8 < id_3730.length; var8++) {
            Cls_607 var9 = id_3730[var8];
            Cls_607 var10 = id_3730[(var8 + 1) % id_3730.length];
            this.HatModule(var7, var6, 0.0F, 0.0F, 0.0F, var4);
            this.HatModule(var7, var6, var2 * var9.id_3754 * var3, var9.id_3755 * var3, 0.0F, this.id_3756(var5, var9.Cls_035));
            this.HatModule(var7, var6, var2 * var10.id_3754 * var3, var10.id_3755 * var3, 0.0F, this.id_3756(var5, var10.Cls_035));
        }

        BuiltBuffer var11 = var7.endNullable();
        if (var11 != null) {
            BufferRenderer.drawWithGlobalProgram(var11);
        }
    }

    private boolean id_3739() {
        return this.id_3735.id_0179();
    }

    private void id_3757(MatrixStack var1, PlayerEntity var2, float var3, Vec3d var4) {
        double var5 = MathHelper.lerp(var3, var2.prevX, var2.getX()) - var4.x;
        double var7 = MathHelper.lerp(var3, var2.prevY, var2.getY()) - var4.y;
        double var9 = MathHelper.lerp(var3, var2.prevZ, var2.getZ()) - var4.z;
        float var11 = this.id_3072(var2, var3);
        float var12 = MathHelper.clamp(var2.limbAnimator.getSpeed(var3), 0.0F, 1.0F);
        Cls_738 var13 = this.id_3758(var2, var3);
        if (var13 != null) {
            float var14 = (float)Math.sin((var2.age + var3) * var13.id_3759) * var13.id_3760;
            float var15 = (8.0F + var14 + var12 * var13.id_0262) * var13.id_3761;
            float var16 = this.id_3734.id_1840() * var13.id_3762;
            int var17 = this.id_3763();
            int var18 = this.id_3764(var17);
            int var19 = this.id_3749(var17);
            int var20 = var17;
            var1.push();
            var1.translate(var5, var7, var9);
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - var11));
            if (var13.id_1580 != 0.0F || var13.id_3765 != 0.0F) {
                var1.translate(0.0F, var13.id_1580, var13.id_3765);
            }

            if (var13.id_3766 != 0.0F) {
                var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var13.id_3766));
            }

            if (var13.id_3767 != 0.0F) {
                var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var13.id_3767));
            }

            var1.translate(0.0F, var13.id_3768, var13.id_1975);
            var1.scale(var16, var16, var16);
            this.id_3769(var1, -1.0F, var15, var17, var18, var19, var20, var13);
            this.id_3769(var1, 1.0F, var15, var17, var18, var19, var20, var13);
            var1.pop();
        }
    }

    private static boolean id_1669(PlayerEntity var0) {
        return var0.isGliding();
    }

    private void HatModule(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, int var6) {
        id_3771(var1, var2, var3, var4, var5)
            .color(
                NoServerPackModule(var6) / 255.0F,
                ElytraMotionModule(var6) / 255.0F,
                id_3667(var6) / 255.0F,
                id_3772(var6) / 255.0F
            );
    }

    private static int id_3750(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static String[] id_1025(String var0) {
        return var0.split("\u0006\u001a", -1);
    }

    private static Cls_349 id_0549(Cls_349 var0, Cls_349 var1, float var2) {
        return var0.id_0248(var1, var2);
    }

    private static String[] rhh995xt3hdsv(String var0) {
        return var0.split("\u0007\u001e", -1);
    }

    private static float id_3774(int var0) {
        return Float.intBitsToFloat(var0);
    }

    private void Cls_157(Cls_657 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null && mc.world != null && mc.gameRenderer != null) {
            MatrixStack var2 = var1.id_0335();
            float var3 = var1.id_0333();
            Vec3d var4 = mc.gameRenderer.getCamera().getPos();
            var2.push();
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            if (this.id_3731.id_0524("Self") && !mc.options.getPerspective().isFirstPerson() && mc.player.isAlive() && !this.id_3753(mc.player)) {
                try {
                    this.id_3757(var2, mc.player, var3, var4);
                } catch (Exception var13) {
                }
            }

            for (Entity var6 : mc.world.getEntities()) {
                if (var6 instanceof PlayerEntity && var6 != mc.player) {
                    PlayerEntity var7 = (PlayerEntity)var6;
                    if (var7.isAlive() && !this.id_3753(var7)) {
                        boolean var8 = Moondlc.getInstance().getFriendManager().id_0177(var7.getName().getString());
                        if ((!var8 || this.id_3731.id_0524("Friends")) && (var8 || this.id_3731.id_0524("Others"))) {
                            try {
                                this.id_3757(var2, var7, var3, var4);
                            } catch (Exception var12) {
                            }
                        }
                    }
                }
            }

            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA, SrcFactor.ONE, DstFactor.ZERO);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var2.pop();
        }
    }

    private int id_3775(int var1) {
        float var2 = 0.0F;
        int var3 = 0;

        if (!this.id_3735.id_0179()) {
            var2 = (float)(
                (
                        Math.sin(
                                var1 * 0.02
                                    + System.currentTimeMillis() * 0.002
                            )
                            + 1.0
                    )
                    / 2.0
            );
            var3 = KillEffectsModule(this.id_3736.id_0337(), id_3776(this.id_3738), var2).Cls_623();
        } else {
            var3 = id_3777(Cls_217.id_1860(var1));
        }

        return var3;
    }

    private Cls_738 id_3758(PlayerEntity var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        Cls_738 var7 = null;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var3 = id_3778(var2, var1.prevPitch, var1.getPitch());
        if (!id_1669(var1)) {
            if (id_3786(var1)) {
                var7 = null;
            } else if (var1.isSneaking()) {
                var7 = new Cls_738(
                    0.0F,
                    0.0F,
                    0.96F,
                    0.1F,
                    18.0F,
                    0.0F,
                    1.0F,
                    1.0F,
                    0.18F,
                    4.5F,
                    0.06F,
                    0.02F,
                    -11.0F,
                    -4.0F,
                    0.12F
                );
            } else {
                var7 = new Cls_738(
                    0.0F,
                    0.0F,
                    Float.intBitsToFloat(id_3752(1945831997, 4)),
                    0.1F,
                    0.0F,
                    0.0F,
                    1.0F,
                    1.0F,
                    0.18F,
                    id_3779(id_1430(-1404881392) ^ 1224524341),
                    0.06F,
                    0.02F,
                    -11.0F,
                    -4.0F,
                    0.12F
                );
            }
        } else {
            var4 = var1.getGlidingTicks() + var2;
            var5 = id_3783(var4 * var4 / 100.0F, 0.0F, 1.0F);
            var6 = var5 * (-90.0F - var3);
            var7 = new Cls_738(
                0.34F,
                0.46F,
                0.0F,
                0.0F,
                var6,
                0.0F,
                Float.intBitsToFloat(id_3784(1547649679, 8)),
                0.92F,
                0.1F,
                0.58F,
                0.05F,
                0.06F,
                id_3774(SkyShaderModule(24656, 17)),
                -2.0F,
                0.13F
            );
        }

        return var7;
    }

    private boolean id_3737() {
        return this.id_3735.id_0179();
    }

    private void id_3788(MatrixStack var1, float var2, float var3, int var4) {
        Matrix4f var5 = var1.peek().getPositionMatrix();
        RenderSystem.lineWidth(1.35F);
        GL11.glEnable(2848);
        BufferBuilder var6 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

        for (Cls_607 var10 : id_3730) {
            this.HatModule(var6, var5, var2 * var10.id_3754 * var3, var10.id_3755 * var3, 0.0F, var4);
        }

        this.HatModule(var6, var5, var2 * id_3730[0].id_3754 * var3, id_3730[0].id_3755 * var3, 0.0F, var4);
        BuiltBuffer var11 = var6.endNullable();
        if (var11 != null) {
            BufferRenderer.drawWithGlobalProgram(var11);
        }

        GL11.glDisable(2848);
    }

    private static int id_1738(int var0) {
        return var0 >> 16 & 255;
    }

    private void id_3789(MatrixStack var1, float var2, float var3, int var4) {
        Matrix4f var5 = var1.peek().getPositionMatrix();
        int[] var6 = new int[]{2, 4, 7, 9, 11};
        RenderSystem.lineWidth(0.9F);
        BufferBuilder var7 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        for (int var11 : var6) {
            Cls_607 var12 = id_3730[var11];
            this.HatModule(var7, var5, 0.0F, 0.0F, 0.0F, id_3790(var4, Math.max(8, (int)(id_3772(var4) * 0.75F))));
            this.HatModule(var7, var5, var2 * var12.id_3754 * var3, var12.id_3755 * var3, 0.0F, this.id_3756(var4, var12.Cls_035));
        }

        BuiltBuffer var13 = var7.endNullable();
        if (var13 != null) {
            BufferRenderer.drawWithGlobalProgram(var13);
        }
    }

    private static int id_3772(int var0) {
        return var0 >> (24) & (255);
    }

    private int id_3763() {
        return this.id_3775(0);
    }

    private static int id_3791(int var0, int var1, int var2, int var3) {
        return var3 << 24
            | var0 << (16)
            | var1 << 8
            | var2;
    }

    private static int id_3790(int var0, int var1) {
        return M3DCubeModule(var1, 0, 255) << 24 | var0 & (16777215);
    }

    private int id_3756(int var1, float var2) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_3790(var1, Math.max(0, Math.min(255, (int)(id_3772(var1) * var2))));
        }
    }

    private static int id_3667(int var0) {
        return var0 & 255;
    }

    private int id_3764(int var1) {
        int var2 = 0;

        if (Cls_834.id_0025()) {
            throw null;
        }

        var2 = id_3792(
                Cls_349.id_1261(var1),
                new Cls_349(
                    255.0F,
                    255.0F,
                    255.0F,
                    255.0F
                ),
                0.28F
            )
            .Cls_623();
        return var2;
    }

    private void id_3769(MatrixStack var1, float var2, float var3, int var4, int var5, int var6, int var7, Cls_738 var8) {
        var1.push();
        var1.translate(var2 * var8.id_0039, var8.id_3793, var8.id_3794);
        var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var2 * var3));
        var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var2 * var8.id_3795));
        var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var8.id_3796));
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        this.id_2112(var1, var2, 1.22F, id_3790(var5, 48), id_3790(var5, 0));
        this.id_2112(var1, var2, 0.84F, id_3790(var6, 57), id_3790(var6, 0));
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
        this.id_2112(var1, var2, 1.0F, id_3790(var4, 220), id_3790(var4, 10));
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        this.id_3788(var1, var2, 1.0F, id_3790(var7, 136));
        this.id_3789(var1, var2, 0.96F, id_3790(var5, 44));
        var1.pop();
    }

    private static float id_3797(float var0, float var1, float var2) {
        float var3 = MathHelper.wrapDegrees(var1 - var0);
        var3 = id_3798(var3, -var2, var2);
        return var0 + var3;
    }

    private static Cls_349 id_3776(Cls_208 var0) {
        return var0.id_0337();
    }

    private static int SkyShaderModule(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_3777(Color var0) {
        return var0.getRGB();
    }

    private static int NoServerPackModule(int var0) {
        return id_1738(var0);
    }

    private static VertexConsumer id_3771(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.vertex(var1, var2, var3, var4);
    }

    private static float id_3778(float var0, float var1, float var2) {
        return MathHelper.lerp(var0, var1, var2);
    }

    private static float id_3746(float var0, float var1, float var2) {
        return id_3797(var0, var1, var2);
    }

    private static float id_3783(float var0, float var1, float var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private static void id_3745() {
        Cls_834.id_0022();
    }

    private static boolean id_3786(PlayerEntity var0) {
        return var0.isTouchingWater();
    }

    private static int id_3784(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static float id_3779(int var0) {
        return Float.intBitsToFloat(var0);
    }

    private static float id_3798(float var0, float var1, float var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    public static WingsModule id_3799() {
        return id_3727;
    }

    private static Cls_349 id_3792(Cls_349 var0, Cls_349 var1, float var2) {
        return var0.id_0248(var1, var2);
    }
}
