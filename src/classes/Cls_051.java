package us.m0vy.moondlc.m0vyguard;

import java.util.UUID;
import net.minecraft.class_243;

public final class Cls_051 {
    public final UUID id_1078;
    public final String Cls_832;
    public final class_243 id_1079;
    public final float NoInteractModule;
    public final float id_1080;
    public final boolean id_1081;
    public final long id_1082;

    public Cls_051(UUID uuid, String name, class_243 position, float width, float height, boolean friend, long logoutTime) {
        this.id_1078 = uuid;
        this.Cls_832 = name;
        this.id_1079 = position;
        this.NoInteractModule = width;
        this.id_1080 = height;
        this.id_1081 = friend;
        this.id_1082 = logoutTime;
    }

    public String name() {
        return this.Cls_832;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_051 that)) return false;
        return java.util.Objects.equals(this.id_1078, that.id_1078) && java.util.Objects.equals(this.Cls_832, that.Cls_832) && java.util.Objects.equals(this.id_1079, that.id_1079) && java.util.Objects.equals(this.NoInteractModule, that.NoInteractModule) && java.util.Objects.equals(this.id_1080, that.id_1080) && java.util.Objects.equals(this.id_1081, that.id_1081) && java.util.Objects.equals(this.id_1082, that.id_1082);
    }

    @Override
    public final String toString() {
        return "Cls_051[" + "id_1078=" + this.id_1078 + ", " + "Cls_832=" + this.Cls_832 + ", " + "id_1079=" + this.id_1079 + ", " + "NoInteractModule=" + this.NoInteractModule + ", " + "id_1080=" + this.id_1080 + ", " + "id_1081=" + this.id_1081 + ", " + "id_1082=" + this.id_1082 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_1078, this.Cls_832, this.id_1079, this.NoInteractModule, this.id_1080, this.id_1081, this.id_1082);
    }

    public class_243 position() {
        return this.id_1079;
    }

    public float width() {
        return this.NoInteractModule;
    }

    public UUID uuid() {
        return this.id_1078;
    }

    public float height() {
        return this.id_1080;
    }

    public boolean friend() {
        return this.id_1081;
    }

    public long logoutTime() {
        return this.id_1082;
    }

    private static String[] r39o1pphb3(String var0) {
        return var0.split("\b\u001d", -1);
    }
}
