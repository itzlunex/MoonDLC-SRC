package us.m0vy.moondlc.m0vyguard;

public final class AnticheatMatch {
    public final String name;
    public final int confidence;

    public AnticheatMatch(String name, int confidence) {
        this.name = name;
        this.confidence = confidence;
    }

    public String name() {
        return this.name;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof AnticheatMatch that)) return false;
        return java.util.Objects.equals(this.name, that.name) && java.util.Objects.equals(this.confidence, that.confidence);
    }

    @Override
    public final String toString() {
        return "AnticheatMatch[name=" + this.name + ", " + "confidence=" + this.confidence + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.name, this.confidence);
    }

    public int confidence() {
        return this.confidence;
    }
}
