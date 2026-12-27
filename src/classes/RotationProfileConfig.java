package us.m0vy.moondlc.m0vyguard;

public final class RotationProfileConfig {
    private final int noiseSources;
    private final float minimumGain;
    private final float maximumGain;
    private final int minimumGainDuration;
    private final int maximumGainDuration;
    private final float gainAdjustmentPerTick;
    private final float precisionGainCompression;
    private final float maximumPrecisionGainDeviation;
    private final float subMovementThreshold;
    private final double subMovementProbability;
    private final float ballisticMinimum;
    private final float ballisticRange;
    private final float correctionMinimum;
    private final float correctionRange;
    private final float subMovementProgressPerTick;
    private final double additionalNoiseRefreshChance;
    private final float wristUpdateChance;
    private final float wristAngleChange;
    private final float wristLimit;
    private final float wristPitchCoupling;

    public static RotationProfileConfig defaultConfig() {
        return new RotationProfileConfig(
            3, 0.85F, 1.15F, 4, 12, 0.05F, 0.25F, 0.15F,
            5.0F, 0.35, 0.6F, 0.4F, 0.2F, 0.25F, 0.12F,
            0.1, 0.3F, 1.5F, 6.0F, 0.2F
        );
    }

    private RotationProfileConfig(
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
        this.noiseSources = noiseSources;
        this.minimumGain = minimumGain;
        this.maximumGain = maximumGain;
        this.minimumGainDuration = minimumGainDuration;
        this.maximumGainDuration = maximumGainDuration;
        this.gainAdjustmentPerTick = gainAdjustmentPerTick;
        this.precisionGainCompression = precisionGainCompression;
        this.maximumPrecisionGainDeviation = maximumPrecisionGainDeviation;
        this.subMovementThreshold = subMovementThreshold;
        this.subMovementProbability = subMovementProbability;
        this.ballisticMinimum = ballisticMinimum;
        this.ballisticRange = ballisticRange;
        this.correctionMinimum = correctionMinimum;
        this.correctionRange = correctionRange;
        this.subMovementProgressPerTick = subMovementProgressPerTick;
        this.additionalNoiseRefreshChance = additionalNoiseRefreshChance;
        this.wristUpdateChance = wristUpdateChance;
        this.wristAngleChange = wristAngleChange;
        this.wristLimit = wristLimit;
        this.wristPitchCoupling = wristPitchCoupling;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof RotationProfileConfig that)) return false;
        return java.util.Objects.equals(this.noiseSources, that.noiseSources) && java.util.Objects.equals(this.minimumGain, that.minimumGain) && java.util.Objects.equals(this.maximumGain, that.maximumGain) && java.util.Objects.equals(this.minimumGainDuration, that.minimumGainDuration) && java.util.Objects.equals(this.maximumGainDuration, that.maximumGainDuration) && java.util.Objects.equals(this.gainAdjustmentPerTick, that.gainAdjustmentPerTick) && java.util.Objects.equals(this.precisionGainCompression, that.precisionGainCompression) && java.util.Objects.equals(this.maximumPrecisionGainDeviation, that.maximumPrecisionGainDeviation) && java.util.Objects.equals(this.subMovementThreshold, that.subMovementThreshold) && java.util.Objects.equals(this.subMovementProbability, that.subMovementProbability) && java.util.Objects.equals(this.ballisticMinimum, that.ballisticMinimum) && java.util.Objects.equals(this.ballisticRange, that.ballisticRange) && java.util.Objects.equals(this.correctionMinimum, that.correctionMinimum) && java.util.Objects.equals(this.correctionRange, that.correctionRange) && java.util.Objects.equals(this.subMovementProgressPerTick, that.subMovementProgressPerTick) && java.util.Objects.equals(this.additionalNoiseRefreshChance, that.additionalNoiseRefreshChance) && java.util.Objects.equals(this.wristUpdateChance, that.wristUpdateChance) && java.util.Objects.equals(this.wristAngleChange, that.wristAngleChange) && java.util.Objects.equals(this.wristLimit, that.wristLimit) && java.util.Objects.equals(this.wristPitchCoupling, that.wristPitchCoupling);
    }

    @Override
    public final String toString() {
        return "RotationProfileConfig[noiseSources=" + this.noiseSources + ", " + "minimumGain=" + this.minimumGain + ", " + "maximumGain=" + this.maximumGain + ", " + "minimumGainDuration=" + this.minimumGainDuration + ", " + "maximumGainDuration=" + this.maximumGainDuration + ", " + "gainAdjustmentPerTick=" + this.gainAdjustmentPerTick + ", " + "precisionGainCompression=" + this.precisionGainCompression + ", " + "maximumPrecisionGainDeviation=" + this.maximumPrecisionGainDeviation + ", " + "subMovementThreshold=" + this.subMovementThreshold + ", " + "subMovementProbability=" + this.subMovementProbability + ", " + "ballisticMinimum=" + this.ballisticMinimum + ", " + "ballisticRange=" + this.ballisticRange + ", " + "correctionMinimum=" + this.correctionMinimum + ", " + "correctionRange=" + this.correctionRange + ", " + "subMovementProgressPerTick=" + this.subMovementProgressPerTick + ", " + "additionalNoiseRefreshChance=" + this.additionalNoiseRefreshChance + ", " + "wristUpdateChance=" + this.wristUpdateChance + ", " + "wristAngleChange=" + this.wristAngleChange + ", " + "wristLimit=" + this.wristLimit + ", " + "wristPitchCoupling=" + this.wristPitchCoupling + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.noiseSources, this.minimumGain, this.maximumGain, this.minimumGainDuration, this.maximumGainDuration, this.gainAdjustmentPerTick, this.precisionGainCompression, this.maximumPrecisionGainDeviation, this.subMovementThreshold, this.subMovementProbability, this.ballisticMinimum, this.ballisticRange, this.correctionMinimum, this.correctionRange, this.subMovementProgressPerTick, this.additionalNoiseRefreshChance, this.wristUpdateChance, this.wristAngleChange, this.wristLimit, this.wristPitchCoupling);
    }

    public float subMovementThreshold() {
        return this.subMovementThreshold;
    }

    public int maximumGainDuration() {
        return this.maximumGainDuration;
    }

    public int minimumGainDuration() {
        return this.minimumGainDuration;
    }

    public float precisionGainCompression() {
        return this.precisionGainCompression;
    }

    public float subMovementProgressPerTick() {
        return this.subMovementProgressPerTick;
    }

    public float gainAdjustmentPerTick() {
        return this.gainAdjustmentPerTick;
    }

    public double subMovementProbability() {
        return this.subMovementProbability;
    }

    public double additionalNoiseRefreshChance() {
        return this.additionalNoiseRefreshChance;
    }

    public float maximumPrecisionGainDeviation() {
        return this.maximumPrecisionGainDeviation;
    }

    public float wristLimit() {
        return this.wristLimit;
    }

    public float maximumGain() {
        return this.maximumGain;
    }

    public float ballisticMinimum() {
        return this.ballisticMinimum;
    }

    public float ballisticRange() {
        return this.ballisticRange;
    }

    public float correctionMinimum() {
        return this.correctionMinimum;
    }

    public int noiseSources() {
        return this.noiseSources;
    }

    public float minimumGain() {
        return this.minimumGain;
    }

    public float wristPitchCoupling() {
        return this.wristPitchCoupling;
    }

    public float correctionRange() {
        return this.correctionRange;
    }

    public float wristAngleChange() {
        return this.wristAngleChange;
    }

    public float wristUpdateChance() {
        return this.wristUpdateChance;
    }
}
