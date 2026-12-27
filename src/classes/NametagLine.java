package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public final class NametagLine {
    public final List segments;
    public final float width;

    public NametagLine(List segments, float width) {
        this.segments = segments;
        this.width = width;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof NametagLine that)) return false;
        return java.util.Objects.equals(this.segments, that.segments) && java.util.Objects.equals(this.width, that.width);
    }

    @Override
    public final String toString() {
        return "NametagLine[segments=" + this.segments + ", " + "width=" + this.width + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.segments, this.width);
    }

    public List segments() {
        return this.segments;
    }

    public float width() {
        return this.width;
    }
}
