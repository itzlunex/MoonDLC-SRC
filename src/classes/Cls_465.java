package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Arm;
import net.minecraft.item.ItemStack;
import net.minecraft.client.util.math.MatrixStack;

public class Cls_465 extends CancellableEvent {
    private final Arm arm;
    private final float id_7935;
    private final ItemStack stack;
    private final float id_7937;
    private final MatrixStack matrices;

    public Cls_465(Arm arm, float var2, ItemStack stack, float var4, MatrixStack matrices) {
        this.arm = arm;
        this.id_7935 = var2;
        this.stack = stack;
        this.id_7937 = var4;
        this.matrices = matrices;
    }

    public ItemStack getStack() {
        return this.stack;
    }

    public MatrixStack getMatrices() {
        return this.matrices;
    }

    public Arm getArm() {
        return this.arm;
    }

    public float id_7941() {
        return this.id_7937;
    }

    public float Cls_155() {
        return this.id_7935;
    }
}
