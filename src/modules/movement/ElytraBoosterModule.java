package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "ElytraBooster", category = ModuleCategory.id_2773, desc = "Adjusts firework acceleration while gliding")
public final class ElytraBoosterModule extends ModuleBase {
    private static String[] id_0062 = new String[0];
    private final Cls_575 id_4739 = new Cls_575(this, "Mode");
    private final Cls_743 id_6176 = new Cls_743(this.id_4739, "Custom").id_1416();
    private final Cls_743 id_4449 = new Cls_743(this.id_4739, "LonyGrief");
    private final Cls_743 id_6177 = new Cls_743(this.id_4739, "BravoHVH");
    private final Cls_743 id_2869 = new Cls_743(this.id_4739, "ReallyWorld");
    private final Cls_743 Cls_312 = new Cls_743(this.id_4739, "SlimeWorld");
    private final Cls_366[] id_6178;
    private final Cls_366[] id_6179;
    private static final int id_6180 = -2039649667;
    private static final int id_1962 = 654416570;

    public ElytraBoosterModule() {
        this.id_6178 = new Cls_366[id_0062.length];
        this.id_6179 = new Cls_366[id_0062.length];

        for (int var1 = 0; var1 < id_0062.length; var1++) {
            String var2 = id_0062[var1];
            this.id_6178[var1] = this.id_6183("Yaw " + var2);
            this.id_6179[var1] = this.id_6183("Pitch " + var2);
        }
    }

    private Vec2f id_6186(float var1, float var2) {
        int var3 = 0;
        int var4 = 0;
        float var5 = 0.0F;
        float var6 = 0.0F;
        Vec2f var7 = null;

        var3 = id_6187(var1);
        var4 = id_6187(var2);
        var5 = this.id_6178[var3].id_0175();
        var6 = this.id_6179[var4].id_0175();
        if (var6 > var5) {
            var5 = var6;
        }

        var7 = new Vec2f(var5, var6);
        return var7;
    }

    private Cls_366 id_6183(String var1) {
        return new Cls_366(this, var1, this::id_6189)
            .id_0154(1.5F)
            .id_0155(2.5F)
            .id_0156(0.01F)
            .id_0157(1.5F);
    }

    private boolean id_6189() {
        return !this.id_6176.id_0328();
    }

    private static float id_2848(float var0, float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var2 = id_6190(var0);
        var3 = Math.abs(
            MathHelper.clamp(
                var1, -90.0F, 90.0F
            )
        );
        if (!(var3 >= 70.0F)) {
            var4 = 1.61F
                + 0.74F * (float)Math.sin(Math.toRadians(var2 * 2.0F));
            var5 = 1.61F
                + 0.63F
                    * (float)Math.sin(Math.toRadians(Math.min(var3, 90.0F) * 2.0F));
            var6 = Math.max(1.61F, Math.max(var4, var5));
        } else {
            var6 = 1.615F;
        }

        return var6;
    }

    private static Vec2f id_6196(float var0, float var1, float var2) {
        float var3 = id_6202(var0);
        float var4 = 1.0F - var3 / 45.0F;
        float var5 = id_6205(var1);
        float var6 = Math.min(var2 * 0.7F, 1.67F);
        float var7 = var6 + (var2 - var6) * var4 * var5;
        return new Vec2f(var7, var7);
    }

    private static int id_6187(float var0) {
        float var1 = id_6190(var0);
        return Math.min((int)(var1 / 5.0F), id_0062.length - 1);
    }

    private static float id_6190(float var0) {
        float var1 = 0.0F;
        float var2 = 0.0F;

        var1 = Math.abs(MathHelper.wrapDegrees(var0));
        if (var1 > 90.0F) {
            var1 = 180.0F - var1;
        }

        if (var1 > 45.0F) {
            var1 = 90.0F - var1;
        }

        var2 = MathHelper.clamp(var1, 0.0F, 45.0F);
        return var2;
    }

    private static float id_6202(float var0) {
        float var1 = Math.abs(MathHelper.wrapDegrees(var0));
        float var2 = Math.abs(var1 - 45.0F);
        var2 = Math.min(var2, Math.abs(var1 - 135.0F));
        return Math.min(45.0F, var2);
    }

    private static float id_6205(float var0) {
        float var1 = 0.0F;
        float var2 = 0.0F;

        var1 = Math.abs(MathHelper.clamp(var0, -90.0F, 90.0F));
        if (var1 <= 5.0F) {
            var2 = 1.0F;
        } else if (var1 <= Float.intBitsToFloat(Integer.rotateLeft(-1073741563, 22))) {
            var2 = 0.95F;
        } else if (!(var1 <= 25.0F)) {
            if (var1 <= 35.0F) {
                var2 = 0.75F;
            } else if (var1 <= 45.0F) {
                var2 = 0.65F;
            } else if (!(var1 <= 55.0F)) {
                if (!(var1 <= 65.0F)) {
                    if (var1 <= 75.0F) {
                        var2 = 0.35F;
                    } else {
                        var2 = 0.25F;
                    }
                } else {
                    var2 = 0.45F;
                }
            } else {
                var2 = 0.55F;
            }
        } else {
            var2 = 0.85F;
        }

        return var2;
    }

    public Vec2f id_6215(LivingEntity var1) {
        float var2 = 0.0F;
        Vec2f var3 = null;

        if (var1 != null) {
            if (!this.id_4739.id_0172(this.id_6176)) {
                if (this.id_4739.id_0172(this.id_4449)) {
                    var2 = id_2848(var1.getYaw(), var1.getPitch());
                    var3 = new Vec2f(var2, var2);
                } else if (!this.id_4739.id_0172(this.id_6177)) {
                    if (!this.id_4739.id_0172(this.id_2869)) {
                        if (this.id_4739.id_0172(this.Cls_312)) {
                            var3 = id_6196(var1.getYaw(), var1.getPitch(), 2.1F);
                        } else {
                            var3 = new Vec2f(
                                1.5F, 1.5F
                            );
                        }
                    } else {
                        var3 = id_6196(var1.getYaw(), var1.getPitch(), 1.66F);
                    }
                } else {
                    var3 = id_6196(var1.getYaw(), var1.getPitch(), 1.95F);
                }
            } else {
                var3 = this.id_6186(var1.getYaw(), var1.getPitch());
            }
        } else {
            var3 = new Vec2f(1.5F, 1.5F);
        }

        return var3;
    }
}
