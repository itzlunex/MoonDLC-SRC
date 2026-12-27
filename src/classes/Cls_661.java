package us.m0vy.moondlc.m0vyguard;

import java.util.UUID;
import net.minecraft.class_243;

public final class Cls_661 {
    public final UUID id_5060;
    public final String id_5022;
    public final class_243 id_5023;
    public final float id_2073;
    public final float id_5024;
    public final boolean id_5021;

    public Cls_661(UUID uuid, String name, class_243 position, float width, float height, boolean friend) {
        this.id_5060 = uuid;
        this.id_5022 = name;
        this.id_5023 = position;
        this.id_2073 = width;
        this.id_5024 = height;
        this.id_5021 = friend;
    }

    public String name() {
        return this.id_5022;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_661 that)) return false;
        return java.util.Objects.equals(this.id_5060, that.id_5060) && java.util.Objects.equals(this.id_5022, that.id_5022) && java.util.Objects.equals(this.id_5023, that.id_5023) && java.util.Objects.equals(this.id_2073, that.id_2073) && java.util.Objects.equals(this.id_5024, that.id_5024) && java.util.Objects.equals(this.id_5021, that.id_5021);
    }

    @Override
    public final String toString() {
        return "Cls_661[" + "id_5060=" + this.id_5060 + ", " + "id_5022=" + this.id_5022 + ", " + "id_5023=" + this.id_5023 + ", " + "id_2073=" + this.id_2073 + ", " + "id_5024=" + this.id_5024 + ", " + "id_5021=" + this.id_5021 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_5060, this.id_5022, this.id_5023, this.id_2073, this.id_5024, this.id_5021);
    }

    public class_243 position() {
        return this.id_5023;
    }

    public float width() {
        return this.id_2073;
    }

    public UUID uuid() {
        return this.id_5060;
    }

    public float height() {
        return this.id_5024;
    }

    public boolean friend() {
        return this.id_5021;
    }

    private static String[] eqamxejj1(String var0) {
        return var0.split("\u0007\u001d", -1);
    }
}
