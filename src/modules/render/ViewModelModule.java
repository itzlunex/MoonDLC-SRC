package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKey;
import com.mojang.blaze3d.systems.ProjectionType;
import net.minecraft.util.Arm;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "View Model", category = ModuleCategory.Cls_213, desc = "Click and drag first-person 3D items directly in chat to adjust their position and size")
public final class ViewModelModule extends ModuleBase {
    public static Cls_733 id_3361 = new Cls_733(us.movy.moondlc.Moondlc.id("hand_drag_outline"), VertexFormats.POSITION_COLOR);
    private static ShaderProgramKey id_10740 = id_3361.id_10025;
    public final Cls_366 id_9904 = this.id_0599("Right X", 0.0F);
    public final Cls_366 id_10882 = this.id_0599("Right Y", 0.0F);
    public final Cls_366 id_8529 = this.id_0599("Right Z", 0.0F);
    public final Cls_366 Cls_497 = this.id_0599("Left X", 0.0F);
    public final Cls_366 id_7771 = this.id_0599("Left Y", 0.0F);
    public final Cls_366 Cls_473 = this.id_0599("Left Z", 0.0F);
    public final Cls_366 id_10108 = this.id_10883("Right Scale");
    public final Cls_366 id_2474 = this.id_10883("Left Scale");
    private static ViewModelModule id_10884;
    private Cls_785 id_10885;
    private float id_7373;
    private float id_9478;
    private SimpleFramebuffer Cls_323;
    private SimpleFramebuffer id_9908;
    private final Cls_255<Cls_551> id_10717 = this::id_10886;
    private final Cls_255<Cls_435> id_10887 = this::id_10888;
    private final Cls_255<Cls_538> id_7876 = this::id_10889;
    private final Cls_255<Cls_024> id_10890 = this::id_10891;
    private final Cls_255<Cls_376> id_10892 = this::id_10893;
    private static final int id_10894 = -656237596;
    private static final int id_10895 = -191514469;

    public ViewModelModule() {
        id_10884 = this;
    }

    @Override
    public void nc() {
        this.id_10897();
        this.id_7212();
    }

    private boolean Cls_655() {
        return id_10898(this) && mc.player != null && mc.currentScreen instanceof ChatScreen;
    }

    private static GlUniform id_0496(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    public boolean Cls_445() {
        if (!Cls_834.id_0021()) {
            id_2991();
        }

        return this.id_0007() && this.Cls_655() && this.id_10885 != null;
    }

    private void id_10899(ShaderProgram var1, String var2, float var3, float var4, float var5, float var6) {
        if (var1.getUniform(var2) != null) {
            var1.getUniform(var2).set(var3, var4, var5, var6);
        }
    }

    private static int id_4870(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_2973() {
        return Cls_834.id_0021();
    }

    private void id_10889(Cls_538 var1) {
        if (!Cls_834.id_0025()) {
            if (var1.id_8712() == 0) {
                this.id_10897();
            }

            return;
        }

        throw null;
    }

    public void id_10901(MatrixStack var1, Arm var2) {
        if (this.id_0007()) {
            float var3 = (var2 == Arm.RIGHT ? this.id_10108 : this.id_2474).id_1840();
            float var4 = var2 == Arm.RIGHT ? 1.0F : -1.0F;
            float var5 = var4 * 0.56F;
            float var6 = -0.52F;
            float var7 = -0.72F;
            if (var2 == Arm.RIGHT) {
                var1.translate(this.id_9904.id_1840(), this.id_10882.id_1840(), this.id_8529.id_1840());
            } else {
                var1.translate(-this.Cls_497.id_1840(), this.id_7771.id_1840(), this.Cls_473.id_1840());
            }

            var1.translate(var5, var6, var7);
            var1.scale(var3, var3, var3);
            var1.translate(-var5, -var6, -var7);
        }
    }

    private void id_10902(Framebuffer var1, int var2, int var3) {
        var1.beginWrite(true);
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        RenderSystem.disableDepthTest();
        RenderSystem.setShaderTexture(0, this.Cls_323.getColorAttachment());
        RenderSystem.setShaderTexture(1, this.Cls_323.getDepthAttachment());
        ShaderProgram var4 = RenderSystem.setShader(id_10740);
        if (var4 != null) {
            this.id_10903(var4, "Resolution", var2, var3);
            this.id_10899(var4, "GlowColor", 1.0F, 1.0F, 1.0F, 0.95F);
            this.Cls_299(var4, "DraggedArm", this.id_10885 == Cls_785.id_3929 ? 0.0F : 1.0F);
            this.id_3831(var2, var3);
        }

        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShaderTexture(1, 0);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    private void id_10886(Cls_551 var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        block1: {
            if (Cls_834.id_0021()) {
                if (this.Cls_655()) {
                    break block1;
                }
            } else {
                Cls_834.id_0022();
                if (this.Cls_655()) {
                    break block1;
                }
            }

            this.id_10897();
            return;
        }

        var2 = this.id_10824();
        var3 = this.id_10905();
        if (this.id_10885 != null) {
            this.id_10904(var2, var3);
        }
    }

    private void id_10891(Cls_024 var1) {
        if (!(mc.currentScreen instanceof ChatScreen)) {
            this.id_10897();
        }
    }

    public void id_10906() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.Cls_445()) {
            Framebuffer var1 = mc.getFramebuffer();
            if (var1 != null) {
                this.id_10907(var1.textureWidth, var1.textureHeight);
                id_9185(this.id_9908, true);
                var1.draw(this.id_9908.textureWidth, this.id_9908.textureHeight);
                var1.beginWrite(true);
            }
        }
    }

    public static ViewModelModule id_3174() {
        return id_10884;
    }

    private void id_10888(Cls_435 var1) {
        if (this.Cls_655()) {
            Cls_785 var2 = var1.id_1817() >= mc.getWindow().getScaledWidth() * 0.5F ? Cls_785.id_3929 : Cls_785.id_10908;
            if (var1.id_1928() == 2) {
                this.id_10909(var2);
                this.id_10897();
            } else {
                if (var1.id_1928() == 0) {
                    this.id_10885 = var2;
                    this.id_7373 = var1.id_1817();
                    this.id_9478 = var1.id_7435();
                }
            }
        }
    }

    public void id_10910() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (id_10911(this)) {
            Framebuffer var1 = mc.getFramebuffer();
            if (var1 != null) {
                int var2 = var1.textureWidth;
                int var3 = var1.textureHeight;
                id_8113(this, var2, var3);
                this.Cls_323.beginWrite(true);
                id_2524(var1, var2, var3);
                id_10912(this.Cls_323, var1);
                var1.beginWrite(true);
                this.id_10902(var1, var2, var3);
            }
        }
    }

    private void id_10893(Cls_376 var1) {
        if (this.Cls_655() && mc.currentScreen instanceof ChatScreen) {
            float var2 = this.id_10824();
            Cls_785 var3 = this.id_10885 != null
                ? this.id_10885
                : (var2 >= mc.getWindow().getScaledWidth() * 0.5F ? Cls_785.id_3929 : Cls_785.id_10908);
            float var4 = Math.signum((float)var1.id_6432());
            if (var4 != 0.0F) {
                Cls_366 var5 = this.id_8887(var3);
                float var6 = var5.id_1840();
                float var7 = var6 + var4 * 0.05F;
                var5.id_2628(var7);
                var1.id_4322();
            }
        }
    }

    private void id_10909(Cls_785 var1) {
        if (var1 == Cls_785.id_3929) {
            this.id_9904.id_2628(0.0F);
            this.id_10882.id_2628(0.0F);
            this.id_8529.id_2628(0.0F);
            id_10913(this.id_10108, 1.0F);
        } else {
            this.Cls_497.id_2628(0.0F);
            this.id_7771.id_2628(0.0F);
            this.Cls_473.id_2628(0.0F);
            id_10914(this.id_2474, 1.0F);
        }
    }

    private void id_10904(float var1, float var2) {
        float var3 = var1 - this.id_7373;
        float var4 = var2 - this.id_9478;
        this.id_7373 = var1;
        this.id_9478 = var2;
        if (var3 != 0.0F || var4 != 0.0F) {
            if (this.id_10885 == Cls_785.id_3929) {
                this.id_9904.id_2628(this.id_9904.id_1840() + var3 / 650.0F);
                this.id_10882.id_2628(this.id_10882.id_1840() - var4 / 650.0F);
            } else {
                this.Cls_497.id_2628(this.Cls_497.id_1840() - var3 / 650.0F);
                this.id_7771.id_2628(this.id_7771.id_1840() - var4 / 650.0F);
            }
        }
    }

    private void id_10897() {
        if (!id_2973()) {
            id_10915();
        }

        this.id_10885 = null;
        this.id_7373 = 0.0F;
        this.id_9478 = 0.0F;
    }

    private Cls_366 id_8887(Cls_785 var1) {
        return var1 == Cls_785.id_3929 ? this.id_10108 : this.id_2474;
    }

    private float id_10905() {
        return (float)(mc.mouse.getY() * mc.getWindow().getScaledHeight() / Math.max(1, mc.getWindow().getHeight()));
    }

    private void Cls_299(ShaderProgram var1, String var2, float var3) {
        if (var1.getUniform(var2) != null) {
            id_1751(id_0496(var1, var2), var3);
        }
    }

    private float id_10824() {
        return (float)(mc.mouse.getX() * mc.getWindow().getScaledWidth() / Math.max(1, mc.getWindow().getWidth()));
    }

    private void id_3831(int var1, int var2) {
        Matrix4fStack var3 = RenderSystem.getModelViewStack();
        var3.pushMatrix();
        var3.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, var1, var2, 0.0F, -1000.0F, 1000.0F), ProjectionType.ORTHOGRAPHIC);
        Matrix4f var4 = new Matrix4f();
        BufferBuilder var5 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var5.vertex(var4, 0.0F, 0.0F, 0.0F).color(-1);
        var5.vertex(var4, 0.0F, var2, 0.0F).color(-1);
        var5.vertex(var4, var1, var2, 0.0F).color(-1);
        var5.vertex(var4, var1, 0.0F, 0.0F).color(-1);
        BufferRenderer.drawWithGlobalProgram(var5.end());
        var3.popMatrix();
    }

    private void id_10059(SimpleFramebuffer var1) {
        id_10916(var1.getColorAttachment());
        GlStateManager._texParameter(3553, 10241, id_10917(155664, 28));
        id_2027(3553, 10240, 9729);
        if (var1.getDepthAttachment() != -1) {
            id_10026(var1.getDepthAttachment());
            GlStateManager._texParameter(3553, id_4870(268436096, 4), 9729);
            GlStateManager._texParameter(3553, 10240, 9729);
        }

        GlStateManager._bindTexture(0);
    }

    private SimpleFramebuffer id_5791(SimpleFramebuffer var1, int var2, int var3, boolean var4) {
        if (var1 == null) {
            var1 = new SimpleFramebuffer(var2, var3, var4);
        } else if (var1.textureWidth != var2 || var1.textureHeight != var3) {
            var1.resize(var2, var3);
        }

        id_10918(this, var1);
        return var1;
    }

    private void id_10907(int var1, int var2) {
        if (id_4551()) {
            throw null;
        }

        this.Cls_323 = id_5816(this, this.Cls_323, var1, var2, true);
        this.id_9908 = this.id_5791(this.id_9908, var1, var2, false);
    }

    private void id_10903(ShaderProgram var1, String var2, float var3, float var4) {
        if (!Cls_834.id_0021()) {
            id_4101();
            throw null;
        }

        if (var1.getUniform(var2) != null) {
            var1.getUniform(var2).set(var3, var4);
        }
    }

    private void id_7212() {
        if (!id_10919()) {
            Cls_834.id_0022();
            throw null;
        }

        id_10920(this, this.Cls_323);
        this.id_10921(this.id_9908);
        this.Cls_323 = null;
        this.id_9908 = null;
    }

    private void id_10921(SimpleFramebuffer var1) {
        if (var1 != null) {
            var1.delete();
        }
    }

    private static boolean id_2076() {
        return true;
    }

    private Cls_366 id_0599(String var1, float var2) {
        Cls_366 var3 = null;

        if (!Cls_834.id_0021()) {
            id_10922();
        }

        var3 = Cls_458(
                id_10923(new Cls_366(this, var1, ViewModelModule::id_2076), -3.5F),
                3.5F
            )
            .id_0156(0.01F)
            .id_0157(var2);
        return var3;
    }

    private static boolean id_9961() {
        return true;
    }

    private Cls_366 id_10883(String var1) {
        Cls_366 var2 = null;

        if (!id_10925()) {
            id_10924();
        }

        var2 = new Cls_366(this, var1, ViewModelModule::id_9961)
            .id_0154(0.1F)
            .id_0155(3.5F)
            .id_0156(0.05F)
            .id_0157(1.0F);
        return var2;
    }

    private static String id_5843(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 466765732) + id_10894 ^ Integer.reverse(var2 + var5 * 1527307497), 18) - id_10895);
        }

        return new String(var4);
    }

    private static void id_9185(SimpleFramebuffer var0, boolean var1) {
        var0.beginWrite((boolean)var1);
    }

    private static void id_10912(SimpleFramebuffer var0, Framebuffer var1) {
        var0.copyDepthFrom(var1);
    }

    private static boolean id_4551() {
        return Cls_834.id_0025();
    }

    private static boolean id_10925() {
        return Cls_834.id_0021();
    }

    private static SimpleFramebuffer id_5816(ViewModelModule var0, SimpleFramebuffer var1, int var2, int var3, boolean var4) {
        return var0.id_5791(var1, var2, var3, var4);
    }

    private static void id_2524(Framebuffer var0, int var1, int var2) {
        var0.draw(var1, var2);
    }

    private static void id_10918(ViewModelModule var0, SimpleFramebuffer var1) {
        var0.id_10059(var1);
    }

    private static void id_2027(int var0, int var1, int var2) {
        GlStateManager._texParameter(var0, var1, var2);
    }

    private static boolean id_10898(ViewModelModule var0) {
        return var0.id_0007();
    }

    private static void id_10914(Cls_366 var0, float var1) {
        var0.id_2628(var1);
    }

    private static void id_10915() {
        Cls_834.id_0022();
    }

    private static void id_10916(int var0) {
        GlStateManager._bindTexture(var0);
    }

    private static void id_10924() {
        Cls_834.id_0022();
    }

    private static String[] z52kahhge(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_1751(GlUniform var0, float var1) {
        var0.set(var1);
    }

    private static void id_10026(int var0) {
        GlStateManager._bindTexture(var0);
    }

    private static void id_2991() {
        Cls_834.id_0022();
    }

    private static String[] id_10900(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_10911(ViewModelModule var0) {
        return var0.Cls_445();
    }

    private static void id_4101() {
        Cls_834.id_0022();
    }

    private static void id_10913(Cls_366 var0, float var1) {
        var0.id_2628(var1);
    }

    private static void id_10920(ViewModelModule var0, SimpleFramebuffer var1) {
        var0.id_10921(var1);
    }

    private static boolean id_10919() {
        return Cls_834.id_0021();
    }

    private static Cls_366 Cls_458(Cls_366 var0, float var1) {
        return var0.id_0155(var1);
    }

    private static void id_8113(ViewModelModule var0, int var1, int var2) {
        var0.id_10907(var1, var2);
    }

    private static int id_10917(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static Cls_366 id_10923(Cls_366 var0, float var1) {
        return var0.id_0154(var1);
    }

    private static void id_10922() {
        Cls_834.id_0022();
    }
}
