package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.block.entity.BlockEntity;

@ModuleInfo(name = "Optimization", category = ModuleCategory.Cls_213, desc = "Reduces expensive client rendering work")
public class OptimizationModule extends ModuleBase {
    private final Cls_214 id_6919 = new Cls_214(this, "Disable Particles").id_0305(false);
    private final Cls_214 Cls_763 = new Cls_214(this, "Particle Budget").id_0305(true);
    private final Cls_366 id_6920 = new Cls_366(this, "Particles Per Tick", this::id_6921)
        .id_0154(16.0F)
        .id_0155(1024.0F)
        .id_0156(16.0F)
        .id_0157(256.0F);
    private final Cls_214 id_6815 = new Cls_214(this, "Disable Block Entities").id_0305(false);
    private final Cls_214 id_6922 = new Cls_214(this, "Block Entity Distance").id_0305(true);
    private final Cls_366 id_6923 = new Cls_366(this, "Block Entity Range", this::id_6924)
        .id_0154(8.0F)
        .id_0155(128.0F)
        .id_0156(4.0F)
        .id_0157(64.0F);
    private final Cls_214 id_6925 = new Cls_214(this, "Entity Distance").id_0305(false);
    private final Cls_366 id_6926 = new Cls_366(this, "Entity Range", this::id_2337)
        .id_0154(16.0F)
        .id_0155(256.0F)
        .id_0156(8.0F)
        .id_0157(128.0F);
    private final Cls_214 id_6927 = new Cls_214(this, "Cull Invisible Entities").id_0305(false);
    private final Cls_214 id_6928 = new Cls_214(this, "Disable Weather").id_0305(false);
    private final Cls_214 id_6929 = new Cls_214(this, "Disable Clouds").id_0305(false);
    private final Cls_214 id_6930 = new Cls_214(this, "Disable Enchant Glint").id_0305(false);
    private final Cls_214 id_6931 = new Cls_214(this, "Disable Nausea").id_0305(true);
    private int id_4129;
    private static OptimizationModule id_6932;
    private final Cls_255<Cls_024> id_6933 = this::id_6934;
    private static final int id_1399 = 11398020;
    private static final int id_6935 = 948421357;

    public OptimizationModule() {
        id_6932 = this;
    }

    private static String id_2782(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -136442928) + var2 ^ var5 * -381242823) ^ id_1399) + id_6935);
        }

        return new String(var4);
    }

    public boolean id_6937() {
        return this.id_0007() && this.id_6930.id_0179();
    }

    public static OptimizationModule id_6938() {
        return id_6932;
    }

    public boolean id_6939(ParticleEffect var1) {
        boolean var2 = false;

        if (this.id_0007()) {
            if (!this.id_6919.id_0179()) {
                if (!this.Cls_763.id_0179()) {
                    var2 = true;
                } else if (this.id_4129 < id_6940(this.id_6920.id_1840())) {
                    this.id_4129++;
                    var2 = true;
                } else {
                    var2 = false;
                }
            } else {
                var2 = false;
            }
        } else {
            var2 = true;
        }

        return var2;
    }

    public boolean id_6941() {
        return this.id_0007() && this.id_6919.id_0179();
    }

    private boolean id_6921() {
        int var5 = this.Cls_763.id_0179() && !this.id_6919.id_0179() ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 2773;
        }

        return var5 != 0;
    }

    private void id_6934(Cls_024 var1) {
        this.id_4129 = 0;
    }

    private boolean id_2337() {
        return !this.id_6925.id_0179();
    }

    private boolean id_6924() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_6922.id_0179() || this.id_6815.id_0179();
        }
    }

    public boolean id_6943(BlockEntity var1) {
        if (!this.id_0007() || var1 == null) {
            return true;
        } else if (this.id_6815.id_0179()) {
            return false;
        } else if (this.id_6922.id_0179() && mc.player != null) {
            double var2 = this.id_6923.id_1840();
            return mc.player.squaredDistanceTo(var1.getPos().toCenterPos()) <= var2 * var2;
        } else {
            return true;
        }
    }

    public boolean id_6944(Entity var1) {
        if (!this.id_0007() || var1 == null || var1 == mc.player || var1 instanceof PlayerEntity) {
            return true;
        } else if (this.id_6927.id_0179() && var1.isInvisible()) {
            return false;
        } else if (this.id_6925.id_0179() && mc.player != null) {
            double var2 = this.id_6926.id_1840();
            return mc.player.squaredDistanceTo(var1) <= var2 * var2;
        } else {
            return true;
        }
    }

    public boolean id_6945() {
        return this.id_0007() && this.id_6931.id_0179();
    }

    public boolean id_6946() {
        return id_6947(this) && this.id_6928.id_0179();
    }

    public boolean id_6948() {
        return this.id_0007() && this.id_6929.id_0179();
    }

    private static int id_6940(float var0) {
        return Math.round(var0);
    }

    private static boolean id_6947(OptimizationModule var0) {
        return var0.id_0007();
    }
}
