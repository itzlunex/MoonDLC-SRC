package us.m0vy.moondlc.m0vyguard;

import org.joml.Vector2f;

public final class Cls_827 {
    public final Vector2f id_3566;
    public final Vector2f id_0096;
    public final float id_11618;
    public final float id_6899;
    public final float id_3559;
    public final float id_8560;

    public Cls_827(Vector2f top, Vector2f bottom, float minX, float minY, float maxX, float maxY) {
        this.id_3566 = top;
        this.id_0096 = bottom;
        this.id_11618 = minX;
        this.id_6899 = minY;
        this.id_3559 = maxX;
        this.id_8560 = maxY;
    }

    public Vector2f bottom() {
        return this.id_0096;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_827 that)) return false;
        return java.util.Objects.equals(this.id_3566, that.id_3566) && java.util.Objects.equals(this.id_0096, that.id_0096) && java.util.Objects.equals(this.id_11618, that.id_11618) && java.util.Objects.equals(this.id_6899, that.id_6899) && java.util.Objects.equals(this.id_3559, that.id_3559) && java.util.Objects.equals(this.id_8560, that.id_8560);
    }

    @Override
    public final String toString() {
        return "Cls_827[" + "id_3566=" + this.id_3566 + ", " + "id_0096=" + this.id_0096 + ", " + "id_11618=" + this.id_11618 + ", " + "id_6899=" + this.id_6899 + ", " + "id_3559=" + this.id_3559 + ", " + "id_8560=" + this.id_8560 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_3566, this.id_0096, this.id_11618, this.id_6899, this.id_3559, this.id_8560);
    }

    public Vector2f top() {
        return this.id_3566;
    }

    public float maxY() {
        return this.id_8560;
    }

    public float maxX() {
        return this.id_3559;
    }

    public float minY() {
        return this.id_6899;
    }

    public float minX() {
        return this.id_11618;
    }

    private static String[] gptokw44z36vg(String var0) {
        return var0.split("\u0005\u0010", -1);
    }
}
