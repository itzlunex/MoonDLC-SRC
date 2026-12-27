package us.m0vy.moondlc.m0vyguard;

public final class ColorPair {
    public final ClientColor primary;
    public final ClientColor secondary;

    public ColorPair(ClientColor primary, ClientColor secondary) {
        this.primary = primary;
        this.secondary = secondary;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ColorPair that)) return false;
        return java.util.Objects.equals(this.primary, that.primary) && java.util.Objects.equals(this.secondary, that.secondary);
    }

    @Override
    public final String toString() {
        return "ColorPair[primary=" + this.primary + ", " + "secondary=" + this.secondary + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.primary, this.secondary);
    }

    public ClientColor primary() {
        return this.primary;
    }

    public ClientColor secondary() {
        return this.secondary;
    }
}
