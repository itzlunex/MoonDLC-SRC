package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;

public final class Cls_418 {
    public final String id_7150;
    public final Color id_2650;
    public final Color id_7151;
    public final Color id_7152;
    public final float id_7153;
    public final float id_7154;
    public final float id_7155;
    public final float id_7156;
    public final float id_7157;
    public final float id_0114;
    public final float id_7158;
    public final boolean id_7159;
    public final float Cls_664;

    public Cls_418(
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
        this.id_7150 = blendMode;
        this.id_2650 = primaryOverride;
        this.id_7151 = secondaryOverride;
        this.id_7152 = tintOverride;
        this.id_7153 = distortionMultiplier;
        this.id_7154 = brightnessMultiplier;
        this.id_7155 = blurMultiplier;
        this.id_7156 = edgeRadiusMultiplier;
        this.id_7157 = gradientSpeedMultiplier;
        this.id_0114 = fresnelPowerMultiplier;
        this.id_7158 = fresnelHighlightMultiplier;
        this.id_7159 = forceDualPass;
        this.Cls_664 = tintBoost;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_418 that)) return false;
        return java.util.Objects.equals(this.id_7150, that.id_7150) && java.util.Objects.equals(this.id_2650, that.id_2650) && java.util.Objects.equals(this.id_7151, that.id_7151) && java.util.Objects.equals(this.id_7152, that.id_7152) && java.util.Objects.equals(this.id_7153, that.id_7153) && java.util.Objects.equals(this.id_7154, that.id_7154) && java.util.Objects.equals(this.id_7155, that.id_7155) && java.util.Objects.equals(this.id_7156, that.id_7156) && java.util.Objects.equals(this.id_7157, that.id_7157) && java.util.Objects.equals(this.id_0114, that.id_0114) && java.util.Objects.equals(this.id_7158, that.id_7158) && java.util.Objects.equals(this.id_7159, that.id_7159) && java.util.Objects.equals(this.Cls_664, that.Cls_664);
    }

    @Override
    public final String toString() {
        return "Cls_418[" + "id_7150=" + this.id_7150 + ", " + "id_2650=" + this.id_2650 + ", " + "id_7151=" + this.id_7151 + ", " + "id_7152=" + this.id_7152 + ", " + "id_7153=" + this.id_7153 + ", " + "id_7154=" + this.id_7154 + ", " + "id_7155=" + this.id_7155 + ", " + "id_7156=" + this.id_7156 + ", " + "id_7157=" + this.id_7157 + ", " + "id_0114=" + this.id_0114 + ", " + "id_7158=" + this.id_7158 + ", " + "id_7159=" + this.id_7159 + ", " + "Cls_664=" + this.Cls_664 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_7150, this.id_2650, this.id_7151, this.id_7152, this.id_7153, this.id_7154, this.id_7155, this.id_7156, this.id_7157, this.id_0114, this.id_7158, this.id_7159, this.Cls_664);
    }

    public String blendMode() {
        return this.id_7150;
    }

    public float blurMultiplier() {
        return this.id_7155;
    }

    public float fresnelPowerMultiplier() {
        return this.id_0114;
    }

    public float edgeRadiusMultiplier() {
        return this.id_7156;
    }

    public float fresnelHighlightMultiplier() {
        return this.id_7158;
    }

    public float brightnessMultiplier() {
        return this.id_7154;
    }

    public float distortionMultiplier() {
        return this.id_7153;
    }

    public float gradientSpeedMultiplier() {
        return this.id_7157;
    }

    public float tintBoost() {
        return this.Cls_664;
    }

    public Color tintOverride() {
        return this.id_7152;
    }

    public Color secondaryOverride() {
        return this.id_7151;
    }

    public Color primaryOverride() {
        return this.id_2650;
    }

    public boolean forceDualPass() {
        return this.id_7159;
    }

    private static String[] cgjrtme9(String var0) {
        return var0.split("\b\u0015", -1);
    }
}
