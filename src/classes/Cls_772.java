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

    private static String[] xuasee0w4j(String var0) {
        return var0.split("\u0001\u001e", -1);
    }

    public float id_0036() {
        return this.id_9937;
    }

    public Vec3d id_9718() {
        if (Cls_834.id_0021()) {
            return id_11161(mc.player, this.id_11160, this.id_9937);
        }

        Cls_834.id_0022();
        throw null;
    }

    public float id_0029() {
        return this.id_11160;
    }

    private static int id_11162(float var0, float var1) {
        return Float.compare(var0, var1);
    }

    private static int id_11163(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public int id_5679() {
        int var1 = id_11163(989855744, 8);
        int var2 = 1;
        var2 = var2 * (59) + Float.floatToIntBits(this.id_0036());
        return var2 * (59) + Float.floatToIntBits(this.id_0029());
    }

    private static float id_8765(Cls_772 var0) {
        return var0.id_0029();
    }

    private static String[] id_4785(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_10739(float var1, float var2) {
        this.id_9937 += var1;
        this.id_11160 += var2;
    }

    private static float id_4069(float var0, float var1) {
        return Cls_478.Cls_010(var0, var1);
    }

    private static void id_11164() {
        Cls_834.id_0022();
    }

    private static Vec3d id_11161(ClientPlayerEntity var0, float var1, float var2) {
        return var0.getRotationVector(var1, var2);
    }

    private static float id_11165(Cls_772 var0) {
        return var0.id_0029();
    }

    private static float id_8502(Cls_772 var0) {
        return var0.id_0029();
    }

    private static float id_11166(Cls_772 var0) {
        return var0.id_0036();
    }

    public Cls_772 id_11167(Cls_772 var1) {
        float var2 = id_4069(this.id_9937, var1.id_9937);
        float var3 = Cls_478.Cls_010(this.id_11160, var1.id_11160);
        return new Cls_772(var2, var3);
    }

    public float id_11168(Cls_772 var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (Cls_834.id_0021()) {
            var2 = Cls_478.Cls_010(this.id_9937, var1.id_9937);
            var3 = Cls_478.Cls_010(this.id_11160, var1.id_11160);
            return id_11169(var2) + Math.abs(var3);
        }

        id_11164();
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
                return id_11162(this.id_0036(), id_11171(var2)) != 0 ? false : Float.compare(id_11165(this), id_8502(var2)) == 0;
            }
        } else {
            return false;
        }
    }

    protected boolean id_6738(Object var1) {
        return var1 instanceof Cls_772;
    }

    private static float id_11169(float var0) {
        return Math.abs(var0);
    }

    private static float id_11171(Cls_772 var0) {
        return var0.id_0036();
    }

    public String id_11173() {
        return "Rotation(yaw=" + id_11166(this) + ", pitch=" + id_8765(this) + ")";
    }
}
