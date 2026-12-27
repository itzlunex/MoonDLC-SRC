package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.VertexFormat.DrawMode;

public class Cls_293 implements Cls_595, Cls_144 {
    public static Supplier id_5504;
    public static Supplier id_5505;
    private long id_5506 = 0L;
    private static Cls_826 id_5507;
    private static Cls_826 id_5508;
    private float id_4395 = 1.0F;
    private float id_5509 = 0.5F;

    public void id_5511() {
        id_5507 = new Cls_826(Identifier.of("moondlc", "kawase_down/data"));
        id_5508 = new Cls_826(Identifier.of("moondlc", "kawase_up/data"));
    }

    public void id_5512(float var1) {
        this.id_4395 = var1;
    }

    private static Cls_788 Cls_190() {
        return new Cls_788(false).setLinear();
    }

    public void id_2619(float var1) {
        this.id_5509 = var1;
    }

    private void id_5513(float var1, float var2, float var3, float var4) {
        byte var5 = -1;
        BufferBuilder var6 = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        var6.vertex(var1, var2, 0.0F).texture(0.0F, 1.0F).color(var5);
        var6.vertex(var1, var2 + var4, 0.0F).texture(0.0F, 0.0F).color(var5);
        var6.vertex(var1 + var3, var2 + var4, 0.0F).texture(1.0F, 0.0F).color(var5);
        var6.vertex(var1 + var3, var2, 0.0F).texture(1.0F, 1.0F).color(var5);
        BufferRenderer.drawWithGlobalProgram(var6.end());
    }

    public static int id_5514() {
        return ((Cls_788)id_5505.get()).getColorAttachment();
    }

    private static Cls_788 id_5510() {
        return new Cls_788(false).setLinear();
    }

    private static String[] h7ib7xjrci(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_5515() {
        if (id_5507 == null || id_5508 == null || id_5504 == null || id_5505 == null || id_5507.id_2891("Offset") == null) {
            return;
        }
        if (id_5507 != null && id_5508 != null) {
            long var1 = System.currentTimeMillis();
            if (var1 - this.id_5506 > 25L) {
                this.id_5506 = var1;
                this.id_4395 = 1.0F;
                Cls_788 var3 = (Cls_788)id_5504.get();
                Cls_788 var4 = (Cls_788)id_5505.get();
                var3.setDownscale(this.id_5509).setLinear();
                var4.setDownscale(this.id_5509).setLinear();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                id_5507.id_2890();
                id_5507.id_5516(this.id_4395, mc.getFramebuffer().textureWidth, mc.getFramebuffer().textureHeight);
                var3.setup();
                mc.getFramebuffer().beginRead();
                RenderSystem.setShaderTexture(0, mc.getFramebuffer().getColorAttachment());
                this.id_5513(0.0F, 0.0F, id_2837.getScaledWidth(), id_2837.getScaledHeight());
                var3.stop();
                Cls_788[] var5 = new Cls_788[]{var3, var4};

                for (int var7 = 1; var7 < 3; var7++) {
                    int var8 = var7 % 2;
                    var5[var8].setup();
                    var5[(var8 + 1) % 2].beginRead();
                    RenderSystem.setShaderTexture(0, var5[(var8 + 1) % 2].getColorAttachment());
                    id_5507.id_5516(this.id_4395, var5[(var8 + 1) % 2].textureWidth, var5[(var8 + 1) % 2].textureHeight);
                    this.id_5513(0.0F, 0.0F, id_2837.getScaledWidth(), id_2837.getScaledHeight());
                    var5[(var8 + 1) % 2].endRead();
                    var5[var8].stop();
                }

                id_5508.id_2890();

                for (int var9 = 0; var9 < 3; var9++) {
                    int var10 = var9 % 2;
                    var5[(var10 + 1) % 2].setup();
                    var5[var10].beginRead();
                    RenderSystem.setShaderTexture(0, var5[var10].getColorAttachment());
                    id_5508.id_5516(this.id_4395, var5[var10].textureWidth, var5[var10].textureHeight);
                    this.id_5513(0.0F, 0.0F, id_2837.getScaledWidth(), id_2837.getScaledHeight());
                    var5[var10].endRead();
                    var5[var10].stop();
                }

                mc.getFramebuffer().endRead();
                mc.getFramebuffer().beginWrite(true);
                RenderSystem.setShaderTexture(0, 0);
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
            }
        }
    }
}
