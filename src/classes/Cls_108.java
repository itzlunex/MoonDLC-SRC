package us.m0vy.moondlc.m0vyguard;

import java.util.Objects;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.mixin.accessors.DrawContextAccessor;

public class Cls_108 extends DrawContext implements Cls_466 {
    private final DrawContext id_2225;

    public Cls_108(Immediate var1) {
        super(mc, var1);
        this.id_2225 = this;
    }

    public Cls_108(DrawContext var1) {
        super(mc, ((DrawContextAccessor)var1).getVertexConsumers());
        this.id_2225 = var1;
    }

    public static Cls_108 of(DrawContext var0) {
        return new Cls_108(var0);
    }

    public void enableScissor(int var1, int var2, int var3, int var4) {
        if (this.id_2225 != this && this.id_2225 != null) {
            this.id_2225.enableScissor(var1, var2, var3, var4);
        } else {
            super.enableScissor(var1, var2, var3, var4);
        }
    }

    public void disableScissor() {
        if (this.id_2225 != this && this.id_2225 != null) {
            this.id_2225.disableScissor();
        } else {
            super.disableScissor();
        }
    }

    public void drawText(id_2226 var1, String var2, float var3, float var4, Cls_259 var5) {
        id_2227.id_2228(var1.id_2229(), var2, var1.id_2230(), var5.id_2231(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F);
    }

    public void drawText(id_2226 var1, String var2, float var3, float var4, Cls_168 var5) {
        id_2227.id_2232(var1.id_2229(), var2, var1.id_2230(), var5, this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F);
    }

    public void drawText(id_2226 var1, Text var2, float var3, float var4) {
        id_2227.id_2233(var1.id_2229(), var2, var1.id_2230(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F);
    }

    public void drawText(id_2226 var1, Text var2, float var3, float var4, float var5) {
        id_2227.id_2234(var1.id_2229(), var2, var1.id_2230(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F, (int)var5);
    }

    public void drawSquircle(float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        Cls_358.id_2235(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6) {
        Cls_358.id_2236(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_549 var5, Cls_168 var6) {
        Cls_358.id_2237(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRect(float var1, float var2, float var3, float var4, Cls_259 var5) {
        Cls_358.id_2238(this.getMatrices(), var1, var2, var3, var4, var5);
    }

    public int drawTextWithBackground(TextRenderer var1, Text var2, int var3, int var4, int var5, Cls_549 var6, Cls_259 var7, Cls_259 var8) {
        int var9 = var3 - 3;
        int var10 = var4 - 2;
        int var11 = var5 + 6;
        Objects.requireNonNull(var1);
        this.drawRoundedRect(var9, var10, var11, 13.0F, var6, var8);
        return this.drawText(var1, var2, var3, var4, var7.id_2231(), true);
    }

    public void drawSprite(Cls_565 var1, float var2, float var3, float var4, float var5, Cls_259 var6) {
        Cls_358.id_2239(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedCorner(float var1, float var2, float var3, float var4, float var5, float var6, Cls_259 var7, Cls_549 var8) {
        var3 = Math.round(var3);
        var4 = Math.round(var4);
        this.enableScissor((int)Math.ceil(var1 - 10.0F), (int)(var2 - 10.0F), (int)(var1 + var6), (int)(var2 + var6));
        this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
        this.disableScissor();
        this.enableScissor((int)(var1 + var3 - var6), (int)(var2 - 10.0F), (int)(var1 + var3 + 10.0F), (int)(var2 + var6));
        this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
        this.disableScissor();
        this.enableScissor((int)(var1 - 10.0F), (int)(var2 + var4 - var6), (int)(var1 + var6), (int)(var2 + var4 + 10.0F));
        this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
        this.disableScissor();
        this.enableScissor((int)(var1 + var3 - var6), (int)(var2 + var4 - var6), (int)(var1 + var3 + 10.0F), (int)(var2 + var4 + 10.0F));
        this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
        this.disableScissor();
    }

    public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        Cls_358.id_2240(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawTexture(Identifier var1, float var2, float var3, float var4, float var5, Cls_259 var6) {
        Cls_358.id_2241(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void pushMatrix() {
        this.getMatrices().push();
    }

    public void popMatrix() {
        this.getMatrices().pop();
    }

    private static String[] ube7tkxcp(String var0) {
        return var0.split("\u0005\u0014", -1);
    }
}
