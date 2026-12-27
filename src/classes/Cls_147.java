package us.m0vy.moondlc.m0vyguard;

public final class Cls_147 {
    private final int id_2846;
    private final float id_2847;
    private final float id_2848;
    private final int id_2849;
    private final int id_2850;
    private final float id_2851;
    private final float id_2852;
    private final float id_2853;
    private final float id_2628;
    private final double id_2854;
    private final float Cls_327;
    private final float id_2855;
    private final float id_2433;
    private final float id_1408;
    private final float id_2856;
    private final double id_2857;
    private final float id_2858;
    private final float Cls_777;
    private final float id_2859;
    private final float id_2860;

    public static Cls_147 defaultConfig() {
        return new Cls_147(
            3, 0.85F, 1.15F, 4, 12, 0.05F, 0.25F, 0.15F,
            5.0F, 0.35, 0.6F, 0.4F, 0.2F, 0.25F, 0.12F,
            0.1, 0.3F, 1.5F, 6.0F, 0.2F
        );
    }

    private Cls_147(
        int noiseSources,
        float minimumGain,
        float maximumGain,
        int minimumGainDuration,
        int maximumGainDuration,
        float gainAdjustmentPerTick,
        float precisionGainCompression,
        float maximumPrecisionGainDeviation,
        float subMovementThreshold,
        double subMovementProbability,
        float ballisticMinimum,
        float ballisticRange,
        float correctionMinimum,
        float correctionRange,
        float subMovementProgressPerTick,
        double additionalNoiseRefreshChance,
        float wristUpdateChance,
        float wristAngleChange,
        float wristLimit,
        float wristPitchCoupling
    ) {
        this.id_2846 = noiseSources;
        this.id_2847 = minimumGain;
        this.id_2848 = maximumGain;
        this.id_2849 = minimumGainDuration;
        this.id_2850 = maximumGainDuration;
        this.id_2851 = gainAdjustmentPerTick;
        this.id_2852 = precisionGainCompression;
        this.id_2853 = maximumPrecisionGainDeviation;
        this.id_2628 = subMovementThreshold;
        this.id_2854 = subMovementProbability;
        this.Cls_327 = ballisticMinimum;
        this.id_2855 = ballisticRange;
        this.id_2433 = correctionMinimum;
        this.id_1408 = correctionRange;
        this.id_2856 = subMovementProgressPerTick;
        this.id_2857 = additionalNoiseRefreshChance;
        this.id_2858 = wristUpdateChance;
        this.Cls_777 = wristAngleChange;
        this.id_2859 = wristLimit;
        this.id_2860 = wristPitchCoupling;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_147 that)) return false;
        return java.util.Objects.equals(this.id_2846, that.id_2846) && java.util.Objects.equals(this.id_2847, that.id_2847) && java.util.Objects.equals(this.id_2848, that.id_2848) && java.util.Objects.equals(this.id_2849, that.id_2849) && java.util.Objects.equals(this.id_2850, that.id_2850) && java.util.Objects.equals(this.id_2851, that.id_2851) && java.util.Objects.equals(this.id_2852, that.id_2852) && java.util.Objects.equals(this.id_2853, that.id_2853) && java.util.Objects.equals(this.id_2628, that.id_2628) && java.util.Objects.equals(this.id_2854, that.id_2854) && java.util.Objects.equals(this.Cls_327, that.Cls_327) && java.util.Objects.equals(this.id_2855, that.id_2855) && java.util.Objects.equals(this.id_2433, that.id_2433) && java.util.Objects.equals(this.id_1408, that.id_1408) && java.util.Objects.equals(this.id_2856, that.id_2856) && java.util.Objects.equals(this.id_2857, that.id_2857) && java.util.Objects.equals(this.id_2858, that.id_2858) && java.util.Objects.equals(this.Cls_777, that.Cls_777) && java.util.Objects.equals(this.id_2859, that.id_2859) && java.util.Objects.equals(this.id_2860, that.id_2860);
    }

    @Override
    public final String toString() {
        return "Cls_147[" + "id_2846=" + this.id_2846 + ", " + "id_2847=" + this.id_2847 + ", " + "id_2848=" + this.id_2848 + ", " + "id_2849=" + this.id_2849 + ", " + "id_2850=" + this.id_2850 + ", " + "id_2851=" + this.id_2851 + ", " + "id_2852=" + this.id_2852 + ", " + "id_2853=" + this.id_2853 + ", " + "id_2628=" + this.id_2628 + ", " + "id_2854=" + this.id_2854 + ", " + "Cls_327=" + this.Cls_327 + ", " + "id_2855=" + this.id_2855 + ", " + "id_2433=" + this.id_2433 + ", " + "id_1408=" + this.id_1408 + ", " + "id_2856=" + this.id_2856 + ", " + "id_2857=" + this.id_2857 + ", " + "id_2858=" + this.id_2858 + ", " + "Cls_777=" + this.Cls_777 + ", " + "id_2859=" + this.id_2859 + ", " + "id_2860=" + this.id_2860 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_2846, this.id_2847, this.id_2848, this.id_2849, this.id_2850, this.id_2851, this.id_2852, this.id_2853, this.id_2628, this.id_2854, this.Cls_327, this.id_2855, this.id_2433, this.id_1408, this.id_2856, this.id_2857, this.id_2858, this.Cls_777, this.id_2859, this.id_2860);
    }

    public float subMovementThreshold() {
        return this.id_2628;
    }

    public int maximumGainDuration() {
        return this.id_2850;
    }

    public int minimumGainDuration() {
        return this.id_2849;
    }

    public float precisionGainCompression() {
        return this.id_2852;
    }

    public float subMovementProgressPerTick() {
        return this.id_2856;
    }

    public float gainAdjustmentPerTick() {
        return this.id_2851;
    }

    public double subMovementProbability() {
        return this.id_2854;
    }

    public double additionalNoiseRefreshChance() {
        return this.id_2857;
    }

    public float maximumPrecisionGainDeviation() {
        return this.id_2853;
    }

    public float wristLimit() {
        return this.id_2859;
    }

    public float maximumGain() {
        return this.id_2848;
    }

    public float ballisticMinimum() {
        return this.Cls_327;
    }

    public float ballisticRange() {
        return this.id_2855;
    }

    public float correctionMinimum() {
        return this.id_2433;
    }

    public int noiseSources() {
        return this.id_2846;
    }

    public float minimumGain() {
        return this.id_2847;
    }

    public float wristPitchCoupling() {
        return this.id_2860;
    }

    public float correctionRange() {
        return this.id_1408;
    }

    public float wristAngleChange() {
        return this.Cls_777;
    }

    public float wristUpdateChance() {
        return this.id_2858;
    }
}
