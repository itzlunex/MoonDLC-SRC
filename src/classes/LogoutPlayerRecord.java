package us.m0vy.moondlc.m0vyguard;

import java.util.UUID;
import net.minecraft.util.math.Vec3d;

public final class LogoutPlayerRecord {
    public final UUID uuid;
    public final String name;
    public final Vec3d position;
    public final float width;
    public final float height;
    public final boolean friend;
    public final long logoutTime;

    public LogoutPlayerRecord(UUID uuid, String name, Vec3d position, float width, float height, boolean friend, long logoutTime) {
        this.uuid = uuid;
        this.name = name;
        this.position = position;
        this.width = width;
        this.height = height;
        this.friend = friend;
        this.logoutTime = logoutTime;
    }

    public String name() {
        return this.name;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof LogoutPlayerRecord that)) return false;
        return java.util.Objects.equals(this.uuid, that.uuid) && java.util.Objects.equals(this.name, that.name) && java.util.Objects.equals(this.position, that.position) && java.util.Objects.equals(this.width, that.width) && java.util.Objects.equals(this.height, that.height) && java.util.Objects.equals(this.friend, that.friend) && java.util.Objects.equals(this.logoutTime, that.logoutTime);
    }

    @Override
    public final String toString() {
        return "LogoutPlayerRecord[uuid=" + this.uuid + ", " + "name=" + this.name + ", " + "position=" + this.position + ", " + "NoInteractModule=" + this.width + ", " + "height=" + this.height + ", " + "friend=" + this.friend + ", " + "logoutTime=" + this.logoutTime + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.uuid, this.name, this.position, this.width, this.height, this.friend, this.logoutTime);
    }

    public Vec3d position() {
        return this.position;
    }

    public float width() {
        return this.width;
    }

    public UUID uuid() {
        return this.uuid;
    }

    public float height() {
        return this.height;
    }

    public boolean friend() {
        return this.friend;
    }

    public long logoutTime() {
        return this.logoutTime;
    }
}
