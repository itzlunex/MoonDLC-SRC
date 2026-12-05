package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import net.minecraft.class_2960;

public final class Cls_397 {
    private final class_2960 id_5905;
    private final float id_6953;
    private final float id_6954;
    private final float id_6955;
    private final float id_6956;
    private final int id_6957;
    private final int id_5149;

    public Cls_397(class_2960 texture, float u1, float v1, float u2, float v2, int width, int height) {
        this.id_5905 = texture;
        this.id_6953 = u1;
        this.id_6954 = v1;
        this.id_6955 = u2;
        this.id_6956 = v2;
        this.id_6957 = width;
        this.id_5149 = height;
    }



    public float v1() {
        return this.id_6954;
    }

    public float v2() {
        return this.id_6956;
    }

    public float u2() {
        return this.id_6955;
    }

    public float u1() {
        return this.id_6953;
    }

    public int width() {
        return this.id_6957;
    }

    public int height() {
        return this.id_5149;
    }

    public class_2960 texture() {
        return this.id_5905;
    }
}
