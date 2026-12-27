package us.m0vy.moondlc.m0vyguard;

public final class PriceMatch {
    public final String orig;
    public final String big;
    public final String small;

    public PriceMatch(String orig, String big, String small) {
        this.orig = orig;
        this.big = big;
        this.small = small;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof PriceMatch that)) return false;
        return java.util.Objects.equals(this.orig, that.orig) && java.util.Objects.equals(this.big, that.big) && java.util.Objects.equals(this.small, that.small);
    }

    @Override
    public final String toString() {
        return "PriceMatch[orig=" + this.orig + ", " + "big=" + this.big + ", " + "small=" + this.small + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.orig, this.big, this.small);
    }

    public String big() {
        return this.big;
    }

    public String orig() {
        return this.orig;
    }

    public String small() {
        return this.small;
    }
}
