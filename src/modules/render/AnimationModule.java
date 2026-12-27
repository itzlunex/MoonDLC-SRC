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
        id_3900(this);
    }

    @Override
    public void nc() {
        this.id_3894 = false;
        id_3901(this.id_3893, 0.0);
        this.id_3902();
    }

    private static RenderTickCounter id_3903(MinecraftClient var0) {
        return var0.getRenderTickCounter();
    }

    private static double id_3904(double var0, double var2) {
        return Math.min(var0, var2);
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

        if (!id_3908()) {
            Cls_834.id_0022();
            throw null;
        }

        var3 = Math.max(0.0, Math.min(1.0, var1));
        if (this.id_3886.id_0343() != this.id_3888) {
            if (id_3907(this.id_3886) != this.id_3889) {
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
        if (this.id_0007() && id_3911(this) && mc.options != null) {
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

            id_3912(this);
            return (float)Math.max(0.0, id_3904(1.0, this.id_3895));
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
        return id_3914(this.AutoMessageModule);
    }

    private static String id_3915(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1119898716 ^ var2 - var5) + id_3898, 12) ^ id_3897 + var5 * 1690751555);
        }

        return new String(var4);
    }

    private static boolean id_3916(Cls_658 var0) {
        return var0.id_0525();
    }

    private static Float id_3917(float var0) {
        return var0;
    }

    private static double id_3918(double var0) {
        return Math.exp(var0);
    }

    private static String[] Cls_305(String var0) {
        return var0.split("\u0004\u0015", -1);
    }

    private static void id_3920() {
        Cls_834.id_0022();
    }

    private static Cls_743 id_3907(Cls_575 var0) {
        return var0.id_0343();
    }

    private static void id_3900(AnimationModule var0) {
        var0.id_3902();
    }

    private static float id_3921(float var0, float var1) {
        return Math.min(var0, var1);
    }

    private static boolean id_3908() {
        return Cls_834.id_0021();
    }

    private static void id_3901(Cls_054 var0, double var1) {
        var0.id_0317(var1);
    }

    private static boolean id_3922(Cls_658 var0) {
        return var0.id_0525();
    }

    private static void id_3912(AnimationModule var0) {
        var0.id_3905();
    }

    private static int id_3923(int var0) {
        return Integer.reverse(var0);
    }

    private static boolean id_3914(Cls_658 var0) {
        return var0.id_0525();
    }

    private static int id_3924(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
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

    private static int id_3926(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_3911(AnimationModule var0) {
        return var0.id_3913();
    }

    public boolean id_2531() {
        return id_3916(this.id_3884);
    }

    public boolean id_0308() {
        return FireFlyModule(this.id_3885);
    }

    public float id_3928(long var1) {
        if (!id_3929()) {
            Cls_834.id_0022();
            throw null;
        } else if (this.id_0007() && this.id_3930()) {
            float var3 = id_3921(
                1.0F,
                (float)(System.currentTimeMillis() - var1)
                    / Math.max(Float.intBitsToFloat(id_3924(2132, 19)), this.id_3891.id_0175() * Float.intBitsToFloat(id_3926(138510336, 3)))
            );
            return 0.86F + 0.14F * this.id_3925(var3);
        } else {
            return 1.0F;
        }
    }

    public float id_3931(Slot var1, boolean var2) {
        if (!Cls_834.id_0021()) {
            id_3920();
        }

        float var3 = this.id_2683.getOrDefault(var1, id_3917(1.0F));
        float var4 = var2 ? Float.intBitsToFloat(id_3923(1039189860) ^ 423825340) : 1.0F;
        float var5 = var2 ? 6.5F : 5.0F;
        float var6 = mc.getRenderTickCounter() != null ? id_3903(mc).getLastFrameDuration() : 0.05F;
        float var7 = var3 + (var4 - var3) * (1.0F - (float)id_3918(-var5 * var6));
        this.id_2683.put(var1, var7);
        return var7;
    }

    public boolean id_3930() {
        return id_3922(this.id_3882);
    }

    private static boolean FireFlyModule(Cls_658 var0) {
        return var0.id_0525();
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

    private static boolean id_3929() {
        return Cls_834.id_0021();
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
