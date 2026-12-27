package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public final class Cls_488 {
    public final TotemAnimationModule id_8297;
    public final Cls_567 id_8298;
    public final float id_8299;

    public Cls_488(TotemAnimationModule var1, Cls_567 var2, float var3) {
        this.id_8297 = var1;
        this.id_8298 = var2;
        this.id_8299 = var3;
    }

    private static float id_8301(Cls_349 var0) {
        return var0.id_0352();
    }

    private static int id_3415(int var0, int var1, int var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private static Cls_349 id_8302(Cls_208 var0) {
        return var0.id_0337();
    }

    public float id_0178() {
        return this.id_8297.id_8304.id_0175();
    }

    public float id_0806() {
        return this.id_8297.id_3034.id_0175();
    }

    public boolean id_8305() {
        return this.id_8297.id_8306();
    }

    public int id_8307(int var1) {
        int var2 = id_3415(Math.round(this.id_8297.id_8308.id_0175() * this.id_8299), 0, 255);
        if (id_8309(this.id_8297.Cls_742) == this.id_8297.id_8310) {
            return var2 << (24) | var1 & 16777215;
        }

        Cls_349 var3 = this.id_8297.id_8311() ? this.id_8297.id_6156.id_0337() : this.id_8297.id_8312(this.id_8298);
        return new Cls_349(var3.id_0349(), id_5807(var3), id_8301(var3), var2).Cls_623();
    }

    private static String[] id_8313(String var0) {
        return var0.split("\u0001\u001b", -1);
    }

    public boolean id_0747() {
        return this.id_8297.id_8314();
    }

    public float id_0816() {
        return this.id_8297.id_4065.id_0175();
    }

    private static String[] elj1c3het9fa(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_0748() {
        return this.id_8297.id_8315();
    }

    public boolean id_0394() {
        return this.id_8297.id_8316();
    }

    private static float id_8317(Cls_366 var0) {
        return var0.id_0175();
    }

    private static float SmoothTabModule(Cls_366 var0) {
        return var0.id_0175();
    }

    public boolean id_0760() {
        return id_8318(this.id_8297.id_8319);
    }

    public boolean id_8320() {
        return this.id_8297.id_3168() || this.id_8297.id_8311();
    }

    public boolean id_0755() {
        return this.id_8297.id_3854();
    }

    public boolean id_0756() {
        return id_8322(this.id_8297);
    }

    public RenderLayer id_8323(Identifier var1, RenderLayer var2) {
        if (var1 == null) {
            return var2;
        } else {
            return this.id_8297.id_8319.id_0179() ? id_0315.getChamsThroughWalls(var1) : id_0315.getChamsNormal(var1);
        }
    }

    public boolean id_0752() {
        return this.id_8297.id_8311();
    }

    public int id_0787() {
        return MathHelper.clamp(Math.round(id_8324(this.id_8297.id_6000) * this.id_8299), 0, 255);
    }

    public Cls_349 id_0793() {
        return id_8302(this.id_8297.id_6156);
    }

    public float id_0812() {
        return this.id_8297.id_8325.id_0175();
    }

    public Cls_349 id_0818() {
        return id_1056(this.id_8297.id_8326);
    }

    public float id_0815() {
        return this.id_8297.id_2731.id_0175();
    }

    public boolean id_0817() {
        return this.id_8297.Cls_410.id_0179();
    }

    public int id_0763() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return MathHelper.clamp(Math.round(id_8317(this.id_8297.id_8308) * this.id_8299), 0, 255);
    }

    public int id_0761() {
        return Math.max(1, Math.round(this.id_8297.id_8327.id_0175()));
    }

    public float id_0798() {
        return this.id_8297.id_8328.id_0175();
    }

    public Cls_349 id_0762() {
        return id_8329(this.id_8297, this.id_8298);
    }

    public float id_0780() {
        return this.id_8297.id_8330.id_0175();
    }

    public float id_0804() {
        return id_3537(this.id_8297.id_8331);
    }

    public float Cls_619() {
        return this.id_8297.id_8332.id_0175();
    }

    private static Cls_743 id_8309(Cls_575 var0) {
        return var0.id_0343();
    }

    private static Cls_349 id_8329(TotemAnimationModule var0, Cls_567 var1) {
        return var0.id_8312(var1);
    }

    private static float id_3537(Cls_366 var0) {
        return var0.id_0175();
    }

    private static Cls_349 id_1056(Cls_208 var0) {
        return var0.id_0337();
    }

    public float id_0819() {
        return SmoothTabModule(this.id_8297.id_4006);
    }

    private static float id_5807(Cls_349 var0) {
        return var0.id_0325();
    }

    private static float id_8324(Cls_366 var0) {
        return var0.id_0175();
    }

    private static boolean id_8318(Cls_214 var0) {
        return var0.id_0179();
    }

    private static boolean id_8322(TotemAnimationModule var0) {
        return var0.id_8333();
    }
}
