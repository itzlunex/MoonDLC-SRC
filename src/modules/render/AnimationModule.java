package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.screen.slot.Slot;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.RenderTickCounter;

@ModuleInfo(name = "Animation", category = ModuleCategory.Cls_213, desc = "Animates selected actions")
public class AnimationModule extends ModuleBase {
    private static AnimationModule id_2229;
    private final Cls_019 id_3880 = new Cls_019(this, "Animate");
    private final Cls_658 id_3881 = new Cls_658(this.id_3880, "Player List").id_0577();
    private final Cls_658 id_3882 = new Cls_658(this.id_3880, "Inventory").id_0577();
    private final Cls_658 Cls_575 = new Cls_658(this.id_3880, "Camera Zoom");
    private final Cls_658 id_3883 = new Cls_658(this.id_3880, "Chunk Update").id_0577();
    private final Cls_658 AutoMessageModule = new Cls_658(this.id_3880, "Perspective Change");
    private final Cls_658 id_3884 = new Cls_658(this.id_3880, "Chat Messages").id_0577();
    private final Cls_658 id_3885 = new Cls_658(this.id_3880, "Items").id_0577();
    private final Cls_575 id_3886 = new Cls_575(this, "Chunk Animation", this::Cls_769);
    private final Cls_743 id_3887 = new Cls_743(this.id_3886, "Quart").id_1416();
    private final Cls_743 id_3888 = new Cls_743(this.id_3886, "Circ");
    private final Cls_743 id_3889 = new Cls_743(this.id_3886, "Sine");
    private final Cls_743 id_3890 = new Cls_743(this.id_3886, "Cubic");
    private final Cls_366 id_3891 = new Cls_366(this, "Speed", this::id_3892)
        .id_0154(2.0F)
        .id_0155(10.0F)
        .id_0156(1.0F)
        .id_0157(6.0F);
    private final Cls_054 id_3893 = new Cls_054();
    private boolean id_3894;
    private Perspective id_0898;
    private double id_3895;
    private double PositionRenderModule;
    private double Cls_331;
    private long id_0251;
    private final Map<Object, Float> id_2683 = new WeakHashMap<>();
    private static final int id_3897 = -948247072;
    private static final int id_3898 = 844824493;

    public AnimationModule() {
        id_2229 = this;
    }

    @Override
    public void nt() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_3894 = false;
        this.id_3893.id_0317(0.0);
        this.id_3902();
    }

    @Override
    public void nc() {
        this.id_3894 = false;
        this.id_3893.id_0317(0.0);
        this.id_3902();
    }

    private void id_3905() {
        if (this.id_0251 == 0L) {
            this.id_3895 = this.Cls_331;
        } else {
            double var1 = (System.nanoTime() - this.id_0251) / 3.2E8;
            if (var1 >= 1.0) {
                this.id_3895 = this.Cls_331;
                this.id_0251 = 0L;
            } else {
                double var3 = Math.max(0.0, var1);
                double var5 = 1.0 - Math.pow(1.0 - var3, 3.0);
                this.id_3895 = this.PositionRenderModule + (this.Cls_331 - this.PositionRenderModule) * var5;
            }
        }
    }

    public double id_3906(double var1) {
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var3 = Math.max(0.0, Math.min(1.0, var1));
        if (this.id_3886.id_0343() != this.id_3888) {
            if (this.id_3886.id_0343() != this.id_3889) {
                if (this.id_3886.id_0343() == this.id_3890) {
                    var5 = 1.0 - var3;
                    var7 = 1.0 - var5 * var5 * var5;
                } else {
                    var5 = 1.0 - var3;
                    var7 = 1.0 - var5 * var5 * var5 * var5;
                }
            } else {
                var7 = Math.sin(
                    var3
                        * 3.141592653589793
                        / 2.0
                );
            }
        } else {
            var7 = Math.sqrt(1.0 - Math.pow(var3 - 1.0, 2.0));
        }

        return var7;
    }

    private void id_3902() {
        this.id_0898 = null;
        this.id_3895 = 0.0;
        this.PositionRenderModule = 0.0;
        this.Cls_331 = 0.0;
        this.id_0251 = 0L;
    }

    public boolean id_3909() {
        return this.Cls_575.id_0525();
    }

    public float id_3910(boolean var1) {
        double var2 = var1 ? 1.0 : 0.0;
        if (this.id_0007() && this.id_3913() && mc.options != null) {
            Perspective var4 = mc.options.getPerspective();
            if (this.id_0898 == null) {
                this.id_0898 = var4;
                this.id_3895 = var2;
                this.PositionRenderModule = var2;
                this.Cls_331 = var2;
                return (float)var2;
            }

            this.id_3905();
            if (var4 != this.id_0898 || var2 != this.Cls_331) {
                boolean var5 = var4 != this.id_0898 && !var4.isFirstPerson() && !this.id_0898.isFirstPerson();
                if (var5) {
                    this.id_3895 = 0.0;
                }

                this.id_0898 = var4;
                this.PositionRenderModule = this.id_3895;
                this.Cls_331 = var2;
                this.id_0251 = System.nanoTime();
            }

            this.id_3905();
            return (float)Math.max(0.0, Math.min(1.0, this.id_3895));
        } else {
            this.id_3895 = var2;
            this.Cls_331 = var2;
            this.PositionRenderModule = var2;
            this.id_0251 = 0L;
            this.id_0898 = mc.options == null ? null : mc.options.getPerspective();
            return (float)var2;
        }
    }

    public boolean id_3913() {
        return this.AutoMessageModule.id_0525();
    }

    private float id_3925(float var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            float var2 = Math.max(0.0F, Math.min(1.0F, var1));
            float var3 = 1.70158F;
            float var4 = var3 + 1.0F;
            return 1.0F
                + var4 * (float)Math.pow(var2 - 1.0F, 3.0)
                + var3 * (float)Math.pow(var2 - 1.0F, 2.0);
        }
    }

    public boolean id_2531() {
        return this.id_3884.id_0525();
    }

    public boolean id_0308() {
        return this.id_3885.id_0525();
    }

    public float id_3928(long var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else if (this.id_0007() && this.id_3930()) {
            float var3 = Math.min(1.0F, (float)(System.currentTimeMillis() - var1)
                    / Math.max(Float.intBitsToFloat(Integer.rotateLeft(2132, 19)), this.id_3891.id_0175() * Float.intBitsToFloat(Integer.rotateLeft(138510336, 3))));
            return 0.86F + 0.14F * this.id_3925(var3);
        } else {
            return 1.0F;
        }
    }

    public float id_3931(Slot var1, boolean var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        float var3 = this.id_2683.getOrDefault(var1, (Float)1.0F);
        float var4 = var2 ? Float.intBitsToFloat(Integer.reverse(1039189860) ^ 423825340) : 1.0F;
        float var5 = var2 ? 6.5F : 5.0F;
        float var6 = mc.getRenderTickCounter() != null ? mc.getRenderTickCounter().getLastFrameDuration() : 0.05F;
        float var7 = var3 + (var4 - var3) * (1.0F - (float)Math.exp((double)(-var5 * var6)));
        this.id_2683.put(var1, var7);
        return var7;
    }

    public boolean id_3930() {
        return this.id_3882.id_0525();
    }

    public boolean id_1370() {
        return this.id_3881.id_0525();
    }

    public float id_3932() {
        if (this.id_0007() && this.id_1370() && mc.options != null) {
            boolean var1 = mc.options.playerListKey.isPressed();
            if (var1 != this.id_3894) {
                this.id_3894 = var1;
                this.id_3893
                    .Cls_652(
                        var1 ? 1.0 : 0.0,
                        var1 ? 240L : 190L,
                        var1 ? Cls_381.id_3933 : Cls_381.Cls_771
                    );
            }

            this.id_3893.id_1128();
            return (float)Math.max(0.0, Math.min(1.0, this.id_3893.id_1127()));
        } else {
            return 0.0F;
        }
    }

    public static AnimationModule id_3934() {
        return id_2229;
    }

    private boolean id_3892() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_3883.id_0525();
    }

    private boolean Cls_769() {
        return !this.id_3883.id_0525();
    }

    public boolean id_3935() {
        return this.id_3883.id_0525();
    }

    public long id_3937() {
        long var1 = 0L;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1 = (long)(this.id_3891.id_0175() * 100.0F);
        return var1;
    }
}
