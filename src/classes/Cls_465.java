package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Arm;
import net.minecraft.item.ItemStack;
import net.minecraft.client.util.math.MatrixStack;

public class Cls_465 extends Cls_384 {
    private final Arm id_7934;
    private final float id_7935;
    private final ItemStack id_7936;
    private final float id_7937;
    private final MatrixStack id_7938;

    public Cls_465(Arm var1, float var2, ItemStack var3, float var4, MatrixStack var5) {
        this.id_7934 = var1;
        this.id_7935 = var2;
        this.id_7936 = var3;
        this.id_7937 = var4;
        this.id_7938 = var5;
    }

    public ItemStack id_7939() {
        return this.id_7936;
    }

    public MatrixStack id_7940() {
        return this.id_7938;
    }

    public Arm Cls_603() {
        return this.id_7934;
    }

    public float id_7941() {
        return this.id_7937;
    }

    public float Cls_155() {
        return this.id_7935;
    }
}
