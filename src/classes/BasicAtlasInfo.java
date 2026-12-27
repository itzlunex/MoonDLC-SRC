package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;

public final class BasicAtlasInfo {
    @SerializedName("distanceRange")
    private float range;
    private float width;
    private float height;

    public float range() {
        return this.range;
    }

    public float width() {
        return this.width;
    }

    public float height() {
        return this.height;
    }
}
