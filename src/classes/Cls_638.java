package us.m0vy.moondlc.m0vyguard;

import java.util.Objects;
import java.util.SplittableRandom;
import net.minecraft.class_3532;

public final class Cls_638 {
    private static final Cls_147 id_9632 = Cls_147.defaultConfig();
    private static final Cls_147 id_9633 = Cls_147.defaultConfig();
    private static final Cls_147 id_9634 = Cls_147.defaultConfig();
    private final SplittableRandom id_6454 = new SplittableRandom();
    private final Cls_147 id_0564;
    private final Cls_460 id_9635;
    private final Cls_460 id_1794;
    private float id_9636;
    private boolean id_7379;
    private float id_9637;
    private float id_8333;
    private static final int id_9638 = -443816348;
    private static final int id_9639 = 731400844;

    public Cls_638(Cls_440 var1) {
        this.id_0564 = id_9641(Objects.requireNonNull(var1, "profile"));
        this.id_9635 = new Cls_460(this.id_0564.noiseSources());
        this.id_1794 = new Cls_460(this.id_0564.noiseSources());
        this.id_0426();
    }

    public float Cls_461(float var1) {
        float var2 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var2 = var1 * this.id_0564.wristPitchCoupling() * class_3532.method_15374(this.id_9636);
        return var2;
    }

    private static float id_2111(Cls_638 var0, float var1, float var2) {
        return var0.id_9642(var1, var2);
    }

    private static String[] id_5398(String var0) {
        return var0.split("\b\u001e", -1);
    }

    public float id_0412(Cls_325 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_460 var2 = this.id_9643(var1);
        id_5792(this, var2);
        if (this.id_6454.nextDouble() < this.id_0564.additionalNoiseRefreshChance()) {
            this.id_6232(var2);
        }

        float var3 = 0.0F;

        for (float var7 : var2.id_7901) {
            var3 += var7;
        }

        return id_9644(var3 / var2.id_7901.length, -1.0F, 1.0F);
    }

    public float id_0411(float var1, boolean var2) {
        if (!var2 && Float.isFinite(var1)) {
            if (var1 > this.id_0564.subMovementThreshold() && !this.id_7379 && this.id_6454.nextDouble() < this.id_0564.subMovementProbability()) {
                this.id_7379 = true;
                this.id_9637 = 0.0F;
                this.id_8333 = this.id_0564.ballisticMinimum() + (float)this.id_6454.nextDouble() * this.id_0564.ballisticRange();
            }

            if (!this.id_7379) {
                return 1.0F;
            }

            this.id_9637 = this.id_9637 + this.id_0564.subMovementProgressPerTick();
            if (this.id_9637 < 1.0F) {
                return this.id_8333;
            }

            if (this.id_9637 < 1.75F) {
                return this.id_0564.correctionMinimum() + (float)this.id_6454.nextDouble() * this.id_0564.correctionRange();
            }

            this.Cls_058();
            return 1.0F;
        } else {
            this.Cls_058();
            return 1.0F;
        }
    }

    public float id_0415(Cls_325 var1, boolean var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Cls_460 var3 = this.id_9643(var1);
        if (var3.AntiBotModule <= 0) {
            float var4 = var1 == Cls_325.id_0414 ? 0.86F : 1.0F;
            float var5 = 1.0F + (id_8554(this, this.id_0564.minimumGain(), this.id_0564.maximumGain()) - 1.0F) * var4;
            var3.id_0646 = var5;
            var3.AntiBotModule = this.id_6454.nextInt(this.id_0564.minimumGainDuration(), id_9645(this.id_0564) + 1);
        }

        var3.AntiBotModule--;
        float var8 = this.id_0564.gainAdjustmentPerTick();
        var3.id_7902 = var3.id_7902 + class_3532.method_15363(var3.id_0646 - var3.id_7902, -var8, var8);
        if (!var2) {
            return var3.id_7902;
        }

        float var9 = (var3.id_7902 - 1.0F) * this.id_0564.precisionGainCompression();
        return 1.0F + id_9646(var9, -id_9647(this.id_0564), id_9648(this.id_0564));
    }

    private void id_9649(Cls_460 var1, float var2) {
        int var3 = 0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var3 = 0;
        while (!(var3 >= var1.id_7901.length)) {
            var1.id_7901[var3] = this.id_3853();
            var3++;
        }
        var1.id_7902 = 1.0F;
        var1.id_0646 = 1.0F
            + (id_2111(this, this.id_0564.minimumGain(), this.id_0564.maximumGain()) - 1.0F) * var2;
        var1.AntiBotModule = this.id_6454
            .nextInt(this.id_0564.minimumGainDuration(), this.id_0564.maximumGainDuration() + 1);
    }

    public void id_0404() {
        if (this.id_6454.nextDouble() < this.id_0564.wristUpdateChance()) {
            this.id_9636 = class_3532.method_15363(
                this.id_9636 + this.id_9642(-this.id_0564.wristAngleChange(), this.id_0564.wristAngleChange()), -this.id_0564.wristLimit(), this.id_0564.wristLimit()
            );
        }
    }

    private void id_6232(Cls_460 var1) {
        var1.id_7901[this.id_6454.nextInt(var1.id_7901.length)] = id_9650(this);
    }

    private Cls_460 id_9643(Cls_325 var1) {
        return Objects.requireNonNull(var1, "axis") == Cls_325.id_0413 ? this.id_9635 : this.id_1794;
    }

    private void Cls_058() {
        this.id_7379 = false;
        this.id_9637 = 0.0F;
        this.id_8333 = 1.0F;
    }

    private float id_3853() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return (float)(this.id_6454.nextDouble() * 2.0 - 1.0);
    }

    private float id_9642(float var1, float var2) {
        return var1 + (float)id_9651(this.id_6454) * (var2 - var1);
    }

    private static void id_5792(Cls_638 var0, Cls_460 var1) {
        var0.id_6232(var1);
    }

    private static String id_9652(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 2066837189) + var5 ^ id_9638, 11) ^ var2 + id_9639);
        }

        return new String(var4);
    }

    private static float id_9650(Cls_638 var0) {
        return var0.id_3853();
    }

    private static Cls_147 id_9641(Cls_440 var0) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        return switch (var0.ordinal()) {
            case 0 -> id_9632;
            case 1 -> id_9633;
            case 2 -> id_9634;
            default -> throw new MatchException(null, null);
        };
    }

    private static float id_9653(Cls_638 var0, float var1, float var2) {
        return var0.id_9642(var1, var2);
    }

    private static float id_8554(Cls_638 var0, float var1, float var2) {
        return var0.id_9642(var1, var2);
    }

    private static float id_9647(Cls_147 var0) {
        return var0.maximumPrecisionGainDeviation();
    }

    private static float id_9648(Cls_147 var0) {
        return var0.maximumPrecisionGainDeviation();
    }

    private static float id_9654(Cls_147 var0) {
        return var0.wristLimit();
    }

    private static int id_9645(Cls_147 var0) {
        return var0.maximumGainDuration();
    }

    private static double id_9651(SplittableRandom var0) {
        return var0.nextDouble();
    }

    private static float id_9644(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static float id_9646(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    public void id_0426() {
        this.id_9649(this.id_9635, 1.0F);
        this.id_9649(this.id_1794, 0.86F);
        this.id_9636 = id_9653(this, -this.id_0564.wristLimit(), id_9654(this.id_0564));
        this.id_7379 = false;
        this.id_9637 = 0.0F;
        this.id_8333 = 1.0F;
    }
}
