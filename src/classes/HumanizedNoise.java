package us.m0vy.moondlc.m0vyguard;

import java.util.Objects;
import java.util.SplittableRandom;
import net.minecraft.util.math.MathHelper;

public final class HumanizedNoise {
    private static final RotationProfileConfig DEFAULT_CONFIG = RotationProfileConfig.defaultConfig();
    private static final RotationProfileConfig DEFAULT_CONFIG2 = RotationProfileConfig.defaultConfig();
    private static final RotationProfileConfig DEFAULT_CONFIG3 = RotationProfileConfig.defaultConfig();
    private final SplittableRandom splittableRandom = new SplittableRandom();
    private final RotationProfileConfig profileConfig;
    private final NoiseSource noiseSource;
    private final NoiseSource noiseSource2;
    private float wristAngle;
    private boolean id_7379;
    private float id_9637;
    private float id_8333;
    private static final int id_9638 = -443816348;
    private static final int id_9639 = 731400844;

    public HumanizedNoise(RotationProfile adaptive) {
        this.profileConfig = computeRotationProfileConfig(Objects.requireNonNull(adaptive, "profile"));
        this.noiseSource = new NoiseSource(this.profileConfig.noiseSources());
        this.noiseSource2 = new NoiseSource(this.profileConfig.noiseSources());
        this.id_0426();
    }

    public float Cls_461(float var1) {
        float var2 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        var2 = var1 * this.profileConfig.wristPitchCoupling() * MathHelper.sin(this.wristAngle);
        return var2;
    }

    public float id_0412(AimAxis yaw) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        NoiseSource noiseSource = this.computeNoiseSource(yaw);
        this.replaceSample(noiseSource);
        if (this.splittableRandom.nextDouble() < this.profileConfig.additionalNoiseRefreshChance()) {
            this.replaceSample(noiseSource);
        }

        float var3 = 0.0F;

        for (float var7 : noiseSource.id_7901) {
            var3 += var7;
        }

        return MathHelper.clamp(var3 / noiseSource.id_7901.length, -1.0F, 1.0F);
    }

    public float nextSpeedFactor(float var1, boolean var2) {
        if (!var2 && Float.isFinite(var1)) {
            if (var1 > this.profileConfig.subMovementThreshold() && !this.id_7379 && this.splittableRandom.nextDouble() < this.profileConfig.subMovementProbability()) {
                this.id_7379 = true;
                this.id_9637 = 0.0F;
                this.id_8333 = this.profileConfig.ballisticMinimum() + (float)this.splittableRandom.nextDouble() * this.profileConfig.ballisticRange();
            }

            if (!this.id_7379) {
                return 1.0F;
            }

            this.id_9637 = this.id_9637 + this.profileConfig.subMovementProgressPerTick();
            if (this.id_9637 < 1.0F) {
                return this.id_8333;
            }

            if (this.id_9637 < 1.75F) {
                return this.profileConfig.correctionMinimum() + (float)this.splittableRandom.nextDouble() * this.profileConfig.correctionRange();
            }

            this.reset();
            return 1.0F;
        } else {
            this.reset();
            return 1.0F;
        }
    }

    public float id_0415(AimAxis yaw, boolean var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        NoiseSource noiseSource = this.computeNoiseSource(yaw);
        if (noiseSource.AntiBotModule <= 0) {
            float var4 = yaw == AimAxis.PITCH ? 0.86F : 1.0F;
            float var5 = 1.0F + (this.randomBetween(this.profileConfig.minimumGain(), this.profileConfig.maximumGain()) - 1.0F) * var4;
            noiseSource.id_0646 = var5;
            noiseSource.AntiBotModule = this.splittableRandom.nextInt(this.profileConfig.minimumGainDuration(), this.profileConfig.maximumGainDuration() + 1);
        }

        noiseSource.AntiBotModule--;
        float gainAdjustmentPerTick = this.profileConfig.gainAdjustmentPerTick();
        noiseSource.id_7902 = noiseSource.id_7902 + MathHelper.clamp(noiseSource.id_0646 - noiseSource.id_7902, -gainAdjustmentPerTick, gainAdjustmentPerTick);
        if (!var2) {
            return noiseSource.id_7902;
        }

        float value = (noiseSource.id_7902 - 1.0F) * this.profileConfig.precisionGainCompression();
        return 1.0F + MathHelper.clamp(value, -this.profileConfig.maximumPrecisionGainDeviation(), this.profileConfig.maximumPrecisionGainDeviation());
    }

    private void refill(NoiseSource noiseSource, float var2) {
        int var3 = 0;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        var3 = 0;
        while (!(var3 >= noiseSource.id_7901.length)) {
            noiseSource.id_7901[var3] = this.nextSigned();
            var3++;
        }
        noiseSource.id_7902 = 1.0F;
        noiseSource.id_0646 = 1.0F
            + (this.randomBetween(this.profileConfig.minimumGain(), this.profileConfig.maximumGain()) - 1.0F) * var2;
        noiseSource.AntiBotModule = this.splittableRandom
            .nextInt(this.profileConfig.minimumGainDuration(), this.profileConfig.maximumGainDuration() + 1);
    }

    public void updateWrist() {
        if (this.splittableRandom.nextDouble() < this.profileConfig.wristUpdateChance()) {
            this.wristAngle = MathHelper.clamp(
                this.wristAngle + this.randomBetween(-this.profileConfig.wristAngleChange(), this.profileConfig.wristAngleChange()), -this.profileConfig.wristLimit(), this.profileConfig.wristLimit()
            );
        }
    }

    private void replaceSample(NoiseSource noiseSource) {
        noiseSource.id_7901[this.splittableRandom.nextInt(noiseSource.id_7901.length)] = this.nextSigned();
    }

    private NoiseSource computeNoiseSource(AimAxis yaw) {
        return Objects.requireNonNull(yaw, "axis") == AimAxis.YAW ? this.noiseSource : this.noiseSource2;
    }

    private void reset() {
        this.id_7379 = false;
        this.id_9637 = 0.0F;
        this.id_8333 = 1.0F;
    }

    private float nextSigned() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return (float)(this.splittableRandom.nextDouble() * 2.0 - 1.0);
    }

    private float randomBetween(float minimumGain, float maximumGain) {
        return minimumGain + (float)this.splittableRandom.nextDouble() * (maximumGain - minimumGain);
    }

    private static RotationProfileConfig computeRotationProfileConfig(RotationProfile rotationProfile) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        return switch (rotationProfile.ordinal()) {
            case 0 -> DEFAULT_CONFIG;
            case 1 -> DEFAULT_CONFIG2;
            case 2 -> DEFAULT_CONFIG3;
            default -> throw new MatchException(null, null);
        };
    }

    public void id_0426() {
        this.refill(this.noiseSource, 1.0F);
        this.refill(this.noiseSource2, 0.86F);
        this.wristAngle = this.randomBetween(-this.profileConfig.wristLimit(), this.profileConfig.wristLimit());
        this.id_7379 = false;
        this.id_9637 = 0.0F;
        this.id_8333 = 1.0F;
    }
}
