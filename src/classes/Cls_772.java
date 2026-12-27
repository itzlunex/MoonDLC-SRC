package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.client.network.ClientPlayerEntity;

public class Cls_772 implements Cls_412 {
    public static final Cls_772 id_4832 = new Cls_772(0.0F, 0.0F);
    private float id_9937;
    private float id_11160;

    public Cls_772(float var1, float var2) {
        this.id_9937 = var1;
        this.id_11160 = var2;
    }

    public void id_7742(float var1) {
        this.id_9937 = var1;
    }

    public void id_2410(float var1) {
        this.id_11160 = var1;
    }

    public float id_0036() {
        return this.id_9937;
    }

    public Vec3d id_9718() {
        if (Cls_834.id_0021()) {
            return mc.player.getRotationVector(this.id_11160, this.id_9937);
        }

        Cls_834.id_0022();
        throw null;
    }

    public float id_0029() {
        return this.id_11160;
    }

    public int id_5679() {
        int var1 = Integer.rotateLeft(989855744, 8);
        int var2 = 1;
        var2 = var2 * (59) + Float.floatToIntBits(this.id_0036());
        return var2 * (59) + Float.floatToIntBits(this.id_0029());
    }

    public void id_10739(float var1, float var2) {
        this.id_9937 += var1;
        this.id_11160 += var2;
    }

    public Cls_772 id_11167(Cls_772 var1) {
        float var2 = Cls_478.Cls_010(this.id_9937, var1.id_9937);
        float var3 = Cls_478.Cls_010(this.id_11160, var1.id_11160);
        return new Cls_772(var2, var3);
    }

    public float id_11168(Cls_772 var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (Cls_834.id_0021()) {
            var2 = Cls_478.Cls_010(this.id_9937, var1.id_9937);
            var3 = Cls_478.Cls_010(this.id_11160, var1.id_11160);
            return Math.abs(var2) + Math.abs(var3);
        }

        Cls_834.id_0022();
        throw null;
    }

    public boolean id_11170(Object var1) {
        if (var1 == this) {
            return true;
        }

        if (var1 instanceof Cls_772 var2) {
            if (!var2.id_6738(this)) {
                return false;
            } else {
                return Float.compare(this.id_0036(), var2.id_0036()) != 0 ? false : Float.compare(this.id_0029(), var2.id_0029()) == 0;
            }
        } else {
            return false;
        }
    }

    protected boolean id_6738(Object var1) {
        return var1 instanceof Cls_772;
    }

    public String id_11173() {
        return "Rotation(yaw=" + this.id_0036() + ", pitch=" + this.id_0029() + ")";
    }
}
