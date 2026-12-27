package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gui.DrawContext;

public abstract class AbstractGuiElement implements GuiElement {
    private float id_6325;
    private float id_6326;
    private float id_6327;
    private float id_6328;
    private float id_6329;

    public float Cls_264() {
        return this.id_6328;
    }

    public void id_5259(float var1) {
        this.id_6328 = var1;
    }

    public float id_6330() {
        return this.id_6329;
    }

    @Override
    public void addQuad(DrawContext context, int var2, int var3, float var4) {
    }

    @Override
    public void id_2777(double var1, double var3, int var5) {
    }

    public float getScale() {
        return GuiScale.getInstance().getScale();
    }

    public float id_2805() {
        return this.id_6326;
    }

    public void id_6332(float var1) {
        this.id_6327 = var1;
    }

    public float scaled(float var1) {
        return GuiScale.getInstance().scaled(var1);
    }

    @Override
    public void id_2778(double var1, double var3, int var5) {
    }

    public float id_6334() {
        return this.id_6325;
    }

    public float id_6335() {
        return this.id_6327;
    }

    public void id_6336(float var1) {
        this.id_6325 = var1;
    }

    public void id_6337(float var1) {
        this.id_6326 = var1;
    }

    public void id_6338(float var1) {
        this.id_6329 = var1;
    }

    @Override
    public void id_2779(int var1, int var2, int var3) {
    }

    public float scaled() {
        return this.scaled(2.0F);
    }

    public float id_6340() {
        return this.scaled() * 1.5F;
    }

    @Override
    public void id_0508(double var1, double var3, double var5, double var7) {
    }
}
