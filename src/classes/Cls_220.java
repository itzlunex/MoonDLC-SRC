package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import net.minecraft.class_332;

public class Cls_220 extends Cls_114 {
    private final int Cls_206;
    private final int Cls_494;
    private final float id_3127;

    protected Cls_220(class_332 var1, int var2, int var3, float var4) {
        super(var1);
        this.Cls_206 = var2;
        this.Cls_494 = var3;
        this.id_3127 = var4;
    }



    public static Cls_220 of(class_332 var0, int var1, int var2, float var3) {
        return new Cls_220(var0, var1, var2, var3);
    }

    public int getMouseY() {
        return this.Cls_494;
    }

    public int getMouseX() {
        return this.Cls_206;
    }

    public float getDelta() {
        return this.id_3127;
    }
}
