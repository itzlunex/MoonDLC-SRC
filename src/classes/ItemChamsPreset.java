package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;

public final class ItemChamsPreset {
    public final String blendMode;
    public final Color primaryOverride;
    public final Color secondaryOverride;
    public final Color tintOverride;
    public final float distortionMultiplier;
    public final float brightnessMultiplier;
    public final float blurMultiplier;
    public final float edgeRadiusMultiplier;
    public final float gradientSpeedMultiplier;
    public final float fresnelPowerMultiplier;
    public final float fresnelHighlightMultiplier;
    public final boolean forceDualPass;
    public final float tintBoost;

    public ItemChamsPreset(
        String blendMode,
        Color primaryOverride,
        Color secondaryOverride,
        Color tintOverride,
        float distortionMultiplier,
        float brightnessMultiplier,
        float blurMultiplier,
        float edgeRadiusMultiplier,
        float gradientSpeedMultiplier,
        float fresnelPowerMultiplier,
        float fresnelHighlightMultiplier,
        boolean forceDualPass,
        float tintBoost
    ) {
        this.blendMode = blendMode;
        this.primaryOverride = primaryOverride;
        this.secondaryOverride = secondaryOverride;
        this.tintOverride = tintOverride;
        this.distortionMultiplier = distortionMultiplier;
        this.brightnessMultiplier = brightnessMultiplier;
        this.blurMultiplier = blurMultiplier;
        this.edgeRadiusMultiplier = edgeRadiusMultiplier;
        this.gradientSpeedMultiplier = gradientSpeedMultiplier;
        this.fresnelPowerMultiplier = fresnelPowerMultiplier;
        this.fresnelHighlightMultiplier = fresnelHighlightMultiplier;
        this.forceDualPass = forceDualPass;
        this.tintBoost = tintBoost;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ItemChamsPreset that)) return false;
        return java.util.Objects.equals(this.blendMode, that.blendMode) && java.util.Objects.equals(this.primaryOverride, that.primaryOverride) && java.util.Objects.equals(this.secondaryOverride, that.secondaryOverride) && java.util.Objects.equals(this.tintOverride, that.tintOverride) && java.util.Objects.equals(this.distortionMultiplier, that.distortionMultiplier) && java.util.Objects.equals(this.brightnessMultiplier, that.brightnessMultiplier) && java.util.Objects.equals(this.blurMultiplier, that.blurMultiplier) && java.util.Objects.equals(this.edgeRadiusMultiplier, that.edgeRadiusMultiplier) && java.util.Objects.equals(this.gradientSpeedMultiplier, that.gradientSpeedMultiplier) && java.util.Objects.equals(this.fresnelPowerMultiplier, that.fresnelPowerMultiplier) && java.util.Objects.equals(this.fresnelHighlightMultiplier, that.fresnelHighlightMultiplier) && java.util.Objects.equals(this.forceDualPass, that.forceDualPass) && java.util.Objects.equals(this.tintBoost, that.tintBoost);
    }

    @Override
    public final String toString() {
        return "ItemChamsPreset[blendMode=" + this.blendMode + ", " + "primaryOverride=" + this.primaryOverride + ", " + "secondaryOverride=" + this.secondaryOverride + ", " + "tintOverride=" + this.tintOverride + ", " + "distortionMultiplier=" + this.distortionMultiplier + ", " + "brightnessMultiplier=" + this.brightnessMultiplier + ", " + "blurMultiplier=" + this.blurMultiplier + ", " + "edgeRadiusMultiplier=" + this.edgeRadiusMultiplier + ", " + "gradientSpeedMultiplier=" + this.gradientSpeedMultiplier + ", " + "fresnelPowerMultiplier=" + this.fresnelPowerMultiplier + ", " + "fresnelHighlightMultiplier=" + this.fresnelHighlightMultiplier + ", " + "forceDualPass=" + this.forceDualPass + ", " + "tintBoost=" + this.tintBoost + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.blendMode, this.primaryOverride, this.secondaryOverride, this.tintOverride, this.distortionMultiplier, this.brightnessMultiplier, this.blurMultiplier, this.edgeRadiusMultiplier, this.gradientSpeedMultiplier, this.fresnelPowerMultiplier, this.fresnelHighlightMultiplier, this.forceDualPass, this.tintBoost);
    }

    public String blendMode() {
        return this.blendMode;
    }

    public float blurMultiplier() {
        return this.blurMultiplier;
    }

    public float fresnelPowerMultiplier() {
        return this.fresnelPowerMultiplier;
    }

    public float edgeRadiusMultiplier() {
        return this.edgeRadiusMultiplier;
    }

    public float fresnelHighlightMultiplier() {
        return this.fresnelHighlightMultiplier;
    }

    public float brightnessMultiplier() {
        return this.brightnessMultiplier;
    }

    public float distortionMultiplier() {
        return this.distortionMultiplier;
    }

    public float gradientSpeedMultiplier() {
        return this.gradientSpeedMultiplier;
    }

    public float tintBoost() {
        return this.tintBoost;
    }

    public Color tintOverride() {
        return this.tintOverride;
    }

    public Color secondaryOverride() {
        return this.secondaryOverride;
    }

    public Color primaryOverride() {
        return this.primaryOverride;
    }

    public boolean forceDualPass() {
        return this.forceDualPass;
    }
}
