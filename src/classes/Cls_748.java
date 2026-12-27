package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Vec3d;

public final class Cls_748 {
    public final List<ItemEntity> id_6807;
    public final Vec3d id_6856;
    public final double id_6857;

    public Cls_748(List<ItemEntity> items, Vec3d anchor, double distance) {
        this.id_6807 = items;
        this.id_6856 = anchor;
        this.id_6857 = distance;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_748 that)) return false;
        return java.util.Objects.equals(this.id_6807, that.id_6807) && java.util.Objects.equals(this.id_6856, that.id_6856) && java.util.Objects.equals(this.id_6857, that.id_6857);
    }

    @Override
    public final String toString() {
        return "Cls_748[" + "id_6807=" + this.id_6807 + ", " + "id_6856=" + this.id_6856 + ", " + "id_6857=" + this.id_6857 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_6807, this.id_6856, this.id_6857);
    }

    public Vec3d anchor() {
        return this.id_6856;
    }

    public double distance() {
        return this.id_6857;
    }

    public List items() {
        return this.id_6807;
    }
}
