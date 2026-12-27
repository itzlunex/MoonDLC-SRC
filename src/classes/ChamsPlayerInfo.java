package us.m0vy.moondlc.m0vyguard;

public final class ChamsPlayerInfo {
    public final String name;
    public final boolean friend;
    public final boolean self;

    public ChamsPlayerInfo(String name, boolean friend, boolean self) {
        this.name = name;
        this.friend = friend;
        this.self = self;
    }

    public String name() {
        return this.name;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ChamsPlayerInfo that)) return false;
        return java.util.Objects.equals(this.name, that.name) && java.util.Objects.equals(this.friend, that.friend) && java.util.Objects.equals(this.self, that.self);
    }

    @Override
    public final String toString() {
        return "ChamsPlayerInfo[name=" + this.name + ", " + "friend=" + this.friend + ", " + "self=" + this.self + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.name, this.friend, this.self);
    }

    public boolean self() {
        return this.self;
    }

    public boolean friend() {
        return this.friend;
    }
}
