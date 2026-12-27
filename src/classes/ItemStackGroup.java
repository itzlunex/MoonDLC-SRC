package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Vec3d;

public final class ItemStackGroup {
    public final List<ItemEntity> items;
    public final Vec3d anchor;
    public final double distance;

    public ItemStackGroup(List<ItemEntity> items, Vec3d anchor, double distance) {
        this.items = items;
        this.anchor = anchor;
        this.distance = distance;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ItemStackGroup that)) return false;
        return java.util.Objects.equals(this.items, that.items) && java.util.Objects.equals(this.anchor, that.anchor) && java.util.Objects.equals(this.distance, that.distance);
    }

    @Override
    public final String toString() {
        return "ItemStackGroup[items=" + this.items + ", " + "anchor=" + this.anchor + ", " + "distance=" + this.distance + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.items, this.anchor, this.distance);
    }

    public Vec3d anchor() {
        return this.anchor;
    }

    public double distance() {
        return this.distance;
    }

    public List items() {
        return this.items;
    }
}
